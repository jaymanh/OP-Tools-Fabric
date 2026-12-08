package jaymanh.optools;

import jaymanh.optools.GUI.Screen.RefineryScreenHandler;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

import static jaymanh.optools.OpTools.MOD_ID;

public class OpToolsClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// MenuScreens looks up BuiltInClientRegistries.MENU_SCREEN by the menu type's id.
		Identifier id = Identifier.fromNamespaceAndPath(MOD_ID, "refinery");
		Registry.register(
				BuiltInClientRegistries.MENU_SCREEN,
				id,
				(MenuScreens.ScreenConstructor<?, ?>) (MenuScreens.ScreenConstructor<RefineryScreenHandler, RefineryScreen>) RefineryScreen::new
		);
		MenuScreens.ScreenConstructor<?, ?> registered = BuiltInClientRegistries.MENU_SCREEN.getValue(
				ResourceKey.create(ClientRegistries.MENU_SCREEN, id)
		);
		OpTools.LOGGER.info("Registered refinery screen for {}: {}", id, registered != null);
	}
}
