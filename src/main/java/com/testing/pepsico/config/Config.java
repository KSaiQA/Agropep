package com.testing.pepsico.config;

import com.testing.pepsico.logging.Logging;

import java.util.Map;

public class Config implements Logging {

	private static final String YAML_EXTENSION = ".yml";

	private String browser;
	private String language;
	private String url;
	private String environment;
	private String dataPath;
	private Timeouts timeouts;
	private String internalUserName;
	private String internalPassword;
	private String externalUserName;
	private String externalPassword;
	private Map<String, String> environments;
//	getFeatureName
//			getScenarioName

	public Config() {
	}

	// Getter and Setter for environments
	public Map<String, String> getEnvironments() {
		return environments;
	}

	public void setEnvironments(Map<String, String> environments) {
		this.environments = environments;
	}

	public String getBrowser() {
		return browser;
	}

	public void setBrowser(String browser) {
		this.browser = browser;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getEnvironment() {
		return environment;
	}

	public void setEnvironment(String environment) {
		this.environment = environment;
	}

	public String getDataPath() {
		return dataPath;
	}

	public void setDataPath(String dataPath) {
		this.dataPath = dataPath;
	}

	public Timeouts getTimeouts() {
		return timeouts;
	}

	public void setTimeouts(Timeouts timeouts) {
		this.timeouts = timeouts;
	}

	public String getInternalUserName() {
		return internalUserName;
	}

	public void setInternalUserName(String internalUserName) {
		this.internalUserName = internalUserName;
	}

	public String getInternalPassword() {
		return internalPassword;
	}

	public void setInternalPassword(String internalPassword) {
		this.internalPassword = internalPassword;
	}

	public String getExternalUserName() {
		return externalUserName;
	}

	public void setExternalUserName(String externalUserName) {
		this.externalUserName = externalUserName;
	}

	public String getExternalPassword() {
		return externalPassword;
	}

	public void setExternalPassword(String externalPassword) {
		this.externalPassword = externalPassword;
	}

	private Config setTestEnvironment(Config config) {
		String environment = System.getProperty("environment", config.getEnvironment());
		Map<String, String> environments = config.getEnvironments(); // Assuming environments are loaded into Config object

		if (environments == null || !environments.containsKey(environment)) {
			throw new IllegalArgumentException("Invalid or missing environment: " + environment);
		}

		String url = environments.get(environment);
		if (url == null) {
			throw new IllegalArgumentException("URL for environment " + environment + " is not defined.");
		}

		config.setUrl(url);
		return config;
	}
}