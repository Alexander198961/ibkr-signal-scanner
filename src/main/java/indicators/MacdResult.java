package indicators;
import java.io.Serializable;
import java.util.List;

public class MacdResult implements Serializable {
    private static final long serialVersionUID = 99L;
    private double signalLine;
    private double macdLine;


    private List<Double> macdList;
    private List<Double> signalLineList;
    private List<Double> emaList;

    public MacdResult() {
    }


    public void setSignalLine(double signalLine) {
        this.signalLine = signalLine;
    }

    public void setMacdLine(double macdLine) {
        this.macdLine = macdLine;
    }

    public void setHistogram(List<Double> histogram) {
    }

    public void setMacdList(List<Double> macdList) {
        this.macdList = macdList;
    }

    public void setSignalLineList(List<Double> signalLineList) {
        this.signalLineList = signalLineList;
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
            if(macdResult.macdLine == this.macdLine &&  this.signalLine == macdResult.signalLine ){
                return true;
            }
            else {
                return false;
            }
           
        }
    }


    public List<Double> getEmaList() {
        return this.emaList;
    }

    public void setEmaList(List<Double> emaList) {
        this.emaList = emaList;
    }
}

