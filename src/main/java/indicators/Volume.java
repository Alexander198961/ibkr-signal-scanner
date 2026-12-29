package indicators;
import com.ib.client.Bar;
import com.ib.client.Decimal;

import java.math.BigDecimal;
import java.util.List;

public class Volume implements Trend {


    @Override
    public double calculate(List<Bar> barList) {
        Decimal barSum = Decimal.ZERO;
        for (Bar bar : barList) {
            barSum = barSum.add(bar.volume());
        }

        Decimal averageVolume = barSum.divide(Decimal.get(barList.size()));
        Decimal latestVolume = barList.get(barList.size() - 1).volume();

        if (averageVolume.isZero()) {
            return 0.0;
        }
        Decimal result=  latestVolume.divide(averageVolume);
        BigDecimal returnResult= new BigDecimal(result.toString());
        return returnResult.doubleValue();

    }
}
