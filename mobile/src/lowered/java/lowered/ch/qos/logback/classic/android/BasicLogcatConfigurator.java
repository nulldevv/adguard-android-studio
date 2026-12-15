package lowered.ch.qos.logback.classic.android;

/** ch.qos.logback.classic.android.BasicLogcatConfigurator */
public final class BasicLogcatConfigurator {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** configure(Lch/qos/logback/classic/LoggerContext;)V */
    public static void configure(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.ContextBase) arg1).getStatusManager();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.ch.qos.logback.core.status.InfoStatus.$allocate();
                    o2 = "Setting up default configuration.";
                    ((api.ch.qos.logback.core.status.InfoStatus) o1).$init(o2, arg1);
                    ((api.ch.qos.logback.core.status.StatusManager) o0).add(o1);
                case 2:
                    o0 = api.ch.qos.logback.classic.android.LogcatAppender.$allocate();
                    ((api.ch.qos.logback.classic.android.LogcatAppender) o0).$init();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o0).setContext(arg1);
                    o1 = "logcat";
                    ((api.ch.qos.logback.core.UnsynchronizedAppenderBase) o0).setName(o1);
                    o1 = api.ch.qos.logback.classic.encoder.PatternLayoutEncoder.$allocate();
                    ((api.ch.qos.logback.classic.encoder.PatternLayoutEncoder) o1).$init();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o1).setContext(arg1);
                    o2 = "%msg";
                    ((api.ch.qos.logback.core.pattern.PatternLayoutEncoderBase) o1).setPattern(o2);
                    ((api.ch.qos.logback.classic.encoder.PatternLayoutEncoder) o1).start();
                    ((api.ch.qos.logback.classic.android.LogcatAppender) o0).setEncoder(o1);
                    ((api.ch.qos.logback.classic.android.LogcatAppender) o0).start();
                    o1 = "ROOT";
                    arg1 = ((api.ch.qos.logback.classic.LoggerContext) arg1).getLogger(o1);
                    ((api.ch.qos.logback.classic.Logger) arg1).addAppender(o0);
                    return;
            }
        }
    }

    /** configureDefaultContext()V */
    public static void configureDefaultContext() throws Throwable {
        Object o0 = null;
        o0 = api.o9.LoggerFactory.h();
        o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.classic.LoggerContext.class);
        api.ch.qos.logback.classic.android.BasicLogcatConfigurator.configure(o0);
        return;
    }
}
