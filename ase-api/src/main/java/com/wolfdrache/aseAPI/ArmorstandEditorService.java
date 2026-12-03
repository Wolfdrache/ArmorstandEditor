package com.wolfdrache.aseAPI;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public interface ArmorstandEditorService {
    ItemStack getArmorstandEditorItem();
    void givePlayerArmorstandEditorItem(Player player);
}
