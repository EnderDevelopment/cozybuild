package com.enderdevelopment.plugin;

import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {

    private SitListener sitListener;

    @Override
    public void onEnable() {
        this.sitListener = new SitListener(this);
        getServer().getPluginManager().registerEvents(this.sitListener, this);

        CozyCommand cozy = new CozyCommand(this);
        GiftCommand gift = new GiftCommand(this);
        if (getCommand("cozy") != null) {
            getCommand("cozy").setExecutor(cozy);
        }
        if (getCommand("gift") != null) {
            getCommand("gift").setExecutor(gift);
        }

        getLogger().info("CozyFun enabled: /cozy, /gift and stair sitting are ready.");
    }

    @Override
    public void onDisable() {
        if (this.sitListener != null) {
            this.sitListener.clearAllSeats();
        }
        getLogger().info("CozyFun disabled. Stay cozy!");
    }
}
