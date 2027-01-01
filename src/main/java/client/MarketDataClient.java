package client;

import charts.TimeUnit;
import com.ib.client.Bar;
import com.ib.client.Contract;
import com.ib.client.EClientSocket;
import configuration.IbkrConfig;
import ibclient.EWrapperImpl;
import ibclient.IBSignalHandler;
import ibclient.USStockContract;
import ibclient.ibrequest.BarDataFetcher;

import java.util.List;

public class MarketDataClient {

    protected EWrapperImpl wrapper = new EWrapperImpl();
    protected EClientSocket m_client = wrapper.getClient();
    protected IBSignalHandler ibSignalHandler = new IBSignalHandler(wrapper);

    public void runSignalHandler(IbkrConfig ibkrConfig) {
        ibSignalHandler.setHost(ibkrConfig.host());
        ibSignalHandler.setPort(ibkrConfig.port());
        ibSignalHandler.run();
        m_client = wrapper.getClient();
        assert m_client.isConnected();

    }

    public void stopSignalHandler() {
        ibSignalHandler.stop();
    }


    public List<Bar> requestIbData(String ticker) throws Exception {
        final BarDataFetcher barDataFetcher = new BarDataFetcher(wrapper);
        Contract contract = new USStockContract(ticker);
        List<Bar> barList = barDataFetcher.addNewBars(contract, new TimeUnit("1 day", "90 D"));
        return barList;

    }


}
