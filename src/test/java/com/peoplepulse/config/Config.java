package com.peoplepulse.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class Config {
    private static final Properties P = new Properties();

    static {
        try (InputStream in = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in != null) {
                P.load(in);
            } else {
                try (InputStream example = Config.class.getClassLoader()
                        .getResourceAsStream("config.properties.example")) {
                    if (example == null) {
                        throw new IllegalStateException("Missing config.properties and config.properties.example");
                    }
                    P.load(example);
                }
            }
        } catch (IOException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private Config() {}

    public static String get(String key) {
        return System.getProperty(key, P.getProperty(key));
    }

    public static int timeout() {
        return Integer.parseInt(get("timeout.seconds"));
    }

    public static boolean headless() {
        return Boolean.parseBoolean(get("headless"));
    }
}