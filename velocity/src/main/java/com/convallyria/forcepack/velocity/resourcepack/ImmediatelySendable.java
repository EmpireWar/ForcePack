package com.convallyria.forcepack.velocity.resourcepack;

import java.util.UUID;

/**
 * A pack that can be offered to a player straight away, without {@code delay-pack-sending-by}.
 * <p>
 * The client stacks server packs in the order it receives them, so {@code PackHandler} sends all of a player's packs
 * one after another from a single task through this, applying the delay once for the whole batch. Sending each pack
 * through {@link com.convallyria.forcepack.api.resourcepack.ResourcePack#setResourcePack(UUID)} would put each one on its
 * own scheduler task when a delay is set, and Velocity runs those concurrently, so the order would be a race.
 */
public interface ImmediatelySendable {

    /**
     * Offers this pack to the player now.
     *
     * @param player the player's UUID
     * @return whether the offer was sent
     */
    boolean sendNow(UUID player);
}
