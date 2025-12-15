package com.beymen.util;

import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;

public class TrelloConfig {

    private static final Properties PROPS = new Properties();

    static {
        try (InputStream is = TrelloConfig.class
                .getClassLoader()
                .getResourceAsStream("trello.properties")) {

            if (is == null) {
                throw new IllegalStateException("trello.properties not found in classpath");
            }
            PROPS.load(is);
        } catch (IOException e) {
            throw new RuntimeException("Cannot load trello.properties", e);
        }
    }

    public static String getKey() {
        return PROPS.getProperty("trello.key");
    }

    public static String getToken() {
        return PROPS.getProperty("trello.token");
    }

    public static String getBaseUrl() {
        return PROPS.getProperty("trello.baseUrl", "https://api.trello.com/1");
    }
}