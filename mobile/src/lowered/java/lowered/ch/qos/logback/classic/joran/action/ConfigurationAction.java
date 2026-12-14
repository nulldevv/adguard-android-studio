package lowered.ch.qos.logback.classic.joran.action;

/** ch.qos.logback.classic.joran.action.ConfigurationAction */
public final class ConfigurationAction {
    public static final String DEBUG_SYSTEM_PROPERTY_KEY = "logback.debug";
    public static final String INTERNAL_DEBUG_ATTR = "debug";
    public static final String PACKAGING_DATA_ATTR = "packagingData";
    public static final String SCAN_ATTR = "scan";
    public static final String SCAN_PERIOD_ATTR = "scanPeriod";
    /** Lch/qos/logback/core/util/Duration; */
    public static Object SCAN_PERIOD_DEFAULT;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        l0 = 4607182418800017408L;
        o0 = api.ch.qos.logback.core.util.Duration.buildByMinutes(Double.longBitsToDouble(l0));
        api.ch.qos.logback.classic.joran.action.ConfigurationAction.SCAN_PERIOD_DEFAULT = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.core.joran.action.Action) self).$init();
        return;
    }

    /** getDurationOfScanPeriodAttribute(Ljava/lang/String;Lch/qos/logback/core/util/Duration;)Lch/qos/logback/core/util/Duration; */
    public static Object getDurationOfScanPeriodAttribute(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 9; continue; }
                case 1:
                    try {
                        o0 = api.ch.qos.logback.core.util.Duration.valueOf(arg1);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = caughtError;
                case 4:
                    o4 = o1;
                    o1 = o0;
                    o0 = o4;
                    block = 6; continue;
                case 5:
                    o0 = caughtError;
                    block = 4; continue;
                case 6:
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to parse \'scanPeriod\' attribute [";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = "]";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1, o1);
                case 8:
                    o1 = o0;
                case 9:
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "No \'scanPeriod\' specified. Defaulting to ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.ch.qos.logback.core.util.Duration) arg2).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg1);
                    block = 12; continue;
                case 11:
                    arg2 = o1;
                case 12:
                    return arg2;
            }
        }
    }

    /** begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V */
    public static void begin(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "logback.debug";
                    arg2 = api.ch.qos.logback.core.util.OptionHelper.getSystemProperty(arg2);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = "debug";
                    arg2 = ((api.org.xml.sax.Attributes) arg3).getValue(arg2);
                    arg2 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).subst(arg2);
                case 2:
                    i0 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(arg2);
                    if (i0 != 0) { block = 7; continue; }
                case 3:
                    o0 = "false";
                    i0 = ((api.java.lang.String) arg2).equalsIgnoreCase(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 4:
                    o0 = "null";
                    iA2 = ((api.java.lang.String) arg2).equalsIgnoreCase(o0);
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    o0 = api.ch.qos.logback.core.status.OnConsoleStatusListener.$allocate();
                    ((api.ch.qos.logback.core.status.OnConsoleStatusListener) o0).$init();
                    api.ch.qos.logback.core.util.StatusListenerConfigHelper.addOnConsoleListenerInstance(arg2, o0);
                    block = 8; continue;
                case 7:
                    arg2 = "debug attribute not set";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg2);
                case 8:
                    ((api.ch.qos.logback.classic.joran.action.ConfigurationAction) self).processScanAttrib(arg1, arg3);
                    arg2 = api.ch.qos.logback.core.util.ContextUtil.$allocate();
                    o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.util.ContextUtil) arg2).$init(o0);
                    ((api.ch.qos.logback.core.util.ContextUtil) arg2).addHostNameAsProperty();
                    arg2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).getContext();
                    ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).pushObject(arg2);
                    arg2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    arg2 = bridge.Runtime.cast(arg2, api.ch.qos.logback.classic.LoggerContext.class);
                    o0 = "packagingData";
                    arg3 = ((api.org.xml.sax.Attributes) arg3).getValue(o0);
                    arg1 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).subst(arg3);
                    iA3 = 0;
                    arg3 = null;
                    iA1 = api.ch.qos.logback.core.util.OptionHelper.toBoolean(arg1, iA3);
                    ((api.ch.qos.logback.classic.LoggerContext) arg2).setPackagingDataEnabled(iA1);
                    return;
            }
        }
    }

    /** end(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;)V */
    public static void end(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = "End of configuration.";
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg2);
        ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).popObject();
        return;
    }

    /** getSystemProperty(Ljava/lang/String;)Ljava/lang/String; */
    public static Object getSystemProperty(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = api.java.lang.System.getProperty(arg1);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** processScanAttrib(Lch/qos/logback/core/joran/spi/InterpretationContext;Lorg/xml/sax/Attributes;)V */
    public static void processScanAttrib(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null;
        int i0 = 0, i1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "scan";
                    o0 = ((api.org.xml.sax.Attributes) arg2).getValue(o0);
                    o0 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).subst(o0);
                    i1 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o0);
                    if (i1 != 0) { block = 5; continue; }
                case 1:
                    o1 = "false";
                    i0 = ((api.java.lang.String) o1).equalsIgnoreCase(o0);
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    o1 = ((api.ch.qos.logback.core.Context) o0).getScheduledExecutorService();
                    o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    o0 = api.ch.qos.logback.core.joran.util.ConfigurationWatchListUtil.getMainWatchURL(o0);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    arg1 = "Due to missing top level configuration file, reconfiguration on change (configuration file scanning) cannot be done.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                    return;
                case 4:
                    o2 = api.ch.qos.logback.classic.joran.ReconfigureOnChangeTask.$allocate();
                    ((api.ch.qos.logback.classic.joran.ReconfigureOnChangeTask) o2).$init();
                    o3 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o2).setContext(o3);
                    o3 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    o4 = "RECONFIGURE_ON_CHANGE_TASK";
                    ((api.ch.qos.logback.core.Context) o3).putObject(o4, o2);
                    o3 = "scanPeriod";
                    arg2 = ((api.org.xml.sax.Attributes) arg2).getValue(o3);
                    arg1 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).subst(arg2);
                    arg2 = api.ch.qos.logback.classic.joran.action.ConfigurationAction.SCAN_PERIOD_DEFAULT;
                    arg1 = ((api.ch.qos.logback.classic.joran.action.ConfigurationAction) self).getDurationOfScanPeriodAttribute(arg1, arg2);
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o3 = "Will scan for changes in [";
                    ((api.java.lang.StringBuilder) arg2).append(o3);
                    ((api.java.lang.StringBuilder) arg2).append$2(o0);
                    o0 = "] ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg2);
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Setting ReconfigureOnChangeTask scanning period to ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg2);
                    l3 = ((api.ch.qos.logback.core.util.Duration) arg1).getMilliseconds();
                    l5 = ((api.ch.qos.logback.core.util.Duration) arg1).getMilliseconds();
                    o7 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                    arg1 = ((api.java.util.concurrent.ScheduledExecutorService) o1).scheduleAtFixedRate(o2, l3, l5, o7);
                    arg2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.Context) arg2).addScheduledFuture(arg1);
                case 5:
                    return;
            }
        }
    }
}
