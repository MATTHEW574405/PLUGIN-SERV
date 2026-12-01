package fr.aether.altar;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class AltarPlugin extends JavaPlugin implements Listener, CommandExecutor {
    private final MiniMessage mm = MiniMessage.miniMessage();

    @Override
    public void onEnable() {
        saveDefaultConfig();
        Bukkit.getPluginManager().registerEvents(this, this);
        if (getCommand("altar") != null) {
            getCommand("altar").setExecutor(this);
        }
        getLogger().info("AetherAltar v1.0.0 (Twist Eclipse) charge avec succes !");
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        // Hook d'initialisation joueur pour AetherAltar
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        String prefix = getConfig().getString("prefix", "<aqua>[AetherAltar]</aqua> ");
        sender.sendMessage(mm.deserialize(prefix + "<white>Module <aqua>AetherAltar</aqua> actif ! (Autel de sacrifice au spawn pour echanger des ames contre des enchantements interdits)</white>"));
        if (sender instanceof Player p) {
            p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.7f, 1.2f);
        }
        return true;
    }
}
