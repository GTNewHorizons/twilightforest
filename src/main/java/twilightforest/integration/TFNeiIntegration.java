package twilightforest.integration;

import net.minecraft.entity.EnumCreatureType;
import net.minecraft.item.ItemStack;
import net.minecraft.world.biome.BiomeGenBase;

import codechicken.nei.api.API;
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.versioning.VersionParser;
import twilightforest.biomes.TFBiomeBase;
import twilightforest.compat.Mods;
import twilightforest.world.TFWorld;
import twilightforest.world.WorldProviderTwilightForest;

public final class TFNeiIntegration {

    private TFNeiIntegration() {}

    public static void hideItem(ItemStack item) {
        if (item != null) {
            API.hideItem(item);
        }
    }

    public static void registerMonsterSpawnRule() {
        if (!hasMonsterSpawnRuleApi()) return;
        API.registerMonsterSpawnRule(WorldProviderTwilightForest.class, (biome, x, y, z) -> canMonsterSpawn(biome, y));
    }

    private static boolean hasMonsterSpawnRuleApi() {
        return VersionParser.parseVersionReference("NotEnoughItems@[2.9.43,)")
                .containsVersion(Loader.instance().getIndexedModList().get(Mods.NEI.modid).getProcessedVersion());
    }

    private static boolean canMonsterSpawn(BiomeGenBase biome, int y) {
        if (biome instanceof TFBiomeBase tfBiome) {
            return !(y < TFWorld.SEALEVEL ? tfBiome.getUndergroundSpawnableList() : tfBiome.getSurfaceMonsterList())
                    .isEmpty();
        }
        return !biome.getSpawnableList(EnumCreatureType.monster).isEmpty();
    }
}
