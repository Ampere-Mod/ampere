package com.gtlugo.ampere.standard.datagen;

import net.minecraft.advancements.Advancement;
import net.minecraft.core.registries.MultiRegistryBootstrap;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.crafting.Recipe;

public class ModRecipeProvider extends RecipeProvider {
  public ModRecipeProvider(BootstrapContext<Recipe<?>> recipeContext,
      BootstrapContext<Advancement> advancementContext) {
    super(recipeContext, advancementContext);
  }

  public static MultiRegistryBootstrap create() {
    return RecipeProvider.asBootstrap(ModRecipeProvider::new);
  }

  @Override
  protected void buildRecipes() {

  }
}
