package com.wolfdrache.ase.manager;

import com.wolfdrache.ase.helper.MessageHelper;
import com.wolfdrache.ase.models.ArmorstandData;
import com.wolfdrache.ase.models.PlayerData;
import com.wolfdrache.ase.ui.EquipmentGui;
import org.bukkit.Location;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Player;
import org.bukkit.util.EulerAngle;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;

public class AseManager {
    private final EquipmentGui equipmentGui;
    private final Map<Player, PlayerData> playerDataMap = new HashMap<>();

    public AseManager(EquipmentGui equipmentGui) {
        this.equipmentGui = equipmentGui;
    }

    public PlayerData getPlayerData(Player player) {
        return playerDataMap.computeIfAbsent(player, p -> new PlayerData());
    }

    public void setPlayerEditType(Player player, PlayerData.AseEditType editType) {
        if (editType == null) editType = PlayerData.AseEditType.None;
        getPlayerData(player).editType = editType;
    }

    public void setPlayerAdjustmentType(Player player, PlayerData.AdjustmentType adjustmentType) {
        if (adjustmentType == null) adjustmentType = PlayerData.AdjustmentType.COARSE;
        getPlayerData(player).adjustmentType = adjustmentType;
    }

    public void setPlayerAxis(Player player, PlayerData.Axis axis) {
        if (axis == null) axis = PlayerData.Axis.X;
        getPlayerData(player).axis = axis;
    }

    public void removePlayerData(@NotNull Player player) {
        playerDataMap.remove(player);
    }

