package lowered.io.sentry;

/** PreviousSessionFinalizer.java (io.sentry.T0) */
public final class PreviousSessionFinalizer {
    /** Ljava/nio/charset/Charset; */
    public static Object j;
    /** Lio/sentry/q2; */
    public Object e;
    /** Lio/sentry/O; */
    public Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "UTF-8";
        o0 = api.java.nio.charset.Charset.forName(o0);
        api.io.sentry.PreviousSessionFinalizer.j = o0;
        return;
    }

    /** <init>(Lio/sentry/q2;Lio/sentry/O;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.PreviousSessionFinalizer) self).e = arg1;
        ((api.io.sentry.PreviousSessionFinalizer) self).i = arg2;
        return;
    }

    /** a(Ljava/io/File;)Ljava/util/Date; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.io.BufferedReader.$allocate();
                        o1 = api.java.io.InputStreamReader.$allocate();
                        o2 = api.java.io.FileInputStream.$allocate();
                        ((api.java.io.FileInputStream) o2).$init(arg1);
                        arg1 = api.io.sentry.PreviousSessionFinalizer.j;
                        ((api.java.io.InputStreamReader) o1).$init(o2, arg1);
                        ((api.java.io.BufferedReader) o0).$init(o1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        arg1 = ((api.java.io.BufferedReader) o0).readLine();
                        o1 = ((api.io.sentry.PreviousSessionFinalizer) self).e;
                        o1 = ((api.io.sentry.SentryOptions) o1).getLogger();
                        o2 = api.io.sentry.SentryLevel.DEBUG;
                        o3 = "Crash marker file has %s timestamp.";
                        o4 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                        ((api.io.sentry.ILogger) o1).c(o2, o3, o4);
                        arg1 = api.io.sentry.DateUtils.e(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        ((api.java.io.BufferedReader) o0).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    block = 12; continue;
                case 5:
                    arg1 = caughtError;
                    block = 13; continue;
                case 6:
                    arg1 = caughtError;
                case 7:
                    try {
                        ((api.java.io.BufferedReader) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 11; continue;
                case 9:
                    o0 = caughtError;
                case 10:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    try {
                        throw (Throwable) arg1;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 12:
                    o0 = ((api.io.sentry.PreviousSessionFinalizer) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Object[i2];
                    o3 = "Error converting the crash timestamp.";
                    ((api.io.sentry.ILogger) o0).a(o1, arg1, o3, o2);
                    block = 14; continue;
                case 13:
                    o0 = ((api.io.sentry.PreviousSessionFinalizer) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o1 = api.io.sentry.SentryLevel.ERROR;
                    o2 = "Error reading the crash marker file.";
                    ((api.io.sentry.ILogger) o0).b(o1, o2, arg1);
                case 14:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.PreviousSessionFinalizer) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getCacheDirPath();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.io.sentry.PreviousSessionFinalizer) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o2 = api.io.sentry.SentryLevel.INFO;
                    o3 = "Cache dir is not set, not finalizing the previous session.";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) o0).c(o2, o3, o1);
                    return;
                case 2:
                    o2 = ((api.io.sentry.PreviousSessionFinalizer) self).e;
                    i2 = ((api.io.sentry.SentryOptions) o2).isEnableAutoSessionTracking();
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.io.sentry.PreviousSessionFinalizer) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o2 = api.io.sentry.SentryLevel.DEBUG;
                    o3 = "Session tracking is disabled, bailing from previous session finalizer.";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) o0).c(o2, o3, o1);
                    return;
                case 4:
                    o2 = ((api.io.sentry.PreviousSessionFinalizer) self).e;
                    o2 = ((api.io.sentry.SentryOptions) o2).getEnvelopeDiskCache();
                    i3 = (o2 instanceof api.io.sentry.cache.EnvelopeCache ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.cache.EnvelopeCache.class);
                    i2 = ((api.io.sentry.cache.EnvelopeCache) o2).G();
                    if (i2 != 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.io.sentry.PreviousSessionFinalizer) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o2 = api.io.sentry.SentryLevel.WARNING;
                    o3 = "Timed out waiting to flush previous session to its own file in session finalizer.";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) o0).c(o2, o3, o1);
                    return;
                case 7:
                    o0 = api.io.sentry.cache.EnvelopeCache.B(o0);
                    o2 = ((api.io.sentry.PreviousSessionFinalizer) self).e;
                    o2 = ((api.io.sentry.SentryOptions) o2).getSerializer();
                    i3 = ((api.java.io.File) o0).exists();
                    if (i3 == 0) { block = 31; continue; }
                case 8:
                    o3 = ((api.io.sentry.PreviousSessionFinalizer) self).e;
                    o3 = ((api.io.sentry.SentryOptions) o3).getLogger();
                    o4 = api.io.sentry.SentryLevel.WARNING;
                    o5 = "Current session is not ended, we\'d need to end it.";
                    o6 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) o3).c(o4, o5, o6);
                case 9:
                    try {
                        o3 = api.java.io.BufferedReader.$allocate();
                        o4 = api.java.io.InputStreamReader.$allocate();
                        o5 = api.java.io.FileInputStream.$allocate();
                        ((api.java.io.FileInputStream) o5).$init(o0);
                        o6 = api.io.sentry.PreviousSessionFinalizer.j;
                        ((api.java.io.InputStreamReader) o4).$init(o5, o6);
                        ((api.java.io.BufferedReader) o3).$init(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 10:
                    try {
                        o4 = api.io.sentry.Session.class;
                        o4 = ((api.io.sentry.ISerializer) o2).c(o3, o4);
                        o4 = bridge.Runtime.cast(o4, api.io.sentry.Session.class);
                        if (o4 != null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    try {
                        o2 = ((api.io.sentry.PreviousSessionFinalizer) self).e;
                        o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                        o4 = api.io.sentry.SentryLevel.ERROR;
                        o5 = "Stream from path %s resulted in a null envelope.";
                        o6 = ((api.java.io.File) o0).getAbsolutePath();
                        o6 = new api.java.lang.Object[] {(api.java.lang.Object) o6};
                        ((api.io.sentry.ILogger) o2).c(o4, o5, o6);
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o2 = caughtError;
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 13:
                    try {
                        o5 = api.java.io.File.$allocate();
                        o6 = ((api.io.sentry.PreviousSessionFinalizer) self).e;
                        o6 = ((api.io.sentry.SentryOptions) o6).getCacheDirPath();
                        o7 = ".sentry-native/last_crash";
                        ((api.java.io.File) o5).$init$2(o6, o7);
                        i6 = ((api.java.io.File) o5).exists();
                        i7 = 0;
                        o7 = null;
                        if (i6 == 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    try {
                        o6 = ((api.io.sentry.PreviousSessionFinalizer) self).e;
                        o6 = ((api.io.sentry.SentryOptions) o6).getLogger();
                        o8 = api.io.sentry.SentryLevel.INFO;
                        o9 = "Crash marker file exists, last Session is gonna be Crashed.";
                        o10 = new api.java.lang.Object[i1];
                        ((api.io.sentry.ILogger) o6).c(o8, o9, o10);
                        o6 = ((api.io.sentry.PreviousSessionFinalizer) self).a(o5);
                        i8 = ((api.java.io.File) o5).delete();
                        if (i8 != 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 15:
                    try {
                        o8 = ((api.io.sentry.PreviousSessionFinalizer) self).e;
                        o8 = ((api.io.sentry.SentryOptions) o8).getLogger();
                        o9 = api.io.sentry.SentryLevel.ERROR;
                        o10 = "Failed to delete the crash marker file. %s.";
                        o5 = ((api.java.io.File) o5).getAbsolutePath();
                        o5 = new api.java.lang.Object[] {(api.java.lang.Object) o5};
                        ((api.io.sentry.ILogger) o8).c(o9, o10, o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 16:
                    try {
                        o5 = api.io.sentry.Session$b.Crashed;
                        i8 = 1;
                        ((api.io.sentry.Session) o4).p(o5, o7, i8);
                        o7 = o6;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 17:
                    try {
                        o5 = ((api.io.sentry.Session) o4).f();
                        if (o5 != null) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 18:
                    try {
                        ((api.io.sentry.Session) o4).d(o7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 19:
                    try {
                        o5 = ((api.io.sentry.PreviousSessionFinalizer) self).e;
                        o5 = ((api.io.sentry.SentryOptions) o5).getSdkVersion();
                        o2 = api.io.sentry.SentryEnvelope.a(o2, o4, o5);
                        o4 = ((api.io.sentry.PreviousSessionFinalizer) self).i;
                        ((api.io.sentry.IHub) o4).o(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 20:
                    try {
                        ((api.java.io.Reader) o3).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 21:
                    block = 29; continue;
                case 22:
                    o2 = caughtError;
                    block = 28; continue;
                case 23:
                    try {
                        ((api.java.io.Reader) o3).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 24:
                    block = 27; continue;
                case 25:
                    o3 = caughtError;
                case 26:
                    try {
                        ((api.java.lang.Throwable) o2).addSuppressed(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 27:
                    try {
                        throw (Throwable) o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 28:
                    o3 = ((api.io.sentry.PreviousSessionFinalizer) self).e;
                    o3 = ((api.io.sentry.SentryOptions) o3).getLogger();
                    o4 = api.io.sentry.SentryLevel.ERROR;
                    o5 = "Error processing previous session.";
                    ((api.io.sentry.ILogger) o3).b(o4, o5, o2);
                case 29:
                    i0 = ((api.java.io.File) o0).delete();
                    if (i0 != 0) { block = 31; continue; }
                case 30:
                    o0 = ((api.io.sentry.PreviousSessionFinalizer) self).e;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o2 = api.io.sentry.SentryLevel.WARNING;
                    o3 = "Failed to delete the previous session file.";
                    o1 = new api.java.lang.Object[i1];
                    ((api.io.sentry.ILogger) o0).c(o2, o3, o1);
                case 31:
                    return;
            }
        }
    }
}
