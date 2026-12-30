package ibclient.ibrequest;

import com.ib.client.Contract;
import com.ib.client.EClientSocket;

public class RequestHistoricalData extends IbApiRequest {

    private final EClientSocket clientSocket;
    private int requestId = 1;
    private String durationString = "51 D";
    private String endDateTime = "";
    private String barSizeSetting = "1 day";
    private static final int WAIT = 4000;

    public RequestHistoricalData(EClientSocket clientSocket) {
        this.clientSocket = clientSocket;
    }

    public RequestHistoricalData(EClientSocket clientSocket, String durationString) {
        this.clientSocket = clientSocket;
        this.durationString = durationString;
    }

    public RequestHistoricalData(EClientSocket clientSocket, String durationString, String barSizeSetting) {
        this.clientSocket = clientSocket;
        this.durationString = durationString;
        this.barSizeSetting = barSizeSetting;
    }

    public RequestHistoricalData(EClientSocket clientSocket, String durationString, String barSizeSetting, String endDateTime) {
        this.clientSocket = clientSocket;
        this.durationString = durationString;
        this.barSizeSetting = barSizeSetting;
        this.endDateTime = endDateTime;
    }

    public void setPeriod(String durationString) {
        this.durationString = durationString;
    }

    @Override
    public void requestData(Contract contract) throws Exception {
        requestId++;
        clientSocket.reqHistoricalData(1000 + requestId, contract, endDateTime, durationString, barSizeSetting, "TRADES", 1, 1, false, null);
        waitForIbResponse(WAIT);
    }
}