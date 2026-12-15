package lowered.io.sentry.internal.modules;

/** ResourcesModulesLoader.java (io.sentry.internal.modules.f) */
public final class ResourcesModulesLoader {
    /** Ljava/lang/ClassLoader; */
    public Object d;

    /** <init>(Lio/sentry/ILogger;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.internal.modules.ResourcesModulesLoader.class;
        o0 = ((api.java.lang.Class) o0).getClassLoader();
        ((api.io.sentry.internal.modules.ResourcesModulesLoader) self).$init(arg1, o0);
        return;
    }

    /** <init>(Lio/sentry/ILogger;Ljava/lang/ClassLoader;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.internal.modules.ModulesLoader) self).$init(arg1);
        arg1 = api.io.sentry.util.ClassLoaderUtils.a(arg2);
        ((api.io.sentry.internal.modules.ResourcesModulesLoader) self).d = arg1;
        return;
    }

    /** b()Ljava/util/Map; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sentry-external-modules.txt";
                    o1 = api.java.util.TreeMap.$allocate();
                    ((api.java.util.TreeMap) o1).$init();
                case 1:
                    try {
                        o2 = ((api.io.sentry.internal.modules.ResourcesModulesLoader) self).d;
                        o2 = ((api.java.lang.ClassLoader) o2).getResourceAsStream(o0);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    if (o2 != null) { block = 11; continue; }
                case 3:
                    try {
                        o3 = ((api.io.sentry.internal.modules.ModulesLoader) self).a;
                        o4 = api.io.sentry.SentryLevel.INFO;
                        o5 = "%s file was not found.";
                        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                        ((api.io.sentry.ILogger) o3).c(o4, o5, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 4:
                    if (o2 == null) { block = 9; continue; }
                case 5:
                    try {
                        ((api.java.io.InputStream) o2).close();
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 9; continue;
                case 7:
                    o0 = caughtError;
                    block = 20; continue;
                case 8:
                    o0 = caughtError;
                    block = 21; continue;
                case 9:
                    return o1;
                case 10:
                    o0 = caughtError;
                    block = 14; continue;
                case 11:
                    try {
                        o0 = ((api.io.sentry.internal.modules.ModulesLoader) self).c(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    try {
                        ((api.java.io.InputStream) o2).close();
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    return o0;
                case 14:
                    if (o2 == null) { block = 19; continue; }
                case 15:
                    try {
                        ((api.java.io.InputStream) o2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 16:
                    block = 19; continue;
                case 17:
                    o2 = caughtError;
                case 18:
                    try {
                        ((api.java.lang.Throwable) o0).addSuppressed(o2);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 19:
                    try {
                        throw (Throwable) o0;
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 20:
                    o2 = ((api.io.sentry.internal.modules.ModulesLoader) self).a;
                    o3 = api.io.sentry.SentryLevel.INFO;
                    o4 = "Access to resources failed.";
                    ((api.io.sentry.ILogger) o2).b(o3, o4, o0);
                    block = 22; continue;
                case 21:
                    o2 = ((api.io.sentry.internal.modules.ModulesLoader) self).a;
                    o3 = api.io.sentry.SentryLevel.INFO;
                    o4 = "Access to resources denied.";
                    ((api.io.sentry.ILogger) o2).b(o3, o4, o0);
                case 22:
                    return o1;
            }
        }
    }
}
