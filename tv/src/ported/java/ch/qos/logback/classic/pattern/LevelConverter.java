package ch.qos.logback.classic.pattern;

public class LevelConverter extends ch.qos.logback.classic.pattern.ClassicConverter {
    public LevelConverter() {
        super();
    }

    public String convert(ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent) {
        ch.qos.logback.classic.Level level = iLoggingEvent.getLevel();
        return level.toString();
    }

    public String convert(Object object) {
        ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent = (ch.qos.logback.classic.spi.ILoggingEvent) object;
        return this.convert(iLoggingEvent);
    }
}
