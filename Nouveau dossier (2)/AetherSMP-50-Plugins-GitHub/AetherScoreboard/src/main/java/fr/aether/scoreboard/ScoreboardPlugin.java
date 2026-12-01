package fr.aether.scoreboard;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.Statistic;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scoreboard.*;

import java.util.List;

public class ScoreboardPlugin extends JavaPlugin implements Listener {
    private final MiniMessage mm = MiniMessage.miniMessage();
    private int frame = 0;
    private final List<String> titles = List.of(
        "<gradient:#8A2BE2:#00FFFF><bold>AETHER SMP</bold></gradient>",
        "<gradient:#00FFFF:#8A2BE2><bold>AETHER SMP</bold></gradient>",
        "<bold><white>AETHER</white> <aqua>SMP</aqua></bold>"
    );

    @Override
    public void onEnable() {
        saveDefaultConfig();
        Bukkit.getPluginManager().registerEvents(this, this);
        Bukkit.getScheduler().runTaskTimer(this, () -> {
            frame = (frame + 1) % titles.size();
            for (Player player : Bukkit.getOnlinePlayers()) {
                updateBoard(player);
            }
        }, 0L, 10L);
        getLogger().info("AetherScoreboard active !");
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        updateBoard(event.getPlayer());
    }

    private void updateBoard(Player p) {
        ScoreboardManager manager = Bukkit.getScoreboardManager();
        Scoreboard board = p.getScoreboard();
        if (board.equals(manager.getMainScoreboard())) {
            board = manager.getNewScoreboard();
            p.setScoreboard(board);
        }
        Objective obj = board.getObjective("aether");
        if (obj == null) {
            obj = board.registerNewObjective("aether", Criteria.DUMMY, mm.deserialize(titles.get(frame)));
            obj.setDisplaySlot(DisplaySlot.SIDEBAR);
        } else {
            obj.displayName(mm.deserialize(titles.get(frame)));
        }

        int kills = p.getStatistic(Statistic.PLAYER_KILLS);
        int deaths = p.getStatistic(Statistic.DEATHS);
        int hearts = (int) (p.getHealth() / 2.0);
        String ip = getConfig().getString("server-ip", "play.aethersmp.fr");

        setLine(board, obj, 8, "§7§m------------------");
        setLine(board, obj, 7, "§fJoueur: §b" + p.getName());
        setLine(board, obj, 6, "§fCoeurs: §c" + hearts + "❤");
        setLine(board, obj, 5, " ");
        setLine(board, obj, 4, "§fKills: §a" + kills + " §7| §fMorts: §c" + deaths);
        setLine(board, obj, 3, "§fEn ligne: §e" + Bukkit.getOnlinePlayers().size() + "/" + Bukkit.getMaxPlayers());
        setLine(board, obj, 2, "  ");
        setLine(board, obj, 1, "§d" + ip);
    }

    private void setLine(Scoreboard board, Objective obj, int score, String text) {
        String entry = "§" + score + "§r";
        Team team = board.getTeam("line_" + score);
        if (team == null) {
            team = board.registerNewTeam("line_" + score);
            team.addEntry(entry);
            obj.getScore(entry).setScore(score);
        }
        team.prefix(Component.text(text));
    }
}
