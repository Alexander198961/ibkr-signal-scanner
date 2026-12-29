package ibclient.ibrequest;

import com.ib.client.Bar;
import com.ib.client.Contract;
import charts.TimeUnit;
import ibclient.EWrapperImpl;

import java.util.List;
import java.util.Optional;

public final class BarDataFetcher extends BarDataRequest {
    public BarDataFetcher(EWrapperImpl eWrapper) {
        this.wrapper = eWrapper;
    }

    public List<Bar> addNewBars(Contract contract, TimeUnit timeUnit, List<Bar> lastBarList) throws Exception {
        List<Bar> bars = requestHistoryData(contract, timeUnit);
        return bars;
    }

    public List<Bar> addNewBars(Contract contract, TimeUnit timeUnit) throws Exception {
        List<Bar> bars = requestHistoryData(contract, timeUnit);
        return bars;
    }

    private Bar getLastBar(List<Bar> list) {
        return list.isEmpty() ? null : Optional.of(list.get(list.size() - 1)).get();
    }
}
