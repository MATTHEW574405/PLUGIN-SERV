package fr.aether.rifts;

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

public class RiftsPlugin extends JavaPlugin implements Listener, CommandExecutor {
    private final MiniMessage mm = MiniMessage.miniMessage();

    @Override
    public void onEnable() {
        saveDefaultConfig();
        Bukkit.getPluginManager().registerEvents(this, this);
        if (getCommand("rifts") != null) {
            getCommand("rifts").setExecutor(this);
        }
        getLogger().info("AetherRifts v1.0.0 (Twist Eclipse) charge avec succes !");
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        // Hook d'initialisation joueur pour AetherRifts
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        String prefix = getConfig().getString("prefix", "<aqua>[AetherRifts]</aqua> ");
        sender.sendMessage(mm.deserialize(prefix + "<white>Module <aqua>AetherRifts</aqua> actif ! (Failles dimensionnelles apparaissant sur la map avec vagues de boss et loot rare)</white>"));
        if (sender instanceof Player p) {
            p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.7f, 1.2f);
        }
        return true;
    }
}
