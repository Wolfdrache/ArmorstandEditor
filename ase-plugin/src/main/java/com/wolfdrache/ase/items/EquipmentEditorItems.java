package com.wolfdrache.ase.items;

import com.wolfdrache.ase.helper.ItemHelper;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class EquipmentEditorItems {
    public static final ItemStack BockItem = ItemHelper.createItemWithLore(Material.BARRIER, "");
    public static final ItemStack HeadItem = ItemHelper.createItemWithLore(Material.LEATHER_HELMET, "§6Kopf");
    public static final ItemStack ChestItem = ItemHelper.createItemWithLore(Material.LEATHER_CHESTPLATE, "§6Brust");
    public static final ItemStack LeggingsItem = ItemHelper.createItemWithLore(Material.LEATHER_LEGGINGS, "§6Beine");
    public static final ItemStack BootsItem = ItemHelper.createItemWithLore(Material.LEATHER_BOOTS, "§6Füße");
    public static final ItemStack MainHandItem = ItemHelper.createItemWithLore(Material.IRON_SWORD, "§6Haupthand");
    public static final ItemStack OffHandItem = ItemHelper.createItemWithLore(Material.SHIELD, "§6Nebenhand");
}
