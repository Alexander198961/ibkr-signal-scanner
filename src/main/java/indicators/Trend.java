package indicators;
import com.ib.client.Bar;

import java.util.List;

public interface Trend {
    double calculate(List<Bar> barList);
}