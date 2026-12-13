package ch.qos.logback.core.net;

import androidx.core.location.LocationRequestCompat;
import java.net.InetAddress;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.net.SocketFactory;

/* JADX INFO: loaded from: classes.dex */
public class SocketConnectorBase implements SocketConnector {
    private final InetAddress address;
    private final Condition connectCondition;
    private DelayStrategy delayStrategy;
    private SocketConnector.ExceptionHandler exceptionHandler;
    private final Lock lock;
    private final int port;
    private Socket socket;
    private SocketFactory socketFactory;

    public static class ConsoleExceptionHandler implements SocketConnector.ExceptionHandler {
        private ConsoleExceptionHandler() {
        }

        @Override // ch.qos.logback.core.net.SocketConnector.ExceptionHandler
        public void connectionFailed(SocketConnector socketConnector, Exception exc) {
            System.out.println(exc);
        }
    }

    public interface DelayStrategy {
        int nextDelay();
    }

    public static class FixedDelay implements DelayStrategy {
        private int nextDelay;
        private final int retryDelay;

        public FixedDelay(int i9, int i10) {
            this.nextDelay = i9;
            this.retryDelay = i10;
        }

        @Override // ch.qos.logback.core.net.SocketConnectorBase.DelayStrategy
        public int nextDelay() {
            int i9 = this.nextDelay;
            this.nextDelay = this.retryDelay;
            return i9;
        }
    }

    public SocketConnectorBase(InetAddress inetAddress, int i9, int i10, int i11) {
        this(inetAddress, i9, new FixedDelay(i10, i11));
    }

    private void signalConnected() {
        this.lock.lock();
        try {
            this.connectCondition.signalAll();
        } finally {
            this.lock.unlock();
        }
    }

    public Socket awaitConnection() {
        return awaitConnection(LocationRequestCompat.PASSIVE_INTERVAL);
    }

    public void run() {
        if (this.socket != null) {
            throw new IllegalStateException("connector cannot be reused");
        }
        if (this.exceptionHandler == null) {
            this.exceptionHandler = new ConsoleExceptionHandler();
        }
        if (this.socketFactory == null) {
            this.socketFactory = SocketFactory.getDefault();
        }
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Thread.sleep(this.delayStrategy.nextDelay());
                try {
                    this.socket = this.socketFactory.createSocket(this.address, this.port);
                    signalConnected();
                    return;
                } catch (Exception e9) {
                    this.exceptionHandler.connectionFailed(this, e9);
                }
            } catch (InterruptedException e10) {
                this.exceptionHandler.connectionFailed(this, e10);
                return;
            }
        }
    }

    @Override // ch.qos.logback.core.net.SocketConnector
    public void setExceptionHandler(SocketConnector.ExceptionHandler exceptionHandler) {
        this.exceptionHandler = exceptionHandler;
    }

    @Override // ch.qos.logback.core.net.SocketConnector
    public void setSocketFactory(SocketFactory socketFactory) {
        this.socketFactory = socketFactory;
    }

    public SocketConnectorBase(InetAddress inetAddress, int i9, DelayStrategy delayStrategy) {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.connectCondition = reentrantLock.newCondition();
        this.address = inetAddress;
        this.port = i9;
        this.delayStrategy = delayStrategy;
    }

    public Socket awaitConnection(long j9) {
        Socket socket;
        this.lock.lock();
        boolean z9 = false;
        while (true) {
            try {
                socket = this.socket;
                if (socket != null || z9) {
                    break;
                }
                z9 = !this.connectCondition.await(j9, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                this.lock.unlock();
                throw th;
            }
        }
        this.lock.unlock();
        return socket;
    }

    @Override // java.util.concurrent.Callable
    public Socket call() {
        return null;
    }
}
