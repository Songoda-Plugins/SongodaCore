package com.songoda.core.hooks.plugin.reserve;

import net.tnemc.core.Reserve;
import net.tnemc.core.economy.EconomyAPI;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/**
 * Provides access to the optional Reserve economy plugin.
 */
public final class ReserveHook {

    private static ReserveWrapper economy;

    private ReserveHook() {
    }

    /**
     * Resolves Reserve's economy API when the plugin currently provides an economy.
     */
    public static void init() {
        economy = null;

        Plugin plugin = Bukkit.getPluginManager().getPlugin("Reserve");
        if (plugin == null || !plugin.isEnabled()) {
            return;
        }

        Reserve reserve = Reserve.instance();
        if (reserve == null || !reserve.economyProvided()) {
            return;
        }

        EconomyAPI api = reserve.economy();
        if (api != null) {
            economy = new ReserveWrapper(api);
        }
    }

    /**
     * Returns the Reserve economy wrapper when it was initialized successfully.
     *
     * @return the wrapper, if Reserve is providing an economy
     */
    public static @NotNull Optional<ReserveWrapper> getEconomy() {
        return Optional.ofNullable(economy);
    }
}
