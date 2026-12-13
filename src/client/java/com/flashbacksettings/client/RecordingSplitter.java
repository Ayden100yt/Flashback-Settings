package com.flashbacksettings.client;

import com.flashbacksettings.FlashbackSettings;
import com.flashbacksettings.client.mixin.RecorderAccessor;
import com.moulberry.flashback.Flashback;
import com.moulberry.flashback.configuration.FlashbackConfigV1;
import com.moulberry.flashback.record.Recorder;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.network.chat.Component;

public final class RecordingSplitter {

    private static final long TICKS_PER_MINUTE = 20L * 60L;
    private static final SystemToast.SystemToastId TOAST = new SystemToast.SystemToastId();

    private static Recorder lastRecorder;
    private static int part = 1;

    private RecordingSplitter() {
    }

    public static void register() {
        ClientTickEvents.START_CLIENT_TICK.register(RecordingSplitter::tick);
    }

    private static void tick(Minecraft client) {
        try {
            Recorder recorder = Flashback.RECORDER;
            if (recorder != lastRecorder) {
                lastRecorder = recorder;
                part = 1;
            }
            if (recorder == null || recorder.isPaused() || client.player == null || Flashback.isInReplay()) {
                return;
            }
            FlashbackSettings mod = FlashbackSettings.getInstance();
            FlashbackSettings.ModConfig config = mod == null ? null : mod.getConfig();
            if (config == null || !config.autoSplitRecordings) {
                return;
            }
            int ticks = ((RecorderAccessor) recorder).flashbacksettings$getWrittenTicks();
            if (ticks >= config.splitIntervalMinutes * TICKS_PER_MINUTE) {
                split(client, config);
            }
        } catch (Throwable t) {
            FlashbackSettings.LOGGER.warn("[FlashbackSettings] Recording split check failed.", t);
        }
    }

    private static void split(Minecraft client, FlashbackSettings.ModConfig config) {
        FlashbackConfigV1.SubcategoryRecordingControls controls = Flashback.getConfig().recordingControls;
        boolean quicksave = controls.quicksave;
        boolean toasts = controls.showRecordingToasts;
        controls.quicksave = true;
        controls.showRecordingToasts = false;
        try {
            Flashback.finishRecordingReplay();
            Flashback.startRecordingReplay();
        } finally {
            controls.quicksave = quicksave;
            controls.showRecordingToasts = toasts;
        }

        int saved = part;
        Recorder next = Flashback.RECORDER;
        lastRecorder = next;
        part = saved + 1;

        FlashbackSettings.LOGGER.info("[FlashbackSettings] Split recording after {}: saved part {}.",
            formatMinutes(config.splitIntervalMinutes), saved);

        if (toasts && client.gui != null) {
            String message = next != null
                ? "Part " + saved + " saved, part " + (saved + 1) + " started"
                : "Part " + saved + " saved";
            SystemToast.addOrUpdate(client.gui.toastManager(), TOAST,
                Component.literal("Recording split"), Component.literal(message));
        }
    }

    public static String formatMinutes(int minutes) {
        if (minutes < 60) {
            return minutes + "m";
        }
        int hours = minutes / 60;
        int rest = minutes % 60;
        return rest == 0 ? hours + "h" : hours + "h " + rest + "m";
    }
}
