package com.chunkboost.mixin;

import com.chunkboost.ChunkBoost;
import net.minecraft.client.multiplayer.ChunkBatchSizeCalculator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Vanilla shrinks the requested chunk batch size when FPS drops, which starves
 * the chunk stream exactly when the player needs chunks the most. We override
 * the desired batch size with a fixed configurable value.
 */
@Mixin(ChunkBatchSizeCalculator.class)
public abstract class ChunkBatchSizeCalculatorMixin {

    @Inject(method = "getDesiredChunksPerTick", at = @At("HEAD"), cancellable = true, require = 0)
    private void chunkboost$fixedBatchSize(CallbackInfoReturnable<Float> cir) {
        float desired = ChunkBoost.desiredClientBatchSize();
        if (desired > 0) {
            cir.setReturnValue(desired);
        }
    }
}
