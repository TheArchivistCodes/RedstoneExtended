package thearchivist.mods.redstoneextended.mixin;

import net.minecraft.client.Minecraft;
import thearchivist.mods.redstoneextended.RedstoneExtended;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MinecraftMixin {

    @Inject(at = @At("TAIL"), method = "<init>")
    private void init(CallbackInfo info) {
        RedstoneExtended.logger.info("Hello from " + RedstoneExtended.MOD_ID);
    }
}
