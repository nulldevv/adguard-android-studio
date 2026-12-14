package ch.qos.logback.classic.pattern;

public class MethodOfCallerConverter extends ch.qos.logback.classic.pattern.ClassicConverter {
    public MethodOfCallerConverter() {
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
        return stackTraceElement.getMethodName();
    }

    public String convert(Object object) {
        ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent = (ch.qos.logback.classic.spi.ILoggingEvent) object;
        return this.convert(iLoggingEvent);
    }
}
