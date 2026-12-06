package com.bragegate.protocol.java;

import java.io.ByteArrayInputStream;
import java.io.IOException;

public class JavaPacketReader {

    private final ByteArrayInputStream input;

    public JavaPacketReader(byte[] data) {
        input = new ByteArrayInputStream(data);
    }

    public int readUnsignedByte() throws IOException {
        int value = input.read();

        if (value == -1) {
            throw new IOException("Fin inesperado del paquete");
        }

        return value;
    }

    public int readVarInt() throws IOException {
        int result = 0;
        int position = 0;

        while (true) {
            int current = readUnsignedByte();

            result |= (current & 0x7F) << position;

            if ((current & 0x80) == 0) {
                return result;
            }

            position += 7;

            if (position >= 35) {
                throw new IOException("VarInt demasiado largo");
            }
        }
    }

    public int remaining() {
        return input.available();
    }
}
