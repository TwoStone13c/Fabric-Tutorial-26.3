package net.twostone13c.tutorialmod.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.twostone13c.tutorialmod.TutorialMod;
import net.twostone13c.tutorialmod.block.custom.*;
import org.jspecify.annotations.NonNull;

import java.util.function.Consumer;
import java.util.function.Function;

public class ModBlocks {
	public static final Block FLUORITE_BLOCK = registerBlock("fluorite_block",
			properties -> new Block(properties.strength(4f)
					.requiresCorrectToolForDrops().sound(BlockSoundSets.AMETHYST_BLOCK)));
	public static final Block FLUORITE_STAIRS = registerBlock("fluorite_stairs",
			properties -> new StairBlock(ModBlocks.FLUORITE_BLOCK.defaultBlockState() ,properties.strength(4f)
					.requiresCorrectToolForDrops().sound(BlockSoundSets.AMETHYST_BLOCK)));
	public static final Block FLUORITE_SLAB = registerBlock("fluorite_slab",
			properties -> new SlabBlock(properties.strength(4f)
					.requiresCorrectToolForDrops().sound(BlockSoundSets.AMETHYST_BLOCK)));

	public static final Block FLUORITE_BUTTON = registerBlock("fluorite_button",
			properties -> new ButtonBlock(BlockSetType.IRON, 20, properties.strength(4f)
					.sound(BlockSoundSets.AMETHYST_BLOCK).noCollision()));
	public static final Block FLUORITE_PRESSURE_PLATE = registerBlock("fluorite_pressure_plate",
			properties -> new PressurePlateBlock(BlockSetType.IRON, properties
					.sound(BlockSoundSets.AMETHYST_BLOCK)
					.mapColor(MapColor.COLOR_BLUE)
					.forceSolidOn()
					.instrument(NoteBlockInstrument.BASS)
					.noCollision()
					.strength(0.5F)
					.pushReaction(PushReaction.POPPED)));

	public static final Block FLUORITE_DOOR = registerBlock("fluorite_door",
			properties -> new DoorBlock(BlockSetType.IRON, properties.destroyTime(3f)
					.requiresCorrectToolForDrops().noOcclusion()));
	public static final Block FLUORITE_TRAPDOOR = registerBlock("fluorite_trapdoor",
			properties -> new TrapDoorBlock(BlockSetType.IRON, properties.destroyTime(3f)
					.requiresCorrectToolForDrops().noOcclusion()));


	public static final Block FLUORITE_FENCE = registerBlock("fluorite_fence",
			properties -> new FenceBlock(properties.strength(4f)
					.requiresCorrectToolForDrops().sound(BlockSoundSets.AMETHYST_BLOCK)));
	public static final Block FLUORITE_FENCE_GATE = registerBlock("fluorite_fence_gate",
			properties -> new FenceGateBlock(WoodType.ACACIA ,properties.strength(4f)
					.requiresCorrectToolForDrops().sound(BlockSoundSets.AMETHYST_BLOCK)));
	public static final Block FLUORITE_WALL = registerBlock("fluorite_wall",
			properties -> new WallBlock(properties.strength(4f)
					.requiresCorrectToolForDrops().sound(BlockSoundSets.AMETHYST_BLOCK)));

	public static final Block RAW_FLUORITE_BLOCK = registerBlock("raw_fluorite_block",
			properties -> new Block(properties.strength(3f)
					.requiresCorrectToolForDrops()));

	public static final Block FLUORITE_ORE = registerBlock("fluorite_ore",
			properties -> new DropExperienceBlock(UniformInt.of(2, 5),
					properties.strength(3f).requiresCorrectToolForDrops().sound(BlockSoundSets.STONE)));
	public static final Block FLUORITE_DEEPSLATE_ORE = registerBlock("fluorite_deepslate_ore",
			properties -> new DropExperienceBlock(UniformInt.of(3, 6),
					properties.strength(4f).requiresCorrectToolForDrops().sound(BlockSoundSets.DEEPSLATE)));

