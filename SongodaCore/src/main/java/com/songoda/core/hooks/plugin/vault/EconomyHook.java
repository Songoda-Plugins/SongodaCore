package com.songoda.core.hooks.plugin.vault;

import net.milkbowl.vault.economy.Economy;
import com.songoda.core.SongodaPlugin;
import org.bukkit.plugin.RegisteredServiceProvider;

import java.util.Optional;
import java.util.function.Consumer;

public class EconomyHook {

    private static EconomyWrapper economy;

    public static void init() {
        economy = null;
        try {
            RegisteredServiceProvider<Economy> economyService = SongodaPlugin.getInstance().getServer().getServicesManager().getRegistration(Economy.class);
            if (economyService == null || economyService.getProvider() == null) {
                SongodaPlugin.getInstance().getLogger().warning("No Vault economy provider is registered. Economy features will not work.");
                return;
            }
            economy = new EconomyWrapper(economyService.getProvider());
        } catch (LinkageError | RuntimeException exception) {
            SongodaPlugin.getInstance().getLogger().warning("Could not hook into the Vault economy provider: " + exception.getMessage());
        }
    }

    public static Optional<EconomyWrapper> getEconomy() {
        return Optional.ofNullable(economy);
    }

    public static void access(Consumer<EconomyWrapper> economyConsumer) {
        if (economy == null) {
            return;
        }
        economyConsumer.accept(economy);
    }
}
