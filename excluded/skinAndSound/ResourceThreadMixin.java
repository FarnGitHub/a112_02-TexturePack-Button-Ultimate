package farn.AAM_again.mixin.skinAndSound;

import net.minecraft.client.resource.ResourceDownloadThread;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(ResourceDownloadThread.class)
public class ResourceThreadMixin {
	@ModifyConstant(method = "run", constant = @Constant(stringValue = "http://s3.amazonaws.com/MinecraftResources/"), remap = false)
	private String getResourcesUrl(String def) {
		return "http://s3.betacraft.uk:11705/MinecraftResources/";
	}
}
