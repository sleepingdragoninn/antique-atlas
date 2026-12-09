package folk.sisby.antique_atlas;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.sdl.SDLScancode;


public class AntiqueAtlasKeybindings {
	public static final KeyBinding.Category CATEGORY = KeyBinding.Category.create(AntiqueAtlas.id("antique_atlas"));
	public static final KeyBinding ATLAS_KEYMAPPING = new KeyBinding("key.antique_atlas.open", InputUtil.Type.KEYBOARD, SDLScancode.SDL_SCANCODE_M, CATEGORY);

	public static void init() {
		KeyMappingHelper.registerKeyMapping(ATLAS_KEYMAPPING);
		ClientTickEvents.END_CLIENT_TICK.register(AntiqueAtlasKeybindings::onClientTick);
	}

	public static void onClientTick(MinecraftClient client) {
		while (ATLAS_KEYMAPPING.wasPressed()) AntiqueAtlas.openAtlasScreen();
	}
}
