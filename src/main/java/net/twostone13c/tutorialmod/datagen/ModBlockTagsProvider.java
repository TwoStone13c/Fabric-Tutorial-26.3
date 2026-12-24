package net.twostone13c.tutorialmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.twostone13c.tutorialmod.block.ModBlocks;
import net.twostone13c.tutorialmod.tags.ModTags;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {

	
	
	public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
		super(output, registryLookupFuture);
	}

	@Override
	protected void addTags(HolderLookup.@NonNull Provider registries) {
		builder(BlockTags.MINEABLE_WITH_PICKAXE)
				.add(key(ModBlocks.FLUORITE_BLOCK))
				.add(key(ModBlocks.RAW_FLUORITE_BLOCK))
				.add(key(ModBlocks.FLUORITE_ORE))
				.add(key(ModBlocks.FLUORITE_DEEPSLATE_ORE))
				.add(key(ModBlocks.FLUORITE_END_ORE))
				.add(key(ModBlocks.FLUORITE_NETHER_ORE))
				.add(key(ModBlocks.FLUORITE_BRICKS))
				.add(key(ModBlocks.MAGIC_BLOCK))
				.add(key(ModBlocks.FLUORITE_STAIRS))
				.add(key(ModBlocks.FLUORITE_SLAB))
				.add(key(ModBlocks.FLUORITE_FENCE))
				.add(key(ModBlocks.FLUORITE_FENCE_GATE))
				.add(key(ModBlocks.FLUORITE_WALL))
				.add(key(ModBlocks.FLUORITE_DOOR))
				.add(key(ModBlocks.FLUORITE_TRAPDOOR))
				.add(key(ModBlocks.PEDESTAL_BLOCK));

		builder(BlockTags.NEEDS_IRON_TOOL)
				.add(key(ModBlocks.FLUORITE_ORE))
				.add(key(ModBlocks.FLUORITE_DEEPSLATE_ORE))
				.add(key(ModBlocks.RAW_FLUORITE_BLOCK))
				.add(key(ModBlocks.FLUORITE_BLOCK))
				.add(key(ModBlocks.FLUORITE_NETHER_ORE))
				.add(key(ModBlocks.FLUORITE_BRICKS))
				.add(key(ModBlocks.MAGIC_BLOCK));

		builder(BlockTags.NEEDS_DIAMOND_TOOL)
				.add(key(ModBlocks.FLUORITE_END_ORE));

		builder(ModTags.Blocks.INCORRECT_FOR_OBSIDIAN_TOOL)
				.addOptionalTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL);

		builder(ModTags.Blocks.INCORRECT_FOR_BEDROCK_TOOL)
				.addOptionalTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL);

		builder(ModTags.Blocks.NEEDS_FLUORITE_TOOL)
				.add(key(ModBlocks.MAGIC_BLOCK))
				.addTag(BlockTags.NEEDS_IRON_TOOL);

		builder(ModTags.Blocks.INCORRECT_FOR_FLUORITE_TOOL)
				.addOptionalTag(BlockTags.INCORRECT_FOR_DIAMOND_TOOL);

		builder(BlockTags.STAIRS)
				.add(key(ModBlocks.FLUORITE_STAIRS));

		builder(BlockTags.SLABS)
				.add(key(ModBlocks.FLUORITE_SLAB));

		builder(BlockTags.PRESSURE_PLATES)
				.add(key(ModBlocks.FLUORITE_PRESSURE_PLATE));

		builder(BlockTags.BUTTONS)
				.add(key(ModBlocks.FLUORITE_BUTTON));

		builder(BlockTags.FENCES)
				.add(key(ModBlocks.FLUORITE_FENCE));

		builder(BlockTags.FENCE_GATES)
				.add(key(ModBlocks.FLUORITE_FENCE_GATE));

		builder(BlockTags.WALLS)
				.add(key(ModBlocks.FLUORITE_WALL));

		builder(BlockTags.DOORS)
				.add(key(ModBlocks.FLUORITE_DOOR));

		builder(BlockTags.TRAPDOORS)
				.add(key(ModBlocks.FLUORITE_TRAPDOOR));
		
		builder(BlockTags.CROPS)
				.add(key(ModBlocks.STRAWBERRY_CROP));
	}

	private ResourceKey<Block> key(Block block) {
		return BuiltInRegistries.BLOCK.getResourceKey(block).orElseThrow();
	}
}
