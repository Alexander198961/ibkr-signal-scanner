package indicators;
import java.util.List;

public class SimpleMovingAverageCalculation implements MovingAverageCalculation<Double> {
    @Override
    public Double calculate(List prices, int period) {
        double value = prices.stream().limit(period).mapToDouble(price -> (Double) price).sum()/period;
        return  Double.valueOf(value);
    }
}