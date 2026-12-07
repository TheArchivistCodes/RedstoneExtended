package thearchivist.mods.redstoneextended.gui.screen;

import static thearchivist.mods.redstoneextended.RedstoneExtended.id;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import thearchivist.mods.redstoneextended.gui.menu.ClockCircuitMenu;

public class ClockCircuitScreen extends AbstractContainerScreen<ClockCircuitMenu> {
    public static final ResourceLocation backgroundTexture = id("textures/gui/clock_circuit_gui.png");

    private EditBox onSettingField;
    private EditBox offSettingField;

    private int initialOnSetting;
    private int initialOffSetting;

    public ClockCircuitScreen(ClockCircuitMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);

        this.initialOnSetting = this.menu.getBlockEntity().onSetting;
        this.initialOffSetting = this.menu.getBlockEntity().offSetting;

        this.imageWidth = 125;
        this.imageHeight = 65;
    }

    @Override
    protected void init() {
        super.init();

        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;

        this.onSettingField = new EditBox(this.font, x + 5, y + 25, 80, 12, this.title);
        this.onSettingField.setMaxLength(10);
        this.onSettingField.setValue(String.valueOf(initialOnSetting));
        this.onSettingField.setFilter(text -> text.matches("\\d*"));

        this.offSettingField = new EditBox(this.font, x + 5, y + 50, 80, 12, this.title);
        this.offSettingField.setMaxLength(10);
        this.offSettingField.setValue(String.valueOf(initialOffSetting));
        this.onSettingField.setFilter(text -> text.matches("\\d*"));

        this.addRenderableWidget(this.onSettingField);
        this.addRenderableWidget(this.offSettingField);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;

        guiGraphics.blit(ClockCircuitScreen.backgroundTexture, x, y, 0, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        guiGraphics.drawString(font, this.title, 4, 4, 0x404040);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        this.renderBackground(guiGraphics);
        super.render(guiGraphics, mouseX, mouseY, partialTicks);

        onSettingField.render(guiGraphics, mouseX, mouseY, partialTicks);
        offSettingField.render(guiGraphics, mouseX, mouseY, partialTicks);

        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }

    @Override
    public void onClose() {
        if (!this.onSettingField.getValue().isEmpty() && Integer.parseInt(this.onSettingField.getValue()) != this.initialOnSetting) {
            // TODO: send message to server
        }

        if (!this.offSettingField.getValue().isEmpty() && Integer.parseInt(this.offSettingField.getValue()) != this.initialOffSetting) {
            // TODO: send message to server
        }

        super.onClose();
    }

}
