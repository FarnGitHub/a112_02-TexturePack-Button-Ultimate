package farn.randomMob.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import farn.randomMob.mixin.accessor.EntityRendererAccessor;
import net.minecraft.client.render.entity.SpiderRenderer;
import net.minecraft.entity.mob.monster.SpiderEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SpiderRenderer.class)
public class SpiderRendererMixin {

    //apply skin system to spider eyes
    @WrapOperation(
            method = "bindTexture(Lnet/minecraft/entity/mob/monster/SpiderEntity;I)Z",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/render/entity/SpiderRenderer;bindTexture(Ljava/lang/String;)V"
            )
    )
    public void randommob_useSkinUrl(SpiderRenderer render, String backup, Operation<Void> original, @Local(type= SpiderEntity.class, argsOnly = true) SpiderEntity spider) {
        ((EntityRendererAccessor) render).randommob_loadHttpsTexture(spider.skin, backup);
    }

}
