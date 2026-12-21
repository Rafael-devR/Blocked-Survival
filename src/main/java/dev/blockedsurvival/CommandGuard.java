package dev.blockedsurvival;

import java.util.Locale;
import java.util.Set;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;

/** Com a trava ativa, jogadores só usam os comandos inofensivos abaixo (igual a "trapaças desligadas"). */
public final class CommandGuard {
	private static final Set<String> ALLOWED = Set.of("help", "list", "me", "msg", "tell", "w", "teammsg", "tm", "trigger");

	private CommandGuard() {}

	/** Retorna true (e avisa o jogador) se o comando deve ser descartado. */
	public static boolean block(CommandSourceStack source, String command) {
		if (!LockState.isLocked() || !source.isPlayer()) {
			return false;
		}
		String text = command.stripLeading();
		if (text.startsWith("/")) {
			text = text.substring(1);
		}
		int space = text.indexOf(' ');
		String root = (space < 0 ? text : text.substring(0, space)).toLowerCase(Locale.ROOT);
		if (ALLOWED.contains(root)) {
			return false;
		}
		source.sendFailure(Component.translatable("blockedsurvival.message.command_blocked"));
		return true;
	}
}
