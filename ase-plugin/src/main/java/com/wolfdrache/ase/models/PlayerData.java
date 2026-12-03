package com.wolfdrache.ase.models;

import org.bukkit.entity.ArmorStand;

public class PlayerData {
    public static enum AseEditType {
        None, HEAD, BODY, RIGHT_ARM, LEFT_ARM, RIGHT_LEG, LEFT_LEG, RESET, EQUIPMENT, ROTATION, SHOW_ARMS,
        BASEPLATE, INVISIBLE, SIZE, GRAVITY, COPY, PASTE, MARKER, PLACEMENT
    }
    public static enum Axis {
        X, Y, Z
    }
    public static enum AdjustmentType {
        FINE, COARSE
    }

    public AseEditType editType;
    public Axis axis;
    public AdjustmentType adjustmentType;
    public int copySlot = 1;
    private final ArmorstandData copiedArmorstandData1 = new ArmorstandData();
    private final ArmorstandData copiedArmorstandData2 = new ArmorstandData();
    private final ArmorstandData copiedArmorstandData3 = new ArmorstandData();
    private final ArmorstandData copiedArmorstandData4 = new ArmorstandData();

    public PlayerData() {
        this.editType = AseEditType.None;
        this.axis = Axis.X;
        this.adjustmentType = AdjustmentType.COARSE;
    }

    public void setActiveCopyData(ArmorStand armorStand) {
        ArmorstandData activeArmorstandData = getActiveCopyData();
        activeArmorstandData.setArmorstandData(armorStand);
    }

    public ArmorstandData getActiveCopyData() {
        return switch (copySlot) {
            case 1 -> copiedArmorstandData1;
            case 2 -> copiedArmorstandData2;
            case 3 -> copiedArmorstandData3;
            case 4 -> copiedArmorstandData4;
            default -> copiedArmorstandData1;
        };
    }
}
