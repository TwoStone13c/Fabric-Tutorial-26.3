package net.twostone13c.tutorialmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.MatchBlock;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.twostone13c.tutorialmod.block.ModBlocks;
import net.twostone13c.tutorialmod.block.custom.HoneyBerryBushBlock;
import net.twostone13c.tutorialmod.block.custom.RiceCropBlock;
import net.twostone13c.tutorialmod.block.custom.StrawberryCropBlock;
import net.twostone13c.tutorialmod.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {
	public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(packOutput, registriesFuture);
	}

	@Override
	public void generate() {
		dropSelf(ModBlocks.FLUORITE_BLOCK);
		dropSelf(ModBlocks.FLUORITE_STAIRS);
		add(ModBlocks.FLUORITE_SLAB, this::createSlabItemTable);
		dropSelf(ModBlocks.FLUORITE_FENCE);
		dropSelf(ModBlocks.FLUORITE_FENCE_GATE);
		dropSelf(ModBlocks.FLUORITE_WALL);
		dropSelf(ModBlocks.FLUORITE_PRESSURE_PLATE);
		dropSelf(ModBlocks.FLUORITE_BUTTON);
		add(ModBlocks.FLUORITE_DOOR, this::createDoorTable);
		dropSelf(ModBlocks.FLUORITE_TRAPDOOR);
		dropSelf(ModBlocks.RAW_FLUORITE_BLOCK);
		dropSelf(ModBlocks.FLUORITE_BRICKS);
		dropSelf(ModBlocks.MAGIC_BLOCK);
		dropSelf(ModBlocks.FLUORITE_LAMP);
		dropSelf(ModBlocks.PEDESTAL_BLOCK);

		add(ModBlocks.FLUORITE_ORE, createOreDrop(ModBlocks.FLUORITE_ORE, ModItems.RAW_FLUORITE));
		add(ModBlocks.FLUORITE_DEEPSLATE_ORE, createOreDrop(ModBlocks.FLUORITE_DEEPSLATE_ORE, ModItems.RAW_FLUORITE));
		add(ModBlocks.FLUORITE_END_ORE, this.createOreDrops(ModBlocks.FLUORITE_END_ORE, ModItems.RAW_FLUORITE, 6, 10));
		add(ModBlocks.FLUORITE_NETHER_ORE, this.createOreDrops(ModBlocks.FLUORITE_NETHER_ORE, ModItems.RAW_FLUORITE, 3, 7));
		
		this.add(ModBlocks.STRAWBERRY_CROP, this.createCropDrops(ModBlocks.STRAWBERRY_CROP, ModItems.STRAWBERRY, ModItems.STRAWBERRY_SEEDS,
				MatchBlock.blockMatches(
						this.blocks,
						ModBlocks.STRAWBERRY_CROP,
						StatePropertiesPredicate.Builder.properties()
								.hasProperty(StrawberryCropBlock.AGE, StrawberryCropBlock.MAX_AGE)
				)));

		this.add(ModBlocks.RICE_CROP, this.createCropDrops(ModBlocks.RICE_CROP, ModItems.RICE_SHOOT, ModItems.RICE_SHOOT,
				MatchBlock.blockMatches(
						this.blocks,
						ModBlocks.RICE_CROP,
						StatePropertiesPredicate.Builder.properties()
								.hasProperty(RiceCropBlock.AGE, RiceCropBlock.MAX_AGE)
				)));

		this.add(
				ModBlocks.HONEY_BERRY_BUSH,
				block -> this.applyExplosionDecay(
						block,
						LootTable.lootTable()
								.withPool(
										LootPool.lootPool()
												.when(
														MatchBlock.blockMatches(this.blocks, ModBlocks.HONEY_BERRY_BUSH, StatePropertiesPredicate.Builder.properties().hasProperty(HoneyBerryBushBlock.AGE, 3))
												)
												.add(LootItem.lootTableItem(ModItems.HONEY_BERRIES))
												.apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 3)))
												.apply(ApplyBonusCount.addUniformBonusCount(this.enchantments.getOrThrow(Enchantments.FORTUNE)))
								)
								.withPool(
										LootPool.lootPool()
												.when(
														MatchBlock.blockMatches(this.blocks, ModBlocks.HONEY_BERRY_BUSH, StatePropertiesPredicate.Builder.properties().hasProperty(HoneyBerryBushBlock.AGE, 2))
												)
												.add(LootItem.lootTableItem(ModItems.HONEY_BERRIES))
												.apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 2)))
												.apply(ApplyBonusCount.addUniformBonusCount(this.enchantments.getOrThrow(Enchantments.FORTUNE)))
								)
				)
		);
	}

	public LootTable.Builder createOreDrops(final Block block, ItemLike dropItem, int minCount, int maxCount) {
		return this.createSilkTouchDispatchTable(
				block,
				this.applyExplosionDecay(
						block,
						LootItem.lootTableItem(dropItem)
								.apply(SetItemCountFunction.setCount(ContextIntProviders.between(minCount, maxCount)))
								.apply(ApplyBonusCount.addOreBonusCount(this.enchantments.getOrThrow(Enchantments.FORTUNE)))
				)
		);
	}
}
