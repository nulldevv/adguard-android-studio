package lowered.i1;

/** i1.h */
public final class h {
    /** Li1/h$a; */
    public static Object h;
    /** LC3/n; */
    public static Object i;
    /** Lq4/a; */
    public Object a;
    /** Li1/i; */
    public Object b;
    /** Li1/a; */
    public Object c;
    /** Li1/f; */
    public Object d;
    /** Li1/b; */
    public Object e;
    /** Li1/c; */
    public Object f;
    /** Li1/e; */
    public Object g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.i1.h$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.i1.h$a) o0).$init(o1);
        api.i1.h.h = o0;
        o0 = api.C3.q.a;
        o1 = api.i1.h.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.i1.h.i = o0;
        return;
    }

    /** <init>(Lq4/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.i1.h) self).a = arg1;
        o2 = api.i1.i.$allocate();
        o3 = api.i1.h.i;
        o0 = api.i1.h$n.$allocate();
        ((api.i1.h$n) o0).$init(self);
        ((api.i1.i) o2).$init(o3, o0);
        ((api.i1.h) self).b = o2;
        o0 = api.i1.a.$allocate();
        o1 = api.i1.h$d.$allocate();
        ((api.i1.h$d) o1).$init(self);
        o4 = api.i1.h$e.$allocate();
        ((api.i1.h$e) o4).$init(self);
        o5 = api.i1.h$f.$allocate();
        ((api.i1.h$f) o5).$init(self);
        ((api.i1.a) o0).$init(o3, o1, o4, o5);
        ((api.i1.h) self).c = o0;
        o0 = api.i1.f.$allocate();
        o1 = api.i1.h$k.$allocate();
        ((api.i1.h$k) o1).$init(self);
        ((api.i1.f) o0).$init(o2, o3, o1);
        ((api.i1.h) self).d = o0;
        o0 = api.i1.b.$allocate();
        o1 = api.i1.h$g.$allocate();
        ((api.i1.h$g) o1).$init(self);
        ((api.i1.b) o0).$init(o2, o3, o1);
        ((api.i1.h) self).e = o0;
        o0 = api.i1.c.$allocate();
        o1 = api.i1.h$h.$allocate();
        ((api.i1.h$h) o1).$init(self);
        ((api.i1.c) o0).$init(o2, o3, o1);
        ((api.i1.h) self).f = o0;
        o0 = api.i1.e.$allocate();
        o5 = api.i1.h$i.$allocate();
        ((api.i1.h$i) o5).$init(self);
        o6 = api.i1.h$j.$allocate();
        ((api.i1.h$j) o6).$init(self);
        o1 = o0;
        o4 = arg1;
        ((api.i1.e) o1).$init(o2, o3, o4, o5, o6);
        ((api.i1.h) self).g = o0;
        return;
    }

    /** a(Li1/h;)Ljava/lang/String; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.i1.h) arg1).k();
        return arg1;
    }

    /** b(Li1/h;)[B */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.i1.h) arg1).l();
        return arg1;
    }

    /** c(Li1/h;)[B */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.i1.h) arg1).m();
        return arg1;
    }

    /** d()LC3/n; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.i1.h.i;
        return o0;
    }

    /** e(Li1/h;Ljava/lang/String;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.i1.h) arg1).r(arg2);
        return;
    }

    /** f(Li1/g;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z */
    public static int f(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = api.i1.h.i;
                    o2 = ((api.i1.g) arg1).getExplanation();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Request \'apply an IPV6 routing strategy\' received, strategy: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.n) o1).info(o2);
                    o1 = api.i1.h$c.a;
                    i2 = ((api.java.lang.Enum) arg1).ordinal();
                    i1 = ((int[]) o1)[i2];
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i1 == i2) { block = 12; continue; }
                case 1:
                    i4 = 2;
                    if (i1 == i4) { block = 11; continue; }
                case 2:
                    i2 = 3;
                    if (i1 == i2) { block = 8; continue; }
                case 3:
                    i2 = 4;
                    if (i1 != i2) { block = 7; continue; }
                case 4:
                    o1 = ((api.i1.h) o0).d;
                    i1 = ((api.i1.f) o1).a();
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i3;
                case 6:
                    o4 = ((api.i1.h) o0).f;
                    o5 = arg2;
                    o6 = arg3;
                    o7 = arg4;
                    o8 = arg5;
                    o9 = arg6;
                    o10 = arg7;
                    o11 = arg8;
                    i1 = ((api.i1.c) o4).f(o5, o6, o7, o8, o9, o10, o11);
                    block = 15; continue;
                case 7:
                    o1 = api.e7.l.$allocate();
                    ((api.e7.l) o1).$init();
                    throw (Throwable) o1;
                case 8:
                    o1 = ((api.i1.h) o0).d;
                    i1 = ((api.i1.f) o1).a();
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i3;
                case 10:
                    o4 = ((api.i1.h) o0).g;
                    o5 = arg2;
                    o6 = arg3;
                    o7 = arg4;
                    o8 = arg5;
                    o9 = arg6;
                    o10 = arg7;
                    o11 = arg8;
                    i1 = ((api.i1.e) o4).h(o5, o6, o7, o8, o9, o10, o11);
                    block = 15; continue;
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.i1.h) o0).d;
                    i1 = ((api.i1.f) o1).a();
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i3;
                case 14:
                    o1 = ((api.i1.h) o0).e;
                    i1 = ((api.i1.b) o1).a();
                case 15:
                    return i1;
            }
        }
    }

    /** g(ZZLcom/adguard/android/storage/RoutingMode;)Li1/h$b; */
    public static Object g(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "routingMode";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = api.com.adguard.android.storage.RoutingMode.AutoProxy;
                    if (arg3 == o0) { block = 2; continue; }
                case 1:
                    oA1 = api.i1.g.DoNothing;
                    block = 12; continue;
                case 2:
                    if (arg2 != 0) { block = 5; continue; }
                case 3:
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    oA1 = api.i1.g.DisableRouting;
                    block = 12; continue;
                case 5:
                    if (arg2 != 0) { block = 7; continue; }
                case 6:
                    oA1 = api.i1.g.DoNothing;
                    block = 12; continue;
                case 7:
                    if (arg1 != 0) { block = 9; continue; }
                case 8:
                    oA1 = api.i1.g.DoNothing;
                    block = 12; continue;
                case 9:
                    oA1 = ((api.i1.h) self).b;
                    arg1 = ((api.i1.i) oA1).c();
                    if (arg1 == 0) { block = 11; continue; }
                case 10:
                    oA1 = api.i1.g.RouteUsingNatTable;
                    block = 12; continue;
                case 11:
                    oA1 = api.i1.g.RouteUsingTransparentProxy;
                case 12:
                    oA2 = api.i1.h$b.$allocate();
                    ((api.i1.h$b) oA2).$init(oA1);
                    return oA2;
            }
        }
    }

    /** h(LT3/a;)Ljava/util/HashMap; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.T3.a) arg1).a();
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o3 = ((api.java.util.Map) o0).get(o1);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    ((api.java.util.Map) o0).put(o1, o3);
                case 4:
                    o3 = bridge.Runtime.cast(o3, api.java.util.ArrayList.class);
                    ((api.java.util.ArrayList) o3).add(o2);
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** i(Ljava/util/List;)Ljava/util/List; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.T0.b.class);
                    o3 = ((api.T0.b) o2).e();
                    o4 = api.com.adguard.corelibs.network.Protocol.UDP;
                    if (o3 == o4) { block = 5; continue; }
                case 3:
                    o3 = ((api.T0.b) o2).e();
                    o4 = api.com.adguard.corelibs.network.Protocol.TCP;
                    if (o3 == o4) { block = 5; continue; }
                case 4:
                    block = 1; continue;
                case 5:
                    o3 = ((api.T0.b) o2).f();
                    if (o3 == null) { block = 1; continue; }
                case 6:
                    o3 = ((api.java.net.InetSocketAddress) o3).getAddress();
                    if (o3 == null) { block = 1; continue; }
                case 7:
                    i3 = ((api.java.net.InetAddress) o3).isLinkLocalAddress();
                    if (i3 != 0) { block = 1; continue; }
                case 8:
                    o3 = ((api.T0.b) o2).d();
                    i3 = ((api.z1.o) o3).b();
                    i4 = 53;
                    if (i3 != i4) { block = 1; continue; }
                case 9:
                    o2 = ((api.T0.b) o2).d();
                    i2 = ((api.z1.o) o2).c();
                    if (i2 == i4) { block = 11; continue; }
                case 10:
                    block = 1; continue;
                case 11:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 12:
                    return o0;
            }
        }
    }

    /** j(Ljava/util/List;Ljava/util/List;)Ljava/util/List; */
    public static Object j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.T0.b.class);
                    i3 = ((api.java.util.List) arg2).contains(o2);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o3 = ((api.T0.b) o2).e();
                    o4 = api.com.adguard.corelibs.network.Protocol.TCP;
                    if (o3 == o4) { block = 7; continue; }
                case 5:
                    o3 = ((api.T0.b) o2).e();
                    o4 = api.com.adguard.corelibs.network.Protocol.UDP;
                    if (o3 == o4) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    o2 = ((api.T0.b) o2).f();
                    if (o2 == null) { block = 1; continue; }
                case 8:
                    o2 = ((api.java.net.InetSocketAddress) o2).getAddress();
                    if (o2 == null) { block = 1; continue; }
                case 9:
                    i2 = ((api.java.net.InetAddress) o2).isLinkLocalAddress();
                    if (i2 != 0) { block = 1; continue; }
                case 10:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 11:
                    return o0;
            }
        }
    }

    /** k()Ljava/lang/String; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Build.CPU_ABI;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "/init_transparent_socket/";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/init_socket";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = ((api.i1.h) self).a;
                    o2 = ((api.l4.c) o2).s();
                    o1 = ((api.l4.e) o2).b(o1);
                    o2 = ((api.l4.e) o1).a();
                    o3 = ((api.i1.h) self).a;
                    i3 = ((api.l4.c) o3).o(o1);
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o2 = o4;
                case 3:
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    return o2;
                case 5:
                    o2 = api.x5.b.a;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o5 = "/preset/routes_equipment/init_transparent_socket/";
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o5 = "/adguard_ipv6_proxy_init";
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    o2 = ((api.x5.p) o2).b(o3);
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    o1 = api.i1.h.i;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The \'adguard_ipv6_proxy_init\' file has not been found, the \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = "\' arch is not supported yet";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o1).error(o0);
                    return o4;
                case 7:
                    o0 = ((api.i1.h) self).a;
                    ((api.l4.c) o0).h(o1, o2);
                    o0 = ((api.l4.e) o1).a();
                    return o0;
            }
        }
    }

    /** l()[B */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.b.a;
                    o1 = "/preset/routes_equipment/ip6tables";
                    o0 = ((api.x5.p) o0).b(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o0 = new byte[i0];
                case 2:
                    return o0;
            }
        }
    }

    /** m()[B */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.x5.b.a;
                    o1 = "/preset/routes_equipment/iptables";
                    o0 = ((api.x5.p) o0).b(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o0 = new byte[i0];
                case 2:
                    return o0;
            }
        }
    }

    /** n(ILi1/g;Lt7/a;)Z */
    public static int n(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "strategy";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "processBeforeMakeSocketTransparent";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = api.i1.g.RouteUsingTransparentProxy;
                    if (arg2 == o0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    return arg1;
                case 2:
                    arg2 = ((api.i1.h) self).g;
                    arg1 = ((api.i1.e) arg2).l(arg1, arg3);
                    return arg1;
            }
        }
    }

    /** o(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z */
    public static int o(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i1.h) self).c;
                    i0 = ((api.i1.a) o0).k();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    o0 = ((api.i1.h) self).c;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                    o7 = arg7;
                    iA1 = ((api.i1.a) o0).h(o1, o2, o3, o4, o5, o6, o7);
                    return iA1;
            }
        }
    }

    /** p(Li1/g;LT3/a;Ljava/util/List;Ljava/util/List;Ljava/util/List;LT3/a;)Z */
    public static int p(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    o0 = arg2;
                    o1 = arg3;
                    o2 = arg6;
                    o3 = "strategy";
                    o8 = arg1;
                    api.kotlin.jvm.internal.p.g(o8, o3);
                    o3 = "excludedApps";
                    api.kotlin.jvm.internal.p.g(o0, o3);
                    o3 = "redirectRules";
                    api.kotlin.jvm.internal.p.g(o1, o3);
                    o3 = "ipv4NetworksToExclude";
                    o4 = arg4;
                    api.kotlin.jvm.internal.p.g(o4, o3);
                    o3 = "ipv6NetworksToExclude";
                    o10 = arg5;
                    api.kotlin.jvm.internal.p.g(o10, o3);
                    o3 = "excludedForQuicApps";
                    api.kotlin.jvm.internal.p.g(o2, o3);
                    o3 = api.i1.h.i;
                    o5 = "Request \'reset and configure system routes\' received";
                    ((api.C3.n) o3).info(o5);
                    o11 = ((api.i1.h) o9).h(o0);
                    o12 = ((api.i1.h) o9).i(o1);
                    o13 = ((api.i1.h) o9).h(o2);
                    i0 = 80;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i2 = 443;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o0 = new api.java.lang.Integer[] {(api.java.lang.Integer) o0, (api.java.lang.Integer) o2};
                    o14 = api.f7.q.p(o0);
                    o0 = ((api.i1.h) o9).j(o1, o12);
                    o15 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o15).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.T0.b.class);
                    o2 = ((api.T0.b) o2).e();
                    o3 = api.com.adguard.corelibs.network.Protocol.TCP;
                    if (o2 != o3) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o15).add(o1);
                    block = 1; continue;
                case 4:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) o12).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 10; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.T0.b.class);
                    o2 = ((api.T0.b) o2).f();
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    i2 = ((api.java.net.InetSocketAddress) o2).getPort();
                    o3 = api.java.lang.Integer.valueOf(i2);
                case 8:
                    if (o3 == null) { block = 5; continue; }
                case 9:
                    ((api.java.util.Collection) o0).add(o3);
                    block = 5; continue;
                case 10:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.java.lang.Iterable) o15).iterator();
                case 11:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 17; continue; }
                case 12:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.T0.b.class);
                    o5 = ((api.T0.b) o5).f();
                    if (o5 == null) { block = 14; continue; }
                case 13:
                    i5 = ((api.java.net.InetSocketAddress) o5).getPort();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    block = 15; continue;
                case 14:
                    o5 = o3;
                case 15:
                    if (o5 == null) { block = 11; continue; }
                case 16:
                    ((api.java.util.Collection) o1).add(o5);
                    block = 11; continue;
                case 17:
                    o16 = api.f7.q.H0(o0, o1);
                    o0 = self;
                    o1 = o11;
                    o2 = o12;
                    o3 = arg4;
                    o4 = o13;
                    o5 = o14;
                    o6 = o16;
                    o7 = o15;
                    i0 = ((api.i1.h) o0).o(o1, o2, o3, o4, o5, o6, o7);
                    i17 = 0;
                    o17 = null;
                    if (i0 != 0) { block = 19; continue; }
                case 18:
                    return i17;
                case 19:
                    o0 = self;
                    o1 = arg1;
                    o2 = o11;
                    o3 = o12;
                    o4 = arg5;
                    o5 = o13;
                    o6 = o14;
                    o7 = o16;
                    o8 = o15;
                    i0 = ((api.i1.h) o0).f(o1, o2, o3, o4, o5, o6, o7, o8);
                    if (i0 != 0) { block = 21; continue; }
                case 20:
                    return i17;
                case 21:
                    o0 = api.i1.h.i;
                    o1 = "System routes have been configured successfully";
                    ((api.C3.n) o0).info(o1);
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** q()V */
    public static void q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.i1.h) self).c;
        ((api.i1.a) o0).k();
        o0 = ((api.i1.h) self).d;
        ((api.i1.f) o0).a();
        return;
    }

    /** r(Ljava/lang/String;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.i1.h.i;
                case 1:
                    try {
                        o1 = api.I5.c.a;
                        o1 = ((api.I5.c) o1).b(arg1);
                        o2 = api.i1.h$l.e;
                        o3 = api.i1.h$m.$allocate();
                        ((api.i1.h$m) o3).$init(arg1, o1);
                        api.U3.b.a(o2, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to run command ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o0).error(arg1, o1);
                case 4:
                    return;
            }
        }
    }
}
