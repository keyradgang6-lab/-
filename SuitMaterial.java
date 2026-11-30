package ir.ironman.item;

import ir.ironman.IronManPersian;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.resources.ResourceLocation;

public enum SuitMaterial implements ArmorMaterial {
    MARK1("mark1", 18, new int[]{3,6,5,3}, 8, 1.0f),
    MARK2("mark2", 28, new int[]{4,7,6,4}, 15, 2.0f),
    MARK3("mark3", 38, new int[]{5,9,7,5}, 22, 3.0f);
    private final String name; private final int durability; private final int[] defense; private final int enchant; private final float toughness;
    SuitMaterial(String name, int durability, int[] defense, int enchant, float toughness) {
        this.name=name; this.durability=durability; this.defense=defense; this.enchant=enchant; this.toughness=toughness;
    }
    public int getDurabilityForType(ArmorItem.Type type) { return durability * new int[]{13,15,16,11}[type.getSlot().getIndex()]; }
    public int getDefenseForType(ArmorItem.Type type) { return defense[type.getSlot().getIndex()]; }
    public int getEnchantmentValue() { return enchant; }
    public SoundEvent getEquipSound() { return SoundEvents.ARMOR_EQUIP_IRON; }
    public Ingredient getRepairIngredient() { return Ingredient.EMPTY; }
    public String getName() { return IronManPersian.MODID + ":" + name; }
    public float getToughness() { return toughness; }
    public float getKnockbackResistance() { return 0.05f; }
}
