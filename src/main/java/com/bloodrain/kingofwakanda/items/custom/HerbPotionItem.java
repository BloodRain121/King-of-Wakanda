package com.bloodrain.kingofwakanda.items.custom;

import com.bloodrain.kingofwakanda.KingOfWakanda;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.threetag.palladium.power.Power;
import net.threetag.palladium.power.SuperpowerUtil;
import net.threetag.palladium.registry.PalladiumRegistryKeys;

public class HerbPotionItem extends Item {

    public HerbPotionItem(Item.Properties properties) {
        super(properties);
    }

    public static final ResourceKey<Power> BLACK_PANTHER_POWER = ResourceKey.create(
            PalladiumRegistryKeys.POWER,
            Identifier.fromNamespaceAndPath(KingOfWakanda.MODID, "ritual")
    );

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (!SuperpowerUtil.getSuperpowers(player).isEmpty()) {
            if (!level.isClientSide()) {
                player.sendOverlayMessage(Component.translatable(
                        "item.kingofwakanda.herb_potion.already_has_superpower"));
            }
            return InteractionResult.FAIL;
        }

        return super.use(level, player, hand);
    }

    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
        super.finishUsingItem(stack, level, livingEntity);
        if (livingEntity instanceof ServerPlayer serverPlayer) {
            CriteriaTriggers.CONSUME_ITEM.trigger(serverPlayer, stack);
            serverPlayer.awardStat(Stats.ITEM_USED.get(this));
            Holder<Power> power = level.registryAccess()
                    .lookupOrThrow(PalladiumRegistryKeys.POWER)
                    .getOrThrow(BLACK_PANTHER_POWER);
            SuperpowerUtil.setSuperpower(livingEntity, power);
        }

        if (!level.isClientSide()) {
            livingEntity.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 100, 0, false, false));
            level.playSound(null, livingEntity.position().x, livingEntity.position().y, livingEntity.position().z, SoundEvents.AMBIENT_SOUL_SAND_VALLEY_MOOD, SoundSource.AMBIENT, 1.5f, 1.0f);
        }

        if (stack.isEmpty()) {
            return new ItemStack(Items.BOWL);
        } else {
            if (livingEntity instanceof Player && !((Player)livingEntity).getAbilities().instabuild) {
                ItemStack itemStack = new ItemStack(Items.BOWL);
                Player player = (Player)livingEntity;
                if (!player.getInventory().add(itemStack)) {
                    player.drop(itemStack, false);
                }
            }

            return stack;
        }
    }
}
