package com.wolfdrache.ase.helper;

import com.wolfdrache.ase.models.PlayerData;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.Arrays;

public class ItemHelper {
    private static final NamespacedKey editorItemKey = new NamespacedKey("armorstandeditor", "armorstand_editor_item");
    private static final NamespacedKey editTypeKey = new NamespacedKey("armorstandeditor", "edit_type");
    private static final NamespacedKey adjustmentTypeKey = new NamespacedKey("armorstandeditor", "adjustment_type");
    private static final NamespacedKey axisTypeKey = new NamespacedKey("armorstandeditor", "axis_type");
    private static final NamespacedKey copySlotKey = new NamespacedKey("armorstandeditor", "copy_slot");
    private static final NamespacedKey nameTagKey = new NamespacedKey("armorstandeditor", "name_tag");

    public static ItemStack createItemWithLore(Material material, String displayName, String... lore) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(MessageHelper.createComponent(displayName));
            meta.lore(Arrays.stream(lore)
                    .map(MessageHelper::createComponent)
                    .toList());
            meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
            meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
            meta.addItemFlags(ItemFlag.HIDE_ITEM_SPECIFICS);
            item.setItemMeta(meta);
        }
        return item;
    }

    public static ItemStack createAxisItem(PlayerData.Axis axis, Material material, String displayName, String... lore) {
        ItemStack item = createItemWithLore(material, displayName, lore);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.getPersistentDataContainer().set(axisTypeKey, PersistentDataType.STRING, axis.name());
            item.setItemMeta(meta);
        }
        return item;
    }
    public static boolean isAxisItem(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return false;
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return false;
        return meta.getPersistentDataContainer().has(axisTypeKey, PersistentDataType.STRING);
    }
    public static PlayerData.Axis getAxisFromItem(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return null;
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return null;
        String axisName = meta.getPersistentDataContainer().get(axisTypeKey, PersistentDataType.STRING);
        if (axisName == null) return null;
        try {
            return PlayerData.Axis.valueOf(axisName);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    public static ItemStack createEditTypeItem(PlayerData.AseEditType editType, Material material, String displayName, String... lore) {
        ItemStack item = createItemWithLore(material, displayName, lore);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.getPersistentDataContainer().set(editTypeKey, PersistentDataType.STRING, editType.name());
            item.setItemMeta(meta);
        }
        return item;
    }
    public static boolean isEditTypeItem(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return false;
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return false;
        return meta.getPersistentDataContainer().has(editTypeKey, PersistentDataType.STRING);
    }
    public static PlayerData.AseEditType getEditTypeFromItem(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return null;
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return null;
        String editTypeName = meta.getPersistentDataContainer().get(editTypeKey, PersistentDataType.STRING);
        if (editTypeName == null) return null;
        try {
            return PlayerData.AseEditType.valueOf(editTypeName);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    public static ItemStack createAdjustmentTypeItem(PlayerData.AdjustmentType adjustmentType, Material material, String displayName, String... lore) {
        ItemStack item = createItemWithLore(material, displayName, lore);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.getPersistentDataContainer().set(adjustmentTypeKey, PersistentDataType.STRING, adjustmentType.name());
            item.setItemMeta(meta);
        }
        return item;
    }
    public static boolean isAdjustmentTypeItem(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return false;
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return false;
        return meta.getPersistentDataContainer().has(adjustmentTypeKey, PersistentDataType.STRING);
    }
    public static PlayerData.AdjustmentType getAdjustmentTypeFromItem(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return null;
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return null;
        String adjustmentTypeName = meta.getPersistentDataContainer().get(adjustmentTypeKey, PersistentDataType.STRING);
        if (adjustmentTypeName == null) return null;
        try {
            return PlayerData.AdjustmentType.valueOf(adjustmentTypeName);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    public static ItemStack createEditorItem(Material material, String displayName, String... lore) {
        ItemStack item = ItemHelper.createItemWithLore(material, displayName, lore);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.getPersistentDataContainer().set(editorItemKey, PersistentDataType.BYTE, (byte) 1);
            item.setItemMeta(meta);
        }
        return item;
    }

    public static ItemStack createCopySlotItem(int slot, Material material, String displayName, String... lore) {
        ItemStack item = createItemWithLore(material, displayName, lore);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.getPersistentDataContainer().set(copySlotKey, PersistentDataType.INTEGER, slot);
            item.setItemMeta(meta);
        }
        return item;
    }
    public static boolean isCopySlotItem(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return false;
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return false;
        return meta.getPersistentDataContainer().has(copySlotKey, PersistentDataType.INTEGER);
    }
    public static Integer getCopySlotFromItem(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return null;
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return null;
        return meta.getPersistentDataContainer().get(copySlotKey, PersistentDataType.INTEGER);
    }

    public static ItemStack createNameTagItem(String displayName) {
        ItemStack item = createItemWithLore(Material.NAME_TAG, displayName);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.getPersistentDataContainer().set(nameTagKey, PersistentDataType.BYTE, (byte) 1);
            item.setItemMeta(meta);
        }
        return item;
    }
    public static boolean isNameTagItem(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return false;
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return false;
        return meta.getPersistentDataContainer().has(nameTagKey, PersistentDataType.BYTE);
    }
}
