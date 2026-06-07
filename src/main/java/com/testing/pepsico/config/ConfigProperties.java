package com.testing.pepsico.config;

import org.yaml.snakeyaml.Yaml;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Properties;

public class ConfigProperties {
    private Properties properties;
    private static final String PROPERTIES_FILE = "config-web.yml";
    private Map<String, Object> yamlData;

    public ConfigProperties() {
        try (InputStream input = getClass().getClassLoader().getResourceAsStream(PROPERTIES_FILE)) {
            if (input == null) {
                throw new RuntimeException("Unable to find " + PROPERTIES_FILE);
            }
            Yaml yaml = new Yaml();
            yamlData = yaml.load(input);
        } catch (Exception ex) {
            throw new RuntimeException("Error loading configuration file", ex);
        }
    }

    public String getProperty(String key) {
        return properties.getProperty(key);
    }

    public void setProperty(String key, String value) {
        properties.setProperty(key, value);
        try (FileOutputStream output = new FileOutputStream(getClass().getClassLoader().getResource(PROPERTIES_FILE).getFile())) {
            properties.store(output, null);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public String getUrl(String environment) {
        Map<String, String> environments = (Map<String, String>) yamlData.get("environments");
        String url = environments.get(environment);
        System.out.println("URL for environment " + environment + ": " + url); // Debug log
        return url;
    }
}

