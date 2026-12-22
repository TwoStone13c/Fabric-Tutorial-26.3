package net.twostone13c.tutorialmod.item.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NonNull;

import java.util.function.Consumer;

public class SculkbeamStaffItem extends Item {
	public SculkbeamStaffItem(Properties properties) {
		super(properties);
	}
	
	// Triggers when right-clicking in the air
	@Override
	public @NonNull InteractionResult use(@NonNull Level level, @NonNull Player player, @NonNull InteractionHand hand) {
		if (level instanceof ServerLevel serverLevel) {
			fireSonicBeam(serverLevel, player, hand);
		}
		return InteractionResult.SUCCESS;
	}
	
	// Triggers when right-clicking a block
	@Override
	public @NonNull InteractionResult useOn(UseOnContext context) {
		Level level = context.getLevel();
		Player player = context.getPlayer();
		
		if (level instanceof ServerLevel serverLevel && player != null) {
			fireSonicBeam(serverLevel, player, context.getHand());
		}
		return InteractionResult.SUCCESS;
	}
	
	public static void fireSonicBeam(ServerLevel level, Player player, InteractionHand hand) {
		// Cooldown check (40 ticks = 2 seconds)
		if (player.getCooldowns().isOnCooldown(player.getItemInHand(hand))) {
			return;
		}
		
		Vec3 start = player.getEyePosition();
		Vec3 direction = player.getLookAngle().normalize();
		double maxDistance = 1000000.0;
		
		// Spawn sonic boom particles along the beam path
		for (int i = 1; i <= (int) maxDistance; i++) {
			Vec3 pos = start.add(direction.scale(i));
			level.sendParticles(
					ParticleTypes.SONIC_BOOM,
					pos.x, pos.y, pos.z,
					1, 0.0, 0.0, 0.0, 0.0
			);
		}
		
		// Play the Warden sonic boom sound
		level.playSound(
				null,
				player.getX(), player.getY(), player.getZ(),
				SoundEvents.WARDEN_SONIC_BOOM,
				SoundSource.PLAYERS,
				3.0F, 1.0F
		);
		
		// Find and damage entities along the beam
		Vec3 end = start.add(direction.scale(maxDistance));
		AABB searchBox = player.getBoundingBox().expandTowards(direction.scale(maxDistance)).inflate(1.5);
		for (LivingEntity target : level.getEntitiesOfClass(LivingEntity.class, searchBox, e -> e != player)) {
			if (target.getBoundingBox().inflate(0.8).clip(start, end).isPresent()) {
				target.igniteForTicks(20);
				target.hurtServer(level, level.damageSources().sonicBoom(player), 1000000.0F);
				target.push(direction.x * 0.5, 0.3, direction.z * 0.5);
			}
		}
		
		// Apply cooldown to the staff in whichever hand was used
		player.getCooldowns().addCooldown(player.getItemInHand(hand), 0);
	}
	
	@Override
	public void inventoryTick(@NonNull ItemStack itemStack, @NonNull ServerLevel level, @NonNull Entity owner, @org.jspecify.annotations.Nullable EquipmentSlot slot) {
		if (owner instanceof Player player) {
			player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 40, 255, false, false, true));
			player.addEffect(new MobEffectInstance(MobEffects.SATURATION, 40, 255, false, false, true));
			player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 40, 255, false, false, true));
			player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 255, false, false, true));
			player.addEffect(new MobEffectInstance(MobEffects.CONDUIT_POWER, 40, 255, false, false, true));
			player.addEffect(new MobEffectInstance(MobEffects.LUCK, 40, 255, false, false, true));
			player.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 40, 255, false, false, true));
		}
		
		super.inventoryTick(itemStack, level, owner, slot);
	}
	
	@Override
	public void appendHoverText(
			@NonNull ItemStack stack,
			@NonNull TooltipContext context,
			@NonNull TooltipDisplay display,
			@NonNull Consumer<Component> tooltipAdder,
			@NonNull TooltipFlag flag
	) {
		tooltipAdder.accept(Component.translatable("tooltip.tutorialmod.sculkbeam_staff").withStyle(ChatFormatting.GOLD));
		
		super.appendHoverText(stack, context, display, tooltipAdder, flag);
	}
}