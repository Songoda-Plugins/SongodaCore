package com.songoda.core.hooks.plugin.playerpoints;

import org.black_ixx.playerpoints.PlayerPointsAPI;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Wraps the PlayerPoints API with the common operations used by Songoda plugins.
 */
public final class PlayerPointsWrapper {

    private final PlayerPointsAPI api;

    /**
     * Creates a wrapper around the PlayerPoints API.
     *
     * @param api the PlayerPoints API
     */
    public PlayerPointsWrapper(@NotNull PlayerPointsAPI api) {
        this.api = api;
    }

    /**
     * Returns the player's current points.
     *
     * @param playerId the player UUID
     * @return the current balance
     */
    public int getBalance(@NotNull UUID playerId) {
        return api.look(playerId);
    }

    /**
     * Checks whether the player has at least the requested number of points.
     *
     * @param playerId the player UUID
     * @param amount the minimum balance
     * @return true when the balance is sufficient
     */
    public boolean has(@NotNull UUID playerId, int amount) {
        return amount >= 0 && api.look(playerId) >= amount;
    }

    /**
     * Adds points to the player's balance.
     *
     * @param playerId the player UUID
     * @param amount the number of points to add
     * @return true when the points were added
     */
    public boolean deposit(@NotNull UUID playerId, int amount) {
        return amount >= 0 && api.give(playerId, amount);
    }

    /**
     * Removes points from the player's balance.
     *
     * @param playerId the player UUID
     * @param amount the number of points to remove
     * @return true when the points were removed
     */
    public boolean withdraw(@NotNull UUID playerId, int amount) {
        return amount >= 0 && api.take(playerId, amount);
    }
}
