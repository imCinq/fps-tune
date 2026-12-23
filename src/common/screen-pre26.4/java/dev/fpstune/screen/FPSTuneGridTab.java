package dev.fpstune.screen;

import net.minecraft.client.gui.components.tabs.GridLayoutTab;
import net.minecraft.network.chat.Component;

/** A titled grid tab; before 26.4 the title lives inside the tab itself. */
class FPSTuneGridTab extends GridLayoutTab {
	FPSTuneGridTab(Component title) {
		super(title);
	}
}
