package farn.texturepack.mixin;

import farn.texturepack.TexturePackOrnithe;
import farn.texturepack.texturepack.TexturePackHandler;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@SuppressWarnings("all")
@Mixin(Minecraft.class)
public class MinecraftMixin {

	@Inject(method="init", at = @At(value="NEW", target = "(Lnet/minecraft/client/options/GameOptions;)Lnet/minecraft/client/render/texture/TextureManager;", shift = At.Shift.BEFORE))
	public void texturePackHandlerInit(CallbackInfo ci) {
		TexturePackOrnithe.texturePackHandler = new TexturePackHandler((Minecraft) (Object) this, Minecraft.getWorkingDirectory());
	}
}
