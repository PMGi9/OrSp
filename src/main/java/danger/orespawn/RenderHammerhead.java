package danger.orespawn;

import danger.orespawn.Hammerhead;
import danger.orespawn.ModelHammerhead;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderHammerhead
extends RenderLiving {
    protected ModelHammerhead model = (ModelHammerhead)this.mainModel;
    private float scale = 1.0f;
    private static final ResourceLocation texture = new ResourceLocation("orespawn", "Hammerheadtexture.png");

    public RenderHammerhead(ModelHammerhead par1ModelBase, float par2, float par3) {
        super((ModelBase)par1ModelBase, par2 * par3);
        this.scale = par3;
    }

    public void renderHammerhead(Hammerhead par1EntityHammerhead, double par2, double par4, double par6, float par8, float par9) {
        super.doRender((EntityLiving)par1EntityHammerhead, par2, par4, par6, par8, par9);
    }

    public void doRender(EntityLiving par1EntityLiving, double par2, double par4, double par6, float par8, float par9) {
        this.renderHammerhead((Hammerhead)par1EntityLiving, par2, par4, par6, par8, par9);
    }

    public void doRender(Entity par1Entity, double par2, double par4, double par6, float par8, float par9) {
        this.renderHammerhead((Hammerhead)par1Entity, par2, par4, par6, par8, par9);
    }

    protected void preRenderScale(Hammerhead par1Entity, float par2) {
        GL11.glScalef((float)this.scale, (float)this.scale, (float)this.scale);
    }

    protected void preRenderCallback(EntityLivingBase par1EntityLiving, float par2) {
        this.preRenderScale((Hammerhead)par1EntityLiving, par2);
    }

    protected ResourceLocation getEntityTexture(Entity entity) {
        return texture;
    }
}

