package charts;

public class TimeUnit {
    private String barSizeSetting;
    private String duration;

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

    public String getDurationString() {
        return duration;
    }

    public void setDurationString(String durationString) {
        this.duration = durationString;
    }
}
