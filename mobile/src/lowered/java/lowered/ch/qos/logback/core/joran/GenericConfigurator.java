package lowered.ch.qos.logback.core.joran;

/** ch.qos.logback.core.joran.GenericConfigurator */
public abstract class GenericConfigurator {
    /** Lch/qos/logback/core/joran/spi/Interpreter; */
    public Object interpreter;

    /** addImplicitRules(Lch/qos/logback/core/joran/spi/Interpreter;)V */
    public abstract void addImplicitRules(Object arg1);

    /** addInstanceRules(Lch/qos/logback/core/joran/spi/RuleStore;)V */
    public abstract void addInstanceRules(Object arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        return;
    }

    /** doConfigure(Lorg/xml/sax/InputSource;)V */
    public static void doConfigure(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.java.lang.System.currentTimeMillis();
                    o2 = api.ch.qos.logback.core.joran.event.SaxEventRecorder.$allocate();
                    o3 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) o2).$init(o3);
                    ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) o2).recordEvents(arg1);
                    arg1 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) o2).getSaxEventList();
                    ((api.ch.qos.logback.core.joran.GenericConfigurator) self).doConfigure(arg1);
                    arg1 = api.ch.qos.logback.core.status.StatusUtil.$allocate();
                    o3 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.status.StatusUtil) arg1).$init(o3);
                    iA1 = ((api.ch.qos.logback.core.status.StatusUtil) arg1).noXMLParsingErrorsOccurred(l0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "Registering current configuration as safe fallback point";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg1);
                    arg1 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) o2).getSaxEventList();
                    ((api.ch.qos.logback.core.joran.GenericConfigurator) self).registerSafeConfiguration(arg1);
                case 2:
                    return;
            }
        }
    }

    /** informContextOfURLUsedForConfiguration(Lch/qos/logback/core/Context;Ljava/net/URL;)V */
    public static void informContextOfURLUsedForConfiguration(Object arg1, Object arg2) throws Throwable {
        api.ch.qos.logback.core.joran.util.ConfigurationWatchListUtil.setMainWatchURL(arg1, arg2);
        return;
    }

    /** addDefaultNestedComponentRegistryRules(Lch/qos/logback/core/joran/spi/DefaultNestedComponentRegistry;)V */
    public static void addDefaultNestedComponentRegistryRules(Object self, Object arg1) throws Throwable {
        return;
    }

    /** buildInterpreter()V */
    public static void buildInterpreter(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.ch.qos.logback.core.joran.spi.SimpleRuleStore.$allocate();
        o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
        ((api.ch.qos.logback.core.joran.spi.SimpleRuleStore) o0).$init(o1);
        ((api.ch.qos.logback.core.joran.GenericConfigurator) self).addInstanceRules(o0);
        o1 = api.ch.qos.logback.core.joran.spi.Interpreter.$allocate();
        o2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
        o3 = ((api.ch.qos.logback.core.joran.GenericConfigurator) self).initialElementPath();
        ((api.ch.qos.logback.core.joran.spi.Interpreter) o1).$init(o2, o0, o3);
        ((api.ch.qos.logback.core.joran.GenericConfigurator) self).interpreter = o1;
        o0 = ((api.ch.qos.logback.core.joran.spi.Interpreter) o1).getInterpretationContext();
        o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
        ((api.ch.qos.logback.core.spi.ContextAwareBase) o0).setContext(o1);
        o1 = ((api.ch.qos.logback.core.joran.GenericConfigurator) self).interpreter;
        ((api.ch.qos.logback.core.joran.GenericConfigurator) self).addImplicitRules(o1);
        o0 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) o0).getDefaultNestedComponentRegistry();
        ((api.ch.qos.logback.core.joran.GenericConfigurator) self).addDefaultNestedComponentRegistryRules(o0);
        return;
    }

    /** doConfigure(Ljava/io/File;)V */
    public static void doConfigure$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.java.io.File) arg1).toURI();
                        o1 = ((api.java.net.URI) o1).toURL();
                        o2 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).getContext();
                        api.ch.qos.logback.core.joran.GenericConfigurator.informContextOfURLUsedForConfiguration(o2, o1);
                        o2 = api.java.io.FileInputStream.$allocate();
                        ((api.java.io.FileInputStream) o2).$init(arg1);
                        o0 = api.io.sentry.instrumentation.file.SentryFileInputStream$b.a(o2, arg1);
                        o1 = ((api.java.net.URL) o1).toExternalForm();
                        ((api.ch.qos.logback.core.joran.GenericConfigurator) self).doConfigure(o0, o1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly(o0);
                    return;
                case 3:
                    arg1 = caughtError;
                    block = 6; continue;
                case 4:
                    o1 = caughtError;
                case 5:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Could not open [";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        arg1 = ((api.java.io.File) arg1).getPath();
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        arg1 = "].";
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1, o1);
                        o2 = api.ch.qos.logback.core.joran.spi.JoranException.$allocate();
                        ((api.ch.qos.logback.core.joran.spi.JoranException) o2).$init(arg1, o1);
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** doConfigure(Ljava/io/InputStream;)V */
    public static void doConfigure$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Could not close the stream";
                case 1:
                    try {
                        o1 = api.org.xml.sax.InputSource.$allocate();
                        ((api.org.xml.sax.InputSource) o1).$init(arg1);
                        ((api.ch.qos.logback.core.joran.GenericConfigurator) self).doConfigure$4(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        ((api.java.io.InputStream) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return;
                case 4:
                    arg1 = caughtError;
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0, arg1);
                    o1 = api.ch.qos.logback.core.joran.spi.JoranException.$allocate();
                    ((api.ch.qos.logback.core.joran.spi.JoranException) o1).$init(o0, arg1);
                    throw (Throwable) o1;
                case 5:
                    o1 = caughtError;
                case 6:
                    try {
                        ((api.java.io.InputStream) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    throw (Throwable) o1;
                case 8:
                    arg1 = caughtError;
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0, arg1);
                    o1 = api.ch.qos.logback.core.joran.spi.JoranException.$allocate();
                    ((api.ch.qos.logback.core.joran.spi.JoranException) o1).$init(o0, arg1);
                    throw (Throwable) o1;
            }
        }
    }

    /** doConfigure(Ljava/io/InputStream;Ljava/lang/String;)V */
    public static void doConfigure$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.org.xml.sax.InputSource.$allocate();
        ((api.org.xml.sax.InputSource) o0).$init(arg1);
        ((api.org.xml.sax.InputSource) o0).setSystemId(arg2);
        ((api.ch.qos.logback.core.joran.GenericConfigurator) self).doConfigure$4(o0);
        return;
    }

    /** doConfigure(Ljava/lang/String;)V */
    public static void doConfigure$5(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.io.File.$allocate();
        ((api.java.io.File) o0).$init(arg1);
        ((api.ch.qos.logback.core.joran.GenericConfigurator) self).doConfigure$5(o0);
        return;
    }

    /** doConfigure(Ljava/net/URL;)V */
    public static void doConfigure$6(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).getContext();
                        api.ch.qos.logback.core.joran.GenericConfigurator.informContextOfURLUsedForConfiguration(o1, arg1);
                        o1 = ((api.java.net.URL) arg1).openConnection();
                        i2 = 0;
                        o2 = null;
                        ((api.java.net.URLConnection) o1).setUseCaches(i2);
                        o0 = ((api.java.net.URLConnection) o1).getInputStream();
                        o1 = ((api.java.net.URL) arg1).toExternalForm();
                        ((api.ch.qos.logback.core.joran.GenericConfigurator) self).doConfigure(o0, o1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly(o0);
                    return;
                case 3:
                    arg1 = caughtError;
                    block = 6; continue;
                case 4:
                    o1 = caughtError;
                case 5:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Could not open URL [";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append$2(arg1);
                        arg1 = "].";
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1, o1);
                        o2 = api.ch.qos.logback.core.joran.spi.JoranException.$allocate();
                        ((api.ch.qos.logback.core.joran.spi.JoranException) o2).$init(arg1, o1);
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    api.ch.qos.logback.core.util.CloseUtil.closeQuietly(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** doConfigure(Ljava/util/List;)V */
    public static void doConfigure$7(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.ch.qos.logback.core.joran.GenericConfigurator) self).buildInterpreter();
                    o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    o0 = ((api.ch.qos.logback.core.Context) o0).getConfigurationLock();
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.ch.qos.logback.core.joran.GenericConfigurator) self).interpreter;
                        o1 = ((api.ch.qos.logback.core.joran.spi.Interpreter) o1).getEventPlayer();
                        ((api.ch.qos.logback.core.joran.spi.EventPlayer) o1).play(arg1);
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** initialElementPath()Lch/qos/logback/core/joran/spi/ElementPath; */
    public static Object initialElementPath(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.joran.spi.ElementPath.$allocate();
        ((api.ch.qos.logback.core.joran.spi.ElementPath) o0).$init();
        return o0;
    }

    /** recallSafeConfiguration()Ljava/util/List; */
    public static Object recallSafeConfiguration(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
        o1 = "SAFE_JORAN_CONFIGURATION";
        o0 = ((api.ch.qos.logback.core.Context) o0).getObject(o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** registerSafeConfiguration(Ljava/util/List;)V */
    public static void registerSafeConfiguration(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
        o1 = "SAFE_JORAN_CONFIGURATION";
        ((api.ch.qos.logback.core.Context) o0).putObject(o1, arg1);
        return;
    }
}
