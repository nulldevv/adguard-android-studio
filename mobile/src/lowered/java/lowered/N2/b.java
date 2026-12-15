package lowered.N2;

/** ImportViewModel.kt (N2.b) */
public final class b {
    /** LN2/b$a; */
    public static Object s;
    /** LC3/n; */
    public static Object t;
    /** LL/q; */
    public Object storageImpExManager;
    /** LJ/i; */
    public Object httpsFilteringManager;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** LH/x; */
    public Object firewallManager;
    /** LQ0/a; */
    public Object processManager;
    /** LZ0/a; */
    public Object samsungPayManager;
    /** La1/a; */
    public Object settingsManager;
    /** LC2/a; */
    public Object languageHandover;
    /** Lo/a; */
    public Object androidPermissionManager;
    /** LD1/h; */
    public Object links;
    /** Lm3/e; */
    public Object bus;
    /** Ljava/util/concurrent/atomic/AtomicInteger; */
    public Object dialogGeneration;
    /** Ljava/util/concurrent/atomic/AtomicBoolean; */
    public Object dialogOnScreen;
    /** Lm3/L; */
    public Object importExecutor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.N2.ImportViewModel$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.N2.ImportViewModel$a) o0).$init(o1);
        api.N2.b.s = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.N2.b.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.N2.b.t = o0;
        return;
    }

    /** <init>(LL/q;LJ/i;Lcom/adguard/android/management/filtering/a;LH/x;LQ0/a;LZ0/a;La1/a;LC2/a;Lo/a;LD1/h;Lm3/e;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object storageImpExManager, Object httpsFilteringManager, Object filteringManager, Object firewallManager, Object processManager, Object samsungPayManager, Object settingsManager, Object languageHandover, Object androidPermissionManager, Object links, Object bus, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "storageImpExManager";
        api.kotlin.jvm.internal.Intrinsics.g(storageImpExManager, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(httpsFilteringManager, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "firewallManager";
        api.kotlin.jvm.internal.Intrinsics.g(firewallManager, o0);
        o0 = "processManager";
        api.kotlin.jvm.internal.Intrinsics.g(processManager, o0);
        o0 = "samsungPayManager";
        api.kotlin.jvm.internal.Intrinsics.g(samsungPayManager, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(settingsManager, o0);
        o0 = "languageHandover";
        api.kotlin.jvm.internal.Intrinsics.g(languageHandover, o0);
        o0 = "androidPermissionManager";
        api.kotlin.jvm.internal.Intrinsics.g(androidPermissionManager, o0);
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(links, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = "import-dialog";
        ((api.M5.UiStateViewModel) self).$init(eventsManager, o0, threading);
        ((api.N2.b) self).storageImpExManager = storageImpExManager;
        ((api.N2.b) self).httpsFilteringManager = httpsFilteringManager;
        ((api.N2.b) self).filteringManager = filteringManager;
        ((api.N2.b) self).firewallManager = firewallManager;
        ((api.N2.b) self).processManager = processManager;
        ((api.N2.b) self).samsungPayManager = samsungPayManager;
        ((api.N2.b) self).settingsManager = settingsManager;
        ((api.N2.b) self).languageHandover = languageHandover;
        ((api.N2.b) self).androidPermissionManager = androidPermissionManager;
        ((api.N2.b) self).links = links;
        ((api.N2.b) self).bus = bus;
        storageImpExManager = api.java.util.concurrent.atomic.AtomicInteger.$allocate();
        ((api.java.util.concurrent.atomic.AtomicInteger) storageImpExManager).$init();
        ((api.N2.b) self).dialogGeneration = storageImpExManager;
        storageImpExManager = api.java.util.concurrent.atomic.AtomicBoolean.$allocate();
        iA2 = 0;
        httpsFilteringManager = null;
        ((api.java.util.concurrent.atomic.AtomicBoolean) storageImpExManager).$init(iA2);
        ((api.N2.b) self).dialogOnScreen = storageImpExManager;
        storageImpExManager = "import-execute";
        storageImpExManager = ((api.m3.Threading) threading).b(storageImpExManager);
        ((api.N2.b) self).importExecutor = storageImpExManager;
        return;
    }

    /** A(LN2/b;LO2/c;Ljava/util/Set;ILjava/lang/Object;)LO2/k; */
    public static Object A(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.f7.V.d();
                case 2:
                    arg1 = ((api.N2.b) arg1).z(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** l(LN2/b;LO2/j;)Z */
    public static int l(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.N2.b) arg1).v(arg2);
        return iA0;
    }

    /** m()LC3/n; */
    public static Object m() throws Throwable {
        Object o0 = null;
        o0 = api.N2.b.t;
        return o0;
    }

    /** n(LN2/b;)LC2/a; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.N2.b) arg1).languageHandover;
        return arg1;
    }

    /** o(LN2/b;)Lf5/a; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.M5.UiStateViewModel) arg1).getModelAdapter();
        return arg1;
    }

    /** p(LN2/b;)LL/q; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.N2.b) arg1).storageImpExManager;
        return arg1;
    }

    /** q(LN2/b;LO2/j;)LO2/j; */
    public static Object q(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.N2.b) arg1).P(arg2);
        return arg1;
    }

    /** r(LN2/b;LO2/j;)LO2/j; */
    public static Object r(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.N2.b) arg1).Q(arg2);
        return arg1;
    }

    /** s(LN2/b;LO2/j;)LO2/j; */
    public static Object s(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.N2.b) arg1).R(arg2);
        return arg1;
    }

    /** t(LN2/b;LO2/j;)LO2/j; */
    public static Object t(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.N2.b) arg1).S(arg2);
        return arg1;
    }

    /** u(LN2/b;LO2/i;LO2/j;)LO2/j; */
    public static Object u(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.N2.b) arg1).g0(arg2, arg3);
        return arg1;
    }

    /** w(LL/d;Ljava/util/List;)Ljava/util/List; */
    public static Object w(Object self, Object dataToImpEx, Object categories) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.L.Category.AdBlocking;
                    o1 = api.L.Category.Annoyances;
                    o2 = api.L.Category.Dns;
                    o3 = api.L.Category.Tracking;
                    o0 = new api.L.Category[] {(api.L.Category) o0, (api.L.Category) o1, (api.L.Category) o2, (api.L.Category) o3};
                    o0 = api.f7.q.p(o0);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(categories, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o2 = ((api.java.lang.Iterable) categories).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 19; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.L.Category.class);
                    o3 = api.L.Category.Extensions;
                    i4 = 0;
                    o4 = null;
                    if (o5 != o3) { block = 5; continue; }
                case 3:
                    o3 = ((api.L.DataToImpEx) dataToImpEx).d();
                    o3 = ((api.U.ExtensionsSettingsImpExData) o3).getExtensions();
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    i3 = ((api.java.util.List) o3).size();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o8 = o3;
                    block = 6; continue;
                case 5:
                    o8 = o4;
                case 6:
                    o3 = api.L.Category.Firewall;
                    i6 = 1;
                    i7 = 0;
                    o7 = null;
                    if (o5 != o3) { block = 13; continue; }
                case 7:
                    o3 = ((api.L.DataToImpEx) dataToImpEx).g();
                    o4 = ((api.X.FirewallSettingsImpExData) o3).getGlobalRule();
                    if (o4 == null) { block = 9; continue; }
                case 8:
                    i4 = i6;
                    block = 10; continue;
                case 9:
                    i4 = i7;
                case 10:
                    o3 = ((api.X.FirewallSettingsImpExData) o3).getCustomRules();
                    if (o3 == null) { block = 12; continue; }
                case 11:
                    i3 = ((api.java.util.List) o3).size();
                    i4 = i4 + i3;
                case 12:
                    o3 = api.e7.Unit.a;
                    o3 = api.java.lang.Integer.valueOf(i4);
                    o9 = o3;
                    block = 14; continue;
                case 13:
                    o9 = o4;
                case 14:
                    i3 = ((api.java.util.List) o0).contains(o5);
                    if (i3 == 0) { block = 17; continue; }
                case 15:
                    o3 = api.L.Category.Filters;
                    i3 = ((api.java.util.List) categories).contains(o3);
                    if (i3 == 0) { block = 17; continue; }
                case 16:
                    i10 = i6;
                    block = 18; continue;
                case 17:
                    i10 = i7;
                case 18:
                    o3 = api.O2.CategoryItem.$allocate();
                    i6 = 1;
                    i7 = 1;
                    o4 = o3;
                    ((api.O2.CategoryItem) o4).$init(o5, i6, i7, o8, o9, i10);
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 19:
                    return o1;
            }
        }
    }

    /** B(LO2/c;Ljava/util/Set;)LO2/k; */
    public static Object B(Object self, Object importData, Object skipped) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.ImportUiState$c) importData).getSelectedCategories();
                    o1 = api.L.Category.NetworkSettings;
                    i0 = ((api.java.util.List) o0).contains(o1);
                    o1 = ((api.O2.ImportUiState$c) importData).getRequisite();
                    o1 = ((api.j0.RequisiteForImport) o1).b();
                    o1 = ((api.L.DataToImpEx) o1).h();
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) o1).getHttpsFilteringEnabled();
                    o2 = api.java.lang.Boolean.TRUE;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    o2 = ((api.N2.b) self).httpsFilteringManager;
                    o2 = ((api.J.HttpsFilteringManager) o2).B4();
                    i2 = ((api.J.HttpsFilteringState) o2).getCertificateInstalled();
                    i2 = i2 ^ 1;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    importData = api.O2.ImportUiState$c$k$c.a;
                    return importData;
                case 4:
                    importData = ((api.N2.b) self).C(importData, skipped);
                    return importData;
            }
        }
    }

    /** C(LO2/c;Ljava/util/Set;)LO2/k; */
    public static Object C(Object self, Object importData, Object skipped) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.N2.b) self).o0(importData);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    importData = ((api.N2.b) self).processManager;
                    iA1 = ((api.Q0.ProcessManager) importData).b();
                    skipped = ((api.N2.b) self).androidPermissionManager;
                    iA2 = ((api.o.AndroidPermissionManager) skipped).a();
                    o0 = api.O2.ImportUiState$j$k$j.$allocate();
                    ((api.O2.ImportUiState$j$k$j) o0).$init(iA1, iA2);
                    return o0;
                case 2:
                    i0 = ((api.N2.b) self).n0(importData);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    importData = api.O2.ImportUiState$m$k$m.a;
                    return importData;
                case 4:
                    importData = ((api.N2.b) self).E(importData, skipped);
                    return importData;
            }
        }
    }

    /** D(LO2/c;Ljava/util/Set;)LO2/k; */
    public static Object D(Object self, Object importData, Object skipped) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.N2.b) self).n0(importData);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    importData = api.O2.ImportUiState$m$k$m.a;
                    return importData;
                case 2:
                    importData = ((api.N2.b) self).E(importData, skipped);
                    return importData;
            }
        }
    }

    /** E(LO2/c;Ljava/util/Set;)LO2/k; */
    public static Object E(Object self, Object importData, Object skipped) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.N2.b) self).p0(importData);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    importData = api.O2.ImportUiState$o$k$o.a;
                    return importData;
                case 2:
                    importData = ((api.N2.b) self).y(skipped);
                    return importData;
            }
        }
    }

    /** F(LO2/c;Ljava/util/List;)V */
    public static void F(Object self, Object importData, Object selectedCategories) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.j0.RequisiteForImport.$allocate();
        o1 = ((api.O2.ImportUiState$c) importData).getRequisite();
        o1 = ((api.j0.RequisiteForImport) o1).c();
        o2 = ((api.O2.ImportUiState$c) importData).getRequisite();
        o2 = ((api.j0.RequisiteForImport) o2).b();
        o3 = api.f7.q.b1(selectedCategories);
        ((api.j0.RequisiteForImport) o0).$init(o1, o2, o3);
        o1 = ((api.N2.b) self).importExecutor;
        o2 = api.N2.ImportViewModel$d.$allocate();
        ((api.N2.ImportViewModel$d) o2).$init(self, o0, importData, selectedCategories);
        ((api.m3.WorkExecutor$P) o1).d(o2);
        return;
    }

    /** G(LO2/m;LO2/j;)V */
    public static void G(Object self, Object pendingCheck, Object state) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.N2.ImportViewModel$b.a;
                    i1 = ((api.java.lang.Enum) pendingCheck).ordinal();
                    i1 = ((int[]) o0)[i1];
                    i2 = 4;
                    i3 = 3;
                    i4 = 2;
                    i5 = 1;
                    if (i1 == i5) { block = 11; continue; }
                case 1:
                    if (i1 == i4) { block = 9; continue; }
                case 2:
                    if (i1 == i3) { block = 7; continue; }
                case 3:
                    if (i1 != i2) { block = 6; continue; }
                case 4:
                    o1 = ((api.N2.b) self).androidPermissionManager;
                    i1 = ((api.o.AndroidPermissionManager) o1).a();
                    if (i1 != 0) { block = 21; continue; }
                case 5:
                    block = 12; continue;
                case 6:
                    pendingCheck = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) pendingCheck).$init();
                    throw (Throwable) pendingCheck;
                case 7:
                    o1 = ((api.N2.b) self).processManager;
                    i1 = ((api.Q0.ProcessManager) o1).b();
                    if (i1 != 0) { block = 21; continue; }
                case 8:
                    block = 12; continue;
                case 9:
                    o1 = ((api.N2.b) self).androidPermissionManager;
                    i1 = ((api.o.AndroidPermissionManager) o1).a();
                    if (i1 != 0) { block = 21; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o1 = ((api.N2.b) self).processManager;
                    i1 = ((api.Q0.ProcessManager) o1).b();
                    if (i1 != 0) { block = 21; continue; }
                case 12:
                    o1 = ((api.O2.ImportUiState$j) state).getSkippedSettings();
                    iA1 = ((api.java.lang.Enum) pendingCheck).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    if (iA1 == i5) { block = 19; continue; }
                case 13:
                    if (iA1 == i4) { block = 19; continue; }
                case 14:
                    if (iA1 == i3) { block = 18; continue; }
                case 15:
                    if (iA1 != i2) { block = 17; continue; }
                case 16:
                    pendingCheck = api.O2.ImportUiState$n.Watchdog;
                    block = 20; continue;
                case 17:
                    pendingCheck = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) pendingCheck).$init();
                    throw (Throwable) pendingCheck;
                case 18:
                    pendingCheck = api.O2.ImportUiState$n.Firewall;
                    block = 20; continue;
                case 19:
                    pendingCheck = api.O2.ImportUiState$n.SamsungPay;
                case 20:
                    pendingCheck = api.f7.V.m(o1, pendingCheck);
                    ((api.O2.ImportUiState$j) state).setSkippedSettings(pendingCheck);
                case 21:
                    iA1 = 0;
                    pendingCheck = null;
                    ((api.O2.ImportUiState$j) state).setPendingSettingsCheck(pendingCheck);
                    pendingCheck = ((api.O2.ImportUiState$j) state).getSkippedSettings();
                    pendingCheck = ((api.N2.b) self).y(pendingCheck);
                    ((api.O2.ImportUiState$j) state).setUi(pendingCheck);
                    return;
            }
        }
    }

    /** H()Ljava/util/List; */
    public static Object H(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N2.b) self).filteringManager;
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getAnnoyanceFilterIdsWithConsentReceived();
                    o1 = ((api.N2.b) self).filteringManager;
                    o2 = api.com.adguard.android.model.filter.FilterGroup.Annoyances;
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).X5(o2);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.p1.FilterWithMeta.class);
                    o4 = ((api.p1.FilterWithMeta) o4).c();
                    i4 = ((api.p1.FilterMeta) o4).a();
                    if (i4 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 4:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.p1.FilterWithMeta.class);
                    i4 = ((api.p1.FilterWithMeta) o4).b();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    i4 = ((api.java.util.Set) o0).contains(o4);
                    i4 = i4 ^ 1;
                    if (i4 == 0) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 5; continue;
                case 8:
                    return o1;
            }
        }
    }

    /** I()Ljava/lang/String; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N2.b) self).links;
        o0 = ((api.D1.Links) o0).i();
        return o0;
    }

    /** J(LO2/k;)Z */
    public static int getImportIsOver(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.O2.ImportUiState$l$k$l ? 1 : 0);
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    i0 = (arg1 instanceof api.O2.ImportUiState$d$k$d ? 1 : 0);
                    if (i0 != 0) { block = 7; continue; }
                case 2:
                    i0 = (arg1 instanceof api.O2.ImportUiState$k$k$k ? 1 : 0);
                    if (i0 != 0) { block = 7; continue; }
                case 3:
                    i0 = (arg1 instanceof api.O2.ImportUiState$i$k$i ? 1 : 0);
                    if (i0 != 0) { block = 7; continue; }
                case 4:
                    iA1 = (arg1 instanceof api.O2.ImportUiState$f$k$f ? 1 : 0);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    block = 8; continue;
                case 7:
                    iA1 = 1;
                case 8:
                    return iA1;
            }
        }
    }

    /** K()Ljava/lang/String; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.N2.b) self).links;
        o1 = "import";
        o0 = ((api.D1.Links) o0).m(o1);
        return o0;
    }

    /** L()LO2/j; */
    public static Object getState(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M5.UiStateViewModel) self).getLiveData();
                    o0 = ((api.Y4.LiveData) o0).getCurrentData();
                    o0 = ((api.m3.AtomicHolder) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.O2.ImportUiState$j.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.N2.b) self).k();
                case 2:
                    return o0;
            }
        }
    }

    /** M(LO2/i$a;LO2/j;)LO2/j; */
    public static Object M(Object self, Object action, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.ImportUiState$j) state).getDataForImport();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return state;
                case 2:
                    o1 = ((api.O2.ImportUiState$j) state).getUi();
                    i2 = (o1 instanceof api.O2.ImportUiState$b$k$b ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.O2.ImportUiState$b$k$b.class);
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    return state;
                case 7:
                    o2 = ((api.N2.b) self).filteringManager;
                    i3 = ((api.O2.ImportUiState$a$i$a) action).a();
                    ((api.com.adguard.android.management.filtering.FilteringManager) o2).setAnnoyancesBlockingEnabled(i3);
                    iA1 = ((api.O2.ImportUiState$a$i$a) action).a();
                    if (iA1 == 0) { block = 12; continue; }
                case 8:
                    action = ((api.N2.b) self).filteringManager;
                    o1 = ((api.O2.ImportUiState$b$k$b) o1).a();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 9:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.p1.FilterWithMeta.class);
                    i3 = ((api.p1.FilterWithMeta) o3).b();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 9; continue;
                case 11:
                    ((api.com.adguard.android.management.filtering.FilteringManager) action).L9(o2);
                    block = 13; continue;
                case 12:
                    action = ((api.O2.ImportUiState$j) state).getSkippedSettings();
                    o1 = api.O2.ImportUiState$n.Annoyances;
                    action = api.f7.V.m(action, o1);
                    ((api.O2.ImportUiState$j) state).setSkippedSettings(action);
                case 13:
                    action = ((api.O2.ImportUiState$j) state).getSkippedSettings();
                    action = ((api.N2.b) self).B(o0, action);
                    ((api.O2.ImportUiState$j) state).setUi(action);
                    return state;
            }
        }
    }

    /** N(LO2/i$b;LO2/j;)LO2/j; */
    public static Object N(Object self, Object action, Object state) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.O2.ImportUiState$b$i$b) action).a();
                    if (iA1 == 0) { block = 4; continue; }
                case 1:
                    action = ((api.N2.b) self).bus;
                    o0 = api.J.CheckHttpsCaEvent.a;
                    o1 = api.J.CheckHttpsCaEvent.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    ((api.m3.Bus$e) action).a(o1, o0);
                    action = ((api.N2.b) self).httpsFilteringManager;
                    action = ((api.J.HttpsFilteringManager) action).B4();
                    iA1 = ((api.J.HttpsFilteringState) action).getCertificateInstalled();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    action = api.O2.ImportUiState$g$k$g.a;
                    block = 5; continue;
                case 3:
                    action = api.O2.ImportUiState$h$k$h.a;
                    block = 5; continue;
                case 4:
                    action = api.O2.ImportUiState$h$k$h.a;
                case 5:
                    ((api.O2.ImportUiState$j) state).setUi(action);
                    return state;
            }
        }
    }

    /** O(LO2/j;)LO2/j; */
    public static Object O(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.O2.ImportUiState$j) state).setNeedsDialogResume(i0);
                    i1 = 0;
                    o1 = null;
                    ((api.O2.ImportUiState$j) state).setPendingSettingsCheck(o1);
                    o2 = ((api.O2.ImportUiState$j) state).getDataForImport();
                    if (o2 == null) { block = 3; continue; }
                case 1:
                    o2 = ((api.O2.ImportUiState$c) o2).getRequisite();
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    o3 = ((api.N2.b) self).storageImpExManager;
                    ((api.L.StorageImpExManager) o3).f(o2);
                case 3:
                    ((api.O2.ImportUiState$j) state).setDataForImport(o1);
                    o1 = ((api.O2.ImportUiState$j) state).getUi();
                    i1 = (o1 instanceof api.O2.ImportUiState$b$k$b ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.N2.b) self).filteringManager;
                    ((api.com.adguard.android.management.filtering.FilteringManager) o1).setAnnoyancesBlockingEnabled(i0);
                case 5:
                    o0 = api.O2.ImportUiState$d$k$d.a;
                    ((api.O2.ImportUiState$j) state).setUi(o0);
                    return state;
            }
        }
    }

    /** P(LO2/j;)LO2/j; */
    public static Object P(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.ImportUiState$j) state).getPendingSettingsCheck();
                    o1 = api.O2.ImportUiState$m.SamsungPayAlarms;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    return state;
                case 2:
                    o0 = ((api.O2.ImportUiState$j) state).getDataForImport();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return state;
                case 4:
                    o1 = ((api.N2.b) self).androidPermissionManager;
                    i1 = ((api.o.AndroidPermissionManager) o1).a();
                    i2 = 0;
                    o2 = null;
                    ((api.O2.ImportUiState$j) state).setPendingSettingsCheck(o2);
                    i2 = 0;
                    o2 = null;
                    ((api.O2.ImportUiState$j) state).setNeedsDialogResume(i2);
                    o2 = ((api.N2.b) self).processManager;
                    i2 = ((api.Q0.ProcessManager) o2).b();
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    o0 = api.O2.ImportUiState$n$k$n.a;
                    block = 9; continue;
                case 6:
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    o0 = api.O2.ImportUiState$a$k$a.a;
                    block = 9; continue;
                case 8:
                    o1 = ((api.O2.ImportUiState$j) state).getSkippedSettings();
                    o0 = ((api.N2.b) self).D(o0, o1);
                case 9:
                    ((api.O2.ImportUiState$j) state).setUi(o0);
                    return state;
            }
        }
    }

    /** Q(LO2/j;)LO2/j; */
    public static Object Q(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.ImportUiState$j) state).getPendingSettingsCheck();
                    o1 = api.O2.ImportUiState$m.SamsungPayUsageAccess;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    return state;
                case 2:
                    o0 = ((api.O2.ImportUiState$j) state).getDataForImport();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return state;
                case 4:
                    o1 = ((api.N2.b) self).processManager;
                    i1 = ((api.Q0.ProcessManager) o1).b();
                    i2 = 0;
                    o2 = null;
                    ((api.O2.ImportUiState$j) state).setPendingSettingsCheck(o2);
                    i2 = 0;
                    o2 = null;
                    ((api.O2.ImportUiState$j) state).setNeedsDialogResume(i2);
                    o2 = ((api.N2.b) self).androidPermissionManager;
                    i2 = ((api.o.AndroidPermissionManager) o2).a();
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    o0 = api.O2.ImportUiState$n$k$n.a;
                    block = 9; continue;
                case 6:
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    o0 = api.O2.ImportUiState$a$k$a.a;
                    block = 9; continue;
                case 8:
                    o1 = ((api.O2.ImportUiState$j) state).getSkippedSettings();
                    o0 = ((api.N2.b) self).D(o0, o1);
                case 9:
                    ((api.O2.ImportUiState$j) state).setUi(o0);
                    return state;
            }
        }
    }

    /** R(LO2/j;)LO2/j; */
    public static Object R(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.ImportUiState$j) state).getPendingSettingsCheck();
                    o1 = api.O2.ImportUiState$m.SamsungPayUsageAccess;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    state = ((api.N2.b) self).Q(state);
                    return state;
                case 2:
                    o0 = ((api.O2.ImportUiState$j) state).getPendingSettingsCheck();
                    o1 = api.O2.ImportUiState$m.FirewallUsageAccess;
                    if (o0 == o1) { block = 4; continue; }
                case 3:
                    return state;
                case 4:
                    o0 = ((api.O2.ImportUiState$j) state).getDataForImport();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    return state;
                case 6:
                    o1 = ((api.N2.b) self).processManager;
                    i1 = ((api.Q0.ProcessManager) o1).b();
                    i2 = 0;
                    o2 = null;
                    ((api.O2.ImportUiState$j) state).setPendingSettingsCheck(o2);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.O2.ImportUiState$j) state).getSkippedSettings();
                    o0 = ((api.N2.b) self).E(o0, o1);
                    block = 9; continue;
                case 8:
                    o0 = api.O2.ImportUiState$m$k$m.a;
                case 9:
                    ((api.O2.ImportUiState$j) state).setUi(o0);
                    return state;
            }
        }
    }

    /** S(LO2/j;)LO2/j; */
    public static Object S(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.ImportUiState$j) state).getPendingSettingsCheck();
                    o1 = api.O2.ImportUiState$m.WatchdogAlarms;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    return state;
                case 2:
                    o0 = ((api.N2.b) self).androidPermissionManager;
                    i0 = ((api.o.AndroidPermissionManager) o0).a();
                    i1 = 0;
                    o1 = null;
                    ((api.O2.ImportUiState$j) state).setPendingSettingsCheck(o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.O2.ImportUiState$j) state).getSkippedSettings();
                    o0 = ((api.N2.b) self).y(o0);
                    block = 5; continue;
                case 4:
                    o0 = api.O2.ImportUiState$o$k$o.a;
                case 5:
                    ((api.O2.ImportUiState$j) state).setUi(o0);
                    return state;
            }
        }
    }

    /** T(LO2/j;)LO2/j; */
    public static Object T(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.ImportUiState$j) state).getDataForImport();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return state;
                case 2:
                    o1 = ((api.O2.ImportUiState$j) state).getSkippedSettings();
                    o0 = ((api.N2.b) self).C(o0, o1);
                    ((api.O2.ImportUiState$j) state).setUi(o0);
                    return state;
            }
        }
    }

    /** U(LO2/j;)LO2/j; */
    public static Object U(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = state;
                    o1 = ((api.O2.ImportUiState$j) state).getUi();
                    i2 = (o1 instanceof api.O2.ImportUiState$e$k$e ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o1 = bridge.Runtime.cast(o1, api.O2.ImportUiState$e$k$e.class);
                    block = 3; continue;
                case 2:
                    o1 = o3;
                case 3:
                    if (o1 == null) { block = 7; continue; }
                case 4:
                    i2 = ((api.O2.ImportUiState$e$k$e) o1).c();
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    o3 = o1;
                case 6:
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    o4 = self;
                    block = 28; continue;
                case 8:
                    o1 = ((api.O2.ImportUiState$e$k$e) o3).d();
                    i2 = (o1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i2 == 0) { block = 11; continue; }
                case 9:
                    i2 = ((api.java.util.Collection) o1).isEmpty();
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    o4 = self;
                    block = 28; continue;
                case 11:
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 12:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 13:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.O2.CategoryItem.class);
                    i2 = ((api.O2.CategoryItem) o2).getChecked();
                    if (i2 == 0) { block = 27; continue; }
                case 14:
                    o1 = ((api.O2.ImportUiState$j) state).getDataForImport();
                    if (o1 != null) { block = 16; continue; }
                case 15:
                    return o0;
                case 16:
                    o2 = ((api.O2.ImportUiState$e$k$e) o3).d();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 17:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 20; continue; }
                case 18:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.O2.CategoryItem.class);
                    i6 = ((api.O2.CategoryItem) o6).getChecked();
                    if (i6 == 0) { block = 17; continue; }
                case 19:
                    ((api.java.util.Collection) o4).add(o5);
                    block = 17; continue;
                case 20:
                    o2 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i6 = api.f7.q.x(o4, i5);
                    ((api.java.util.ArrayList) o2).$init(i6);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 21:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 23; continue; }
                case 22:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.O2.CategoryItem.class);
                    o6 = ((api.O2.CategoryItem) o6).getCategory();
                    ((api.java.util.Collection) o2).add(o6);
                    block = 21; continue;
                case 23:
                    o4 = ((api.O2.ImportUiState$e$k$e) o3).d();
                    o6 = api.java.util.ArrayList.$allocate();
                    i5 = api.f7.q.x(o4, i5);
                    ((api.java.util.ArrayList) o6).$init(i5);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 24:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 26; continue; }
                case 25:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o7 = o5;
                    o7 = bridge.Runtime.cast(o7, api.O2.CategoryItem.class);
                    i14 = 59;
                    i15 = 0;
                    o15 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    o5 = api.O2.CategoryItem.b(o7, o8, i9, i10, o11, o12, i13, i14, o15);
                    ((api.java.util.Collection) o6).add(o5);
                    block = 24; continue;
                case 26:
                    i4 = 1;
                    o3 = ((api.O2.ImportUiState$e$k$e) o3).a(o6, i4);
                    ((api.O2.ImportUiState$j) o0).setUi(o3);
                    o4 = self;
                    ((api.N2.b) o4).F(o1, o2);
                    return o0;
                case 27:
                    o4 = self;
                    block = 12; continue;
                case 28:
                    return o0;
            }
        }
    }

    /** V(LO2/j;)LO2/j; */
    public static Object V(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.ImportUiState$j) state).getDataForImport();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return state;
                case 2:
                    o1 = ((api.N2.b) self).processManager;
                    i1 = ((api.Q0.ProcessManager) o1).b();
                    o2 = ((api.N2.b) self).androidPermissionManager;
                    i2 = ((api.o.AndroidPermissionManager) o2).a();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o0 = api.O2.ImportUiState$n$k$n.a;
                    block = 7; continue;
                case 4:
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    o0 = api.O2.ImportUiState$a$k$a.a;
                    block = 7; continue;
                case 6:
                    o1 = ((api.O2.ImportUiState$j) state).getSkippedSettings();
                    o0 = ((api.N2.b) self).D(o0, o1);
                case 7:
                    ((api.O2.ImportUiState$j) state).setUi(o0);
                    return state;
            }
        }
    }

    /** W(LO2/i$j;LO2/j;)LO2/j; */
    public static Object W(Object self, Object action, Object state) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    action = ((api.O2.ImportUiState$j$i$j) action).a();
                    o0 = ((api.O2.PendingImport) action).getSkipped();
                    ((api.O2.ImportUiState$j) state).setSkippedSettings(o0);
                    o0 = ((api.O2.PendingImport) action).getPendingCheck();
                    ((api.O2.ImportUiState$j) state).setPendingSettingsCheck(o0);
                    o0 = ((api.N2.b) self).m0(action);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    action = ((api.O2.PendingImport) action).getPendingCheck();
                    ((api.N2.b) self).G(action, state);
                    return state;
                case 2:
                    ((api.O2.ImportUiState$j) state).setDataForImport(o0);
                    action = ((api.O2.PendingImport) action).getPendingCheck();
                    o0 = api.N2.ImportViewModel$b.a;
                    iA1 = ((api.java.lang.Enum) action).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 10; continue; }
                case 3:
                    i0 = 2;
                    if (iA1 == i0) { block = 9; continue; }
                case 4:
                    i0 = 3;
                    if (iA1 == i0) { block = 8; continue; }
                case 5:
                    i0 = 4;
                    if (iA1 != i0) { block = 7; continue; }
                case 6:
                    action = ((api.N2.b) self).S(state);
                    block = 11; continue;
                case 7:
                    action = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) action).$init();
                    throw (Throwable) action;
                case 8:
                    action = ((api.N2.b) self).R(state);
                    block = 11; continue;
                case 9:
                    action = ((api.N2.b) self).P(state);
                    block = 11; continue;
                case 10:
                    action = ((api.N2.b) self).Q(state);
                case 11:
                    return action;
            }
        }
    }

    /** X(LO2/j;)LO2/j; */
    public static Object X(Object self, Object state) throws Throwable {
        Object o0 = null;
        o0 = api.O2.ImportUiState$m.SamsungPayAlarms;
        state = api.N2.ImportViewModel$c.a(state, o0);
        return state;
    }

    /** Y(LO2/j;)LO2/j; */
    public static Object Y(Object self, Object state) throws Throwable {
        Object o0 = null;
        o0 = api.O2.ImportUiState$m.SamsungPayUsageAccess;
        state = api.N2.ImportViewModel$c.a(state, o0);
        return state;
    }

    /** Z(LO2/j;)LO2/j; */
    public static Object Z(Object self, Object state) throws Throwable {
        Object o0 = null;
        o0 = api.O2.ImportUiState$m.FirewallUsageAccess;
        state = api.N2.ImportViewModel$c.a(state, o0);
        return state;
    }

    /** a0(LO2/j;)LO2/j; */
    public static Object a0(Object self, Object state) throws Throwable {
        Object o0 = null;
        o0 = api.O2.ImportUiState$m.WatchdogAlarms;
        state = api.N2.ImportViewModel$c.a(state, o0);
        return state;
    }

    /** b0(LO2/j;)LO2/j; */
    public static Object b0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.ImportUiState$j) state).getDataForImport();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return state;
                case 2:
                    o1 = ((api.O2.ImportUiState$j) state).getSkippedSettings();
                    o2 = api.O2.ImportUiState$n.HttpsFiltering;
                    o1 = api.f7.V.m(o1, o2);
                    ((api.O2.ImportUiState$j) state).setSkippedSettings(o1);
                    o1 = ((api.O2.ImportUiState$j) state).getSkippedSettings();
                    o0 = ((api.N2.b) self).C(o0, o1);
                    ((api.O2.ImportUiState$j) state).setUi(o0);
                    return state;
            }
        }
    }

    /** c0(LO2/j;)LO2/j; */
    public static Object c0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.ImportUiState$j) state).getDataForImport();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return state;
                case 2:
                    o1 = ((api.O2.ImportUiState$j) state).getSkippedSettings();
                    o2 = api.O2.ImportUiState$n.SamsungPay;
                    o1 = api.f7.V.m(o1, o2);
                    ((api.O2.ImportUiState$j) state).setSkippedSettings(o1);
                    o1 = ((api.O2.ImportUiState$j) state).getSkippedSettings();
                    o0 = ((api.N2.b) self).D(o0, o1);
                    ((api.O2.ImportUiState$j) state).setUi(o0);
                    return state;
            }
        }
    }

    /** d()LM5/b$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N2.b) self).k();
        return o0;
    }

    /** d0(LO2/j;)LO2/j; */
    public static Object d0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.ImportUiState$j) state).getDataForImport();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return state;
                case 2:
                    o1 = ((api.O2.ImportUiState$j) state).getSkippedSettings();
                    o2 = api.O2.ImportUiState$n.Firewall;
                    o1 = api.f7.V.m(o1, o2);
                    ((api.O2.ImportUiState$j) state).setSkippedSettings(o1);
                    o1 = ((api.O2.ImportUiState$j) state).getSkippedSettings();
                    o0 = ((api.N2.b) self).E(o0, o1);
                    ((api.O2.ImportUiState$j) state).setUi(o0);
                    return state;
            }
        }
    }

    /** e0(LO2/j;)LO2/j; */
    public static Object e0(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.O2.ImportUiState$j) state).getSkippedSettings();
        o1 = api.O2.ImportUiState$n.Watchdog;
        o0 = api.f7.V.m(o0, o1);
        ((api.O2.ImportUiState$j) state).setSkippedSettings(o0);
        o0 = ((api.O2.ImportUiState$j) state).getSkippedSettings();
        o0 = ((api.N2.b) self).y(o0);
        ((api.O2.ImportUiState$j) state).setUi(o0);
        return state;
    }

    /** f0(LO2/i$u;LO2/j;)LO2/j; */
    public static Object f0(Object self, Object action, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.ImportUiState$j) state).getDataForImport();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.O2.ImportUiState$c) o0).getUri();
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = ((api.O2.ImportUiState$u) action).a();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o2);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.O2.ImportUiState$j) state).getUi();
                    i0 = ((api.N2.b) self).getImportIsOver(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    return state;
                case 6:
                    o0 = api.f7.V.d();
                    ((api.O2.ImportUiState$j) state).setSkippedSettings(o0);
                    ((api.O2.ImportUiState$j) state).setPendingSettingsCheck(o1);
                    i0 = 0;
                    o0 = null;
                    ((api.O2.ImportUiState$j) state).setNeedsDialogResume(i0);
                    o2 = ((api.N2.b) self).q0();
                    o3 = ((api.N2.b) self).storageImpExManager;
                    o4 = ((api.O2.ImportUiState$u) action).a();
                    o3 = ((api.L.StorageImpExManager) o3).d(o4);
                    i4 = (o3 instanceof api.j0.CollectRequisiteImportResult$b ? 1 : 0);
                    if (i4 == 0) { block = 10; continue; }
                case 7:
                    o3 = bridge.Runtime.cast(o3, api.j0.CollectRequisiteImportResult$b.class);
                    o3 = ((api.j0.CollectRequisiteImportResult$b) o3).b();
                    o4 = ((api.j0.RequisiteForImport) o3).a();
                    i4 = ((api.java.util.List) o4).isEmpty();
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    ((api.O2.ImportUiState$j) state).setDataForImport(o1);
                    action = api.O2.ImportUiState$f$a.a;
                    ((api.O2.ImportUiState$j) state).setUi(action);
                    block = 17; continue;
                case 9:
                    o1 = ((api.j0.RequisiteForImport) o3).b();
                    o4 = ((api.j0.RequisiteForImport) o3).a();
                    o1 = ((api.N2.b) self).w(o1, o4);
                    o4 = api.O2.ImportUiState$c.$allocate();
                    action = ((api.O2.ImportUiState$u) action).a();
                    o5 = api.f7.q.m();
                    ((api.O2.ImportUiState$c) o4).$init(action, o3, o2, o5);
                    ((api.O2.ImportUiState$j) state).setDataForImport(o4);
                    action = api.O2.ImportUiState$e$k$e.$allocate();
                    ((api.O2.ImportUiState$e$k$e) action).$init(o1, i0);
                    ((api.O2.ImportUiState$j) state).setUi(action);
                    block = 17; continue;
                case 10:
                    iA1 = (o3 instanceof api.j0.CollectRequisiteImportResult$e ? 1 : 0);
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    iA1 = (o3 instanceof api.j0.CollectRequisiteImportResult$a ? 1 : 0);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    ((api.O2.ImportUiState$j) state).setDataForImport(o1);
                    action = api.O2.ImportUiState$f$d.a;
                    ((api.O2.ImportUiState$j) state).setUi(action);
                    block = 17; continue;
                case 14:
                    iA1 = (o3 instanceof api.j0.CollectRequisiteImportResult$d ? 1 : 0);
                    if (iA1 == 0) { block = 16; continue; }
                case 15:
                    ((api.O2.ImportUiState$j) state).setDataForImport(o1);
                    action = api.O2.ImportUiState$f$c.a;
                    ((api.O2.ImportUiState$j) state).setUi(action);
                    block = 17; continue;
                case 16:
                    ((api.O2.ImportUiState$j) state).setDataForImport(o1);
                    action = api.O2.ImportUiState$f$b.a;
                    ((api.O2.ImportUiState$j) state).setUi(action);
                case 17:
                    return state;
            }
        }
    }

    /** g0(LO2/i;LO2/j;)LO2/j; */
    public static Object g0(Object self, Object action, Object state) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (action instanceof api.O2.ImportUiState$u ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    action = bridge.Runtime.cast(action, api.O2.ImportUiState$u.class);
                    state = ((api.N2.b) self).f0(action, state);
                    block = 44; continue;
                case 2:
                    i0 = (action instanceof api.O2.ImportUiState$v ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    action = bridge.Runtime.cast(action, api.O2.ImportUiState$v.class);
                    state = ((api.N2.b) self).h0(action, state);
                    block = 44; continue;
                case 4:
                    i0 = (action instanceof api.O2.ImportUiState$a$i$a ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    action = bridge.Runtime.cast(action, api.O2.ImportUiState$a$i$a.class);
                    state = ((api.N2.b) self).M(action, state);
                    block = 44; continue;
                case 6:
                    o0 = api.O2.ImportUiState$h$i$h.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(action, o0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    state = ((api.N2.b) self).T(state);
                    block = 44; continue;
                case 8:
                    o0 = api.O2.ImportUiState$q.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(action, o0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    state = ((api.N2.b) self).b0(state);
                    block = 44; continue;
                case 10:
                    i0 = (action instanceof api.O2.ImportUiState$b$i$b ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    action = bridge.Runtime.cast(action, api.O2.ImportUiState$b$i$b.class);
                    state = ((api.N2.b) self).N(action, state);
                    block = 44; continue;
                case 12:
                    o0 = api.O2.ImportUiState$i$i$i.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(action, o0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    state = ((api.N2.b) self).V(state);
                    block = 44; continue;
                case 14:
                    o0 = api.O2.ImportUiState$r.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(action, o0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    state = ((api.N2.b) self).c0(state);
                    block = 44; continue;
                case 16:
                    o0 = api.O2.ImportUiState$m$i$m.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(action, o0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    state = ((api.N2.b) self).Y(state);
                    block = 44; continue;
                case 18:
                    o0 = api.O2.ImportUiState$k$i$k.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(action, o0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    state = ((api.N2.b) self).X(state);
                    block = 44; continue;
                case 20:
                    o0 = api.O2.ImportUiState$d$i$d.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(action, o0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    state = ((api.N2.b) self).P(state);
                    block = 44; continue;
                case 22:
                    o0 = api.O2.ImportUiState$l$i$l.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(action, o0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    state = ((api.N2.b) self).Z(state);
                    block = 44; continue;
                case 24:
                    o0 = api.O2.ImportUiState$e$i$e.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(action, o0);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    state = ((api.N2.b) self).R(state);
                    block = 44; continue;
                case 26:
                    o0 = api.O2.ImportUiState$s.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(action, o0);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    state = ((api.N2.b) self).d0(state);
                    block = 44; continue;
                case 28:
                    o0 = api.O2.ImportUiState$n$i$n.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(action, o0);
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    state = ((api.N2.b) self).a0(state);
                    block = 44; continue;
                case 30:
                    o0 = api.O2.ImportUiState$t.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(action, o0);
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    state = ((api.N2.b) self).e0(state);
                    block = 44; continue;
                case 32:
                    o0 = api.O2.ImportUiState$f$i$f.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(action, o0);
                    if (i0 == 0) { block = 34; continue; }
                case 33:
                    state = ((api.N2.b) self).S(state);
                    block = 44; continue;
                case 34:
                    o0 = api.O2.ImportUiState$g$i$g.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(action, o0);
                    if (i0 == 0) { block = 36; continue; }
                case 35:
                    state = ((api.N2.b) self).U(state);
                    block = 44; continue;
                case 36:
                    o0 = api.O2.ImportUiState$c$i$c.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(action, o0);
                    if (i0 == 0) { block = 38; continue; }
                case 37:
                    state = ((api.N2.b) self).O(state);
                    block = 44; continue;
                case 38:
                    o0 = api.O2.ImportUiState$p.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(action, o0);
                    if (i0 == 0) { block = 40; continue; }
                case 39:
                    block = 44; continue;
                case 40:
                    o0 = api.O2.ImportUiState$o$i$o.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(action, o0);
                    if (i0 == 0) { block = 42; continue; }
                case 41:
                    block = 44; continue;
                case 42:
                    i0 = (action instanceof api.O2.ImportUiState$j$i$j ? 1 : 0);
                    if (i0 == 0) { block = 45; continue; }
                case 43:
                    action = bridge.Runtime.cast(action, api.O2.ImportUiState$j$i$j.class);
                    state = ((api.N2.b) self).W(action, state);
                case 44:
                    return state;
                case 45:
                    action = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) action).$init();
                    throw (Throwable) action;
            }
        }
    }

    /** h0(LO2/i$v;LO2/j;)LO2/j; */
    public static Object h0(Object self, Object action, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null;
        int i2 = 0, i3 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = state;
                    o1 = ((api.O2.ImportUiState$j) state).getUi();
                    i2 = (o1 instanceof api.O2.ImportUiState$e$k$e ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o1 = bridge.Runtime.cast(o1, api.O2.ImportUiState$e$k$e.class);
                    block = 3; continue;
                case 2:
                    o1 = o3;
                case 3:
                    if (o1 == null) { block = 15; continue; }
                case 4:
                    i2 = ((api.O2.ImportUiState$e$k$e) o1).c();
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o1 = o3;
                case 7:
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    block = 15; continue;
                case 9:
                    o2 = ((api.O2.ImportUiState$e$k$e) o1).d();
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.f7.q.x(o2, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 10:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 14; continue; }
                case 11:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.O2.CategoryItem.class);
                    o5 = ((api.O2.CategoryItem) o6).getCategory();
                    o7 = ((api.O2.ImportUiState$v) action).a();
                    if (o5 != o7) { block = 13; continue; }
                case 12:
                    i8 = ((api.O2.ImportUiState$v) action).b();
                    i13 = 61;
                    i14 = 0;
                    o14 = null;
                    i7 = 0;
                    o7 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    o6 = api.O2.CategoryItem.b(o6, o7, i8, i9, o10, o11, i12, i13, o14);
                case 13:
                    ((api.java.util.Collection) o4).add(o6);
                    block = 10; continue;
                case 14:
                    i2 = 0;
                    o2 = null;
                    i5 = 2;
                    o1 = api.O2.ImportUiState$e$k$e.b(o1, o4, i2, i5, o3);
                    ((api.O2.ImportUiState$j) o0).setUi(o1);
                case 15:
                    return o0;
            }
        }
    }

    /** i0(I)Z */
    public static int i0(Object self, int generation) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N2.b) self).dialogGeneration;
                    i0 = ((api.java.util.concurrent.atomic.AtomicInteger) o0).get();
                    if (i0 != generation) { block = 2; continue; }
                case 1:
                    generation = 1;
                    block = 3; continue;
                case 2:
                    generation = 0;
                    oA1 = null;
                case 3:
                    return generation;
            }
        }
    }

    /** j0()Z */
    public static int j0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.N2.b) self).dialogOnScreen;
        i0 = ((api.java.util.concurrent.atomic.AtomicBoolean) o0).get();
        return i0;
    }

    /** k()LO2/j; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o8 = api.O2.ImportUiState$j.$allocate();
        o2 = api.O2.ImportUiState$l$k$l.a;
        i6 = 28;
        i7 = 0;
        o7 = null;
        i1 = 0;
        o1 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o0 = o8;
        ((api.O2.ImportUiState$j) o0).$init(o1, o2, o3, o4, i5, i6, o7);
        return o8;
    }

    /** k0(LO2/i;)V */
    public static void k0(Object self, Object action) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "action";
        api.kotlin.jvm.internal.Intrinsics.g(action, o0);
        o0 = ((api.M5.UiStateViewModel) self).getSerial();
        o1 = api.N2.ImportViewModel$e.$allocate();
        ((api.N2.ImportViewModel$e) o1).$init(self, action);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** l0()I */
    public static int l0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.N2.b) self).dialogOnScreen;
        i1 = 1;
        ((api.java.util.concurrent.atomic.AtomicBoolean) o0).set(i1);
        o0 = ((api.N2.b) self).dialogGeneration;
        i0 = ((api.java.util.concurrent.atomic.AtomicInteger) o0).incrementAndGet();
        o1 = api.N2.b.t;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "The dialog instance #";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(i0);
        o3 = " is registered";
        ((api.java.lang.StringBuilder) o2).append(o3);
        o2 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.C3.Logger) o1).info(o2);
        return i0;
    }

    /** m0(LO2/l;)LO2/c; */
    public static Object m0(Object self, Object pendingImport) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N2.b) self).storageImpExManager;
                    o1 = ((api.O2.PendingImport) pendingImport).getUri();
                    o0 = ((api.L.StorageImpExManager) o0).d(o1);
                    i1 = (o0 instanceof api.j0.CollectRequisiteImportResult$b ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.O2.ImportUiState$c.$allocate();
                    o2 = ((api.O2.PendingImport) pendingImport).getUri();
                    o0 = bridge.Runtime.cast(o0, api.j0.CollectRequisiteImportResult$b.class);
                    o0 = ((api.j0.CollectRequisiteImportResult$b) o0).b();
                    o3 = ((api.N2.b) self).q0();
                    pendingImport = ((api.O2.PendingImport) pendingImport).getSelectedCategories();
                    ((api.O2.ImportUiState$c) o1).$init(o2, o0, o3, pendingImport);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return o1;
            }
        }
    }

    /** n0(LO2/c;)Z */
    public static int n0(Object self, Object importData) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.ImportUiState$c) importData).getSelectedCategories();
                    o1 = api.L.Category.Firewall;
                    i0 = ((api.java.util.List) o0).contains(o1);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    importData = ((api.O2.ImportUiState$c) importData).getRequisite();
                    importData = ((api.j0.RequisiteForImport) importData).b();
                    importData = ((api.L.DataToImpEx) importData).g();
                    importData = ((api.X.FirewallSettingsImpExData) importData).getEnabled();
                    o0 = api.java.lang.Boolean.TRUE;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(importData, o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 2:
                    importData = ((api.N2.b) self).processManager;
                    iA1 = ((api.Q0.ProcessManager) importData).b();
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    importData = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** o0(LO2/c;)Z */
    public static int o0(Object self, Object importData) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k3.AndroidVersion.a;
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidSOrNewer();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.O2.ImportUiState$c) importData).getSelectedCategories();
                    o2 = api.L.Category.AdvancedSettings;
                    i0 = ((api.java.util.List) o0).contains(o2);
                    if (i0 == 0) { block = 7; continue; }
                case 3:
                    importData = ((api.O2.ImportUiState$c) importData).getRequisite();
                    importData = ((api.j0.RequisiteForImport) importData).b();
                    importData = ((api.L.DataToImpEx) importData).o();
                    importData = ((api.f0.SamsungPaySettingsImpExData) importData).b();
                    o0 = api.java.lang.Boolean.TRUE;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(importData, o0);
                    if (iA1 == 0) { block = 7; continue; }
                case 4:
                    importData = ((api.N2.b) self).processManager;
                    iA1 = ((api.Q0.ProcessManager) importData).b();
                    o0 = ((api.N2.b) self).androidPermissionManager;
                    i0 = ((api.o.AndroidPermissionManager) o0).a();
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    i1 = 1;
                case 7:
                    return i1;
            }
        }
    }

    /** p0(LO2/c;)Z */
    public static int p0(Object self, Object importData) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k3.AndroidVersion.a;
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidSOrNewer();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.O2.ImportUiState$c) importData).getSelectedCategories();
                    o2 = api.L.Category.GeneralSettings;
                    i0 = ((api.java.util.List) o0).contains(o2);
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    importData = ((api.O2.ImportUiState$c) importData).getRequisite();
                    importData = ((api.j0.RequisiteForImport) importData).b();
                    importData = ((api.L.DataToImpEx) importData).p();
                    importData = ((api.g0.SettingsImpExData) importData).getWatchdogEnabled();
                    o0 = api.java.lang.Boolean.TRUE;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(importData, o0);
                    if (iA1 == 0) { block = 6; continue; }
                case 4:
                    importData = ((api.N2.b) self).androidPermissionManager;
                    iA1 = ((api.o.AndroidPermissionManager) importData).a();
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    i1 = 1;
                case 6:
                    return i1;
            }
        }
    }

    /** q0()LO2/o; */
    public static Object q0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        o0 = api.O2.ThemeSnapshot.$allocate();
        o1 = ((api.N2.b) self).settingsManager;
        o1 = ((api.a1.SettingsManager) o1).getTheme();
        o2 = ((api.N2.b) self).settingsManager;
        i2 = ((api.a1.SettingsManager) o2).getHighContrastTheme();
        o3 = ((api.N2.b) self).settingsManager;
        o3 = ((api.a1.SettingsManager) o3).getLanguageCode();
        ((api.O2.ThemeSnapshot) o0).$init(o1, i2, o3);
        return o0;
    }

    /** r0(I)V */
    public static void r0(Object self, int generation) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    generation = ((api.N2.b) self).i0(generation);
                    if (generation == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.N2.b) self).dialogOnScreen;
                    i0 = 0;
                    o0 = null;
                    ((api.java.util.concurrent.atomic.AtomicBoolean) oA1).set(i0);
                case 2:
                    return;
            }
        }
    }

    /** v(LO2/j;)Z */
    public static int v(Object self, Object state) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    state = ((api.O2.ImportUiState$j) state).getDataForImport();
                    if (state == null) { block = 4; continue; }
                case 1:
                    state = ((api.O2.ImportUiState$c) state).getThemeSnapshot();
                    if (state != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.N2.b) self).q0();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, state);
                    iA1 = iA1 ^ 1;
                    return iA1;
                case 4:
                    iA1 = 0;
                    state = null;
                    return iA1;
            }
        }
    }

    /** x()V */
    public static void x(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M5.UiStateViewModel) self).getSerial();
        o1 = api.N2.b$c.$allocate();
        ((api.N2.b$c) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** y(Ljava/util/Set;)LO2/k; */
    public static Object y(Object self, Object skipped) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Collection) skipped).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.O2.ImportUiState$i$k$i.$allocate();
                    ((api.O2.ImportUiState$i$k$i) o0).$init(skipped);
                    block = 3; continue;
                case 2:
                    o0 = api.O2.ImportUiState$k$k$k.a;
                case 3:
                    return o0;
            }
        }
    }

    /** z(LO2/c;Ljava/util/Set;)LO2/k; */
    public static Object z(Object self, Object importData, Object skipped) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O2.ImportUiState$c) importData).getSelectedCategories();
                    o1 = api.L.Category.Annoyances;
                    i0 = ((api.java.util.List) o0).contains(o1);
                    o1 = ((api.O2.ImportUiState$c) importData).getRequisite();
                    o1 = ((api.j0.RequisiteForImport) o1).b();
                    o1 = ((api.L.DataToImpEx) o1).f();
                    o1 = ((api.V.FilteringSettingsImpExData) o1).getAnnoyancesBlockingEnabled();
                    o2 = api.java.lang.Boolean.TRUE;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    o3 = ((api.N2.b) self).H();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.java.util.Collection) o3).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    importData = api.O2.ImportUiState$b$k$b.$allocate();
                    skipped = ((api.N2.b) self).I();
                    ((api.O2.ImportUiState$b$k$b) importData).$init(o3, skipped);
                    return importData;
                case 4:
                    o0 = ((api.O2.ImportUiState$c) importData).getSelectedCategories();
                    o1 = api.L.Category.NetworkSettings;
                    i0 = ((api.java.util.List) o0).contains(o1);
                    o1 = ((api.O2.ImportUiState$c) importData).getRequisite();
                    o1 = ((api.j0.RequisiteForImport) o1).b();
                    o1 = ((api.L.DataToImpEx) o1).h();
                    o1 = ((api.Y.HttpsFilteringSettingsImpExData) o1).getHttpsFilteringEnabled();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    o2 = ((api.N2.b) self).httpsFilteringManager;
                    o2 = ((api.J.HttpsFilteringManager) o2).B4();
                    i2 = ((api.J.HttpsFilteringState) o2).getCertificateInstalled();
                    i2 = i2 ^ 1;
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    importData = api.O2.ImportUiState$c$k$c.a;
                    return importData;
                case 8:
                    importData = ((api.N2.b) self).C(importData, skipped);
                    return importData;
            }
        }
    }
}
