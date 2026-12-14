package lowered.G;

/** G.h$e */
public final class h$e {
    /** LG/a; */
    public Object i;
    /** Ljava/util/Map; */
    public Object j;
    /** Lcom/adguard/dnslibs/proxy/DnsBlockingReason; */
    public Object k;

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
        ((api.G.h$e) o0).$init(o1, o2, o3, i4, o5);
        return;
    }

    /** <init>(LG/a;Ljava/util/Map;Lcom/adguard/dnslibs/proxy/DnsBlockingReason;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "request";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "blockingReason";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        i0 = 0;
        o0 = null;
        ((api.G.h$k) self).$init(o0);
        ((api.G.h$e) self).i = arg1;
        ((api.G.h$e) self).j = arg2;
        ((api.G.h$e) self).k = arg3;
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
                    o0 = api.G.a.$allocate();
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
                    ((api.G.a) o1).$init(o2, o3, o4, o5, o6, o7, o8, i9, l10, l12, l14, i16, o17);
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
                    ((api.G.h$e) o3).$init(o0, o1, o2);
                    return;
            }
        }
    }

    /** a()Lcom/adguard/corelibs/proxy/RequestStatus; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.corelibs.proxy.RequestStatus.BLOCKED;
        return o0;
    }

    /** b()LG/a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.h$e) self).i;
        return o0;
    }

    /** c()Ljava/util/Map; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.h$e) self).j;
        return o0;
    }

    /** d()Lcom/adguard/dnslibs/proxy/DnsBlockingReason; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.h$e) self).k;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.G.h$e ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$e.class);
                    o1 = ((api.G.h$e) self).i;
                    o3 = ((api.G.h$e) arg1).i;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.G.h$e) self).j;
                    o3 = ((api.G.h$e) arg1).j;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.G.h$e) self).k;
                    arg1 = ((api.G.h$e) arg1).k;
                    if (o1 == arg1) { block = 10; continue; }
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
                    o0 = ((api.G.h$e) self).i;
                    i0 = ((api.G.a) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.G.h$e) self).j;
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
                    o1 = ((api.G.h$e) self).k;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = ((api.G.h$e) self).i;
        o1 = ((api.G.h$e) self).j;
        o2 = ((api.G.h$e) self).k;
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
