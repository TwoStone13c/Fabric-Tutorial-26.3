package net.twostone13c.tutorialmod.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.block.dispatch.Variant;
import net.minecraft.client.renderer.item.ClientItem;
import net.minecraft.client.renderer.item.ConditionalItemModel;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.properties.conditional.HasComponent;
import net.minecraft.client.renderer.item.properties.numeric.UseDuration;
import net.minecraft.resources.Identifier;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.item.Item;
import net.twostone13c.tutorialmod.block.ModBlocks;
import net.twostone13c.tutorialmod.block.custom.FluoriteLampBlock;
import net.twostone13c.tutorialmod.block.custom.HoneyBerryBushBlock;
import net.twostone13c.tutorialmod.block.custom.RiceCropBlock;
import net.twostone13c.tutorialmod.block.custom.StrawberryCropBlock;
import net.twostone13c.tutorialmod.data.ModDataComponents;
import net.twostone13c.tutorialmod.item.ModItems;
import net.twostone13c.tutorialmod.item.custom.KaupenBowItem;

import java.util.Map;
import java.util.Optional;

public class ModModelProvider extends FabricModelProvider {
	public ModModelProvider(FabricPackOutput output) {
		super(output);
	}

	@Override
	public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
		blockModelGenerators.family(ModBlocks.FLUORITE_BLOCK)
				.stairs(ModBlocks.FLUORITE_STAIRS)
				.slab(ModBlocks.FLUORITE_SLAB)
				.button(ModBlocks.FLUORITE_BUTTON)
				.pressurePlate(ModBlocks.FLUORITE_PRESSURE_PLATE)
				.fence(ModBlocks.FLUORITE_FENCE)
				.fenceGate(ModBlocks.FLUORITE_FENCE_GATE)
				.wall(ModBlocks.FLUORITE_WALL);

		blockModelGenerators.createDoor(ModBlocks.FLUORITE_DOOR);
		blockModelGenerators.createTrapdoor(ModBlocks.FLUORITE_TRAPDOOR);

		blockModelGenerators.createTrivialCube(ModBlocks.RAW_FLUORITE_BLOCK);
		blockModelGenerators.createTrivialCube(ModBlocks.FLUORITE_ORE);
		blockModelGenerators.createTrivialCube(ModBlocks.FLUORITE_END_ORE);
		blockModelGenerators.createTrivialCube(ModBlocks.FLUORITE_NETHER_ORE);
		blockModelGenerators.createTrivialCube(ModBlocks.FLUORITE_DEEPSLATE_ORE);
		blockModelGenerators.createTrivialCube(ModBlocks.FLUORITE_BRICKS);
		blockModelGenerators.createTrivialCube(ModBlocks.MAGIC_BLOCK);
		
		
		Identifier lampOffIdentifier = TexturedModel.CUBE.create(ModBlocks.FLUORITE_LAMP, blockModelGenerators.modelOutput);
		Identifier lampOnIdentifier = blockModelGenerators.createSuffixedVariant(ModBlocks.FLUORITE_LAMP, "_on", ModelTemplates.CUBE_ALL, TextureMapping::cube);
		blockModelGenerators.blockStateOutput.accept(MultiVariantGenerator.dispatch(ModBlocks.FLUORITE_LAMP)
				.with(BlockModelGenerators.createBooleanModelDispatch(FluoriteLampBlock.CLICKED,
						new MultiVariant(WeightedList.<Variant>builder().add(new Variant(lampOnIdentifier)).build()),
						new MultiVariant(WeightedList.<Variant>builder().add(new Variant(lampOffIdentifier)).build()))));
		
		blockModelGenerators.createNonTemplateModelBlock(ModBlocks.PEDESTAL_BLOCK);
		
		blockModelGenerators.createCropBlock(ModBlocks.STRAWBERRY_CROP, StrawberryCropBlock.AGE, 0, 1, 2, 3, 4, 5);

		blockModelGenerators.createCropBlock(ModBlocks.RICE_CROP, RiceCropBlock.AGE, 0, 1, 2, 3, 4, 5, 6, 7);

