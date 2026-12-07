package thearchivist.mods.redstoneextended.registries;

import static thearchivist.mods.redstoneextended.RedstoneExtended.id;

import net.blay09.mods.balm.api.DeferredObject;
import net.blay09.mods.balm.api.menu.BalmMenus;
import net.minecraft.world.inventory.MenuType;
import thearchivist.mods.redstoneextended.gui.menu.ClockCircuitMenu;

public class REMenuTypes {
    public static DeferredObject<MenuType<ClockCircuitMenu>> clockCircuitMenu;

    public static void initialize(BalmMenus menus) {
        menus.registerMenu(id("clock_circuit"), (syncId, inventory, buf) -> new ClockCircuitMenu(syncId, inventory, buf.readBlockPos()));
    }
}
