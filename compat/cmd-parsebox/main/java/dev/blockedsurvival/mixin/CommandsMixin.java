package dev.blockedsurvival.mixin;

import net.minecraft.commands.ParseBox;
import dev.blockedsurvival.CommandGuard;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Commands.class)
public abstract class CommandsMixin {
	@Inject(method = "performCommand", at = @At("HEAD"), cancellable = true)
	private static void blockedsurvival$block(CommandSourceStack source, ParseBox.Result parsed, String command, CallbackInfo ci) {
		if (CommandGuard.block(source, command)) {
			ci.cancel();
		}
	}
}
