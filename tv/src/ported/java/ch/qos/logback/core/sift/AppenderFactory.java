package ch.qos.logback.core.sift;

public interface AppenderFactory {
    ch.qos.logback.core.Appender buildAppender(ch.qos.logback.core.Context context, String text);
}
