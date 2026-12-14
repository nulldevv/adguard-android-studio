package ch.qos.logback.classic.selector;

public interface ContextSelector {
    ch.qos.logback.classic.LoggerContext detachLoggerContext(String text);

    java.util.List getContextNames();

    ch.qos.logback.classic.LoggerContext getDefaultLoggerContext();

    ch.qos.logback.classic.LoggerContext getLoggerContext();

    ch.qos.logback.classic.LoggerContext getLoggerContext(String text);
}
