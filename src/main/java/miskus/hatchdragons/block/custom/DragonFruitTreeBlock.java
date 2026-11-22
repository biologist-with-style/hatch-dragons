package miskus.hatchdragons.block.custom;

import miskus.hatchdragons.block.ModBlocks;
import miskus.hatchdragons.item.ModItems;
import net.minecraft.block.BlockState;
import net.minecraft.block.SweetBerryBushBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.ActionResult;
import net.minecraft.world.WorldView;

public class DragonFruitTreeBlock extends SweetBerryBushBlock {

        public DragonFruitTreeBlock(Settings settings) {
            super(settings);
        }

    @Override
    public ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state) {
        return new ItemStack(ModBlocks.DRAGON_FRUIT_TREE_BLOCK);
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos,
                                 PlayerEntity player, BlockHitResult hit) {
            if (state.get(AGE) == 3) {
            int fruitCount = 3 + world.random.nextInt(5);
            dropStack(world, pos, new ItemStack(ModItems.DRAGON_FRUIT, fruitCount
            ));
            world.setBlockState(pos, state.with(AGE, 2)
            );
            return ActionResult.SUCCESS;
        }return ActionResult.PASS;
    }

    @Override
    protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity) {}
}
