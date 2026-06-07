package com.testing.pepsico.context;

import com.testing.pepsico.config.Config;
import com.testing.pepsico.logging.Logging;
import org.openqa.selenium.WebDriver;

public final class Context implements Logging {

	private Config config;
	private WebDriver driver;
	private TestInformation testInformation;
	private String scenarioName;
	private String scenarioTags;

	public boolean destroy() {
		if (driver != null) {
			driver.quit();
		}
		return true;
	}

	public void setConfig(Config config) {
		this.config = config;
	}

	public Config getConfig() {
		return config;
	}

	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public void setTestInformation(TestInformation testInformation) {
		this.testInformation = testInformation;
	}

	public TestInformation getTestInformation() {
		return testInformation;
	}

	public String getLanguage() {
		return config.getLanguage();
	}

	public void setScenarioName(String scenarioName) {
		this.scenarioName = scenarioName;
	}

	public String getScenarioName() {
		return scenarioName;
	}

	public void setScenarioTags(String tags) {
		this.scenarioTags = tags;
	}

	public String getScenarioTags() {
		return this.scenarioTags;
	}

}
