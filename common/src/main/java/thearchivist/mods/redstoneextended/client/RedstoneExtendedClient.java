package thearchivist.mods.redstoneextended.client;

import net.blay09.mods.balm.api.client.BalmClient;
import thearchivist.mods.redstoneextended.registries.REMenuScreens;

public class RedstoneExtendedClient {
    public static void initialize() {
        // REKeyMappings.initialize();
        REMenuScreens.initialize(BalmClient.getScreens());
    }
}
