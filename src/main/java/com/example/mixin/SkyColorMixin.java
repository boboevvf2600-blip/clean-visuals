package com.example.mixin;

import com.example.CleanVisualsClient;
import net.minecraft.client.renderer.SkyRenderer;
import net.minecraft.client.renderer.state.level.SkyRenderState;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SkyRenderer.class)
public class SkyColorMixin {

    @Inject(method = "renderSky", at = @At("HEAD"), require = 0)
    private void overrideSkyColor(SkyRenderState state, CallbackInfo ci) {
        if (CleanVisualsClient.presetIndex == 1) {
            state.skyColor = new Vector3f(0.48f, 0.17f, 0.75f); // Неоново-фиолетовое небо
        } else if (CleanVisualsClient.presetIndex == 2) {
            state.skyColor = new Vector3f(0.0f, 0.71f, 0.85f); // Ярко-бирюзовое небо
        }
    }
}
