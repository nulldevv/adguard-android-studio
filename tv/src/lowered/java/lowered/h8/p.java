package lowered.h8;

/** h8.p */
public final class p {
    /** Lh8/p; */
    public static Object a;
    public static int b;
    /** Lh8/o; */
    public static Object c;
    public static int d;
    /** [Ljava/util/concurrent/atomic/AtomicReference; */
    public static Object[] e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.h8.p.$allocate();
                    ((api.h8.p) o0).$init();
                    api.h8.p.a = o0;
                    i0 = 0x10000;
                    api.h8.p.b = i0;
                    o0 = api.h8.o.$allocate();
                    i7 = 0;
                    o7 = null;
                    o2 = new byte[i7];
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = o0;
                    ((api.h8.o) o1).$init(o2, i3, i4, i5, i6);
                    api.h8.p.c = o0;
                    o0 = api.java.lang.Runtime.getRuntime();
                    i0 = ((api.java.lang.Runtime) o0).availableProcessors();
                    i0 = i0 * 2;
                    i0 = i0 + -1;
                    i0 = api.java.lang.Integer.highestOneBit(i0);
                    api.h8.p.d = i0;
                    o1 = new api.java.util.concurrent.atomic.AtomicReference[i0];
                case 1:
                    if (i7 >= i0) { block = 3; continue; }
                case 2:
                    o2 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
                    ((api.java.util.concurrent.atomic.AtomicReference) o2).$init();
                    ((Object[]) o1)[i7] = o2;
                    i7 = i7 + 1;
                    block = 1; continue;
                case 3:
                    api.h8.p.e = o1;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b(Lh8/o;)V */
    public static void b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "segment";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.h8.o) arg1).f;
                    if (o0 != null) { block = 12; continue; }
                case 1:
                    o0 = ((api.h8.o) arg1).g;
                    if (o0 != null) { block = 12; continue; }
                case 2:
                    i0 = ((api.h8.o) arg1).d;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = api.h8.p.a;
                    o0 = ((api.h8.p) o0).a();
                    o1 = api.h8.p.c;
                    o2 = ((api.java.util.concurrent.atomic.AtomicReference) o0).getAndSet(o1);
                    o2 = bridge.Runtime.cast(o2, api.h8.o.class);
                    if (o2 != o1) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    i1 = 0;
                    o1 = null;
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    i3 = ((api.h8.o) o2).c;
                    block = 9; continue;
                case 8:
                    i3 = i1;
                case 9:
                    i4 = api.h8.p.b;
                    if (i3 < i4) { block = 11; continue; }
                case 10:
                    ((api.java.util.concurrent.atomic.AtomicReference) o0).set(o2);
                    return;
                case 11:
                    ((api.h8.o) arg1).f = o2;
                    ((api.h8.o) arg1).b = i1;
                    i3 = i3 + 8192;
                    ((api.h8.o) arg1).c = i3;
                    ((api.java.util.concurrent.atomic.AtomicReference) o0).set(arg1);
                    return;
                case 12:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Failed requirement.";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c()Lh8/o; */
    public static Object c() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.h8.p.a;
                    o0 = ((api.h8.p) o0).a();
                    o1 = api.h8.p.c;
                    o2 = ((api.java.util.concurrent.atomic.AtomicReference) o0).getAndSet(o1);
                    o2 = bridge.Runtime.cast(o2, api.h8.o.class);
                    if (o2 != o1) { block = 2; continue; }
                case 1:
                    o0 = api.h8.o.$allocate();
                    ((api.h8.o) o0).$init();
                    return o0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    ((api.java.util.concurrent.atomic.AtomicReference) o0).set(o1);
                    o0 = api.h8.o.$allocate();
                    ((api.h8.o) o0).$init();
                    return o0;
                case 4:
                    o3 = ((api.h8.o) o2).f;
                    ((api.java.util.concurrent.atomic.AtomicReference) o0).set(o3);
                    ((api.h8.o) o2).f = o1;
                    i0 = 0;
                    o0 = null;
                    ((api.h8.o) o2).c = i0;
                    return o2;
            }
        }
    }

    /** a()Ljava/util/concurrent/atomic/AtomicReference; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        o0 = api.java.lang.Thread.currentThread();
        l0 = ((api.java.lang.Thread) o0).getId();
        i2 = api.h8.p.d;
        l2 = (long) i2;
        l4 = 1L;
        l2 = l2 - l4;
        l0 = l0 & l2;
        i0 = (int) l0;
        o1 = api.h8.p.e;
        o0 = ((Object[]) o1)[i0];
        return o0;
    }
}
