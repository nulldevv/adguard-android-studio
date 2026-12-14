package ch.qos.logback.classic.pattern;

public class ClassOfCallerConverter extends ch.qos.logback.classic.pattern.NamedConverter {
    public ClassOfCallerConverter() {
        super();
    }

    public String getFullyQualifiedName(ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent) {
        StackTraceElement[] array = iLoggingEvent.getCallerData();
        if (array == null) {
            return "?";
        }
        int length = array.length;
        if (length <= 0) {
            return "?";
        }
        StackTraceElement stackTraceElement = array[0];
        return stackTraceElement.getClassName();
    }
}
