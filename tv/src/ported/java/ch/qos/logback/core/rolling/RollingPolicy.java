package ch.qos.logback.core.rolling;

public interface RollingPolicy extends ch.qos.logback.core.spi.LifeCycle {
    String getActiveFileName();

    ch.qos.logback.core.rolling.helper.CompressionMode getCompressionMode();

    void rollover();

    void setParent(ch.qos.logback.core.FileAppender fileAppender);
}
