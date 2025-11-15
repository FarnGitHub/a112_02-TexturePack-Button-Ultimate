package farn.texturepack;

import farn.texturepack.texturepack.TexturePackHandler;
import net.minecraft.client.Minecraft;
import net.ornithemc.osl.lifecycle.api.MinecraftEvents;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import net.ornithemc.osl.entrypoints.api.ModInitializer;

public class TexturePackOrnithe implements ModInitializer {

	public static final Logger LOGGER = LogManager.getLogger("Texture Pack");

	public static TexturePackHandler texturePackHandler;

	public static Minecraft mc;

	@Override
	public void init() {
		LOGGER.info("initializing texture pack mod!");
		MinecraftEvents.START.register(minecraft -> {
			mc = minecraft;
		});
	}
}
