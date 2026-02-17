package com.inventorysaver;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class InventorySaverPlugin extends JavaPlugin {
    
    private File inventoriesFolder;
    private Map<UUID, Map<String, ItemStack[]>> playerInventories = new HashMap<>();
    
    @Override
    public void onEnable() {
        inventoriesFolder = new File(getDataFolder(), "inventories");
        if (!inventoriesFolder.exists()) {
            inventoriesFolder.mkdirs();
        }
        
        loadAllInventories();
        getLogger().info("InventorySaver has been enabled!");
    }
    
    @Override
    public void onDisable() {
        saveAllInventories();
        getLogger().info("InventorySaver has been disabled!");
    }
    
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cThis command can only be used by players!");
            return true;
        }
        
        Player player = (Player) sender;
        
        if (command.getName().equalsIgnoreCase("invsave")) {
            if (args.length == 0) {
                player.sendMessage("§cUsage: /invsave <name>");
                return true;
            }
            
            String invName = args[0];
            saveInventory(player, invName);
            player.sendMessage("§aInventory saved as: §e" + invName);
            return true;
        }
        
        if (command.getName().equalsIgnoreCase("invload")) {
            if (args.length == 0) {
                player.sendMessage("§cUsage: /invload <name>");
                return true;
            }
            
            String invName = args[0];
            if (loadInventory(player, invName)) {
                player.sendMessage("§aInventory §e" + invName + "§a loaded!");
            } else {
                player.sendMessage("§cInventory §e" + invName + "§c not found!");
            }
            return true;
        }
        
        if (command.getName().equalsIgnoreCase("invlist")) {
            Map<String, ItemStack[]> invs = playerInventories.get(player.getUniqueId());
            if (invs == null || invs.isEmpty()) {
                player.sendMessage("§eYou have no saved inventories.");
                return true;
            }
            
            player.sendMessage("§a§l=== Your Saved Inventories ===");
            for (String name : invs.keySet()) {
                player.sendMessage("§e- " + name);
            }
            return true;
        }
        
        if (command.getName().equalsIgnoreCase("invdelete")) {
            if (args.length == 0) {
                player.sendMessage("§cUsage: /invdelete <name>");
                return true;
            }
            
            String invName = args[0];
            if (deleteInventory(player, invName)) {
                player.sendMessage("§aInventory §e" + invName + "§a deleted!");
            } else {
                player.sendMessage("§cInventory §e" + invName + "§c not found!");
            }
            return true;
        }
        
        return false;
    }
    
    private void saveInventory(Player player, String name) {
        UUID uuid = player.getUniqueId();
        
        // Get or create the player's inventory map
        Map<String, ItemStack[]> invs = playerInventories.computeIfAbsent(uuid, k -> new HashMap<>());
        
        // Save a copy of the current inventory
        ItemStack[] contents = player.getInventory().getContents();
        ItemStack[] copy = new ItemStack[contents.length];
        for (int i = 0; i < contents.length; i++) {
            if (contents[i] != null) {
                copy[i] = contents[i].clone();
            }
        }
        
        invs.put(name, copy);
        savePlayerInventories(uuid);
    }
    
    private boolean loadInventory(Player player, String name) {
        UUID uuid = player.getUniqueId();
        Map<String, ItemStack[]> invs = playerInventories.get(uuid);
        
        if (invs == null || !invs.containsKey(name)) {
            return false;
        }
        
        ItemStack[] saved = invs.get(name);
        ItemStack[] copy = new ItemStack[saved.length];
        for (int i = 0; i < saved.length; i++) {
            if (saved[i] != null) {
                copy[i] = saved[i].clone();
            }
        }
        
        player.getInventory().setContents(copy);
        return true;
    }
    
    private boolean deleteInventory(Player player, String name) {
        UUID uuid = player.getUniqueId();
        Map<String, ItemStack[]> invs = playerInventories.get(uuid);
        
        if (invs == null || !invs.containsKey(name)) {
            return false;
        }
        
        invs.remove(name);
        savePlayerInventories(uuid);
        return true;
    }
    
    private void savePlayerInventories(UUID uuid) {
        File playerFile = new File(inventoriesFolder, uuid.toString() + ".yml");
        FileConfiguration config = new YamlConfiguration();
        
        Map<String, ItemStack[]> invs = playerInventories.get(uuid);
        if (invs != null) {
            for (Map.Entry<String, ItemStack[]> entry : invs.entrySet()) {
                config.set(entry.getKey(), entry.getValue());
            }
        }
        
        try {
            config.save(playerFile);
        } catch (IOException e) {
            getLogger().severe("Could not save inventories for " + uuid + ": " + e.getMessage());
        }
    }
    
    private void loadAllInventories() {
        File[] files = inventoriesFolder.listFiles((dir, name) -> name.endsWith(".yml"));
        if (files == null) return;
        
        for (File file : files) {
            String uuidString = file.getName().replace(".yml", "");
            try {
                UUID uuid = UUID.fromString(uuidString);
                loadPlayerInventories(uuid);
            } catch (IllegalArgumentException e) {
                getLogger().warning("Invalid UUID file: " + file.getName());
            }
        }
    }
    
    private void loadPlayerInventories(UUID uuid) {
        File playerFile = new File(inventoriesFolder, uuid.toString() + ".yml");
        if (!playerFile.exists()) return;
        
        FileConfiguration config = YamlConfiguration.loadConfiguration(playerFile);
        Map<String, ItemStack[]> invs = new HashMap<>();
        
        for (String key : config.getKeys(false)) {
            Object obj = config.get(key);
            if (obj instanceof ItemStack[]) {
                invs.put(key, (ItemStack[]) obj);
            } else if (config.isList(key)) {
                invs.put(key, config.getList(key).toArray(new ItemStack[0]));
            }
        }
        
        if (!invs.isEmpty()) {
            playerInventories.put(uuid, invs);
        }
    }
    
    private void saveAllInventories() {
        for (UUID uuid : playerInventories.keySet()) {
            savePlayerInventories(uuid);
        }
    }
}
