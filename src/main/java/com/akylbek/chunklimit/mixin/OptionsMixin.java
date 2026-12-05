package com.akylbek.chunklimit.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.File;
import java.lang.reflect.Field;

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
        try {
            OptionInstance.IntRange expandedRange = new OptionInstance.IntRange(2, maximum);

            Field valuesField = OptionInstance.class.getDeclaredField("values");
            valuesField.setAccessible(true);
            valuesField.set(option, expandedRange);

            Field codecField = OptionInstance.class.getDeclaredField("codec");
            codecField.setAccessible(true);
            codecField.set(option, expandedRange.codec());
        } catch (ReflectiveOperationException exception) {
            throw new IllegalStateException("Chunk Limit could not expand a distance option to " + maximum, exception);
        }
    }
}
