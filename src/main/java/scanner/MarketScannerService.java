package scanner;
import client.MarketDataClient;
import color.Colors;
import com.ib.client.Bar;
import indicators.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;


import java.util.logging.Level;
import java.util.logging.Logger;
public class MarketScannerService {



    private static final Logger LOGGER = Logger.getLogger(MarketScannerService.class.getName());
    private final MarketDataClient marketDataClient;
    private final Trend atrTrend;
    private final Trend volumeTrend;
    private final ChannelDetector channelDetector;
    private final AdxTrendImpl adxCalculator;
    private final Map<MacdType, Macd> macdCalculators;
    private final Colors ansiColors;

    public MarketScannerService(
            MarketDataClient marketDataClient,
            Trend atrTrend,
            Trend volumeTrend,
            ChannelDetector channelDetector,
            AdxTrendImpl adxCalculator,
            Map<MacdType, Macd> macdCalculators,

            Colors ansiColors
    ) {
        this.marketDataClient = Objects.requireNonNull(marketDataClient);
        this.atrTrend = Objects.requireNonNull(atrTrend);
        this.volumeTrend = Objects.requireNonNull(volumeTrend);
        this.channelDetector = Objects.requireNonNull(channelDetector);
        this.adxCalculator = Objects.requireNonNull(adxCalculator);
        this.macdCalculators = Objects.requireNonNull(macdCalculators);
        this.ansiColors = Objects.requireNonNull(ansiColors);
    }

    public void scan(ScannerConfig config) {
        for (String ticker : config.tickers()) {
            try {
                scanTicker(ticker, config);
            } catch (Exception ex) {
                LOGGER.log(Level.FINEST,"Failed scanning ticker {}" +  ticker + ex.getCause());
            }
            System.out.println("===============================================");
        }
    }

    private void scanTicker(String ticker, ScannerConfig config) throws Exception {


        List<Bar> bars = new ArrayList<>();


        if (bars == null || bars.isEmpty()) {
            System.out.println(" Empty tickers, requesting IB data");
        }


        bars = marketDataClient.requestIbData(bars, ticker);

        if (bars == null || bars.isEmpty()) {
            System.out.println("No bar data available for {" + ticker  + "}, skipping");
            return;
        }

        double atrValue = atrTrend.calculate(bars);
        double lastClose = bars.get(bars.size() - 1).close();

        //LOGGER.log(Level.INFO, "Ticker={" } ADX={} VolumeRatio={}" + ticker adxValue, volumeStatus);

        List<Double> closePrices = bars.stream()
                .map(Bar::close)
                .toList();

        boolean anyUpperChannel = false;

        for (Map.Entry<MacdType, Macd> entry : macdCalculators.entrySet()) {
            Macd macdCalculator = entry.getValue();

            MacdResult macdResult = macdCalculator.macdCalculation(closePrices);
            List<Double> emaList = macdResult.getEmaList();
            if (emaList == null || emaList.isEmpty()) {
               // log.warn("Empty EMA list for {} ({})", ticker, macdType);
                continue;
            }

            double lastEma = emaList.get(emaList.size() - 1);
            boolean isUpperChannel = channelDetector.checkChannel(lastEma, atrValue, lastClose, config.getEmaSpikeThreshold());
            anyUpperChannel |= isUpperChannel;

         //   log.debug("Ticker={} MacdType={} UpperChannel={}", ticker, macdType, isUpperChannel);
        }

        if (anyUpperChannel) {
            // todo fix
            System.out.println("UPPER channel!!!!!!!!!!!!!!!!");
           // notification.sendNotification("UPPER Channel: " + ticker, config.alertRecipient());
        }
        //System.exit(0);
/*
        if (volumeStatus > config.volumeSpikeThreshold()) {
            log.info("{}Volume CHANGED ({}) for {}{}",
                    ansiColors.red(), volumeStatus, ticker, ansiColors.reset());
        }

 */
    }
}

