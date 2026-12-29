package ibclient.ibrequest;



import com.ib.client.Contract;

public abstract class IbApiRequest {
    public abstract void requestData(Contract contract) throws Exception;

    protected void waitForIbResponse(int wait) throws Exception {
        Thread.sleep(wait);
    }

}
