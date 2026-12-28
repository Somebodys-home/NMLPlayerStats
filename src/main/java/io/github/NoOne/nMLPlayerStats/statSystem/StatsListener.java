package io.github.NoOne.nMLPlayerStats.statSystem;

import io.github.NoOne.nMLPlayerStats.NMLPlayerStats;
import io.github.NoOne.nMLPlayerStats.StatConfigManager;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class StatsListener implements Listener {
    private StatConfigManager statConfigManager;

    public StatsListener(NMLPlayerStats nmlPlayerStats) {
        statConfigManager = nmlPlayerStats.getStatConfigManager();
    }

    @EventHandler (priority = EventPriority.MONITOR)
    public void finalizeStatChange(StatChangeEvent event) {
        Player player = event.getPlayer();
        double change = event.getChange();
        PlayerStat stat = event.getStat();
        Stats stats = statConfigManager.getStats(player.getUniqueId());

        if (change == 0 || event.isCancelled()) {
            return;
        } else {
            stats.addToStat(stat, change);
        }

        switch (stat) {
            case HEALTH -> player.setHealth(Math.min(player.getHealth() + change, player.getMaxHealth()));
            case MAX_HEALTH -> player.setMaxHealth(player.getMaxHealth() + change);
            case SPEED -> player.setWalkSpeed((float) (.2 * (stats.getStatValue(PlayerStat.SPEED) / 100.0)));
        }
    }

    @EventHandler
    public void setStatsOnJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        Stats stats = statConfigManager.getStats(player.getUniqueId());

        if (stats == null) {
            statConfigManager.saveNewbieStats(player);
        } else {
            player.setMaxHealth(stats.getStatValue(PlayerStat.MAX_HEALTH));
            player.setWalkSpeed((float) (.2 * (stats.getStatValue(PlayerStat.SPEED) / 100.0)));
        }
    }
}
