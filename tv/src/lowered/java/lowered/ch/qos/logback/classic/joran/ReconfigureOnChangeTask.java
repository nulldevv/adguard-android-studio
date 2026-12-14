package lowered.ch.qos.logback.classic.joran;

/** ch.qos.logback.classic.joran.ReconfigureOnChangeTask */
public final class ReconfigureOnChangeTask {
    public static final String DETECTED_CHANGE_IN_CONFIGURATION_FILES = "Detected change in configuration files.";
    public static final String FALLING_BACK_TO_SAFE_CONFIGURATION = "Given previous errors, falling back to previously registered safe configuration.";
    public static final String RE_REGISTERING_PREVIOUS_SAFE_CONFIGURATION = "Re-registering previous fallback configuration once more as a fallback configuration point";
    public long birthdate;
    /** Ljava/util/List; */
    public Object listeners;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        long l0 = 0L;
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        l0 = api.java.lang.System.currentTimeMillis();
        ((api.ch.qos.logback.classic.joran.ReconfigureOnChangeTask) self).birthdate = l0;
        return;
    }

    /** fallbackConfiguration(Lch/qos/logback/classic/LoggerContext;Ljava/util/List;Ljava/net/URL;)V */
    public static void fallbackConfiguration(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.ch.qos.logback.classic.joran.ReconfigureOnChangeTask) self).removeIncludeEvents(arg2);
                    o0 = api.ch.qos.logback.classic.joran.JoranConfigurator.$allocate();
                    ((api.ch.qos.logback.classic.joran.JoranConfigurator) o0).$init();
                    o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o0).setContext(o1);
                    o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    o1 = api.ch.qos.logback.core.joran.util.ConfigurationWatchListUtil.getConfigurationWatchList(o1);
                    o1 = ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) o1).buildClone();
                    if (arg3 == null) { block = 7; continue; }
                case 1:
                    i2 = ((api.java.util.List) arg3).isEmpty();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o2 = "Given previous errors, falling back to previously registered safe configuration.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o2);
                case 4:
                    try {
                        ((api.ch.qos.logback.classic.LoggerContext) arg1).reset();
                        arg1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        api.ch.qos.logback.core.joran.util.ConfigurationWatchListUtil.registerConfigurationWatchList(arg1, o1);
                        ((api.ch.qos.logback.core.joran.GenericConfigurator) o0).doConfigure(arg3);
                        arg1 = "Re-registering previous fallback configuration once more as a fallback configuration point";
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg1);
                        ((api.ch.qos.logback.core.joran.GenericConfigurator) o0).registerSafeConfiguration(arg2);
                        arg1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg1).$init();
                        arg3 = "after registerSafeConfiguration: ";
                        ((api.java.lang.StringBuilder) arg1).append(arg3);
                        ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                        arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg1);
                    } catch (caught.api.ch.qos.logback.core.joran.spi.JoranException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 8; continue;
                case 6:
                    arg1 = caughtError;
                    arg2 = "Unexpected exception thrown by a configuration considered safe.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg2, arg1);
                    block = 8; continue;
                case 7:
                    arg1 = "No previous configuration to fall back on.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                case 8:
                    return;
            }
        }
    }

    /** fireChangeDetected()V */
    public static void fireChangeDetected(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.joran.ReconfigureOnChangeTask) self).listeners;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.classic.joran.ReconfigureOnChangeTaskListener.class);
                    ((api.ch.qos.logback.classic.joran.ReconfigureOnChangeTaskListener) o1).changeDetected();
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** fireDoneReconfiguring()V */
    public static void fireDoneReconfiguring(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.joran.ReconfigureOnChangeTask) self).listeners;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.classic.joran.ReconfigureOnChangeTaskListener.class);
                    ((api.ch.qos.logback.classic.joran.ReconfigureOnChangeTaskListener) o1).doneReconfiguring();
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** fireEnteredRunMethod()V */
    public static void fireEnteredRunMethod(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.joran.ReconfigureOnChangeTask) self).listeners;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.classic.joran.ReconfigureOnChangeTaskListener.class);
                    ((api.ch.qos.logback.classic.joran.ReconfigureOnChangeTaskListener) o1).enteredRunMethod();
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** performXMLConfiguration(Lch/qos/logback/classic/LoggerContext;Ljava/net/URL;)V */
    public static void performXMLConfiguration(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA2 = 0;
        long l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.classic.joran.JoranConfigurator.$allocate();
                    ((api.ch.qos.logback.classic.joran.JoranConfigurator) o0).$init();
                    o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o0).setContext(o1);
                    o1 = api.ch.qos.logback.core.status.StatusUtil.$allocate();
                    o2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.status.StatusUtil) o1).$init(o2);
                    o2 = ((api.ch.qos.logback.core.joran.GenericConfigurator) o0).recallSafeConfiguration();
                    o3 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    o3 = api.ch.qos.logback.core.joran.util.ConfigurationWatchListUtil.getMainWatchURL(o3);
                    ((api.ch.qos.logback.classic.LoggerContext) arg1).reset();
                    l4 = api.java.lang.System.currentTimeMillis();
                case 1:
                    try {
                        ((api.ch.qos.logback.core.joran.GenericConfigurator) o0).doConfigure$2(arg2);
                        iA2 = ((api.ch.qos.logback.core.status.StatusUtil) o1).hasXMLParsingErrors(l4);
                        if (iA2 == 0) { block = 5; continue; }
                    } catch (caught.api.ch.qos.logback.core.joran.spi.JoranException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.ch.qos.logback.classic.joran.ReconfigureOnChangeTask) self).fallbackConfiguration(arg1, o2, o3);
                    } catch (caught.api.ch.qos.logback.core.joran.spi.JoranException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    ((api.ch.qos.logback.classic.joran.ReconfigureOnChangeTask) self).fallbackConfiguration(arg1, o2, o3);
                case 5:
                    return;
            }
        }
    }

    /** removeIncludeEvents(Ljava/util/List;)Ljava/util/List; */
    public static Object removeIncludeEvents(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.core.joran.event.SaxEvent.class);
                    o2 = ((api.ch.qos.logback.core.joran.event.SaxEvent) o1).getLocalName();
                    o3 = "include";
                    i2 = ((api.java.lang.String) o3).equalsIgnoreCase(o2);
                    if (i2 != 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.List) o0).add(o1);
                    block = 3; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** addListener(Lch/qos/logback/classic/joran/ReconfigureOnChangeTaskListener;)V */
    public static void addListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.joran.ReconfigureOnChangeTask) self).listeners;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.ch.qos.logback.classic.joran.ReconfigureOnChangeTask) self).listeners = o0;
                case 2:
                    o0 = ((api.ch.qos.logback.classic.joran.ReconfigureOnChangeTask) self).listeners;
                    ((api.java.util.List) o0).add(arg1);
                    return;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.ch.qos.logback.classic.joran.ReconfigureOnChangeTask) self).fireEnteredRunMethod();
                    o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    o0 = api.ch.qos.logback.core.joran.util.ConfigurationWatchListUtil.getConfigurationWatchList(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "Empty ConfigurationWatchList in context";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
                    return;
                case 2:
                    o1 = ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) o0).getCopyOfFileWatchList();
                    if (o1 == null) { block = 12; continue; }
                case 3:
                    i1 = ((api.java.util.List) o1).isEmpty();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 12; continue;
                case 5:
                    i1 = ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) o0).changeDetected();
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    ((api.ch.qos.logback.classic.joran.ReconfigureOnChangeTask) self).fireChangeDetected();
                    o0 = ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) o0).getMainURL();
                    o1 = "Detected change in configuration files.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Will reset and reconfigure context named [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    o2 = ((api.ch.qos.logback.core.Context) o2).getName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "]";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o1);
                    o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.classic.LoggerContext.class);
                    o2 = ((api.java.net.URL) o0).$toString();
                    o3 = "xml";
                    i2 = ((api.java.lang.String) o2).endsWith(o3);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    ((api.ch.qos.logback.classic.joran.ReconfigureOnChangeTask) self).performXMLConfiguration(o1, o0);
                    block = 11; continue;
                case 9:
                    o0 = ((api.java.net.URL) o0).$toString();
                    o1 = "groovy";
                    i0 = ((api.java.lang.String) o0).endsWith(o1);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = "Groovy classes are not available on the class path. ABORTING INITIALIZATION.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                case 11:
                    ((api.ch.qos.logback.classic.joran.ReconfigureOnChangeTask) self).fireDoneReconfiguring();
                    return;
                case 12:
                    o0 = "Empty watch file list. Disabling ";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l1 = 0L;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "ReconfigureOnChangeTask(born:";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.ch.qos.logback.classic.joran.ReconfigureOnChangeTask) self).birthdate;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
