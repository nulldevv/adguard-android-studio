package lowered.io.sentry.android.core;

/** Installation.java (io.sentry.android.core.f0) */
public final class Installation {
    public static String a;
    /** Ljava/nio/charset/Charset; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "UTF-8";
        o0 = api.java.nio.charset.Charset.forName(o0);
        api.io.sentry.android.core.Installation.b = o0;
        return;
    }

    /** a(Landroid/content/Context;)Ljava/lang/String; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.android.core.Installation.class;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.io.sentry.android.core.Installation.a;
                        if (o1 != null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 2:
                    try {
                        o1 = api.java.io.File.$allocate();
                        arg1 = ((api.android.content.Context) arg1).getFilesDir();
                        o2 = "INSTALLATION";
                        ((api.java.io.File) o1).$init(arg1, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 3:
                    try {
                        iA0 = ((api.java.io.File) o1).exists();
                        if (iA0 != 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        arg1 = api.io.sentry.android.core.Installation.c(o1);
                        api.io.sentry.android.core.Installation.a = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return arg1;
                case 6:
                    arg1 = caughtError;
                    block = 9; continue;
                case 7:
                    try {
                        arg1 = api.io.sentry.android.core.Installation.b(o1);
                        api.io.sentry.android.core.Installation.a = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    block = 11; continue;
                case 9:
                    try {
                        o1 = api.java.lang.RuntimeException.$allocate();
                        ((api.java.lang.RuntimeException) o1).$init$2(arg1);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 11:
                    try {
                        arg1 = api.io.sentry.android.core.Installation.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(o0);
                    return arg1;
                case 13:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Ljava/io/File;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA0 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.RandomAccessFile.$allocate();
                    o1 = "r";
                    ((api.java.io.RandomAccessFile) o0).$init$2(arg1, o1);
                case 1:
                    try {
                        l1 = ((api.java.io.RandomAccessFile) o0).length();
                        iA0 = (int) l1;
                        arg1 = new byte[iA0];
                        ((api.java.io.RandomAccessFile) o0).readFully(arg1);
                        o1 = api.java.lang.String.$allocate();
                        o2 = api.io.sentry.android.core.Installation.b;
                        ((api.java.lang.String) o1).$init(arg1, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.java.io.RandomAccessFile) o0).close();
                    return o1;
                case 3:
                    arg1 = caughtError;
                case 4:
                    try {
                        ((api.java.io.RandomAccessFile) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                    ((api.java.lang.Throwable) arg1).addSuppressed(o0);
                case 7:
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Ljava/io/File;)Ljava/lang/String; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.FileOutputStream.$allocate();
                    ((api.java.io.FileOutputStream) o0).$init(arg1);
                case 1:
                    try {
                        arg1 = api.java.util.UUID.randomUUID();
                        arg1 = ((api.java.util.UUID) arg1).$toString();
                        o1 = api.io.sentry.android.core.Installation.b;
                        o1 = ((api.java.lang.String) arg1).getBytes(o1);
                        ((api.java.io.OutputStream) o0).write(o1);
                        ((api.java.io.OutputStream) o0).flush();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.java.io.OutputStream) o0).close();
                    return arg1;
                case 3:
                    arg1 = caughtError;
                case 4:
                    try {
                        ((api.java.io.OutputStream) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                    ((api.java.lang.Throwable) arg1).addSuppressed(o0);
                case 7:
                    throw (Throwable) arg1;
            }
        }
    }
}
