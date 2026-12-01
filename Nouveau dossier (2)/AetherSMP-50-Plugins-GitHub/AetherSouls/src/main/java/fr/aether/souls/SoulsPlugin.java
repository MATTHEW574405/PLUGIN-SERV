package fr.aether.souls;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public class SoulsPlugin extends JavaPlugin implements Listener {
    private final MiniMessage mm = MiniMessage.miniMessage();

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
    }

    @EventHandler
    public void onPlayerKill(PlayerDeathEvent e) {
        Player victim = e.getEntity();
        Player killer = victim.getKiller();

        AttributeInstance victimAttr = victim.getAttribute(Attribute.MAX_HEALTH);
        if (victimAttr != null && victimAttr.getBaseValue() > 6.0) {
            victimAttr.setBaseValue(victimAttr.getBaseValue() - 2.0);
            victim.sendMessage(mm.deserialize("<red>Vous avez perdu 1 coeur permanent !</red>"));
        }

        if (killer != null && !killer.equals(victim)) {
            AttributeInstance killerAttr = killer.getAttribute(Attribute.MAX_HEALTH);
            if (killerAttr != null && killerAttr.getBaseValue() < 40.0) {
                killerAttr.setBaseValue(killerAttr.getBaseValue() + 2.0);
                killer.sendMessage(mm.deserialize("<light_purple>+1 Coeur volé à " + victim.getName() + " !</light_purple>"));
                killer.playSound(killer.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1f, 0.5f);
            } else {
                e.getDrops().add(createSoulCrystal());
            }
        }
    }

    @EventHandler
    public void onUseCrystal(PlayerInteractEvent e) {
        ItemStack item = e.getItem();
        if (item != null && item.getType() == Material.NETHER_STAR && item.hasItemMeta() && "§d§lCristal d'Âme".equals(item.getItemMeta().getDisplayName())) {
            Player p = e.getPlayer();
            AttributeInstance attr = p.getAttribute(Attribute.MAX_HEALTH);
            if (attr != null && attr.getBaseValue() < 40.0) {
                attr.setBaseValue(attr.getBaseValue() + 2.0);
                item.setAmount(item.getAmount() - 1);
                p.sendMessage(mm.deserialize("<green>Vous absorbez un Cristal d'Âme (+1 Coeur) !</green>"));
                p.playSound(p.getLocation(), Sound.BLOCK_BEACON_ACTIVATE, 1f, 1.5f);
            }
        }
    }

    private ItemStack createSoulCrystal() {
        ItemStack star = new ItemStack(Material.NETHER_STAR);
        ItemMeta meta = star.getItemMeta();
        meta.setDisplayName("§d§lCristal d'Âme");
        meta.setLore(List.of("§7Clic droit pour gagner", "§d+1 Coeur permanent"));
        star.setItemMeta(meta);
        return star;
    }
}
