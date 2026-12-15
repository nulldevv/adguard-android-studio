package lowered.io.sentry.instrumentation.file;

/** SentryFileOutputStream.java (io.sentry.instrumentation.file.l) */
public final class SentryFileOutputStream {
    /** Ljava/io/FileOutputStream; */
    public Object e;
    /** Lio/sentry/instrumentation/file/a; */
    public Object i;

    /** <init>(Lio/sentry/instrumentation/file/c;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.io.sentry.instrumentation.file.FileOutputStreamInitData) arg1).d;
        o0 = api.io.sentry.instrumentation.file.SentryFileOutputStream.D(o0);
        ((api.java.io.FileOutputStream) self).$init$2(o0);
        o0 = api.io.sentry.instrumentation.file.FileIOSpanManager.$allocate();
        o1 = ((api.io.sentry.instrumentation.file.FileOutputStreamInitData) arg1).b;
        o2 = ((api.io.sentry.instrumentation.file.FileOutputStreamInitData) arg1).a;
        o3 = ((api.io.sentry.instrumentation.file.FileOutputStreamInitData) arg1).e;
        ((api.io.sentry.instrumentation.file.FileIOSpanManager) o0).$init(o1, o2, o3);
        ((api.io.sentry.instrumentation.file.SentryFileOutputStream) self).i = o0;
        arg1 = ((api.io.sentry.instrumentation.file.FileOutputStreamInitData) arg1).d;
        ((api.io.sentry.instrumentation.file.SentryFileOutputStream) self).e = arg1;
        return;
    }

    /** <init>(Lio/sentry/instrumentation/file/c;Lio/sentry/instrumentation/file/l$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.instrumentation.file.SentryFileOutputStream) self).$init(arg1);
        return;
    }

    /** <init>(Lio/sentry/instrumentation/file/c;Ljava/io/FileDescriptor;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        ((api.java.io.FileOutputStream) self).$init$2(arg2);
        arg2 = api.io.sentry.instrumentation.file.FileIOSpanManager.$allocate();
        o0 = ((api.io.sentry.instrumentation.file.FileOutputStreamInitData) arg1).b;
        o1 = ((api.io.sentry.instrumentation.file.FileOutputStreamInitData) arg1).a;
        o2 = ((api.io.sentry.instrumentation.file.FileOutputStreamInitData) arg1).e;
        ((api.io.sentry.instrumentation.file.FileIOSpanManager) arg2).$init(o0, o1, o2);
        ((api.io.sentry.instrumentation.file.SentryFileOutputStream) self).i = arg2;
        arg1 = ((api.io.sentry.instrumentation.file.FileOutputStreamInitData) arg1).d;
        ((api.io.sentry.instrumentation.file.SentryFileOutputStream) self).e = arg1;
        return;
    }

    /** <init>(Lio/sentry/instrumentation/file/c;Ljava/io/FileDescriptor;Lio/sentry/instrumentation/file/l$a;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.io.sentry.instrumentation.file.SentryFileOutputStream) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Ljava/io/File;)V */
    public static void initialize$5(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o1 = api.io.sentry.HubAdapter.a();
        ((api.io.sentry.instrumentation.file.SentryFileOutputStream) self).$init(arg1, i0, o1);
        return;
    }

    /** <init>(Ljava/io/File;ZLio/sentry/O;)V */
    public static void initialize$6(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.io.sentry.instrumentation.file.SentryFileOutputStream.K(arg1, arg2, o0, arg3);
        ((api.io.sentry.instrumentation.file.SentryFileOutputStream) self).$init(arg1);
        return;
    }

