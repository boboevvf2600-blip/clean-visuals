package com.example.mixin;

import com.example.CleanVisualsClient;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientLevel.class)
public class SkyColorMixin {

    @Inject(method = "getSkyColor", at = @At("RETURN"), cancellable = true)
    private void changeSkyColor(Vec3 pos, float partialTicks, CallbackInfoReturnable<Integer> cir) {
        if (CleanVisualsClient.presetIndex == 1) {
            cir.setReturnValue(0xFF7B2CBF);
        } else if (CleanVisualsClient.presetIndex == 2) {
            cir.setReturnValue(0xFF00B4D8);
        }
    }
}
