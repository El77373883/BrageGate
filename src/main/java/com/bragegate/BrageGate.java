
package com.bragegate;

import com.bragegate.network.BedrockServer;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.IOException;

public final class BrageGate extends JavaPlugin {

    private BedrockServer bedrockServer;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        reloadConfig();

        getLogger().info("Iniciando BrageGate...");

        if (getConfig().getBoolean("server.bedrock.enabled", true)) {
            bedrockServer = new BedrockServer(this);

            try {
                bedrockServer.start();
            } catch (IOException e) {
                getLogger().severe(
                    "No se pudo iniciar el servidor Bedrock: "
                    + e.getMessage()
                );

                getServer().getPluginManager().disablePlugin(this);
                return;
            }
        }

        getLogger().info("BrageGate se ha iniciado correctamente.");
    }

    @Override
    public void onDisable() {
        if (bedrockServer != null) {
            bedrockServer.stop();
        }

        getLogger().info("BrageGate se ha detenido.");
    }
}
