package com.tui.challenge.config;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Properties;

public final class Config {
    private static final Properties PROPS = load();

    private Config() { }

    public static String get(String key) {
        return System.getProperty(key, PROPS.getProperty(key));
    }

    private static Properties load() {
        try (InputStream in = Config.class.getResourceAsStream("/config.properties")) {
            Properties properties = new Properties();
            properties.load(in);
            return properties;
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot read config.properties", e);
        }
    }
}
