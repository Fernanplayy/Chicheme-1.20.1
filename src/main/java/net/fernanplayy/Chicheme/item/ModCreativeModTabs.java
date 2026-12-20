package net.fernanplayy.Chicheme.item;

import net.fernanplayy.Chicheme.Chicheme;
import net.fernanplayy.Chicheme.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Chicheme.MOD_ID);

    public static final RegistryObject<CreativeModeTab> CHICHEME_TAB = CREATIVE_MODE_TABS.register("chicheme_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.VASO_SIUMAI.get()))
                    .title(Component.translatable("creativetab.chicheme_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        //items
                        pOutput.accept(ModItems.MONSTER.get());
                        pOutput.accept(ModItems.VASO_SIUMAI.get());
                        //Bloques/items placeables
                        pOutput.accept(ModBlocks.HOJALDRE_SALCHICHA.get());

                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
