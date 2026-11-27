package dev.badperf.mixin;

import dev.badperf.Config;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.InactivityFpsLimiter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(InactivityFpsLimiter.class)
public class InactivityFpsLimiterMixin {
    @Inject(method = "update", at = @At("RETURN"), cancellable = true)
    private void badperf$limitUnfocused(CallbackInfoReturnable<Integer> cir) {
        Config c = Config.get();
        if (!c.enabled || c.unfocusedFps <= 0) return;
        if (!MinecraftClient.getInstance().isWindowFocused()) {
            cir.setReturnValue(Math.min(cir.getReturnValue(), c.unfocusedFps));
        }
    }
}
