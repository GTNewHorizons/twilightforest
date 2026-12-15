package twilightforest;

import net.minecraft.client.Minecraft;
import net.minecraft.network.PacketBuffer;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.structure.StructureBoundingBox;

import com.falsepattern.endlessids.mixin.helpers.ChunkBiomeHook;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.network.FMLNetworkEvent.ClientCustomPacketEvent;
import cpw.mods.fml.common.network.internal.FMLProxyPacket;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import twilightforest.client.renderer.TFWeatherRenderer;
import twilightforest.compat.Mods;
import twilightforest.entity.EntityTFProtectionBox;
import twilightforest.world.WorldProviderTwilightForest;

public class TFGenericPacketHandler {

    public static final byte CHANGE_DIM_ID = 1;
    public static final byte TRANSFORM_BIOME = 2;
    public static final byte THROW_PLAYER = 3;
    public static final byte AREA_PROTECTION = 4;
    public static final byte STRUCTURE_PROTECTION = 5;
    public static final byte STRUCTURE_PROTECTION_CLEAR = 6;
    public static final byte ENFORCED_PROGRESSION_STATUS = 7;
    public static final byte ANNIHILATE_BLOCK = 8;

    /**
     * Packet!
     */
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void incomingPacket(ClientCustomPacketEvent event) {
        ByteBuf buf = event.packet.payload();
        if (buf == null || !buf.isReadable() || Minecraft.getMinecraft().theWorld == null) {
            return;
        }

        // read first byte to see what kind of packet
        int discriminator = buf.readUnsignedByte();
        int requiredBytes = requiredPayloadBytes(discriminator);
        if (requiredBytes < 0 || buf.readableBytes() < requiredBytes) {
            // ignore unrecognised and truncated packets instead of reading past the payload
            return;
        }

        switch (discriminator) {
            case TRANSFORM_BIOME -> processTransformBiomeData(buf);
            case THROW_PLAYER -> processThrowPlayerData(buf);
            case AREA_PROTECTION -> processAreaProtectionData(buf);
            case STRUCTURE_PROTECTION -> processStructureProtectionData(buf);
            case STRUCTURE_PROTECTION_CLEAR -> processStructureProtectionClearData(buf);
            case ENFORCED_PROGRESSION_STATUS -> processEnforcedProgressionStatusData(buf);
            case ANNIHILATE_BLOCK -> processAnnihilateBlock(buf);
            default -> {}
        }
    }

    private static int requiredPayloadBytes(int discriminator) {
        return switch (discriminator) {
            case TRANSFORM_BIOME, THROW_PLAYER, ANNIHILATE_BLOCK -> 12;
            case AREA_PROTECTION -> 36;
            case STRUCTURE_PROTECTION -> 24;
            case STRUCTURE_PROTECTION_CLEAR -> 0;
            case ENFORCED_PROGRESSION_STATUS -> 1;
            default -> -1;
        };
    }

    @SideOnly(Side.CLIENT)
    private void processTransformBiomeData(ByteBuf buf) {
        // get coords
        int x = buf.readInt();
        int z = buf.readInt();
        // biome?
        int biomeID = buf.readInt();

        // FMLLog.info("Got tree of transformation effect packet for %d, %d, biomeid = %d", x, z, biomeID);

        // change it!
        // we're making the assumption here that we're only getting this packet if the player attached to
        // this client is in the same world as the tree
        // thus, we don't need to send a dimension or anything
        World worldObj = Minecraft.getMinecraft().theWorld;

        Chunk chunkAt = worldObj.getChunkFromBlockCoords(x, z);
        int biomeIndex = (z & 15) << 4 | (x & 15);

        if (Mods.endlessids.isLoaded() && chunkAt instanceof ChunkBiomeHook biomeHook) {
            biomeHook.getBiomeShortArray()[biomeIndex] = (short) biomeID;
        } else if (biomeID >= 0 && biomeID <= 255) {
            chunkAt.getBiomeArray()[biomeIndex] = (byte) biomeID;
        } else {
            return;
        }

        worldObj.markBlockRangeForRenderUpdate(x, 0, z, x, 255, z);
    }

