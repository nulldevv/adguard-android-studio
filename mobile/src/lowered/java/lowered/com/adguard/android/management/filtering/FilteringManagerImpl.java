package lowered.com.adguard.android.management.filtering;

/** FilteringManagerImpl.kt (com.adguard.android.management.filtering.b) */
public final class FilteringManagerImpl {
    /** Lcom/adguard/android/management/filtering/b$d; */
    public static Object t;
    /** LC3/n; */
    public static Object u;
    /** Landroid/content/Context; */
    public Object context;
    /** LE1/r; */
    public Object filteringSettingsStorage;
    /** LE1/t; */
    public Object filtersStorage;
    /** LF/b; */
    public Object permissionsProvider;
    /** Lh/d; */
    public Object appsProvider;
    /** LF5/f; */
    public Object localization;
    /** Lm3/e; */
    public Object bus;
    /** LE/d; */
    public Object flmCrud;
    /** LE/f; */
    public Object flmUpdate;
    /** LQ3/a; */
    public Object httpClient;
    /** Lm3/N; */
    public Object threading;
    /** Le7/g; */
    public Object assistant;
    /** Lm3/L; */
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
        o0 = api.C3.LoggerFactory.a;
        o1 = api.com.adguard.android.management.filtering.FilteringManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.com.adguard.android.management.filtering.FilteringManagerImpl.u = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LE1/r;LE1/t;LF/b;Lh/d;LF5/f;Lm3/e;LE/d;LE/f;LQ3/a;Lm3/N;)V */
    public static void initialize(Object self, Object context, Object filteringSettingsStorage, Object filtersStorage, Object permissionsProvider, Object appsProvider, Object localization, Object bus, Object flmCrud, Object flmUpdate, Object httpClient, Object threading) throws Throwable {
        Object o0 = null;
        int iA4 = 0, iA5 = 0, iA6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "filteringSettingsStorage";
        api.kotlin.jvm.internal.Intrinsics.g(filteringSettingsStorage, o0);
        o0 = "filtersStorage";
        api.kotlin.jvm.internal.Intrinsics.g(filtersStorage, o0);
        o0 = "permissionsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(permissionsProvider, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(appsProvider, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.g(localization, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "flmCrud";
        api.kotlin.jvm.internal.Intrinsics.g(flmCrud, o0);
        o0 = "flmUpdate";
        api.kotlin.jvm.internal.Intrinsics.g(flmUpdate, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.Intrinsics.g(httpClient, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = "safebrowsing";
        ((api.M3.BaseUpdatableModule) self).$init(o0, threading);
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
        context = api.com.adguard.android.management.filtering.FilteringManagerImpl$l.$allocate();
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$l) context).$init(self);
        context = api.e7.h.b(context);
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).assistant = context;
        context = "filtering-manager-permissions";
        context = ((api.m3.Threading) threading).b(context);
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
        ((api.m3.Bus$e) filteringSettingsStorage).b(filtersStorage, iA4, iA5, iA6, bus);
        context = api.com.adguard.android.management.filtering.FilteringManagerImpl.u;
        filteringSettingsStorage = "Filtering manager is initialized";
        ((api.C3.Logger) context).info(filteringSettingsStorage);
        return;
    }

    /** A5()Lcom/adguard/android/management/filtering/b$d; */
    public static Object A5() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.management.filtering.FilteringManagerImpl.t;
        return o0;
    }

    /** C7(Lcom/adguard/android/management/filtering/b;)LQ3/a; */
    public static Object C7(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).httpClient;
        return arg1;
    }

    /** N6(Lcom/adguard/android/management/filtering/b;)LE/d; */
    public static Object N6(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).flmCrud;
        return arg1;
    }

    /** O2(Lcom/adguard/android/management/filtering/b;)Lh/d; */
    public static Object O2(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).appsProvider;
        return arg1;
    }

    /** S2(Lcom/adguard/android/management/filtering/b;)Lm3/e; */
    public static Object S2(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).bus;
        return arg1;
    }

    /** T9(Lcom/adguard/android/management/filtering/b;)LF5/f; */
    public static Object T9(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).localization;
        return arg1;
    }

    /** U0()LC3/n; */
    public static Object U0() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.management.filtering.FilteringManagerImpl.u;
        return o0;
    }

    /** e2(Lcom/adguard/android/management/filtering/b;Ljava/util/Map;Lcom/adguard/android/management/filtering/b$e;Lkotlin/jvm/functions/Function2;)V */
    public static void e2(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).Cb(arg2, arg3, arg4);
        return;
    }

    /** fa(Lcom/adguard/android/management/filtering/b;Lcom/adguard/android/management/filtering/a$e;)Ljava/lang/String; */
    public static Object fa(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).getLogMessage(arg2);
        return arg1;
    }

    /** o7(Lcom/adguard/android/management/filtering/b;)LE/f; */
    public static Object o7(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).flmUpdate;
        return arg1;
    }

    /** s6(Lcom/adguard/android/management/filtering/b;)Landroid/content/Context; */
    public static Object s6(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).context;
        return arg1;
    }

    /** wb(Lcom/adguard/android/management/filtering/b;)LF/b; */
    public static Object wb(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).permissionsProvider;
        return arg1;
    }

    /** xb(Lcom/adguard/android/management/filtering/b;)V */
    public static void xb(Object arg1) throws Throwable {
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).Cc();
        return;
    }

    /** yb(Lcom/adguard/android/management/filtering/b;Lh/d$e;)V */
    public static void yb(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).Dc(arg2);
        return;
    }

    /** zb(Lcom/adguard/android/management/filtering/b;Lcom/adguard/corelibs/CoreLibs$UpdateResult;Ljava/lang/Exception;)Lcom/adguard/android/management/filtering/a$e; */
    public static Object zb(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) arg1).Lc(arg2, arg3);
        return arg1;
    }

    /** A()Z */
    public static int getBlockWebRtc(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).A();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).u();
                case 3:
                    return i0;
            }
        }
    }

    /** A3()Z */
    public static int getHideRefererFromThirdParties(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).A3();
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

    /** A4(Z)V */
    public static void setSelfDestructingThirdPartyCookie(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).P3(oA1);
        return;
    }

    /** A6(Lp1/d;Z)V */
    public static void A6(Object self, Object filterWithMeta, int trusted) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filterWithMeta";
                    api.kotlin.jvm.internal.Intrinsics.g(filterWithMeta, o0);
                    o0 = ((api.p1.FilterWithMeta) filterWithMeta).c();
                    i0 = ((api.p1.FilterMeta) o0).c();
                    if (i0 != trusted) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmCrud;
                    i1 = ((api.p1.FilterWithMeta) filterWithMeta).b();
                    filterWithMeta = ((api.p1.FilterWithMeta) filterWithMeta).a();
                    filterWithMeta = ((api.p1.Filter) filterWithMeta).getName();
                    ((api.E.FlmFilterCrudDelegate) o0).v(i1, filterWithMeta, trusted);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Cc();
                    return;
            }
        }
    }

    /** Ab(LV/c;)V */
    public static void Ab(Object self, Object filteringSettingsImpExData) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getAllAllowListRules();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllowListRules();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setAllowListRules(o0);
                case 3:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getAllowListEnabled();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllowListEnabled();
                    if (i1 == i0) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setAllowListEnabled(i0);
                case 6:
                    filteringSettingsImpExData = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getDisabledAllowListRules();
                    if (filteringSettingsImpExData == null) { block = 9; continue; }
                case 7:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisabledAllowListRules();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, filteringSettingsImpExData);
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setDisabledAllowListRules(filteringSettingsImpExData);
                case 9:
                    return;
            }
        }
    }

    /** Ac(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int Ac(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.management.filtering.FilteringManagerImpl$h.a;
                    iA1 = ((api.java.lang.Enum) stealthModeLevel).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 9; continue; }
                case 1:
                    i1 = 2;
                    if (iA1 == i1) { block = 9; continue; }
                case 2:
                    i1 = 3;
                    if (iA1 == i1) { block = 9; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 != i0) { block = 8; continue; }
                case 4:
                    stealthModeLevel = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).L3(i1);
                    if (stealthModeLevel == null) { block = 7; continue; }
                case 5:
                    stealthModeLevel = ((api.p1.FilterWithMeta) stealthModeLevel).c();
                    if (stealthModeLevel == null) { block = 7; continue; }
                case 6:
                    i0 = ((api.p1.FilterMeta) stealthModeLevel).a();
                    block = 9; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                    block = 9; continue;
                case 8:
                    stealthModeLevel = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) stealthModeLevel).$init();
                    throw (Throwable) stealthModeLevel;
                case 9:
                    return i0;
            }
        }
    }

    /** B2()Z */
    public static int getRemoveXClientDataHeader(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).B2();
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

    /** B5()V */
    public static void B5(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).a0();
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setWriteHar(i0);
        return;
    }

    /** B7(Z)V */
    public static void setBlockLocation(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).n4(oA1);
        return;
    }

    /** Bb(LV/c;)V */
    public static void Bb(Object self, Object filteringSettingsImpExData) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    filteringSettingsImpExData = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getBrowsingSecurityEnabled();
                    if (filteringSettingsImpExData == null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.java.lang.Boolean) filteringSettingsImpExData).booleanValue();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBrowsingSecurityEnabled();
                    if (i0 == iA1) { block = 3; continue; }
                case 2:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setBrowsingSecurityEnabled(iA1);
                case 3:
                    return;
            }
        }
    }

    /** Bc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int Bc(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.management.filtering.FilteringManagerImpl$h.a;
                    iA1 = ((api.java.lang.Enum) stealthModeLevel).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (iA1 == i1) { block = 9; continue; }
                case 1:
                    i2 = 2;
                    if (iA1 == i2) { block = 8; continue; }
                case 2:
                    i2 = 3;
                    if (iA1 == i2) { block = 8; continue; }
                case 3:
                    i1 = 4;
                    if (iA1 != i1) { block = 7; continue; }
                case 4:
                    iA1 = 17;
                    stealthModeLevel = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).L3(iA1);
                    if (stealthModeLevel == null) { block = 9; continue; }
                case 5:
                    stealthModeLevel = ((api.p1.FilterWithMeta) stealthModeLevel).c();
                    if (stealthModeLevel == null) { block = 9; continue; }
                case 6:
                    i0 = ((api.p1.FilterMeta) stealthModeLevel).a();
                    block = 9; continue;
                case 7:
                    stealthModeLevel = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) stealthModeLevel).$init();
                    throw (Throwable) stealthModeLevel;
                case 8:
                    i0 = i1;
                case 9:
                    return i0;
            }
        }
    }

    /** C()Z */
    public static int getSelfDestructingThirdPartyCookie(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).C();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).U();
                case 3:
                    return i0;
            }
        }
    }

    /** C0()Z */
    public static int C0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisabledUserRules();
                        i0 = ((api.java.util.List) o0).size();
                        o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllUserRules();
                        i1 = ((api.java.util.List) o1).size();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    try {
                        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllUserRules();
                        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setDisabledUserRules(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    i0 = 1;
                    return i0;
                case 6:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** C1()Ljava/util/Map; */
    public static Object C1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).singleThreadForPermissions;
        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$t.$allocate();
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$t) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        o0 = ((api.m3.Future) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }

    /** Cb(Ljava/util/Map;Lcom/adguard/android/management/filtering/b$e;Lkotlin/jvm/functions/Function2;)V */
    public static void Cb(Object self, Object trafficFilteringPermissions, Object applyStrategy, Object permissionSetter) throws Throwable {
        Object o0 = null, o1 = null;
        trafficFilteringPermissions = api.f7.L.w(trafficFilteringPermissions);
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).permissionsProvider;
        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$i.$allocate();
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$i) o1).$init(self, trafficFilteringPermissions, applyStrategy, permissionSetter);
        ((api.F.PermissionsProvider) o0).y(o1);
        trafficFilteringPermissions = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).permissionsProvider;
        ((api.F.PermissionsProvider) trafficFilteringPermissions).w();
        return;
    }

    /** Cc()V */
    public static void Cc(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).bus;
        o1 = api.e4.StorageChanged.$allocate();
        o2 = api.z1.StorageKey.FiltersMeta;
        ((api.e4.StorageChanged) o1).$init(o2);
        o2 = api.e4.StorageChanged.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        ((api.m3.Bus$e) o0).a(o2, o1);
        return;
    }

    /** D0()Z */
    public static int D0(Object self) throws Throwable {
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
                        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllUserRules();
                        i0 = ((api.java.util.List) o0).isEmpty();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    try {
                        o0 = api.f7.q.m();
                        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setAllUserRules(o0);
                        o0 = api.f7.q.m();
                        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setDisabledUserRules(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    i0 = 1;
                    return i0;
                case 6:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** D8()Ljava/lang/String; */
    public static Object getAllowListRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
                    o0 = ((api.E1.FiltersStorage) o0).C3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).p();
                case 2:
                    return o0;
            }
        }
    }

    /** Da(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)V */
    public static void Da(Object self, Object value) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    if (value != null) { block = 2; continue; }
                case 1:
                    value = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    value = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) value).z();
                case 2:
                    ((api.E1.FilteringSettingsStorage) o0).b4(value);
                    return;
            }
        }
    }

    /** Db(LV/c;)V */
    public static void Db(Object self, Object filteringSettingsImpExData) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).singleThreadForPermissions;
        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$j.$allocate();
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$j) o1).$init(filteringSettingsImpExData, self);
        filteringSettingsImpExData = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) filteringSettingsImpExData).c();
        return;
    }

    /** Dc(Lh/d$e;)V */
    public static void Dc(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).singleThreadForPermissions;
        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$r.$allocate();
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$r) o1).$init(self, event);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** E1(Ljava/lang/String;)V */
    public static void E1(Object self, Object rule) throws Throwable {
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
                        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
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
                        rule = api.f7.q.E0(o0, rule);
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

    /** E6(Z)V */
    public static void setSelfDestructingFirstPartyCookie(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).o4(oA1);
        return;
    }

    /** Eb(LV/c;)V */
    public static void Eb(Object self, Object filteringSettingsImpExData) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o14 = null, o15 = null, o16 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i13 = 0, i14 = 0, i16 = 0;
        long l11 = 0L, l12 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getFiltersWithPaths();
                    i2 = 0;
                    o2 = null;
                    i3 = 10;
                    i4 = 1;
                    if (o1 == null) { block = 54; continue; }
                case 1:
                    o5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Jb();
                    o6 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o6).$init();
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 2:
                    i7 = ((api.java.util.Iterator) o5).hasNext();
                    if (i7 == 0) { block = 5; continue; }
                case 3:
                    o7 = ((api.java.util.Iterator) o5).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.p1.FilterWithMeta.class);
                    o8 = ((api.p1.FilterWithMeta) o8).a();
                    o8 = ((api.p1.Filter) o8).getGroup();
                    o9 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    if (o8 != o9) { block = 2; continue; }
                case 4:
                    ((api.java.util.Collection) o6).add(o7);
                    block = 2; continue;
                case 5:
                    o5 = api.java.util.ArrayList.$allocate();
                    i7 = api.f7.q.x(o6, i3);
                    ((api.java.util.ArrayList) o5).$init(i7);
                    o6 = ((api.java.lang.Iterable) o6).iterator();
                case 6:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 8; continue; }
                case 7:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.p1.FilterWithMeta.class);
                    i7 = ((api.p1.FilterWithMeta) o7).b();
                    o7 = api.java.lang.Integer.valueOf(i7);
                    ((api.java.util.Collection) o5).add(o7);
                    block = 6; continue;
                case 8:
                    o5 = api.x3.CollectionExtensions.b(o5);
                    o5 = bridge.Runtime.cast(o5, api.java.util.List.class);
                    if (o5 == null) { block = 10; continue; }
                case 9:
                    o6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) o0).flmCrud;
                    ((api.E.FlmFilterCrudDelegate) o6).a(o5);
                case 10:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o6 = ((api.java.lang.Iterable) o1).iterator();
                case 11:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 14; continue; }
                case 12:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.e7.Tuples$n.class);
                    o8 = ((api.e7.Tuples$n) o8).c();
                    o8 = bridge.Runtime.cast(o8, api.p1.FilterWithMeta.class);
                    o8 = ((api.p1.FilterWithMeta) o8).a();
                    o8 = ((api.p1.Filter) o8).getGroup();
                    o9 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    if (o8 != o9) { block = 11; continue; }
                case 13:
                    ((api.java.util.Collection) o5).add(o7);
                    block = 11; continue;
                case 14:
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 15:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 32; continue; }
                case 16:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.e7.Tuples$n.class);
                    o7 = ((api.e7.Tuples$n) o6).a();
                    o7 = bridge.Runtime.cast(o7, api.p1.FilterWithMeta.class);
                    o6 = ((api.e7.Tuples$n) o6).b();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o8 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) o0).flmCrud;
                    o9 = ((api.p1.FilterWithMeta) o7).a();
                    o9 = ((api.p1.Filter) o9).getSubscriptionUrl();
                    if (o9 != null) { block = 18; continue; }
                case 17:
                    o9 = "";
                case 18:
                    i10 = 0;
                    o10 = null;
                    if (o6 == null) { block = 20; continue; }
                case 19:
                    o11 = api.java.io.File.$allocate();
                    ((api.java.io.File) o11).$init(o6);
                    block = 21; continue;
                case 20:
                    o11 = o10;
                case 21:
                    o6 = ((api.p1.FilterWithMeta) o7).a();
                    o6 = ((api.p1.Filter) o6).getLastTimeDownloaded();
                    if (o6 == null) { block = 23; continue; }
                case 22:
                    l12 = ((api.java.util.Date) o6).getTime();
                    i6 = 1000;
                    l14 = (long) i6;
                    l12 = l12 / l14;
                    block = 24; continue;
                case 23:
                    l12 = 0L;
                case 24:
                    o6 = ((api.p1.FilterWithMeta) o7).c();
                    i6 = ((api.p1.FilterMeta) o6).a();
                    o14 = ((api.p1.FilterWithMeta) o7).c();
                    i14 = ((api.p1.FilterMeta) o14).c();
                    o15 = ((api.p1.FilterWithMeta) o7).a();
                    o15 = ((api.p1.Filter) o15).getName();
                    i16 = ((api.java.lang.CharSequence) o15).length();
                    if (i16 <= 0) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    o15 = o10;
                case 27:
                    o7 = ((api.p1.FilterWithMeta) o7).a();
                    o7 = ((api.p1.Filter) o7).getDescription();
                    if (o7 == null) { block = 30; continue; }
                case 28:
                    i16 = ((api.java.lang.CharSequence) o7).length();
                    if (i16 <= 0) { block = 30; continue; }
                case 29:
                    o16 = o7;
                    block = 31; continue;
                case 30:
                    o16 = o10;
                case 31:
                    o10 = o11;
                    l11 = l12;
                    i13 = i6;
                    ((api.E.FlmFilterCrudDelegate) o8).o(o9, o10, l11, i13, i14, o15, o16);
                    block = 15; continue;
                case 32:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 33:
                    i6 = ((api.java.util.Iterator) o1).hasNext();
                    if (i6 == 0) { block = 36; continue; }
                case 34:
                    o6 = ((api.java.util.Iterator) o1).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.e7.Tuples$n.class);
                    o7 = ((api.e7.Tuples$n) o7).c();
                    o7 = bridge.Runtime.cast(o7, api.p1.FilterWithMeta.class);
                    o7 = ((api.p1.FilterWithMeta) o7).a();
                    o7 = ((api.p1.Filter) o7).getGroup();
                    o8 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    if (o7 == o8) { block = 33; continue; }
                case 35:
                    ((api.java.util.Collection) o5).add(o6);
                    block = 33; continue;
                case 36:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o6 = ((api.java.lang.Iterable) o5).iterator();
                case 37:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 40; continue; }
                case 38:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.e7.Tuples$n.class);
                    o8 = ((api.e7.Tuples$n) o8).c();
                    o8 = bridge.Runtime.cast(o8, api.p1.FilterWithMeta.class);
                    o8 = ((api.p1.FilterWithMeta) o8).c();
                    i8 = ((api.p1.FilterMeta) o8).a();
                    if (i8 == 0) { block = 37; continue; }
                case 39:
                    ((api.java.util.Collection) o1).add(o7);
                    block = 37; continue;
                case 40:
                    o6 = api.java.util.ArrayList.$allocate();
                    i7 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o6).$init(i7);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 41:
                    i7 = ((api.java.util.Iterator) o1).hasNext();
                    if (i7 == 0) { block = 43; continue; }
                case 42:
                    o7 = ((api.java.util.Iterator) o1).next();
                    o7 = bridge.Runtime.cast(o7, api.e7.Tuples$n.class);
                    o7 = ((api.e7.Tuples$n) o7).c();
                    o7 = bridge.Runtime.cast(o7, api.p1.FilterWithMeta.class);
                    i7 = ((api.p1.FilterWithMeta) o7).b();
                    o7 = api.java.lang.Integer.valueOf(i7);
                    ((api.java.util.Collection) o6).add(o7);
                    block = 41; continue;
                case 43:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 44:
                    i7 = ((api.java.util.Iterator) o5).hasNext();
                    if (i7 == 0) { block = 47; continue; }
                case 45:
                    o7 = ((api.java.util.Iterator) o5).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.e7.Tuples$n.class);
                    o8 = ((api.e7.Tuples$n) o8).c();
                    o8 = bridge.Runtime.cast(o8, api.p1.FilterWithMeta.class);
                    o8 = ((api.p1.FilterWithMeta) o8).c();
                    i8 = ((api.p1.FilterMeta) o8).a();
                    i8 = i8 ^ i4;
                    if (i8 == 0) { block = 44; continue; }
                case 46:
                    ((api.java.util.Collection) o1).add(o7);
                    block = 44; continue;
                case 47:
                    o5 = api.java.util.ArrayList.$allocate();
                    i7 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o5).$init(i7);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 48:
                    i7 = ((api.java.util.Iterator) o1).hasNext();
                    if (i7 == 0) { block = 50; continue; }
                case 49:
                    o7 = ((api.java.util.Iterator) o1).next();
                    o7 = bridge.Runtime.cast(o7, api.e7.Tuples$n.class);
                    o7 = ((api.e7.Tuples$n) o7).c();
                    o7 = bridge.Runtime.cast(o7, api.p1.FilterWithMeta.class);
                    i7 = ((api.p1.FilterWithMeta) o7).b();
                    o7 = api.java.lang.Integer.valueOf(i7);
                    ((api.java.util.Collection) o5).add(o7);
                    block = 48; continue;
                case 50:
                    i1 = ((api.java.util.Collection) o6).isEmpty();
                    i1 = i1 ^ i4;
                    if (i1 == 0) { block = 52; continue; }
                case 51:
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) o0).flmCrud;
                    ((api.E.FlmFilterCrudDelegate) o1).d(o6, i4);
                case 52:
                    i1 = ((api.java.util.Collection) o5).isEmpty();
                    i1 = i1 ^ i4;
                    if (i1 == 0) { block = 54; continue; }
                case 53:
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) o0).flmCrud;
                    ((api.E.FlmFilterCrudDelegate) o1).d(o5, i2);
                case 54:
                    o1 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getFiltersWithPaths();
                    if (o1 == null) { block = 56; continue; }
                case 55:
                    return;
                case 56:
                    o1 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getAnnoyancesAndSocialFilters();
                    if (o1 == null) { block = 75; continue; }
                case 57:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o6 = ((api.java.lang.Iterable) o1).iterator();
                case 58:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 61; continue; }
                case 59:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.p1.FilterWithMeta.class);
                    o8 = ((api.p1.FilterWithMeta) o8).c();
                    i8 = ((api.p1.FilterMeta) o8).a();
                    if (i8 == 0) { block = 58; continue; }
                case 60:
                    ((api.java.util.Collection) o5).add(o7);
                    block = 58; continue;
                case 61:
                    o6 = api.java.util.ArrayList.$allocate();
                    i7 = api.f7.q.x(o5, i3);
                    ((api.java.util.ArrayList) o6).$init(i7);
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 62:
                    i7 = ((api.java.util.Iterator) o5).hasNext();
                    if (i7 == 0) { block = 64; continue; }
                case 63:
                    o7 = ((api.java.util.Iterator) o5).next();
                    o7 = bridge.Runtime.cast(o7, api.p1.FilterWithMeta.class);
                    i7 = ((api.p1.FilterWithMeta) o7).b();
                    o7 = api.java.lang.Integer.valueOf(i7);
                    ((api.java.util.Collection) o6).add(o7);
                    block = 62; continue;
                case 64:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 65:
                    i7 = ((api.java.util.Iterator) o1).hasNext();
                    if (i7 == 0) { block = 68; continue; }
                case 66:
                    o7 = ((api.java.util.Iterator) o1).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.p1.FilterWithMeta.class);
                    o8 = ((api.p1.FilterWithMeta) o8).c();
                    i8 = ((api.p1.FilterMeta) o8).a();
                    i8 = i8 ^ i4;
                    if (i8 == 0) { block = 65; continue; }
                case 67:
                    ((api.java.util.Collection) o5).add(o7);
                    block = 65; continue;
                case 68:
                    o1 = api.java.util.ArrayList.$allocate();
                    i3 = api.f7.q.x(o5, i3);
                    ((api.java.util.ArrayList) o1).$init(i3);
                    o3 = ((api.java.lang.Iterable) o5).iterator();
                case 69:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 71; continue; }
                case 70:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.p1.FilterWithMeta.class);
                    i5 = ((api.p1.FilterWithMeta) o5).b();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    ((api.java.util.Collection) o1).add(o5);
                    block = 69; continue;
                case 71:
                    i3 = ((api.java.util.Collection) o6).isEmpty();
                    i3 = i3 ^ i4;
                    if (i3 == 0) { block = 73; continue; }
                case 72:
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) o0).flmCrud;
                    ((api.E.FlmFilterCrudDelegate) o3).d(o6, i4);
                case 73:
                    i3 = ((api.java.util.Collection) o1).isEmpty();
                    i3 = i3 ^ i4;
                    if (i3 == 0) { block = 75; continue; }
                case 74:
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) o0).flmCrud;
                    ((api.E.FlmFilterCrudDelegate) o3).d(o1, i2);
                case 75:
                    return;
            }
        }
    }

    /** Ec(Lcom/adguard/android/management/filtering/a$c;)V */
    public static void Ec(Object self, Object params) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManager$c) params).d();
        o0 = ((api.com.adguard.android.management.filtering.FilteringManager$d) o0).a();
        o0 = api.f7.q.Z0(o0);
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Tb(o0);
        ((api.com.adguard.android.management.filtering.FilteringManager$c) params).g(o0);
        return;
    }

    /** F5(Z)V */
    public static void setUsefulAdsEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmCrud;
        i1 = 10;
        o1 = api.java.lang.Integer.valueOf(i1);
        o1 = api.f7.q.e(o1);
        ((api.E.FlmFilterCrudDelegate) o0).d(o1, arg1);
        return;
    }

    /** Fa(LD/h;)V */
    public static void Fa(Object self, Object filteringSettings) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filteringSettings";
                    api.kotlin.jvm.internal.Intrinsics.g(filteringSettings, o0);
                    o0 = ((api.D.FilteringSettingsFromLink) filteringSettings).w();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getStealthModeEnabled();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setStealthModeEnabled(i0);
                case 3:
                    o0 = ((api.D.FilteringSettingsFromLink) filteringSettings).t();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSelfDestructingFirstPartyCookie();
                    if (i1 == i0) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setSelfDestructingFirstPartyCookie(i0);
                case 6:
                    o0 = ((api.D.FilteringSettingsFromLink) filteringSettings).m();
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getFirstPartyCookieValue();
                    if (i1 == i0) { block = 9; continue; }
                case 8:
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).b7(o0);
                case 9:
                    o0 = ((api.D.FilteringSettingsFromLink) filteringSettings).u();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSelfDestructingThirdPartyCookie();
                    if (i1 == i0) { block = 12; continue; }
                case 11:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setSelfDestructingThirdPartyCookie(i0);
                case 12:
                    o0 = ((api.D.FilteringSettingsFromLink) filteringSettings).y();
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getThirdPartyCookieValue();
                    if (i1 == i0) { block = 15; continue; }
                case 14:
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).c5(o0);
                case 15:
                    o0 = ((api.D.FilteringSettingsFromLink) filteringSettings).q();
                    if (o0 == null) { block = 18; continue; }
                case 16:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideUserAgent();
                    if (i1 == i0) { block = 18; continue; }
                case 17:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setHideUserAgent(i0);
                case 18:
                    o0 = ((api.D.FilteringSettingsFromLink) filteringSettings).i();
                    if (o0 == null) { block = 21; continue; }
                case 19:
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getCustomUserAgent();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 21; continue; }
                case 20:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).b4(o0);
                case 21:
                    o0 = ((api.D.FilteringSettingsFromLink) filteringSettings).n();
                    if (o0 == null) { block = 24; continue; }
                case 22:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideIpAddress();
                    if (i1 == i0) { block = 24; continue; }
                case 23:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setHideIpAddress(i0);
                case 24:
                    o0 = ((api.D.FilteringSettingsFromLink) filteringSettings).g();
                    if (o0 == null) { block = 27; continue; }
                case 25:
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getCustomIpAddress();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 27; continue; }
                case 26:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).x5(o0);
                case 27:
                    o0 = ((api.D.FilteringSettingsFromLink) filteringSettings).o();
                    if (o0 == null) { block = 30; continue; }
                case 28:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideRefererFromThirdParties();
                    if (i1 == i0) { block = 30; continue; }
                case 29:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setHideRefererFromThirdParties(i0);
                case 30:
                    o0 = ((api.D.FilteringSettingsFromLink) filteringSettings).h();
                    if (o0 == null) { block = 33; continue; }
                case 31:
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getCustomReferer();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 33; continue; }
                case 32:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Ic(o0);
                case 33:
                    o0 = ((api.D.FilteringSettingsFromLink) filteringSettings).a();
                    if (o0 == null) { block = 36; continue; }
                case 34:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBlockLocation();
                    if (i1 == i0) { block = 36; continue; }
                case 35:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setBlockLocation(i0);
                case 36:
                    o0 = ((api.D.FilteringSettingsFromLink) filteringSettings).b();
                    if (o0 == null) { block = 39; continue; }
                case 37:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBlockPushApi();
                    if (i1 == i0) { block = 39; continue; }
                case 38:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setBlockPushApi(i0);
                case 39:
                    o0 = ((api.D.FilteringSettingsFromLink) filteringSettings).d();
                    if (o0 == null) { block = 42; continue; }
                case 40:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBlockWebRtc();
                    if (i1 == i0) { block = 42; continue; }
                case 41:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setBlockWebRtc(i0);
                case 42:
                    o0 = ((api.D.FilteringSettingsFromLink) filteringSettings).k();
                    if (o0 == null) { block = 45; continue; }
                case 43:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisableThirdPartyRequestsAuthorization();
                    if (i1 == i0) { block = 45; continue; }
                case 44:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setDisableThirdPartyRequestsAuthorization(i0);
                case 45:
                    o0 = ((api.D.FilteringSettingsFromLink) filteringSettings).j();
                    if (o0 == null) { block = 48; continue; }
                case 46:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisableCacheForThirdPartyRequests();
                    if (i1 == i0) { block = 48; continue; }
                case 47:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setDisableCacheForThirdPartyRequests(i0);
                case 48:
                    o0 = ((api.D.FilteringSettingsFromLink) filteringSettings).s();
                    if (o0 == null) { block = 51; continue; }
                case 49:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getRemoveXClientDataHeader();
                    if (i1 == i0) { block = 51; continue; }
                case 50:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setRemoveXClientDataHeader(i0);
                case 51:
                    o0 = ((api.D.FilteringSettingsFromLink) filteringSettings).r();
                    if (o0 == null) { block = 54; continue; }
                case 52:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getProtectFromDpi();
                    if (i1 == i0) { block = 54; continue; }
                case 53:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setProtectFromDpi(i0);
                case 54:
                    o0 = ((api.D.FilteringSettingsFromLink) filteringSettings).v();
                    if (o0 == null) { block = 57; continue; }
                case 55:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSendDoNotTrackSignals();
                    if (i1 == i0) { block = 57; continue; }
                case 56:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setSendDoNotTrackSignals(i0);
                case 57:
                    o0 = ((api.D.FilteringSettingsFromLink) filteringSettings).p();
                    if (o0 == null) { block = 60; continue; }
                case 58:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideSearchQuery();
                    if (i1 == i0) { block = 60; continue; }
                case 59:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setHideSearchQuery(i0);
                case 60:
                    o0 = ((api.D.FilteringSettingsFromLink) filteringSettings).e();
                    if (o0 == null) { block = 63; continue; }
                case 61:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBrowsingSecurityEnabled();
                    if (i1 == i0) { block = 63; continue; }
                case 62:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setBrowsingSecurityEnabled(i0);
                case 63:
                    o0 = ((api.D.FilteringSettingsFromLink) filteringSettings).c();
                    if (o0 == null) { block = 66; continue; }
                case 64:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = 3;
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).L3(i1);
                    if (o1 == null) { block = 66; continue; }
                case 65:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Y9(o1, i0);
                case 66:
                    o0 = ((api.D.FilteringSettingsFromLink) filteringSettings).x();
                    if (o0 == null) { block = 69; continue; }
                case 67:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = 17;
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).L3(i1);
                    if (o1 == null) { block = 69; continue; }
                case 68:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Y9(o1, i0);
                case 69:
                    o0 = ((api.D.FilteringSettingsFromLink) filteringSettings).l();
                    i1 = 1;
                    if (o0 == null) { block = 73; continue; }
                case 70:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 71:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 73; continue; }
                case 72:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.p1.FilterWithMeta.class);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Y9(o2, i1);
                    block = 71; continue;
                case 73:
                    filteringSettings = ((api.D.FilteringSettingsFromLink) filteringSettings).f();
                    if (filteringSettings == null) { block = 84; continue; }
                case 74:
                    o0 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).X5(o0);
                    filteringSettings = ((api.java.lang.Iterable) filteringSettings).iterator();
                case 75:
                    i2 = ((api.java.util.Iterator) filteringSettings).hasNext();
                    if (i2 == 0) { block = 84; continue; }
                case 76:
                    o2 = ((api.java.util.Iterator) filteringSettings).next();
                    o2 = bridge.Runtime.cast(o2, api.D.FilterInfo.class);
                    o3 = ((api.java.lang.Iterable) o0).iterator();
                case 77:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 80; continue; }
                case 78:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.p1.FilterWithMeta.class);
                    o5 = ((api.p1.FilterWithMeta) o5).a();
                    o5 = ((api.p1.Filter) o5).getSubscriptionUrl();
                    o6 = ((api.D.FilterInfo) o2).getUrl();
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 == 0) { block = 77; continue; }
                case 79:
                    block = 81; continue;
                case 80:
                    i4 = 0;
                    o4 = null;
                case 81:
                    o4 = bridge.Runtime.cast(o4, api.p1.FilterWithMeta.class);
                    if (o4 == null) { block = 83; continue; }
                case 82:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Y9(o4, i1);
                    block = 75; continue;
                case 83:
                    i3 = 0;
                    o3 = null;
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).r5(o2, i3);
                    block = 75; continue;
                case 84:
                    return;
            }
        }
    }

    /** Fb(LV/c;)V */
    public static void Fb(Object self, Object params) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.Intrinsics.g(params, o0);
                    o0 = ((api.V.FilteringSettingsImpExData) params).getAdBlockingEnabled();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAdBlockingEnabled();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setAdBlockingEnabled(i0);
                case 3:
                    o0 = ((api.V.FilteringSettingsImpExData) params).getLanguageSpecificAdBlockingEnabled();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getLanguageSpecificAdBlockingEnabled();
                    if (i1 == i0) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setLanguageSpecificAdBlockingEnabled(i0);
                case 6:
                    o0 = ((api.V.FilteringSettingsImpExData) params).getAnnoyancesBlockingEnabled();
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAnnoyancesBlockingEnabled();
                    if (i1 == i0) { block = 9; continue; }
                case 8:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setAnnoyancesBlockingEnabled(i0);
                case 9:
                    o0 = ((api.V.FilteringSettingsImpExData) params).getWriteHar();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getWriteHar();
                    if (i1 == i0) { block = 12; continue; }
                case 11:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setWriteHar(i0);
                case 12:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Bb(params);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Hb(params);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Ib(params);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Ab(params);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Db(params);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Eb(params);
                    return;
            }
        }
    }

    /** Fc(Ljava/util/List;)V */
    public static void setAllUserRules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
        ((api.E1.FiltersStorage) o0).f(arg1);
        return;
    }

    /** G0()Lcom/adguard/android/storage/FilteringQuality; */
    public static Object getFilteringQuality(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).G0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.android.storage.FilteringQuality.Full;
                case 2:
                    return o0;
            }
        }
    }

    /** G3()Z */
    public static int getDisableCacheForThirdPartyRequests(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).G3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).C();
                case 3:
                    return i0;
            }
        }
    }

    /** G5(Z)V */
    public static void setAllowListEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FiltersStorage) o0).y3(oA1);
        return;
    }

    /** G6()Ljava/util/List; */
    public static Object G6(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisabledFilterGroups();
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Jb();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.p1.FilterWithMeta.class);
                    o5 = ((api.p1.FilterWithMeta) o4).c();
                    i5 = ((api.p1.FilterMeta) o5).a();
                    if (i5 == 0) { block = 1; continue; }
                case 3:
                    o5 = ((api.p1.FilterWithMeta) o4).a();
                    o5 = ((api.p1.Filter) o5).getGroup();
                    if (o5 == null) { block = 1; continue; }
                case 4:
                    o4 = ((api.p1.FilterWithMeta) o4).a();
                    o4 = ((api.p1.Filter) o4).getGroup();
                    i4 = api.f7.q.b0(o0, o4);
                    if (i4 != 0) { block = 1; continue; }
                case 5:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 6:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(o2, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o1 = ((api.java.lang.Iterable) o2).iterator();
                case 7:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.p1.FilterWithMeta.class);
                    i2 = ((api.p1.FilterWithMeta) o2).b();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 7; continue;
                case 9:
                    return o0;
            }
        }
    }

    /** Gb(Lcom/adguard/android/management/filtering/StealthModeLevel;)V */
    public static void Gb(Object self, Object level) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).vc(level);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setSelfDestructingFirstPartyCookie(i0);
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).jc(level);
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).b7(o0);
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).wc(level);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setSelfDestructingThirdPartyCookie(i0);
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).zc(level);
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).c5(o0);
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).nc(level);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setHideUserAgent(i0);
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).cc(level);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).b4(o0);
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).kc(level);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setHideIpAddress(i0);
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).ac(level);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).x5(o0);
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).lc(level);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setHideRefererFromThirdParties(i0);
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).bc(level);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Ic(o0);
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Ub(level);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setBlockLocation(i0);
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Vb(level);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setBlockPushApi(i0);
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Wb(level);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setBlockWebRtc(i0);
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).ec(level);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setDisableThirdPartyRequestsAuthorization(i0);
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).dc(level);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setDisableCacheForThirdPartyRequests(i0);
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).uc(level);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setRemoveXClientDataHeader(i0);
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).tc(level);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setProtectFromDpi(i0);
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Xb(level);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setClientHelloSplitFragmentEnabled(i0);
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Yb(level);
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).i8(o0);
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Zb(level);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Da(o0);
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).yc(level);
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Qa(o0);
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).pc(level);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setHttpSplitFragmentEnabled(i0);
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).qc(level);
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).qa(o0);
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).oc(level);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setHttpSpaceJuggling(i0);
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).rc(level);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setIncreaseFirstPacketSize(i0);
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).xc(level);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setSendDoNotTrackSignals(i0);
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).mc(level);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setHideSearchQuery(i0);
                    i0 = 17;
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).L3(i0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Bc(level);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Y9(o0, i1);
                case 2:
                    i0 = 3;
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).L3(i0);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Ac(level);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Y9(o0, iA1);
                case 4:
                    return;
            }
        }
    }

    /** Gc(Ljava/util/Set;)V */
    public static void setAnnoyanceFilterIdsWithConsentReceived(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
        ((api.E1.FiltersStorage) o0).B3(arg1);
        return;
    }

    /** H()I */
    public static int getThirdPartyCookieValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).H();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).Y();
                case 3:
                    return i0;
            }
        }
    }

    /** H1()Z */
    public static int getSendDoNotTrackSignals(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).H1();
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

    /** H2()Z */
    public static int getIncreaseFirstPacketSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).H2();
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

    /** H7(Z)V */
    public static void setAnnoyancesBlockingEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).c4(oA1);
        return;
    }

    /** Hb(LV/c;)V */
    public static void Hb(Object self, Object filteringSettingsImpExData) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getStealthModeEnabled();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getStealthModeEnabled();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setStealthModeEnabled(i0);
                case 3:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getSelfDestructingFirstPartyCookie();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSelfDestructingFirstPartyCookie();
                    if (i1 == i0) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setSelfDestructingFirstPartyCookie(i0);
                case 6:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getFirstPartyCookieValue();
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getFirstPartyCookieValue();
                    if (i1 == i0) { block = 9; continue; }
                case 8:
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).b7(o0);
                case 9:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getSelfDestructingThirdPartyCookie();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSelfDestructingThirdPartyCookie();
                    if (i1 == i0) { block = 12; continue; }
                case 11:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setSelfDestructingThirdPartyCookie(i0);
                case 12:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getThirdPartyCookieValue();
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getThirdPartyCookieValue();
                    if (i1 == i0) { block = 15; continue; }
                case 14:
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).c5(o0);
                case 15:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getHideUserAgent();
                    if (o0 == null) { block = 18; continue; }
                case 16:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideUserAgent();
                    if (i1 == i0) { block = 18; continue; }
                case 17:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setHideUserAgent(i0);
                case 18:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getCustomUserAgent();
                    if (o0 == null) { block = 21; continue; }
                case 19:
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getCustomUserAgent();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 21; continue; }
                case 20:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).b4(o0);
                case 21:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getHideIpAddress();
                    if (o0 == null) { block = 24; continue; }
                case 22:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideIpAddress();
                    if (i1 == i0) { block = 24; continue; }
                case 23:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setHideIpAddress(i0);
                case 24:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getCustomIpAddress();
                    if (o0 == null) { block = 27; continue; }
                case 25:
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getCustomIpAddress();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 27; continue; }
                case 26:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).x5(o0);
                case 27:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getHideRefererFromThirdParties();
                    if (o0 == null) { block = 30; continue; }
                case 28:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideRefererFromThirdParties();
                    if (i1 == i0) { block = 30; continue; }
                case 29:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setHideRefererFromThirdParties(i0);
                case 30:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getCustomReferer();
                    if (o0 == null) { block = 33; continue; }
                case 31:
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getCustomReferer();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 33; continue; }
                case 32:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Ic(o0);
                case 33:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getBlockLocation();
                    if (o0 == null) { block = 36; continue; }
                case 34:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBlockLocation();
                    if (i1 == i0) { block = 36; continue; }
                case 35:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setBlockLocation(i0);
                case 36:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getBlockPushApi();
                    if (o0 == null) { block = 39; continue; }
                case 37:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBlockPushApi();
                    if (i1 == i0) { block = 39; continue; }
                case 38:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setBlockPushApi(i0);
                case 39:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getBlockWebRtc();
                    if (o0 == null) { block = 42; continue; }
                case 40:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBlockWebRtc();
                    if (i1 == i0) { block = 42; continue; }
                case 41:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setBlockWebRtc(i0);
                case 42:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getDisableThirdPartyRequestsAuthorization();
                    if (o0 == null) { block = 45; continue; }
                case 43:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisableThirdPartyRequestsAuthorization();
                    if (i1 == i0) { block = 45; continue; }
                case 44:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setDisableThirdPartyRequestsAuthorization(i0);
                case 45:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getDisableCacheForThirdPartyRequests();
                    if (o0 == null) { block = 48; continue; }
                case 46:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisableCacheForThirdPartyRequests();
                    if (i1 == i0) { block = 48; continue; }
                case 47:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setDisableCacheForThirdPartyRequests(i0);
                case 48:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getRemoveXClientDataHeader();
                    if (o0 == null) { block = 51; continue; }
                case 49:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getRemoveXClientDataHeader();
                    if (i1 == i0) { block = 51; continue; }
                case 50:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setRemoveXClientDataHeader(i0);
                case 51:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getProtectFromDpi();
                    if (o0 == null) { block = 54; continue; }
                case 52:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getProtectFromDpi();
                    if (i1 == i0) { block = 54; continue; }
                case 53:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setProtectFromDpi(i0);
                case 54:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getSendDoNotTrackSignals();
                    if (o0 == null) { block = 57; continue; }
                case 55:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSendDoNotTrackSignals();
                    if (i1 == i0) { block = 57; continue; }
                case 56:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setSendDoNotTrackSignals(i0);
                case 57:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getHideSearchQuery();
                    if (o0 == null) { block = 60; continue; }
                case 58:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideSearchQuery();
                    if (i1 == i0) { block = 60; continue; }
                case 59:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setHideSearchQuery(i0);
                case 60:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getClientHelloSplitFragmentEnabled();
                    if (o0 == null) { block = 63; continue; }
                case 61:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getClientHelloSplitFragmentEnabled();
                    if (i1 == i0) { block = 63; continue; }
                case 62:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setClientHelloSplitFragmentEnabled(i0);
                case 63:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getClientHelloSplitFragmentSize();
                    if (o0 == null) { block = 66; continue; }
                case 64:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getClientHelloSplitFragmentSize();
                    if (i1 == i0) { block = 66; continue; }
                case 65:
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).i8(o0);
                case 66:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getClientHelloSplitStrategy();
                    if (o0 == null) { block = 69; continue; }
                case 67:
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getClientHelloSplitStrategy();
                    if (o1 == o0) { block = 69; continue; }
                case 68:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Da(o0);
                case 69:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getSplitDelayMs();
                    if (o0 == null) { block = 72; continue; }
                case 70:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSplitDelayMs();
                    if (i1 == i0) { block = 72; continue; }
                case 71:
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Qa(o0);
                case 72:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getHttpSplitFragmentEnabled();
                    if (o0 == null) { block = 75; continue; }
                case 73:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHttpSplitFragmentEnabled();
                    if (i1 == i0) { block = 75; continue; }
                case 74:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setHttpSplitFragmentEnabled(i0);
                case 75:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getHttpSplitFragmentSize();
                    if (o0 == null) { block = 78; continue; }
                case 76:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHttpSplitFragmentSize();
                    if (i1 == i0) { block = 78; continue; }
                case 77:
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).qa(o0);
                case 78:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getHttpSpaceJuggling();
                    if (o0 == null) { block = 81; continue; }
                case 79:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHttpSpaceJuggling();
                    if (i1 == i0) { block = 81; continue; }
                case 80:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setHttpSpaceJuggling(i0);
                case 81:
                    filteringSettingsImpExData = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getIncreaseFirstPacketSize();
                    if (filteringSettingsImpExData == null) { block = 84; continue; }
                case 82:
                    iA1 = ((api.java.lang.Boolean) filteringSettingsImpExData).booleanValue();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getIncreaseFirstPacketSize();
                    if (i0 == iA1) { block = 84; continue; }
                case 83:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setIncreaseFirstPacketSize(iA1);
                case 84:
                    return;
            }
        }
    }

    /** Hc(J)V */
    public static void setBrowsingSecurityRecommendedUpdateTime(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Long.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).I3(oA1);
        return;
    }

    /** I2()Z */
    public static int getStealthModeEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).I2();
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

    /** I8(Lcom/adguard/android/model/filter/FilterGroup;)Le7/n; */
    public static Object I8(Object self, Object group) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "group";
                    api.kotlin.jvm.internal.Intrinsics.g(group, o0);
                    group = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).X5(group);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) group).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.p1.FilterWithMeta.class);
                    o3 = ((api.p1.FilterWithMeta) o3).c();
                    i3 = ((api.p1.FilterMeta) o3).a();
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 1; continue;
                case 4:
                    i0 = ((api.java.util.List) o0).size();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    iA1 = ((api.java.util.List) group).size();
                    group = api.java.lang.Integer.valueOf(iA1);
                    o1 = api.e7.Tuples$n.$allocate();
                    ((api.e7.Tuples$n) o1).$init(o0, group);
                    return o1;
            }
        }
    }

    /** Ib(LV/c;)V */
    public static void Ib(Object self, Object filteringSettingsImpExData) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getUserFiltersEnabled();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getUserFiltersEnabled();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setUserFiltersEnabled(i0);
                case 3:
                    o0 = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getAllUserRules();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllUserRules();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setAllUserRules(o0);
                case 6:
                    filteringSettingsImpExData = ((api.V.FilteringSettingsImpExData) filteringSettingsImpExData).getDisabledUserRules();
                    if (filteringSettingsImpExData == null) { block = 9; continue; }
                case 7:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisabledUserRules();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, filteringSettingsImpExData);
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setDisabledUserRules(filteringSettingsImpExData);
                case 9:
                    return;
            }
        }
    }

    /** Ic(Ljava/lang/String;)V */
    public static void Ic(Object self, Object value) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    if (value != null) { block = 2; continue; }
                case 1:
                    value = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    value = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) value).A();
                case 2:
                    ((api.E1.FilteringSettingsStorage) o0).a3(value);
                    return;
            }
        }
    }

    /** J5()Lcom/adguard/android/management/filtering/StealthModeLevel; */
    public static Object getStealthModeLevel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Kb();
        return o0;
    }

    /** Jb()Ljava/util/List; */
    public static Object Jb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmCrud;
                    o0 = ((api.E.FlmFilterCrudDelegate) o0).m();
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
                    o0 = api.E.FlmModelMapper.n(o1);
                    return o0;
            }
        }
    }

    /** Jc(Ljava/util/List;)V */
    public static void setDisabledUserRules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
        ((api.E1.FiltersStorage) o0).g(arg1);
        return;
    }

    /** Kb()Lcom/adguard/android/management/filtering/StealthModeLevel; */
    public static Object Kb(Object self) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.management.filtering.StealthModeLevel.values();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 45; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSelfDestructingFirstPartyCookie();
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).vc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 3:
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getFirstPartyCookieValue();
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).jc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 4:
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSelfDestructingThirdPartyCookie();
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).wc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 5:
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getThirdPartyCookieValue();
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).zc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 6:
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideUserAgent();
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).nc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 7:
                    o5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getCustomUserAgent();
                    o6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).cc(o4);
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 == 0) { block = 44; continue; }
                case 8:
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideIpAddress();
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).kc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 9:
                    o5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getCustomIpAddress();
                    o6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).ac(o4);
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 == 0) { block = 44; continue; }
                case 10:
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideRefererFromThirdParties();
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).lc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 11:
                    o5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getCustomReferer();
                    o6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).bc(o4);
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 == 0) { block = 44; continue; }
                case 12:
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBlockLocation();
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Ub(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 13:
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBlockPushApi();
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Vb(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 14:
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBlockWebRtc();
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Wb(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 15:
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisableThirdPartyRequestsAuthorization();
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).ec(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 16:
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisableCacheForThirdPartyRequests();
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).dc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 17:
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getRemoveXClientDataHeader();
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).uc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 18:
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getProtectFromDpi();
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).tc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 19:
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getClientHelloSplitFragmentEnabled();
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Xb(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 20:
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getClientHelloSplitFragmentSize();
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Yb(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 21:
                    o5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getClientHelloSplitStrategy();
                    o6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Zb(o4);
                    if (o5 != o6) { block = 44; continue; }
                case 22:
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHttpSplitFragmentEnabled();
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).pc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 23:
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHttpSplitFragmentSize();
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).qc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 24:
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSplitDelayMs();
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).yc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 25:
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHttpSpaceJuggling();
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).oc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 26:
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getIncreaseFirstPacketSize();
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).rc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 27:
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSendDoNotTrackSignals();
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).xc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 28:
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideSearchQuery();
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).mc(o4);
                    if (i5 != i6) { block = 44; continue; }
                case 29:
                    i5 = 17;
                    o5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).L3(i5);
                    i6 = 1;
                    if (o5 == null) { block = 36; continue; }
                case 30:
                    o5 = ((api.p1.FilterWithMeta) o5).c();
                    if (o5 == null) { block = 36; continue; }
                case 31:
                    i5 = ((api.p1.FilterMeta) o5).a();
                    i7 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Bc(o4);
                    if (i7 != i5) { block = 33; continue; }
                case 32:
                    i5 = i6;
                    block = 34; continue;
                case 33:
                    i5 = i2;
                case 34:
                    if (i5 != 0) { block = 36; continue; }
                case 35:
                    block = 44; continue;
                case 36:
                    i5 = 3;
                    o5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).L3(i5);
                    if (o5 == null) { block = 43; continue; }
                case 37:
                    o5 = ((api.p1.FilterWithMeta) o5).c();
                    if (o5 == null) { block = 43; continue; }
                case 38:
                    i5 = ((api.p1.FilterMeta) o5).a();
                    i7 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Ac(o4);
                    if (i7 != i5) { block = 40; continue; }
                case 39:
                    block = 41; continue;
                case 40:
                    i6 = i2;
                case 41:
                    if (i6 != 0) { block = 43; continue; }
                case 42:
                    block = 44; continue;
                case 43:
                    return o4;
                case 44:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 45:
                    o0 = api.com.adguard.android.management.filtering.StealthModeLevel.Custom;
                    return o0;
            }
        }
    }

    /** Kc(Ljava/util/List;)Ljava/util/List; */
    public static Object Kc(Object self, Object filtersWithMeta) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        i0 = 3;
        o0 = new api.kotlin.jvm.functions.Function1[i0];
        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$C.e;
        i2 = 0;
        o2 = null;
        ((Object[]) o0)[i2] = o1;
        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$D.e;
        i2 = 1;
        ((Object[]) o0)[i2] = o1;
        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$E.e;
        i2 = 2;
        ((Object[]) o0)[i2] = o1;
        o0 = api.i7.a.b(o0);
        filtersWithMeta = api.f7.q.S0(filtersWithMeta, o0);
        return filtersWithMeta;
    }

    /** L3(I)Lp1/d; */
    public static Object L3(Object self, int id) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Jb();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.p1.FilterWithMeta.class);
                    i2 = ((api.p1.FilterWithMeta) o2).b();
                    if (i2 != id) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.p1.FilterWithMeta.class);
                    return o1;
            }
        }
    }

    /** L8(Ljava/lang/String;)LD1/g; */
    public static Object L8(Object self, Object packageName) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.g(packageName, o0);
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).permissionsProvider;
        o1 = api.F.PermissionsProvider$e.TrafficFiltering;
        packageName = ((api.F.PermissionsProvider) o0).m(o1, packageName);
        return packageName;
    }

    /** L9(Ljava/util/List;)V */
    public static void L9(Object self, Object filterIds) throws Throwable {
        Object o0 = null;
        o0 = "filterIds";
        api.kotlin.jvm.internal.Intrinsics.g(filterIds, o0);
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAnnoyanceFilterIdsWithConsentReceived();
        o0 = api.f7.q.c1(o0);
        ((api.java.util.Set) o0).addAll(filterIds);
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setAnnoyanceFilterIdsWithConsentReceived(o0);
        return;
    }

    /** Lb()Lcom/adguard/android/management/filtering/a$c$a; */
    public static Object Lb(Object self) throws Throwable {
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
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o2).H();
                    ((api.com.adguard.android.management.filtering.FilteringManager$c$a) o0).$init(i1, o2);
                case 3:
                    return o0;
            }
        }
    }

    /** Lc(Lcom/adguard/corelibs/CoreLibs$UpdateResult;Ljava/lang/Exception;)Lcom/adguard/android/management/filtering/a$e; */
    public static Object Lc(Object self, Object arg1, Object arg2) throws Throwable {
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

    /** Mb()Lcom/adguard/android/management/filtering/a$c$b; */
    public static Object Mb(Object self) throws Throwable {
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
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o2).A();
                    ((api.com.adguard.android.management.filtering.FilteringManager$c$b) o0).$init(i1, o2);
                case 3:
                    return o0;
            }
        }
    }

    /** N8(Z)V */
    public static void setRemoveXClientDataHeader(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).a4(oA1);
        return;
    }

    /** Nb()Lcom/adguard/android/management/filtering/a$c$c; */
    public static Object Nb(Object self) throws Throwable {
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
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o2).B();
                    ((api.com.adguard.android.management.filtering.FilteringManager$c$c) o0).$init(i1, o2);
                case 3:
                    return o0;
            }
        }
    }

    /** O0()Z */
    public static int getSelfDestructingFirstPartyCookie(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).O0();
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

    /** O5(IZ)Lm3/s; */
    public static Object O5(Object self, int uid, int filterTraffic) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).singleThreadForPermissions;
        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$A.$allocate();
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$A) o1).$init(self, uid, filterTraffic);
        oA1 = api.m3.WorkExecutor$Q.a(o0, o1);
        return oA1;
    }

    /** O8()V */
    public static void O8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
                        i1 = 0;
                        o1 = null;
                        ((api.E1.FiltersStorage) o0).f(o1);
                        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
                        ((api.E1.FiltersStorage) o0).g(o1);
                        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
                        ((api.E1.FiltersStorage) o0).h(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** Ob()Lcom/adguard/android/management/filtering/a$c$d; */
    public static Object Ob(Object self) throws Throwable {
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
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o2).G();
                    ((api.com.adguard.android.management.filtering.FilteringManager$c$d) o0).$init(i1, i2);
                case 3:
                    return o0;
            }
        }
    }

    /** P8(Z)V */
    public static void setWriteHar(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).Y3(oA1);
        return;
    }

    /** Pb()LV/c; */
    public static Object Pb(Object self) throws Throwable {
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
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).C1();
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
                    o38 = bridge.Runtime.cast(o38, api.F.FilteringPermissionsBundle.class);
                    o40 = o3;
                    o3 = ((api.z1.PersistentFilteringPermissionsBundle) o38).getPackageNames();
                    o41 = o14;
                    o14 = api.java.util.ArrayList.$allocate();
                    i15 = api.f7.q.x(o3, i15);
                    ((api.java.util.ArrayList) o14).$init(i15);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 3:
                    i15 = ((api.java.util.Iterator) o3).hasNext();
                    if (i15 == 0) { block = 5; continue; }
                case 4:
                    o15 = ((api.java.util.Iterator) o3).next();
                    o15 = bridge.Runtime.cast(o15, api.java.lang.String.class);
                    o42 = o3;
                    o3 = ((api.z1.PersistentFilteringPermissionsBundle) o38).getBlockAds();
                    o3 = api.e7.Tuples$t.a(o15, o3);
                    ((api.java.util.Collection) o14).add(o3);
                    o3 = o42;
                    block = 3; continue;
                case 5:
                    api.f7.q.C(o4, o14);
                    o15 = o39;
                    o3 = o40;
                    o14 = o41;
                    block = 1; continue;
                case 6:
                    o41 = o14;
                    o38 = api.f7.L.s(o4);
                    o2 = ((api.java.util.Map) o2).values();
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 7:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 12; continue; }
                case 8:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.F.FilteringPermissionsBundle.class);
                    o14 = ((api.z1.PersistentFilteringPermissionsBundle) o4).getPackageNames();
                    o40 = o2;
                    o2 = api.java.util.ArrayList.$allocate();
                    o42 = o13;
                    i13 = api.f7.q.x(o14, i15);
                    ((api.java.util.ArrayList) o2).$init(i13);
                    o13 = ((api.java.lang.Iterable) o14).iterator();
                case 9:
                    i14 = ((api.java.util.Iterator) o13).hasNext();
                    if (i14 == 0) { block = 11; continue; }
                case 10:
                    o14 = ((api.java.util.Iterator) o13).next();
                    o14 = bridge.Runtime.cast(o14, api.java.lang.String.class);
                    o15 = ((api.z1.PersistentFilteringPermissionsBundle) o4).getFilterTraffic();
                    o14 = api.e7.Tuples$t.a(o14, o15);
                    ((api.java.util.Collection) o2).add(o14);
                    i15 = 10;
                    block = 9; continue;
                case 11:
                    api.f7.q.C(o3, o2);
                    o2 = o40;
                    o13 = o42;
                    i15 = 10;
                    block = 7; continue;
                case 12:
                    o42 = o13;
                    o2 = api.f7.L.s(o3);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getUserFiltersEnabled();
                    o40 = api.java.lang.Boolean.valueOf(i3);
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllUserRules();
                    o44 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisabledUserRules();
                    i4 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllowListEnabled();
                    o45 = api.java.lang.Boolean.valueOf(i4);
                    o46 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllowListRules();
                    o48 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisabledAllowListRules();
                    o4 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Jb();
                    o15 = api.java.util.ArrayList.$allocate();
                    i13 = 10;
                    i13 = api.f7.q.x(o4, i13);
                    ((api.java.util.ArrayList) o15).$init(i13);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 13:
                    i13 = ((api.java.util.Iterator) o4).hasNext();
                    if (i13 == 0) { block = 15; continue; }
                case 14:
                    o13 = ((api.java.util.Iterator) o4).next();
                    o13 = bridge.Runtime.cast(o13, api.p1.FilterWithMeta.class);
                    o14 = api.java.io.File.$allocate();
                    o43 = o4;
                    i4 = ((api.p1.FilterWithMeta) o13).b();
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
                    i4 = ((api.p1.FilterWithMeta) o13).b();
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    ((api.E.FlmFilterCrudDelegate) o3).u(i4, o2);
                    o2 = api.e7.Tuples$t.a(o13, o2);
                    ((api.java.util.Collection) o15).add(o2);
                    o4 = o43;
                    o3 = o49;
                    o2 = o50;
                    block = 13; continue;
                case 15:
                    o50 = o2;
                    o49 = o3;
                    o1 = api.com.adguard.android.model.filter.FilterGroup.Annoyances;
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) o0).X5(o1);
                    o2 = api.com.adguard.android.model.filter.FilterGroup.Social;
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) o0).X5(o2);
                    o47 = api.f7.q.H0(o1, o2);
                    o1 = api.V.FilteringSettingsImpExData.$allocate();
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
                    ((api.V.FilteringSettingsImpExData) o4).$init(o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29, o30, o31, o32, o33, o34, o35, o36, o37, o38, o39, o40, o41, o42, o43, o44, o45, o46, o47);
                    return o1;
            }
        }
    }

    /** Q0()I */
    public static int getHttpSplitFragmentSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).Q0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).O();
                case 3:
                    return i0;
            }
        }
    }

    /** Q3(Z)V */
    public static void setBlockWebRtc(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).M3(oA1);
        return;
    }

    /** Q4(Lcom/adguard/android/model/filter/FilterGroup;)V */
    public static void Q4(Object self, Object group) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "group";
                    api.kotlin.jvm.internal.Intrinsics.g(group, o0);
                    o0 = api.D.FilteringDefaults.a;
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).context;
                    o0 = ((api.D.FilteringDefaults) o0).a(o1);
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Jb();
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
                    o4 = ((api.p1.FilterWithMeta) o4).a();
                    o4 = ((api.p1.Filter) o4).getGroup();
                    if (o4 != group) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 4:
                    group = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) group).$init();
                    o1 = ((api.java.lang.Iterable) o2).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.p1.FilterWithMeta.class);
                    o5 = ((api.p1.FilterWithMeta) o4).a();
                    i5 = ((api.p1.Filter) o5).getRecommended();
                    if (i5 == 0) { block = 5; continue; }
                case 7:
                    o4 = ((api.p1.FilterWithMeta) o4).a();
                    i4 = ((api.p1.Filter) o4).n(o0);
                    if (i4 == 0) { block = 5; continue; }
                case 8:
                    ((api.java.util.Collection) group).add(o3);
                    block = 5; continue;
                case 9:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i3 = api.f7.q.x(group, i1);
                    ((api.java.util.ArrayList) o0).$init(i3);
                    group = ((api.java.lang.Iterable) group).iterator();
                case 10:
                    i3 = ((api.java.util.Iterator) group).hasNext();
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    o3 = ((api.java.util.Iterator) group).next();
                    o3 = bridge.Runtime.cast(o3, api.p1.FilterWithMeta.class);
                    i3 = ((api.p1.FilterWithMeta) o3).b();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Collection) o0).add(o3);
                    block = 10; continue;
                case 12:
                    group = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) group).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 13:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    i4 = 1;
                    if (i3 == 0) { block = 16; continue; }
                case 14:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.p1.FilterWithMeta.class);
                    o6 = api.f7.q.d1(o0);
                    i5 = ((api.p1.FilterWithMeta) o5).b();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    i5 = ((api.java.util.Set) o6).contains(o5);
                    i4 = i4 ^ i5;
                    if (i4 == 0) { block = 13; continue; }
                case 15:
                    ((api.java.util.Collection) group).add(o3);
                    block = 13; continue;
                case 16:
                    o2 = api.java.util.ArrayList.$allocate();
                    i1 = api.f7.q.x(group, i1);
                    ((api.java.util.ArrayList) o2).$init(i1);
                    group = ((api.java.lang.Iterable) group).iterator();
                case 17:
                    i1 = ((api.java.util.Iterator) group).hasNext();
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    o1 = ((api.java.util.Iterator) group).next();
                    o1 = bridge.Runtime.cast(o1, api.p1.FilterWithMeta.class);
                    i1 = ((api.p1.FilterWithMeta) o1).b();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.Collection) o2).add(o1);
                    block = 17; continue;
                case 19:
                    iA1 = ((api.java.util.Collection) o0).isEmpty();
                    iA1 = iA1 ^ i4;
                    if (iA1 == 0) { block = 21; continue; }
                case 20:
                    group = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmCrud;
                    ((api.E.FlmFilterCrudDelegate) group).d(o0, i4);
                case 21:
                    iA1 = ((api.java.util.Collection) o2).isEmpty();
                    iA1 = iA1 ^ i4;
                    if (iA1 == 0) { block = 23; continue; }
                case 22:
                    group = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmCrud;
                    i0 = 0;
                    o0 = null;
                    ((api.E.FlmFilterCrudDelegate) group).d(o2, i0);
                case 23:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Cc();
                    return;
            }
        }
    }

    /** Q5(Z)V */
    public static void setHttpSplitFragmentEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).N3(oA1);
        return;
    }

    /** Q6(I)Lm3/s; */
    public static Object Q6(Object self, int uid) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).singleThreadForPermissions;
        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$v.$allocate();
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$v) o1).$init(self, uid);
        oA1 = api.m3.WorkExecutor$Q.a(o0, o1);
        return oA1;
    }

    /** Qa(Ljava/lang/Integer;)V */
    public static void Qa(Object self, Object value) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    if (value != null) { block = 2; continue; }
                case 1:
                    value = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) value).W();
                    value = api.java.lang.Integer.valueOf(iA1);
                case 2:
                    ((api.E1.FilteringSettingsStorage) o0).O3(value);
                    return;
            }
        }
    }

    /** Qb()Lcom/adguard/android/management/filtering/a$c$e; */
    public static Object Qb(Object self) throws Throwable {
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
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o1).b0();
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
                    i11 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o1).y();
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o12 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o1).z();
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i13 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o1).O();
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i14 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o1).M();
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i15 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o1).P();
                    o9 = o0;
                    ((api.com.adguard.android.management.filtering.FilteringManager$c$e) o9).$init(i10, i11, o12, i13, i14, i15);
                case 13:
                    return o0;
            }
        }
    }

    /** R1(Ljava/lang/String;)V */
    public static void setDisabledAllowListRules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
        ((api.E1.FiltersStorage) o0).R1(arg1);
        return;
    }

    /** R9()V */
    public static void R9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.FilteringSettingsStorage) o0).i4(o1);
        return;
    }

    /** Rb()Lcom/adguard/android/management/filtering/a$c$g; */
    public static Object Rb(Object self) throws Throwable {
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
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o2).Y();
                    ((api.com.adguard.android.management.filtering.FilteringManager$c$g) o0).$init(i1, i2);
                case 3:
                    return o0;
            }
        }
    }

    /** S0()Z */
    public static int getHttpSplitFragmentEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).S0();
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

    /** Sa(Ljava/lang/String;)LD1/g; */
    public static Object Sa(Object self, Object packageName) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.g(packageName, o0);
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).permissionsProvider;
        o1 = api.F.PermissionsProvider$e.AdBlocking;
        packageName = ((api.F.PermissionsProvider) o0).m(o1, packageName);
        return packageName;
    }

    /** Sb()Lcom/adguard/android/management/filtering/b$c; */
    public static Object getAssistant(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).assistant;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.management.filtering.FilteringManagerImpl$c.class);
        return o0;
    }

    /** T0()Z */
    public static int getLanguageSpecificAdBlockingEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).T0();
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

    /** Tb(Ljava/util/List;)Ljava/util/Map; */
    public static Object Tb(Object self, Object eligibleFilters) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i2 = api.f7.q.x(eligibleFilters, i1);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    o2 = ((api.java.lang.Iterable) eligibleFilters).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.p1.FilterWithMeta.class);
                    i3 = ((api.p1.FilterWithMeta) o3).b();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Collection) o0).add(o3);
                    block = 1; continue;
                case 3:
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmCrud;
                    o0 = ((api.E.FlmFilterCrudDelegate) o2).g(o0);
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
                    o0 = api.f7.q.m();
                case 8:
                    i5 = api.f7.q.x(o0, i1);
                    i5 = api.f7.L.d(i5);
                    i6 = 16;
                    i5 = api.z7.l.c(i5, i6);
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
                    o5 = api.e7.Tuples$t.a(o8, o5);
                    o8 = ((api.e7.Tuples$n) o5).c();
                    o5 = ((api.e7.Tuples$n) o5).d();
                    ((api.java.util.Map) o7).put(o8, o5);
                    block = 9; continue;
                case 11:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o5 = api.java.util.LinkedHashMap.$allocate();
                    i1 = api.f7.q.x(eligibleFilters, i1);
                    i1 = api.f7.L.d(i1);
                    i1 = api.z7.l.c(i1, i6);
                    ((api.java.util.LinkedHashMap) o5).$init(i1);
                    eligibleFilters = ((api.java.lang.Iterable) eligibleFilters).iterator();
                case 12:
                    i1 = ((api.java.util.Iterator) eligibleFilters).hasNext();
                    if (i1 == 0) { block = 16; continue; }
                case 13:
                    o1 = ((api.java.util.Iterator) eligibleFilters).next();
                    o6 = o1;
                    o6 = bridge.Runtime.cast(o6, api.p1.FilterWithMeta.class);
                    i6 = ((api.p1.FilterWithMeta) o6).b();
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
                    o6 = bridge.Runtime.cast(o6, api.p1.FilterWithMeta.class);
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
                    o9 = api.com.adguard.android.management.filtering.FilteringManagerImpl$n.$allocate();
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl$n) o9).$init(o6);
                    ((api.C3.Logger) o8).k(o9);
                    i6 = ((api.p1.FilterWithMeta) o6).b();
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
                    o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$g.c;
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).ic();
                    ((api.java.util.Map) eligibleFilters).put(o1, o2);
                case 27:
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllowListEnabled();
                    if (i1 == 0) { block = 29; continue; }
                case 28:
                    o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$b.c;
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).hc();
                    ((api.java.util.Map) eligibleFilters).put(o1, o2);
                case 29:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    i1 = i1 ^ i3;
                    if (i1 == 0) { block = 31; continue; }
                case 30:
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).threading;
                    o1 = ((api.m3.Threading) o1).getBackground();
                    o2 = api.com.adguard.android.management.filtering.FilteringManagerImpl$m.$allocate();
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl$m) o2).$init(o0, self, i4);
                    ((api.m3.WorkExecutor$P) o1).d(o2);
                case 31:
                    return eligibleFilters;
            }
        }
    }

    /** Ub(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int Ub(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBlockLocation();
        iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).a(stealthModeLevel, i1);
        return iA1;
    }

    /** V2()Z */
    public static int getHideUserAgent(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).V2();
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

    /** V3()V */
    public static void V3(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Jb();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.p1.FilterWithMeta.class);
                    o3 = ((api.p1.FilterWithMeta) o3).a();
                    o3 = ((api.p1.Filter) o3).getGroup();
                    o4 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    if (o3 != o4) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o1, i2);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.p1.FilterWithMeta.class);
                    i2 = ((api.p1.FilterWithMeta) o2).b();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 5; continue;
                case 7:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmCrud;
                    ((api.E.FlmFilterCrudDelegate) o1).a(o0);
                case 9:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Cc();
                    return;
            }
        }
    }

    /** Vb(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int Vb(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBlockPushApi();
        iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).b(stealthModeLevel, i1);
        return iA1;
    }

    /** W5(Z)V */
    public static void setBlockPushApi(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).H3(oA1);
        return;
    }

    /** Wb(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int Wb(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBlockWebRtc();
        iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).c(stealthModeLevel, i1);
        return iA1;
    }

    /** X0()I */
    public static int getFirstPartyCookieValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).X0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).G();
                case 3:
                    return i0;
            }
        }
    }

    /** X4()Lm3/s; */
    public static Object X4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).singleThreadForPermissions;
        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$x.$allocate();
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$x) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        return o0;
    }

    /** X5(Lcom/adguard/android/model/filter/FilterGroup;)Ljava/util/List; */
    public static Object X5(Object self, Object group) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "group";
                    api.kotlin.jvm.internal.Intrinsics.g(group, o0);
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Jb();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.p1.FilterWithMeta.class);
                    o3 = ((api.p1.FilterWithMeta) o3).a();
                    o3 = ((api.p1.Filter) o3).getGroup();
                    if (o3 != group) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    group = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Kc(o1);
                    return group;
            }
        }
    }

    /** Xb(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int Xb(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getClientHelloSplitFragmentEnabled();
        iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).d(stealthModeLevel, i1);
        return iA1;
    }

    /** Y9(Lp1/d;Z)V */
    public static void Y9(Object self, Object filterWithMeta, int enabled) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filterWithMeta";
                    api.kotlin.jvm.internal.Intrinsics.g(filterWithMeta, o0);
                    o0 = ((api.p1.FilterWithMeta) filterWithMeta).c();
                    i0 = ((api.p1.FilterMeta) o0).a();
                    if (i0 != enabled) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmCrud;
                    iA1 = ((api.p1.FilterWithMeta) filterWithMeta).b();
                    filterWithMeta = api.java.lang.Integer.valueOf(iA1);
                    filterWithMeta = api.f7.q.e(filterWithMeta);
                    ((api.E.FlmFilterCrudDelegate) o0).d(filterWithMeta, enabled);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Cc();
                    return;
            }
        }
    }

    /** Yb(Lcom/adguard/android/management/filtering/StealthModeLevel;)I */
    public static int Yb(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getClientHelloSplitFragmentSize();
        iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).e(stealthModeLevel, i1);
        return iA1;
    }

    /** Z2()J */
    public static long getBrowsingSecurityRecommendedUpdateTime(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).Z2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    l0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).w();
                case 3:
                    return l0;
            }
        }
    }

    /** Zb(Lcom/adguard/android/management/filtering/StealthModeLevel;)Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy; */
    public static Object Zb(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getClientHelloSplitStrategy();
        stealthModeLevel = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).f(stealthModeLevel, o1);
        return stealthModeLevel;
    }

    /** a()Ljava/util/List; */
    public static Object getAllUserRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
                    o0 = ((api.E1.FiltersStorage) o0).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).n();
                case 2:
                    return o0;
            }
        }
    }

    /** a3(Ljava/lang/String;)V */
    public static void setCustomReferer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        ((api.E1.FilteringSettingsStorage) o0).a3(arg1);
        return;
    }

    /** a9(Z)Lcom/adguard/android/management/filtering/a$c; */
    public static Object a9(Object self, int fullFunctionalityAvailable) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).b(fullFunctionalityAvailable);
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Ec(oA1);
        return oA1;
    }

    /** ac(Lcom/adguard/android/management/filtering/StealthModeLevel;)Ljava/lang/String; */
    public static Object ac(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getCustomIpAddress();
        stealthModeLevel = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).g(stealthModeLevel, o1);
        return stealthModeLevel;
    }

    /** b(Z)Lcom/adguard/android/management/filtering/a$c; */
    public static Object b(Object self, int fullFunctionalityAvailable) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o26 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0, i11 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i27 = 0, i28 = 0, i29 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).gc(fullFunctionalityAvailable);
                    o2 = api.f7.q.d1(o0);
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getUserFiltersEnabled();
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).ic();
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
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).hc();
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
                    o15 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Ob();
                    o16 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Rb();
                    o17 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Nb();
                    o18 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Lb();
                    o19 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Mb();
                    i20 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBlockLocation();
                    i21 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBlockPushApi();
                    i22 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBlockWebRtc();
                    i23 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisableThirdPartyRequestsAuthorization();
                    i24 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisableCacheForThirdPartyRequests();
                    i25 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getRemoveXClientDataHeader();
                    o26 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Qb();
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
    public static int getClientHelloSplitFragmentEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).b0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).x();
                case 3:
                    return i0;
            }
        }
    }

    /** b1(Ljava/util/List;Ljava/util/List;)V */
    public static void b1(Object self, Object rules, Object disabledRules) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "rules";
                        api.kotlin.jvm.internal.Intrinsics.g(rules, o0);
                        o0 = "disabledRules";
                        api.kotlin.jvm.internal.Intrinsics.g(disabledRules, o0);
                        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setAllUserRules(rules);
                        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setDisabledUserRules(disabledRules);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    rules = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) rules;
            }
        }
    }

    /** b4(Ljava/lang/String;)V */
    public static void b4(Object self, Object value) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    if (value != null) { block = 2; continue; }
                case 1:
                    value = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    value = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) value).B();
                case 2:
                    ((api.E1.FilteringSettingsStorage) o0).K3(value);
                    return;
            }
        }
    }

    /** b7(Ljava/lang/Integer;)V */
    public static void b7(Object self, Object value) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    if (value != null) { block = 2; continue; }
                case 1:
                    value = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) value).G();
                    value = api.java.lang.Integer.valueOf(iA1);
                case 2:
                    ((api.E1.FilteringSettingsStorage) o0).X3(value);
                    return;
            }
        }
    }

    /** ba(Z)V */
    public static void setHideUserAgent(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).W3(oA1);
        return;
    }

    /** bb()Ljava/util/List; */
    public static Object getFilterTrafficDefaultExclusions(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).permissionsProvider;
                    o0 = ((api.F.PermissionsProvider) o0).getFilterTrafficDefaultExclusions();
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

    /** bc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Ljava/lang/String; */
    public static Object bc(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getCustomReferer();
        stealthModeLevel = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).h(stealthModeLevel, o1);
        return stealthModeLevel;
    }

    /** c()Ljava/util/List; */
    public static Object getDisabledUserRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
                    o0 = ((api.E1.FiltersStorage) o0).c();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).F();
                case 2:
                    return o0;
            }
        }
    }

    /** c4(Lp1/d;ILjava/lang/String;)Lp1/d; */
    public static Object c4(Object self, Object filterWithMeta, int position, Object filterBody) throws Throwable {
        Object o0 = null, o1 = null, o6 = null, o7 = null, o8 = null, o9 = null, oA2 = null;
        int i4 = 0, i5 = 0, i6 = 0, i9 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = "filterWithMeta";
                    api.kotlin.jvm.internal.Intrinsics.g(filterWithMeta, oA2);
                    oA2 = "filterBody";
                    api.kotlin.jvm.internal.Intrinsics.g(filterBody, oA2);
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmCrud;
                    oA2 = ((api.p1.FilterWithMeta) filterWithMeta).a();
                    oA2 = ((api.p1.Filter) oA2).getSubscriptionUrl();
                    if (oA2 != null) { block = 2; continue; }
                case 1:
                    oA2 = "";
                case 2:
                    o1 = oA2;
                    oA2 = ((api.p1.FilterWithMeta) filterWithMeta).a();
                    oA2 = ((api.p1.Filter) oA2).getLastTimeDownloaded();
                    if (oA2 == null) { block = 4; continue; }
                case 3:
                    l2 = ((api.java.util.Date) oA2).getTime();
                    position = 1000;
                    l4 = (long) position;
                    l2 = l2 / l4;
                    block = 5; continue;
                case 4:
                    l2 = 0L;
                case 5:
                    oA2 = ((api.p1.FilterWithMeta) filterWithMeta).c();
                    i4 = ((api.p1.FilterMeta) oA2).a();
                    oA2 = ((api.p1.FilterWithMeta) filterWithMeta).c();
                    i5 = ((api.p1.FilterMeta) oA2).c();
                    oA2 = ((api.p1.FilterWithMeta) filterWithMeta).a();
                    oA2 = ((api.p1.Filter) oA2).getName();
                    i6 = ((api.java.lang.CharSequence) oA2).length();
                    i9 = 0;
                    o9 = null;
                    if (i6 <= 0) { block = 7; continue; }
                case 6:
                    o7 = oA2;
                    block = 8; continue;
                case 7:
                    o7 = o9;
                case 8:
                    filterWithMeta = ((api.p1.FilterWithMeta) filterWithMeta).a();
                    filterWithMeta = ((api.p1.Filter) filterWithMeta).getDescription();
                    if (filterWithMeta == null) { block = 13; continue; }
                case 9:
                    position = ((api.java.lang.CharSequence) filterWithMeta).length();
                    if (position <= 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    filterWithMeta = o9;
                case 12:
                    o8 = filterWithMeta;
                    block = 14; continue;
                case 13:
                    o8 = o9;
                case 14:
                    o6 = filterBody;
                    filterWithMeta = ((api.E.FlmFilterCrudDelegate) o0).p(o1, l2, i4, i5, o6, o7, o8);
                    if (filterWithMeta != null) { block = 16; continue; }
                case 15:
                    return o9;
                case 16:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Cc();
                    filterWithMeta = api.E.FlmModelMapper.l(filterWithMeta);
                    return filterWithMeta;
            }
        }
    }

    /** c5(Ljava/lang/Integer;)V */
    public static void c5(Object self, Object value) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    if (value != null) { block = 2; continue; }
                case 1:
                    value = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) value).Y();
                    value = api.java.lang.Integer.valueOf(iA1);
                case 2:
                    ((api.E1.FilteringSettingsStorage) o0).h4(value);
                    return;
            }
        }
    }

    /** c6(Z)V */
    public static void setAdBlockingEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).L3(oA1);
        return;
    }

    /** c9(Z)V */
    public static void setProtectFromDpi(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).S3(oA1);
        return;
    }

    /** cc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Ljava/lang/String; */
    public static Object cc(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getCustomUserAgent();
        stealthModeLevel = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).i(stealthModeLevel, o1);
        return stealthModeLevel;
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
                    o0 = ((api.E1.FiltersStorage) o0).d();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).Z();
                case 3:
                    return i0;
            }
        }
    }

    /** d7(I)Lm3/s; */
    public static Object d7(Object self, int uid) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).singleThreadForPermissions;
        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$w.$allocate();
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$w) o1).$init(self, uid);
        oA1 = api.m3.WorkExecutor$Q.a(o0, o1);
        return oA1;
    }

    /** dc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int dc(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisableCacheForThirdPartyRequests();
        iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).j(stealthModeLevel, i1);
        return iA1;
    }

    /** e9(Z)V */
    public static void setLanguageSpecificAdBlockingEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).T3(oA1);
        return;
    }

    /** ec(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int ec(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisableThirdPartyRequestsAuthorization();
        iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).k(stealthModeLevel, i1);
        return iA1;
    }

    /** f5()V */
    public static void f5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.FilteringSettingsStorage) o0).V3(o1);
        ((api.E1.FilteringSettingsStorage) o0).o4(o1);
        ((api.E1.FilteringSettingsStorage) o0).X3(o1);
        ((api.E1.FilteringSettingsStorage) o0).P3(o1);
        ((api.E1.FilteringSettingsStorage) o0).h4(o1);
        ((api.E1.FilteringSettingsStorage) o0).W3(o1);
        ((api.E1.FilteringSettingsStorage) o0).K3(o1);
        ((api.E1.FilteringSettingsStorage) o0).d4(o1);
        ((api.E1.FilteringSettingsStorage) o0).e4(o1);
        ((api.E1.FilteringSettingsStorage) o0).k4(o1);
        ((api.E1.FilteringSettingsStorage) o0).a3(o1);
        ((api.E1.FilteringSettingsStorage) o0).n4(o1);
        ((api.E1.FilteringSettingsStorage) o0).H3(o1);
        ((api.E1.FilteringSettingsStorage) o0).M3(o1);
        ((api.E1.FilteringSettingsStorage) o0).j4(o1);
        ((api.E1.FilteringSettingsStorage) o0).l4(o1);
        ((api.E1.FilteringSettingsStorage) o0).a4(o1);
        ((api.E1.FilteringSettingsStorage) o0).g4(o1);
        ((api.E1.FilteringSettingsStorage) o0).U3(o1);
        ((api.E1.FilteringSettingsStorage) o0).S3(o1);
        ((api.E1.FilteringSettingsStorage) o0).R3(o1);
        ((api.E1.FilteringSettingsStorage) o0).J3(o1);
        ((api.E1.FilteringSettingsStorage) o0).b4(o1);
        ((api.E1.FilteringSettingsStorage) o0).N3(o1);
        ((api.E1.FilteringSettingsStorage) o0).Q3(o1);
        ((api.E1.FilteringSettingsStorage) o0).O3(o1);
        ((api.E1.FilteringSettingsStorage) o0).m4(o1);
        ((api.E1.FilteringSettingsStorage) o0).f4(o1);
        return;
    }

    /** f8()Z */
    public static int f8(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Jb();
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
                    o1 = bridge.Runtime.cast(o1, api.p1.FilterWithMeta.class);
                    o1 = ((api.p1.FilterWithMeta) o1).c();
                    i1 = ((api.p1.FilterMeta) o1).a();
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    i2 = 1;
                case 7:
                    return i2;
            }
        }
    }

    /** f9(Z)V */
    public static void setIncreaseFirstPacketSize(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).f4(oA1);
        return;
    }

    /** fc()Ljava/util/HashSet; */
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

    /** g1()Z */
    public static int getProtectFromDpi(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).g1();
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

    /** g3(Ljava/lang/String;)V */
    public static void g3(Object self, Object rule) throws Throwable {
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
                        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
                        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisabledUserRules();
                        o0 = api.f7.q.E0(o0, rule);
                        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setDisabledUserRules(o0);
                        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllUserRules();
                        rule = api.f7.q.E0(o0, rule);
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

    /** g7(Ljava/lang/String;)LD/a; */
    public static Object g7(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.g(url, o0);
                    o0 = api.com.adguard.android.management.filtering.FilteringManagerImpl.u;
                    o1 = "Request \'provide filter info sync\' received";
                    ((api.C3.Logger) o0).info(o1);
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmCrud;
                    o0 = ((api.E.FlmFilterCrudDelegate) o0).f(url);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = api.D.FilterInfo.$allocate();
                    o3 = ((api.com.adguard.flm.protobuf.FilterListMetadataWithBody) o0).getFilter_body();
                    ((api.D.FilterInfo) o2).$init(o1, o3, url);
                    url = ((api.com.adguard.flm.protobuf.FilterListMetadataWithBody) o0).getMetadata();
                    if (url == null) { block = 11; continue; }
                case 3:
                    o0 = ((api.com.adguard.flm.protobuf.FilterListMetadata) url).getTitle();
                    i0 = api.N8.o.y(o0);
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.adguard.flm.protobuf.FilterListMetadata) url).getTitle();
                    ((api.D.FilterInfo) o2).setTitle(o0);
                case 5:
                    o0 = ((api.com.adguard.flm.protobuf.FilterListMetadata) url).getDescription();
                    i0 = api.N8.o.y(o0);
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.adguard.flm.protobuf.FilterListMetadata) url).getDescription();
                    ((api.D.FilterInfo) o2).setDescription(o0);
                case 7:
                    o0 = ((api.com.adguard.flm.protobuf.FilterListMetadata) url).getHomepage();
                    i0 = api.N8.o.y(o0);
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.com.adguard.flm.protobuf.FilterListMetadata) url).getHomepage();
                    ((api.D.FilterInfo) o2).setHomepage(o0);
                case 9:
                    o0 = ((api.com.adguard.flm.protobuf.FilterListMetadata) url).getVersion();
                    i0 = api.N8.o.y(o0);
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    url = ((api.com.adguard.flm.protobuf.FilterListMetadata) url).getVersion();
                    ((api.D.FilterInfo) o2).setVersion(url);
                case 11:
                    return o2;
            }
        }
    }

    /** g9()Ljava/util/List; */
    public static Object getBlockAdsDefaultExclusions(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).permissionsProvider;
                    o0 = ((api.F.PermissionsProvider) o0).getBlockAdsDefaultExclusions();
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

    /** gc(Z)Ljava/util/List; */
    public static Object gc(Object self, int fullFunctionalityAvailable) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Jb();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.p1.FilterWithMeta.class);
                    if (fullFunctionalityAvailable != 0) { block = 4; continue; }
                case 3:
                    o4 = api.com.adguard.android.management.filtering.FilteringManager.b;
                    o4 = ((api.com.adguard.android.management.filtering.FilteringManager$b) o4).f();
                    o5 = ((api.p1.FilterWithMeta) o3).a();
                    o5 = ((api.p1.Filter) o5).getGroup();
                    i4 = api.f7.q.b0(o4, o5);
                    if (i4 != 0) { block = 1; continue; }
                case 4:
                    o4 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisabledFilterGroups();
                    o5 = ((api.p1.FilterWithMeta) o3).a();
                    o5 = ((api.p1.Filter) o5).getGroup();
                    i4 = api.f7.q.b0(o4, o5);
                    if (i4 != 0) { block = 1; continue; }
                case 5:
                    o3 = ((api.p1.FilterWithMeta) o3).c();
                    i3 = ((api.p1.FilterMeta) o3).a();
                    if (i3 == 0) { block = 1; continue; }
                case 6:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** h()Z */
    public static int getHideIpAddress(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).h();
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

    /** h0(Ljava/lang/String;)V */
    public static void h0(Object self, Object rule) throws Throwable {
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
                        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
                        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllUserRules();
                        rule = api.f7.q.I0(o0, rule);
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

    /** h6(Z)V */
    public static void setHttpSpaceJuggling(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).m4(oA1);
        return;
    }

    /** hc()Ljava/lang/String; */
    public static Object hc(Object self) throws Throwable {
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
        o0 = api.N8.o.D0(o0, o1, i2, i3, i4, o5);
        o7 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisabledAllowListRules();
        o8 = new api.java.lang.String[] {(api.java.lang.String) o6};
        i11 = 6;
        i12 = 0;
        o12 = null;
        i9 = 0;
        o9 = null;
        i10 = 0;
        o10 = null;
        o1 = api.N8.o.D0(o7, o8, i9, i10, i11, o12);
        o1 = api.f7.q.d1(o1);
        o2 = api.f7.q.D0(o0, o1);
        o8 = api.com.adguard.android.management.filtering.FilteringManagerImpl$o.e;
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
        o0 = api.f7.q.u0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
        return o0;
    }

    /** i0()Z */
    public static int getDisableThirdPartyRequestsAuthorization(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).i0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).D();
                case 3:
                    return i0;
            }
        }
    }

    /** i5(Z)V */
    public static void setBrowsingSecurityEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).i4(oA1);
        return;
    }

    /** i8(Ljava/lang/Integer;)V */
    public static void i8(Object self, Object value) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    if (value != null) { block = 2; continue; }
                case 1:
                    value = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) value).y();
                    value = api.java.lang.Integer.valueOf(iA1);
                case 2:
                    ((api.E1.FilteringSettingsStorage) o0).J3(value);
                    return;
            }
        }
    }

    /** ic()Ljava/lang/String; */
    public static Object ic(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllUserRules();
        o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisabledUserRules();
        o1 = api.f7.q.d1(o1);
        o2 = api.f7.q.D0(o0, o1);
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
        o0 = api.f7.q.u0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
        return o0;
    }

    /** j()Z */
    public static int getAllowListEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
                    o0 = ((api.E1.FiltersStorage) o0).j();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).o();
                case 3:
                    return i0;
            }
        }
    }

    /** j1(Ljava/lang/String;)V */
    public static void j1(Object self, Object rule) throws Throwable {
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
                        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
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
                        rule = api.f7.q.I0(o0, rule);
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

    /** j2(Z)V */
    public static void setUserFiltersEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FiltersStorage) o0).h(oA1);
        return;
    }

    /** j3()Z */
    public static int getBrowsingSecurityEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).j3();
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

    /** j6(LD/g;)V */
    public static void j6(Object self, Object filteringSettings) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filteringSettings";
                    api.kotlin.jvm.internal.Intrinsics.g(filteringSettings, o0);
                    o0 = ((api.D.FilteringSettings) filteringSettings).c();
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getBrowsingSecurityEnabled();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setBrowsingSecurityEnabled(i0);
                case 3:
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = api.com.adguard.android.model.filter.FilterGroup.Security;
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).ja(o0);
                case 5:
                    o0 = ((api.D.FilteringSettings) filteringSettings).a();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setAllowListRules(o0);
                    o0 = "";
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setDisabledAllowListRules(o0);
                case 7:
                    o0 = ((api.D.FilteringSettings) filteringSettings).j();
                    if (o0 == null) { block = 11; continue; }
                case 8:
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.management.filtering.StealthModeLevel.class);
                    if (o0 == null) { block = 11; continue; }
                case 9:
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getStealthModeLevel();
                    if (o1 == o0) { block = 11; continue; }
                case 10:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setStealthModeLevel(o0);
                case 11:
                    o0 = ((api.D.FilteringSettings) filteringSettings).i();
                    if (o0 == null) { block = 14; continue; }
                case 12:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getStealthModeEnabled();
                    if (i1 == i0) { block = 14; continue; }
                case 13:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setStealthModeEnabled(i0);
                case 14:
                    o0 = ((api.D.FilteringSettings) filteringSettings).k();
                    i1 = 1;
                    if (o0 == null) { block = 28; continue; }
                case 15:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisabledUserRules();
                    o3 = api.f7.q.b1(o3);
                    o0 = api.f7.q.d1(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 16:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 25; continue; }
                case 17:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllUserRules();
                    i5 = ((api.java.util.List) o5).contains(o4);
                    if (i5 == 0) { block = 24; continue; }
                case 18:
                    o5 = ((api.D.FilteringSettings) filteringSettings).g();
                    o6 = api.java.lang.Boolean.TRUE;
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 == 0) { block = 20; continue; }
                case 19:
                    block = 24; continue;
                case 20:
                    o5 = ((api.D.FilteringSettings) filteringSettings).g();
                    o6 = api.java.lang.Boolean.FALSE;
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 != 0) { block = 22; continue; }
                case 21:
                    o5 = ((api.D.FilteringSettings) filteringSettings).g();
                    if (o5 != null) { block = 16; continue; }
                case 22:
                    o5 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisabledUserRules();
                    i5 = ((api.java.util.Collection) o5).isEmpty();
                    i5 = i5 ^ i1;
                    if (i5 == 0) { block = 16; continue; }
                case 23:
                    ((api.java.util.List) o3).remove(o4);
                    block = 16; continue;
                case 24:
                    ((api.java.util.List) o2).add(o4);
                    block = 16; continue;
                case 25:
                    o0 = ((api.D.FilteringSettings) filteringSettings).g();
                    o4 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o4);
                    if (i0 == 0) { block = 27; continue; }
                case 26:
                    o0 = api.f7.q.m();
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).b1(o2, o0);
                    block = 28; continue;
                case 27:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAllUserRules();
                    o0 = api.f7.q.H0(o0, o2);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).b1(o0, o3);
                case 28:
                    o0 = ((api.D.FilteringSettings) filteringSettings).b();
                    i2 = 10;
                    if (o0 == null) { block = 33; continue; }
                case 29:
                    o3 = api.java.util.LinkedHashMap.$allocate();
                    i4 = api.f7.q.x(o0, i2);
                    i4 = api.f7.L.d(i4);
                    i5 = 16;
                    i4 = api.z7.l.c(i4, i5);
                    ((api.java.util.LinkedHashMap) o3).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 30:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 32; continue; }
                case 31:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o5 = api.java.lang.Boolean.FALSE;
                    ((api.java.util.Map) o3).put(o4, o5);
                    block = 30; continue;
                case 32:
                    o0 = api.com.adguard.android.management.filtering.FilteringManagerImpl$e.Keep;
                    o4 = api.com.adguard.android.management.filtering.FilteringManagerImpl$k.e;
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Cb(o3, o0, o4);
                case 33:
                    o0 = ((api.D.FilteringSettings) filteringSettings).h();
                    i3 = 0;
                    o3 = null;
                    if (o0 == null) { block = 62; continue; }
                case 34:
                    o4 = ((api.D.FilteringSettings) filteringSettings).f();
                    o5 = api.java.lang.Boolean.TRUE;
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o4, o5);
                    if (i4 == 0) { block = 44; continue; }
                case 35:
                    o4 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Jb();
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 36:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 39; continue; }
                case 37:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.p1.FilterWithMeta.class);
                    o7 = ((api.p1.FilterWithMeta) o7).a();
                    o7 = ((api.p1.Filter) o7).getGroup();
                    o8 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    if (o7 == o8) { block = 36; continue; }
                case 38:
                    ((api.java.util.Collection) o5).add(o6);
                    block = 36; continue;
                case 39:
                    o4 = api.java.util.ArrayList.$allocate();
                    i2 = api.f7.q.x(o5, i2);
                    ((api.java.util.ArrayList) o4).$init(i2);
                    o2 = ((api.java.lang.Iterable) o5).iterator();
                case 40:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 42; continue; }
                case 41:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.p1.FilterWithMeta.class);
                    i5 = ((api.p1.FilterWithMeta) o5).b();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    ((api.java.util.Collection) o4).add(o5);
                    block = 40; continue;
                case 42:
                    i2 = ((api.java.util.Collection) o4).isEmpty();
                    i2 = i2 ^ i1;
                    if (i2 == 0) { block = 44; continue; }
                case 43:
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmCrud;
                    ((api.E.FlmFilterCrudDelegate) o2).d(o4, i3);
                case 44:
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init();
                    o4 = ((api.java.util.Map) o0).entrySet();
                    o4 = ((api.java.util.Set) o4).iterator();
                case 45:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 48; continue; }
                case 46:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o6 = ((api.java.util.Map$Entry) o5).getValue();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Boolean.class);
                    i6 = ((api.java.lang.Boolean) o6).booleanValue();
                    if (i6 == 0) { block = 45; continue; }
                case 47:
                    o6 = ((api.java.util.Map$Entry) o5).getKey();
                    o5 = ((api.java.util.Map$Entry) o5).getValue();
                    ((api.java.util.Map) o2).put(o6, o5);
                    block = 45; continue;
                case 48:
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = ((api.java.util.Map) o2).size();
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 49:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 51; continue; }
                case 50:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o5).getKey();
                    o5 = bridge.Runtime.cast(o5, api.p1.FilterWithMeta.class);
                    i5 = ((api.p1.FilterWithMeta) o5).b();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    ((api.java.util.Collection) o4).add(o5);
                    block = 49; continue;
                case 51:
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init();
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 52:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 55; continue; }
                case 53:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o6 = ((api.java.util.Map$Entry) o5).getValue();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Boolean.class);
                    i6 = ((api.java.lang.Boolean) o6).booleanValue();
                    i6 = i6 ^ i1;
                    if (i6 == 0) { block = 52; continue; }
                case 54:
                    o6 = ((api.java.util.Map$Entry) o5).getKey();
                    o5 = ((api.java.util.Map$Entry) o5).getValue();
                    ((api.java.util.Map) o2).put(o6, o5);
                    block = 52; continue;
                case 55:
                    o0 = api.java.util.ArrayList.$allocate();
                    i5 = ((api.java.util.Map) o2).size();
                    ((api.java.util.ArrayList) o0).$init(i5);
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 56:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 58; continue; }
                case 57:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o5).getKey();
                    o5 = bridge.Runtime.cast(o5, api.p1.FilterWithMeta.class);
                    i5 = ((api.p1.FilterWithMeta) o5).b();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    ((api.java.util.Collection) o0).add(o5);
                    block = 56; continue;
                case 58:
                    i2 = ((api.java.util.Collection) o4).isEmpty();
                    i2 = i2 ^ i1;
                    if (i2 == 0) { block = 60; continue; }
                case 59:
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmCrud;
                    ((api.E.FlmFilterCrudDelegate) o2).d(o4, i1);
                case 60:
                    i2 = ((api.java.util.Collection) o0).isEmpty();
                    i2 = i2 ^ i1;
                    if (i2 == 0) { block = 62; continue; }
                case 61:
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmCrud;
                    ((api.E.FlmFilterCrudDelegate) o2).d(o0, i3);
                case 62:
                    o0 = ((api.D.FilteringSettings) filteringSettings).d();
                    if (o0 == null) { block = 78; continue; }
                case 63:
                    o2 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).X5(o2);
                    filteringSettings = ((api.D.FilteringSettings) filteringSettings).e();
                    o4 = api.java.lang.Boolean.TRUE;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(filteringSettings, o4);
                    if (iA1 == 0) { block = 68; continue; }
                case 64:
                    filteringSettings = ((api.java.lang.Iterable) o2).iterator();
                case 65:
                    i2 = ((api.java.util.Iterator) filteringSettings).hasNext();
                    if (i2 == 0) { block = 67; continue; }
                case 66:
                    o2 = ((api.java.util.Iterator) filteringSettings).next();
                    o2 = bridge.Runtime.cast(o2, api.p1.FilterWithMeta.class);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).qb(o2);
                    block = 65; continue;
                case 67:
                    filteringSettings = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).X5(filteringSettings);
                case 68:
                    filteringSettings = ((api.java.lang.Iterable) o0).iterator();
                case 69:
                    i0 = ((api.java.util.Iterator) filteringSettings).hasNext();
                    if (i0 == 0) { block = 78; continue; }
                case 70:
                    o0 = ((api.java.util.Iterator) filteringSettings).next();
                    o0 = bridge.Runtime.cast(o0, api.D.FilterInfo.class);
                    o4 = ((api.java.lang.Iterable) o2).iterator();
                case 71:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 74; continue; }
                case 72:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.p1.FilterWithMeta.class);
                    o6 = ((api.p1.FilterWithMeta) o6).a();
                    o6 = ((api.p1.Filter) o6).getSubscriptionUrl();
                    o7 = ((api.D.FilterInfo) o0).getUrl();
                    i6 = api.kotlin.jvm.internal.Intrinsics.b(o6, o7);
                    if (i6 == 0) { block = 71; continue; }
                case 73:
                    block = 75; continue;
                case 74:
                    i5 = 0;
                    o5 = null;
                case 75:
                    o5 = bridge.Runtime.cast(o5, api.p1.FilterWithMeta.class);
                    if (o5 == null) { block = 77; continue; }
                case 76:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Y9(o5, i1);
                    block = 69; continue;
                case 77:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).r5(o0, i3);
                    block = 69; continue;
                case 78:
                    return;
            }
        }
    }

    /** j7(Z)V */
    public static void setHideRefererFromThirdParties(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).k4(oA1);
        return;
    }

    /** ja(Lcom/adguard/android/model/filter/FilterGroup;)V */
    public static void ja(Object self, Object group) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "group";
                    api.kotlin.jvm.internal.Intrinsics.g(group, o0);
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Jb();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.p1.FilterWithMeta.class);
                    o3 = ((api.p1.FilterWithMeta) o3).a();
                    o3 = ((api.p1.Filter) o3).getGroup();
                    if (o3 != group) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    group = api.java.util.ArrayList.$allocate();
                    i0 = 10;
                    i0 = api.f7.q.x(o1, i0);
                    ((api.java.util.ArrayList) group).$init(i0);
                    o0 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.p1.FilterWithMeta.class);
                    i1 = ((api.p1.FilterWithMeta) o1).b();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.Collection) group).add(o1);
                    block = 5; continue;
                case 7:
                    i0 = ((api.java.util.Collection) group).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmCrud;
                    i1 = 0;
                    o1 = null;
                    ((api.E.FlmFilterCrudDelegate) o0).d(group, i1);
                case 9:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Cc();
                    return;
            }
        }
    }

    /** jc(Lcom/adguard/android/management/filtering/StealthModeLevel;)I */
    public static int jc(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getFirstPartyCookieValue();
        iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).l(stealthModeLevel, i1);
        return iA1;
    }

    /** k0()Ljava/lang/String; */
    public static Object getCustomReferer(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).k0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).A();
                case 2:
                    return o0;
            }
        }
    }

    /** k1()Z */
    public static int getWriteHar(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).k1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).a0();
                case 3:
                    return i0;
            }
        }
    }

    /** k4(Ljava/util/List;Z)V */
    public static void k4(Object self, Object filterWithMeta, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filterWithMeta";
                    api.kotlin.jvm.internal.Intrinsics.g(filterWithMeta, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(filterWithMeta, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    filterWithMeta = ((api.java.lang.Iterable) filterWithMeta).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) filterWithMeta).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) filterWithMeta).next();
                    o1 = bridge.Runtime.cast(o1, api.p1.FilterWithMeta.class);
                    i1 = ((api.p1.FilterWithMeta) o1).b();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    iA1 = ((api.java.util.Collection) o0).isEmpty();
                    iA1 = iA1 ^ 1;
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    filterWithMeta = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmCrud;
                    ((api.E.FlmFilterCrudDelegate) filterWithMeta).d(o0, enabled);
                case 5:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Cc();
                    return;
            }
        }
    }

    /** kc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int kc(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideIpAddress();
        iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).d0(stealthModeLevel, i1);
        return iA1;
    }

    /** l6(Z)V */
    public static void setDisableCacheForThirdPartyRequests(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).l4(oA1);
        return;
    }

    /** l9(Z)V */
    public static void setSendDoNotTrackSignals(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).g4(oA1);
        return;
    }

    /** lc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int lc(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideRefererFromThirdParties();
        iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).e0(stealthModeLevel, i1);
        return iA1;
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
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
                        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getDisabledUserRules();
                        i0 = ((api.java.util.List) o0).isEmpty();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    try {
                        o0 = api.f7.q.m();
                        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).setDisabledUserRules(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    i0 = 1;
                    return i0;
                case 6:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** m1()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy; */
    public static Object getClientHelloSplitStrategy(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).Z3();
                    i1 = (o0 instanceof api.e4.DecodedValue$b ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.e4.DecodedValue$b.class);
                    o0 = ((api.e4.DecodedValue$b) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.class);
                    block = 6; continue;
                case 2:
                    i1 = (o0 instanceof api.e4.DecodedValue$c ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).c0();
                    block = 6; continue;
                case 4:
                    o1 = api.e4.DecodedValue$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).z();
                case 6:
                    return o0;
                case 7:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** m2()Z */
    public static int getBlockPushApi(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).m2();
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

    /** m6(Lcom/adguard/android/management/filtering/StealthModeLevel;)V */
    public static void setStealthModeLevel(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Gb(arg1);
        return;
    }

    /** mc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int mc(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideSearchQuery();
        iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).f0(stealthModeLevel, i1);
        return iA1;
    }

    /** n1()I */
    public static int getSplitDelayMs(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).n1();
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

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.V.FilteringSettingsImpExData.class);
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Fb(arg1);
        return;
    }

    /** nc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int nc(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHideUserAgent();
        iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).g0(stealthModeLevel, i1);
        return iA1;
    }

    /** o()Z */
    public static int getHideSearchQuery(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).o();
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

    /** o3(Ljava/lang/String;)V */
    public static void o3(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).threading;
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$s.$allocate();
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$s) o1).$init(self, url);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** oc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int oc(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHttpSpaceJuggling();
        iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).h0(stealthModeLevel, i1);
        return iA1;
    }

    /** p0()Z */
    public static int getAdBlockingEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).p0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).m();
                case 3:
                    return i0;
            }
        }
    }

    /** p1()I */
    public static int getClientHelloSplitFragmentSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).p1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).y();
                case 3:
                    return i0;
            }
        }
    }

    /** p5(Ljava/util/List;Z)Lm3/s; */
    public static Object p5(Object self, Object uids, int blockAds) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "uids";
        api.kotlin.jvm.internal.Intrinsics.g(uids, o0);
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).singleThreadForPermissions;
        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$z.$allocate();
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$z) o1).$init(self, uids, blockAds);
        uids = api.m3.WorkExecutor$Q.a(o0, o1);
        return uids;
    }

    /** p7()Ljava/util/Set; */
    public static Object getAnnoyanceFilterIdsWithConsentReceived(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
                    o0 = ((api.E1.FiltersStorage) o0).A3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).q();
                case 2:
                    return o0;
            }
        }
    }

    /** pb()V */
    public static void pb(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.FilteringSettingsStorage) o0).c4(o1);
        return;
    }

    /** pc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int pc(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHttpSplitFragmentEnabled();
        iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).i0(stealthModeLevel, i1);
        return iA1;
    }

    /** q5()V */
    public static void q5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
                        i1 = 0;
                        o1 = null;
                        ((api.E1.FiltersStorage) o0).z3(o1);
                        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
                        ((api.E1.FiltersStorage) o0).R1(o1);
                        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
                        ((api.E1.FiltersStorage) o0).y3(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** qa(Ljava/lang/Integer;)V */
    public static void qa(Object self, Object value) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    if (value != null) { block = 2; continue; }
                case 1:
                    value = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) value).O();
                    value = api.java.lang.Integer.valueOf(iA1);
                case 2:
                    ((api.E1.FilteringSettingsStorage) o0).Q3(value);
                    return;
            }
        }
    }

    /** qb(Lp1/d;)LD/c; */
    public static Object qb(Object self, Object filterWithMeta) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filterWithMeta";
                    api.kotlin.jvm.internal.Intrinsics.g(filterWithMeta, o0);
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Jb();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.p1.FilterWithMeta.class);
                    o3 = ((api.p1.FilterWithMeta) o3).a();
                    o3 = ((api.p1.Filter) o3).getGroup();
                    o4 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    if (o3 != o4) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = ((api.java.util.List) o1).iterator();
                    i1 = 0;
                    o1 = null;
                case 5:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.p1.FilterWithMeta.class);
                    i2 = ((api.p1.FilterWithMeta) o2).b();
                    i3 = ((api.p1.FilterWithMeta) filterWithMeta).b();
                    if (i2 != i3) { block = 8; continue; }
                case 7:
                    block = 10; continue;
                case 8:
                    i1 = i1 + 1;
                    block = 5; continue;
                case 9:
                    i1 = -1;
                case 10:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmCrud;
                    i2 = ((api.p1.FilterWithMeta) filterWithMeta).b();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o2 = api.f7.q.e(o2);
                    o0 = ((api.E.FlmFilterCrudDelegate) o0).k(o2);
                    o0 = api.f7.q.n0(o0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.flm.protobuf.FilterListRulesRaw.class);
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o0 = ((api.com.adguard.flm.protobuf.FilterListRulesRaw) o0).getRules();
                    if (o0 != null) { block = 13; continue; }
                case 12:
                    o0 = "";
                case 13:
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmCrud;
                    iA1 = ((api.p1.FilterWithMeta) filterWithMeta).b();
                    filterWithMeta = api.java.lang.Integer.valueOf(iA1);
                    filterWithMeta = api.f7.q.e(filterWithMeta);
                    ((api.E.FlmFilterCrudDelegate) o2).a(filterWithMeta);
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Cc();
                    filterWithMeta = api.D.FilterRemovalResult.$allocate();
                    ((api.D.FilterRemovalResult) filterWithMeta).$init(i1, o0);
                    return filterWithMeta;
            }
        }
    }

    /** qc(Lcom/adguard/android/management/filtering/StealthModeLevel;)I */
    public static int qc(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getHttpSplitFragmentSize();
        iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).j0(stealthModeLevel, i1);
        return iA1;
    }

    /** r4(Z)V */
    public static void setHideSearchQuery(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).U3(oA1);
        return;
    }

    /** r5(LD/a;Z)Lp1/d; */
    public static Object r5(Object self, Object filterInfo, int trusted) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i7 = 0, i8 = 0;
        long l0 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filterInfo";
                    api.kotlin.jvm.internal.Intrinsics.g(filterInfo, o0);
                    o0 = ((api.D.FilterInfo) filterInfo).getValidSubscriptionUrlOrNull();
                    o1 = ((api.D.FilterInfo) filterInfo).getContent();
                    i1 = ((api.java.lang.CharSequence) o1).length();
                    i2 = 0;
                    o2 = null;
                    if (i1 <= 0) { block = 10; continue; }
                case 1:
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmCrud;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = "";
                case 3:
                    o4 = o0;
                    l0 = api.java.lang.System.currentTimeMillis();
                    i5 = 1000;
                    l5 = (long) i5;
                    l5 = l0 / l5;
                    o9 = ((api.D.FilterInfo) filterInfo).getContent();
                    o0 = ((api.D.FilterInfo) filterInfo).getTitle();
                    i1 = ((api.java.lang.CharSequence) o0).length();
                    if (i1 <= 0) { block = 5; continue; }
                case 4:
                    o10 = o0;
                    block = 6; continue;
                case 5:
                    o10 = o2;
                case 6:
                    filterInfo = ((api.D.FilterInfo) filterInfo).getDescription();
                    i0 = ((api.java.lang.CharSequence) filterInfo).length();
                    if (i0 <= 0) { block = 8; continue; }
                case 7:
                    o11 = filterInfo;
                    block = 9; continue;
                case 8:
                    o11 = o2;
                case 9:
                    i7 = 1;
                    i8 = trusted;
                    filterInfo = ((api.E.FlmFilterCrudDelegate) o3).p(o4, l5, i7, i8, o9, o10, o11);
                    block = 13; continue;
                case 10:
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmCrud;
                    o3 = ((api.D.FilterInfo) filterInfo).getTitle();
                    filterInfo = ((api.D.FilterInfo) filterInfo).getDescription();
                    filterInfo = ((api.E.FlmFilterCrudDelegate) o1).n(o0, trusted, o3, filterInfo);
                    block = 13; continue;
                case 12:
                    filterInfo = o2;
                case 13:
                    if (filterInfo == null) { block = 15; continue; }
                case 14:
                    ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Cc();
                    block = 16; continue;
                case 15:
                    filterInfo = o2;
                case 16:
                    if (filterInfo == null) { block = 18; continue; }
                case 17:
                    o2 = api.E.FlmModelMapper.l(filterInfo);
                case 18:
                    return o2;
            }
        }
    }

    /** rb()V */
    public static void rb(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.FilteringSettingsStorage) o0).L3(o1);
        return;
    }

    /** rc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int rc(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getIncreaseFirstPacketSize();
        iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).k0(stealthModeLevel, i1);
        return iA1;
    }

    /** s5(Z)V */
    public static void setDisableThirdPartyRequestsAuthorization(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).j4(oA1);
        return;
    }

    /** s9()Lm3/s; */
    public static Object s9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).singleThreadForPermissions;
        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$u.$allocate();
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$u) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        return o0;
    }

    /** sa(Z)V */
    public static void setClientHelloSplitFragmentEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).R3(oA1);
        return;
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).Pb();
        return o0;
    }

    /** sc(Lcom/adguard/android/management/filtering/a$e;)Ljava/lang/String; */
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
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** t0(I)Ljava/lang/Integer; */
    public static Object t0(Object self, int id) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).flmCrud;
                    oA1 = api.java.lang.Integer.valueOf(id);
                    oA1 = api.f7.q.e(oA1);
                    oA1 = ((api.E.FlmFilterCrudDelegate) o0).l(oA1);
                    oA1 = api.f7.q.n0(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.com.adguard.flm.protobuf.RulesCountByFilter.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    id = ((api.com.adguard.flm.protobuf.RulesCountByFilter) oA1).getRules_count();
                    oA1 = api.java.lang.Integer.valueOf(id);
                    block = 3; continue;
                case 2:
                    id = 0;
                    oA1 = null;
                case 3:
                    return oA1;
            }
        }
    }

    /** t2()Ljava/lang/String; */
    public static Object getCustomIpAddress(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).t2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).H();
                case 2:
                    return o0;
            }
        }
    }

    /** t3()Ljava/lang/String; */
    public static Object getCustomUserAgent(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).t3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).B();
                case 2:
                    return o0;
            }
        }
    }

    /** t6(IZ)Lm3/s; */
    public static Object t6(Object self, int uid, int blockAds) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).singleThreadForPermissions;
        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$y.$allocate();
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$y) o1).$init(self, uid, blockAds);
        oA1 = api.m3.WorkExecutor$Q.a(o0, o1);
        return oA1;
    }

    /** tc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int tc(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getProtectFromDpi();
        iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).l0(stealthModeLevel, i1);
        return iA1;
    }

    /** u()Z */
    public static int getAnnoyancesBlockingEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).u();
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

    /** u9()V */
    public static void u9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.FilteringSettingsStorage) o0).T3(o1);
        return;
    }

    /** ub(Z)V */
    public static void setStealthModeEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).V3(oA1);
        return;
    }

    /** uc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int uc(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getRemoveXClientDataHeader();
        iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).m0(stealthModeLevel, i1);
        return iA1;
    }

    /** v9(Ljava/lang/String;)V */
    public static void setAllowListRules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
        ((api.E1.FiltersStorage) o0).z3(arg1);
        return;
    }

    /** va(Z)Ljava/util/Set; */
    public static Object va(Object self, int fullFunctionalityAvailable) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).gc(fullFunctionalityAvailable);
        oA1 = api.f7.q.d1(oA1);
        return oA1;
    }

    /** vc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int vc(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSelfDestructingFirstPartyCookie();
        iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).n0(stealthModeLevel, i1);
        return iA1;
    }

    /** w7(Ljava/util/List;Z)Lm3/s; */
    public static Object w7(Object self, Object uids, int filterTraffic) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "uids";
        api.kotlin.jvm.internal.Intrinsics.g(uids, o0);
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).singleThreadForPermissions;
        o1 = api.com.adguard.android.management.filtering.FilteringManagerImpl$B.$allocate();
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$B) o1).$init(self, uids, filterTraffic);
        uids = api.m3.WorkExecutor$Q.a(o0, o1);
        return uids;
    }

    /** w9(Z)V */
    public static void setHideIpAddress(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.FilteringSettingsStorage) o0).d4(oA1);
        return;
    }

    /** wc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int wc(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSelfDestructingThirdPartyCookie();
        iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).o0(stealthModeLevel, i1);
        return iA1;
    }

    /** x0()Z */
    public static int getHttpSpaceJuggling(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).x0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).M();
                case 3:
                    return i0;
            }
        }
    }

    /** x3()Ljava/lang/String; */
    public static Object getDisabledAllowListRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filtersStorage;
                    o0 = ((api.E1.FiltersStorage) o0).x3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).E();
                case 2:
                    return o0;
            }
        }
    }

    /** x5(Ljava/lang/String;)V */
    public static void x5(Object self, Object value) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    if (value != null) { block = 2; continue; }
                case 1:
                    value = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
                    value = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) value).H();
                case 2:
                    ((api.E1.FilteringSettingsStorage) o0).e4(value);
                    return;
            }
        }
    }

    /** xc(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z */
    public static int xc(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSendDoNotTrackSignals();
        iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).p0(stealthModeLevel, i1);
        return iA1;
    }

    /** y1()Z */
    public static int getBlockLocation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).filteringSettingsStorage;
                    o0 = ((api.E1.FilteringSettingsStorage) o0).y1();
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

    /** yc(Lcom/adguard/android/management/filtering/StealthModeLevel;)I */
    public static int yc(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getSplitDelayMs();
        iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).q0(stealthModeLevel, i1);
        return iA1;
    }

    /** z()Ljava/util/List; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.com.adguard.android.management.filtering.FilteringManagerImpl$q.$allocate();
        ((api.com.adguard.android.management.filtering.FilteringManagerImpl$q) o0).$init(self);
        i1 = 2;
        o1 = new api.t7.Functions$a[i1];
        o2 = api.com.adguard.android.management.filtering.FilteringManagerImpl$p.e;
        i3 = 0;
        o3 = null;
        ((Object[]) o1)[i3] = o2;
        i2 = 1;
        ((Object[]) o1)[i2] = o0;
        o0 = api.f7.q.p(o1);
        return o0;
    }

    /** zc(Lcom/adguard/android/management/filtering/StealthModeLevel;)I */
    public static int zc(Object self, Object stealthModeLevel) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getAssistant();
        i1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl) self).getThirdPartyCookieValue();
        iA1 = ((api.com.adguard.android.management.filtering.FilteringManagerImpl$c) o0).r0(stealthModeLevel, i1);
        return iA1;
    }
}
