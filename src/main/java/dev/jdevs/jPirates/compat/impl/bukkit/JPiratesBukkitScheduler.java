package dev.jdevs.jPirates.compat.impl.bukkit;

import dev.jdevs.jPirates.JPirates;
import dev.jdevs.jPirates.compat.abstraction.JPiratesScheduler;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitScheduler;

public class JPiratesBukkitScheduler implements JPiratesScheduler {
    private final JPirates plugin;
    private final BukkitScheduler scheduler;

    public JPiratesBukkitScheduler(JPirates plugin) {
        this.plugin = plugin;
        scheduler = plugin.getServer().getScheduler();
    }

    @Override
    public void runTask(Player player, Runnable runnable) {
        scheduler.runTask(plugin, runnable);
    }

    @Override
    public void runTaskLater(Player player, Runnable runnable, long ticks) {
        scheduler.runTaskLater(plugin, runnable, ticks);
    }
}
