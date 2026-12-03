package com.songoda.core.hooks.plugin.playerpoints;

import org.black_ixx.playerpoints.PlayerPoints;
import org.black_ixx.playerpoints.PlayerPointsAPI;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/**
 * Provides access to the optional PlayerPoints plugin.
 */
public final class PlayerPointsHook {

    private static PlayerPointsWrapper economy;

    private PlayerPointsHook() {
    }

    /**
     * Resolves the PlayerPoints API when the plugin is enabled.
     */
    public static void init() {
        economy = null;

        Plugin plugin = Bukkit.getPluginManager().getPlugin("PlayerPoints");
        if (!(plugin instanceof PlayerPoints playerPoints) || !plugin.isEnabled()) {
            return;
        }

        PlayerPointsAPI api = playerPoints.getAPI();
        if (api != null) {
            economy = new PlayerPointsWrapper(api);
        }
    }

    /**
     * Returns the PlayerPoints API wrapper when it was initialized successfully.
     *
     * @return the wrapper, if PlayerPoints is available
     */
    public static @NotNull Optional<PlayerPointsWrapper> getEconomy() {
        return Optional.ofNullable(economy);
    }
}
