package com.gtlugo.ampere.standard.datagen;

import com.gtlugo.ampere.standard.common.Tags;
import com.gtlugo.ampere.standard.AmpereStandard;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
  public ModBlockTagProvider(
      PackOutput output,
      CompletableFuture<HolderLookup.Provider> lookupProvider) {
    super(output, lookupProvider, AmpereStandard.MOD_ID);
  }

  @Override
  protected void addTags(HolderLookup.@NotNull Provider provider) {
    tag(Tags.Blocks.WIRE_CONNECTABLE)
        .add(AmpereStandard.Blocks.POWER_PLANT.deferred().key())
        .add(AmpereStandard.Blocks.FURNACE.deferred().key());
  }
}
