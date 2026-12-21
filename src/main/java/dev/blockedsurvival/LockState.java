package dev.blockedsurvival;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

import net.minecraft.server.MinecraftServer;
import net.minecraft.world.Difficulty;
import net.minecraft.world.level.storage.LevelResource;

/**
 * Estado da trava do mundo atual. Fica salvo em {@code <mundo>/blocked_survival.lock}
 * e nunca é apagado pelo mod: uma vez criado, não existe comando nem botão que o desfaça.
 */
public final class LockState {
	public static final String FILE_NAME = "blocked_survival.lock";
	private static final long PENDING_TTL_MILLIS = 120_000L;

	private static volatile boolean locked;
	private static volatile Difficulty difficulty = Difficulty.HARD;
	/** Momento (ms) em que a tela de criar mundo pediu a trava; 0 = nenhum pedido. */
	private static volatile long pendingSince;

	private LockState() {}

	public static boolean isLocked() {
		return locked;
	}

	public static Difficulty difficulty() {
		return difficulty;
	}

	/** Chamado pela tela "Criar Novo Mundo" no instante em que o mundo vai ser criado. */
	public static void requestForNextWorld(boolean want) {
		pendingSince = want ? System.currentTimeMillis() : 0L;
	}

	/** Chamado quando o servidor termina de iniciar. */
	public static void onServerStarted(MinecraftServer server) {
		Path file = server.getWorldPath(LevelResource.ROOT).resolve(FILE_NAME);
		locked = false;

		if (Files.isRegularFile(file)) {
			load(file);
		} else if (consumePending() && server.overworld().getGameTime() < 20L * 60) {
			// Mundo novo criado com a chavinha ligada.
			difficulty = server.getWorldData().getDifficulty();
			locked = true;
			save(file);
		}
	}

	public static void onServerStopped() {
		locked = false;
		pendingSince = 0L;
	}

	private static boolean consumePending() {
		long since = pendingSince;
		pendingSince = 0L;
		return since != 0L && System.currentTimeMillis() - since <= PENDING_TTL_MILLIS;
	}

	private static void load(Path file) {
		try {
			List<String> lines = Files.readAllLines(file);
			Difficulty d = Difficulty.HARD;
			for (String line : lines) {
				if (line.startsWith("difficulty=")) {
					try {
						d = Difficulty.valueOf(line.substring("difficulty=".length()).trim().toUpperCase(Locale.ROOT));
					} catch (IllegalArgumentException ignored) {
						// mantém HARD
					}
				}
			}
			difficulty = d;
			// Arquivo existe => trava ativa, mesmo que esteja corrompido.
			locked = true;
		} catch (IOException e) {
			// Se não der para ler, assume trava ativa com dificuldade difícil.
			difficulty = Difficulty.HARD;
			locked = true;
			BlockedSurvival.LOGGER.error("Nao consegui ler {}; mantendo a trava ativa", file, e);
		}
	}

	private static void save(Path file) {
		try {
			Files.write(file, List.of(
				"# Blocked Survival - NAO APAGUE. Este arquivo e a trava do mundo.",
				"locked=true",
				"difficulty=" + difficulty.name()
			));
		} catch (IOException e) {
			BlockedSurvival.LOGGER.error("Nao consegui gravar {}", file, e);
		}
	}
}
