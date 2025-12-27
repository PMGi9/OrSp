package danger.orespawn;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import danger.orespawn.Alien;
import danger.orespawn.Alosaurus;
import danger.orespawn.AntRobot;
import danger.orespawn.BandP;
import danger.orespawn.Basilisk;
import danger.orespawn.Boyfriend;
import danger.orespawn.CaterKiller;
import danger.orespawn.Cephadrome;
import danger.orespawn.Crab;
import danger.orespawn.Dragon;
import danger.orespawn.EmperorScorpion;
import danger.orespawn.GiantRobot;
import danger.orespawn.Girlfriend;
import danger.orespawn.Godzilla;
import danger.orespawn.Hammerhead;
import danger.orespawn.HerculesBeetle;
import danger.orespawn.Irukandji;
import danger.orespawn.Kraken;
import danger.orespawn.Kyuubi;
import danger.orespawn.Leon;
import danger.orespawn.Mantis;
import danger.orespawn.Molenoid;
import danger.orespawn.Mothra;
import danger.orespawn.Nastysaurus;
import danger.orespawn.OreSpawnMain;
import danger.orespawn.PitchBlack;
import danger.orespawn.Robot2;
import danger.orespawn.Robot4;
import danger.orespawn.SeaMonster;
import danger.orespawn.SeaViper;
import danger.orespawn.SpiderRobot;
import danger.orespawn.SpitBug;
import danger.orespawn.Spyro;
import danger.orespawn.TRex;
import danger.orespawn.TheKing;
import danger.orespawn.ThePrince;
import danger.orespawn.ThePrinceAdult;
import danger.orespawn.ThePrinceTeen;
import danger.orespawn.ThePrincess;
import danger.orespawn.TheQueen;
import danger.orespawn.Triffid;
import danger.orespawn.TrooperBug;
import danger.orespawn.Vortex;
import danger.orespawn.WaterDragon;
import danger.orespawn.WormLarge;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityClientPlayerMP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import org.lwjgl.opengl.GL11;

