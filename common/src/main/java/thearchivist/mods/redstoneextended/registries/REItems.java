package thearchivist.mods.redstoneextended.registries;

import net.blay09.mods.balm.api.DeferredObject;
import net.blay09.mods.balm.api.item.BalmItems;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import thearchivist.mods.redstoneextended.RedstoneExtended;

import static net.blay09.mods.balm.api.item.BalmItems.itemProperties;
import static thearchivist.mods.redstoneextended.RedstoneExtended.id;

public class REItems {
    public static DeferredObject<CreativeModeTab> creativeModeTab;

    public static Item yourItem;

    public static void initialize(BalmItems items) {
        items.registerItem((identifier) -> yourItem = new Item(itemProperties(identifier)), id("your_item"));

        creativeModeTab = items.registerCreativeModeTab(() -> new ItemStack(yourItem), id(RedstoneExtended.MOD_ID));
    }

}
