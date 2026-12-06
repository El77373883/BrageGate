package com.bragegate.protocol.bedrock;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class BedrockPacketReader {

    private final ByteBuffer buffer;

    public BedrockPacketReader(byte[] data) {
        buffer = ByteBuffer.wrap(data).order(ByteOrder.LITTLE_ENDIAN);
    }

    public int readUnsignedByte() {
        return buffer.get() & 0xFF;
    }

    public int readIntLE() {
        return buffer.getInt();
    }

    public long readLongLE() {
        return buffer.getLong();
    }

    public boolean hasRemaining() {
        return buffer.hasRemaining();
    }

    public int remaining() {
        return buffer.remaining();
    }
}
