package lowered.io.sentry;

/** DirectoryProcessor.java (io.sentry.p) */
public abstract class DirectoryProcessor {
    /** Lio/sentry/O; */
    public Object a;
    /** Lio/sentry/ILogger; */
    public Object b;
    public long c;
    /** Ljava/util/Queue; */
    public Object d;

    /** c(Ljava/lang/String;)Z */
    public abstract boolean c(String arg1);

    /** f(Ljava/io/File;Lio/sentry/C;)V */
    public abstract void f(Object arg1, Object arg2);

    /** <init>(Lio/sentry/O;Lio/sentry/ILogger;JI)V */
    public static void initialize(Object self, Object arg1, Object arg2, long arg3, int arg4) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.DirectoryProcessor) self).a = arg1;
        ((api.io.sentry.DirectoryProcessor) self).b = arg2;
        ((api.io.sentry.DirectoryProcessor) self).c = arg3;
        arg1 = api.io.sentry.CircularFifoQueue.$allocate();
        ((api.io.sentry.CircularFifoQueue) arg1).$init(arg4);
        arg1 = api.io.sentry.SynchronizedQueue.c(arg1);
        ((api.io.sentry.DirectoryProcessor) self).d = arg1;
        return;
    }

    /** b(Lio/sentry/p;Ljava/io/File;Ljava/lang/String;)Z */
    public static int b(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.io.sentry.DirectoryProcessor) arg1).d(arg2, arg3);
        return iA0;
    }

    /** d(Ljava/io/File;Ljava/lang/String;)Z */
    public static int d(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.io.sentry.DirectoryProcessor) self).c(arg2);
        return iA1;
    }

    /** e(Ljava/io/File;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        long l3 = 0L, l7 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.io.sentry.DirectoryProcessor) self).b;
                        o1 = api.io.sentry.SentryLevel.DEBUG;
                        o2 = "Processing dir. %s";
                        o3 = ((api.java.io.File) arg1).getAbsolutePath();
                        o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                        ((api.io.sentry.ILogger) o0).c(o1, o2, o3);
                        i0 = ((api.java.io.File) arg1).exists();
                        if (i0 != 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        o0 = ((api.io.sentry.DirectoryProcessor) self).b;
                        o1 = api.io.sentry.SentryLevel.WARNING;
                        o2 = "Directory \'%s\' doesn\'t exist. No cached events to send.";
                        o3 = ((api.java.io.File) arg1).getAbsolutePath();
                        o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                        ((api.io.sentry.ILogger) o0).c(o1, o2, o3);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = caughtError;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        i0 = ((api.java.io.File) arg1).isDirectory();
                        if (i0 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.io.sentry.DirectoryProcessor) self).b;
                        o1 = api.io.sentry.SentryLevel.ERROR;
                        o2 = "Cache dir %s is not a directory.";
                        o3 = ((api.java.io.File) arg1).getAbsolutePath();
                        o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                        ((api.io.sentry.ILogger) o0).c(o1, o2, o3);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.java.io.File) arg1).listFiles();
                        if (o0 != null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.io.sentry.DirectoryProcessor) self).b;
                        o1 = api.io.sentry.SentryLevel.ERROR;
                        o2 = "Cache dir %s is null.";
                        o3 = ((api.java.io.File) arg1).getAbsolutePath();
                        o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                        ((api.io.sentry.ILogger) o0).c(o1, o2, o3);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 7:
                    try {
                        o2 = api.io.sentry.o.$allocate();
                        ((api.io.sentry.o) o2).$init(self);
                        o2 = ((api.java.io.File) arg1).listFiles(o2);
                        o3 = ((api.io.sentry.DirectoryProcessor) self).b;
                        o4 = "Processing %d items from cache dir %s";
                        i5 = 0;
                        o5 = null;
                        if (o2 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 8:
                    try {
                        i2 = java.lang.reflect.Array.getLength(o2);
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 9:
                    try {
                        i2 = i5;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 10:
                    try {
                        o2 = api.java.lang.Integer.valueOf(i2);
                        o6 = ((api.java.io.File) arg1).getAbsolutePath();
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o6};
                        ((api.io.sentry.ILogger) o3).c(o1, o4, o2);
                        i1 = java.lang.reflect.Array.getLength(o0);
                        i2 = i5;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 11:
                    try {
                        if (i2 >= i1) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 12:
                    try {
                        o3 = ((Object[]) o0)[i2];
                        i4 = ((api.java.io.File) o3).isFile();
                        if (i4 != 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 13:
                    try {
                        o4 = ((api.io.sentry.DirectoryProcessor) self).b;
                        o6 = api.io.sentry.SentryLevel.DEBUG;
                        o7 = "File %s is not a File.";
                        o3 = ((api.java.io.File) o3).getAbsolutePath();
                        o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                        ((api.io.sentry.ILogger) o4).c(o6, o7, o3);
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 14:
                    try {
                        o10 = ((api.java.io.File) o3).getAbsolutePath();
                        o4 = ((api.io.sentry.DirectoryProcessor) self).d;
                        i4 = ((api.java.util.Collection) o4).contains(o10);
                        if (i4 == 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 15:
                    try {
                        o3 = ((api.io.sentry.DirectoryProcessor) self).b;
                        o4 = api.io.sentry.SentryLevel.DEBUG;
                        o6 = "File \'%s\' has already been processed so it will not be processed again.";
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o10};
                        ((api.io.sentry.ILogger) o3).c(o4, o6, o7);
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 16:
                    try {
                        o4 = ((api.io.sentry.DirectoryProcessor) self).a;
                        o4 = ((api.io.sentry.IHub) o4).d();
                        if (o4 == null) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 17:
                    try {
                        o6 = api.io.sentry.DataCategory.All;
                        i4 = ((api.io.sentry.transport.RateLimiter) o4).N(o6);
                        if (i4 == 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 18:
                    try {
                        o0 = ((api.io.sentry.DirectoryProcessor) self).b;
                        o1 = api.io.sentry.SentryLevel.INFO;
                        o2 = "DirectoryProcessor, rate limiting active.";
                        o3 = new api.java.lang.Object[i5];
                        ((api.io.sentry.ILogger) o0).c(o1, o2, o3);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 19:
                    try {
                        o4 = ((api.io.sentry.DirectoryProcessor) self).b;
                        o6 = api.io.sentry.SentryLevel.DEBUG;
                        o7 = "Processing file: %s";
                        o8 = new api.java.lang.Object[] {(api.java.lang.Object) o10};
                        ((api.io.sentry.ILogger) o4).c(o6, o7, o8);
                        o4 = api.io.sentry.DirectoryProcessor$a.$allocate();
                        l7 = ((api.io.sentry.DirectoryProcessor) self).c;
                        o9 = ((api.io.sentry.DirectoryProcessor) self).b;
                        o11 = ((api.io.sentry.DirectoryProcessor) self).d;
                        o6 = o4;
                        ((api.io.sentry.DirectoryProcessor$a) o6).$init(l7, o9, o10, o11);
                        o4 = api.io.sentry.util.HintUtils.e(o4);
                        ((api.io.sentry.DirectoryProcessor) self).f(o3, o4);
                        l3 = 100L;
                        api.java.lang.Thread.sleep(l3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 20:
                    i2 = i2 + 1;
                    block = 11; continue;
                case 21:
                    o1 = ((api.io.sentry.DirectoryProcessor) self).b;
                    o2 = api.io.sentry.SentryLevel.ERROR;
                    arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o3 = "Failed processing \'%s\'";
                    ((api.io.sentry.ILogger) o1).a(o2, o0, o3, arg1);
                case 22:
                    return;
            }
        }
    }
}
