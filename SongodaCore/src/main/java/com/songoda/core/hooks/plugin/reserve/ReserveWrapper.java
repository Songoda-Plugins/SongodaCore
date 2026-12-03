package com.songoda.core.hooks.plugin.reserve;

import net.tnemc.core.economy.EconomyAPI;
import org.jetbrains.annotations.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Wraps Reserve's economy API with balance operations for player accounts.
 */
public final class ReserveWrapper {

    private final EconomyAPI economy;

    /**
     * Creates a wrapper around the Reserve economy API.
     *
     * @param economy the Reserve economy API
     */
    public ReserveWrapper(@NotNull EconomyAPI economy) {
        this.economy = economy;
    }

    /**
     * Checks whether the player has at least the requested balance.
     *
     * @param playerId the player UUID
     * @param amount the minimum balance
     * @return true when the balance is sufficient
     */
    public boolean has(@NotNull UUID playerId, @NotNull BigDecimal amount) {
        return amount.signum() >= 0 && economy.hasHoldings(playerId, amount);
    }

    /**
     * Adds the requested amount to the player's balance.
     *
     * @param playerId the player UUID
     * @param amount the amount to add
     * @return true when the amount was added
     */
    public boolean deposit(@NotNull UUID playerId, @NotNull BigDecimal amount) {
        return amount.signum() >= 0 && economy.addHoldings(playerId, amount);
    }

    /**
     * Removes the requested amount from the player's balance.
     *
     * @param playerId the player UUID
     * @param amount the amount to remove
     * @return true when the amount was removed
     */
    public boolean withdraw(@NotNull UUID playerId, @NotNull BigDecimal amount) {
        return amount.signum() >= 0 && economy.removeHoldings(playerId, amount);
    }
}
