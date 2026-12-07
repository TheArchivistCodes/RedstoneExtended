package thearchivist.mods.redstoneextended.gui.screen;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import thearchivist.mods.redstoneextended.gui.menu.ClockCircuitMenu;

public class ClockCircuitScreen extends AbstractContainerScreen<ClockCircuitMenu> {
    public ClockCircuitScreen(ClockCircuitMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'renderBg'");
    }

}
