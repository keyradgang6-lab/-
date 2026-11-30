package ir.ironman.registry;

import ir.ironman.IronManPersian;
import ir.ironman.item.SuitMaterial;
import net.minecraft.world.item.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, IronManPersian.MODID);
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, IronManPersian.MODID);
    public static final RegistryObject<CreativeModeTab> IRONMAN_TAB = TABS.register("ironman",
        () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.ironmanpersian"))
            .icon(() -> new ItemStack(ARC_CORE.get()))
            .displayItems((params, output) -> {
                output.accept(SCRAP.get()); output.accept(ARC_CORE.get()); output.accept(ELECTRONIC_PART.get());
                output.accept(MARK1_HELMET.get()); output.accept(MARK1_CHEST.get()); output.accept(MARK1_LEGS.get()); output.accept(MARK1_BOOTS.get());
                output.accept(MARK2_HELMET.get()); output.accept(MARK2_CHEST.get()); output.accept(MARK2_LEGS.get()); output.accept(MARK2_BOOTS.get());
                output.accept(MARK3_HELMET.get()); output.accept(MARK3_CHEST.get()); output.accept(MARK3_LEGS.get()); output.accept(MARK3_BOOTS.get());
            }).build());
    public static final RegistryObject<Item> SCRAP = ITEMS.register("scrap", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ARC_CORE = ITEMS.register("arc_core", () -> new Item(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> ELECTRONIC_PART = ITEMS.register("electronic_part", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> MARK1_HELMET = armor("mark1_helmet", SuitMaterial.MARK1, ArmorItem.Type.HELMET);
    public static final RegistryObject<Item> MARK1_CHEST = armor("mark1_chestplate", SuitMaterial.MARK1, ArmorItem.Type.CHESTPLATE);
    public static final RegistryObject<Item> MARK1_LEGS = armor("mark1_leggings", SuitMaterial.MARK1, ArmorItem.Type.LEGGINGS);
    public static final RegistryObject<Item> MARK1_BOOTS = armor("mark1_boots", SuitMaterial.MARK1, ArmorItem.Type.BOOTS);
    public static final RegistryObject<Item> MARK2_HELMET = armor("mark2_helmet", SuitMaterial.MARK2, ArmorItem.Type.HELMET);
    public static final RegistryObject<Item> MARK2_CHEST = armor("mark2_chestplate", SuitMaterial.MARK2, ArmorItem.Type.CHESTPLATE);
    public static final RegistryObject<Item> MARK2_LEGS = armor("mark2_leggings", SuitMaterial.MARK2, ArmorItem.Type.LEGGINGS);
    public static final RegistryObject<Item> MARK2_BOOTS = armor("mark2_boots", SuitMaterial.MARK2, ArmorItem.Type.BOOTS);
    public static final RegistryObject<Item> MARK3_HELMET = armor("mark3_helmet", SuitMaterial.MARK3, ArmorItem.Type.HELMET);
    public static final RegistryObject<Item> MARK3_CHEST = armor("mark3_chestplate", SuitMaterial.MARK3, ArmorItem.Type.CHESTPLATE);
    public static final RegistryObject<Item> MARK3_LEGS = armor("mark3_leggings", SuitMaterial.MARK3, ArmorItem.Type.LEGGINGS);
    public static final RegistryObject<Item> MARK3_BOOTS = armor("mark3_boots", SuitMaterial.MARK3, ArmorItem.Type.BOOTS);
    private static RegistryObject<Item> armor(String id, SuitMaterial material, ArmorItem.Type type) {
        return ITEMS.register(id, () -> new ArmorItem(material, type, new Item.Properties()));
    }
}
