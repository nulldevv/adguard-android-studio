package ch.qos.logback.core.net.server;

public interface Client extends Runnable, java.io.Closeable {
    void close();
}
