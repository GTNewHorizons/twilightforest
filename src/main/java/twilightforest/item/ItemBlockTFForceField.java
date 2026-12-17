package twilightforest.item;

import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;

import twilightforest.block.BlockTFForceField;

public class ItemBlockTFForceField extends ItemBlockTFMeta {

    public ItemBlockTFForceField(Block block) {
        super(block);
    }

    @Override
    public String getUnlocalizedName(ItemStack stack) {
        return getUnlocalizedName() + "." + (stack.getItemDamage() % BlockTFForceField.names.length);
    }
}
