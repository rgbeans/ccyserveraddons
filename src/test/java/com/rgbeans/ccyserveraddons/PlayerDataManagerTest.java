package com.rgbeans.ccyserveraddons;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PlayerDataManagerTest {
    @TempDir Path plugins;

    @Test
    void keepsUsingExistingPlayerDataDirectory() throws Exception {
        Path previous = Files.createDirectories(plugins.resolve("bullshitadditions/playerdata"));
        Path current = plugins.resolve("ccyserveraddons");
        UUID player = UUID.randomUUID();

        assertEquals(previous.resolve(player + ".yml").toFile(), PlayerDataManager.playerFile(current.toFile(), player));
    }

    @Test
    void keepsUsingPlayerFileAlreadySavedUnderNewName() throws Exception {
        Path previous = Files.createDirectories(plugins.resolve("bullshitadditions/playerdata"));
        Path current = plugins.resolve("ccyserveraddons");
        Path currentPlayerData = Files.createDirectories(current.resolve("playerdata"));
        UUID player = UUID.randomUUID();
        Files.writeString(previous.resolve(player + ".yml"), "emc: 12\n");
        Path currentSave = Files.writeString(currentPlayerData.resolve(player + ".yml"), "emc: 24\n");

        assertEquals(currentSave.toFile(), PlayerDataManager.playerFile(current.toFile(), player));
    }

    @Test
    void freshInstallUsesNewPlayerDataDirectory() {
        Path current = plugins.resolve("ccyserveraddons");
        UUID player = UUID.randomUUID();

        assertEquals(current.resolve("playerdata").resolve(player + ".yml").toFile(),
                PlayerDataManager.playerFile(current.toFile(), player));
    }
}
