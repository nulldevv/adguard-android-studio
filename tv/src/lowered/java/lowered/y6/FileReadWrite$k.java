package lowered.y6;

/** FileReadWrite.kt (y6.k) */
public final class FileReadWrite$k {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.y6.FilePathComponents) self).$init();
        return;
    }

    /** a(Ljava/io/File;Ljava/nio/charset/Charset;Lkotlin/jvm/functions/Function1;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "charset";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "action";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = api.java.io.BufferedReader.$allocate();
        o1 = api.java.io.InputStreamReader.$allocate();
        o2 = api.java.io.FileInputStream.$allocate();
        ((api.java.io.FileInputStream) o2).$init(arg1);
        arg1 = api.io.sentry.instrumentation.file.SentryFileInputStream$b.a(o2, arg1);
        ((api.java.io.InputStreamReader) o1).$init(arg1, arg2);
        ((api.java.io.BufferedReader) o0).$init(o1);
        api.y6.ReadWrite$o.c(o0, arg3);
        return;
    }

    /** b(Ljava/io/File;)[B */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l1 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.java.io.FileInputStream.$allocate();
                    ((api.java.io.FileInputStream) o0).$init(arg1);
                    o0 = api.io.sentry.instrumentation.file.SentryFileInputStream$b.a(o0, arg1);
                case 1:
                    try {
                        l1 = ((api.java.io.File) arg1).length();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    l3 = 2147483647L;
                    i3 = Long.compare(l1, l3);
                    o4 = "File ";
                    if (i3 > 0) { block = 18; continue; }
                case 3:
                    i1 = (int) l1;
                case 4:
                    try {
                        o2 = new byte[i1];
                        i3 = 0;
                        o3 = null;
                        i5 = i1;
                        i6 = i3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        if (i5 <= 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        i7 = ((api.java.io.FileInputStream) o0).read(o2, i6, i5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    if (i7 < 0) { block = 10; continue; }
                case 8:
                    i5 = i5 - i7;
                    i6 = i6 + i7;
                    block = 5; continue;
                case 9:
                    arg1 = caughtError;
                    block = 19; continue;
                case 10:
                    o7 = "copyOf(...)";
                    i8 = 0;
                    o8 = null;
                    if (i5 <= 0) { block = 12; continue; }
                case 11:
                    try {
                        o2 = api.java.util.Arrays.copyOf$5(o2, i6);
                        api.kotlin.jvm.internal.Intrinsics.e(o2, o7);
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    try {
                        i5 = ((api.java.io.FileInputStream) o0).read();
                        i6 = -1;
                        if (i5 != i6) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 13:
                    try {
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 14:
                    try {
                        o6 = api.y6.FileReadWrite$e.$allocate();
                        i9 = 8193;
                        ((api.y6.FileReadWrite$e) o6).$init(i9);
                        ((api.java.io.OutputStream) o6).write(i5);
                        i5 = 2;
                        api.y6.IOStreams.b(o0, o6, i3, i5, o8);
                        i5 = ((api.java.io.ByteArrayOutputStream) o6).size();
                        i5 = i5 + i1;
                        if (i5 < 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 15:
                    try {
                        arg1 = ((api.y6.FileReadWrite$e) o6).f();
                        o2 = api.java.util.Arrays.copyOf$5(o2, i5);
                        api.kotlin.jvm.internal.Intrinsics.e(o2, o7);
                        i4 = ((api.java.io.ByteArrayOutputStream) o6).size();
                        o2 = api.n6.i.g(arg1, o2, i1, i3, i4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 16:
                    api.y6.Closeable.a(o0, o8);
                    return o2;
                case 17:
                    try {
                        o1 = api.java.lang.OutOfMemoryError.$allocate();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        ((api.java.lang.StringBuilder) o2).append(o4);
                        ((api.java.lang.StringBuilder) o2).append$2(arg1);
                        arg1 = " is too big to fit in memory.";
                        ((api.java.lang.StringBuilder) o2).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.java.lang.OutOfMemoryError) o1).$init(arg1);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 18:
                    try {
                        o3 = api.java.lang.OutOfMemoryError.$allocate();
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        ((api.java.lang.StringBuilder) o5).append(o4);
                        ((api.java.lang.StringBuilder) o5).append$2(arg1);
                        arg1 = " is too big (";
                        ((api.java.lang.StringBuilder) o5).append(arg1);
                        ((api.java.lang.StringBuilder) o5).append(l1);
                        arg1 = " bytes) to fit in memory.";
                        ((api.java.lang.StringBuilder) o5).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) o5).$toString();
                        ((api.java.lang.OutOfMemoryError) o3).$init(arg1);
                        throw (Throwable) o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 19:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 20:
                    o1 = caughtError;
                    api.y6.Closeable.a(o0, arg1);
                    throw (Throwable) o1;
            }
        }
    }

    /** c(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/util/List; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "charset";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        o1 = api.y6.FileReadWrite$a.$allocate();
        ((api.y6.FileReadWrite$a) o1).$init(o0);
        api.y6.FileReadWrite$k.a(arg1, arg2, o1);
        return o0;
    }

    /** d(Ljava/io/File;Ljava/nio/charset/Charset;ILjava/lang/Object;)Ljava/util/List; */
    public static Object d(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.V7.Charsets.b;
                case 2:
                    arg1 = api.y6.FileReadWrite$k.c(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** e(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "charset";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = api.java.io.InputStreamReader.$allocate();
                    o1 = api.java.io.FileInputStream.$allocate();
                    ((api.java.io.FileInputStream) o1).$init(arg1);
                    arg1 = api.io.sentry.instrumentation.file.SentryFileInputStream$b.a(o1, arg1);
                    ((api.java.io.InputStreamReader) o0).$init(arg1, arg2);
                case 1:
                    try {
                        arg1 = api.y6.ReadWrite$o.f(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    iA1 = 0;
                    arg2 = null;
                    api.y6.Closeable.a(o0, arg2);
                    return arg1;
                case 3:
                    arg1 = caughtError;
                case 4:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    arg2 = caughtError;
                    api.y6.Closeable.a(o0, arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** f(Ljava/io/File;Ljava/nio/charset/Charset;ILjava/lang/Object;)Ljava/lang/String; */
    public static Object f(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.V7.Charsets.b;
                case 2:
                    arg1 = api.y6.FileReadWrite$k.e(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** g(Ljava/io/File;[B)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "array";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = api.java.io.FileOutputStream.$allocate();
                    ((api.java.io.FileOutputStream) o0).$init(arg1);
                    arg1 = api.io.sentry.instrumentation.file.SentryFileOutputStream$b.a(o0, arg1);
                case 1:
                    try {
                        ((api.java.io.FileOutputStream) arg1).write(arg2);
                        arg2 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    iA1 = 0;
                    arg2 = null;
                    api.y6.Closeable.a(arg1, arg2);
                    return;
                case 3:
                    arg2 = caughtError;
                case 4:
                    try {
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    o0 = caughtError;
                    api.y6.Closeable.a(arg1, arg2);
                    throw (Throwable) o0;
            }
        }
    }

    /** h(Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;)V */
    public static void h(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "text";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "charset";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        arg2 = ((api.java.lang.String) arg2).getBytes(arg3);
        arg3 = "getBytes(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg2, arg3);
        api.y6.i.g(arg1, arg2);
        return;
    }

    /** i(Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V */
    public static void i(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.V7.Charsets.b;
                case 2:
                    api.y6.FileReadWrite$k.h(arg1, arg2, arg3);
                    return;
            }
        }
    }
}
