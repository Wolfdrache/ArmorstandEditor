package com.wolfdrache.ase.ui;

import com.wolfdrache.ase.helper.MessageHelper;
import com.wolfdrache.ase.items.EquipmentEditorItems;
import org.bukkit.Bukkit;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.Map;

public class EquipmentGui implements Listener {
    private class Data {
        public final ArmorStand armorStand;
        public final Inventory inventory;

        public Data(ArmorStand armorStand, Inventory inventory) {
            this.armorStand = armorStand;
            this.inventory = inventory;
        }
    }

    private final Map<Player, Data> playerData = new HashMap<>();

    public void open(Player player, ArmorStand armorStand) {
        Inventory gui = Bukkit.createInventory(null, 18, MessageHelper.createComponent("§6Equipment Bearbeiten"));

        for (int i = 0; i < gui.getSize(); i++) {
            gui.setItem(i, EquipmentEditorItems.BockItem);
        }
        gui.setItem(0, EquipmentEditorItems.HeadItem);
        gui.setItem(9, armorStand.getEquipment().getHelmet());
        gui.setItem(1, EquipmentEditorItems.ChestItem);
        gui.setItem(10, armorStand.getEquipment().getChestplate());
        gui.setItem(2, EquipmentEditorItems.LeggingsItem);
        gui.setItem(11, armorStand.getEquipment().getLeggings());
        gui.setItem(3, EquipmentEditorItems.BootsItem);
        gui.setItem(12, armorStand.getEquipment().getBoots());
        gui.setItem(4, EquipmentEditorItems.MainHandItem);
        gui.setItem(13, armorStand.getEquipment().getItemInMainHand());
        gui.setItem(5, EquipmentEditorItems.OffHandItem);
        gui.setItem(14, armorStand.getEquipment().getItemInOffHand());

        playerData.put(player, new Data(armorStand, gui));
        player.openInventory(gui);
    }

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        Player player = (Player) event.getWhoClicked();
        Data data = playerData.get(player);
        if (data == null) return;
        if (!event.getView().getTopInventory().equals(data.inventory)) return;
        ItemStack clickedItem = event.getCurrentItem();
        if (clickedItem == null) return;
        if (clickedItem.equals(EquipmentEditorItems.HeadItem) || clickedItem.equals(EquipmentEditorItems.ChestItem) ||
                clickedItem.equals(EquipmentEditorItems.LeggingsItem) || clickedItem.equals(EquipmentEditorItems.BootsItem) ||
                clickedItem.equals(EquipmentEditorItems.MainHandItem) || clickedItem.equals(EquipmentEditorItems.OffHandItem) ||
                clickedItem.equals(EquipmentEditorItems.BockItem)) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onInventoryClose(InventoryCloseEvent event) {
        Player player = (Player) event.getPlayer();
        Data data = playerData.get(player);
        if (data == null) return;
        if (!event.getInventory().equals(data.inventory)) return;
        playerData.remove(player);
        if (data.armorStand == null || data.armorStand.isDead()) return;
        data.armorStand.getEquipment().setHelmet(data.inventory.getItem(9));
        data.armorStand.getEquipment().setChestplate(data.inventory.getItem(10));
        data.armorStand.getEquipment().setLeggings(data.inventory.getItem(11));
        data.armorStand.getEquipment().setBoots(data.inventory.getItem(12));
        data.armorStand.getEquipment().setItemInMainHand(data.inventory.getItem(13));
        data.armorStand.getEquipment().setItemInOffHand(data.inventory.getItem(14));
    }
}
