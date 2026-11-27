package dev.badperf.mixin;

import dev.badperf.Config;
import net.minecraft.client.render.WorldRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public class WorldRendererMixin {
    @Inject(method = "renderWeather", at = @At("HEAD"), cancellable = true)
    private void badperf$weather(CallbackInfo ci) {
        if (Config.get().enabled && Config.get().disableWeather) ci.cancel();
    }

    @Inject(method = "renderClouds", at = @At("HEAD"), cancellable = true)
    private void badperf$clouds(CallbackInfo ci) {
        if (Config.get().enabled && Config.get().disableClouds) ci.cancel();
    }

    @Inject(method = "renderSky", at = @At("HEAD"), cancellable = true)
    private void badperf$sky(CallbackInfo ci) {
        if (Config.get().enabled && Config.get().disableSky) ci.cancel();
    }
}
