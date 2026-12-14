package lowered.h8;

/** h8.k */
public final class k {
    /** Ljava/io/OutputStream; */
    public Object e;
    /** Lh8/t; */
    public Object i;

    /** <init>(Ljava/io/OutputStream;Lh8/t;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "out";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "timeout";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.h8.k) self).e = arg1;
        ((api.h8.k) self).i = arg2;
        return;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h8.k) self).e;
        ((api.java.io.OutputStream) o0).close();
        return;
    }

    /** flush()V */
    public static void flush(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.h8.k) self).e;
        ((api.java.io.OutputStream) o0).flush();
        return;
    }

    /** k0(Lh8/b;J)V */
    public static void k0(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    l1 = ((api.h8.b) arg1).Q0();
                    l3 = 0L;
                    l5 = arg2;
                    api.h8.a.b(l1, l3, l5);
                case 1:
                    l0 = 0L;
                    i0 = Long.compare(arg2, l0);
                    if (i0 <= 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.h8.k) self).i;
                    ((api.h8.t) o0).a();
                    o0 = ((api.h8.b) arg1).e;
                    api.kotlin.jvm.internal.p.c(o0);
                    i1 = ((api.h8.o) o0).c;
                    i2 = ((api.h8.o) o0).b;
                    i1 = i1 - i2;
                    l1 = (long) i1;
                    l1 = api.java.lang.Math.min(arg2, l1);
                    i1 = (int) l1;
                    o2 = ((api.h8.k) self).e;
                    o3 = ((api.h8.o) o0).a;
                    i4 = ((api.h8.o) o0).b;
                    ((api.java.io.OutputStream) o2).write(o3, i4, i1);
                    i2 = ((api.h8.o) o0).b;
                    i2 = i2 + i1;
                    ((api.h8.o) o0).b = i2;
                    l1 = (long) i1;
                    arg2 = arg2 - l1;
                    l3 = ((api.h8.b) arg1).Q0();
                    l3 = l3 - l1;
                    ((api.h8.b) arg1).P0(l3);
                    i1 = ((api.h8.o) o0).b;
                    i2 = ((api.h8.o) o0).c;
                    if (i1 != i2) { block = 1; continue; }
                case 3:
                    o1 = ((api.h8.o) o0).b();
                    ((api.h8.b) arg1).e = o1;
                    api.h8.p.b(o0);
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
        o1 = ((api.h8.k) self).e;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
