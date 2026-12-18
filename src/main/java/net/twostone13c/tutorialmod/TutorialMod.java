package net.twostone13c.tutorialmod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.twostone13c.tutorialmod.block.ModBlocks;
import net.twostone13c.tutorialmod.creativemodetab.ModCreativeModeTabs;
import net.twostone13c.tutorialmod.data.ModDataComponents;
import net.twostone13c.tutorialmod.item.ModItems;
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
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
