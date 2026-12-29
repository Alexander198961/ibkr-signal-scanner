package ibclient.ibrequest;

import com.ib.client.Bar;
import com.ib.client.Contract;
import charts.TimeUnit;

import ibclient.EWrapperImpl;

import java.util.List;

public abstract class BarDataRequest {
    protected EWrapperImpl wrapper;
    protected List<Bar> requestHistoryData(Contract contract, TimeUnit timeUnit) throws Exception {
        IbApiRequest ibApiRequest = new RequestHistoricalData(wrapper.getClient(), timeUnit.getDurationString() ,timeUnit.getBarSizeSetting());
        ibApiRequest.requestData(contract);
        return wrapper.getListBars();
    }
}
