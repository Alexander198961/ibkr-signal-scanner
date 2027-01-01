package configuration;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigResolver {
    private final Properties properties;

    private ConfigResolver(Properties properties) {
        this.properties = properties;
    }

    public static ConfigResolver fromClasspath(String resourcePath) {
        Properties props = new Properties();
        try (InputStream in = ConfigResolver.class.getResourceAsStream(resourcePath)) {
            if (in != null) {
                props.load(in);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load " + resourcePath, e);
        }
        return new ConfigResolver(props);
    }

    public String string(String envKey, String propKey, String fallback) {
        // Priority: JVM -D flag > environment variable > properties file > fallback
        String sysProp = System.getProperty(propKey);
        if (sysProp != null && !sysProp.isBlank()) {
            return sysProp.trim();
        }
        String env = System.getenv(envKey);
        if (env != null && !env.isBlank()) {
            return env.trim();
        }
        String value = properties.getProperty(propKey);
        if (value != null && !value.isBlank()) {
            return value.trim();
        }
        return fallback;
    }

    public int intValue(String envKey, String propKey, int fallback) {
        String raw = string(envKey, propKey, null);
        if (raw == null) {
            return fallback;
        }
        return Integer.parseInt(raw);
    }

    public double doubleValue(String envKey, String propKey, double fallback) {
        String raw = string(envKey, propKey, null);
        if (raw == null) {
            return fallback;
        }
        return Double.parseDouble(raw);
    }
}
