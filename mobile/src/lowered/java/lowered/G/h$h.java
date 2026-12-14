package lowered.G;

/** G.h$h */
public final class h$h {
    public String i;
    public long j;
    public long k;
    /** Ljava/net/InetSocketAddress; */
    public Object l;
    public String m;
    public String n;
    public long o;
    public long p;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o6 = null, o7 = null, o8 = null, o14 = null;
        int i1 = 0, i6 = 0, i7 = 0, i8 = 0, i13 = 0, i14 = 0;
        long l2 = 0L, l4 = 0L, l9 = 0L, l11 = 0L;
        i13 = 255;
        i14 = 0;
        o14 = null;
        i1 = 0;
        o1 = null;
        l2 = 0L;
        l4 = 0L;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        l9 = 0L;
        l11 = 0L;
        o0 = self;
        ((api.G.h$h) o0).$init(o1, l2, l4, o6, o7, o8, l9, l11, i13, o14);
        return;
    }

    /** <init>(Ljava/lang/String;JJLjava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJ)V */
    public static void initialize$2(Object self, Object arg1, long arg2, long arg3, Object arg4, Object arg5, Object arg6, long arg7, long arg8) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "packageName";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i0 = 0;
        o0 = null;
        ((api.G.h) self).$init(o0);
        ((api.G.h$h) self).i = arg1;
        ((api.G.h$h) self).j = arg2;
        ((api.G.h$h) self).k = arg3;
        ((api.G.h$h) self).l = arg4;
        ((api.G.h$h) self).m = arg5;
        ((api.G.h$h) self).n = arg6;
        ((api.G.h$h) self).o = arg7;
        ((api.G.h$h) self).p = arg8;
        return;
    }

    /** <init>(Ljava/lang/String;JJLjava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, long arg2, long arg3, Object arg4, Object arg5, Object arg6, long arg7, long arg8, int arg9, Object arg10) throws Throwable {
        Object o1 = null, o2 = null, o9 = null, o10 = null, oA2 = null, oA9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i9 = 0, i10 = 0, i11 = 0;
        long l3 = 0L, l5 = 0L, l7 = 0L, l11 = 0L, lA3 = 0L, lA5 = 0L, lA10 = 0L, lA12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg9;
                    i1 = i0 & 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = "";
                    block = 3; continue;
                case 2:
                    o1 = arg1;
                case 3:
                    i2 = i0 & 2;
                    l3 = 0L;
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    l5 = l3;
                    block = 6; continue;
                case 5:
                    l5 = arg2;
                case 6:
                    i2 = i0 & 4;
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    l7 = l3;
                    block = 9; continue;
                case 8:
                    l7 = arg3;
                case 9:
                    i2 = i0 & 8;
                    i9 = 0;
                    o9 = null;
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    o2 = o9;
                    block = 12; continue;
                case 11:
                    o2 = arg4;
                case 12:
                    i10 = i0 & 16;
                    if (i10 == 0) { block = 14; continue; }
                case 13:
                    o10 = o9;
                    block = 15; continue;
                case 14:
                    o10 = arg5;
                case 15:
                    i11 = i0 & 32;
                    if (i11 == 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    o9 = arg6;
                case 18:
                    i11 = i0 & 64;
                    if (i11 == 0) { block = 20; continue; }
                case 19:
                    l11 = l3;
                    block = 21; continue;
                case 20:
                    l11 = arg7;
                case 21:
                    i0 = i0 & 128;
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    l3 = arg8;
                case 24:
                    arg1 = self;
                    oA2 = o1;
                    lA3 = l5;
                    lA5 = l7;
                    arg5 = o2;
                    arg6 = o10;
                    oA9 = o9;
                    lA10 = l11;
                    lA12 = l3;
                    ((api.G.h$h) arg1).$init(oA2, lA3, lA5, arg5, arg6, oA9, lA10, lA12);
                    return;
            }
        }
    }

    /** a()J */
    public static long a(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.G.h$h) self).j;
        return l0;
    }

    /** b()Ljava/net/InetSocketAddress; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.h$h) self).l;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.h$h) self).m;
        return o0;
    }

    /** d()J */
    public static long d(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.G.h$h) self).k;
        return l0;
    }

    /** e()Ljava/lang/String; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.h$h) self).i;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.G.h$h ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$h.class);
                    o1 = ((api.G.h$h) self).i;
                    o3 = ((api.G.h$h) arg1).i;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    l3 = ((api.G.h$h) self).j;
                    l5 = ((api.G.h$h) arg1).j;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    l3 = ((api.G.h$h) self).k;
                    l5 = ((api.G.h$h) arg1).k;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.G.h$h) self).l;
                    o3 = ((api.G.h$h) arg1).l;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.G.h$h) self).m;
                    o3 = ((api.G.h$h) arg1).m;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.G.h$h) self).n;
                    o3 = ((api.G.h$h) arg1).n;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    l3 = ((api.G.h$h) self).o;
                    l5 = ((api.G.h$h) arg1).o;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    l3 = ((api.G.h$h) self).p;
                    l5 = ((api.G.h$h) arg1).p;
                    iA1 = Long.compare(l3, l5);
                    if (iA1 == 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    return i0;
            }
        }
    }

    /** f()J */
    public static long f(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.G.h$h) self).p;
        return l0;
    }

    /** g()Ljava/lang/String; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.h$h) self).n;
        return o0;
    }

    /** h()J */
    public static long h(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.G.h$h) self).o;
        return l0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.h$h) self).i;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    l1 = ((api.G.h$h) self).j;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.G.h$h) self).k;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.h$h) self).l;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.net.InetSocketAddress) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.h$h) self).m;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.h$h) self).n;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.String) o1).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    l1 = ((api.G.h$h) self).o;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.G.h$h) self).p;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o5 = null, o6 = null, o7 = null, o12 = null, o13 = null;
        long l1 = 0L, l3 = 0L, l8 = 0L, l10 = 0L;
        o0 = ((api.G.h$h) self).i;
        l1 = ((api.G.h$h) self).j;
        l3 = ((api.G.h$h) self).k;
        o5 = ((api.G.h$h) self).l;
        o6 = ((api.G.h$h) self).m;
        o7 = ((api.G.h$h) self).n;
        l8 = ((api.G.h$h) self).o;
        l10 = ((api.G.h$h) self).p;
        o12 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o12).$init();
        o13 = "BypassedRequest(packageName=";
        ((api.java.lang.StringBuilder) o12).append(o13);
        ((api.java.lang.StringBuilder) o12).append(o0);
        o0 = ", creationTime=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(l1);
        o0 = ", elapsedTime=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(l3);
        o0 = ", destinationAddress=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append$2(o5);
        o0 = ", domain=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o6);
        o0 = ", requestUrl=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o7);
        o0 = ", sent=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(l8);
        o0 = ", received=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(l10);
        o0 = ")";
        ((api.java.lang.StringBuilder) o12).append(o0);
        o0 = ((api.java.lang.StringBuilder) o12).$toString();
        return o0;
    }
}
