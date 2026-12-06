package com.enderdevelopment.plugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;

import java.util.List;

public final class GiftCommand implements CommandExecutor {

    private final Main plugin;

    public GiftCommand(Main plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Only players can receive gifts.").color(NamedTextColor.RED));
            return true;
        }
        if (!player.hasPermission("cozyfun.gift")) {
            player.sendMessage(Component.text("You don't have permission to use this.").color(NamedTextColor.RED));
            return true;
        }

        ItemStack lantern = new ItemStack(Material.LANTERN, 4);
        ItemStack oakStairs = new ItemStack(Material.OAK_STAIRS, 16);
        ItemStack carpet = new ItemStack(Material.RED_CARPET, 8);
        ItemStack cookie = new ItemStack(Material.COOKIE, 8);

        Enchantment efficiency = Registry.ENCHANTMENT.get(NamespacedKey.minecraft("efficiency"));
        if (efficiency != null) {
            ItemStack shovel = new ItemStack(Material.IRON_SHOVEL);
            ItemMeta shovelMeta = shovel.getItemMeta();
            if (shovelMeta != null) {
                shovelMeta.addEnchant(efficiency, 2, true);
                shovelMeta.displayName(Component.text("Cozy Builder's Shovel")
                        .color(NamedTextColor.GOLD)
                        .decorate(TextDecoration.ITALIC));
                shovelMeta.lore(List.of(
                        Component.text("A warm gift for a hardworking builder.").color(NamedTextColor.YELLOW)));
                shovel.setItemMeta(shovelMeta);
            }
            player.getInventory().addItem(shovel);
        }

        player.getInventory().addItem(lantern, oakStairs, carpet, cookie);
        player.sendMessage(Component.text("A cozy builder's gift appears in your inventory!")
                .color(NamedTextColor.GOLD));
        return true;
    }
}
