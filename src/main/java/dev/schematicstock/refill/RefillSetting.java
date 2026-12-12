package dev.schematicstock.refill;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.LoggerFactory;

public enum RefillSetting {
    EASY_PLACE("tomsmatic-easy-place.txt"),
    PICK_BLOCK("tomsmatic-pick-block.txt");

    private final Path file;
    private boolean enabled;

    RefillSetting(String name) {
        file = FabricLoader.getInstance().getConfigDir().resolve(name);
        enabled = load();
    }

    public boolean enabled() {
        return enabled;
    }

    public boolean toggle() {
        try {
            Files.createDirectories(file.getParent());
            Files.writeString(file, Boolean.toString(!enabled) + "\n");
            enabled = !enabled;
            return true;
        } catch (IOException failure) {
            LoggerFactory.getLogger("Tomsmatic").warn("Could not save " + file, failure);
            return false;
        }
    }

    private boolean load() {
        try {
            return Files.isRegularFile(file) && Boolean.parseBoolean(Files.readString(file).strip());
        } catch (IOException failure) {
            LoggerFactory.getLogger("Tomsmatic").warn("Could not read " + file, failure);
            return false;
        }
    }
}
