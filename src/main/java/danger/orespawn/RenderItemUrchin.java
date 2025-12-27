package danger.orespawn;

import danger.orespawn.Acid;
import danger.orespawn.BerthaHit;
import danger.orespawn.DeadIrukandji;
import danger.orespawn.IceBall;
import danger.orespawn.InkSack;
import danger.orespawn.LaserBall;
import danger.orespawn.RenderSpinner;
import danger.orespawn.SunspotUrchin;
import danger.orespawn.WaterBall;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.EntityThrowable;

public class RenderItemUrchin
extends RenderSpinner {
    @Override
    public void doRender(Entity par1Entity, double par2, double par4, double par6, float par8, float par9) {
        EntityThrowable var2;
        if (par1Entity instanceof BerthaHit) {
            return;
        }
        if (par1Entity instanceof SunspotUrchin) {
            SunspotUrchin urchin = (SunspotUrchin)par1Entity;
            this.spinItemIconIndex = urchin.getUrchinIndex();
        }
        if (par1Entity instanceof WaterBall) {
            WaterBall waterball = (WaterBall)par1Entity;
            this.spinItemIconIndex = waterball.getWaterBallIndex();
        }
        if (par1Entity instanceof InkSack) {
            InkSack inkSack = (InkSack)par1Entity;
            this.spinItemIconIndex = inkSack.getInkSackIndex();
        }
        if (par1Entity instanceof LaserBall) {
            LaserBall laserBall = (LaserBall)par1Entity;
            this.spinItemIconIndex = laserBall.getLaserBallIndex();
        }
        if (par1Entity instanceof IceBall) {
            IceBall iceball = (IceBall)par1Entity;
            this.spinItemIconIndex = iceball.getIceBallIndex();
        }
        if (par1Entity instanceof Acid) {
            Acid acid = (Acid)par1Entity;
            this.spinItemIconIndex = acid.getAcidIndex();
        }
        if (par1Entity instanceof DeadIrukandji) {
            DeadIrukandji dead = (DeadIrukandji)par1Entity;
            this.spinItemIconIndex = dead.getIrukandjiIndex();
        }
        super.doRender(par1Entity, par2, par4, par6, par8, par9);
    }
}

