package lowered.I2;

/** AppDetailsViewModel.kt (I2.i) */
public final class AppDetailsViewModel {
    /** LI2/i$d; */
    public static Object t;
    /** LC3/n; */
    public static Object u;
    /** Landroid/content/Context; */
    public Object context;
    /** Lr/a; */
    public Object browsersManager;
    /** LI0/d; */
    public Object outboundProxyManager;
    /** Ln0/b; */
    public Object integrationManager;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** LK0/a; */
    public Object plusManager;
    /** LH/x; */
    public Object firewallManager;
    /** Lh/d; */
    public Object appsProvider;
    /** LJ/i; */
    public Object httpsFilteringManager;
    /** Lc1/n; */
    public Object statisticsManager;
    /** Lj1/c; */
    public Object uiSettingsManager;
    /** Lm3/e; */
    public Object bus;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** Lm3/L; */
    public Object singleThread;
    public String packageName;
    /** Ljava/lang/Integer; */
    public Object uid;
    /** LJ/h; */
    public Object checker;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.AppDetailsViewModel$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.AppDetailsViewModel$d) o0).$init(o1);
        api.I2.AppDetailsViewModel.t = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.I2.AppDetailsViewModel.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.I2.AppDetailsViewModel.u = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lr/a;LI0/d;Ln0/b;Lcom/adguard/android/management/filtering/a;LK0/a;LH/x;Lh/d;LJ/i;Lc1/n;Lj1/c;Lm3/e;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object context, Object browsersManager, Object outboundProxyManager, Object integrationManager, Object filteringManager, Object plusManager, Object firewallManager, Object appsProvider, Object httpsFilteringManager, Object statisticsManager, Object uiSettingsManager, Object bus, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null;
        int iA4 = 0, iA5 = 0, iA6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "browsersManager";
        api.kotlin.jvm.internal.Intrinsics.g(browsersManager, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.Intrinsics.g(outboundProxyManager, o0);
        o0 = "integrationManager";
        api.kotlin.jvm.internal.Intrinsics.g(integrationManager, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.g(plusManager, o0);
        o0 = "firewallManager";
        api.kotlin.jvm.internal.Intrinsics.g(firewallManager, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(appsProvider, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(httpsFilteringManager, o0);
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.Intrinsics.g(statisticsManager, o0);
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(uiSettingsManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.M5.TelemetryViewModel) self).$init(eventsManager);
        ((api.I2.AppDetailsViewModel) self).context = context;
        ((api.I2.AppDetailsViewModel) self).browsersManager = browsersManager;
        ((api.I2.AppDetailsViewModel) self).outboundProxyManager = outboundProxyManager;
        ((api.I2.AppDetailsViewModel) self).integrationManager = integrationManager;
        ((api.I2.AppDetailsViewModel) self).filteringManager = filteringManager;
        ((api.I2.AppDetailsViewModel) self).plusManager = plusManager;
        ((api.I2.AppDetailsViewModel) self).firewallManager = firewallManager;
        ((api.I2.AppDetailsViewModel) self).appsProvider = appsProvider;
        ((api.I2.AppDetailsViewModel) self).httpsFilteringManager = httpsFilteringManager;
        ((api.I2.AppDetailsViewModel) self).statisticsManager = statisticsManager;
        ((api.I2.AppDetailsViewModel) self).uiSettingsManager = uiSettingsManager;
        ((api.I2.AppDetailsViewModel) self).bus = bus;
        context = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) context).$init();
        ((api.I2.AppDetailsViewModel) self).configurationLiveData = context;
        context = "app-details";
        context = ((api.m3.Threading) threading).b(context);
        ((api.I2.AppDetailsViewModel) self).singleThread = context;
        context = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) context).$init();
        ((api.I2.AppDetailsViewModel) self).subscriptions = context;
        firewallManager = api.I2.AppDetailsViewModel$a.$allocate();
        ((api.I2.AppDetailsViewModel$a) firewallManager).$init(self);
        browsersManager = api.N0.FunctionalityAvailableStateChanged.class;
        outboundProxyManager = api.kotlin.jvm.internal.Reflection.b(browsersManager);
        iA4 = 0;
        integrationManager = null;
        iA5 = 0;
        filteringManager = null;
        iA6 = 1;
        browsersManager = bus;
        browsersManager = ((api.m3.Bus$e) browsersManager).b(outboundProxyManager, iA4, iA5, iA6, firewallManager);
        ((api.java.util.ArrayList) context).add(browsersManager);
        return;
    }

    /** c(LI2/i;)LJ/h; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.AppDetailsViewModel) arg1).checker;
        return arg1;
    }

    /** d(LI2/i;)Lcom/adguard/android/management/filtering/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.AppDetailsViewModel) arg1).filteringManager;
        return arg1;
    }

    /** e(LI2/i;)LH/x; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.I2.AppDetailsViewModel) arg1).firewallManager;
        return arg1;
    }

    /** f(LI2/i;)LJ/i; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.I2.AppDetailsViewModel) arg1).httpsFilteringManager;
        return arg1;
    }

    /** g(LI2/i;)LI0/d; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.I2.AppDetailsViewModel) arg1).outboundProxyManager;
        return arg1;
    }

    /** h(LI2/i;)Ljava/lang/Integer; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.I2.AppDetailsViewModel) arg1).uid;
        return arg1;
    }

    /** i(LI2/i;LN0/d;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.I2.AppDetailsViewModel) arg1).u(arg2);
        return;
    }

    /** j(LI2/i;I)V */
    public static void j(Object arg1, int arg2) throws Throwable {
        ((api.I2.AppDetailsViewModel) arg1).v(arg2);
        return;
    }

    /** k(LI2/i;LJ/h;)V */
    public static void k(Object arg1, Object arg2) throws Throwable {
        ((api.I2.AppDetailsViewModel) arg1).checker = arg2;
        return;
    }

    /** l(LI2/i;Ljava/lang/Integer;)V */
    public static void l(Object arg1, Object arg2) throws Throwable {
        ((api.I2.AppDetailsViewModel) arg1).uid = arg2;
        return;
    }

    /** s(I)Z */
    public static int s(Object self, int uid) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AppDetailsViewModel) self).checker;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.J.HttpsFilteringChecker) o0).c(uid, i1, i1);
                    block = 3; continue;
                case 2:
                    oA1 = api.I2.AppDetailsViewModel.u;
                    o0 = "Checker for \'filter HTTPS traffic\' doesn\'t exist\'";
                    ((api.C3.Logger) oA1).warn(o0);
                case 3:
                    return i1;
            }
        }
    }

    /** u(LN0/d;)V */
    public static void u(Object self, Object event) throws Throwable {
        Object o0 = null;
        event = ((api.I2.AppDetailsViewModel) self).singleThread;
        o0 = api.I2.AppDetailsViewModel$k.$allocate();
        ((api.I2.AppDetailsViewModel$k) o0).$init(self);
        ((api.m3.WorkExecutor$P) event).d(o0);
        return;
    }

    /** v(I)V */
    public static void v(Object self, int uid) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o20 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i21 = 0, i22 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = uid;
                    o2 = ((api.I2.AppDetailsViewModel) o0).appsProvider;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    o2 = api.h.ManagedAppsProvider$a.a(o2, i3, i4, o5);
                    o6 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o6).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 1:
                    i7 = ((api.java.util.Iterator) o2).hasNext();
                    if (i7 == 0) { block = 4; continue; }
                case 2:
                    o7 = ((api.java.util.Iterator) o2).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.h.AppsProvider$d.class);
                    i8 = ((api.h.AppsProvider$d) o8).c();
                    if (i8 != i1) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o6).add(o7);
                    block = 1; continue;
                case 4:
                    o2 = api.x3.CollectionExtensions.b(o6);
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    o1 = ((api.I2.AppDetailsViewModel) o0).configurationLiveData;
                    o2 = api.I2.AppDetailsViewModel$e$a.a;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
                case 6:
                    o6 = api.f7.q.l0(o2);
                    o6 = bridge.Runtime.cast(o6, api.h.AppsProvider$d.class);
                    o8 = ((api.h.AppsProvider$d) o6).b();
                    ((api.I2.AppDetailsViewModel) o0).packageName = o8;
                    o6 = ((api.java.lang.Iterable) o2).iterator();
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 != 0) { block = 8; continue; }
                case 7:
                    o20 = o5;
                    block = 13; continue;
                case 8:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.h.AppsProvider$d.class);
                    o7 = ((api.h.AppsProvider$d) o7).b();
                case 9:
                    i9 = ((api.java.util.Iterator) o6).hasNext();
                    if (i9 == 0) { block = 12; continue; }
                case 10:
                    o9 = ((api.java.util.Iterator) o6).next();
                    o9 = bridge.Runtime.cast(o9, api.h.AppsProvider$d.class);
                    o9 = ((api.h.AppsProvider$d) o9).b();
                    i10 = ((api.java.lang.Comparable) o7).compareTo(o9);
                    if (i10 <= 0) { block = 9; continue; }
                case 11:
                    o7 = o9;
                    block = 9; continue;
                case 12:
                    o20 = o7;
                case 13:
                    o6 = ((api.I2.AppDetailsViewModel) o0).browsersManager;
                    i6 = ((api.r.BrowsersManager) o6).a(o8);
                    if (i6 != 0) { block = 17; continue; }
                case 14:
                    o6 = ((api.I2.AppDetailsViewModel) o0).plusManager;
                    i7 = 3;
                    o6 = api.K0.PlusManager$b.a(o6, o5, o5, i7, o5);
                    i6 = api.M0.PlusStateExtensions.a(o6);
                    if (i6 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i14 = i3;
                    block = 18; continue;
                case 17:
                    i14 = i4;
                case 18:
                    o6 = ((api.I2.AppDetailsViewModel) o0).httpsFilteringManager;
                    o6 = ((api.J.HttpsFilteringManager) o6).B4();
                    o7 = ((api.I2.AppDetailsViewModel) o0).httpsFilteringManager;
                    o7 = ((api.J.HttpsFilteringManager) o7).B8(o8);
                    o9 = ((api.I2.AppDetailsViewModel) o0).filteringManager;
                    o9 = ((api.com.adguard.android.management.filtering.FilteringManager) o9).L8(o8);
                    o10 = ((api.I2.AppDetailsViewModel) o0).filteringManager;
                    o10 = ((api.com.adguard.android.management.filtering.FilteringManager) o10).Sa(o8);
                    o11 = ((api.I2.AppDetailsViewModel) o0).httpsFilteringManager;
                    i11 = ((api.J.HttpsFilteringManager) o11).y7(o8);
                    o12 = api.I5.Scp343.a;
                    o12 = ((api.I5.Scp343) o12).f();
                    if (o10 == null) { block = 20; continue; }
                case 19:
                    o13 = api.I2.AppDetailsViewModel$b$a.a;
                    o26 = o13;
                    block = 21; continue;
                case 20:
                    o26 = o5;
                case 21:
                    if (o9 == null) { block = 23; continue; }
                case 22:
                    o13 = api.I2.AppDetailsViewModel$h$a.a;
                    o27 = o13;
                    block = 24; continue;
                case 23:
                    o27 = o5;
                case 24:
                    if (o9 == null) { block = 31; continue; }
                case 25:
                    o10 = ((api.D1.FilteringExclusion) o9).b();
                    if (o10 == null) { block = 29; continue; }
                case 26:
                    i10 = api.N8.o.y(o10);
                    if (i10 == 0) { block = 28; continue; }
                case 27:
                    block = 29; continue;
                case 28:
                    o10 = api.I2.AppDetailsViewModel$g$a.$allocate();
                    o9 = ((api.D1.FilteringExclusion) o9).b();
                    ((api.I2.AppDetailsViewModel$g$a) o10).$init(o9);
                    o24 = o10;
                    block = 38; continue;
                case 29:
                    o9 = api.I2.AppDetailsViewModel$g$b.a;
                case 30:
                    o24 = o9;
                    block = 38; continue;
                case 31:
                    if (o10 == null) { block = 37; continue; }
                case 32:
                    o9 = ((api.D1.FilteringExclusion) o10).b();
                    if (o9 == null) { block = 36; continue; }
                case 33:
                    i9 = api.N8.o.y(o9);
                    if (i9 == 0) { block = 35; continue; }
                case 34:
                    block = 36; continue;
                case 35:
                    o9 = api.I2.AppDetailsViewModel$g$a.$allocate();
                    o10 = ((api.D1.FilteringExclusion) o10).b();
                    ((api.I2.AppDetailsViewModel$g$a) o9).$init(o10);
                    block = 30; continue;
                case 36:
                    o9 = api.I2.AppDetailsViewModel$g$b.a;
                    block = 30; continue;
                case 37:
                    o24 = o5;
                case 38:
                    i9 = ((api.J.HttpsFilteringState) o6).getHttpsFilteringEnabled();
                    if (i9 == 0) { block = 55; continue; }
                case 39:
                    i9 = ((api.J.HttpsFilteringState) o6).getCertificateInstalled();
                    if (i9 != 0) { block = 41; continue; }
                case 40:
                    block = 55; continue;
                case 41:
                    if (o7 == null) { block = 48; continue; }
                case 42:
                    o5 = ((api.D1.FilteringExclusion) o7).b();
                    if (o5 == null) { block = 47; continue; }
                case 43:
                    i5 = api.N8.o.y(o5);
                    if (i5 == 0) { block = 45; continue; }
                case 44:
                    block = 47; continue;
                case 45:
                    o5 = api.I2.AppDetailsViewModel$f$a.$allocate();
                    o6 = ((api.D1.FilteringExclusion) o7).b();
                    ((api.I2.AppDetailsViewModel$f$a) o5).$init(o6);
                case 46:
                    o25 = o5;
                    block = 56; continue;
                case 47:
                    o5 = api.I2.AppDetailsViewModel$f$b.a;
                    block = 46; continue;
                case 48:
                    if (i11 == 0) { block = 50; continue; }
                case 49:
                    block = 46; continue;
                case 50:
                    i7 = (o12 instanceof api.I5.RootState$a ? 1 : 0);
                    if (i7 == 0) { block = 52; continue; }
                case 51:
                    o5 = api.I2.AppDetailsViewModel$f$d.a;
                    block = 46; continue;
                case 52:
                    i6 = ((api.J.HttpsFilteringState) o6).getCertificateInSystemStore();
                    if (i6 == 0) { block = 54; continue; }
                case 53:
                    block = 49; continue;
                case 54:
                    o5 = api.I2.AppDetailsViewModel$f$e.a;
                    block = 46; continue;
                case 55:
                    o5 = api.I2.AppDetailsViewModel$f$c.a;
                    block = 46; continue;
                case 56:
                    o5 = api.I2.AppDetailsViewModel$e$b.$allocate();
                    o6 = ((api.I2.AppDetailsViewModel) o0).context;
                    o9 = api.g.AppExtensions.a(o2, o6);
                    o2 = ((api.I2.AppDetailsViewModel) o0).outboundProxyManager;
                    i10 = ((api.I0.OutboundProxyManager) o2).S4(i1);
                    i2 = ((api.I2.AppDetailsViewModel) self).r(uid);
                    if (i2 == 0) { block = 59; continue; }
                case 57:
                    if (i14 == 0) { block = 59; continue; }
                case 58:
                    i11 = i4;
                    block = 60; continue;
                case 59:
                    i11 = i3;
                case 60:
                    i12 = ((api.I2.AppDetailsViewModel) self).t(uid);
                    i13 = ((api.I2.AppDetailsViewModel) self).s(uid);
                    o2 = ((api.I2.AppDetailsViewModel) o0).firewallManager;
                    i15 = ((api.H.FirewallManager) o2).J8(i1);
                    o2 = ((api.I2.AppDetailsViewModel) o0).firewallManager;
                    i16 = ((api.H.FirewallManager) o2).N4(i1);
                    o2 = ((api.I2.AppDetailsViewModel) o0).firewallManager;
                    i17 = ((api.H.FirewallManager) o2).gb(i1);
                    o2 = ((api.I2.AppDetailsViewModel) o0).firewallManager;
                    i18 = ((api.H.FirewallManager) o2).R6(i1);
                    o2 = ((api.I2.AppDetailsViewModel) o0).firewallManager;
                    i19 = ((api.H.FirewallManager) o2).Z4(i1);
                    o1 = ((api.I2.AppDetailsViewModel) o0).outboundProxyManager;
                    i21 = ((api.I0.OutboundProxyManager) o1).f0();
                    o1 = ((api.I2.AppDetailsViewModel) o0).integrationManager;
                    o1 = ((api.n0.IntegrationManager) o1).d5();
                    o2 = api.e3.IntegrationInfo$d.b;
                    i22 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    o1 = ((api.I2.AppDetailsViewModel) o0).context;
                    o23 = ((api.I2.AppDetailsViewModel) o0).n(o1, o8);
                    o28 = ((api.I2.AppDetailsViewModel) o0).o(o8);
                    o7 = o5;
                    ((api.I2.AppDetailsViewModel$e$b) o7).$init(o8, o9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, o20, i21, i22, o23, o24, o25, o26, o27, o28);
                    o1 = ((api.I2.AppDetailsViewModel) o0).configurationLiveData;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o5);
                    return;
            }
        }
    }

    /** m(Z)V */
    public static void m(Object self, int filterHttpsTraffic) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AppDetailsViewModel) self).singleThread;
        o1 = api.I2.AppDetailsViewModel$i.$allocate();
        ((api.I2.AppDetailsViewModel$i) o1).$init(self, filterHttpsTraffic);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** n(Landroid/content/Context;Ljava/lang/String;)LI2/i$c; */
    public static Object n(Object self, Object context, Object packageName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l8 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.I2.AppDetailsViewModel.u;
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        context = ((api.android.content.Context) context).getPackageManager();
                        i2 = 0;
                        o2 = null;
                        context = ((api.android.content.pm.PackageManager) context).getPackageInfo(packageName, i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    context = caughtError;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to get package info for package name: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(packageName);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).error(o2, context);
                    context = o1;
                case 4:
                    if (context != null) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    o0 = ((api.android.content.pm.PackageInfo) context).applicationInfo;
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    return o1;
                case 8:
                    o6 = ((api.android.content.pm.PackageInfo) context).versionName;
                    if (o6 != null) { block = 10; continue; }
                case 9:
                    return o1;
                case 10:
                    i1 = ((api.android.content.pm.ApplicationInfo) o0).category;
                    i4 = ((api.android.content.pm.ApplicationInfo) o0).targetSdkVersion;
                    i3 = ((api.android.content.pm.ApplicationInfo) o0).uid;
                    l8 = ((api.android.content.pm.PackageInfo) context).getLongVersionCode();
                    context = api.I2.AppDetailsViewModel$c.$allocate();
                    o5 = api.java.lang.Integer.valueOf(i1);
                    o2 = context;
                    o7 = packageName;
                    ((api.I2.AppDetailsViewModel$c) o2).$init(i3, i4, o5, o6, o7, l8);
                    return context;
            }
        }
    }

    /** o(Ljava/lang/String;)Lc1/j; */
    public static Object o(Object self, Object packageName) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AppDetailsViewModel) self).uiSettingsManager;
        o0 = ((api.j1.UiSettingsManager) o0).F2();
        o1 = ((api.I2.AppDetailsViewModel) self).statisticsManager;
        o0 = api.g.DatePeriodExtensions.b(o0);
        packageName = ((api.c1.n) o1).T(o0, packageName);
        packageName = ((api.c1.ApplicationStatistics) packageName).a();
        return packageName;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.M5.ViewModel) self).onCleared();
        o0 = ((api.I2.AppDetailsViewModel) self).bus;
        o1 = ((api.I2.AppDetailsViewModel) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** p()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AppDetailsViewModel) self).configurationLiveData;
        return o0;
    }

    /** q(I)V */
    public static void q(Object self, int uid) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AppDetailsViewModel) self).singleThread;
        o1 = api.I2.AppDetailsViewModel$j.$allocate();
        ((api.I2.AppDetailsViewModel$j) o1).$init(self, uid);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** r(I)Z */
    public static int r(Object self, int uid) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AppDetailsViewModel) self).filteringManager;
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).C1();
                    oA1 = api.java.lang.Integer.valueOf(uid);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.F.FilteringPermissionsBundle.class);
                    if (oA1 == null) { block = 3; continue; }
                case 1:
                    oA1 = ((api.z1.PersistentFilteringPermissionsBundle) oA1).getBlockAds();
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    uid = ((api.java.lang.Boolean) oA1).booleanValue();
                    block = 4; continue;
                case 3:
                    uid = 1;
                case 4:
                    return uid;
            }
        }
    }

    /** t(I)Z */
    public static int t(Object self, int uid) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AppDetailsViewModel) self).filteringManager;
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).C1();
                    oA1 = api.java.lang.Integer.valueOf(uid);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.F.FilteringPermissionsBundle.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    uid = ((api.F.FilteringPermissionsBundle) oA1).j();
                    block = 3; continue;
                case 2:
                    uid = 1;
                case 3:
                    return uid;
            }
        }
    }

    /** w(ZZZZZ)V */
    public static void w(Object self, int routing, int filtering, int httpsFiltering, int proxyRouting, int firewall) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = ((api.I2.AppDetailsViewModel) self).singleThread;
        o8 = api.I2.AppDetailsViewModel$l.$allocate();
        o1 = o8;
        o2 = self;
        i3 = routing;
        i4 = filtering;
        i5 = httpsFiltering;
        i6 = proxyRouting;
        i7 = firewall;
        ((api.I2.AppDetailsViewModel$l) o1).$init(o2, i3, i4, i5, i6, i7);
        ((api.m3.WorkExecutor$P) o0).d(o8);
        return;
    }

    /** x(Z)V */
    public static void x(Object self, int blockAds) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AppDetailsViewModel) self).singleThread;
        o1 = api.I2.AppDetailsViewModel$m.$allocate();
        ((api.I2.AppDetailsViewModel$m) o1).$init(self, blockAds);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** y(Z)V */
    public static void y(Object self, int filterTrafficAllowed) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AppDetailsViewModel) self).singleThread;
        o1 = api.I2.AppDetailsViewModel$n.$allocate();
        ((api.I2.AppDetailsViewModel$n) o1).$init(self, filterTrafficAllowed);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** z(Z)V */
    public static void z(Object self, int processThroughOutboundProxy) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AppDetailsViewModel) self).singleThread;
        o1 = api.I2.AppDetailsViewModel$o.$allocate();
        ((api.I2.AppDetailsViewModel$o) o1).$init(self, processThroughOutboundProxy);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
