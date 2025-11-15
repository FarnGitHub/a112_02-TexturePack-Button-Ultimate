package farn.randomMob;

import farn.texturepack.TexturePackOrnithe;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.living.LivingEntity;
import net.minecraft.entity.living.player.PlayerEntity;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;

public class RandomMob {

    //properties list
    private static final Map<String, Properties> propertiesCache = new HashMap<>();
    //old texture variant list
    private static final Map<String, String[]> textureVariantsCache = new HashMap<>();

    //apply skin url for non player entity
    public static void setRandomMobSkinURL(Entity entity) {
        if (entity.skin == null && entity instanceof LivingEntity && !(entity instanceof PlayerEntity)) {
            if (getMinecraft().world.isMultiplayer) {
                entity.skin = "" + entity.networkId;
            } else {
                EntityRandomMobData id = (EntityRandomMobData) entity;
                entity.skin = "" + id.randommob_getID();
            }
        }
    }

    //clear cache when changing texturepack
    public static void clearRandomMobTextureCache() {
        propertiesCache.clear();
        textureVariantsCache.clear();
    }

    //get custom variant texture by using properties file for the baseTexture or using the old way of getting texture
    public static int getRandomMobTexture(String skinUrl, String baseTexture) {
        if (skinUrl == null || baseTexture == null) return -1;
        String[] parts = skinUrl.split("_", 2);
        String idPart = parts[0];

        int entityId;
        try {
            entityId = Math.abs(Integer.parseInt(idPart));
        } catch (NumberFormatException e) {
            entityId = Math.abs(skinUrl.hashCode()); // fallback
        }
        String[] variants = textureVariantsCache.computeIfAbsent(baseTexture, RandomMob::getTextureVariants);
        if (variants.length > 1) {
            int idx = entityId % variants.length;
            if (!variants[idx].equals(variants[0])) {
                return getTextureId(variants[idx]);
            }
        }
        return -1;
    }

    private static String[] getTextureVariants(String texture) {
        int dot = texture.lastIndexOf('.');
        if (dot < 0) return new String[]{texture};

        String prefix = texture.substring(0, dot);
        String suffix = texture.substring(dot);
        List<String> list = new ArrayList<>();
        list.add(texture);

        for (int i = 2; i < 1000; i++) {
            String candidate = prefix + i + suffix;
            try (InputStream in = getResource(candidate)) {
                if (in == null) break;
                list.add(candidate);
            } catch (IOException e) {
                break;
            }
        }
        return list.toArray(new String[0]);
    }

    public static InputStream getResource(String resource) {
        return TexturePackOrnithe.texturePackHandler.selectedTexturePack.getResourceAsStream(resource);
    }

    public static Minecraft getMinecraft() {
        return TexturePackOrnithe.mc;
    }

    public static int getTextureId(String tex) {
        return getMinecraft().textureManager.load(tex);
    }

}
