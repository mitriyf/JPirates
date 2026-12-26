package dev.jdevs.jPirates.listener;

import com.github.games647.fastlogin.bukkit.event.BukkitFastLoginEvent;
import com.github.games647.fastlogin.core.PremiumStatus;
import dev.jdevs.jPirates.JPirates;
import dev.jdevs.jPirates.utils.Utils;
import dev.jdevs.jPirates.values.Values;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerLoginEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class LoginListener implements Listener {
    private final Values values;
    private final Utils utils;

    public LoginListener(JPirates plugin) {
        utils = plugin.getUtils();
        values = plugin.getValues();
    }

    @EventHandler
    public void onBukkitFastLoginPreLogin(BukkitFastLoginEvent e) {
        String username = e.getUsername();
        PremiumStatus status = e.getStatus();
        if (!values.isWhitelistEnabled() || status == PremiumStatus.PREMIUM || values.getNicknames().contains(username)) {
            utils.getStatus().put(username, status);
            return;
        }
        e.setKickReason(utils.formatString(values.getWhitelistMessage()));
        e.setResult(PlayerLoginEvent.Result.KICK_WHITELIST);
        e.setCancelled(true);
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent e) {
        utils.getStatus().remove(e.getPlayer().getName());
    }
}
