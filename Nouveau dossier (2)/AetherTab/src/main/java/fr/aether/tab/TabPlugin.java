package fr.aether.tab;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public class TabPlugin extends JavaPlugin {
    private final MiniMessage mm = MiniMessage.miniMessage();

    @Override
    public void onEnable() {
        Bukkit.getScheduler().runTaskTimer(this, () -> {
            double tps = Math.min(20.0, Bukkit.getTPS()[0]);
            int online = Bukkit.getOnlinePlayers().size();
            for (Player p : Bukkit.getOnlinePlayers()) {
                p.sendPlayerListHeaderAndFooter(
                    mm.deserialize("\n<gradient:#8A2BE2:#00FFFF><bold>✦ AETHER SMP ✦</bold></gradient>\n<gray>Survie • PvP • Twist Eclipse</gray>\n"),
                    mm.deserialize("\n<gray>Joueurs:</gray> <aqua>" + online + "</aqua> <dark_gray>|</dark_gray> <gray>Ping:</gray> <green>" + p.getPing() + "ms</green> <dark_gray>|</dark_gray> <gray>TPS:</gray> <yellow>" + String.format("%.1f", tps) + "</yellow>\n<light_purple>play.aethersmp.fr</light_purple>\n")
                );
                p.playerListName(mm.deserialize("<dark_gray>[<aqua>Aether</aqua>]</dark_gray> <white>" + p.getName() + "</white> <red>" + (int)(p.getHealth()/2) + "❤</red>"));
            }
        }, 0L, 20L);
    }
}
