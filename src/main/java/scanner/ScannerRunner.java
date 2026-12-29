package scanner;

import client.MarketDataClient;
import color.Colors;
import indicators.*;

import java.util.Map;
import java.util.List;
public class ScannerRunner {

    public static void main(String[] args) {
        String recipient = System.getenv().getOrDefault("ALERT_EMAIL", "alerts@example.com");

        ScannerConfig config = new ScannerConfig(
                List.of("NFE"),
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
                new Volume(),
                new ChannelDetector(),
                new AdxTrendImpl(),
                macdCalculators,
                new Colors()
        );
        try {
            service.scan(config);
        } finally {
            ibClient.stopSignalHandler();
        }
    }
}

