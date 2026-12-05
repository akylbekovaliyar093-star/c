package com.akylbek.chunklimit.mixin;

import net.minecraft.client.Options;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.File;

@Mixin(Options.class)
public abstract class OptionsMixin {
    @Shadow @Final private OptionInstance<Integer> renderDistance;
    @Shadow @Final private OptionInstance<Integer> simulationDistance;

    @Inject(method = "<init>", at = @At("RETURN"))
    private void chunklimit$expandChunkDistanceRanges(Minecraft client, File optionsFile, CallbackInfo ci) {
        chunklimit$setMaximum(renderDistance, 64);
        chunklimit$setMaximum(simulationDistance, 56);
    }

    private static void chunklimit$setMaximum(OptionInstance<Integer> option, int maximum) {
        OptionInstanceAccessor<Integer> accessor = (OptionInstanceAccessor<Integer>) (Object) option;
        OptionInstance.ValueSet<Integer> currentValues = accessor.chunklimit$getValues();

        int minimum;
        if (currentValues instanceof OptionInstance.IntRange range) {
            minimum = range.minInclusive();
        } else if (currentValues instanceof OptionInstance.ClampingLazyMaxIntRange range) {
            minimum = range.minInclusive();
        } else {
            throw new IllegalStateException("Unsupported chunk distance option range: " + currentValues.getClass().getName());
        }

        OptionInstance.IntRange expandedRange = new OptionInstance.IntRange(minimum, maximum);
        accessor.chunklimit$setValues(expandedRange);
        accessor.chunklimit$setCodec(expandedRange.codec());
    }
}
