package com.chunkboost;

import java.lang.reflect.Field;
import net.minecraft.server.MinecraftServer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerAboutToStartEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@EventBusSubscriber(modid = ChunkBoost.MODID)
public class ServerEvents {
    private static final Logger LOGGER = LoggerFactory.getLogger("ChunkBoost");

    @SubscribeEvent
    public static void onServerAboutToStart(ServerAboutToStartEvent event) {
        if (!ChunkBoost.DISABLE_SYNC_WRITES.get()) {
            return;
        }
        MinecraftServer server = event.getServer();
        try {
            Field f = MinecraftServer.class.getDeclaredField("syncChunkWrites");
            f.setAccessible(true);
            f.setBoolean(server, false);
            LOGGER.info("Disabled synchronous chunk writes for this session (async region saving).");
        } catch (ReflectiveOperationException | RuntimeException e) {
            LOGGER.warn("Could not disable synchronous chunk writes (field moved in this version?); skipping: {}", e.toString());
        }
    }
}
