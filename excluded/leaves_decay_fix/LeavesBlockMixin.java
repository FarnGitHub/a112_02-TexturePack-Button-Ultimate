package farn.AAM_again.mixin.leaves_decay_fix;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.block.Block;
import net.minecraft.block.LeavesBlock;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Random;

@Mixin(LeavesBlock.class)
public class LeavesBlockMixin {

	LeavesBlock blockThis = ((LeavesBlock)(Object)this);

	@WrapMethod(method="tick")
	public void tick(World world, int x, int y, int z, Random random, Operation<Void> original) {
		if(!world.getMaterial(x, y - 1, z).isSolid()) {
			for(int i = x - 4; i <= x + 4; ++i) {
				for(int j = y - 3; j <= y; ++j) {
					for(int k = z - 4; k <= z + 4; ++k) {
						if(world.getBlock(i, j, k) == Block.LOG.id) {
							return;
						}
					}
				}
			}
			blockThis.dropItems(world, x, y, z, world.getBlockMetadata(x, y, z));
			world.setBlock(x, y, z, 0);
		}
	}


}
