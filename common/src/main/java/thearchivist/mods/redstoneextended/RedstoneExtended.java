package thearchivist.mods.redstoneextended;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.blay09.mods.balm.api.Balm;
import net.minecraft.resources.ResourceLocation;
import thearchivist.mods.redstoneextended.registries.REBlockEntities;
import thearchivist.mods.redstoneextended.registries.REBlocks;
import thearchivist.mods.redstoneextended.registries.REMenuScreens;
import thearchivist.mods.redstoneextended.registries.REMenuTypes;

public class RedstoneExtended {

    public static final Logger logger = LogUtils.getLogger();

    public static final String MOD_ID = "redstoneextended";

    public static void initialize() {
        // RedstoneExtendedConfig.initialize();
        // RENetworking.initialize(Balm.getNetworking());
        REBlocks.initialize(Balm.getBlocks());
        REBlockEntities.initialize(Balm.getBlockEntities());
        // REItems.initialize(Balm.getItems());
        REMenuTypes.initialize(Balm.getMenus());
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MOD_ID, path);
    }

}
