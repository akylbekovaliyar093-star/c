package com.akylbek.chunklimit.mixin;

import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(Options.class)
public abstract class OptionsMixin {
    // In the 1.20.1 Options constructor the two 32-valued upper bounds are
    // the render-distance and simulation-distance sliders, in that order.
    @ModifyConstant(
            method = "<init>",
            constant = @Constant(intValue = 32, ordinal = 0),
            require = 1
    )
    private int chunklimit$raiseRenderDistance(int original) {
        return 64;
    }

    @ModifyConstant(
            method = "<init>",
            constant = @Constant(intValue = 32, ordinal = 1),
            require = 1
    )
    private int chunklimit$raiseSimulationDistance(int original) {
        return 56;
    }
}
