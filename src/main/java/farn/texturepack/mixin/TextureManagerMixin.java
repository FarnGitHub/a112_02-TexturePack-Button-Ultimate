package farn.texturepack.mixin;

//would only be used if mcpatcher is not present
@Deprecated
@SuppressWarnings("all")
public class TextureManagerMixin {

	/*@WrapOperation(
		method = {"load", "reload"},
		at = @At(
			value = "INVOKE",
			target = "Ljava/lang/Class;getResourceAsStream(Ljava/lang/String;)Ljava/io/InputStream;"
		)
	)
	private InputStream redirectGetResourceStream(Class instance, String path, Operation<InputStream> original) {
		InputStream packStream = TexturePackOrnithe.texturePackHandler.selectedTexturePack.getResourceAsStream(path);
		if (packStream != null) {
			return packStream;
		}
		return original.call(instance, path);
	}*/
}
