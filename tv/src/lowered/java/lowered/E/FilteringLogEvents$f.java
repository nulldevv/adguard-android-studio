package lowered.E;

/** FilteringLogEvents.kt (E.h$f) */
public final class FilteringLogEvents$f {
    public String packageName;
    /** Ljava/net/InetSocketAddress; */
    public Object destinationAddress;
    public String domain;
    public String requestUrl;
    public long creationTime;
    public long elapsedTime;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i9 = 0, i10 = 0;
        long l5 = 0L, l7 = 0L;
        i9 = 63;
        i10 = 0;
        o10 = null;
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
        o0 = self;
        ((api.E.FilteringLogEvents$f) o0).$init(o1, o2, o3, o4, l5, l7, i9, o10);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJ)V */
    public static void initialize$2(Object self, Object packageName, Object destinationAddress, Object domain, Object requestUrl, long creationTime, long elapsedTime) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.f(packageName, o0);
        i0 = 0;
        o0 = null;
        ((api.E.h) self).$init(o0);
        ((api.E.FilteringLogEvents$f) self).packageName = packageName;
        ((api.E.FilteringLogEvents$f) self).destinationAddress = destinationAddress;
        ((api.E.FilteringLogEvents$f) self).domain = domain;
        ((api.E.FilteringLogEvents$f) self).requestUrl = requestUrl;
        ((api.E.FilteringLogEvents$f) self).creationTime = creationTime;
        ((api.E.FilteringLogEvents$f) self).elapsedTime = elapsedTime;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, long arg5, long arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l5 = 0L, l7 = 0L, lA6 = 0L, lA8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg7 & 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "";
                    block = 3; continue;
                case 2:
                    o0 = arg1;
                case 3:
                    i1 = arg7 & 2;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = o2;
                    block = 6; continue;
                case 5:
                    o1 = arg2;
                case 6:
                    i3 = arg7 & 4;
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o3 = o2;
                    block = 9; continue;
                case 8:
                    o3 = arg3;
                case 9:
                    i4 = arg7 & 8;
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o2 = arg4;
                case 12:
                    i4 = arg7 & 16;
                    l5 = 0L;
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    l7 = l5;
                    block = 15; continue;
                case 14:
                    l7 = arg5;
                case 15:
                    i4 = arg7 & 32;
                    if (i4 == 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    l5 = arg6;
                case 18:
                    arg1 = self;
                    arg2 = o0;
                    arg3 = o1;
                    arg4 = o3;
                    oA5 = o2;
                    lA6 = l7;
                    lA8 = l5;
                    ((api.E.FilteringLogEvents$f) arg1).$init(arg2, arg3, arg4, oA5, lA6, lA8);
                    return;
            }
        }
    }

    /** a()J */
    public static long getCreationTime(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.E.FilteringLogEvents$f) self).creationTime;
        return l0;
    }

    /** b()Ljava/net/InetSocketAddress; */
    public static Object getDestinationAddress(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$f) self).destinationAddress;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object getDomain(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$f) self).domain;
        return o0;
    }

    /** d()J */
    public static long getElapsedTime(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.E.FilteringLogEvents$f) self).elapsedTime;
        return l0;
    }

    /** e()Ljava/lang/String; */
    public static Object getPackageName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$f) self).packageName;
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
                    i1 = (other instanceof api.E.FilteringLogEvents$f ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.E.FilteringLogEvents$f.class);
                    o1 = ((api.E.FilteringLogEvents$f) self).packageName;
                    o3 = ((api.E.FilteringLogEvents$f) other).packageName;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.E.FilteringLogEvents$f) self).destinationAddress;
                    o3 = ((api.E.FilteringLogEvents$f) other).destinationAddress;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.E.FilteringLogEvents$f) self).domain;
                    o3 = ((api.E.FilteringLogEvents$f) other).domain;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.E.FilteringLogEvents$f) self).requestUrl;
                    o3 = ((api.E.FilteringLogEvents$f) other).requestUrl;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    l3 = ((api.E.FilteringLogEvents$f) self).creationTime;
                    l5 = ((api.E.FilteringLogEvents$f) other).creationTime;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    l3 = ((api.E.FilteringLogEvents$f) self).elapsedTime;
                    l5 = ((api.E.FilteringLogEvents$f) other).elapsedTime;
                    iA1 = Long.compare(l3, l5);
                    if (iA1 == 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object getRequestUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$f) self).requestUrl;
        return o0;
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
                    o0 = ((api.E.FilteringLogEvents$f) self).packageName;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.E.FilteringLogEvents$f) self).destinationAddress;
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
                    o1 = ((api.E.FilteringLogEvents$f) self).domain;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.FilteringLogEvents$f) self).requestUrl;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.String) o1).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    l1 = ((api.E.FilteringLogEvents$f) self).creationTime;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.E.FilteringLogEvents$f) self).elapsedTime;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o8 = null, o9 = null;
        long l4 = 0L, l6 = 0L;
        o0 = ((api.E.FilteringLogEvents$f) self).packageName;
        o1 = ((api.E.FilteringLogEvents$f) self).destinationAddress;
        o2 = ((api.E.FilteringLogEvents$f) self).domain;
        o3 = ((api.E.FilteringLogEvents$f) self).requestUrl;
        l4 = ((api.E.FilteringLogEvents$f) self).creationTime;
        l6 = ((api.E.FilteringLogEvents$f) self).elapsedTime;
        o8 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o8).$init();
        o9 = "BlockedGQuicRequest(packageName=";
        ((api.java.lang.StringBuilder) o8).append(o9);
        ((api.java.lang.StringBuilder) o8).append(o0);
        o0 = ", destinationAddress=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append$2(o1);
        o0 = ", domain=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append(o2);
        o0 = ", requestUrl=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append(o3);
        o0 = ", creationTime=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append(l4);
        o0 = ", elapsedTime=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append(l6);
        o0 = ")";
        ((api.java.lang.StringBuilder) o8).append(o0);
        o0 = ((api.java.lang.StringBuilder) o8).$toString();
        return o0;
    }
}
