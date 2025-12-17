package net.jonny5.tutorialmod.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.jonny5.tutorialmod.component.ModDataComponents;

public class AreaClearToolItem extends Item {

    public AreaClearToolItem(Properties properties) {
        super(properties);
    }

    @Override
    public boolean mineBlock(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity entity) {
        if (!level.isClientSide() && entity instanceof ServerPlayer player) {

            Integer storedRange = stack.getComponents().get(ModDataComponents.RANGE.get());
            int range = storedRange != null ? storedRange : 1;

            for (int x = -range; x <= range; x++) {
                for (int z = -range; z <= range; z++) {

                    BlockPos targetPos = pos.offset(x, 0, z);
                    BlockState targetState = level.getBlockState(targetPos);

                    if (!targetState.isAir()
                            && targetState.getDestroySpeed(level, targetPos) >= 0
                            && targetState.getBlock() != Blocks.BEDROCK) {

                        Block.getDrops(
                                targetState,
                                (ServerLevel) level,
                                targetPos,
                                null,
                                player,
                                stack
                        ).forEach(drop ->
                                Block.popResource(
                                        level,
                                        targetPos,
                                        drop
                                )
                        );

                        level.setBlockAndUpdate(targetPos, Blocks.AIR.defaultBlockState());

                        stack.hurtAndBreak(
                                1,
                                player,
                                EquipmentSlot.MAINHAND
                        );

                        level.playSound(
                                null,
                                targetPos,
                                SoundEvents.STONE_BREAK,
                                SoundSource.BLOCKS,
                                1.5F,
                                0.8F
                        );
                    }
                }
            }
        }

        return true;
    }
}

