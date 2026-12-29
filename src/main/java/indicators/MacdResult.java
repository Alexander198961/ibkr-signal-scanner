package indicators;
import java.io.Serializable;
import java.util.List;

public class MacdResult implements Serializable {
    private static final long serialVersionUID = 99L;
    private double signalLine;
    private double macdLine;
    private String companyName;
    private String ticketName;

    private List<Double> macdList;
    private List<Double> signalLineList;
    private List<Double> emaList;
    private Double changeFromPrevClose;
    private List<Double> histogram;

    public MacdResult() {
    }


    public double getSignalLine() {
        return this.signalLine;
    }

    public void setSignalLine(double signalLine) {
        this.signalLine = signalLine;
    }

    public double getMacdLine() {
        return this.macdLine;
    }

    public void setMacdLine(double macdLine) {
        this.macdLine = macdLine;
    }

    public List<Double> getHistogram() {
        return this.histogram;
    }

    public void setHistogram(List<Double> histogram) {
        this.histogram = histogram;
    }

    public List<Double> getMacdList() {
        return this.macdList;
    }

    public void setMacdList(List<Double> macdList) {
        this.macdList = macdList;
    }

    public List<Double> getSignalLineList() {
        return this.signalLineList;
    }

    public void setSignalLineList(List<Double> signalLineList) {
        this.signalLineList = signalLineList;
    }

    public String getTicketName() {
        return this.ticketName;
    }

    public void setTicketName(String ticketName) {
        this.ticketName = ticketName;
    }

    public String getCompanyName() {
        return this.companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public int hashCode() {
        int result = 10;
        result = 4 * result + this.macdList.hashCode();
        result = 4 * result + this.signalLineList.hashCode();
        result = 4 * result + this.signalLineList.hashCode();
        result = 4 * result + (Double.hashCode(this.macdLine));
        result = 4 * result + (Double.hashCode(this.signalLine));
        return result;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        } else if (obj == null) {
            return false;
        } else if (this.getClass() != obj.getClass()) {
            return false;
        } else {
            MacdResult macdResult = (MacdResult)obj;
            return macdResult.getTicketName().equals(this.ticketName);
        }
    }


    public List<Double> getEmaList() {
        return this.emaList;
    }

    public void setEmaList(List<Double> emaList) {
        this.emaList = emaList;
    }
}

