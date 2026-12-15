package lowered.io.sentry.config;

/** ClasspathPropertiesLoader.java (io.sentry.config.b) */
public final class ClasspathPropertiesLoader {
    public String a;
    /** Ljava/lang/ClassLoader; */
    public Object b;
    /** Lio/sentry/ILogger; */
    public Object c;

    /** <init>(Lio/sentry/ILogger;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.io.sentry.config.ClasspathPropertiesLoader.class;
        o0 = ((api.java.lang.Class) o0).getClassLoader();
        o1 = "sentry.properties";
        ((api.io.sentry.config.ClasspathPropertiesLoader) self).$init(o1, o0, arg1);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/ClassLoader;Lio/sentry/ILogger;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.config.ClasspathPropertiesLoader) self).a = arg1;
        arg1 = api.io.sentry.util.ClassLoaderUtils.a(arg2);
        ((api.io.sentry.config.ClasspathPropertiesLoader) self).b = arg1;
        ((api.io.sentry.config.ClasspathPropertiesLoader) self).c = arg3;
        return;
    }

    /** a()Ljava/util/Properties; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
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
                        o1 = ((api.io.sentry.config.ClasspathPropertiesLoader) self).b;
                        o2 = ((api.io.sentry.config.ClasspathPropertiesLoader) self).a;
                        o1 = ((api.java.lang.ClassLoader) o1).getResourceAsStream(o2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    if (o1 == null) { block = 21; continue; }
                case 3:
                    try {
                        o2 = api.java.io.BufferedInputStream.$allocate();
                        ((api.java.io.BufferedInputStream) o2).$init(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        o3 = api.java.util.Properties.$allocate();
                        ((api.java.util.Properties) o3).$init();
                        ((api.java.util.Properties) o3).load(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 5:
                    try {
                        ((api.java.io.BufferedInputStream) o2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        ((api.java.io.InputStream) o1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    return o3;
                case 8:
                    o1 = caughtError;
                    block = 24; continue;
                case 9:
                    o2 = caughtError;
                    block = 16; continue;
                case 10:
                    o3 = caughtError;
                case 11:
                    try {
                        ((api.java.io.BufferedInputStream) o2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    block = 15; continue;
                case 13:
                    o2 = caughtError;
                case 14:
                    try {
                        ((api.java.lang.Throwable) o3).addSuppressed(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 15:
                    try {
                        throw (Throwable) o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 16:
                    try {
                        ((api.java.io.InputStream) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 17:
                    block = 20; continue;
                case 18:
                    o1 = caughtError;
                case 19:
                    try {
                        ((api.java.lang.Throwable) o2).addSuppressed(o1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 20:
                    try {
                        throw (Throwable) o2;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 21:
                    try {
                        if (o1 == null) { block = 23; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 22:
                    try {
                        ((api.java.io.InputStream) o1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 23:
                    return o0;
                case 24:
                    o2 = ((api.io.sentry.config.ClasspathPropertiesLoader) self).c;
                    o3 = api.io.sentry.SentryLevel.ERROR;
                    o4 = ((api.io.sentry.config.ClasspathPropertiesLoader) self).a;
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o4};
                    o5 = "Failed to load Sentry configuration from classpath resource: %s";
                    ((api.io.sentry.ILogger) o2).a(o3, o1, o5, o4);
                    return o0;
            }
        }
    }
}
