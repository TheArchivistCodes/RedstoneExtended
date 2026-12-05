package thearchivist.mods.redstoneextended.network.protocol;

import net.blay09.mods.balm.api.network.SyncConfigMessage;
import thearchivist.mods.redstoneextended.RedstoneExtendedConfig;

public class ClientboundConfigMessage extends SyncConfigMessage<RedstoneExtendedConfig> {
    public ClientboundConfigMessage(RedstoneExtendedConfig redstoneExtendedConfig) {
        super(redstoneExtendedConfig);
    }
}
