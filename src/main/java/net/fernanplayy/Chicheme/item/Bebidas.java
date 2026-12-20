package net.fernanplayy.Chicheme.item;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;

//lowkey me lo dio el ai de google, es para hacer los items q son bebidas suenen y tengan la animacion como las pociones
public class Bebidas extends Item {
    public Bebidas(Properties pProperties) {
        super(pProperties);
    }

    //animacion.
    @Override
    public UseAnim getUseAnimation(ItemStack pStack) {
        return UseAnim.DRINK;
    }

    //sonido i wonder what getEatingSound could possibly mean
    @Override
    public SoundEvent getEatingSound() {
        return SoundEvents.GENERIC_DRINK;
    }
}