    @SideOnly(Side.CLIENT)
    private void processThrowPlayerData(ByteBuf buf) {
        // get vector
        float motionX = buf.readFloat();
        float motionY = buf.readFloat();
        float motionZ = buf.readFloat();

        // add it to the player
        if (Minecraft.getMinecraft().thePlayer != null) {
            Minecraft.getMinecraft().thePlayer.addVelocity(motionX, motionY, motionZ);
        }
    }

    @SideOnly(Side.CLIENT)
    private void processAreaProtectionData(ByteBuf buf) {
        int minX = buf.readInt();
        int minY = buf.readInt();
        int minZ = buf.readInt();
        int maxX = buf.readInt();
        int maxY = buf.readInt();
        int maxZ = buf.readInt();

        int blockX = buf.readInt();
        int blockY = buf.readInt();
        int blockZ = buf.readInt();

        // make a box entity
        World worldObj = Minecraft.getMinecraft().theWorld;
        EntityTFProtectionBox box = new EntityTFProtectionBox(worldObj, minX, minY, minZ, maxX, maxY, maxZ);

        worldObj.addWeatherEffect(box);

        // particles from the block?
        for (int i = 0; i < 20; i++) {
            double d0 = worldObj.rand.nextGaussian() * 0.02D;
            double d1 = worldObj.rand.nextGaussian() * 0.02D;
            double d2 = worldObj.rand.nextGaussian() * 0.02D;

            float dx = blockX + 0.5F + worldObj.rand.nextFloat() - worldObj.rand.nextFloat();
            float dy = blockY + 0.5F + worldObj.rand.nextFloat() - worldObj.rand.nextFloat();
            float dz = blockZ + 0.5F + worldObj.rand.nextFloat() - worldObj.rand.nextFloat();

            // worldObj.spawnParticle("mobSpell", blockX + 0.5F, blockY + 0.5F, blockZ + 0.5F, red, grn, blu);
            TwilightForestMod.proxy.spawnParticle(worldObj, "protection", dx, dy, dz, d0, d1, d2);
        }
    }

    /**
     * Incoming structure protection box
     */
    @SideOnly(Side.CLIENT)
    private void processStructureProtectionData(ByteBuf buf) {
        int minX = buf.readInt();
        int minY = buf.readInt();
        int minZ = buf.readInt();
        int maxX = buf.readInt();
        int maxY = buf.readInt();
        int maxZ = buf.readInt();

        StructureBoundingBox sbb = new StructureBoundingBox(minX, minY, minZ, maxX, maxY, maxZ);

        World worldObj = Minecraft.getMinecraft().theWorld;

        // System.out.println("Getting a new structure box " + sbb);

        // add weather box if needed
        if (worldObj.provider instanceof WorldProviderTwilightForest
                && worldObj.provider.getWeatherRenderer() instanceof TFWeatherRenderer weatherRenderer) {
            weatherRenderer.setProtectedBox(sbb);
        }
    }

    /**
     * Incoming structure all clear
     */
    @SideOnly(Side.CLIENT)
    private void processStructureProtectionClearData(ByteBuf buf) {
        World worldObj = Minecraft.getMinecraft().theWorld;

        // add weather box if needed
        if (worldObj.provider instanceof WorldProviderTwilightForest
                && worldObj.provider.getWeatherRenderer() instanceof TFWeatherRenderer weatherRenderer) {
            weatherRenderer.setProtectedBox(null);
        }
    }

    @SideOnly(Side.CLIENT)
    private void processEnforcedProgressionStatusData(ByteBuf buf) {
        World worldObj = Minecraft.getMinecraft().theWorld;

        boolean isEnforced = buf.readBoolean();

        worldObj.getGameRules()
                .setOrCreateGameRule(TwilightForestMod.ENFORCED_PROGRESSION_RULE, Boolean.toString(isEnforced));
    }