public class GirlfriendOverlayGui
    extends Gui {
    private Minecraft mc;
    private static final ResourceLocation texture = new ResourceLocation("orespawn", "girlfriendgui.png");

    public GirlfriendOverlayGui(Minecraft mc) {
        this.mc = mc;
    }

    @SubscribeEvent
    public void onRenderOverlay(RenderGameOverlayEvent event) {
        float myf;
        Object e;
        EntityTameable gf;
        if (event.isCancelable() || event.type != RenderGameOverlayEvent.ElementType.HOTBAR) {
            return;
        }
        int u = 0;
        int v = 0;
        String outstring = null;
        int color = 0xFF3434;
        FontRenderer fr = this.mc.fontRenderer;
        int barWidth = 182;
        int barHeight = 5;
        float gfHealth = 0.0f;
        Entity entity = null;
        EntityClientPlayerMP player = null;
        if (this.mc.gameSettings.hideGUI || this.mc.currentScreen != null) {
            return;
        }
        player = this.mc.thePlayer;
        if (player == null) {
            return;
        }
        OreSpawnMain.current_dimension = player.worldObj.provider.dimensionId;
        OreSpawnMain.FastGraphicsLeaves = this.mc.gameSettings.fancyGraphics ? 0 : 1;
        if (OreSpawnMain.GuiOverlayEnable == 0) {
            return;
        }
        entity = this.mc.pointedEntity;
        if (entity == null) {
            entity = OreSpawnMain.getPointedAtEntity((World)this.mc.theWorld, (EntityPlayer)player, 16.0);
            if (entity == null) {
                return;
            }
            if (!(entity instanceof EntityLivingBase)) {
                return;
            }
        }
        if (entity instanceof Girlfriend) {
            gf = null;
            gf = (Girlfriend)entity;
            if (!gf.func_152114_e((EntityLivingBase)player)) {
                return;
            }
            if (gf.riddenByEntity != null) {
                return;
            }
            if (gf.hasCustomNameTag()) {
                outstring = gf.getCustomNameTag();
            }
            if (outstring == null || outstring.equals("")) {
                outstring = "Girlfriend";
            }
            gfHealth = (float)gf.getHealth() / gf.getMaxHealth();
        }
        if (entity instanceof Boyfriend) {
            gf = null;
            gf = (Boyfriend)entity;
            if (!gf.func_152114_e((EntityLivingBase)player)) {
                return;
            }
            if (gf.riddenByEntity != null) {
                return;
            }
            if (gf.hasCustomNameTag()) {
                outstring = gf.getCustomNameTag();
            }
            if (outstring == null || outstring.equals("")) {
                outstring = "Boyfriend";
            }
            gfHealth = (float)gf.getHealth() / gf.getMaxHealth();
        }
        if (entity instanceof ThePrince) {
            gf = null;
            gf = (ThePrince)entity;
            if (!gf.func_152114_e((EntityLivingBase)player)) {
                return;
            }
            if (gf.hasCustomNameTag()) {
                outstring = gf.getCustomNameTag();
            }
            if (outstring == null || outstring.equals("")) {
                outstring = "The Toddler Prince";
            }
            gfHealth = gf.getHealth() / gf.getMaxHealth();
        }
        if (entity instanceof ThePrincess) {
            gf = null;
            gf = (ThePrincess)entity;
            if (!gf.func_152114_e((EntityLivingBase)player)) {
                return;
            }
            if (gf.hasCustomNameTag()) {
                outstring = gf.getCustomNameTag();
            }
            if (outstring == null || outstring.equals("")) {
                outstring = "The Toddler Princess";
            }
            gfHealth = gf.getHealth() / gf.getMaxHealth();
        }
        if (entity instanceof ThePrinceTeen) {
            gf = null;
            gf = (ThePrinceTeen)entity;
            ThePrinceTeen thePrinceTeen = (ThePrinceTeen)entity;
            if (!gf.func_152114_e((EntityLivingBase)player)) {
                return;
            }
            if (gf.hasCustomNameTag()) {
                outstring = gf.getCustomNameTag();
            }
            if (outstring == null || outstring.equals("")) {
                outstring = "The Young Prince";
            }
            if (thePrinceTeen.getActivity() != 0) {
                return;
            }
            gfHealth = gf.getHealth() / gf.getMaxHealth();
        }
        if (entity instanceof ThePrinceAdult) {
            gf = null;
            gf = (ThePrinceAdult)entity;
            ThePrinceAdult thePrinceAdult = (ThePrinceAdult)entity;
            if (!gf.func_152114_e((EntityLivingBase)player)) {
                return;
            }
            if (gf.hasCustomNameTag()) {
                outstring = gf.getCustomNameTag();
            }
            if (outstring == null || outstring.equals("")) {
                outstring = "The Young Adult Prince";
            }
            if (thePrinceAdult.getActivity() != 0) {
                return;
            }
            gfHealth = gf.getHealth() / gf.getMaxHealth();
        }
        if (entity instanceof Dragon) {
            Dragon df = null;
            df = (Dragon)entity;
            Dragon dragon = (Dragon)entity;
            if (df.hasCustomNameTag()) {
                outstring = df.getCustomNameTag();
            }
            if (outstring == null || outstring.equals("")) {
                outstring = "Dragon";
            }
            if (dragon.getActivity() != 0) {
                return;
            }
            gfHealth = (float)df.getHealth() / df.getMaxHealth();
        }
        if (entity instanceof EmperorScorpion) {
            EmperorScorpion emperor = (EmperorScorpion)entity;
            outstring = "Emperor Scorpion";
            gfHealth = (float)emperor.getHealth() / emperor.getMaxHealth();
        }
        if (entity instanceof Basilisk) {
            Basilisk basilisk = (Basilisk)entity;
            outstring = "Basilisk";
            gfHealth = (float)basilisk.getHealth() / basilisk.getMaxHealth();
        }
        if (entity instanceof Mothra) {
            Mothra mthra = (Mothra)entity;
            outstring = "Mothra!";
            gfHealth = (float)mthra.getHealth() / mthra.getMaxHealth();
        }
        if (entity instanceof Spyro) {
            Spyro spyro = (Spyro)entity;
            if (spyro.hasCustomNameTag()) {
                outstring = spyro.getCustomNameTag();
            }
            if (outstring == null || outstring.equals("")) {
                outstring = "Baby Dragon";
            }
            gfHealth = (float)spyro.getHealth() / spyro.getMaxHealth();
        }
        if (entity instanceof WormLarge) {
            WormLarge wormLarge = (WormLarge)entity;
            if (!wormLarge.noClip) {
                outstring = "Worm";
                gfHealth = wormLarge.getHealth() / wormLarge.getMaxHealth();
            }
        }
        if (entity instanceof Alien) {
            Alien alien = (Alien)entity;
            outstring = "Alien!";
            gfHealth = (float)alien.getHealth() / alien.getMaxHealth();
        }
        if (entity instanceof WaterDragon) {
            WaterDragon waterDragon = (WaterDragon)entity;
            if (waterDragon.hasCustomNameTag()) {
                outstring = waterDragon.getCustomNameTag();
            }
            if (outstring == null || outstring.equals("")) {
                outstring = "WaterDragon";
            }
            gfHealth = (float)waterDragon.getHealth() / waterDragon.getMaxHealth();
        }
        if (entity instanceof Kraken) {
            Kraken kraken = (Kraken)entity;
            outstring = "Kraken";
            gfHealth = (float)kraken.getHealth() / kraken.getMaxHealth();
        }
        if (entity instanceof Cephadrome) {
            Cephadrome cephadrome = (Cephadrome)entity;
            outstring = "Cephadrome";
            gfHealth = (float)cephadrome.getHealth() / cephadrome.getMaxHealth();
            if (cephadrome.getActivity() != 0) {
                return;
            }
        }
        if (entity instanceof TrooperBug) {
            TrooperBug trooperBug = (TrooperBug)entity;
            outstring = "Jumpy Bug";
            gfHealth = (float)trooperBug.getHealth() / trooperBug.getMaxHealth();
        }
        if (entity instanceof SpitBug) {
            SpitBug spitBug = (SpitBug)entity;
            outstring = "Spit Bug";
            gfHealth = spitBug.getHealth() / spitBug.getMaxHealth();
        }
        if (entity instanceof PitchBlack) {
            PitchBlack pitchBlack = (PitchBlack)entity;
            outstring = "Nightmare";
            gfHealth = pitchBlack.getHealth() / pitchBlack.getMaxHealth();
        }
        if (entity instanceof Alosaurus) {
            Alosaurus alosaurus = (Alosaurus)entity;
            outstring = "Alosaurus";
            gfHealth = alosaurus.getHealth() / alosaurus.getMaxHealth();
        }
        if (entity instanceof Nastysaurus) {
            Nastysaurus nastysaurus = (Nastysaurus)entity;
            outstring = "Nastysaurus";
            gfHealth = nastysaurus.getHealth() / nastysaurus.getMaxHealth();
        }
        if (entity instanceof TRex) {
            TRex trex = (TRex)entity;
            outstring = "T. Rex";
            gfHealth = trex.getHealth() / trex.getMaxHealth();
        }
        if (entity instanceof Kyuubi) {
            Kyuubi kuubi = (Kyuubi)entity;
            outstring = "Kyuubi";
            gfHealth = kuubi.getHealth() / kuubi.getMaxHealth();
        }
        if (entity instanceof Robot2) {
            Robot2 robot2 = (Robot2)entity;
            outstring = "Robo-Pounder";
            gfHealth = robot2.getHealth() / robot2.getMaxHealth();
        }
        if (entity instanceof Robot4) {
            e = (Robot4)entity;
            Robot4 robot4 = (Robot4)entity;
            outstring = "Robo-Warrior";
            gfHealth = (float)robot4.getHealth() / robot4.getMaxHealth();
        }
        if (entity instanceof Triffid) {
            Triffid triffid = (Triffid)entity;
            outstring = "Triffid";
            gfHealth = (float)triffid.getHealth() / triffid.getMaxHealth();
        }
        if (entity instanceof Godzilla) {
            Godzilla godzilla = (Godzilla)entity;
            outstring = "Mobzilla";
            gfHealth = godzilla.getHealth() / godzilla.getMaxHealth();
        }
        if (entity instanceof Vortex) {
            Vortex vortex = (Vortex)entity;
            outstring = "Vortex";
            gfHealth = vortex.getHealth() / vortex.getMaxHealth();
        }
        if (entity instanceof Irukandji) {
            e = (Irukandji)entity;
            Irukandji irukandji = (Irukandji)entity;
            outstring = "Irukandji";
            gfHealth = irukandji.getHealth() / irukandji.getMaxHealth();
        }
        if (entity instanceof Mantis) {
            Mantis mantis = (Mantis)entity;
            outstring = "Mantis";
            gfHealth = mantis.getHealth() / mantis.getMaxHealth();
        }
        if (entity instanceof HerculesBeetle) {
            HerculesBeetle herculesBeetle = (HerculesBeetle)entity;
            outstring = "Hercules Beetle";
            gfHealth = herculesBeetle.getHealth() / herculesBeetle.getMaxHealth();
        }
        if (entity instanceof TheKing) {
            TheKing theKing = (TheKing)entity;
            outstring = "The King";
            gfHealth = theKing.getHealth() / theKing.getMaxHealth();
        }
        if (entity instanceof TheQueen) {
            TheQueen theQueen = (TheQueen)entity;
            outstring = "The Queen";
            gfHealth = theQueen.getHealth() / theQueen.getMaxHealth();
        }
        if (entity instanceof SeaViper) {
            SeaViper seaViper = (SeaViper)entity;
            outstring = "Sea Viper";
            gfHealth = seaViper.getHealth() / seaViper.getMaxHealth();
        }
        if (entity instanceof SeaMonster) {
            SeaMonster seaMonster = (SeaMonster)entity;
            outstring = "Sea Monster";
            gfHealth = seaMonster.getHealth() / seaMonster.getMaxHealth();
        }
        if (entity instanceof Molenoid) {
            Molenoid molenoid = (Molenoid)entity;
            outstring = "Molenoid";
            gfHealth = molenoid.getHealth() / molenoid.getMaxHealth();
        }
        if (entity instanceof CaterKiller) {
            CaterKiller caterKiller = (CaterKiller)entity;
            outstring = "CaterKiller";
            gfHealth = caterKiller.getHealth() / caterKiller.getMaxHealth();
        }
        if (entity instanceof Leon) {
            Leon leon = (Leon)entity;
            if (leon.hasCustomNameTag()) {
                outstring = leon.getCustomNameTag();
            }
            if (outstring == null || outstring.equals("")) {
                outstring = "Leonopteryx";
            }
            gfHealth = leon.getHealth() / leon.getMaxHealth();
        }
        if (entity instanceof Hammerhead) {
            Hammerhead hammerhead = (Hammerhead)entity;
            outstring = "Hammerhead";
            gfHealth = hammerhead.getHealth() / hammerhead.getMaxHealth();
        }
        if (entity instanceof BandP) {
            danger.orespawn.BandP bandp = (BandP)entity;
            outstring = bandp.getWhat() == 0 ? "Banker" : "Politician";
            gfHealth = bandp.getHealth() / bandp.getMaxHealth();
        }
        if (entity instanceof SpiderRobot) {
            SpiderRobot spiderRobot = (SpiderRobot)entity;
            outstring = "Giant Robot Spider";
            gfHealth = spiderRobot.getHealth() / spiderRobot.getMaxHealth();
        }
        if (entity instanceof GiantRobot) {
            GiantRobot giantRobot = (GiantRobot)entity;
            outstring = "Jeffery";
            gfHealth = giantRobot.getHealth() / giantRobot.getMaxHealth();
        }
        if (entity instanceof AntRobot) {
            AntRobot antRobot = (AntRobot)entity;
            outstring = "Giant Robot Red Ant";
            gfHealth = antRobot.getHealth() / antRobot.getMaxHealth();
        }
        if (entity instanceof Crab) {
            Crab crab = (Crab)entity;
            if (crab.getCrabScale() > 0.75f) {
                outstring = "Very Large Crab";
                gfHealth = crab.getHealth() / crab.getMaxHealth();
            }
        }
        if (outstring == null) {
            return;
        }
        ScaledResolution res = new ScaledResolution(this.mc, this.mc.displayWidth, this.mc.displayHeight);
        int width = res.getScaledWidth();
        int barWidthFilled = (int)(gfHealth * (float)(barWidth + 1));
        int x = width / 2 - barWidth / 2;
        int y = 25;
        if (player.isInsideOfMaterial(Material.water) || player.getTotalArmorValue() > 0) {
            y -= 10;
        }
        fr.drawStringWithShadow(outstring, width / 2 - fr.getStringWidth(outstring) / 2, y - 10, color);
        this.mc.renderEngine.bindTexture(texture);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        this.drawTexturedModalRect(x, y, u, v, barWidth, barHeight);
        if (barWidthFilled > 0) {
            this.drawTexturedModalRect(x, y, u, v + barHeight, barWidthFilled, barHeight);
        }
    }
}

