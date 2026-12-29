package indicators;
import indicators.Macd;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class MacdCalculatorImpl implements Macd {

    private final int shortPeriod;
    private final int longPeriod;
    private final int signalPeriod;
    private final ExponentialMovingAverageCalculation emaCalculation;

    public MacdCalculatorImpl(int shortPeriod, int longPeriod, int signalPeriod) {
        this(shortPeriod, longPeriod, signalPeriod, new ExponentialMovingAverageCalculation());
    }

    public MacdCalculatorImpl(
            int shortPeriod,
            int longPeriod,
            int signalPeriod,
            ExponentialMovingAverageCalculation emaCalculation
    ) {
        if (shortPeriod <= 0 || longPeriod <= 0 || signalPeriod <= 0) {
            throw new IllegalArgumentException("EMA periods must be positive");
        }
        if (shortPeriod >= longPeriod) {
            throw new IllegalArgumentException("Short EMA period must be less than long EMA period");
        }
        this.shortPeriod = shortPeriod;
        this.longPeriod = longPeriod;
        this.signalPeriod = signalPeriod;
        this.emaCalculation = Objects.requireNonNull(emaCalculation, "emaCalculation must not be null");
    }

    @Override
    public MacdResult macdCalculation(List<Double> barClosed) {
        validatePrices(barClosed);

        List<Double> shortEma = emaCalculation.calculate(barClosed, shortPeriod);
        List<Double> longEma = emaCalculation.calculate(barClosed, longPeriod);

        List<Double> macdLine = computeMacdSeries(shortEma, longEma);
        List<Double> signalLine = emaCalculation.calculate(macdLine, signalPeriod);
        List<Double> histogram = histogramCalculation(macdLine, signalLine);

        MacdResult result = new MacdResult();
        result.setEmaList(shortEma);
        result.setMacdList(macdLine);
        result.setSignalLineList(signalLine);
        result.setHistogram(histogram);
        result.setMacdLine(macdLine.get(macdLine.size() - 1));
        result.setSignalLine(signalLine.get(signalLine.size() - 1));
        return result;
    }

    @Override
    public List<Double> histogramCalculation(List<Double> macdList, List<Double> signalLine) {
        Objects.requireNonNull(macdList, "macdList must not be null");
        Objects.requireNonNull(signalLine, "signalLine must not be null");

        int offset = macdList.size() - signalLine.size();
        if (offset < 0) {
            throw new IllegalArgumentException("signalLine cannot be longer than macdList");
        }

        List<Double> histogram = new ArrayList<>(signalLine.size());
        for (int i = 0; i < signalLine.size(); i++) {
            histogram.add(macdList.get(offset + i) - signalLine.get(i));
        }
        return histogram;
    }

    private List<Double> computeMacdSeries(List<Double> shortEma, List<Double> longEma) {
        Objects.requireNonNull(shortEma, "shortEma must not be null");
        Objects.requireNonNull(longEma, "longEma must not be null");

        if (shortEma.size() < longEma.size() || longEma.isEmpty()) {
            throw new IllegalArgumentException(
                    "Insufficient EMA data to align short (" + shortEma.size() + ") and long (" + longEma.size() + ")"
            );
        }

        // Align from the tail so the latest MACD value matches the latest close price.
        int offset = shortEma.size() - longEma.size();
        List<Double> macdValues = new ArrayList<>(longEma.size());
        for (int i = 0; i < longEma.size(); i++) {
            macdValues.add(shortEma.get(offset + i) - longEma.get(i));
        }
        return macdValues;
    }

    private void validatePrices(List<Double> barClosed) {
        if (barClosed == null || barClosed.isEmpty()) {
            throw new IllegalArgumentException("barClosed must not be null or empty");
        }
        if (barClosed.get(0) <= 0.0) {
            throw new IllegalArgumentException("Initial closing price must be positive");
        }
    }
}