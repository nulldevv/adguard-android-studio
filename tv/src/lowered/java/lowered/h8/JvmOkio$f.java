package lowered.h8;

/** JvmOkio.kt (h8.f) */
public final class JvmOkio$f {
    /** Ljava/io/InputStream; */
    public Object input;
    /** Lh8/t; */
    public Object timeout;

    /** <init>(Ljava/io/InputStream;Lh8/t;)V */
    public static void initialize(Object self, Object input, Object timeout) throws Throwable {
        Object o0 = null;
        o0 = "input";
        api.kotlin.jvm.internal.Intrinsics.f(input, o0);
        o0 = "timeout";
        api.kotlin.jvm.internal.Intrinsics.f(timeout, o0);
        ((api.java.lang.Object) self).$init();
        ((api.h8.JvmOkio$f) self).input = input;
        ((api.h8.JvmOkio$f) self).timeout = timeout;
        return;
    }

    /** J0(Lh8/b;J)J */
    public static long J0(Object self, Object sink, long arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0, iA3 = 0;
        long l0 = 0L, l1 = 0L, lA1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sink";
                    api.kotlin.jvm.internal.Intrinsics.f(sink, o0);
                    l0 = 0L;
                    i2 = Long.compare(arg2, l0);
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    return l0;
                case 2:
                    if (i2 < 0) { block = 13; continue; }
                case 3:
                    try {
                        o0 = ((api.h8.JvmOkio$f) self).timeout;
                        ((api.h8.Timeout) o0).a();
                        i0 = 1;
                        o0 = ((api.h8.Buffer) sink).T0(i0);
                        i1 = ((api.h8.Segment) o0).c;
                        i1 = 8192 - i1;
                        l1 = (long) i1;
                        arg2 = api.java.lang.Math.min(arg2, l1);
                        iA2 = (int) arg2;
                        oA3 = ((api.h8.JvmOkio$f) self).input;
                        o1 = ((api.h8.Segment) o0).a;
                        i2 = ((api.h8.Segment) o0).c;
                        iA2 = ((api.java.io.InputStream) oA3).read(o1, i2, iA2);
                        iA3 = -1;
                        if (iA2 != iA3) { block = 8; continue; }
                    } catch (caught.api.java.lang.AssertionError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        iA2 = ((api.h8.Segment) o0).b;
                        iA3 = ((api.h8.Segment) o0).c;
                        if (iA2 != iA3) { block = 7; continue; }
                    } catch (caught.api.java.lang.AssertionError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        oA2 = ((api.h8.Segment) o0).b();
                        ((api.h8.Buffer) sink).head = oA2;
                        api.h8.SegmentPool.b(o0);
                        block = 7; continue;
                    } catch (caught.api.java.lang.AssertionError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        sink = caughtError;
                        block = 10; continue;
                    } catch (caught.api.java.lang.AssertionError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        lA1 = -1L;
                        return lA1;
                    } catch (caught.api.java.lang.AssertionError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        iA3 = ((api.h8.Segment) o0).c;
                        iA3 = iA3 + iA2;
                        ((api.h8.Segment) o0).c = iA3;
                        l0 = ((api.h8.Buffer) sink).getSize();
                        arg2 = (long) iA2;
                        l0 = l0 + arg2;
                        ((api.h8.Buffer) sink).setSize(l0);
                    } catch (caught.api.java.lang.AssertionError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    return arg2;
                case 10:
                    iA2 = api.h8.g.c(sink);
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    oA2 = api.java.io.IOException.$allocate();
                    ((api.java.io.IOException) oA2).$init$2(sink);
                    throw (Throwable) oA2;
                case 12:
                    throw (Throwable) sink;
                case 13:
                    sink = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) sink).$init();
                    o0 = "byteCount < 0: ";
                    ((api.java.lang.StringBuilder) sink).append(o0);
                    ((api.java.lang.StringBuilder) sink).append(arg2);
                    sink = ((api.java.lang.StringBuilder) sink).$toString();
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    sink = ((api.java.lang.Object) sink).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(sink);
                    throw (Throwable) oA2;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h8.JvmOkio$f) self).input;
        ((api.java.io.InputStream) o0).close();
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "source(";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.h8.JvmOkio$f) self).input;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
