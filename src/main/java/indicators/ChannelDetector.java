package indicators;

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
        System.out.println("highEmaChanel==" + highEmaChanel);
        if (highEmaChanel < currentValue) {

            System.out.println("\u001B[31m" + " UPPER Channel SELL RIGHT NOW" + "\u001B[0m");
            return true;
        }
        else if( (currentValue<lowEmaChanel) || lowEmaChanel<currentValue && currentValue < ema){
            System.out.println("\u001B[31m" + " oversold area" + "\u001B[0m");
            return false;
        }
        return false;
    }

}
