package com.bragegate.protocol.java;

public class JavaProtocol {

    public static final int HANDSHAKING = 0;
    public static final int STATUS = 1;
    public static final int LOGIN = 2;
    public static final int CONFIGURATION = 3;
    public static final int PLAY = 4;

    private int state = HANDSHAKING;

    public int getState() {
        return state;
    }

    public void setState(int state) {
        if (state < HANDSHAKING || state > PLAY) {
            throw new IllegalArgumentException("Estado inválido");
        }

        this.state = state;
    }
}
