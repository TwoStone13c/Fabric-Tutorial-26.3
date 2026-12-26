package net.twostone13c.tutorialmod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.twostone13c.tutorialmod.block.ModBlocks;
import net.twostone13c.tutorialmod.creativemodetab.ModCreativeModeTabs;
import net.twostone13c.tutorialmod.data.ModDataComponents;
import net.twostone13c.tutorialmod.item.ModItems;
import net.twostone13c.tutorialmod.item.custom.KaupenBowItem;
import net.twostone13c.tutorialmod.sound.ModSounds;
import net.twostone13c.tutorialmod.stat.ModStats;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TutorialMod implements ModInitializer {
	public static final String MOD_ID = "tutorialmod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModCreativeModeTabs.registerModCreativeModeTabs();
		
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
		
		ModStats.registerStats();

		ModSounds.registerSounds();
		
		ModDataComponents.registerDataComponents();

		PlayerBlockBreakEvents.AFTER.register((world, player, pos, state, blockEntity) -> {
			boolean pickaxeThatCanBreakBedrock = player.getMainHandItem().is(ModItems.OBSIDIAN_PICKAXE) || player.getMainHandItem().is(ModItems.BEDROCK_PICKAXE);
			if (!world.isClientSide()
					&& !player.isCreative()
					&& state.is(Blocks.BEDROCK)
					&& pickaxeThatCanBreakBedrock) {
				Block.popResource(world, pos, new ItemStack(Blocks.BEDROCK));
			}
		});
		
		registerBowOnHitEffects();
	}
	
	private static void registerBowOnHitEffects() {
		ServerLivingEntityEvents.AFTER_DAMAGE.register((entity, source, baseDamageTaken, damageTaken, blocked) -> {
			if (!blocked && source.getDirectEntity() instanceof AbstractArrow arrow && arrow.isCritArrow()) {
				if (arrow.getWeaponItem() != null && arrow.getWeaponItem().getItem() instanceof KaupenBowItem) {
					entity.addEffect(new MobEffectInstance(MobEffects.GLOWING, 60000, 0));
					entity.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 60000, 255));
					entity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 60000, 255));
					entity.addEffect(new MobEffectInstance(MobEffects.POISON, 60000, 255));
					entity.addEffect(new MobEffectInstance(MobEffects.WITHER, 60000, 255));
				}
			}
		});
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
