package io.github.niterux.mcpatcherfabric.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.blaze3d.platform.MemoryTracker;
import com.pclewis.mcpatcher.mod.TextureUtils;
import com.pclewis.mcpatcher.mod.TileSize;
import io.github.niterux.mcpatcherfabric.hdtextures.ResizeTile;
import net.minecraft.client.render.texture.TextureAtlas;
import net.minecraft.client.render.texture.TextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

@Mixin(TextureManager.class)
public abstract class TextureManagerMixin implements ResizeTile {
	@Shadow
	private ByteBuffer buffer = MemoryTracker.createByteBuffer(TileSize.int_glBufferSize);

	@Shadow
	public abstract void reload();

	@Shadow
	private List sprites;

	@Override
	public void mcpatcherfabric$setTileSize() {
		this.buffer = MemoryTracker.createByteBuffer(TileSize.int_glBufferSize);
		this.reload();
		TextureUtils.refreshTextureFX(this.sprites);
	}

	@Inject(method = "<init>", at = @At(value = "TAIL"))
	private void fieldFix(CallbackInfo info) {
		this.buffer = MemoryTracker.createByteBuffer(TileSize.int_glBufferSize);
	}

	@ModifyArg(method = "load(Ljava/lang/String;)I", at = @At(value = "INVOKE", target = "Ljava/lang/Class;getResourceAsStream(Ljava/lang/String;)Ljava/io/InputStream;"), index = 0)
	private String mcpatcherGetResourceStringLoad(String path, @Share("resourcePath") LocalRef<String> resourcePath) {
		resourcePath.set(path);
		return "";
	}

	@WrapOperation(method = "load(Ljava/lang/String;)I", at = @At(value = "INVOKE", target = "Ljavax/imageio/ImageIO;read(Ljava/io/InputStream;)Ljava/awt/image/BufferedImage;"))
	private BufferedImage mcpatcherFixImageReadLoad(InputStream input, Operation<BufferedImage> original, @Share("resourcePath") LocalRef<String> resourcePath) throws IOException {
		return TextureUtils.getResourceAsBufferedImage(resourcePath.get());
	}


	@ModifyArg(method = "reload()V", at = @At(value = "INVOKE", target = "Ljava/lang/Class;getResourceAsStream(Ljava/lang/String;)Ljava/io/InputStream;"), index = 0)
	private String mcpatcherGetResourceStringReload(String path, @Share("resourcePath") LocalRef<String> resourcePath) {
		resourcePath.set(path);
		return "";
	}

	@WrapOperation(method = "reload()V", at = @At(value = "INVOKE", target = "Ljavax/imageio/ImageIO;read(Ljava/io/InputStream;)Ljava/awt/image/BufferedImage;"))
	private BufferedImage mcpatcherFixImageReadReload(InputStream input, Operation<BufferedImage> original, @Share("resourcePath") LocalRef<String> resourcePath) throws IOException {
		return TextureUtils.getResourceAsBufferedImage(resourcePath.get());
	}

	@Inject(method = "tick()V", at = @At(value = "INVOKE", target = "java/nio/ByteBuffer.clear ()Ljava/nio/Buffer;", shift = At.Shift.AFTER, ordinal = 0))
	private void resizeTextureBufferTick(CallbackInfo ci, @Local(ordinal = 0) TextureAtlas textureAtlas) {
		if (this.buffer.capacity() != textureAtlas.buffer.length)
			this.buffer = MemoryTracker.createByteBuffer(textureAtlas.buffer.length);
	}

	@Inject(method = "bind(Ljava/awt/image/BufferedImage;I)V",
		at = @At("HEAD"))
	private void mcpatcherResizeBuffer(BufferedImage image, int texture, CallbackInfo ci) {
		if (this.buffer.capacity() < TileSize.int_glBufferSize) {
			this.buffer = MemoryTracker.createByteBuffer(TileSize.int_glBufferSize);
		}
	}

	@WrapOperation(method = "addSprite(Lnet/minecraft/client/render/texture/TextureAtlas;)V", at = @At(value = "INVOKE", target = "Ljava/util/List;add(Ljava/lang/Object;)Z"))
	private boolean mcpatcherRegisterSprite(List instance, Object sprite, Operation<Boolean> original) {
		TextureUtils.registerTextureFX(instance, (TextureAtlas) sprite);
		return true;
	}

	@WrapOperation(method = "addSprite(Lnet/minecraft/client/render/texture/TextureAtlas;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/texture/TextureAtlas;tick()V"))
	private void mcpatcherRemoveSpriteTick(TextureAtlas instance, Operation<Void> original) {
	}

	@ModifyExpressionValue(method = "tick()V", at = {@At(value = "CONSTANT", args = "intValue=16", ordinal = 1), @At(value = "CONSTANT", args = "intValue=16", ordinal = 2), @At(value = "CONSTANT", args = "intValue=16", ordinal = 4), @At(value = "CONSTANT", args = "intValue=16", ordinal = 5), @At(value = "CONSTANT", args = "intValue=16", ordinal = 6), @At(value = "CONSTANT", args = "intValue=16", ordinal = 7), @At(value = "CONSTANT", args = "intValue=16", ordinal = 12), @At(value = "CONSTANT", args = "intValue=16", ordinal = 13)})
	private int useProperTileSize(int original) {
		return TileSize.int_size;
	}
}
