package ch.qos.logback.classic.pattern;

public class LoggerConverter extends ch.qos.logback.classic.pattern.NamedConverter {
    public LoggerConverter() {
        super();
    }

    public String getFullyQualifiedName(ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent) {
        return iLoggingEvent.getLoggerName();
    }
}
