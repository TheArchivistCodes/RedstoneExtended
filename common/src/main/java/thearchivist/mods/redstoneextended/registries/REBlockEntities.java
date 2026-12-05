package thearchivist.mods.redstoneextended.registries;

import net.blay09.mods.balm.api.DeferredObject;
import net.blay09.mods.balm.api.block.BalmBlockEntities;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import thearchivist.mods.redstoneextended.RedstoneExtended;
import thearchivist.mods.redstoneextended.block.entity.ClockCircuitBlockEntity;

public class REBlockEntities {
    public static DeferredObject<BlockEntityType<ClockCircuitBlockEntity>> clockCircuitBlockEntity;

    public static void initialize(BalmBlockEntities blockEntities) {
        clockCircuitBlockEntity = blockEntities.registerBlockEntity(RedstoneExtended.id("clock_circuit_block"), ClockCircuitBlockEntity::new, () -> new Block[]{REBlocks.clockCircuitBlock});
    }
}
