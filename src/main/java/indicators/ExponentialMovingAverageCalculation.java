package indicators;
import java.util.ArrayList;
import java.util.List;

public class ExponentialMovingAverageCalculation implements MovingAverageCalculation<List<Double>> {
    private final MovingAverageCalculation<List<Double>> simpleMovingAverageCalculation = new SimpleMovingAverageCalculation();
    @Override
    public List<Double> calculate(List<Double> arrayClosesPrice, int timePeriod) {
        double k = (double) 2 / (timePeriod + 1);
        List<Double> emaList = new ArrayList<>();
        List<Double> smaList = simpleMovingAverageCalculation.calculate(arrayClosesPrice, timePeriod);
        if (smaList.isEmpty()) {
            return emaList;
        }
        double prevEma = smaList.get(0);
        emaList.add(prevEma);
        for (int i = timePeriod; i < arrayClosesPrice.size(); i++) {
            double price = arrayClosesPrice.get(i);
            prevEma = exponentialCalculation(price, prevEma, k);
            emaList.add(prevEma);
        }
        return emaList;
    }

    private double exponentialCalculation(double price_today, double prev_ema, double k) {
        return price_today * k + prev_ema * (1 - k);
    }
}
