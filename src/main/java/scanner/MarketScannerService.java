package scanner;

import client.MarketDataClient;
import com.ib.client.Bar;
import color.Colors;
import indicators.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

import java.util.stream.Collectors;

public class MarketScannerService {


    private static final Logger LOGGER = Logger.getLogger(MarketScannerService.class.getName());
    private final MarketDataClient marketDataClient;
    private final AverageTrueRange averageTrueRange;
    private final ChannelDetector channelDetector;
    private final Map<MacdType, Macd> macdCalculators;


    public MarketScannerService(
            MarketDataClient marketDataClient,
            AverageTrueRange averageTrueRange,
            ChannelDetector channelDetector,
            Map<MacdType, Macd> macdCalculators
    ) {
        this.marketDataClient = Objects.requireNonNull(marketDataClient);
        this.averageTrueRange = Objects.requireNonNull(averageTrueRange);
        this.channelDetector = Objects.requireNonNull(channelDetector);
        this.macdCalculators = Objects.requireNonNull(macdCalculators);

    }

    public void scan(ScannerConfig config) {
        for (String ticker : config.tickers()) {
            try {
                scanTicker(ticker, config);
            } catch (Exception ex) {
                LOGGER.log(Level.FINEST, "Failed scanning ticker {}" + ticker + ex.getCause());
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

        List<Double> closePrices = bars.stream()
                .map(Bar::close)
                .collect(Collectors.toList());

        boolean anyUpperChannel = false;

        for (Map.Entry<MacdType, Macd> entry : macdCalculators.entrySet()) {
            Macd macdCalculator = entry.getValue();

            MacdResult macdResult = macdCalculator.macdCalculation(closePrices);
            List<Double> emaList = macdResult.getEmaList();
            if (emaList == null || emaList.isEmpty()) {
                continue;
            }

            double lastEma = emaList.get(emaList.size() - 1);
            ChannelSignal signal = channelDetector.checkChannel(lastEma, atrValue, lastClose, config.getEmaSpikeThreshold());
            if (signal == ChannelSignal.UPPER_BREAKOUT) {
                System.out.println(Colors.ANSI_GREEN + " UPPER Channel SELL RIGHT NOW" + Colors.ANSI_RESET);
                anyUpperChannel = true;
            } else if (signal == ChannelSignal.OVERSOLD) {
                System.out.println(Colors.ANSI_RED + " oversold area" + Colors.ANSI_RESET);
            }
        }

        if (anyUpperChannel) {
            System.out.println("ALERT: UPPER channel detected for " + ticker);
        }
    }
}

