package lowered.I2;

/** FiltersGroupViewModel.kt (I2.z) */
public final class FiltersGroupViewModel {
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** Lp0/a; */
    public Object localizationManager;
    /** LK0/a; */
    public Object plusManager;
    /** Ll4/c; */
    public Object fsAdapter;
    /** Landroidx/lifecycle/MutableLiveData; */
    public Object consentDialogConfigurationLiveData;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** LC5/b; */
    public Object configurationHolder;
    /** Ljava/util/Map; */
    public Object initialFiltersOrderMap;
    /** Lm3/L; */
    public Object singleThread;

    /** <init>(Lcom/adguard/android/management/filtering/a;Lp0/a;LK0/a;Ll4/c;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object filteringManager, Object localizationManager, Object plusManager, Object fsAdapter, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "localizationManager";
        api.kotlin.jvm.internal.Intrinsics.g(localizationManager, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.g(plusManager, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(fsAdapter, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.M5.TelemetryViewModel) self).$init(eventsManager);
        ((api.I2.FiltersGroupViewModel) self).filteringManager = filteringManager;
        ((api.I2.FiltersGroupViewModel) self).localizationManager = localizationManager;
        ((api.I2.FiltersGroupViewModel) self).plusManager = plusManager;
        ((api.I2.FiltersGroupViewModel) self).fsAdapter = fsAdapter;
        filteringManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) filteringManager).$init();
        ((api.I2.FiltersGroupViewModel) self).consentDialogConfigurationLiveData = filteringManager;
        filteringManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) filteringManager).$init();
        ((api.I2.FiltersGroupViewModel) self).configurationLiveData = filteringManager;
        filteringManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        localizationManager = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) filteringManager).$init(localizationManager, iA3, localizationManager);
        ((api.I2.FiltersGroupViewModel) self).configurationHolder = filteringManager;
        filteringManager = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) filteringManager).$init();
        ((api.I2.FiltersGroupViewModel) self).initialFiltersOrderMap = filteringManager;
        filteringManager = "filters-group";
        filteringManager = ((api.m3.Threading) threading).b(filteringManager);
        ((api.I2.FiltersGroupViewModel) self).singleThread = filteringManager;
        return;
    }

    /** c(LI2/z;Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.I2.FiltersGroupViewModel) arg1).h(arg2);
        return arg1;
    }

    /** d(LI2/z;)Lcom/adguard/android/management/filtering/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.FiltersGroupViewModel) arg1).filteringManager;
        return arg1;
    }

    /** e(LI2/z;Lcom/adguard/android/model/filter/FilterGroup;Z)V */
    public static void e(Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.I2.FiltersGroupViewModel) arg1).o(arg2, arg3);
        return;
    }

    /** f(LD/a;Z)V */
    public static void f(Object self, Object filterInfo, int trusted) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterInfo";
        api.kotlin.jvm.internal.Intrinsics.g(filterInfo, o0);
        o0 = ((api.I2.FiltersGroupViewModel) self).singleThread;
        o1 = api.I2.FiltersGroupViewModel$d.$allocate();
        ((api.I2.FiltersGroupViewModel$d) o1).$init(self, filterInfo, trusted);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** g(Lp1/d;ILjava/lang/String;)V */
    public static void g(Object self, Object filterWithMeta, int index, Object filterBody) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterWithMeta";
        api.kotlin.jvm.internal.Intrinsics.g(filterWithMeta, o0);
        o0 = "filterBody";
        api.kotlin.jvm.internal.Intrinsics.g(filterBody, o0);
        o0 = ((api.I2.FiltersGroupViewModel) self).singleThread;
        o1 = api.I2.FiltersGroupViewModel$e.$allocate();
        ((api.I2.FiltersGroupViewModel$e) o1).$init(self, filterWithMeta, index, filterBody);
        filterWithMeta = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) filterWithMeta).c();
        return;
    }

    /** h(Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.FiltersGroupViewModel) self).m();
                    o1 = ((api.I2.FiltersGroupViewModel) self).fsAdapter;
                    o2 = ((api.I2.FiltersGroupViewModel) self).m();
                    o1 = ((api.l4.FileSystemAdapter) o1).k(o2);
                    url = api.android.net.Uri.parse(url);
                    o2 = ((api.I2.FiltersGroupViewModel) self).fsAdapter;
                    url = ((api.l4.FileSystemAdapter) o2).c(url);
                    i2 = 0;
                    o2 = null;
                    if (url == null) { block = 12; continue; }
                case 1:
                    try {
                        o3 = api.N8.Charsets.b;
                        o4 = api.java.io.InputStreamReader.$allocate();
                        ((api.java.io.InputStreamReader) o4).$init(url, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o3 = api.q7.ReadWrite$o.f(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        api.q7.Closeable.a(o4, o2);
                        o4 = ((api.I2.FiltersGroupViewModel) self).fsAdapter;
                        ((api.l4.FileSystemAdapter) o4).j(o1, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    api.q7.Closeable.a(url, o2);
                    block = 12; continue;
                case 5:
                    o0 = caughtError;
                    block = 10; continue;
                case 6:
                    o0 = caughtError;
                case 7:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    o1 = caughtError;
                case 9:
                    try {
                        api.q7.Closeable.a(o4, o0);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    o1 = caughtError;
                    api.q7.Closeable.a(url, o0);
                    throw (Throwable) o1;
                case 12:
                    iA1 = 0;
                    url = null;
                    i1 = 2;
                    o3 = "://";
                    iA1 = api.N8.o.P(o0, o3, iA1, i1, o2);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    url = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) url).$init();
                    o1 = "file://";
                    ((api.java.lang.StringBuilder) url).append(o1);
                    ((api.java.lang.StringBuilder) url).append(o0);
                    o0 = ((api.java.lang.StringBuilder) url).$toString();
                case 15:
                    return o0;
            }
        }
    }

    /** i(ZLcom/adguard/android/model/filter/FilterGroup;)Z */
    public static int i(Object self, int fullFunctionalityAvailable, Object filterGroup) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.I2.FiltersGroupViewModel$c.a;
                    iA2 = ((api.java.lang.Enum) filterGroup).ordinal();
                    iA2 = ((int[]) o0)[iA2];
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    switch (iA2) {
                        case 1: block = 13; continue;
                        case 2: block = 13; continue;
                        case 3: block = 10; continue;
                        case 4: block = 9; continue;
                        case 5: block = 9; continue;
                        case 6: block = 6; continue;
                        case 7: block = 3; continue;
                        case 8: block = 2; continue;
                    }
                case 1:
                    oA1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) oA1).$init();
                    throw (Throwable) oA1;
                case 2:
                    i0 = i1;
                    block = 14; continue;
                case 3:
                    filterGroup = ((api.I2.FiltersGroupViewModel) self).filteringManager;
                    iA2 = ((api.com.adguard.android.management.filtering.FilteringManager) filterGroup).getStealthModeEnabled();
                    if (iA2 == 0) { block = 14; continue; }
                case 4:
                    if (fullFunctionalityAvailable == 0) { block = 14; continue; }
                case 5:
                    block = 2; continue;
                case 6:
                    filterGroup = ((api.I2.FiltersGroupViewModel) self).filteringManager;
                    iA2 = ((api.com.adguard.android.management.filtering.FilteringManager) filterGroup).getAdBlockingEnabled();
                    if (iA2 == 0) { block = 14; continue; }
                case 7:
                    if (fullFunctionalityAvailable == 0) { block = 14; continue; }
                case 8:
                    block = 2; continue;
                case 9:
                    oA1 = ((api.I2.FiltersGroupViewModel) self).filteringManager;
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManager) oA1).getAnnoyancesBlockingEnabled();
                    block = 14; continue;
                case 10:
                    oA1 = ((api.I2.FiltersGroupViewModel) self).filteringManager;
                    fullFunctionalityAvailable = ((api.com.adguard.android.management.filtering.FilteringManager) oA1).getAdBlockingEnabled();
                    if (fullFunctionalityAvailable == 0) { block = 14; continue; }
                case 11:
                    oA1 = ((api.I2.FiltersGroupViewModel) self).filteringManager;
                    fullFunctionalityAvailable = ((api.com.adguard.android.management.filtering.FilteringManager) oA1).getLanguageSpecificAdBlockingEnabled();
                    if (fullFunctionalityAvailable == 0) { block = 14; continue; }
                case 12:
                    block = 2; continue;
                case 13:
                    oA1 = ((api.I2.FiltersGroupViewModel) self).filteringManager;
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManager) oA1).getAdBlockingEnabled();
                case 14:
                    return i0;
            }
        }
    }

    /** j()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.FiltersGroupViewModel) self).configurationLiveData;
        return o0;
    }

    /** k()Landroidx/lifecycle/MutableLiveData; */
    public static Object getConsentDialogConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.FiltersGroupViewModel) self).consentDialogConfigurationLiveData;
        return o0;
    }

    /** l(Lp1/a;)Ljava/lang/String; */
    public static Object l(Object self, Object filter) throws Throwable {
        Object o0 = null;
        o0 = "filter";
        api.kotlin.jvm.internal.Intrinsics.g(filter, o0);
        o0 = ((api.I2.FiltersGroupViewModel) self).localizationManager;
        filter = api.t2.FilterExtensions.c(o0, filter);
        return filter;
    }

    /** m()Ljava/lang/String; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.FiltersGroupViewModel) self).fsAdapter;
        o0 = ((api.l4.FileSystemAdapter) o0).b();
        o0 = ((api.l4.Url) o0).a();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = "/temp_filter";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        return o0;
    }

    /** n(Lcom/adguard/android/model/filter/FilterGroup;)V */
    public static void n(Object self, Object filterGroup) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterGroup";
        api.kotlin.jvm.internal.Intrinsics.g(filterGroup, o0);
        o0 = ((api.I2.FiltersGroupViewModel) self).singleThread;
        o1 = api.I2.FiltersGroupViewModel$f.$allocate();
        ((api.I2.FiltersGroupViewModel$f) o1).$init(self, filterGroup);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** o(Lcom/adguard/android/model/filter/FilterGroup;Z)V */
    public static void o(Object self, Object filterGroup, int showErrorSnack) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o8 = null, o10 = null, oA2 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i7 = ((api.I2.FiltersGroupViewModel) self).q();
                    o0 = ((api.I2.FiltersGroupViewModel) self).filteringManager;
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).X5(filterGroup);
                    o1 = ((api.I2.FiltersGroupViewModel) self).initialFiltersOrderMap;
                    o2 = ((api.java.util.Map) o1).get(filterGroup);
                    if (o2 != null) { block = 5; continue; }
                case 1:
                    o2 = api.I2.Comparisons$g.$allocate();
                    ((api.I2.Comparisons$g) o2).$init();
                    o3 = api.I2.Comparisons$h.$allocate();
                    ((api.I2.Comparisons$h) o3).$init(o2);
                    o2 = api.f7.q.S0(o0, o3);
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o2, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 2:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.p1.FilterWithMeta.class);
                    o4 = ((api.p1.FilterWithMeta) o4).a();
                    i4 = ((api.p1.Filter) o4).getId();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    ((api.java.util.Collection) o3).add(o4);
                    block = 2; continue;
                case 4:
                    ((api.java.util.Map) o1).put(filterGroup, o3);
                    o2 = o3;
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    o1 = api.I2.Comparisons$i$z$i.$allocate();
                    ((api.I2.Comparisons$i$z$i) o1).$init(o2);
                    o2 = api.f7.q.S0(o0, o1);
                    o10 = api.I2.FiltersGroupViewModel$a.$allocate();
                    o0 = ((api.I2.FiltersGroupViewModel) self).filteringManager;
                    i3 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getAdBlockingEnabled();
                    o0 = ((api.I2.FiltersGroupViewModel) self).filteringManager;
                    i4 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getAnnoyancesBlockingEnabled();
                    o0 = ((api.I2.FiltersGroupViewModel) self).filteringManager;
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getLanguageSpecificAdBlockingEnabled();
                    o0 = ((api.I2.FiltersGroupViewModel) self).filteringManager;
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getStealthModeEnabled();
                    i0 = ((api.I2.FiltersGroupViewModel) self).i(i7, filterGroup);
                    o8 = api.X4.ViewColorStrategyExtensions.j(i0);
                    o0 = o10;
                    o1 = filterGroup;
                    i9 = showErrorSnack;
                    ((api.I2.FiltersGroupViewModel$a) o0).$init(o1, o2, i3, i4, i5, i6, i7, o8, i9);
                    filterGroup = ((api.I2.FiltersGroupViewModel) self).configurationHolder;
                    ((api.C5.OptionalHolder) filterGroup).e(o10);
                    filterGroup = ((api.I2.FiltersGroupViewModel) self).configurationLiveData;
                    oA2 = ((api.I2.FiltersGroupViewModel) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) filterGroup).postValue(oA2);
                    return;
            }
        }
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.M5.ViewModel) self).onCleared();
        o0 = ((api.I2.FiltersGroupViewModel) self).fsAdapter;
        o1 = ((api.I2.FiltersGroupViewModel) self).m();
        o1 = api.android.net.Uri.parse(o1);
        ((api.l4.FileSystemAdapter) o0).l(o1);
        return;
    }

    /** p(Ljava/lang/String;)V */
    public static void p(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = ((api.I2.FiltersGroupViewModel) self).singleThread;
        o1 = api.I2.FiltersGroupViewModel$j.$allocate();
        ((api.I2.FiltersGroupViewModel$j) o1).$init(url, self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** q()Z */
    public static int q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        o0 = ((api.I2.FiltersGroupViewModel) self).plusManager;
        o1 = api.K0.PlusManager$a$a.a;
        i2 = 0;
        o2 = null;
        i3 = 2;
        o0 = api.K0.PlusManager$b.a(o0, o1, o2, i3, o2);
        i0 = api.M0.PlusStateExtensions.a(o0);
        return i0;
    }

    /** r(Lp1/d;)LD/c; */
    public static Object r(Object self, Object filterWithMeta) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterWithMeta";
        api.kotlin.jvm.internal.Intrinsics.g(filterWithMeta, o0);
        o0 = ((api.I2.FiltersGroupViewModel) self).singleThread;
        o1 = api.I2.FiltersGroupViewModel$k.$allocate();
        ((api.I2.FiltersGroupViewModel$k) o1).$init(self, filterWithMeta);
        filterWithMeta = api.m3.WorkExecutor$Q.a(o0, o1);
        filterWithMeta = ((api.m3.Future) filterWithMeta).c();
        filterWithMeta = bridge.Runtime.cast(filterWithMeta, api.D.FilterRemovalResult.class);
        return filterWithMeta;
    }

    /** s(Lcom/adguard/android/model/filter/FilterGroup;)V */
    public static void s(Object self, Object filterGroup) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterGroup";
        api.kotlin.jvm.internal.Intrinsics.g(filterGroup, o0);
        o0 = ((api.I2.FiltersGroupViewModel) self).singleThread;
        o1 = api.I2.FiltersGroupViewModel$l.$allocate();
        ((api.I2.FiltersGroupViewModel$l) o1).$init(self, filterGroup);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** t(Lcom/adguard/android/model/filter/FilterGroup;)V */
    public static void t(Object self, Object filterGroup) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterGroup";
        api.kotlin.jvm.internal.Intrinsics.g(filterGroup, o0);
        o0 = ((api.I2.FiltersGroupViewModel) self).singleThread;
        o1 = api.I2.FiltersGroupViewModel$m.$allocate();
        ((api.I2.FiltersGroupViewModel$m) o1).$init(self, filterGroup);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** u(Ljava/util/List;)V */
    public static void u(Object self, Object filterIds) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterIds";
        api.kotlin.jvm.internal.Intrinsics.g(filterIds, o0);
        o0 = ((api.I2.FiltersGroupViewModel) self).singleThread;
        o1 = api.I2.FiltersGroupViewModel$n.$allocate();
        ((api.I2.FiltersGroupViewModel$n) o1).$init(self, filterIds);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** v(Lcom/adguard/android/model/filter/FilterGroup;Lp1/d;Z)V */
    public static void v(Object self, Object filterGroup, Object filterWithMeta, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterGroup";
        api.kotlin.jvm.internal.Intrinsics.g(filterGroup, o0);
        o0 = "filterWithMeta";
        api.kotlin.jvm.internal.Intrinsics.g(filterWithMeta, o0);
        o0 = ((api.I2.FiltersGroupViewModel) self).singleThread;
        o1 = api.I2.FiltersGroupViewModel$o.$allocate();
        ((api.I2.FiltersGroupViewModel$o) o1).$init(self, filterWithMeta, enabled, filterGroup);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** w(Lcom/adguard/android/model/filter/FilterGroup;)V */
    public static void w(Object self, Object filterGroup) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterGroup";
        api.kotlin.jvm.internal.Intrinsics.g(filterGroup, o0);
        o0 = ((api.I2.FiltersGroupViewModel) self).singleThread;
        o1 = api.I2.FiltersGroupViewModel$p.$allocate();
        ((api.I2.FiltersGroupViewModel$p) o1).$init(self, filterGroup);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** x(Lcom/adguard/android/model/filter/FilterGroup;)V */
    public static void x(Object self, Object filterGroup) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterGroup";
        api.kotlin.jvm.internal.Intrinsics.g(filterGroup, o0);
        o0 = ((api.I2.FiltersGroupViewModel) self).singleThread;
        o1 = api.I2.FiltersGroupViewModel$q.$allocate();
        ((api.I2.FiltersGroupViewModel$q) o1).$init(self, filterGroup);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
