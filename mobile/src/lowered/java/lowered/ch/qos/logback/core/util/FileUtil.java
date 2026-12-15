package lowered.ch.qos.logback.core.util;

/** ch.qos.logback.core.util.FileUtil */
public final class FileUtil {
    public static final int BUF_SIZE = 32768;

    /** <init>(Lch/qos/logback/core/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).setContext(arg1);
        return;
    }

    /** createMissingParentDirectories(Ljava/io/File;)Z */
    public static int createMissingParentDirectories(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.io.File) arg1).getParentFile();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    return iA0;
                case 2:
                    ((api.java.io.File) arg1).mkdirs();
                    iA0 = ((api.java.io.File) arg1).exists();
                    return iA0;
            }
        }
    }

    /** fileToURL(Ljava/io/File;)Ljava/net/URL; */
    public static Object fileToURL(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.java.io.File) arg1).toURI();
                        arg1 = ((api.java.net.URI) o0).toURL();
                    } catch (caught.api.java.net.MalformedURLException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.RuntimeException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Unexpected exception on file [";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    arg1 = "]";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.RuntimeException) o1).$init(arg1, o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** prefixRelativePath(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object prefixRelativePath(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.java.lang.String) arg1).trim();
                    i0 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    o0 = api.java.io.File.$allocate();
                    ((api.java.io.File) o0).$init(arg2);
                    i0 = ((api.java.io.File) o0).isAbsolute();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "/";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                case 4:
                    return arg2;
            }
        }
    }

    /** copy(Ljava/lang/String;Ljava/lang/String;)V */
    public static void copy(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.java.io.BufferedInputStream.$allocate();
                        o2 = api.java.io.FileInputStream.$allocate();
                        ((api.java.io.FileInputStream) o2).$init$2(arg1);
                        o2 = api.io.sentry.instrumentation.file.SentryFileInputStream$b.c(o2, arg1);
                        ((api.java.io.BufferedInputStream) o1).$init(o2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 2:
                    try {
                        o2 = api.java.io.BufferedOutputStream.$allocate();
                        o3 = api.java.io.FileOutputStream.$allocate();
                        ((api.java.io.FileOutputStream) o3).$init$3(arg2);
                        o3 = api.io.sentry.instrumentation.file.SentryFileOutputStream$b.d(o3, arg2);
                        ((api.java.io.BufferedOutputStream) o2).$init(o3);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 3:
                    i3 = 32768;
                case 4:
                    try {
                        o3 = new byte[i3];
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        i4 = ((api.java.io.InputStream) o1).read(o3);
                        i5 = -1;
                        if (i4 == i5) { block = 10; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        i5 = 0;
                        o5 = null;
                        ((api.java.io.BufferedOutputStream) o2).write(o3, i5, i4);
                        block = 5; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        o0 = o1;
                        block = 21; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        o0 = caughtError;
                        block = 20; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        ((api.java.io.BufferedInputStream) o1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        ((api.java.io.OutputStream) o2).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    return;
                case 13:
                    arg1 = caughtError;
                    block = 21; continue;
                case 14:
                    o1 = caughtError;
                    o6 = o1;
                    o1 = o0;
                case 15:
                    o0 = o6;
                    block = 20; continue;
                case 16:
                    arg1 = caughtError;
                    o2 = o0;
                    block = 8; continue;
                case 17:
                    o2 = caughtError;
                    o6 = o2;
                    o2 = o0;
                    block = 15; continue;
                case 18:
                    arg1 = caughtError;
                    o2 = o0;
                    block = 21; continue;
                case 19:
                    o1 = caughtError;
                    o2 = o0;
                    o0 = o1;
                    o1 = o2;
                case 20:
                    try {
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Failed to copy [";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(arg1);
                        arg1 = "] to [";
                        ((api.java.lang.StringBuilder) o3).append(arg1);
                        ((api.java.lang.StringBuilder) o3).append(arg2);
                        arg1 = "]";
                        ((api.java.lang.StringBuilder) o3).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1, o0);
                        arg2 = api.ch.qos.logback.core.rolling.RolloverFailure.$allocate();
                        ((api.ch.qos.logback.core.rolling.RolloverFailure) arg2).$init(arg1);
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 21:
                    if (o0 == null) { block = 23; continue; }
                case 22:
                    try {
                        ((api.java.io.BufferedInputStream) o0).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 23:
                    if (o2 == null) { block = 25; continue; }
                case 24:
                    try {
                        ((api.java.io.OutputStream) o2).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 25:
                    throw (Throwable) arg1;
            }
        }
    }
}
