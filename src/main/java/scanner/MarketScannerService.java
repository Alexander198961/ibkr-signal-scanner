package scanner;

import client.MarketDataClient;
import color.Colors;
import com.ib.client.Bar;
import indicators.AverageTrueRange;
import indicators.ChannelDetector;
import indicators.ChannelSignal;
import indicators.Macd;
import indicators.MacdResult;

import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class MarketScannerService {

    private static final Logger LOGGER = Logger.getLogger(MarketScannerService.class.getName());
    private final MarketDataClient marketDataClient;
    private final AverageTrueRange averageTrueRange;
    private final ChannelDetector channelDetector;
    private final Macd macdCalculator;

    public MarketScannerService(
            MarketDataClient marketDataClient,
            AverageTrueRange averageTrueRange,
            ChannelDetector channelDetector,
            Macd macdCalculator
    ) {
        this.marketDataClient = Objects.requireNonNull(marketDataClient, "marketDataClient");
        this.averageTrueRange = Objects.requireNonNull(averageTrueRange, "averageTrueRange");
        this.channelDetector = Objects.requireNonNull(channelDetector, "channelDetector");
        this.macdCalculator = Objects.requireNonNull(macdCalculator, "macdCalculator");
    }

    public void scan(ScannerConfig config) {
        for (String ticker : config.tickers()) {
            try {
                LOGGER.info("ticker " + ticker);
                scanTicker(ticker, config);
            } catch (Exception ex) {
                LOGGER.log(Level.WARNING, "Failed scanning ticker " + ticker, ex);
            }
            System.out.println("===============================================");
        }
    }

    private void scanTicker(String ticker, ScannerConfig config) throws Exception {
        System.out.println("Scanning ticker: " + ticker);

        List<Bar> bars = marketDataClient.requestIbData(ticker);

        if (bars == null || bars.isEmpty()) {
            System.out.println("No bar data available for [" + ticker + "], skipping");
            return;
        }

        double atrValue = averageTrueRange.calculate(bars);
        double lastClose = bars.get(bars.size() - 1).close();
        double spikeThreshold = config.getEmaSpikeThreshold();

        List<Double> closePrices = bars.stream()
                .map(Bar::close)
                .collect(Collectors.toList());

        MacdResult macdResult = macdCalculator.macdCalculation(closePrices);
        List<Double> emaList = macdResult.getEmaList();
        if (emaList == null || emaList.isEmpty()) {
            return;
        }

        double lastEma = emaList.get(emaList.size() - 1);
        ChannelSignal signal = channelDetector.checkChannel(lastEma, atrValue, lastClose, spikeThreshold);

        if (signal == ChannelSignal.UPPER_BREAKOUT) {
            System.out.printf(
                    "%s[%s] UPPER_BREAKOUT | close=%.2f | ema=%.2f | atr=%.2f | spike=%.2f%s%n",
                    Colors.ANSI_GREEN, ticker, lastClose, lastEma, atrValue, spikeThreshold, Colors.ANSI_RESET
            );
        } else if (signal == ChannelSignal.OVERSOLD) {
            System.out.printf(
                    "%s[%s] OVERSOLD | close=%.2f | ema=%.2f | atr=%.2f | spike=%.2f%s%n",
                    Colors.ANSI_RED, ticker, lastClose, lastEma, atrValue, spikeThreshold, Colors.ANSI_RESET
            );
        }
    }
}