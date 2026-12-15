package com.example.footballmod;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Чёрные штаны с принтом бургеров: пока надеты - постоянная регенерация. */
public class BurgerPantsItem extends ArmorItem {

    /** Уровень регенерации: 2 = Регенерация III (лечит ~1 сердце каждые 0.6 с; I лечила раз в 2.5 с). */
    private static final int REGEN_AMPLIFIER = 2;

    public BurgerPantsItem(Properties properties) {
        super(FootballMod.BURGER_MATERIAL, ArmorItem.Type.LEGGINGS, properties);
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        super.inventoryTick(stack, level, entity, slotId, isSelected);
        if (level.isClientSide || !(entity instanceof Player player)) {
            return;
        }
        // эффект только если штаны надеты именно в слот штанов
        if (player.getItemBySlot(EquipmentSlot.LEGS) != stack) {
            return;
        }
        MobEffectInstance current = player.getEffect(MobEffects.REGENERATION);
        if (current == null
                || (current.isAmbient() && (current.getDuration() < 100 || current.getAmplifier() < REGEN_AMPLIFIER))) {
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, REGEN_AMPLIFIER, true, false, true));
        }
    }
}
