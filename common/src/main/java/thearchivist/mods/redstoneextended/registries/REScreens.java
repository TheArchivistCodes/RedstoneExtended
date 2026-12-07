package thearchivist.mods.redstoneextended.registries;

import static thearchivist.mods.redstoneextended.RedstoneExtended.id;

import net.blay09.mods.balm.api.client.screen.BalmScreens;
import thearchivist.mods.redstoneextended.gui.screen.ClockCircuitScreen;

public class REScreens {

    public static void initialize(BalmScreens screens) {
        screens.registerScreen(id("clock_circuit_config"), REMenuTypes.clockCircuitMenu::get, ClockCircuitScreen::new);
    }
}
