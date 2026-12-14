package ch.qos.logback.classic.pattern;

public class ContextNameConverter extends ch.qos.logback.classic.pattern.ClassicConverter {
    public ContextNameConverter() {
        super();
    }

    public String convert(ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent) {
        ch.qos.logback.classic.spi.LoggerContextVO loggerContextVO = iLoggingEvent.getLoggerContextVO();
        return loggerContextVO.getName();
    }

    public String convert(Object object) {
        ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent = (ch.qos.logback.classic.spi.ILoggingEvent) object;
        return this.convert(iLoggingEvent);
    }
}