	public static final Block FLUORITE_NETHER_ORE = registerBlock("fluorite_nether_ore",
			properties -> new DropExperienceBlock(UniformInt.of(5, 10),
					properties.strength(3f).requiresCorrectToolForDrops().sound(BlockSoundSets.NETHER_GOLD_ORE)));
	public static final Block FLUORITE_END_ORE = registerBlock("fluorite_end_ore",
			properties -> new DropExperienceBlock(UniformInt.of(10, 15),
					properties.strength(6f).requiresCorrectToolForDrops()));

	public static final Block FLUORITE_BRICKS = registerBlock("fluorite_bricks",
			properties -> new Block(properties
					.strength(4, 6)
					.requiresCorrectToolForDrops()
					.sound(BlockSoundSets.DEEPSLATE_BRICKS)));

	public static final Block MAGIC_BLOCK = registerBlock("magic_block",
			properties -> new MagicBlock(properties
					.strength(2f)
					.requiresCorrectToolForDrops()
					.sound(BlockSoundSets.AMETHYST_BLOCK)), Component.translatable("tooltip.tutorialmod.magic_block"));
	
	public static final Block FLUORITE_LAMP = registerBlock("fluorite_lamp",
			properties -> new FluoriteLampBlock(properties
					.strength(3f)
					.requiresCorrectToolForDrops()
					.lightLevel(blockState -> blockState.getValue(FluoriteLampBlock.CLICKED) ? 15 : 0)));
	
	public static final Block PEDESTAL_BLOCK = registerBlock("pedestal",
			properties -> new PedestalBlock(properties.strength(3f).requiresCorrectToolForDrops()));
	
	public static final Block STRAWBERRY_CROP = registerBlockWithoutBlockItem("strawberry_crop",
			properties -> new StrawberryCropBlock(properties
					.noCollision()
					.randomTicks()
					.instabreak()
					.sound(BlockSoundSets.CROP)
					.pushReaction(PushReaction.POPPED)));

	public static final Block HONEY_BERRY_BUSH = registerBlockWithoutBlockItem("honey_berry_bush",
			properties -> new HoneyBerryBushBlock(properties
					.randomTicks()
					.instabreak()
					.sound(BlockSoundSets.SWEET_BERRY_BUSH)
					.pushReaction(PushReaction.POPPED)));

	public static final Block RICE_CROP = registerBlockWithoutBlockItem("rice_crop",
			properties -> new RiceCropBlock(properties
					.noCollision()
					.randomTicks()
					.instabreak()
					.sound(BlockSoundSets.CROP)
					.pushReaction(PushReaction.POPPED)));
	
	private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function, Component... tooltips) {
		Block toRegister 
				= function.apply(BlockBehaviour.Properties.of().setId(
						ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(
								TutorialMod.MOD_ID, name
						))
		));
		registerBlockItem(name, toRegister, tooltips);
		return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(
			TutorialMod.MOD_ID, name	
		), toRegister);
	}
	
	private static void registerBlockItem(String name, Block block, Component... tooltips) {
		Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID, name),
				new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
						.setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath
								(TutorialMod.MOD_ID, name)))) {
					@Override
					public void appendHoverText(@NonNull ItemStack itemStack, @NonNull TooltipContext context, @NonNull TooltipDisplay display,
					                            @NonNull Consumer<Component> builder, @NonNull TooltipFlag tooltipFlag) {
						for (var component : tooltips)
							builder.accept(component);

						super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
					}
				});
	}

	private static Block registerBlockWithoutBlockItem(String name, Function<BlockBehaviour.Properties, Block> function) {
		Block toRegister
				= function.apply(BlockBehaviour.Properties.of().setId(
				ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(
						TutorialMod.MOD_ID, name
				))
		));
		return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(
				TutorialMod.MOD_ID, name
		), toRegister);
	}
	
	private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
		Block toRegister
				= function.apply(BlockBehaviour.Properties.of().setId(
				ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(
						TutorialMod.MOD_ID, name
				))
		));
		registerBlockItem(name, toRegister);
		return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(
				TutorialMod.MOD_ID, name
		), toRegister);
	}

	private static void registerBlockItem(String name, Block block) {
		Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID, name),
				new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
						.setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath
								(TutorialMod.MOD_ID, name)))));
	}
	
	public static void registerModBlocks() {
		TutorialMod.LOGGER.info("Registering Blocks for " + TutorialMod.MOD_ID);
	}
}
