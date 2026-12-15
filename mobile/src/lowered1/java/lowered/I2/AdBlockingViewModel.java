package lowered.I2;

/** AdBlockingViewModel.kt (I2.d) */
public final class AdBlockingViewModel {
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** LK0/a; */
    public Object plusManager;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** LC5/b; */
    public Object configurationHolder;
    /** Lm3/L; */
    public Object singleThread;

    /** <init>(Lcom/adguard/android/management/filtering/a;LK0/a;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object filteringManager, Object plusManager, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.g(plusManager, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.M5.TelemetryViewModel) self).$init(eventsManager);
        ((api.I2.AdBlockingViewModel) self).filteringManager = filteringManager;
        ((api.I2.AdBlockingViewModel) self).plusManager = plusManager;
        filteringManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) filteringManager).$init();
        ((api.I2.AdBlockingViewModel) self).configurationLiveData = filteringManager;
        filteringManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        plusManager = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) filteringManager).$init(plusManager, iA3, plusManager);
        ((api.I2.AdBlockingViewModel) self).configurationHolder = filteringManager;
        filteringManager = "ad-blocking-view-model";
        filteringManager = ((api.m3.Threading) threading).b(filteringManager);
        ((api.I2.AdBlockingViewModel) self).singleThread = filteringManager;
        return;
    }

    /** c(LI2/d;)Lcom/adguard/android/management/filtering/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.AdBlockingViewModel) arg1).filteringManager;
        return arg1;
    }

    /** d(LI2/d;)V */
    public static void d(Object arg1) throws Throwable {
        ((api.I2.AdBlockingViewModel) arg1).g();
        return;
    }

