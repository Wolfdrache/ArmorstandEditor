package com.wolfdrache.ase.ui;

import com.wolfdrache.ase.helper.ItemHelper;
import com.wolfdrache.ase.helper.MessageHelper;
import com.wolfdrache.ase.items.AseItems;
import com.wolfdrache.ase.manager.AseManager;
import com.wolfdrache.ase.models.PlayerData;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.Map;

public class AseGui implements Listener {
    private final AseManager aseManager;

    private final Map<Player, Inventory> playerInventories = new HashMap<>();

    public AseGui(AseManager aseManager) {
        this.aseManager = aseManager;
    }

    public void open(Player player) {
        Inventory gui = Bukkit.createInventory(null, 54, MessageHelper.createComponent("§6Armorstand Editor Menu"));
        gui.setItem(0, AseItems.xAxisItem);
        gui.setItem(1, AseItems.yAxisItem);
        gui.setItem(2, AseItems.zAxisItem);
        gui.setItem(4, AseItems.coarseAdjustmentItem);
        gui.setItem(5, AseItems.fineAdjustmentItem);
        gui.setItem(7, AseItems.rotationItem);
        gui.setItem(8, AseItems.placementItem);

        gui.setItem(10, AseItems.headPoseItem);
        gui.setItem(18, AseItems.rightArmPoseItem);
        gui.setItem(19, AseItems.bodyPoseItem);
        gui.setItem(20, AseItems.leftArmPoseItem);
        gui.setItem(21, AseItems.resetPoseItem);
        gui.setItem(27, AseItems.rightLegPoseItem);
        gui.setItem(28, AseItems.equipmentItem);
        gui.setItem(29, AseItems.leftLegPoseItem);

        gui.setItem(37, AseItems.copyItem);
        gui.setItem(38, AseItems.pasteItem);

        gui.setItem(45, AseItems.copySlot1Item);
        gui.setItem(46, AseItems.copySlot2Item);
        gui.setItem(47, AseItems.copySlot3Item);
        gui.setItem(48, AseItems.copySlot4Item);

        gui.setItem(24, AseItems.showArmsItem);
        gui.setItem(25, AseItems.visibilityItem);
        gui.setItem(26, AseItems.sizeItem);
        gui.setItem(34, AseItems.gravityItem);
        gui.setItem(35, AseItems.showBasePlateItem);

        playerInventories.put(player, gui);
        player.openInventory(gui);
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player player)) return;
        if (!playerInventories.containsKey(player)) return;
        if (!event.getView().getTopInventory().equals(playerInventories.get(player))) return;
        event.setCancelled(true);
        ItemStack clickedItem = event.getCurrentItem();
        if (clickedItem == null) return;
        if (ItemHelper.isEditTypeItem(clickedItem)) {
            PlayerData.AseEditType editType = ItemHelper.getEditTypeFromItem(clickedItem);
            aseManager.setPlayerEditType(player, editType);
        } else if (ItemHelper.isAdjustmentTypeItem(clickedItem)) {
            PlayerData.AdjustmentType adjustmentType = ItemHelper.getAdjustmentTypeFromItem(clickedItem);
            aseManager.setPlayerAdjustmentType(player, adjustmentType);
        } else if (ItemHelper.isAxisItem(clickedItem)) {
            PlayerData.Axis axis = ItemHelper.getAxisFromItem(clickedItem);
            aseManager.setPlayerAxis(player, axis);
        } else if (ItemHelper.isCopySlotItem(clickedItem)) {
            int slot = ItemHelper.getCopySlotFromItem(clickedItem);
            aseManager.getPlayerData(player).copySlot = slot;
            player.sendActionBar(MessageHelper.createComponent("§eKopier Slot §6" + slot + " §eaktiviert"));
        }
    }

    @EventHandler
    public void onInventoryClose(InventoryCloseEvent event) {
        Player player = (Player) event.getPlayer();
        if (!playerInventories.containsKey(player)) return;
        if (!event.getInventory().equals(playerInventories.get(player))) return;
        playerInventories.remove(player);
    }
}
