package com.enderdevelopment.plugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public final class CozyCommand implements CommandExecutor {

    private final Main plugin;

    public CozyCommand(Main plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Only players can get cozy.").color(NamedTextColor.RED));
            return true;
        }
        if (!player.hasPermission("cozyfun.cozy")) {
            player.sendMessage(Component.text("You don't have permission to use this.").color(NamedTextColor.RED));
            return true;
        }

        Location center = player.getLocation().add(0.0, 1.0, 0.0);
        World world = player.getWorld();
        world.spawnParticle(Particle.CAMPFIRE_COSY_SMOKE, center, 8, 0.3, 0.4, 0.3, 0.01);
        world.spawnParticle(Particle.DUST, center.clone().add(0.0, -0.3, 0.0),
                20, 0.6, 0.3, 0.6, new Particle.DustOptions(Color.fromRGB(255, 170, 90), 1.2f));
        world.spawnParticle(Particle.HEART, center.clone().add(0.4, 0.6, 0.2), 1);
        world.spawnParticle(Particle.HEART, center.clone().add(-0.4, 0.6, -0.2), 1);

        player.setFireTicks(0);
        player.sendMessage(Component.text("You feel warm and cozy inside.")
                .color(NamedTextColor.GOLD)
                .decorate(TextDecoration.ITALIC));
        plugin.getLogger().fine(player.getName() + " used /cozy at " + center);
        return true;
    }
}
