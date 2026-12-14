package lowered.Y0;

/** Y0.e */
public final class e {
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
        ((api.Y0.e) self).a = o0;
        i1 = 8080;
        ((api.Y0.e) self).b = i1;
        l1 = 5000L;
        ((api.Y0.e) self).e = l1;
        ((api.Y0.e) self).f = l1;
        i1 = 1;
        ((api.Y0.e) self).g = i1;
        i1 = ((api.com.adguard.corelibs.proxy.DefaultFilteringSettings) o0).isKeepAliveEnabled();
        ((api.Y0.e) self).h = i1;
        i1 = ((api.com.adguard.corelibs.proxy.DefaultFilteringSettings) o0).getKeepAliveIntervalSecs();
        ((api.Y0.e) self).i = i1;
        i0 = ((api.com.adguard.corelibs.proxy.DefaultFilteringSettings) o0).getKeepAliveTimeoutSecs();
        ((api.Y0.e) self).j = i0;
        o0 = api.com.adguard.android.storage.RoutingMode.LocalVpn;
        ((api.Y0.e) self).m = o0;
        o7 = "F-04H";
        o8 = "F-04K";
        o1 = "F-01J";
        o2 = "F-01K";
        o3 = "F-01L";
        o4 = "F-02H";
        o5 = "F-03H";
        o6 = "F-03K";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8};
        o0 = api.f7.q.p(o0);
        o1 = "fujitsu";
        o0 = api.e7.t.a(o1, o0);
        o0 = api.f7.L.e(o0);
        ((api.Y0.e) self).n = o0;
        o0 = "F-02K";
        o2 = "F-05J";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o2};
        o0 = api.f7.q.p(o0);
        o0 = api.e7.t.a(o1, o0);
        o0 = api.f7.L.e(o0);
        ((api.Y0.e) self).o = o0;
        return;
    }

    /** a()J */
    public static long a(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.Y0.e) self).e;
        return l0;
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Y0.e) self).i;
        return i0;
    }

    /** c()Ljava/util/List; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.z1.o.$allocate();
        i1 = 80;
        i2 = 5221;
        ((api.z1.o) o0).$init(i1, i2);
        o1 = api.z1.o.$allocate();
        i2 = 5299;
        i3 = 65535;
        ((api.z1.o) o1).$init(i2, i3);
        o0 = new api.z1.o[] {(api.z1.o) o0, (api.z1.o) o1};
        o0 = api.f7.q.p(o0);
        return o0;
    }

    /** d()Lcom/adguard/android/storage/RoutingMode; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y0.e) self).m;
        return o0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Y0.e) self).k;
        return i0;
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Y0.e) self).h;
        return i0;
    }

    /** g()I */
    public static int g(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Y0.e) self).b;
        return i0;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Y0.e) self).d;
        return i0;
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Y0.e) self).c;
        return i0;
    }

    /** j()J */
    public static long j(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.Y0.e) self).f;
        return l0;
    }

    /** k()LY0/f$c; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Y0.e) self).o;
                    i0 = ((api.Y0.e) self).o(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.Y0.f$c.ExtremelyProblematic;
                    block = 5; continue;
                case 2:
                    o0 = ((api.Y0.e) self).n;
                    i0 = ((api.Y0.e) self).o(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.Y0.f$c.Problematic;
                    block = 5; continue;
                case 4:
                    o0 = api.Y0.f$c.Default;
                case 5:
                    return o0;
            }
        }
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Y0.e) self).g;
        return i0;
    }

    /** m()I */
    public static int m(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Y0.e) self).j;
        return i0;
    }

    /** n()Z */
    public static int n(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Y0.e) self).l;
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
                    i1 = api.N8.o.x(o2, o1, i3);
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
                    i1 = api.N8.o.x(o2, o1, i3);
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
