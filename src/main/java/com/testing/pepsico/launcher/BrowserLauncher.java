package com.testing.pepsico.launcher;

import com.testing.pepsico.context.TestContext;
import com.testing.pepsico.logging.Logging;
import com.testing.pepsico.config.Config;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

import java.awt.*;
import java.util.Arrays;
import java.util.Map;

import static java.lang.String.format;
import static java.lang.System.setProperty;
import static org.openqa.selenium.firefox.FirefoxDriver.SystemProperty.BROWSER_LOGFILE;


public class BrowserLauncher implements Logging {

	WebDriver driver;

	public void initiate() throws AWTException, InterruptedException {
		TestContext.get().setDriver(getDriver(TestContext.get().getConfig()));
	}

	public void destroy() {
		TestContext.get().destroy();
	}

	public WebDriver getDriver(Config config) throws AWTException, InterruptedException {
		config = setTestEnvironment(config);
		switch (BrowserTypes.valueOf(config.getBrowser().toUpperCase())) {
			case CHROME:
				WebDriverManager.chromedriver().setup();
				setProperty("webdriver.chrome.silentOutput", "true");
				ChromeOptions chromeOptions = new ChromeOptions();
				chromeOptions.addArguments(Arrays.asList(
						"--ignore-certificate-errors",
						"--disable-popup-blocking",
//						"--headless",
						"--no-sandbox",
						"--disable-dev-shm-usage",
						"--user-data-dir=" + System.getProperty("java.io.tmpdir") + "/chrome-user-data-" + System.currentTimeMillis()
				));
				driver = new ChromeDriver(chromeOptions);
				break;
			case EDGE:
				WebDriverManager.edgedriver().setup();
				driver = new EdgeDriver();
				break;
			case FIREFOX:
				WebDriverManager.firefoxdriver().setup();
				setProperty(BROWSER_LOGFILE, "/dev/null");
				driver = new FirefoxDriver();
				break;
			case IE:
				WebDriverManager.iedriver().setup();
				driver = new InternetExplorerDriver();
				break;
			default:
				throw new IllegalArgumentException(
						format("%s browser is not valid please provide valid browser name", config.getBrowser()));
		}
		driver.manage().window().maximize();
		driver.get(config.getUrl());
//		driver.manage().timeouts().implicitlyWait(config.getTimeouts().getImplicit(), TimeUnit.SECONDS);
		return driver;
	}

	private Config setTestEnvironment(Config config) {
		String environment = System.getProperty("environment", config.getEnvironment());
		Map<String, String> environments = config.getEnvironments();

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
