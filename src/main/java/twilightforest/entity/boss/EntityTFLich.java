package twilightforest.entity.boss;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import javax.annotation.Nonnull;

import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.boss.IBossDisplayData;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ChunkCoordinates;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;

import com.kuba6000.mobsinfo.api.IMobInfoProvider;
import com.kuba6000.mobsinfo.api.MobDrop;

import cpw.mods.fml.common.Optional;
import twilightforest.TFAchievementPage;
import twilightforest.TFFeature;
import twilightforest.TwilightForestMod;
import twilightforest.block.TFBlocks;
import twilightforest.entity.EntityTFSwarmSpider;
import twilightforest.item.TFItems;
import twilightforest.world.ChunkProviderTwilightForest;
import twilightforest.world.TFWorldChunkManager;
import twilightforest.world.WorldProviderTwilightForest;

@Optional.Interface(iface = "com.kuba6000.mobsinfo.api.IMobInfoProvider", modid = "mobsinfo")
public class EntityTFLich extends EntityMob implements IBossDisplayData, IMobInfoProvider {

    private static final int DATA_ISCLONE = 21;
    private static final int DATA_SHIELDSTRENGTH = 17;
    private static final int DATA_MINIONSLEFT = 18;
    private static final int DATA_BOSSHEALTH = 19;
    private static final int DATA_ATTACKTYPE = 20;

    EntityTFLich masterLich;
    private UUID masterId;
    private int masterSearchTicks;

    private static final ItemStack[] heldItems = { new ItemStack(TFItems.scepterTwilight, 1),
            new ItemStack(TFItems.scepterZombie, 1), new ItemStack(Items.golden_sword, 1) };
    public static final int MAX_SHADOW_CLONES = 2;
    public static final int INITIAL_SHIELD_STRENGTH = 5;
    public static final int MAX_ACTIVE_MINIONS = 3;
    public static final int INITIAL_MINIONS_TO_SUMMON = 9;
    public static final int MAX_HEALTH = 100;
    private static final int MAX_MINION_SPAWN_ATTEMPTS = 3;

    private int failedMinionSpawnAttempts;

    /**
     * Make a new master lich.
     */
    public EntityTFLich(World world) {
        super(world);
        setSize(1.1F, 2.5F);
        // texture = TwilightForestMod.MODEL_DIR + "twilightlich64.png";
        // this.yOffset = .25F;

        setShadowClone(false);
        this.masterLich = null;
        this.isImmuneToFire = true;
        setShieldStrength(INITIAL_SHIELD_STRENGTH);
        setMinionsToSummon(INITIAL_MINIONS_TO_SUMMON);

        this.experienceValue = 217;

    }

    public EntityTFLich(World world, double x, double y, double z) {
        this(world);
        this.setPosition(x, y, z);
    }

    /**
     * Make a lich shadow clone
     */
    public EntityTFLich(World world, EntityTFLich otherLich) {
        this(world);

        setShadowClone(true);
        this.masterLich = otherLich;
        this.masterId = otherLich.getUniqueID();
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(DATA_ISCLONE, (byte) 0);
        this.dataWatcher.addObject(DATA_SHIELDSTRENGTH, (byte) 0);
        this.dataWatcher.addObject(DATA_MINIONSLEFT, (byte) 0);
        this.dataWatcher.addObject(DATA_BOSSHEALTH, EntityTFLich.MAX_HEALTH);
        this.dataWatcher.addObject(DATA_ATTACKTYPE, (byte) 0);
    }

