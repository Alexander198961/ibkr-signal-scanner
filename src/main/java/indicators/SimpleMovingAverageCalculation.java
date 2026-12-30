package indicators;
import java.util.ArrayList;
import java.util.List;

public class SimpleMovingAverageCalculation implements MovingAverageCalculation<List<Double>> {
    @Override
    public List<Double> calculate(List<Double> prices, int period) {
        if (prices == null || prices.size() < period || period <= 0) {
            return new ArrayList<>();
        }
        List<Double> smaList = new ArrayList<>();
        double sum = 0;
        for (int i = 0; i < period; i++) {
            sum += prices.get(i);
        }
        double currentSma = sum / period;
        smaList.add(currentSma);

        for (int i = period; i < prices.size(); i++) {
            sum = sum - prices.get(i - period) + prices.get(i);
            currentSma = sum / period;
            smaList.add(currentSma);
        }
        return smaList;
    }
}