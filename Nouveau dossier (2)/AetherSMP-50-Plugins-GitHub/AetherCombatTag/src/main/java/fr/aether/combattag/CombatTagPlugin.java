package fr.aether.combattag;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class CombatTagPlugin extends JavaPlugin implements Listener {
    private final Map<UUID, Long> combatTimers = new HashMap<>();
    private final MiniMessage mm = MiniMessage.miniMessage();

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
        Bukkit.getScheduler().runTaskTimer(this, () -> {
            long now = System.currentTimeMillis();
            for (Player p : Bukkit.getOnlinePlayers()) {
                Long end = combatTimers.get(p.getUniqueId());
                if (end != null) {
                    long left = (end - now) / 1000;
                    if (left > 0) {
                        p.sendActionBar(mm.deserialize("<red><bold>⚔ EN COMBAT :</bold></red> <yellow>" + left + "s</yellow> <gray>(Ne déconnectez pas !)</gray>"));
                    } else {
                        combatTimers.remove(p.getUniqueId());
                        p.sendActionBar(mm.deserialize("<green>Vous n'êtes plus en combat.</green>"));
                    }
                }
            }
        }, 0L, 10L);
    }

    @EventHandler
    public void onDamage(EntityDamageByEntityEvent e) {
        if (e.getEntity() instanceof Player victim && e.getDamager() instanceof Player attacker) {
            long expiry = System.currentTimeMillis() + 15000L;
            combatTimers.put(victim.getUniqueId(), expiry);
            combatTimers.put(attacker.getUniqueId(), expiry);
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent e) {
        Player p = e.getPlayer();
        Long end = combatTimers.remove(p.getUniqueId());
        if (end != null && end > System.currentTimeMillis()) {
            p.setHealth(0.0);
            Bukkit.broadcast(mm.deserialize("<dark_red>[COMBAT-LOG]</dark_red> <red>" + p.getName() + " a déconnecté en combat et a été éliminé !</red>"));
        }
    }

    @EventHandler
    public void onCommand(PlayerCommandPreprocessEvent e) {
        Long end = combatTimers.get(e.getPlayer().getUniqueId());
        if (end != null && end > System.currentTimeMillis()) {
            e.setCancelled(true);
            e.getPlayer().sendMessage(mm.deserialize("<red>Commandes bloquées pendant le combat !</red>"));
        }
    }
}
