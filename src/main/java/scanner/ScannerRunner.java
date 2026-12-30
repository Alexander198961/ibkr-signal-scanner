package scanner;

import client.MarketDataClient;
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

        ScannerConfig config = new ScannerConfig(
                tickers,
                1.5
        );

        Map<MacdType, Macd> macdCalculators = Map.of(
                MacdType.longTerm, new MacdCalculatorImpl(12, 26, 9));


        MarketDataClient ibClient = new MarketDataClient();
        ibClient.runSignalHandler();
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

