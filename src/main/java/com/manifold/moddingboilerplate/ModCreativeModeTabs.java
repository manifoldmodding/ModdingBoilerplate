package com.manifold.moddingboilerplate;

import com.manifold.moddingboilerplate.ModdingBoilerplate;
import com.manifold.moddingboilerplate.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ModdingBoilerplate.MODID);


    public static final Supplier<CreativeModeTab> BISMUTH_ITEMS = CREATIVE_MODE_TAB.register("bismuth_items_tab",
            () -> CreativeModeTab.builder()

                    .title(Component.translatable("creativemodetab.tutorialmod.bismuth_items"))
                    .displayItems((itemDisplayParameters, output) ->{

                    }).build());



    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
