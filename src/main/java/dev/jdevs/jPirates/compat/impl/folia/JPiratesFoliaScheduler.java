package dev.jdevs.jPirates.compat.impl.folia;

import dev.jdevs.jPirates.JPirates;
import dev.jdevs.jPirates.compat.abstraction.JPiratesScheduler;
import io.papermc.paper.threadedregions.scheduler.GlobalRegionScheduler;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class JPiratesFoliaScheduler implements JPiratesScheduler {
    private final JPirates plugin;
    private final GlobalRegionScheduler globalScheduler;

    public JPiratesFoliaScheduler(JPirates plugin) {
        this.plugin = plugin;
        globalScheduler = Bukkit.getGlobalRegionScheduler();
    }

    @Override
    public void runTask(Player player, Runnable runnable) {
        if (player == null) {
            globalScheduler.run(plugin, task -> runnable.run());
        } else {
            player.getScheduler().run(plugin, task -> runnable.run(), null);
        }
    }

    @Override
    public void runTaskLater(Player player, Runnable runnable, long ticks) {
        if (player == null) {
            globalScheduler.runDelayed(plugin, task -> runnable.run(), ticks);
        } else {
            player.getScheduler().runDelayed(plugin, task -> runnable.run(), null, ticks);
        }
    }
}
