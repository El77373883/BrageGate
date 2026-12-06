package com.bragegate.utils;

import java.security.SecureRandom;

public final class Encryption {

    private static final SecureRandom RANDOM = new SecureRandom();

    private Encryption() {}

    public static byte[] randomBytes(int length) {
        if (length <= 0 || length > 4096) {
            throw new IllegalArgumentException("Longitud inválida");
        }

        byte[] result = new byte[length];
        RANDOM.nextBytes(result);
        return result;
    }
}
