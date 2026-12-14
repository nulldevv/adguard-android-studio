package ch.qos.logback.core.net.server;

public interface ServerRunner extends ch.qos.logback.core.spi.ContextAware, Runnable {
    void accept(ch.qos.logback.core.net.server.ClientVisitor clientVisitor);

    boolean isRunning();

    void stop();
}
