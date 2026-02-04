package com.rikaisan.ccscience;

import com.rikaisan.ccscience.screen.Screens;
import net.fabricmc.api.ClientModInitializer;

public class CCScienceClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		Screens.initialize();
	}
}