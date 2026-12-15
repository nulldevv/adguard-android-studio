package lowered.L2;

/** DnsFilterViewModel.kt (L2.c) */
public final class DnsFilterViewModel {
    /** Ly/c; */
    public Object dnsFilteringManager;
    /** LY0/c; */
    public Object protectionSettingsManager;
    /** Lw3/f; */
    public Object privateDnsConflictManager;
    /** LI0/d; */
    public Object outboundProxyManager;
    /** Lm3/e; */
    public Object bus;
    /** Ll4/c; */
    public Object fsAdapter;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** LC5/b; */
    public Object configurationHolder;
    /** Lm3/L; */
    public Object singleThread;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <init>(Ly/c;LY0/c;Lw3/f;LI0/d;Lm3/e;Ll4/c;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object dnsFilteringManager, Object protectionSettingsManager, Object privateDnsConflictManager, Object outboundProxyManager, Object bus, Object fsAdapter, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0, iA4 = 0, iA5 = 0, iA6 = 0, iA8 = 0;
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(dnsFilteringManager, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(protectionSettingsManager, o0);
        o0 = "privateDnsConflictManager";
        api.kotlin.jvm.internal.Intrinsics.g(privateDnsConflictManager, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.Intrinsics.g(outboundProxyManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(fsAdapter, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.M5.TelemetryViewModel) self).$init(eventsManager);
        ((api.L2.DnsFilterViewModel) self).dnsFilteringManager = dnsFilteringManager;
        ((api.L2.DnsFilterViewModel) self).protectionSettingsManager = protectionSettingsManager;
        ((api.L2.DnsFilterViewModel) self).privateDnsConflictManager = privateDnsConflictManager;
        ((api.L2.DnsFilterViewModel) self).outboundProxyManager = outboundProxyManager;
        ((api.L2.DnsFilterViewModel) self).bus = bus;
        ((api.L2.DnsFilterViewModel) self).fsAdapter = fsAdapter;
        dnsFilteringManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) dnsFilteringManager).$init();
        ((api.L2.DnsFilterViewModel) self).configurationLiveData = dnsFilteringManager;
        dnsFilteringManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        protectionSettingsManager = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) dnsFilteringManager).$init(protectionSettingsManager, iA3, protectionSettingsManager);
        ((api.L2.DnsFilterViewModel) self).configurationHolder = dnsFilteringManager;
        dnsFilteringManager = "dns-filters-view-model";
        dnsFilteringManager = ((api.m3.Threading) threading).b(dnsFilteringManager);
        ((api.L2.DnsFilterViewModel) self).singleThread = dnsFilteringManager;
        dnsFilteringManager = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) dnsFilteringManager).$init();
        ((api.L2.DnsFilterViewModel) self).subscriptions = dnsFilteringManager;
        eventsManager = api.L2.DnsFilterViewModel$a.$allocate();
        ((api.L2.DnsFilterViewModel$a) eventsManager).$init(self);
        protectionSettingsManager = api.w3.PrivateDnsConflict$e.class;
        privateDnsConflictManager = api.kotlin.jvm.internal.Reflection.b(protectionSettingsManager);
        iA4 = 0;
        outboundProxyManager = null;
        iA6 = 0;
        fsAdapter = null;
        iA8 = 1;
        protectionSettingsManager = bus;
        iA5 = iA6;
        iA6 = iA8;
        protectionSettingsManager = ((api.m3.Bus$e) protectionSettingsManager).b(privateDnsConflictManager, iA4, iA5, iA6, eventsManager);
        ((api.java.util.ArrayList) dnsFilteringManager).add(protectionSettingsManager);
        return;
    }

    /** c(LL2/c;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.L2.DnsFilterViewModel) arg1).j(arg2);
        return arg1;
    }

    /** d(LL2/c;)Ly/c; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.L2.DnsFilterViewModel) arg1).dnsFilteringManager;
        return arg1;
    }

    /** e(LL2/c;)LI0/d; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.L2.DnsFilterViewModel) arg1).outboundProxyManager;
        return arg1;
    }

    /** f(LL2/c;Lw3/e;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.L2.DnsFilterViewModel) arg1).p(arg2);
        return;
    }

    /** g(LL2/c;Lw3/c;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        ((api.L2.DnsFilterViewModel) arg1).r(arg2);
        return;
    }

    /** j(Ljava/lang/String;)Ljava/lang/String; */
    public static Object j(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L2.DnsFilterViewModel) self).n();
                    o1 = ((api.L2.DnsFilterViewModel) self).fsAdapter;
                    o2 = ((api.L2.DnsFilterViewModel) self).n();
                    o1 = ((api.l4.FileSystemAdapter) o1).k(o2);
                    url = api.android.net.Uri.parse(url);
                    o2 = ((api.L2.DnsFilterViewModel) self).fsAdapter;
                    url = ((api.l4.FileSystemAdapter) o2).c(url);
                    i2 = 0;
                    o2 = null;
                    if (url == null) { block = 12; continue; }
                case 1:
                    try {
                        o3 = api.N8.Charsets.b;
                        o4 = api.java.io.InputStreamReader.$allocate();
                        ((api.java.io.InputStreamReader) o4).$init(url, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o3 = api.q7.ReadWrite$o.f(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        api.q7.Closeable.a(o4, o2);
                        o4 = ((api.L2.DnsFilterViewModel) self).fsAdapter;
                        ((api.l4.FileSystemAdapter) o4).j(o1, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    api.q7.Closeable.a(url, o2);
                    block = 12; continue;
                case 5:
                    o0 = caughtError;
                    block = 10; continue;
                case 6:
                    o0 = caughtError;
                case 7:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    o1 = caughtError;
                case 9:
                    try {
                        api.q7.Closeable.a(o4, o0);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    o1 = caughtError;
                    api.q7.Closeable.a(url, o0);
                    throw (Throwable) o1;
                case 12:
                    iA1 = 0;
                    url = null;
                    i1 = 2;
                    o3 = "://";
                    iA1 = api.N8.o.P(o0, o3, iA1, i1, o2);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    url = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) url).$init();
                    o1 = "file://";
                    ((api.java.lang.StringBuilder) url).append(o1);
                    ((api.java.lang.StringBuilder) url).append(o0);
                    o0 = ((api.java.lang.StringBuilder) url).$toString();
                case 15:
                    return o0;
            }
        }
    }

    /** n()Ljava/lang/String; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsFilterViewModel) self).fsAdapter;
        o0 = ((api.l4.FileSystemAdapter) o0).b();
        o0 = ((api.l4.Url) o0).a();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = "/temp_dns_filter";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        return o0;
    }

    /** p(Lw3/e;)V */
    public static void p(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsFilterViewModel) self).singleThread;
        o1 = api.L2.DnsFilterViewModel$g.$allocate();
        ((api.L2.DnsFilterViewModel$g) o1).$init(self, event);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** r(Lw3/c;)V */
    public static void r(Object self, Object privateDnsConflict) throws Throwable {
        Object o0 = null, o2 = null, o6 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (privateDnsConflict != null) { block = 2; continue; }
                case 1:
                    privateDnsConflict = ((api.L2.DnsFilterViewModel) self).privateDnsConflictManager;
                    i2 = 0;
                    o2 = null;
                    privateDnsConflict = api.w3.PrivateDnsConflictManager$a.a(privateDnsConflict, i0, i1, o2);
                case 2:
                    i2 = (privateDnsConflict instanceof api.w3.PrivateDnsConflict$c ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i5 = i0;
                    block = 6; continue;
                case 4:
                    iA1 = (privateDnsConflict instanceof api.w3.PrivateDnsConflict$b ? 1 : 0);
                    if (iA1 == 0) { block = 22; continue; }
                case 5:
                    i5 = i1;
                case 6:
                    privateDnsConflict = ((api.L2.DnsFilterViewModel) self).outboundProxyManager;
                    o10 = ((api.I0.OutboundProxyManager) privateDnsConflict).h5();
                    if (o10 == null) { block = 11; continue; }
                case 7:
                    privateDnsConflict = ((api.I0.OutboundProxy) o10).getSettings();
                    if (privateDnsConflict == null) { block = 11; continue; }
                case 8:
                    iA1 = ((api.I0.OutboundProxy$a) privateDnsConflict).getFakeDnsEnabled();
                    if (iA1 != i1) { block = 11; continue; }
                case 9:
                    privateDnsConflict = ((api.L2.DnsFilterViewModel) self).outboundProxyManager;
                    iA1 = ((api.I0.OutboundProxyManager) privateDnsConflict).f0();
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    i9 = i1;
                    block = 12; continue;
                case 11:
                    i9 = i0;
                case 12:
                    privateDnsConflict = ((api.L2.DnsFilterViewModel) self).protectionSettingsManager;
                    privateDnsConflict = ((api.Y0.ProtectionSettingsManager) privateDnsConflict).w3();
                    o2 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (privateDnsConflict != o2) { block = 14; continue; }
                case 13:
                    i4 = i1;
                    block = 15; continue;
                case 14:
                    i4 = i0;
                case 15:
                    privateDnsConflict = ((api.L2.DnsFilterViewModel) self).dnsFilteringManager;
                    i3 = ((api.y.DnsFilteringManager) privateDnsConflict).d2();
                    privateDnsConflict = ((api.L2.DnsFilterViewModel) self).dnsFilteringManager;
                    i7 = ((api.y.DnsFilteringManager) privateDnsConflict).i3();
                    privateDnsConflict = api.L2.DnsFilterViewModel$b.$allocate();
                    o2 = ((api.L2.DnsFilterViewModel) self).dnsFilteringManager;
                    o6 = ((api.y.DnsFilteringManager) o2).V5();
                    o2 = ((api.L2.DnsFilterViewModel) self).dnsFilteringManager;
                    i8 = ((api.y.DnsFilteringManager) o2).d();
                    if (i9 != 0) { block = 21; continue; }
                case 16:
                    if (i4 != 0) { block = 21; continue; }
                case 17:
                    if (i5 != 0) { block = 21; continue; }
                case 18:
                    if (i3 == 0) { block = 21; continue; }
                case 19:
                    if (i7 == 0) { block = 21; continue; }
                case 20:
                    i0 = i1;
                case 21:
                    o11 = api.X4.ViewColorStrategyExtensions.j(i0);
                    o2 = privateDnsConflict;
                    ((api.L2.DnsFilterViewModel$b) o2).$init(i3, i4, i5, o6, i7, i8, i9, o10, o11);
                    o0 = ((api.L2.DnsFilterViewModel) self).configurationHolder;
                    ((api.C5.OptionalHolder) o0).e(privateDnsConflict);
                    privateDnsConflict = ((api.L2.DnsFilterViewModel) self).configurationLiveData;
                    o0 = ((api.L2.DnsFilterViewModel) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) privateDnsConflict).postValue(o0);
                    return;
                case 22:
                    privateDnsConflict = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) privateDnsConflict).$init();
                    throw (Throwable) privateDnsConflict;
            }
        }
    }

    /** s(LL2/c;Lw3/c;ILjava/lang/Object;)V */
    public static void s(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                case 2:
                    ((api.L2.DnsFilterViewModel) arg1).r(arg2);
                    return;
            }
        }
    }

    /** h(Ly/b;)Z */
    public static int h(Object self, Object filterInfo) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "filterInfo";
        api.kotlin.jvm.internal.Intrinsics.g(filterInfo, o0);
        o0 = ((api.L2.DnsFilterViewModel) self).singleThread;
        o1 = api.L2.DnsFilterViewModel$c.$allocate();
        ((api.L2.DnsFilterViewModel$c) o1).$init(self, filterInfo);
        filterInfo = api.m3.WorkExecutor$Q.a(o0, o1);
        filterInfo = ((api.m3.Future) filterInfo).c();
        filterInfo = bridge.Runtime.cast(filterInfo, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) filterInfo).booleanValue();
        return iA1;
    }

    /** i(Lo1/b;ILjava/lang/String;)V */
    public static void i(Object self, Object filter, int index, Object filterBody) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filter";
        api.kotlin.jvm.internal.Intrinsics.g(filter, o0);
        o0 = "filterBody";
        api.kotlin.jvm.internal.Intrinsics.g(filterBody, o0);
        o0 = ((api.L2.DnsFilterViewModel) self).singleThread;
        o1 = api.L2.DnsFilterViewModel$d.$allocate();
        ((api.L2.DnsFilterViewModel$d) o1).$init(self, filter, index, filterBody);
        filter = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) filter).c();
        return;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsFilterViewModel) self).singleThread;
        o1 = api.L2.DnsFilterViewModel$e.$allocate();
        ((api.L2.DnsFilterViewModel$e) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** l()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L2.DnsFilterViewModel) self).configurationLiveData;
        return o0;
    }

    /** m(Lp1/a;)Ljava/lang/String; */
    public static Object m(Object self, Object filter) throws Throwable {
        Object o0 = null;
        o0 = "filter";
        api.kotlin.jvm.internal.Intrinsics.g(filter, o0);
        filter = ((api.p1.Filter) filter).getName();
        return filter;
    }

    /** o(Lp1/a;)Z */
    public static int o(Object self, Object filter) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "filter";
        api.kotlin.jvm.internal.Intrinsics.g(filter, o0);
        o0 = ((api.L2.DnsFilterViewModel) self).singleThread;
        o1 = api.L2.DnsFilterViewModel$f.$allocate();
        ((api.L2.DnsFilterViewModel$f) o1).$init(self, filter);
        filter = api.m3.WorkExecutor$Q.a(o0, o1);
        filter = ((api.m3.Future) filter).c();
        filter = bridge.Runtime.cast(filter, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) filter).booleanValue();
        return iA1;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.M5.ViewModel) self).onCleared();
        o0 = ((api.L2.DnsFilterViewModel) self).bus;
        o1 = ((api.L2.DnsFilterViewModel) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        o0 = ((api.L2.DnsFilterViewModel) self).fsAdapter;
        o1 = ((api.L2.DnsFilterViewModel) self).n();
        o1 = api.android.net.Uri.parse(o1);
        ((api.l4.FileSystemAdapter) o0).l(o1);
        return;
    }

    /** q()V */
    public static void q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsFilterViewModel) self).singleThread;
        o1 = api.L2.DnsFilterViewModel$h.$allocate();
        ((api.L2.DnsFilterViewModel$h) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** t(Ljava/lang/String;)V */
    public static void t(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = ((api.L2.DnsFilterViewModel) self).singleThread;
        o1 = api.L2.DnsFilterViewModel$i.$allocate();
        ((api.L2.DnsFilterViewModel$i) o1).$init(url, self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** u(Lo1/b;)LD/c; */
    public static Object u(Object self, Object filterWithMeta) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterWithMeta";
        api.kotlin.jvm.internal.Intrinsics.g(filterWithMeta, o0);
        o0 = ((api.L2.DnsFilterViewModel) self).singleThread;
        o1 = api.L2.DnsFilterViewModel$j.$allocate();
        ((api.L2.DnsFilterViewModel$j) o1).$init(self, filterWithMeta);
        filterWithMeta = api.m3.WorkExecutor$Q.a(o0, o1);
        filterWithMeta = ((api.m3.Future) filterWithMeta).c();
        filterWithMeta = bridge.Runtime.cast(filterWithMeta, api.D.FilterRemovalResult.class);
        return filterWithMeta;
    }

    /** v(Z)V */
    public static void v(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsFilterViewModel) self).singleThread;
        o1 = api.L2.DnsFilterViewModel$k.$allocate();
        ((api.L2.DnsFilterViewModel$k) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsFilterViewModel) self).singleThread;
        o1 = api.L2.DnsFilterViewModel$l.$allocate();
        ((api.L2.DnsFilterViewModel$l) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** x(Lo1/b;Z)V */
    public static void x(Object self, Object filter, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filter";
        api.kotlin.jvm.internal.Intrinsics.g(filter, o0);
        o0 = ((api.L2.DnsFilterViewModel) self).singleThread;
        o1 = api.L2.DnsFilterViewModel$m.$allocate();
        ((api.L2.DnsFilterViewModel$m) o1).$init(self, filter, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** y(Z)V */
    public static void y(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsFilterViewModel) self).singleThread;
        o1 = api.L2.DnsFilterViewModel$n.$allocate();
        ((api.L2.DnsFilterViewModel$n) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
