package lowered.J;

/** HttpsFilteringManagerImpl.kt (J.j) */
public final class HttpsFilteringManagerImpl {
    /** LJ/j$d; */
    public static Object p;
    /** LC3/a; */
    public static Object q;
    /** LE1/B; */
    public Object storage;
    /** LD1/a; */
    public Object configurations;
    /** Lo0/a; */
    public Object processInfoProvider;
    /** LF/b; */
    public Object permissionsProvider;
    /** Lh/d; */
    public Object appsProvider;
    /** Lq4/a; */
    public Object fsAdapter;
    /** Lm3/e; */
    public Object bus;
    /** Lm3/N; */
    public Object threading;
    /** Le7/g; */
    public Object assistant;
    /** LJ/e; */
    public Object httpCertificateAssistant;
    /** Ljava/lang/Object; */
    public Object stateSync;
    /** Lm3/L; */
    public Object singleThreadForPermissions;
    /** LJ/l; */
    public Object httpsFilteringState;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.J.HttpsFilteringManagerImpl$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.J.HttpsFilteringManagerImpl$d) o0).$init(o1);
        api.J.HttpsFilteringManagerImpl.p = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.J.HttpsFilteringManagerImpl.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.J.HttpsFilteringManagerImpl.q = o0;
        return;
    }

    /** <init>(LE1/B;LD1/a;Lo0/a;LF/b;Lh/d;Lq4/a;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object storage, Object configurations, Object processInfoProvider, Object permissionsProvider, Object appsProvider, Object fsAdapter, Object bus, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA3 = 0, iA4 = 0, iA5 = 0;
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.g(storage, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.Intrinsics.g(configurations, o0);
        o0 = "processInfoProvider";
        api.kotlin.jvm.internal.Intrinsics.g(processInfoProvider, o0);
        o0 = "permissionsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(permissionsProvider, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(appsProvider, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(fsAdapter, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.J.HttpsFilteringManagerImpl) self).storage = storage;
        ((api.J.HttpsFilteringManagerImpl) self).configurations = configurations;
        ((api.J.HttpsFilteringManagerImpl) self).processInfoProvider = processInfoProvider;
        ((api.J.HttpsFilteringManagerImpl) self).permissionsProvider = permissionsProvider;
        ((api.J.HttpsFilteringManagerImpl) self).appsProvider = appsProvider;
        ((api.J.HttpsFilteringManagerImpl) self).fsAdapter = fsAdapter;
        ((api.J.HttpsFilteringManagerImpl) self).bus = bus;
        ((api.J.HttpsFilteringManagerImpl) self).threading = threading;
        processInfoProvider = api.J.HttpsFilteringManagerImpl$i.e;
        processInfoProvider = api.e7.h.b(processInfoProvider);
        ((api.J.HttpsFilteringManagerImpl) self).assistant = processInfoProvider;
        processInfoProvider = api.J.HttpCertificateAssistant.$allocate();
        ((api.J.HttpCertificateAssistant) processInfoProvider).$init(storage, configurations);
        ((api.J.HttpsFilteringManagerImpl) self).httpCertificateAssistant = processInfoProvider;
        storage = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) storage).$init();
        ((api.J.HttpsFilteringManagerImpl) self).stateSync = storage;
        storage = "https-filtering-manager-permissions";
        storage = ((api.m3.Threading) threading).b(storage);
        ((api.J.HttpsFilteringManagerImpl) self).singleThreadForPermissions = storage;
        o5 = api.J.HttpsFilteringManagerImpl$a.$allocate();
        ((api.J.HttpsFilteringManagerImpl$a) o5).$init(self);
        storage = api.J.CheckHttpsCaEvent.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(storage);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = bus;
        ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        fsAdapter = api.J.HttpsFilteringManagerImpl$b.$allocate();
        ((api.J.HttpsFilteringManagerImpl$b) fsAdapter).$init(self);
        storage = api.h.AppsProvider$e.class;
        configurations = api.kotlin.jvm.internal.Reflection.b(storage);
        iA3 = 0;
        processInfoProvider = null;
        iA4 = 0;
        permissionsProvider = null;
        iA5 = 1;
        storage = bus;
        ((api.m3.Bus$e) storage).b(configurations, iA3, iA4, iA5, fsAdapter);
        storage = api.J.HttpsFilteringManagerImpl.q;
        configurations = "HTTPS filtering manager is initialized";
        ((api.C3.AsyncLoggerDecorator) storage).info(configurations);
        return;
    }

    /** D(LJ/j;)Lm3/e; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.J.HttpsFilteringManagerImpl) arg1).bus;
        return arg1;
    }

    /** Gb(Lh/d$e;)V */
    public static void Gb(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).singleThreadForPermissions;
        o1 = api.J.HttpsFilteringManagerImpl$p.$allocate();
        ((api.J.HttpsFilteringManagerImpl$p) o1).$init(self, event);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** K1()LC3/a; */
    public static Object K1() throws Throwable {
        Object o0 = null;
        o0 = api.J.HttpsFilteringManagerImpl.q;
        return o0;
    }

    /** O2(LJ/j;LJ/d;)V */
    public static void O2(Object arg1, Object arg2) throws Throwable {
        ((api.J.HttpsFilteringManagerImpl) arg1).Hb(arg2);
        return;
    }

    /** R0(LJ/j;LJ/q;)LJ/a; */
    public static Object R0(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.J.HttpsFilteringManagerImpl) arg1).xb(arg2);
        return arg1;
    }

    /** S2(LJ/j;Lkotlin/jvm/functions/Function1;)V */
    public static void S2(Object arg1, Object arg2) throws Throwable {
        ((api.J.HttpsFilteringManagerImpl) arg1).Xb(arg2);
        return;
    }

    /** U0(LJ/j;)Lq4/a; */
    public static Object U0(Object arg1) throws Throwable {
        arg1 = ((api.J.HttpsFilteringManagerImpl) arg1).fsAdapter;
        return arg1;
    }

    /** c2(LJ/j;)LF/b; */
    public static Object c2(Object arg1) throws Throwable {
        arg1 = ((api.J.HttpsFilteringManagerImpl) arg1).permissionsProvider;
        return arg1;
    }

    /** e2(LJ/j;Lh/d$e;)V */
    public static void e2(Object arg1, Object arg2) throws Throwable {
        ((api.J.HttpsFilteringManagerImpl) arg1).Gb(arg2);
        return;
    }

    /** z(LJ/j;)Lh/d; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.J.HttpsFilteringManagerImpl) arg1).appsProvider;
        return arg1;
    }

    /** A1(Lcom/adguard/android/management/https/HttpsFilteringMode;)V */
    public static void setMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
        ((api.E1.HttpsFilteringSettingsStorage) o0).A1(arg1);
        return;
    }

    /** A5(LY/a;)V */
    public static void A5(Object self, Object params) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.Intrinsics.g(params, o0);
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) params).getHttpsFilteringEnabled();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    o1 = ((api.E1.HttpsFilteringSettingsStorage) o1).W3();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    ((api.E1.HttpsFilteringSettingsStorage) o1).Z3(o0);
                case 3:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) params).getFilterWithEvCertificate();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.J.HttpsFilteringManagerImpl) self).getFilterWithEvCertificate();
                    if (i1 == i0) { block = 6; continue; }
                case 5:
                    ((api.J.HttpsFilteringManagerImpl) self).setFilterWithEvCertificate(i0);
                case 6:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) params).getMode();
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    o1 = ((api.J.HttpsFilteringManagerImpl) self).getMode();
                    if (o1 == o0) { block = 9; continue; }
                case 8:
                    ((api.J.HttpsFilteringManagerImpl) self).setMode(o0);
                case 9:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) params).getAllowlistEnabled();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.J.HttpsFilteringManagerImpl) self).getAllowlistEnabled();
                    if (i1 == i0) { block = 12; continue; }
                case 11:
                    ((api.J.HttpsFilteringManagerImpl) self).setAllowlistEnabled(i0);
                case 12:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) params).getBlocklistEnabled();
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.J.HttpsFilteringManagerImpl) self).getBlocklistEnabled();
                    if (i1 == i0) { block = 15; continue; }
                case 14:
                    ((api.J.HttpsFilteringManagerImpl) self).setBlocklistEnabled(i0);
                case 15:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) params).getAllowList();
                    if (o0 == null) { block = 18; continue; }
                case 16:
                    o1 = ((api.J.HttpsFilteringManagerImpl) self).getAllowlist();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    ((api.J.HttpsFilteringManagerImpl) self).setAllowlist(o0);
                case 18:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) params).getBlockList();
                    if (o0 == null) { block = 21; continue; }
                case 19:
                    o1 = ((api.J.HttpsFilteringManagerImpl) self).getBlocklist();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 21; continue; }
                case 20:
                    ((api.J.HttpsFilteringManagerImpl) self).setBlocklist(o0);
                case 21:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) params).getDeletedAllowlistDefaultRules();
                    if (o0 == null) { block = 24; continue; }
                case 22:
                    o1 = ((api.J.HttpsFilteringManagerImpl) self).getDeletedAllowlistDefaultRules();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    ((api.J.HttpsFilteringManagerImpl) self).setDeletedAllowlistDefaultRules(o0);
                case 24:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) params).getDisabledAllowlistDefaultRules();
                    if (o0 == null) { block = 27; continue; }
                case 25:
                    o1 = ((api.J.HttpsFilteringManagerImpl) self).getDisabledAllowlistDefaultRules();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 27; continue; }
                case 26:
                    ((api.J.HttpsFilteringManagerImpl) self).setDisabledAllowlistDefaultRules(o0);
                case 27:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) params).getAllowlistCustomRules();
                    if (o0 == null) { block = 30; continue; }
                case 28:
                    o1 = ((api.J.HttpsFilteringManagerImpl) self).getAllowlistCustomRules();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 30; continue; }
                case 29:
                    ((api.J.HttpsFilteringManagerImpl) self).setAllowlistCustomRules(o0);
                case 30:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) params).getDisabledAllowlistCustomRules();
                    if (o0 == null) { block = 33; continue; }
                case 31:
                    o1 = ((api.J.HttpsFilteringManagerImpl) self).getDisabledAllowlistCustomRules();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 33; continue; }
                case 32:
                    ((api.J.HttpsFilteringManagerImpl) self).setDisabledAllowlistCustomRules(o0);
                case 33:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) params).getDisabledBlocklistRules();
                    if (o0 == null) { block = 36; continue; }
                case 34:
                    o1 = ((api.J.HttpsFilteringManagerImpl) self).getDisabledBlocklistRules();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 36; continue; }
                case 35:
                    ((api.J.HttpsFilteringManagerImpl) self).setDisabledBlocklistRules(o0);
                case 36:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) params).getExcludedSubdomainsAllowlistRules();
                    if (o0 == null) { block = 39; continue; }
                case 37:
                    o1 = ((api.J.HttpsFilteringManagerImpl) self).getExcludedSubdomainsAllowlistRules();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 39; continue; }
                case 38:
                    ((api.J.HttpsFilteringManagerImpl) self).setExcludedSubdomainsAllowlistRules(o0);
                case 39:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) params).getExcludedSubdomainsBlocklistRules();
                    if (o0 == null) { block = 42; continue; }
                case 40:
                    o1 = ((api.J.HttpsFilteringManagerImpl) self).getExcludedSubdomainsBlocklistRules();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 42; continue; }
                case 41:
                    ((api.J.HttpsFilteringManagerImpl) self).setExcludedSubdomainsBlocklistRules(o0);
                case 42:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) params).getEnableEch();
                    if (o0 == null) { block = 45; continue; }
                case 43:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.J.HttpsFilteringManagerImpl) self).getEnableEch();
                    if (i1 == i0) { block = 45; continue; }
                case 44:
                    ((api.J.HttpsFilteringManagerImpl) self).setEnableEch(i0);
                case 45:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) params).getHttp3FilteringEnabled();
                    if (o0 == null) { block = 48; continue; }
                case 46:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.J.HttpsFilteringManagerImpl) self).getHttp3FilteringEnabled();
                    if (i1 == i0) { block = 48; continue; }
                case 47:
                    ((api.J.HttpsFilteringManagerImpl) self).setHttp3FilteringEnabled(i0);
                case 48:
                    o0 = ((api.Y.HttpsFilteringSettingsImpExData) params).getOcspCheckEnabled();
                    if (o0 == null) { block = 51; continue; }
                case 49:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.J.HttpsFilteringManagerImpl) self).getOcspCheckEnabled();
                    if (i1 == i0) { block = 51; continue; }
                case 50:
                    ((api.J.HttpsFilteringManagerImpl) self).setOcspCheckEnabled(i0);
                case 51:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).singleThreadForPermissions;
                    o1 = api.J.HttpsFilteringManagerImpl$h.$allocate();
                    ((api.J.HttpsFilteringManagerImpl$h) o1).$init(params, self);
                    params = api.m3.WorkExecutor$Q.a(o0, o1);
                    ((api.m3.Future) params).c();
                    return;
            }
        }
    }

    /** Ab()Ljava/util/List; */
    public static Object getDisabledAllowlistCustomRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.E1.HttpsFilteringSettingsStorage) o0).N3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).getAssistant();
                    o0 = ((api.J.HttpsFilteringManagerImpl$c) o0).g();
                case 2:
                    return o0;
            }
        }
    }

    /** B4()LJ/l; */
    public static Object B4(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        o0 = api.J.HttpsFilteringState.$allocate();
        i1 = ((api.J.HttpsFilteringManagerImpl) self).getHttpsFilteringEnabledState();
        o2 = ((api.J.HttpsFilteringManagerImpl) self).httpCertificateAssistant;
        o2 = ((api.J.HttpCertificateAssistant) o2).getCertificateInfo();
        ((api.J.HttpsFilteringState) o0).$init(i1, o2);
        ((api.J.HttpsFilteringManagerImpl) self).setHttpsFilteringState(o0);
        return o0;
    }

    /** B6(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lm3/s; */
    public static Object B6(Object self, Object uids, Object getFilterHttpsTraffic) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "uids";
        api.kotlin.jvm.internal.Intrinsics.g(uids, o0);
        o0 = "getFilterHttpsTraffic";
        api.kotlin.jvm.internal.Intrinsics.g(getFilterHttpsTraffic, o0);
        o0 = ((api.J.HttpsFilteringManagerImpl) self).singleThreadForPermissions;
        o1 = api.J.HttpsFilteringManagerImpl$z.$allocate();
        ((api.J.HttpsFilteringManagerImpl$z) o1).$init(self, uids, getFilterHttpsTraffic);
        uids = api.m3.WorkExecutor$Q.a(o0, o1);
        return uids;
    }

    /** B8(Ljava/lang/String;)LD1/g; */
    public static Object B8(Object self, Object packageName) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.g(packageName, o0);
        o0 = ((api.J.HttpsFilteringManagerImpl) self).permissionsProvider;
        o1 = api.F.PermissionsProvider$e.HttpsFiltering;
        packageName = ((api.F.PermissionsProvider) o0).m(o1, packageName);
        return packageName;
    }

    /** Bb()Ljava/util/List; */
    public static Object getDisabledAllowlistDefaultRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.E1.HttpsFilteringSettingsStorage) o0).Q3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).getAssistant();
                    o0 = ((api.J.HttpsFilteringManagerImpl$c) o0).h();
                case 2:
                    return o0;
            }
        }
    }

    /** C1()Ljava/util/Map; */
    public static Object C1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).singleThreadForPermissions;
        o1 = api.J.HttpsFilteringManagerImpl$q.$allocate();
        ((api.J.HttpsFilteringManagerImpl$q) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        o0 = ((api.m3.Future) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }

    /** C7()LY/a; */
    public static Object C7(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null;
        int i1 = 0, i15 = 0, i20 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.J.HttpsFilteringManagerImpl) o0).storage;
                    o3 = ((api.E1.HttpsFilteringSettingsStorage) o1).W3();
                    i1 = ((api.J.HttpsFilteringManagerImpl) self).getFilterWithEvCertificate();
                    o4 = api.java.lang.Boolean.valueOf(i1);
                    o5 = ((api.J.HttpsFilteringManagerImpl) self).getMode();
                    i1 = ((api.J.HttpsFilteringManagerImpl) self).getAllowlistEnabled();
                    o6 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.J.HttpsFilteringManagerImpl) self).getBlocklistEnabled();
                    o7 = api.java.lang.Boolean.valueOf(i1);
                    o8 = ((api.J.HttpsFilteringManagerImpl) self).getAllowlist();
                    o9 = ((api.J.HttpsFilteringManagerImpl) self).getBlocklist();
                    o10 = ((api.J.HttpsFilteringManagerImpl) self).getDeletedAllowlistDefaultRules();
                    o11 = ((api.J.HttpsFilteringManagerImpl) self).getDisabledAllowlistDefaultRules();
                    o12 = ((api.J.HttpsFilteringManagerImpl) self).getAllowlistCustomRules();
                    o13 = ((api.J.HttpsFilteringManagerImpl) self).getDisabledAllowlistCustomRules();
                    o14 = ((api.J.HttpsFilteringManagerImpl) self).getDisabledBlocklistRules();
                    o15 = ((api.J.HttpsFilteringManagerImpl) self).getExcludedSubdomainsAllowlistRules();
                    o16 = ((api.J.HttpsFilteringManagerImpl) self).getExcludedSubdomainsBlocklistRules();
                    i1 = ((api.J.HttpsFilteringManagerImpl) self).getEnableEch();
                    o17 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.J.HttpsFilteringManagerImpl) self).getHttp3FilteringEnabled();
                    o18 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.J.HttpsFilteringManagerImpl) self).getOcspCheckEnabled();
                    o19 = api.java.lang.Boolean.valueOf(i1);
                    o1 = ((api.J.HttpsFilteringManagerImpl) self).C1();
                    o1 = ((api.java.util.Map) o1).values();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i20 = ((api.java.util.Iterator) o1).hasNext();
                    if (i20 == 0) { block = 6; continue; }
                case 2:
                    o20 = ((api.java.util.Iterator) o1).next();
                    o20 = bridge.Runtime.cast(o20, api.F.FilteringPermissionsBundle.class);
                    o0 = ((api.z1.PersistentFilteringPermissionsBundle) o20).getPackageNames();
                    o21 = o1;
                    o1 = api.java.util.ArrayList.$allocate();
                    o22 = o15;
                    i15 = 10;
                    i15 = api.f7.q.x(o0, i15);
                    ((api.java.util.ArrayList) o1).$init(i15);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i15 = ((api.java.util.Iterator) o0).hasNext();
                    if (i15 == 0) { block = 5; continue; }
                case 4:
                    o15 = ((api.java.util.Iterator) o0).next();
                    o15 = bridge.Runtime.cast(o15, api.java.lang.String.class);
                    o23 = o0;
                    o0 = ((api.z1.PersistentFilteringPermissionsBundle) o20).getFilterHttpsTraffic();
                    o0 = api.e7.Tuples$t.a(o15, o0);
                    ((api.java.util.Collection) o1).add(o0);
                    o0 = o23;
                    block = 3; continue;
                case 5:
                    api.f7.q.C(o2, o1);
                    o0 = self;
                    o1 = o21;
                    o15 = o22;
                    block = 1; continue;
                case 6:
                    o22 = o15;
                    o20 = api.f7.L.s(o2);
                    o0 = api.Y.HttpsFilteringSettingsImpExData.$allocate();
                    o2 = o0;
                    ((api.Y.HttpsFilteringSettingsImpExData) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20);
                    return o0;
            }
        }
    }

    /** Cb()Ljava/util/List; */
    public static Object getDisabledBlocklistRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.E1.HttpsFilteringSettingsStorage) o0).X3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).getAssistant();
                    o0 = ((api.J.HttpsFilteringManagerImpl$c) o0).i();
                case 2:
                    return o0;
            }
        }
    }

    /** D3()Z */
    public static int getOcspCheckEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.E1.HttpsFilteringSettingsStorage) o0).D3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).getAssistant();
                    i0 = ((api.J.HttpsFilteringManagerImpl$c) o0).s();
                case 3:
                    return i0;
            }
        }
    }

    /** Db()Ljava/util/List; */
    public static Object getExcludedSubdomainsAllowlistRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.E1.HttpsFilteringSettingsStorage) o0).L3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).getAssistant();
                    o0 = ((api.J.HttpsFilteringManagerImpl$c) o0).m();
                case 2:
                    return o0;
            }
        }
    }

    /** E()Ljava/util/List; */
    public static Object getAllowlistCustomRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.E1.HttpsFilteringSettingsStorage) o0).E();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).getAssistant();
                    o0 = ((api.J.HttpsFilteringManagerImpl$c) o0).b();
                case 2:
                    return o0;
            }
        }
    }

    /** E8(Landroid/net/Uri;LJ/q;)V */
    public static void E8(Object self, Object uri, Object certificateType) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "certificateType";
        api.kotlin.jvm.internal.Intrinsics.g(certificateType, o0);
        o0 = ((api.J.HttpsFilteringManagerImpl) self).threading;
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.J.HttpsFilteringManagerImpl$o.$allocate();
        ((api.J.HttpsFilteringManagerImpl$o) o1).$init(self, certificateType, uri);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** Eb()Ljava/util/List; */
    public static Object getExcludedSubdomainsBlocklistRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.E1.HttpsFilteringSettingsStorage) o0).f4();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).getAssistant();
                    o0 = ((api.J.HttpsFilteringManagerImpl$c) o0).n();
                case 2:
                    return o0;
            }
        }
    }

    /** F()Z */
    public static int getFilterWithEvCertificate(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.E1.HttpsFilteringSettingsStorage) o0).F();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).getAssistant();
                    i0 = ((api.J.HttpsFilteringManagerImpl$c) o0).o();
                case 3:
                    return i0;
            }
        }
    }

    /** Fb()Z */
    public static int getHttpsFilteringEnabledState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.E1.HttpsFilteringSettingsStorage) o0).W3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).getAssistant();
                    i0 = ((api.J.HttpsFilteringManagerImpl$c) o0).q();
                case 3:
                    return i0;
            }
        }
    }

    /** G1()LJ/i$d; */
    public static Object G1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.J.HttpsFilteringManager$d.$allocate();
        o1 = ((api.J.HttpsFilteringManagerImpl) self).B4();
        ((api.J.HttpsFilteringManager$d) o0).$init(o1);
        return o0;
    }

    /** H4(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)Z */
    public static int H4(Object self, Object mode, Object rule) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "mode";
                    api.kotlin.jvm.internal.Intrinsics.g(mode, o0);
                    o0 = "rule";
                    api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
                    o0 = api.J.HttpsFilteringManagerImpl$e.a;
                    iA1 = ((api.java.lang.Enum) mode).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (iA1 == i1) { block = 5; continue; }
                case 1:
                    i2 = 2;
                    if (iA1 != i2) { block = 4; continue; }
                case 2:
                    mode = ((api.J.HttpsFilteringManagerImpl) self).getDisabledBlocklistRules();
                    iA1 = ((api.java.util.List) mode).contains(rule);
                    if (iA1 != 0) { block = 8; continue; }
                case 3:
                    i0 = i1;
                    block = 8; continue;
                case 4:
                    mode = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) mode).$init();
                    throw (Throwable) mode;
                case 5:
                    mode = ((api.J.HttpsFilteringManagerImpl) self).getDisabledAllowlistCustomRules();
                    iA1 = ((api.java.util.List) mode).contains(rule);
                    if (iA1 == 0) { block = 3; continue; }
                case 6:
                    mode = ((api.J.HttpsFilteringManagerImpl) self).getDisabledAllowlistDefaultRules();
                    iA1 = ((api.java.util.List) mode).contains(rule);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    block = 3; continue;
                case 8:
                    return i0;
            }
        }
    }

    /** Hb(LJ/d;)V */
    public static void Hb(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        event = api.J.HttpsFilteringManagerImpl.q;
        o0 = "HTTPS CA state may changed, let\'s reset the cache";
        ((api.C3.AsyncLoggerDecorator) event).debug(o0);
        event = ((api.J.HttpsFilteringManagerImpl) self).httpCertificateAssistant;
        ((api.J.HttpCertificateAssistant) event).F();
        event = api.J.HttpsFilteringState.$allocate();
        i0 = ((api.J.HttpsFilteringManagerImpl) self).getHttpsFilteringEnabledState();
        o1 = ((api.J.HttpsFilteringManagerImpl) self).httpCertificateAssistant;
        o1 = ((api.J.HttpCertificateAssistant) o1).getCertificateInfo();
        ((api.J.HttpsFilteringState) event).$init(i0, o1);
        ((api.J.HttpsFilteringManagerImpl) self).setHttpsFilteringState(event);
        return;
    }

    /** Ib(Ljava/util/List;)V */
    public static void setAllowlist(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
        ((api.E1.HttpsFilteringSettingsStorage) o0).c4(arg1);
        return;
    }

    /** J4()LJ/f; */
    public static Object J4(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).httpCertificateAssistant;
        o0 = ((api.J.HttpCertificateAssistant) o0).h();
        return o0;
    }

    /** J7(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;I)V */
    public static void J7(Object self, Object mode, Object rule, int index) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "mode";
                    api.kotlin.jvm.internal.Intrinsics.g(mode, o0);
                    o0 = "rule";
                    api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
                    o0 = api.com.adguard.android.management.https.HttpsFilteringMode.AllExceptDomainsFromList;
                    if (mode != o0) { block = 3; continue; }
                case 1:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).getAllowlist();
                    i0 = ((api.java.util.List) o0).contains(rule);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    mode = api.J.HttpsFilteringManagerImpl$f.$allocate();
                    ((api.J.HttpsFilteringManagerImpl$f) mode).$init(rule);
                    ((api.J.HttpsFilteringManagerImpl) self).Xb(mode);
                    return;
                case 3:
                    o0 = api.J.HttpsFilteringManagerImpl$g.$allocate();
                    ((api.J.HttpsFilteringManagerImpl$g) o0).$init(index, rule);
                    rule = api.J.HttpsFilteringManagerImpl$e.a;
                    iA1 = ((api.java.lang.Enum) mode).ordinal();
                    iA1 = ((int[]) rule)[iA1];
                    iA2 = 1;
                    if (iA1 == iA2) { block = 7; continue; }
                case 4:
                    iA2 = 2;
                    if (iA1 == iA2) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    ((api.J.HttpsFilteringManagerImpl) self).Wb(o0);
                    block = 8; continue;
                case 7:
                    ((api.J.HttpsFilteringManagerImpl) self).Vb(o0);
                case 8:
                    return;
            }
        }
    }

    /** Jb(Ljava/util/List;)V */
    public static void setAllowlistCustomRules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
        ((api.E1.HttpsFilteringSettingsStorage) o0).a4(arg1);
        return;
    }

    /** K4(Z)V */
    public static void setFilterWithEvCertificate(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.HttpsFilteringSettingsStorage) o0).G3(oA1);
        return;
    }

    /** K5(LJ/q;)Ljava/lang/String; */
    public static Object K5(Object self, Object certificateType) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "certificateType";
        api.kotlin.jvm.internal.Intrinsics.g(certificateType, o0);
        certificateType = ((api.J.HttpsFilteringManagerImpl) self).yb(certificateType);
        o0 = api.java.text.SimpleDateFormat.$allocate();
        o1 = "ddMM_HHmmss";
        o2 = api.java.util.Locale.US;
        ((api.java.text.SimpleDateFormat) o0).$init(o1, o2);
        o1 = api.java.util.Date.$allocate();
        ((api.java.util.Date) o1).$init();
        o0 = ((api.java.text.DateFormat) o0).format(o1);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(certificateType);
        certificateType = "_";
        ((api.java.lang.StringBuilder) o1).append(certificateType);
        ((api.java.lang.StringBuilder) o1).append(o0);
        certificateType = ".crt";
        ((api.java.lang.StringBuilder) o1).append(certificateType);
        certificateType = ((api.java.lang.StringBuilder) o1).$toString();
        return certificateType;
    }

    /** Kb(Z)V */
    public static void setAllowlistEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.HttpsFilteringSettingsStorage) o0).K3(oA1);
        return;
    }

    /** Lb(Ljava/util/List;)V */
    public static void setBlocklist(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
        ((api.E1.HttpsFilteringSettingsStorage) o0).U3(arg1);
        return;
    }

    /** M1()Z */
    public static int getEnableEch(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.E1.HttpsFilteringSettingsStorage) o0).M1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).getAssistant();
                    i0 = ((api.J.HttpsFilteringManagerImpl$c) o0).j();
                case 3:
                    return i0;
            }
        }
    }

    /** Mb(Z)V */
    public static void setBlocklistEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.HttpsFilteringSettingsStorage) o0).S3(oA1);
        return;
    }

    /** N6()Ljava/util/List; */
    public static Object N6(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).getAllowlist();
                    o1 = ((api.J.HttpsFilteringManagerImpl) self).getAllowlistCustomRules();
                    o0 = api.f7.q.H0(o0, o1);
                    o1 = ((api.J.HttpsFilteringManagerImpl) self).getDisabledAllowlistCustomRules();
                    o1 = api.f7.q.d1(o1);
                    o0 = api.f7.q.D0(o0, o1);
                    o1 = ((api.J.HttpsFilteringManagerImpl) self).getDisabledAllowlistDefaultRules();
                    o1 = api.f7.q.d1(o1);
                    o0 = api.f7.q.D0(o0, o1);
                    o1 = ((api.J.HttpsFilteringManagerImpl) self).getDeletedAllowlistDefaultRules();
                    o1 = api.f7.q.d1(o1);
                    o0 = api.f7.q.D0(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i3 = 1;
                    o2 = ((api.J.HttpsFilteringManagerImpl) self).s6(o2, i3);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** Na(Z)V */
    public static void setEnableEch(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.HttpsFilteringSettingsStorage) o0).F3(oA1);
        return;
    }

    /** Nb(Ljava/util/List;)V */
    public static void setDeletedAllowlistDefaultRules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
        ((api.E1.HttpsFilteringSettingsStorage) o0).I3(arg1);
        return;
    }

    /** Ob(Ljava/util/List;)V */
    public static void setDisabledAllowlistCustomRules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
        ((api.E1.HttpsFilteringSettingsStorage) o0).h4(arg1);
        return;
    }

    /** Pb(Ljava/util/List;)V */
    public static void setDisabledAllowlistDefaultRules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
        ((api.E1.HttpsFilteringSettingsStorage) o0).e4(arg1);
        return;
    }

    /** Qb(Ljava/util/List;)V */
    public static void setDisabledBlocklistRules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
        ((api.E1.HttpsFilteringSettingsStorage) o0).P3(arg1);
        return;
    }

    /** R2()LJ/i$e; */
    public static Object R2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o10 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o2 = ((api.J.HttpsFilteringManagerImpl) self).B4();
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).getMode();
                    o1 = api.J.HttpsFilteringManagerImpl$e.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 5; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != i1) { block = 4; continue; }
                case 2:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).o7();
                case 3:
                    o3 = o0;
                    block = 6; continue;
                case 4:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 5:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).N6();
                    block = 3; continue;
                case 6:
                    o10 = api.J.HttpsFilteringManager$e.$allocate();
                    o1 = ((api.J.HttpsFilteringManagerImpl) self).getMode();
                    i4 = ((api.J.HttpsFilteringManagerImpl) self).getFilterWithEvCertificate();
                    i5 = ((api.J.HttpsFilteringManagerImpl) self).getEnableEch();
                    i6 = ((api.J.HttpsFilteringManagerImpl) self).getOcspCheckEnabled();
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).getAssistant();
                    i7 = ((api.J.HttpsFilteringManagerImpl$c) o0).k();
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).getAssistant();
                    i8 = ((api.J.HttpsFilteringManagerImpl$c) o0).l();
                    i9 = ((api.J.HttpsFilteringManagerImpl) self).getHttp3FilteringEnabled();
                    o0 = o10;
                    ((api.J.HttpsFilteringManager$e) o0).$init(o1, o2, o3, i4, i5, i6, i7, i8, i9);
                    o0 = ((api.J.HttpsFilteringManager$e) o10).h();
                    i1 = ((api.J.HttpsFilteringState) o0).getHttpsFilteringAvailable();
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    i0 = ((api.J.HttpsFilteringState) o0).getHttpsFilteringEnabled();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i10 = 0;
                    o10 = null;
                case 10:
                    return o10;
            }
        }
    }

    /** R7(Z)V */
    public static void R7(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.J.HttpsFilteringManagerImpl.q;
                        o1 = ((api.J.HttpsFilteringManagerImpl) self).storage;
                        o1 = ((api.E1.HttpsFilteringSettingsStorage) o1).W3();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Request \'enable/disable HTTPS filtering\' received, the current state is ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append$2(o1);
                        o1 = ", the new one is ";
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        ((api.java.lang.StringBuilder) o2).append$2(arg1);
                        o1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.AsyncLoggerDecorator) o0).info(o1);
                        i0 = ((api.J.HttpsFilteringManagerImpl) self).getHttpsFilteringEnabledState();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i0 != arg1) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        ((api.J.HttpsFilteringManagerImpl) self).setHttpsFilteringEnabledState(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return;
                case 6:
                    oA1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** Rb(Ljava/util/List;)V */
    public static void setExcludedSubdomainsAllowlistRules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
        ((api.E1.HttpsFilteringSettingsStorage) o0).J3(arg1);
        return;
    }

    /** S8()Ljava/util/List; */
    public static Object getFilterHttpsTrafficDefaultExclusions(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).permissionsProvider;
                    o0 = ((api.F.PermissionsProvider) o0).getFilterHttpsTrafficDefaultExclusions();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.D1.FilteringExclusion.class);
                    o2 = ((api.D1.FilteringExclusion) o2).a();
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** Sb(Ljava/util/List;)V */
    public static void setExcludedSubdomainsBlocklistRules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
        ((api.E1.HttpsFilteringSettingsStorage) o0).O3(arg1);
        return;
    }

    /** T4()V */
    public static void T4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.HttpsFilteringSettingsStorage) o0).G3(o1);
        return;
    }

    /** T6(ILkotlin/jvm/functions/Function1;)Lm3/s; */
    public static Object T6(Object self, int uid, Object getFilterHttpsTraffic) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = "getFilterHttpsTraffic";
        api.kotlin.jvm.internal.Intrinsics.g(getFilterHttpsTraffic, o0);
        o0 = ((api.J.HttpsFilteringManagerImpl) self).singleThreadForPermissions;
        o1 = api.J.HttpsFilteringManagerImpl$y.$allocate();
        ((api.J.HttpsFilteringManagerImpl$y) o1).$init(self, uid, getFilterHttpsTraffic);
        oA1 = api.m3.WorkExecutor$Q.a(o0, o1);
        return oA1;
    }

    /** T9()Z */
    public static int getAllowlistEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.E1.HttpsFilteringSettingsStorage) o0).T3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).getAssistant();
                    i0 = ((api.J.HttpsFilteringManagerImpl$c) o0).c();
                case 3:
                    return i0;
            }
        }
    }

    /** Tb(Z)V */
    public static void setHttpsFilteringEnabledState(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.HttpsFilteringSettingsStorage) o0).Z3(oA1);
        return;
    }

    /** Ua(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)Z */
    public static int Ua(Object self, Object mode, Object rule) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "mode";
                    api.kotlin.jvm.internal.Intrinsics.g(mode, o0);
                    o0 = "rule";
                    api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
                    o0 = api.J.HttpsFilteringManagerImpl$e.a;
                    iA1 = ((api.java.lang.Enum) mode).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    mode = ((api.J.HttpsFilteringManagerImpl) self).getExcludedSubdomainsBlocklistRules();
                    iA1 = ((api.java.util.List) mode).contains(rule);
                    block = 5; continue;
                case 3:
                    mode = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) mode).$init();
                    throw (Throwable) mode;
                case 4:
                    mode = ((api.J.HttpsFilteringManagerImpl) self).getExcludedSubdomainsAllowlistRules();
                    iA1 = ((api.java.util.List) mode).contains(rule);
                case 5:
                    return iA1;
            }
        }
    }

    /** Ub(LJ/l;)V */
    public static void setHttpsFilteringState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).stateSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.J.HttpsFilteringManagerImpl) self).httpsFilteringState;
                        i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, arg1);
                        if (i1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.J.HttpsFilteringManagerImpl.q;
                        o2 = ((api.J.HttpsFilteringManagerImpl) self).httpsFilteringState;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "HTTPS Filtering state changed, old: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(o2);
                        o2 = ", new: ";
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        ((api.java.lang.StringBuilder) o3).append$2(arg1);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.AsyncLoggerDecorator) o1).info(o2);
                        ((api.J.HttpsFilteringManagerImpl) self).httpsFilteringState = arg1;
                        arg1 = ((api.J.HttpsFilteringManagerImpl) self).bus;
                        o1 = api.J.HttpsFilteringStateChangedEvent.a;
                        o2 = api.J.HttpsFilteringStateChangedEvent.class;
                        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                        ((api.m3.Bus$e) arg1).a(o2, o1);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        arg1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** V7(LJ/q;)Landroid/content/Intent; */
    public static Object V7(Object self, Object certificateType) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "certificateType";
                    api.kotlin.jvm.internal.Intrinsics.g(certificateType, o0);
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).xb(certificateType);
                    certificateType = ((api.J.HttpsFilteringManagerImpl) self).zb(certificateType);
                    o1 = api.J.HttpsFilteringManagerImpl.q;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Request \'create an intent to install CA ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(certificateType);
                    o3 = " to the system\' received";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.AsyncLoggerDecorator) o1).info(o2);
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    try {
                        o0 = ((api.J.CertKeyPair) o0).a();
                        if (o0 != null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = api.android.security.KeyChain.createInstallIntent();
                        o3 = "name";
                        ((api.android.content.Intent) o1).putExtra$2(o3, certificateType);
                        o3 = "CERT";
                        ((api.android.content.Intent) o1).putExtra$3(o3, o0);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o3 = "Can\'t create an intent to install CA ";
                        ((api.java.lang.StringBuilder) o0).append(o3);
                        ((api.java.lang.StringBuilder) o0).append(certificateType);
                        o3 = " to the system: can\'t get the certificate or it is null";
                        ((api.java.lang.StringBuilder) o0).append(o3);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.C3.AsyncLoggerDecorator) o1).warn(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    return o2;
                case 7:
                    o1 = api.J.HttpsFilteringManagerImpl.q;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Error while creating an \'install CA to System\' intent for ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(certificateType);
                    certificateType = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.AsyncLoggerDecorator) o1).error(certificateType, o0);
                    o1 = o2;
                case 8:
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    certificateType = ((api.J.HttpsFilteringManagerImpl) self).httpCertificateAssistant;
                    ((api.J.HttpCertificateAssistant) certificateType).F();
                    o2 = o1;
                case 10:
                    return o2;
            }
        }
    }

    /** Vb(Lkotlin/jvm/functions/Function1;)V */
    public static void Vb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).getAllowlistCustomRules();
        o0 = api.f7.q.b1(o0);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        ((api.J.HttpsFilteringManagerImpl) self).setAllowlistCustomRules(o0);
        return;
    }

    /** W7(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Z)V */
    public static void W7(Object self, Object mode, Object rule, int enabled) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "mode";
                    api.kotlin.jvm.internal.Intrinsics.g(mode, o0);
                    o0 = "rule";
                    api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
                    o0 = api.J.HttpsFilteringManagerImpl$A.$allocate();
                    ((api.J.HttpsFilteringManagerImpl$A) o0).$init(enabled, rule);
                    rule = api.J.HttpsFilteringManagerImpl$e.a;
                    iA1 = ((api.java.lang.Enum) mode).ordinal();
                    iA1 = ((int[]) rule)[iA1];
                    iA2 = 1;
                    if (iA1 == iA2) { block = 4; continue; }
                case 1:
                    iA2 = 2;
                    if (iA1 == iA2) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    ((api.J.HttpsFilteringManagerImpl) self).ac(o0);
                    block = 5; continue;
                case 4:
                    ((api.J.HttpsFilteringManagerImpl) self).Yb(o0);
                    ((api.J.HttpsFilteringManagerImpl) self).Zb(o0);
                case 5:
                    return;
            }
        }
    }

    /** Wb(Lkotlin/jvm/functions/Function1;)V */
    public static void Wb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).getBlocklist();
        o0 = api.f7.q.b1(o0);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        ((api.J.HttpsFilteringManagerImpl) self).setBlocklist(o0);
        return;
    }

    /** Xa()V */
    public static void Xa(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.HttpsFilteringSettingsStorage) o0).F3(o1);
        return;
    }

    /** Xb(Lkotlin/jvm/functions/Function1;)V */
    public static void Xb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).getDeletedAllowlistDefaultRules();
        o0 = api.f7.q.b1(o0);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        ((api.J.HttpsFilteringManagerImpl) self).setDeletedAllowlistDefaultRules(o0);
        return;
    }

    /** Y6()V */
    public static void Y6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.HttpsFilteringSettingsStorage) o0).A1(o1);
        return;
    }

    /** Yb(Lkotlin/jvm/functions/Function1;)V */
    public static void Yb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).getDisabledAllowlistCustomRules();
        o0 = api.f7.q.b1(o0);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        ((api.J.HttpsFilteringManagerImpl) self).setDisabledAllowlistCustomRules(o0);
        return;
    }

    /** Zb(Lkotlin/jvm/functions/Function1;)V */
    public static void Zb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).getDisabledAllowlistDefaultRules();
        o0 = api.f7.q.b1(o0);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        ((api.J.HttpsFilteringManagerImpl) self).setDisabledAllowlistDefaultRules(o0);
        return;
    }

    /** a4()Ljava/util/List; */
    public static Object getFilterHttpsTrafficDefaultInclusions(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).permissionsProvider;
        o0 = ((api.F.PermissionsProvider) o0).getFilterHttpsTrafficDefaultInclusions();
        return o0;
    }

    /** a8()Ljava/util/List; */
    public static Object getBlocklist(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.E1.HttpsFilteringSettingsStorage) o0).b4();
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = api.x5.AssetsProvider.a;
                    o1 = "/preset/https/ssl_block_list.txt";
                    i2 = 1;
                    o0 = ((api.x5.AssetsProvider) o0).e(o1, i2);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).getAssistant();
                    o0 = ((api.J.HttpsFilteringManagerImpl$c) o0).d();
                case 3:
                    return o0;
            }
        }
    }

    /** aa(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)Z */
    public static int aa(Object self, Object mode, Object rule) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "mode";
                    api.kotlin.jvm.internal.Intrinsics.g(mode, o0);
                    o0 = "rule";
                    api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
                    o0 = api.J.HttpsFilteringManagerImpl$e.a;
                    iA1 = ((api.java.lang.Enum) mode).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    mode = ((api.J.HttpsFilteringManagerImpl) self).getBlocklist();
                    i0 = ((api.java.util.List) mode).contains(rule);
                    block = 9; continue;
                case 3:
                    mode = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) mode).$init();
                    throw (Throwable) mode;
                case 4:
                    mode = ((api.J.HttpsFilteringManagerImpl) self).getAllowlistCustomRules();
                    iA1 = ((api.java.util.List) mode).contains(rule);
                    if (iA1 != 0) { block = 9; continue; }
                case 5:
                    mode = ((api.J.HttpsFilteringManagerImpl) self).getAllowlist();
                    iA1 = ((api.java.util.List) mode).contains(rule);
                    if (iA1 == 0) { block = 8; continue; }
                case 6:
                    mode = ((api.J.HttpsFilteringManagerImpl) self).getDeletedAllowlistDefaultRules();
                    iA1 = ((api.java.util.List) mode).contains(rule);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = 0;
                    o0 = null;
                case 9:
                    return i0;
            }
        }
    }

    /** ac(Lkotlin/jvm/functions/Function1;)V */
    public static void ac(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).getDisabledBlocklistRules();
        o0 = api.f7.q.b1(o0);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        ((api.J.HttpsFilteringManagerImpl) self).setDisabledBlocklistRules(o0);
        return;
    }

    /** b6(LJ/k;)V */
    public static void b6(Object self, Object httpsFilteringSettingsFromLink) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "httpsFilteringSettingsFromLink";
                    api.kotlin.jvm.internal.Intrinsics.g(httpsFilteringSettingsFromLink, o0);
                    httpsFilteringSettingsFromLink = ((api.J.HttpsFilteringSettingsFromLink) httpsFilteringSettingsFromLink).a();
                    if (httpsFilteringSettingsFromLink == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.E1.HttpsFilteringSettingsStorage) o0).W3();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, httpsFilteringSettingsFromLink);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    ((api.E1.HttpsFilteringSettingsStorage) o0).Z3(httpsFilteringSettingsFromLink);
                case 3:
                    return;
            }
        }
    }

    /** bc(Lcom/adguard/android/management/https/HttpsFilteringMode;Lkotlin/jvm/functions/Function1;)V */
    public static void bc(Object self, Object mode, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.J.HttpsFilteringManagerImpl$e.a;
                    iA1 = ((api.java.lang.Enum) mode).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    mode = ((api.J.HttpsFilteringManagerImpl) self).getExcludedSubdomainsBlocklistRules();
                    mode = api.f7.q.b1(mode);
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(mode);
                    ((api.J.HttpsFilteringManagerImpl) self).setExcludedSubdomainsBlocklistRules(mode);
                    block = 5; continue;
                case 4:
                    mode = ((api.J.HttpsFilteringManagerImpl) self).getExcludedSubdomainsAllowlistRules();
                    mode = api.f7.q.b1(mode);
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(mode);
                    ((api.J.HttpsFilteringManagerImpl) self).setExcludedSubdomainsAllowlistRules(mode);
                case 5:
                    return;
            }
        }
    }

    /** c8(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)I */
    public static int c8(Object self, Object mode, Object rule) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "mode";
                    api.kotlin.jvm.internal.Intrinsics.g(mode, o0);
                    o0 = "rule";
                    api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
                    o0 = api.kotlin.jvm.internal.Ref$E.$allocate();
                    ((api.kotlin.jvm.internal.Ref$E) o0).$init();
                    i1 = -1;
                    ((api.kotlin.jvm.internal.Ref$E) o0).e = i1;
                    o1 = api.J.HttpsFilteringManagerImpl$e.a;
                    i2 = ((api.java.lang.Enum) mode).ordinal();
                    i1 = ((int[]) o1)[i2];
                    i2 = 1;
                    if (i1 == i2) { block = 4; continue; }
                case 1:
                    i2 = 2;
                    if (i1 == i2) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    o1 = api.J.HttpsFilteringManagerImpl$t.$allocate();
                    ((api.J.HttpsFilteringManagerImpl$t) o1).$init(o0, rule);
                    ((api.J.HttpsFilteringManagerImpl) self).Wb(o1);
                    o1 = api.J.HttpsFilteringManagerImpl$u.$allocate();
                    ((api.J.HttpsFilteringManagerImpl$u) o1).$init(rule);
                    ((api.J.HttpsFilteringManagerImpl) self).ac(o1);
                    block = 5; continue;
                case 4:
                    o1 = api.J.HttpsFilteringManagerImpl$r.$allocate();
                    ((api.J.HttpsFilteringManagerImpl$r) o1).$init(o0, rule, self);
                    ((api.J.HttpsFilteringManagerImpl) self).Vb(o1);
                    o1 = api.J.HttpsFilteringManagerImpl$s.$allocate();
                    ((api.J.HttpsFilteringManagerImpl$s) o1).$init(rule);
                    ((api.J.HttpsFilteringManagerImpl) self).Yb(o1);
                case 5:
                    o1 = api.J.HttpsFilteringManagerImpl$v.$allocate();
                    ((api.J.HttpsFilteringManagerImpl$v) o1).$init(rule);
                    ((api.J.HttpsFilteringManagerImpl) self).bc(mode, o1);
                    iA1 = ((api.kotlin.jvm.internal.Ref$E) o0).e;
                    return iA1;
            }
        }
    }

    /** eb()Ljava/util/List; */
    public static Object getAllowlist(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.E1.HttpsFilteringSettingsStorage) o0).Y3();
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = api.x5.AssetsProvider.a;
                    o1 = "/preset/https/ssl_allow_list.txt";
                    i2 = 1;
                    o0 = ((api.x5.AssetsProvider) o0).e(o1, i2);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).getAssistant();
                    o0 = ((api.J.HttpsFilteringManagerImpl$c) o0).a();
                case 3:
                    return o0;
            }
        }
    }

    /** fa()LJ/j$c; */
    public static Object getAssistant(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).assistant;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.J.HttpsFilteringManagerImpl$c.class);
        return o0;
    }

    /** i7()Lm3/s; */
    public static Object i7(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).singleThreadForPermissions;
        o1 = api.J.HttpsFilteringManagerImpl$x.$allocate();
        ((api.J.HttpsFilteringManagerImpl$x) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        return o0;
    }

    /** j8()V */
    public static void j8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.HttpsFilteringSettingsStorage) o0).Z3(o1);
        return;
    }

    /** k9(LJ/q;)LJ/g; */
    public static Object k9(Object self, Object certificateType) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = "certificateType";
        api.kotlin.jvm.internal.Intrinsics.g(certificateType, o0);
        o0 = ((api.J.HttpsFilteringManagerImpl) self).httpCertificateAssistant;
        o0 = ((api.J.HttpCertificateAssistant) o0).C(certificateType);
        o1 = api.J.HttpsFilteringManagerImpl.q;
        certificateType = ((api.java.lang.Enum) certificateType).name();
        o2 = ((api.J.HttpsCertificateRemoveResult) o0).a();
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "HTTPS CA ";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append(certificateType);
        certificateType = " remove result: ";
        ((api.java.lang.StringBuilder) o3).append(certificateType);
        ((api.java.lang.StringBuilder) o3).append(o2);
        certificateType = ((api.java.lang.StringBuilder) o3).$toString();
        ((api.C3.AsyncLoggerDecorator) o1).debug(certificateType);
        return o0;
    }

    /** m4()LJ/h; */
    public static Object m4(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = api.J.HttpsFilteringChecker.$allocate();
        o1 = ((api.J.HttpsFilteringManagerImpl) self).B4();
        o2 = ((api.J.HttpsFilteringManagerImpl) self).C1();
        o3 = ((api.J.HttpsFilteringManagerImpl) self).getFilterHttpsTrafficDefaultInclusions();
        o4 = ((api.J.HttpsFilteringManagerImpl) self).processInfoProvider;
        ((api.J.HttpsFilteringChecker) o0).$init(o1, o2, o3, o4);
        return o0;
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.Y.HttpsFilteringSettingsImpExData.class);
        ((api.J.HttpsFilteringManagerImpl) self).A5(arg1);
        return;
    }

    /** o2()Z */
    public static int getHttp3FilteringEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.E1.HttpsFilteringSettingsStorage) o0).o2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).getAssistant();
                    i0 = ((api.J.HttpsFilteringManagerImpl$c) o0).p();
                case 3:
                    return i0;
            }
        }
    }

    /** o7()Ljava/util/List; */
    public static Object o7(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).getBlocklist();
                    o1 = ((api.J.HttpsFilteringManagerImpl) self).getDisabledBlocklistRules();
                    o1 = api.f7.q.d1(o1);
                    o0 = api.f7.q.D0(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i3 = 0;
                    o3 = null;
                    o2 = ((api.J.HttpsFilteringManagerImpl) self).s6(o2, i3);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** p8(I)Lm3/s; */
    public static Object p8(Object self, int uid) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).singleThreadForPermissions;
        o1 = api.J.HttpsFilteringManagerImpl$w.$allocate();
        ((api.J.HttpsFilteringManagerImpl$w) o1).$init(self, uid);
        oA1 = api.m3.WorkExecutor$Q.a(o0, o1);
        return oA1;
    }

    /** p9()V */
    public static void p9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.HttpsFilteringSettingsStorage) o0).g4(o1);
        return;
    }

    /** s6(Ljava/lang/String;Z)Ljava/lang/String; */
    public static Object s6(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, oA2 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "\"";
                    if (arg2 == 0) { block = 6; continue; }
                case 1:
                    oA2 = ((api.J.HttpsFilteringManagerImpl) self).getExcludedSubdomainsAllowlistRules();
                    arg2 = ((api.java.util.List) oA2).contains(arg1);
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    arg2 = 2;
                    i1 = 0;
                    o1 = null;
                    o2 = "$app=";
                    i3 = 0;
                    o3 = null;
                    arg2 = api.N8.o.P(arg1, o2, i3, arg2, o1);
                    if (arg2 != 0) { block = 5; continue; }
                case 4:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    block = 8; continue;
                case 5:
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o2 = "$app";
                    o3 = "\"$app";
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    arg1 = api.N8.o.G(o1, o2, o3, i4, i5, o6);
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    block = 8; continue;
                case 6:
                    oA2 = ((api.J.HttpsFilteringManagerImpl) self).getExcludedSubdomainsBlocklistRules();
                    arg2 = ((api.java.util.List) oA2).contains(arg1);
                    if (arg2 == 0) { block = 8; continue; }
                case 7:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                case 8:
                    return arg1;
            }
        }
    }

    /** s7()V */
    public static void s7(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).httpCertificateAssistant;
        ((api.J.HttpCertificateAssistant) o0).e();
        return;
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).C7();
        return o0;
    }

    /** t4(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Z)V */
    public static void t4(Object self, Object mode, Object rule, int excludeSubdomains) throws Throwable {
        Object o0 = null;
        o0 = "mode";
        api.kotlin.jvm.internal.Intrinsics.g(mode, o0);
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        o0 = api.J.HttpsFilteringManagerImpl$B.$allocate();
        ((api.J.HttpsFilteringManagerImpl$B) o0).$init(excludeSubdomains, rule);
        ((api.J.HttpsFilteringManagerImpl) self).bc(mode, o0);
        return;
    }

    /** t9(Z)V */
    public static void setOcspCheckEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.HttpsFilteringSettingsStorage) o0).d4(oA1);
        return;
    }

    /** ta()V */
    public static void ta(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).httpCertificateAssistant;
        ((api.J.HttpCertificateAssistant) o0).f();
        return;
    }

    /** u4()V */
    public static void u4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.HttpsFilteringSettingsStorage) o0).d4(o1);
        return;
    }

    /** u7(Lcom/adguard/android/management/https/HttpsFilteringMode;)V */
    public static void u7(Object self, Object mode) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "mode";
                    api.kotlin.jvm.internal.Intrinsics.g(mode, o0);
                    o0 = api.J.HttpsFilteringManagerImpl$e.a;
                    iA1 = ((api.java.lang.Enum) mode).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    mode = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    ((api.E1.HttpsFilteringSettingsStorage) mode).P3(o1);
                    mode = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    ((api.E1.HttpsFilteringSettingsStorage) mode).O3(o1);
                    mode = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    ((api.E1.HttpsFilteringSettingsStorage) mode).U3(o1);
                    block = 5; continue;
                case 4:
                    mode = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    ((api.E1.HttpsFilteringSettingsStorage) mode).e4(o1);
                    mode = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    ((api.E1.HttpsFilteringSettingsStorage) mode).h4(o1);
                    mode = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    ((api.E1.HttpsFilteringSettingsStorage) mode).a4(o1);
                    mode = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    ((api.E1.HttpsFilteringSettingsStorage) mode).J3(o1);
                    mode = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    ((api.E1.HttpsFilteringSettingsStorage) mode).I3(o1);
                case 5:
                    return;
            }
        }
    }

    /** v1()Lcom/adguard/android/management/https/HttpsFilteringMode; */
    public static Object getMode(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.E1.HttpsFilteringSettingsStorage) o0).v1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).getAssistant();
                    o0 = ((api.J.HttpsFilteringManagerImpl$c) o0).r();
                case 2:
                    return o0;
            }
        }
    }

    /** w2()Ljava/util/List; */
    public static Object getDeletedAllowlistDefaultRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.E1.HttpsFilteringSettingsStorage) o0).w2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).getAssistant();
                    o0 = ((api.J.HttpsFilteringManagerImpl$c) o0).f();
                case 2:
                    return o0;
            }
        }
    }

    /** w4(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Ljava/lang/String;Z)V */
    public static void w4(Object self, Object mode, Object oldRule, Object newRule, int excludeSubdomains) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "mode";
                    api.kotlin.jvm.internal.Intrinsics.g(mode, o0);
                    o0 = "oldRule";
                    api.kotlin.jvm.internal.Intrinsics.g(oldRule, o0);
                    o0 = "newRule";
                    api.kotlin.jvm.internal.Intrinsics.g(newRule, o0);
                    o0 = api.kotlin.jvm.internal.Ref$E.$allocate();
                    ((api.kotlin.jvm.internal.Ref$E) o0).$init();
                    i1 = -1;
                    ((api.kotlin.jvm.internal.Ref$E) o0).e = i1;
                    o1 = api.J.HttpsFilteringManagerImpl$e.a;
                    i2 = ((api.java.lang.Enum) mode).ordinal();
                    i1 = ((int[]) o1)[i2];
                    i2 = 1;
                    if (i1 == i2) { block = 4; continue; }
                case 1:
                    i2 = 2;
                    if (i1 == i2) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    o1 = api.J.HttpsFilteringManagerImpl$m.$allocate();
                    ((api.J.HttpsFilteringManagerImpl$m) o1).$init(o0, oldRule, newRule);
                    ((api.J.HttpsFilteringManagerImpl) self).Wb(o1);
                    block = 5; continue;
                case 4:
                    o1 = api.J.HttpsFilteringManagerImpl$j.$allocate();
                    ((api.J.HttpsFilteringManagerImpl$j) o1).$init(o0, oldRule, self, newRule);
                    ((api.J.HttpsFilteringManagerImpl) self).Vb(o1);
                    o0 = api.J.HttpsFilteringManagerImpl$k.$allocate();
                    ((api.J.HttpsFilteringManagerImpl$k) o0).$init(self, oldRule);
                    ((api.J.HttpsFilteringManagerImpl) self).Xb(o0);
                    o0 = api.J.HttpsFilteringManagerImpl$l.$allocate();
                    ((api.J.HttpsFilteringManagerImpl$l) o0).$init(self, oldRule, newRule);
                    ((api.J.HttpsFilteringManagerImpl) self).Vb(o0);
                case 5:
                    o0 = api.J.HttpsFilteringManagerImpl$n.$allocate();
                    ((api.J.HttpsFilteringManagerImpl$n) o0).$init(oldRule, excludeSubdomains, newRule);
                    ((api.J.HttpsFilteringManagerImpl) self).bc(mode, o0);
                    return;
            }
        }
    }

    /** wb()Z */
    public static int getBlocklistEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.E1.HttpsFilteringSettingsStorage) o0).V3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.J.HttpsFilteringManagerImpl) self).getAssistant();
                    i0 = ((api.J.HttpsFilteringManagerImpl$c) o0).e();
                case 3:
                    return i0;
            }
        }
    }

    /** x6(Z)V */
    public static void setHttp3FilteringEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.J.HttpsFilteringManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.HttpsFilteringSettingsStorage) o0).g4(oA1);
        return;
    }

    /** xb(LJ/q;)LJ/a; */
    public static Object xb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.J.HttpsFilteringManagerImpl$e.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.J.HttpsFilteringManagerImpl) self).httpCertificateAssistant;
                    arg1 = ((api.J.HttpCertificateAssistant) arg1).getIntermediateCertKeyPair();
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = ((api.J.HttpsFilteringManagerImpl) self).httpCertificateAssistant;
                    arg1 = ((api.J.HttpCertificateAssistant) arg1).getPersonalCertKeyPair();
                case 5:
                    return arg1;
            }
        }
    }

    /** y7(Ljava/lang/String;)Z */
    public static int y7(Object self, Object packageName) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.g(packageName, o0);
        o0 = ((api.J.HttpsFilteringManagerImpl) self).permissionsProvider;
        iA1 = ((api.F.PermissionsProvider) o0).t(packageName);
        return iA1;
    }

    /** yb(LJ/q;)Ljava/lang/String; */
    public static Object yb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.J.HttpsFilteringManagerImpl$e.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.J.HttpsFilteringManagerImpl) self).configurations;
                    arg1 = ((api.D1.Configurations) arg1).u();
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = ((api.J.HttpsFilteringManagerImpl) self).configurations;
                    arg1 = ((api.D1.Configurations) arg1).s();
                case 5:
                    return arg1;
            }
        }
    }

    /** zb(LJ/q;)Ljava/lang/String; */
    public static Object zb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.J.HttpsFilteringManagerImpl$e.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.J.HttpsFilteringManagerImpl) self).configurations;
                    arg1 = ((api.D1.Configurations) arg1).j();
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = ((api.J.HttpsFilteringManagerImpl) self).configurations;
                    arg1 = ((api.D1.Configurations) arg1).n();
                case 5:
                    return arg1;
            }
        }
    }
}
