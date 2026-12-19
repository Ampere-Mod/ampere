package com.gtlugo.ampere.standard.common;

import com.gtlugo.ampere.standard.AmpereStandard;

import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class Tags {
  public static class Blocks {
    public static final TagKey<Block> WIRE_CONNECTABLE = tag("wire_connectable");

    private static TagKey<Block> tag(String name) {
      return BlockTags.create(Identifier.fromNamespaceAndPath(AmpereStandard.MOD_ID, name));
    }
  }

  public static class Items {
    @SuppressWarnings("unused")
    private static TagKey<Block> tag(String name) {
      return BlockTags.create(Identifier.fromNamespaceAndPath(AmpereStandard.MOD_ID, name));
    }
  }
}
