package com.testing.pepsico.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.Map;

public class JsonUtils {

	private static ObjectMapper objectmapper = new ObjectMapper();

	public static Map<String, Object> getJsonDataAsMap(String jsonFileName) throws IOException {

		String completeJsonFilePath = System.getProperty("user.dir") + "/src/test/resources/"
				+ jsonFileName;

		Map<String, Object> data = objectmapper.readValue(new File(completeJsonFilePath),
				new TypeReference<Map<String, Object>>() {
				});
		return data;
	}
}
