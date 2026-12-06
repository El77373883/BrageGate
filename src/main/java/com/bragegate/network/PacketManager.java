package com.bragegate.network;

public class PacketManager {

    public byte[] processJavaPacket(byte[] packet) {
        if (packet == null) {
            throw new IllegalArgumentException("Paquete nulo");
        }

        return packet.clone();
    }

    public byte[] processBedrockPacket(byte[] packet) {
        if (packet == null) {
            throw new IllegalArgumentException("Paquete nulo");
        }

        return packet.clone();
    }
}
