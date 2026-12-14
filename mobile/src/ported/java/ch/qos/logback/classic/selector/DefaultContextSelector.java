package ch.qos.logback.classic.selector;

public class DefaultContextSelector implements ch.qos.logback.classic.selector.ContextSelector {
    private ch.qos.logback.classic.LoggerContext defaultLoggerContext;

    public DefaultContextSelector(ch.qos.logback.classic.LoggerContext loggerContext) {
        this.defaultLoggerContext = loggerContext;
    }

    public ch.qos.logback.classic.LoggerContext detachLoggerContext(String text) {
        return this.defaultLoggerContext;
    }

    public java.util.List getContextNames() {
        ch.qos.logback.classic.LoggerContext loggerContext = this.defaultLoggerContext;
        String text = ((ch.qos.logback.core.ContextBase) loggerContext).getName();
        String[] array = new String[] {text};
        return java.util.Arrays.asList((Object[]) array);
    }

    public ch.qos.logback.classic.LoggerContext getDefaultLoggerContext() {
        return this.defaultLoggerContext;
    }

    public ch.qos.logback.classic.LoggerContext getLoggerContext() {
        return this.getDefaultLoggerContext();
    }

    public ch.qos.logback.classic.LoggerContext getLoggerContext(String text) {
        ch.qos.logback.classic.LoggerContext loggerContext = this.defaultLoggerContext;
        String text2 = ((ch.qos.logback.core.ContextBase) loggerContext).getName();
        boolean flag = text2.equals((Object) text);
        if (!flag) {
            return null;
        }
        return this.defaultLoggerContext;
    }
}
