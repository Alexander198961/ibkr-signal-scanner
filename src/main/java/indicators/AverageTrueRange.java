package indicators;

import com.ib.client.Bar;

import java.util.List;

public interface AverageTrueRange {
    double calculate(List<Bar> barList);
}
