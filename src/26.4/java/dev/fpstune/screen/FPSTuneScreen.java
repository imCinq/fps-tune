package dev.fpstune.screen;

import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * Base for the settings screens. 26.4 removed {@code addRenderableOnly}; text
 * widgets are inactive, so adding them as normal widgets never takes focus.
 */
abstract class FPSTuneScreen extends Screen {
	protected FPSTuneScreen(Component title) {
		super(title);
	}

	protected final <T extends AbstractWidget> T addLabel(T label) {
		return addRenderableWidget(label);
	}
}
