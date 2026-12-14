package ch.qos.logback.classic.spi;

public class LoggerContextAwareBase extends ch.qos.logback.core.spi.ContextAwareBase implements ch.qos.logback.classic.spi.LoggerContextAware {
    public LoggerContextAwareBase() {
        super();
    }

    public ch.qos.logback.classic.LoggerContext getLoggerContext() {
        ch.qos.logback.core.Context context2 = this.context;
        return (ch.qos.logback.classic.LoggerContext) context2;
    }

    public void setContext(ch.qos.logback.core.Context context) {
        boolean flag = context instanceof ch.qos.logback.classic.LoggerContext;
        if (flag) {
            super.setContext(context);
            return;
        }
        if (context != null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("LoggerContextAwareBase only accepts contexts of type c.l.classic.LoggerContext");
            throw illegalArgumentException;
        }
        super.setContext(context);
    }

    public void setLoggerContext(ch.qos.logback.classic.LoggerContext loggerContext) {
        super.setContext((ch.qos.logback.core.Context) loggerContext);
    }
}
