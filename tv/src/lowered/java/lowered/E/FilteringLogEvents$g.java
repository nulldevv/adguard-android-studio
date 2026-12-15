package lowered.E;

/** FilteringLogEvents.kt (E.h$g) */
public final class FilteringLogEvents$g {
    /** LE/h$g$a; */
    public static Object l;
    /** Ljava/util/EnumSet; */
    public static Object m;
    /** LE/n; */
    public Object request;
    /** Ljava/util/EnumSet; */
    public Object blockedReasons;
    public boolean blockedByBrowsingSecurity;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.E.FilteringLogEvents$g$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.E.FilteringLogEvents$g$a) o0).$init(o1);
        api.E.FilteringLogEvents$g.l = o0;
        o0 = api.com.adguard.corelibs.proxy.RequestBlockedReason.HTTP3_DISABLED;
        o1 = api.com.adguard.corelibs.proxy.RequestBlockedReason.ESTABLISHED_QUIC;
        o2 = api.com.adguard.corelibs.proxy.RequestBlockedReason.APP_REJECTED;
        o0 = api.java.util.EnumSet.of(o0, o1, o2);
        o1 = "of(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        api.E.FilteringLogEvents$g.m = o0;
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
        ((api.E.FilteringLogEvents$g) o0).$init(o1, o2, i3, i4, o5);
        return;
    }

    /** <init>(LE/n;Ljava/util/EnumSet;Z)V */
    public static void initialize$2(Object self, Object request, Object blockedReasons, int blockedByBrowsingSecurity) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "request";
        api.kotlin.jvm.internal.Intrinsics.f(request, o0);
        i0 = 0;
        o0 = null;
        ((api.E.FilteringLogEvents$o) self).$init(o0);
        ((api.E.FilteringLogEvents$g) self).request = request;
        ((api.E.FilteringLogEvents$g) self).blockedReasons = blockedReasons;
        ((api.E.FilteringLogEvents$g) self).blockedByBrowsingSecurity = blockedByBrowsingSecurity;
        return;
    }

    /** <init>(LE/n;Ljava/util/EnumSet;ZILkotlin/jvm/internal/h;)V */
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
                    o0 = api.E.ProxyRequestInfo.$allocate();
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
                    ((api.E.ProxyRequestInfo) o1).$init(o2, o3, l4, o6, o7, o8, o9, o10, o11, i12, o13, o14, l15, l17, l19, l21, o23, o24, o25, o26, o27, o28, o29, i30, o31);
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
                    ((api.E.FilteringLogEvents$g) o3).$init(o0, o1, i2);
                    return;
            }
        }
    }

    /** a()Z */
    public static int getBlockedByBrowsingSecurity(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.E.FilteringLogEvents$g) self).blockedByBrowsingSecurity;
        return i0;
    }

    /** b()Ljava/util/EnumSet; */
    public static Object getBlockedReasons(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$g) self).blockedReasons;
        return o0;
    }

    /** c()LE/n; */
    public static Object getRequest(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$g) self).request;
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
                    i1 = (other instanceof api.E.FilteringLogEvents$g ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.E.FilteringLogEvents$g.class);
                    o1 = ((api.E.FilteringLogEvents$g) self).request;
                    o3 = ((api.E.FilteringLogEvents$g) other).request;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.E.FilteringLogEvents$g) self).blockedReasons;
                    o3 = ((api.E.FilteringLogEvents$g) other).blockedReasons;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i1 = ((api.E.FilteringLogEvents$g) self).blockedByBrowsingSecurity;
                    iA1 = ((api.E.FilteringLogEvents$g) other).blockedByBrowsingSecurity;
                    if (i1 == iA1) { block = 10; continue; }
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
                    o0 = ((api.E.FilteringLogEvents$g) self).request;
                    i0 = ((api.E.ProxyRequestInfo) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.E.FilteringLogEvents$g) self).blockedReasons;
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
                    i1 = ((api.E.FilteringLogEvents$g) self).blockedByBrowsingSecurity;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0;
        o0 = ((api.E.FilteringLogEvents$g) self).request;
        o1 = ((api.E.FilteringLogEvents$g) self).blockedReasons;
        i2 = ((api.E.FilteringLogEvents$g) self).blockedByBrowsingSecurity;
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
        ((api.java.lang.StringBuilder) o3).append$3(i2);
        o0 = ")";
        ((api.java.lang.StringBuilder) o3).append(o0);
        o0 = ((api.java.lang.StringBuilder) o3).$toString();
        return o0;
    }
}
