package dev.fpstune.screen;

import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** Base for the settings screens; 26.4 needs a different way to add text labels. */
abstract class FPSTuneScreen extends Screen {
	protected FPSTuneScreen(Component title) {
		super(title);
	}

	protected final <T extends AbstractWidget> T addLabel(T label) {
		return addRenderableOnly(label);
	}
}
