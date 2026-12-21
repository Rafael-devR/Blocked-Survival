package dev.blockedsurvival.client.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import dev.blockedsurvival.client.LockClient;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.layouts.GridLayout;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.client.gui.screens.worldselection.WorldCreationUiState;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Adiciona a chavinha "Trava Sobrevivência" na aba Jogo. Ligada, ela bloqueia (cinza, sem clique)
 * Modo de jogo, Dificuldade e Permitir comandos, igual ao que o Hardcore faz.
 */
@Mixin(targets = "net.minecraft.client.gui.screens.worldselection.CreateWorldScreen$GameTab")
public abstract class GameTabMixin {
	@Shadow
	@Final
	CreateWorldScreen this$0;

	@Inject(method = "<init>", at = @At("TAIL"))
	private void blockedsurvival$addSwitch(
		CallbackInfo ci,
		@Local GridLayout.RowHelper helper,
		@Local(ordinal = 0) CycleButton<?> gameModeButton,
		@Local(ordinal = 1) CycleButton<?> difficultyButton,
		@Local(ordinal = 2) CycleButton<?> allowCommandsButton
	) {
		WorldCreationUiState ui = this.this$0.getUiState();
		LockClient.wantLock = false;

		Component on = Component.translatable("blockedsurvival.lock.on").withStyle(ChatFormatting.GREEN);
		Component off = Component.translatable("blockedsurvival.lock.off").withStyle(ChatFormatting.GRAY);
		helper.addChild(
			CycleButton.booleanBuilder(on, off, false)
				.withTooltip(state -> Tooltip.create(Component.translatable("blockedsurvival.lock.tooltip")))
				.create(0, 0, 210, 20, Component.translatable("blockedsurvival.lock"), (button, state) -> {
					LockClient.wantLock = state;
					if (state) {
						if (ui.getGameMode() == WorldCreationUiState.SelectedGameMode.CREATIVE) {
							ui.setGameMode(WorldCreationUiState.SelectedGameMode.SURVIVAL);
						}
						ui.setAllowCommands(false);
					}
					// Reexecuta os ouvintes do jogo (restaura os botões se desligou) e depois o nosso.
					ui.onChanged();
				})
		);

		// Roda depois dos ouvintes do jogo, então a nossa regra vence.
		ui.addListener(state -> {
			if (!LockClient.wantLock) {
				return;
			}
			Tooltip locked = Tooltip.create(Component.translatable("blockedsurvival.lock.locked_tooltip"));
			for (CycleButton<?> b : new CycleButton<?>[] {gameModeButton, difficultyButton, allowCommandsButton}) {
				b.active = false;
				b.setTooltip(locked);
			}
		});
	}
}
