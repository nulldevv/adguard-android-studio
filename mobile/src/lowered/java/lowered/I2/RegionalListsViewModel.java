package lowered.I2;

/** RegionalListsViewModel.kt (I2.X) */
public final class RegionalListsViewModel {
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** Lm3/L; */
    public Object singleThread;
    /** LC5/b; */
    public Object configurationHolder;

    /** <init>(Lcom/adguard/android/management/filtering/a;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object filteringManager, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.M5.TelemetryViewModel) self).$init(eventsManager);
        ((api.I2.RegionalListsViewModel) self).filteringManager = filteringManager;
        filteringManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) filteringManager).$init();
        ((api.I2.RegionalListsViewModel) self).configurationLiveData = filteringManager;
        filteringManager = "regional-lists-view-model";
        filteringManager = ((api.m3.Threading) threading).b(filteringManager);
        ((api.I2.RegionalListsViewModel) self).singleThread = filteringManager;
        filteringManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        eventsManager = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) filteringManager).$init(eventsManager, iA3, eventsManager);
        ((api.I2.RegionalListsViewModel) self).configurationHolder = filteringManager;
        return;
    }

    /** c(LI2/X;)Lcom/adguard/android/management/filtering/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.RegionalListsViewModel) arg1).filteringManager;
        return arg1;
    }

    /** d(LI2/X;)Ljava/util/List; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.RegionalListsViewModel) arg1).h();
        return arg1;
    }

    /** e(LI2/X;Lkotlin/jvm/functions/Function1;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.I2.RegionalListsViewModel) arg1).j(arg2);
        return;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.RegionalListsViewModel) self).singleThread;
        o1 = api.I2.RegionalListsViewModel$c.$allocate();
        ((api.I2.RegionalListsViewModel$c) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** g()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.RegionalListsViewModel) self).configurationLiveData;
        return o0;
    }

    /** h()Ljava/util/List; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i3 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.model.filter.FilterGroup.values();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 13; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    o5 = ((api.I2.RegionalListsViewModel) self).filteringManager;
                    o4 = ((api.com.adguard.android.management.filtering.FilteringManager) o5).X5(o4);
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 3:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 12; continue; }
                case 4:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.p1.FilterWithMeta.class);
                    o8 = ((api.p1.FilterWithMeta) o7).a();
                    i8 = ((api.p1.Filter) o8).getRecommended();
                    if (i8 == 0) { block = 3; continue; }
                case 5:
                    o7 = ((api.p1.FilterWithMeta) o7).a();
                    o7 = ((api.p1.Filter) o7).getTags();
                    o7 = ((api.java.lang.Iterable) o7).iterator();
                case 6:
                    i8 = ((api.java.util.Iterator) o7).hasNext();
                    if (i8 == 0) { block = 9; continue; }
                case 7:
                    o8 = ((api.java.util.Iterator) o7).next();
                    o9 = o8;
                    o9 = bridge.Runtime.cast(o9, api.p1.FilterTag.class);
                    i9 = ((api.p1.FilterTag) o9).c();
                    if (i9 == 0) { block = 6; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i8 = 0;
                    o8 = null;
                case 10:
                    if (o8 == null) { block = 3; continue; }
                case 11:
                    ((api.java.util.Collection) o5).add(o6);
                    block = 3; continue;
                case 12:
                    api.f7.q.C(o1, o5);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 13:
                    return o1;
            }
        }
    }

    /** i(Lkotlin/jvm/functions/Function1;)V */
    public static void i(Object self, Object getFiltersTitle) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "getFiltersTitle";
        api.kotlin.jvm.internal.Intrinsics.g(getFiltersTitle, o0);
        o0 = ((api.I2.RegionalListsViewModel) self).singleThread;
        o1 = api.I2.RegionalListsViewModel$d.$allocate();
        ((api.I2.RegionalListsViewModel$d) o1).$init(self, getFiltersTitle);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** j(Lkotlin/jvm/functions/Function1;)V */
    public static void j(Object self, Object getFiltersTitle) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.RegionalListsViewModel) self).h();
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.p1.FilterWithMeta.class);
                    o3 = ((api.p1.FilterWithMeta) o2).a();
                    o3 = ((api.p1.Filter) o3).getLanguageTags();
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.f7.q.x(o3, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 3:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.p1.FilterTag.class);
                    o5 = ((api.p1.FilterTag) o5).b();
                    ((api.java.util.Collection) o4).add(o5);
                    block = 3; continue;
                case 5:
                    o3 = ((api.java.util.Map) o1).get(o4);
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    ((api.java.util.Map) o1).put(o4, o3);
                case 7:
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    ((api.java.util.List) o3).add(o2);
                    block = 1; continue;
                case 8:
                    o0 = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.Map) o1).size();
                    ((api.java.util.ArrayList) o0).$init(i2);
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 9:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (i2 == 0) { block = 18; continue; }
                case 10:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o5 = api.C5.OptionalHolder.$allocate();
                    i6 = 0;
                    o6 = null;
                    ((api.C5.OptionalHolder) o5).$init(o6, i4, o6);
                    o6 = ((api.java.util.Map$Entry) o2).getKey();
                    o6 = ((api.kotlin.jvm.functions.Function1) getFiltersTitle).invoke(o6);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o7 = ((api.java.util.Map$Entry) o2).getValue();
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Iterable.class);
                    i8 = (o2 instanceof api.java.util.Collection ? 1 : 0);
                    if (i8 == 0) { block = 13; continue; }
                case 11:
                    o8 = o2;
                    o8 = bridge.Runtime.cast(o8, api.java.util.Collection.class);
                    i8 = ((api.java.util.Collection) o8).isEmpty();
                    if (i8 == 0) { block = 13; continue; }
                case 12:
                    block = 17; continue;
                case 13:
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 14:
                    i8 = ((api.java.util.Iterator) o2).hasNext();
                    if (i8 == 0) { block = 17; continue; }
                case 15:
                    o8 = ((api.java.util.Iterator) o2).next();
                    o8 = bridge.Runtime.cast(o8, api.p1.FilterWithMeta.class);
                    o8 = ((api.p1.FilterWithMeta) o8).c();
                    i8 = ((api.p1.FilterMeta) o8).a();
                    if (i8 == 0) { block = 14; continue; }
                case 16:
                    i3 = i4;
                case 17:
                    o2 = api.java.lang.Boolean.valueOf(i3);
                    o3 = api.C5.Holder.$allocate();
                    ((api.C5.Holder) o3).$init(o2);
                    o2 = api.I2.RegionalListsViewModel$b.$allocate();
                    ((api.I2.RegionalListsViewModel$b) o2).$init(o6, o7, o3);
                    ((api.C5.OptionalHolder) o5).e(o2);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 9; continue;
                case 18:
                    getFiltersTitle = api.I2.Comparisons$e.$allocate();
                    ((api.I2.Comparisons$e) getFiltersTitle).$init();
                    o1 = api.I2.Comparisons$f.$allocate();
                    ((api.I2.Comparisons$f) o1).$init(getFiltersTitle);
                    getFiltersTitle = api.f7.q.S0(o0, o1);
                    o0 = ((api.I2.RegionalListsViewModel) self).filteringManager;
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getAdBlockingEnabled();
                    o1 = ((api.I2.RegionalListsViewModel) self).filteringManager;
                    i1 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getLanguageSpecificAdBlockingEnabled();
                    o2 = ((api.I2.RegionalListsViewModel) self).configurationHolder;
                    o5 = api.I2.RegionalListsViewModel$a.$allocate();
                    if (i0 == 0) { block = 21; continue; }
                case 19:
                    if (i1 == 0) { block = 21; continue; }
                case 20:
                    i3 = i4;
                case 21:
                    o3 = api.X4.ViewColorStrategyExtensions.j(i3);
                    ((api.I2.RegionalListsViewModel$a) o5).$init(i0, o3, i1, getFiltersTitle);
                    ((api.C5.OptionalHolder) o2).e(o5);
                    getFiltersTitle = ((api.I2.RegionalListsViewModel) self).configurationLiveData;
                    o0 = ((api.I2.RegionalListsViewModel) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) getFiltersTitle).postValue(o0);
                    return;
            }
        }
    }

    /** k(Lkotlin/jvm/functions/Function1;)V */
    public static void k(Object self, Object getFiltersTitle) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "getFiltersTitle";
        api.kotlin.jvm.internal.Intrinsics.g(getFiltersTitle, o0);
        o0 = ((api.I2.RegionalListsViewModel) self).singleThread;
        o1 = api.I2.RegionalListsViewModel$g.$allocate();
        ((api.I2.RegionalListsViewModel$g) o1).$init(self, getFiltersTitle);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** l(ZLkotlin/jvm/functions/Function1;)V */
    public static void l(Object self, int enabled, Object getFiltersTitle) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "getFiltersTitle";
        api.kotlin.jvm.internal.Intrinsics.g(getFiltersTitle, o0);
        o0 = ((api.I2.RegionalListsViewModel) self).singleThread;
        o1 = api.I2.RegionalListsViewModel$h.$allocate();
        ((api.I2.RegionalListsViewModel$h) o1).$init(self, enabled, getFiltersTitle);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** m(Ljava/util/List;Z)V */
    public static void m(Object self, Object filtersWithMeta, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "filtersWithMeta";
        api.kotlin.jvm.internal.Intrinsics.g(filtersWithMeta, o0);
        o0 = ((api.I2.RegionalListsViewModel) self).singleThread;
        o1 = api.I2.RegionalListsViewModel$i.$allocate();
        ((api.I2.RegionalListsViewModel$i) o1).$init(self, filtersWithMeta, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
