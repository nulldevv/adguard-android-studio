package lowered.io.sentry.util;

/** FileUtils.java (io.sentry.util.e) */
public final class FileUtils {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/io/File;)Z */
    public static int a(Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == null) { block = 13; continue; }
                case 1:
                    i1 = ((api.java.io.File) arg1).exists();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 13; continue;
                case 3:
                    i1 = ((api.java.io.File) arg1).isFile();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    iA0 = ((api.java.io.File) arg1).delete();
                    return iA0;
                case 5:
                    o1 = ((api.java.io.File) arg1).listFiles();
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    i0 = java.lang.reflect.Array.getLength(o1);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 8:
                    if (i3 >= i0) { block = 12; continue; }
                case 9:
                    o4 = ((Object[]) o1)[i3];
                    i4 = api.io.sentry.util.FileUtils.a(o4);
                    if (i4 != 0) { block = 11; continue; }
                case 10:
                    return i2;
                case 11:
                    i3 = i3 + 1;
                    block = 8; continue;
                case 12:
                    iA0 = ((api.java.io.File) arg1).delete();
                    return iA0;
                case 13:
                    return i0;
            }
        }
    }

    /** b(Ljava/lang/String;J)[B */
    public static Object b(Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.File.$allocate();
                    ((api.java.io.File) o0).$init(arg1);
                    i1 = ((api.java.io.File) o0).exists();
                    if (i1 == 0) { block = 35; continue; }
                case 1:
                    i1 = ((api.java.io.File) o0).isFile();
                    if (i1 == 0) { block = 34; continue; }
                case 2:
                    i1 = ((api.java.io.File) o0).canRead();
                    if (i1 == 0) { block = 33; continue; }
                case 3:
                    l1 = ((api.java.io.File) o0).length();
                    i1 = Long.compare(l1, arg2);
                    if (i1 > 0) { block = 32; continue; }
                case 4:
                    oA1 = api.java.io.FileInputStream.$allocate();
                    ((api.java.io.FileInputStream) oA1).$init$2(arg1);
                case 5:
                    try {
                        arg1 = api.java.io.BufferedInputStream.$allocate();
                        ((api.java.io.BufferedInputStream) arg1).$init(oA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 6:
                    try {
                        oA2 = api.java.io.ByteArrayOutputStream.$allocate();
                        ((api.java.io.ByteArrayOutputStream) oA2).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 7:
                    i0 = 1024;
                case 8:
                    try {
                        o0 = new byte[i0];
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        i1 = ((api.java.io.InputStream) arg1).read(o0);
                        i2 = -1;
                        if (i1 == i2) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    try {
                        i2 = 0;
                        o2 = null;
                        ((api.java.io.ByteArrayOutputStream) oA2).write(o0, i2, i1);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        o0 = caughtError;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 12:
                    try {
                        o0 = ((api.java.io.ByteArrayOutputStream) oA2).toByteArray();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 13:
                    try {
                        ((api.java.io.ByteArrayOutputStream) oA2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 14:
                    try {
                        ((api.java.io.BufferedInputStream) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    ((api.java.io.FileInputStream) oA1).close();
                    return o0;
                case 16:
                    arg1 = caughtError;
                    block = 28; continue;
                case 17:
                    oA2 = caughtError;
                    block = 23; continue;
                case 18:
                    try {
                        ((api.java.io.ByteArrayOutputStream) oA2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 19:
                    block = 22; continue;
                case 20:
                    oA2 = caughtError;
                case 21:
                    try {
                        ((api.java.lang.Throwable) o0).addSuppressed(oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 22:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 23:
                    try {
                        ((api.java.io.BufferedInputStream) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 24:
                    block = 27; continue;
                case 25:
                    arg1 = caughtError;
                case 26:
                    try {
                        ((api.java.lang.Throwable) oA2).addSuppressed(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 27:
                    try {
                        throw (Throwable) oA2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 28:
                    try {
                        ((api.java.io.FileInputStream) oA1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 29:
                    block = 31; continue;
                case 30:
                    oA1 = caughtError;
                    ((api.java.lang.Throwable) arg1).addSuppressed(oA1);
                case 31:
                    throw (Throwable) arg1;
                case 32:
                    o1 = api.java.io.IOException.$allocate();
                    l2 = ((api.java.io.File) o0).length();
                    o0 = api.java.lang.Long.valueOf(l2);
                    oA1 = api.java.lang.Long.valueOf(arg2);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) o0, (api.java.lang.Object) oA1};
                    oA1 = "Reading file failed, because size located at \'%s\' with %d bytes is bigger than the maximum allowed size of %d bytes.";
                    arg1 = api.java.lang.String.format(oA1, arg1);
                    ((api.java.io.IOException) o1).$init(arg1);
                    throw (Throwable) o1;
                case 33:
                    oA1 = api.java.io.IOException.$allocate();
                    oA2 = "Reading the item %s failed, because can\'t read the file.";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    arg1 = api.java.lang.String.format(oA2, arg1);
                    ((api.java.io.IOException) oA1).$init(arg1);
                    throw (Throwable) oA1;
                case 34:
                    oA1 = api.java.io.IOException.$allocate();
                    oA2 = "Reading path %s failed, because it\'s not a file.";
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    arg1 = api.java.lang.String.format(oA2, arg1);
                    ((api.java.io.IOException) oA1).$init(arg1);
                    throw (Throwable) oA1;
                case 35:
                    arg1 = api.java.io.IOException.$allocate();
                    oA1 = ((api.java.io.File) o0).getName();
                    oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
                    oA2 = "File \'%s\' doesn\'t exists";
                    oA1 = api.java.lang.String.format(oA2, oA1);
                    ((api.java.io.IOException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Ljava/io/File;)Ljava/lang/String; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 17; continue; }
                case 1:
                    i0 = ((api.java.io.File) arg1).exists();
                    if (i0 == 0) { block = 17; continue; }
                case 2:
                    i0 = ((api.java.io.File) arg1).isFile();
                    if (i0 == 0) { block = 17; continue; }
                case 3:
                    i0 = ((api.java.io.File) arg1).canRead();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    block = 17; continue;
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = api.java.io.BufferedReader.$allocate();
                    o2 = api.java.io.FileReader.$allocate();
                    ((api.java.io.FileReader) o2).$init(arg1);
                    ((api.java.io.BufferedReader) o1).$init(o2);
                case 6:
                    try {
                        arg1 = ((api.java.io.BufferedReader) o1).readLine();
                        if (arg1 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        ((api.java.lang.StringBuilder) o0).append(arg1);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        arg1 = ((api.java.io.BufferedReader) o1).readLine();
                        if (arg1 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        o2 = "\n";
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        ((api.java.lang.StringBuilder) o0).append(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    block = 9; continue;
                case 12:
                    ((api.java.io.BufferedReader) o1).close();
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
                case 13:
                    try {
                        ((api.java.io.BufferedReader) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    block = 16; continue;
                case 15:
                    o0 = caughtError;
                    ((api.java.lang.Throwable) arg1).addSuppressed(o0);
                case 16:
                    throw (Throwable) arg1;
                case 17:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
