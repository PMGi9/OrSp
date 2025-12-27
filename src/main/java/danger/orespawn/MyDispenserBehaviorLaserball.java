package danger.orespawn;

import danger.orespawn.LaserBall;
import net.minecraft.dispenser.BehaviorProjectileDispense;
import net.minecraft.dispenser.IPosition;
import net.minecraft.entity.IProjectile;
import net.minecraft.world.World;

final class MyDispenserBehaviorLaserball
extends BehaviorProjectileDispense {
    MyDispenserBehaviorLaserball() {
    }

    protected IProjectile getProjectileEntity(World par1World, IPosition par2IPosition) {
        LaserBall entityarrow = new LaserBall(par1World, par2IPosition.getX(), par2IPosition.getY(), par2IPosition.getZ());
        return entityarrow;
    }
}

