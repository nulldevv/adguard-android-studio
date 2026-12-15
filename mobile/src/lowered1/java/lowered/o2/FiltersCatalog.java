package lowered.o2;

/** FiltersCatalog.kt (o2.t) */
public final class FiltersCatalog {
    /** Lo2/t$a; */
    public static Object n;
    /** LC3/a; */
    public static Object o;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** Lp0/a; */
    public Object localizationManager;
    /** LF5/f; */
    public Object localization;
    /** LK0/a; */
    public Object plusManager;
    /** Lx/a; */
    public Object distributionManager;
    /** Ljava/util/Set; */
    public Object filtersRowStorageKeys;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.o2.FiltersCatalog$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.o2.FiltersCatalog$a) o0).$init(o1);
        api.o2.FiltersCatalog.n = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.o2.FiltersCatalog.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.o2.FiltersCatalog.o = o0;
        return;
    }

    /** <init>(Lcom/adguard/android/management/filtering/a;Lp0/a;LF5/f;LK0/a;Lx/a;)V */
    public static void initialize(Object self, Object filteringManager, Object localizationManager, Object localization, Object plusManager, Object distributionManager) throws Throwable {
        Object o0 = null;
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "localizationManager";
        api.kotlin.jvm.internal.Intrinsics.g(localizationManager, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.g(localization, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.g(plusManager, o0);
        o0 = "distributionManager";
        api.kotlin.jvm.internal.Intrinsics.g(distributionManager, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.FiltersCatalog) self).filteringManager = filteringManager;
        ((api.o2.FiltersCatalog) self).localizationManager = localizationManager;
        ((api.o2.FiltersCatalog) self).localization = localization;
        ((api.o2.FiltersCatalog) self).plusManager = plusManager;
        ((api.o2.FiltersCatalog) self).distributionManager = distributionManager;
        filteringManager = api.z1.StorageKey.FiltersMeta;
        localizationManager = api.z1.StorageKey.AdBlockingEnabled;
        localization = api.z1.StorageKey.AnnoyancesEnabled;
        plusManager = api.z1.StorageKey.StealthModeEnabled;
        distributionManager = api.z1.StorageKey.LanguageSpecificAdBlockingEnabled;
        filteringManager = new api.z1.StorageKey[] {(api.z1.StorageKey) filteringManager, (api.z1.StorageKey) localizationManager, (api.z1.StorageKey) localization, (api.z1.StorageKey) plusManager, (api.z1.StorageKey) distributionManager};
        filteringManager = api.f7.V.i(filteringManager);
        ((api.o2.FiltersCatalog) self).filtersRowStorageKeys = filteringManager;
        return;
    }

    /** c(Lo2/t;Lcom/adguard/android/management/filtering/a;Lcom/adguard/android/model/filter/FilterGroup;)LX4/a; */
    public static Object c(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.o2.FiltersCatalog) arg1).l(arg2, arg3);
        return arg1;
    }

    /** d(Lo2/t;Lcom/adguard/android/management/filtering/a;Lcom/adguard/android/model/filter/FilterGroup;Z)LX4/a; */
    public static Object d(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        arg1 = ((api.o2.FiltersCatalog) arg1).n(arg2, arg3, arg4);
        return arg1;
    }

    /** e(Lo2/t;Lcom/adguard/android/management/filtering/a;Lcom/adguard/android/model/filter/FilterGroup;)Lo2/F0; */
    public static Object e(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.o2.FiltersCatalog) arg1).o(arg2, arg3);
        return arg1;
    }

    /** f(Lo2/t;Lcom/adguard/android/management/filtering/a;Lcom/adguard/android/model/filter/FilterGroup;Z)Lo2/F0; */
    public static Object f(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        arg1 = ((api.o2.FiltersCatalog) arg1).q(arg2, arg3, arg4);
        return arg1;
    }

    /** g(Lo2/t;Lcom/adguard/android/management/filtering/a;ILcom/adguard/android/model/filter/FilterGroup;)Lo2/F0; */
    public static Object g(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        arg1 = ((api.o2.FiltersCatalog) arg1).r(arg2, arg3, arg4);
        return arg1;
    }

    /** h(Lo2/t;Lcom/adguard/android/management/filtering/a;ILF5/f;)Lo2/F0; */
    public static Object h(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        arg1 = ((api.o2.FiltersCatalog) arg1).t(arg2, arg3, arg4);
        return arg1;
    }

    /** i(Lo2/t;)Lcom/adguard/android/management/filtering/a; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.o2.FiltersCatalog) arg1).filteringManager;
        return arg1;
    }

    /** j()LC3/a; */
    public static Object j() throws Throwable {
        Object o0 = null;
        o0 = api.o2.FiltersCatalog.o;
        return o0;
    }

    /** k(Lo2/t;)LF5/f; */
    public static Object k(Object arg1) throws Throwable {
        arg1 = ((api.o2.FiltersCatalog) arg1).localization;
        return arg1;
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o36 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i30 = 0, i31 = 0, i32 = 0, i34 = 0, i35 = 0, i36 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.o2.FiltersCatalog) o0).plusManager;
                    o1 = ((api.K0.PlusManager) o1).cb();
                    i1 = api.M0.PlusStateExtensions.a(o1);
                    o2 = api.com.adguard.android.model.filter.FilterGroup.getEntries();
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 6; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.com.adguard.android.model.filter.FilterGroup.class);
                    o6 = api.com.adguard.android.model.filter.FilterGroup.Security;
                    if (o5 != o6) { block = 5; continue; }
                case 3:
                    o5 = ((api.o2.FiltersCatalog) o0).distributionManager;
                    i5 = ((api.x.DistributionManager) o5).a();
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    block = 1; continue;
                case 5:
                    ((api.java.util.Collection) o3).add(o4);
                    block = 1; continue;
                case 6:
                    o2 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i5 = api.f7.q.x(o3, i4);
                    ((api.java.util.ArrayList) o2).$init(i5);
                    o5 = ((api.java.lang.Iterable) o3).iterator();
                case 7:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    i7 = 2;
                    i10 = 0;
                    o10 = null;
                    if (i6 == 0) { block = 14; continue; }
                case 8:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.com.adguard.android.model.filter.FilterGroup.class);
                    if (i1 != 0) { block = 12; continue; }
                case 9:
                    i11 = ((api.o2.FiltersCatalog) o0).u(o6);
                    if (i11 != 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i8 = 0;
                    o8 = null;
                    block = 13; continue;
                case 12:
                    i8 = 1;
                case 13:
                    o12 = api.o2.SettingKey$c.$allocate();
                    i9 = ((api.com.adguard.android.model.filter.FilterGroup) o6).getCode();
                    ((api.o2.SettingKey$c) o12).$init(i9);
                    o9 = api.o2.SettingCategories.a;
                    o13 = ((api.o2.SettingCategories) o9).getFilters();
                    o14 = api.o2.SettingText$g.$allocate();
                    i9 = api.t2.FilterGroupExtensions.c(o6);
                    ((api.o2.SettingText$g) o14).$init(i9, o10, i7, o10);
                    i7 = api.t2.FilterGroupExtensions.a(o6);
                    o9 = ((api.o2.FiltersCatalog) o0).filtersRowStorageKeys;
                    o10 = api.o2.RowDynamic.$allocate();
                    o11 = api.o2.FiltersCatalog$m.$allocate();
                    ((api.o2.FiltersCatalog$m) o11).$init(o0, o6, i8);
                    o15 = api.o2.FiltersCatalog$n.$allocate();
                    ((api.o2.FiltersCatalog$n) o15).$init(i8, o0, o6);
                    o4 = api.o2.FiltersCatalog$o.$allocate();
                    ((api.o2.FiltersCatalog$o) o4).$init(o0, o6, i8);
                    i24 = 184;
                    i25 = 0;
                    o25 = null;
                    i19 = 0;
                    o19 = null;
                    i20 = 0;
                    o20 = null;
                    i21 = 0;
                    o21 = null;
                    i23 = 0;
                    o23 = null;
                    o8 = o15;
                    o15 = o10;
                    o16 = o11;
                    o17 = o8;
                    o18 = o4;
                    o22 = o9;
                    ((api.o2.RowDynamic) o15).$init(o16, o17, o18, o19, o20, o21, o22, o23, i24, o25);
                    o4 = api.o2.SettingBehavior$d.$allocate();
                    o6 = ((api.o2.FiltersCatalog) o0).p(o6);
                    ((api.o2.SettingBehavior$d) o4).$init(o6);
                    o6 = api.o2.SettingDescriptor.$allocate();
                    o17 = api.java.lang.Integer.valueOf(i7);
                    i22 = 600;
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    i18 = 0;
                    o18 = null;
                    i21 = 0;
                    o21 = null;
                    o11 = o6;
                    o19 = o4;
                    o20 = o10;
                    ((api.o2.SettingDescriptor) o11).$init(o12, o13, o14, o15, o16, o17, o18, o19, o20, i21, i22, o23);
                    ((api.java.util.Collection) o2).add(o6);
                    i4 = 10;
                    block = 7; continue;
                case 14:
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 15:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 25; continue; }
                case 16:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.com.adguard.android.model.filter.FilterGroup.class);
                    if (i1 != 0) { block = 20; continue; }
                case 17:
                    i6 = ((api.o2.FiltersCatalog) o0).u(o5);
                    if (i6 != 0) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    i6 = 0;
                    o6 = null;
                    block = 21; continue;
                case 20:
                    i6 = 1;
                case 21:
                    o24 = api.o2.SettingCategory.$allocate();
                    i11 = ((api.com.adguard.android.model.filter.FilterGroup) o5).getCode();
                    o12 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o12).$init();
                    o13 = "filters_group_";
                    ((api.java.lang.StringBuilder) o12).append(o13);
                    ((api.java.lang.StringBuilder) o12).append(i11);
                    o12 = ((api.java.lang.StringBuilder) o12).$toString();
                    o13 = api.o2.SettingText$g.$allocate();
                    i11 = api.t2.FilterGroupExtensions.c(o5);
                    ((api.o2.SettingText$g) o13).$init(i11, o10, i7, o10);
                    o14 = ((api.o2.FiltersCatalog) o0).p(o5);
                    o15 = api.o2.SettingKey$c.$allocate();
                    i11 = ((api.com.adguard.android.model.filter.FilterGroup) o5).getCode();
                    ((api.o2.SettingKey$c) o15).$init(i11);
                    i17 = 16;
                    i18 = 0;
                    o18 = null;
                    i16 = 0;
                    o16 = null;
                    o11 = o24;
                    ((api.o2.SettingCategory) o11).$init(o12, o13, o14, o15, o16, i17, o18);
                    o11 = ((api.o2.FiltersCatalog) o0).filteringManager;
                    o11 = ((api.com.adguard.android.management.filtering.FilteringManager) o11).X5(o5);
                    o15 = api.java.util.ArrayList.$allocate();
                    i14 = 10;
                    i12 = api.f7.q.x(o11, i14);
                    ((api.java.util.ArrayList) o15).$init(i12);
                    o25 = ((api.java.lang.Iterable) o11).iterator();
                case 22:
                    i11 = ((api.java.util.Iterator) o25).hasNext();
                    if (i11 == 0) { block = 24; continue; }
                case 23:
                    o11 = ((api.java.util.Iterator) o25).next();
                    o11 = bridge.Runtime.cast(o11, api.p1.FilterWithMeta.class);
                    o12 = api.o2.SettingKey$b.$allocate();
                    i13 = ((api.p1.FilterWithMeta) o11).b();
                    ((api.o2.SettingKey$b) o12).$init(i13);
                    o13 = api.o2.SettingText$f.$allocate();
                    o7 = ((api.o2.FiltersCatalog) o0).localizationManager;
                    o7 = api.t2.FilterExtensions.d(o7, o11);
                    o16 = ((api.p1.FilterWithMeta) o11).a();
                    o8 = ((api.p1.Filter) o16).getName();
                    ((api.o2.SettingText$f) o13).$init(o7, o8);
                    o7 = ((api.o2.FiltersCatalog) o0).filtersRowStorageKeys;
                    o20 = api.o2.RowDynamic.$allocate();
                    o8 = api.o2.FiltersCatalog$j.$allocate();
                    ((api.o2.FiltersCatalog$j) o8).$init(o0, o11);
                    o9 = api.o2.FiltersCatalog$k.$allocate();
                    ((api.o2.FiltersCatalog$k) o9).$init(i6, o0, o11, o5);
                    o10 = api.o2.FiltersCatalog$l.$allocate();
                    ((api.o2.FiltersCatalog$l) o10).$init(o0, o5);
                    i35 = 184;
                    i36 = 0;
                    o36 = null;
                    i30 = 0;
                    o30 = null;
                    i31 = 0;
                    o31 = null;
                    i32 = 0;
                    o32 = null;
                    i34 = 0;
                    o34 = null;
                    o26 = o20;
                    o27 = o8;
                    o28 = o9;
                    o29 = o10;
                    o33 = o7;
                    ((api.o2.RowDynamic) o26).$init(o27, o28, o29, o30, o31, o32, o33, o34, i35, o36);
                    i7 = ((api.p1.FilterWithMeta) o11).b();
                    o8 = ((api.o2.FiltersCatalog) o0).filteringManager;
                    o19 = ((api.o2.FiltersCatalog) o0).s(i7, i6, o8);
                    o7 = api.o2.SettingDescriptor.$allocate();
                    i22 = 632;
                    i23 = 0;
                    o23 = null;
                    i8 = 0;
                    o8 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i21 = 0;
                    o21 = null;
                    o11 = o7;
                    o9 = o13;
                    o13 = o24;
                    i10 = i14;
                    o14 = o9;
                    o9 = o15;
                    o15 = o8;
                    ((api.o2.SettingDescriptor) o11).$init(o12, o13, o14, o15, o16, o17, o18, o19, o20, i21, i22, o23);
                    ((api.java.util.Collection) o9).add(o7);
                    o15 = o9;
                    i14 = i10;
                    i7 = 2;
                    i10 = 0;
                    o10 = null;
                    block = 22; continue;
                case 24:
                    i10 = i14;
                    o9 = o15;
                    api.f7.q.C(o4, o9);
                    i7 = 2;
                    i10 = 0;
                    o10 = null;
                    block = 15; continue;
                case 25:
                    o1 = api.f7.q.H0(o2, o4);
                    return o1;
            }
        }
    }

    /** b(Lo2/l;)Ljava/util/List; */
    public static Object b(Object self, Object arg1) throws Throwable {
        arg1 = api.o2.SettingsCatalog$a.a(self, arg1);
        return arg1;
    }

    /** l(Lcom/adguard/android/management/filtering/a;Lcom/adguard/android/model/filter/FilterGroup;)LX4/a; */
    public static Object l(Object self, Object filteringManager, Object group) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o2.FiltersCatalog$b.a;
                    iA2 = ((api.java.lang.Enum) group).ordinal();
                    iA2 = ((int[]) o0)[iA2];
                    switch (iA2) {
                        case 1: block = 9; continue;
                        case 2: block = 9; continue;
                        case 3: block = 8; continue;
                        case 4: block = 8; continue;
                        case 5: block = 9; continue;
                        case 6: block = 7; continue;
                        case 7: block = 2; continue;
                    }
                case 1:
                    filteringManager = api.X4.ColorStrategy.Normal;
                    block = 10; continue;
                case 2:
                    iA2 = ((api.com.adguard.android.management.filtering.FilteringManager) filteringManager).getLanguageSpecificAdBlockingEnabled();
                    if (iA2 == 0) { block = 5; continue; }
                case 3:
                    iA1 = ((api.com.adguard.android.management.filtering.FilteringManager) filteringManager).getAdBlockingEnabled();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    filteringManager = null;
                case 6:
                    filteringManager = api.X4.ViewColorStrategyExtensions.j(iA1);
                    block = 10; continue;
                case 7:
                    iA1 = ((api.com.adguard.android.management.filtering.FilteringManager) filteringManager).getStealthModeEnabled();
                    filteringManager = api.X4.ViewColorStrategyExtensions.j(iA1);
                    block = 10; continue;
                case 8:
                    iA1 = ((api.com.adguard.android.management.filtering.FilteringManager) filteringManager).getAnnoyancesBlockingEnabled();
                    filteringManager = api.X4.ViewColorStrategyExtensions.j(iA1);
                    block = 10; continue;
                case 9:
                    iA1 = ((api.com.adguard.android.management.filtering.FilteringManager) filteringManager).getAdBlockingEnabled();
                    filteringManager = api.X4.ViewColorStrategyExtensions.j(iA1);
                case 10:
                    return filteringManager;
            }
        }
    }

    /** m(I)Lo2/B0; */
    public static Object m(Object self, int filterId) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        o0 = api.o2.SettingRoute.$allocate();
        i1 = api.e.f.G4;
        o2 = api.o2.FiltersCatalog$c.$allocate();
        ((api.o2.FiltersCatalog$c) o2).$init(filterId);
        ((api.o2.SettingRoute) o0).$init(i1, o2);
        return o0;
    }

    /** n(Lcom/adguard/android/management/filtering/a;Lcom/adguard/android/model/filter/FilterGroup;Z)LX4/a; */
    public static Object n(Object self, Object filteringManager, Object group, int available) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o2.FiltersCatalog$b.a;
                    iA2 = ((api.java.lang.Enum) group).ordinal();
                    iA2 = ((int[]) o0)[iA2];
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    switch (iA2) {
                        case 1: block = 16; continue;
                        case 2: block = 16; continue;
                        case 3: block = 15; continue;
                        case 4: block = 15; continue;
                        case 5: block = 11; continue;
                        case 6: block = 7; continue;
                        case 7: block = 3; continue;
                        case 8: block = 2; continue;
                    }
                case 1:
                    filteringManager = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) filteringManager).$init();
                    throw (Throwable) filteringManager;
                case 2:
                    filteringManager = api.X4.ColorStrategy.Normal;
                    block = 17; continue;
                case 3:
                    iA2 = ((api.com.adguard.android.management.filtering.FilteringManager) filteringManager).getLanguageSpecificAdBlockingEnabled();
                    if (iA2 == 0) { block = 6; continue; }
                case 4:
                    iA1 = ((api.com.adguard.android.management.filtering.FilteringManager) filteringManager).getAdBlockingEnabled();
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    i0 = i1;
                case 6:
                    filteringManager = api.X4.ViewColorStrategyExtensions.j(i0);
                    block = 17; continue;
                case 7:
                    iA1 = ((api.com.adguard.android.management.filtering.FilteringManager) filteringManager).getStealthModeEnabled();
                    if (iA1 == 0) { block = 10; continue; }
                case 8:
                    if (available == 0) { block = 10; continue; }
                case 9:
                    i0 = i1;
                case 10:
                    filteringManager = api.X4.ViewColorStrategyExtensions.j(i0);
                    block = 17; continue;
                case 11:
                    iA1 = ((api.com.adguard.android.management.filtering.FilteringManager) filteringManager).getAdBlockingEnabled();
                    if (iA1 == 0) { block = 14; continue; }
                case 12:
                    if (available == 0) { block = 14; continue; }
                case 13:
                    i0 = i1;
                case 14:
                    filteringManager = api.X4.ViewColorStrategyExtensions.j(i0);
                    block = 17; continue;
                case 15:
                    iA1 = ((api.com.adguard.android.management.filtering.FilteringManager) filteringManager).getAnnoyancesBlockingEnabled();
                    filteringManager = api.X4.ViewColorStrategyExtensions.j(iA1);
                    block = 17; continue;
                case 16:
                    iA1 = ((api.com.adguard.android.management.filtering.FilteringManager) filteringManager).getAdBlockingEnabled();
                    filteringManager = api.X4.ViewColorStrategyExtensions.j(iA1);
                case 17:
                    return filteringManager;
            }
        }
    }

    /** o(Lcom/adguard/android/management/filtering/a;Lcom/adguard/android/model/filter/FilterGroup;)Lo2/F0; */
    public static Object o(Object self, Object filteringManager, Object group) throws Throwable {
        Object o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManager) filteringManager).getAdBlockingEnabled();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManager) filteringManager).getLanguageSpecificAdBlockingEnabled();
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManager) filteringManager).getAnnoyancesBlockingEnabled();
                    iA1 = ((api.com.adguard.android.management.filtering.FilteringManager) filteringManager).getStealthModeEnabled();
                    o3 = api.o2.FiltersCatalog$b.a;
                    iA2 = ((api.java.lang.Enum) group).ordinal();
                    iA2 = ((int[]) o3)[iA2];
                    i3 = 0;
                    o3 = null;
                    switch (iA2) {
                        case 1: block = 10; continue;
                        case 2: block = 10; continue;
                        case 3: block = 8; continue;
                        case 4: block = 8; continue;
                        case 5: block = 10; continue;
                        case 6: block = 6; continue;
                        case 7: block = 2; continue;
                    }
                case 1:
                    filteringManager = o3;
                    block = 12; continue;
                case 2:
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    iA1 = api.e.l.K8;
                    filteringManager = api.java.lang.Integer.valueOf(iA1);
                    block = 12; continue;
                case 4:
                    if (i0 != 0) { block = 1; continue; }
                case 5:
                    iA1 = api.e.l.I8;
                    filteringManager = api.java.lang.Integer.valueOf(iA1);
                    block = 12; continue;
                case 6:
                    if (iA1 != 0) { block = 1; continue; }
                case 7:
                    iA1 = api.e.l.L8;
                    filteringManager = api.java.lang.Integer.valueOf(iA1);
                    block = 12; continue;
                case 8:
                    if (i2 != 0) { block = 1; continue; }
                case 9:
                    iA1 = api.e.l.J8;
                    filteringManager = api.java.lang.Integer.valueOf(iA1);
                    block = 12; continue;
                case 10:
                    if (i0 != 0) { block = 1; continue; }
                case 11:
                    iA1 = api.e.l.I8;
                    filteringManager = api.java.lang.Integer.valueOf(iA1);
                case 12:
                    if (filteringManager == null) { block = 14; continue; }
                case 13:
                    iA1 = ((api.java.lang.Number) filteringManager).intValue();
                    group = api.o2.SettingText$g.$allocate();
                    i0 = 2;
                    ((api.o2.SettingText$g) group).$init(iA1, o3, i0, o3);
                    o3 = group;
                case 14:
                    return o3;
            }
        }
    }

    /** p(Lcom/adguard/android/model/filter/FilterGroup;)Lo2/B0; */
    public static Object p(Object self, Object group) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        o0 = api.o2.SettingRoute.$allocate();
        i1 = api.e.f.J4;
        o2 = api.o2.FiltersCatalog$d.$allocate();
        ((api.o2.FiltersCatalog$d) o2).$init(group);
        ((api.o2.SettingRoute) o0).$init(i1, o2);
        return o0;
    }

    /** q(Lcom/adguard/android/management/filtering/a;Lcom/adguard/android/model/filter/FilterGroup;Z)Lo2/F0; */
    public static Object q(Object self, Object filteringManager, Object group, int available) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    filteringManager = ((api.com.adguard.android.management.filtering.FilteringManager) filteringManager).I8(group);
                    group = ((api.e7.Tuples$n) filteringManager).a();
                    group = bridge.Runtime.cast(group, api.java.lang.Number.class);
                    iA2 = ((api.java.lang.Number) group).intValue();
                    filteringManager = ((api.e7.Tuples$n) filteringManager).b();
                    filteringManager = bridge.Runtime.cast(filteringManager, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) filteringManager).intValue();
                    o0 = api.o2.SettingText$g.$allocate();
                    i1 = api.e.l.q8;
                    if (available == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    group = null;
                case 3:
                    group = api.java.lang.Integer.valueOf(iA2);
                    filteringManager = api.java.lang.Integer.valueOf(iA1);
                    filteringManager = new api.java.lang.Integer[] {(api.java.lang.Integer) group, (api.java.lang.Integer) filteringManager};
                    filteringManager = api.f7.q.p(filteringManager);
                    ((api.o2.SettingText$g) o0).$init(i1, filteringManager);
                    return o0;
            }
        }
    }

    /** r(Lcom/adguard/android/management/filtering/a;ILcom/adguard/android/model/filter/FilterGroup;)Lo2/F0; */
    public static Object r(Object self, Object filteringManager, int filterId, Object group) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManager) filteringManager).getAdBlockingEnabled();
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManager) filteringManager).getLanguageSpecificAdBlockingEnabled();
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManager) filteringManager).getAnnoyancesBlockingEnabled();
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManager) filteringManager).getStealthModeEnabled();
                    filteringManager = ((api.com.adguard.android.management.filtering.FilteringManager) filteringManager).L3(filterId);
                    filterId = 0;
                    oA2 = null;
                    if (filteringManager == null) { block = 3; continue; }
                case 1:
                    filteringManager = ((api.p1.FilterWithMeta) filteringManager).a();
                    if (filteringManager == null) { block = 3; continue; }
                case 2:
                    iA1 = ((api.p1.Filter) filteringManager).getRecommended();
                    filteringManager = api.java.lang.Boolean.valueOf(iA1);
                    block = 4; continue;
                case 3:
                    filteringManager = oA2;
                case 4:
                    o4 = api.o2.FiltersCatalog$b.a;
                    iA3 = ((api.java.lang.Enum) group).ordinal();
                    iA3 = ((int[]) o4)[iA3];
                    switch (iA3) {
                        case 1: block = 18; continue;
                        case 2: block = 18; continue;
                        case 3: block = 15; continue;
                        case 4: block = 15; continue;
                        case 5: block = 18; continue;
                        case 6: block = 12; continue;
                        case 7: block = 7; continue;
                        case 8: block = 6; continue;
                    }
                case 5:
                    filteringManager = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) filteringManager).$init();
                    throw (Throwable) filteringManager;
                case 6:
                    filteringManager = ((api.o2.FiltersCatalog) self).v(filteringManager);
                    block = 21; continue;
                case 7:
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    iA1 = api.e.l.G8;
                    filteringManager = api.java.lang.Integer.valueOf(iA1);
                    block = 21; continue;
                case 9:
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    iA1 = api.e.l.E8;
                    filteringManager = api.java.lang.Integer.valueOf(iA1);
                    block = 21; continue;
                case 11:
                    filteringManager = ((api.o2.FiltersCatalog) self).v(filteringManager);
                    block = 21; continue;
                case 12:
                    if (i3 != 0) { block = 14; continue; }
                case 13:
                    iA1 = api.e.l.H8;
                    filteringManager = api.java.lang.Integer.valueOf(iA1);
                    block = 21; continue;
                case 14:
                    filteringManager = ((api.o2.FiltersCatalog) self).v(filteringManager);
                    block = 21; continue;
                case 15:
                    if (i2 != 0) { block = 17; continue; }
                case 16:
                    iA1 = api.e.l.F8;
                    filteringManager = api.java.lang.Integer.valueOf(iA1);
                    block = 21; continue;
                case 17:
                    filteringManager = ((api.o2.FiltersCatalog) self).v(filteringManager);
                    block = 21; continue;
                case 18:
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    iA1 = api.e.l.E8;
                    filteringManager = api.java.lang.Integer.valueOf(iA1);
                    block = 21; continue;
                case 20:
                    filteringManager = ((api.o2.FiltersCatalog) self).v(filteringManager);
                case 21:
                    if (filteringManager == null) { block = 26; continue; }
                case 22:
                    iA1 = ((api.java.lang.Number) filteringManager).intValue();
                    iA3 = api.e.l.B8;
                    if (iA1 != iA3) { block = 24; continue; }
                case 23:
                    iA3 = api.e.b.I;
                    block = 25; continue;
                case 24:
                    iA3 = api.e.b.E;
                case 25:
                    o0 = api.o2.SettingText$a.$allocate();
                    o1 = api.o2.SettingText$g.$allocate();
                    i2 = 2;
                    ((api.o2.SettingText$g) o1).$init(iA1, oA2, i2, oA2);
                    ((api.o2.SettingText$a) o0).$init(iA3, o1);
                    oA2 = o0;
                case 26:
                    return oA2;
            }
        }
    }

    /** s(IZLcom/adguard/android/management/filtering/a;)Lo2/t0; */
    public static Object s(Object self, int filterId, int available, Object filteringManager) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (available == 0) { block = 2; continue; }
                case 1:
                    oA2 = api.o2.SettingBehavior$e.$allocate();
                    o0 = ((api.o2.FiltersCatalog) self).m(filterId);
                    o1 = api.o2.SettingBehavior$f.$allocate();
                    o2 = api.o2.FiltersCatalog$e.$allocate();
                    ((api.o2.FiltersCatalog$e) o2).$init(filteringManager, filterId);
                    o3 = api.o2.FiltersCatalog$f.$allocate();
                    ((api.o2.FiltersCatalog$f) o3).$init(filteringManager, filterId);
                    ((api.o2.SettingBehavior$f) o1).$init(o2, o3);
                    ((api.o2.SettingBehavior$e) oA2).$init(o0, o1);
                    block = 3; continue;
                case 2:
                    oA2 = api.o2.SettingBehavior$b.$allocate();
                    oA1 = api.o2.SettingBehavior$f.$allocate();
                    filteringManager = api.o2.FiltersCatalog$g.e;
                    o0 = api.o2.FiltersCatalog$h.e;
                    ((api.o2.SettingBehavior$f) oA1).$init(filteringManager, o0);
                    filteringManager = api.o2.SettingBehavior$c.$allocate();
                    o0 = api.o2.FiltersCatalog$i.e;
                    ((api.o2.SettingBehavior$c) filteringManager).$init(o0);
                    ((api.o2.SettingBehavior$b) oA2).$init(oA1, filteringManager);
                case 3:
                    return oA2;
            }
        }
    }

    /** t(Lcom/adguard/android/management/filtering/a;ILF5/f;)Lo2/F0; */
    public static Object t(Object self, Object filteringManager, int filterId, Object localization) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, oA2 = null;
        int i1 = 0, i3 = 0, i8 = 0, i9 = 0, i10 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    filteringManager = ((api.com.adguard.android.management.filtering.FilteringManager) filteringManager).L3(filterId);
                    filterId = 0;
                    oA2 = null;
                    if (filteringManager == null) { block = 11; continue; }
                case 1:
                    filteringManager = ((api.p1.FilterWithMeta) filteringManager).a();
                    if (filteringManager != null) { block = 3; continue; }
                case 2:
                    block = 11; continue;
                case 3:
                    o0 = api.f7.q.c();
                    o1 = ((api.p1.Filter) filteringManager).getVersion();
                    o1 = api.x3.StringExtensions.e(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o2 = api.o2.SettingText$g.$allocate();
                    i3 = api.e.l.D8;
                    o1 = api.f7.q.e(o1);
                    ((api.o2.SettingText$g) o2).$init(i3, o1);
                    ((api.java.util.List) o0).add(o2);
                case 5:
                    o5 = ((api.p1.Filter) filteringManager).getLastTimeDownloaded();
                    if (o5 == null) { block = 8; continue; }
                case 6:
                    o4 = api.a3.DateFormatter.a;
                    o6 = api.o2.FiltersCatalog.o;
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o7 = localization;
                    filteringManager = api.a3.DateFormatter.c(o4, o5, o6, o7, o8, i9, o10);
                    if (filteringManager == null) { block = 8; continue; }
                case 7:
                    localization = api.o2.SettingText$g.$allocate();
                    i1 = api.e.l.C8;
                    filteringManager = api.f7.q.e(filteringManager);
                    ((api.o2.SettingText$g) localization).$init(i1, filteringManager);
                    ((api.java.util.List) o0).add(localization);
                case 8:
                    filteringManager = api.f7.q.a(o0);
                    iA3 = ((api.java.util.List) filteringManager).isEmpty();
                    if (iA3 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    oA2 = api.o2.SettingText$c.$allocate();
                    localization = "";
                    ((api.o2.SettingText$c) oA2).$init(filteringManager, localization);
                case 11:
                    return oA2;
            }
        }
    }

    /** u(Lcom/adguard/android/model/filter/FilterGroup;)Z */
    public static int u(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    if (arg1 == o0) { block = 4; continue; }
                case 1:
                    o0 = api.com.adguard.android.model.filter.FilterGroup.Privacy;
                    if (arg1 != o0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** v(Ljava/lang/Boolean;)Ljava/lang/Integer; */
    public static Object v(Object self, Object recommended) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Boolean.TRUE;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(recommended, o0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = api.e.l.B8;
                    recommended = api.java.lang.Integer.valueOf(iA1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    recommended = null;
                case 3:
                    return recommended;
            }
        }
    }
}
