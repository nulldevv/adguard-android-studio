package ch.qos.logback.core;

public interface Appender extends ch.qos.logback.core.spi.LifeCycle, ch.qos.logback.core.spi.ContextAware, ch.qos.logback.core.spi.FilterAttachable {
    void doAppend(Object object);

    String getName();

    void setName(String text);
}
