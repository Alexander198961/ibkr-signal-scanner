package indicators;
import java.util.List;

public interface MovingAverageCalculation<T> {
    T calculate(List<Double> prices, int period) ;
}