		blockModelGenerators.createCrossBlock(ModBlocks.HONEY_BERRY_BUSH, BlockModelGenerators.PlantType.NOT_TINTED, HoneyBerryBushBlock.AGE, 0, 1, 2, 3);
	}

	@Override
	public void generateItemModels(ItemModelGenerators itemModelGenerators) {
		itemModelGenerators.generateFlatItem(ModItems.FLUORITE, ModelTemplates.FLAT_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.RAW_FLUORITE, ModelTemplates.FLAT_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.STRAWBERRY, ModelTemplates.FLAT_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.COMBUSTIBLE_SPORES, ModelTemplates.FLAT_ITEM);
		//itemModelGenerators.generateFlatItem(ModItems.CHISEL, ModelTemplates.FLAT_HANDHELD_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.OBSIDIAN_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.BEDROCK_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);

		itemModelGenerators.generateFlatItem(ModItems.FLUORITE_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.FLUORITE_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.FLUORITE_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.FLUORITE_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
		itemModelGenerators.generateFlatItem(ModItems.FLUORITE_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);
		itemModelGenerators.generateSpear(ModItems.FLUORITE_SPEAR);
		
		itemModelGenerators.generateTrimmableArmorSet(
				ModItems.FLUORITE_HELMET,
				ModItems.FLUORITE_CHESTPLATE,
				ModItems.FLUORITE_LEGGINGS,
				ModItems.FLUORITE_BOOTS,
				false,
				Map.of()
		);
		
		itemModelGenerators.generateFlatItem(ModItems.FLUORITE_HORSE_ARMOR, ModelTemplates.FLAT_ITEM);
		
		ItemModel.Unbaked unbakedChisel = ItemModelUtils.plainModel(itemModelGenerators.createFlatItemModel(ModItems.CHISEL, ModelTemplates.FLAT_HANDHELD_ITEM));
		ItemModel.Unbaked unbakedUsedChisel = ItemModelUtils.plainModel(itemModelGenerators.createFlatItemModel(ModItems.CHISEL, "_used", ModelTemplates.FLAT_HANDHELD_ITEM));
		itemModelGenerators.itemModelOutput.accept(ModItems.CHISEL,
				new ClientItem(new ConditionalItemModel.Unbaked(Optional.empty(), new HasComponent(ModDataComponents.COORDINATES, false),
						unbakedUsedChisel, unbakedChisel), new ClientItem.Properties(false, false, 1f)).model());
		
		itemModelGenerators.createFlatItemModel(ModItems.KAUPEN_BOW, ModelTemplates.BOW);
		generateBow(itemModelGenerators ,ModItems.KAUPEN_BOW, KaupenBowItem.DRAW_TICKS_FOR_MAX_POWER);
		itemModelGenerators.declareCustomModelItem(ModItems.SCULKBEAM_STAFF);
	}
	
	private void generateBow(ItemModelGenerators generators, Item item, float drawTicks) {
		ItemModel.Unbaked base = ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(item));
		ItemModel.Unbaked pulling0 = ItemModelUtils.plainModel(generators.createFlatItemModel(item, "_pulling_0", ModelTemplates.BOW));
		ItemModel.Unbaked pulling1 = ItemModelUtils.plainModel(generators.createFlatItemModel(item, "_pulling_1", ModelTemplates.BOW));
		ItemModel.Unbaked pulling2 = ItemModelUtils.plainModel(generators.createFlatItemModel(item, "_pulling_2", ModelTemplates.BOW));
		
		generators.itemModelOutput.accept(
				item,
				ItemModelUtils.conditional(
						ItemModelUtils.isUsingItem(),
						ItemModelUtils.rangeSelect(
								new UseDuration(false),
								1.0F / drawTicks, // Matches your custom DRAW_TICKS_FOR_MAX_POWER
								pulling0,
								ItemModelUtils.override(pulling1, 0.65F),
								ItemModelUtils.override(pulling2, 0.9F)
						),
						base
				)
		);
	}
}
