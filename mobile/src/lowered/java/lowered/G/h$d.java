package lowered.G;

/** G.h$d */
public final class h$d {
    public String i;
    /** Ljava/net/InetSocketAddress; */
    public Object j;
    public String k;
    public String l;
    public long m;
    public long n;
    /** Lcom/adguard/filter/NativeFilterRule; */
    public Object o;
    /** Ljava/util/EnumSet; */
    public Object p;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o9 = null, o10 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        long l5 = 0L, l7 = 0L;
        i11 = 255;
        i12 = 0;
        o12 = null;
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
        i10 = 0;
        o10 = null;
        o0 = self;
        ((api.G.h$d) o0).$init(o1, o2, o3, o4, l5, l7, o9, o10, i11, o12);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJLcom/adguard/filter/NativeFilterRule;Ljava/util/EnumSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, long arg5, long arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "packageName";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i0 = 0;
        o0 = null;
        ((api.G.h) self).$init(o0);
        ((api.G.h$d) self).i = arg1;
        ((api.G.h$d) self).j = arg2;
        ((api.G.h$d) self).k = arg3;
        ((api.G.h$d) self).l = arg4;
        ((api.G.h$d) self).m = arg5;
        ((api.G.h$d) self).n = arg6;
        ((api.G.h$d) self).o = arg7;
        ((api.G.h$d) self).p = arg8;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJLcom/adguard/filter/NativeFilterRule;Ljava/util/EnumSet;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, long arg5, long arg6, Object arg7, Object arg8, int arg9, Object arg10) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA5 = null, oA11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l7 = 0L, l9 = 0L, lA6 = 0L, lA8 = 0L;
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
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = o3;
                    block = 6; continue;
                case 5:
                    o2 = arg2;
                case 6:
                    i4 = i0 & 4;
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o4 = o3;
                    block = 9; continue;
                case 8:
                    o4 = arg3;
                case 9:
                    i5 = i0 & 8;
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o5 = o3;
                    block = 12; continue;
                case 11:
                    o5 = arg4;
                case 12:
                    i6 = i0 & 16;
                    l7 = 0L;
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    l9 = l7;
                    block = 15; continue;
                case 14:
                    l9 = arg5;
                case 15:
                    i6 = i0 & 32;
                    if (i6 == 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    l7 = arg6;
                case 18:
                    i6 = i0 & 64;
                    if (i6 == 0) { block = 20; continue; }
                case 19:
                    o6 = o3;
                    block = 21; continue;
                case 20:
                    o6 = arg7;
                case 21:
                    i0 = i0 & 128;
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    o3 = arg8;
                case 24:
                    arg1 = self;
                    arg2 = o1;
                    arg3 = o2;
                    arg4 = o4;
                    oA5 = o5;
                    lA6 = l9;
                    lA8 = l7;
                    arg8 = o6;
                    oA11 = o3;
                    ((api.G.h$d) arg1).$init(arg2, arg3, arg4, oA5, lA6, lA8, arg8, oA11);
                    return;
            }
        }
    }

    /** a()Lcom/adguard/filter/NativeFilterRule; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.h$d) self).o;
        return o0;
    }

    /** b()J */
    public static long b(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.G.h$d) self).m;
        return l0;
    }

    /** c()Ljava/net/InetSocketAddress; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.h$d) self).j;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.h$d) self).k;
        return o0;
    }

    /** e()J */
    public static long e(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.G.h$d) self).n;
        return l0;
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
                    i1 = (arg1 instanceof api.G.h$d ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$d.class);
                    o1 = ((api.G.h$d) self).i;
                    o3 = ((api.G.h$d) arg1).i;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.G.h$d) self).j;
                    o3 = ((api.G.h$d) arg1).j;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.G.h$d) self).k;
                    o3 = ((api.G.h$d) arg1).k;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.G.h$d) self).l;
                    o3 = ((api.G.h$d) arg1).l;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    l3 = ((api.G.h$d) self).m;
                    l5 = ((api.G.h$d) arg1).m;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    l3 = ((api.G.h$d) self).n;
                    l5 = ((api.G.h$d) arg1).n;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.G.h$d) self).o;
                    o3 = ((api.G.h$d) arg1).o;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.G.h$d) self).p;
                    arg1 = ((api.G.h$d) arg1).p;
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.h$d) self).i;
        return o0;
    }

    /** g()Ljava/util/EnumSet; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.h$d) self).p;
        return o0;
    }

    /** h()Ljava/lang/String; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.h$d) self).l;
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
                    o0 = ((api.G.h$d) self).i;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.G.h$d) self).j;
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
                    o1 = ((api.G.h$d) self).k;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.h$d) self).l;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    i1 = i2;
                    block = 9; continue;
                case 8:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 9:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l3 = ((api.G.h$d) self).m;
                    i1 = api.java.lang.Long.$hashCode(l3);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l3 = ((api.G.h$d) self).n;
                    i1 = api.java.lang.Long.$hashCode(l3);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.h$d) self).o;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    i1 = i2;
                    block = 12; continue;
                case 11:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 12:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.h$d) self).p;
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        long l4 = 0L, l6 = 0L;
        o0 = ((api.G.h$d) self).i;
        o1 = ((api.G.h$d) self).j;
        o2 = ((api.G.h$d) self).k;
        o3 = ((api.G.h$d) self).l;
        l4 = ((api.G.h$d) self).m;
        l6 = ((api.G.h$d) self).n;
        o8 = ((api.G.h$d) self).o;
        o9 = ((api.G.h$d) self).p;
        o10 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o10).$init();
        o11 = "BlockedByNetworkRuleRequest(packageName=";
        ((api.java.lang.StringBuilder) o10).append(o11);
        ((api.java.lang.StringBuilder) o10).append(o0);
        o0 = ", destinationAddress=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o1);
        o0 = ", domain=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append(o2);
        o0 = ", requestUrl=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append(o3);
        o0 = ", creationTime=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append(l4);
        o0 = ", elapsedTime=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append(l6);
        o0 = ", appliedRule=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o8);
        o0 = ", requestBlockedReason=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o9);
        o0 = ")";
        ((api.java.lang.StringBuilder) o10).append(o0);
        o0 = ((api.java.lang.StringBuilder) o10).$toString();
        return o0;
    }
}
