package lowered.io.sentry.internal.modules;

/** ModulesLoader.java (io.sentry.internal.modules.d) */
public abstract class ModulesLoader {
    /** Ljava/nio/charset/Charset; */
    public static Object c;
    /** Lio/sentry/ILogger; */
    public Object a;
    /** Ljava/util/Map; */
    public Object b;

    /** b()Ljava/util/Map; */
    public abstract Object b();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "UTF-8";
        o0 = api.java.nio.charset.Charset.forName(o0);
        api.io.sentry.internal.modules.ModulesLoader.c = o0;
        return;
    }

    /** <init>(Lio/sentry/ILogger;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.io.sentry.internal.modules.ModulesLoader) self).b = o0;
        ((api.io.sentry.internal.modules.ModulesLoader) self).a = arg1;
        return;
    }

    /** a()Ljava/util/Map; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.internal.modules.ModulesLoader) self).b;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.io.sentry.internal.modules.ModulesLoader) self).b();
                    ((api.io.sentry.internal.modules.ModulesLoader) self).b = o0;
                    return o0;
            }
        }
    }

    /** c(Ljava/io/InputStream;)Ljava/util/Map; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.TreeMap.$allocate();
                    ((api.java.util.TreeMap) o0).$init();
                case 1:
                    try {
                        o1 = api.java.io.BufferedReader.$allocate();
                        o2 = api.java.io.InputStreamReader.$allocate();
                        o3 = api.io.sentry.internal.modules.ModulesLoader.c;
                        ((api.java.io.InputStreamReader) o2).$init(arg1, o3);
                        ((api.java.io.BufferedReader) o1).$init(o2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.java.io.BufferedReader) o1).readLine();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        if (arg1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        i2 = 58;
                        i2 = ((api.java.lang.String) arg1).lastIndexOf(i2);
                        i3 = 0;
                        o3 = null;
                        o3 = ((api.java.lang.String) arg1).substring(i3, i2);
                        i2 = i2 + 1;
                        arg1 = ((api.java.lang.String) arg1).substring(i2);
                        ((api.java.util.Map) o0).put(o3, arg1);
                        arg1 = ((api.java.io.BufferedReader) o1).readLine();
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        arg1 = ((api.io.sentry.internal.modules.ModulesLoader) self).a;
                        o2 = api.io.sentry.SentryLevel.DEBUG;
                        o3 = "Extracted %d modules from resources.";
                        i4 = ((api.java.util.Map) o0).size();
                        o4 = api.java.lang.Integer.valueOf(i4);
                        o4 = new api.java.lang.Object[] {(api.java.lang.Object) o4};
                        ((api.io.sentry.ILogger) arg1).c(o2, o3, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        ((api.java.io.BufferedReader) o1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 18; continue;
                case 9:
                    arg1 = caughtError;
                    block = 16; continue;
                case 10:
                    arg1 = caughtError;
                    block = 17; continue;
                case 11:
                    try {
                        ((api.java.io.BufferedReader) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    block = 15; continue;
                case 13:
                    o1 = caughtError;
                case 14:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(o1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 15:
                    try {
                        throw (Throwable) arg1;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 16:
                    o1 = ((api.io.sentry.internal.modules.ModulesLoader) self).a;
                    o2 = api.io.sentry.SentryLevel.ERROR;
                    o3 = "sentry-external-modules.txt";
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    o4 = "%s file is malformed.";
                    ((api.io.sentry.ILogger) o1).a(o2, arg1, o4, o3);
                    block = 18; continue;
                case 17:
                    o1 = ((api.io.sentry.internal.modules.ModulesLoader) self).a;
                    o2 = api.io.sentry.SentryLevel.ERROR;
                    o3 = "Error extracting modules.";
                    ((api.io.sentry.ILogger) o1).b(o2, o3, arg1);
                case 18:
                    return o0;
            }
        }
    }
}