    /** D(Ljava/io/FileOutputStream;)Ljava/io/FileDescriptor; */
    public static Object D(Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.java.io.FileOutputStream) arg1).getFD();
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

    /** K(Ljava/io/File;ZLjava/io/FileOutputStream;Lio/sentry/O;)Lio/sentry/instrumentation/file/c; */
    public static Object K(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "file.write";
                    o4 = api.io.sentry.instrumentation.file.FileIOSpanManager.d(arg4, o0);
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg3 = api.java.io.FileOutputStream.$allocate();
                    ((api.java.io.FileOutputStream) arg3).$init(arg1, arg2);
                case 2:
                    o5 = arg3;
                    arg3 = api.io.sentry.instrumentation.file.FileOutputStreamInitData.$allocate();
                    o6 = ((api.io.sentry.IHub) arg4).v();
                    o1 = arg3;
                    o2 = arg1;
                    i3 = arg2;
                    ((api.io.sentry.instrumentation.file.FileOutputStreamInitData) o1).$init(o2, i3, o4, o5, o6);
                    return arg3;
            }
        }
    }

    /** N(Ljava/io/FileDescriptor;Ljava/io/FileOutputStream;Lio/sentry/O;)Lio/sentry/instrumentation/file/c; */
    public static Object N(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "file.write";
                    o4 = api.io.sentry.instrumentation.file.FileIOSpanManager.d(arg3, o0);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.java.io.FileOutputStream.$allocate();
                    ((api.java.io.FileOutputStream) arg2).$init$2(arg1);
                case 2:
                    o5 = arg2;
                    arg1 = api.io.sentry.instrumentation.file.FileOutputStreamInitData.$allocate();
                    i3 = 0;
                    o3 = null;
                    o6 = ((api.io.sentry.IHub) arg3).v();
                    i2 = 0;
                    o2 = null;
                    o1 = arg1;
                    ((api.io.sentry.instrumentation.file.FileOutputStreamInitData) o1).$init(o2, i3, o4, o5, o6);
                    return arg1;
            }
        }
    }

    /** f(Lio/sentry/instrumentation/file/l;[B)Ljava/lang/Integer; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.io.sentry.instrumentation.file.SentryFileOutputStream) arg1).X(arg2);
        return arg1;
    }

    /** i(Lio/sentry/instrumentation/file/l;[BII)Ljava/lang/Integer; */
    public static Object i(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        arg1 = ((api.io.sentry.instrumentation.file.SentryFileOutputStream) arg1).f0(arg2, arg3, arg4);
        return arg1;
    }

    /** n(Lio/sentry/instrumentation/file/l;I)Ljava/lang/Integer; */
    public static Object n(Object arg1, int arg2) throws Throwable {
        arg1 = ((api.io.sentry.instrumentation.file.SentryFileOutputStream) arg1).R(arg2);
        return arg1;
    }

    /** p(Ljava/io/File;ZLjava/io/FileOutputStream;Lio/sentry/O;)Lio/sentry/instrumentation/file/c; */
    public static Object p(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = api.io.sentry.instrumentation.file.SentryFileOutputStream.K(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** v(Ljava/io/FileDescriptor;Ljava/io/FileOutputStream;Lio/sentry/O;)Lio/sentry/instrumentation/file/c; */
    public static Object v(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.io.sentry.instrumentation.file.SentryFileOutputStream.N(arg1, arg2, arg3);
        return arg1;
    }

    /** R(I)Ljava/lang/Integer; */
    public static Object R(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.io.sentry.instrumentation.file.SentryFileOutputStream) self).e;
        ((api.java.io.FileOutputStream) o0).write(arg1);
        arg1 = 1;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        return oA1;
    }

    /** X([B)Ljava/lang/Integer; */
    public static Object X(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.io.sentry.instrumentation.file.SentryFileOutputStream) self).e;
        ((api.java.io.FileOutputStream) o0).write(arg1);
        iA1 = java.lang.reflect.Array.getLength(arg1);
        arg1 = api.java.lang.Integer.valueOf(iA1);
        return arg1;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.io.sentry.instrumentation.file.SentryFileOutputStream) self).i;
        o1 = ((api.io.sentry.instrumentation.file.SentryFileOutputStream) self).e;
        ((api.io.sentry.instrumentation.file.FileIOSpanManager) o0).a(o1);
        return;
    }

    /** f0([BII)Ljava/lang/Integer; */
    public static Object f0(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.instrumentation.file.SentryFileOutputStream) self).e;
        ((api.java.io.FileOutputStream) o0).write(arg1, arg2, arg3);
        arg1 = api.java.lang.Integer.valueOf(arg3);
        return arg1;
    }

    /** write(I)V */
    public static void write(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.io.sentry.instrumentation.file.SentryFileOutputStream) self).i;
        o1 = api.io.sentry.instrumentation.file.j.$allocate();
        ((api.io.sentry.instrumentation.file.j) o1).$init(self, arg1);
        ((api.io.sentry.instrumentation.file.FileIOSpanManager) o0).c(o1);
        return;
    }

    /** write([B)V */
    public static void write$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.io.sentry.instrumentation.file.SentryFileOutputStream) self).i;
        o1 = api.io.sentry.instrumentation.file.k.$allocate();
        ((api.io.sentry.instrumentation.file.k) o1).$init(self, arg1);
        ((api.io.sentry.instrumentation.file.FileIOSpanManager) o0).c(o1);
        return;
    }

    /** write([BII)V */
    public static void write$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.io.sentry.instrumentation.file.SentryFileOutputStream) self).i;
        o1 = api.io.sentry.instrumentation.file.i.$allocate();
        ((api.io.sentry.instrumentation.file.i) o1).$init(self, arg1, arg2, arg3);
        ((api.io.sentry.instrumentation.file.FileIOSpanManager) o0).c(o1);
        return;
    }
}
