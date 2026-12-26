package net.twostone13c.tutorialmod.food;

import net.minecraft.core.HolderSet;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.item.consume_effects.RemoveStatusEffectsConsumeEffect;

import java.util.List;

public class ModFoods {
	public static final FoodProperties STRAWBERRY = new FoodProperties.Builder()
			.nutrition(3)
			.saturationModifier(1)
			.build();

	public static final Consumable STRAWBERRY_CONSUMABLE = Consumables.defaultFood()
			.consumeSeconds(1)
			.onConsume(new ApplyStatusEffectsConsumeEffect(List.of(
					new MobEffectInstance(MobEffects.HEALTH_BOOST,1000),
					new MobEffectInstance(MobEffects.INSTANT_HEALTH,1000),
					new MobEffectInstance(MobEffects.REGENERATION,1000),
					new MobEffectInstance(MobEffects.ABSORPTION,1000)
			)))
			.build();

	public static final FoodProperties HONEY_BERRIES = new FoodProperties.Builder()
			.nutrition(5)
			.saturationModifier(1)
			.build();

	public static final Consumable HONEY_BERRIES_CONSUMABLE = Consumables.defaultFood()
			.consumeSeconds(1)
			.onConsume(new RemoveStatusEffectsConsumeEffect(HolderSet.direct(
					MobEffects.POISON,
					MobEffects.WITHER,
					MobEffects.INSTANT_DAMAGE,
					MobEffects.WEAKNESS,
					MobEffects.MINING_FATIGUE,
					MobEffects.SLOWNESS,
					MobEffects.BLINDNESS,
					MobEffects.DARKNESS,
					MobEffects.NAUSEA,
					MobEffects.LEVITATION,
					MobEffects.HUNGER,
					MobEffects.UNLUCK,
					MobEffects.BAD_OMEN,
					MobEffects.RAID_OMEN,
					MobEffects.TRIAL_OMEN,
					MobEffects.OOZING,
					MobEffects.WEAVING,
					MobEffects.INFESTED,
					MobEffects.WIND_CHARGED
			)))
			.build();
}
