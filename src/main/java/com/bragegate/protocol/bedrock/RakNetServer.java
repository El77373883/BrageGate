package com.bragegate.protocol.bedrock;

import com.bragegate.utils.Logger;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;

public class RakNetServer {

    private final String address;
    private final int port;

    public RakNetServer(String address, int port) {
        this.address = address;
        this.port = port;
    }

    public void start() {
        Thread thread = new Thread(() -> {
            try (DatagramSocket socket = new DatagramSocket(
                    new InetSocketAddress(address, port))) {

                Logger.info("RakNet experimental escuchando en " +
                    address + ":" + port);

                byte[] data = new byte[2048];

                while (!Thread.currentThread().isInterrupted()) {
                    DatagramPacket packet =
                        new DatagramPacket(data, data.length);

                    socket.receive(packet);

                    int packetId =
                        new BedrockProtocol().getPacketId(packet.getData());

                    Logger.info("Paquete UDP/RakNet recibido: 0x" +
                        Integer.toHexString(packetId));
                }

            } catch (Exception e) {
                Logger.error("RakNet: " + e.getMessage());
            }
        }, "BrageGate-RakNet");

        thread.start();
    }
}
