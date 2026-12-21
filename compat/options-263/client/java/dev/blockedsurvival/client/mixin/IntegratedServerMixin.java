package dev.blockedsurvival.client.mixin;

import dev.blockedsurvival.LockState;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.world.level.GameType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Trava de verdade no servidor: mesmo que algum botão escape, a mudança é descartada
 * antes de ser aplicada (sem "piscar" em Criativo).
 */
@Mixin(IntegratedServer.class)
public abstract class IntegratedServerMixin {
	@Inject(method = "setWorldGameType", at = @At("HEAD"), cancellable = true)
	private void blockedsurvival$noWorldGameType(GameType mode, CallbackInfo ci) {
		if (LockState.isLocked()) ci.cancel();
	}

	@Inject(method = "setPersonalGameType", at = @At("HEAD"), cancellable = true)
	private void blockedsurvival$noPersonalGameType(GameType mode, CallbackInfo ci) {
		if (LockState.isLocked()) ci.cancel();
	}

	@Inject(method = "setWorldAllowCommands", at = @At("HEAD"), cancellable = true)
	private void blockedsurvival$noAllowCommands(boolean allow, CallbackInfo ci) {
		if (LockState.isLocked()) ci.cancel();
	}

	@Inject(method = "setGuestCommandAccess", at = @At("HEAD"), cancellable = true)
	private void blockedsurvival$noGuestCommands(boolean access, CallbackInfo ci) {
		if (LockState.isLocked()) ci.cancel();
	}
}
