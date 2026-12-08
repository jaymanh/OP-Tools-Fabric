package jaymanh.optools;

import jaymanh.optools.GUI.Screen.ModScreenHandlers;
import jaymanh.optools.GUI.Screen.RefineryScreenHandler;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;

import static jaymanh.optools.OpTools.MOD_ID;

public class OpToolsClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// MenuScreens.register was removed. The client registry type is invariant, so the
		// screen constructor is registered under the same id as the menu type.
		Registry.register(
				BuiltInClientRegistries.MENU_SCREEN,
				Identifier.fromNamespaceAndPath(MOD_ID, "refinery"),
				(MenuScreens.ScreenConstructor<?, ?>) (MenuScreens.ScreenConstructor<RefineryScreenHandler, RefineryScreen>) RefineryScreen::new
		);
	}
}
