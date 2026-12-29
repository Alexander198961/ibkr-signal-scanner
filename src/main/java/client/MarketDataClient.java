package client;
import color.Color;
import ibclient.EWrapperImpl;
import com.ib.client.EClientSocket;

import java.util.ArrayList;
import java.util.EnumMap;
import ibclient.IBSignalHandler;
import java.util.List;
import java.util.Optional;

import charts.TimeUnit;

import com.ib.client.Bar;
import com.ib.client.Contract;
import ibclient.USStockContract;
import ibclient.ibrequest.BarDataFetcher;

public class MarketDataClient {

    protected EWrapperImpl wrapper = new EWrapperImpl();
    protected EClientSocket m_client = wrapper.getClient();
    protected IBSignalHandler ibSignalHandler = new IBSignalHandler(wrapper);

    public void runSignalHandler(){
        ibSignalHandler.run();
        m_client = wrapper.getClient();
        assert m_client.isConnected();

    }

    public void stopSignalHandler() {
        ibSignalHandler.stop();
    }
    protected List<Bar> requestIbData(String ticker) throws Exception {
        final BarDataFetcher barDataFetcher = new BarDataFetcher(wrapper);
        Contract contract = new USStockContract(ticker);
        List<Bar> barList = barDataFetcher.addNewBars(contract, new TimeUnit("1 day", "2 D"));
        return barList;
    }

    public List<Bar> requestIbData(List<Bar> barList, String ticker) throws Exception {

        final BarDataFetcher barDataFetcher = new BarDataFetcher(wrapper);

        Contract contract = new USStockContract(ticker);

            System.out.println("data is not loaded!!!!!!!!!!");
            barList = barDataFetcher.addNewBars(contract, new TimeUnit("1 day", "90 D"));
            if(barList.size()>99){
                System.out.println("Delete barss!!!!!!1");
                int diff=barList.size() -100;
                for(int i=0;i<=diff;i++){
                    barList.remove(0);
                }
            }
            assert barList.size() < 100;
            assert barList.size() > 40;

            return barList;

    }



}
