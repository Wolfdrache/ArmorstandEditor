package com.wolfdrache.ase.models;

import org.bukkit.entity.ArmorStand;
import org.bukkit.inventory.EntityEquipment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.EulerAngle;

public class ArmorstandData {
    private ItemStack[] armorContent = new ItemStack[4];
    private ItemStack itemInMainHand = null;
    private ItemStack itemInOffHand = null;
    private EulerAngle headPose = new EulerAngle(0, 0, 0);
    private EulerAngle bodyPose = new EulerAngle(0, 0, 0);
    private EulerAngle leftArmPose = new EulerAngle(0, 0, 0);
    private EulerAngle rightArmPose = new EulerAngle(0, 0, 0);
    private EulerAngle leftLegPose = new EulerAngle(0, 0, 0);
    private EulerAngle rightLegPose = new EulerAngle(0, 0, 0);
    private boolean isSmall = false;
    private boolean hasArms = true;
    private boolean hasBasePlate = true;
    private boolean isVisible = true;
    private boolean hasGravity = false;

    public ArmorstandData() {}
    public void setArmorstandData(ArmorStand armorStand) {
        EntityEquipment equipment = armorStand.getEquipment();
        this.armorContent = equipment.getArmorContents().clone();
        this.itemInMainHand = equipment.getItemInMainHand().clone();
        this.itemInOffHand = equipment.getItemInOffHand().clone();
        this.headPose = armorStand.getHeadPose();
        this.bodyPose = armorStand.getBodyPose();
        this.leftArmPose = armorStand.getLeftArmPose();
        this.rightArmPose = armorStand.getRightArmPose();
        this.leftLegPose = armorStand.getLeftLegPose();
        this.rightLegPose = armorStand.getRightLegPose();
        this.isSmall = armorStand.isSmall();
        this.hasArms = armorStand.hasArms();
        this.hasBasePlate = armorStand.hasBasePlate();
        this.isVisible = armorStand.isVisible();
        this.hasGravity = armorStand.hasGravity();
    }

    public void applyToArmorStand(ArmorStand armorStand) {
        armorStand.getEquipment().setArmorContents(this.armorContent);
        armorStand.getEquipment().setItemInMainHand(this.itemInMainHand);
        armorStand.getEquipment().setItemInOffHand(this.itemInOffHand);
        armorStand.setHeadPose(this.headPose);
        armorStand.setBodyPose(this.bodyPose);
        armorStand.setLeftArmPose(this.leftArmPose);
        armorStand.setRightArmPose(this.rightArmPose);
        armorStand.setLeftLegPose(this.leftLegPose);
        armorStand.setRightLegPose(this.rightLegPose);
        armorStand.setSmall(this.isSmall);
        armorStand.setArms(this.hasArms);
        armorStand.setBasePlate(this.hasBasePlate);
        armorStand.setVisible(this.isVisible);
        armorStand.setGravity(this.hasGravity);
    }
}
