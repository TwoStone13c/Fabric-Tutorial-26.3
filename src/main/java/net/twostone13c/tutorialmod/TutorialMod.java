package net.twostone13c.tutorialmod;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;
import net.twostone13c.tutorialmod.block.ModBlocks;
import net.twostone13c.tutorialmod.creativemodetab.ModCreativeModeTabs;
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
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
