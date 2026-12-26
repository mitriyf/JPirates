package dev.jdevs.jPirates.compat.abstraction;

import org.bukkit.entity.Player;

public interface JPiratesScheduler {
    void runTask(Player player, Runnable runnable);

    void runTaskLater(Player player, Runnable runnable, long ticks);
}
