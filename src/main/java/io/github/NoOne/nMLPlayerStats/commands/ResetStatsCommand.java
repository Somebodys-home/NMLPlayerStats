package io.github.NoOne.nMLPlayerStats.commands;

import io.github.NoOne.nMLPlayerStats.NMLPlayerStats;
import io.github.NoOne.nMLPlayerStats.statSystem.PlayerStat;
import io.github.NoOne.nMLPlayerStats.statSystem.StatChangeEvent;
import io.github.NoOne.nMLPlayerStats.statSystem.Stats;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class ResetStatsCommand implements CommandExecutor {
    private NMLPlayerStats nmlPlayerStats;

    public ResetStatsCommand(NMLPlayerStats nmlPlayerStats) {
        this.nmlPlayerStats = nmlPlayerStats;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (sender instanceof Player player) {
            Stats newbieStats = Stats.generateNewbieStats();
            Stats playerStats = nmlPlayerStats.getStatConfigManager().getStats(player.getUniqueId());

            player.sendMessage("§aYour stats have been reset.");

            for (PlayerStat playerStat : PlayerStat.values()) {
                Bukkit.getPluginManager().callEvent(new StatChangeEvent(player, playerStat, -(playerStats.getStatValue(playerStat) - newbieStats.getStatValue(playerStat))));
            }
        }

        return true;
    }
}
