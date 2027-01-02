package scanner;

import client.MarketDataClient;
import configuration.ConfigResolver;
import configuration.IbkrConfig;
import configuration.ThresholdConfig;
import indicators.*;

import java.util.Arrays;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;
public class ScannerRunner {

    public static void main(String[] args) {

        List<String> tickers;
        if (args != null && args.length > 0) {
            tickers = Arrays.stream(args)
                    .flatMap(arg -> Arrays.stream(arg.split(",")))
                    .map(String::trim)
                    .filter(t -> !t.isEmpty())
                    .collect(Collectors.toList());
            if (tickers.isEmpty()) {
                tickers = List.of("FTNT");
            }
        } else {
            tickers = List.of("FTNT");
        }
        ConfigResolver resolver = ConfigResolver.fromClasspath("/application.properties");
        ThresholdConfig thresholdConfig = ThresholdConfig.load(resolver);
        IbkrConfig ibkrConfig = IbkrConfig.load(resolver);
        ;
        ScannerConfig config = new ScannerConfig(
                tickers,
                thresholdConfig.emaSpikeThreshold()
        );

        Map<MacdType, Macd> macdCalculators = Map.of(
                MacdType.longTerm, new MacdCalculatorImpl(thresholdConfig.macdFast(), thresholdConfig.macdSlow(), thresholdConfig.macdSignal()));


        MarketDataClient ibClient = new MarketDataClient();
        ibClient.runSignalHandler( ibkrConfig);
        // wraps resetBar() & requestIbData()
        MarketScannerService service = new MarketScannerService(
                ibClient,
                new AtrChannel(),
                new ChannelDetector(),
                macdCalculators
        );
        try {
            service.scan(config);
        } finally {
            ibClient.stopSignalHandler();
        }
    }
}

