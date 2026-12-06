
package com.bragegate;

import com.bragegate.config.ConfigManager;
import com.bragegate.network.JavaServer;
import com.bragegate.network.BedrockServer;
import com.bragegate.utils.Logger;

public class Main {

    public static void main(String[] args) {
        Logger.info("Iniciando BrageGate...");

        ConfigManager config = new ConfigManager();
        config.load();

        if (config.javaEnabled()) {
            new JavaServer(config).start();
        }

        if (config.bedrockEnabled()) {
            new BedrockServer(config).start();
        }

        Logger.info("BrageGate iniciado.");
    }
}
