package lowered.L2;

/** DnsServer.kt (L2.b) */
public final class DnsServer {
    /** Ljava/util/List; */
    public Object upstreams;
    public String name;
    public int j;
    /** LL2/c; */
    public Object type;

    /** <init>(Ljava/util/List;Ljava/lang/String;ILL2/c;)V */
    public static void initialize(Object self, Object upstreams, Object name, int id, Object type) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(name, o0);
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.f(type, o0);
        ((api.java.lang.Object) self).$init();
        ((api.L2.DnsServer) self).upstreams = upstreams;
        ((api.L2.DnsServer) self).name = name;
        ((api.L2.DnsServer) self).j = id;
        ((api.L2.DnsServer) self).type = type;
        return;
    }

    /** a()I */
    public static int getId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.L2.DnsServer) self).j;
        return i0;
    }

    /** b()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L2.DnsServer) self).name;
        return o0;
    }

    /** c()LL2/c; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L2.DnsServer) self).type;
        return o0;
    }

    /** d()Ljava/util/List; */
    public static Object getUpstreams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L2.DnsServer) self).upstreams;
        return o0;
    }

    /** e(Ljava/lang/String;)V */
    public static void setName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.L2.DnsServer) self).name = arg1;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.L2.DnsServer ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    other = bridge.Runtime.cast(other, api.L2.DnsServer.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    other = null;
                case 3:
                    i0 = 0;
                    o0 = null;
                    if (other == null) { block = 6; continue; }
                case 4:
                    i1 = ((api.L2.DnsServer) self).j;
                    iA1 = ((api.L2.DnsServer) other).j;
                    if (i1 != iA1) { block = 6; continue; }
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
            }
        }
    }

    /** f(Ljava/util/List;)V */
    public static void setUpstreams(Object self, Object arg1) throws Throwable {
        ((api.L2.DnsServer) self).upstreams = arg1;
        return;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.L2.DnsServer) self).j;
        return i0;
    }

    /** serialize(Lf3/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    o0 = ((api.L2.DnsServer) self).upstreams;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "upstreams";
                    o2 = api.L2.DnsServer$b.e;
                    ((api.f3.SerializedJsonView) view).e(o1, o0, o2);
                case 2:
                    o0 = "name";
                    o1 = ((api.L2.DnsServer) self).name;
                    ((api.f3.SerializedJsonView) view).b(o0, o1);
                    i0 = ((api.L2.DnsServer) self).j;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "id";
                    ((api.f3.SerializedJsonView) view).g(o1, o0);
                    o0 = ((api.L2.DnsServer) self).type;
                    o0 = ((api.java.lang.Object) o0).$toString();
                    o1 = "type";
                    ((api.f3.SerializedJsonView) view).b(o1, o0);
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L2.DnsServer) self).name;
                    i1 = ((api.L2.DnsServer) self).j;
                    o2 = ((api.L2.DnsServer) self).type;
                    o3 = ((api.L2.DnsServer) self).upstreams;
                    if (o3 == null) { block = 2; continue; }
                case 1:
                    i10 = 62;
                    i11 = 0;
                    o11 = null;
                    o4 = ", ";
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
                    o3 = api.n6.q.v0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
                    block = 3; continue;
                case 2:
                    i3 = 0;
                    o3 = null;
                case 3:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "DnsServer(name=";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = " id=";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    ((api.java.lang.StringBuilder) o4).append(i1);
                    o0 = " type=";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    ((api.java.lang.StringBuilder) o4).append$2(o2);
                    o0 = " upstreams=[";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o0 = "])";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    return o0;
            }
        }
    }
}
