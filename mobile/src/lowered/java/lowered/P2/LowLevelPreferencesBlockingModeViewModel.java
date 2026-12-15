package lowered.P2;

/** LowLevelPreferencesBlockingModeViewModel.kt (P2.a) */
public final class LowLevelPreferencesBlockingModeViewModel {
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
    /** Lcom/adguard/android/ui/preferences/catalog/BlockingModeType; */
    public Object blockingModeType;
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
        ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).dnsFilteringManager = dnsFilteringManager;
        ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).privateDnsConflictManager = privateDnsConflictManager;
        ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).protectionSettingsManager = protectionSettingsManager;
        ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).bus = bus;
        dnsFilteringManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) dnsFilteringManager).$init();
        ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).configurationLiveData = dnsFilteringManager;
        dnsFilteringManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        privateDnsConflictManager = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) dnsFilteringManager).$init(privateDnsConflictManager, iA3, privateDnsConflictManager);
        ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).configurationHolder = dnsFilteringManager;
        dnsFilteringManager = "low-level-settings-blocking-mode";
        dnsFilteringManager = ((api.m3.Threading) threading).b(dnsFilteringManager);
        ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).singleThread = dnsFilteringManager;
        dnsFilteringManager = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) dnsFilteringManager).$init();
        ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).subscriptions = dnsFilteringManager;
        o5 = api.P2.LowLevelPreferencesBlockingModeViewModel$a.$allocate();
        ((api.P2.LowLevelPreferencesBlockingModeViewModel$a) o5).$init(self);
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

    /** a(LP2/a;)Lcom/adguard/android/ui/preferences/catalog/BlockingModeType; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.P2.LowLevelPreferencesBlockingModeViewModel) arg1).blockingModeType;
        return arg1;
    }

    /** b(LP2/a;)Ly/c; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.P2.LowLevelPreferencesBlockingModeViewModel) arg1).dnsFilteringManager;
        return arg1;
    }

    /** c(LP2/a;Lw3/e;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.P2.LowLevelPreferencesBlockingModeViewModel) arg1).h(arg2);
        return;
    }

    /** d(LP2/a;Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;Lw3/c;)V */
    public static void d(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.P2.LowLevelPreferencesBlockingModeViewModel) arg1).j(arg2, arg3);
        return;
    }

    /** e(LP2/a;Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.P2.LowLevelPreferencesBlockingModeViewModel) arg1).blockingModeType = arg2;
        return;
    }

    /** h(Lw3/e;)V */
    public static void h(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).singleThread;
        o1 = api.P2.LowLevelPreferencesBlockingModeViewModel$e.$allocate();
        ((api.P2.LowLevelPreferencesBlockingModeViewModel$e) o1).$init(self, event);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** k(LP2/a;Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;Lw3/c;ILjava/lang/Object;)V */
    public static void k(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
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
                    ((api.P2.LowLevelPreferencesBlockingModeViewModel) arg1).j(arg2, arg3);
                    return;
            }
        }
    }

    /** f(Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;)V */
    public static void f(Object self, Object blockingMode) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "blockingMode";
        api.kotlin.jvm.internal.Intrinsics.g(blockingMode, o0);
        o0 = ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).singleThread;
        o1 = api.P2.LowLevelPreferencesBlockingModeViewModel$d.$allocate();
        ((api.P2.LowLevelPreferencesBlockingModeViewModel$d) o1).$init(self, blockingMode);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** g()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).configurationLiveData;
        return o0;
    }

    /** i(Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;)V */
    public static void i(Object self, Object blockingMode) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "blockingMode";
        api.kotlin.jvm.internal.Intrinsics.g(blockingMode, o0);
        o0 = ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).singleThread;
        o1 = api.P2.LowLevelPreferencesBlockingModeViewModel$f.$allocate();
        ((api.P2.LowLevelPreferencesBlockingModeViewModel$f) o1).$init(self, blockingMode);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** j(Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;Lw3/c;)V */
    public static void j(Object self, Object blockingModeType, Object privateDnsState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i2 = 0, i3 = 0, i7 = 0, i8 = 0, i9 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).protectionSettingsManager;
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
                    o0 = ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).dnsFilteringManager;
                    i7 = ((api.y.DnsFilteringManager) o0).d2();
                    if (privateDnsState != null) { block = 5; continue; }
                case 4:
                    privateDnsState = ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).privateDnsConflictManager;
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
                    iA2 = (privateDnsState instanceof api.w3.PrivateDnsConflict$b ? 1 : 0);
                    if (iA2 == 0) { block = 20; continue; }
                case 8:
                    i9 = i3;
                case 9:
                    privateDnsState = api.P2.LowLevelPreferencesBlockingModeViewModel$c.a;
                    i0 = ((api.java.lang.Enum) blockingModeType).ordinal();
                    iA2 = ((int[]) privateDnsState)[i0];
                    if (iA2 == i3) { block = 14; continue; }
                case 10:
                    i0 = 2;
                    if (iA2 != i0) { block = 13; continue; }
                case 11:
                    privateDnsState = ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).dnsFilteringManager;
                    privateDnsState = ((api.y.DnsFilteringManager) privateDnsState).m3();
                case 12:
                    o6 = privateDnsState;
                    block = 15; continue;
                case 13:
                    blockingModeType = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) blockingModeType).$init();
                    throw (Throwable) blockingModeType;
                case 14:
                    privateDnsState = ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).dnsFilteringManager;
                    privateDnsState = ((api.y.DnsFilteringManager) privateDnsState).J1();
                    block = 12; continue;
                case 15:
                    privateDnsState = api.P2.LowLevelPreferencesBlockingModeViewModel$b.$allocate();
                    o0 = ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).dnsFilteringManager;
                    o10 = ((api.y.DnsFilteringManager) o0).W();
                    o0 = ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).dnsFilteringManager;
                    o11 = ((api.y.DnsFilteringManager) o0).B();
                    if (i7 == 0) { block = 19; continue; }
                case 16:
                    if (i9 != 0) { block = 19; continue; }
                case 17:
                    if (i8 != 0) { block = 19; continue; }
                case 18:
                    i2 = i3;
                case 19:
                    o12 = api.X4.ViewColorStrategyExtensions.j(i2);
                    o4 = privateDnsState;
                    o5 = blockingModeType;
                    ((api.P2.LowLevelPreferencesBlockingModeViewModel$b) o4).$init(o5, o6, i7, i8, i9, o10, o11, o12);
                    blockingModeType = ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).configurationHolder;
                    ((api.C5.OptionalHolder) blockingModeType).e(privateDnsState);
                    blockingModeType = ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).configurationLiveData;
                    privateDnsState = ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) blockingModeType).postValue(privateDnsState);
                    return;
                case 20:
                    blockingModeType = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) blockingModeType).$init();
                    throw (Throwable) blockingModeType;
            }
        }
    }

    /** l(I)Lcom/adguard/android/ui/preferences/catalog/BlockingModeType; */
    public static Object l(Object self, int code) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.preferences.catalog.BlockingModeType.Companion;
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    oA1 = api.x5.Countable$a.ofOrNull$default(o0, code, o1, i2, o1);
                    oA1 = bridge.Runtime.cast(oA1, api.com.adguard.android.ui.preferences.catalog.BlockingModeType.class);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    oA1 = api.com.adguard.android.ui.preferences.catalog.BlockingModeType.AdBlockRules;
                case 2:
                    return oA1;
            }
        }
    }

    /** m(Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V */
    public static void m(Object self, Object blockingModeType, Object blockingMode) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "blockingModeType";
        api.kotlin.jvm.internal.Intrinsics.g(blockingModeType, o0);
        o0 = "blockingMode";
        api.kotlin.jvm.internal.Intrinsics.g(blockingMode, o0);
        o0 = ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).singleThread;
        o1 = api.P2.LowLevelPreferencesBlockingModeViewModel$g.$allocate();
        ((api.P2.LowLevelPreferencesBlockingModeViewModel$g) o1).$init(blockingModeType, self, blockingMode);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** n(Ljava/lang/String;)V */
    public static void n(Object self, Object address) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "address";
        api.kotlin.jvm.internal.Intrinsics.g(address, o0);
        o0 = ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).singleThread;
        o1 = api.P2.LowLevelPreferencesBlockingModeViewModel$h.$allocate();
        ((api.P2.LowLevelPreferencesBlockingModeViewModel$h) o1).$init(self, address);
        address = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) address).c();
        return;
    }

    /** o(Ljava/lang/String;)V */
    public static void o(Object self, Object address) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "address";
        api.kotlin.jvm.internal.Intrinsics.g(address, o0);
        o0 = ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).singleThread;
        o1 = api.P2.LowLevelPreferencesBlockingModeViewModel$i.$allocate();
        ((api.P2.LowLevelPreferencesBlockingModeViewModel$i) o1).$init(self, address);
        address = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) address).c();
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).bus;
        o1 = ((api.P2.LowLevelPreferencesBlockingModeViewModel) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        return;
    }
}
