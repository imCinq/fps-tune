package dev.fpstune.screen;

import net.minecraft.client.gui.components.tabs.MenuTabBar;
import net.minecraft.client.gui.components.tabs.Tab;
import net.minecraft.client.gui.components.tabs.TabManager;
import net.minecraft.client.gui.components.tabs.TabNavigationBar;

/**
 * Builds vanilla's menu tab bar, the one 26.x uses for its own settings screens.
 * 26.4 takes each tab's title from the bar's builder instead of from the tab.
 */
final class FPSTuneTabBars {
	private FPSTuneTabBars() {
	}

	static TabNavigationBar create(TabManager tabManager, int screenWidth, Tab... tabs) {
		MenuTabBar.Builder builder = MenuTabBar.builder(tabManager, screenWidth);
		for (Tab tab : tabs) {
			builder.addTab(((FPSTuneGridTab) tab).title(), tab);
		}
		TabNavigationBar tabBar = builder.build();
		tabBar.arrangeElements(screenWidth);
		return tabBar;
	}
}
