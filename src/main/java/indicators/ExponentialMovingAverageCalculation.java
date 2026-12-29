package indicators;
import java.util.ArrayList;
import java.util.List;

public class ExponentialMovingAverageCalculation implements  MovingAverageCalculation<List<Double>>{
    private final MovingAverageCalculation simpleMovingAverageCalculation = new SimpleMovingAverageCalculation();
    @Override
    public List<Double> calculate(List<Double> arrayClosesPrice, int timePeriod)  {
        double k = (double) 2 / (timePeriod + 1);
        List<Double> emaList = new ArrayList<>();
        double prevEma= (double) simpleMovingAverageCalculation.calculate(arrayClosesPrice, timePeriod);
        emaList.add(prevEma);
        for (int i = timePeriod; i < arrayClosesPrice.size(); i++) {
            double price = arrayClosesPrice.get(i);
            prevEma = exponentialCalculation(price, prevEma, k);
            emaList.add(prevEma);
        }
        return emaList;
    }

    private double exponentialCalculation(double price_today, double prev_ema, double k) {
        double expAvg = price_today * k + prev_ema * (1 - k);
        return expAvg;
    }
}
