
package com.bragegate;

import org.bukkit.plugin.java.JavaPlugin;

public final class BrageGate extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getLogger().info("BrageGate se ha iniciado correctamente.");
    }

    @Override
    public void onDisable() {
        getLogger().info("BrageGate se ha detenido.");
    }
}
