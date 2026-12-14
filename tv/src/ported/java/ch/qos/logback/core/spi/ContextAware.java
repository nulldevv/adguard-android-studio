package ch.qos.logback.core.spi;

public interface ContextAware {
    void addError(String text);

    void addError(String text, Throwable throwable);

    void addInfo(String text);

    void addInfo(String text, Throwable throwable);

    void addStatus(ch.qos.logback.core.status.Status status);

    void addWarn(String text);

    void addWarn(String text, Throwable throwable);

    ch.qos.logback.core.Context getContext();

    void setContext(ch.qos.logback.core.Context context);
}
