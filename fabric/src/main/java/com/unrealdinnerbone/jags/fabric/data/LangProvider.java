package com.unrealdinnerbone.jags.fabric.data;

import com.unrealdinnerbone.jags.JAGSRegistry;
import com.unrealdinnerbone.trenzalore.api.registry.RegistryEntry;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Item;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class LangProvider extends FabricLanguageProvider {

    protected LangProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider registryLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add(JAGSRegistry.GRASS_SEED.getEntry().get(), "Grass Seed");
        translationBuilder.add(JAGSRegistry.FAKE_GRASS_BLOCK_ITEM.getEntry().get(), "Fake Grass Block");
        translationBuilder.add("advancements.jags.root.description", "Plant a grass seed");
        translationBuilder.add("advancements.jags.root.title", "Is this what outside looks like?");

        for (Map.Entry<JAGSRegistry.FakeGrassType, RegistryEntry.ItemEntry<Item>> value : JAGSRegistry.FAKE_GRASS_BLOCK_ITEMS.entrySet()) {
            translationBuilder.add(value.getValue().getEntry().get(), "Fake Grass Block (" + value.getKey().getCapName() + ")");
        }
    }
}
