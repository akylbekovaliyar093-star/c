package com.akylbek.chunklimit;

import net.minecraft.server.level.ServerLevel;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

@Mod(ChunkLimit.MOD_ID)
public final class ChunkLimit {
    public static final String MOD_ID = "chunklimit";
    public static final int MAX_RENDER_DISTANCE = 64;
    public static final int MAX_SIMULATION_DISTANCE = 56;

    private static final Logger LOGGER = LogUtils.getLogger();

    public ChunkLimit() {
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onServerStarted(ServerStartedEvent event) {
        var server = event.getServer();

        // Apply only to this server instance; Block Wars has its own namespace and is untouched.
        server.getPlayerList().setViewDistance(MAX_RENDER_DISTANCE);
        for (ServerLevel level : server.getAllLevels()) {
            level.getChunkSource().setViewDistance(MAX_RENDER_DISTANCE);
            level.getChunkSource().setSimulationDistance(MAX_SIMULATION_DISTANCE);
        }

        LOGGER.info("Chunk Limit applied: view distance {}, simulation distance {}.",
                MAX_RENDER_DISTANCE, MAX_SIMULATION_DISTANCE);
    }
}
