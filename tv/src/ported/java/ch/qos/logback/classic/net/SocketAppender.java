package ch.qos.logback.classic.net;

public class SocketAppender extends ch.qos.logback.core.net.AbstractSocketAppender {
    private static final ch.qos.logback.core.spi.PreSerializationTransformer pst;
    private boolean includeCallerData;

    static {
        ch.qos.logback.classic.net.LoggingEventPreSerializationTransformer loggingEventPreSerializationTransformer = new ch.qos.logback.classic.net.LoggingEventPreSerializationTransformer();
        pst = loggingEventPreSerializationTransformer;
    }

    public SocketAppender() {
        super();
        this.includeCallerData = false;
    }

    public ch.qos.logback.core.spi.PreSerializationTransformer getPST() {
        return ch.qos.logback.classic.net.SocketAppender.pst;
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
