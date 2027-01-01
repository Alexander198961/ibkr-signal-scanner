package configuration;

public record ThresholdConfig (double emaSpikeThreshold){
    public ThresholdConfig {
        if (emaSpikeThreshold <= 0) {
            throw new IllegalArgumentException(
                    "emaSpikeThreshold must be positive, got: " + emaSpikeThreshold
            );
        }
    }

    public static ThresholdConfig load() {
        return load(ConfigResolver.fromClasspath("/application.properties"));
    }

    public static ThresholdConfig load(ConfigResolver resolver) {
        double emaSpikeThreshold = resolver.doubleValue(
                "THRESHOLD_EMA_SPIKE",
                "threshold.ema-spike",
                1.5
        );
        return new ThresholdConfig(emaSpikeThreshold);

    }
}
