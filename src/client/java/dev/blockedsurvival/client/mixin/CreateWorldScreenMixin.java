package dev.blockedsurvival.client.mixin;

import dev.blockedsurvival.LockState;
import dev.blockedsurvival.client.Cheats;
import dev.blockedsurvival.client.LockClient;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.client.gui.screens.worldselection.WorldCreationUiState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CreateWorldScreen.class)
public abstract class CreateWorldScreenMixin {
	/** Ao clicar em "Criar": com a trava o mundo nasce em Sobrevivência, sem comandos, e o servidor é avisado. */
	@Inject(method = "onCreate", at = @At("HEAD"))
	private void blockedsurvival$prepare(CallbackInfo ci) {
		if (LockClient.wantLock) {
			WorldCreationUiState ui = ((CreateWorldScreen) (Object) this).getUiState();
			if (ui.getGameMode() == WorldCreationUiState.SelectedGameMode.CREATIVE) {
				ui.setGameMode(WorldCreationUiState.SelectedGameMode.SURVIVAL);
			}
			Cheats.disable(ui);
		}
		LockState.requestForNextWorld(LockClient.wantLock);
	}
}
