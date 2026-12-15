package lowered.L2;

/** DnsProviderDetailsViewModel.kt (L2.e) */
public final class DnsProviderDetailsViewModel {
    /** Ly/c; */
    public Object dnsFilteringManager;
    /** LH3/d; */
    public Object dnsServersManager;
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
    public Object providerId;
    /** Ljava/util/List; */
    public Object adGuardDnsProvidersIds;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <init>(Ly/c;LH3/d;LY0/c;Lw3/f;LI0/d;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object dnsFilteringManager, Object dnsServersManager, Object protectionSettingsManager, Object privateDnsConflictManager, Object outboundProxyManager, Object bus, Object threading) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0, iA3 = 0, iA4 = 0, iA5 = 0, iA6 = 0;
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(dnsFilteringManager, o0);
        o0 = "dnsServersManager";
        api.kotlin.jvm.internal.Intrinsics.g(dnsServersManager, o0);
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
        ((api.L2.DnsProviderDetailsViewModel) self).dnsFilteringManager = dnsFilteringManager;
        ((api.L2.DnsProviderDetailsViewModel) self).dnsServersManager = dnsServersManager;
        ((api.L2.DnsProviderDetailsViewModel) self).protectionSettingsManager = protectionSettingsManager;
        ((api.L2.DnsProviderDetailsViewModel) self).privateDnsConflictManager = privateDnsConflictManager;
        ((api.L2.DnsProviderDetailsViewModel) self).outboundProxyManager = outboundProxyManager;
        ((api.L2.DnsProviderDetailsViewModel) self).bus = bus;
        dnsFilteringManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) dnsFilteringManager).$init();
        ((api.L2.DnsProviderDetailsViewModel) self).configurationLiveData = dnsFilteringManager;
        dnsFilteringManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        dnsServersManager = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) dnsFilteringManager).$init(dnsServersManager, iA3, dnsServersManager);
        ((api.L2.DnsProviderDetailsViewModel) self).configurationHolder = dnsFilteringManager;
        dnsFilteringManager = "dns-provider-details-view-model";
        dnsFilteringManager = ((api.m3.Threading) threading).b(dnsFilteringManager);
        ((api.L2.DnsProviderDetailsViewModel) self).singleThread = dnsFilteringManager;
        iA1 = 10001;
        dnsFilteringManager = api.java.lang.Integer.valueOf(iA1);
        iA2 = 10005;
        dnsServersManager = api.java.lang.Integer.valueOf(iA2);
        iA3 = 10028;
        protectionSettingsManager = api.java.lang.Integer.valueOf(iA3);
        dnsFilteringManager = new api.java.lang.Integer[] {(api.java.lang.Integer) dnsFilteringManager, (api.java.lang.Integer) dnsServersManager, (api.java.lang.Integer) protectionSettingsManager};
        dnsFilteringManager = api.f7.q.p(dnsFilteringManager);
        ((api.L2.DnsProviderDetailsViewModel) self).adGuardDnsProvidersIds = dnsFilteringManager;
        dnsFilteringManager = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) dnsFilteringManager).$init();
        ((api.L2.DnsProviderDetailsViewModel) self).subscriptions = dnsFilteringManager;
        threading = api.L2.DnsProviderDetailsViewModel$a.$allocate();
        ((api.L2.DnsProviderDetailsViewModel$a) threading).$init(self);
        dnsServersManager = api.w3.PrivateDnsConflict$e.class;
        protectionSettingsManager = api.kotlin.jvm.internal.Reflection.b(dnsServersManager);
        iA4 = 0;
        privateDnsConflictManager = null;
        iA5 = 0;
        outboundProxyManager = null;
        i0 = 1;
        dnsServersManager = bus;
        iA6 = i0;
        dnsServersManager = ((api.m3.Bus$e) dnsServersManager).b(protectionSettingsManager, iA4, iA5, iA6, threading);
        ((api.java.util.ArrayList) dnsFilteringManager).add(dnsServersManager);
        return;
    }

    /** a(LL2/e;)Ly/c; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.L2.DnsProviderDetailsViewModel) arg1).dnsFilteringManager;
        return arg1;
    }

    /** b(LL2/e;)LI0/d; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.L2.DnsProviderDetailsViewModel) arg1).outboundProxyManager;
        return arg1;
    }

    /** c(LL2/e;)Ljava/lang/Integer; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.L2.DnsProviderDetailsViewModel) arg1).providerId;
        return arg1;
    }

    /** d(LL2/e;Lw3/e;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.L2.DnsProviderDetailsViewModel) arg1).j(arg2);
        return;
    }

    /** e(LL2/e;ILw3/c;)V */
    public static void e(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.L2.DnsProviderDetailsViewModel) arg1).l(arg2, arg3);
        return;
    }

    /** f(LL2/e;Ljava/lang/Integer;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.L2.DnsProviderDetailsViewModel) arg1).providerId = arg2;
        return;
    }

    /** j(Lw3/e;)V */
    public static void j(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsProviderDetailsViewModel) self).singleThread;
        o1 = api.L2.DnsProviderDetailsViewModel$d.$allocate();
        ((api.L2.DnsProviderDetailsViewModel$d) o1).$init(self, event);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsProviderDetailsViewModel) self).configurationHolder;
        ((api.C5.OptionalHolder) o0).d();
        o0 = ((api.L2.DnsProviderDetailsViewModel) self).configurationLiveData;
        o1 = ((api.L2.DnsProviderDetailsViewModel) self).configurationHolder;
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }

    /** l(ILw3/c;)V */
    public static void l(Object self, int providerId, Object privateDnsConflict) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o11 = null, o12 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (privateDnsConflict != null) { block = 2; continue; }
                case 1:
                    privateDnsConflict = ((api.L2.DnsProviderDetailsViewModel) self).privateDnsConflictManager;
                    i2 = 0;
                    o2 = null;
                    privateDnsConflict = api.w3.PrivateDnsConflictManager$a.a(privateDnsConflict, i1, i0, o2);
                case 2:
                    i2 = (privateDnsConflict instanceof api.w3.PrivateDnsConflict$c ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i9 = i1;
                    block = 6; continue;
                case 4:
                    iA2 = (privateDnsConflict instanceof api.w3.PrivateDnsConflict$b ? 1 : 0);
                    if (iA2 == 0) { block = 35; continue; }
                case 5:
                    i9 = i0;
                case 6:
                    privateDnsConflict = ((api.L2.DnsProviderDetailsViewModel) self).dnsFilteringManager;
                    o3 = ((api.y.DnsFilteringManager) privateDnsConflict).q4(providerId);
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    ((api.L2.DnsProviderDetailsViewModel) self).k();
                    return;
                case 8:
                    oA1 = ((api.L2.DnsProviderDetailsViewModel) self).dnsServersManager;
                    privateDnsConflict = ((api.H3.DnsServersManager) oA1).j();
                    o4 = ((api.H3.DnsServersManager) oA1).l(o3, privateDnsConflict);
                    if (o4 != null) { block = 10; continue; }
                case 9:
                    ((api.L2.DnsProviderDetailsViewModel) self).k();
                    return;
                case 10:
                    oA1 = ((api.L2.DnsProviderDetailsViewModel) self).dnsFilteringManager;
                    iA2 = ((api.I3.DnsServer) o4).getId();
                    o5 = ((api.y.DnsFilteringManager) oA1).P5(iA2);
                    oA1 = ((api.L2.DnsProviderDetailsViewModel) self).outboundProxyManager;
                    o11 = ((api.I0.OutboundProxyManager) oA1).h5();
                    if (o11 == null) { block = 15; continue; }
                case 11:
                    oA1 = ((api.I0.OutboundProxy) o11).getSettings();
                    if (oA1 == null) { block = 15; continue; }
                case 12:
                    providerId = ((api.I0.OutboundProxy$a) oA1).getFakeDnsEnabled();
                    if (providerId != i0) { block = 15; continue; }
                case 13:
                    oA1 = ((api.L2.DnsProviderDetailsViewModel) self).outboundProxyManager;
                    providerId = ((api.I0.OutboundProxyManager) oA1).f0();
                    if (providerId == 0) { block = 15; continue; }
                case 14:
                    i10 = i0;
                    block = 16; continue;
                case 15:
                    i10 = i1;
                case 16:
                    oA1 = ((api.L2.DnsProviderDetailsViewModel) self).protectionSettingsManager;
                    oA1 = ((api.Y0.ProtectionSettingsManager) oA1).w3();
                    privateDnsConflict = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (oA1 != privateDnsConflict) { block = 18; continue; }
                case 17:
                    i8 = i0;
                    block = 19; continue;
                case 18:
                    i8 = i1;
                case 19:
                    oA1 = ((api.L2.DnsProviderDetailsViewModel) self).dnsFilteringManager;
                    i7 = ((api.y.DnsFilteringManager) oA1).d2();
                    oA1 = ((api.L2.DnsProviderDetailsViewModel) self).dnsFilteringManager;
                    oA1 = ((api.y.DnsFilteringManager) oA1).D7();
                    if (oA1 == null) { block = 27; continue; }
                case 20:
                    privateDnsConflict = ((api.I3.DnsProvider) o3).getServers();
                    i2 = (privateDnsConflict instanceof api.java.util.Collection ? 1 : 0);
                    if (i2 == 0) { block = 23; continue; }
                case 21:
                    i2 = ((api.java.util.Collection) privateDnsConflict).isEmpty();
                    if (i2 == 0) { block = 23; continue; }
                case 22:
                    block = 27; continue;
                case 23:
                    privateDnsConflict = ((api.java.lang.Iterable) privateDnsConflict).iterator();
                case 24:
                    i2 = ((api.java.util.Iterator) privateDnsConflict).hasNext();
                    if (i2 == 0) { block = 27; continue; }
                case 25:
                    o2 = ((api.java.util.Iterator) privateDnsConflict).next();
                    o2 = bridge.Runtime.cast(o2, api.I3.FeaturedDnsServer.class);
                    i2 = ((api.I3.DnsServer) o2).getId();
                    i6 = ((api.I3.DnsServer) oA1).getId();
                    if (i2 != i6) { block = 24; continue; }
                case 26:
                    i6 = i0;
                    block = 28; continue;
                case 27:
                    i6 = i1;
                case 28:
                    if (i10 != 0) { block = 33; continue; }
                case 29:
                    if (i8 != 0) { block = 33; continue; }
                case 30:
                    if (i9 != 0) { block = 33; continue; }
                case 31:
                    if (i7 == 0) { block = 33; continue; }
                case 32:
                    block = 34; continue;
                case 33:
                    i0 = i1;
                case 34:
                    o12 = api.X4.ViewColorStrategyExtensions.j(i0);
                    oA1 = api.L2.DnsProviderDetailsViewModel$b.$allocate();
                    o2 = oA1;
                    ((api.L2.DnsProviderDetailsViewModel$b) o2).$init(o3, o4, o5, i6, i7, i8, i9, i10, o11, o12);
                    privateDnsConflict = ((api.L2.DnsProviderDetailsViewModel) self).configurationHolder;
                    ((api.C5.OptionalHolder) privateDnsConflict).e(oA1);
                    oA1 = ((api.L2.DnsProviderDetailsViewModel) self).configurationLiveData;
                    privateDnsConflict = ((api.L2.DnsProviderDetailsViewModel) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) oA1).postValue(privateDnsConflict);
                    return;
                case 35:
                    oA1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** m(LL2/e;ILw3/c;ILjava/lang/Object;)V */
    public static void m(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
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
                    ((api.L2.DnsProviderDetailsViewModel) arg1).l(arg2, arg3);
                    return;
            }
        }
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsProviderDetailsViewModel) self).singleThread;
        o1 = api.L2.DnsProviderDetailsViewModel$c.$allocate();
        ((api.L2.DnsProviderDetailsViewModel$c) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** h()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L2.DnsProviderDetailsViewModel) self).configurationLiveData;
        return o0;
    }

    /** i(I)Z */
    public static int i(Object self, int providerId) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.L2.DnsProviderDetailsViewModel) self).adGuardDnsProvidersIds;
        oA1 = api.java.lang.Integer.valueOf(providerId);
        providerId = ((api.java.util.List) o0).contains(oA1);
        return providerId;
    }

    /** n(LI3/b;)V */
    public static void n(Object self, Object dnsServer) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "dnsServer";
        api.kotlin.jvm.internal.Intrinsics.g(dnsServer, o0);
        o0 = ((api.L2.DnsProviderDetailsViewModel) self).singleThread;
        o1 = api.L2.DnsProviderDetailsViewModel$e.$allocate();
        ((api.L2.DnsProviderDetailsViewModel$e) o1).$init(self, dnsServer);
        dnsServer = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) dnsServer).c();
        return;
    }

    /** o(I)V */
    public static void o(Object self, int providerId) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsProviderDetailsViewModel) self).singleThread;
        o1 = api.L2.DnsProviderDetailsViewModel$f.$allocate();
        ((api.L2.DnsProviderDetailsViewModel$f) o1).$init(self, providerId);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.L2.DnsProviderDetailsViewModel) self).bus;
        o1 = ((api.L2.DnsProviderDetailsViewModel) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** p(ILI3/b;Z)V */
    public static void p(Object self, int providerId, Object dnsServer, int selected) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = "dnsServer";
        api.kotlin.jvm.internal.Intrinsics.g(dnsServer, o0);
        o0 = ((api.L2.DnsProviderDetailsViewModel) self).singleThread;
        o1 = api.L2.DnsProviderDetailsViewModel$g.$allocate();
        ((api.L2.DnsProviderDetailsViewModel$g) o1).$init(self, providerId, dnsServer, selected);
        oA1 = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) oA1).c();
        return;
    }

    /** q(I)V */
    public static void q(Object self, int providerId) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsProviderDetailsViewModel) self).singleThread;
        o1 = api.L2.DnsProviderDetailsViewModel$h.$allocate();
        ((api.L2.DnsProviderDetailsViewModel$h) o1).$init(self, providerId);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
