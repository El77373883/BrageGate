package com.bragegate.config;

import com.bragegate.utils.Logger;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class ConfigManager {

    private final Map<String, String> values = new HashMap<>();
    private final Path file = Paths.get("config.yml");

    public void load() {
        try {
            if (!Files.exists(file)) {
                Files.writeString(file, defaultConfig());
            }

            values.clear();
            List<String> lines = Files.readAllLines(file);
            Deque<String> sections = new ArrayDeque<>();

            for (String line : lines) {
                if (line.isBlank() || line.trim().startsWith("#")) continue;

                int indent = line.length() - line.stripLeading().length();
                String trimmed = line.trim();

                while (!sections.isEmpty() && indent < sections.size() * 2) {
                    sections.removeLast();
                }

                int colon = trimmed.indexOf(':');
                if (colon < 0) continue;

                String key = trimmed.substring(0, colon).trim();
                String value = trimmed.substring(colon + 1).trim();

                if (value.isEmpty()) {
                    sections.addLast(key);
                } else {
                    value = value.replaceAll("\\s+#.*$", "").trim();
                    if ((value.startsWith("\"") && value.endsWith("\"")) ||
                        (value.startsWith("'") && value.endsWith("'"))) {
                        value = value.substring(1, value.length() - 1);
                    }

                    String fullKey = String.join(".", sections) + 
                        (sections.isEmpty() ? "" : ".") + key;

                    values.put(fullKey, value);
                }
            }

            Logger.info("Configuración cargada.");
        } catch (IOException e) {
            Logger.error("No se pudo cargar config.yml: " + e.getMessage());
        }
    }

    private String defaultConfig() {
        return """
            server:
              java:
                enabled: true
                address: "0.0.0.0"
                port: 25565
              bedrock:
                enabled: true
                address: "0.0.0.0"
                port: 19132
                protocol: "UDP"
            backend:
              address: "127.0.0.1"
              port: 25566
            authentication:
              online-mode: true
              bedrock-authentication: true
            settings:
              language: "es"
              debug: false
              max-players: 100
            """;
    }

    public String get(String key, String fallback) {
        return values.getOrDefault(key, fallback);
    }

    public int getInt(String key, int fallback) {
        try {
            return Integer.parseInt(get(key, String.valueOf(fallback)));
        } catch (NumberFormatException e) {
            return fallback;
        }
    }

    public boolean getBoolean(String key, boolean fallback) {
        return Boolean.parseBoolean(get(key, String.valueOf(fallback)));
    }

    public boolean javaEnabled() {
        return getBoolean("server.java.enabled", true);
    }

    public boolean bedrockEnabled() {
        return getBoolean("server.bedrock.enabled", true);
    }

    public String javaAddress() {
        return get("server.java.address", "0.0.0.0");
    }

    public int javaPort() {
        return getInt("server.java.port", 25565);
    }

    public String bedrockAddress() {
        return get("server.bedrock.address", "0.0.0.0");
    }

    public int bedrockPort() {
        return getInt("server.bedrock.port", 19132);
    }

    public String backendAddress() {
        return get("backend.address", "127.0.0.1");
    }

    public int backendPort() {
        return getInt("backend.port", 25566);
    }
}
