package fr.aether.eclipse;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.*;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class EclipsePlugin extends JavaPlugin implements Listener, CommandExecutor {
    private boolean eclipseActive = false;
    private BossBar bossBar;
    private final MiniMessage mm = MiniMessage.miniMessage();

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
        if (getCommand("eclipse") != null) getCommand("eclipse").setExecutor(this);
        bossBar = Bukkit.createBossBar("§5§l⚠ ÉCLIPSE SOLAIRE ACTIVE - PVP & LOOT X2 ⚠", BarColor.PURPLE, BarStyle.SEGMENTED_10);

        // Declenchement automatique toutes les 2 heures (144000 ticks)
        Bukkit.getScheduler().runTaskTimer(this, () -> toggleEclipse(true), 144000L, 144000L);
    }

    public void toggleEclipse(boolean state) {
        this.eclipseActive = state;
        for (World w : Bukkit.getWorlds()) {
            if (w.getEnvironment() == World.Environment.NORMAL) {
                w.setPVP(state);
                if (state) w.setTime(18000L);
            }
        }
        if (state) {
            Bukkit.broadcast(mm.deserialize("<dark_purple><bold>[ÉCLIPSE]</bold></dark_purple> <light_purple>L'Éclipse Solaire commence ! Le PvP est activé partout et les butins sont doublés pendant 15 minutes !</light_purple>"));
            for (Player p : Bukkit.getOnlinePlayers()) {
                bossBar.addPlayer(p);
                p.playSound(p.getLocation(), Sound.ENTITY_WITHER_SPAWN, 0.8f, 0.7f);
                p.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, 18000, 0));
            }
            Bukkit.getScheduler().runTaskLater(this, () -> toggleEclipse(false), 18000L);
        } else {
            bossBar.removeAll();
            Bukkit.broadcast(mm.deserialize("<gold><bold>[ÉCLIPSE]</bold></gold> <yellow>Le soleil revient. La paix est restaurée.</yellow>"));
        }
    }

    @EventHandler
    public void onMobDeath(EntityDeathEvent e) {
        if (!eclipseActive) return;
        LivingEntity ent = e.getEntity();
        if (!(ent instanceof Player) && ent.getType() != EntityType.ARMOR_STAND) {
            for (ItemStack drop : e.getDrops()) {
                drop.setAmount(Math.min(64, drop.getAmount() * 2));
            }
            e.setDroppedExp(e.getDroppedExp() * 2);
        }
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("aether.eclipse.admin")) return true;
        toggleEclipse(!eclipseActive);
        return true;
    }
}
