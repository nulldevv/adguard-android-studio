package lowered.P2;

/** LowLevelPreferencesBootstrapUpstreamsViewModel.kt (P2.b) */
public final class LowLevelPreferencesBootstrapUpstreamsViewModel {
    /** Ly/c; */
    public Object dnsFilteringManager;
    /** Lw3/f; */
    public Object privateDnsConflictManager;
    /** LY0/c; */
    public Object protectionSettingsManager;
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

    /** <init>(Ly/c;Lw3/f;LY0/c;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object dnsFilteringManager, Object privateDnsConflictManager, Object protectionSettingsManager, Object bus, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA2 = 0, iA3 = 0;
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(dnsFilteringManager, o0);
        o0 = "privateDnsConflictManager";
        api.kotlin.jvm.internal.Intrinsics.g(privateDnsConflictManager, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(protectionSettingsManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).dnsFilteringManager = dnsFilteringManager;
        ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).privateDnsConflictManager = privateDnsConflictManager;
        ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).protectionSettingsManager = protectionSettingsManager;
        ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).bus = bus;
        dnsFilteringManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) dnsFilteringManager).$init();
        ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).configurationLiveData = dnsFilteringManager;
        dnsFilteringManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        privateDnsConflictManager = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) dnsFilteringManager).$init(privateDnsConflictManager, iA3, privateDnsConflictManager);
        ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).configurationHolder = dnsFilteringManager;
        dnsFilteringManager = "low-level-settings-bootstrap-upstreams";
        dnsFilteringManager = ((api.m3.Threading) threading).b(dnsFilteringManager);
        ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).singleThread = dnsFilteringManager;
        dnsFilteringManager = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) dnsFilteringManager).$init();
        ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).subscriptions = dnsFilteringManager;
        o5 = api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel$a.$allocate();
        ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel$a) o5).$init(self);
        privateDnsConflictManager = api.w3.PrivateDnsConflict$e.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(privateDnsConflictManager);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = bus;
        privateDnsConflictManager = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) dnsFilteringManager).add(privateDnsConflictManager);
        return;
    }

    /** a(LP2/b;)Ly/c; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) arg1).dnsFilteringManager;
        return arg1;
    }

    /** b(LP2/b;Lw3/e;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) arg1).f(arg2);
        return;
    }

    /** c(LP2/b;Lw3/c;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) arg1).h(arg2);
        return;
    }

    /** f(Lw3/e;)V */
    public static void f(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).singleThread;
        o1 = api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel$d.$allocate();
        ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel$d) o1).$init(self, event);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** i(LP2/b;Lw3/c;ILjava/lang/Object;)V */
    public static void i(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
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
                    ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) arg1).h(arg2);
                    return;
            }
        }
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).singleThread;
        o1 = api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel$c.$allocate();
        ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel$c) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** e()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).configurationLiveData;
        return o0;
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).singleThread;
        o1 = api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel$e.$allocate();
        ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel$e) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** h(Lw3/c;)V */
    public static void h(Object self, Object privateDnsState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o10 = null;
        int i0 = 0, i2 = 0, i3 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).protectionSettingsManager;
                    o0 = ((api.Y0.ProtectionSettingsManager) o0).w3();
                    o1 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i8 = i3;
                    block = 3; continue;
                case 2:
                    i8 = i2;
                case 3:
                    o0 = ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).dnsFilteringManager;
                    i7 = ((api.y.DnsFilteringManager) o0).d2();
                    if (privateDnsState != null) { block = 5; continue; }
                case 4:
                    privateDnsState = ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).privateDnsConflictManager;
                    i0 = 0;
                    o0 = null;
                    privateDnsState = api.w3.PrivateDnsConflictManager$a.a(privateDnsState, i2, i3, o0);
                case 5:
                    i0 = (privateDnsState instanceof api.w3.PrivateDnsConflict$c ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    i9 = i2;
                    block = 9; continue;
                case 7:
                    iA1 = (privateDnsState instanceof api.w3.PrivateDnsConflict$b ? 1 : 0);
                    if (iA1 == 0) { block = 14; continue; }
                case 8:
                    i9 = i3;
                case 9:
                    privateDnsState = api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel$b.$allocate();
                    o0 = ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).dnsFilteringManager;
                    o5 = ((api.y.DnsFilteringManager) o0).A0();
                    o0 = ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).dnsFilteringManager;
                    o6 = ((api.y.DnsFilteringManager) o0).L();
                    if (i7 == 0) { block = 13; continue; }
                case 10:
                    if (i9 != 0) { block = 13; continue; }
                case 11:
                    if (i8 != 0) { block = 13; continue; }
                case 12:
                    i2 = i3;
                case 13:
                    o10 = api.X4.ViewColorStrategyExtensions.j(i2);
                    o4 = privateDnsState;
                    ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel$b) o4).$init(o5, o6, i7, i8, i9, o10);
                    o0 = ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).configurationHolder;
                    ((api.C5.OptionalHolder) o0).e(privateDnsState);
                    privateDnsState = ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).configurationLiveData;
                    o0 = ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) privateDnsState).postValue(o0);
                    return;
                case 14:
                    privateDnsState = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) privateDnsState).$init();
                    throw (Throwable) privateDnsState;
            }
        }
    }

    /** j(Ljava/lang/String;)V */
    public static void j(Object self, Object rawUpstreams) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).singleThread;
        o1 = api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel$f.$allocate();
        ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel$f) o1).$init(rawUpstreams, self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** k(Ljava/util/List;)V */
    public static void k(Object self, Object upstreams) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "upstreams";
        api.kotlin.jvm.internal.Intrinsics.g(upstreams, o0);
        o0 = ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).singleThread;
        o1 = api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel$g.$allocate();
        ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel$g) o1).$init(self, upstreams);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** l(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V */
    public static void l(Object self, Object dnsBootstrapUpstreamsType) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "dnsBootstrapUpstreamsType";
        api.kotlin.jvm.internal.Intrinsics.g(dnsBootstrapUpstreamsType, o0);
        o0 = ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).singleThread;
        o1 = api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel$h.$allocate();
        ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel$h) o1).$init(self, dnsBootstrapUpstreamsType);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).bus;
        o1 = ((api.P2.LowLevelPreferencesBootstrapUpstreamsViewModel) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        return;
    }
}
