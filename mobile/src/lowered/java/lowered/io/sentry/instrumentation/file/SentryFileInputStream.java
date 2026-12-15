package lowered.io.sentry.instrumentation.file;

/** SentryFileInputStream.java (io.sentry.instrumentation.file.h) */
public final class SentryFileInputStream {
    /** Ljava/io/FileInputStream; */
    public Object e;
    /** Lio/sentry/instrumentation/file/a; */
    public Object i;

    /** <init>(Lio/sentry/instrumentation/file/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.io.sentry.instrumentation.file.FileInputStreamInitData) arg1).c;
        o0 = api.io.sentry.instrumentation.file.SentryFileInputStream.K(o0);
        ((api.java.io.FileInputStream) self).$init$3(o0);
        o0 = api.io.sentry.instrumentation.file.FileIOSpanManager.$allocate();
        o1 = ((api.io.sentry.instrumentation.file.FileInputStreamInitData) arg1).b;
        o2 = ((api.io.sentry.instrumentation.file.FileInputStreamInitData) arg1).a;
        o3 = ((api.io.sentry.instrumentation.file.FileInputStreamInitData) arg1).d;
        ((api.io.sentry.instrumentation.file.FileIOSpanManager) o0).$init(o1, o2, o3);
        ((api.io.sentry.instrumentation.file.SentryFileInputStream) self).i = o0;
        arg1 = ((api.io.sentry.instrumentation.file.FileInputStreamInitData) arg1).c;
        ((api.io.sentry.instrumentation.file.SentryFileInputStream) self).e = arg1;
        return;
    }

    /** <init>(Lio/sentry/instrumentation/file/b;Lio/sentry/instrumentation/file/h$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.instrumentation.file.SentryFileInputStream) self).$init(arg1);
        return;
    }

    /** <init>(Lio/sentry/instrumentation/file/b;Ljava/io/FileDescriptor;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        ((api.java.io.FileInputStream) self).$init$3(arg2);
        arg2 = api.io.sentry.instrumentation.file.FileIOSpanManager.$allocate();
        o0 = ((api.io.sentry.instrumentation.file.FileInputStreamInitData) arg1).b;
        o1 = ((api.io.sentry.instrumentation.file.FileInputStreamInitData) arg1).a;
        o2 = ((api.io.sentry.instrumentation.file.FileInputStreamInitData) arg1).d;
        ((api.io.sentry.instrumentation.file.FileIOSpanManager) arg2).$init(o0, o1, o2);
        ((api.io.sentry.instrumentation.file.SentryFileInputStream) self).i = arg2;
        arg1 = ((api.io.sentry.instrumentation.file.FileInputStreamInitData) arg1).c;
        ((api.io.sentry.instrumentation.file.SentryFileInputStream) self).e = arg1;
        return;
    }

    /** <init>(Lio/sentry/instrumentation/file/b;Ljava/io/FileDescriptor;Lio/sentry/instrumentation/file/h$a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.instrumentation.file.SentryFileInputStream) self).$init(arg1, arg2);
        return;
    }

    /** D(Ljava/io/FileDescriptor;Ljava/io/FileInputStream;Lio/sentry/O;)Lio/sentry/instrumentation/file/b; */
    public static Object D(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.io.sentry.instrumentation.file.SentryFileInputStream.R(arg1, arg2, arg3);
        return arg1;
    }

