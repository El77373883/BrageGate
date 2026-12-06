package com.bragegate.network;

import com.bragegate.utils.Logger;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.net.Socket;

public class ConnectionManager {

    private final Set<Socket> connections =
        ConcurrentHashMap.newKeySet();

    public void register(Socket socket) {
        connections.add(socket);
        Logger.info("Conexiones activas: " + connections.size());
    }

    public void remove(Socket socket) {
        connections.remove(socket);
        try {
            socket.close();
        } catch (Exception ignored) {}
    }

    public int getConnectionCount() {
        return connections.size();
    }

    public void closeAll() {
        for (Socket socket : connections) {
            remove(socket);
        }
    }
}
