package lowered.x8;

/** DNSInput.java (x8.s) */
public final class DNSInput {
    /** [B */
    public byte[] a;
    public int b;
    public int c;
    public int d;
    public int e;

    /** <init>([B)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.x8.DNSInput) self).a = arg1;
        i0 = 0;
        o0 = null;
        ((api.x8.DNSInput) self).b = i0;
        iA1 = java.lang.reflect.Array.getLength(arg1);
        ((api.x8.DNSInput) self).c = iA1;
        iA1 = -1;
        ((api.x8.DNSInput) self).d = iA1;
        ((api.x8.DNSInput) self).e = iA1;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.x8.DNSInput) self).a;
        i0 = java.lang.reflect.Array.getLength(o0);
        ((api.x8.DNSInput) self).c = i0;
        return;
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.x8.DNSInput) self).b;
        return i0;
    }

    /** c(I)V */
    public static void c(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x8.DNSInput) self).a;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 >= i1) { block = 2; continue; }
                case 1:
                    ((api.x8.DNSInput) self).b = arg1;
                    arg1 = java.lang.reflect.Array.getLength(o0);
                    ((api.x8.DNSInput) self).c = arg1;
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "cannot jump past end of input";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** d([BII)V */
    public static void d(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        ((api.x8.DNSInput) self).l(arg3);
        o0 = ((api.x8.DNSInput) self).a;
        i1 = ((api.x8.DNSInput) self).b;
        api.java.lang.System.arraycopy(o0, i1, arg1, arg2, arg3);
        iA1 = ((api.x8.DNSInput) self).b;
        iA1 = iA1 + arg3;
        ((api.x8.DNSInput) self).b = iA1;
        return;
    }

    /** e()[B */
    public static Object e(Object self) throws Throwable {
        Object o1 = null, o2 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        i0 = ((api.x8.DNSInput) self).k();
        o1 = new byte[i0];
        o2 = ((api.x8.DNSInput) self).a;
        i3 = ((api.x8.DNSInput) self).b;
        i4 = 0;
        o4 = null;
        api.java.lang.System.arraycopy(o2, i3, o1, i4, i0);
        i2 = ((api.x8.DNSInput) self).b;
        i2 = i2 + i0;
        ((api.x8.DNSInput) self).b = i2;
        return o1;
    }

    /** f(I)[B */
    public static Object f(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        ((api.x8.DNSInput) self).l(arg1);
        o0 = new byte[arg1];
        o1 = ((api.x8.DNSInput) self).a;
        i2 = ((api.x8.DNSInput) self).b;
        i3 = 0;
        o3 = null;
        api.java.lang.System.arraycopy(o1, i2, o0, i3, arg1);
        i1 = ((api.x8.DNSInput) self).b;
        i1 = i1 + arg1;
        ((api.x8.DNSInput) self).b = i1;
        return o0;
    }

    /** g()[B */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = 1;
        ((api.x8.DNSInput) self).l(i0);
        o0 = ((api.x8.DNSInput) self).a;
        i1 = ((api.x8.DNSInput) self).b;
        i2 = i1 + 1;
        ((api.x8.DNSInput) self).b = i2;
        i0 = ((byte[]) o0)[i1];
        i0 = i0 & 255;
        o0 = ((api.x8.DNSInput) self).f(i0);
        return o0;
    }

    /** h()I */
    public static int h(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        i0 = 2;
        ((api.x8.DNSInput) self).l(i0);
        o1 = ((api.x8.DNSInput) self).a;
        i2 = ((api.x8.DNSInput) self).b;
        i3 = i2 + 1;
        i4 = ((byte[]) o1)[i2];
        i4 = i4 & 255;
        i2 = i2 + i0;
        ((api.x8.DNSInput) self).b = i2;
        i0 = ((byte[]) o1)[i3];
        i0 = i0 & 255;
        i1 = i4 << 8;
        i1 = i1 + i0;
        return i1;
    }

    /** i()J */
    public static long i(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l1 = 0L, l3 = 0L;
        i0 = 4;
        ((api.x8.DNSInput) self).l(i0);
        o1 = ((api.x8.DNSInput) self).a;
        i2 = ((api.x8.DNSInput) self).b;
        i3 = i2 + 1;
        i4 = ((byte[]) o1)[i2];
        i4 = i4 & 255;
        i5 = i2 + 2;
        i3 = ((byte[]) o1)[i3];
        i3 = i3 & 255;
        i6 = i2 + 3;
        i5 = ((byte[]) o1)[i5];
        i5 = i5 & 255;
        i2 = i2 + i0;
        ((api.x8.DNSInput) self).b = i2;
        i0 = ((byte[]) o1)[i6];
        i0 = i0 & 255;
        l1 = (long) i4;
        i4 = 24;
        l1 = l1 << i4;
        i3 = i3 << 16;
        l3 = (long) i3;
        l1 = l1 + l3;
        i3 = i5 << 8;
        l3 = (long) i3;
        l1 = l1 + l3;
        l3 = (long) i0;
        l1 = l1 + l3;
        return l1;
    }

    /** j()I */
    public static int j(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = 1;
        ((api.x8.DNSInput) self).l(i0);
        o0 = ((api.x8.DNSInput) self).a;
        i1 = ((api.x8.DNSInput) self).b;
        i2 = i1 + 1;
        ((api.x8.DNSInput) self).b = i2;
        i0 = ((byte[]) o0)[i1];
        i0 = i0 & 255;
        return i0;
    }

    /** k()I */
    public static int k(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.x8.DNSInput) self).c;
        i1 = ((api.x8.DNSInput) self).b;
        i0 = i0 - i1;
        return i0;
    }

    /** l(I)V */
    public static void l(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.DNSInput) self).k();
                    if (arg1 > i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = api.x8.WireParseException.$allocate();
                    o0 = "end of input";
                    ((api.x8.WireParseException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.DNSInput) self).d;
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    ((api.x8.DNSInput) self).b = i0;
                    i0 = ((api.x8.DNSInput) self).e;
                    ((api.x8.DNSInput) self).c = i0;
                    i0 = -1;
                    ((api.x8.DNSInput) self).d = i0;
                    ((api.x8.DNSInput) self).e = i0;
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "no previous state";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** n(I)V */
    public static void n(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x8.DNSInput) self).a;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 > i0) { block = 2; continue; }
                case 1:
                    ((api.x8.DNSInput) self).c = arg1;
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "cannot set active region past end of input";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** o()V */
    public static void o(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.x8.DNSInput) self).b;
        ((api.x8.DNSInput) self).d = i0;
        i0 = ((api.x8.DNSInput) self).c;
        ((api.x8.DNSInput) self).e = i0;
        return;
    }

    /** p()I */
    public static int p(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.x8.DNSInput) self).c;
        return i0;
    }

    /** q(I)V */
    public static void q(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x8.DNSInput) self).a;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = ((api.x8.DNSInput) self).b;
                    i0 = i0 - i1;
                    if (arg1 > i0) { block = 2; continue; }
                case 1:
                    i1 = i1 + arg1;
                    ((api.x8.DNSInput) self).c = i1;
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "cannot set active region past end of input";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }
}
