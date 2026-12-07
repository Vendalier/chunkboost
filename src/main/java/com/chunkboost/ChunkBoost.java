package com.chunkboost;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

@Mod(ChunkBoost.MODID)
public class ChunkBoost {
    public static final String MODID = "chunkboost";

    public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    public static final ModConfigSpec.BooleanValue DISABLE_SYNC_WRITES = BUILDER
            .comment("Write region files asynchronously instead of blocking the server thread (singleplayer-friendly sync-chunk-writes=false).")
            .define("disableSyncChunkWrites", true);
    public static final ModConfigSpec.IntValue CLIENT_BATCH_SIZE = BUILDER
            .comment("Chunks requested per batch on the client. Vanilla shrinks this when FPS drops; 0 keeps vanilla behavior.")
            .defineInRange("clientChunkBatchSize", 100, 0, 1024);
    public static final ModConfigSpec SPEC = BUILDER.build();

    public ChunkBoost(IEventBus modBus, ModContainer container) {
        container.registerConfig(ModConfig.Type.COMMON, SPEC);
    }

    public static float desiredClientBatchSize() {
        int v = CLIENT_BATCH_SIZE.get();
        return v > 0 ? (float) v : -1.0F;
    }
}
