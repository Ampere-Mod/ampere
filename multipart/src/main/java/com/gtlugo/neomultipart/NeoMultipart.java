package com.gtlugo.neomultipart;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(NeoMultipart.MODID)
public class NeoMultipart {
  public static final String MODID = "neomultipart";
  public static final Logger LOGGER = LogUtils.getLogger();

  public NeoMultipart(IEventBus modEventBus, ModContainer modContainer) {

  }
}
