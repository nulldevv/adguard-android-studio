package lowered.G;

/** FilteringLogEvents.kt (G.h$g) */
public final class FilteringLogEvents$g {
    /** LG/h$g$a; */
    public static Object l;
    /** Ljava/util/EnumSet; */
    public static Object m;
    /** LG/p; */
    public Object request;
    /** Ljava/util/EnumSet; */
    public Object blockedReasons;
    public boolean blockedByBrowsingSecurity;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.G.FilteringLogEvents$g$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.G.FilteringLogEvents$g$a) o0).$init(o1);
        api.G.FilteringLogEvents$g.l = o0;
        o0 = api.com.adguard.corelibs.proxy.RequestBlockedReason.HTTP3_DISABLED;
        o1 = api.com.adguard.corelibs.proxy.RequestBlockedReason.ESTABLISHED_QUIC;
        o2 = api.com.adguard.corelibs.proxy.RequestBlockedReason.APP_REJECTED;
        o0 = api.java.util.EnumSet.of(o0, o1, o2);
        o1 = "of(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.G.FilteringLogEvents$g.m = o0;
        return;
    }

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
        ((api.G.FilteringLogEvents$g) o0).$init(o1, o2, i3, i4, o5);
        return;
    }

    /** <init>(LG/p;Ljava/util/EnumSet;Z)V */
    public static void initialize$2(Object self, Object request, Object blockedReasons, int blockedByBrowsingSecurity) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "request";
        api.kotlin.jvm.internal.Intrinsics.g(request, o0);
        i0 = 0;
        o0 = null;
        ((api.G.FilteringLogEvents$o) self).$init(o0);
        ((api.G.FilteringLogEvents$g) self).request = request;
        ((api.G.FilteringLogEvents$g) self).blockedReasons = blockedReasons;
        ((api.G.FilteringLogEvents$g) self).blockedByBrowsingSecurity = blockedByBrowsingSecurity;
        return;
    }

    /** <init>(LG/p;Ljava/util/EnumSet;ZILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o31 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0;
        long l4 = 0L, l15 = 0L, l17 = 0L, l19 = 0L, l21 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg4 & 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.G.ProxyRequestInfo.$allocate();
                    o1 = o0;
                    i30 = 0x7fffff;
                    i31 = 0;
                    o31 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    l4 = 0L;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    l15 = 0L;
                    l17 = 0L;
                    l19 = 0L;
                    l21 = 0L;
                    i23 = 0;
                    o23 = null;
                    i24 = 0;
                    o24 = null;
                    i25 = 0;
                    o25 = null;
                    i26 = 0;
                    o26 = null;
                    i27 = 0;
                    o27 = null;
                    i28 = 0;
                    o28 = null;
                    i29 = 0;
                    o29 = null;
                    ((api.G.ProxyRequestInfo) o1).$init(o2, o3, l4, o6, o7, o8, o9, o10, o11, i12, o13, o14, l15, l17, l19, l21, o23, o24, o25, o26, o27, o28, o29, i30, o31);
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
                    i2 = 0;
                    o2 = null;
                    o3 = self;
                    block = 9; continue;
                case 8:
                    o3 = self;
                    i2 = arg3;
                case 9:
                    ((api.G.FilteringLogEvents$g) o3).$init(o0, o1, i2);
                    return;
            }
        }
    }

    /** e(LG/h$g;LG/p;Ljava/util/EnumSet;ZILjava/lang/Object;)LG/h$g; */
    public static Object e(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        int iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 1;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.G.FilteringLogEvents$g) arg1).request;
                case 2:
                    iA5 = arg5 & 2;
                    if (iA5 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.G.FilteringLogEvents$g) arg1).blockedReasons;
                case 4:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = ((api.G.FilteringLogEvents$g) arg1).blockedByBrowsingSecurity;
                case 6:
                    arg1 = ((api.G.FilteringLogEvents$g) arg1).d(arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** a()Lcom/adguard/corelibs/proxy/RequestStatus; */
    public static Object getCoreStatus(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.corelibs.proxy.RequestStatus.BLOCKED;
        return o0;
    }

    /** b()LG/p; */
    public static Object getRequest(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogEvents$g) self).request;
        return o0;
    }

    /** c(LG/p;)LG/h$o; */
    public static Object c(Object self, Object request) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = "request";
        api.kotlin.jvm.internal.Intrinsics.g(request, o0);
        i5 = 6;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = request;
        request = api.G.FilteringLogEvents$g.e(o1, o2, o3, i4, i5, o6);
        return request;
    }

    /** d(LG/p;Ljava/util/EnumSet;Z)LG/h$g; */
    public static Object d(Object self, Object request, Object blockedReasons, int blockedByBrowsingSecurity) throws Throwable {
        Object o0 = null;
        o0 = "request";
        api.kotlin.jvm.internal.Intrinsics.g(request, o0);
        o0 = api.G.FilteringLogEvents$g.$allocate();
        ((api.G.FilteringLogEvents$g) o0).$init(request, blockedReasons, blockedByBrowsingSecurity);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.G.FilteringLogEvents$g ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.G.FilteringLogEvents$g.class);
                    o1 = ((api.G.FilteringLogEvents$g) self).request;
                    o3 = ((api.G.FilteringLogEvents$g) other).request;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.G.FilteringLogEvents$g) self).blockedReasons;
                    o3 = ((api.G.FilteringLogEvents$g) other).blockedReasons;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i1 = ((api.G.FilteringLogEvents$g) self).blockedByBrowsingSecurity;
                    iA1 = ((api.G.FilteringLogEvents$g) other).blockedByBrowsingSecurity;
                    if (i1 == iA1) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    return i0;
            }
        }
    }

    /** f()Z */
    public static int getBlockedByBrowsingSecurity(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.G.FilteringLogEvents$g) self).blockedByBrowsingSecurity;
        return i0;
    }

    /** g()Z */
    public static int getBlockedBySystem(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogEvents$g) self).getBlockingRule();
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    o0 = ((api.G.FilteringLogEvents$g) self).blockedReasons;
                    if (o0 == null) { block = 8; continue; }
                case 2:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.corelibs.proxy.RequestBlockedReason.class);
                    o2 = api.G.FilteringLogEvents$g.m;
                    i1 = ((api.java.util.AbstractCollection) o2).contains(o1);
                    if (i1 == 0) { block = 5; continue; }
                case 7:
                    i0 = 1;
                    block = 9; continue;
                case 8:
                    i0 = 0;
                    o0 = null;
                case 9:
                    return i0;
            }
        }
    }

    /** h()Ljava/util/EnumSet; */
    public static Object getBlockedReasons(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogEvents$g) self).blockedReasons;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogEvents$g) self).request;
                    i0 = ((api.G.ProxyRequestInfo) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.G.FilteringLogEvents$g) self).blockedReasons;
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
                    i1 = ((api.G.FilteringLogEvents$g) self).blockedByBrowsingSecurity;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()Lcom/adguard/filter/NativeFilterRule; */
    public static Object getBlockingRule(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogEvents$g) self).getRequest();
                    o0 = ((api.G.ProxyRequestInfo) o0).getAppliedRules();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o0).url;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0;
        o0 = ((api.G.FilteringLogEvents$g) self).request;
        o1 = ((api.G.FilteringLogEvents$g) self).blockedReasons;
        i2 = ((api.G.FilteringLogEvents$g) self).blockedByBrowsingSecurity;
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "BlockedProxyRequest(request=";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append$2(o0);
        o0 = ", blockedReasons=";
        ((api.java.lang.StringBuilder) o3).append(o0);
        ((api.java.lang.StringBuilder) o3).append$2(o1);
        o0 = ", blockedByBrowsingSecurity=";
        ((api.java.lang.StringBuilder) o3).append(o0);
        ((api.java.lang.StringBuilder) o3).append$2(i2);
        o0 = ")";
        ((api.java.lang.StringBuilder) o3).append(o0);
        o0 = ((api.java.lang.StringBuilder) o3).$toString();
        return o0;
    }
}