    /**
     * Set monster attributes
     */
    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(MAX_HEALTH); // max health
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(6.0D); // attack damage
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.800000011920929D); // movement
        // speed
    }

    @Override
    public ItemStack getHeldItem() {
        return heldItems[getPhase() - 1];
    }

    @Override
    protected void dropFewItems(boolean par1, int par2) {
        // EVERY CHANGE MADE IN HERE MUST BE ALSO MADE IN provideDropsInformation
        dropScepter();

        int totalDrops = this.rand.nextInt(3 + par2) + 2;
        for (int i = 0; i < totalDrops; ++i) {
            dropGoldThing();
        }

        totalDrops = this.rand.nextInt(4 + par2) + 1;
        for (int i = 0; i < totalDrops; ++i) {
            this.dropItem(Items.ender_pearl, 1);
        }

        // bones
        totalDrops = this.rand.nextInt(5 + par2) + 5;
        for (int i = 0; i < totalDrops; ++i) {
            this.dropItem(Items.bone, 1);
        }

        // trophy
        this.entityDropItem(new ItemStack(TFItems.trophy, 1, 2), 0);
    }

    @Optional.Method(modid = "mobsinfo")
    @Override
    public void provideDropsInformation(@Nonnull ArrayList<MobDrop> drops) {
        // scepter
        drops.add(MobDrop.create(new ItemStack(TFItems.scepterZombie)).withChance(0.3333d));
        drops.add(MobDrop.create(new ItemStack(TFItems.scepterLifeDrain)).withChance(0.3333d));
        drops.add(MobDrop.create(new ItemStack(TFItems.scepterTwilight)).withChance(0.3333d));
        // gold thing
        double chance = MobDrop.getChanceBasedOnFromTo(2, 4) / 5d;
        drops.add(
                MobDrop.create(new ItemStack(Items.golden_sword)).withChance(chance).withRandomEnchant(25)
                        .withLooting());
        drops.add(
                MobDrop.create(new ItemStack(Items.golden_helmet)).withChance(chance).withRandomEnchant(25)
                        .withLooting());
        drops.add(
                MobDrop.create(new ItemStack(Items.golden_chestplate)).withChance(chance).withRandomEnchant(25)
                        .withLooting());
        drops.add(
                MobDrop.create(new ItemStack(Items.golden_leggings)).withChance(chance).withRandomEnchant(25)
                        .withLooting());
        drops.add(
                MobDrop.create(new ItemStack(Items.golden_boots)).withChance(chance).withRandomEnchant(25)
                        .withLooting());
        // ender pearl
        drops.add(
                MobDrop.create(new ItemStack(Items.ender_pearl)).withChance(MobDrop.getChanceBasedOnFromTo(1, 4))
                        .withLooting());
        // bones
        drops.add(
                MobDrop.create(new ItemStack(Items.bone)).withChance(MobDrop.getChanceBasedOnFromTo(5, 9))
                        .withLooting());
        // trophy
        drops.add(MobDrop.create(new ItemStack(TFItems.trophy, 1, 2)));
    }

    private void dropScepter() {
        int scepterType = rand.nextInt(3);
        switch (scepterType) {
            case 0 -> this.entityDropItem(new ItemStack(TFItems.scepterZombie), 0);
            case 1 -> this.entityDropItem(new ItemStack(TFItems.scepterLifeDrain), 0);
            default -> this.entityDropItem(new ItemStack(TFItems.scepterTwilight), 0);
        }
    }

    private void dropGoldThing() {
        ItemStack goldThing;
        int thingType = rand.nextInt(5);
        goldThing = switch (thingType) {
            case 0 -> new ItemStack(Items.golden_sword);
            case 1 -> new ItemStack(Items.golden_helmet);
            case 2 -> new ItemStack(Items.golden_chestplate);
            case 3 -> new ItemStack(Items.golden_leggings);
            default -> new ItemStack(Items.golden_boots);
        };
        // enchant!
        EnchantmentHelper.addRandomEnchantment(rand, goldThing, 10 + rand.nextInt(30));
        this.entityDropItem(goldThing, 0);
    }

    protected void despawnIfInvalid() {
        // check to see if we're valid
        if (!worldObj.isRemote && worldObj.difficultySetting == EnumDifficulty.PEACEFUL) {
            despawnMe();
        }
    }

    /**
     * Despawn the lich, and restore the boss spawner at our home location, if set
     */
    protected void despawnMe() {
        if (this.hasHome()) {
            ChunkCoordinates home = this.getHomePosition();
            worldObj.setBlock(home.posX, home.posY, home.posZ, TFBlocks.bossSpawner, 1, 2);
        }
        setDead();
    }

    /**
     * Sets the Entity inside a web block. We are immune to webs.
     */
    @Override
    public void setInWeb() {
        // nope!
    }

    /**
     * Determines if an entity can be despawned, used on idle far away entities
     */
    @Override
    protected boolean canDespawn() {
        return false;
    }

    /**
     * Do not get slowed by lava.
     */
    @Override
    public boolean handleLavaMovement() {
        return false;
    }

    /**
     * Do not get slowed by water.
     */
    @Override
    public boolean isInWater() {
        return false;
    }

    /**
     * What phase of the fight are we on?
     *
     * 1 - reflecting bolts, shield up 2 - summoning minions 3 - melee
     */
    public int getPhase() {
        if (isShadowClone() || getShieldStrength() > 0) {
            return 1;
        } else if (getMinionsToSummon() > 0) {
            return 2;
        } else {
            return 3;
        }
    }

    /**
     * For now we'll just add some cute particles.
     */
    @Override
    public void onLivingUpdate() {
        despawnIfInvalid();
        // determine the hand position
        float angle = ((renderYawOffset * 3.141593F) / 180F);

        double dx = posX + (MathHelper.cos(angle) * 0.65);
        double dy = posY + (height * 0.94);
        double dz = posZ + (MathHelper.sin(angle) * 0.65);

        // add particles only on the rendering side.
        if (this.worldObj.isRemote) {

            // how many particles do we want to add?!
            int factor = (80 - attackTime) / 10;
            int particles = factor > 0 ? rand.nextInt(factor) : 1;

            for (int j1 = 0; j1 < particles; j1++) {
                float sparkle = 1.0F - (attackTime + 1.0F) / 60.0F;
                sparkle *= sparkle;

                float red = 0.37F * sparkle;
                float grn = 0.99F * sparkle;
                float blu = 0.89F * sparkle;

                // change color for fireball
                if (this.getNextAttackType() != 0) {
                    red = 0.99F * sparkle;
                    grn = 0.47F * sparkle;
                    blu = 0.00F * sparkle;
                }

                worldObj.spawnParticle(
                        "mobSpell",
                        dx + (rand.nextGaussian() * 0.025),
                        dy + (rand.nextGaussian() * 0.025),
                        dz + (rand.nextGaussian() * 0.025),
                        red,
                        grn,
                        blu);
            }
        }

        if (isShadowClone()) {
            // clones despawn if they have strayed from the master
            checkForMaster();
        }

        // update health
        if (!this.worldObj.isRemote) {
            this.dataWatcher.updateObject(DATA_BOSSHEALTH, (int) this.getHealth());
        }

        super.onLivingUpdate();
    }

    /**
     * Called when we get attacked.
     *
     * Never switch targets to any lich.
     *
     * TODO maybe we could compare masters to make teams or something.
     */
    @Override
    public boolean attackEntityFrom(DamageSource damageSource, float damage) {
        // if we're in a wall, teleport for gosh sakes
        if ("inWall".equals(damageSource.getDamageType()) && entityToAttack != null) {
            teleportToSightOfEntity(entityToAttack);
        }

        if (isShadowClone()) {
            this.worldObj.playSoundAtEntity(
                    this,
                    "random.fizz",
                    1.0F,
                    ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.7F + 1.0F) * 2.0F);
            return false;
        }

        Entity prevTarget = this.entityToAttack;

        // System.out.println("Damage source is " + par1DamageSource);
        // System.out.println("Damage type is " + par1DamageSource.getDamageType());
        // System.out.println("Damage source source is " + par1DamageSource.getEntity());

        // ignore all bolts that are not reflected
        if (damageSource.getEntity() instanceof EntityTFLich) {
            return false;
        }

        // if our shield is up, ignore any damage that can be blocked.
        if (getShieldStrength() > 0) {
            if (damageSource.isUnblockable() && damage > 2) {
                // reduce shield for magic damage greater than 1 heart
                if (getShieldStrength() > 0) {
                    setShieldStrength(getShieldStrength() - 1);
                    this.worldObj.playSoundAtEntity(
                            this,
                            "random.break",
                            1.0F,
                            ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.7F + 1.0F) * 2.0F);
                }
            } else {
                this.worldObj.playSoundAtEntity(
                        this,
                        "random.break",
                        1.0F,
                        ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.7F + 1.0F) * 2.0F);
                // HACK for creative mode: but get annoyed at what's causing it.
                if (damageSource.getEntity() instanceof EntityPlayer) {
                    this.entityToAttack = damageSource.getEntity();
                }
            }

            return false;
        }

        // never attack another lich?
        // TODO: this could better check who is actually attacking against the masterLich variable thing
        if (super.attackEntityFrom(damageSource, damage)) {
            if (entityToAttack instanceof EntityTFLich) {
                this.entityToAttack = prevTarget;
            }

            // if we were attacked successfully during phase 1 or 2, teleport
            // during phase 3, 1 in 4 chance of teleport
            if (this.getPhase() < 3 || rand.nextInt(4) == 0) {
                this.teleportToSightOfEntity(this.entityToAttack);
            }

            return true;
        } else {
            return false;
        }
    }

    // /**
    // * Another method to stop the shadow clones from being attacked
    // */
    // @Override
    // public boolean canAttackWithItem() {
    // if (isShadowClone()) {
    // return false;
    // }
    // else {
    // return super.canAttackWithItem();
    // }
    // }

    /**
     * Attack!
     */
    @Override
    protected void attackEntity(Entity targetedEntity, float f) {
        if (isShadowClone() && (masterLich == null || !masterLich.isEntityAlive())) return;
        if (!this.worldObj.isRemote && !isShadowClone() && attackTime % 15 == 0) {
            popNearbyMob();
        }

        if (getPhase() == 1) {
            if (attackTime == 60 && !worldObj.isRemote) {

                teleportToSightOfEntity(targetedEntity);

                if (!isShadowClone()) {
                    // if we are the master, check for clones
                    checkAndSpawnClones(targetedEntity);
                }
            }

            if (canEntityBeSeen(targetedEntity) && attackTime == 0 && f < 20F) {
                if (this.getNextAttackType() == 0) {
                    // if not, and we can see the target, launch a bolt
                    launchBoltAt(targetedEntity);
                } else {
                    launchBombAt(targetedEntity);
                }

                // decide next attack type
                if (rand.nextInt(3) > 0) {
                    this.setNextAttackType(0);
                } else {
                    this.setNextAttackType(1);
                }
                attackTime = 100;

            }
            // do not chase the player
            hasAttacked = true;
        }
        if (getPhase() == 2 && !isShadowClone()) {
            despawnClones();

            // spawn minions every so often
            if (attackTime % 15 == 0) {
                // spawn minion
                checkAndSpawnMinions(targetedEntity);
            }

            if (attackTime == 0) {
                // if we're in melee, attack
                if (f < 2.0F) {
                    // melee attack
                    this.attackEntityAsMob(targetedEntity);
                    attackTime = 20;
                } else if (f < 20F && canEntityBeSeen(targetedEntity)) {
                    // if not, and we can see the target, launch a bolt
                    if (this.getNextAttackType() == 0) {
                        // if not, and we can see the target, launch a bolt
                        launchBoltAt(targetedEntity);
                    } else {
                        launchBombAt(targetedEntity);
                    }

                    // decide next attack type
                    if (rand.nextInt(2) > 0) {
                        this.setNextAttackType(0);
                    } else {
                        this.setNextAttackType(1);
                    }
                    attackTime = 60;
                } else {
                    // if not, teleport around
                    teleportToSightOfEntity(targetedEntity);
                    attackTime = 20;

                }
            }
            // do not chase
            hasAttacked = true;

        }
        if (getPhase() == 3) {
            // melee!
            if (this.attackTime <= 0 && f < 2.0F
                    && targetedEntity.boundingBox.maxY > this.boundingBox.minY
                    && targetedEntity.boundingBox.minY < this.boundingBox.maxY) {
                this.attackTime = 20;
                this.attackEntityAsMob(targetedEntity);
                hasAttacked = true;
            }
        }

    }

    /**
     * Fires a lich bolt at the target
     *
     * @param targetedEntity
     */
    protected void launchBoltAt(Entity targetedEntity) {
        float bodyFacingAngle = ((renderYawOffset * 3.141593F) / 180F);
        double sx = posX + (MathHelper.cos(bodyFacingAngle) * 0.65);
        double sy = posY + (height * 0.82);
        double sz = posZ + (MathHelper.sin(bodyFacingAngle) * 0.65);

        double tx = targetedEntity.posX - sx;
        double ty = (targetedEntity.boundingBox.minY + (double) (targetedEntity.height / 2.0F))
                - (posY + height / 2.0F);
        double tz = targetedEntity.posZ - sz;

        worldObj.playSoundAtEntity(
                this,
                "mob.ghast.fireball",
                getSoundVolume(),
                (rand.nextFloat() - rand.nextFloat()) * 0.2F + 1.0F);
        EntityTFLichBolt projectile = new EntityTFLichBolt(worldObj, this);
        projectile.setThrowableHeading(tx, ty, tz, projectile.func_70182_d(), 1.0F);

        projectile.setLocationAndAngles(sx, sy, sz, rotationYaw, rotationPitch);

        worldObj.spawnEntityInWorld(projectile);
    }

    /**
     * Fires a lich bomb at the target
     *
     * @param targetedEntity
     */
    protected void launchBombAt(Entity targetedEntity) {
        float bodyFacingAngle = ((renderYawOffset * 3.141593F) / 180F);
        double sx = posX + (MathHelper.cos(bodyFacingAngle) * 0.65);
        double sy = posY + (height * 0.82);
        double sz = posZ + (MathHelper.sin(bodyFacingAngle) * 0.65);

        double tx = targetedEntity.posX - sx;
        double ty = (targetedEntity.boundingBox.minY + (double) (targetedEntity.height / 2.0F))
                - (posY + height / 2.0F);
        double tz = targetedEntity.posZ - sz;

        worldObj.playSoundAtEntity(
                this,
                "mob.ghast.fireball",
                getSoundVolume(),
                (rand.nextFloat() - rand.nextFloat()) * 0.2F + 1.0F);
        EntityTFLichBomb projectile = new EntityTFLichBomb(worldObj, this);
        projectile.setThrowableHeading(tx, ty, tz, projectile.func_40077_c(), 1.0F);

        projectile.setLocationAndAngles(sx, sy, sz, rotationYaw, rotationPitch);

        worldObj.spawnEntityInWorld(projectile);
    }

    /**
     * Check the surrounding area for weaker monsters, and if we find any, magically destroy them.
     */
    protected void popNearbyMob() {
        List<Entity> nearbyMobs = worldObj.getEntitiesWithinAABBExcludingEntity(
                this,
                AxisAlignedBB.getBoundingBox(posX, posY, posZ, posX + 1, posY + 1, posZ + 1)
                        .expand(32.0D, 16.0D, 32.0D));

        for (Entity entity : nearbyMobs) {
            if (entity instanceof EntityLiving mob && canPop(entity) && canEntityBeSeen(entity)) {

                if (!worldObj.isRemote) {
                    mob.setDead();

                    mob.spawnExplosionParticle();

                    // play death sound
                    // worldObj.playSoundAtEntity(mob, mob.getDeathSound(), mob.getSoundVolume(), (rand.nextFloat() -
                    // rand.nextFloat()) * 0.2F + 1.0F);
                }

                // make trail so it's clear that we did it
                makeRedMagicTrail(
                        mob.posX,
                        mob.posY + mob.height / 2.0,
                        mob.posZ,
                        this.posX,
                        this.posY + this.height / 2.0,
                        this.posZ);

                // one per cycle, please
                break;
            }
        }

    }

    /**
     * Can we pop the nearby thing?
     */
    @SuppressWarnings("rawtypes")
    protected boolean canPop(Entity nearby) {
        Class[] poppable = { EntitySkeleton.class, EntityZombie.class, EntityEnderman.class, EntitySpider.class,
                EntityCreeper.class, EntityTFSwarmSpider.class };

        for (Class pop : poppable) {
            if (nearby.getClass() == pop) {
                return true;
            }
        }
        return false;
    }

    /**
     * Look and see if there are enough clones in the surrounding area. If there are not, spawn one.
     *
     * @param targetedEntity
     */
    protected void checkAndSpawnClones(Entity targetedEntity) {
        // if not, spawn one!
        if (countMyClones() < EntityTFLich.MAX_SHADOW_CLONES) {
            spawnShadowClone(targetedEntity);
        }
    }

    protected int countMyClones() {
        // check if there are enough clones. we check a 32x16x32 area
        List<EntityTFLich> nearbyLiches = worldObj.getEntitiesWithinAABB(
                EntityTFLich.class,
                AxisAlignedBB.getBoundingBox(posX, posY, posZ, posX + 1, posY + 1, posZ + 1)
                        .expand(32.0D, 16.0D, 32.0D));
        int count = 0;

        for (EntityTFLich nearbyLich : nearbyLiches) {
            if (nearbyLich.isShadowClone() && nearbyLich.isEntityAlive() && nearbyLich.isOwnedBy(this)) {
                count++;
            }
        }

        return count;
    }

    public boolean wantsNewClone(EntityTFLich clone) {
        return clone.isShadowClone() && countMyClones() < EntityTFLich.MAX_SHADOW_CLONES;
    }

    protected void spawnShadowClone(Entity targetedEntity) {
        // System.out.println("Lich is making a shadow clone!");

        // find a good spot
        Vec3 cloneSpot = findVecInLOSOf(targetedEntity);

        if (cloneSpot == null || this.worldObj.isRemote) {
            return;
        }
        // put a clone there
        EntityTFLich newClone = new EntityTFLich(worldObj, this);
        newClone.setPosition(cloneSpot.xCoord, cloneSpot.yCoord, cloneSpot.zCoord);
        if (!worldObj.spawnEntityInWorld(newClone)) return;

        newClone.entityToAttack = targetedEntity;
        newClone.attackTime = 60 + rand.nextInt(3) - rand.nextInt(3);

        // make sparkles leading to it
        makeTeleportTrail(posX, posY, posZ, cloneSpot.xCoord, cloneSpot.yCoord, cloneSpot.zCoord);
    }

    /**
     * Despawn neaby clones
     */
    protected void despawnClones() {
        List<EntityTFLich> nearbyLiches = worldObj.getEntitiesWithinAABB(
                EntityTFLich.class,
                AxisAlignedBB.getBoundingBox(posX, posY, posZ, posX + 1, posY + 1, posZ + 1)
                        .expand(32.0D, 16.0D, 32.0D));

        for (EntityTFLich nearbyLich : nearbyLiches) {
            if (nearbyLich.isShadowClone() && nearbyLich.isEntityAlive() && nearbyLich.isOwnedBy(this)) {
                nearbyLich.setDead();
            }
        }
    }

    protected void checkAndSpawnMinions(Entity targetedEntity) {
        if (!worldObj.isRemote && this.getMinionsToSummon() > 0) {
            int minions = countMyMinions();

            // if not, spawn one!
            if (minions < EntityTFLich.MAX_ACTIVE_MINIONS) {
                spawnMinionAt((EntityLivingBase) targetedEntity);
            }
        }
        // if there's no minions left to summon, we should move into phase 3 naturally
    }

    protected int countMyMinions() {
        // check if there are enough clones. we check a 32x16x32 area
        List<EntityTFLichMinion> nearbyMinons = worldObj.getEntitiesWithinAABB(
                EntityTFLichMinion.class,
                AxisAlignedBB.getBoundingBox(posX, posY, posZ, posX + 1, posY + 1, posZ + 1)
                        .expand(32.0D, 16.0D, 32.0D));
        int count = 0;

        for (EntityTFLichMinion nearbyMinon : nearbyMinons) {
            if (nearbyMinon.isEntityAlive() && nearbyMinon.isOwnedBy(this)) {
                count++;
            }
        }

        return count;
    }

    protected void spawnMinionAt(EntityLivingBase targetedEntity) {

        if (worldObj.isRemote || getMinionsToSummon() <= 0) {
            return;
        }

        // find a good spot
        Vec3 minionSpot = findVecInLOSOf(targetedEntity);

        if (minionSpot == null) {
            recordFailedMinionSpawn();
            return;
        }
        // put a minion there
        EntityTFLichMinion minion = new EntityTFLichMinion(worldObj, this);
        minion.setPosition(minionSpot.xCoord, minionSpot.yCoord, minionSpot.zCoord);
        // minion.initCreature();
        if (!worldObj.spawnEntityInWorld(minion)) {
            recordFailedMinionSpawn();
            return;
        }
        failedMinionSpawnAttempts = 0;
        this.setMinionsToSummon(this.getMinionsToSummon() - 1);
        minion.setAttackTarget(targetedEntity);

        minion.spawnExplosionParticle();
        this.worldObj.playSoundAtEntity(
                minion,
                "random.pop",
                1.0F,
                ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.7F + 1.0F) * 2.0F);

        // make sparkles leading to it
        makeBlackMagicTrail(
                posX,
                posY + this.getEyeHeight(),
                posZ,
                minionSpot.xCoord,
                minionSpot.yCoord + minion.height / 2.0,
                minionSpot.zCoord);
    }

    private void recordFailedMinionSpawn() {
        // skip this after many failures so the boss can still reach its melee phase
        if (++failedMinionSpawnAttempts >= MAX_MINION_SPAWN_ATTEMPTS) {
            failedMinionSpawnAttempts = 0;
            setMinionsToSummon(getMinionsToSummon() - 1);
        }
    }

    public boolean wantsNewMinion(EntityTFLichMinion minion) {
        return countMyMinions() < EntityTFLich.MAX_ACTIVE_MINIONS;
    }

    /**
     * A method on the clones that despawns this clone if we are too far from the master
     */
    protected void checkForMaster() {
        if (masterLich == null) {
            if (masterSearchTicks++ % 10 == 0) findNewMaster();

            if (!worldObj.isRemote && masterLich == null && masterSearchTicks >= 100) {
                setDead();
            }
        } else if (!worldObj.isRemote && (!masterLich.isEntityAlive() || masterLich.getPhase() != 1)) {
            setDead();
        }
    }

    /**
     * Find a new master for this clone
     */
    boolean isOwnedBy(EntityTFLich lich) {
        return masterLich == lich || masterId != null && masterId.equals(lich.getUniqueID());
    }

    private void writeMasterId(NBTTagCompound tag) {
        if (masterId != null) {
            tag.setLong("LichMasterMost", masterId.getMostSignificantBits());
            tag.setLong("LichMasterLeast", masterId.getLeastSignificantBits());
        }
    }

    private void readMasterId(NBTTagCompound tag) {
        if (tag.hasKey("LichMasterMost", 99) && tag.hasKey("LichMasterLeast", 99)) {
            masterId = new UUID(tag.getLong("LichMasterMost"), tag.getLong("LichMasterLeast"));
        }
    }

    private void findNewMaster() {
        List<EntityTFLich> nearbyLiches = worldObj.getEntitiesWithinAABB(
                EntityTFLich.class,
                AxisAlignedBB.getBoundingBox(posX, posY, posZ, posX + 1, posY + 1, posZ + 1)
                        .expand(32.0D, 16.0D, 32.0D));

        for (EntityTFLich nearbyLich : nearbyLiches) {
            if (nearbyLich.isEntityAlive() && !nearbyLich.isShadowClone()
                    && (masterId != null ? masterId.equals(nearbyLich.getUniqueID())
                            : nearbyLich.wantsNewClone(this))) {
                this.masterLich = nearbyLich;
                this.masterId = nearbyLich.getUniqueID();

                // animate our new linkage!
                makeTeleportTrail(posX, posY, posZ, nearbyLich.posX, nearbyLich.posY, nearbyLich.posZ);
                // become angry at our masters target
                if (!worldObj.isRemote) {
                    setAttackTarget(masterLich.getAttackTarget());
                }

                // quit looking
                break;
            }
        }
    }

    /**
     * Teleports to within line of sight of (but not necessarily in view of) the target
     */
    protected void teleportToSightOfEntity(Entity entity) {
        Vec3 dest = findVecInLOSOf(entity);
        double srcX = posX;
        double srcY = posY;
        double srcZ = posZ;

        if (dest != null && !this.worldObj.isRemote) {
            teleportToNoChecks(dest.xCoord, dest.yCoord, dest.zCoord);
            faceEntity(entity, 100F, 100F);
            this.renderYawOffset = this.rotationYaw;

            if (!this.canEntityBeSeen(entity)) {
                // um teleport mishap, return to start
                // System.out.println("Teleport fail!!!");
                teleportToNoChecks(srcX, srcY, srcZ);

            }
        }
    }

    /**
     * Returns coords that would be good to teleport to.
     *
     * Returns null if we can't find anything
     */
    protected Vec3 findVecInLOSOf(Entity targetEntity) {
        if (targetEntity == null || !targetEntity.isEntityAlive()) {
            return null;
        }

        // every candidate must pass all checks, dont return the rejected location
        for (int attempt = 0; attempt < 100; attempt++) {
            double tx = targetEntity.posX + rand.nextGaussian() * 16.0D;
            double ty = targetEntity.posY + rand.nextGaussian() * 8.0D;
            double tz = targetEntity.posZ + rand.nextGaussian() * 16.0D;
            int bx = MathHelper.floor_double(tx);
            int by = MathHelper.floor_double(ty);
            int bz = MathHelper.floor_double(tz);

            if (by <= 1 || !worldObj.blockExists(bx, by, bz)) {
                continue;
            }
            // a bounded vertical search avoids scanning below the world or loading chunks
            while (by > 1 && !worldObj.getBlock(bx, by - 1, bz).getMaterial().isSolid()) {
                --by;
            }
            if (by <= 1) {
                continue;
            }
            ty = by;

            float halfWidth = this.width / 2.0F;
            AxisAlignedBB destination = AxisAlignedBB.getBoundingBox(
                    tx - halfWidth,
                    ty - yOffset + ySize,
                    tz - halfWidth,
                    tx + halfWidth,
                    ty - yOffset + ySize + height,
                    tz + halfWidth);
            if (!worldObj.getCollidingBoundingBoxes(this, destination).isEmpty() || worldObj.isAnyLiquid(destination)
                    || !canEntitySee(targetEntity, tx, ty, tz)) {
                continue;
            }
            return Vec3.createVectorHelper(tx, ty, tz);
        }
        return null;
    }

    /**
     * Can the specified entity see the specified location?
     */
    protected boolean canEntitySee(Entity entity, double dx, double dy, double dz) {
        return worldObj.rayTraceBlocks(
                Vec3.createVectorHelper(entity.posX, entity.posY + (double) entity.getEyeHeight(), entity.posZ),
                Vec3.createVectorHelper(dx, dy, dz)) == null;

    }

    /**
     * Does not check that the teleport destination is valid, we just go there
     */
    protected boolean teleportToNoChecks(double destX, double destY, double destZ) {
        // save original position
        double srcX = posX;
        double srcY = posY;
        double srcZ = posZ;

        // change position
        setPosition(destX, destY, destZ);

        makeTeleportTrail(srcX, srcY, srcZ, destX, destY, destZ);

        worldObj.playSoundEffect(srcX, srcY, srcZ, "mob.endermen.portal", 1.0F, 1.0F);
        worldObj.playSoundAtEntity(this, "mob.endermen.portal", 1.0F, 1.0F);

        // sometimes we need to do this
        this.isJumping = false;

        return true;
    }

    /**
     * Make a trail of particles from one point to another
     */
    protected void makeTeleportTrail(double srcX, double srcY, double srcZ, double destX, double destY, double destZ) {
        // make particle trail
        int particles = 128;
        for (int i = 0; i < particles; i++) {
            double trailFactor = i / (particles - 1.0D);
            float f = (rand.nextFloat() - 0.5F) * 0.2F;
            float f1 = (rand.nextFloat() - 0.5F) * 0.2F;
            float f2 = (rand.nextFloat() - 0.5F) * 0.2F;
            double tx = srcX + (destX - srcX) * trailFactor + (rand.nextDouble() - 0.5D) * width * 2D;
            double ty = srcY + (destY - srcY) * trailFactor + rand.nextDouble() * height;
            double tz = srcZ + (destZ - srcZ) * trailFactor + (rand.nextDouble() - 0.5D) * width * 2D;
            worldObj.spawnParticle("spell", tx, ty, tz, f, f1, f2);
        }
    }

    /**
     * Make a trail of particles from one point to another
     */
    protected void makeRedMagicTrail(double srcX, double srcY, double srcZ, double destX, double destY, double destZ) {
        // make particle trail
        int particles = 32;
        for (int i = 0; i < particles; i++) {
            double trailFactor = i / (particles - 1.0D);
            float f = 1.0F;
            float f1 = 0.5F;
            float f2 = 0.5F;
            double tx = srcX + (destX - srcX) * trailFactor + rand.nextGaussian() * 0.005;
            double ty = srcY + (destY - srcY) * trailFactor + rand.nextGaussian() * 0.005;
            double tz = srcZ + (destZ - srcZ) * trailFactor + rand.nextGaussian() * 0.005;
            worldObj.spawnParticle("mobSpell", tx, ty, tz, f, f1, f2);
        }
    }

    /**
     * Make a trail of particles from one point to another
     */
    protected void makeBlackMagicTrail(double srcX, double srcY, double srcZ, double destX, double destY,
            double destZ) {
        // make particle trail
        int particles = 32;
        for (int i = 0; i < particles; i++) {
            double trailFactor = i / (particles - 1.0D);
            float f = 0.2F;
            float f1 = 0.2F;
            float f2 = 0.2F;
            double tx = srcX + (destX - srcX) * trailFactor + rand.nextGaussian() * 0.005;
            double ty = srcY + (destY - srcY) * trailFactor + rand.nextGaussian() * 0.005;
            double tz = srcZ + (destZ - srcZ) * trailFactor + rand.nextGaussian() * 0.005;
            worldObj.spawnParticle("mobSpell", tx, ty, tz, f, f1, f2);
        }
    }

    /**
     * @return Is this lich a shadow clone or the real one?
     */
    public boolean isShadowClone() {
        return (this.dataWatcher.getWatchableObjectByte(DATA_ISCLONE) & 2) != 0;
    }

    /**
     * sets Is this lich a shadow clone or the real one?
     */
    public void setShadowClone(boolean par1) {
        byte var2 = this.dataWatcher.getWatchableObjectByte(DATA_ISCLONE);

        if (par1) {
            this.dataWatcher.updateObject(DATA_ISCLONE, (byte) (var2 | 2));
        } else {
            this.dataWatcher.updateObject(DATA_ISCLONE, (byte) (var2 & -3));
        }
    }

    public byte getShieldStrength() {
        return this.dataWatcher.getWatchableObjectByte(DATA_SHIELDSTRENGTH);
    }

    public void setShieldStrength(int shieldStrength) {
        this.dataWatcher.updateObject(DATA_SHIELDSTRENGTH, (byte) shieldStrength);
    }

    public byte getMinionsToSummon() {
        return this.dataWatcher.getWatchableObjectByte(DATA_MINIONSLEFT);
    }

    public void setMinionsToSummon(int minionsToSummon) {
        this.dataWatcher.updateObject(DATA_MINIONSLEFT, (byte) minionsToSummon);
    }

    public byte getNextAttackType() {
        return this.dataWatcher.getWatchableObjectByte(DATA_ATTACKTYPE);
    }

    public void setNextAttackType(int attackType) {
        this.dataWatcher.updateObject(DATA_ATTACKTYPE, (byte) attackType);
    }

    /**
     * Returns the sound this mob makes while it's alive.
     */
    @Override
    protected String getLivingSound() {
        return "mob.blaze.breathe";
    }

    /**
     * Basically a public getter for living sounds
     */
    public String getTrophySound() {
        return this.getLivingSound();
    }

    /**
     * Returns the sound this mob makes when it is hurt.
     */
    @Override
    protected String getHurtSound() {
        return "mob.blaze.hit";
    }

    /**
     * Returns the sound this mob makes on death.
     */
    @Override
    protected String getDeathSound() {
        return "mob.blaze.death";
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound nbttagcompound) {
        super.writeEntityToNBT(nbttagcompound);
        ChunkCoordinates home = this.getHomePosition();
        nbttagcompound.setTag("Home", newDoubleNBTList(home.posX, home.posY, home.posZ));
        nbttagcompound.setBoolean("HasHome", this.hasHome());
        nbttagcompound.setInteger("TFHomeRadius", (int) this.func_110174_bM());
        nbttagcompound.setBoolean("ShadowClone", isShadowClone());
        writeMasterId(nbttagcompound);
        nbttagcompound.setByte("ShieldStrength", getShieldStrength());
        nbttagcompound.setByte("MinionsToSummon", getMinionsToSummon());
        nbttagcompound.setInteger("FailedMinionSpawnAttempts", failedMinionSpawnAttempts);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound nbttagcompound) {
        super.readEntityFromNBT(nbttagcompound);
        if (nbttagcompound.hasKey("Home", 9)) {
            NBTTagList nbttaglist = nbttagcompound.getTagList("Home", 6);
            int hx = (int) nbttaglist.func_150309_d(0);
            int hy = (int) nbttaglist.func_150309_d(1);
            int hz = (int) nbttaglist.func_150309_d(2);
            this.setHomeArea(
                    hx,
                    hy,
                    hz,
                    nbttagcompound.hasKey("TFHomeRadius", 99) ? nbttagcompound.getInteger("TFHomeRadius") : 46);
        }
        if (!nbttagcompound.getBoolean("HasHome")) {
            this.detachHome();
        }
        setShadowClone(nbttagcompound.getBoolean("ShadowClone"));
        readMasterId(nbttagcompound);
        setShieldStrength(nbttagcompound.getByte("ShieldStrength"));
        setMinionsToSummon(nbttagcompound.getByte("MinionsToSummon"));
        failedMinionSpawnAttempts = getMinionsToSummon() > 0 ? MathHelper
                .clamp_int(nbttagcompound.getInteger("FailedMinionSpawnAttempts"), 0, MAX_MINION_SPAWN_ATTEMPTS - 1)
                : 0;
    }

    /**
     * Trigger achievement when killed
     */
    @Override
    public void onDeath(DamageSource par1DamageSource) {
        super.onDeath(par1DamageSource);
        if (par1DamageSource.getEntity() instanceof EntityPlayer
                && ((EntityPlayer) par1DamageSource.getEntity()).dimension == TwilightForestMod.dimensionID) {
            ((EntityPlayer) par1DamageSource.getEntity()).triggerAchievement(TFAchievementPage.twilightHunter);
            ((EntityPlayer) par1DamageSource.getEntity()).triggerAchievement(TFAchievementPage.twilightKillLich);

        }

        // mark the tower as defeated
        if (!worldObj.isRemote && !this.isShadowClone()) {
            int dx = MathHelper.floor_double(this.posX);
            int dy = MathHelper.floor_double(this.posY);
            int dz = MathHelper.floor_double(this.posZ);

            if (worldObj.provider instanceof WorldProviderTwilightForest) {
                ChunkProviderTwilightForest chunkProvider = ((WorldProviderTwilightForest) worldObj.provider)
                        .getChunkProvider();
                TFFeature nearbyFeature = ((TFWorldChunkManager) worldObj.provider.worldChunkMgr)
                        .getFeatureAt(dx, dz, worldObj);

                if (nearbyFeature == TFFeature.lichTower) {
                    chunkProvider.setStructureConquered(dx, dy, dz, true);
                }
            }
        }
    }

    // @Override
    // public int getBossHealth() {
    // return this.dataWatcher.getWatchableObjectInt(EntityTFLich.DATA_BOSSHEALTH);
    // }

    /**
     * Get this Entity's EnumCreatureAttribute
     */
    @Override
    public EnumCreatureAttribute getCreatureAttribute() {
        return EnumCreatureAttribute.UNDEAD;
    }
}
