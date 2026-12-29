package indicators;
import com.ib.client.Bar;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class AtrChannel implements Trend {

    @Override
    public double calculate(List<Bar> barList) {
        double firstTrueRange = barList.get(0).high() - barList.get(0).low();
        double previousClose = barList.get(0).close();
        List<Double> trueRangeList = new ArrayList<>();
        trueRangeList.add(firstTrueRange);
        for(int i=1;i<barList.size();i++)
        {
            Bar customBar = barList.get(i);
            List<Double> list = new ArrayList<>();
            double currentHighMinusLow = Math.abs(customBar.high() - customBar.low());
            double highMinusPrevClose = Math.abs( customBar.high() - previousClose);
            double prevCloseMinusLow = Math.abs(previousClose - customBar.low());
            list.add(currentHighMinusLow);
            list.add(highMinusPrevClose);
            list.add(prevCloseMinusLow);
            Optional<Double> optional = list.stream().max(new Comparator<Double>() {
                @Override
                public int compare(Double aDouble, Double t1) {
                    return Double.compare(aDouble,t1);
                }
            });
            Double maxDouble = optional.get();
            trueRangeList.add(maxDouble);
            previousClose = customBar.close();
        }
        double sum=0;
        for(int i=0;i<14;i++)
        {
            sum+=trueRangeList.get(i);
        }
        double firstAverageTrueSum = sum/14;
        double averageTrueSum =0;
        for(int i=14;i<trueRangeList.size();i++)
        {
            averageTrueSum =  (firstAverageTrueSum*13 + trueRangeList.get(i) )/14;
            firstAverageTrueSum = averageTrueSum;
        }
        return averageTrueSum;
    }
}

