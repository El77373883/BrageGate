
package com.bragegate.network;

import org.bukkit.plugin.java.JavaPlugin;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.net.SocketException;
import java.util.Arrays;

public final class BedrockServer {

    private final JavaPlugin plugin;

    private DatagramSocket socket;
    private Thread worker;
    private volatile boolean running;

    public BedrockServer(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public synchronized void start() throws IOException {
        if (running) {
            return;
        }

        String address = plugin.getConfig().getString(
            "server.bedrock.address",
            "0.0.0.0"
        );

        int port = plugin.getConfig().getInt(
            "server.bedrock.port",
            25566
        );

        if (port < 1 || port > 65535) {
            throw new IOException("Puerto UDP inválido: " + port);
        }

        socket = new DatagramSocket(null);
        socket.setReuseAddress(false);
        socket.bind(new InetSocketAddress(address, port));

        running = true;

        worker = new Thread(
            this::receivePackets,
            "BrageGate-Bedrock"
        );

        worker.setDaemon(true);
        worker.start();

        plugin.getLogger().info(
            "Receptor UDP iniciado en " + address + ":" + port
        );
    }

    private void receivePackets() {
        byte[] buffer = new byte[65507];

        while (running) {
            DatagramPacket packet = new DatagramPacket(
                buffer,
                buffer.length
            );

            try {
                socket.receive(packet);

                byte[] data = Arrays.copyOfRange(
                    packet.getData(),
                    packet.getOffset(),
                    packet.getOffset() + packet.getLength()
                );

                String sender = packet.getAddress().getHostAddress()
                    + ":" + packet.getPort();

                if (plugin.getConfig().getBoolean("settings.debug", false)) {
                    plugin.getLogger().info(
                        "UDP recibido de " + sender
                        + " | Bytes: " + data.length
                    );
                }

            } catch (SocketException e) {
                if (running) {
                    plugin.getLogger().severe(
                        "Error en el socket UDP: " + e.getMessage()
                    );
                }
                break;

            } catch (IOException e) {
                if (running) {
                    plugin.getLogger().warning(
                        "Error recibiendo UDP: " + e.getMessage()
                    );
                }
            }
        }
    }

    public synchronized void stop() {
        running = false;

        if (socket != null && !socket.isClosed()) {
            socket.close();
        }

        if (worker != null) {
            worker.interrupt();
        }

        plugin.getLogger().info(
            "Receptor UDP detenido."
        );
    }

    public boolean isRunning() {
        return running;
    }
}