    public void playerEditsArmorstand(Player player, ArmorStand armorStand, boolean leftClick) {
        PlayerData playerData = getPlayerData(player);
        switch (playerData.editType) {
            case None -> MessageHelper.sendActionBar(player, "§eWähle zuerst eine Option aus");
            case PLACEMENT -> {
                double moveAmount = playerData.adjustmentType == PlayerData.AdjustmentType.COARSE ? 1.0 : 0.03125;
                if(!leftClick) moveAmount = -moveAmount;
                switch (playerData.axis) {
                    case X -> armorStand.teleport(armorStand.getLocation().add(moveAmount, 0, 0));
                    case Y -> armorStand.teleport(armorStand.getLocation().add(0, moveAmount, 0));
                    case Z -> armorStand.teleport(armorStand.getLocation().add(0, 0, moveAmount));
                }
            }
            case ROTATION -> {
                double rotationAmount = playerData.adjustmentType == PlayerData.AdjustmentType.COARSE ? 30.0 : 3.0;
                if(!leftClick) rotationAmount = -rotationAmount;
                armorStand.teleport(new Location(armorStand.getWorld(), armorStand.getLocation().getX(), armorStand.getLocation().getY(), armorStand.getLocation().getZ(), (float) (armorStand.getLocation().getYaw() + rotationAmount), armorStand.getLocation().getPitch()));
            }
            case HEAD -> {
                EulerAngle currentHeadPose = armorStand.getHeadPose();
                double adjustmentAmount = playerData.adjustmentType == PlayerData.AdjustmentType.COARSE ? Math.toRadians(30.0) : Math.toRadians(3.0);
                if(!leftClick) adjustmentAmount = -adjustmentAmount;
                switch (playerData.axis) {
                    case X -> armorStand.setHeadPose(new EulerAngle(currentHeadPose.getX() + adjustmentAmount, currentHeadPose.getY(), currentHeadPose.getZ()));
                    case Y -> armorStand.setHeadPose(new EulerAngle(currentHeadPose.getX(), currentHeadPose.getY() + adjustmentAmount, currentHeadPose.getZ()));
                    case Z -> armorStand.setHeadPose(new EulerAngle(currentHeadPose.getX(), currentHeadPose.getY(), currentHeadPose.getZ() + adjustmentAmount));
                }
            }
            case BODY -> {
                EulerAngle currentBodyPose = armorStand.getBodyPose();
                double adjustmentAmount = playerData.adjustmentType == PlayerData.AdjustmentType.COARSE ? Math.toRadians(30.0) : Math.toRadians(3.0);
                if(!leftClick) adjustmentAmount = -adjustmentAmount;
                switch (playerData.axis) {
                    case X -> armorStand.setBodyPose(new EulerAngle(currentBodyPose.getX() + adjustmentAmount, currentBodyPose.getY(), currentBodyPose.getZ()));
                    case Y -> armorStand.setBodyPose(new EulerAngle(currentBodyPose.getX(), currentBodyPose.getY() + adjustmentAmount, currentBodyPose.getZ()));
                    case Z -> armorStand.setBodyPose(new EulerAngle(currentBodyPose.getX(), currentBodyPose.getY(), currentBodyPose.getZ() + adjustmentAmount));
                }
            }
            case RIGHT_ARM -> {
                EulerAngle currentRightArmPose = armorStand.getRightArmPose();
                double adjustmentAmount = playerData.adjustmentType == PlayerData.AdjustmentType.COARSE ? Math.toRadians(30.0) : Math.toRadians(3.0);
                if(!leftClick) adjustmentAmount = -adjustmentAmount;
                switch (playerData.axis) {
                    case X -> armorStand.setRightArmPose(new EulerAngle(currentRightArmPose.getX() + adjustmentAmount, currentRightArmPose.getY(), currentRightArmPose.getZ()));
                    case Y -> armorStand.setRightArmPose(new EulerAngle(currentRightArmPose.getX(), currentRightArmPose.getY() + adjustmentAmount, currentRightArmPose.getZ()));
                    case Z -> armorStand.setRightArmPose(new EulerAngle(currentRightArmPose.getX(), currentRightArmPose.getY(), currentRightArmPose.getZ() + adjustmentAmount));
                }
            }
            case LEFT_ARM -> {
                EulerAngle currentLeftArmPose = armorStand.getLeftArmPose();
                double adjustmentAmount = playerData.adjustmentType == PlayerData.AdjustmentType.COARSE ? Math.toRadians(30.0) : Math.toRadians(3.0);
                if(!leftClick) adjustmentAmount = -adjustmentAmount;
                switch (playerData.axis) {
                    case X -> armorStand.setLeftArmPose(new EulerAngle(currentLeftArmPose.getX() + adjustmentAmount, currentLeftArmPose.getY(), currentLeftArmPose.getZ()));
                    case Y -> armorStand.setLeftArmPose(new EulerAngle(currentLeftArmPose.getX(), currentLeftArmPose.getY() + adjustmentAmount, currentLeftArmPose.getZ()));
                    case Z -> armorStand.setLeftArmPose(new EulerAngle(currentLeftArmPose.getX(), currentLeftArmPose.getY(), currentLeftArmPose.getZ() + adjustmentAmount));
                }
            }
            case RIGHT_LEG -> {
                EulerAngle currentRightLegPose = armorStand.getRightLegPose();
                double adjustmentAmount = playerData.adjustmentType == PlayerData.AdjustmentType.COARSE ? Math.toRadians(30.0) : Math.toRadians(3.0);
                if(!leftClick) adjustmentAmount = -adjustmentAmount;
                switch (playerData.axis) {
                    case X -> armorStand.setRightLegPose(new EulerAngle(currentRightLegPose.getX() + adjustmentAmount, currentRightLegPose.getY(), currentRightLegPose.getZ()));
                    case Y -> armorStand.setRightLegPose(new EulerAngle(currentRightLegPose.getX(), currentRightLegPose.getY() + adjustmentAmount, currentRightLegPose.getZ()));
                    case Z -> armorStand.setRightLegPose(new EulerAngle(currentRightLegPose.getX(), currentRightLegPose.getY(), currentRightLegPose.getZ() + adjustmentAmount));
                }
            }
            case LEFT_LEG -> {
                EulerAngle currentLeftLegPose = armorStand.getLeftLegPose();
                double adjustmentAmount = playerData.adjustmentType == PlayerData.AdjustmentType.COARSE ? Math.toRadians(30.0) : Math.toRadians(3.0);
                if(!leftClick) adjustmentAmount = -adjustmentAmount;
                switch (playerData.axis) {
                    case X -> armorStand.setLeftLegPose(new EulerAngle(currentLeftLegPose.getX() + adjustmentAmount, currentLeftLegPose.getY(), currentLeftLegPose.getZ()));
                    case Y -> armorStand.setLeftLegPose(new EulerAngle(currentLeftLegPose.getX(), currentLeftLegPose.getY() + adjustmentAmount, currentLeftLegPose.getZ()));
                    case Z -> armorStand.setLeftLegPose(new EulerAngle(currentLeftLegPose.getX(), currentLeftLegPose.getY(), currentLeftLegPose.getZ() + adjustmentAmount));
                }
            }
            case RESET -> {
                armorStand.setHeadPose(new EulerAngle(0, 0, 0));
                armorStand.setBodyPose(new EulerAngle(0, 0, 0));
                armorStand.setRightArmPose(new EulerAngle(0, 0, 0));
                armorStand.setLeftArmPose(new EulerAngle(0, 0, 0));
                armorStand.setRightLegPose(new EulerAngle(0, 0, 0));
                armorStand.setLeftLegPose(new EulerAngle(0, 0, 0));
            }
            case SHOW_ARMS -> {
                boolean newArmsState = !armorStand.hasArms();
                armorStand.setArms(newArmsState);
                MessageHelper.sendActionBar(player, newArmsState? "§eArme eingeschaltet" : "§eArme ausgeschaltet");
            }
            case BASEPLATE -> {
                boolean newBasePlateState = !armorStand.hasBasePlate();
                armorStand.setBasePlate(newBasePlateState);
                MessageHelper.sendActionBar(player, newBasePlateState? "§eBodenplatte eingeschaltet" : "§eBodenplatte ausgeschaltet");
            }
            case INVISIBLE -> {
                boolean newInvisibilityState = !armorStand.isInvisible();
                armorStand.setInvisible(newInvisibilityState);
                MessageHelper.sendActionBar(player, newInvisibilityState? "§eUnsichtbarkeit eingeschaltet" : "§eUnsichtbarkeit ausgeschaltet");
            }
            case GRAVITY -> {
                boolean newGravityState = !armorStand.hasGravity();
                armorStand.setGravity(newGravityState);
                MessageHelper.sendActionBar(player, newGravityState? "§eSchwerkraft eingeschaltet" : "§eSchwerkraft ausgeschaltet");
            }
            case SIZE -> {
                boolean newSizeState = !armorStand.isSmall();
                armorStand.setSmall(newSizeState);
                MessageHelper.sendActionBar(player, newSizeState? "§eKleine Größe eingeschaltet" : "§eGroße Größe eingeschaltet");
            }
            case COPY -> {
                playerData.setActiveCopyData(armorStand);
                player.sendActionBar(MessageHelper.createComponent("§aArmorstand kopiert in Slot §6" + playerData.copySlot));
                playerData.editType = PlayerData.AseEditType.PASTE;
            }
            case PASTE -> {
                playerData.getActiveCopyData().applyToArmorStand(armorStand);
            }
            case EQUIPMENT -> {
                equipmentGui.open(player, armorStand);
            }
        }
    }
}
