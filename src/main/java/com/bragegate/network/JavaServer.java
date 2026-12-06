package com.bragegate.network;

import com.bragegate.config.ConfigManager;
import com.bragegate.utils.Logger;
import java.net.ServerSocket;
import java.net.Socket;

public class JavaServer {

    private final ConfigManager config;

    public JavaServer(ConfigManager config) {
        this.config = config;
    }

    public void start() {
        Thread thread = new Thread(() -> {
            try (ServerSocket server = new ServerSocket(
                    config.javaPort(), 50,
                    java.net.InetAddress.getByName(config.javaAddress()))) {

                Logger.info("Escuchando TCP Java en " +
                    config.javaAddress() + ":" + config.javaPort());

                while (!Thread.currentThread().isInterrupted()) {
                    Socket client = server.accept();
                    Logger.info("Conexión TCP recibida: " +
                        client.getRemoteSocketAddress());

                    // Prototipo: aún no realiza el protocolo ni reenvía al backend.
                    client.close();
                }

            } catch (Exception e) {
                Logger.error("Error del servidor Java: " + e.getMessage());
            }
        }, "BrageGate-Java");

        thread.setDaemon(false);
        thread.start();
    }
}
