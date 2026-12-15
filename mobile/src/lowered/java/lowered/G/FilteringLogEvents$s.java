package lowered.G;

/** FilteringLogEvents.kt (G.h$s) */
public final class FilteringLogEvents$s {
    public String packageName;
    /** Ljava/net/InetSocketAddress; */
    public Object destinationAddress;
    public String domain;
    public String requestUrl;
    public long creationTime;
    public long elapsedTime;
    /** Lcom/adguard/filter/NativeFilterRule; */
    public Object appliedRule;
    public long sent;
    public long received;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o9 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i9 = 0, i14 = 0, i15 = 0;
        long l5 = 0L, l7 = 0L, l10 = 0L, l12 = 0L;
        i14 = 511;
        i15 = 0;
        o15 = null;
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
        l10 = 0L;
        l12 = 0L;
        o0 = self;
        ((api.G.FilteringLogEvents$s) o0).$init(o1, o2, o3, o4, l5, l7, o9, l10, l12, i14, o15);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJLcom/adguard/filter/NativeFilterRule;JJ)V */
    public static void initialize$2(Object self, Object packageName, Object destinationAddress, Object domain, Object requestUrl, long creationTime, long elapsedTime, Object appliedRule, long sent, long received) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.g(packageName, o0);
        i0 = 0;
        o0 = null;
        ((api.G.h) self).$init(o0);
        ((api.G.FilteringLogEvents$s) self).packageName = packageName;
        ((api.G.FilteringLogEvents$s) self).destinationAddress = destinationAddress;
        ((api.G.FilteringLogEvents$s) self).domain = domain;
        ((api.G.FilteringLogEvents$s) self).requestUrl = requestUrl;
        ((api.G.FilteringLogEvents$s) self).creationTime = creationTime;
        ((api.G.FilteringLogEvents$s) self).elapsedTime = elapsedTime;
        ((api.G.FilteringLogEvents$s) self).appliedRule = appliedRule;
        ((api.G.FilteringLogEvents$s) self).sent = sent;
        ((api.G.FilteringLogEvents$s) self).received = received;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;JJLcom/adguard/filter/NativeFilterRule;JJILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, long arg5, long arg6, Object arg7, long arg8, long arg9, int arg10, Object arg11) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA5 = null, oA10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l7 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, lA6 = 0L, lA8 = 0L, lA11 = 0L, lA13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg10;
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
                    l11 = l7;
                    block = 18; continue;
                case 17:
                    l11 = arg6;
                case 18:
                    i6 = i0 & 64;
                    if (i6 == 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    o3 = arg7;
                case 21:
                    i6 = i0 & 128;
                    if (i6 == 0) { block = 23; continue; }
                case 22:
                    l13 = l7;
                    block = 24; continue;
                case 23:
                    l13 = arg8;
                case 24:
                    i0 = i0 & 256;
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    l7 = arg9;
                case 27:
                    arg1 = self;
                    arg2 = o1;
                    arg3 = o2;
                    arg4 = o4;
                    oA5 = o5;
                    lA6 = l9;
                    lA8 = l11;
                    oA10 = o3;
                    lA11 = l13;
                    lA13 = l7;
                    ((api.G.FilteringLogEvents$s) arg1).$init(arg2, arg3, arg4, oA5, lA6, lA8, oA10, lA11, lA13);
                    return;
            }
        }
    }

    /** a()Lcom/adguard/filter/NativeFilterRule; */
    public static Object getAppliedRule(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogEvents$s) self).appliedRule;
        return o0;
    }

    /** b()J */
    public static long getCreationTime(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.G.FilteringLogEvents$s) self).creationTime;
        return l0;
    }

    /** c()Ljava/net/InetSocketAddress; */
    public static Object getDestinationAddress(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogEvents$s) self).destinationAddress;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object getDomain(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogEvents$s) self).domain;
        return o0;
    }

    /** e()J */
    public static long getElapsedTime(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.G.FilteringLogEvents$s) self).elapsedTime;
        return l0;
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
                    i1 = (other instanceof api.G.FilteringLogEvents$s ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.G.FilteringLogEvents$s.class);
                    o1 = ((api.G.FilteringLogEvents$s) self).packageName;
                    o3 = ((api.G.FilteringLogEvents$s) other).packageName;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.G.FilteringLogEvents$s) self).destinationAddress;
                    o3 = ((api.G.FilteringLogEvents$s) other).destinationAddress;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.G.FilteringLogEvents$s) self).domain;
                    o3 = ((api.G.FilteringLogEvents$s) other).domain;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.G.FilteringLogEvents$s) self).requestUrl;
                    o3 = ((api.G.FilteringLogEvents$s) other).requestUrl;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    l3 = ((api.G.FilteringLogEvents$s) self).creationTime;
                    l5 = ((api.G.FilteringLogEvents$s) other).creationTime;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    l3 = ((api.G.FilteringLogEvents$s) self).elapsedTime;
                    l5 = ((api.G.FilteringLogEvents$s) other).elapsedTime;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.G.FilteringLogEvents$s) self).appliedRule;
                    o3 = ((api.G.FilteringLogEvents$s) other).appliedRule;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    l3 = ((api.G.FilteringLogEvents$s) self).sent;
                    l5 = ((api.G.FilteringLogEvents$s) other).sent;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    l3 = ((api.G.FilteringLogEvents$s) self).received;
                    l5 = ((api.G.FilteringLogEvents$s) other).received;
                    iA1 = Long.compare(l3, l5);
                    if (iA1 == 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object getPackageName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogEvents$s) self).packageName;
        return o0;
    }

    /** g()J */
    public static long getReceived(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.G.FilteringLogEvents$s) self).received;
        return l0;
    }

    /** h()Ljava/lang/String; */
    public static Object getRequestUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogEvents$s) self).requestUrl;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogEvents$s) self).packageName;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.G.FilteringLogEvents$s) self).destinationAddress;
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
                    o1 = ((api.G.FilteringLogEvents$s) self).domain;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.FilteringLogEvents$s) self).requestUrl;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    i1 = i2;
                    block = 9; continue;
                case 8:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 9:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l3 = ((api.G.FilteringLogEvents$s) self).creationTime;
                    i1 = api.java.lang.Long.$hashCode(l3);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l3 = ((api.G.FilteringLogEvents$s) self).elapsedTime;
                    i1 = api.java.lang.Long.$hashCode(l3);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.FilteringLogEvents$s) self).appliedRule;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    l1 = ((api.G.FilteringLogEvents$s) self).sent;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.G.FilteringLogEvents$s) self).received;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()J */
    public static long getSent(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.G.FilteringLogEvents$s) self).sent;
        return l0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o8 = null, o13 = null, o14 = null;
        long l4 = 0L, l6 = 0L, l9 = 0L, l11 = 0L;
        o0 = ((api.G.FilteringLogEvents$s) self).packageName;
        o1 = ((api.G.FilteringLogEvents$s) self).destinationAddress;
        o2 = ((api.G.FilteringLogEvents$s) self).domain;
        o3 = ((api.G.FilteringLogEvents$s) self).requestUrl;
        l4 = ((api.G.FilteringLogEvents$s) self).creationTime;
        l6 = ((api.G.FilteringLogEvents$s) self).elapsedTime;
        o8 = ((api.G.FilteringLogEvents$s) self).appliedRule;
        l9 = ((api.G.FilteringLogEvents$s) self).sent;
        l11 = ((api.G.FilteringLogEvents$s) self).received;
        o13 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o13).$init();
        o14 = "WhitelistedByNetworkRuleRequest(packageName=";
        ((api.java.lang.StringBuilder) o13).append(o14);
        ((api.java.lang.StringBuilder) o13).append(o0);
        o0 = ", destinationAddress=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append$2(o1);
        o0 = ", domain=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append(o2);
        o0 = ", requestUrl=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append(o3);
        o0 = ", creationTime=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append(l4);
        o0 = ", elapsedTime=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append(l6);
        o0 = ", appliedRule=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append$2(o8);
        o0 = ", sent=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append(l9);
        o0 = ", received=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append(l11);
        o0 = ")";
        ((api.java.lang.StringBuilder) o13).append(o0);
        o0 = ((api.java.lang.StringBuilder) o13).$toString();
        return o0;
    }
}
