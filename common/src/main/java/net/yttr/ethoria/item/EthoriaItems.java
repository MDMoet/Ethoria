package net.yttr.ethoria.item;

import net.minecraft.world.item.BlockItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.yttr.ethoria.Ethoria;
import net.yttr.ethoria.block.EthoriaBlocks;

public class EthoriaItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(Ethoria.MODID);

    public static final DeferredItem<BlockItem> JAR = ITEMS.registerSimpleBlockItem(
            "jar",
            EthoriaBlocks.JAR
    );

    public static final DeferredItem<BlockItem> FIREFLY_JAR = ITEMS.registerSimpleBlockItem(
            "firefly_jar",
            EthoriaBlocks.FIREFLY_JAR
    );

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
