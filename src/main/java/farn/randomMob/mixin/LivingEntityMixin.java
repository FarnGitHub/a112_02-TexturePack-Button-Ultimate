package farn.randomMob.mixin;

import farn.randomMob.EntityRandomMobData;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MobEntity.class)
public abstract class LivingEntityMixin extends Entity implements EntityRandomMobData {

	@Unique
    public int randommob_id = networkId;

	public LivingEntityMixin(World world) {
		super(world);
	}

	//read nbt for skinID and biome that they are currently in
	@Inject(method = "readCustomNbt", at = @At("TAIL"))
	public void readNbt(NbtCompound nbt, CallbackInfo ci) {
		randommob_id = nbt.getInt("randomMobEntityID");
		if(!nbt.contains("randomMobEntityID")) {
			randommob_id = networkId;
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
