package dev.blockedsurvival.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.blockedsurvival.LockState;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.WorldOptionsScreen;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Tela "Opções do mundo" (dentro do jogo): com a trava ativa tudo fica cinza, como no Hardcore. */
@Mixin(WorldOptionsScreen.class)
public abstract class WorldOptionsScreenMixin {
	/** Faz a tela achar que o mundo é Hardcore: bloqueia modos de jogo, regras e "forçar modo". */
	@ModifyExpressionValue(
		method = {"createAllowCommandsButton", "updateButton", "updateForceGameModeButton"},
		at = @At(value = "INVOKE", target = "Lnet/minecraft/client/server/IntegratedServer;isHardcore()Z")
	)
	private boolean blockedsurvival$looksHardcore(boolean original) {
		return original || LockState.isLocked();
	}

	/** No Hardcore o dono ainda pode mexer em "Permitir comandos"; com a trava, não. */
	@ModifyReturnValue(method = "createAllowCommandsButton", at = @At("RETURN"))
	private CycleButton<Boolean> blockedsurvival$lockCommandsButton(CycleButton<Boolean> button) {
		if (LockState.isLocked()) {
			button.active = false;
			button.setTooltip(Tooltip.create(Component.translatable("blockedsurvival.lock.locked_tooltip")));
		}
		return button;
	}

	@Inject(method = "updateButton", at = @At("TAIL"))
	private void blockedsurvival$tooltip(
		AbstractWidget widget, IntegratedServer server, Tooltip tooltip, Tooltip disabled, Tooltip hardcore, CallbackInfo ci
	) {
		if (widget != null && LockState.isLocked()) {
			widget.active = false;
			widget.setTooltip(Tooltip.create(Component.translatable("blockedsurvival.lock.locked_tooltip")));
		}
	}
}
