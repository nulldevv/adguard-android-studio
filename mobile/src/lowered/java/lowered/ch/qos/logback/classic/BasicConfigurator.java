package lowered.ch.qos.logback.classic;

/** ch.qos.logback.classic.BasicConfigurator */
public final class BasicConfigurator {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        return;
    }

    /** configure(Lch/qos/logback/classic/LoggerContext;)V */
    public static void configure(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "Setting up default configuration.";
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
        o0 = api.ch.qos.logback.core.ConsoleAppender.$allocate();
        ((api.ch.qos.logback.core.ConsoleAppender) o0).$init();
        ((api.ch.qos.logback.core.spi.ContextAwareBase) o0).setContext(arg1);
        o1 = "console";
        ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) o0).setName(o1);
        o1 = api.ch.qos.logback.core.encoder.LayoutWrappingEncoder.$allocate();
        ((api.ch.qos.logback.core.encoder.LayoutWrappingEncoder) o1).$init();
        ((api.ch.qos.logback.core.spi.ContextAwareBase) o1).setContext(arg1);
        o2 = api.ch.qos.logback.classic.layout.TTLLLayout.$allocate();
        ((api.ch.qos.logback.classic.layout.TTLLLayout) o2).$init();
        ((api.ch.qos.logback.core.LayoutBase) o2).setContext(arg1);
        ((api.ch.qos.logback.classic.layout.TTLLLayout) o2).start();
        ((api.ch.qos.logback.core.encoder.LayoutWrappingEncoder) o1).setLayout(o2);
        ((api.ch.qos.logback.core.OutputStreamAppender) o0).setEncoder(o1);
        ((api.ch.qos.logback.core.ConsoleAppender) o0).start();
        o1 = "ROOT";
        arg1 = ((api.ch.qos.logback.classic.LoggerContext) arg1).getLogger(o1);
        ((api.ch.qos.logback.classic.Logger) arg1).addAppender(o0);
        return;
    }
}
