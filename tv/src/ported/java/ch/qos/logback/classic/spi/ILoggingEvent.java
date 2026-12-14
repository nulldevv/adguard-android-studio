package ch.qos.logback.classic.spi;

public interface ILoggingEvent extends ch.qos.logback.core.spi.DeferredProcessingAware {
    Object[] getArgumentArray();

    StackTraceElement[] getCallerData();

    String getFormattedMessage();

    ch.qos.logback.classic.Level getLevel();

    ch.qos.logback.classic.spi.LoggerContextVO getLoggerContextVO();

    String getLoggerName();

    java.util.Map getMDCPropertyMap();

    r8.f getMarker();

    java.util.Map getMdc();

    String getMessage();

    String getThreadName();

    ch.qos.logback.classic.spi.IThrowableProxy getThrowableProxy();

    long getTimeStamp();

    boolean hasCallerData();

    void prepareForDeferredProcessing();
}
