package indicators;

import color.Colors;

public class ChannelDetector {
    private double highEmaChannel;
    private double lowEmaChannel;
    private double ema;

    public double getHighEmaChannel() {
        return highEmaChannel;
    }

    public void setHighEmaChannel(double highEmaChannel) {
        this.highEmaChannel = highEmaChannel;
    }

    public double getLowEmaChannel() {
        return lowEmaChannel;
    }

    public void setLowEmaChannel(double lowEmaChannel) {
        this.lowEmaChannel = lowEmaChannel;
    }

    public double getEma() {
        return ema;
    }

    public void setEma(double ema) {
        this.ema = ema;
    }

    public boolean checkChannel(double ema, double atr, double currentValue, double emaSpikeThreshold) {
        this.ema = ema;
        highEmaChannel = ema + emaSpikeThreshold * atr;
        lowEmaChannel = ema - emaSpikeThreshold * atr;
        if (highEmaChannel < currentValue) {
            System.out.println(Colors.ANSI_GREEN + " UPPER Channel SELL RIGHT NOW" + Colors.ANSI_RESET);
            return true;
        } else if ((currentValue < lowEmaChannel) || (lowEmaChannel < currentValue && currentValue < ema)) {
            System.out.println(Colors.ANSI_RED + " oversold area" + Colors.ANSI_RESET);
            return false;
        }
        return false;
    }
}
