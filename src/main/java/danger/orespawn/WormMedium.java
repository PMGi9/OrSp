package danger.orespawn;

import danger.orespawn.OreSpawnMain;
import danger.orespawn.WormSmall;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;

public class WormMedium
extends EntityMob {
    public int upcount = 0;
    public int downcount = 0;

    public WormMedium(World par1World) {
        super(par1World);
        this.setSize(0.5f, 2.0f);
        this.getNavigator().setAvoidsWater(true);
        this.experienceValue = 0;
        this.noClip = true;
    }

    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue((double)this.mygetMaxHealth());
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue((double)0.1f);
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue((double)OreSpawnMain.WormMedium_stats.attack);
    }

    protected void entityInit() {
        super.entityInit();
    }

    protected boolean canDespawn() {
        return false;
    }

    protected float getSoundVolume() {
        return 0.5f;
    }

    protected float getSoundPitch() {
        return 1.5f;
    }

    protected String getLivingSound() {
        return null;
    }

    protected String getHurtSound() {
        return "orespawn:little_splat";
    }

    protected String getDeathSound() {
        return "orespawn:big_splat";
    }

    public boolean canBePushed() {
        return true;
    }

    protected void collideWithEntity(Entity par1Entity) {
    }

    protected void collideWithNearbyEntities() {
    }

    public int mygetMaxHealth() {
        return OreSpawnMain.WormMedium_stats.health;
    }

    protected boolean isAIEnabled() {
        return true;
    }

    public void onLivingUpdate() {
        Block bid = Blocks.air;
        EntityPlayer target = null;
        WormSmall worms = null;
        super.onLivingUpdate();
        if (this.worldObj.isRemote) {
            return;
        }
        worms = (WormSmall)this.worldObj.findNearestEntityWithinAABB(WormSmall.class, this.boundingBox.expand(8.0, 8.0, 8.0), (Entity)this);
        if (worms == null) {
            target = (EntityPlayer)this.worldObj.findNearestEntityWithinAABB(EntityPlayer.class, this.boundingBox.expand(8.0, 8.0, 8.0), (Entity)this);
        }
        if (worms == null && target != null || OreSpawnMain.PlayNicely != 0) {
            if (this.upcount > 0) {
                --this.upcount;
                if (this.upcount == 0) {
                    this.downcount = 100 + this.worldObj.rand.nextInt(150);
                }
                if (target != null) {
                    this.pointAtEntity((EntityLivingBase)target);
                }
                if ((bid = this.worldObj.getBlock((int)this.posX, (int)(this.posY + 0.25), (int)this.posZ)) == Blocks.tallgrass) {
                    bid = Blocks.air;
                }
                if (bid != Blocks.air) {
                    if (bid != Blocks.grass && bid != Blocks.dirt && bid != Blocks.stone) {
                        this.setDead();
                    }
                    this.motionY += (double)0.2f;
                    this.posY += (double)0.1f;
                }
            } else {
                if (this.downcount > 0) {
                    --this.downcount;
                } else {
                    this.upcount = 25 + this.worldObj.rand.nextInt(75);
                }
                bid = this.worldObj.getBlock((int)this.posX, (int)this.posY + 3, (int)this.posZ);
                if (bid == Blocks.tallgrass) {
                    bid = Blocks.air;
                }
                if (bid != Blocks.air) {
                    if (bid != Blocks.grass && bid != Blocks.dirt && bid != Blocks.stone) {
                        this.setDead();
                    }
                    this.motionY += (double)0.1f;
                    this.posY += (double)0.05f;
                }
            }
        } else {
            this.upcount = this.worldObj.rand.nextInt(50);
            this.downcount = 0;
            bid = this.worldObj.getBlock((int)this.posX, (int)this.posY + 3, (int)this.posZ);
            if (bid == Blocks.tallgrass) {
                bid = Blocks.air;
            }
            if (bid != Blocks.air) {
                if (bid != Blocks.grass && bid != Blocks.dirt && bid != Blocks.stone) {
                    this.setDead();
                }
                this.motionY += (double)0.1f;
                this.posY += (double)0.05f;
            }
        }
        this.motionY -= 0.01;
        this.motionX = 0.0;
        this.motionZ = 0.0;
        this.moveForward = 0.0f;
    }

    public void onUpdate() {
        if (this.isNoDespawnRequired()) {
            this.noClip = false;
        }
        super.onUpdate();
        this.motionY *= 0.65;
    }

    public void pointAtEntity(EntityLivingBase e) {
        float f2;
        double d1 = e.posX - this.posX;
        double d2 = e.posZ - this.posZ;
        float d = (float)Math.atan2(d2, d1);
        this.rotationYaw = this.rotationYawHead = (f2 = (float)((double)d * 180.0 / Math.PI) - 90.0f);
    }

    public int getTotalArmorValue() {
        return OreSpawnMain.WormMedium_stats.defense;
    }

    protected void updateAITasks() {
        int bid = 0;
        EntityPlayer target = null;
        WormSmall worms = null;
        if (this.isDead) {
            return;
        }
        super.updateAITasks();
        if (OreSpawnMain.PlayNicely != 0) {
            return;
        }
        worms = (WormSmall)this.worldObj.findNearestEntityWithinAABB(WormSmall.class, this.boundingBox.expand(8.0, 8.0, 8.0), (Entity)this);
        if (worms != null) {
            return;
        }
        target = (EntityPlayer)this.worldObj.findNearestEntityWithinAABB(EntityPlayer.class, this.boundingBox.expand(2.25, 8.0, 2.25), (Entity)this);
        if (target != null && target.capabilities.isCreativeMode) {
            target = null;
        }
        if (target != null) {
            this.pointAtEntity((EntityLivingBase)target);
            if (this.upcount > 0 && this.worldObj.rand.nextInt(15) == 1 && !target.capabilities.isCreativeMode) {
                super.attackEntityAsMob((Entity)target);
                if (this.worldObj.rand.nextInt(6) == 1) {
                    ItemStack boots = target.getEquipmentInSlot(1);
                    if (boots != null) {
                        target.setCurrentItemOrArmor(1, null);
                        bid = boots.getMaxDamage() - boots.getItemDamage();
                        bid = bid > 15 ? (bid /= 15) : 1;
                        boots.damageItem(bid, (EntityLivingBase)this);
                        EntityItem var3 = new EntityItem(this.worldObj, this.posX + (double)OreSpawnMain.OreSpawnRand.nextInt(5) - (double)OreSpawnMain.OreSpawnRand.nextInt(5), this.posY + 3.0, this.posZ + (double)OreSpawnMain.OreSpawnRand.nextInt(5) - (double)OreSpawnMain.OreSpawnRand.nextInt(5), boots);
                        this.worldObj.spawnEntityInWorld((Entity)var3);
                    } else {
                        boots = target.getEquipmentInSlot(2);
                        if (boots != null) {
                            target.setCurrentItemOrArmor(2, null);
                            bid = boots.getMaxDamage() - boots.getItemDamage();
                            bid = bid > 15 ? (bid /= 15) : 1;
                            boots.damageItem(bid, (EntityLivingBase)this);
                            EntityItem var3 = new EntityItem(this.worldObj, this.posX + (double)OreSpawnMain.OreSpawnRand.nextInt(5) - (double)OreSpawnMain.OreSpawnRand.nextInt(5), this.posY + 3.0, this.posZ + (double)OreSpawnMain.OreSpawnRand.nextInt(5) - (double)OreSpawnMain.OreSpawnRand.nextInt(5), boots);
                            this.worldObj.spawnEntityInWorld((Entity)var3);
                        }
                    }
                }
            }
        }
    }

    protected boolean func_70041_e_() {
        return false;
    }

    protected void fall(float par1) {
    }

    protected void updateFallState(double par1, boolean par3) {
    }

    public boolean doesEntityNotTriggerPressurePlate() {
        return true;
    }

    public boolean getCanSpawnHere() {
        return !this.worldObj.isDaytime();
    }

    public void initCreature() {
    }

    public boolean attackEntityFrom(DamageSource par1DamageSource, float par2) {
        boolean ret = false;
        if (par1DamageSource.getDamageType().equals("inWall")) {
            return ret;
        }
        ret = super.attackEntityFrom(par1DamageSource, par2);
        return ret;
    }

    protected Item getDropItem() {
        return Items.rotten_flesh;
    }

    private void dropItemRand(Item index, int par1) {
        EntityItem var3 = new EntityItem(this.worldObj, this.posX + (double)OreSpawnMain.OreSpawnRand.nextInt(3) - (double)OreSpawnMain.OreSpawnRand.nextInt(3), this.posY + 2.5 + (double)this.worldObj.rand.nextInt(3), this.posZ + (double)OreSpawnMain.OreSpawnRand.nextInt(3) - (double)OreSpawnMain.OreSpawnRand.nextInt(3), new ItemStack(index, par1, 0));
        this.worldObj.spawnEntityInWorld((Entity)var3);
    }

    protected void dropFewItems(boolean par1, int par2) {
        int var4;
        for (var4 = 0; var4 < 2; ++var4) {
            this.dropItemRand(Items.rotten_flesh, 1);
        }
        for (var4 = 0; var4 < 2; ++var4) {
            this.dropItemRand(Items.leather, 1);
        }
    }
}

