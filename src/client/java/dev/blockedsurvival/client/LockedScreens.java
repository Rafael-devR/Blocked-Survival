package dev.blockedsurvival.client;

import dev.blockedsurvival.LockState;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.GameType;

public final class LockedScreens {
	private LockedScreens() {}

	/** Deixa cinza os botões de modo de jogo e de liga/desliga (trapaças) da tela. */
	public static void greyOut(Screen screen) {
		greyOut(screen, null);
	}

	/** Igual, mas entre os botões liga/desliga só bloqueia o que tem o rótulo {@code toggleLabel}. */
	public static void greyOut(Screen screen, Component toggleLabel) {
		if (!LockState.isLocked()) {
			return;
		}
		for (GuiEventListener child : screen.children()) {
			if (child instanceof CycleButton<?> button
					&& (button.getValue() instanceof GameType
						|| button.getValue() instanceof Boolean && (toggleLabel == null
								|| button.getMessage().getString().startsWith(toggleLabel.getString())))) {
				button.active = false;
				button.setTooltip(Tooltip.create(Component.translatable("blockedsurvival.lock.locked_tooltip")));
			}
		}
	}
}
