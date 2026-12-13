package com.flashbacksettings;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

public class FlashbackSettings implements ModInitializer {

    public static final String MOD_ID = "flashback-settings";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static FlashbackSettings instance;
    private ModConfig config;

    @Override
    public void onInitialize() {
        instance = this;
        config = loadConfig();
        LOGGER.info("[FlashbackSettings] Loaded. Replay folder: {}", config.replayFolder.isEmpty() ? "(default)" : config.replayFolder);
    }

    public static FlashbackSettings getInstance() {
        return instance;
    }

    public ModConfig getConfig() {
        return config;
    }

    private ModConfig loadConfig() {
        Path configDir = FabricLoader.getInstance().getConfigDir();
        Path configFile = configDir.resolve("flashbacksettings.json");

        if (!Files.exists(configFile)) {
            ModConfig defaults = new ModConfig();
            saveConfig(defaults, configFile);
            return defaults;
        }

        try (Reader reader = Files.newBufferedReader(configFile)) {
            ModConfig loaded = new Gson().fromJson(reader, ModConfig.class);
            if (loaded == null) {
                return new ModConfig();
            }
            if (loaded.replayFolder == null) {
                loaded.replayFolder = "";
            }
            if (loaded.menuStyle == null) {
                loaded.menuStyle = ModConfig.STYLE_VANILLA;
            }
            if (loaded.autoRecordServers == null) {
                loaded.autoRecordServers = new ArrayList<>();
            }
            loaded.autoRecordServers.removeIf(s -> s == null || s.isBlank());
            loaded.clamp();
            return loaded;
        } catch (IOException | JsonParseException e) {
            LOGGER.error("[FlashbackSettings] Failed to read config, using defaults.", e);
            return new ModConfig();
        }
    }

    public void saveConfig() {
        Path configFile = FabricLoader.getInstance().getConfigDir().resolve("flashbacksettings.json");
        saveConfig(this.config, configFile);
    }

    private void saveConfig(ModConfig cfg, Path configFile) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        Path tmp = configFile.resolveSibling(configFile.getFileName() + ".tmp");
        try {
            Files.createDirectories(configFile.getParent());
            try (Writer writer = Files.newBufferedWriter(tmp)) {
                gson.toJson(cfg, writer);
            }
            try {
                Files.move(tmp, configFile, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (IOException atomicFailed) {
                Files.move(tmp, configFile, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException e) {
            LOGGER.error("[FlashbackSettings] Failed to save config.", e);
        }
    }

    public static class ModConfig {
        public String replayFolder = "";
        public boolean dynamicSubfolders = false;
        public boolean subfolderByDate = true;
        public boolean subfolderByServer = true;
        public boolean subfolderByVersion = true;
        public boolean replayButtonInButtonBar = true;

        public boolean autoRecordPerServer = false;
        public List<String> autoRecordServers = new ArrayList<>();
        public boolean autoRecordSingleplayer = false;

        public boolean discardShortReplays = false;
        public int minReplaySeconds = 10;

        public boolean autoSplitRecordings = false;
        public int splitIntervalMinutes = 60;

        public boolean limitStorageSize = false;
        public int maxStorageGb = 20;
        public boolean deleteOldReplays = false;
        public int maxReplayAgeDays = 30;
        public boolean cleanupNotifications = true;

        public static final String STYLE_VANILLA = "vanilla";
        public static final String STYLE_FANCY = "fancy";

        /** Look of the settings screen: "vanilla" or "fancy". */
        public String menuStyle = STYLE_VANILLA;

        public boolean isFancyStyle() {
            return STYLE_FANCY.equalsIgnoreCase(menuStyle);
        }

        public void clamp() {
            this.minReplaySeconds = Math.max(1, Math.min(3600, this.minReplaySeconds));
            this.splitIntervalMinutes = Math.max(1, Math.min(1440, this.splitIntervalMinutes));
            this.maxStorageGb = Math.max(1, Math.min(100000, this.maxStorageGb));
            this.maxReplayAgeDays = Math.max(1, Math.min(36500, this.maxReplayAgeDays));
        }
    }
}
