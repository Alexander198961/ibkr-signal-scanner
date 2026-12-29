package indicators;

import color.Colors;
import com.ib.client.Bar;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AdxTrendImpl implements Trend {
    @Override
    public double calculate(List<Bar> barList) {
        List<Double> trueRange = new ArrayList<>();
        List<Double> positiveDirectionMovementList = new ArrayList<>();
        List<Double> negativeDirectionMovementList = new ArrayList<>();
        double previousClose = barList.get(0).close();
        double previousLow = barList.get(0).low();
        double previousHigh = barList.get(0).high();
        List<Double> trList = new ArrayList<>();
        for (int i = 1; i < barList.size(); i++) {
            double tr = 0;
            double positiveDirectionMovement = 0;
            double negativeDirectionMovement = 0;
            Bar bar = barList.get(i);
            double differenceBetweenCurrentHighAndLow = bar.high() - bar.low();
            double differenceBetweenHighAndPreviousClose = bar.high() - previousClose;
            differenceBetweenHighAndPreviousClose = convertToPositive(differenceBetweenHighAndPreviousClose);
            double differenceBetweenLowAndPreviousClose = bar.low() - previousClose;
            differenceBetweenLowAndPreviousClose = convertToPositive(differenceBetweenLowAndPreviousClose);
            double[] differenceArray = {differenceBetweenLowAndPreviousClose, differenceBetweenHighAndPreviousClose, differenceBetweenCurrentHighAndLow};
            Arrays.sort(differenceArray);
            tr = differenceArray[2];
            trList.add(tr);
            double differenceBetweenCurrentAndPreviousHigh = bar.high() - previousHigh;
            double differenceBetweenPreviousLowAndCurrentLow = previousLow - bar.low();
            if (differenceBetweenCurrentAndPreviousHigh > differenceBetweenPreviousLowAndCurrentLow) {
                if (differenceBetweenCurrentAndPreviousHigh > 0)
                    positiveDirectionMovement = differenceBetweenCurrentAndPreviousHigh;

            }
            // System.out.println("positiveDirectionMovement=="+positiveDirectionMovement);
            if (differenceBetweenPreviousLowAndCurrentLow > differenceBetweenCurrentAndPreviousHigh) {
                if (differenceBetweenPreviousLowAndCurrentLow > 0)
                    negativeDirectionMovement = differenceBetweenPreviousLowAndCurrentLow;
            }
            trueRange.add(tr);
            positiveDirectionMovementList.add(positiveDirectionMovement);
            negativeDirectionMovementList.add(negativeDirectionMovement);
            // System.out.println("negativeDirectionMovement====" + negativeDirectionMovement);
            previousClose = bar.close();
            previousLow = bar.low();
            previousHigh = bar.high();

            //System.out.println("max====" + differenceArray[2]);


        }
        int startIndex = 0;
        // +-dm14
        // tr14
        double dm14Positive = 0;
        double dm14Negative = 0;
        List<Double> dxList = new ArrayList<>();
        for (int j = 13; j < trueRange.size(); j++) {
            //System.out.println("sum==="+sum(trList,startIndex,j));
            double tr14 = sum(trList, startIndex, j);
            dm14Positive = sum(positiveDirectionMovementList, startIndex, j);
            dm14Negative = sum(negativeDirectionMovementList, startIndex, j);
            double di14Positive = 100 * (dm14Positive / tr14);
            double di14Negative = 100 * (dm14Negative / tr14);
            double di14Diff = Math.abs(di14Positive - di14Negative);
            double di14Sum = di14Positive + di14Negative;
            double dx = 100 * (di14Diff / di14Sum);
            // System.out.println("dx==="+dx);
            dxList.add(dx);
            //System.out.println("dm+"+ sum(positiveDirectionMovementList,startIndex,j));
            //System.out.println("dm-" + sum(negativeDirectionMovementList,startIndex,j));
            startIndex++;
        }
        startIndex = 0;
        double adx = 0;
        for (int j = 13; j < dxList.size(); j++) {
            adx = sum(dxList, startIndex, j) / 14;
            startIndex++;
        }
        if (dm14Positive > dm14Negative) {
            if (adx > 49.5) {
                System.out.println("VERY STRONG Trend" + "====" + adx);
                System.out.println("VERY STRONG Trend");
                System.out.println("VERY STRONG Trend");
                System.out.println(Colors.ANSI_GREEN + "Bullish trend == adx===" + adx + Colors.ANSI_RESET);
            } else if (adx > 24.96) {
                System.out.println("Strong  Bullish trend == adx===" + adx);
            } else {
                System.out.println("week  adx trend");
            }
        } else {
            System.out.println("Bearish trend  adx==" + adx);
        }
        return adx;
    }

    private double sum(List<Double> list, int startIndex, int endIndex) {
        double sum = 0;
        for (int i = startIndex; i <= endIndex; i++) {
            sum += list.get(i);
        }
        return sum;
    }

    private double convertToPositive(double difference) {
        if (difference < 0)
            difference = -difference;
        return difference;
    }
}
