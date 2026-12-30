package indicators;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class ChannelDetectorTest {

    private ChannelDetector channelDetector;

    @BeforeEach
    void setUp() {
        channelDetector = new ChannelDetector();
    }

    @Test
    void testUpperBreakout() {
        double ema = 100.0;
        double atr = 2.0;
        double threshold = 1.5;
        // highEmaChannel = 100 + 1.5 * 2 = 103.0
        double currentValue = 104.0; // greater than highEmaChannel

        boolean signal = channelDetector.checkChannel(ema, atr, currentValue, threshold);
        assertTrue(signal);
    }

    @Test
    void testOversoldBelowLowChannel() {
        double ema = 100.0;
        double atr = 2.0;
        double threshold = 1.5;
        // lowEmaChannel = 100 - 1.5 * 2 = 97.0
        double currentValue = 96.0; // less than lowEmaChannel

        boolean signal = channelDetector.checkChannel(ema, atr, currentValue, threshold);
        assertFalse(signal);
    }

    @Test
    void testOversoldBetweenLowChannelAndEma() {
        double ema = 100.0;
        double atr = 2.0;
        double threshold = 1.5;
        // lowEmaChannel = 97.0, ema = 100.0
        double currentValue = 98.5; // between lowEmaChannel and ema

        boolean signal = channelDetector.checkChannel(ema, atr, currentValue, threshold);
        assertFalse(signal);
    }

    @Test
    void testNormalSignal() {
        double ema = 100.0;
        double atr = 2.0;
        double threshold = 1.5;
        // highEmaChannel = 103.0, lowEmaChannel = 97.0, ema = 100.0
        double currentValue = 101.5; // between ema and highEmaChannel

        boolean signal = channelDetector.checkChannel(ema, atr, currentValue, threshold);
        assertFalse(signal);
    }
}
