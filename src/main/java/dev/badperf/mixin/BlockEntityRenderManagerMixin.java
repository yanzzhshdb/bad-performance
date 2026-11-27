package dev.badperf.mixin;

import dev.badperf.Config;
import net.minecraft.block.entity.BeaconBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.EndGatewayBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.block.entity.BlockEntityRenderManager;
import net.minecraft.client.render.command.ModelCommandRenderer;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockEntityRenderManager.class)
public class BlockEntityRenderManagerMixin {
    @Inject(method = "getRenderState", at = @At("HEAD"), cancellable = true)
    private void badperf$cullFarBlockEntity(BlockEntity blockEntity, float tickProgress,
                                            ModelCommandRenderer.CrumblingOverlayCommand crumbling,
                                            CallbackInfoReturnable<Object> cir) {
        Config c = Config.get();
        if (!c.enabled || c.blockEntityDistance <= 0) return;
        // Sinar beacon dan end gateway harus tetap kelihatan dari jauh.
        if (blockEntity instanceof BeaconBlockEntity || blockEntity instanceof EndGatewayBlockEntity) return;

        // Pakai posisi kamera-entity supaya mode spectator tetap benar.
        net.minecraft.entity.Entity viewer = MinecraftClient.getInstance().getCameraEntity();
        if (viewer == null) return;

        BlockPos pos = blockEntity.getPos();
        double max = c.blockEntityDistance;
        if (viewer.squaredDistanceTo(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) > max * max) {
            cir.setReturnValue(null);
        }
    }
}
