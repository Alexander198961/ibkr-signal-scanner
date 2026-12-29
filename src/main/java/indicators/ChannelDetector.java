package indicators;

import color.Colors;
import scanner.ScannerConfig;

public class ChannelDetector {
    public double getHighEmaChanel() {
        return highEmaChanel;
    }

    public void setHighEmaChanel(double highEmaChanel) {
        this.highEmaChanel = highEmaChanel;
    }

    private double highEmaChanel;

    public double getLowEmaChanel() {
        return lowEmaChanel;
    }

    public void setLowEmaChanel(double lowEmaChanel) {
        this.lowEmaChanel = lowEmaChanel;
    }

    private double lowEmaChanel;

    public double getEma() {
        return ema;
    }

    public void setEma(double ema) {
        this.ema = ema;
    }

    private double ema;
    public boolean checkChannel(double ema, double attr, double currentValue,  double emaSpikeThreshold) {
        this.ema = ema;
        highEmaChanel = ema + emaSpikeThreshold * attr;
        lowEmaChanel = ema - emaSpikeThreshold * attr;
        if (highEmaChanel < currentValue) {
            System.out.println(Colors.ANSI_GREEN + " UPPER Channel SELL RIGHT NOW" + Colors.ANSI_RESET);
            return true;
        }
        else if( (currentValue<lowEmaChanel) || lowEmaChanel<currentValue && currentValue < ema){
            System.out.println(Colors.ANSI_RED+ " oversold area" + Colors.ANSI_RESET);
            return false;
        }
        return false;
    }

}
