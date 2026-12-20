package net.fernanplayy.Chicheme.item;

import net.fernanplayy.Chicheme.Chicheme;
import net.fernanplayy.Chicheme.block.ModBlocks;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Chicheme.MOD_ID);

    //registro de items
    public static final RegistryObject<Item> MONSTER = ITEMS.register("monster",
            () -> new Bebidas(new Item.Properties().food(ModFoods.MONSTER)));
    public static final RegistryObject<Item> VASO_SIUMAI = ITEMS.register("vaso_siumai",
            () -> new Item(new Item.Properties().food(ModFoods.VASO_SIUMAI)));

    
    public static final RegistryObject<Item> HOJALDRE_SALCHICHA = ITEMS.register("hojaldre_salchicha",
            () -> new BlockItem(ModBlocks.HOJALDRE_SALCHICHA.get(),
                    new BlockItem.Properties().food(ModFoods.HOJALDRE_SALCHICHA)));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
