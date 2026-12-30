package indicators;

public class ChannelDetector {

    public ChannelSignal checkChannel(double ema, double atr, double currentValue, double emaSpikeThreshold) {
        double highEmaChannel = ema + emaSpikeThreshold * atr;
        double lowEmaChannel = ema - emaSpikeThreshold * atr;

        if (highEmaChannel < currentValue) {
            return ChannelSignal.UPPER_BREAKOUT;
        } else if ((currentValue < lowEmaChannel) || (lowEmaChannel < currentValue && currentValue < ema)) {
            return ChannelSignal.OVERSOLD;
        }
        return ChannelSignal.NORMAL;
    }
}
