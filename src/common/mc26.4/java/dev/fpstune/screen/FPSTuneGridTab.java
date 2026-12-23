package dev.fpstune.screen;

import net.minecraft.client.gui.components.tabs.GridLayoutTab;
import net.minecraft.network.chat.Component;

/**
 * A grid tab that remembers its own title. 26.4 tabs no longer carry one, so the
 * tab bar reads it from here.
 */
class FPSTuneGridTab extends GridLayoutTab {
	private final Component title;

	FPSTuneGridTab(Component title) {
		this.title = title;
	}

	Component title() {
		return title;
	}
}
