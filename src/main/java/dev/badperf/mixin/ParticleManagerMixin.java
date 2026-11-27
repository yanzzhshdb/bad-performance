package dev.badperf.mixin;

import dev.badperf.Config;
import net.minecraft.client.particle.ParticleManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.concurrent.ThreadLocalRandom;

@Mixin(ParticleManager.class)
public class ParticleManagerMixin {
    @Inject(method = "addParticle(Lnet/minecraft/client/particle/Particle;)V",
            at = @At("HEAD"), cancellable = true)
    private void badperf$reduceParticles(CallbackInfo ci) {
        Config c = Config.get();
        if (!c.enabled || c.particlePercent >= 100) return;
        if (ThreadLocalRandom.current().nextInt(100) >= c.particlePercent) {
            ci.cancel();
        }
    }
}
