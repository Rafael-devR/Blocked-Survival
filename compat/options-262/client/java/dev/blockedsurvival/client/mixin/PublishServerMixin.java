package dev.blockedsurvival.client.mixin;

import dev.blockedsurvival.LockState;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.world.level.GameType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** "Abrir para LAN" com a trava ativa sempre publica em Sobrevivência e sem trapaças. */
@Mixin(IntegratedServer.class)
public abstract class PublishServerMixin {
	@ModifyVariable(method = "publishServer(Lnet/minecraft/server/MinecraftServer$MultiplayerScope;Lnet/minecraft/world/level/GameType;ZI)Z", at = @At("HEAD"), argsOnly = true)
	private GameType blockedsurvival$survivalOnly(GameType mode) {
		return LockState.isLocked() ? GameType.SURVIVAL : mode;
	}

	@ModifyVariable(method = "publishServer(Lnet/minecraft/server/MinecraftServer$MultiplayerScope;Lnet/minecraft/world/level/GameType;ZI)Z", at = @At("HEAD"), argsOnly = true)
	private boolean blockedsurvival$noCheats(boolean cheats) {
		return !LockState.isLocked() && cheats;
	}
}
