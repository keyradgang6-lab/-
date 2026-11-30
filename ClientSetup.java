package ir.ironman.client;

import ir.ironman.IronManPersian;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid=IronManPersian.MODID, bus=Mod.EventBusSubscriber.Bus.MOD, value=Dist.CLIENT)
public class ClientSetup {
    public static final KeyMapping TREE = new KeyMapping("key.ironmanpersian.tree", GLFW.GLFW_KEY_K, "key.categories.ironmanpersian");
    public static final KeyMapping JARVIS = new KeyMapping("key.ironmanpersian.jarvis", GLFW.GLFW_KEY_J, "key.categories.ironmanpersian");
    public static final KeyMapping REPULSOR = new KeyMapping("key.ironmanpersian.repulsor", GLFW.GLFW_KEY_R, "key.categories.ironmanpersian");
    public static final KeyMapping FLIGHT = new KeyMapping("key.ironmanpersian.flight", GLFW.GLFW_KEY_F, "key.categories.ironmanpersian");
    public static final KeyMapping STORY = new KeyMapping("key.ironmanpersian.story", GLFW.GLFW_KEY_H, "key.categories.ironmanpersian");
    @SubscribeEvent public static void register(RegisterKeyMappingsEvent e) {
        e.register(TREE); e.register(JARVIS); e.register(REPULSOR); e.register(FLIGHT); e.register(STORY);
    }
}
