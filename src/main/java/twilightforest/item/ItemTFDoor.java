package twilightforest.item;

import java.util.List;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import twilightforest.TwilightForestMod;
import twilightforest.block.BlockTFDoor;
import twilightforest.block.TFBlocks;

public class ItemTFDoor extends Item {

    private final int doorMaterial;

    public ItemTFDoor(int material) {
        this.doorMaterial = material;
        this.maxStackSize = 1;
        this.setCreativeTab(TFItems.creativeTab);
    }

    /**
     * Callback for item usage. If the item does something special on right clicking, he will have one of those. Return
     * True if something happen and false if it don't. This is for ITEMS, not BLOCKS
     */
    public boolean onItemUse(ItemStack stack, EntityPlayer player, World world, int x, int y, int z, int side,
            float hitX, float hitY, float hitZ) {
        if (side != 1 || stack.stackSize <= 0) {
            return false;
        } else {
            ++y;
            Block block;

            switch (this.doorMaterial) {
                default:
                    block = TFBlocks.doorTwilight;
                    break;
                case 1:
                    block = TFBlocks.doorCanopy;
                    break;
                case 2:
                    block = TFBlocks.doorMangrove;
                    break;
                case 3:
                    block = TFBlocks.doorDarkwood;
                    break;
                case 4:
                    block = TFBlocks.doorTime;
                    break;
                case 5:
                    block = TFBlocks.doorTrans;
                    break;
                case 6:
                    block = TFBlocks.doorMine;
                    break;
                case 7:
                    block = TFBlocks.doorSort;
                    break;
            }

            if (player.canPlayerEdit(x, y, z, side, stack) && player.canPlayerEdit(x, y + 1, z, side, stack)) {
                if (!block.canPlaceBlockAt(world, x, y, z)) {
                    return false;
                } else {
                    int i1 = MathHelper.floor_double((double) ((player.rotationYaw + 180.0F) * 4.0F / 360.0F) - 0.5D)
                            & 3;
                    if (!placeDoorBlockChecked(world, x, y, z, i1, block)) {
                        return false;
                    }
                    if (!player.capabilities.isCreativeMode) {
                        --stack.stackSize;
                    }
                    return true;
                }
            } else {
                return false;
            }
        }
    }

    public static void placeDoorBlock(World world, int x, int y, int z, int direction, Block doorBlock) {
        placeDoorBlockChecked(world, x, y, z, direction, doorBlock);
    }

    private static boolean placeDoorBlockChecked(World world, int x, int y, int z, int direction, Block doorBlock) {
        byte b0 = 0;
        byte b1 = 0;

        if (direction == 0) {
            b1 = 1;
        }

        if (direction == 1) {
            b0 = -1;
        }

        if (direction == 2) {
            b1 = -1;
        }

        if (direction == 3) {
            b0 = 1;
        }

        int i1 = (world.getBlock(x - b0, y, z - b1).isNormalCube() ? 1 : 0)
                + (world.getBlock(x - b0, y + 1, z - b1).isNormalCube() ? 1 : 0);
        int j1 = (world.getBlock(x + b0, y, z + b1).isNormalCube() ? 1 : 0)
                + (world.getBlock(x + b0, y + 1, z + b1).isNormalCube() ? 1 : 0);
        boolean flag = world.getBlock(x - b0, y, z - b1) == doorBlock
                || world.getBlock(x - b0, y + 1, z - b1) == doorBlock;
        boolean flag1 = world.getBlock(x + b0, y, z + b1) == doorBlock
                || world.getBlock(x + b0, y + 1, z + b1) == doorBlock;
        boolean flag2 = false;

        if (flag && !flag1) {
            flag2 = true;
        } else if (j1 > i1) {
            flag2 = true;
        }

        // keep both halves consistent if a placement fails after the lower half was written
        Block previousLower = world.getBlock(x, y, z);
        int previousMeta = world.getBlockMetadata(x, y, z);
        if (!world.setBlock(x, y, z, doorBlock, direction, 2)) {
            return false;
        }
        if (!world.setBlock(x, y + 1, z, doorBlock, 8 | (flag2 ? 1 : 0), 2)) {
            world.setBlock(x, y, z, previousLower, previousMeta, 3);
            return false;
        }
        world.notifyBlocksOfNeighborChange(x, y, z, doorBlock);
        world.notifyBlocksOfNeighborChange(x, y + 1, z, doorBlock);
        return true;
    }

    /**
     * returns a list of items with the same ID, but different meta (eg: dye returns 16 items)
     */
    @Override
    public void getSubItems(Item item, CreativeTabs tab, List<ItemStack> items) {
        ItemStack istack = new ItemStack(item, 1, 0);
        items.add(istack);
    }

    /**
     * Properly register icon source
     */
    @Override
    @SideOnly(Side.CLIENT)
    public void registerIcons(IIconRegister iconRegister) {
        this.itemIcon = iconRegister
                .registerIcon(TwilightForestMod.ID + ":" + BlockTFDoor.names[doorMaterial] + "_door");
    }
}
