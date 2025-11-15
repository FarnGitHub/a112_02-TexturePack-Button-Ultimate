package farn.AAM_again.mixin.toggle_f3;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GameGui;
import net.minecraft.client.gui.GuiElement;
import net.minecraft.entity.living.player.PlayerEntity;
import org.lwjgl.input.Keyboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameGui.class)
public class IngameHudMixin extends GuiElement {

	@Unique
	private boolean farn$debugEnabled = false;

	@Unique
	private boolean farn$f3PressedLast = false;

	@Shadow
	private Minecraft minecraft;

	@WrapOperation(method="render", at = @At(value= "INVOKE", target = "Lorg/lwjgl/input/Keyboard;isKeyDown(I)Z"))
	public boolean test(int key, Operation<Boolean> original) {
		boolean currentlyDown = Keyboard.isKeyDown(Keyboard.KEY_F3);
		if (currentlyDown && !farn$f3PressedLast) {
			farn$debugEnabled = !farn$debugEnabled; // toggle
		}
		farn$f3PressedLast = currentlyDown;
		return farn$debugEnabled;
	}

	@Inject(
		method = "render",
		at = @At(
			value = "INVOKE",
			target = "Ljava/lang/Runtime;freeMemory()J",
			shift = At.Shift.AFTER
		)
	)
	private void writeText(float tickDelta, boolean screenOpen, int mouseX, int mouseY, CallbackInfo ci) {
		PlayerEntity plr = minecraft.player;
		String coordX = "X: " + floor_3digit(plr.x);
		String coordY = "Y: " + floor_3digit(plr.y);
		String coordZ = "Z: " + floor_3digit(plr.z);
		minecraft.textRenderer.drawWithShadow(coordX, 2, 64, 14737632);
		minecraft.textRenderer.drawWithShadow(coordY, 2, 72, 14737632);
		minecraft.textRenderer.drawWithShadow(coordZ, 2, 80, 14737632);
		minecraft.textRenderer.drawWithShadow("Seed: " + minecraft.world.seed, 2, 104, 14737632);
	}

	@Unique
	private static String floor_3digit(double d) {
		return String.format("%.3f", d);
	}
}
