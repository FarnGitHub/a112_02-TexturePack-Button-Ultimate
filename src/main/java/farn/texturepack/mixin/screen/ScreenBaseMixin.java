package farn.texturepack.mixin.screen;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import java.util.List;

@Mixin(Screen.class)
public abstract class ScreenBaseMixin {

	@Shadow
	protected List<ButtonWidget> buttons;

	@Shadow
	protected Minecraft minecraft;
}
