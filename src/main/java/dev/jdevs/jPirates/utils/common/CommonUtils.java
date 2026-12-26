package dev.jdevs.jPirates.utils.common;

import dev.jdevs.jPirates.JPirates;
import dev.jdevs.jPirates.compat.abstraction.JPiratesScheduler;
import dev.jdevs.jPirates.utils.Utils;
import org.bukkit.entity.Player;

public class CommonUtils {
    private final JPiratesScheduler scheduler;
    private final JPirates plugin;
    private final Utils utils;

    public CommonUtils(Utils utils, JPirates plugin) {
        this.utils = utils;
        this.plugin = plugin;
        scheduler = plugin.getJPiratesScheduler();
    }

    public void broadcast(String message) {
        String text = utils.formatString(message);
        for (Player player : plugin.getServer().getOnlinePlayers()) {
            player.sendMessage(text);
        }
    }

    public void dispatchConsole(String cmd) {
        scheduler.runTaskLater(null, () -> plugin.getServer().dispatchCommand(plugin.getServer().getConsoleSender(), cmd), 0);
    }
}
