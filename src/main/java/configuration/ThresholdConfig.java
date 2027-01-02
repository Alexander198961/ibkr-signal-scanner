package configuration;

public record ThresholdConfig (double emaSpikeThreshold, int macdFast, int macdSlow, int macdSignal){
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
        int macdFast = resolver.intValue(
                "THRESHOLD_EMA_SPIKE",
                "macd.fast",
                12
        );

        int macdSlow = resolver.intValue(
                "THRESHOLD_EMA_SPIKE",
                "macd.slow",
                26
        );
        int macdSignal = resolver.intValue(
                "THRESHOLD_EMA_SPIKE",
                "macd.signal",
                9
        );
        return new ThresholdConfig(emaSpikeThreshold,macdFast, macdSlow , macdSignal );

    }
}
