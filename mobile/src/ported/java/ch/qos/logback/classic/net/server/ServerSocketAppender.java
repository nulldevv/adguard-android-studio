package ch.qos.logback.classic.net.server;

public class ServerSocketAppender extends ch.qos.logback.core.net.server.AbstractServerSocketAppender {
    private static final ch.qos.logback.core.spi.PreSerializationTransformer pst;
    private boolean includeCallerData;

    static {
        ch.qos.logback.classic.net.LoggingEventPreSerializationTransformer loggingEventPreSerializationTransformer = new ch.qos.logback.classic.net.LoggingEventPreSerializationTransformer();
        pst = loggingEventPreSerializationTransformer;
    }

    public ServerSocketAppender() {
        super();
    }

    public ch.qos.logback.core.spi.PreSerializationTransformer getPST() {
        return ch.qos.logback.classic.net.server.ServerSocketAppender.pst;
    }

    public boolean isIncludeCallerData() {
        return this.includeCallerData;
    }

    public void postProcessEvent(ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent) {
        boolean flag = this.isIncludeCallerData();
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
