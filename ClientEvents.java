package ir.ironman.client;

import ir.ironman.IronManPersian;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid=IronManPersian.MODID, value=Dist.CLIENT)
public class ClientEvents {
    private static boolean flight = false;
    @SubscribeEvent public static void tick(TickEvent.ClientTickEvent e) {
        if (e.phase != TickEvent.Phase.END) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;
        while (ClientSetup.TREE.consumeClick()) mc.setScreen(new SkillTreeScreen());
        while (ClientSetup.JARVIS.consumeClick()) mc.setScreen(new JarvisScreen());
        while (ClientSetup.STORY.consumeClick()) mc.setScreen(new IntroScreen());
        while (ClientSetup.FLIGHT.consumeClick()) {
            flight = !flight;
            mc.player.displayClientMessage(Component.literal(flight ? "§bپرواز آزمایشی روشن شد" : "§7پرواز خاموش شد"), true);
            if (mc.player.getAbilities().mayfly) {
                mc.player.getAbilities().flying = flight;
                mc.player.onUpdateAbilities();
            } else mc.player.displayClientMessage(Component.literal("§cبرای پرواز باید زره مارک ۲ یا بالاتر داشته باشی."), true);
        }
        while (ClientSetup.REPULSOR.consumeClick()) {
            mc.player.displayClientMessage(Component.literal("§b[راکتور] شلیک انرژی: نسخهٔ بعدی به سیستم مبارزهٔ شبکه‌ای متصل می‌شود."), true);
        }
    }
    @Mod.EventBusSubscriber(modid=IronManPersian.MODID, bus=Mod.EventBusSubscriber.Bus.MOD, value=Dist.CLIENT)
    public static class Overlay {
        @SubscribeEvent public static void register(RegisterGuiOverlaysEvent e) {
            e.registerAbove(VanillaGuiOverlay.HOTBAR.id(), "ironman_hud", (gui, gg, partial, w, h) -> draw(gg,w,h));
        }
        private static void draw(GuiGraphics g, int w, int h) {
            Minecraft mc=Minecraft.getInstance(); if(mc.player==null) return;
            int x=w-166, y=12;
            g.fill(x-7,y-6,w-9,y+49,0xB0101824);
            g.fill(x-7,y-6,w-9,y-4,0xFF00C8FF);
            g.drawString(mc.font,"§bJ.A.R.V.I.S.",x,y,0xFFFFFF,false);
            g.drawString(mc.font,"ماموریت: جمع‌آوری قطعات",x,y+13,0xFFFFFF,false);
            g.drawString(mc.font,"راکتور: پایدار",x,y+27,0x66E5FF,false);
            g.drawString(mc.font,"K مهارت‌ها  J جارویس",8,h-42,0xFFFFFF,false);
        }
    }
}
