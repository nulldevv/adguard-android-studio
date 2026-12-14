package lowered.E;

/** E.h$c */
public final class h$c {
    public String i;
    /** Ljava/net/InetSocketAddress; */
    public Object j;
    public String k;
    public String l;
    public long m;
    public long n;
    /** LF/w; */
    public Object o;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o9 = null, o11 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i9 = 0, i10 = 0, i11 = 0;
        long l5 = 0L, l7 = 0L;
        i10 = 127;
        i11 = 0;
        o11 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        l5 = 0L;
        l7 = 0L;
        i9 = 0;
        o9 = null;
        o0 = self;
        ((api.E.h$c) o0).$init(o1, o2, o3, o4, l5, l7, o9, i10, o11);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJLF/w;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, long arg5, long arg6, Object arg7) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "packageName";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        i0 = 0;
        o0 = null;
        ((api.E.h) self).$init(o0);
        ((api.E.h$c) self).i = arg1;
        ((api.E.h$c) self).j = arg2;
        ((api.E.h$c) self).k = arg3;
        ((api.E.h$c) self).l = arg4;
        ((api.E.h$c) self).m = arg5;
        ((api.E.h$c) self).n = arg6;
        ((api.E.h$c) self).o = arg7;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJLF/w;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, long arg5, long arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA5 = null, oA10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l6 = 0L, l8 = 0L, lA6 = 0L, lA8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg8 & 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "";
                    block = 3; continue;
                case 2:
                    o0 = arg1;
                case 3:
                    i1 = arg8 & 2;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = o2;
                    block = 6; continue;
                case 5:
                    o1 = arg2;
                case 6:
                    i3 = arg8 & 4;
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o3 = o2;
                    block = 9; continue;
                case 8:
                    o3 = arg3;
                case 9:
                    i4 = arg8 & 8;
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    o4 = o2;
                    block = 12; continue;
                case 11:
                    o4 = arg4;
                case 12:
                    i5 = arg8 & 16;
                    l6 = 0L;
                    if (i5 == 0) { block = 14; continue; }
                case 13:
                    l8 = l6;
                    block = 15; continue;
                case 14:
                    l8 = arg5;
                case 15:
                    i5 = arg8 & 32;
                    if (i5 == 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    l6 = arg6;
                case 18:
                    i5 = arg8 & 64;
                    if (i5 == 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    o2 = arg7;
                case 21:
                    arg1 = self;
                    arg2 = o0;
                    arg3 = o1;
                    arg4 = o3;
                    oA5 = o4;
                    lA6 = l8;
                    lA8 = l6;
                    oA10 = o2;
                    ((api.E.h$c) arg1).$init(arg2, arg3, arg4, oA5, lA6, lA8, oA10);
                    return;
            }
        }
    }

    /** a()J */
    public static long a(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.E.h$c) self).m;
        return l0;
    }

    /** b()Ljava/net/InetSocketAddress; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.h$c) self).j;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.h$c) self).k;
        return o0;
    }

    /** d()J */
    public static long d(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.E.h$c) self).n;
        return l0;
    }

    /** e()LF/w; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.h$c) self).o;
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
                    i1 = (arg1 instanceof api.E.h$c ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.E.h$c.class);
                    o1 = ((api.E.h$c) self).i;
                    o3 = ((api.E.h$c) arg1).i;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.E.h$c) self).j;
                    o3 = ((api.E.h$c) arg1).j;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.E.h$c) self).k;
                    o3 = ((api.E.h$c) arg1).k;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.E.h$c) self).l;
                    o3 = ((api.E.h$c) arg1).l;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    l3 = ((api.E.h$c) self).m;
                    l5 = ((api.E.h$c) arg1).m;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    l3 = ((api.E.h$c) self).n;
                    l5 = ((api.E.h$c) arg1).n;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.E.h$c) self).o;
                    arg1 = ((api.E.h$c) arg1).o;
                    iA1 = api.kotlin.jvm.internal.p.a(o1, arg1);
                    if (iA1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.h$c) self).i;
        return o0;
    }

    /** g()Ljava/lang/String; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.h$c) self).l;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E.h$c) self).i;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.E.h$c) self).j;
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
                    o1 = ((api.E.h$c) self).k;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.h$c) self).l;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    i1 = i2;
                    block = 9; continue;
                case 8:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 9:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l3 = ((api.E.h$c) self).m;
                    i1 = api.java.lang.Long.$hashCode(l3);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l3 = ((api.E.h$c) self).n;
                    i1 = api.java.lang.Long.$hashCode(l3);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.h$c) self).o;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o8 = null, o9 = null, o10 = null;
        long l4 = 0L, l6 = 0L;
        o0 = ((api.E.h$c) self).i;
        o1 = ((api.E.h$c) self).j;
        o2 = ((api.E.h$c) self).k;
        o3 = ((api.E.h$c) self).l;
        l4 = ((api.E.h$c) self).m;
        l6 = ((api.E.h$c) self).n;
        o8 = ((api.E.h$c) self).o;
        o9 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o9).$init();
        o10 = "BlockedByFirewallRequest(packageName=";
        ((api.java.lang.StringBuilder) o9).append(o10);
        ((api.java.lang.StringBuilder) o9).append(o0);
        o0 = ", destinationAddress=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(o1);
        o0 = ", domain=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append(o2);
        o0 = ", requestUrl=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append(o3);
        o0 = ", creationTime=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append(l4);
        o0 = ", elapsedTime=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append(l6);
        o0 = ", firewallBlockingStrategy=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(o8);
        o0 = ")";
        ((api.java.lang.StringBuilder) o9).append(o0);
        o0 = ((api.java.lang.StringBuilder) o9).$toString();
        return o0;
    }
}
