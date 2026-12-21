package dev.blockedsurvival.mixin;

import java.util.Locale;
import java.util.Set;

import dev.blockedsurvival.LockState;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.ParseBox;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Com a trava ativa, jogadores não executam comandos (só os inofensivos abaixo), igual a "cheats desligados". */
@Mixin(Commands.class)
public abstract class CommandsMixin {
	private static final Set<String> ALLOWED = Set.of("help", "list", "me", "msg", "tell", "w", "teammsg", "tm", "trigger");

	@Inject(method = "performCommand", at = @At("HEAD"), cancellable = true)
	private static void blockedsurvival$block(CommandSourceStack source, ParseBox.Result parsed, String commandString, CallbackInfo ci) {
		if (!LockState.isLocked() || !source.isPlayer()) {
			return;
		}
		String text = commandString.stripLeading();
		int space = text.indexOf(' ');
		String root = (space < 0 ? text : text.substring(0, space)).toLowerCase(Locale.ROOT);
		if (!ALLOWED.contains(root)) {
			source.sendFailure(Component.translatable("blockedsurvival.message.command_blocked"));
			ci.cancel();
		}
	}
}
