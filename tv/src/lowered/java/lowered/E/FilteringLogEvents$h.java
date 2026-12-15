package lowered.E;

/** FilteringLogEvents.kt (E.h$h) */
public final class FilteringLogEvents$h {
    public String packageName;
    public long creationTime;
    public long elapsedTime;
    /** Ljava/net/InetSocketAddress; */
    public Object destinationAddress;
    public String domain;
    public String requestUrl;
    public long sent;
    public long received;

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
        ((api.E.FilteringLogEvents$h) o0).$init(o1, l2, l4, o6, o7, o8, l9, l11, i13, o14);
        return;
    }

    /** <init>(Ljava/lang/String;JJLjava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJ)V */
    public static void initialize$2(Object self, Object packageName, long creationTime, long elapsedTime, Object destinationAddress, Object domain, Object requestUrl, long sent, long received) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.f(packageName, o0);
        i0 = 0;
        o0 = null;
        ((api.E.h) self).$init(o0);
        ((api.E.FilteringLogEvents$h) self).packageName = packageName;
        ((api.E.FilteringLogEvents$h) self).creationTime = creationTime;
        ((api.E.FilteringLogEvents$h) self).elapsedTime = elapsedTime;
        ((api.E.FilteringLogEvents$h) self).destinationAddress = destinationAddress;
        ((api.E.FilteringLogEvents$h) self).domain = domain;
        ((api.E.FilteringLogEvents$h) self).requestUrl = requestUrl;
        ((api.E.FilteringLogEvents$h) self).sent = sent;
        ((api.E.FilteringLogEvents$h) self).received = received;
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
                    ((api.E.FilteringLogEvents$h) arg1).$init(oA2, lA3, lA5, arg5, arg6, oA9, lA10, lA12);
                    return;
            }
        }
    }

    /** a()J */
    public static long getCreationTime(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.E.FilteringLogEvents$h) self).creationTime;
        return l0;
    }

    /** b()Ljava/net/InetSocketAddress; */
    public static Object getDestinationAddress(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$h) self).destinationAddress;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object getDomain(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$h) self).domain;
        return o0;
    }

    /** d()J */
    public static long getElapsedTime(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.E.FilteringLogEvents$h) self).elapsedTime;
        return l0;
    }

    /** e()Ljava/lang/String; */
    public static Object getPackageName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$h) self).packageName;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.E.FilteringLogEvents$h ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.E.FilteringLogEvents$h.class);
                    o1 = ((api.E.FilteringLogEvents$h) self).packageName;
                    o3 = ((api.E.FilteringLogEvents$h) other).packageName;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    l3 = ((api.E.FilteringLogEvents$h) self).creationTime;
                    l5 = ((api.E.FilteringLogEvents$h) other).creationTime;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    l3 = ((api.E.FilteringLogEvents$h) self).elapsedTime;
                    l5 = ((api.E.FilteringLogEvents$h) other).elapsedTime;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.E.FilteringLogEvents$h) self).destinationAddress;
                    o3 = ((api.E.FilteringLogEvents$h) other).destinationAddress;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.E.FilteringLogEvents$h) self).domain;
                    o3 = ((api.E.FilteringLogEvents$h) other).domain;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.E.FilteringLogEvents$h) self).requestUrl;
                    o3 = ((api.E.FilteringLogEvents$h) other).requestUrl;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    l3 = ((api.E.FilteringLogEvents$h) self).sent;
                    l5 = ((api.E.FilteringLogEvents$h) other).sent;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    l3 = ((api.E.FilteringLogEvents$h) self).received;
                    l5 = ((api.E.FilteringLogEvents$h) other).received;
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
    public static long getReceived(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.E.FilteringLogEvents$h) self).received;
        return l0;
    }

    /** g()Ljava/lang/String; */
    public static Object getRequestUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$h) self).requestUrl;
        return o0;
    }

    /** h()J */
    public static long getSent(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.E.FilteringLogEvents$h) self).sent;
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
                    o0 = ((api.E.FilteringLogEvents$h) self).packageName;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    l1 = ((api.E.FilteringLogEvents$h) self).creationTime;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.E.FilteringLogEvents$h) self).elapsedTime;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.FilteringLogEvents$h) self).destinationAddress;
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
                    o1 = ((api.E.FilteringLogEvents$h) self).domain;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.FilteringLogEvents$h) self).requestUrl;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.String) o1).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    l1 = ((api.E.FilteringLogEvents$h) self).sent;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.E.FilteringLogEvents$h) self).received;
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
        o0 = ((api.E.FilteringLogEvents$h) self).packageName;
        l1 = ((api.E.FilteringLogEvents$h) self).creationTime;
        l3 = ((api.E.FilteringLogEvents$h) self).elapsedTime;
        o5 = ((api.E.FilteringLogEvents$h) self).destinationAddress;
        o6 = ((api.E.FilteringLogEvents$h) self).domain;
        o7 = ((api.E.FilteringLogEvents$h) self).requestUrl;
        l8 = ((api.E.FilteringLogEvents$h) self).sent;
        l10 = ((api.E.FilteringLogEvents$h) self).received;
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
