package com.manifold.moddingboilerplate.mixins;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class TestMixin {
    private static boolean testmod$printed;

    @Inject(method = "tick", at = @At("HEAD"))
    private void testmod$onTick(CallbackInfo ci) {
        if (!testmod$printed) {
            testmod$printed = true;
            System.out.println("Mixin test passed: Minecraft.tick was reached.");
        }
    }
}
