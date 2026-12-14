package ch.qos.logback.classic;

public class AsyncAppender extends ch.qos.logback.core.AsyncAppenderBase {
    boolean includeCallerData;

    public AsyncAppender() {
        super();
        this.includeCallerData = false;
    }

    public boolean isDiscardable(ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent) {
        ch.qos.logback.classic.Level level = iLoggingEvent.getLevel();
        int value = level.toInt();
        if (value > 20000) {
            return false;
        }
        return true;
    }

    public boolean isDiscardable(Object object) {
        ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent = (ch.qos.logback.classic.spi.ILoggingEvent) object;
        return this.isDiscardable(iLoggingEvent);
    }

    public boolean isIncludeCallerData() {
        return this.includeCallerData;
    }

    public void preprocess(ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent) {
        iLoggingEvent.prepareForDeferredProcessing();
        boolean flag = this.includeCallerData;
        if (!flag) {
            return;
        }
        iLoggingEvent.getCallerData();
    }

    public void preprocess(Object object) {
        ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent = (ch.qos.logback.classic.spi.ILoggingEvent) object;
        this.preprocess(iLoggingEvent);
    }

    public void setIncludeCallerData(boolean flag) {
        this.includeCallerData = flag;
    }
}
