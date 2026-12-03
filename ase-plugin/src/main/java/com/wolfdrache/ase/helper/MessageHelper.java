package com.wolfdrache.ase.helper;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.entity.Player;

public class MessageHelper {

    public static Component createComponent(String text) {
        return LegacyComponentSerializer.legacySection()
                .deserialize(text)
                .decoration(TextDecoration.ITALIC, false);
    }

    public static void sendActionBar(Player player, String text) {
        player.sendActionBar(createComponent(text));
    }
}
