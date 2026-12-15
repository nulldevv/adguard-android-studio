package lowered.com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt (com.adguard.android.management.filtering.b) */
public final class FilteringManagerImpl {
    /** Lcom/adguard/android/management/filtering/b$d; */
    public static Object t;
    /** LF2/n; */
    public static Object u;
    /** Landroid/content/Context; */
    public Object context;
    /** Lt1/r; */
    public Object filteringSettingsStorage;
    /** Lt1/t; */
    public Object filtersStorage;
    /** LD/b; */
    public Object permissionsProvider;
    /** Lh/d; */
    public Object appsProvider;
    /** LB4/f; */
    public Object localization;
    /** Lp2/e; */
    public Object bus;
    /** LC/d; */
    public Object flmCrud;
    /** LC/f; */
    public Object flmUpdate;
    /** LT2/a; */
    public Object httpClient;
    /** Lp2/M; */
    public Object threading;
    /** Lm6/g; */
    public Object assistant;
    /** Lp2/K; */
    public Object singleThreadForPermissions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.management.filtering.FilteringManagerImpl$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$d) o0).$init(o1);
        api.com.adguard.android.management.filtering.FilteringManagerImpl.t = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.com.adguard.android.management.filtering.FilteringManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.com.adguard.android.management.filtering.FilteringManagerImpl.u = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lt1/r;Lt1/t;LD/b;Lh/d;LB4/f;Lp2/e;LC/d;LC/f;LT2/a;Lp2/M;)V */
    public static void initialize(Object self, Object context, Object filteringSettingsStorage, Object filtersStorage, Object permissionsProvider, Object appsProvider, Object localization, Object bus, Object flmCrud, Object flmUpdate, Object httpClient, Object threading) throws Throwable {
        Object o0 = null;
        int iA4 = 0, iA5 = 0, iA6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "filteringSettingsStorage";
        api.kotlin.jvm.internal.Intrinsics.f(filteringSettingsStorage, o0);
        o0 = "filtersStorage";
        api.kotlin.jvm.internal.Intrinsics.f(filtersStorage, o0);
        o0 = "permissionsProvider";
        api.kotlin.jvm.internal.Intrinsics.f(permissionsProvider, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.f(appsProvider, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.f(localization, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        o0 = "flmCrud";
        api.kotlin.jvm.internal.Intrinsics.f(flmCrud, o0);
        o0 = "flmUpdate";
        api.kotlin.jvm.internal.Intrinsics.f(flmUpdate, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.Intrinsics.f(httpClient, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = "safebrowsing";
        ((api.P2.BaseUpdatableModule) self).$init(o0, threading);
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).context = context;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage = filteringSettingsStorage;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage = filtersStorage;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).permissionsProvider = permissionsProvider;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).appsProvider = appsProvider;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).localization = localization;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).bus = bus;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmCrud = flmCrud;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmUpdate = flmUpdate;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).httpClient = httpClient;
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).threading = threading;
        context = api.com.adguard.android.management.filtering.FilteringManagerImpl$g.$allocate();
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$g) context).$init(self);
        context = api.m6.h.a(context);
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).assistant = context;
        context = "filtering-manager-permissions";
        context = ((api.p2.Threading) threading).b(context);
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).singleThreadForPermissions = context;
        context = api.com.adguard.android.management.filtering.FilteringManagerImpl$a.$allocate();
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$a) context).$init(self);
        filteringSettingsStorage = api.h.AppsProvider$e.class;
        filtersStorage = api.kotlin.jvm.internal.Reflection.b(filteringSettingsStorage);
        iA4 = 0;
        permissionsProvider = null;
        iA5 = 0;
        appsProvider = null;
        iA6 = 1;
        filteringSettingsStorage = bus;
        bus = context;
        ((api.p2.Bus) filteringSettingsStorage).c(filtersStorage, iA4, iA5, iA6, bus);
        context = api.com.adguard.android.management.filtering.FilteringManagerImpl.u;
        filteringSettingsStorage = "Filtering manager is initialized";
        ((api.F2.Logger) context).info(filteringSettingsStorage);
        return;
    }

    /** S1()LF2/n; */
    public static Object S1() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.management.filtering.FilteringManagerImpl.u;
        return o0;
    }

    /** V1(Lcom/adguard/android/management/filtering/b;)Lh/d; */
    public static Object V1(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).appsProvider;
        return arg1;
    }

    /** W1(Lcom/adguard/android/management/filtering/b;)Lp2/e; */
    public static Object W1(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).bus;
        return arg1;
    }

    /** X1()Lcom/adguard/android/management/filtering/b$d; */
    public static Object X1() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.management.filtering.FilteringManagerImpl.t;
        return o0;
    }

    /** Y1(Lcom/adguard/android/management/filtering/b;)Landroid/content/Context; */
    public static Object Y1(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).context;
        return arg1;
    }

    /** Z1(Lcom/adguard/android/management/filtering/b;)LC/d; */
    public static Object Z1(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).flmCrud;
        return arg1;
    }

    /** a2(Lcom/adguard/android/management/filtering/b;)LC/f; */
    public static Object a2(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).flmUpdate;
        return arg1;
    }

    /** b2(Lcom/adguard/android/management/filtering/b;)LT2/a; */
    public static Object b2(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).httpClient;
        return arg1;
    }

    /** c2(Lcom/adguard/android/management/filtering/b;)LB4/f; */
    public static Object c2(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).localization;
        return arg1;
    }

    /** d2(Lcom/adguard/android/management/filtering/b;Lcom/adguard/android/management/filtering/a$e;)Ljava/lang/String; */
    public static Object d2(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).getLogMessage(arg2);
        return arg1;
    }

    /** e2(Lcom/adguard/android/management/filtering/b;)LD/b; */
    public static Object e2(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).permissionsProvider;
        return arg1;
    }

    /** f2(Lcom/adguard/android/management/filtering/b;)V */
    public static void f2(Object arg1) throws Throwable {
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).c3();
        return;
    }

    /** g2(Lcom/adguard/android/management/filtering/b;Lh/d$e;)V */
    public static void g2(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).d3(arg2);
        return;
    }

    /** h2(Lcom/adguard/android/management/filtering/b;Lcom/adguard/corelibs/CoreLibs$UpdateResult;Ljava/lang/Exception;)Lcom/adguard/android/management/filtering/a$e; */
    public static Object h2(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).j3(arg2, arg3);
        return arg1;
    }

    /** A2()Ljava/lang/String; */
    public static Object getCustomReferer(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).k();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).y();
                case 2:
                    return o0;
            }
        }
    }

    /** B2()Ljava/lang/String; */
    public static Object getCustomUserAgent(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).J();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).z();
                case 2:
                    return o0;
            }
        }
    }

    /** C1(Ljava/lang/String;)V */
    public static void setAllowListRules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
        ((api.t1.FiltersStorage) o0).k(arg1);
        return;
    }

    /** C2()Z */
    public static int getDisableCacheForThirdPartyRequests(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).L();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).A();
                case 3:
                    return i0;
            }
        }
    }

    /** D(Ljava/lang/String;)V */
    public static void D(Object self, Object rule) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "rule";
                        api.kotlin.jvm.internal.Intrinsics.f(rule, o0);
                        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllUserRules();
                        i0 = ((api.java.util.List) o0).contains(rule);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisabledUserRules();
                        i0 = ((api.java.util.List) o0).contains(rule);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    bridge.Runtime.unlock(self);
                    return;
                case 7:
                    try {
                        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisabledUserRules();
                        rule = api.n6.q.I0(o0, rule);
                        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setDisabledUserRules(rule);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(self);
                    return;
                case 9:
                    rule = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) rule;
            }
        }
    }

    /** D2()Z */
    public static int getDisableThirdPartyRequestsAuthorization(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).j();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).B();
                case 3:
                    return i0;
            }
        }
    }

    /** E()Z */
    public static int getWriteHar(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).E();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).Y();
                case 3:
                    return i0;
            }
        }
    }

    /** E2()Ljava/util/HashSet; */
    public static Object getDisabledFilterGroups(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAdBlockingEnabled();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o1 = api.com.adguard.android.management.filtering.FilteringManager.b;
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManager$b) o1).a();
                    ((api.java.util.AbstractCollection) o0).addAll(o1);
                case 2:
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getLanguageSpecificAdBlockingEnabled();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o1 = api.com.adguard.android.model.filter.FilterGroup.Language;
                    ((api.java.util.HashSet) o0).add(o1);
                case 4:
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAnnoyancesBlockingEnabled();
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    o1 = api.com.adguard.android.management.filtering.FilteringManager.b;
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManager$b) o1).c();
                    ((api.java.util.AbstractCollection) o0).addAll(o1);
                case 6:
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getStealthModeEnabled();
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    o1 = api.com.adguard.android.model.filter.FilterGroup.Privacy;
                    ((api.java.util.HashSet) o0).add(o1);
                case 8:
                    return o0;
            }
        }
    }

    /** F0(Z)V */
    public static void setBrowsingSecurityEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.t1.FilteringSettingsStorage) o0).I(oA1);
        return;
    }

    /** F2(Z)Ljava/util/List; */
    public static Object F2(Object self, int fullFunctionalityAvailable) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).i2();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.h1.FilterWithMeta.class);
                    if (fullFunctionalityAvailable != 0) { block = 4; continue; }
                case 3:
                    o4 = api.com.adguard.android.management.filtering.FilteringManager.b;
                    o4 = ((api.com.adguard.android.management.filtering.FilteringManager$b) o4).d();
                    o5 = ((api.h1.FilterWithMeta) o3).a();
                    o5 = ((api.h1.Filter) o5).getGroup();
                    i4 = api.n6.q.b0(o4, o5);
                    if (i4 != 0) { block = 1; continue; }
                case 4:
                    o4 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisabledFilterGroups();
                    o5 = ((api.h1.FilterWithMeta) o3).a();
                    o5 = ((api.h1.Filter) o5).getGroup();
                    i4 = api.n6.q.b0(o4, o5);
                    if (i4 != 0) { block = 1; continue; }
                case 5:
                    o3 = ((api.h1.FilterWithMeta) o3).c();
                    i3 = ((api.h1.FilterMeta) o3).a();
                    if (i3 == 0) { block = 1; continue; }
                case 6:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** G2()Ljava/lang/String; */
    public static Object G2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllowListRules();
        o6 = "\n";
        o1 = new api.java.lang.String[] {(api.java.lang.String) o6};
        i4 = 6;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = api.V7.o.D0(o0, o1, i2, i3, i4, o5);
        o7 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisabledAllowListRules();
        o8 = new api.java.lang.String[] {(api.java.lang.String) o6};
        i11 = 6;
        i12 = 0;
        o12 = null;
        i9 = 0;
        o9 = null;
        i10 = 0;
        o10 = null;
        o1 = api.V7.o.D0(o7, o8, i9, i10, i11, o12);
        o1 = api.n6.q.d1(o1);
        o2 = api.n6.q.D0(o0, o1);
        o8 = api.com.adguard.android.management.filtering.FilteringManagerImpl$j.e;
        i9 = 30;
        i10 = 0;
        o10 = null;
        o3 = "\n";
        i4 = 0;
        o4 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o0 = api.n6.q.v0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
        return o0;
    }

    /** H(Ljava/lang/String;)V */
    public static void H(Object self, Object rule) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "rule";
                        api.kotlin.jvm.internal.Intrinsics.f(rule, o0);
                        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisabledUserRules();
                        i0 = ((api.java.util.List) o0).contains(rule);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisabledUserRules();
                        rule = api.n6.q.E0(o0, rule);
                        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setDisabledUserRules(rule);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return;
                case 6:
                    rule = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) rule;
            }
        }
    }

    /** H2()Ljava/lang/String; */
    public static Object H2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllUserRules();
        o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisabledUserRules();
        o1 = api.n6.q.d1(o1);
        o2 = api.n6.q.D0(o0, o1);
        i9 = 62;
        i10 = 0;
        o10 = null;
        o3 = "\n";
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        o0 = api.n6.q.v0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
        return o0;
    }

    /** I2()Lcom/adguard/android/storage/FilteringQuality; */
    public static Object getFilteringQuality(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).m();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.storage.FilteringQuality.Full;
                case 2:
                    return o0;
            }
        }
    }

    /** J2(Lcom/adguard/android/model/filter/FilterGroup;)Ljava/util/List; */
    public static Object J2(Object self, Object group) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "group";
                    api.kotlin.jvm.internal.Intrinsics.f(group, o0);
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).i2();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.h1.FilterWithMeta.class);
                    o3 = ((api.h1.FilterWithMeta) o3).a();
                    o3 = ((api.h1.Filter) o3).getGroup();
                    if (o3 != group) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    group = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).i3(o1);
                    return group;
            }
        }
    }

    /** K0(Z)V */
    public static void setAllowListEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.t1.FiltersStorage) o0).j(oA1);
        return;
    }

    /** K2()I */
    public static int getFirstPartyCookieValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).r();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).E();
                case 3:
                    return i0;
            }
        }
    }

    /** L0(IZ)Lp2/r; */
    public static Object L0(Object self, int uid, int filterTraffic) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).singleThreadForPermissions;
        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$o.$allocate();
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$o) o1).$init(self, uid, filterTraffic);
        oA1 = api.p2.WorkExecutor$P.a(o0, o1);
        return oA1;
    }

    /** L2()Z */
    public static int getHideIpAddress(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).a();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).G();
                case 3:
                    return i0;
            }
        }
    }

    /** M2()Z */
    public static int getHideRefererFromThirdParties(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).K();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).H();
                case 3:
                    return i0;
            }
        }
    }

    /** N(Ljava/lang/String;)V */
    public static void setDisabledAllowListRules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
        ((api.t1.FiltersStorage) o0).N(arg1);
        return;
    }

    /** N0(Z)V */
    public static void setAdBlockingEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.t1.FilteringSettingsStorage) o0).h(oA1);
        return;
    }

    /** N2()Z */
    public static int getHideSearchQuery(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).b();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).I();
                case 3:
                    return i0;
            }
        }
    }

    /** O0()Ljava/util/List; */
    public static Object O0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.com.adguard.android.management.filtering.FilteringManagerImpl$l.$allocate();
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$l) o0).$init(self);
        i1 = 2;
        o1 = new api.B6.Functions$a[i1];
        o2 = api.com.adguard.android.management.filtering.FilteringManagerImpl$k.e;
        i3 = 0;
        o3 = null;
        ((Object[]) o1)[i3] = o2;
        i2 = 1;
        ((Object[]) o1)[i2] = o0;
        o0 = api.n6.q.p(o1);
        return o0;
    }

    /** O2()Z */
    public static int getHideUserAgent(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).H();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).J();
                case 3:
                    return i0;
            }
        }
    }

    /** P1()Ljava/lang/Object; */
    public static Object P1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).n2();
        return o0;
    }

    /** P2()Z */
    public static int getHttpSpaceJuggling(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).l();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).K();
                case 3:
                    return i0;
            }
        }
    }

    /** Q1(Z)V */
    public static void setStealthModeEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.t1.FilteringSettingsStorage) o0).s(oA1);
        return;
    }

    /** Q2()Z */
    public static int getHttpSplitFragmentEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).p();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).L();
                case 3:
                    return i0;
            }
        }
    }

    /** R2()I */
    public static int getHttpSplitFragmentSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).o();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).M();
                case 3:
                    return i0;
            }
        }
    }

    /** S2()Z */
    public static int getIncreaseFirstPacketSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).G();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).N();
                case 3:
                    return i0;
            }
        }
    }

    /** T2()Z */
    public static int getLanguageSpecificAdBlockingEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).O();
                case 3:
                    return i0;
            }
        }
    }

    /** U(Z)V */
    public static void setUserFiltersEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.t1.FiltersStorage) o0).i(oA1);
        return;
    }

    /** U0()Ljava/util/List; */
    public static Object U0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisabledFilterGroups();
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).i2();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.h1.FilterWithMeta.class);
                    o5 = ((api.h1.FilterWithMeta) o4).c();
                    i5 = ((api.h1.FilterMeta) o5).a();
                    if (i5 == 0) { block = 1; continue; }
                case 3:
                    o5 = ((api.h1.FilterWithMeta) o4).a();
                    o5 = ((api.h1.Filter) o5).getGroup();
                    if (o5 == null) { block = 1; continue; }
                case 4:
                    o4 = ((api.h1.FilterWithMeta) o4).a();
                    o4 = ((api.h1.Filter) o4).getGroup();
                    i4 = api.n6.q.b0(o0, o4);
                    if (i4 != 0) { block = 1; continue; }
                case 5:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 6:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(o2, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o1 = ((api.java.lang.Iterable) o2).iterator();
                case 7:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.h1.FilterWithMeta.class);
                    i2 = ((api.h1.FilterWithMeta) o2).b();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 7; continue;
                case 9:
                    return o0;
            }
        }
    }

    /** U2(Lcom/adguard/android/management/filtering/a$e;)Ljava/lang/String; */
    public static Object getLogMessage(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.adguard.android.management.filtering.FilteringManager$e$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "Safebrowsing DB update failed";
                    block = 6; continue;
                case 2:
                    i0 = (arg1 instanceof api.com.adguard.android.management.filtering.FilteringManager$e$c ? 1 : 0);
                    o1 = " milliseconds later";
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.management.filtering.FilteringManager$e$c.class);
                    l2 = ((api.com.adguard.android.management.filtering.FilteringManager$e$c) arg1).a();
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Safebrowsing DB is up to date and should be updated next time ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(l2);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    block = 6; continue;
                case 4:
                    i0 = (arg1 instanceof api.com.adguard.android.management.filtering.FilteringManager$e$b ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.management.filtering.FilteringManager$e$b.class);
                    l2 = ((api.com.adguard.android.management.filtering.FilteringManager$e$b) arg1).a();
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Safebrowsing DB has been updated and should be updated next time ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(l2);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                case 6:
                    return arg1;
                case 7:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** V2()Z */
    public static int getProtectFromDpi(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).t();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).P();
                case 3:
                    return i0;
            }
        }
    }

    /** W2()Z */
    public static int getRemoveXClientDataHeader(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).F();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).Q();
                case 3:
                    return i0;
            }
        }
    }

    /** X2()Z */
    public static int getSelfDestructingFirstPartyCookie(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).n();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).R();
                case 3:
                    return i0;
            }
        }
    }

    /** Y2()Z */
    public static int getSelfDestructingThirdPartyCookie(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).f();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).S();
                case 3:
                    return i0;
            }
        }
    }

    /** Z2()Z */
    public static int getSendDoNotTrackSignals(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).A();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).T();
                case 3:
                    return i0;
            }
        }
    }

    /** a()Ljava/util/List; */
    public static Object getAllUserRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
                    o0 = ((api.t1.FiltersStorage) o0).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).m();
                case 2:
                    return o0;
            }
        }
    }

    /** a3()I */
    public static int getSplitDelayMs(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).w();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).U();
                case 3:
                    return i0;
            }
        }
    }

    /** b(Z)Lcom/adguard/android/management/filtering/a$c; */
    public static Object b(Object self, int fullFunctionalityAvailable) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o26 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0, i11 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i27 = 0, i28 = 0, i29 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).F2(fullFunctionalityAvailable);
                    o2 = api.n6.q.d1(o0);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getUserFiltersEnabled();
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).H2();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getUserFiltersEnabled();
                    i7 = 0;
                    o7 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = o7;
                case 3:
                    o1 = "";
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o4 = o1;
                    block = 6; continue;
                case 5:
                    o4 = o0;
                case 6:
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllowListEnabled();
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).G2();
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllowListEnabled();
                    if (i6 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o0 = o7;
                case 9:
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    o6 = o1;
                    block = 12; continue;
                case 11:
                    o6 = o0;
                case 12:
                    o13 = api.com.adguard.android.management.filtering.FilteringManager$d.$allocate();
                    o1 = o13;
                    ((api.com.adguard.android.management.filtering.FilteringManager$d) o1).$init(o2, i3, o4, i5, o6);
                    o9 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getFilteringQuality();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBrowsingSecurityEnabled();
                    if (i0 == 0) { block = 16; continue; }
                case 13:
                    if (fullFunctionalityAvailable == 0) { block = 16; continue; }
                case 14:
                    i0 = 1;
                case 15:
                    i10 = i0;
                    block = 17; continue;
                case 16:
                    i0 = 0;
                    o0 = null;
                    block = 15; continue;
                case 17:
                    i11 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getWriteHar();
                    o0 = api.com.adguard.android.management.filtering.FilteringManager$c$f.$allocate();
                    o15 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).m2();
                    o16 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).p2();
                    o17 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).l2();
                    o18 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).j2();
                    o19 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).k2();
                    i20 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBlockLocation();
                    i21 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBlockPushApi();
                    i22 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBlockWebRtc();
                    i23 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisableThirdPartyRequestsAuthorization();
                    i24 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisableCacheForThirdPartyRequests();
                    i25 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getRemoveXClientDataHeader();
                    o26 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).o2();
                    i27 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSplitDelayMs();
                    i28 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSendDoNotTrackSignals();
                    i29 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideSearchQuery();
                    o14 = o0;
                    ((api.com.adguard.android.management.filtering.FilteringManager$c$f) o14).$init(o15, o16, o17, o18, o19, i20, i21, i22, i23, i24, i25, o26, i27, i28, i29);
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getStealthModeEnabled();
                    if (i1 == 0) { block = 20; continue; }
                case 18:
                    if (fullFunctionalityAvailable == 0) { block = 20; continue; }
                case 19:
                    o12 = o0;
                    block = 21; continue;
                case 20:
                    o12 = o7;
                case 21:
                    o0 = api.com.adguard.android.management.filtering.FilteringManager$c.$allocate();
                    o8 = o0;
                    ((api.com.adguard.android.management.filtering.FilteringManager$c) o8).$init(o9, i10, i11, o12, o13);
                    return o0;
            }
        }
    }

    /** b0()Z */
    public static int getStealthModeEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).b0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).V();
                case 3:
                    return i0;
            }
        }
    }

    /** b3()I */
    public static int getThirdPartyCookieValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).g();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).W();
                case 3:
                    return i0;
            }
        }
    }

    /** c()Ljava/util/List; */
    public static Object getDisabledUserRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
                    o0 = ((api.t1.FiltersStorage) o0).c();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).D();
                case 2:
                    return o0;
            }
        }
    }

    /** c3()V */
    public static void c3(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).bus;
        o1 = api.h3.StorageChanged.$allocate();
        o2 = api.o1.StorageKey.FiltersMeta;
        ((api.h3.StorageChanged) o1).$init(o2);
        o2 = api.h3.StorageChanged.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        ((api.p2.Bus) o0).b(o2, o1);
        return;
    }

    /** d()Z */
    public static int getUserFiltersEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
                    o0 = ((api.t1.FiltersStorage) o0).d();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).X();
                case 3:
                    return i0;
            }
        }
    }

    /** d3(Lh/d$e;)V */
    public static void d3(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).singleThreadForPermissions;
        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$m.$allocate();
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$m) o1).$init(self, event);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** e3(Lcom/adguard/android/management/filtering/a$c;)V */
    public static void e3(Object self, Object params) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManager$c) params).d();
        o0 = ((api.com.adguard.android.management.filtering.FilteringManager$d) o0).a();
        o0 = api.n6.q.Z0(o0);
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).s2(o0);
        ((api.com.adguard.android.management.filtering.FilteringManager$c) params).g(o0);
        return;
    }

    /** f3(Ljava/util/List;)V */
    public static void setAllUserRules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
        ((api.t1.FiltersStorage) o0).f(arg1);
        return;
    }

    /** g()Z */
    public static int getAllowListEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
                    o0 = ((api.t1.FiltersStorage) o0).g();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).n();
                case 3:
                    return i0;
            }
        }
    }

    /** g0()J */
    public static long getBrowsingSecurityRecommendedUpdateTime(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).g0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    l0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).u();
                case 3:
                    return l0;
            }
        }
    }

    /** g3(J)V */
    public static void setBrowsingSecurityRecommendedUpdateTime(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Long.valueOf(arg1);
        ((api.t1.FilteringSettingsStorage) o0).d(oA1);
        return;
    }

    /** h1()Ljava/util/Map; */
    public static Object h1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).singleThreadForPermissions;
        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$n.$allocate();
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$n) o1).$init(self);
        o0 = api.p2.WorkExecutor$P.a(o0, o1);
        o0 = ((api.p2.Future) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }

    /** h3(Ljava/util/List;)V */
    public static void setDisabledUserRules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
        ((api.t1.FiltersStorage) o0).h(arg1);
        return;
    }

    /** i2()Ljava/util/List; */
    public static Object i2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmCrud;
                    o0 = ((api.C.FlmFilterCrudDelegate) o0).e();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.flm.protobuf.StoredFilterMetadata.class);
                    i3 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) o3).getId();
                    i4 = -2147483648;
                    if (i3 == i4) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = api.C.FlmModelMapper.i(o1);
                    return o0;
            }
        }
    }

    /** i3(Ljava/util/List;)Ljava/util/List; */
    public static Object i3(Object self, Object filtersWithMeta) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        i0 = 3;
        o0 = new api.kotlin.jvm.functions.Function1[i0];
        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$p.e;
        i2 = 0;
        o2 = null;
        ((Object[]) o0)[i2] = o1;
        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$q.e;
        i2 = 1;
        ((Object[]) o0)[i2] = o1;
        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$r.e;
        i2 = 2;
        ((Object[]) o0)[i2] = o1;
        o0 = api.q6.a.b(o0);
        filtersWithMeta = api.n6.q.S0(filtersWithMeta, o0);
        return filtersWithMeta;
    }

    /** j0(Ljava/lang/String;)V */
    public static void j0(Object self, Object rule) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "rule";
                        api.kotlin.jvm.internal.Intrinsics.f(rule, o0);
                        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisabledUserRules();
                        o0 = api.n6.q.E0(o0, rule);
                        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setDisabledUserRules(o0);
                        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllUserRules();
                        rule = api.n6.q.E0(o0, rule);
                        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setAllUserRules(rule);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    rule = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) rule;
            }
        }
    }

    /** j1(Lh1/d;Z)V */
    public static void j1(Object self, Object filterWithMeta, int enabled) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filterWithMeta";
                    api.kotlin.jvm.internal.Intrinsics.f(filterWithMeta, o0);
                    o0 = ((api.h1.FilterWithMeta) filterWithMeta).c();
                    i0 = ((api.h1.FilterMeta) o0).a();
                    if (i0 != enabled) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmCrud;
                    iA1 = ((api.h1.FilterWithMeta) filterWithMeta).b();
                    filterWithMeta = api.java.lang.Integer.valueOf(iA1);
                    filterWithMeta = api.n6.q.e(filterWithMeta);
                    ((api.C.FlmFilterCrudDelegate) o0).b(filterWithMeta, enabled);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).c3();
                    return;
            }
        }
    }

    /** j2()Lcom/adguard/android/management/filtering/a$c$a; */
    public static Object j2(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideIpAddress();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.management.filtering.FilteringManager$c$a.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideIpAddress();
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getCustomIpAddress();
                    ((api.com.adguard.android.management.filtering.FilteringManager$c$a) o0).$init(i1, o2);
                    block = 3; continue;
                case 2:
                    o0 = api.com.adguard.android.management.filtering.FilteringManager$c$a.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideIpAddress();
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o2).F();
                    ((api.com.adguard.android.management.filtering.FilteringManager$c$a) o0).$init(i1, o2);
                case 3:
                    return o0;
            }
        }
    }

    /** j3(Lcom/adguard/corelibs/CoreLibs$UpdateResult;Ljava/lang/Exception;)Lcom/adguard/android/management/filtering/a$e; */
    public static Object j3(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.adguard.android.management.filtering.FilteringManager$e$a.a;
                    block = 11; continue;
                case 2:
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    arg1 = api.com.adguard.android.management.filtering.FilteringManager$e$a.a;
                    block = 11; continue;
                case 4:
                    l0 = ((api.com.adguard.corelibs.CoreLibs$UpdateResult) arg1).timeToNextUpdateSeconds;
                    l2 = 0L;
                    iA2 = Long.compare(l0, l2);
                    l4 = 1000L;
                    if (iA2 <= 0) { block = 7; continue; }
                case 5:
                    iA2 = ((api.com.adguard.corelibs.CoreLibs$UpdateResult) arg1).updated;
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.com.adguard.android.management.filtering.FilteringManager$e$b.$allocate();
                    l0 = l0 * l4;
                    ((api.com.adguard.android.management.filtering.FilteringManager$e$b) arg1).$init(l0);
                    block = 11; continue;
                case 7:
                    iA2 = Long.compare(l0, l2);
                    if (iA2 <= 0) { block = 10; continue; }
                case 8:
                    iA1 = ((api.com.adguard.corelibs.CoreLibs$UpdateResult) arg1).updated;
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    arg1 = api.com.adguard.android.management.filtering.FilteringManager$e$c.$allocate();
                    l0 = l0 * l4;
                    ((api.com.adguard.android.management.filtering.FilteringManager$e$c) arg1).$init(l0);
                    block = 11; continue;
                case 10:
                    arg1 = api.com.adguard.android.management.filtering.FilteringManager$e$c.$allocate();
                    l0 = 3600000L;
                    ((api.com.adguard.android.management.filtering.FilteringManager$e$c) arg1).$init(l0);
                case 11:
                    return arg1;
            }
        }
    }

    /** k2()Lcom/adguard/android/management/filtering/a$c$b; */
    public static Object k2(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideRefererFromThirdParties();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.management.filtering.FilteringManager$c$b.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideRefererFromThirdParties();
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getCustomReferer();
                    ((api.com.adguard.android.management.filtering.FilteringManager$c$b) o0).$init(i1, o2);
                    block = 3; continue;
                case 2:
                    o0 = api.com.adguard.android.management.filtering.FilteringManager$c$b.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideRefererFromThirdParties();
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o2).y();
                    ((api.com.adguard.android.management.filtering.FilteringManager$c$b) o0).$init(i1, o2);
                case 3:
                    return o0;
            }
        }
    }

    /** l2()Lcom/adguard/android/management/filtering/a$c$c; */
    public static Object l2(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideUserAgent();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.management.filtering.FilteringManager$c$c.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideUserAgent();
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getCustomUserAgent();
                    ((api.com.adguard.android.management.filtering.FilteringManager$c$c) o0).$init(i1, o2);
                    block = 3; continue;
                case 2:
                    o0 = api.com.adguard.android.management.filtering.FilteringManager$c$c.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideUserAgent();
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o2).z();
                    ((api.com.adguard.android.management.filtering.FilteringManager$c$c) o0).$init(i1, o2);
                case 3:
                    return o0;
            }
        }
    }

    /** m0()Z */
    public static int getBrowsingSecurityEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).m0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).t();
                case 3:
                    return i0;
            }
        }
    }

    /** m2()Lcom/adguard/android/management/filtering/a$c$d; */
    public static Object m2(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSelfDestructingFirstPartyCookie();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.management.filtering.FilteringManager$c$d.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSelfDestructingFirstPartyCookie();
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getFirstPartyCookieValue();
                    ((api.com.adguard.android.management.filtering.FilteringManager$c$d) o0).$init(i1, i2);
                    block = 3; continue;
                case 2:
                    o0 = api.com.adguard.android.management.filtering.FilteringManager$c$d.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSelfDestructingFirstPartyCookie();
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o2).E();
                    ((api.com.adguard.android.management.filtering.FilteringManager$c$d) o0).$init(i1, i2);
                case 3:
                    return o0;
            }
        }
    }

    /** n2()LR/c; */
    public static Object n2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o45 = null, o46 = null, o47 = null, o48 = null, o49 = null, o50 = null;
        int i3 = 0, i4 = 0, i13 = 0, i14 = 0, i15 = 0, i38 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = api.java.io.File.$allocate();
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) o0).context;
                    o2 = ((api.android.content.Context) o2).getFilesDir();
                    o3 = "filters";
                    ((api.java.io.File) o1).$init(o2, o3);
                    ((api.java.io.File) o1).mkdirs();
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).h1();
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAdBlockingEnabled();
                    o5 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAnnoyancesBlockingEnabled();
                    o6 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBrowsingSecurityEnabled();
                    o7 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getLanguageSpecificAdBlockingEnabled();
                    o8 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getStealthModeEnabled();
                    o9 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSelfDestructingFirstPartyCookie();
                    o10 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getFirstPartyCookieValue();
                    o11 = api.java.lang.Integer.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSelfDestructingThirdPartyCookie();
                    o12 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getThirdPartyCookieValue();
                    o13 = api.java.lang.Integer.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideUserAgent();
                    o14 = api.java.lang.Boolean.valueOf(i3);
                    o15 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getCustomUserAgent();
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideIpAddress();
                    o16 = api.java.lang.Boolean.valueOf(i3);
                    o17 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getCustomIpAddress();
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideRefererFromThirdParties();
                    o18 = api.java.lang.Boolean.valueOf(i3);
                    o19 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getCustomReferer();
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBlockLocation();
                    o20 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBlockPushApi();
                    o21 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBlockWebRtc();
                    o22 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisableThirdPartyRequestsAuthorization();
                    o23 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisableCacheForThirdPartyRequests();
                    o24 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getRemoveXClientDataHeader();
                    o25 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getProtectFromDpi();
                    o26 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getClientHelloSplitFragmentEnabled();
                    o27 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getClientHelloSplitFragmentSize();
                    o28 = api.java.lang.Integer.valueOf(i3);
                    o29 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getClientHelloSplitStrategy();
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHttpSplitFragmentEnabled();
                    o30 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHttpSplitFragmentSize();
                    o31 = api.java.lang.Integer.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSplitDelayMs();
                    o32 = api.java.lang.Integer.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHttpSpaceJuggling();
                    o33 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getIncreaseFirstPacketSize();
                    o34 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSendDoNotTrackSignals();
                    o35 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideSearchQuery();
                    o36 = api.java.lang.Boolean.valueOf(i3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getWriteHar();
                    o37 = api.java.lang.Boolean.valueOf(i3);
                    o3 = ((api.java.util.Map) o2).values();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 1:
                    i38 = ((api.java.util.Iterator) o3).hasNext();
                    o39 = o15;
                    i15 = 10;
                    if (i38 == 0) { block = 6; continue; }
                case 2:
                    o38 = ((api.java.util.Iterator) o3).next();
                    o38 = bridge.Runtime.cast(o38, api.D.FilteringPermissionsBundle.class);
                    o40 = o3;
                    o3 = ((api.o1.PersistentFilteringPermissionsBundle) o38).getPackageNames();
                    o41 = o14;
                    o14 = api.java.util.ArrayList.$allocate();
                    i15 = api.n6.q.x(o3, i15);
                    ((api.java.util.ArrayList) o14).$init(i15);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 3:
                    i15 = ((api.java.util.Iterator) o3).hasNext();
                    if (i15 == 0) { block = 5; continue; }
                case 4:
                    o15 = ((api.java.util.Iterator) o3).next();
                    o15 = bridge.Runtime.cast(o15, api.java.lang.String.class);
                    o42 = o3;
                    o3 = ((api.o1.PersistentFilteringPermissionsBundle) o38).getBlockAds();
                    o3 = api.m6.Tuples$t.a(o15, o3);
                    ((api.java.util.Collection) o14).add(o3);
                    o3 = o42;
                    block = 3; continue;
                case 5:
                    api.n6.q.C(o4, o14);
                    o15 = o39;
                    o3 = o40;
                    o14 = o41;
                    block = 1; continue;
                case 6:
                    o41 = o14;
                    o38 = api.n6.L.s(o4);
                    o2 = ((api.java.util.Map) o2).values();
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 7:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 12; continue; }
                case 8:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.D.FilteringPermissionsBundle.class);
                    o14 = ((api.o1.PersistentFilteringPermissionsBundle) o4).getPackageNames();
                    o40 = o2;
                    o2 = api.java.util.ArrayList.$allocate();
                    o42 = o13;
                    i13 = api.n6.q.x(o14, i15);
                    ((api.java.util.ArrayList) o2).$init(i13);
                    o13 = ((api.java.lang.Iterable) o14).iterator();
                case 9:
                    i14 = ((api.java.util.Iterator) o13).hasNext();
                    if (i14 == 0) { block = 11; continue; }
                case 10:
                    o14 = ((api.java.util.Iterator) o13).next();
                    o14 = bridge.Runtime.cast(o14, api.java.lang.String.class);
                    o15 = ((api.o1.PersistentFilteringPermissionsBundle) o4).getFilterTraffic();
                    o14 = api.m6.Tuples$t.a(o14, o15);
                    ((api.java.util.Collection) o2).add(o14);
                    i15 = 10;
                    block = 9; continue;
                case 11:
                    api.n6.q.C(o3, o2);
                    o2 = o40;
                    o13 = o42;
                    i15 = 10;
                    block = 7; continue;
                case 12:
                    o42 = o13;
                    o2 = api.n6.L.s(o3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getUserFiltersEnabled();
                    o40 = api.java.lang.Boolean.valueOf(i3);
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllUserRules();
                    o44 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisabledUserRules();
                    i4 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllowListEnabled();
                    o45 = api.java.lang.Boolean.valueOf(i4);
                    o46 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllowListRules();
                    o48 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisabledAllowListRules();
                    o4 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).i2();
                    o15 = api.java.util.ArrayList.$allocate();
                    i13 = 10;
                    i13 = api.n6.q.x(o4, i13);
                    ((api.java.util.ArrayList) o15).$init(i13);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 13:
                    i13 = ((api.java.util.Iterator) o4).hasNext();
                    if (i13 == 0) { block = 15; continue; }
                case 14:
                    o13 = ((api.java.util.Iterator) o4).next();
                    o13 = bridge.Runtime.cast(o13, api.h1.FilterWithMeta.class);
                    o14 = api.java.io.File.$allocate();
                    o43 = o4;
                    i4 = ((api.h1.FilterWithMeta) o13).b();
                    o49 = o3;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o50 = o2;
                    o2 = "filter_";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(i4);
                    o2 = ".txt";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.io.File) o14).$init(o1, o2);
                    o2 = ((api.java.io.File) o14).getAbsolutePath();
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) o0).flmCrud;
                    i4 = ((api.h1.FilterWithMeta) o13).b();
                    api.kotlin.jvm.internal.Intrinsics.c(o2);
                    ((api.C.FlmFilterCrudDelegate) o3).g(i4, o2);
                    o2 = api.m6.Tuples$t.a(o13, o2);
                    ((api.java.util.Collection) o15).add(o2);
                    o4 = o43;
                    o3 = o49;
                    o2 = o50;
                    block = 13; continue;
                case 15:
                    o50 = o2;
                    o49 = o3;
                    o1 = api.com.adguard.android.model.filter.FilterGroup.Annoyances;
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) o0).J2(o1);
                    o2 = api.com.adguard.android.model.filter.FilterGroup.Social;
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) o0).J2(o2);
                    o47 = api.n6.q.H0(o1, o2);
                    o1 = api.R.FilteringSettingsImpExData.$allocate();
                    o4 = o1;
                    o13 = o42;
                    o14 = o41;
                    o2 = o15;
                    o15 = o39;
                    o39 = o50;
                    o41 = o49;
                    o42 = o44;
                    o43 = o45;
                    o44 = o46;
                    o45 = o48;
                    o46 = o2;
                    ((api.R.FilteringSettingsImpExData) o4).$init(o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29, o30, o31, o32, o33, o34, o35, o36, o37, o38, o39, o40, o41, o42, o43, o44, o45, o46, o47);
                    return o1;
            }
        }
    }

    /** o2()Lcom/adguard/android/management/filtering/a$c$e; */
    public static Object o2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o9 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getProtectFromDpi();
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    o0 = api.com.adguard.android.management.filtering.FilteringManager$c$e.$allocate();
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getProtectFromDpi();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getClientHelloSplitFragmentEnabled();
                    i3 = 0;
                    o3 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getClientHelloSplitFragmentSize();
                    i4 = i1;
                    block = 4; continue;
                case 3:
                    i4 = i3;
                case 4:
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getClientHelloSplitFragmentEnabled();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getClientHelloSplitStrategy();
                case 6:
                    o5 = o1;
                    block = 8; continue;
                case 7:
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o1).Z();
                    block = 6; continue;
                case 8:
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHttpSplitFragmentEnabled();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHttpSplitFragmentSize();
                    i6 = i1;
                    block = 11; continue;
                case 10:
                    i6 = i3;
                case 11:
                    i7 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHttpSpaceJuggling();
                    i8 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getIncreaseFirstPacketSize();
                    o1 = o0;
                    i3 = i4;
                    o4 = o5;
                    i5 = i6;
                    i6 = i7;
                    i7 = i8;
                    ((api.com.adguard.android.management.filtering.FilteringManager$c$e) o1).$init(i2, i3, o4, i5, i6, i7);
                    block = 13; continue;
                case 12:
                    o0 = api.com.adguard.android.management.filtering.FilteringManager$c$e.$allocate();
                    i10 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getProtectFromDpi();
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i11 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o1).w();
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o12 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o1).x();
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i13 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o1).M();
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i14 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o1).K();
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i15 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o1).N();
                    o9 = o0;
                    ((api.com.adguard.android.management.filtering.FilteringManager$c$e) o9).$init(i10, i11, o12, i13, i14, i15);
                case 13:
                    return o0;
            }
        }
    }

    /** p1()Z */
    public static int p1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).i2();
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.h1.FilterWithMeta.class);
                    o1 = ((api.h1.FilterWithMeta) o1).c();
                    i1 = ((api.h1.FilterMeta) o1).a();
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    i2 = 1;
                case 7:
                    return i2;
            }
        }
    }

    /** p2()Lcom/adguard/android/management/filtering/a$c$g; */
    public static Object p2(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSelfDestructingThirdPartyCookie();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.management.filtering.FilteringManager$c$g.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSelfDestructingThirdPartyCookie();
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getThirdPartyCookieValue();
                    ((api.com.adguard.android.management.filtering.FilteringManager$c$g) o0).$init(i1, i2);
                    block = 3; continue;
                case 2:
                    o0 = api.com.adguard.android.management.filtering.FilteringManager$c$g.$allocate();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSelfDestructingThirdPartyCookie();
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o2).W();
                    ((api.com.adguard.android.management.filtering.FilteringManager$c$g) o0).$init(i1, i2);
                case 3:
                    return o0;
            }
        }
    }

    /** q2()Z */
    public static int getAnnoyancesBlockingEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).c();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).p();
                case 3:
                    return i0;
            }
        }
    }

    /** r0()Ljava/lang/String; */
    public static Object getDisabledAllowListRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
                    o0 = ((api.t1.FiltersStorage) o0).r0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).C();
                case 2:
                    return o0;
            }
        }
    }

    /** r2()Lcom/adguard/android/management/filtering/b$c; */
    public static Object getAssistant(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).assistant;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.management.filtering.FilteringManagerImpl$c.class);
        return o0;
    }

    /** s2(Ljava/util/List;)Ljava/util/Map; */
    public static Object s2(Object self, Object eligibleFilters) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i2 = api.n6.q.x(eligibleFilters, i1);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    o2 = ((api.java.lang.Iterable) eligibleFilters).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.h1.FilterWithMeta.class);
                    i3 = ((api.h1.FilterWithMeta) o3).b();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Collection) o0).add(o3);
                    block = 1; continue;
                case 3:
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmCrud;
                    o0 = ((api.C.FlmFilterCrudDelegate) o2).c(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i4 = i3;
                    block = 6; continue;
                case 5:
                    i4 = i2;
                case 6:
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    o0 = api.n6.q.m();
                case 8:
                    i5 = api.n6.q.x(o0, i1);
                    i5 = api.n6.L.d(i5);
                    i6 = 16;
                    i5 = api.H6.l.c(i5, i6);
                    o7 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o7).$init(i5);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 9:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.com.adguard.flm.protobuf.ActiveRulesInfoRaw.class);
                    i8 = ((api.com.adguard.flm.protobuf.ActiveRulesInfoRaw) o5).getFilter_id();
                    o8 = api.java.lang.Integer.valueOf(i8);
                    o5 = ((api.com.adguard.flm.protobuf.ActiveRulesInfoRaw) o5).getRules();
                    o5 = api.m6.Tuples$t.a(o8, o5);
                    o8 = ((api.m6.Tuples$n) o5).c();
                    o5 = ((api.m6.Tuples$n) o5).d();
                    ((api.java.util.Map) o7).put(o8, o5);
                    block = 9; continue;
                case 11:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o5 = api.java.util.LinkedHashMap.$allocate();
                    i1 = api.n6.q.x(eligibleFilters, i1);
                    i1 = api.n6.L.d(i1);
                    i1 = api.H6.l.c(i1, i6);
                    ((api.java.util.LinkedHashMap) o5).$init(i1);
                    eligibleFilters = ((api.java.lang.Iterable) eligibleFilters).iterator();
                case 12:
                    i1 = ((api.java.util.Iterator) eligibleFilters).hasNext();
                    if (i1 == 0) { block = 16; continue; }
                case 13:
                    o1 = ((api.java.util.Iterator) eligibleFilters).next();
                    o6 = o1;
                    o6 = bridge.Runtime.cast(o6, api.h1.FilterWithMeta.class);
                    i6 = ((api.h1.FilterWithMeta) o6).b();
                    o6 = api.java.lang.Integer.valueOf(i6);
                    o6 = ((api.java.util.Map) o7).get(o6);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    if (o6 != null) { block = 15; continue; }
                case 14:
                    o6 = "";
                case 15:
                    ((api.java.util.Map) o5).put(o1, o6);
                    block = 12; continue;
                case 16:
                    eligibleFilters = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) eligibleFilters).$init();
                    o1 = ((api.java.util.Map) o5).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 17:
                    i5 = ((api.java.util.Iterator) o1).hasNext();
                    if (i5 == 0) { block = 25; continue; }
                case 18:
                    o5 = ((api.java.util.Iterator) o1).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o6 = ((api.java.util.Map$Entry) o5).getKey();
                    o6 = bridge.Runtime.cast(o6, api.h1.FilterWithMeta.class);
                    o7 = ((api.java.util.Map$Entry) o5).getValue();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.String.class);
                    i7 = ((api.java.lang.CharSequence) o7).length();
                    if (i7 <= 0) { block = 20; continue; }
                case 19:
                    i7 = i3;
                    block = 21; continue;
                case 20:
                    i7 = i2;
                case 21:
                    if (i7 != 0) { block = 23; continue; }
                case 22:
                    o8 = api.com.adguard.android.management.filtering.FilteringManagerImpl.u;
                    o9 = api.com.adguard.android.management.filtering.FilteringManagerImpl$i.$allocate();
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl$i) o9).$init(o6);
                    ((api.F2.Logger) o8).k(o9);
                    i6 = ((api.h1.FilterWithMeta) o6).b();
                    o6 = api.java.lang.Integer.valueOf(i6);
                    ((api.java.util.List) o0).add(o6);
                case 23:
                    if (i7 == 0) { block = 17; continue; }
                case 24:
                    o6 = ((api.java.util.Map$Entry) o5).getKey();
                    o5 = ((api.java.util.Map$Entry) o5).getValue();
                    ((api.java.util.Map) eligibleFilters).put(o6, o5);
                    block = 17; continue;
                case 25:
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getUserFiltersEnabled();
                    if (i1 == 0) { block = 27; continue; }
                case 26:
                    o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$f.c;
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).H2();
                    ((api.java.util.Map) eligibleFilters).put(o1, o2);
                case 27:
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllowListEnabled();
                    if (i1 == 0) { block = 29; continue; }
                case 28:
                    o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$b.c;
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).G2();
                    ((api.java.util.Map) eligibleFilters).put(o1, o2);
                case 29:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    i1 = i1 ^ i3;
                    if (i1 == 0) { block = 31; continue; }
                case 30:
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).threading;
                    o1 = ((api.p2.Threading) o1).getBackground();
                    o2 = api.com.adguard.android.management.filtering.FilteringManagerImpl$h.$allocate();
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl$h) o2).$init(o0, self, i4);
                    ((api.p2.WorkExecutor$O) o1).a(o2);
                case 31:
                    return eligibleFilters;
            }
        }
    }

    /** t(Ljava/lang/String;)V */
    public static void t(Object self, Object rule) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "rule";
                        api.kotlin.jvm.internal.Intrinsics.f(rule, o0);
                        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllUserRules();
                        rule = api.n6.q.I0(o0, rule);
                        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setAllUserRules(rule);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    rule = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) rule;
            }
        }
    }

    /** t2()Z */
    public static int getBlockLocation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).y();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).q();
                case 3:
                    return i0;
            }
        }
    }

    /** u()Z */
    public static int getAdBlockingEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).u();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).l();
                case 3:
                    return i0;
            }
        }
    }

    /** u0(I)Lh1/d; */
    public static Object u0(Object self, int id) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).i2();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.h1.FilterWithMeta.class);
                    i2 = ((api.h1.FilterWithMeta) o2).b();
                    if (i2 != id) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.h1.FilterWithMeta.class);
                    return o1;
            }
        }
    }

    /** u2()Z */
    public static int getBlockPushApi(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).C();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).r();
                case 3:
                    return i0;
            }
        }
    }

    /** v1()Ljava/lang/String; */
    public static Object getAllowListRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
                    o0 = ((api.t1.FiltersStorage) o0).m();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).o();
                case 2:
                    return o0;
            }
        }
    }

    /** v2()Z */
    public static int getBlockWebRtc(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).e();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).s();
                case 3:
                    return i0;
            }
        }
    }

    /** w1(Z)V */
    public static void setWriteHar(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.t1.FilteringSettingsStorage) o0).z(oA1);
        return;
    }

    /** w2()Z */
    public static int getClientHelloSplitFragmentEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).i();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).v();
                case 3:
                    return i0;
            }
        }
    }

    /** x2()I */
    public static int getClientHelloSplitFragmentSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).x();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).w();
                case 3:
                    return i0;
            }
        }
    }

    /** y1(Z)Lcom/adguard/android/management/filtering/a$c; */
    public static Object y1(Object self, int fullFunctionalityAvailable) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).b(fullFunctionalityAvailable);
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).e3(oA1);
        return oA1;
    }

    /** y2()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy; */
    public static Object getClientHelloSplitStrategy(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).B();
                    i1 = (o0 instanceof api.h3.DecodedValue$b ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.h3.DecodedValue$b.class);
                    o0 = ((api.h3.DecodedValue$b) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.class);
                    block = 6; continue;
                case 2:
                    i1 = (o0 instanceof api.h3.DecodedValue$c ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).a0();
                    block = 6; continue;
                case 4:
                    o1 = api.h3.DecodedValue$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).x();
                case 6:
                    return o0;
                case 7:
                    o0 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** z2()Ljava/lang/String; */
    public static Object getCustomIpAddress(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.t1.FilteringSettingsStorage) o0).D();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).F();
                case 2:
                    return o0;
            }
        }
    }
}
