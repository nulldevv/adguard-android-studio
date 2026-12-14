package ch.qos.logback.classic.pattern;

public class MessageConverter extends ch.qos.logback.classic.pattern.ClassicConverter {
    public MessageConverter() {
        super();
    }

    public String convert(ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent) {
        return iLoggingEvent.getFormattedMessage();
    }

    public String convert(Object object) {
        ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent = (ch.qos.logback.classic.spi.ILoggingEvent) object;
        return this.convert(iLoggingEvent);
    }
}
