package com.testing.pepsico.utils;

import net.datafaker.Faker;
import org.apache.commons.lang3.RandomStringUtils;

public class RandomDataGenerator {
	public static Faker faker = new Faker();
	public static String getRandomDataFor(RandomDataTypesName randomDataTypesName) {
		switch (randomDataTypesName) {
		case erpId:
			return faker.number().digits(10);
		case taxId:
			return faker.number().digits(10);
		default:
			return ("data type name is not available");
		}
	}
	public static String getRandomNumber(int count) {
		return faker.number().digits(count);
	}
	public static int getRandomNumber(int min, int max) {
		return faker.number().numberBetween(min, max);
	}
	public static String getRandomAlphabets(int count) {
		return RandomStringUtils.randomAlphabetic(count);
	}
	public static String getRandomWebsiteName() {
		return "https://" + RandomDataGenerator.getRandomAlphabets(10) + ".com";
	}
}
