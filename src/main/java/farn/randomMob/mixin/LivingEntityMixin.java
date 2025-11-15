package farn.randomMob.mixin;

import farn.randomMob.EntityRandomMobData;
import farn.randomMob.RandomMob;
import net.minecraft.entity.living.LivingEntity;
import net.minecraft.nbt.NbtCompound;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class LivingEntityMixin implements EntityRandomMobData {

    private LivingEntity randommob_self = (LivingEntity) (Object) this;

    public int randommob_id = randommob_self.networkId;
    public String randommob_biome = "unknown";

    //read nbt for skinID and biome that they are currently in
	@Inject(method = "readCustomNbt", at = @At("TAIL"))
	public void readNbt(NbtCompound nbt, CallbackInfo ci) {
		randommob_id = nbt.getInt("randomMobEntityID");
		if(!nbt.contains("randomMobEntityID")) {
			randommob_id = randommob_self.networkId;
		}
	}

	@Inject(method = "writeCustomNbt", at = @At("TAIL"))
	public void writeNbt(NbtCompound nbt, CallbackInfo ci) {
		nbt.putInt("randomMobEntityID", this.randommob_id);
	}

    //get skinID
    @Override
    public int randommob_getID() {
        return randommob_id;
    }
}
