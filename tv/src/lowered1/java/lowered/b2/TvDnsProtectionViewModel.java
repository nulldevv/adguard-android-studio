package lowered.b2;

/** TvDnsProtectionViewModel.kt (b2.v) */
public final class TvDnsProtectionViewModel {
    /** Lb2/v$a; */
    public static Object d;
    /** LF2/n; */
    public static Object e;
    /** Lw/b; */
    public Object dnsFilteringManager;
    /** Lc4/h; */
    public Object liveData;
    /** Lp2/K; */
    public Object singleThread;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.b2.TvDnsProtectionViewModel$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.b2.TvDnsProtectionViewModel$a) o0).$init(o1);
        api.b2.TvDnsProtectionViewModel.d = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.b2.TvDnsProtectionViewModel.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.b2.TvDnsProtectionViewModel.e = o0;
        return;
    }

    /** <init>(Lw/b;Lp2/M;)V */
    public static void initialize(Object self, Object dnsFilteringManager, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.f(dnsFilteringManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.b2.TvDnsProtectionViewModel) self).dnsFilteringManager = dnsFilteringManager;
        dnsFilteringManager = api.c4.RealTimeLiveData.$allocate();
        ((api.c4.RealTimeLiveData) dnsFilteringManager).$init();
        ((api.b2.TvDnsProtectionViewModel) self).liveData = dnsFilteringManager;
        dnsFilteringManager = "tv-dns-protection-view-model";
        dnsFilteringManager = ((api.p2.Threading) threading).b(dnsFilteringManager);
        ((api.b2.TvDnsProtectionViewModel) self).singleThread = dnsFilteringManager;
        return;
    }

    /** a(Lb2/v;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.b2.TvDnsProtectionViewModel) arg1).e(arg2, arg3);
        return arg1;
    }

    /** b(Lb2/v;)Lw/b; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvDnsProtectionViewModel) arg1).dnsFilteringManager;
        return arg1;
    }

    /** c()LF2/n; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.b2.TvDnsProtectionViewModel.e;
        return o0;
    }

    /** d(Lb2/v;)V */
    public static void d(Object arg1) throws Throwable {
        ((api.b2.TvDnsProtectionViewModel) arg1).j();
        return;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.TvDnsProtectionViewModel) self).h();
                    o1 = ((api.b2.TvDnsProtectionViewModel) self).dnsFilteringManager;
                    i2 = 1;
                    o1 = ((api.w.DnsFilteringManager) o1).u0(i2);
                    i3 = 0;
                    o3 = null;
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.g1.DnsFilterWithMeta) o1).c();
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    i1 = ((api.g1.DnsFilterMeta) o1).a();
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i2 = i3;
                case 5:
                    o1 = ((api.b2.TvDnsProtectionViewModel) self).liveData;
                    o3 = api.b2.TvDnsProtectionViewModel$b.$allocate();
                    o4 = ((api.b2.TvDnsProtectionViewModel) self).dnsFilteringManager;
                    i4 = ((api.w.DnsFilteringManager) o4).R();
                    o5 = ((api.b2.TvDnsProtectionViewModel) self).dnsFilteringManager;
                    i5 = ((api.w.DnsFilteringManager) o5).d();
                    ((api.b2.TvDnsProtectionViewModel$b) o3).$init(i4, i2, i5, o0);
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o3);
                    return;
            }
        }
    }

    /** e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object e(Object self, Object scheme, Object upstream) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (scheme == null) { block = 7; continue; }
                case 1:
                    if (upstream == null) { block = 6; continue; }
                case 2:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i0 = api.V7.o.K(upstream, scheme, i2, i0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(scheme);
                    ((api.java.lang.StringBuilder) o0).append(upstream);
                    upstream = ((api.java.lang.StringBuilder) o0).$toString();
                case 5:
                    return upstream;
                case 6:
                    scheme = api.java.lang.IllegalArgumentException.$allocate();
                    upstream = "Upstream is empty";
                    ((api.java.lang.IllegalArgumentException) scheme).$init(upstream);
                    throw (Throwable) scheme;
                case 7:
                    scheme = api.java.lang.IllegalArgumentException.$allocate();
                    upstream = "Proto is empty";
                    ((api.java.lang.IllegalArgumentException) scheme).$init(upstream);
                    throw (Throwable) scheme;
            }
        }
    }

    /** f(Ljava/lang/String;)Ljava/lang/String; */
    public static Object f(Object self, Object stamp) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "stamp";
        api.kotlin.jvm.internal.Intrinsics.f(stamp, o0);
        o0 = ((api.b2.TvDnsProtectionViewModel) self).singleThread;
        o1 = api.b2.TvDnsProtectionViewModel$d.$allocate();
        ((api.b2.TvDnsProtectionViewModel$d) o1).$init(stamp, self);
        stamp = ((api.p2.SerialWorkExecutor$K) o0).b(o1);
        stamp = bridge.Runtime.cast(stamp, api.y4.OptionalHolder.class);
        stamp = ((api.y4.OptionalHolder) stamp).a();
        stamp = bridge.Runtime.cast(stamp, api.java.lang.String.class);
        return stamp;
    }

    /** g()Lc4/h; */
    public static Object getLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.TvDnsProtectionViewModel) self).liveData;
        return o0;
    }

    /** h()Lb2/v$c; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.TvDnsProtectionViewModel) self).dnsFilteringManager;
                    o0 = ((api.w.DnsFilteringManager) o0).g1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.b2.TvDnsProtectionViewModel$c$c.a;
                    return o0;
                case 2:
                    o1 = ((api.b2.TvDnsProtectionViewModel) self).dnsFilteringManager;
                    i1 = ((api.w.DnsFilteringManager) o1).R0(o0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.b2.TvDnsProtectionViewModel$c$a.$allocate();
                    ((api.b2.TvDnsProtectionViewModel$c$a) o1).$init(o0);
                    return o1;
                case 4:
                    o1 = ((api.b2.TvDnsProtectionViewModel) self).dnsFilteringManager;
                    o1 = ((api.w.DnsFilteringManager) o1).i1(o0);
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = api.b2.TvDnsProtectionViewModel$c$a.$allocate();
                    ((api.b2.TvDnsProtectionViewModel$c$a) o1).$init(o0);
                    return o1;
                case 6:
                    o2 = api.b2.TvDnsProtectionViewModel$c$b.$allocate();
                    ((api.b2.TvDnsProtectionViewModel$c$b) o2).$init(o0, o1);
                    return o2;
            }
        }
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.TvDnsProtectionViewModel) self).singleThread;
        o1 = api.b2.TvDnsProtectionViewModel$e.$allocate();
        ((api.b2.TvDnsProtectionViewModel$e) o1).$init(self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** k(Z)V */
    public static void k(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.TvDnsProtectionViewModel) self).singleThread;
        o1 = api.b2.TvDnsProtectionViewModel$f.$allocate();
        ((api.b2.TvDnsProtectionViewModel$f) o1).$init(self, enabled);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** l(Z)V */
    public static void l(Object self, int state) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.TvDnsProtectionViewModel) self).singleThread;
        o1 = api.b2.TvDnsProtectionViewModel$g.$allocate();
        ((api.b2.TvDnsProtectionViewModel$g) o1).$init(self, state);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** m(Z)V */
    public static void m(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.TvDnsProtectionViewModel) self).singleThread;
        o1 = api.b2.TvDnsProtectionViewModel$h.$allocate();
        ((api.b2.TvDnsProtectionViewModel$h) o1).$init(self, enabled);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }
}
