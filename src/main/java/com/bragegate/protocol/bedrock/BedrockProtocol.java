package com.bragegate.protocol.bedrock;

public class BedrockProtocol {

    public static final int UNCONNECTED_PING = 0x01;
    public static final int UNCONNECTED_PONG = 0x1C;
    public static final int OPEN_CONNECTION_REQUEST_1 = 0x05;
    public static final int OPEN_CONNECTION_REPLY_1 = 0x06;
    public static final int OPEN_CONNECTION_REQUEST_2 = 0x07;
    public static final int OPEN_CONNECTION_REPLY_2 = 0x08;

    public int getPacketId(byte[] packet) {
        if (packet == null || packet.length == 0) {
            throw new IllegalArgumentException("Paquete vacío");
        }

        return packet[0] & 0xFF;
    }
}
