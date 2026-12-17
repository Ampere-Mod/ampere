package com.gtlugo.ampere.datagen;

import com.gtlugo.ampere.AmpereStandard;
import com.gtlugo.ampere.common.block.wire.WireBlock;
import com.gtlugo.ampere.common.block.wire.WireSide;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.blockstates.MultiPartGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public class ModModelProvider extends ModelProvider {
  public ModModelProvider(PackOutput output) {
    super(output, AmpereStandard.MOD_ID);
  }

  @Override
  protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
    itemModels.generateFlatItem(AmpereStandard.Items.ICON.get(), ModelTemplates.FLAT_ITEM);
    itemModels.generateFlatItem(AmpereStandard.Items.SCREWDRIVER.get(), ModelTemplates.FLAT_ITEM);
    itemModels.generateFlatItem(AmpereStandard.Items.PROBE.get(), ModelTemplates.FLAT_ITEM);

    machine(blockModels, AmpereStandard.Blocks.FURNACE);
    machine(blockModels, AmpereStandard.Blocks.POWER_PLANT);

    cable(blockModels, itemModels);
  }

  private void machine(BlockModelGenerators blockModels, AmpereStandard.Blocks block) {
    blockModels.registerSimpleItemModel(block.get(), modLocation("block/machine"));
    blockModels.blockStateOutput.accept(
        MultiVariantGenerator.dispatch(
            block.get(),
            BlockModelGenerators.plainVariant(modLocation("block/machine"))).with(
                PropertyDispatch.modify(BlockStateProperties.HORIZONTAL_FACING)
                    .select(Direction.NORTH, BlockModelGenerators.NOP)
                    .select(Direction.EAST, BlockModelGenerators.Y_ROT_90)
                    .select(Direction.SOUTH, BlockModelGenerators.Y_ROT_180)
                    .select(Direction.WEST, BlockModelGenerators.Y_ROT_270)));
  }

  private void cable(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
    itemModels.generateFlatItem(AmpereStandard.Blocks.WIRE.get().asItem(), ModelTemplates.FLAT_ITEM);

    blockModels.blockStateOutput.accept(
        MultiPartGenerator.multiPart(AmpereStandard.Blocks.WIRE.get())
            .with(BlockModelGenerators.plainVariant(modLocation("block/wire_core")))
            .with(
                BlockModelGenerators.condition()
                    .term(WireBlock.NORTH_WIRE, WireSide.WIRE, WireSide.MACHINE),
                BlockModelGenerators.plainVariant(modLocation("block/wire_side")))
            .with(
                BlockModelGenerators.condition()
                    .term(WireBlock.SOUTH_WIRE, WireSide.WIRE, WireSide.MACHINE),
                BlockModelGenerators.plainVariant(modLocation("block/wire_side"))
                    .with(BlockModelGenerators.Y_ROT_180))
            .with(
                BlockModelGenerators.condition()
                    .term(WireBlock.EAST_WIRE, WireSide.WIRE, WireSide.MACHINE),
                BlockModelGenerators.plainVariant(modLocation("block/wire_side"))
                    .with(BlockModelGenerators.Y_ROT_90))
            .with(
                BlockModelGenerators.condition()
                    .term(WireBlock.WEST_WIRE, WireSide.WIRE, WireSide.MACHINE),
                BlockModelGenerators.plainVariant(modLocation("block/wire_side"))
                    .with(BlockModelGenerators.Y_ROT_270))
            .with(
                BlockModelGenerators.condition()
                    .term(WireBlock.UP_WIRE, WireSide.WIRE, WireSide.MACHINE),
                BlockModelGenerators.plainVariant(modLocation("block/wire_side"))
                    .with(BlockModelGenerators.X_ROT_270))
            .with(
                BlockModelGenerators.condition()
                    .term(WireBlock.DOWN_WIRE, WireSide.WIRE, WireSide.MACHINE),
                BlockModelGenerators.plainVariant(modLocation("block/wire_side"))
                    .with(BlockModelGenerators.X_ROT_90)));
  }
}
