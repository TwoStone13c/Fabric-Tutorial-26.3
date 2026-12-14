package net.twostone13c.tutorialmod.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.twostone13c.tutorialmod.TutorialMod;
import net.twostone13c.tutorialmod.datagen.ModFuelsDataProvider;
import net.twostone13c.tutorialmod.food.ModFoods;
import net.twostone13c.tutorialmod.item.custom.BedrockPickaxeItem;
import net.twostone13c.tutorialmod.item.custom.ChiselItem;
import org.jspecify.annotations.NonNull;

import java.util.function.Consumer;
import java.util.function.Function;

public class ModItems {
	public static final Item FLUORITE = registerItem("fluorite", Item::new);
	public static final Item RAW_FLUORITE = registerItem("raw_fluorite", Item::new);
	
	public static final Item CHISEL = registerItem("chisel", properties -> new ChiselItem(properties.
			durability(450)));

	public static final Item STRAWBERRY = registerItem("strawberry", properties -> new Item(properties
			.food(ModFoods.STRAWBERRY, ModFoods.STRAWBERRY_CONSUMABLE)) {
		@Override
		public void appendHoverText(@NonNull ItemStack itemStack, @NonNull TooltipContext context, @NonNull TooltipDisplay display,
		                            @NonNull Consumer<Component> builder, @NonNull TooltipFlag tooltipFlag) {
			builder.accept(Component.translatable("tooltip.tutorialmod.strawberry"));

			super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
		}
	});

	public static final Item OBSIDIAN_PICKAXE = registerItem("obsidian_pickaxe", properties -> new Item(properties
			.pickaxe(ModToolMaterials.OBSIDIAN, 5.0f, -1.8f)));

	public static final Item BEDROCK_PICKAXE = registerItem("bedrock_pickaxe", properties -> new BedrockPickaxeItem(properties
			.pickaxe(ModToolMaterials.BEDROCK, 15.0f, -0.5f)));

	public static final Item COMBUSTIBLE_SPORES = registerItem("combustible_spores", properties -> new Item(properties
			.cookingFuel(ModFuelsDataProvider.COMBUSTIBLE_SPORES_BURN_TIME)
			.stacksTo(16)));

	private static Item registerItem(String name, Function<Item.Properties, Item> function) {
		return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID, name),
				function.apply(new Item.Properties().setId(
						ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(
								TutorialMod.MOD_ID, name)))));
	}
	
	public static void registerModItems() {
		TutorialMod.LOGGER.info("Registering Mod Items for " + TutorialMod.MOD_ID);

		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(
				output -> {
					output.accept(OBSIDIAN_PICKAXE);
					output.accept(BEDROCK_PICKAXE);
				}
		);

		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(
				output -> {
					output.accept(FLUORITE);
					output.accept(RAW_FLUORITE);
				});
	}
	
}
