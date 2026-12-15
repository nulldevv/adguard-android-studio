package lowered.G;

/** FilteringLogEvents.kt (G.h$l) */
public final class FilteringLogEvents$l {
    /** LG/p; */
    public Object request;
    /** Ljava/util/EnumSet; */
    public Object failedReasons;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 3;
        ((api.G.FilteringLogEvents$l) self).$init(o0, o0, i1, o0);
        return;
    }

    /** <init>(LG/p;Ljava/util/EnumSet;)V */
    public static void initialize$2(Object self, Object request, Object failedReasons) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "request";
        api.kotlin.jvm.internal.Intrinsics.g(request, o0);
        i0 = 0;
        o0 = null;
        ((api.G.FilteringLogEvents$o) self).$init(o0);
        ((api.G.FilteringLogEvents$l) self).request = request;
        ((api.G.FilteringLogEvents$l) self).failedReasons = failedReasons;
        return;
    }

    /** <init>(LG/p;Ljava/util/EnumSet;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o31 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0;
        long l4 = 0L, l15 = 0L, l17 = 0L, l19 = 0L, l21 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg3 & 1;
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
                    i1 = arg3 & 2;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i1 = 0;
                    o1 = null;
                    o2 = self;
                    block = 6; continue;
                case 5:
                    o2 = self;
                    o1 = arg2;
                case 6:
                    ((api.G.FilteringLogEvents$l) o2).$init(o0, o1);
                    return;
            }
        }
    }

    /** e(LG/h$l;LG/p;Ljava/util/EnumSet;ILjava/lang/Object;)LG/h$l; */
    public static Object e(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg4 & 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.G.FilteringLogEvents$l) arg1).request;
                case 2:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.G.FilteringLogEvents$l) arg1).failedReasons;
                case 4:
                    arg1 = ((api.G.FilteringLogEvents$l) arg1).d(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** a()Lcom/adguard/corelibs/proxy/RequestStatus; */
    public static Object getCoreStatus(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.corelibs.proxy.RequestStatus.FAILED;
        return o0;
    }

    /** b()LG/p; */
    public static Object getRequest(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogEvents$l) self).request;
        return o0;
    }

    /** c(LG/p;)LG/h$o; */
    public static Object c(Object self, Object request) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "request";
        api.kotlin.jvm.internal.Intrinsics.g(request, o0);
        i0 = 0;
        o0 = null;
        i1 = 2;
        request = api.G.FilteringLogEvents$l.e(self, request, o0, i1, o0);
        return request;
    }

    /** d(LG/p;Ljava/util/EnumSet;)LG/h$l; */
    public static Object d(Object self, Object request, Object failedReasons) throws Throwable {
        Object o0 = null;
        o0 = "request";
        api.kotlin.jvm.internal.Intrinsics.g(request, o0);
        o0 = api.G.FilteringLogEvents$l.$allocate();
        ((api.G.FilteringLogEvents$l) o0).$init(request, failedReasons);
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
                    i1 = (other instanceof api.G.FilteringLogEvents$l ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.G.FilteringLogEvents$l.class);
                    o1 = ((api.G.FilteringLogEvents$l) self).request;
                    o3 = ((api.G.FilteringLogEvents$l) other).request;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.G.FilteringLogEvents$l) self).failedReasons;
                    other = ((api.G.FilteringLogEvents$l) other).failedReasons;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    return i0;
            }
        }
    }

    /** f()Ljava/util/EnumSet; */
    public static Object getFailedReasons(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogEvents$l) self).failedReasons;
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
                    o0 = ((api.G.FilteringLogEvents$l) self).request;
                    i0 = ((api.G.ProxyRequestInfo) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.G.FilteringLogEvents$l) self).failedReasons;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.G.FilteringLogEvents$l) self).request;
        o1 = ((api.G.FilteringLogEvents$l) self).failedReasons;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "FailedProxyRequest(request=";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(o0);
        o0 = ", failedReasons=";
        ((api.java.lang.StringBuilder) o2).append(o0);
        ((api.java.lang.StringBuilder) o2).append$2(o1);
        o0 = ")";
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = ((api.java.lang.StringBuilder) o2).$toString();
        return o0;
    }
}
