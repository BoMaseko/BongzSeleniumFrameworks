
package org.bongz.factories;

import java.net.URI;
import java.util.Map;

import org.bongz.enums.ConfigProperties;
import org.bongz.utils.PropertyUtils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public final class DriverFactory {

	private DriverFactory() {}

	public static WebDriver getDriver(
			String browser, String version) throws Exception {

		String runMode = PropertyUtils.getPropertyValue(
				ConfigProperties.RUNMODE);

		boolean headless = Boolean.parseBoolean(
				PropertyUtils.getPropertyValue(
						ConfigProperties.HEADLESS));

		String gridUrl = null;

		if (runMode.equalsIgnoreCase("remote")
				|| runMode.equalsIgnoreCase("selenoid")) {

			gridUrl = PropertyUtils.getPropertyValue(
					ConfigProperties.SELENIUMGRIDURL);

			if (gridUrl.isBlank()) {
				throw new IllegalArgumentException(
						"Selenium Grid URL cannot be empty");
			}
		}

		if (browser == null || browser.isBlank()) {
			throw new IllegalArgumentException(
					"Browser name cannot be empty");
		}

		switch (browser.toLowerCase()) {

			case "chrome": {

				ChromeOptions options = new ChromeOptions();

				options.addArguments(
						"--window-size=1920,1080");
			if (headless) {
					options.addArguments("--headless=new");
				}

				if (runMode.equalsIgnoreCase("local")) {

					WebDriverManager.chromedriver().setup();

					return new ChromeDriver(options);

				} else if (runMode.equalsIgnoreCase("remote")) {

					return new RemoteWebDriver(
							URI.create(gridUrl).toURL(),
							options);

				} else if (runMode.equalsIgnoreCase("selenoid")) {

					if (version != null && !version.isBlank()) {
						options.setBrowserVersion(version);
					}

					options.setCapability(
							"selenoid:options",
							Map.of(
									"enableVNC", true,
									"enableVideo", false,
									"enableLog", true
							));

					options.setAcceptInsecureCerts(true);

					return new RemoteWebDriver(
							URI.create(gridUrl).toURL(),
							options);
				}

				break;
			}

			case "firefox": {

				FirefoxOptions options = new FirefoxOptions();

				if (headless) {
					options.addArguments("-headless");
				}

				if (runMode.equalsIgnoreCase("local")) {

					WebDriverManager.firefoxdriver().setup();

					return new FirefoxDriver(options);

				} else if (runMode.equalsIgnoreCase("remote")) {

					return new RemoteWebDriver(
							URI.create(gridUrl).toURL(),
							options);
				}

				break;
			}

			case "edge": {

				EdgeOptions options = new EdgeOptions();

				options.addArguments(
						"--window-size=1920,1080");

				if (headless) {
					options.addArguments("--headless=new");
				}

				if (runMode.equalsIgnoreCase("local")) {

					WebDriverManager.edgedriver().setup();

					return new EdgeDriver(options);

				} else if (runMode.equalsIgnoreCase("remote")) {

					return new RemoteWebDriver(
							URI.create(gridUrl).toURL(),
							options);
				}

				break;
			}

			default:
				throw new IllegalArgumentException(
						"Unsupported browser: " + browser);
		}

		throw new IllegalArgumentException(
				"Unsupported run mode: " + runMode
						+ " for browser: " + browser);
	}
}
