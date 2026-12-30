package scanner;

import client.MarketDataClient;
import color.Colors;
import indicators.*;

import java.util.Map;
import java.util.List;
public class ScannerRunner {

    public static void main(String[] args) {

        ScannerConfig config = new ScannerConfig(
                List.of("SOXL"),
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

