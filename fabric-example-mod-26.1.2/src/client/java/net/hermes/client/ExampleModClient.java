package net.hermes.client;

import net.fabricmc.api.ClientModInitializer;
import net.hermes.client.module.ModuleManager;

public class ExampleModClient implements ClientModInitializer {

	public static ModuleManager moduleManager;

	@Override
	public void onInitializeClient() {
		moduleManager = new ModuleManager();
	}
}
