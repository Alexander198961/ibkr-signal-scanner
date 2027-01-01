package configuration;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public record IbkrConfig(String host, int port) {

    public IbkrConfig {
        if (host == null || host.isBlank()) {
            throw new IllegalArgumentException("host must not be blank");
        }
        if (port <= 0 || port > 65535) {
            throw new IllegalArgumentException("port out of range: " + port);
        }
    }

    public static IbkrConfig load() {
        return load(ConfigResolver.fromClasspath("/application.properties"));
    }

    public static IbkrConfig load(ConfigResolver resolver) {

        String host = resolver.string("IBKR_HOST", "ibkr.host", "127.0.0.1");
        int port = resolver.intValue("IBKR_PORT", "ibkr.port", 7497);
        return new IbkrConfig(host, port);
    }


}
