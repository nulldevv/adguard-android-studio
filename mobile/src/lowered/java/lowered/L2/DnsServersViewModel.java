package lowered.L2;

/** DnsServersViewModel.kt (L2.f) */
public final class DnsServersViewModel {
    /** LL2/f$d; */
    public static Object n;
    /** LC3/n; */
    public static Object o;
    /** Ly/c; */
    public Object dnsFilteringManager;
    /** LH3/d; */
    public Object dnsServersManager;
    /** Lw3/f; */
    public Object privateDnsConflictManager;
    /** LY0/c; */
    public Object protectionSettingsManager;
    /** Ln0/b; */
    public Object integrationManager;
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
    /** Ljava/util/List; */
    public Object adGuardDnsProvidersIds;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.L2.DnsServersViewModel$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.L2.DnsServersViewModel$d) o0).$init(o1);
        api.L2.DnsServersViewModel.n = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.L2.DnsServersViewModel.o = o0;
        return;
    }

    /** <init>(Ly/c;LH3/d;Lw3/f;LY0/c;Ln0/b;LI0/d;Lm3/e;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object dnsFilteringManager, Object dnsServersManager, Object privateDnsConflictManager, Object protectionSettingsManager, Object integrationManager, Object outboundProxyManager, Object bus, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0, iA3 = 0, iA5 = 0, iA6 = 0, iA7 = 0;
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(dnsFilteringManager, o0);
        o0 = "dnsServersManager";
        api.kotlin.jvm.internal.Intrinsics.g(dnsServersManager, o0);
        o0 = "privateDnsConflictManager";
        api.kotlin.jvm.internal.Intrinsics.g(privateDnsConflictManager, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(protectionSettingsManager, o0);
        o0 = "integrationManager";
        api.kotlin.jvm.internal.Intrinsics.g(integrationManager, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.Intrinsics.g(outboundProxyManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.M5.TelemetryViewModel) self).$init(eventsManager);
        ((api.L2.DnsServersViewModel) self).dnsFilteringManager = dnsFilteringManager;
        ((api.L2.DnsServersViewModel) self).dnsServersManager = dnsServersManager;
        ((api.L2.DnsServersViewModel) self).privateDnsConflictManager = privateDnsConflictManager;
        ((api.L2.DnsServersViewModel) self).protectionSettingsManager = protectionSettingsManager;
        ((api.L2.DnsServersViewModel) self).integrationManager = integrationManager;
        ((api.L2.DnsServersViewModel) self).outboundProxyManager = outboundProxyManager;
        ((api.L2.DnsServersViewModel) self).bus = bus;
        dnsFilteringManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) dnsFilteringManager).$init();
        ((api.L2.DnsServersViewModel) self).configurationLiveData = dnsFilteringManager;
        dnsFilteringManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        dnsServersManager = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) dnsFilteringManager).$init(dnsServersManager, iA3, dnsServersManager);
        ((api.L2.DnsServersViewModel) self).configurationHolder = dnsFilteringManager;
        dnsFilteringManager = "dns-servers-view-model";
        dnsFilteringManager = ((api.m3.Threading) threading).b(dnsFilteringManager);
        ((api.L2.DnsServersViewModel) self).singleThread = dnsFilteringManager;
        iA1 = 10001;
        dnsFilteringManager = api.java.lang.Integer.valueOf(iA1);
        iA2 = 10005;
        dnsServersManager = api.java.lang.Integer.valueOf(iA2);
        iA3 = 10028;
        privateDnsConflictManager = api.java.lang.Integer.valueOf(iA3);
        dnsFilteringManager = new api.java.lang.Integer[] {(api.java.lang.Integer) dnsFilteringManager, (api.java.lang.Integer) dnsServersManager, (api.java.lang.Integer) privateDnsConflictManager};
        dnsFilteringManager = api.f7.q.p(dnsFilteringManager);
        ((api.L2.DnsServersViewModel) self).adGuardDnsProvidersIds = dnsFilteringManager;
        dnsFilteringManager = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) dnsFilteringManager).$init();
        ((api.L2.DnsServersViewModel) self).subscriptions = dnsFilteringManager;
        o5 = api.L2.DnsServersViewModel$a.$allocate();
        ((api.L2.DnsServersViewModel$a) o5).$init(self);
        dnsServersManager = api.w3.PrivateDnsConflict$e.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(dnsServersManager);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = bus;
        dnsServersManager = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) dnsFilteringManager).add(dnsServersManager);
        o5 = api.L2.DnsServersViewModel$b.$allocate();
        ((api.L2.DnsServersViewModel$b) o5).$init(self);
        dnsServersManager = api.T0.StateInfo.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(dnsServersManager);
        dnsServersManager = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) dnsFilteringManager).add(dnsServersManager);
        eventsManager = api.L2.DnsServersViewModel$c.$allocate();
        ((api.L2.DnsServersViewModel$c) eventsManager).$init(self);
        dnsServersManager = api.n0.IntegrationManager$c.class;
        protectionSettingsManager = api.kotlin.jvm.internal.Reflection.b(dnsServersManager);
        iA5 = 0;
        integrationManager = null;
        iA6 = 0;
        outboundProxyManager = null;
        iA2 = 1;
        privateDnsConflictManager = bus;
        iA7 = iA2;
        dnsServersManager = ((api.m3.Bus$e) privateDnsConflictManager).b(protectionSettingsManager, iA5, iA6, iA7, eventsManager);
        ((api.java.util.ArrayList) dnsFilteringManager).add(dnsServersManager);
        return;
    }

    /** A(Lw3/c;)V */
    public static void A(Object self, Object privateDnsConflict) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o14 = null, o16 = null, o17 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.L2.DnsServersViewModel) o0).dnsFilteringManager;
                    o1 = ((api.y.DnsFilteringManager) o1).u3();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    i4 = 1;
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.I3.DnsProvider.class);
                    o5 = ((api.I3.DnsProvider) o5).getServers();
                    i5 = ((api.java.util.Collection) o5).isEmpty();
                    i4 = i4 ^ i5;
                    if (i4 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                    i3 = 0;
                    o3 = null;
                    if (privateDnsConflict != null) { block = 6; continue; }
                case 5:
                    o5 = ((api.L2.DnsServersViewModel) o0).privateDnsConflictManager;
                    o5 = api.w3.PrivateDnsConflictManager$a.a(o5, i3, i4, o1);
                    block = 7; continue;
                case 6:
                    o5 = privateDnsConflict;
                case 7:
                    i6 = (o5 instanceof api.w3.PrivateDnsConflict$c ? 1 : 0);
                    if (i6 == 0) { block = 9; continue; }
                case 8:
                    i12 = i3;
                    block = 11; continue;
                case 9:
                    i5 = (o5 instanceof api.w3.PrivateDnsConflict$b ? 1 : 0);
                    if (i5 == 0) { block = 62; continue; }
                case 10:
                    i12 = i4;
                case 11:
                    o5 = ((api.L2.DnsServersViewModel) o0).dnsFilteringManager;
                    o5 = ((api.y.DnsFilteringManager) o5).D7();
                    if (o5 == null) { block = 18; continue; }
                case 12:
                    o6 = ((api.L2.DnsServersViewModel) o0).dnsFilteringManager;
                    i6 = ((api.y.DnsFilteringManager) o6).ob(o5);
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    o6 = api.L2.DnsServersViewModel$g$c.$allocate();
                    i5 = ((api.I3.DnsServer) o5).getId();
                    ((api.L2.DnsServersViewModel$g$c) o6).$init(i5);
                    block = 17; continue;
                case 14:
                    o6 = ((api.L2.DnsServersViewModel) o0).adGuardDnsProvidersIds;
                    o7 = ((api.L2.DnsServersViewModel) o0).dnsFilteringManager;
                    o7 = ((api.y.DnsFilteringManager) o7).u3();
                    i6 = api.y.DnsServerExtensions.a(o5, o6, o7);
                    if (i6 == 0) { block = 16; continue; }
                case 15:
                    o6 = api.L2.DnsServersViewModel$g$a.$allocate();
                    i5 = ((api.I3.DnsServer) o5).getId();
                    ((api.L2.DnsServersViewModel$g$a) o6).$init(i5);
                    block = 17; continue;
                case 16:
                    o6 = api.L2.DnsServersViewModel$g$d.$allocate();
                    i5 = ((api.I3.DnsServer) o5).getId();
                    ((api.L2.DnsServersViewModel$g$d) o6).$init(i5);
                case 17:
                    o10 = o6;
                    block = 19; continue;
                case 18:
                    o5 = api.L2.DnsServersViewModel$g$b.a;
                    o10 = o5;
                case 19:
                    o5 = ((api.L2.DnsServersViewModel) o0).outboundProxyManager;
                    o16 = ((api.I0.OutboundProxyManager) o5).h5();
                    if (o16 == null) { block = 24; continue; }
                case 20:
                    o5 = ((api.I0.OutboundProxy) o16).getSettings();
                    if (o5 == null) { block = 24; continue; }
                case 21:
                    i5 = ((api.I0.OutboundProxy$a) o5).getFakeDnsEnabled();
                    if (i5 != i4) { block = 24; continue; }
                case 22:
                    o5 = ((api.L2.DnsServersViewModel) o0).outboundProxyManager;
                    i5 = ((api.I0.OutboundProxyManager) o5).f0();
                    if (i5 == 0) { block = 24; continue; }
                case 23:
                    i15 = i4;
                    block = 25; continue;
                case 24:
                    i15 = i3;
                case 25:
                    o5 = ((api.L2.DnsServersViewModel) o0).protectionSettingsManager;
                    o5 = ((api.Y0.ProtectionSettingsManager) o5).w3();
                    o6 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (o5 != o6) { block = 27; continue; }
                case 26:
                    i13 = i4;
                    block = 28; continue;
                case 27:
                    i13 = i3;
                case 28:
                    o5 = ((api.L2.DnsServersViewModel) o0).dnsFilteringManager;
                    i11 = ((api.y.DnsFilteringManager) o5).d2();
                    o5 = ((api.L2.DnsServersViewModel) o0).configurationHolder;
                    o7 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o7).$init();
                    o6 = ((api.java.lang.Iterable) o2).iterator();
                case 29:
                    i8 = ((api.java.util.Iterator) o6).hasNext();
                    if (i8 == 0) { block = 32; continue; }
                case 30:
                    o8 = ((api.java.util.Iterator) o6).next();
                    o9 = o8;
                    o9 = bridge.Runtime.cast(o9, api.I3.DnsProvider.class);
                    o14 = ((api.L2.DnsServersViewModel) o0).adGuardDnsProvidersIds;
                    i9 = ((api.I3.DnsProvider) o9).getId();
                    o9 = api.java.lang.Integer.valueOf(i9);
                    i9 = ((api.java.util.List) o14).contains(o9);
                    if (i9 == 0) { block = 29; continue; }
                case 31:
                    ((api.java.util.Collection) o7).add(o8);
                    block = 29; continue;
                case 32:
                    o8 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o8).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 33:
                    i6 = ((api.java.util.Iterator) o2).hasNext();
                    if (i6 == 0) { block = 36; continue; }
                case 34:
                    o6 = ((api.java.util.Iterator) o2).next();
                    o9 = o6;
                    o9 = bridge.Runtime.cast(o9, api.I3.DnsProvider.class);
                    o14 = ((api.L2.DnsServersViewModel) o0).adGuardDnsProvidersIds;
                    i9 = ((api.I3.DnsProvider) o9).getId();
                    o9 = api.java.lang.Integer.valueOf(i9);
                    i9 = ((api.java.util.List) o14).contains(o9);
                    i9 = i9 ^ i4;
                    if (i9 == 0) { block = 33; continue; }
                case 35:
                    ((api.java.util.Collection) o8).add(o6);
                    block = 33; continue;
                case 36:
                    o2 = ((api.L2.DnsServersViewModel) o0).dnsFilteringManager;
                    o9 = ((api.y.DnsFilteringManager) o2).N1();
                    o2 = ((api.L2.DnsServersViewModel) o0).outboundProxyManager;
                    o2 = ((api.I0.OutboundProxyManager) o2).h5();
                    if (o2 == null) { block = 48; continue; }
                case 37:
                    o2 = ((api.I0.OutboundProxy) o2).getSettings();
                    if (o2 == null) { block = 48; continue; }
                case 38:
                    o6 = ((api.L2.DnsServersViewModel) o0).outboundProxyManager;
                    i6 = ((api.I0.OutboundProxyManager) o6).f0();
                    if (i6 == 0) { block = 41; continue; }
                case 39:
                    o6 = ((api.I0.OutboundProxy$a) o2).getProxyMode();
                    o14 = api.com.adguard.corelibs.network.OutboundProxyMode.SOCKS5;
                    if (o6 != o14) { block = 41; continue; }
                case 40:
                    block = 42; continue;
                case 41:
                    o2 = o1;
                case 42:
                    if (o2 == null) { block = 48; continue; }
                case 43:
                    i1 = ((api.I0.OutboundProxy$a) o2).getFilterDnsRequests();
                    if (i1 == 0) { block = 46; continue; }
                case 44:
                    i1 = ((api.I0.OutboundProxy$a) o2).getUdpThroughSocks5Enabled();
                    if (i1 == 0) { block = 46; continue; }
                case 45:
                    i1 = i4;
                    block = 47; continue;
                case 46:
                    i1 = i3;
                case 47:
                    i14 = i1;
                    block = 55; continue;
                case 48:
                    o2 = ((api.L2.DnsServersViewModel) o0).integrationManager;
                    o2 = ((api.n0.IntegrationManager) o2).u8();
                    if (o2 == null) { block = 50; continue; }
                case 49:
                    o1 = ((api.n0.ProtectionFunctionalityState) o2).e();
                case 50:
                    if (o1 != null) { block = 52; continue; }
                case 51:
                    block = 54; continue;
                case 52:
                    o2 = api.L2.DnsServersViewModel$h.a;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                    if (i1 != i4) { block = 54; continue; }
                case 53:
                    i14 = i4;
                    block = 55; continue;
                case 54:
                    i14 = i3;
                case 55:
                    if (i15 != 0) { block = 60; continue; }
                case 56:
                    if (i13 != 0) { block = 60; continue; }
                case 57:
                    if (i12 != 0) { block = 60; continue; }
                case 58:
                    if (i11 == 0) { block = 60; continue; }
                case 59:
                    block = 61; continue;
                case 60:
                    i4 = i3;
                case 61:
                    o17 = api.X4.ViewColorStrategyExtensions.j(i4);
                    o1 = api.L2.DnsServersViewModel$e.$allocate();
                    o6 = o1;
                    ((api.L2.DnsServersViewModel$e) o6).$init(o7, o8, o9, o10, i11, i12, i13, i14, i15, o16, o17);
                    ((api.C5.OptionalHolder) o5).e(o1);
                    o1 = ((api.L2.DnsServersViewModel) o0).configurationLiveData;
                    o2 = ((api.L2.DnsServersViewModel) o0).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
                case 62:
                    o1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o1).$init();
                    throw (Throwable) o1;
            }
        }
    }

    /** B(LL2/f;Lw3/c;ILjava/lang/Object;)V */
    public static void B(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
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
                    ((api.L2.DnsServersViewModel) arg1).A(arg2);
                    return;
            }
        }
    }

    /** c(LL2/f;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.L2.DnsServersViewModel) arg1).p(arg2, arg3);
        return arg1;
    }

    /** d(LL2/f;Ly/c;Ljava/lang/String;)LL2/f$f; */
    public static Object d(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.L2.DnsServersViewModel) arg1).s(arg2, arg3);
        return arg1;
    }

    /** e(LL2/f;Ly/c;Ljava/lang/String;)LI3/b; */
    public static Object e(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.L2.DnsServersViewModel) arg1).t(arg2, arg3);
        return arg1;
    }

    /** f(LL2/f;Ly/c;Ljava/lang/String;)Le7/n; */
    public static Object f(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.L2.DnsServersViewModel) arg1).u(arg2, arg3);
        return arg1;
    }

    /** g(LL2/f;)Ly/c; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.L2.DnsServersViewModel) arg1).dnsFilteringManager;
        return arg1;
    }

    /** h(LL2/f;)LH3/d; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.L2.DnsServersViewModel) arg1).dnsServersManager;
        return arg1;
    }

    /** i()LC3/n; */
    public static Object i() throws Throwable {
        Object o0 = null;
        o0 = api.L2.DnsServersViewModel.o;
        return o0;
    }

    /** j(LL2/f;)LI0/d; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.L2.DnsServersViewModel) arg1).outboundProxyManager;
        return arg1;
    }

    /** k(LL2/f;Ln0/b$c;)V */
    public static void k(Object arg1, Object arg2) throws Throwable {
        ((api.L2.DnsServersViewModel) arg1).w(arg2);
        return;
    }

    /** l(LL2/f;Lw3/e;)V */
    public static void l(Object arg1, Object arg2) throws Throwable {
        ((api.L2.DnsServersViewModel) arg1).x(arg2);
        return;
    }

    /** m(LL2/f;LT0/i;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        ((api.L2.DnsServersViewModel) arg1).y(arg2);
        return;
    }

    /** n(LL2/f;Lw3/c;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        ((api.L2.DnsServersViewModel) arg1).A(arg2);
        return;
    }

    /** o(LL2/f;LI3/b;)V */
    public static void o(Object arg1, Object arg2) throws Throwable {
        ((api.L2.DnsServersViewModel) arg1).G(arg2);
        return;
    }

    /** w(Ln0/b$c;)V */
    public static void w(Object self, Object event) throws Throwable {
        Object o0 = null;
        event = ((api.L2.DnsServersViewModel) self).singleThread;
        o0 = api.L2.DnsServersViewModel$k.$allocate();
        ((api.L2.DnsServersViewModel$k) o0).$init(self);
        ((api.m3.WorkExecutor$P) event).d(o0);
        return;
    }

    /** x(Lw3/e;)V */
    public static void x(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsServersViewModel) self).singleThread;
        o1 = api.L2.DnsServersViewModel$l.$allocate();
        ((api.L2.DnsServersViewModel$l) o1).$init(self, event);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** y(LT0/i;)V */
    public static void y(Object self, Object stateInfo) throws Throwable {
        Object o0 = null;
        stateInfo = ((api.L2.DnsServersViewModel) self).singleThread;
        o0 = api.L2.DnsServersViewModel$m.$allocate();
        ((api.L2.DnsServersViewModel$m) o0).$init(self);
        ((api.m3.WorkExecutor$P) stateInfo).d(o0);
        return;
    }

    /** C(I)I */
    public static int C(Object self, int id) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.L2.DnsServersViewModel) self).singleThread;
        o1 = api.L2.DnsServersViewModel$o.$allocate();
        ((api.L2.DnsServersViewModel$o) o1).$init(self, id);
        oA1 = api.m3.WorkExecutor$Q.a(o0, o1);
        oA1 = ((api.m3.Future) oA1).c();
        oA1 = bridge.Runtime.cast(oA1, api.java.lang.Number.class);
        id = ((api.java.lang.Number) oA1).intValue();
        return id;
    }

    /** D(LI3/b;I)V */
    public static void D(Object self, Object server, int position) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "server";
        api.kotlin.jvm.internal.Intrinsics.g(server, o0);
        o0 = ((api.L2.DnsServersViewModel) self).singleThread;
        o1 = api.L2.DnsServersViewModel$p.$allocate();
        ((api.L2.DnsServersViewModel$p) o1).$init(self, server, position);
        server = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) server).c();
        return;
    }

    /** E(Ljava/lang/String;)LL2/f$f; */
    public static Object E(Object self, Object dnsServerAddress) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "dnsServerAddress";
        api.kotlin.jvm.internal.Intrinsics.g(dnsServerAddress, o0);
        o0 = ((api.L2.DnsServersViewModel) self).singleThread;
        o1 = api.L2.DnsServersViewModel$q.$allocate();
        ((api.L2.DnsServersViewModel$q) o1).$init(dnsServerAddress, self);
        dnsServerAddress = api.m3.WorkExecutor$Q.a(o0, o1);
        dnsServerAddress = ((api.m3.Future) dnsServerAddress).c();
        dnsServerAddress = bridge.Runtime.cast(dnsServerAddress, api.L2.DnsServersViewModel$f.class);
        return dnsServerAddress;
    }

    /** F(LI3/a;)V */
    public static void F(Object self, Object provider) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "provider";
        api.kotlin.jvm.internal.Intrinsics.g(provider, o0);
        o0 = ((api.L2.DnsServersViewModel) self).singleThread;
        o1 = api.L2.DnsServersViewModel$r.$allocate();
        ((api.L2.DnsServersViewModel$r) o1).$init(provider, self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** G(LI3/b;)V */
    public static void G(Object self, Object dnsServer) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L2.DnsServersViewModel) self).dnsFilteringManager;
                    o0 = ((api.y.DnsFilteringManager) o0).P9(dnsServer);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.L2.DnsServersViewModel) self).dnsFilteringManager;
                    i0 = ((api.I3.DnsProvider) o0).getId();
                    o2 = ((api.I3.DnsServer) dnsServer).getType();
                    ((api.y.DnsFilteringManager) o1).T8(i0, o2);
                case 2:
                    o0 = ((api.L2.DnsServersViewModel) self).dnsFilteringManager;
                    ((api.y.DnsFilteringManager) o0).Z9(dnsServer);
                    ((api.L2.DnsServersViewModel) self).z();
                    return;
            }
        }
    }

    /** H(LI3/b;)V */
    public static void H(Object self, Object server) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "server";
        api.kotlin.jvm.internal.Intrinsics.g(server, o0);
        o0 = ((api.L2.DnsServersViewModel) self).singleThread;
        o1 = api.L2.DnsServersViewModel$s.$allocate();
        ((api.L2.DnsServersViewModel$s) o1).$init(self, server);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** I()V */
    public static void I(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsServersViewModel) self).singleThread;
        o1 = api.L2.DnsServersViewModel$t.$allocate();
        ((api.L2.DnsServersViewModel$t) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** J()V */
    public static void J(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsServersViewModel) self).singleThread;
        o1 = api.L2.DnsServersViewModel$u.$allocate();
        ((api.L2.DnsServersViewModel$u) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) o0).c();
        return;
    }

    /** K()V */
    public static void K(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsServersViewModel) self).singleThread;
        o1 = api.L2.DnsServersViewModel$v.$allocate();
        ((api.L2.DnsServersViewModel$v) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.M5.ViewModel) self).onCleared();
        o0 = ((api.L2.DnsServersViewModel) self).bus;
        o1 = ((api.L2.DnsServersViewModel) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** p(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object p(Object self, Object scheme, Object upstream) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (scheme == null) { block = 8; continue; }
                case 1:
                    if (upstream == null) { block = 7; continue; }
                case 2:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i0 = api.N8.o.K(upstream, scheme, i2, i0, o1);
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
                    if (upstream == null) { block = 7; continue; }
                case 6:
                    return upstream;
                case 7:
                    scheme = api.java.lang.IllegalArgumentException.$allocate();
                    upstream = "Upstream is empty";
                    ((api.java.lang.IllegalArgumentException) scheme).$init(upstream);
                    throw (Throwable) scheme;
                case 8:
                    scheme = api.java.lang.IllegalArgumentException.$allocate();
                    upstream = "Proto is empty";
                    ((api.java.lang.IllegalArgumentException) scheme).$init(upstream);
                    throw (Throwable) scheme;
            }
        }
    }

    /** q(Ljava/lang/String;)Ljava/lang/String; */
    public static Object q(Object self, Object stamp) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "stamp";
        api.kotlin.jvm.internal.Intrinsics.g(stamp, o0);
        o0 = ((api.L2.DnsServersViewModel) self).singleThread;
        o1 = api.L2.DnsServersViewModel$i.$allocate();
        ((api.L2.DnsServersViewModel$i) o1).$init(stamp, self);
        stamp = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        stamp = bridge.Runtime.cast(stamp, api.C5.OptionalHolder.class);
        stamp = ((api.C5.OptionalHolder) stamp).a();
        stamp = bridge.Runtime.cast(stamp, api.java.lang.String.class);
        return stamp;
    }

    /** r()V */
    public static void r(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsServersViewModel) self).singleThread;
        o1 = api.L2.DnsServersViewModel$j.$allocate();
        ((api.L2.DnsServersViewModel$j) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** s(Ly/c;Ljava/lang/String;)LL2/f$f; */
    public static Object s(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.DnsFilteringManager) arg1).D7();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = ((api.I3.DnsServer) o0).getUpstreams();
                    if (o2 == null) { block = 18; continue; }
                case 3:
                    i2 = ((api.java.util.List) o2).contains(arg2);
                    i3 = 1;
                    if (i2 != i3) { block = 18; continue; }
                case 4:
                    i2 = ((api.y.DnsFilteringManager) arg1).ob(o0);
                    o3 = " already selected";
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.L2.DnsServersViewModel.o;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Custom DNS server with address ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) arg1).info(arg2);
                    arg1 = api.L2.DnsServersViewModel$f$a.$allocate();
                    ((api.L2.DnsServersViewModel$f$a) arg1).$init(o0);
                    return arg1;
                case 6:
                    arg1 = ((api.y.DnsFilteringManager) arg1).u3();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 7:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 15; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o4 = o2;
                    o4 = bridge.Runtime.cast(o4, api.I3.DnsProvider.class);
                    o4 = ((api.I3.DnsProvider) o4).getServers();
                    i5 = (o4 instanceof api.java.util.Collection ? 1 : 0);
                    if (i5 == 0) { block = 11; continue; }
                case 9:
                    i5 = ((api.java.util.Collection) o4).isEmpty();
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    block = 7; continue;
                case 11:
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 12:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 7; continue; }
                case 13:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.I3.FeaturedDnsServer.class);
                    i5 = ((api.I3.DnsServer) o5).getId();
                    i6 = ((api.I3.DnsServer) o0).getId();
                    if (i5 != i6) { block = 12; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    o2 = o1;
                case 16:
                    o2 = bridge.Runtime.cast(o2, api.I3.DnsProvider.class);
                    if (o2 == null) { block = 18; continue; }
                case 17:
                    arg1 = api.L2.DnsServersViewModel.o;
                    i0 = ((api.I3.DnsProvider) o2).getId();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o4 = "DNS server with address ";
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = " for provider with id: ";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) arg1).info(arg2);
                    arg1 = api.L2.DnsServersViewModel$f$b.$allocate();
                    ((api.L2.DnsServersViewModel$f$b) arg1).$init(o2);
                    return arg1;
                case 18:
                    return o1;
            }
        }
    }

    /** t(Ly/c;Ljava/lang/String;)LI3/b; */
    public static Object t(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.y.DnsFilteringManager) arg1).N1();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.I3.DnsServer.class);
                    o1 = ((api.I3.DnsServer) o1).getUpstreams();
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    i1 = ((api.java.util.List) o1).contains(arg2);
                    i2 = 1;
                    if (i1 != i2) { block = 1; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.I3.DnsServer.class);
                    return o0;
            }
        }
    }

    /** u(Ly/c;Ljava/lang/String;)Le7/n; */
    public static Object u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.y.DnsFilteringManager) arg1).u3();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 9; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.I3.DnsProvider.class);
                    o2 = ((api.I3.DnsProvider) o0).getServers();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.I3.FeaturedDnsServer.class);
                    o4 = ((api.I3.DnsServer) o4).getUpstreams();
                    if (o4 == null) { block = 3; continue; }
                case 5:
                    i4 = ((api.java.util.List) o4).contains(arg2);
                    i5 = 1;
                    if (i4 != i5) { block = 3; continue; }
                case 6:
                    o1 = o3;
                case 7:
                    o1 = bridge.Runtime.cast(o1, api.I3.FeaturedDnsServer.class);
                    if (o1 == null) { block = 1; continue; }
                case 8:
                    arg1 = api.e7.Tuples$t.a(o0, o1);
                    return arg1;
                case 9:
                    return o1;
            }
        }
    }

    /** v()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L2.DnsServersViewModel) self).configurationLiveData;
        return o0;
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsServersViewModel) self).singleThread;
        o1 = api.L2.DnsServersViewModel$n.$allocate();
        ((api.L2.DnsServersViewModel$n) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
