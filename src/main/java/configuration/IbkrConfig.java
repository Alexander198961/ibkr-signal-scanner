package configuration;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public record IbkrConfig(String host, int port) {


    public static IbkrConfig load() {
        Properties props = new Properties();
        try (InputStream in = IbkrConfig.class.getResourceAsStream("/application.properties")) {
            if (in != null) {
                props.load(in);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load application.properties", e);
        }

        String host = resolve("IBKR_HOST", "ibkr.host", props, "127.0.0.1");
        int port = Integer.parseInt(resolve("IBKR_PORT", "ibkr.port", props, "7496"));

        return new IbkrConfig(host, port);
    }

    private static String resolve(String envKey, String propKey, Properties props, String fallback) {
        // Priority: JVM -D flag > environment variable > application.properties > safe default
        String sysProp = System.getProperty(propKey);
        if (sysProp != null && !sysProp.isBlank()) {
            return sysProp.trim();
        }
        String env = System.getenv(envKey);
        if (env != null && !env.isBlank()) {
            return env.trim();
        }
        return props.getProperty(propKey, fallback).trim();
    }
}
