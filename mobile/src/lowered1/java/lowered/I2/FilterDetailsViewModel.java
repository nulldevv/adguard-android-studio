package lowered.I2;

/** FilterDetailsViewModel.kt (I2.x) */
public final class FilterDetailsViewModel {
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** Lp0/a; */
    public Object localizationManager;
    /** LK0/a; */
    public Object plusManager;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** Landroidx/lifecycle/MutableLiveData; */
    public Object consentDialogConfigurationLiveData;
    /** LC5/b; */
    public Object configurationHolder;
    /** Lm3/L; */
    public Object singleThread;

    /** <init>(Lcom/adguard/android/management/filtering/a;Lp0/a;LK0/a;Lm3/N;)V */
    public static void initialize(Object self, Object filteringManager, Object localizationManager, Object plusManager, Object threading) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "localizationManager";
        api.kotlin.jvm.internal.Intrinsics.g(localizationManager, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.g(plusManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.I2.FilterDetailsViewModel) self).filteringManager = filteringManager;
        ((api.I2.FilterDetailsViewModel) self).localizationManager = localizationManager;
        ((api.I2.FilterDetailsViewModel) self).plusManager = plusManager;
        filteringManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) filteringManager).$init();
        ((api.I2.FilterDetailsViewModel) self).configurationLiveData = filteringManager;
        filteringManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) filteringManager).$init();
        ((api.I2.FilterDetailsViewModel) self).consentDialogConfigurationLiveData = filteringManager;
        filteringManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        localizationManager = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) filteringManager).$init(localizationManager, iA3, localizationManager);
        ((api.I2.FilterDetailsViewModel) self).configurationHolder = filteringManager;
        filteringManager = "filters-details-view-model";
        filteringManager = ((api.m3.Threading) threading).b(filteringManager);
        ((api.I2.FilterDetailsViewModel) self).singleThread = filteringManager;
        return;
    }

    /** a(LI2/x;)Lcom/adguard/android/management/filtering/a; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.I2.FilterDetailsViewModel) arg1).filteringManager;
        return arg1;
    }

    /** b(LI2/x;I)V */
    public static void b(Object arg1, int arg2) throws Throwable {
        ((api.I2.FilterDetailsViewModel) arg1).g(arg2);
        return;
    }

    /** c(Lp1/d;)Z */
    public static int c(Object self, Object filterWithMeta) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (filterWithMeta == null) { block = 3; continue; }
                case 1:
                    filterWithMeta = ((api.p1.FilterWithMeta) filterWithMeta).a();
                    if (filterWithMeta == null) { block = 3; continue; }
                case 2:
                    filterWithMeta = ((api.p1.Filter) filterWithMeta).getGroup();
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    filterWithMeta = null;
                case 4:
                    if (filterWithMeta != null) { block = 6; continue; }
                case 5:
                    iA1 = -1;
                    block = 7; continue;
                case 6:
                    o0 = api.I2.FilterDetailsViewModel$c.a;
                    iA1 = ((api.java.lang.Enum) filterWithMeta).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                case 7:
                    i0 = 1;
                    switch (iA1) {
                        case -1: block = 16; continue;
                        case 0: block = 8; continue;
                        case 1: block = 15; continue;
                        case 2: block = 15; continue;
                        case 3: block = 15; continue;
                        case 4: block = 11; continue;
                        case 5: block = 10; continue;
                        case 6: block = 9; continue;
                        case 7: block = 9; continue;
                        case 8: block = 16; continue;
                    }
                case 8:
                    filterWithMeta = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) filterWithMeta).$init();
                    throw (Throwable) filterWithMeta;
                case 9:
                    filterWithMeta = ((api.I2.FilterDetailsViewModel) self).filteringManager;
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManager) filterWithMeta).getAnnoyancesBlockingEnabled();
                    block = 16; continue;
                case 10:
                    filterWithMeta = ((api.I2.FilterDetailsViewModel) self).filteringManager;
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManager) filterWithMeta).getStealthModeEnabled();
                    block = 16; continue;
                case 11:
                    filterWithMeta = ((api.I2.FilterDetailsViewModel) self).filteringManager;
                    iA1 = ((api.com.adguard.android.management.filtering.FilteringManager) filterWithMeta).getAdBlockingEnabled();
                    if (iA1 == 0) { block = 14; continue; }
                case 12:
                    filterWithMeta = ((api.I2.FilterDetailsViewModel) self).filteringManager;
                    iA1 = ((api.com.adguard.android.management.filtering.FilteringManager) filterWithMeta).getLanguageSpecificAdBlockingEnabled();
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    block = 16; continue;
                case 14:
                    i0 = 0;
                    o0 = null;
                    block = 16; continue;
                case 15:
                    filterWithMeta = ((api.I2.FilterDetailsViewModel) self).filteringManager;
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManager) filterWithMeta).getAdBlockingEnabled();
                case 16:
                    return i0;
            }
        }
    }

    /** d()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.FilterDetailsViewModel) self).configurationLiveData;
        return o0;
    }

    /** e()Landroidx/lifecycle/MutableLiveData; */
    public static Object getConsentDialogConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.FilterDetailsViewModel) self).consentDialogConfigurationLiveData;
        return o0;
    }

    /** f(I)V */
    public static void f(Object self, int id) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.FilterDetailsViewModel) self).singleThread;
        o1 = api.I2.FilterDetailsViewModel$d.$allocate();
        ((api.I2.FilterDetailsViewModel$d) o1).$init(self, id);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** g(I)V */
    public static void g(Object self, int id) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o11 = null, oA1 = null;
        int i1 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.FilterDetailsViewModel) self).filteringManager;
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).L3(id);
                    o0 = ((api.I2.FilterDetailsViewModel) self).filteringManager;
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).t0(id);
                    o0 = ((api.I2.FilterDetailsViewModel) self).configurationHolder;
                    o1 = ((api.I2.FilterDetailsViewModel) self).localizationManager;
                    o4 = ((api.p0.LocalizationManager) o1).P0(id);
                    if (o2 == null) { block = 13; continue; }
                case 1:
                    oA1 = ((api.p1.FilterWithMeta) o2).a();
                    if (oA1 == null) { block = 13; continue; }
                case 2:
                    oA1 = ((api.p1.Filter) oA1).getTags();
                    if (oA1 == null) { block = 13; continue; }
                case 3:
                    o1 = api.f7.L.c();
                    oA1 = ((api.java.lang.Iterable) oA1).iterator();
                case 4:
                    i5 = ((api.java.util.Iterator) oA1).hasNext();
                    if (i5 == 0) { block = 10; continue; }
                case 5:
                    o5 = ((api.java.util.Iterator) oA1).next();
                    if (o5 != null) { block = 7; continue; }
                case 6:
                    block = 4; continue;
                case 7:
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.p1.FilterTag.class);
                    o7 = ((api.I2.FilterDetailsViewModel) self).localizationManager;
                    i6 = ((api.p1.FilterTag) o6).a();
                    o6 = ((api.p0.LocalizationManager) o7).j0(i6);
                    if (o6 != null) { block = 9; continue; }
                case 8:
                    block = 4; continue;
                case 9:
                    ((api.java.util.Map) o1).put(o5, o6);
                    block = 4; continue;
                case 10:
                    oA1 = api.f7.L.b(o1);
                    if (oA1 != null) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o5 = oA1;
                    block = 14; continue;
                case 13:
                    oA1 = api.f7.L.h();
                    block = 12; continue;
                case 14:
                    oA1 = ((api.I2.FilterDetailsViewModel) self).plusManager;
                    o1 = api.K0.PlusManager$a$a.a;
                    i6 = 2;
                    i7 = 0;
                    o7 = null;
                    oA1 = api.K0.PlusManager$b.a(oA1, o1, o7, i6, o7);
                    i6 = api.M0.PlusStateExtensions.a(oA1);
                    oA1 = ((api.I2.FilterDetailsViewModel) self).filteringManager;
                    i7 = ((api.com.adguard.android.management.filtering.FilteringManager) oA1).getAdBlockingEnabled();
                    oA1 = ((api.I2.FilterDetailsViewModel) self).filteringManager;
                    i8 = ((api.com.adguard.android.management.filtering.FilteringManager) oA1).getLanguageSpecificAdBlockingEnabled();
                    oA1 = ((api.I2.FilterDetailsViewModel) self).filteringManager;
                    i9 = ((api.com.adguard.android.management.filtering.FilteringManager) oA1).getAnnoyancesBlockingEnabled();
                    oA1 = ((api.I2.FilterDetailsViewModel) self).filteringManager;
                    i10 = ((api.com.adguard.android.management.filtering.FilteringManager) oA1).getStealthModeEnabled();
                    id = ((api.I2.FilterDetailsViewModel) self).c(o2);
                    if (id == 0) { block = 19; continue; }
                case 15:
                    if (o2 == null) { block = 19; continue; }
                case 16:
                    oA1 = ((api.p1.FilterWithMeta) o2).c();
                    if (oA1 == null) { block = 19; continue; }
                case 17:
                    id = ((api.p1.FilterMeta) oA1).a();
                    i1 = 1;
                    if (id != i1) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    i1 = 0;
                    o1 = null;
                case 20:
                    o11 = api.X4.ViewColorStrategyExtensions.j(i1);
                    oA1 = api.I2.FilterDetailsViewModel$a.$allocate();
                    o1 = oA1;
                    ((api.I2.FilterDetailsViewModel$a) o1).$init(o2, o3, o4, o5, i6, i7, i8, i9, i10, o11);
                    ((api.C5.OptionalHolder) o0).e(oA1);
                    oA1 = ((api.I2.FilterDetailsViewModel) self).configurationLiveData;
                    o0 = ((api.I2.FilterDetailsViewModel) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) oA1).postValue(o0);
                    return;
            }
        }
    }

    /** h(Lp1/d;)V */
    public static void h(Object self, Object filterWithMeta) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterWithMeta";
        api.kotlin.jvm.internal.Intrinsics.g(filterWithMeta, o0);
        o0 = ((api.I2.FilterDetailsViewModel) self).singleThread;
        o1 = api.I2.FilterDetailsViewModel$e.$allocate();
        ((api.I2.FilterDetailsViewModel$e) o1).$init(self, filterWithMeta);
        filterWithMeta = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) filterWithMeta).c();
        return;
    }

    /** i(I)V */
    public static void i(Object self, int id) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.FilterDetailsViewModel) self).singleThread;
        o1 = api.I2.FilterDetailsViewModel$f.$allocate();
        ((api.I2.FilterDetailsViewModel$f) o1).$init(self, id);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** j(Lp1/d;)V */
    public static void j(Object self, Object filterWithMeta) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterWithMeta";
        api.kotlin.jvm.internal.Intrinsics.g(filterWithMeta, o0);
        o0 = ((api.I2.FilterDetailsViewModel) self).singleThread;
        o1 = api.I2.FilterDetailsViewModel$g.$allocate();
        ((api.I2.FilterDetailsViewModel$g) o1).$init(self, filterWithMeta);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** k(Ljava/util/List;)V */
    public static void k(Object self, Object filterIds) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterIds";
        api.kotlin.jvm.internal.Intrinsics.g(filterIds, o0);
        o0 = ((api.I2.FilterDetailsViewModel) self).singleThread;
        o1 = api.I2.FilterDetailsViewModel$h.$allocate();
        ((api.I2.FilterDetailsViewModel$h) o1).$init(self, filterIds);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** l(Lp1/d;Z)V */
    public static void l(Object self, Object filterWithMeta, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filterWithMeta";
        api.kotlin.jvm.internal.Intrinsics.g(filterWithMeta, o0);
        o0 = ((api.I2.FilterDetailsViewModel) self).singleThread;
        o1 = api.I2.FilterDetailsViewModel$i.$allocate();
        ((api.I2.FilterDetailsViewModel$i) o1).$init(self, filterWithMeta, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** m(I)V */
    public static void m(Object self, int id) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.FilterDetailsViewModel) self).singleThread;
        o1 = api.I2.FilterDetailsViewModel$j.$allocate();
        ((api.I2.FilterDetailsViewModel$j) o1).$init(self, id);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** n(I)V */
    public static void n(Object self, int id) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.FilterDetailsViewModel) self).singleThread;
        o1 = api.I2.FilterDetailsViewModel$k.$allocate();
        ((api.I2.FilterDetailsViewModel$k) o1).$init(self, id);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** o(IZ)V */
    public static void o(Object self, int id, int trusted) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.FilterDetailsViewModel) self).singleThread;
        o1 = api.I2.FilterDetailsViewModel$l.$allocate();
        ((api.I2.FilterDetailsViewModel$l) o1).$init(self, id, trusted);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
