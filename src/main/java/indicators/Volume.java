package indicators;
import com.ib.client.Bar;
import com.ib.client.Decimal;

import java.math.BigDecimal;
import java.util.List;

public class Volume implements Trend {


    @Override
    public double calculate(List<Bar> barList) {
        if (barList == null || barList.isEmpty()) {
            return 0.0;
        }

        Decimal barSum = Decimal.ZERO;
        for (Bar bar : barList) {
            Decimal vol = bar.volume();
            if (vol != null && vol != Decimal.INVALID) {
                barSum = barSum.add(vol);
            }
        }

        Decimal averageVolume = barSum.divide(Decimal.get(barList.size()));
        if (averageVolume == null || averageVolume == Decimal.INVALID || averageVolume.isZero()) {
            return 0.0;
        }

        Decimal latestVolume = barList.get(barList.size() - 1).volume();
        if (latestVolume == null || latestVolume == Decimal.INVALID) {
            return 0.0;
        }

        Decimal ratio = latestVolume.divide(averageVolume);
        if (ratio == null || ratio == Decimal.INVALID) {
            return 0.0;
        }

        return new BigDecimal(ratio.toString()).doubleValue();

    }
}
