package lowered.h8;

/** h8.m */
public final class m {
    /** Lh8/r; */
    public Object e;
    /** Lh8/b; */
    public Object i;
    public boolean j;

    /** <init>(Lh8/r;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "sink";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.h8.m) self).e = arg1;
        arg1 = api.h8.b.$allocate();
        ((api.h8.b) arg1).$init();
        ((api.h8.m) self).i = arg1;
        return;
    }

    /** A(J)Lh8/c; */
    public static Object A(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.h8.m) self).j;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.h8.m) self).i;
                    ((api.h8.b) o0).b1(arg1);
                    oA1 = ((api.h8.m) self).f();
                    return oA1;
                case 2:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "closed";
                    oA2 = ((api.java.lang.Object) oA2).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** C(Lh8/s;)J */
    public static long C(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i4 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    l0 = 0L;
                case 1:
                    o2 = ((api.h8.m) self).i;
                    l3 = 8192L;
                    l2 = ((api.h8.s) arg1).J0(o2, l3);
                    l4 = -1L;
                    i4 = Long.compare(l2, l4);
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    l0 = l0 + l2;
                    ((api.h8.m) self).f();
                    block = 1; continue;
                case 3:
                    return l0;
            }
        }
    }

    /** E(I)Lh8/c; */
    public static Object E(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.h8.m) self).j;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.h8.m) self).i;
                    ((api.h8.b) o0).Z0(arg1);
                    oA1 = ((api.h8.m) self).f();
                    return oA1;
                case 2:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "closed";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** I(I)Lh8/c; */
    public static Object I(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.h8.m) self).j;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.h8.m) self).i;
                    ((api.h8.b) o0).X0(arg1);
                    oA1 = ((api.h8.m) self).f();
                    return oA1;
                case 2:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "closed";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** K(Lh8/e;)Lh8/c; */
    public static Object K(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "byteString";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.h8.m) self).j;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.h8.m) self).i;
                    ((api.h8.b) o0).U0(arg1);
                    arg1 = ((api.h8.m) self).f();
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "closed";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b0(Ljava/lang/String;)Lh8/c; */
    public static Object b0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "string";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.h8.m) self).j;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.h8.m) self).i;
                    ((api.h8.b) o0).c1(arg1);
                    arg1 = ((api.h8.m) self).f();
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "closed";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.h8.m) self).j;
                    if (i0 != 0) { block = 13; continue; }
                case 1:
                    try {
                        o0 = ((api.h8.m) self).i;
                        l0 = ((api.h8.b) o0).Q0();
                        l2 = 0L;
                        i0 = Long.compare(l0, l2);
                        if (i0 <= 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.h8.m) self).e;
                        o1 = ((api.h8.m) self).i;
                        l2 = ((api.h8.b) o1).Q0();
                        ((api.h8.r) o0).k0(o1, l2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    try {
                        o1 = ((api.h8.m) self).e;
                        ((api.h8.r) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 10; continue;
                case 8:
                    o1 = caughtError;
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    o0 = o1;
                case 10:
                    i1 = 1;
                    ((api.h8.m) self).j = i1;
                    if (o0 != null) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    throw (Throwable) o0;
                case 13:
                    return;
            }
        }
    }

    /** f()Lh8/c; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.h8.m) self).j;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.h8.m) self).i;
                    l0 = ((api.h8.b) o0).m();
                    l2 = 0L;
                    i2 = Long.compare(l0, l2);
                    if (i2 <= 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.h8.m) self).e;
                    o3 = ((api.h8.m) self).i;
                    ((api.h8.r) o2).k0(o3, l0);
                case 3:
                    return self;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "closed";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** flush()V */
    public static void flush(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.h8.m) self).j;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.h8.m) self).i;
                    l0 = ((api.h8.b) o0).Q0();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.h8.m) self).e;
                    o1 = ((api.h8.m) self).i;
                    l2 = ((api.h8.b) o1).Q0();
                    ((api.h8.r) o0).k0(o1, l2);
                case 3:
                    o0 = ((api.h8.m) self).e;
                    ((api.h8.r) o0).flush();
                    return;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "closed";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** isOpen()Z */
    public static int isOpen(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.h8.m) self).j;
        i0 = i0 ^ 1;
        return i0;
    }

    /** j0(Ljava/lang/String;II)Lh8/c; */
    public static Object j0(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "string";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.h8.m) self).j;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.h8.m) self).i;
                    ((api.h8.b) o0).d1(arg1, arg2, arg3);
                    arg1 = ((api.h8.m) self).f();
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "closed";
                    oA2 = ((api.java.lang.Object) oA2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** k0(Lh8/b;J)V */
    public static void k0(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.h8.m) self).j;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.h8.m) self).i;
                    ((api.h8.b) o0).k0(arg1, arg2);
                    ((api.h8.m) self).f();
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "closed";
                    oA2 = ((api.java.lang.Object) oA2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "buffer(";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.h8.m) self).e;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** v()Lh8/c; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.h8.m) self).j;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.h8.m) self).i;
                    l0 = ((api.h8.b) o0).Q0();
                    l2 = 0L;
                    i2 = Long.compare(l0, l2);
                    if (i2 <= 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.h8.m) self).e;
                    o3 = ((api.h8.m) self).i;
                    ((api.h8.r) o2).k0(o3, l0);
                case 3:
                    return self;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "closed";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** write(Ljava/nio/ByteBuffer;)I */
    public static int write(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.h8.m) self).j;
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.h8.m) self).i;
                    iA1 = ((api.h8.b) o0).write(arg1);
                    ((api.h8.m) self).f();
                    return iA1;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "closed";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
