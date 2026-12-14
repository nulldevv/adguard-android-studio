package ch.qos.logback.core.net;

public interface SocketConnector extends java.util.concurrent.Callable {
    java.net.Socket call();

    void setExceptionHandler(ch.qos.logback.core.net.SocketConnector$ExceptionHandler exceptionHandler);

    void setSocketFactory(javax.net.SocketFactory socketFactory);
}
