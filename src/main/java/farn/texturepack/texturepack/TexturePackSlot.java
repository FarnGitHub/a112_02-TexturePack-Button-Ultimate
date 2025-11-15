package farn.texturepack.texturepack;

import java.util.List;

import com.mojang.blaze3d.vertex.BufferBuilder;
import farn.texturepack.TexturePackOrnithe;
import net.minecraft.client.Minecraft;

import net.minecraft.client.gui.widget.ButtonWidget;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public class TexturePackSlot {
	private final Minecraft mc;
	private final int width;
	private final int height;
	protected final int top = 32;
	protected final int bottom;
	private final int right;
	private final int left;
	protected final int posZ;
	private int scrollUpButtonID;
	private int scrollDownButtonID;
	private float initialClickY = -2.0F;
	private float scrollMultiplier;
	private float amountScrolled;
	private int selectedElement = -1;
	private long lastClicked = 0L;
	private boolean highlightSlot = true;
	private int posX = 0;
	final TexturePacksScreen parentTexturePackGui;

	public TexturePackSlot(TexturePacksScreen guiTexturePacks1) {
		this.parentTexturePackGui = guiTexturePacks1;
		this.mc = guiTexturePacks1.getMinecraft();
		this.width = guiTexturePacks1.width;
		this.height = guiTexturePacks1.height;
		this.bottom = guiTexturePacks1.height - 55 + 4;
		this.posZ = 36;
		this.left = 0;
		this.right = guiTexturePacks1.width;
	}

	protected void func_27260_a(int i1, int i2, BufferBuilder tessellator3) {
	}

	protected void func_27255_a(int i1, int i2) {
	}

	protected void func_27257_b(int i1, int i2) {
	}

	public void registerScrollButtons(List list1, int i2, int i3) {
		this.scrollUpButtonID = i2;
		this.scrollDownButtonID = i3;
	}

	private void bindAmountScrolled() {
		int i1 = this.getContentHeight() - (this.bottom - this.top - 4);
		if(i1 < 0) {
			i1 /= 2;
		}

		if(this.amountScrolled < 0.0F) {
			this.amountScrolled = 0.0F;
		}

		if(this.amountScrolled > (float)i1) {
			this.amountScrolled = (float)i1;
		}

	}

	public void actionPerformed(ButtonWidget guiButton1) {
		if(guiButton1.active) {
			if(guiButton1.id == this.scrollUpButtonID) {
				this.amountScrolled -= (float)(this.posZ * 2 / 3);
				this.initialClickY = -2.0F;
				this.bindAmountScrolled();
			} else if(guiButton1.id == this.scrollDownButtonID) {
				this.amountScrolled += (float)(this.posZ * 2 / 3);
				this.initialClickY = -2.0F;
				this.bindAmountScrolled();
			}
		}

	}

	public void drawScreen(int i1, int i2, float f3) {
		this.drawBackground();
		int i4 = this.getSize();
		int i5 = this.width / 2 + 124;
		int i6 = i5 + 6;
		int i7;
		int i8;
		int i9;
		int i10;
		int i11;
		if(Mouse.isButtonDown(0)) {
			if(this.initialClickY == -1.0F) {
				boolean z12 = true;
				if(i2 >= this.top && i2 <= this.bottom) {
					int i13 = this.width / 2 - 110;
					i7 = this.width / 2 + 110;
					i8 = i2 - this.top - this.posX + (int)this.amountScrolled - 4;
					i9 = i8 / this.posZ;
					if(i1 >= i13 && i1 <= i7 && i9 >= 0 && i8 >= 0 && i9 < i4) {
						boolean z14 = i9 == this.selectedElement && System.currentTimeMillis() - this.lastClicked < 250L;
						this.elementClicked(i9, z14);
						this.selectedElement = i9;
						this.lastClicked = System.currentTimeMillis();
					} else if(i1 >= i13 && i1 <= i7 && i8 < 0) {
						this.func_27255_a(i1 - i13, i2 - this.top + (int)this.amountScrolled - 4);
						z12 = false;
					}

					if(i1 >= i5 && i1 <= i6) {
						this.scrollMultiplier = -1.0F;
						i11 = this.getContentHeight() - (this.bottom - this.top - 4);
						if(i11 < 1) {
							i11 = 1;
						}

						i10 = (int)((float)((this.bottom - this.top) * (this.bottom - this.top)) / (float)this.getContentHeight());
						if(i10 < 32) {
							i10 = 32;
						}

						if(i10 > this.bottom - this.top - 8) {
							i10 = this.bottom - this.top - 8;
						}

						this.scrollMultiplier /= (float)(this.bottom - this.top - i10) / (float)i11;
					} else {
						this.scrollMultiplier = 1.0F;
					}

					if(z12) {
						this.initialClickY = (float)i2;
					} else {
						this.initialClickY = -2.0F;
					}
				} else {
					this.initialClickY = -2.0F;
				}
			} else if(this.initialClickY >= 0.0F) {
				this.amountScrolled -= ((float)i2 - this.initialClickY) * this.scrollMultiplier;
				this.initialClickY = (float)i2;
			}
		} else {
			this.initialClickY = -1.0F;
		}

		this.bindAmountScrolled();
		GL11.glDisable(GL11.GL_LIGHTING);
		GL11.glDisable(GL11.GL_FOG);
		BufferBuilder tessellator16 = BufferBuilder.INSTANCE;
		GL11.glBindTexture(GL11.GL_TEXTURE_2D, this.mc.textureManager.load("/dirt.png"));
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		float f17 = 32.0F;
		tessellator16.start();
		tessellator16.color(2105376);
		tessellator16.vertex((double)this.left, (double)this.bottom, 0.0D, (double)((float)this.left / f17), (double)((float)(this.bottom + (int)this.amountScrolled) / f17));
		tessellator16.vertex((double)this.right, (double)this.bottom, 0.0D, (double)((float)this.right / f17), (double)((float)(this.bottom + (int)this.amountScrolled) / f17));
		tessellator16.vertex((double)this.right, (double)this.top, 0.0D, (double)((float)this.right / f17), (double)((float)(this.top + (int)this.amountScrolled) / f17));
		tessellator16.vertex((double)this.left, (double)this.top, 0.0D, (double)((float)this.left / f17), (double)((float)(this.top + (int)this.amountScrolled) / f17));
		tessellator16.end();
		i7 = this.width / 2 - 92 - 16;
		i8 = this.top + 4 - (int)this.amountScrolled;

		int i18;
		for(i9 = 0; i9 < i4; ++i9) {
			i11 = i8 + i9 * this.posZ + this.posX;
			i10 = this.posZ - 4;
			if(i11 <= this.bottom && i11 + i10 >= this.top) {
				if(this.highlightSlot && this.isSelected(i9)) {
					i18 = this.width / 2 - 110;
					int i15 = this.width / 2 + 110;
					GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
					GL11.glDisable(GL11.GL_TEXTURE_2D);
					tessellator16.start();
					tessellator16.color(8421504);
					tessellator16.vertex((double)i18, (double)(i11 + i10 + 2), 0.0D, 0.0D, 1.0D);
					tessellator16.vertex((double)i15, (double)(i11 + i10 + 2), 0.0D, 1.0D, 1.0D);
					tessellator16.vertex((double)i15, (double)(i11 - 2), 0.0D, 1.0D, 0.0D);
					tessellator16.vertex((double)i18, (double)(i11 - 2), 0.0D, 0.0D, 0.0D);
					tessellator16.color(0);
					tessellator16.vertex((double)(i18 + 1), (double)(i11 + i10 + 1), 0.0D, 0.0D, 1.0D);
					tessellator16.vertex((double)(i15 - 1), (double)(i11 + i10 + 1), 0.0D, 1.0D, 1.0D);
					tessellator16.vertex((double)(i15 - 1), (double)(i11 - 1), 0.0D, 1.0D, 0.0D);
					tessellator16.vertex((double)(i18 + 1), (double)(i11 - 1), 0.0D, 0.0D, 0.0D);
					tessellator16.end();
					GL11.glEnable(GL11.GL_TEXTURE_2D);
				}

				this.drawSlot(i9, i7, i11, i10, tessellator16);
			}
		}

		GL11.glDisable(GL11.GL_DEPTH_TEST);
		byte b19 = 4;
		this.overlayBackground(0, this.top, 255, 255);
		this.overlayBackground(this.bottom, this.height, 255, 255);
		GL11.glEnable(GL11.GL_BLEND);
		GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
		GL11.glDisable(GL11.GL_ALPHA_TEST);
		GL11.glShadeModel(GL11.GL_SMOOTH);
		GL11.glDisable(GL11.GL_TEXTURE_2D);
		tessellator16.start();
		this.setColorRGBA_I(0, 0);
		tessellator16.vertex((double)this.left, (double)(this.top + b19), 0.0D, 0.0D, 1.0D);
		tessellator16.vertex((double)this.right, (double)(this.top + b19), 0.0D, 1.0D, 1.0D);
		this.setColorRGBA_I(0, 255);
		tessellator16.vertex((double)this.right, (double)this.top, 0.0D, 1.0D, 0.0D);
		tessellator16.vertex((double)this.left, (double)this.top, 0.0D, 0.0D, 0.0D);
		tessellator16.end();
		tessellator16.start();
		this.setColorRGBA_I(0, 255);
		tessellator16.vertex((double)this.left, (double)this.bottom, 0.0D, 0.0D, 1.0D);
		tessellator16.vertex((double)this.right, (double)this.bottom, 0.0D, 1.0D, 1.0D);
		this.setColorRGBA_I(0, 0);
		tessellator16.vertex((double)this.right, (double)(this.bottom - b19), 0.0D, 1.0D, 0.0D);
		tessellator16.vertex((double)this.left, (double)(this.bottom - b19), 0.0D, 0.0D, 0.0D);
		tessellator16.end();
		i11 = this.getContentHeight() - (this.bottom - this.top - 4);
		if(i11 > 0) {
			i10 = (this.bottom - this.top) * (this.bottom - this.top) / this.getContentHeight();
			if(i10 < 32) {
				i10 = 32;
			}

			if(i10 > this.bottom - this.top - 8) {
				i10 = this.bottom - this.top - 8;
			}

			i18 = (int)this.amountScrolled * (this.bottom - this.top - i10) / i11 + this.top;
			if(i18 < this.top) {
				i18 = this.top;
			}

			tessellator16.start();
			this.setColorRGBA_I(0, 255);
			tessellator16.vertex((double)i5, (double)this.bottom, 0.0D, 0.0D, 1.0D);
			tessellator16.vertex((double)i6, (double)this.bottom, 0.0D, 1.0D, 1.0D);
			tessellator16.vertex((double)i6, (double)this.top, 0.0D, 1.0D, 0.0D);
			tessellator16.vertex((double)i5, (double)this.top, 0.0D, 0.0D, 0.0D);
			tessellator16.end();
			tessellator16.start();
			this.setColorRGBA_I(8421504, 255);
			tessellator16.vertex((double)i5, (double)(i18 + i10), 0.0D, 0.0D, 1.0D);
			tessellator16.vertex((double)i6, (double)(i18 + i10), 0.0D, 1.0D, 1.0D);
			tessellator16.vertex((double)i6, (double)i18, 0.0D, 1.0D, 0.0D);
			tessellator16.vertex((double)i5, (double)i18, 0.0D, 0.0D, 0.0D);
			tessellator16.end();
			tessellator16.start();
			this.setColorRGBA_I(12632256, 255);
			tessellator16.vertex((double)i5, (double)(i18 + i10 - 1), 0.0D, 0.0D, 1.0D);
			tessellator16.vertex((double)(i6 - 1), (double)(i18 + i10 - 1), 0.0D, 1.0D, 1.0D);
			tessellator16.vertex((double)(i6 - 1), (double)i18, 0.0D, 1.0D, 0.0D);
			tessellator16.vertex((double)i5, (double)i18, 0.0D, 0.0D, 0.0D);
			tessellator16.end();
		}

		this.func_27257_b(i1, i2);
		GL11.glEnable(GL11.GL_TEXTURE_2D);
		GL11.glShadeModel(GL11.GL_FLAT);
		GL11.glEnable(GL11.GL_ALPHA_TEST);
		GL11.glDisable(GL11.GL_BLEND);
	}

	private void overlayBackground(int i1, int i2, int i3, int i4) {
		BufferBuilder tessellator5 = BufferBuilder.INSTANCE;
		GL11.glBindTexture(GL11.GL_TEXTURE_2D, this.mc.textureManager.load("/dirt.png"));
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		float f6 = 32.0F;
		tessellator5.start();
		this.setColorRGBA_I(4210752, i4);
		tessellator5.vertex(0.0D, (double)i2, 0.0D, 0.0D, (double)((float)i2 / f6));
		tessellator5.vertex((double)this.width, (double)i2, 0.0D, (double)((float)this.width / f6), (double)((float)i2 / f6));
		this.setColorRGBA_I(4210752, i3);
		tessellator5.vertex((double)this.width, (double)i1, 0.0D, (double)((float)this.width / f6), (double)((float)i1 / f6));
		tessellator5.vertex(0.0D, (double)i1, 0.0D, 0.0D, (double)((float)i1 / f6));
		tessellator5.end();
	}

	private void setColorRGBA_I(int i1, int i2) {
		int i3 = i1 >> 16 & 255;
		int i4 = i1 >> 8 & 255;
		int i5 = i1 & 255;
		BufferBuilder.INSTANCE.color(i3, i4, i5, i2);
	}

	protected int getSize() {
		List list1 = TexturePackOrnithe.texturePackHandler.availableTexturePacks();
		return list1.size();
	}

	protected void elementClicked(int i1, boolean z2) {
		List list3 = TexturePackOrnithe.texturePackHandler.availableTexturePacks();
		TexturePackOrnithe.texturePackHandler.setTexturePack((BaseTexturePack)list3.get(i1));
		this.parentTexturePackGui.getMinecraft().textureManager.reload();
	}

	protected boolean isSelected(int i1) {
		List list2 = TexturePackOrnithe.texturePackHandler.availableTexturePacks();
		return TexturePackOrnithe.texturePackHandler.selectedTexturePack == list2.get(i1);
	}

	protected int getContentHeight() {
		return this.getSize() * 36;
	}

	protected void drawBackground() {
		this.parentTexturePackGui.renderBackground();
	}

	protected void drawSlot(int i1, int i2, int i3, int i4, BufferBuilder tessellator5) {
		BaseTexturePack texturePackBase6 = (BaseTexturePack) TexturePackOrnithe.texturePackHandler.availableTexturePacks().get(i1);
		texturePackBase6.bindThumbnailTexture(this.parentTexturePackGui.getMinecraft());
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		tessellator5.start();
		tessellator5.color(0xFFFFFF);
		tessellator5.vertex((double)i2, (double)(i3 + i4), 0.0D, 0.0D, 1.0D);
		tessellator5.vertex((double)(i2 + 32), (double)(i3 + i4), 0.0D, 1.0D, 1.0D);
		tessellator5.vertex((double)(i2 + 32), (double)i3, 0.0D, 1.0D, 0.0D);
		tessellator5.vertex((double)i2, (double)i3, 0.0D, 0.0D, 0.0D);
		tessellator5.end();
		this.parentTexturePackGui.drawString(this.parentTexturePackGui.getMinecraft().textRenderer, texturePackBase6.texturePackFileName, i2 + 32 + 2, i3 + 1, 0xFFFFFF);
		this.parentTexturePackGui.drawString(this.parentTexturePackGui.getMinecraft().textRenderer, texturePackBase6.firstDescriptionLine, i2 + 32 + 2, i3 + 12, 8421504);
		this.parentTexturePackGui.drawString(this.parentTexturePackGui.getMinecraft().textRenderer, texturePackBase6.secondDescriptionLine, i2 + 32 + 2, i3 + 12 + 10, 8421504);
	}
}
