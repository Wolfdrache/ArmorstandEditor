package com.wolfdrache.ase.models;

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
    public ArmorstandData copiedArmorstandData;

    public PlayerData() {
        this.editType = AseEditType.None;
        this.axis = Axis.X;
        this.adjustmentType = AdjustmentType.COARSE;
    }
}
