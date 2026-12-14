package ch.qos.logback.classic.pattern;

public class LineOfCallerConverter extends ch.qos.logback.classic.pattern.ClassicConverter {
    public LineOfCallerConverter() {
        super();
    }

    public String convert(ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent) {
        StackTraceElement[] array = iLoggingEvent.getCallerData();
        if (array == null) {
            return "?";
        }
        int length = array.length;
        if (length <= 0) {
            return "?";
        }
        StackTraceElement stackTraceElement = array[0];
        int value = stackTraceElement.getLineNumber();
        return Integer.toString(value);
    }

    public String convert(Object object) {
        ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent = (ch.qos.logback.classic.spi.ILoggingEvent) object;
        return this.convert(iLoggingEvent);
    }
}
