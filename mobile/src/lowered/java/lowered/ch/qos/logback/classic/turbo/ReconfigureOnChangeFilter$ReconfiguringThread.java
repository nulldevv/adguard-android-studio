package lowered.ch.qos.logback.classic.turbo;

/** ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter$ReconfiguringThread */
public final class ReconfigureOnChangeFilter$ReconfiguringThread {
    /** Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter; */
    public Object this$0;

    /** <init>(Lch/qos/logback/classic/turbo/ReconfigureOnChangeFilter;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter$ReconfiguringThread) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** fallbackConfiguration(Lch/qos/logback/classic/LoggerContext;Ljava/util/List;Ljava/net/URL;)V */
    public static void fallbackConfiguration(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.classic.joran.JoranConfigurator.$allocate();
                    ((api.ch.qos.logback.classic.joran.JoranConfigurator) o0).$init();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o0).setContext(arg1);
                    if (arg2 == null) { block = 5; continue; }
                case 1:
                    o1 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter$ReconfiguringThread) self).this$0;
                    o2 = "Falling back to previously registered safe configuration.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o1).addWarn(o2);
                case 2:
                    try {
                        ((api.ch.qos.logback.classic.LoggerContext) arg1).reset();
                        o1 = api.ch.qos.logback.core.android.AndroidContextUtil.$allocate();
                        ((api.ch.qos.logback.core.android.AndroidContextUtil) o1).$init();
                        ((api.ch.qos.logback.core.android.AndroidContextUtil) o1).setupProperties(arg1);
                        api.ch.qos.logback.core.joran.GenericConfigurator.informContextOfURLUsedForConfiguration(arg1, arg3);
                        ((api.ch.qos.logback.core.joran.GenericConfigurator) o0).doConfigure(arg2);
                        arg1 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter$ReconfiguringThread) self).this$0;
                        arg3 = "Re-registering previous fallback configuration once more as a fallback configuration point";
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) arg1).addInfo(arg3);
                        ((api.ch.qos.logback.core.joran.GenericConfigurator) o0).registerSafeConfiguration(arg2);
                    } catch (caught.api.ch.qos.logback.core.joran.spi.JoranException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    arg1 = caughtError;
                    arg2 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter$ReconfiguringThread) self).this$0;
                    arg3 = "Unexpected exception thrown by a configuration considered safe.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) arg2).addError(arg3, arg1);
                    block = 6; continue;
                case 5:
                    arg1 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter$ReconfiguringThread) self).this$0;
                    arg2 = "No previous configuration to fall back on.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) arg1).addWarn(arg2);
                case 6:
                    return;
            }
        }
    }

    /** performXMLConfiguration(Lch/qos/logback/classic/LoggerContext;)V */
    public static void performXMLConfiguration(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0;
        long l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.classic.joran.JoranConfigurator.$allocate();
                    ((api.ch.qos.logback.classic.joran.JoranConfigurator) o0).$init();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o0).setContext(arg1);
                    o1 = api.ch.qos.logback.core.status.StatusUtil.$allocate();
                    ((api.ch.qos.logback.core.status.StatusUtil) o1).$init(arg1);
                    o2 = ((api.ch.qos.logback.core.joran.GenericConfigurator) o0).recallSafeConfiguration();
                    o3 = api.ch.qos.logback.core.joran.util.ConfigurationWatchListUtil.getMainWatchURL(arg1);
                    ((api.ch.qos.logback.classic.LoggerContext) arg1).reset();
                    o4 = api.ch.qos.logback.core.android.AndroidContextUtil.$allocate();
                    ((api.ch.qos.logback.core.android.AndroidContextUtil) o4).$init();
                    ((api.ch.qos.logback.core.android.AndroidContextUtil) o4).setupProperties(arg1);
                    l4 = api.java.lang.System.currentTimeMillis();
                case 1:
                    try {
                        o6 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter$ReconfiguringThread) self).this$0;
                        o6 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) o6).mainConfigurationURL;
                        ((api.ch.qos.logback.core.joran.GenericConfigurator) o0).doConfigure$2(o6);
                        i0 = ((api.ch.qos.logback.core.status.StatusUtil) o1).hasXMLParsingErrors(l4);
                        if (i0 == 0) { block = 5; continue; }
                    } catch (caught.api.ch.qos.logback.core.joran.spi.JoranException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter$ReconfiguringThread) self).fallbackConfiguration(arg1, o2, o3);
                    } catch (caught.api.ch.qos.logback.core.joran.spi.JoranException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter$ReconfiguringThread) self).fallbackConfiguration(arg1, o2, o3);
                case 5:
                    return;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter$ReconfiguringThread) self).this$0;
                    o1 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) o0).mainConfigurationURL;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = "Due to missing top level configuration file, skipping reconfiguration";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o0).addInfo(o1);
                    return;
                case 2:
                    o0 = api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter.access$000(o0);
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.classic.LoggerContext.class);
                    o1 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter$ReconfiguringThread) self).this$0;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Will reset and reconfigure context named [";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter$ReconfiguringThread) self).this$0;
                    o3 = api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter.access$100(o3);
                    o3 = ((api.ch.qos.logback.core.Context) o3).getName();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = "]";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o1).addInfo(o2);
                    o1 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter$ReconfiguringThread) self).this$0;
                    o1 = ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter) o1).mainConfigurationURL;
                    o1 = ((api.java.net.URL) o1).$toString();
                    o2 = "xml";
                    i1 = ((api.java.lang.String) o1).endsWith(o2);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.ch.qos.logback.classic.turbo.ReconfigureOnChangeFilter$ReconfiguringThread) self).performXMLConfiguration(o0);
                case 4:
                    return;
            }
        }
    }
}
