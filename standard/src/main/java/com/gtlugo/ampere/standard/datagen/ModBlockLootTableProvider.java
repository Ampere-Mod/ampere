package com.gtlugo.ampere.standard.datagen;

import net.minecraft.core.Holder;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

import com.gtlugo.ampere.standard.AmpereStandard;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
  protected ModBlockLootTableProvider(
      /* Set<Item> explosionResistant, FeatureFlagSet enabledFeatures, */ Context output) {
    super(Set.of(), FeatureFlags.REGISTRY.allFlags(), output);
  }

  @Override
  protected void generate() {
    dropSelf(AmpereStandard.Blocks.FURNACE.get());
    dropSelf(AmpereStandard.Blocks.POWER_PLANT.get());
    dropSelf(AmpereStandard.Blocks.WIRE.get());
  }

  @Override
  protected @NotNull Iterable<Block> getKnownBlocks() {
    return AmpereStandard.BLOCK_REGISTRY
        .getEntries()
        .stream()
        .map(Holder::value)::iterator;
  }
}
