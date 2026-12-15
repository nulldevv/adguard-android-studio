package lowered.L2;

/** DnsModuleViewModel.kt (L2.d) */
public final class DnsModuleViewModel {
    /** Ly/c; */
    public Object dnsFilteringManager;
    /** Lw3/f; */
    public Object privateDnsConflictManager;
    /** LY0/c; */
    public Object protectionSettingsManager;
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
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <init>(Ly/c;Lw3/f;LY0/c;LI0/d;Lm3/e;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object dnsFilteringManager, Object privateDnsConflictManager, Object protectionSettingsManager, Object outboundProxyManager, Object bus, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0, iA3 = 0, iA4 = 0, iA5 = 0, iA6 = 0;
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(dnsFilteringManager, o0);
        o0 = "privateDnsConflictManager";
        api.kotlin.jvm.internal.Intrinsics.g(privateDnsConflictManager, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(protectionSettingsManager, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.Intrinsics.g(outboundProxyManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.M5.TelemetryViewModel) self).$init(eventsManager);
        ((api.L2.DnsModuleViewModel) self).dnsFilteringManager = dnsFilteringManager;
        ((api.L2.DnsModuleViewModel) self).privateDnsConflictManager = privateDnsConflictManager;
        ((api.L2.DnsModuleViewModel) self).protectionSettingsManager = protectionSettingsManager;
        ((api.L2.DnsModuleViewModel) self).outboundProxyManager = outboundProxyManager;
        ((api.L2.DnsModuleViewModel) self).bus = bus;
        dnsFilteringManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) dnsFilteringManager).$init();
        ((api.L2.DnsModuleViewModel) self).configurationLiveData = dnsFilteringManager;
        dnsFilteringManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        privateDnsConflictManager = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) dnsFilteringManager).$init(privateDnsConflictManager, iA3, privateDnsConflictManager);
        ((api.L2.DnsModuleViewModel) self).configurationHolder = dnsFilteringManager;
        dnsFilteringManager = "dns-module-view-model";
        dnsFilteringManager = ((api.m3.Threading) threading).b(dnsFilteringManager);
        ((api.L2.DnsModuleViewModel) self).singleThread = dnsFilteringManager;
        dnsFilteringManager = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) dnsFilteringManager).$init();
        ((api.L2.DnsModuleViewModel) self).subscriptions = dnsFilteringManager;
        threading = api.L2.DnsModuleViewModel$a.$allocate();
        ((api.L2.DnsModuleViewModel$a) threading).$init(self);
        privateDnsConflictManager = api.w3.PrivateDnsConflict$e.class;
        protectionSettingsManager = api.kotlin.jvm.internal.Reflection.b(privateDnsConflictManager);
        iA4 = 0;
        outboundProxyManager = null;
        iA6 = 0;
        eventsManager = null;
        i0 = 1;
        privateDnsConflictManager = bus;
        iA5 = iA6;
        iA6 = i0;
        privateDnsConflictManager = ((api.m3.Bus$e) privateDnsConflictManager).b(protectionSettingsManager, iA4, iA5, iA6, threading);
        ((api.java.util.ArrayList) dnsFilteringManager).add(privateDnsConflictManager);
        return;
    }

    /** c(LL2/d;)Ly/c; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.L2.DnsModuleViewModel) arg1).dnsFilteringManager;
        return arg1;
    }

    /** d(LL2/d;)LI0/d; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.L2.DnsModuleViewModel) arg1).outboundProxyManager;
        return arg1;
    }

    /** e(LL2/d;Lw3/e;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.L2.DnsModuleViewModel) arg1).j(arg2);
        return;
    }

    /** f(LL2/d;Lw3/c;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.L2.DnsModuleViewModel) arg1).l(arg2);
        return;
    }

    /** j(Lw3/e;)V */
    public static void j(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsModuleViewModel) self).singleThread;
        o1 = api.L2.DnsModuleViewModel$e.$allocate();
        ((api.L2.DnsModuleViewModel$e) o1).$init(self, event);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** l(Lw3/c;)V */
    public static void l(Object self, Object privateDnsState) throws Throwable {
        Object o0 = null, o2 = null, o7 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (privateDnsState != null) { block = 2; continue; }
                case 1:
                    privateDnsState = ((api.L2.DnsModuleViewModel) self).privateDnsConflictManager;
                    i2 = 0;
                    o2 = null;
                    privateDnsState = api.w3.PrivateDnsConflictManager$a.a(privateDnsState, i0, i1, o2);
                case 2:
                    i2 = (privateDnsState instanceof api.w3.PrivateDnsConflict$c ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i5 = i0;
                    block = 6; continue;
                case 4:
                    iA1 = (privateDnsState instanceof api.w3.PrivateDnsConflict$b ? 1 : 0);
                    if (iA1 == 0) { block = 21; continue; }
                case 5:
                    i5 = i1;
                case 6:
                    o9 = ((api.L2.DnsModuleViewModel) self).i();
                    privateDnsState = ((api.L2.DnsModuleViewModel) self).outboundProxyManager;
                    o7 = ((api.I0.OutboundProxyManager) privateDnsState).h5();
                    if (o7 == null) { block = 11; continue; }
                case 7:
                    privateDnsState = ((api.I0.OutboundProxy) o7).getSettings();
                    if (privateDnsState == null) { block = 11; continue; }
                case 8:
                    iA1 = ((api.I0.OutboundProxy$a) privateDnsState).getFakeDnsEnabled();
                    if (iA1 != i1) { block = 11; continue; }
                case 9:
                    privateDnsState = ((api.L2.DnsModuleViewModel) self).outboundProxyManager;
                    iA1 = ((api.I0.OutboundProxyManager) privateDnsState).f0();
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    i6 = i1;
                    block = 12; continue;
                case 11:
                    i6 = i0;
                case 12:
                    privateDnsState = ((api.L2.DnsModuleViewModel) self).protectionSettingsManager;
                    privateDnsState = ((api.Y0.ProtectionSettingsManager) privateDnsState).w3();
                    o2 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (privateDnsState != o2) { block = 14; continue; }
                case 13:
                    i8 = i1;
                    block = 15; continue;
                case 14:
                    i8 = i0;
                case 15:
                    privateDnsState = ((api.L2.DnsModuleViewModel) self).dnsFilteringManager;
                    i3 = ((api.y.DnsFilteringManager) privateDnsState).d2();
                    privateDnsState = api.L2.DnsModuleViewModel$b.$allocate();
                    o2 = ((api.L2.DnsModuleViewModel) self).dnsFilteringManager;
                    i4 = ((api.y.DnsFilteringManager) o2).i3();
                    if (i6 != 0) { block = 20; continue; }
                case 16:
                    if (i8 != 0) { block = 20; continue; }
                case 17:
                    if (i5 != 0) { block = 20; continue; }
                case 18:
                    if (i3 == 0) { block = 20; continue; }
                case 19:
                    i0 = i1;
                case 20:
                    o10 = api.X4.ViewColorStrategyExtensions.j(i0);
                    o2 = privateDnsState;
                    ((api.L2.DnsModuleViewModel$b) o2).$init(i3, i4, i5, i6, o7, i8, o9, o10);
                    o0 = ((api.L2.DnsModuleViewModel) self).configurationHolder;
                    ((api.C5.OptionalHolder) o0).e(privateDnsState);
                    privateDnsState = ((api.L2.DnsModuleViewModel) self).configurationLiveData;
                    o0 = ((api.L2.DnsModuleViewModel) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) privateDnsState).postValue(o0);
                    return;
                case 21:
                    privateDnsState = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) privateDnsState).$init();
                    throw (Throwable) privateDnsState;
            }
        }
    }

    /** m(LL2/d;Lw3/c;ILjava/lang/Object;)V */
    public static void m(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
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
                    ((api.L2.DnsModuleViewModel) arg1).l(arg2);
                    return;
            }
        }
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsModuleViewModel) self).singleThread;
        o1 = api.L2.DnsModuleViewModel$d.$allocate();
        ((api.L2.DnsModuleViewModel$d) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** h()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L2.DnsModuleViewModel) self).configurationLiveData;
        return o0;
    }

    /** i()LL2/d$c; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L2.DnsModuleViewModel) self).dnsFilteringManager;
                    o0 = ((api.y.DnsFilteringManager) o0).D7();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.L2.DnsModuleViewModel$c$c.a;
                    return o0;
                case 2:
                    o1 = ((api.L2.DnsModuleViewModel) self).dnsFilteringManager;
                    i1 = ((api.y.DnsFilteringManager) o1).ob(o0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.L2.DnsModuleViewModel$c$a.$allocate();
                    ((api.L2.DnsModuleViewModel$c$a) o1).$init(o0);
                    return o1;
                case 4:
                    o1 = ((api.L2.DnsModuleViewModel) self).dnsFilteringManager;
                    o1 = ((api.y.DnsFilteringManager) o1).P9(o0);
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = api.L2.DnsModuleViewModel$c$a.$allocate();
                    ((api.L2.DnsModuleViewModel$c$a) o1).$init(o0);
                    return o1;
                case 6:
                    o2 = api.L2.DnsModuleViewModel$c$b.$allocate();
                    ((api.L2.DnsModuleViewModel$c$b) o2).$init(o0, o1);
                    return o2;
            }
        }
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsModuleViewModel) self).singleThread;
        o1 = api.L2.DnsModuleViewModel$f.$allocate();
        ((api.L2.DnsModuleViewModel$f) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** n(Z)V */
    public static void n(Object self, int state) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsModuleViewModel) self).singleThread;
        o1 = api.L2.DnsModuleViewModel$g.$allocate();
        ((api.L2.DnsModuleViewModel$g) o1).$init(self, state);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** o(Z)V */
    public static void o(Object self, int state) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L2.DnsModuleViewModel) self).singleThread;
        o1 = api.L2.DnsModuleViewModel$h.$allocate();
        ((api.L2.DnsModuleViewModel$h) o1).$init(self, state);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.M5.ViewModel) self).onCleared();
        o0 = ((api.L2.DnsModuleViewModel) self).bus;
        o1 = ((api.L2.DnsModuleViewModel) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        return;
    }
}
