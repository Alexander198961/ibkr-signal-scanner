package ibclient;

import com.ib.client.EClientSocket;
import com.ib.client.EReader;
import com.ib.client.EReaderSignal;
import configuration.IbkrConfig;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.Logger;

public class IBSignalHandler implements Runnable {
    public IBSignalHandler(EWrapperImpl wrapper) {
        this.wrapper = wrapper;
    }


    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    private String host;

    public int getPort() {
        return port;
    }

    public void setPort(int port) {
        this.port = port;
    }

    private int port;

    private static final Logger LOGGER = Logger.getLogger(IBSignalHandler.class.getName());
    EClientSocket m_client;
    private EWrapperImpl wrapper;
    private AtomicBoolean running = new AtomicBoolean(true);
    private Thread signalThread;


    public void stop() {
        running.set(false);
        if (m_client.isConnected()) {
            m_client.eDisconnect();
        }
        if (signalThread != null) {
            signalThread.interrupt();
        }
    }




    @Override
    public void run() {
        System.out.println("Started");
        m_client = wrapper.getClient();
        final EReaderSignal m_signal = wrapper.getSignal();
        m_client.eConnect(host, port, 0);
        assert m_client.isConnected();
        final EReader reader = new EReader(m_client, m_signal);
        reader.start();

        signalThread = new Thread(() -> {
            while (running.get() && m_client.isConnected()) {
                m_signal.waitForSignal();
                try {
                    reader.processMsgs();
                } catch (IOException e) {
                    LOGGER.log(Level.SEVERE, "IBKR signal processing failed", e);
                    running.set(false);
                    break;
                }
            }
        }, "ibkr-signal-handler");
        signalThread.setDaemon(true);
        signalThread.start();
        m_client.reqMarketDataType(4);
    }
}
