package thearchivist.mods.redstoneextended.client;

import net.blay09.mods.balm.api.client.BalmClient;
import thearchivist.mods.redstoneextended.registries.REScreens;

public class RedstoneExtendedClient {
    public static void initialize() {
        // REKeyMappings.initialize();
        REScreens.initialize(BalmClient.getScreens());
    }
}
