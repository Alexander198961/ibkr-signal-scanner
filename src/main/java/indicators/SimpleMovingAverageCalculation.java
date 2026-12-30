package indicators;
import java.util.List;

public class SimpleMovingAverageCalculation implements MovingAverageCalculation<Double> {
    @Override
    public Double calculate(List<Double> prices, int period) {
        double value = prices.stream().limit(period).mapToDouble(price -> price).sum() / period;
        return value;
    }
}