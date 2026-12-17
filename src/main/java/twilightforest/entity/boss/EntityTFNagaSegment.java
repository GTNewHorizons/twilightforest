package twilightforest.entity.boss;

import java.util.List;

import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class EntityTFNagaSegment extends Entity {

    EntityTFNaga naga;
    int segment;

    String texture;

    private int deathCounter;
    private int attackCooldown;
    private boolean hasFollowPosition;
    private float followPrevYaw;
    private float followPrevPitch;

    public EntityTFNagaSegment(World par1World) {
        super(par1World);
        // this.texture = TwilightForestMod.MODEL_DIR + "nagasegment.png";
        setSize(1.8F, 1.8F);
        this.stepHeight = 2;

    }

    public EntityTFNagaSegment(EntityTFNaga myNaga, int segNum) {
        this(myNaga.func_82194_d());
        this.naga = myNaga;
        this.segment = segNum;
    }

    /**
     * When we're attacked transfer damage to the head. Segments only transfer 2/3 normal damage to the head. Segments
     * do not transfer damage from fire, explosions or lava.
     */
    @Override
    public boolean attackEntityFrom(DamageSource damagesource, float damage) {
        // do not transfer (or take) fire, explosion, or lava damage.
        if (damagesource.isExplosion() || damagesource.isFireDamage()) {
            // hurtTime = 0;
            // System.out.println("Prevented damage from fire/explosion/lava. DamageSource == " +
            // damagesource.damageType);
            return false;
        }

        // do not transfer damage from segments that are disconnected and about to explode
        if (isAttached()) {
            // hurtTime = maxHurtTime = 10;
            // System.out.println("transferring damage, world is " + this.worldObj);

            return naga.attackEntityFrom(damagesource, Math.round(damage * 2.0F / 3.0F));
        } else {
            return false;
        }
    }

    /**
     * Skip most of the living update things
     */
    @Override
    public void onUpdate() {
        if (this.naga == null || this.naga.isDead) {
            this.setDead();
            return;
        }

        if (this.attackCooldown > 0) {
            --this.attackCooldown;
        }

        // the head positions attached segments, dont apply their movement a second time
        if (isAttached()) {
            if (this.worldObj.isRemote) {
                lastTickPosX = prevPosX;
                lastTickPosY = prevPosY;
                lastTickPosZ = prevPosZ;
                prevRotationYaw = followPrevYaw;
                prevRotationPitch = followPrevPitch;
            } else {
                collideWithOthers();
            }
            return;
        }

        if (!isDetaching()) {
            setDead();
            return;
        }

        super.onUpdate();
        lastTickPosX = posX;
        lastTickPosY = posY;
        lastTickPosZ = posZ;

        // detached segments fall independently and no longer damage/push anything
        if (!this.onGround) {
            this.motionY -= 0.08D;
        } else {
            this.motionX *= 0.8D;
            this.motionZ *= 0.8D;
        }
        this.moveEntity(motionX, motionY, motionZ);

        if (--deathCounter == 0) {
            if (worldObj.isRemote) {
                for (int k = 0; k < 20; k++) {
                    double d = rand.nextGaussian() * 0.02D;
                    double d1 = rand.nextGaussian() * 0.02D;
                    double d2 = rand.nextGaussian() * 0.02D;
                    String explosionType = rand.nextBoolean() ? "largeexplode" : "explode";
                    worldObj.spawnParticle(
                            explosionType,
                            (posX + rand.nextFloat() * width * 2.0F) - width,
                            posY + rand.nextFloat() * height,
                            (posZ + rand.nextFloat() * width * 2.0F) - width,
                            d,
                            d1,
                            d2);
                }
            }
            setDead();
        }
    }

    boolean isDetaching() {
        return deathCounter > 0;
    }

    boolean hasFollowPosition() {
        return hasFollowPosition;
    }

    private boolean isAttached() {
        return !isDead && deathCounter == 0
                && naga != null
                && !naga.isDead
                && segment >= 0
                && segment < naga.currentSegments
                && naga.body[segment] == this;
    }

    void follow(double x, double y, double z, float yaw, float pitch) {
        lastTickPosX = prevPosX = hasFollowPosition ? posX : x;
        lastTickPosY = prevPosY = hasFollowPosition ? posY : y;
        lastTickPosZ = prevPosZ = hasFollowPosition ? posZ : z;
        followPrevYaw = prevRotationYaw = hasFollowPosition ? rotationYaw : MathHelper.wrapAngleTo180_float(yaw);
        followPrevPitch = prevRotationPitch = hasFollowPosition ? rotationPitch : pitch;
        setPosition(x, y, z);
        setRotation(yaw, pitch);
        motionX = motionY = motionZ = 0;
        hasFollowPosition = true;

        if (worldObj.isRemote && ticksExisted == 0) {
            ticksExisted = 1;
        }
    }

    protected void collideWithOthers() {
        List<Entity> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(
                this,
                this.boundingBox.expand(0.20000000298023224D, 0.0D, 0.20000000298023224D));

        for (Entity entity : list) {
            if (entity.canBePushed()) {
                this.collideWithEntity(entity);
            }
        }
    }

    private void collideWithEntity(Entity entity) {
        entity.applyEntityCollision(this);

        // attack anything that's not us
        if (this.attackCooldown <= 0 && entity instanceof EntityLivingBase
                && !(entity instanceof EntityTFNaga)
                && !(entity instanceof EntityTFNagaSegment)) {
            this.attackCooldown = 10;
            naga.attackTime = 10;
            int attackStrength = 2;

            // get rid of nearby deer & look impressive
            if (entity instanceof EntityAnimal) {
                attackStrength *= 3;
            }

            entity.attackEntityFrom(DamageSource.causeMobDamage(naga), attackStrength);
        }

    }

    /**
     * Sets the rotation of the entity
     */
    public void setRotation(float par1, float par2) {
        this.rotationYaw = MathHelper.wrapAngleTo180_float(par1 % 360.0F);
        this.rotationPitch = par2 % 360.0F;
    }

    /**
     * Returns true if other Entities should be prevented from moving through this Entity.
     */
    public boolean canBeCollidedWith() {
        return isAttached();
    }

    /**
     * Returns true if this entity should push and be pushed by other entities when colliding.
     */
    public boolean canBePushed() {
        return false;
    }

    /**
     * Determines if an entity can be despawned, used on idle far away entities
     */
    protected boolean canDespawn() {
        return false;
    }

    public boolean isEntityEqual(Entity entity) {
        return this == entity || this.naga == entity;
    }

    @Override
    protected void entityInit() {}

    @Override
    protected void readEntityFromNBT(NBTTagCompound nbttagcompound) {}

    @Override
    protected void writeEntityToNBT(NBTTagCompound nbttagcompound) {}

    /**
     * Plays step sound at given x, y, z for the entity
     */
    protected void func_145780_a(int par1, int par2, int par3, Block par4) {}

    @SideOnly(Side.CLIENT)

    /**
     * Returns the texture's file path as a String.
     */
    public String getTexture() {
        return this.texture;
    }

    /**
     * Starts the self destruction process
     */
    public void selfDestruct() {
        if (!this.hasFollowPosition || (!worldObj.isRemote && !this.addedToChunk)) {
            setDead();
        } else if (!isDead && !isDetaching()) {
            this.deathCounter = 30;
        }
    }

}
