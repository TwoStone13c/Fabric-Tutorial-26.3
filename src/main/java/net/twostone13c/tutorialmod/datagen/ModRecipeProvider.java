package net.twostone13c.tutorialmod.datagen;

import com.sun.jna.platform.win32.WinUser;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.twostone13c.tutorialmod.block.ModBlocks;
import net.twostone13c.tutorialmod.item.ModItems;
import org.jspecify.annotations.NonNull;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
	public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(output, registriesFuture);
	}

	@Override
	protected @NonNull RecipeProvider createRecipeProvider(HolderLookup.@NonNull Provider registries,
														   @NonNull BootstrapContext<Recipe<?>> recipes,
														   @NonNull BootstrapContext<Advancement> advancements) {
		return new RecipeProvider(recipes, advancements) {
			@Override
			public void buildRecipes() {
				List<ItemLike> FLUORITE_SMELTABLES = List.of(
						ModItems.RAW_FLUORITE, ModBlocks.FLUORITE_ORE,
						ModBlocks.FLUORITE_DEEPSLATE_ORE, ModBlocks.FLUORITE_END_ORE,
						ModBlocks.FLUORITE_NETHER_ORE
				);
				
				oreSmelting(
						FLUORITE_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS,
						ModItems.FLUORITE, 5, 150, "fluorite"
				);
				oreBlasting(
						FLUORITE_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.BLOCKS,
						ModItems.FLUORITE, 2.5f, 75, "fluorite"
				);
				
				nineBlockStorageRecipes(
						RecipeCategory.MISC, ModItems.FLUORITE, RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLUORITE_BLOCK
				);
				nineBlockStorageRecipes(
						RecipeCategory.MISC, ModItems.RAW_FLUORITE, RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_FLUORITE_BLOCK
				);
				
				shapeless(RecipeCategory.MISC, ModItems.FLUORITE, 4)
						.requires(ModItems.FLUORITE)
						.requires(Items.STICK)
						.unlockedBy(getHasName(ModItems.FLUORITE), has(ModItems.FLUORITE))
						.unlockedBy(getHasName(Items.STICK), has(Items.STICK))
						.group("fluorite")
						.save(output, "fluorite_quadrupler");
			}
		};
	}

	@Override
	public @NonNull String getName() {
		return "Tutorialmod Recipes";
	}
}