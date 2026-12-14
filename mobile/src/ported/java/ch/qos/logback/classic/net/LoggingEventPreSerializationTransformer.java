package ch.qos.logback.classic.net;

public class LoggingEventPreSerializationTransformer implements ch.qos.logback.core.spi.PreSerializationTransformer {
    public LoggingEventPreSerializationTransformer() {}

    public java.io.Serializable transform(ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent) {
        if (iLoggingEvent != null) {
            boolean flag = iLoggingEvent instanceof ch.qos.logback.classic.spi.LoggingEvent;
            if (!flag) {
                boolean flag2 = iLoggingEvent instanceof ch.qos.logback.classic.spi.LoggingEventVO;
                if (!flag2) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unsupported type ");
                    Class type = iLoggingEvent.getClass();
                    String text = type.getName();
                    stringBuilder.append(text);
                    String text2 = stringBuilder.toString();
                    IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
                    throw illegalArgumentException;
                }
                ch.qos.logback.classic.spi.LoggingEventVO loggingEventVO = (ch.qos.logback.classic.spi.LoggingEventVO) iLoggingEvent;
                return loggingEventVO;
            }
            ch.qos.logback.classic.spi.LoggingEventVO loggingEventVO2 = ch.qos.logback.classic.spi.LoggingEventVO.build(iLoggingEvent);
            return loggingEventVO2;
        }
        return null;
    }

    public java.io.Serializable transform(Object object) {
        ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent = (ch.qos.logback.classic.spi.ILoggingEvent) object;
        return this.transform(iLoggingEvent);
    }
}
