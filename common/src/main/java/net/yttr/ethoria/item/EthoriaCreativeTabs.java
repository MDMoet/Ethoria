package net.yttr.ethoria.item;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.yttr.ethoria.Ethoria;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class EthoriaCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Ethoria.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> ETHORIA_TAB =
            TABS.register("ethoria_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + Ethoria.MODID + ".main"))
                    .icon(() -> new ItemStack(EthoriaItems.JAR.get()))
                    .displayItems((params, output) -> {
                        List<Item> mine = new ArrayList<>();
                        for (Item item : BuiltInRegistries.ITEM) {
                            Identifier id = BuiltInRegistries.ITEM.getKey(item);
                            if (id != null && Ethoria.MODID.equals(id.getNamespace())) {
                                mine.add(item);
                            }
                        }
                        mine.sort(Comparator.comparing(i -> BuiltInRegistries.ITEM.getKey(i).getPath()));
                        mine.forEach(output::accept);
                    })
                    .build()
            );

    public static void register(IEventBus bus) {
        TABS.register(bus);
    }
}
