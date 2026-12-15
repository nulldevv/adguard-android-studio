package lowered.I2;

/** DnsFilterDetailsViewModel.kt (I2.t) */
public final class DnsFilterDetailsViewModel {
    /** Ly/c; */
    public Object dnsFilteringManager;
    /** Lp0/a; */
    public Object localizationManager;
    /** LY0/c; */
    public Object protectionSettingsManager;
    /** Lw3/f; */
    public Object privateDnsConflictManager;
    /** LI0/d; */
    public Object outboundProxyManager;
    /** Lm3/e; */
    public Object bus;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** LC5/b; */
    public Object configurationHolder;
    /** Lm3/L; */
    public Object singleThread;
    /** Ljava/lang/Integer; */
    public Object filterId;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <init>(Ly/c;Lp0/a;LY0/c;Lw3/f;LI0/d;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object dnsFilteringManager, Object localizationManager, Object protectionSettingsManager, Object privateDnsConflictManager, Object outboundProxyManager, Object bus, Object threading) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0, iA3 = 0, iA4 = 0, iA5 = 0, iA6 = 0;
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(dnsFilteringManager, o0);
        o0 = "localizationManager";
        api.kotlin.jvm.internal.Intrinsics.g(localizationManager, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(protectionSettingsManager, o0);
        o0 = "privateDnsConflictManager";
        api.kotlin.jvm.internal.Intrinsics.g(privateDnsConflictManager, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.Intrinsics.g(outboundProxyManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.I2.DnsFilterDetailsViewModel) self).dnsFilteringManager = dnsFilteringManager;
        ((api.I2.DnsFilterDetailsViewModel) self).localizationManager = localizationManager;
        ((api.I2.DnsFilterDetailsViewModel) self).protectionSettingsManager = protectionSettingsManager;
        ((api.I2.DnsFilterDetailsViewModel) self).privateDnsConflictManager = privateDnsConflictManager;
        ((api.I2.DnsFilterDetailsViewModel) self).outboundProxyManager = outboundProxyManager;
        ((api.I2.DnsFilterDetailsViewModel) self).bus = bus;
        dnsFilteringManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) dnsFilteringManager).$init();
        ((api.I2.DnsFilterDetailsViewModel) self).configurationLiveData = dnsFilteringManager;
        dnsFilteringManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        localizationManager = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) dnsFilteringManager).$init(localizationManager, iA3, localizationManager);
        ((api.I2.DnsFilterDetailsViewModel) self).configurationHolder = dnsFilteringManager;
        dnsFilteringManager = "dns-filter-details-view-model";
        dnsFilteringManager = ((api.m3.Threading) threading).b(dnsFilteringManager);
        ((api.I2.DnsFilterDetailsViewModel) self).singleThread = dnsFilteringManager;
        dnsFilteringManager = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) dnsFilteringManager).$init();
        ((api.I2.DnsFilterDetailsViewModel) self).subscriptions = dnsFilteringManager;
        threading = api.I2.DnsFilterDetailsViewModel$a.$allocate();
        ((api.I2.DnsFilterDetailsViewModel$a) threading).$init(self);
        localizationManager = api.w3.PrivateDnsConflict$e.class;
        protectionSettingsManager = api.kotlin.jvm.internal.Reflection.b(localizationManager);
        iA4 = 0;
        privateDnsConflictManager = null;
        iA5 = 0;
        outboundProxyManager = null;
        i0 = 1;
        localizationManager = bus;
        iA6 = i0;
        localizationManager = ((api.m3.Bus$e) localizationManager).b(protectionSettingsManager, iA4, iA5, iA6, threading);
        ((api.java.util.ArrayList) dnsFilteringManager).add(localizationManager);
        return;
    }

    /** a(LI2/t;)Ly/c; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.I2.DnsFilterDetailsViewModel) arg1).dnsFilteringManager;
        return arg1;
    }

    /** b(LI2/t;)Ljava/lang/Integer; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.I2.DnsFilterDetailsViewModel) arg1).filterId;
        return arg1;
    }

    /** c(LI2/t;)LI0/d; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.DnsFilterDetailsViewModel) arg1).outboundProxyManager;
        return arg1;
    }

    /** d(LI2/t;Lw3/e;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.I2.DnsFilterDetailsViewModel) arg1).k(arg2);
        return;
    }

    /** e(LI2/t;ILw3/c;)V */
    public static void e(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.I2.DnsFilterDetailsViewModel) arg1).n(arg2, arg3);
        return;
    }

    /** f(LI2/t;Ljava/lang/Integer;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.I2.DnsFilterDetailsViewModel) arg1).filterId = arg2;
        return;
    }

    /** o(LI2/t;ILw3/c;ILjava/lang/Object;)V */
    public static void o(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    ((api.I2.DnsFilterDetailsViewModel) arg1).n(arg2, arg3);
                    return;
            }
        }
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.DnsFilterDetailsViewModel) self).singleThread;
        o1 = api.I2.DnsFilterDetailsViewModel$c.$allocate();
        ((api.I2.DnsFilterDetailsViewModel$c) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** h()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.DnsFilterDetailsViewModel) self).configurationLiveData;
        return o0;
    }

    /** i(Lp1/a;)Ljava/lang/String; */
    public static Object i(Object self, Object filter) throws Throwable {
        Object o0 = null;
        o0 = "filter";
        api.kotlin.jvm.internal.Intrinsics.g(filter, o0);
        filter = ((api.p1.Filter) filter).getDescription();
        return filter;
    }

    /** j(Lp1/a;)Ljava/lang/String; */
    public static Object j(Object self, Object filter) throws Throwable {
        Object o0 = null;
        o0 = "filter";
        api.kotlin.jvm.internal.Intrinsics.g(filter, o0);
        filter = ((api.p1.Filter) filter).getName();
        return filter;
    }

    /** k(Lw3/e;)V */
    public static void k(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.DnsFilterDetailsViewModel) self).singleThread;
        o1 = api.I2.DnsFilterDetailsViewModel$d.$allocate();
        ((api.I2.DnsFilterDetailsViewModel$d) o1).$init(self, event);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.DnsFilterDetailsViewModel) self).configurationHolder;
        ((api.C5.OptionalHolder) o0).d();
        o0 = ((api.I2.DnsFilterDetailsViewModel) self).configurationLiveData;
        o1 = ((api.I2.DnsFilterDetailsViewModel) self).configurationHolder;
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }

    /** m(I)V */
    public static void m(Object self, int filterId) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.DnsFilterDetailsViewModel) self).singleThread;
        o1 = api.I2.DnsFilterDetailsViewModel$e.$allocate();
        ((api.I2.DnsFilterDetailsViewModel$e) o1).$init(self, filterId);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** n(ILw3/c;)V */
    public static void n(Object self, int filterId, Object privateDnsConflict) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i11 = 0, i12 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = filterId;
                    o2 = ((api.I2.DnsFilterDetailsViewModel) o0).dnsFilteringManager;
                    o8 = ((api.y.DnsFilteringManager) o2).L3(i1);
                    if (o8 != null) { block = 2; continue; }
                case 1:
                    ((api.I2.DnsFilterDetailsViewModel) self).l();
                    return;
                case 2:
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (privateDnsConflict != null) { block = 4; continue; }
                case 3:
                    o4 = ((api.I2.DnsFilterDetailsViewModel) o0).privateDnsConflictManager;
                    i5 = 0;
                    o5 = null;
                    o4 = api.w3.PrivateDnsConflictManager$a.a(o4, i2, i3, o5);
                    block = 5; continue;
                case 4:
                    o4 = privateDnsConflict;
                case 5:
                    i5 = (o4 instanceof api.w3.PrivateDnsConflict$c ? 1 : 0);
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    i7 = i2;
                    block = 9; continue;
                case 7:
                    i4 = (o4 instanceof api.w3.PrivateDnsConflict$b ? 1 : 0);
                    if (i4 == 0) { block = 34; continue; }
                case 8:
                    i7 = i3;
                case 9:
                    o4 = ((api.I2.DnsFilterDetailsViewModel) o0).outboundProxyManager;
                    o13 = ((api.I0.OutboundProxyManager) o4).h5();
                    if (o13 == null) { block = 14; continue; }
                case 10:
                    o4 = ((api.I0.OutboundProxy) o13).getSettings();
                    if (o4 == null) { block = 14; continue; }
                case 11:
                    i4 = ((api.I0.OutboundProxy$a) o4).getFakeDnsEnabled();
                    if (i4 != i3) { block = 14; continue; }
                case 12:
                    o4 = ((api.I2.DnsFilterDetailsViewModel) o0).outboundProxyManager;
                    i4 = ((api.I0.OutboundProxyManager) o4).f0();
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    i12 = i3;
                    block = 15; continue;
                case 14:
                    i12 = i2;
                case 15:
                    o4 = ((api.I2.DnsFilterDetailsViewModel) o0).protectionSettingsManager;
                    o4 = ((api.Y0.ProtectionSettingsManager) o4).w3();
                    o5 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (o4 != o5) { block = 17; continue; }
                case 16:
                    i6 = i3;
                    block = 18; continue;
                case 17:
                    i6 = i2;
                case 18:
                    o4 = ((api.I2.DnsFilterDetailsViewModel) o0).dnsFilteringManager;
                    i5 = ((api.y.DnsFilteringManager) o4).d2();
                    o4 = ((api.I2.DnsFilterDetailsViewModel) o0).dnsFilteringManager;
                    i4 = ((api.y.DnsFilteringManager) o4).i3();
                    o9 = ((api.o1.DnsFilterWithMeta) o8).c();
                    i9 = ((api.o1.DnsFilterMeta) o9).a();
                    o10 = ((api.I2.DnsFilterDetailsViewModel) o0).dnsFilteringManager;
                    o1 = ((api.y.DnsFilteringManager) o10).t0(i1);
                    o10 = ((api.o1.DnsFilterWithMeta) o8).a();
                    o10 = ((api.p1.Filter) o10).getTags();
                    o11 = api.f7.L.c();
                    o10 = ((api.java.lang.Iterable) o10).iterator();
                case 19:
                    i14 = ((api.java.util.Iterator) o10).hasNext();
                    if (i14 == 0) { block = 25; continue; }
                case 20:
                    o14 = ((api.java.util.Iterator) o10).next();
                    if (o14 != null) { block = 22; continue; }
                case 21:
                    block = 19; continue;
                case 22:
                    o15 = o14;
                    o15 = bridge.Runtime.cast(o15, api.p1.FilterTag.class);
                    o2 = ((api.I2.DnsFilterDetailsViewModel) o0).localizationManager;
                    i15 = ((api.p1.FilterTag) o15).a();
                    o2 = ((api.p0.LocalizationManager) o2).W2(i15);
                    if (o2 != null) { block = 24; continue; }
                case 23:
                    i2 = 0;
                    o2 = null;
                    block = 19; continue;
                case 24:
                    ((api.java.util.Map) o11).put(o14, o2);
                    block = 23; continue;
                case 25:
                    o10 = api.f7.L.b(o11);
                    o2 = ((api.I2.DnsFilterDetailsViewModel) o0).dnsFilteringManager;
                    o11 = ((api.o1.DnsFilterWithMeta) o8).a();
                    i11 = ((api.y.DnsFilteringManager) o2).S7(o11);
                    if (i12 != 0) { block = 32; continue; }
                case 26:
                    if (i6 != 0) { block = 32; continue; }
                case 27:
                    if (i7 != 0) { block = 32; continue; }
                case 28:
                    if (i5 == 0) { block = 32; continue; }
                case 29:
                    if (i4 == 0) { block = 32; continue; }
                case 30:
                    if (i9 == 0) { block = 32; continue; }
                case 31:
                    i2 = i3;
                    block = 33; continue;
                case 32:
                    i2 = 0;
                    o2 = null;
                case 33:
                    o14 = api.X4.ViewColorStrategyExtensions.j(i2);
                    o2 = api.I2.DnsFilterDetailsViewModel$b.$allocate();
                    o3 = o2;
                    o9 = o1;
                    ((api.I2.DnsFilterDetailsViewModel$b) o3).$init(i4, i5, i6, i7, o8, o9, o10, i11, i12, o13, o14);
                    o1 = ((api.I2.DnsFilterDetailsViewModel) o0).configurationHolder;
                    ((api.C5.OptionalHolder) o1).e(o2);
                    o1 = ((api.I2.DnsFilterDetailsViewModel) o0).configurationLiveData;
                    o2 = ((api.I2.DnsFilterDetailsViewModel) o0).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
                case 34:
                    o1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o1).$init();
                    throw (Throwable) o1;
            }
        }
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.I2.DnsFilterDetailsViewModel) self).bus;
        o1 = ((api.I2.DnsFilterDetailsViewModel) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** p(Lo1/b;)V */
    public static void p(Object self, Object filterWithMeta) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterWithMeta";
        api.kotlin.jvm.internal.Intrinsics.g(filterWithMeta, o0);
        o0 = ((api.I2.DnsFilterDetailsViewModel) self).singleThread;
        o1 = api.I2.DnsFilterDetailsViewModel$f.$allocate();
        ((api.I2.DnsFilterDetailsViewModel$f) o1).$init(self, filterWithMeta);
        filterWithMeta = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) filterWithMeta).c();
        return;
    }

    /** q()V */
    public static void q(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.DnsFilterDetailsViewModel) self).singleThread;
        o1 = api.I2.DnsFilterDetailsViewModel$g.$allocate();
        ((api.I2.DnsFilterDetailsViewModel$g) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** r()V */
    public static void r(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.DnsFilterDetailsViewModel) self).singleThread;
        o1 = api.I2.DnsFilterDetailsViewModel$h.$allocate();
        ((api.I2.DnsFilterDetailsViewModel$h) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** s(Lo1/b;Z)V */
    public static void s(Object self, Object filterWithMeta, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterWithMeta";
        api.kotlin.jvm.internal.Intrinsics.g(filterWithMeta, o0);
        o0 = ((api.I2.DnsFilterDetailsViewModel) self).singleThread;
        o1 = api.I2.DnsFilterDetailsViewModel$i.$allocate();
        ((api.I2.DnsFilterDetailsViewModel$i) o1).$init(self, filterWithMeta, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
