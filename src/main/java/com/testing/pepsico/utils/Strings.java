package com.testing.pepsico.utils;

import org.apache.commons.lang3.StringUtils;

import static com.google.common.base.CaseFormat.*;
import static java.util.Arrays.stream;
import static java.util.stream.Collectors.joining;
import static org.apache.commons.lang3.StringUtils.EMPTY;
import static org.apache.commons.lang3.StringUtils.SPACE;

public final class Strings {

	private Strings() {

	}

	public static String getHumanFriendlyName(String name) {
		if (name != null && !name.isEmpty()) {
			String mangledName = name.trim();
			if (name.contains("-")) {
				mangledName = LOWER_HYPHEN.to(LOWER_CAMEL, mangledName);
			}
			if (name.contains("_")) {
				mangledName = LOWER_UNDERSCORE.to(LOWER_CAMEL, mangledName);
			}
			return stream(mangledName.split("(?=[A-Z])")).map(StringUtils::capitalize).collect(joining(SPACE));
		}
		return EMPTY;
	}

	public static String convertToCamelCase(String sentence) {

		// Extract all words
		String words[] = sentence.split("\\s+");

		// Creating an empty string of type StringBuilder so that modification of string
		// is possible.
		StringBuilder sb = new StringBuilder();

		// Iterating through words
		for (String word : words) {
			// Extracting first char
			char firstChar = word.charAt(0);
			// Checking if firstchar is not in upper case already
			if (!Character.isUpperCase(firstChar)) {
				// Convert first char into upper case and then append remaining characters of
				// words.
				sb.append(Character.toUpperCase(firstChar)).append(word.substring(1));
			} else
				sb.append(word.substring(0));

		}

		// Converting StringBuilder to String. trim() is needed to trim last space
		// appended.
		String result = sb.toString().trim();
		return result;
	}

}
