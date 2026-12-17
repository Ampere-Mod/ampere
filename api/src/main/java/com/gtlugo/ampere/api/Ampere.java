package com.gtlugo.ampere.api;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(Ampere.MODID)
public class Ampere {
  public static final String MODID = "ampere_api";
  public static final Logger LOGGER = LogUtils.getLogger();

  public Ampere(IEventBus modEventBus, ModContainer modContainer) {

  }
}
