package thearchivist.mods.redstoneextended.fabric;

import net.blay09.mods.balm.api.Balm;
import net.blay09.mods.balm.api.EmptyLoadContext;
import net.fabricmc.api.ModInitializer;
import thearchivist.mods.redstoneextended.RedstoneExtended;

public class FabricRedstoneExtended implements ModInitializer {
    @Override
    public void onInitialize() {
        Balm.initializeMod(RedstoneExtended.MOD_ID, EmptyLoadContext.INSTANCE, RedstoneExtended::initialize);
    }
}
