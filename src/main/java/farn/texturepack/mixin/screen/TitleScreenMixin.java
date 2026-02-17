package farn.texturepack.mixin.screen;

import farn.texturepack.texturepack.TexturePacksScreen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@SuppressWarnings("all")
@Mixin(TitleScreen.class)
public class TitleScreenMixin extends ScreenBaseMixin{


	@Inject(method = "init", at = @At("TAIL"))
	public void init(CallbackInfo ci) {
		ButtonWidget texturePackButton = buttons.get(2);
		texturePackButton.active = true;
		texturePackButton.message = "Texture Pack";
	}

	@Inject(method = "buttonClicked", at = @At("TAIL"))
	public void buttonClicked(ButtonWidget buttons, CallbackInfo ci) {
		if(buttons.id == 3) {
			minecraft.openScreen(new TexturePacksScreen(((TitleScreen)(Object)this)));
		}
	}
}
