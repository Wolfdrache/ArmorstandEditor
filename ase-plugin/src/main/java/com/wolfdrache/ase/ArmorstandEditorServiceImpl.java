package com.wolfdrache.ase;

import com.wolfdrache.ase.items.AseItems;
import com.wolfdrache.aseAPI.ArmorstandEditorService;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class ArmorstandEditorServiceImpl implements ArmorstandEditorService {
    @Override
    public ItemStack getArmorstandEditorItem() {
        return AseItems.editorItem();
    }

    @Override
    public void givePlayerArmorstandEditorItem(Player player) {
        player.getInventory().addItem(AseItems.editorItem());
    }
}
