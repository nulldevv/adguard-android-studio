package ch.qos.logback.classic.pattern;

public class NopThrowableInformationConverter extends ch.qos.logback.classic.pattern.ThrowableHandlingConverter {
    public NopThrowableInformationConverter() {
        super();
    }

    public String convert(ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent) {
        return "";
    }

    public String convert(Object object) {
        ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent = (ch.qos.logback.classic.spi.ILoggingEvent) object;
        return this.convert(iLoggingEvent);
    }
}
