package twilightforest.integration;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.item.ItemStack;

import cpw.mods.fml.common.FMLLog;
import cpw.mods.fml.common.Optional.Method;
import fox.spiteful.avaritia.items.ItemMatterCluster;
import twilightforest.compat.Mods;

public final class TFAvaritiaIntegration {

    private static final String REWARD_CLUSTER_NAME = "Boss Reward Cluster";

    private TFAvaritiaIntegration() {}

    public static List<ItemStack> createRewardClusters(List<ItemStack> loot) {
        if (loot.isEmpty() || !Mods.avaritia.isLoaded()) return loot;

        try {
            return createAvaritiaClusters(loot);
        } catch (RuntimeException | LinkageError e) {
            FMLLog.warning("[TwilightForest] Could not create boss reward clusters, dropping loot normally: %s", e);
            return loot;
        }
    }

    @Method(modid = Mods.ModIDs.AVARITIA)
    private static List<ItemStack> createAvaritiaClusters(List<ItemStack> loot) {
        List<ItemStack> input = new ArrayList<>(loot.size());
        for (ItemStack stack : loot) input.add(stack.copy());

        List<ItemStack> clusters = ItemMatterCluster.makeClusters(input);

        if (clusters.isEmpty()) {
            throw new IllegalStateException("Avaritia returned no reward clusters");
        }

        for (ItemStack cluster : clusters) {
            if (cluster == null || !(cluster.getItem() instanceof ItemMatterCluster) || cluster.stackSize != 1) {
                throw new IllegalStateException("Avaritia returned an invalid reward cluster");
            }

            cluster.setStackDisplayName(REWARD_CLUSTER_NAME);
        }

        return clusters;
    }
}
