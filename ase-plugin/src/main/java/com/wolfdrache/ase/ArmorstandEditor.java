package com.wolfdrache.ase;

import com.wolfdrache.ase.commands.AseEditorItemCommand;
import com.wolfdrache.ase.commands.AseNameTag;
import com.wolfdrache.ase.listener.AseListener;
import com.wolfdrache.ase.manager.AseManager;
import com.wolfdrache.ase.ui.AseGui;
import com.wolfdrache.ase.ui.EquipmentGui;
import com.wolfdrache.aseAPI.ArmorstandEditorService;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class ArmorstandEditor extends JavaPlugin {
    private ArmorstandEditorService armorstandEditorService;

    private AseListener aseListener;
    private AseManager aseManager;
    private AseGui aseGui;
    private EquipmentGui equipmentGui;

    @Override
    public void onEnable() {
        equipmentGui = new EquipmentGui();
        aseManager = new AseManager(equipmentGui);
        aseGui = new AseGui(aseManager);
        aseListener = new AseListener(aseManager, aseGui);

        getCommand("aseItem").setExecutor(new AseEditorItemCommand());
        getCommand("aseNameTag").setExecutor(new AseNameTag());
        getServer().getPluginManager().registerEvents(aseListener, this);
        getServer().getPluginManager().registerEvents(aseGui, this);
        getServer().getPluginManager().registerEvents(equipmentGui, this);

        armorstandEditorService = new ArmorstandEditorServiceImpl();
        Bukkit.getServicesManager().register(ArmorstandEditorService.class, armorstandEditorService, this, org.bukkit.plugin.ServicePriority.Normal);
        
        getLogger().info("ArmorstandEditor has been enabled!");
    }

    @Override 
    public void onDisable() {
        Bukkit.getServicesManager().unregister(ArmorstandEditorService.class, armorstandEditorService);

        getLogger().info("ArmorstandEditor has been disabled!");
    }
}