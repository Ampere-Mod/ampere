package com.gtlugo.ampere.standard.datagen;
  
import java.util.List;
import java.util.Set;

import com.gtlugo.ampere.standard.AmpereStandard;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = AmpereStandard.MOD_ID)
public class DataGen {
  @SubscribeEvent
  public static void gatherDataRegistryEntries(GatherDataRegistryEntriesEvent event) {
    event.gatherFor(AmpereStandard.MOD_ID, Identifier.DEFAULT_NAMESPACE)
        .add(Registries.LOOT_TABLE, new LootTableProvider(Set.of(), List.of(
            new LootTableProvider.SubProviderEntry(ModBlockLootTableProvider::new, LootContextParamSets.BLOCK))))
        // .add(Registries.ADVANCEMENT, ModAdvancements::new)
        .add(ModRecipeProvider.create());
  }

  @SubscribeEvent
  public static void gatherClientData(GatherDataEvent.Client event) {
    event.createProvider(ModModelProvider::new);
    event.createProvider(ModBlockTagProvider::new);
  }
}
