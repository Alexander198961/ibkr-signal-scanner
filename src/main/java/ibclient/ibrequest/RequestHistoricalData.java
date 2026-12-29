package ibclient.ibrequest;

import com.ib.client.Contract;
import com.ib.client.EClientSocket;


public class RequestHistoricalData extends IbApiRequest {

    public RequestHistoricalData(EClientSocket m_client) {
        this.m_client = m_client;
    }
    private int requestId = 1;
    public RequestHistoricalData(EClientSocket m_client, String durationString) {
        this.m_client = m_client;
        this.durationString = durationString;
    }

    public RequestHistoricalData(EClientSocket m_client, String durationString, String barSizeSetting) {
        this.m_client = m_client;
        this.durationString = durationString;
        this.barSizeSetting = barSizeSetting;
    }

    public RequestHistoricalData(EClientSocket m_client, String durationString, String barSizeSetting, String endDateTime) {
        this.m_client = m_client;
        this.durationString = durationString;
        this.barSizeSetting = barSizeSetting;
        this.endDateTime = endDateTime;
    }

    public void setPeriod(String durationString) {
        this.durationString = durationString;
    }
    private String durationString = "51 D";
    private String endDateTime = "";
    private String barSizeSetting = "1 day";
    private EClientSocket m_client;
    private final int WAIT = 4000;

    @Override
    public void requestData(Contract contract) throws Exception {
        requestId++;
        m_client.reqHistoricalData(1000 + requestId, contract, endDateTime, durationString, barSizeSetting, "TRADES", 1, 1, false, null);
        waitForIbResponse(WAIT);
    }
}