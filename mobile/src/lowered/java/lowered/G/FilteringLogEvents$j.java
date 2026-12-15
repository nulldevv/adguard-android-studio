package lowered.G;

/** FilteringLogEvents.kt (G.h$j) */
public final class FilteringLogEvents$j {
    /** LG/p; */
    public Object request;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.G.FilteringLogEvents$j) self).$init(o0, i1, o0);
        return;
    }

    /** <init>(LG/p;)V */
    public static void initialize$2(Object self, Object request) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "request";
        api.kotlin.jvm.internal.Intrinsics.g(request, o0);
        i0 = 0;
        o0 = null;
        ((api.G.FilteringLogEvents$o) self).$init(o0);
        ((api.G.FilteringLogEvents$j) self).request = request;
        return;
    }

    /** <init>(LG/p;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o31 = null;
        int i0 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i23 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0;
        long l4 = 0L, l15 = 0L, l17 = 0L, l19 = 0L, l21 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 & 1;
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
                    o1 = self;
                    block = 3; continue;
                case 2:
                    o1 = self;
                    o0 = arg1;
                case 3:
                    ((api.G.FilteringLogEvents$j) o1).$init(o0);
                    return;
            }
        }
    }

    /** a()Lcom/adguard/corelibs/proxy/RequestStatus; */
    public static Object getCoreStatus(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.corelibs.proxy.RequestStatus.MODIFIED_CONTENT;
        return o0;
    }

    /** b()LG/p; */
    public static Object getRequest(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogEvents$j) self).request;
        return o0;
    }

    /** c(LG/p;)LG/h$o; */
    public static Object c(Object self, Object request) throws Throwable {
        Object o0 = null;
        o0 = "request";
        api.kotlin.jvm.internal.Intrinsics.g(request, o0);
        request = ((api.G.FilteringLogEvents$j) self).d(request);
        return request;
    }

    /** d(LG/p;)LG/h$j; */
    public static Object d(Object self, Object request) throws Throwable {
        Object o0 = null;
        o0 = "request";
        api.kotlin.jvm.internal.Intrinsics.g(request, o0);
        o0 = api.G.FilteringLogEvents$j.$allocate();
        ((api.G.FilteringLogEvents$j) o0).$init(request);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null;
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
                    i1 = (other instanceof api.G.FilteringLogEvents$j ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.G.FilteringLogEvents$j.class);
                    o1 = ((api.G.FilteringLogEvents$j) self).request;
                    other = ((api.G.FilteringLogEvents$j) other).request;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.G.FilteringLogEvents$j) self).request;
        i0 = ((api.G.ProxyRequestInfo) o0).$hashCode();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.G.FilteringLogEvents$j) self).request;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "ContentModifiedProxyRequest(request=";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(o0);
        o0 = ")";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        return o0;
    }
}
