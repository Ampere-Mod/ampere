package com.gtlugo.ampere.datagen;

import com.gtlugo.ampere.Ampere;
import net.minecraft.core.Holder;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
  protected ModBlockLootTableProvider(/* Set<Item> explosionResistant, FeatureFlagSet enabledFeatures, */ Context output) {
    super(Set.of(), FeatureFlags.REGISTRY.allFlags(), output);
  }

  @Override
  protected void generate() {
    dropSelf(Ampere.Blocks.FURNACE.get());
    dropSelf(Ampere.Blocks.POWER_PLANT.get());
    dropSelf(Ampere.Blocks.WIRE.get());
  }

  @Override
  protected @NotNull Iterable<Block> getKnownBlocks() {
    return Ampere.BLOCK_REGISTRY
      .getEntries()
      .stream()
      .map(Holder::value)::iterator;
  }
}
