package net.yttr.ethoria;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.yttr.ethoria.block.EthoriaBlocks;
import net.yttr.ethoria.item.EthoriaCreativeTabs;
import net.yttr.ethoria.item.EthoriaItems;
import org.slf4j.Logger;

@Mod(Ethoria.MODID)
public class Ethoria {
    public static final String MODID = "ethoria";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Ethoria(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        EthoriaBlocks.register(modEventBus);
        EthoriaItems.register(modEventBus);
        EthoriaCreativeTabs.register(modEventBus);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("Initializing Ethoria");
    }
}