    /** K(Ljava/io/FileInputStream;)Ljava/io/FileDescriptor; */
    public static Object K(Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.java.io.FileInputStream) arg1).getFD();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.java.io.FileNotFoundException.$allocate();
                    o0 = "No file descriptor";
                    ((api.java.io.FileNotFoundException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** N(Ljava/io/File;Ljava/io/FileInputStream;Lio/sentry/O;)Lio/sentry/instrumentation/file/b; */
    public static Object N(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "file.read";
                    o0 = api.io.sentry.instrumentation.file.FileIOSpanManager.d(arg3, o0);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.java.io.FileInputStream.$allocate();
                    ((api.java.io.FileInputStream) arg2).$init(arg1);
                case 2:
                    o1 = api.io.sentry.instrumentation.file.FileInputStreamInitData.$allocate();
                    arg3 = ((api.io.sentry.IHub) arg3).v();
                    ((api.io.sentry.instrumentation.file.FileInputStreamInitData) o1).$init(arg1, o0, arg2, arg3);
                    return o1;
            }
        }
    }

    /** R(Ljava/io/FileDescriptor;Ljava/io/FileInputStream;Lio/sentry/O;)Lio/sentry/instrumentation/file/b; */
    public static Object R(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "file.read";
                    o0 = api.io.sentry.instrumentation.file.FileIOSpanManager.d(arg3, o0);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.java.io.FileInputStream.$allocate();
                    ((api.java.io.FileInputStream) arg2).$init$3(arg1);
                case 2:
                    arg1 = api.io.sentry.instrumentation.file.FileInputStreamInitData.$allocate();
                    i1 = 0;
                    o1 = null;
                    arg3 = ((api.io.sentry.IHub) arg3).v();
                    ((api.io.sentry.instrumentation.file.FileInputStreamInitData) arg1).$init(o1, o0, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** f(Lio/sentry/instrumentation/file/h;[B)Ljava/lang/Integer; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.instrumentation.file.SentryFileInputStream) arg1).f0(arg2);
        return arg1;
    }

    /** i(Lio/sentry/instrumentation/file/h;[BII)Ljava/lang/Integer; */
    public static Object i(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        arg1 = ((api.io.sentry.instrumentation.file.SentryFileInputStream) arg1).l0(arg2, arg3, arg4);
        return arg1;
    }

    /** n(Lio/sentry/instrumentation/file/h;Ljava/util/concurrent/atomic/AtomicInteger;)Ljava/lang/Integer; */
    public static Object n(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.instrumentation.file.SentryFileInputStream) arg1).X(arg2);
        return arg1;
    }

    /** p(Lio/sentry/instrumentation/file/h;J)Ljava/lang/Long; */
    public static Object p(Object arg1, long arg2) throws Throwable {
        arg1 = ((api.io.sentry.instrumentation.file.SentryFileInputStream) arg1).p0(arg2);
        return arg1;
    }

    /** v(Ljava/io/File;Ljava/io/FileInputStream;Lio/sentry/O;)Lio/sentry/instrumentation/file/b; */
    public static Object v(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.io.sentry.instrumentation.file.SentryFileInputStream.N(arg1, arg2, arg3);
        return arg1;
    }

    /** X(Ljava/util/concurrent/atomic/AtomicInteger;)Ljava/lang/Integer; */
    public static Object X(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.instrumentation.file.SentryFileInputStream) self).e;
                    i0 = ((api.java.io.FileInputStream) o0).read();
                    ((api.java.util.concurrent.atomic.AtomicInteger) arg1).set(i0);
                    iA1 = -1;
                    if (i0 == iA1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    return arg1;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.io.sentry.instrumentation.file.SentryFileInputStream) self).i;
        o1 = ((api.io.sentry.instrumentation.file.SentryFileInputStream) self).e;
        ((api.io.sentry.instrumentation.file.FileIOSpanManager) o0).a(o1);
        return;
    }

    /** f0([B)Ljava/lang/Integer; */
    public static Object f0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.io.sentry.instrumentation.file.SentryFileInputStream) self).e;
        iA1 = ((api.java.io.FileInputStream) o0).read(arg1);
        arg1 = api.java.lang.Integer.valueOf(iA1);
        return arg1;
    }

    /** l0([BII)Ljava/lang/Integer; */
    public static Object l0(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.io.sentry.instrumentation.file.SentryFileInputStream) self).e;
        iA1 = ((api.java.io.FileInputStream) o0).read(arg1, arg2, arg3);
        arg1 = api.java.lang.Integer.valueOf(iA1);
        return arg1;
    }

    /** p0(J)Ljava/lang/Long; */
    public static Object p0(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.io.sentry.instrumentation.file.SentryFileInputStream) self).e;
        arg1 = ((api.java.io.FileInputStream) o0).skip(arg1);
        oA1 = api.java.lang.Long.valueOf(arg1);
        return oA1;
    }

    /** read()I */
    public static int read(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        o0 = api.java.util.concurrent.atomic.AtomicInteger.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.util.concurrent.atomic.AtomicInteger) o0).$init(i1);
        o1 = ((api.io.sentry.instrumentation.file.SentryFileInputStream) self).i;
        o2 = api.io.sentry.instrumentation.file.g.$allocate();
        ((api.io.sentry.instrumentation.file.g) o2).$init(self, o0);
        ((api.io.sentry.instrumentation.file.FileIOSpanManager) o1).c(o2);
        i0 = ((api.java.util.concurrent.atomic.AtomicInteger) o0).get();
        return i0;
    }

    /** read([B)I */
    public static int read$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = ((api.io.sentry.instrumentation.file.SentryFileInputStream) self).i;
        o1 = api.io.sentry.instrumentation.file.f.$allocate();
        ((api.io.sentry.instrumentation.file.f) o1).$init(self, arg1);
        arg1 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) o0).c(o1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
        iA1 = ((api.java.lang.Integer) arg1).intValue();
        return iA1;
    }

    /** read([BII)I */
    public static int read$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = ((api.io.sentry.instrumentation.file.SentryFileInputStream) self).i;
        o1 = api.io.sentry.instrumentation.file.e.$allocate();
        ((api.io.sentry.instrumentation.file.e) o1).$init(self, arg1, arg2, arg3);
        arg1 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) o0).c(o1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
        iA1 = ((api.java.lang.Integer) arg1).intValue();
        return iA1;
    }

    /** skip(J)J */
    public static long skip(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.io.sentry.instrumentation.file.SentryFileInputStream) self).i;
        o1 = api.io.sentry.instrumentation.file.d.$allocate();
        ((api.io.sentry.instrumentation.file.d) o1).$init(self, arg1);
        oA1 = ((api.io.sentry.instrumentation.file.FileIOSpanManager) o0).c(o1);
        oA1 = bridge.Runtime.cast(oA1, api.java.lang.Long.class);
        arg1 = ((api.java.lang.Long) oA1).longValue();
        return arg1;
    }
}
