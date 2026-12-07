package thearchivist.mods.redstoneextended.fabric.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.world.item.Items;
import thearchivist.mods.redstoneextended.RedstoneExtended;
import thearchivist.mods.redstoneextended.registries.REBlocks;
import thearchivist.mods.redstoneextended.registries.REItems;

import java.util.function.Consumer;

import static net.minecraft.data.recipes.ShapedRecipeBuilder.shaped;
import static net.minecraft.data.recipes.ShapelessRecipeBuilder.shapeless;

public class RERecipeProvider extends FabricRecipeProvider {
    public RERecipeProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void buildRecipes(Consumer<FinishedRecipe> exporter) {
        shaped(RecipeCategory.DECORATIONS, REBlocks.clockCircuitBlock)
                .pattern("DDD")
                .pattern("SSS")
                .pattern("DDD")
                .define('D', Items.DIAMOND)
                .define('S', Items.STICK)
                .unlockedBy("has_diamond", has(Items.DIAMOND))
                .save(exporter);

        // shapeless(RecipeCategory.DECORATIONS, REItems.yourItem)
        //         .requires(Items.DIAMOND)
        //         .requires(Items.BONE_MEAL)
        //         .unlockedBy("has_bone_meal", has(Items.BONE_MEAL))
        //         .save(exporter);
    }

    @Override
    public String getName() {
        return RedstoneExtended.MOD_ID;
    }
}
