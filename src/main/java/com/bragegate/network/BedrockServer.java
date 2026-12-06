package com.bragegate.network;

import com.bragegate.config.ConfigManager;
import com.bragegate.utils.Logger;
import java.net.*;

public class BedrockServer {

    private final ConfigManager config;

    public BedrockServer(ConfigManager config) {
        this.config = config;
    }

    public void start() {
        Thread thread = new Thread(() -> {
            try (DatagramSocket socket = new DatagramSocket(
                    new InetSocketAddress(
                        config.bedrockAddress(),
                        config.bedrockPort()))) {

                Logger.info("Escuchando UDP Bedrock en " +
                    config.bedrockAddress() + ":" + config.bedrockPort());

                byte[] buffer = new byte[2048];

                while (!Thread.currentThread().isInterrupted()) {
                    DatagramPacket packet =
                        new DatagramPacket(buffer, buffer.length);

                    socket.receive(packet);

                    Logger.info("Datagrama UDP recibido de " +
                        packet.getAddress() + ":" + packet.getPort());

                    // Prototipo: todavía no implementa RakNet.
                }

            } catch (Exception e) {
                Logger.error("Error del servidor Bedrock: " + e.getMessage());
            }
        }, "BrageGate-Bedrock");

        thread.setDaemon(false);
        thread.start();
    }
}
