package net.twostone13c.tutorialmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.twostone13c.tutorialmod.item.ModItems;
import net.twostone13c.tutorialmod.tags.ModTags;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends FabricTagsProvider.ItemTagsProvider {
	public ModItemTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
		super(output, registryLookupFuture);
	}

	@Override
	protected void addTags(HolderLookup.@NonNull Provider registries) {
		builder(ModTags.Items.TRANSFORMABLE_ITEMS)
				.add(key(ModItems.FLUORITE))
				.add(key(Items.IRON_INGOT))
				.add(key(Items.COAL))
				.add(key(Items.BRICK));

		builder(ModTags.Items.OBSIDIAN_TOOL_MATERIALS)
				.add(key(Items.OBSIDIAN));

		builder(ModTags.Items.BEDROCK_TOOL_MATERIALS)
				.add(key(Items.BEDROCK));

		builder(ModTags.Items.FLUORITE_REPAIR)
				.add(key(ModItems.FLUORITE));

		builder(ItemTags.SWORDS)
				.add(key(ModItems.FLUORITE_SWORD));

		builder(ItemTags.PICKAXES)
				.add(key(ModItems.OBSIDIAN_PICKAXE))
				.add(key(ModItems.BEDROCK_PICKAXE))
				.add(key(ModItems.FLUORITE_PICKAXE));

		builder(ItemTags.SHOVELS)
				.add(key(ModItems.FLUORITE_SHOVEL));

		builder(ItemTags.AXES)
				.add(key(ModItems.FLUORITE_AXE));

		builder(ItemTags.HOES)
				.add(key(ModItems.FLUORITE_HOE));

		builder(ItemTags.SPEARS)
				.add(key(ModItems.FLUORITE_SPEAR));

		builder(ItemTags.HEAD_ARMOR)
				.add(key(ModItems.FLUORITE_HELMET));
		
		builder(ItemTags.CHEST_ARMOR)
				.add(key(ModItems.FLUORITE_CHESTPLATE));
		
		builder(ItemTags.LEG_ARMOR)
				.add(key(ModItems.FLUORITE_LEGGINGS));
		
		builder(ItemTags.FOOT_ARMOR)
				.add(key(ModItems.FLUORITE_BOOTS));
		
		builder(ItemTags.BOW_ENCHANTABLE)
				.add(key(ModItems.KAUPEN_BOW));

	}

	private ResourceKey<Item> key(Item item) {
		return BuiltInRegistries.ITEM.getResourceKey(item).orElseThrow();
	}
}
