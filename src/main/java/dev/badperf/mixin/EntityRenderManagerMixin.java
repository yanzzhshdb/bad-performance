package dev.badperf.mixin;

import dev.badperf.Config;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderManager.class)
public class EntityRenderManagerMixin {
    @Inject(method = "shouldRender", at = @At("HEAD"), cancellable = true)
    private void badperf$cullFarEntity(Entity entity, Frustum frustum, double x, double y, double z,
                                       CallbackInfoReturnable<Boolean> cir) {
        Config c = Config.get();
        if (!c.enabled || c.entityDistance <= 0) return;
        // Player dan Ender Dragon selalu dirender.
        if (entity instanceof PlayerEntity || entity instanceof EnderDragonEntity) return;

        double max = c.entityDistance;
        if (entity.squaredDistanceTo(x, y, z) > max * max) {
            cir.setReturnValue(false);
        }
    }
}
