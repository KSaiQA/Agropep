package com.testing.pepsico.utils;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;

import java.io.InputStream;

public enum Marshalling {

    JSON(null), YAML(new YAMLFactory());

    private final ObjectMapper om;

    Marshalling(JsonFactory factory) {
        this.om = new ObjectMapper(factory);
        om.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        om.configure(SerializationFeature.INDENT_OUTPUT, true);
    }

    public String to(Object o) {
        try {
            return om.writeValueAsString(o);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public <K> K from(String json, Class<K> as) {
        try {
            return om.readValue(json, as);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public <K> K from(InputStream inputStream, Class<K> as) {
        try {
            return om.readValue(inputStream, as);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public <K> K from(String json, TypeReference<K> as) {
        try {
            return om.readValue(json, as);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public <K> K from(InputStream inputStream, TypeReference<K> as) {
        try {
            return om.readValue(inputStream, as);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}