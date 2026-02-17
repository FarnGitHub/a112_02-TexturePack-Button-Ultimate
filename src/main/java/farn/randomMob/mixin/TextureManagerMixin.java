package farn.randomMob.mixin;

import farn.randomMob.RandomMob;
import net.minecraft.client.render.texture.TextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TextureManager.class)
public abstract class TextureManagerMixin {

    //clear texture cache
    @Inject(method="reload", at = @At("HEAD"))
    public void randommob_beforeRefreshTextures(CallbackInfo ci) {
        RandomMob.clearRandomMobTextureCache();
    }

}
