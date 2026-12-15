package lowered.I2;

/** DeveloperToolsViewModel.kt (I2.s) */
public final class DeveloperToolsViewModel {
    /** LI2/s$a; */
    public static Object s;
    /** Lv/a; */
    public Object devSettingsManager;
    /** La1/a; */
    public Object settingsManager;
    /** LL/q; */
    public Object storageImpExManager;
    /** LJ/i; */
    public Object httpsFilteringManager;
    /** LZ0/a; */
    public Object samsungPayManager;
    /** LH/x; */
    public Object firewallManager;
    /** LQ0/a; */
    public Object processManager;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** LI0/d; */
    public Object outboundProxyManager;
    /** Ly/c; */
    public Object dnsFilteringManager;
    /** LC/d; */
    public Object extensionsManager;
    /** LK0/a; */
    public Object plusManager;
    /** LD1/h; */
    public Object links;
    /** Lh/g; */
    public Object logLevelManager;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** LC5/b; */
    public Object configurationHolder;
    /** Lm3/L; */
    public Object singleThread;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.DeveloperToolsViewModel$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.DeveloperToolsViewModel$a) o0).$init(o1);
        api.I2.DeveloperToolsViewModel.s = o0;
        return;
    }

    /** <init>(Lv/a;La1/a;LL/q;LJ/i;LZ0/a;LH/x;LQ0/a;Lcom/adguard/android/management/filtering/a;LI0/d;Ly/c;LC/d;LK0/a;LD1/h;Lh/g;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object devSettingsManager, Object settingsManager, Object storageImpExManager, Object httpsFilteringManager, Object samsungPayManager, Object firewallManager, Object processManager, Object filteringManager, Object outboundProxyManager, Object dnsFilteringManager, Object extensionsManager, Object plusManager, Object links, Object logLevelManager, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i2 = 0, i3 = 0;
        o0 = self;
        o1 = devSettingsManager;
        o2 = settingsManager;
        o3 = storageImpExManager;
        o4 = httpsFilteringManager;
        o5 = samsungPayManager;
        o6 = firewallManager;
        o7 = processManager;
        o8 = filteringManager;
        o9 = outboundProxyManager;
        o10 = dnsFilteringManager;
        o11 = extensionsManager;
        o12 = plusManager;
        o13 = links;
        o14 = logLevelManager;
        o15 = eventsManager;
        o0 = "devSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(o2, o0);
        o0 = "storageImpExManager";
        api.kotlin.jvm.internal.Intrinsics.g(o3, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(o4, o0);
        o0 = "samsungPayManager";
        api.kotlin.jvm.internal.Intrinsics.g(o5, o0);
        o0 = "firewallManager";
        api.kotlin.jvm.internal.Intrinsics.g(o6, o0);
        o0 = "processManager";
        api.kotlin.jvm.internal.Intrinsics.g(o7, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(o8, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.Intrinsics.g(o9, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(o10, o0);
        o0 = "extensionsManager";
        api.kotlin.jvm.internal.Intrinsics.g(o11, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.g(o12, o0);
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(o13, o0);
        o0 = "logLevelManager";
        api.kotlin.jvm.internal.Intrinsics.g(o14, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "threading";
        o14 = threading;
        api.kotlin.jvm.internal.Intrinsics.g(o14, o0);
        o0 = self;
        ((api.M5.TelemetryViewModel) o0).$init(o15);
        ((api.I2.DeveloperToolsViewModel) o0).devSettingsManager = o1;
        ((api.I2.DeveloperToolsViewModel) o0).settingsManager = o2;
        ((api.I2.DeveloperToolsViewModel) o0).storageImpExManager = o3;
        ((api.I2.DeveloperToolsViewModel) o0).httpsFilteringManager = o4;
        ((api.I2.DeveloperToolsViewModel) o0).samsungPayManager = o5;
        ((api.I2.DeveloperToolsViewModel) o0).firewallManager = o6;
        ((api.I2.DeveloperToolsViewModel) o0).processManager = o7;
        ((api.I2.DeveloperToolsViewModel) o0).filteringManager = o8;
        ((api.I2.DeveloperToolsViewModel) o0).outboundProxyManager = o9;
        ((api.I2.DeveloperToolsViewModel) o0).dnsFilteringManager = o10;
        ((api.I2.DeveloperToolsViewModel) o0).extensionsManager = o11;
        ((api.I2.DeveloperToolsViewModel) o0).plusManager = o12;
        ((api.I2.DeveloperToolsViewModel) o0).links = o13;
        o1 = logLevelManager;
        ((api.I2.DeveloperToolsViewModel) o0).logLevelManager = o1;
        o1 = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) o1).$init();
        ((api.I2.DeveloperToolsViewModel) o0).configurationLiveData = o1;
        o1 = api.C5.OptionalHolder.$allocate();
        i2 = 0;
        o2 = null;
        i3 = 1;
        ((api.C5.OptionalHolder) o1).$init(o2, i3, o2);
        ((api.I2.DeveloperToolsViewModel) o0).configurationHolder = o1;
        o1 = "developer_tools_view_model";
        o1 = ((api.m3.Threading) o14).b(o1);
        ((api.I2.DeveloperToolsViewModel) o0).singleThread = o1;
        return;
    }

    /** c(LI2/s;)Ly/c; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.DeveloperToolsViewModel) arg1).dnsFilteringManager;
        return arg1;
    }

    /** d(LI2/s;)LC/d; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.DeveloperToolsViewModel) arg1).extensionsManager;
        return arg1;
    }

    /** e(LI2/s;)Lcom/adguard/android/management/filtering/a; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.I2.DeveloperToolsViewModel) arg1).filteringManager;
        return arg1;
    }

    /** f(LI2/s;)LH/x; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.I2.DeveloperToolsViewModel) arg1).firewallManager;
        return arg1;
    }

    /** g(LI2/s;)Lh/g; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.I2.DeveloperToolsViewModel) arg1).logLevelManager;
        return arg1;
    }

    /** h(LI2/s;)LI0/d; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.I2.DeveloperToolsViewModel) arg1).outboundProxyManager;
        return arg1;
    }

    /** i(LI2/s;)V */
    public static void i(Object arg1) throws Throwable {
        ((api.I2.DeveloperToolsViewModel) arg1).m();
        return;
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o13 = null, o15 = null, o16 = null, o18 = null, o20 = null, o21 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i22 = 0, i23 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.I2.DeveloperToolsViewModel) o0).plusManager;
                    i2 = 0;
                    o2 = null;
                    i3 = 3;
                    o1 = api.K0.PlusManager$b.a(o1, o2, o2, i3, o2);
                    i14 = api.M0.PlusStateExtensions.a(o1);
                    o1 = ((api.I2.DeveloperToolsViewModel) o0).processManager;
                    i12 = ((api.Q0.ProcessManager) o1).b();
                    o1 = ((api.I2.DeveloperToolsViewModel) o0).filteringManager;
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getAnnoyanceFilterIdsWithConsentReceived();
                    o2 = ((api.I2.DeveloperToolsViewModel) o0).filteringManager;
                    o3 = api.com.adguard.android.model.filter.FilterGroup.Annoyances;
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManager) o2).X5(o3);
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 4; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.p1.FilterWithMeta.class);
                    o5 = ((api.p1.FilterWithMeta) o5).c();
                    i5 = ((api.p1.FilterMeta) o5).a();
                    if (i5 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o3).add(o4);
                    block = 1; continue;
                case 4:
                    o15 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o15).$init();
                    o2 = ((api.java.lang.Iterable) o3).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    i4 = 1;
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.p1.FilterWithMeta.class);
                    i5 = ((api.p1.FilterWithMeta) o5).b();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    i5 = ((api.java.util.Set) o1).contains(o5);
                    i4 = i4 ^ i5;
                    if (i4 == 0) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o15).add(o3);
                    block = 5; continue;
                case 8:
                    o1 = ((api.I2.DeveloperToolsViewModel) o0).configurationHolder;
                    o13 = api.I2.DeveloperToolsViewModel$b.$allocate();
                    o2 = ((api.I2.DeveloperToolsViewModel) o0).settingsManager;
                    o3 = ((api.a1.SettingsManager) o2).getLogLevel();
                    o2 = ((api.I2.DeveloperToolsViewModel) o0).devSettingsManager;
                    o5 = ((api.v.DevSettingsManager) o2).b();
                    o2 = ((api.I2.DeveloperToolsViewModel) o0).filteringManager;
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManager) o2).getWriteHar();
                    o2 = ((api.I2.DeveloperToolsViewModel) o0).devSettingsManager;
                    i7 = ((api.v.DevSettingsManager) o2).c();
                    o2 = ((api.I2.DeveloperToolsViewModel) o0).outboundProxyManager;
                    i8 = ((api.I0.OutboundProxyManager) o2).f0();
                    o2 = ((api.I2.DeveloperToolsViewModel) o0).filteringManager;
                    i9 = ((api.com.adguard.android.management.filtering.FilteringManager) o2).getUserFiltersEnabled();
                    o2 = ((api.I2.DeveloperToolsViewModel) o0).filteringManager;
                    i10 = ((api.com.adguard.android.management.filtering.FilteringManager) o2).getAdBlockingEnabled();
                    o2 = ((api.I2.DeveloperToolsViewModel) o0).dnsFilteringManager;
                    i11 = ((api.y.DnsFilteringManager) o2).i3();
                    o2 = ((api.I2.DeveloperToolsViewModel) o0).dnsFilteringManager;
                    i18 = ((api.y.DnsFilteringManager) o2).d();
                    o2 = ((api.I2.DeveloperToolsViewModel) o0).firewallManager;
                    i2 = ((api.H.FirewallManager) o2).G2();
                    i16 = 0;
                    o16 = null;
                    if (i2 == 0) { block = 11; continue; }
                case 9:
                    if (i12 == 0) { block = 11; continue; }
                case 10:
                    i22 = i4;
                    block = 12; continue;
                case 11:
                    i22 = i16;
                case 12:
                    o2 = ((api.I2.DeveloperToolsViewModel) o0).extensionsManager;
                    i2 = ((api.C.d) o2).V0();
                    if (i2 == 0) { block = 15; continue; }
                case 13:
                    if (i14 == 0) { block = 15; continue; }
                case 14:
                    i23 = i4;
                    block = 16; continue;
                case 15:
                    i23 = i16;
                case 16:
                    o2 = ((api.I2.DeveloperToolsViewModel) o0).filteringManager;
                    i16 = ((api.com.adguard.android.management.filtering.FilteringManager) o2).getStealthModeEnabled();
                    o2 = ((api.I2.DeveloperToolsViewModel) o0).filteringManager;
                    i17 = ((api.com.adguard.android.management.filtering.FilteringManager) o2).getAnnoyancesBlockingEnabled();
                    o2 = ((api.I2.DeveloperToolsViewModel) o0).dnsFilteringManager;
                    i19 = ((api.y.DnsFilteringManager) o2).d2();
                    o2 = ((api.I2.DeveloperToolsViewModel) o0).links;
                    o20 = ((api.D1.Links) o2).i();
                    o2 = ((api.I2.DeveloperToolsViewModel) o0).links;
                    o4 = "developer_tools_view_model";
                    o21 = ((api.D1.Links) o2).m(o4);
                    o2 = o13;
                    o4 = o5;
                    i5 = i6;
                    i6 = i7;
                    i7 = i8;
                    i8 = i9;
                    i9 = i10;
                    i10 = i11;
                    i11 = i18;
                    o0 = o13;
                    i13 = i22;
                    o18 = o15;
                    i15 = i23;
                    ((api.I2.DeveloperToolsViewModel$b) o2).$init(o3, o4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, o18, i19, o20, o21);
                    ((api.C5.OptionalHolder) o1).e(o0);
                    o0 = self;
                    o1 = ((api.I2.DeveloperToolsViewModel) o0).configurationLiveData;
                    o2 = ((api.I2.DeveloperToolsViewModel) o0).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
            }
        }
    }

    /** j()Ljava/lang/String; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.DeveloperToolsViewModel) self).storageImpExManager;
        o0 = ((api.L.StorageImpExManager) o0).a();
        return o0;
    }

    /** k()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.DeveloperToolsViewModel) self).configurationLiveData;
        return o0;
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.DeveloperToolsViewModel) self).singleThread;
        o1 = api.I2.DeveloperToolsViewModel$c.$allocate();
        ((api.I2.DeveloperToolsViewModel$c) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** n(Z)V */
    public static void n(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.DeveloperToolsViewModel) self).singleThread;
        o1 = api.I2.DeveloperToolsViewModel$d.$allocate();
        ((api.I2.DeveloperToolsViewModel$d) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** o(Ljava/util/List;)V */
    public static void o(Object self, Object filterIds) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterIds";
        api.kotlin.jvm.internal.Intrinsics.g(filterIds, o0);
        o0 = ((api.I2.DeveloperToolsViewModel) self).singleThread;
        o1 = api.I2.DeveloperToolsViewModel$e.$allocate();
        ((api.I2.DeveloperToolsViewModel$e) o1).$init(self, filterIds);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** p(Z)V */
    public static void p(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.DeveloperToolsViewModel) self).singleThread;
        o1 = api.I2.DeveloperToolsViewModel$f.$allocate();
        ((api.I2.DeveloperToolsViewModel$f) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** q(Z)V */
    public static void q(Object self, int state) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.DeveloperToolsViewModel) self).singleThread;
        o1 = api.I2.DeveloperToolsViewModel$g.$allocate();
        ((api.I2.DeveloperToolsViewModel$g) o1).$init(self, state);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** r(Z)V */
    public static void r(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.DeveloperToolsViewModel) self).singleThread;
        o1 = api.I2.DeveloperToolsViewModel$h.$allocate();
        ((api.I2.DeveloperToolsViewModel$h) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** s(Z)V */
    public static void s(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.DeveloperToolsViewModel) self).singleThread;
        o1 = api.I2.DeveloperToolsViewModel$i.$allocate();
        ((api.I2.DeveloperToolsViewModel$i) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** t(Z)V */
    public static void t(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.DeveloperToolsViewModel) self).singleThread;
        o1 = api.I2.DeveloperToolsViewModel$j.$allocate();
        ((api.I2.DeveloperToolsViewModel$j) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** u(Lcom/adguard/android/storage/LogLevel;)V */
    public static void u(Object self, Object logLevel) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "logLevel";
        api.kotlin.jvm.internal.Intrinsics.g(logLevel, o0);
        o0 = ((api.I2.DeveloperToolsViewModel) self).singleThread;
        o1 = api.I2.DeveloperToolsViewModel$k.$allocate();
        ((api.I2.DeveloperToolsViewModel$k) o1).$init(self, logLevel);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** v(Z)V */
    public static void v(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.DeveloperToolsViewModel) self).singleThread;
        o1 = api.I2.DeveloperToolsViewModel$l.$allocate();
        ((api.I2.DeveloperToolsViewModel$l) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** w(Z)V */
    public static void w(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.DeveloperToolsViewModel) self).singleThread;
        o1 = api.I2.DeveloperToolsViewModel$m.$allocate();
        ((api.I2.DeveloperToolsViewModel$m) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** x(Z)V */
    public static void x(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.DeveloperToolsViewModel) self).singleThread;
        o1 = api.I2.DeveloperToolsViewModel$n.$allocate();
        ((api.I2.DeveloperToolsViewModel$n) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** y(Z)V */
    public static void y(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.DeveloperToolsViewModel) self).singleThread;
        o1 = api.I2.DeveloperToolsViewModel$o.$allocate();
        ((api.I2.DeveloperToolsViewModel$o) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** z(Z)V */
    public static void z(Object self, int value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.DeveloperToolsViewModel) self).singleThread;
        o1 = api.I2.DeveloperToolsViewModel$p.$allocate();
        ((api.I2.DeveloperToolsViewModel$p) o1).$init(self, value);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
