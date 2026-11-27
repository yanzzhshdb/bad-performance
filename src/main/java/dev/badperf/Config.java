package dev.badperf;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Config {
    private static final Logger LOG = LoggerFactory.getLogger("BadPerformance");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("badperformance.json");

    private static Config instance = new Config();

    public boolean enabled = true;
    /** Jarak maksimum dalam blok. 0 = tanpa batas (vanilla). */
    public int entityDistance = 64;
    public int blockEntityDistance = 48;
    /** Persentase partikel yang tetap ditampilkan. */
    public int particlePercent = 50;
    public boolean disableWeather = false;
    public boolean disableClouds = false;
    public boolean disableSky = false;
    /** Batas FPS saat jendela tidak aktif. 0 = mati. */
    public int unfocusedFps = 15;
    public boolean showFps = true;

    public static Config get() {
        return instance;
    }

    public static void load() {
        if (Files.exists(FILE)) {
            try {
                Config loaded = GSON.fromJson(Files.readString(FILE), Config.class);
                if (loaded != null) instance = loaded;
            } catch (IOException | RuntimeException e) {
                LOG.warn("Config rusak, pakai default", e);
            }
        }
        instance.sanitize();
        save();
    }

    public static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(instance));
        } catch (IOException e) {
            LOG.warn("Gagal menyimpan config", e);
        }
    }

    public static void reset() {
        instance = new Config();
        save();
    }

    private void sanitize() {
        entityDistance = Math.max(0, Math.min(256, entityDistance));
        blockEntityDistance = Math.max(0, Math.min(256, blockEntityDistance));
        particlePercent = Math.max(0, Math.min(100, particlePercent));
        unfocusedFps = Math.max(0, Math.min(60, unfocusedFps));
    }
}
