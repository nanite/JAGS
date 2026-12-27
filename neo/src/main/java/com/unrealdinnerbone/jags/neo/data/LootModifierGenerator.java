package com.unrealdinnerbone.jags.neo.data;

import com.unrealdinnerbone.jags.JAGSRegistry;
import com.unrealdinnerbone.trenzalore.events.AddItemModifier;
import com.unrealdinnerbone.trenzalore.lib.IDUtils;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class LootModifierGenerator extends GlobalLootModifierProvider {

    public LootModifierGenerator(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
        super(packOutput, registries);
    }

    @Override
    protected void start() {
        add("grass_seed", new AddItemModifier(
                createChanceCondition(0.1f, IDUtils.id("minecraft", "blocks/short_grass")), IGlobalLootModifier.DEFAULT_PRIORITY, new ItemStackTemplate(JAGSRegistry.GRASS_SEED.getEntry().get())));
    }

    public static Optional<Holder<LootItemCondition>> createChanceCondition(float chance, Identifier table) {
        return Optional.of(Holder.direct(LootItemRandomChanceCondition.randomChance(chance).and(LootTableIdCondition.builder(table)).build()));
    }
}
