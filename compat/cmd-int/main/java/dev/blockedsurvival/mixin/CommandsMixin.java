package dev.blockedsurvival.mixin;

import com.mojang.brigadier.ParseResults;
import dev.blockedsurvival.CommandGuard;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Commands.class)
public abstract class CommandsMixin {
	@Inject(method = "performCommand", at = @At("HEAD"), cancellable = true)
	private void blockedsurvival$block(ParseResults<CommandSourceStack> parsed, String command, CallbackInfoReturnable<Integer> cir) {
		if (CommandGuard.block(parsed.getContext().getSource(), command)) {
			cir.setReturnValue(0);
		}
	}
}
