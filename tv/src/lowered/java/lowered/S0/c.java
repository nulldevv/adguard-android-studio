package lowered.S0;

/** S0.c */
public final class c {
    /** Lcom/adguard/corelibs/proxy/DefaultFilteringSettings; */
    public Object a;
    public int b;
    public boolean c;
    public boolean d;
    public long e;
    public long f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;
    public boolean l;
    /** Lcom/adguard/android/storage/RoutingMode; */
    public Object m;
    /** Ljava/util/Map; */
    public Object n;
    /** Ljava/util/Map; */
    public Object o;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        ((api.java.lang.Object) self).$init();
        o0 = api.com.adguard.corelibs.proxy.ProxyUtils.getDefaultFilteringSettings();
        ((api.S0.c) self).a = o0;
        i1 = 8080;
        ((api.S0.c) self).b = i1;
        l1 = 5000L;
        ((api.S0.c) self).e = l1;
        ((api.S0.c) self).f = l1;
        i1 = 1;
        ((api.S0.c) self).g = i1;
        i1 = ((api.com.adguard.corelibs.proxy.DefaultFilteringSettings) o0).isKeepAliveEnabled();
        ((api.S0.c) self).h = i1;
        i1 = ((api.com.adguard.corelibs.proxy.DefaultFilteringSettings) o0).getKeepAliveIntervalSecs();
        ((api.S0.c) self).i = i1;
        i0 = ((api.com.adguard.corelibs.proxy.DefaultFilteringSettings) o0).getKeepAliveTimeoutSecs();
        ((api.S0.c) self).j = i0;
        o0 = api.com.adguard.android.storage.RoutingMode.LocalVpn;
        ((api.S0.c) self).m = o0;
        o7 = "F-04H";
        o8 = "F-04K";
        o1 = "F-01J";
        o2 = "F-01K";
        o3 = "F-01L";
        o4 = "F-02H";
        o5 = "F-03H";
        o6 = "F-03K";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8};
        o0 = api.n6.q.p(o0);
        o1 = "fujitsu";
        o0 = api.m6.t.a(o1, o0);
        o0 = api.n6.L.e(o0);
        ((api.S0.c) self).n = o0;
        o0 = "F-02K";
        o2 = "F-05J";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o2};
        o0 = api.n6.q.p(o0);
        o0 = api.m6.t.a(o1, o0);
        o0 = api.n6.L.e(o0);
        ((api.S0.c) self).o = o0;
        return;
    }

    /** a()J */
    public static long a(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.S0.c) self).e;
        return l0;
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S0.c) self).i;
        return i0;
    }

    /** c()Ljava/util/List; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.o1.o.$allocate();
        i1 = 80;
        i2 = 5221;
        ((api.o1.o) o0).$init(i1, i2);
        o1 = api.o1.o.$allocate();
        i2 = 5299;
        i3 = 65535;
        ((api.o1.o) o1).$init(i2, i3);
        o0 = new api.o1.o[] {(api.o1.o) o0, (api.o1.o) o1};
        o0 = api.n6.q.p(o0);
        return o0;
    }

    /** d()Lcom/adguard/android/storage/RoutingMode; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S0.c) self).m;
        return o0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S0.c) self).k;
        return i0;
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S0.c) self).h;
        return i0;
    }

    /** g()I */
    public static int g(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S0.c) self).b;
        return i0;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S0.c) self).d;
        return i0;
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S0.c) self).c;
        return i0;
    }

    /** j()J */
    public static long j(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.S0.c) self).f;
        return l0;
    }

    /** k()LS0/d$c; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S0.c) self).o;
                    i0 = ((api.S0.c) self).o(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.S0.d$c.ExtremelyProblematic;
                    block = 5; continue;
                case 2:
                    o0 = ((api.S0.c) self).n;
                    i0 = ((api.S0.c) self).o(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.S0.d$c.Problematic;
                    block = 5; continue;
                case 4:
                    o0 = api.S0.d$c.Default;
                case 5:
                    return o0;
            }
        }
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S0.c) self).g;
        return i0;
    }

    /** m()I */
    public static int m(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S0.c) self).j;
        return i0;
    }

    /** n()Z */
    public static int n(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S0.c) self).l;
        return i0;
    }

    /** o(Ljava/util/Map;)Z */
    public static int o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    o2 = api.android.os.Build.MANUFACTURER;
                    i3 = 1;
                    i1 = api.V7.o.x(o2, o1, i3);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    o0 = ((api.java.util.List) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 1; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = api.android.os.Build.MODEL;
                    i1 = api.V7.o.x(o2, o1, i3);
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    return i3;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }
}
