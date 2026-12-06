
package com.bragegate.utils;

import java.time.LocalTime;

public final class Logger {

    private Logger() {}

    public static void info(String message) {
        print("INFO", message);
    }

    public static void warn(String message) {
        print("WARN", message);
    }

    public static void error(String message) {
        print("ERROR", message);
    }

    private static void print(String level, String message) {
        System.out.println(
            "[" + LocalTime.now() + "] [BrageGate/" +
            level + "] " + message
        );
    }
}
