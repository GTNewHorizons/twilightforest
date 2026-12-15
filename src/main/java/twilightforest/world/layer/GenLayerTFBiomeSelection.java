package twilightforest.world.layer;

import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

// both biome selection variants have to use an identical seed and random draw
abstract class GenLayerTFBiomeSelection extends GenLayer {

    private static final int RARE_BIOME_CHANCE = 15;

    protected GenLayerTFBiomeSelection(long seed) {
        super(seed);
    }

    protected final int[] selectBiomes(int x, int z, int width, int depth, BiomeGenBase[] commonBiomes,
            BiomeGenBase[] rareBiomes) {
        int[] biomes = IntCache.getIntCache(width * depth);
        for (int dz = 0; dz < depth; dz++) {
            int rowOffset = dz * width;
            for (int dx = 0; dx < width; dx++) {
                initChunkSeed(x + dx, z + dz);
                BiomeGenBase[] candidates = nextInt(RARE_BIOME_CHANCE) == 0 ? rareBiomes : commonBiomes;
                biomes[rowOffset + dx] = candidates[nextInt(candidates.length)].biomeID;
            }
        }

        return biomes;
    }
}
