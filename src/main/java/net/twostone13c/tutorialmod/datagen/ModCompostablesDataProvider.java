package net.twostone13c.tutorialmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.twostone13c.tutorialmod.TutorialMod;

import java.util.concurrent.CompletableFuture;

public class ModCompostablesDataProvider extends FabricDynamicRegistryProvider {
    public static final ResourceKey<ContextIntProvider> STRAWBERRY_COMPOSTABLE =
            ResourceKey.create(
                    Registries.CONTEXT_INT_PROVIDER,
                    Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID, "strawberry_compostable")
            );

    public static final ResourceKey<ContextIntProvider> STRAWBERRY_SEED_COMPOSTABLE =
            ResourceKey.create(
                    Registries.CONTEXT_INT_PROVIDER,
                    Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID, "strawberry_seed_compostable")
            );

    public ModCompostablesDataProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider registries, Entries entries) {
        HolderGetter<Block> blocks = registries.lookupOrThrow(Registries.BLOCK);

        entries.add(STRAWBERRY_COMPOSTABLE, ContextIntProviders.compostable(blocks, 45));
        entries.add(STRAWBERRY_SEED_COMPOSTABLE, ContextIntProviders.compostable(blocks, 15));
    }

    @Override
    public String getName() {
        return "Tutorialmod Compostables Data";
    }
}
