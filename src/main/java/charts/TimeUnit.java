package charts;

public class TimeUnit {
    public TimeUnit(String barSizeSetting, String duration) {
        this.barSizeSetting = barSizeSetting;
        this.duration = duration;
    }

    public String getBarSizeSetting() {
        return barSizeSetting;
    }

    public void setBarSizeSetting(String barSizeSetting) {
        this.barSizeSetting = barSizeSetting;
    }

    String barSizeSetting;

    public String getDurationString() {
        return duration;
    }

    public void setDurationString(String durationString) {
        this.duration = durationString;
    }

    String duration;
}
