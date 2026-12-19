package com.gtlugo.ampere.standard;

import com.gtlugo.ampere.standard.common.block.BlockEntities;
import com.gtlugo.ampere.standard.common.block.FurnaceBlock;
import com.gtlugo.ampere.standard.common.block.ModBlock;
import com.gtlugo.ampere.standard.common.block.PowerPlantBlock;
import com.gtlugo.ampere.standard.common.block.wire.WireBlock;
import com.gtlugo.ampere.standard.common.item.ModItem;
import com.gtlugo.ampere.standard.common.item.ProbeItem;
import com.gtlugo.ampere.standard.common.item.IconItem;
import com.mojang.logging.LogUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

import java.util.function.Function;

@Mod(AmpereStandard.MOD_ID)
public class AmpereStandard {
  private static final Logger LOGGER = LogUtils.getLogger();

  public static final String MOD_ID = "ampere";

  public static final DeferredRegister.Blocks BLOCK_REGISTRY = DeferredRegister.createBlocks(AmpereStandard.MOD_ID);
  public static final DeferredRegister.Items ITEM_REGISTRY = DeferredRegister.createItems(AmpereStandard.MOD_ID);

  public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister
      .create(Registries.CREATIVE_MODE_TAB, MOD_ID);
  public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CREATIVE_TAB = CREATIVE_MODE_TABS.register(
      MOD_ID + "_tab",
      () -> CreativeModeTab
          .builder()
          .title(Component.translatable(MOD_ID + ".creative_tab"))
          .withTabsBefore(CreativeModeTabs.OP_BLOCKS)
          .icon(() -> Items.ICON.get().getDefaultInstance())
          .displayItems((parameters, output) -> {
            output.accept(Items.SCREWDRIVER.get());
            output.accept(Items.PROBE.get());
            output.accept(Blocks.WIRE.get());
            output.accept(Blocks.FURNACE.get());
            output.accept(Blocks.POWER_PLANT.get());
          })
          .build());

  public AmpereStandard(IEventBus modEventBus, ModContainer modContainer) {
    modEventBus.addListener(this::commonSetup);

    CREATIVE_MODE_TABS.register(modEventBus);
    Items.register(modEventBus);
    Blocks.register(modEventBus);
    BlockEntities.register(modEventBus);

    NeoForge.EVENT_BUS.register(this);
    modContainer.registerConfig(ModConfig.Type.LOCAL, Config.SPEC);
  }

  private void commonSetup(final FMLCommonSetupEvent event) {
    LOGGER.info("Ampere Common Setup");
  }

  @SubscribeEvent
  public void onServerStarting(ServerStartingEvent event) {
    LOGGER.info("Ampere Server Startup");
  }

  public enum Blocks {
    FURNACE("furnace", FurnaceBlock::new),
    POWER_PLANT("power_plant", PowerPlantBlock::new),
    WIRE("wire", WireBlock::new);

    private final DeferredBlock<ModBlock> block;

    Blocks(String name, Function<BlockBehaviour.Properties, ModBlock> block) {
      this.block = registerBlock(name, block);
    }

    public static void register(IEventBus event_bus) {
      AmpereStandard.BLOCK_REGISTRY.register(event_bus);
    }

    private static <T extends ModBlock> DeferredBlock<T> registerBlock(String name,
        Function<BlockBehaviour.Properties, T> block) {
      DeferredBlock<T> b = AmpereStandard.BLOCK_REGISTRY.registerBlock(name, block);
      registerBlockItem(name, b);
      return b;
    }

    private static <T extends ModBlock> void registerBlockItem(String name, DeferredBlock<T> block) {
      AmpereStandard.ITEM_REGISTRY.registerItem(
          name,
          properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));
    }

    public ModBlock get() {
      return this.block.get();
    }

    public DeferredBlock<?> deferred() {
      return this.block;
    }
  }

  public enum Items {
    ICON("icon", IconItem::new),
    SCREWDRIVER("screwdriver", IconItem::new),
    PROBE("probe", ProbeItem::new);

    private final DeferredItem<ModItem> item;

    Items(String name, Function<Item.Properties, ModItem> item) {
      this.item = AmpereStandard.ITEM_REGISTRY.registerItem(name, item);
    }

    public static void register(IEventBus event_bus) {
      AmpereStandard.ITEM_REGISTRY.register(event_bus);
    }

    public ModItem get() {
      return this.item.get();
    }
  }
}
