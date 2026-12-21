package dev.blockedsurvival.client.mixin;

import dev.blockedsurvival.client.LockedScreens;
import net.minecraft.client.gui.screens.ShareToLanScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ShareToLanScreen.class)
public abstract class ShareToLanScreenMixin {
	@Inject(method = "init", at = @At("TAIL"))
	private void blockedsurvival$greyOut(CallbackInfo ci) {
		LockedScreens.greyOut((ShareToLanScreen) (Object) this);
	}
}
