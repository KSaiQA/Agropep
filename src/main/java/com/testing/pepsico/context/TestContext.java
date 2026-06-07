package com.testing.pepsico.context;

import org.openqa.selenium.WebDriver;

public final class TestContext {
	private TestContext() {
	}

	public static Context get() {
		return (Context) TestContextContainer.get();
	}

	public static void set(Context context) {
		TestContextContainer.set(context);
	}

	public static void remove() {
		TestContextContainer.remove();
	}

	public static WebDriver getDriver() {
		return TestContext.get().getDriver();
	}
}
