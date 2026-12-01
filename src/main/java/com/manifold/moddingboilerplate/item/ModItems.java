package com.manifold.moddingboilerplate.item;

import com.manifold.moddingboilerplate.ModdingBoilerplate;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ModdingBoilerplate.MODID);


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
