package net.twostone13c.tutorialmod.block;

import com.mojang.datafixers.types.Func;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockCollisions;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.twostone13c.tutorialmod.TutorialMod;

import java.util.function.Function;

public class ModBlocks {
	public static final Block FLUORITE_BLOCK = registerBlock("fluorite_block",
			properties -> new Block(properties.strength(4f)
					.requiresCorrectToolForDrops().sound(SoundType.AMETHYST)));
	
	public static final Block RAW_FLUORITE_BLOCK = registerBlock("raw_fluorite_block",
			properties -> new Block(properties.strength(3f)
					.requiresCorrectToolForDrops()));
	
	public static final Block FLUORITE_ORE = registerBlock("fluorite_ore",
			properties -> new Block(properties.strength(3f)
					.requiresCorrectToolForDrops()));

	public static final Block END_FLUORITE_ORE = registerBlock("end_fluorite_ore",
			properties -> new Block(properties.strength(3f, 9f)
					.requiresCorrectToolForDrops()));

	public static final Block NETHER_FLUORITE_ORE = registerBlock("nether_fluorite_ore",
			properties -> new Block(properties.strength(0.4f, 0.4f)
					.requiresCorrectToolForDrops()));
	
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
