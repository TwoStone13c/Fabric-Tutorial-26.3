package net.twostone13c.tutorialmod;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.twostone13c.tutorialmod.datagen.ModBLockTagsProvider;
import net.twostone13c.tutorialmod.datagen.ModBlockLootTableProvider;
import net.twostone13c.tutorialmod.datagen.ModModelProvider;
import net.twostone13c.tutorialmod.datagen.ModRecipeProvider;

public class TutorialModDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		var pack = fabricDataGenerator.createPack();
		
		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModBLockTagsProvider::new);
		pack.addProvider(ModBlockLootTableProvider::new);
		pack.addProvider(ModRecipeProvider::new);
	}
}
