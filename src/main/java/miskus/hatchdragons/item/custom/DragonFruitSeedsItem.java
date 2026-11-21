package miskus.hatchdragons.item.custom;

import net.minecraft.item.Item;
import miskus.hatchdragons.block.ModBlocks;
import miskus.hatchdragons.block.custom.DragonFruitTreeBlock;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class DragonFruitSeedsItem extends Item {

    public DragonFruitSeedsItem(Settings settings) {
        super(settings);
    }
    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {

        World world = context.getWorld();
        BlockPos pos = context.getBlockPos().up();

        if (world.isAir(pos)) {

            world.setBlockState(
                    pos,
                    ModBlocks.DRAGON_FRUIT_TREE_BLOCK
                            .getDefaultState()
                            .with(DragonFruitTreeBlock.AGE, 0)
            );

            context.getStack().decrement(1);

            return ActionResult.SUCCESS;
        }

        return ActionResult.PASS;
    }
}
