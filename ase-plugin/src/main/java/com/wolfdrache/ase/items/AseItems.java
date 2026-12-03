package com.wolfdrache.ase.items;

import com.wolfdrache.ase.helper.ItemHelper;
import com.wolfdrache.ase.models.PlayerData;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class AseItems {
    public static ItemStack editorItem() {
        return ItemHelper.createEditorItem(Material.TOTEM_OF_UNDYING, "§6Armorstand Editor", "§7Klicke um den Armorstand Editor zu öffnen");
    }

    public static final ItemStack xAxisItem = ItemHelper.createAxisItem(PlayerData.Axis.X, Material.RED_WOOL, "§2§nX-Achse", "§7Rotiert die Körperteile um die X-Achse");
    public static final ItemStack yAxisItem = ItemHelper.createAxisItem(PlayerData.Axis.Y, Material.GREEN_WOOL, "§2§nY-Achse", "§7Rotiert die Körperteile um die Y-Achse");
    public static final ItemStack zAxisItem = ItemHelper.createAxisItem(PlayerData.Axis.Z, Material.BLUE_WOOL, "§2§nZ-Achse", "§7Rotiert die Körperteile um die Z-Achse");

    public static final ItemStack headPoseItem = ItemHelper.createEditTypeItem(PlayerData.AseEditType.HEAD, Material.LEATHER_HELMET, "§2§nKopf Pose", "§7Bearbeitet die Pose des Kopfes");
    public static final ItemStack bodyPoseItem = ItemHelper.createEditTypeItem(PlayerData.AseEditType.BODY, Material.LEATHER_CHESTPLATE, "§2§nKörper Pose", "§7Bearbeitet die Pose des Körpers");
    public static final ItemStack rightArmPoseItem = ItemHelper.createEditTypeItem(PlayerData.AseEditType.RIGHT_ARM, Material.STICK, "§2§nRechter Arm Pose", "§7Bearbeitet die Pose des rechten Arms");
    public static final ItemStack leftArmPoseItem = ItemHelper.createEditTypeItem(PlayerData.AseEditType.LEFT_ARM, Material.STICK, "§2§nLinker Arm Pose", "§7Bearbeitet die Pose des linken Arms");
    public static final ItemStack rightLegPoseItem = ItemHelper.createEditTypeItem(PlayerData.AseEditType.RIGHT_LEG, Material.LEATHER_LEGGINGS, "§2§nRechter Bein Pose", "§7Bearbeitet die Pose des rechten Beins");
    public static final ItemStack leftLegPoseItem = ItemHelper.createEditTypeItem(PlayerData.AseEditType.LEFT_LEG, Material.LEATHER_LEGGINGS, "§2§nLinker Bein Pose", "§7Bearbeitet die Pose des linken Beins");

    public static final ItemStack resetPoseItem = ItemHelper.createEditTypeItem(PlayerData.AseEditType.RESET, Material.ARMOR_STAND, "§c§nPose zurücksetzen", "§7Setzt alle Posen des Armor Stands zurück");

    public static final ItemStack placementItem = ItemHelper.createEditTypeItem(PlayerData.AseEditType.PLACEMENT, Material.MINECART, "§2§nPositionieren", "§7Bewegt den gesamten Armorstand");
    public static final ItemStack rotationItem = ItemHelper.createEditTypeItem(PlayerData.AseEditType.ROTATION, Material.COMPASS, "§2§nRotation", "§7Rotiert den gesamten Armorstand");
    public static final ItemStack equipmentItem = ItemHelper.createEditTypeItem(PlayerData.AseEditType.EQUIPMENT, Material.CHEST, "§2§nAusrüstung", "§7Bearbeitet die Ausrüstung des Armor Stands");

    public static final ItemStack showArmsItem = ItemHelper.createEditTypeItem(PlayerData.AseEditType.SHOW_ARMS, Material.STICK, "§2§nArme anzeigen", "§7Zeigt die Arme des Armor Stands an");
    public static final ItemStack showBasePlateItem = ItemHelper.createEditTypeItem(PlayerData.AseEditType.BASEPLATE, Material.SMOOTH_STONE_SLAB, "§2§nBodenplatte anzeigen", "§7Zeigt die Bodenplatte des Armor Stands an");
    public static final ItemStack visibilityItem = ItemHelper.createEditTypeItem(PlayerData.AseEditType.INVISIBLE, Material.POTION, "§2§nSichtbarkeit", "§7Macht den Armor Stand sichtbar oder unsichtbar");
    public static final ItemStack gravityItem = ItemHelper.createEditTypeItem(PlayerData.AseEditType.GRAVITY, Material.GRAVEL, "§2§nSchwerkraft", "§7Aktiviert oder deaktiviert die Schwerkraft des Armor Stands");
    public static final ItemStack sizeItem = ItemHelper.createEditTypeItem(PlayerData.AseEditType.SIZE, Material.PUFFERFISH, "§2§nGröße", "§7Macht den Armor Stand groß oder klein");

    public static final ItemStack copyItem = ItemHelper.createEditTypeItem(PlayerData.AseEditType.COPY, Material.WRITABLE_BOOK, "§2§nKopieren", "§7Kopiert den Armorstand");
    public static final ItemStack pasteItem = ItemHelper.createEditTypeItem(PlayerData.AseEditType.PASTE, Material.WRITTEN_BOOK, "§2§nEinfügen", "§7Fügt den kopierten Armorstand ein");

    public static final ItemStack coarseAdjustmentItem = ItemHelper.createAdjustmentTypeItem(PlayerData.AdjustmentType.COARSE, Material.COARSE_DIRT, "§2§nGrobe Anpassung", "§7Bewegt den Armorstand in großen Schritten");
    public static final ItemStack fineAdjustmentItem = ItemHelper.createAdjustmentTypeItem(PlayerData.AdjustmentType.FINE, Material.SAND, "§2§nFeine Anpassung", "§7Bewegt den Armorstand in kleinen Schritten");

    public static final ItemStack copySlot1Item = ItemHelper.createCopySlotItem(1, Material.PAPER, "§2§nKopier Slot 1", "§7Speichert die Pose des Armor Stands in Slot 1");
    public static final ItemStack copySlot2Item = ItemHelper.createCopySlotItem(2, Material.PAPER, "§2§nKopier Slot 2", "§7Speichert die Pose des Armor Stands in Slot 2");
    public static final ItemStack copySlot3Item = ItemHelper.createCopySlotItem(3, Material.PAPER, "§2§nKopier Slot 3", "§7Speichert die Pose des Armor Stands in Slot 3");
    public static final ItemStack copySlot4Item = ItemHelper.createCopySlotItem(4, Material.PAPER, "§2§nKopier Slot 4", "§7Speichert die Pose des Armor Stands in Slot 4");
    // fine: xyz = 1/32   yaw = 3   rotation = 3
    // coarse: xyz = 1    yaw = 30  rotation = 30
}
