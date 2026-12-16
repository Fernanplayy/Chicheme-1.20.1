package net.fernanplayy.Chicheme.item;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoods {
    public static final FoodProperties MONSTER = new FoodProperties.Builder()
            .saturationMod(0.6f)
            .alwaysEat()
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 3600, 3), 1)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 3600, 2), 1).build();

    public static final FoodProperties VASO_SIUMAI = new FoodProperties.Builder().nutrition(6)
            .saturationMod(0.8f)
            .effect(() -> new MobEffectInstance(MobEffects.HEAL, 5),1).build();
}
