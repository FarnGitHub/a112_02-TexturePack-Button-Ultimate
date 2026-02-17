package farn.randomMob.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import farn.randomMob.mixin.accessor.EntityRendererAccessor;
import net.minecraft.client.render.entity.SheepRenderer;
import net.minecraft.entity.mob.animal.SheepEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SheepRenderer.class)
public class SheepRendererMixin {

    //apply skin system to sheep fur
    @WrapOperation(
            method = "bindTexture(Lnet/minecraft/entity/mob/animal/SheepEntity;I)Z",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/render/entity/SheepRenderer;bindTexture(Ljava/lang/String;)V"
            )
    )
    public void randommob_useSkinUrl(SheepRenderer render, String backup, Operation<Void> original, @Local(type = SheepEntity.class, argsOnly = true) SheepEntity sheepEntity) {
        ((EntityRendererAccessor) render).randommob_loadHttpsTexture(sheepEntity.skin, backup);
    }

}
