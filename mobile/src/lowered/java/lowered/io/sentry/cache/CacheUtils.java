package lowered.io.sentry.cache;

/** CacheUtils.java (io.sentry.cache.d) */
public final class CacheUtils {
    /** Ljava/nio/charset/Charset; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "UTF-8";
        o0 = api.java.nio.charset.Charset.forName(o0);
        api.io.sentry.cache.CacheUtils.a = o0;
        return;
    }

    /** a(Lio/sentry/q2;Ljava/lang/String;Ljava/lang/String;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.io.sentry.cache.CacheUtils.b(arg1, arg2);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg2 = api.io.sentry.SentryLevel.INFO;
                    iA2 = 0;
                    arg3 = null;
                    arg3 = new api.java.lang.Object[iA2];
                    o0 = "Cache dir is not set, cannot delete from scope cache";
                    ((api.io.sentry.ILogger) arg1).c(arg2, o0, arg3);
                    return;
                case 2:
                    o0 = api.java.io.File.$allocate();
                    ((api.java.io.File) o0).$init(arg2, arg3);
                    iA1 = ((api.java.io.File) o0).exists();
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    arg2 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = "Deleting %s from scope cache";
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3};
                    ((api.io.sentry.ILogger) arg2).c(o1, o2, arg3);
                    iA1 = ((api.java.io.File) o0).delete();
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg2 = api.io.sentry.SentryLevel.ERROR;
                    arg3 = ((api.java.io.File) o0).getAbsolutePath();
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3};
                    o0 = "Failed to delete: %s";
                    ((api.io.sentry.ILogger) arg1).c(arg2, o0, arg3);
                case 5:
                    return;
            }
        }
    }

    /** b(Lio/sentry/q2;Ljava/lang/String;)Ljava/io/File; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getCacheDirPath();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.java.io.File.$allocate();
                    ((api.java.io.File) o0).$init$2(arg1, arg2);
                    ((api.java.io.File) o0).mkdirs();
                    return o0;
            }
        }
    }

    /** c(Lio/sentry/q2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;Lio/sentry/h0;)Ljava/lang/Object; */
    public static Object c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.io.sentry.cache.CacheUtils.b(arg1, arg2);
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg2 = api.io.sentry.SentryLevel.INFO;
                    iA2 = 0;
                    arg3 = null;
                    arg3 = new api.java.lang.Object[iA2];
                    arg4 = "Cache dir is not set, cannot read from scope cache";
                    ((api.io.sentry.ILogger) arg1).c(arg2, arg4, arg3);
                    return o0;
                case 2:
                    o1 = api.java.io.File.$allocate();
                    ((api.java.io.File) o1).$init(arg2, arg3);
                    iA1 = ((api.java.io.File) o1).exists();
                    if (iA1 == 0) { block = 19; continue; }
                case 3:
                    try {
                        arg2 = api.java.io.BufferedReader.$allocate();
                        o2 = api.java.io.InputStreamReader.$allocate();
                        o3 = api.java.io.FileInputStream.$allocate();
                        ((api.java.io.FileInputStream) o3).$init(o1);
                        o1 = api.io.sentry.cache.CacheUtils.a;
                        ((api.java.io.InputStreamReader) o2).$init(o3, o1);
                        ((api.java.io.BufferedReader) arg2).$init(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    if (arg5 != null) { block = 10; continue; }
                case 5:
                    try {
                        arg5 = ((api.io.sentry.SentryOptions) arg1).getSerializer();
                        arg4 = ((api.io.sentry.ISerializer) arg5).c(arg2, arg4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        ((api.java.io.Reader) arg2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    return arg4;
                case 8:
                    arg2 = caughtError;
                    block = 18; continue;
                case 9:
                    arg4 = caughtError;
                    block = 13; continue;
                case 10:
                    try {
                        o1 = ((api.io.sentry.SentryOptions) arg1).getSerializer();
                        arg4 = ((api.io.sentry.ISerializer) o1).e(arg2, arg4, arg5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        ((api.java.io.Reader) arg2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    return arg4;
                case 13:
                    try {
                        ((api.java.io.Reader) arg2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    block = 17; continue;
                case 15:
                    arg2 = caughtError;
                case 16:
                    try {
                        ((api.java.lang.Throwable) arg4).addSuppressed(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 17:
                    try {
                        throw (Throwable) arg4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 18:
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg4 = api.io.sentry.SentryLevel.ERROR;
                    arg5 = "Error reading entity from scope cache: %s";
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3};
                    ((api.io.sentry.ILogger) arg1).a(arg4, arg2, arg5, arg3);
                    block = 20; continue;
                case 19:
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg2 = api.io.sentry.SentryLevel.DEBUG;
                    arg4 = "No entry stored for %s";
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3};
                    ((api.io.sentry.ILogger) arg1).c(arg2, arg4, arg3);
                case 20:
                    return o0;
            }
        }
    }

    /** d(Lio/sentry/q2;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V */
    public static void d(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = api.io.sentry.cache.CacheUtils.b(arg1, arg3);
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg2 = api.io.sentry.SentryLevel.INFO;
                    iA2 = 0;
                    arg3 = null;
                    arg3 = new api.java.lang.Object[iA2];
                    arg4 = "Cache dir is not set, cannot store in scope cache";
                    ((api.io.sentry.ILogger) arg1).c(arg2, arg4, arg3);
                    return;
                case 2:
                    o0 = api.java.io.File.$allocate();
                    ((api.java.io.File) o0).$init(arg3, arg4);
                    iA2 = ((api.java.io.File) o0).exists();
                    if (iA2 == 0) { block = 5; continue; }
                case 3:
                    arg3 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o1 = api.io.sentry.SentryLevel.DEBUG;
                    o2 = "Overwriting %s in scope cache";
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) arg4};
                    ((api.io.sentry.ILogger) arg3).c(o1, o2, o3);
                    iA2 = ((api.java.io.File) o0).delete();
                    if (iA2 != 0) { block = 5; continue; }
                case 4:
                    arg3 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = ((api.java.io.File) o0).getAbsolutePath();
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o3 = "Failed to delete: %s";
                    ((api.io.sentry.ILogger) arg3).c(o1, o3, o2);
                case 5:
                    try {
                        arg3 = api.java.io.FileOutputStream.$allocate();
                        ((api.java.io.FileOutputStream) arg3).$init(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 6:
                    try {
                        o0 = api.java.io.BufferedWriter.$allocate();
                        o1 = api.java.io.OutputStreamWriter.$allocate();
                        o2 = api.io.sentry.cache.CacheUtils.a;
                        ((api.java.io.OutputStreamWriter) o1).$init$2(arg3, o2);
                        ((api.java.io.BufferedWriter) o0).$init(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 7:
                    try {
                        o1 = ((api.io.sentry.SentryOptions) arg1).getSerializer();
                        ((api.io.sentry.ISerializer) o1).a(arg2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 8:
                    try {
                        ((api.java.io.Writer) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        ((api.java.io.OutputStream) arg3).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 25; continue;
                case 11:
                    arg2 = caughtError;
                    block = 24; continue;
                case 12:
                    arg2 = caughtError;
                    block = 19; continue;
                case 13:
                    arg2 = caughtError;
                case 14:
                    try {
                        ((api.java.io.Writer) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    block = 18; continue;
                case 16:
                    o0 = caughtError;
                case 17:
                    try {
                        ((api.java.lang.Throwable) arg2).addSuppressed(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 18:
                    try {
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 19:
                    try {
                        ((api.java.io.OutputStream) arg3).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 20:
                    block = 23; continue;
                case 21:
                    arg3 = caughtError;
                case 22:
                    try {
                        ((api.java.lang.Throwable) arg2).addSuppressed(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 23:
                    try {
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 24:
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    arg3 = api.io.sentry.SentryLevel.ERROR;
                    o0 = "Error persisting entity: %s";
                    arg4 = new api.java.lang.Object[] {(api.java.lang.Object) arg4};
                    ((api.io.sentry.ILogger) arg1).a(arg3, arg2, o0, arg4);
                case 25:
                    return;
            }
        }
    }
}