    @SideOnly(Side.CLIENT)
    private void processAnnihilateBlock(ByteBuf buf) {
        int blockX = buf.readInt();
        int blockY = buf.readInt();
        int blockZ = buf.readInt();

        World worldObj = Minecraft.getMinecraft().theWorld;

        TwilightForestMod.proxy.doBlockAnnihilateEffect(worldObj, blockX, blockY, blockZ);
    }

    private static PacketBuffer newPayload(byte discriminator) {
        PacketBuffer payload = new PacketBuffer(Unpooled.buffer());
        payload.writeByte(discriminator);
        return payload;
    }

    private static FMLProxyPacket wrapAsPacket(PacketBuffer payload) {
        return new FMLProxyPacket(payload, TwilightForestMod.ID);
    }

    /**
     * Make a FMLProxyPacket that contains the data we need to change a biome in the world.
     */
    public static FMLProxyPacket makeBiomeChangePacket(int x, int z, int biomeID) {
        PacketBuffer payload = newPayload(TRANSFORM_BIOME);
        payload.writeInt(x);
        payload.writeInt(z);
        payload.writeInt(biomeID);

        return wrapAsPacket(payload);
    }

    /**
     * Make a FMLProxyPacket that contains the data we need to add a velocity to the player
     */
    public static FMLProxyPacket makeThrowPlayerPacket(float motionX, float motionY, float motionZ) {
        PacketBuffer payload = newPayload(THROW_PLAYER);
        payload.writeFloat(motionX);
        payload.writeFloat(motionY);
        payload.writeFloat(motionZ);

        return wrapAsPacket(payload);
    }

    /**
     * Make a FMLProxyPacket that contains the data we need to display area protection data
     */
    public static FMLProxyPacket makeAreaProtectionPacket(StructureBoundingBox sbb, int blockX, int blockY,
            int blockZ) {
        PacketBuffer payload = newPayload(AREA_PROTECTION);

        payload.writeInt(sbb.minX);
        payload.writeInt(sbb.minY);
        payload.writeInt(sbb.minZ);
        payload.writeInt(sbb.maxX);
        payload.writeInt(sbb.maxY);
        payload.writeInt(sbb.maxZ);

        payload.writeInt(blockX);
        payload.writeInt(blockY);
        payload.writeInt(blockZ);

        return wrapAsPacket(payload);
    }

    /**
     * Make a FMLProxyPacket that contains the data we need to display structure protection data
     */
    public static FMLProxyPacket makeStructureProtectionPacket(StructureBoundingBox sbb) {
        PacketBuffer payload = newPayload(STRUCTURE_PROTECTION);

        payload.writeInt(sbb.minX);
        payload.writeInt(sbb.minY);
        payload.writeInt(sbb.minZ);
        payload.writeInt(sbb.maxX);
        payload.writeInt(sbb.maxY);
        payload.writeInt(sbb.maxZ);

        return wrapAsPacket(payload);
    }

    /**
     * Make a FMLProxyPacket that clears structure protection data on the client
     */
    public static FMLProxyPacket makeStructureProtectionClearPacket() {

        PacketBuffer payload = newPayload(STRUCTURE_PROTECTION_CLEAR);

        return wrapAsPacket(payload);
    }

    /**
     * Make a FMLProxyPacket that sets progression enforcement on the client
     */
    public static FMLProxyPacket makeEnforcedProgressionStatusPacket(boolean isEnforced) {
        PacketBuffer payload = newPayload(ENFORCED_PROGRESSION_STATUS);

        payload.writeBoolean(isEnforced);

        return wrapAsPacket(payload);
    }

    /**
     * Make a FMLProxyPacket that contains a block to display annihilation effects for
     */
    public static FMLProxyPacket makeAnnihilateBlockPacket(int blockX, int blockY, int blockZ) {
        PacketBuffer payload = newPayload(ANNIHILATE_BLOCK);

        payload.writeInt(blockX);
        payload.writeInt(blockY);
        payload.writeInt(blockZ);

        return wrapAsPacket(payload);
    }
}