    /** e()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AdBlockingViewModel) self).configurationLiveData;
        return o0;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AdBlockingViewModel) self).singleThread;
        o1 = api.I2.AdBlockingViewModel$b.$allocate();
        ((api.I2.AdBlockingViewModel$b) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AdBlockingViewModel) self).filteringManager;
                    i1 = 2;
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).L3(i1);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.p1.FilterWithMeta) o0).c();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.p1.FilterMeta) o0).a();
                    if (i0 != i2) { block = 4; continue; }
                case 3:
                    i0 = i2;
                    block = 5; continue;
                case 4:
                    i0 = i1;
                case 5:
                    o3 = ((api.I2.AdBlockingViewModel) self).filteringManager;
                    i4 = 11;
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManager) o3).L3(i4);
                    if (o3 == null) { block = 9; continue; }
                case 6:
                    o3 = ((api.p1.FilterWithMeta) o3).c();
                    if (o3 == null) { block = 9; continue; }
                case 7:
                    i3 = ((api.p1.FilterMeta) o3).a();
                    if (i3 != i2) { block = 9; continue; }
                case 8:
                    i3 = i2;
                    block = 10; continue;
                case 9:
                    i3 = i1;
                case 10:
                    o4 = ((api.I2.AdBlockingViewModel) self).filteringManager;
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManager) o4).getAdBlockingEnabled();
                    o4 = ((api.I2.AdBlockingViewModel) self).plusManager;
                    i5 = 3;
                    i7 = 0;
                    o7 = null;
                    o4 = api.K0.PlusManager$b.a(o4, o7, o7, i5, o7);
                    i4 = api.M0.PlusStateExtensions.a(o4);
                    o5 = ((api.I2.AdBlockingViewModel) self).filteringManager;
                    o7 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    o5 = ((api.com.adguard.android.management.filtering.FilteringManager) o5).X5(o7);
                    o7 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o7).$init();
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 11:
                    i8 = ((api.java.util.Iterator) o5).hasNext();
                    if (i8 == 0) { block = 14; continue; }
                case 12:
                    o8 = ((api.java.util.Iterator) o5).next();
                    o9 = o8;
                    o9 = bridge.Runtime.cast(o9, api.p1.FilterWithMeta.class);
                    if (i4 == 0) { block = 11; continue; }
                case 13:
                    ((api.java.util.Collection) o7).add(o8);
                    block = 11; continue;
                case 14:
                    o4 = ((api.I2.AdBlockingViewModel) self).configurationHolder;
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    if (i3 == 0) { block = 17; continue; }
                case 16:
                    i1 = i2;
                case 17:
                    o0 = ((api.I2.AdBlockingViewModel) self).filteringManager;
                    i8 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getLanguageSpecificAdBlockingEnabled();
                    o0 = ((api.I2.AdBlockingViewModel) self).filteringManager;
                    o3 = api.com.adguard.android.model.filter.FilterGroup.Ads;
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).X5(o3);
                    o3 = ((api.I2.AdBlockingViewModel) self).filteringManager;
                    o5 = api.com.adguard.android.model.filter.FilterGroup.Other;
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManager) o3).X5(o5);
                    o0 = api.f7.q.H0(o0, o3);
                    o0 = api.f7.q.H0(o0, o7);
                    o3 = ((api.I2.AdBlockingViewModel) self).filteringManager;
                    o5 = api.com.adguard.android.model.filter.FilterGroup.Language;
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManager) o3).X5(o5);
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 18:
                    i7 = ((api.java.util.Iterator) o3).hasNext();
                    if (i7 == 0) { block = 21; continue; }
                case 19:
                    o7 = ((api.java.util.Iterator) o3).next();
                    o9 = o7;
                    o9 = bridge.Runtime.cast(o9, api.p1.FilterWithMeta.class);
                    o9 = ((api.p1.FilterWithMeta) o9).a();
                    i9 = ((api.p1.Filter) o9).getRecommended();
                    i9 = i9 ^ i2;
                    if (i9 == 0) { block = 18; continue; }
                case 20:
                    ((api.java.util.Collection) o5).add(o7);
                    block = 18; continue;
                case 21:
                    o0 = api.f7.q.H0(o0, o5);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 22:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 26; continue; }
                case 23:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.p1.FilterWithMeta.class);
                    o7 = api.com.adguard.android.management.filtering.FilteringManager.b;
                    o7 = ((api.com.adguard.android.management.filtering.FilteringManager$b) o7).b();
                    i9 = ((api.p1.FilterWithMeta) o5).b();
                    o9 = api.java.lang.Integer.valueOf(i9);
                    i7 = ((api.java.util.List) o7).contains(o9);
                    if (i7 != 0) { block = 22; continue; }
                case 24:
                    o5 = ((api.p1.FilterWithMeta) o5).c();
                    i5 = ((api.p1.FilterMeta) o5).a();
                    if (i5 == 0) { block = 22; continue; }
                case 25:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 22; continue;
                case 26:
                    o0 = api.x3.CollectionExtensions.b(o2);
                    o9 = o0;
                    o9 = bridge.Runtime.cast(o9, api.java.util.List.class);
                    o10 = api.X4.ViewColorStrategyExtensions.j(i6);
                    o0 = api.I2.AdBlockingViewModel$a.$allocate();
                    o5 = o0;
                    i7 = i1;
                    ((api.I2.AdBlockingViewModel$a) o5).$init(i6, i7, i8, o9, o10);
                    ((api.C5.OptionalHolder) o4).e(o0);
                    o0 = ((api.I2.AdBlockingViewModel) self).configurationLiveData;
                    o1 = ((api.I2.AdBlockingViewModel) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
            }
        }
    }

    /** h(Z)V */
    public static void h(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AdBlockingViewModel) self).singleThread;
        o1 = api.I2.AdBlockingViewModel$c.$allocate();
        ((api.I2.AdBlockingViewModel$c) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** i(Z)V */
    public static void i(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AdBlockingViewModel) self).singleThread;
        o1 = api.I2.AdBlockingViewModel$d.$allocate();
        ((api.I2.AdBlockingViewModel$d) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** j(Z)V */
    public static void j(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AdBlockingViewModel) self).singleThread;
        o1 = api.I2.AdBlockingViewModel$e.$allocate();
        ((api.I2.AdBlockingViewModel$e) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
