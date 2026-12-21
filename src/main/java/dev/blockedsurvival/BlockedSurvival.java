package dev.blockedsurvival;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.GameType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BlockedSurvival implements ModInitializer {
	public static final String MOD_ID = "blockedsurvival";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ServerLifecycleEvents.SERVER_STARTED.register(server -> {
			LockState.onServerStarted(server);
			if (LockState.isLocked()) {
				LOGGER.info("Trava Blocked Survival ATIVA neste mundo (dificuldade {})", LockState.difficulty());
				enforce(server);
			}
		});
		ServerLifecycleEvents.SERVER_STOPPED.register(server -> LockState.onServerStopped());

		ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
			if (LockState.isLocked()) {
				enforce(server);
				handler.player.sendSystemMessage(Component.translatable("blockedsurvival.message.active"));
			}
		});

		ServerTickEvents.END_SERVER_TICK.register(server -> {
			if (LockState.isLocked() && server.getTickCount() % 10 == 0) {
				enforce(server);
			}
		});
	}

	/** Mantém modo de jogo e dificuldade travados, como o Hardcore faz. */
	static void enforce(MinecraftServer server) {
		if (!server.getWorldData().isHardcore()) {
			if (server.getWorldData().getDifficulty() != LockState.difficulty()) {
				server.setDifficulty(LockState.difficulty(), true);
			}
		}
		if (!server.getWorldData().isDifficultyLocked()) {
			server.setDifficultyLocked(true);
		}
		server.setDefaultGameType(GameType.SURVIVAL);
		for (ServerPlayer player : server.getPlayerList().getPlayers()) {
			if (player.gameMode.getGameModeForPlayer() != GameType.SURVIVAL) {
				player.setGameMode(GameType.SURVIVAL);
			}
		}
	}
}
