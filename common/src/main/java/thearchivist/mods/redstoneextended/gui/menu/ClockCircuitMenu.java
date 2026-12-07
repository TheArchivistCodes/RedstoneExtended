package thearchivist.mods.redstoneextended.gui.menu;

import net.blay09.mods.balm.api.Balm;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import thearchivist.mods.redstoneextended.RedstoneExtendedConfig;
import thearchivist.mods.redstoneextended.block.entity.ClockCircuitBlockEntity;
import thearchivist.mods.redstoneextended.registries.REMenuTypes;

public class ClockCircuitMenu extends AbstractContainerMenu {
    public final ClockCircuitBlockEntity blockEntity;
    private final Level level;

    public ClockCircuitMenu(int syncId, Inventory inventory, FriendlyByteBuf buf) {
        super(REMenuTypes.clockCircuitMenu.get(), syncId);

        this.level = inventory.player.level();

        BlockPos blockEntityPos = buf.readBlockPos();
        BlockEntity entityAtPos = level.getBlockEntity(blockEntityPos);
        this.blockEntity = (entityAtPos instanceof ClockCircuitBlockEntity) ? (ClockCircuitBlockEntity) entityAtPos : null;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        if (blockEntity != null) {
            BlockPos pos = blockEntity.getBlockPos();
            double distToPlayerSqrd = player.distanceToSqr(pos.getX(), pos.getY(), pos.getZ());
            return Math.sqrt(distToPlayerSqrd) <= (double) Balm.getConfig().getActiveConfig(RedstoneExtendedConfig.class).maxMenuDist;
        }

        return true;
    }

    public ClockCircuitBlockEntity getBlockEntity() {
        return this.blockEntity;
    }
}
