package thearchivist.mods.redstoneextended.fabric.client;

import net.blay09.mods.balm.api.EmptyLoadContext;
import net.blay09.mods.balm.api.client.BalmClient;
import net.fabricmc.api.ClientModInitializer;
import thearchivist.mods.redstoneextended.RedstoneExtended;
import thearchivist.mods.redstoneextended.client.RedstoneExtendedClient;

public class FabricRedstoneExtendedClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BalmClient.initializeMod(RedstoneExtended.MOD_ID, EmptyLoadContext.INSTANCE, RedstoneExtendedClient::initialize);
    }
}
