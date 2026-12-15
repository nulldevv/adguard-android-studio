package lowered.I2;

/** FirewallRuleDetailsViewModel.kt (I2.E) */
public final class FirewallRuleDetailsViewModel {
    /** LI2/E$b; */
    public static Object j;
    /** LC3/n; */
    public static Object k;
    /** LH/x; */
    public Object firewallManager;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** Lh/d; */
    public Object appsProvider;
    /** LQ0/a; */
    public Object processManager;
    /** LD1/h; */
    public Object links;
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
        o0 = api.I2.FirewallRuleDetailsViewModel$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.FirewallRuleDetailsViewModel$b) o0).$init(o1);
        api.I2.FirewallRuleDetailsViewModel.j = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.I2.FirewallRuleDetailsViewModel.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.I2.FirewallRuleDetailsViewModel.k = o0;
        return;
    }

    /** <init>(LH/x;Lcom/adguard/android/management/filtering/a;Lh/d;LQ0/a;LD1/h;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object firewallManager, Object filteringManager, Object appsProvider, Object processManager, Object links, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "firewallManager";
        api.kotlin.jvm.internal.Intrinsics.g(firewallManager, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(appsProvider, o0);
        o0 = "processManager";
        api.kotlin.jvm.internal.Intrinsics.g(processManager, o0);
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(links, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.M5.TelemetryViewModel) self).$init(eventsManager);
        ((api.I2.FirewallRuleDetailsViewModel) self).firewallManager = firewallManager;
        ((api.I2.FirewallRuleDetailsViewModel) self).filteringManager = filteringManager;
        ((api.I2.FirewallRuleDetailsViewModel) self).appsProvider = appsProvider;
        ((api.I2.FirewallRuleDetailsViewModel) self).processManager = processManager;
        ((api.I2.FirewallRuleDetailsViewModel) self).links = links;
        firewallManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) firewallManager).$init();
        ((api.I2.FirewallRuleDetailsViewModel) self).configurationLiveData = firewallManager;
        firewallManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        filteringManager = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) firewallManager).$init(filteringManager, iA3, filteringManager);
        ((api.I2.FirewallRuleDetailsViewModel) self).configurationHolder = firewallManager;
        firewallManager = "firewall_rule_details_view_model";
        firewallManager = ((api.m3.Threading) threading).b(firewallManager);
        ((api.I2.FirewallRuleDetailsViewModel) self).singleThread = firewallManager;
        return;
    }

    /** c(LI2/E;)Lcom/adguard/android/management/filtering/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.FirewallRuleDetailsViewModel) arg1).filteringManager;
        return arg1;
    }

    /** d(LI2/E;)LH/x; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.FirewallRuleDetailsViewModel) arg1).firewallManager;
        return arg1;
    }

    /** e(LI2/E;Landroid/content/Context;IZ)V */
    public static void e(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        ((api.I2.FirewallRuleDetailsViewModel) arg1).k(arg2, arg3, arg4);
        return;
    }

    /** h(I)Z */
    public static int h(Object self, int uid) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.FirewallRuleDetailsViewModel) self).filteringManager;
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

    /** j(LI2/E;Landroid/content/Context;IZILjava/lang/Object;)V */
    public static void j(Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = 1;
                case 2:
                    ((api.I2.FirewallRuleDetailsViewModel) arg1).i(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** l(LI2/E;Landroid/content/Context;IZILjava/lang/Object;)V */
    public static void l(Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = 0;
                    oA3 = null;
                case 2:
                    ((api.I2.FirewallRuleDetailsViewModel) arg1).k(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** f(Landroid/content/Context;Ljava/lang/String;)LI2/E$a; */
    public static Object f(Object self, Object context, Object packageName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l8 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.I2.FirewallRuleDetailsViewModel.k;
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
                    context = api.I2.FirewallRuleDetailsViewModel$a.$allocate();
                    o5 = api.java.lang.Integer.valueOf(i1);
                    o2 = context;
                    o7 = packageName;
                    ((api.I2.FirewallRuleDetailsViewModel$a) o2).$init(i3, i4, o5, o6, o7, l8);
                    return context;
            }
        }
    }

    /** g()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.FirewallRuleDetailsViewModel) self).configurationLiveData;
        return o0;
    }

    /** i(Landroid/content/Context;IZ)V */
    public static void i(Object self, Object context, int uid, int showAddRuleDialogOnRuleAbsence) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = ((api.I2.FirewallRuleDetailsViewModel) self).singleThread;
        o1 = api.I2.FirewallRuleDetailsViewModel$d.$allocate();
        ((api.I2.FirewallRuleDetailsViewModel$d) o1).$init(self, context, uid, showAddRuleDialogOnRuleAbsence);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** k(Landroid/content/Context;IZ)V */
    public static void k(Object self, Object context, int uid, int showAddRuleDialogOnRuleAbsence) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o13 = null, o14 = null, o15 = null, o16 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = context;
                    i7 = uid;
                    o2 = ((api.I2.FirewallRuleDetailsViewModel) o0).links;
                    o3 = "firewall_rule_details_view_model";
                    o14 = ((api.D1.Links) o2).m(o3);
                    o2 = ((api.I2.FirewallRuleDetailsViewModel) o0).appsProvider;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    o2 = api.h.ManagedAppsProvider$a.a(o2, i4, i5, o3);
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 1:
                    i6 = ((api.java.util.Iterator) o2).hasNext();
                    if (i6 == 0) { block = 4; continue; }
                case 2:
                    o6 = ((api.java.util.Iterator) o2).next();
                    o8 = o6;
                    o8 = bridge.Runtime.cast(o8, api.h.AppsProvider$d.class);
                    i8 = ((api.h.AppsProvider$d) o8).c();
                    if (i8 != i7) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o3).add(o6);
                    block = 1; continue;
                case 4:
                    o2 = api.java.util.ArrayList.$allocate();
                    i6 = 10;
                    i6 = api.f7.q.x(o3, i6);
                    ((api.java.util.ArrayList) o2).$init(i6);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 5:
                    i6 = ((api.java.util.Iterator) o3).hasNext();
                    if (i6 == 0) { block = 7; continue; }
                case 6:
                    o6 = ((api.java.util.Iterator) o3).next();
                    o6 = bridge.Runtime.cast(o6, api.h.AppsProvider$d.class);
                    o8 = ((api.h.AppsProvider$d) o6).b();
                    o6 = ((api.h.AppsProvider$d) o6).a();
                    o6 = api.e7.Tuples$t.a(o8, o6);
                    ((api.java.util.Collection) o2).add(o6);
                    block = 5; continue;
                case 7:
                    o2 = api.x3.CollectionExtensions.b(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    o1 = ((api.I2.FirewallRuleDetailsViewModel) o0).configurationHolder;
                    o2 = api.I2.FirewallRuleDetailsViewModel$c$b.$allocate();
                    ((api.I2.FirewallRuleDetailsViewModel$c$b) o2).$init(i7, o14);
                    ((api.C5.OptionalHolder) o1).e(o2);
                    o1 = ((api.I2.FirewallRuleDetailsViewModel) o0).configurationLiveData;
                    o2 = ((api.I2.FirewallRuleDetailsViewModel) o0).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
                case 9:
                    i8 = ((api.I2.FirewallRuleDetailsViewModel) o0).h(i7);
                    o3 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i9 = ((api.H.FirewallManager) o3).J8(i7);
                    o3 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i10 = ((api.H.FirewallManager) o3).N4(i7);
                    o3 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i11 = ((api.H.FirewallManager) o3).gb(i7);
                    o3 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i12 = ((api.H.FirewallManager) o3).R6(i7);
                    o3 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i13 = ((api.H.FirewallManager) o3).Z4(i7);
                    o3 = ((api.I2.FirewallRuleDetailsViewModel) o0).processManager;
                    i17 = ((api.Q0.ProcessManager) o3).b();
                    o3 = ((api.I2.FirewallRuleDetailsViewModel) o0).filteringManager;
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManager) o3).C1();
                    o6 = api.java.lang.Integer.valueOf(uid);
                    o3 = ((api.java.util.Map) o3).get(o6);
                    o3 = bridge.Runtime.cast(o3, api.F.FilteringPermissionsBundle.class);
                    if (o3 == null) { block = 11; continue; }
                case 10:
                    i3 = ((api.F.FilteringPermissionsBundle) o3).j();
                    i18 = i3;
                    block = 12; continue;
                case 11:
                    i18 = i5;
                case 12:
                    o3 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    o3 = ((api.H.FirewallManager) o3).z8();
                    o6 = api.java.lang.Integer.valueOf(uid);
                    o3 = ((api.java.util.Map) o3).get(o6);
                    o6 = o3;
                    o6 = bridge.Runtime.cast(o6, api.H.CustomFirewallRuleBundle.class);
                    o26 = api.H.GlobalFirewallRule.$allocate();
                    o3 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i20 = ((api.H.FirewallManager) o3).lb();
                    o3 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i21 = ((api.H.FirewallManager) o3).D9();
                    o3 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i22 = ((api.H.FirewallManager) o3).R5();
                    o3 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i23 = ((api.H.FirewallManager) o3).z4();
                    o3 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i24 = ((api.H.FirewallManager) o3).u5();
                    o19 = o26;
                    ((api.H.GlobalFirewallRule) o19).$init(i20, i21, i22, i23, i24);
                    o3 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i3 = ((api.H.FirewallManager) o3).G2();
                    o15 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i15 = ((api.H.FirewallManager) o15).Y2();
                    o4 = ((api.I2.FirewallRuleDetailsViewModel) o0).processManager;
                    i4 = ((api.Q0.ProcessManager) o4).b();
                    if (i4 == 0) { block = 17; continue; }
                case 13:
                    if (i3 == 0) { block = 17; continue; }
                case 14:
                    if (i15 == 0) { block = 17; continue; }
                case 15:
                    if (i8 == 0) { block = 17; continue; }
                case 16:
                    i3 = i5;
                    block = 18; continue;
                case 17:
                    i3 = 0;
                    o3 = null;
                case 18:
                    o4 = ((api.I2.FirewallRuleDetailsViewModel) o0).configurationLiveData;
                    o4 = ((api.androidx.lifecycle.LiveData) o4).getValue();
                    o4 = bridge.Runtime.cast(o4, api.C5.OptionalHolder.class);
                    if (o4 == null) { block = 23; continue; }
                case 19:
                    o4 = ((api.C5.OptionalHolder) o4).a();
                    o4 = bridge.Runtime.cast(o4, api.I2.FirewallRuleDetailsViewModel$c.class);
                    if (o4 == null) { block = 23; continue; }
                case 20:
                    i4 = ((api.I2.FirewallRuleDetailsViewModel$c) o4).o();
                    if (i4 != 0) { block = 23; continue; }
                case 21:
                    if (i17 == 0) { block = 23; continue; }
                case 22:
                    o4 = api.z.EventName.FirewallActivated;
                    o15 = api.z.EventRefererPage.CustomFirewallRulesScreen;
                    ((api.M5.TelemetryViewModel) o0).a(o4, o15);
                case 23:
                    o4 = ((api.I2.FirewallRuleDetailsViewModel) o0).configurationHolder;
                    i15 = ((api.java.util.List) o2).size();
                    if (i15 != i5) { block = 30; continue; }
                case 24:
                    o15 = api.f7.q.l0(o2);
                    o15 = bridge.Runtime.cast(o15, api.e7.Tuples$n.class);
                    o15 = ((api.e7.Tuples$n) o15).c();
                    o19 = o15;
                    o19 = bridge.Runtime.cast(o19, api.java.lang.String.class);
                    o15 = api.f7.q.l0(o2);
                    o15 = bridge.Runtime.cast(o15, api.e7.Tuples$n.class);
                    o15 = ((api.e7.Tuples$n) o15).d();
                    o27 = o15;
                    o27 = bridge.Runtime.cast(o27, api.java.lang.String.class);
                    o2 = api.f7.q.l0(o2);
                    o2 = bridge.Runtime.cast(o2, api.e7.Tuples$n.class);
                    o2 = ((api.e7.Tuples$n) o2).c();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o28 = ((api.I2.FirewallRuleDetailsViewModel) o0).f(o1, o2);
                    if (showAddRuleDialogOnRuleAbsence == 0) { block = 27; continue; }
                case 25:
                    if (o6 != null) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    i5 = 0;
                    o5 = null;
                case 28:
                    o1 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i15 = ((api.H.FirewallManager) o1).Y2();
                    o1 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i16 = ((api.H.FirewallManager) o1).G2();
                    o20 = api.X4.ViewColorStrategyExtensions.j(i3);
                    o1 = api.i2.FirewallIconsState.Companion;
                    o2 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i2 = ((api.H.FirewallManager) o2).J8(i7);
                    o21 = ((api.i2.FirewallIconsState$a) o1).a(i3, i2);
                    o2 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i2 = ((api.H.FirewallManager) o2).gb(i7);
                    o23 = ((api.i2.FirewallIconsState$a) o1).a(i3, i2);
                    o2 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i2 = ((api.H.FirewallManager) o2).N4(i7);
                    o22 = ((api.i2.FirewallIconsState$a) o1).a(i3, i2);
                    o2 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i2 = ((api.H.FirewallManager) o2).R6(i7);
                    o24 = ((api.i2.FirewallIconsState$a) o1).a(i3, i2);
                    o2 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i2 = ((api.H.FirewallManager) o2).Z4(i7);
                    o25 = ((api.i2.FirewallIconsState$a) o1).a(i3, i2);
                    o29 = api.I2.FirewallRuleDetailsViewModel$c$c.$allocate();
                    o1 = o29;
                    o2 = o19;
                    o3 = o27;
                    o30 = o4;
                    o4 = o28;
                    i7 = uid;
                    o27 = o14;
                    o14 = o26;
                    o19 = o27;
                    ((api.I2.FirewallRuleDetailsViewModel$c$c) o1).$init(o2, o3, o4, i5, o6, i7, i8, i9, i10, i11, i12, i13, o14, i15, i16, i17, i18, o19, o20, o21, o22, o23, o24, o25);
                case 29:
                    o2 = o30;
                    block = 39; continue;
                case 30:
                    o30 = o4;
                    o27 = o14;
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o14 = ((api.java.lang.Iterable) o2).iterator();
                case 31:
                    i15 = ((api.java.util.Iterator) o14).hasNext();
                    if (i15 == 0) { block = 34; continue; }
                case 32:
                    o15 = ((api.java.util.Iterator) o14).next();
                    o15 = bridge.Runtime.cast(o15, api.e7.Tuples$n.class);
                    o15 = ((api.e7.Tuples$n) o15).c();
                    o15 = bridge.Runtime.cast(o15, api.java.lang.String.class);
                    o15 = ((api.I2.FirewallRuleDetailsViewModel) o0).f(o1, o15);
                    if (o15 == null) { block = 31; continue; }
                case 33:
                    ((api.java.util.Collection) o4).add(o15);
                    block = 31; continue;
                case 34:
                    o1 = api.x3.CollectionExtensions.b(o4);
                    o4 = o1;
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    if (showAddRuleDialogOnRuleAbsence == 0) { block = 37; continue; }
                case 35:
                    if (o6 != null) { block = 37; continue; }
                case 36:
                    i16 = i5;
                    block = 38; continue;
                case 37:
                    i16 = 0;
                    o16 = null;
                case 38:
                    o1 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i14 = ((api.H.FirewallManager) o1).Y2();
                    o1 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i15 = ((api.H.FirewallManager) o1).G2();
                    o19 = api.X4.ViewColorStrategyExtensions.j(i3);
                    o1 = api.i2.FirewallIconsState.Companion;
                    o5 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i5 = ((api.H.FirewallManager) o5).J8(i7);
                    o20 = ((api.i2.FirewallIconsState$a) o1).a(i3, i5);
                    o5 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i5 = ((api.H.FirewallManager) o5).gb(i7);
                    o22 = ((api.i2.FirewallIconsState$a) o1).a(i3, i5);
                    o5 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i5 = ((api.H.FirewallManager) o5).N4(i7);
                    o21 = ((api.i2.FirewallIconsState$a) o1).a(i3, i5);
                    o5 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i5 = ((api.H.FirewallManager) o5).R6(i7);
                    o23 = ((api.i2.FirewallIconsState$a) o1).a(i3, i5);
                    o5 = ((api.I2.FirewallRuleDetailsViewModel) o0).firewallManager;
                    i5 = ((api.H.FirewallManager) o5).Z4(i7);
                    o24 = ((api.i2.FirewallIconsState$a) o1).a(i3, i5);
                    o29 = api.I2.FirewallRuleDetailsViewModel$c$a.$allocate();
                    o1 = o29;
                    o3 = o4;
                    i4 = i16;
                    o5 = o6;
                    i6 = uid;
                    i7 = i8;
                    i8 = i9;
                    i9 = i10;
                    i10 = i11;
                    i11 = i12;
                    i12 = i13;
                    o13 = o26;
                    i16 = i17;
                    i17 = i18;
                    o18 = o27;
                    ((api.I2.FirewallRuleDetailsViewModel$c$a) o1).$init(o2, o3, i4, o5, i6, i7, i8, i9, i10, i11, i12, o13, i14, i15, i16, i17, o18, o19, o20, o21, o22, o23, o24);
                    block = 29; continue;
                case 39:
                    ((api.C5.OptionalHolder) o2).e(o1);
                    o1 = ((api.I2.FirewallRuleDetailsViewModel) o0).configurationLiveData;
                    o2 = ((api.I2.FirewallRuleDetailsViewModel) o0).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
            }
        }
    }

    /** m(I)V */
    public static void m(Object self, int uid) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.FirewallRuleDetailsViewModel) self).singleThread;
        o1 = api.I2.FirewallRuleDetailsViewModel$e.$allocate();
        ((api.I2.FirewallRuleDetailsViewModel$e) o1).$init(self, uid);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** n(Landroid/content/Context;ILjava/lang/Boolean;)V */
    public static void n(Object self, Object context, int uid, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = ((api.I2.FirewallRuleDetailsViewModel) self).singleThread;
        o1 = api.I2.FirewallRuleDetailsViewModel$f.$allocate();
        ((api.I2.FirewallRuleDetailsViewModel$f) o1).$init(self, uid, value, context);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** o(Landroid/content/Context;ILjava/lang/Boolean;)V */
    public static void o(Object self, Object context, int uid, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = ((api.I2.FirewallRuleDetailsViewModel) self).singleThread;
        o1 = api.I2.FirewallRuleDetailsViewModel$g.$allocate();
        ((api.I2.FirewallRuleDetailsViewModel$g) o1).$init(self, uid, value, context);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** p(Landroid/content/Context;I)V */
    public static void p(Object self, Object context, int uid) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = ((api.I2.FirewallRuleDetailsViewModel) self).singleThread;
        o1 = api.I2.FirewallRuleDetailsViewModel$h.$allocate();
        ((api.I2.FirewallRuleDetailsViewModel$h) o1).$init(self, context, uid);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** q(Landroid/content/Context;I)V */
    public static void q(Object self, Object context, int uid) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = ((api.I2.FirewallRuleDetailsViewModel) self).singleThread;
        o1 = api.I2.FirewallRuleDetailsViewModel$i.$allocate();
        ((api.I2.FirewallRuleDetailsViewModel$i) o1).$init(self, uid, context);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** r(Landroid/content/Context;I)V */
    public static void r(Object self, Object context, int uid) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = ((api.I2.FirewallRuleDetailsViewModel) self).singleThread;
        o1 = api.I2.FirewallRuleDetailsViewModel$j.$allocate();
        ((api.I2.FirewallRuleDetailsViewModel$j) o1).$init(self, context, uid);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** s(Landroid/content/Context;ILjava/lang/Boolean;)V */
    public static void s(Object self, Object context, int uid, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = ((api.I2.FirewallRuleDetailsViewModel) self).singleThread;
        o1 = api.I2.FirewallRuleDetailsViewModel$k.$allocate();
        ((api.I2.FirewallRuleDetailsViewModel$k) o1).$init(self, uid, value, context);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** t(Landroid/content/Context;ILjava/lang/Boolean;)V */
    public static void t(Object self, Object context, int uid, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = ((api.I2.FirewallRuleDetailsViewModel) self).singleThread;
        o1 = api.I2.FirewallRuleDetailsViewModel$l.$allocate();
        ((api.I2.FirewallRuleDetailsViewModel$l) o1).$init(self, uid, value, context);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** u(Landroid/content/Context;ILjava/lang/Boolean;)V */
    public static void u(Object self, Object context, int uid, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = ((api.I2.FirewallRuleDetailsViewModel) self).singleThread;
        o1 = api.I2.FirewallRuleDetailsViewModel$m.$allocate();
        ((api.I2.FirewallRuleDetailsViewModel$m) o1).$init(self, uid, value, context);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
