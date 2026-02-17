package farn.texturepack.texturepack;

import java.awt.image.BufferedImage;
import java.io.IOException;

import net.minecraft.client.Minecraft;

import org.lwjgl.opengl.GL11;

import javax.imageio.ImageIO;

public class DefaultTexturePack extends BaseTexturePack {
	private int texturePackName = -1;
	private BufferedImage texturePackThumbnail;

	public DefaultTexturePack() {
		this.texturePackFileName = "Default";
		this.firstDescriptionLine = "The default look of Minecraft";

		try {
			this.texturePackThumbnail = ImageIO.read(DefaultTexturePack.class.getResource("/pack.png"));
		} catch (IOException iOException2) {
			iOException2.printStackTrace();
		}

	}

	public void texturePackRemoved(Minecraft minecraft1) {
		if(this.texturePackThumbnail != null) {
			minecraft1.textureManager.release(this.texturePackName);
		}

	}

	public void bindThumbnailTexture(Minecraft minecraft1) {
		if(this.texturePackThumbnail != null && this.texturePackName < 0) {
			this.texturePackName = minecraft1.textureManager.load(this.texturePackThumbnail);
		}

		if(this.texturePackThumbnail != null) {
			minecraft1.textureManager.bind(this.texturePackName);
		} else {
			GL11.glBindTexture(GL11.GL_TEXTURE_2D, minecraft1.textureManager.load("/gui/unknown_pack.png"));
		}

	}
}
