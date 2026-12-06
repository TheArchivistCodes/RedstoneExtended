package thearchivist.mods.redstoneextended;

import net.blay09.mods.balm.api.Balm;
import net.blay09.mods.balm.api.config.reflection.Comment;
import net.blay09.mods.balm.api.config.reflection.Config;

@Config(RedstoneExtended.MOD_ID)
public class RedstoneExtendedConfig {

    @Comment("The maximum distance the player can be from a block without its menu closing")
    public int maxMenuDist = 8;

    public static void initialize() {
        Balm.getConfig().registerConfig(RedstoneExtendedConfig.class);
    }

    public static RedstoneExtendedConfig getActive() {
        return Balm.getConfig().getActiveConfig(RedstoneExtendedConfig.class);
    }
}
