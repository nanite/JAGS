package com.unrealdinnerbone.jags.item;

import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockState;

public class GrassSeed extends Item {

    public GrassSeed(Item.Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        BlockState blockState = context.getLevel().getBlockState(context.getClickedPos());
        if(blockState.is(BlockTags.DIRT) && blockState.getBlock() != Blocks.GRASS_BLOCK) {
            context.getLevel().setBlockAndUpdate(context.getClickedPos(), Blocks.GRASS_BLOCK.defaultBlockState());
            BlockSoundSet blockSoundSet = context.getLevel().registryAccess().get(BlockSoundSets.GRASS).orElseThrow().value();
            blockSoundSet.placeSound().ifPresent(soundEventHolder -> {
                context.getPlayer().playSound(soundEventHolder, 1, 1);
            });
            if (!context.getPlayer().getAbilities().instabuild) {
                context.getItemInHand().shrink(1);
            }
            return InteractionResult.SUCCESS_SERVER;
        }else {
            return super.useOn(context);
        }
    }

}
