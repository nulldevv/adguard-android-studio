package lowered.G;

/** FilteringLogEvents.kt (G.h$c) */
public final class FilteringLogEvents$c {
    public String packageName;
    /** Ljava/net/InetSocketAddress; */
    public Object destinationAddress;
    public String domain;
    public String requestUrl;
    public long creationTime;
    public long elapsedTime;
    /** LH/w; */
    public Object firewallBlockingStrategy;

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
        ((api.G.FilteringLogEvents$c) o0).$init(o1, o2, o3, o4, l5, l7, o9, i10, o11);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJLH/w;)V */
    public static void initialize$2(Object self, Object packageName, Object destinationAddress, Object domain, Object requestUrl, long creationTime, long elapsedTime, Object firewallBlockingStrategy) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.g(packageName, o0);
        i0 = 0;
        o0 = null;
        ((api.G.h) self).$init(o0);
        ((api.G.FilteringLogEvents$c) self).packageName = packageName;
        ((api.G.FilteringLogEvents$c) self).destinationAddress = destinationAddress;
        ((api.G.FilteringLogEvents$c) self).domain = domain;
        ((api.G.FilteringLogEvents$c) self).requestUrl = requestUrl;
        ((api.G.FilteringLogEvents$c) self).creationTime = creationTime;
        ((api.G.FilteringLogEvents$c) self).elapsedTime = elapsedTime;
        ((api.G.FilteringLogEvents$c) self).firewallBlockingStrategy = firewallBlockingStrategy;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJLH/w;ILkotlin/jvm/internal/h;)V */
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
                    ((api.G.FilteringLogEvents$c) arg1).$init(arg2, arg3, arg4, oA5, lA6, lA8, oA10);
                    return;
            }
        }
    }

    /** a()J */
    public static long getCreationTime(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.G.FilteringLogEvents$c) self).creationTime;
        return l0;
    }

    /** b()Ljava/net/InetSocketAddress; */
    public static Object getDestinationAddress(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogEvents$c) self).destinationAddress;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object getDomain(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogEvents$c) self).domain;
        return o0;
    }

    /** d()J */
    public static long getElapsedTime(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.G.FilteringLogEvents$c) self).elapsedTime;
        return l0;
    }

    /** e()LH/w; */
    public static Object getFirewallBlockingStrategy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogEvents$c) self).firewallBlockingStrategy;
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
                    i1 = (other instanceof api.G.FilteringLogEvents$c ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.G.FilteringLogEvents$c.class);
                    o1 = ((api.G.FilteringLogEvents$c) self).packageName;
                    o3 = ((api.G.FilteringLogEvents$c) other).packageName;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.G.FilteringLogEvents$c) self).destinationAddress;
                    o3 = ((api.G.FilteringLogEvents$c) other).destinationAddress;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.G.FilteringLogEvents$c) self).domain;
                    o3 = ((api.G.FilteringLogEvents$c) other).domain;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.G.FilteringLogEvents$c) self).requestUrl;
                    o3 = ((api.G.FilteringLogEvents$c) other).requestUrl;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    l3 = ((api.G.FilteringLogEvents$c) self).creationTime;
                    l5 = ((api.G.FilteringLogEvents$c) other).creationTime;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    l3 = ((api.G.FilteringLogEvents$c) self).elapsedTime;
                    l5 = ((api.G.FilteringLogEvents$c) other).elapsedTime;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.G.FilteringLogEvents$c) self).firewallBlockingStrategy;
                    other = ((api.G.FilteringLogEvents$c) other).firewallBlockingStrategy;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object getPackageName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogEvents$c) self).packageName;
        return o0;
    }

    /** g()Ljava/lang/String; */
    public static Object getRequestUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogEvents$c) self).requestUrl;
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
                    o0 = ((api.G.FilteringLogEvents$c) self).packageName;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.G.FilteringLogEvents$c) self).destinationAddress;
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
                    o1 = ((api.G.FilteringLogEvents$c) self).domain;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.FilteringLogEvents$c) self).requestUrl;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    i1 = i2;
                    block = 9; continue;
                case 8:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 9:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l3 = ((api.G.FilteringLogEvents$c) self).creationTime;
                    i1 = api.java.lang.Long.$hashCode(l3);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l3 = ((api.G.FilteringLogEvents$c) self).elapsedTime;
                    i1 = api.java.lang.Long.$hashCode(l3);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.FilteringLogEvents$c) self).firewallBlockingStrategy;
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
        o0 = ((api.G.FilteringLogEvents$c) self).packageName;
        o1 = ((api.G.FilteringLogEvents$c) self).destinationAddress;
        o2 = ((api.G.FilteringLogEvents$c) self).domain;
        o3 = ((api.G.FilteringLogEvents$c) self).requestUrl;
        l4 = ((api.G.FilteringLogEvents$c) self).creationTime;
        l6 = ((api.G.FilteringLogEvents$c) self).elapsedTime;
        o8 = ((api.G.FilteringLogEvents$c) self).firewallBlockingStrategy;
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
