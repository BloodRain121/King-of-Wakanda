package com.bloodrain.kingofwakanda.items;

import com.bloodrain.kingofwakanda.KingOfWakanda;
import com.bloodrain.kingofwakanda.items.custom.HerbPotionItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.BlocksAttacks;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.equipment.Equippable;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.world.food.FoodProperties;
import net.threetag.palladium.component.ItemPowers;
import net.threetag.palladium.component.PalladiumDataComponents;
import net.threetag.palladium.entity.PlayerSlot;
import net.threetag.palladium.power.Power;
import net.threetag.palladium.registry.PalladiumRegistryKeys;
import net.threetag.palladium.tag.PalladiumItemTags;
import net.threetag.palladium.util.PalladiumHolderSet;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;

public class KOWItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(KingOfWakanda.MODID);

    public static final ResourceKey<Power> BLACK_PANTHER_NECKLACE_POWER = ResourceKey.create(
            PalladiumRegistryKeys.POWER,
            Identifier.fromNamespaceAndPath(KingOfWakanda.MODID, "black_panther_necklace")
    );

    public static final DeferredItem<Item> HERB_POTION = register("herb_potion", HerbPotionItem::new, () -> new Item.Properties().food(new FoodProperties.Builder().alwaysEdible().build(), Consumable.builder().hasConsumeParticles(false).sound(SoundEvents.GENERIC_DRINK).build()).stacksTo(1).rarity(Rarity.EPIC));
    public static final DeferredItem<Item> NECKLACE = register("black_panther_necklace", Item::new, () -> new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.CHEST).setEquipSound(SoundEvents.ARMOR_EQUIP_ELYTRA).setDamageOnHurt(false).build()).component(PalladiumDataComponents.Items.POWERS.get(), new ItemPowers(Map.of(PlayerSlot.get(EquipmentSlot.CHEST), PalladiumHolderSet.of(PalladiumRegistryKeys.POWER, BLACK_PANTHER_NECKLACE_POWER)))));
    public static final DeferredItem<Item> VIBRANIUM_SWORD = register("vibranium_sword", Item::new, () -> new Item.Properties().sword(ToolMaterial.DIAMOND, 3.0F, -1.8F).stacksTo(1));
    public static final DeferredItem<Item> VIBRANIUM_SPEAR = register("vibranium_spear", Item::new, () -> new Item.Properties().spear(ToolMaterial.DIAMOND, 0.8F, 1.075F, 0.5F, 3.0F, 12.0F, 6.5F, 7.0F, 12.0F, 4.6F).stacksTo(1));
    public static final DeferredItem<Item> VIBRANIUM_SHIELD = register("vibranium_shield", Item::new, () -> new Item.Properties().durability(336).repairable(PalladiumItemTags.VIBRANIUM_NUGGETS).equippableUnswappable(EquipmentSlot.OFFHAND).delayedComponent(DataComponents.BLOCKS_ATTACKS, (context) -> new BlocksAttacks(0.25F, 1.0F, List.of(new BlocksAttacks.DamageReduction(90.0F, Optional.empty(), 0.0F, 1.0F)), new BlocksAttacks.ItemDamageFunction(3.0F, 1.0F, 1.0F), Optional.of(context.getOrThrow(DamageTypeTags.BYPASSES_SHIELD)), Optional.of(SoundEvents.SHIELD_BLOCK), Optional.of(SoundEvents.SHIELD_BREAK))).component(DataComponents.BREAK_SOUND, SoundEvents.SHIELD_BLOCK));

    private static <T extends Item> DeferredItem<T> register(String id, Function<Item.Properties, T> factory, Supplier<Item.Properties> properties) {
        return ITEMS.register(id, s -> factory.apply(properties.get().setId(ResourceKey.create(Registries.ITEM, s))));
    }

    public static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.insertAfter(new ItemStack(Items.RABBIT_STEW), new ItemStack(HERB_POTION.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.insertAfter(new ItemStack(Items.TURTLE_HELMET), new ItemStack(NECKLACE.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
    }
}
