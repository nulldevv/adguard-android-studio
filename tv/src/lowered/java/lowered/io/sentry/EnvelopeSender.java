package lowered.io.sentry;

/** EnvelopeSender.java (io.sentry.x) */
public final class EnvelopeSender {
    /** Lio/sentry/O; */
    public Object e;
    /** Lio/sentry/Z; */
    public Object f;
    /** Lio/sentry/ILogger; */
    public Object g;

    /** <init>(Lio/sentry/O;Lio/sentry/Z;Lio/sentry/ILogger;JI)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, long arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA4 = null;
        int i5 = 0;
        long l3 = 0L;
        o0 = self;
        o1 = arg1;
        o2 = arg3;
        l3 = arg4;
        i5 = arg5;
        ((api.io.sentry.DirectoryProcessor) o0).$init(o1, o2, l3, i5);
        oA4 = "Hub is required.";
        arg1 = api.io.sentry.util.Objects.c(arg1, oA4);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.IHub.class);
        ((api.io.sentry.EnvelopeSender) self).e = arg1;
        arg1 = "Serializer is required.";
        arg1 = api.io.sentry.util.Objects.c(arg2, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.ISerializer.class);
        ((api.io.sentry.EnvelopeSender) self).f = arg1;
        arg1 = "Logger is required.";
        arg1 = api.io.sentry.util.Objects.c(arg3, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.ILogger.class);
        ((api.io.sentry.EnvelopeSender) self).g = arg1;
        return;
    }

    /** g(Lio/sentry/x;Lio/sentry/hints/i;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.EnvelopeSender) arg1).j(arg2);
        return;
    }

    /** h(Lio/sentry/x;Ljava/io/File;Lio/sentry/hints/k;)V */
    public static void h(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.EnvelopeSender) arg1).l(arg2, arg3);
        return;
    }

    /** i(Lio/sentry/x;Ljava/lang/Throwable;Ljava/io/File;Lio/sentry/hints/k;)V */
    public static void i(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.io.sentry.EnvelopeSender) arg1).k(arg2, arg3, arg4);
        return;
    }

    /** a(Ljava/lang/String;Lio/sentry/C;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "Path is required.";
        api.io.sentry.util.Objects.c(arg1, o0);
        o0 = api.java.io.File.$allocate();
        ((api.java.io.File) o0).$init(arg1);
        ((api.io.sentry.EnvelopeSender) self).f(o0, arg2);
        return;
    }

    /** c(Ljava/lang/String;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ".envelope";
        iA1 = ((api.java.lang.String) arg1).endsWith(o0);
        return iA1;
    }

    /** e(Ljava/io/File;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.DirectoryProcessor) self).$parent$e(arg1);
        return;
    }

    /** f(Ljava/io/File;Lio/sentry/C;)V */
    public static void f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.hints.Retryable.class;
                    i1 = ((api.java.io.File) arg1).isFile();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.io.sentry.EnvelopeSender) self).g;
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o1 = "\'%s\' is not a file.";
                    ((api.io.sentry.ILogger) arg2).c(o0, o1, arg1);
                    return;
                case 2:
                    o1 = ((api.java.io.File) arg1).getName();
                    i1 = ((api.io.sentry.EnvelopeSender) self).c(o1);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    arg2 = ((api.io.sentry.EnvelopeSender) self).g;
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o1 = "File \'%s\' doesn\'t match extension expected.";
                    ((api.io.sentry.ILogger) arg2).c(o0, o1, arg1);
                    return;
                case 4:
                    o1 = ((api.java.io.File) arg1).getParentFile();
                    i1 = ((api.java.io.File) o1).canWrite();
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    arg2 = ((api.io.sentry.EnvelopeSender) self).g;
                    o0 = api.io.sentry.SentryLevel.WARNING;
                    arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o1 = "File \'%s\' cannot be deleted so it will not be processed.";
                    ((api.io.sentry.ILogger) arg2).c(o0, o1, arg1);
                    return;
                case 6:
                    try {
                        o1 = api.java.io.BufferedInputStream.$allocate();
                        o2 = api.java.io.FileInputStream.$allocate();
                        ((api.java.io.FileInputStream) o2).$init(arg1);
                        ((api.java.io.BufferedInputStream) o1).$init(o2);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 17; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 7:
                    try {
                        o2 = ((api.io.sentry.EnvelopeSender) self).f;
                        o2 = ((api.io.sentry.ISerializer) o2).d(o1);
                        if (o2 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        o2 = ((api.io.sentry.EnvelopeSender) self).g;
                        o3 = api.io.sentry.SentryLevel.ERROR;
                        o4 = "Failed to deserialize cached envelope %s";
                        o5 = ((api.java.io.File) arg1).getAbsolutePath();
                        o5 = new api.java.lang.Object[] {(api.java.lang.Object) o5};
                        ((api.io.sentry.ILogger) o2).c(o3, o4, o5);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        o2 = caughtError;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        o3 = ((api.io.sentry.EnvelopeSender) self).e;
                        ((api.io.sentry.IHub) o3).m(o2, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        o2 = api.io.sentry.hints.Flushable.class;
                        o3 = ((api.io.sentry.EnvelopeSender) self).g;
                        o4 = api.io.sentry.u.$allocate();
                        ((api.io.sentry.u) o4).$init(self);
                        api.io.sentry.util.HintUtils.q(arg2, o2, o3, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    try {
                        ((api.java.io.InputStream) o1).close();
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 17; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 13:
                    o1 = ((api.io.sentry.EnvelopeSender) self).g;
                    o2 = api.io.sentry.v.$allocate();
                    ((api.io.sentry.v) o2).$init(self, arg1);
                case 14:
                    api.io.sentry.util.HintUtils.q(arg2, o0, o1, o2);
                    block = 30; continue;
                case 15:
                    o1 = caughtError;
                    block = 23; continue;
                case 16:
                    o1 = caughtError;
                    block = 26; continue;
                case 17:
                    o1 = caughtError;
                    block = 28; continue;
                case 18:
                    try {
                        ((api.java.io.InputStream) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 19:
                    block = 22; continue;
                case 20:
                    o1 = caughtError;
                case 21:
                    try {
                        ((api.java.lang.Throwable) o2).addSuppressed(o1);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 17; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 22:
                    try {
                        throw (Throwable) o2;
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 17; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 23:
                    try {
                        o2 = ((api.io.sentry.EnvelopeSender) self).g;
                        o3 = api.io.sentry.SentryLevel.ERROR;
                        o4 = "Failed to capture cached envelope %s";
                        o5 = ((api.java.io.File) arg1).getAbsolutePath();
                        o5 = new api.java.lang.Object[] {(api.java.lang.Object) o5};
                        ((api.io.sentry.ILogger) o2).a(o3, o1, o4, o5);
                        o2 = ((api.io.sentry.EnvelopeSender) self).g;
                        o3 = api.io.sentry.w.$allocate();
                        ((api.io.sentry.w) o3).$init(self, o1, arg1);
                        api.io.sentry.util.HintUtils.q(arg2, o0, o2, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 24:
                    o1 = ((api.io.sentry.EnvelopeSender) self).g;
                    o2 = api.io.sentry.v.$allocate();
                    ((api.io.sentry.v) o2).$init(self, arg1);
                    block = 14; continue;
                case 25:
                    o1 = caughtError;
                    block = 31; continue;
                case 26:
                    try {
                        o2 = ((api.io.sentry.EnvelopeSender) self).g;
                        o3 = api.io.sentry.SentryLevel.ERROR;
                        o4 = "I/O on file \'%s\' failed.";
                        o5 = ((api.java.io.File) arg1).getAbsolutePath();
                        o5 = new api.java.lang.Object[] {(api.java.lang.Object) o5};
                        ((api.io.sentry.ILogger) o2).a(o3, o1, o4, o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 27:
                    o1 = ((api.io.sentry.EnvelopeSender) self).g;
                    o2 = api.io.sentry.v.$allocate();
                    ((api.io.sentry.v) o2).$init(self, arg1);
                    block = 14; continue;
                case 28:
                    try {
                        o2 = ((api.io.sentry.EnvelopeSender) self).g;
                        o3 = api.io.sentry.SentryLevel.ERROR;
                        o4 = "File \'%s\' cannot be found.";
                        o5 = ((api.java.io.File) arg1).getAbsolutePath();
                        o5 = new api.java.lang.Object[] {(api.java.lang.Object) o5};
                        ((api.io.sentry.ILogger) o2).a(o3, o1, o4, o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 29:
                    o1 = ((api.io.sentry.EnvelopeSender) self).g;
                    o2 = api.io.sentry.v.$allocate();
                    ((api.io.sentry.v) o2).$init(self, arg1);
                    block = 14; continue;
                case 30:
                    return;
                case 31:
                    o2 = ((api.io.sentry.EnvelopeSender) self).g;
                    o3 = api.io.sentry.v.$allocate();
                    ((api.io.sentry.v) o3).$init(self, arg1);
                    api.io.sentry.util.HintUtils.q(arg2, o0, o2, o3);
                    throw (Throwable) o1;
            }
        }
    }

    /** j(Lio/sentry/hints/i;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.io.sentry.hints.Flushable) arg1).e();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.io.sentry.EnvelopeSender) self).g;
                    o0 = api.io.sentry.SentryLevel.WARNING;
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.Object[i1];
                    o2 = "Timed out waiting for envelope submission.";
                    ((api.io.sentry.ILogger) arg1).c(o0, o2, o1);
                case 2:
                    return;
            }
        }
    }

    /** k(Ljava/lang/Throwable;Ljava/io/File;Lio/sentry/hints/k;)V */
    public static void k(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.hints.Retryable) arg3).c(i0);
        arg3 = ((api.io.sentry.EnvelopeSender) self).g;
        o0 = api.io.sentry.SentryLevel.INFO;
        arg2 = ((api.java.io.File) arg2).getAbsolutePath();
        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
        o1 = "File \'%s\' won\'t retry.";
        ((api.io.sentry.ILogger) arg3).a(o0, arg1, o1, arg2);
        return;
    }

    /** l(Ljava/io/File;Lio/sentry/hints/k;)V */
    public static void l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.io.sentry.hints.Retryable) arg2).a();
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    arg2 = "after trying to capture it";
                    ((api.io.sentry.EnvelopeSender) self).m(arg1, arg2);
                    arg2 = ((api.io.sentry.EnvelopeSender) self).g;
                    o0 = api.io.sentry.SentryLevel.DEBUG;
                    arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o1 = "Deleted file %s.";
                    ((api.io.sentry.ILogger) arg2).c(o0, o1, arg1);
                    block = 3; continue;
                case 2:
                    arg2 = ((api.io.sentry.EnvelopeSender) self).g;
                    o0 = api.io.sentry.SentryLevel.INFO;
                    arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o1 = "File not deleted since retry was marked. %s.";
                    ((api.io.sentry.ILogger) arg2).c(o0, o1, arg1);
                case 3:
                    return;
            }
        }
    }

    /** m(Ljava/io/File;Ljava/lang/String;)V */
    public static void m(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Failed to delete \'%s\' %s";
                case 1:
                    try {
                        i1 = ((api.java.io.File) arg1).delete();
                        if (i1 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.io.sentry.EnvelopeSender) self).g;
                        o2 = api.io.sentry.SentryLevel.ERROR;
                        o3 = ((api.java.io.File) arg1).getAbsolutePath();
                        o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3, (api.java.lang.Object) arg2};
                        ((api.io.sentry.ILogger) o1).c(o2, o0, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = caughtError;
                    o2 = ((api.io.sentry.EnvelopeSender) self).g;
                    o3 = api.io.sentry.SentryLevel.ERROR;
                    arg1 = ((api.java.io.File) arg1).getAbsolutePath();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2};
                    ((api.io.sentry.ILogger) o2).a(o3, o1, o0, arg1);
                case 5:
                    return;
            }
        }
    }
}
