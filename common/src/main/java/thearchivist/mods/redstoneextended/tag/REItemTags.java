package thearchivist.mods.redstoneextended.tag;

import static thearchivist.mods.redstoneextended.RedstoneExtended.id;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class REItemTags {
    public static final TagKey<Item> YOUR_TAG = TagKey.create(Registries.ITEM, id("baits"));
}
