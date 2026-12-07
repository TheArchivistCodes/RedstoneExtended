package thearchivist.mods.redstoneextended.fabric.datagen;

import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.model.*;
import thearchivist.mods.redstoneextended.block.REBlocks;
import thearchivist.mods.redstoneextended.item.REItems;

public class REModelProvider extends FabricModelProvider {
    public REModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
        // TODO
        blockStateModelGenerator.createGenericCube(REBlocks.clockCircuitBlock);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
        itemModelGenerator.generateFlatItem(REItems.yourItem, ModelTemplates.FLAT_ITEM);
    }

}
