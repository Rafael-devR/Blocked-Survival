package dev.blockedsurvival.client;

import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.network.chat.Component;

public final class SwitchButton {
	private SwitchButton() {}

	public static CycleButton.Builder<Boolean> builder(Component on, Component off) {
		return CycleButton.booleanBuilder(on, off).withInitialValue(false);
	}
}
