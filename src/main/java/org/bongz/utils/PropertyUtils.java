
package org.bongz.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.bongz.constants.FrameworkConstants;
import org.bongz.enums.ConfigProperties;

public final class PropertyUtils {

	private PropertyUtils() {}

	private static final Map<String, String> CONFIGMAP =
			new HashMap<>();

	static {

		Properties properties = new Properties();

		try (FileInputStream file = new FileInputStream(
				FrameworkConstants.getConfigfilepath())) {

			properties.load(file);

			for (String key : properties.stringPropertyNames()) {

				CONFIGMAP.put(
						key.toLowerCase(),
						properties.getProperty(key).trim()
				);
			}

		} catch (IOException e) {

			throw new ExceptionInInitializerError(
					"Failed to load config.properties: "
							+ e.getMessage());
		}
	}

	public static String getPropertyValue(
			ConfigProperties property) {

		if (property == null) {
			throw new IllegalArgumentException(
					"Configuration property cannot be null");
		}

		String key = property.name().toLowerCase();

		// Priority 1: JVM system properties
		String systemValue = System.getProperty(key);

		if (systemValue != null && !systemValue.isBlank()) {
			return systemValue.trim();
		}

		// Priority 2: Environment variables
		String environmentValue = System.getenv(
				property.name());

		if (environmentValue != null
				&& !environmentValue.isBlank()) {

			return environmentValue.trim();
		}

		// Priority 3: config.properties
		String configValue = CONFIGMAP.get(key);

		if (configValue == null || configValue.isBlank()) {

			throw new IllegalArgumentException(
					"Missing configuration property: " + key);
		}

		return configValue;
	}
}
