package lowered.E;

/** FilteringLogEvents.kt (E.h$a) */
public final class FilteringLogEvents$a {
    /** LE/a; */
    public Object request;
    /** Ljava/util/Map; */
    public Object rules;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 3;
        ((api.E.FilteringLogEvents$a) self).$init(o0, o0, i1, o0);
        return;
    }

    /** <init>(LE/a;Ljava/util/Map;)V */
    public static void initialize$2(Object self, Object request, Object rules) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "request";
        api.kotlin.jvm.internal.Intrinsics.f(request, o0);
        i0 = 0;
        o0 = null;
        ((api.E.FilteringLogEvents$k) self).$init(o0);
        ((api.E.FilteringLogEvents$a) self).request = request;
        ((api.E.FilteringLogEvents$a) self).rules = rules;
        return;
    }

    /** <init>(LE/a;Ljava/util/Map;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o17 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i16 = 0, i17 = 0;
        long l10 = 0L, l12 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg3 & 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.E.DnsRequestInfo.$allocate();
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
                    ((api.E.DnsRequestInfo) o1).$init(o2, o3, o4, o5, o6, o7, o8, i9, l10, l12, l14, i16, o17);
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
                    ((api.E.FilteringLogEvents$a) o2).$init(o0, o1);
                    return;
            }
        }
    }

    /** a()LE/a; */
    public static Object getRequest(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$a) self).request;
        return o0;
    }

    /** b()Ljava/util/Map; */
    public static Object getRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$a) self).rules;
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
                    i1 = (other instanceof api.E.FilteringLogEvents$a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.E.FilteringLogEvents$a.class);
                    o1 = ((api.E.FilteringLogEvents$a) self).request;
                    o3 = ((api.E.FilteringLogEvents$a) other).request;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.E.FilteringLogEvents$a) self).rules;
                    other = ((api.E.FilteringLogEvents$a) other).rules;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o1, other);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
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
                    o0 = ((api.E.FilteringLogEvents$a) self).request;
                    i0 = ((api.E.DnsRequestInfo) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.E.FilteringLogEvents$a) self).rules;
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
        o0 = ((api.E.FilteringLogEvents$a) self).request;
        o1 = ((api.E.FilteringLogEvents$a) self).rules;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "AllowedDnsRequest(request=";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(o0);
        o0 = ", rules=";
        ((api.java.lang.StringBuilder) o2).append(o0);
        ((api.java.lang.StringBuilder) o2).append$2(o1);
        o0 = ")";
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = ((api.java.lang.StringBuilder) o2).$toString();
        return o0;
    }
}
