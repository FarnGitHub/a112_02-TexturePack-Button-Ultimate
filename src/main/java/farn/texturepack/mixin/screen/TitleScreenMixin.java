package farn.texturepack.mixin.screen;

import farn.texturepack.mixin.ButtonWidgetAccessor;
import farn.texturepack.texturepack.TexturePacksScreen;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@SuppressWarnings("all")
@Mixin(TitleScreen.class)
public class TitleScreenMixin extends ScreenBaseMixin{

	TitleScreen titleScreen = ((TitleScreen)(Object)this);

	@Inject(method = "init", at = @At("TAIL"))
	public void init(CallbackInfo ci) {
		ButtonWidget texturePackButton = buttons.get(2);
		texturePackButton.active = true;
		texturePackButton.message = "Texture Pack";

		if(FabricLoader.getInstance().isModLoaded("deawt")) {
			ButtonWidget theOptionButton = buttons.get(3);
			((ButtonWidgetAccessor) theOptionButton).setWidth(98);
			((ButtonWidgetAccessor) theOptionButton).setHeight(20);
			ButtonWidget theQuitButton = new ButtonWidget(100, titleScreen.width / 2 + 2, (titleScreen.height / 4 + 48) + 84, "Quit Game...");
			((ButtonWidgetAccessor)theQuitButton).setWidth(98);
			((ButtonWidgetAccessor)theQuitButton).setHeight(20);
			buttons.add(theQuitButton);
		}

	}

	@Inject(method = "buttonClicked", at = @At("TAIL"))
	public void buttonClicked(ButtonWidget buttons, CallbackInfo ci) {
		if(buttons.id == 3) {
			minecraft.openScreen(new TexturePacksScreen(titleScreen));
		}

		if(FabricLoader.getInstance().isModLoaded("deawt")) {
			if(buttons.id == 100) {
				minecraft.running = false;
			}
		}

	}
}
