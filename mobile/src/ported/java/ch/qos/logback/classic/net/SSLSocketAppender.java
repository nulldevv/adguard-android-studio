package ch.qos.logback.classic.net;

public class SSLSocketAppender extends ch.qos.logback.core.net.AbstractSSLSocketAppender {
    private boolean includeCallerData;
    private final ch.qos.logback.core.spi.PreSerializationTransformer pst;

    public SSLSocketAppender() {
        super();
        ch.qos.logback.classic.net.LoggingEventPreSerializationTransformer loggingEventPreSerializationTransformer = new ch.qos.logback.classic.net.LoggingEventPreSerializationTransformer();
        this.pst = loggingEventPreSerializationTransformer;
    }

    public ch.qos.logback.core.spi.PreSerializationTransformer getPST() {
        return this.pst;
    }

    public void postProcessEvent(ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent) {
        boolean flag = this.includeCallerData;
        if (!flag) {
            return;
        }
        iLoggingEvent.getCallerData();
    }

    public void postProcessEvent(Object object) {
        ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent = (ch.qos.logback.classic.spi.ILoggingEvent) object;
        this.postProcessEvent(iLoggingEvent);
    }

    public void setIncludeCallerData(boolean flag) {
        this.includeCallerData = flag;
    }
}
