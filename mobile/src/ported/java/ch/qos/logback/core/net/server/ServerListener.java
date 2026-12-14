package ch.qos.logback.core.net.server;

public interface ServerListener extends java.io.Closeable {
    ch.qos.logback.core.net.server.Client acceptClient();

    void close();
}
