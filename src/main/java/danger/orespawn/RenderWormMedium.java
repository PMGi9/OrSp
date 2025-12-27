package danger.orespawn;

import danger.orespawn.ModelWormMedium;
import danger.orespawn.WormMedium;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderWormMedium
extends RenderLiving {
    protected ModelWormMedium model = (ModelWormMedium)this.mainModel;
    private float scale = 1.0f;
    private static final ResourceLocation texture = new ResourceLocation("orespawn", "WormMediumtexture.png");

    public RenderWormMedium(ModelWormMedium par1ModelBase, float par2, float par3) {
        super((ModelBase)par1ModelBase, par2 * par3);
        this.scale = par3;
    }

    public void renderWormMedium(WormMedium par1WormMedium, double par2, double par4, double par6, float par8, float par9) {
        super.doRender((EntityLiving)par1WormMedium, par2, par4, par6, par8, par9);
    }

    public void doRender(EntityLiving par1EntityLiving, double par2, double par4, double par6, float par8, float par9) {
        this.renderWormMedium((WormMedium)par1EntityLiving, par2, par4, par6, par8, par9);
    }

    public void doRender(Entity par1Entity, double par2, double par4, double par6, float par8, float par9) {
        this.renderWormMedium((WormMedium)par1Entity, par2, par4, par6, par8, par9);
    }

    protected void preRenderScale(WormMedium par1Entity, float par2) {
        GL11.glScalef((float)this.scale, (float)this.scale, (float)this.scale);
    }

    protected void preRenderCallback(EntityLivingBase par1EntityLiving, float par2) {
        this.preRenderScale((WormMedium)par1EntityLiving, par2);
    }

    protected ResourceLocation getEntityTexture(Entity entity) {
        return texture;
    }
}

