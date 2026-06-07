package com.testing.pepsico.environment;

import java.util.Optional;

import static java.util.Optional.ofNullable;

public class TestEnvironment {

    public static Optional<String> get(String key) {
        Optional<String> property = ofNullable(ofNullable(System.getenv(key)).orElse(System.getProperty(key)));
        if (!property.isPresent()) {
            String inUpperCase = key.toUpperCase();
            property = ofNullable(ofNullable(System.getenv(inUpperCase)).orElse(System.getProperty(inUpperCase)));
            if (!property.isPresent()) {
                String inLowerCase = key.toLowerCase();
                property = ofNullable(ofNullable(System.getenv(inLowerCase)).orElse(System.getProperty(inLowerCase)));
            }
        }
        return property;
    }

    public static void set(String key, String value) {
        System.setProperty(key, value);
    }

}
