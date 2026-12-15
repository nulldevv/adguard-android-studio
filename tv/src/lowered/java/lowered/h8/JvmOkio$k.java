package lowered.h8;

/** JvmOkio.kt (h8.k) */
public final class JvmOkio$k {
    /** Ljava/io/OutputStream; */
    public Object out;
    /** Lh8/t; */
    public Object timeout;

    /** <init>(Ljava/io/OutputStream;Lh8/t;)V */
    public static void initialize(Object self, Object out, Object timeout) throws Throwable {
        Object o0 = null;
        o0 = "out";
        api.kotlin.jvm.internal.Intrinsics.f(out, o0);
        o0 = "timeout";
        api.kotlin.jvm.internal.Intrinsics.f(timeout, o0);
        ((api.java.lang.Object) self).$init();
        ((api.h8.JvmOkio$k) self).out = out;
        ((api.h8.JvmOkio$k) self).timeout = timeout;
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h8.JvmOkio$k) self).out;
        ((api.java.io.OutputStream) o0).close();
        return;
    }

    /** flush()V */
    public static void flush(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h8.JvmOkio$k) self).out;
        ((api.java.io.OutputStream) o0).flush();
        return;
    }

    /** k0(Lh8/b;J)V */
    public static void k0(Object self, Object source, long byteCount) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.Intrinsics.f(source, o0);
                    l1 = ((api.h8.Buffer) source).getSize();
                    l3 = 0L;
                    l5 = byteCount;
                    api.h8.Util.b(l1, l3, l5);
                case 1:
                    l0 = 0L;
                    i0 = Long.compare(byteCount, l0);
                    if (i0 <= 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.h8.JvmOkio$k) self).timeout;
                    ((api.h8.Timeout) o0).a();
                    o0 = ((api.h8.Buffer) source).head;
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    i1 = ((api.h8.Segment) o0).c;
                    i2 = ((api.h8.Segment) o0).b;
                    i1 = i1 - i2;
                    l1 = (long) i1;
                    l1 = api.java.lang.Math.min(byteCount, l1);
                    i1 = (int) l1;
                    o2 = ((api.h8.JvmOkio$k) self).out;
                    o3 = ((api.h8.Segment) o0).a;
                    i4 = ((api.h8.Segment) o0).b;
                    ((api.java.io.OutputStream) o2).write(o3, i4, i1);
                    i2 = ((api.h8.Segment) o0).b;
                    i2 = i2 + i1;
                    ((api.h8.Segment) o0).b = i2;
                    l1 = (long) i1;
                    byteCount = byteCount - l1;
                    l3 = ((api.h8.Buffer) source).getSize();
                    l3 = l3 - l1;
                    ((api.h8.Buffer) source).setSize(l3);
                    i1 = ((api.h8.Segment) o0).b;
                    i2 = ((api.h8.Segment) o0).c;
                    if (i1 != i2) { block = 1; continue; }
                case 3:
                    o1 = ((api.h8.Segment) o0).b();
                    ((api.h8.Buffer) source).head = o1;
                    api.h8.SegmentPool.b(o0);
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "sink(";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.h8.JvmOkio$k) self).out;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
