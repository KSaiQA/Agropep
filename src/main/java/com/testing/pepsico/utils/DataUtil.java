package com.testing.pepsico.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.testing.pepsico.exceptions.FrameworkUnexpectedException;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Map;

import static java.lang.String.format;

public final class DataUtil {
    public static Map<String, String> testDataMap(String jsonKey) {
        JSONObject jsonObject = null;
        JSONParser parser = new JSONParser();
        try {
            if (jsonObject == null) {
                jsonObject = (JSONObject) parser.parse(new FileReader(FileUtil.fileName()));
            }
            JSONObject jsonInnerObject = (JSONObject) jsonObject.get(jsonKey);
            return Marshalling.JSON.from(jsonInnerObject.toJSONString(), new TypeReference<Map<String, String>>() {
            });
        } catch (IOException | ParseException e) {
            throw new FrameworkUnexpectedException(format("Error parsing json to map. Re-check!"), e.getCause());
        }
    }

    public static <K> K parse(String filePath, Class<K> as) {
        try {
            JSONParser parser = new JSONParser();
            JSONObject jsonObject = (JSONObject) parser.parse(new FileReader(filePath));
            return Marshalling.JSON.from(jsonObject.toJSONString(), as);
        } catch (IOException | ParseException e) {
            throw new FrameworkUnexpectedException(format("Error parsing json to pojo. Re-check!"), e.getCause());
        }
    }

    public static LocalDateTime getCurrentDate(int daysToAdd) {
        return LocalDateTime.now().plusDays(daysToAdd);
    }

    public static String getFormattedDate(LocalDateTime date) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MMMM-dd-a-hh-mm").withLocale(Locale.ENGLISH);
        System.out.println("Formatted Date: "+ date.format(formatter));
        return date.format(formatter);
    }
}
