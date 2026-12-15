package lowered.I1;

/** DnsServer_N90_53d8b62d.kt (I1.b) */
public final class DnsServer_N90_53d8b62d {
    /** LI1/b$a; */
    public static Object n;
    public int e;
    public int providerId;
    public String name;
    /** LI1/a; */
    public Object type;
    /** Ljava/util/List; */
    public Object upstreams;
    public boolean parallelResolve;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I1.DnsServer_N90_53d8b62d$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I1.DnsServer_N90_53d8b62d$a) o0).$init(o1);
        api.I1.DnsServer_N90_53d8b62d.n = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        i7 = 63;
        i8 = 0;
        o8 = null;
        i1 = 0;
        o1 = null;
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
        o0 = self;
        ((api.I1.DnsServer_N90_53d8b62d) o0).$init(i1, i2, o3, o4, o5, i6, i7, o8);
        return;
    }

    /** <init>(IILjava/lang/String;LI1/a;Ljava/util/List;Z)V */
    public static void initialize$2(Object self, int id, int providerId, Object name, Object type, Object upstreams, int parallelResolve) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.g(type, o0);
        o0 = "upstreams";
        api.kotlin.jvm.internal.Intrinsics.g(upstreams, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I1.DnsServer_N90_53d8b62d) self).e = id;
        ((api.I1.DnsServer_N90_53d8b62d) self).providerId = providerId;
        ((api.I1.DnsServer_N90_53d8b62d) self).name = name;
        ((api.I1.DnsServer_N90_53d8b62d) self).type = type;
        ((api.I1.DnsServer_N90_53d8b62d) self).upstreams = upstreams;
        ((api.I1.DnsServer_N90_53d8b62d) self).parallelResolve = parallelResolve;
        return;
    }

    /** <init>(IILjava/lang/String;LI1/a;Ljava/util/List;ZILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, int arg1, int arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, Object arg8) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, oA1 = null, oA6 = null;
        int i0 = 0, iA3 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg7 & 1;
                    i0 = -2147483648;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    iA8 = i0;
                    block = 3; continue;
                case 2:
                    iA8 = arg1;
                case 3:
                    arg1 = arg7 & 2;
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = arg2;
                case 6:
                    arg1 = arg7 & 4;
                    if (arg1 == 0) { block = 8; continue; }
                case 7:
                    arg3 = "";
                case 8:
                    o1 = arg3;
                    arg1 = arg7 & 8;
                    if (arg1 == 0) { block = 10; continue; }
                case 9:
                    arg4 = api.I1.DnsServerType_N90_53d8b62d.Regular;
                case 10:
                    o2 = arg4;
                    arg1 = arg7 & 16;
                    if (arg1 == 0) { block = 12; continue; }
                case 11:
                    arg5 = api.f7.q.m();
                case 12:
                    o3 = arg5;
                    arg1 = arg7 & 32;
                    if (arg1 == 0) { block = 14; continue; }
                case 13:
                    arg6 = 0;
                    oA6 = null;
                case 14:
                    arg7 = arg6;
                    oA1 = self;
                    arg2 = iA8;
                    iA3 = i0;
                    arg4 = o1;
                    arg5 = o2;
                    oA6 = o3;
                    ((api.I1.DnsServer_N90_53d8b62d) oA1).$init(arg2, iA3, arg4, arg5, oA6, arg7);
                    return;
            }
        }
    }

    /** a()I */
    public static int getId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I1.DnsServer_N90_53d8b62d) self).e;
        return i0;
    }

    /** b()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I1.DnsServer_N90_53d8b62d) self).name;
        return o0;
    }

    /** c()LI1/a; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I1.DnsServer_N90_53d8b62d) self).type;
        return o0;
    }

    /** d()Ljava/util/List; */
    public static Object getUpstreams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I1.DnsServer_N90_53d8b62d) self).upstreams;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.I1.DnsServer_N90_53d8b62d ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.I1.DnsServer_N90_53d8b62d.class);
                    i1 = ((api.I1.DnsServer_N90_53d8b62d) self).e;
                    i3 = ((api.I1.DnsServer_N90_53d8b62d) other).e;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.I1.DnsServer_N90_53d8b62d) self).providerId;
                    i3 = ((api.I1.DnsServer_N90_53d8b62d) other).providerId;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.I1.DnsServer_N90_53d8b62d) self).name;
                    o3 = ((api.I1.DnsServer_N90_53d8b62d) other).name;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.I1.DnsServer_N90_53d8b62d) self).type;
                    o3 = ((api.I1.DnsServer_N90_53d8b62d) other).type;
                    if (o1 == o3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.I1.DnsServer_N90_53d8b62d) self).upstreams;
                    o3 = ((api.I1.DnsServer_N90_53d8b62d) other).upstreams;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.I1.DnsServer_N90_53d8b62d) self).parallelResolve;
                    iA1 = ((api.I1.DnsServer_N90_53d8b62d) other).parallelResolve;
                    if (i1 == iA1) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.I1.DnsServer_N90_53d8b62d) self).e;
        i0 = api.java.lang.Integer.$hashCode(i0);
        i0 = i0 * 31;
        i1 = ((api.I1.DnsServer_N90_53d8b62d) self).providerId;
        i1 = api.java.lang.Integer.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I1.DnsServer_N90_53d8b62d) self).name;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I1.DnsServer_N90_53d8b62d) self).type;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I1.DnsServer_N90_53d8b62d) self).upstreams;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I1.DnsServer_N90_53d8b62d) self).parallelResolve;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        return i0;
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        i0 = ((api.I1.DnsServer_N90_53d8b62d) self).e;
        o0 = api.java.lang.Integer.valueOf(i0);
        o1 = "id";
        ((api.c4.SerializedJsonView) view).j(o1, o0);
        i0 = ((api.I1.DnsServer_N90_53d8b62d) self).providerId;
        o0 = api.java.lang.Integer.valueOf(i0);
        o1 = "providerId";
        ((api.c4.SerializedJsonView) view).j(o1, o0);
        o0 = "name";
        o1 = ((api.I1.DnsServer_N90_53d8b62d) self).name;
        ((api.c4.SerializedJsonView) view).e(o0, o1);
        o0 = ((api.I1.DnsServer_N90_53d8b62d) self).type;
        o0 = ((api.java.lang.Object) o0).$toString();
        o1 = "type";
        ((api.c4.SerializedJsonView) view).e(o1, o0);
        o0 = ((api.I1.DnsServer_N90_53d8b62d) self).upstreams;
        o1 = api.I1.DnsServer_N90_53d8b62d$b.e;
        o2 = "upstreams";
        ((api.c4.SerializedJsonView) view).h(o2, o0, o1);
        i0 = ((api.I1.DnsServer_N90_53d8b62d) self).parallelResolve;
        o0 = api.java.lang.Boolean.valueOf(i0);
        o1 = "parallelResolve";
        ((api.c4.SerializedJsonView) view).o(o1, o0);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i5 = 0;
        i0 = ((api.I1.DnsServer_N90_53d8b62d) self).e;
        i1 = ((api.I1.DnsServer_N90_53d8b62d) self).providerId;
        o2 = ((api.I1.DnsServer_N90_53d8b62d) self).name;
        o3 = ((api.I1.DnsServer_N90_53d8b62d) self).type;
        o4 = ((api.I1.DnsServer_N90_53d8b62d) self).upstreams;
        i5 = ((api.I1.DnsServer_N90_53d8b62d) self).parallelResolve;
        o6 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o6).$init();
        o7 = "DnsServer_N90_53d8b62d(id=";
        ((api.java.lang.StringBuilder) o6).append(o7);
        ((api.java.lang.StringBuilder) o6).append(i0);
        o0 = ", providerId=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append(i1);
        o0 = ", name=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append(o2);
        o0 = ", type=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o3);
        o0 = ", upstreams=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o4);
        o0 = ", parallelResolve=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(i5);
        o0 = ")";
        ((api.java.lang.StringBuilder) o6).append(o0);
        o0 = ((api.java.lang.StringBuilder) o6).$toString();
        return o0;
    }
}
