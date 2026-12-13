package com.flashbacksettings.client.mixin;

import com.moulberry.flashback.record.Recorder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = Recorder.class, remap = false)
public interface RecorderAccessor {
    @Accessor(value = "writtenTicks", remap = false)
    int flashbacksettings$getWrittenTicks();
}
