package com.akylbek.chunklimit.mixin;

import com.mojang.serialization.Codec;
import net.minecraft.client.OptionInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(OptionInstance.class)
public interface OptionInstanceAccessor<T> {
    @Accessor("values")
    OptionInstance.ValueSet<T> chunklimit$getValues();

    @Mutable
    @Accessor("values")
    void chunklimit$setValues(OptionInstance.ValueSet<T> values);

    @Mutable
    @Accessor("codec")
    void chunklimit$setCodec(Codec<T> codec);
}
