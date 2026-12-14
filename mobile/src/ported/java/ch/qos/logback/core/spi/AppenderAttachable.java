package ch.qos.logback.core.spi;

public interface AppenderAttachable {
    void addAppender(ch.qos.logback.core.Appender appender);

    void detachAndStopAllAppenders();

    boolean detachAppender(ch.qos.logback.core.Appender appender);

    boolean detachAppender(String text);

    ch.qos.logback.core.Appender getAppender(String text);

    boolean isAttached(ch.qos.logback.core.Appender appender);

    java.util.Iterator iteratorForAppenders();
}
