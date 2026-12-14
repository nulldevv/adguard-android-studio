package ch.qos.logback.classic.pattern;

public class ThreadConverter extends ch.qos.logback.classic.pattern.ClassicConverter {
    public ThreadConverter() {
        super();
    }

    public String convert(ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent) {
        return iLoggingEvent.getThreadName();
    }

    public String convert(Object object) {
        ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent = (ch.qos.logback.classic.spi.ILoggingEvent) object;
        return this.convert(iLoggingEvent);
    }
}
