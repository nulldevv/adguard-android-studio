package lowered.G;

/** FilteringLogEvents.kt (G.h$e) */
public final class FilteringLogEvents$e {
    /** LG/a; */
    public Object request;
    /** Ljava/util/Map; */
    public Object rules;
    /** Lcom/adguard/dnslibs/proxy/DnsBlockingReason; */
    public Object blockingReason;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i4 = 7;
        i5 = 0;
        o5 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = self;
        ((api.G.FilteringLogEvents$e) o0).$init(o1, o2, o3, i4, o5);
        return;
    }

    /** <init>(LG/a;Ljava/util/Map;Lcom/adguard/dnslibs/proxy/DnsBlockingReason;)V */
    public static void initialize$2(Object self, Object request, Object rules, Object blockingReason) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "request";
        api.kotlin.jvm.internal.Intrinsics.g(request, o0);
        o0 = "blockingReason";
        api.kotlin.jvm.internal.Intrinsics.g(blockingReason, o0);
        i0 = 0;
        o0 = null;
        ((api.G.FilteringLogEvents$k) self).$init(o0);
        ((api.G.FilteringLogEvents$e) self).request = request;
        ((api.G.FilteringLogEvents$e) self).rules = rules;
        ((api.G.FilteringLogEvents$e) self).blockingReason = blockingReason;
        return;
    }

    /** <init>(LG/a;Ljava/util/Map;Lcom/adguard/dnslibs/proxy/DnsBlockingReason;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o17 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i16 = 0, i17 = 0;
        long l10 = 0L, l12 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg4 & 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.G.DnsRequestInfo.$allocate();
                    o1 = o0;
                    i16 = 2047;
                    i17 = 0;
                    o17 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    l10 = 0L;
                    l12 = 0L;
                    l14 = 0L;
                    ((api.G.DnsRequestInfo) o1).$init(o2, o3, o4, o5, o6, o7, o8, i9, l10, l12, l14, i16, o17);
                    block = 3; continue;
                case 2:
                    o0 = arg1;
                case 3:
                    i1 = arg4 & 2;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i1 = 0;
                    o1 = null;
                    block = 6; continue;
                case 5:
                    o1 = arg2;
                case 6:
                    i2 = arg4 & 4;
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = api.com.adguard.dnslibs.proxy.DnsBlockingReason.NONE;
                    o3 = self;
                    block = 9; continue;
                case 8:
                    o3 = self;
                    o2 = arg3;
                case 9:
                    ((api.G.FilteringLogEvents$e) o3).$init(o0, o1, o2);
                    return;
            }
        }
    }

    /** a()Lcom/adguard/corelibs/proxy/RequestStatus; */
    public static Object getCoreStatus(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.corelibs.proxy.RequestStatus.BLOCKED;
        return o0;
    }

    /** b()LG/a; */
    public static Object getRequest(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogEvents$e) self).request;
        return o0;
    }

    /** c()Ljava/util/Map; */
    public static Object getRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogEvents$e) self).rules;
        return o0;
    }

    /** d()Lcom/adguard/dnslibs/proxy/DnsBlockingReason; */
    public static Object getBlockingReason(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogEvents$e) self).blockingReason;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.G.FilteringLogEvents$e ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.G.FilteringLogEvents$e.class);
                    o1 = ((api.G.FilteringLogEvents$e) self).request;
                    o3 = ((api.G.FilteringLogEvents$e) other).request;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.G.FilteringLogEvents$e) self).rules;
                    o3 = ((api.G.FilteringLogEvents$e) other).rules;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.G.FilteringLogEvents$e) self).blockingReason;
                    other = ((api.G.FilteringLogEvents$e) other).blockingReason;
                    if (o1 == other) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogEvents$e) self).request;
                    i0 = ((api.G.DnsRequestInfo) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.G.FilteringLogEvents$e) self).rules;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.G.FilteringLogEvents$e) self).blockingReason;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = ((api.G.FilteringLogEvents$e) self).request;
        o1 = ((api.G.FilteringLogEvents$e) self).rules;
        o2 = ((api.G.FilteringLogEvents$e) self).blockingReason;
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "BlockedDnsRequest(request=";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append$2(o0);
        o0 = ", rules=";
        ((api.java.lang.StringBuilder) o3).append(o0);
        ((api.java.lang.StringBuilder) o3).append$2(o1);
        o0 = ", blockingReason=";
        ((api.java.lang.StringBuilder) o3).append(o0);
        ((api.java.lang.StringBuilder) o3).append$2(o2);
        o0 = ")";
        ((api.java.lang.StringBuilder) o3).append(o0);
        o0 = ((api.java.lang.StringBuilder) o3).$toString();
        return o0;
    }
}
