package com.gtlugo.ampere.standard.client;

import com.gtlugo.ampere.standard.AmpereStandard;
import com.mojang.logging.LogUtils;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import org.slf4j.Logger;

// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = AmpereStandard.MOD_ID, value = Dist.CLIENT)
public class Client {
  private static final Logger LOGGER = LogUtils.getLogger();

  @SubscribeEvent
  public static void onClientSetup(FMLClientSetupEvent event) {
    // Some client setup code
    LOGGER.info("Ampere Client Setup");
  }
}