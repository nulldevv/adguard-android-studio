package lowered.ch.qos.logback.classic.util;

/** ch.qos.logback.classic.util.ContextInitializer */
public final class ContextInitializer {
    public static final String AUTOCONFIG_FILE = "assets/logback.xml";
    public static final String CONFIG_FILE_PROPERTY = "logback.configurationFile";
    /** Ljava/lang/ClassLoader; */
    public Object classLoader;
    /** Lch/qos/logback/classic/LoggerContext; */
    public Object loggerContext;

    /** <init>(Lch/qos/logback/classic/LoggerContext;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.ch.qos.logback.classic.util.ContextInitializer) self).loggerContext = arg1;
        arg1 = api.ch.qos.logback.core.util.Loader.getClassLoaderOfObject(self);
        ((api.ch.qos.logback.classic.util.ContextInitializer) self).classLoader = arg1;
        return;
    }

    /** findConfigFileFromSystemProperties(Z)Ljava/net/URL; */
    public static Object findConfigFileFromSystemProperties(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "logback.configurationFile";
                    o0 = api.ch.qos.logback.core.util.OptionHelper.getSystemProperty(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 26; continue; }
                case 1:
                    try {
                        o2 = api.java.io.File.$allocate();
                        ((api.java.io.File) o2).$init(o0);
                        i3 = ((api.java.io.File) o2).exists();
                        if (i3 == 0) { block = 7; continue; }
                    } catch (caught.api.java.net.MalformedURLException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i3 = ((api.java.io.File) o2).isFile();
                        if (i3 == 0) { block = 7; continue; }
                    } catch (caught.api.java.net.MalformedURLException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        if (arg1 == 0) { block = 6; continue; }
                    } catch (caught.api.java.net.MalformedURLException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o3 = ((api.ch.qos.logback.classic.util.ContextInitializer) self).classLoader;
                        ((api.ch.qos.logback.classic.util.ContextInitializer) self).statusOnResourceSearch(o0, o3, o0);
                        block = 6; continue;
                    } catch (caught.api.java.net.MalformedURLException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o2 = caughtError;
                        block = 23; continue;
                    } catch (caught.api.java.net.MalformedURLException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.java.io.File) o2).toURI();
                        o2 = ((api.java.net.URI) o2).toURL();
                        block = 8; continue;
                    } catch (caught.api.java.net.MalformedURLException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o2 = api.java.net.URL.$allocate();
                        ((api.java.net.URL) o2).$init(o0);
                    } catch (caught.api.java.net.MalformedURLException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    if (arg1 == 0) { block = 12; continue; }
                case 9:
                    oA1 = ((api.ch.qos.logback.classic.util.ContextInitializer) self).classLoader;
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    o1 = ((api.java.net.URL) o2).$toString();
                case 11:
                    ((api.ch.qos.logback.classic.util.ContextInitializer) self).statusOnResourceSearch(o0, oA1, o1);
                case 12:
                    return o2;
                case 13:
                    try {
                        o2 = ((api.ch.qos.logback.classic.util.ContextInitializer) self).classLoader;
                        o2 = api.ch.qos.logback.core.util.Loader.getResource(o0, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    if (o2 == null) { block = 18; continue; }
                case 15:
                    if (arg1 == 0) { block = 17; continue; }
                case 16:
                    oA1 = ((api.ch.qos.logback.classic.util.ContextInitializer) self).classLoader;
                    o1 = ((api.java.net.URL) o2).$toString();
                    ((api.ch.qos.logback.classic.util.ContextInitializer) self).statusOnResourceSearch(o0, oA1, o1);
                case 17:
                    return o2;
                case 18:
                    if (arg1 == 0) { block = 26; continue; }
                case 19:
                    oA1 = ((api.ch.qos.logback.classic.util.ContextInitializer) self).classLoader;
                    if (o2 == null) { block = 21; continue; }
                case 20:
                    o2 = ((api.java.net.URL) o2).$toString();
                    block = 22; continue;
                case 21:
                    o2 = o1;
                case 22:
                    ((api.ch.qos.logback.classic.util.ContextInitializer) self).statusOnResourceSearch(o0, oA1, o2);
                    block = 26; continue;
                case 23:
                    if (arg1 == 0) { block = 25; continue; }
                case 24:
                    oA1 = ((api.ch.qos.logback.classic.util.ContextInitializer) self).classLoader;
                    ((api.ch.qos.logback.classic.util.ContextInitializer) self).statusOnResourceSearch(o0, oA1, o1);
                case 25:
                    throw (Throwable) o2;
                case 26:
                    return o1;
            }
        }
    }

    /** findConfigFileURLFromAssets(Z)Ljava/net/URL; */
    public static Object findConfigFileURLFromAssets(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = "assets/logback.xml";
        o1 = ((api.ch.qos.logback.classic.util.ContextInitializer) self).classLoader;
        oA1 = ((api.ch.qos.logback.classic.util.ContextInitializer) self).getResource(o0, o1, arg1);
        return oA1;
    }

    /** getResource(Ljava/lang/String;Ljava/lang/ClassLoader;Z)Ljava/net/URL; */
    public static Object getResource(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.ClassLoader) arg2).getResource(arg1);
                    if (arg3 == 0) { block = 5; continue; }
                case 1:
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    oA3 = arg1;
                    block = 4; continue;
                case 3:
                    arg3 = 0;
                    oA3 = null;
                case 4:
                    ((api.ch.qos.logback.classic.util.ContextInitializer) self).statusOnResourceSearch(arg1, arg2, oA3);
                case 5:
                    return o0;
            }
        }
    }

    /** statusOnResourceSearch(Ljava/lang/String;Ljava/lang/ClassLoader;Ljava/lang/String;)V */
    public static void statusOnResourceSearch(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.ch.qos.logback.classic.util.ContextInitializer) self).loggerContext;
                    arg2 = ((api.ch.qos.logback.core.ContextBase) arg2).getStatusManager();
                    o0 = "]";
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg3 = api.ch.qos.logback.core.status.InfoStatus.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Could NOT find resource [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o0 = ((api.ch.qos.logback.classic.util.ContextInitializer) self).loggerContext;
                    ((api.ch.qos.logback.core.status.InfoStatus) arg3).$init(arg1, o0);
                    ((api.ch.qos.logback.core.status.StatusManager) arg2).add(arg3);
                    block = 3; continue;
                case 2:
                    o1 = api.ch.qos.logback.core.status.InfoStatus.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Found resource [";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = "] at [";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append(arg3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    arg3 = ((api.ch.qos.logback.classic.util.ContextInitializer) self).loggerContext;
                    ((api.ch.qos.logback.core.status.InfoStatus) o1).$init(arg1, arg3);
                    ((api.ch.qos.logback.core.status.StatusManager) arg2).add(o1);
                case 3:
                    return;
            }
        }
    }

    /** autoConfig()V */
    public static void autoConfig(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.util.ContextInitializer) self).loggerContext;
                    api.ch.qos.logback.core.util.StatusListenerConfigHelper.installIfAsked(o0);
                    o0 = api.ch.qos.logback.core.android.AndroidContextUtil.$allocate();
                    ((api.ch.qos.logback.core.android.AndroidContextUtil) o0).$init();
                    o1 = ((api.ch.qos.logback.classic.util.ContextInitializer) self).loggerContext;
                    ((api.ch.qos.logback.core.android.AndroidContextUtil) o0).setupProperties(o1);
                    o0 = api.ch.qos.logback.classic.joran.JoranConfigurator.$allocate();
                    ((api.ch.qos.logback.classic.joran.JoranConfigurator) o0).$init();
                    o1 = ((api.ch.qos.logback.classic.util.ContextInitializer) self).loggerContext;
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o0).setContext(o1);
                    i1 = 1;
                    o2 = ((api.ch.qos.logback.classic.util.ContextInitializer) self).findConfigFileFromSystemProperties(i1);
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.joran.GenericConfigurator) o0).doConfigure$2(o2);
                    block = 4; continue;
                case 2:
                    o1 = ((api.ch.qos.logback.classic.util.ContextInitializer) self).findConfigFileURLFromAssets(i1);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.ch.qos.logback.core.joran.GenericConfigurator) o0).doConfigure$2(o1);
                case 4:
                    return;
            }
        }
    }
}
