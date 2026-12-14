
package org.bongz.driver;

import org.openqa.selenium.WebDriver;

public final class DriverManager {

	private DriverManager() {}

	private static final ThreadLocal<WebDriver> DRIVER =
			new ThreadLocal<>();

	public static WebDriver getDriver() {
		return DRIVER.get();
	}

	static void setDriver(WebDriver driver) {
		if (driver == null) {
			throw new IllegalArgumentException(
					"WebDriver cannot be null");
		}

		DRIVER.set(driver);
	}

	static void unload() {
		DRIVER.remove();
	}
}
