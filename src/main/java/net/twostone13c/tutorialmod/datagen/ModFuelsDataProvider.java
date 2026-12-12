package net.twostone13c.tutorialmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.providers.number.ints.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.twostone13c.tutorialmod.TutorialMod;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class ModFuelsDataProvider extends FabricDynamicRegistryProvider {
	public static final ResourceKey<ContextIntProvider> COMBUSTIBLE_SPORES_BURN_TIME =
			ResourceKey.create(
					Registries.CONTEXT_INT_PROVIDER,
					Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID, "combustible_spores_burn_time")
			);

	public ModFuelsDataProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(output, registriesFuture);
	}

	@Override
	protected void configure(HolderLookup.Provider registries, Entries entries) {
		registries.lookupOrThrow(Registries.CONTEXT_INT_PROVIDER);
		entries.add(COMBUSTIBLE_SPORES_BURN_TIME, new ConstantValue(800));
	}

	@Override
	public @NonNull String getName() {
		return "Tutorialmod Fuels Data";
	}
}