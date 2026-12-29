package indicators;

import java.util.List;

public interface Macd {
    public MacdResult macdCalculation(List<Double> barClosed);
    public List<Double> histogramCalculation(List<Double> macdList, List<Double> signalLine);
}