package dev.blockedsurvival.client;

import net.minecraft.client.gui.screens.worldselection.WorldCreationUiState;

public final class Cheats {
	private Cheats() {}

	public static void disable(WorldCreationUiState ui) {
		ui.setAllowCommands(false);
	}
}
