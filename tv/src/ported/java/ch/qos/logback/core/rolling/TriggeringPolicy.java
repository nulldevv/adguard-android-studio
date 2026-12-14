package ch.qos.logback.core.rolling;

public interface TriggeringPolicy extends ch.qos.logback.core.spi.LifeCycle {
    boolean isTriggeringEvent(java.io.File file, Object object);
}
