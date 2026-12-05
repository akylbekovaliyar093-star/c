package com.akylbek.chunklimit.mixin;

import com.mojang.serialization.Codec;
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
            boolean rangeUpdated = false;
            boolean codecUpdated = false;

            for (Field field : OptionInstance.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object currentValue = field.get(option);

                // Find the range by its runtime type instead of a field name,
                // because Minecraft's production names are remapped.
                if (currentValue instanceof OptionInstance.IntRange) {
                    field.set(option, expandedRange);
                    rangeUpdated = true;
                } else if (currentValue instanceof Codec<?>) {
                    field.set(option, expandedRange.codec());
                    codecUpdated = true;
                }
            }

            if (!rangeUpdated || !codecUpdated) {
                throw new NoSuchFieldException("Could not locate range/codec fields (range="
                        + rangeUpdated + ", codec=" + codecUpdated + ")");
            }
        } catch (ReflectiveOperationException | RuntimeException exception) {
            throw new IllegalStateException("Chunk Limit could not expand a distance option to " + maximum, exception);
        }
    }
}
