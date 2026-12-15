package lowered.b2;

/** TvDialogDnsServersListViewModel.kt (b2.o) */
public final class TvDialogDnsServersListViewModel {
    /** Lw/b; */
    public Object dnsFilteringManager;
    /** LK2/d; */
    public Object dnsServersManager;
    /** Lp2/e; */
    public Object bus;
    /** Lc4/h; */
    public Object configurationLiveData;
    /** Ly4/b; */
    public Object configurationHolder;
    /** Lp2/K; */
    public Object singleThread;
    /** Ljava/util/List; */
    public Object adGuardDnsProvidersIds;
    /** LL2/b; */
    public Object newCustomDnsServer;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <init>(Lw/b;LK2/d;Lp2/e;Lp2/M;)V */
    public static void initialize(Object self, Object dnsFilteringManager, Object dnsServersManager, Object bus, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0, iA4 = 0;
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.f(dnsFilteringManager, o0);
        o0 = "dnsServersManager";
        api.kotlin.jvm.internal.Intrinsics.f(dnsServersManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.b2.TvDialogDnsServersListViewModel) self).dnsFilteringManager = dnsFilteringManager;
        ((api.b2.TvDialogDnsServersListViewModel) self).dnsServersManager = dnsServersManager;
        ((api.b2.TvDialogDnsServersListViewModel) self).bus = bus;
        dnsFilteringManager = api.c4.RealTimeLiveData.$allocate();
        ((api.c4.RealTimeLiveData) dnsFilteringManager).$init();
        ((api.b2.TvDialogDnsServersListViewModel) self).configurationLiveData = dnsFilteringManager;
        dnsFilteringManager = api.y4.OptionalHolder.$allocate();
        iA2 = 0;
        dnsServersManager = null;
        i0 = 1;
        ((api.y4.OptionalHolder) dnsFilteringManager).$init(dnsServersManager, i0, dnsServersManager);
        ((api.b2.TvDialogDnsServersListViewModel) self).configurationHolder = dnsFilteringManager;
        dnsFilteringManager = "dns-servers-view-model";
        dnsFilteringManager = ((api.p2.Threading) threading).b(dnsFilteringManager);
        ((api.b2.TvDialogDnsServersListViewModel) self).singleThread = dnsFilteringManager;
        iA1 = 10001;
        dnsFilteringManager = api.java.lang.Integer.valueOf(iA1);
        iA2 = 10005;
        dnsServersManager = api.java.lang.Integer.valueOf(iA2);
        iA4 = 10028;
        threading = api.java.lang.Integer.valueOf(iA4);
        dnsFilteringManager = new api.java.lang.Integer[] {(api.java.lang.Integer) dnsFilteringManager, (api.java.lang.Integer) dnsServersManager, (api.java.lang.Integer) threading};
        dnsFilteringManager = api.n6.q.p(dnsFilteringManager);
        ((api.b2.TvDialogDnsServersListViewModel) self).adGuardDnsProvidersIds = dnsFilteringManager;
        dnsFilteringManager = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) dnsFilteringManager).$init();
        ((api.b2.TvDialogDnsServersListViewModel) self).subscriptions = dnsFilteringManager;
        o5 = api.b2.TvDialogDnsServersListViewModel$a.$allocate();
        ((api.b2.TvDialogDnsServersListViewModel$a) o5).$init(self);
        dnsServersManager = api.b2.TvDialogAddCustomServerViewModel$b.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(dnsServersManager);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = bus;
        dnsServersManager = ((api.p2.Bus) o0).c(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) dnsFilteringManager).add(dnsServersManager);
        return;
    }

    /** a(Lb2/o;)Lp2/e; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvDialogDnsServersListViewModel) arg1).bus;
        return arg1;
    }

    /** b(Lb2/o;)Lw/b; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvDialogDnsServersListViewModel) arg1).dnsFilteringManager;
        return arg1;
    }

    /** c(Lb2/o;)LK2/d; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvDialogDnsServersListViewModel) arg1).dnsServersManager;
        return arg1;
    }

    /** d(Lb2/o;Lb2/h$b;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.b2.TvDialogDnsServersListViewModel) arg1).i(arg2);
        return;
    }

    /** e(Lb2/o;)V */
    public static void e(Object arg1) throws Throwable {
        ((api.b2.TvDialogDnsServersListViewModel) arg1).k();
        return;
    }

    /** f(Lb2/o;LL2/b;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.b2.TvDialogDnsServersListViewModel) arg1).newCustomDnsServer = arg2;
        return;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.TvDialogDnsServersListViewModel) self).dnsFilteringManager;
                    o0 = ((api.w.DnsFilteringManager) o0).p0();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    i3 = 1;
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o4 = o2;
                    o4 = bridge.Runtime.cast(o4, api.L2.DnsProvider.class);
                    o4 = ((api.L2.DnsProvider) o4).getServers();
                    i4 = ((api.java.util.Collection) o4).isEmpty();
                    i3 = i3 ^ i4;
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = ((api.b2.TvDialogDnsServersListViewModel) self).dnsFilteringManager;
                    o9 = ((api.w.DnsFilteringManager) o0).g1();
                    o0 = ((api.b2.TvDialogDnsServersListViewModel) self).configurationHolder;
                    o5 = api.b2.TvDialogDnsServersListViewModel$b.$allocate();
                    i2 = 0;
                    o2 = null;
                    if (o9 != null) { block = 6; continue; }
                case 5:
                    i4 = i3;
                    block = 7; continue;
                case 6:
                    i4 = i2;
                case 7:
                    ((api.b2.TvDialogDnsServersListViewModel$b) o5).$init(i4);
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o6 = ((api.java.lang.Iterable) o1).iterator();
                case 8:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 11; continue; }
                case 9:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.L2.DnsProvider.class);
                    o10 = ((api.b2.TvDialogDnsServersListViewModel) self).adGuardDnsProvidersIds;
                    i8 = ((api.L2.DnsProvider) o8).getId();
                    o8 = api.java.lang.Integer.valueOf(i8);
                    i8 = ((api.java.util.List) o10).contains(o8);
                    if (i8 == 0) { block = 8; continue; }
                case 10:
                    ((api.java.util.Collection) o4).add(o7);
                    block = 8; continue;
                case 11:
                    o6 = api.java.util.ArrayList.$allocate();
                    i7 = 10;
                    i8 = api.n6.q.x(o4, i7);
                    ((api.java.util.ArrayList) o6).$init(i8);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 12:
                    i8 = ((api.java.util.Iterator) o4).hasNext();
                    if (i8 == 0) { block = 14; continue; }
                case 13:
                    o8 = ((api.java.util.Iterator) o4).next();
                    o8 = bridge.Runtime.cast(o8, api.L2.DnsProvider.class);
                    o10 = api.b2.TvDialogDnsServersListViewModel$e.$allocate();
                    i11 = ((api.b2.TvDialogDnsServersListViewModel) self).g(o8, o9);
                    ((api.b2.TvDialogDnsServersListViewModel$e) o10).$init(o8, i11);
                    ((api.java.util.Collection) o6).add(o10);
                    block = 12; continue;
                case 14:
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 15:
                    i8 = ((api.java.util.Iterator) o1).hasNext();
                    if (i8 == 0) { block = 18; continue; }
                case 16:
                    o8 = ((api.java.util.Iterator) o1).next();
                    o10 = o8;
                    o10 = bridge.Runtime.cast(o10, api.L2.DnsProvider.class);
                    o11 = ((api.b2.TvDialogDnsServersListViewModel) self).adGuardDnsProvidersIds;
                    i10 = ((api.L2.DnsProvider) o10).getId();
                    o10 = api.java.lang.Integer.valueOf(i10);
                    i10 = ((api.java.util.List) o11).contains(o10);
                    i10 = i10 ^ i3;
                    if (i10 == 0) { block = 15; continue; }
                case 17:
                    ((api.java.util.Collection) o4).add(o8);
                    block = 15; continue;
                case 18:
                    o1 = api.java.util.ArrayList.$allocate();
                    i8 = api.n6.q.x(o4, i7);
                    ((api.java.util.ArrayList) o1).$init(i8);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 19:
                    i8 = ((api.java.util.Iterator) o4).hasNext();
                    if (i8 == 0) { block = 21; continue; }
                case 20:
                    o8 = ((api.java.util.Iterator) o4).next();
                    o8 = bridge.Runtime.cast(o8, api.L2.DnsProvider.class);
                    o10 = api.b2.TvDialogDnsServersListViewModel$e.$allocate();
                    i11 = ((api.b2.TvDialogDnsServersListViewModel) self).g(o8, o9);
                    ((api.b2.TvDialogDnsServersListViewModel$e) o10).$init(o8, i11);
                    ((api.java.util.Collection) o1).add(o10);
                    block = 19; continue;
                case 21:
                    o4 = ((api.b2.TvDialogDnsServersListViewModel) self).dnsFilteringManager;
                    o4 = ((api.w.DnsFilteringManager) o4).L();
                    o8 = api.java.util.ArrayList.$allocate();
                    i7 = api.n6.q.x(o4, i7);
                    ((api.java.util.ArrayList) o8).$init(i7);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 22:
                    i7 = ((api.java.util.Iterator) o4).hasNext();
                    if (i7 == 0) { block = 28; continue; }
                case 23:
                    o7 = ((api.java.util.Iterator) o4).next();
                    o7 = bridge.Runtime.cast(o7, api.L2.DnsServer.class);
                    o10 = api.b2.TvDialogDnsServersListViewModel$d.$allocate();
                    if (o9 == null) { block = 26; continue; }
                case 24:
                    i11 = ((api.L2.DnsServer) o7).getId();
                    i12 = ((api.L2.DnsServer) o9).getId();
                    if (i11 != i12) { block = 26; continue; }
                case 25:
                    i11 = i3;
                    block = 27; continue;
                case 26:
                    i11 = i2;
                case 27:
                    ((api.b2.TvDialogDnsServersListViewModel$d) o10).$init(o7, i11);
                    ((api.java.util.Collection) o8).add(o10);
                    block = 22; continue;
                case 28:
                    o10 = ((api.b2.TvDialogDnsServersListViewModel) self).newCustomDnsServer;
                    o2 = api.b2.TvDialogDnsServersListViewModel$c.$allocate();
                    o4 = o2;
                    o7 = o1;
                    ((api.b2.TvDialogDnsServersListViewModel$c) o4).$init(o5, o6, o7, o8, o9, o10);
                    ((api.y4.OptionalHolder) o0).d(o2);
                    i0 = 0;
                    o0 = null;
                    ((api.b2.TvDialogDnsServersListViewModel) self).newCustomDnsServer = o0;
                    o0 = ((api.b2.TvDialogDnsServersListViewModel) self).configurationLiveData;
                    o1 = ((api.b2.TvDialogDnsServersListViewModel) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
            }
        }
    }

    /** g(LL2/a;LL2/b;)Z */
    public static int g(Object self, Object provider, Object selectedServer) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    provider = ((api.L2.DnsProvider) provider).getServers();
                    i0 = (provider instanceof api.java.util.Collection ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.Collection) provider).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    provider = ((api.java.lang.Iterable) provider).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) provider).hasNext();
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) provider).next();
                    o0 = bridge.Runtime.cast(o0, api.L2.FeaturedDnsServer.class);
                    if (selectedServer == null) { block = 4; continue; }
                case 6:
                    i0 = ((api.L2.DnsServer) o0).getId();
                    i2 = ((api.L2.DnsServer) selectedServer).getId();
                    if (i0 != i2) { block = 4; continue; }
                case 7:
                    i1 = 1;
                case 8:
                    return i1;
            }
        }
    }

    /** h()Lc4/h; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.TvDialogDnsServersListViewModel) self).configurationLiveData;
        return o0;
    }

    /** i(Lb2/h$b;)V */
    public static void i(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.TvDialogDnsServersListViewModel) self).singleThread;
        o1 = api.b2.TvDialogDnsServersListViewModel$f.$allocate();
        ((api.b2.TvDialogDnsServersListViewModel$f) o1).$init(self, event);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.TvDialogDnsServersListViewModel) self).singleThread;
        o1 = api.b2.TvDialogDnsServersListViewModel$g.$allocate();
        ((api.b2.TvDialogDnsServersListViewModel$g) o1).$init(self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** l(LL2/a;)V */
    public static void l(Object self, Object provider) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "provider";
        api.kotlin.jvm.internal.Intrinsics.f(provider, o0);
        o0 = ((api.b2.TvDialogDnsServersListViewModel) self).singleThread;
        o1 = api.b2.TvDialogDnsServersListViewModel$h.$allocate();
        ((api.b2.TvDialogDnsServersListViewModel$h) o1).$init(provider, self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** m(LL2/b;)V */
    public static void m(Object self, Object server) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "server";
        api.kotlin.jvm.internal.Intrinsics.f(server, o0);
        o0 = ((api.b2.TvDialogDnsServersListViewModel) self).singleThread;
        o1 = api.b2.TvDialogDnsServersListViewModel$i.$allocate();
        ((api.b2.TvDialogDnsServersListViewModel$i) o1).$init(self, server);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.TvDialogDnsServersListViewModel) self).singleThread;
        o1 = api.b2.TvDialogDnsServersListViewModel$j.$allocate();
        ((api.b2.TvDialogDnsServersListViewModel$j) o1).$init(self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.b2.TvDialogDnsServersListViewModel) self).bus;
        o1 = ((api.b2.TvDialogDnsServersListViewModel) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.p2.Bus$a.b(o0, o1, i4, i2, o3);
        return;
    }
}
