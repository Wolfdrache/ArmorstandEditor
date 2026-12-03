package com.wolfdrache.ase.commands;

import com.wolfdrache.ase.helper.ItemHelper;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.List;

public class AseNameTag implements TabExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Only players can use this command.");
            return true;
        }
        if (!player.hasPermission("ase.use")) {
            player.sendMessage("You don't have permission to use this command.");
            return true;
        }
        if (args.length == 0) {
            player.sendMessage("Usage: /asetag <displayName>");
            return true;
        }
        String displayName = String.join(" ", args);
        displayName = displayName.replace("&", "§");
        ItemStack nameTag = ItemHelper.createNameTagItem(displayName);
        player.getInventory().addItem(nameTag);
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String label, String[] args) {
        return List.of();
    }
}
