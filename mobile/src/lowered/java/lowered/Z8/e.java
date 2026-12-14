package lowered.Z8;

/** Z8.e */
public final class e {
    /** LZ8/e$a; */
    public static Object k;
    /** LZ8/e; */
    public static Object l;
    /** [B */
    public byte[] e;
    public transient int i;
    public transient String j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.Z8.e$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.Z8.e$a) o0).$init(o1);
        api.Z8.e.k = o0;
        o0 = api.Z8.e.$allocate();
        i1 = 0;
        o1 = null;
        o1 = new byte[i1];
        ((api.Z8.e) o0).$init(o1);
        api.Z8.e.l = o0;
        return;
    }

    /** <init>([B)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "data";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.Z8.e) self).e = arg1;
        return;
    }

    /** e(Ljava/lang/String;)LZ8/e; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.Z8.e.k;
        arg1 = ((api.Z8.e$a) o0).a(arg1);
        return arg1;
    }

    /** c(LZ8/e;)I */
    public static int c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "other";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.Z8.e) self).u();
                    i1 = ((api.Z8.e) arg1).u();
                    i2 = api.java.lang.Math.min(i0, i1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    i5 = -1;
                    i6 = 1;
                    if (i4 >= i2) { block = 7; continue; }
                case 2:
                    i7 = ((api.Z8.e) self).f(i4);
                    i7 = i7 & 255;
                    i8 = ((api.Z8.e) arg1).f(i4);
                    i8 = i8 & 255;
                    if (i7 != i8) { block = 4; continue; }
                case 3:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 4:
                    if (i7 >= i8) { block = 6; continue; }
                case 5:
                    i3 = i5;
                    block = 11; continue;
                case 6:
                    i3 = i6;
                    block = 11; continue;
                case 7:
                    if (i0 != i1) { block = 9; continue; }
                case 8:
                    block = 11; continue;
                case 9:
                    if (i0 >= i1) { block = 6; continue; }
                case 10:
                    block = 5; continue;
                case 11:
                    return i3;
            }
        }
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.Z8.e.class);
        iA1 = ((api.Z8.e) self).c(arg1);
        return iA1;
    }

    /** d(I[BII)V */
    public static void d(Object self, int arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = "target";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.Z8.e) self).i();
        arg4 = arg4 + arg1;
        api.f7.i.g(o0, arg2, arg3, arg1, arg4);
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    block = 7; continue;
                case 2:
                    i1 = (arg1 instanceof api.Z8.e ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.Z8.e.class);
                    i1 = ((api.Z8.e) arg1).u();
                    o3 = ((api.Z8.e) self).i();
                    i3 = java.lang.reflect.Array.getLength(o3);
                    if (i1 != i3) { block = 6; continue; }
                case 4:
                    o1 = ((api.Z8.e) self).i();
                    o3 = ((api.Z8.e) self).i();
                    i3 = java.lang.reflect.Array.getLength(o3);
                    iA1 = ((api.Z8.e) arg1).q(i2, o1, i2, i3);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = i2;
                case 7:
                    return i0;
            }
        }
    }

    /** f(I)B */
    public static int f(Object self, int arg1) throws Throwable {
        arg1 = ((api.Z8.e) self).o(arg1);
        return arg1;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z8.e) self).j();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = ((api.Z8.e) self).i();
                    i0 = api.java.util.Arrays.$hashCode$4(o0);
                    ((api.Z8.e) self).r(i0);
                case 3:
                    return i0;
            }
        }
    }

    /** i()[B */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z8.e) self).e;
        return o0;
    }

    /** j()I */
    public static int j(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Z8.e) self).i;
        return i0;
    }

    /** k()I */
    public static int k(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.Z8.e) self).i();
        i0 = java.lang.reflect.Array.getLength(o0);
        return i0;
    }

    /** l()Ljava/lang/String; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z8.e) self).j;
        return o0;
    }

    /** m()Ljava/lang/String; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o7 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z8.e) self).i();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i0 = i0 * 2;
                    o0 = new char[i0];
                    o1 = ((api.Z8.e) self).i();
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    i5 = ((byte[]) o1)[i3];
                    i6 = i4 + 1;
                    o7 = api.a9.b.d();
                    i8 = i5 >> 4;
                    i8 = i8 & 15;
                    i7 = ((char[]) o7)[i8];
                    ((char[]) o0)[i4] = (char) i7;
                    i4 = i4 + 2;
                    o7 = api.a9.b.d();
                    i5 = i5 & 15;
                    i5 = ((char[]) o7)[i5];
                    ((char[]) o0)[i6] = (char) i5;
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    o0 = api.N8.o.q(o0);
                    return o0;
            }
        }
    }

    /** n()[B */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z8.e) self).i();
        return o0;
    }

    /** o(I)B */
    public static int o(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z8.e) self).i();
        arg1 = ((byte[]) o0)[arg1];
        return arg1;
    }

    /** p(ILZ8/e;II)Z */
    public static int p(Object self, int arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = "other";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.Z8.e) self).i();
        arg1 = ((api.Z8.e) arg2).q(arg3, o0, arg1, arg4);
        return arg1;
    }

    /** q(I[BII)Z */
    public static int q(Object self, int arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "other";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    if (arg1 < 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.Z8.e) self).i();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i0 = i0 - arg4;
                    if (arg1 > i0) { block = 6; continue; }
                case 2:
                    if (arg3 < 0) { block = 6; continue; }
                case 3:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i0 = i0 - arg4;
                    if (arg3 > i0) { block = 6; continue; }
                case 4:
                    o0 = ((api.Z8.e) self).i();
                    arg1 = api.Z8.a.a(o0, arg1, arg2, arg3, arg4);
                    if (arg1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = 1;
                    block = 7; continue;
                case 6:
                    arg1 = 0;
                    oA1 = null;
                case 7:
                    return arg1;
            }
        }
    }

    /** r(I)V */
    public static void r(Object self, int arg1) throws Throwable {
        ((api.Z8.e) self).i = arg1;
        return;
    }

    /** t(Ljava/lang/String;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        ((api.Z8.e) self).j = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o18 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i10 = 0, i11 = 0, i12 = 0, i16 = 0, i17 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z8.e) self).i();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = "[size=0]";
                case 2:
                    o2 = self;
                    block = 17; continue;
                case 3:
                    o0 = ((api.Z8.e) self).i();
                    i1 = 64;
                    i0 = api.a9.b.a(o0, i1);
                    i2 = -1;
                    o3 = "\u2026]";
                    i4 = 0;
                    o4 = null;
                    o5 = "[size=";
                    i6 = 93;
                    if (i0 != i2) { block = 14; continue; }
                case 4:
                    o0 = ((api.Z8.e) self).i();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 > i1) { block = 6; continue; }
                case 5:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "[hex=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.Z8.e) self).m();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$3(i6);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 2; continue;
                case 6:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o5);
                    o2 = ((api.Z8.e) self).i();
                    i2 = java.lang.reflect.Array.getLength(o2);
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    o2 = " hex=";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = self;
                    i1 = api.Z8.a.c(o2, i1);
                    o5 = ((api.Z8.e) self).i();
                    i5 = java.lang.reflect.Array.getLength(o5);
                    if (i1 > i5) { block = 13; continue; }
                case 7:
                    if (i1 < 0) { block = 12; continue; }
                case 8:
                    o5 = ((api.Z8.e) self).i();
                    i5 = java.lang.reflect.Array.getLength(o5);
                    if (i1 != i5) { block = 10; continue; }
                case 9:
                    o5 = o2;
                    block = 11; continue;
                case 10:
                    o5 = api.Z8.e.$allocate();
                    o6 = ((api.Z8.e) self).i();
                    o1 = api.f7.i.k(o6, i4, i1);
                    ((api.Z8.e) o5).$init(o1);
                case 11:
                    o1 = ((api.Z8.e) o5).m();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 17; continue;
                case 12:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "endIndex < beginIndex";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 13:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "endIndex > length(";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.Z8.e) self).i();
                    i1 = java.lang.reflect.Array.getLength(o1);
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    i1 = 41;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o0);
                    throw (Throwable) o1;
                case 14:
                    o2 = self;
                    o1 = ((api.Z8.e) self).w();
                    o7 = ((api.java.lang.String) o1).substring(i4, i0);
                    o4 = "substring(...)";
                    api.kotlin.jvm.internal.p.f(o7, o4);
                    i11 = 4;
                    i12 = 0;
                    o12 = null;
                    o8 = "\\";
                    o9 = "\\\\";
                    i10 = 0;
                    o10 = null;
                    o13 = api.N8.o.E(o7, o8, o9, i10, i11, o12);
                    i17 = 4;
                    i18 = 0;
                    o18 = null;
                    o14 = "\n";
                    o15 = "\\n";
                    i16 = 0;
                    o16 = null;
                    o7 = api.N8.o.E(o13, o14, o15, i16, i17, o18);
                    o8 = "\r";
                    o9 = "\\r";
                    o4 = api.N8.o.E(o7, o8, o9, i10, i11, o12);
                    i1 = ((api.java.lang.String) o1).length();
                    if (i0 >= i1) { block = 16; continue; }
                case 15:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o5);
                    o1 = ((api.Z8.e) self).i();
                    i1 = java.lang.reflect.Array.getLength(o1);
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = " text=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 17; continue;
                case 16:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "[text=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    ((api.java.lang.StringBuilder) o0).append$3(i6);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                case 17:
                    return o0;
            }
        }
    }

    /** u()I */
    public static int u(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Z8.e) self).k();
        return i0;
    }

    /** v(LZ8/e;)Z */
    public static int v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        o0 = "prefix";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i0 = ((api.Z8.e) arg1).u();
        i1 = 0;
        o1 = null;
        iA1 = ((api.Z8.e) self).p(i1, arg1, i1, i0);
        return iA1;
    }

    /** w()Ljava/lang/String; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z8.e) self).l();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.Z8.e) self).n();
                    o0 = api.Z8.v.b(o0);
                    ((api.Z8.e) self).t(o0);
                case 2:
                    return o0;
            }
        }
    }

    /** x(LZ8/b;II)V */
    public static void x(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "buffer";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        api.a9.b.c(self, arg1, arg2, arg3);
        return;
    }
}
