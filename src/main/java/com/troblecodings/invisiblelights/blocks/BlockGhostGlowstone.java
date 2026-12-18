package com.troblecodings.invisiblelights.blocks;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;

public class BlockGhostGlowstone extends Block {

    public BlockGhostGlowstone(final Block.Properties props) {
        super(props.sound(BlockSoundSets.GLASS).strength(0.3f).noOcclusion());
    }
}
