package dev.blockedsurvival.client.mixin;

import dev.blockedsurvival.client.LockedScreens;
import net.minecraft.client.gui.screens.MultiplayerOptionsScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MultiplayerOptionsScreen.class)
public abstract class MultiplayerOptionsScreenMixin {
	@Shadow
	@Final
	private static Component ALLOW_COMMANDS_LABEL;

	@Inject(method = "init", at = @At("TAIL"))
	private void blockedsurvival$greyOut(CallbackInfo ci) {
		// O botão "LAN: sim/não" continua livre.
		LockedScreens.greyOut((MultiplayerOptionsScreen) (Object) this, ALLOW_COMMANDS_LABEL);
	}
}
