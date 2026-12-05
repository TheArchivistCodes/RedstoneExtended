package thearchivist.mods.redstoneextended.fabric.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import thearchivist.mods.redstoneextended.registries.REBlocks;

public class REBlockLootTableProvider extends FabricBlockLootTableProvider {
    protected REBlockLootTableProvider(FabricDataOutput dataOutput) {
        super(dataOutput);
    }

    @Override
    public void generate() {
        dropSelf(REBlocks.clockCircuitBlock);
    }
}
