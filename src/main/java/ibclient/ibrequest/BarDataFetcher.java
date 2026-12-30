package ibclient.ibrequest;

import com.ib.client.Bar;
import com.ib.client.Contract;
import charts.TimeUnit;
import ibclient.EWrapperImpl;

import java.util.List;

public final class BarDataFetcher extends BarDataRequest {
    public BarDataFetcher(EWrapperImpl eWrapper) {
        this.wrapper = eWrapper;
    }

    public List<Bar> addNewBars(Contract contract, TimeUnit timeUnit) throws Exception {
        return requestHistoryData(contract, timeUnit);
    }
}
