package net.yttr.ethoria.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.yttr.ethoria.Ethoria;

public class EthoriaBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(Ethoria.MODID);

    public static final DeferredBlock<Block> JAR = BLOCKS.registerBlock(
            "jar",
            properties -> new JarBlock(properties
                    .instabreak()
                    .noOcclusion()
                    .sound(BlockSoundSets.GLASS)
                    .pushReaction(PushReaction.POPPED))
    );

    public static final DeferredBlock<Block> FIREFLY_JAR = BLOCKS.registerBlock(
            "firefly_jar",
            properties -> new Block(properties
                    .instabreak()
                    .lightLevel(state -> 8)
                    .noOcclusion()
                    .sound(BlockSoundSets.GLASS)
                    .pushReaction(PushReaction.POPPED))
    );

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }
}
