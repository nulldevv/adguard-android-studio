package ch.qos.logback.classic.pattern;

public class ExtendedThrowableProxyConverter extends ch.qos.logback.classic.pattern.ThrowableProxyConverter {
    public ExtendedThrowableProxyConverter() {
        super();
    }

    public void extraData(StringBuilder stringBuilder, ch.qos.logback.classic.spi.StackTraceElementProxy stackTraceElementProxy) {
        ch.qos.logback.classic.spi.ThrowableProxyUtil.subjoinPackagingData(stringBuilder, stackTraceElementProxy);
    }

    public void prepareLoggingEvent(ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent) {

    }
}
