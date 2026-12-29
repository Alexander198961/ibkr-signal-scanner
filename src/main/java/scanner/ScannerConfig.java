package scanner;
import java.util.List;
import java.util.Objects;

public final class ScannerConfig {
    private final List<String> tickers;

    public double getEmaSpikeThreshold() {
        return emaSpikeThreshold;
    }

    private final double emaSpikeThreshold;

    public ScannerConfig(
            List<String> tickers,
            double emaSpikeThreshold) {
        this.tickers = tickers;

        this.emaSpikeThreshold = emaSpikeThreshold;

    }

    public List<String> tickers() {
        return tickers;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ScannerConfig that = (ScannerConfig) o;
        return Double.compare(that.emaSpikeThreshold, emaSpikeThreshold) == 0
                && Objects.equals(tickers, that.tickers)
             ;
    }

    @Override
    public int hashCode() {
        return Objects.hash(tickers, emaSpikeThreshold);
    }

    @Override
    public String toString() {
        return "ScannerConfig[" +
                "tickers=" + tickers + ", " +
                "volumeSpikeThreshold=" + emaSpikeThreshold  + ']';
    }
}