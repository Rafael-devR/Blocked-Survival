package dev.blockedsurvival.client;

import net.fabricmc.api.ClientModInitializer;

public class BlockedSurvivalClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// A chavinha é adicionada por mixin (CreateWorldScreenMixin / GameTabMixin).
	}
}
