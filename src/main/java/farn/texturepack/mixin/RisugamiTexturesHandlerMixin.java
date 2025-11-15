package farn.texturepack.mixin;

import farn.texturepack.TexturePackOrnithe;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

import java.io.InputStream;

@Pseudo
@SuppressWarnings("all")
@Mixin(targets = "farn.rml_textures.api.TextureHandlers", remap = false)
public class RisugamiTexturesHandlerMixin {

	@WrapOperation(method="loadImage", at = @At(value = "INVOKE", target = "Ljava/lang/Class;getResourceAsStream(Ljava/lang/String;)Ljava/io/InputStream;"))
	private static InputStream test(Class instance, String e, Operation<InputStream> original) {
		return TexturePackOrnithe.texturePackHandler.selectedTexturePack.getResourceAsStream(e);
	}
}
