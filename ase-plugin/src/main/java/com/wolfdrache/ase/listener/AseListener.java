package com.wolfdrache.ase.listener;

import com.wolfdrache.ase.helper.ItemHelper;
import com.wolfdrache.ase.items.AseItems;
import com.wolfdrache.ase.manager.AseManager;
import com.wolfdrache.ase.ui.AseGui;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;

public class AseListener implements Listener {
    private final AseManager aseManager;
    private final AseGui aseGui;

    public AseListener(AseManager aseManager, AseGui aseGui) {
        this.aseManager = aseManager;
        this.aseGui = aseGui;
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        aseManager.removePlayerData(event.getPlayer());
    }

    @EventHandler
    public void onPlayerClickEditorItem(PlayerInteractEvent event) {
        ItemStack clickedItem = event.getItem();
        if (clickedItem == null) return;
        if (!clickedItem.isSimilar(AseItems.editorItem())) return;
        Player player = event.getPlayer();
        if (!player.hasPermission("ase.use")) return;
        event.setCancelled(true);
        aseGui.open(player);
    }

    @EventHandler (priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onArmorstandRename (PlayerInteractAtEntityEvent event) {
        Player player = event.getPlayer();
        if (!player.hasPermission("ase.use")) return;
        ItemStack itemInHand = player.getInventory().getItemInMainHand();
        if (!ItemHelper.isNameTagItem(itemInHand)) return;
        event.setCancelled(true);
        Entity entity = event.getRightClicked();
        if (!(entity instanceof ArmorStand armorStand)) return;
        armorStand.setCustomNameVisible(true);
        armorStand.customName(itemInHand.getItemMeta().displayName());
    }
    @EventHandler (priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerTryEditArmorstand(PlayerInteractAtEntityEvent event) {
        Player player = event.getPlayer();
        if (!player.hasPermission("ase.use")) return;
        ItemStack itemInHand = player.getInventory().getItemInMainHand();
        if (!itemInHand.isSimilar(AseItems.editorItem())) return;
        event.setCancelled(true);
        Entity entity = event.getRightClicked();
        if (!(entity instanceof ArmorStand armorStand)) return;
        aseManager.playerEditsArmorstand(player, armorStand, player.isSneaking());
    }
    @EventHandler (priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerTryEditArmorstandLeft(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player player)) return;
        if (!player.hasPermission("ase.use")) return;
        ItemStack itemInHand = player.getInventory().getItemInMainHand();
        if (!itemInHand.isSimilar(AseItems.editorItem())) return;
        event.setCancelled(true);
        Entity entity = event.getEntity();
        if (!(entity instanceof ArmorStand armorStand)) return;
        aseManager.playerEditsArmorstand(player, armorStand, true);
    }
}
