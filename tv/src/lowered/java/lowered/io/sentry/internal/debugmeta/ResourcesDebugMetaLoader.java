package lowered.io.sentry.internal.debugmeta;

/** ResourcesDebugMetaLoader.java (io.sentry.internal.debugmeta.c) */
public final class ResourcesDebugMetaLoader {
    /** Lio/sentry/ILogger; */
    public Object a;
    /** Ljava/lang/ClassLoader; */
    public Object b;

    /** <init>(Lio/sentry/ILogger;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.internal.debugmeta.ResourcesDebugMetaLoader.class;
        o0 = ((api.java.lang.Class) o0).getClassLoader();
        ((api.io.sentry.internal.debugmeta.ResourcesDebugMetaLoader) self).$init(arg1, o0);
        return;
    }

    /** <init>(Lio/sentry/ILogger;Ljava/lang/ClassLoader;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.internal.debugmeta.ResourcesDebugMetaLoader) self).a = arg1;
        arg1 = api.io.sentry.util.ClassLoaderUtils.a(arg2);
        ((api.io.sentry.internal.debugmeta.ResourcesDebugMetaLoader) self).b = arg1;
        return;
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                case 1:
                    try {
                        o1 = ((api.io.sentry.internal.debugmeta.ResourcesDebugMetaLoader) self).b;
                        o2 = api.io.sentry.util.DebugMetaPropertiesApplier.a;
                        o1 = ((api.java.lang.ClassLoader) o1).getResources(o2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.util.Enumeration) o1).hasMoreElements();
                        if (i2 == 0) { block = 20; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.java.util.Enumeration) o1).nextElement();
                        o2 = bridge.Runtime.cast(o2, api.java.net.URL.class);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        o3 = ((api.java.net.URL) o2).openStream();
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        o4 = api.java.util.Properties.$allocate();
                        ((api.java.util.Properties) o4).$init();
                        ((api.java.util.Properties) o4).load(o3);
                        ((api.java.util.List) o0).add(o4);
                        o4 = ((api.io.sentry.internal.debugmeta.ResourcesDebugMetaLoader) self).a;
                        o5 = api.io.sentry.SentryLevel.INFO;
                        o6 = "Debug Meta Data Properties loaded from %s";
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                        ((api.io.sentry.ILogger) o4).c(o5, o6, o7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 6:
                    if (o3 == null) { block = 2; continue; }
                case 7:
                    try {
                        ((api.java.io.InputStream) o3).close();
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 2; continue;
                case 9:
                    o1 = caughtError;
                    block = 19; continue;
                case 10:
                    o3 = caughtError;
                    block = 17; continue;
                case 11:
                    o4 = caughtError;
                    if (o3 == null) { block = 16; continue; }
                case 12:
                    try {
                        ((api.java.io.InputStream) o3).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    block = 16; continue;
                case 14:
                    o3 = caughtError;
                case 15:
                    try {
                        ((api.java.lang.Throwable) o4).addSuppressed(o3);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 16:
                    try {
                        throw (Throwable) o4;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 17:
                    try {
                        o4 = ((api.io.sentry.internal.debugmeta.ResourcesDebugMetaLoader) self).a;
                        o5 = api.io.sentry.SentryLevel.ERROR;
                        o6 = "%s file is malformed.";
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                        ((api.io.sentry.ILogger) o4).a(o5, o3, o6, o2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 18:
                    block = 2; continue;
                case 19:
                    o2 = ((api.io.sentry.internal.debugmeta.ResourcesDebugMetaLoader) self).a;
                    o3 = api.io.sentry.SentryLevel.ERROR;
                    o4 = api.io.sentry.util.DebugMetaPropertiesApplier.a;
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o4};
                    o5 = "Failed to load %s";
                    ((api.io.sentry.ILogger) o2).a(o3, o1, o5, o4);
                case 20:
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    o0 = ((api.io.sentry.internal.debugmeta.ResourcesDebugMetaLoader) self).a;
                    o1 = api.io.sentry.SentryLevel.INFO;
                    o2 = api.io.sentry.util.DebugMetaPropertiesApplier.a;
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o3 = "No %s file was found.";
                    ((api.io.sentry.ILogger) o0).c(o1, o3, o2);
                    i0 = 0;
                    o0 = null;
                case 22:
                    return o0;
            }
        }
    }
}
