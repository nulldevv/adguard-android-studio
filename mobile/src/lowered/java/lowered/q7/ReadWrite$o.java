package lowered.q7;

/** ReadWrite.kt (q7.o) */
public final class ReadWrite$o {

    /** a(Ljava/io/Reader;Ljava/io/Writer;I)J */
    public static long a(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o3 = null, oA2 = null;
        int i0 = 0, i3 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "out";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    oA2 = new char[arg3];
                    i0 = ((api.java.io.Reader) arg1).read(oA2);
                    l1 = 0L;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    i3 = 0;
                    o3 = null;
                    ((api.java.io.Writer) arg2).write(oA2, i3, i0);
                    l3 = (long) i0;
                    l1 = l1 + l3;
                    i0 = ((api.java.io.Reader) arg1).read(oA2);
                    block = 1; continue;
                case 3:
                    return l1;
            }
        }
    }

    /** b(Ljava/io/Reader;Ljava/io/Writer;IILjava/lang/Object;)J */
    public static long b(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        long lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 8192;
                case 2:
                    lA0 = api.q7.ReadWrite$o.a(arg1, arg2, arg3);
                    return lA0;
            }
        }
    }

    /** c(Ljava/io/Reader;Lkotlin/jvm/functions/Function1;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "action";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = (arg1 instanceof api.java.io.BufferedReader ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.io.BufferedReader.class);
                    block = 3; continue;
                case 2:
                    o0 = api.java.io.BufferedReader.$allocate();
                    i1 = 8192;
                    ((api.java.io.BufferedReader) o0).$init(arg1, i1);
                    arg1 = o0;
                case 3:
                    try {
                        o0 = api.q7.ReadWrite$o.d(arg1);
                        o0 = ((api.M8.Sequence) o0).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        ((api.kotlin.jvm.functions.Function1) arg2).invoke(o1);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg2 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        arg2 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    iA1 = 0;
                    arg2 = null;
                    api.q7.Closeable.a(arg1, arg2);
                    return;
                case 9:
                    try {
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    o0 = caughtError;
                    api.q7.Closeable.a(arg1, arg2);
                    throw (Throwable) o0;
            }
        }
    }

    /** d(Ljava/io/BufferedReader;)LM8/h; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.q7.ReadWrite$n.$allocate();
        ((api.q7.ReadWrite$n) o0).$init(arg1);
        arg1 = api.M8.k.d(o0);
        return arg1;
    }

    /** e(Ljava/io/Reader;)Ljava/util/List; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        o1 = api.q7.ReadWrite$a$o$a.$allocate();
        ((api.q7.ReadWrite$a$o$a) o1).$init(o0);
        api.q7.ReadWrite$o.c(arg1, o1);
        return o0;
    }

    /** f(Ljava/io/Reader;)Ljava/lang/String; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.java.io.StringWriter.$allocate();
        ((api.java.io.StringWriter) o0).$init();
        i1 = 2;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        api.q7.ReadWrite$o.b(arg1, o0, i3, i1, o2);
        arg1 = ((api.java.io.StringWriter) o0).$toString();
        o0 = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        return arg1;
    }
}
