package ch.qos.logback.classic.spi;

public class LoggerRemoteView implements java.io.Serializable {
    static final boolean $assertionsDisabled = false;
    private static final long serialVersionUID = 5028223666108713696L;
    final ch.qos.logback.classic.spi.LoggerContextVO loggerContextView;
    final String name;

    static {

    }

    public LoggerRemoteView(String text, ch.qos.logback.classic.LoggerContext loggerContext) {
        this.name = text;
        ch.qos.logback.classic.spi.LoggerContextVO loggerContextVO = loggerContext.getLoggerContextRemoteView();
        this.loggerContextView = loggerContextVO;
    }

    public ch.qos.logback.classic.spi.LoggerContextVO getLoggerContextView() {
        return this.loggerContextView;
    }

    public String getName() {
        return this.name;
    }
}
