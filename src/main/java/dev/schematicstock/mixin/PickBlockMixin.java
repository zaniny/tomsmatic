package dev.schematicstock.mixin;

import dev.schematicstock.refill.RefillClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MultiPlayerGameMode.class)
abstract class PickBlockMixin {
    @Inject(method = "handlePickItemFromBlock", at = @At("TAIL"))
    private void tomsmatic$pickBlock(BlockPos pos, boolean includeData, CallbackInfo ci) {
        RefillClient.pickBlock(Minecraft.getInstance(), pos);
    }
}
