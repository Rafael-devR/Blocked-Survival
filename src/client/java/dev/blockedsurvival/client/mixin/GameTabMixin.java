package dev.blockedsurvival.client.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import dev.blockedsurvival.client.LockClient;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.layouts.GridLayout;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Adiciona a chavinha "Trava Sobrevivência" logo abaixo de "Permitir Comandos". */
@Mixin(targets = "net.minecraft.client.gui.screens.worldselection.CreateWorldScreen$GameTab")
public abstract class GameTabMixin {
	@Inject(
		method = "<init>",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/gui/layouts/GridLayout$RowHelper;addChild(Lnet/minecraft/client/gui/layouts/LayoutElement;)Lnet/minecraft/client/gui/layouts/LayoutElement;",
			ordinal = 0,
			shift = At.Shift.AFTER
		)
	)
	private void blockedsurvival$addSwitch(CallbackInfo ci, @Local GridLayout.RowHelper helper) {
		LockClient.wantLock = false;
		helper.addChild(
			CycleButton.onOffBuilder(false)
				.withTooltip(state -> Tooltip.create(Component.translatable("blockedsurvival.lock.tooltip")))
				.create(0, 0, 210, 20, Component.translatable("blockedsurvival.lock"), (button, state) -> LockClient.wantLock = state)
		);
	}
}
