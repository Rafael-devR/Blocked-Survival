package dev.blockedsurvival.client.mixin;

import dev.blockedsurvival.LockState;
import dev.blockedsurvival.client.LockClient;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.client.gui.screens.worldselection.WorldCreationUiState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CreateWorldScreen.class)
public abstract class CreateWorldScreenMixin {
	@Shadow
	@Final
	private WorldCreationUiState uiState;

	/** Com a trava ligada o mundo nasce em Sobrevivência e sem comandos. */
	@Inject(method = "onCreate", at = @At("HEAD"))
	private void blockedsurvival$prepare(CallbackInfo ci) {
		if (LockClient.wantLock) {
			if (this.uiState.getGameMode() == WorldCreationUiState.SelectedGameMode.CREATIVE) {
				this.uiState.setGameMode(WorldCreationUiState.SelectedGameMode.SURVIVAL);
			}
			this.uiState.setAllowCommands(false);
		}
	}

	/** Ponto sem volta: o mundo vai ser criado agora, então avisa o servidor. */
	@Inject(method = "createWorldAndCleanup", at = @At("HEAD"))
	private void blockedsurvival$commit(CallbackInfo ci) {
		LockState.requestForNextWorld(LockClient.wantLock);
	}
}
