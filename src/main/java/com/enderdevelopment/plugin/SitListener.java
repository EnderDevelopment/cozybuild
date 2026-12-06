package com.enderdevelopment.plugin;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.data.Bisected;
import org.bukkit.block.data.type.Stairs;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.block.Action;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.util.Vector;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

public final class SitListener implements Listener {

    private final Main plugin;
    private final Map<UUID, ArmorStand> seats = new HashMap<>();

    public SitListener(Main plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        if (event.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        if (event.getHand() != EquipmentSlot.HAND) {
            return;
        }
        Player player = event.getPlayer();
        if (!player.hasPermission("cozyfun.sit")) {
            return;
        }
        if (player.isSneaking() || event.getItem() != null) {
            return;
        }
        if (event.getClickedBlock() == null
                || !(event.getClickedBlock().getBlockData() instanceof Stairs stairs)
                || stairs.getHalf() == Bisected.Half.TOP) {
            return;
        }

        event.setCancelled(true);
        Location seat = event.getClickedBlock().getLocation().add(0.5, 0.3, 0.5);
        seat.setDirection(stairs.getFacing().getDirection().multiply(-1));
        if (this.seats.containsKey(player.getUniqueId())) {
            return;
        }

        ArmorStand stand = player.getWorld().spawn(seat, ArmorStand.class, s -> {
            s.setInvisible(true);
            s.setMarker(true);
            s.setGravity(false);
            s.setPersistent(false);
            s.setCollidable(false);
        });
        stand.addPassenger(player);
        this.seats.put(player.getUniqueId(), stand);
        player.sendMessage(net.kyori.adventure.text.Component.text("Take a seat and relax.")
                .color(net.kyori.adventure.text.format.NamedTextColor.GOLD));
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        dismount(event.getPlayer());
    }

    public void clearAllSeats() {
        Iterator<Map.Entry<UUID, ArmorStand>> it = this.seats.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<UUID, ArmorStand> entry = it.next();
            ArmorStand stand = entry.getValue();
            if (stand != null && stand.isValid()) {
                stand.remove();
            }
            it.remove();
        }
    }

    private void dismount(Player player) {
        ArmorStand stand = this.seats.remove(player.getUniqueId());
        if (stand != null) {
            if (stand.isValid()) {
                stand.remove();
            }
            if (player.isValid()) {
                player.setVelocity(new Vector(0.0, 0.1, 0.0));
            }
        }
    }
}
