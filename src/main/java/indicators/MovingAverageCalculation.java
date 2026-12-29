package indicators;
import java.util.List;

public interface MovingAverageCalculation<T> {
    public T calculate(List<Double> prices, int period) ;
}
