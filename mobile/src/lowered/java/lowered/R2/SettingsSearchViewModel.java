package lowered.R2;

/** SettingsSearchViewModel.kt (R2.c) */
public final class SettingsSearchViewModel {
    /** Lq2/e; */
    public Object textResolver;
    /** Lq2/d; */
    public Object overlay;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** LC5/b; */
    public Object configurationHolder;
    /** Ljava/util/LinkedHashMap; */
    public Object settings;
    /** Ljava/util/List; */
    public Object lastEmitted;
    public String query;

    /** <init>(Lq2/e;Lq2/d;Lo2/I0;Lm3/e;LJ3/t;Lo2/l;Lm3/N;)V */
    public static void initialize(Object self, Object textResolver, Object overlay, Object registry, Object bus, Object eventsManager, Object store, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "textResolver";
        api.kotlin.jvm.internal.Intrinsics.g(textResolver, o0);
        o0 = "overlay";
        api.kotlin.jvm.internal.Intrinsics.g(overlay, o0);
        o0 = "registry";
        api.kotlin.jvm.internal.Intrinsics.g(registry, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "store";
        api.kotlin.jvm.internal.Intrinsics.g(store, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o6 = api.R2.SettingsSearchViewModel$a.$allocate();
        ((api.R2.SettingsSearchViewModel$a) o6).$init(registry, store);
        o5 = "settings-search-view-model";
        o1 = self;
        o2 = eventsManager;
        o3 = bus;
        o4 = store;
        o7 = threading;
        ((api.I2.CatalogViewModel) o1).$init(o2, o3, o4, o5, o6, o7);
        ((api.R2.SettingsSearchViewModel) self).textResolver = textResolver;
        ((api.R2.SettingsSearchViewModel) self).overlay = overlay;
        textResolver = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) textResolver).$init();
        ((api.R2.SettingsSearchViewModel) self).configurationLiveData = textResolver;
        textResolver = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        overlay = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) textResolver).$init(overlay, iA3, overlay);
        ((api.R2.SettingsSearchViewModel) self).configurationHolder = textResolver;
        textResolver = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) textResolver).$init();
        ((api.R2.SettingsSearchViewModel) self).settings = textResolver;
        textResolver = "";
        ((api.R2.SettingsSearchViewModel) self).query = textResolver;
        return;
    }

    /** g(LR2/c;Ljava/util/List;)Ljava/util/List; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.R2.SettingsSearchViewModel) arg1).l(arg2);
        return arg1;
    }

    /** h(LR2/c;)LC5/b; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.R2.SettingsSearchViewModel) arg1).configurationHolder;
        return arg1;
    }

    /** i(LR2/c;)Ljava/lang/String; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.R2.SettingsSearchViewModel) arg1).query;
        return arg1;
    }

    /** j(LR2/c;)Ljava/util/LinkedHashMap; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.R2.SettingsSearchViewModel) arg1).settings;
        return arg1;
    }

    /** k(LR2/c;Ljava/lang/String;)V */
    public static void k(Object arg1, Object arg2) throws Throwable {
        ((api.R2.SettingsSearchViewModel) arg1).query = arg2;
        return;
    }

    /** e(Lo2/n;)V */
    public static void e(Object self, Object updated) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "updated";
                    api.kotlin.jvm.internal.Intrinsics.g(updated, o0);
                    o0 = ((api.o2.CatalogSupplyUpdated) updated).b();
                    i1 = 10;
                    i1 = api.f7.q.x(o0, i1);
                    i1 = api.f7.L.d(i1);
                    i2 = 16;
                    i1 = api.z7.l.c(i1, i2);
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.o2.CatalogRow.class);
                    o3 = ((api.o2.CatalogRow) o3).a();
                    o3 = ((api.o2.SettingDescriptor) o3).getKey();
                    ((api.java.util.Map) o2).put(o3, o1);
                    block = 1; continue;
                case 3:
                    i0 = ((api.o2.CatalogSupplyUpdated) updated).c();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.R2.SettingsSearchViewModel) self).settings;
                    ((api.java.util.LinkedHashMap) o1).clear();
                case 5:
                    updated = ((api.o2.CatalogSupplyUpdated) updated).a();
                    updated = ((api.java.lang.Iterable) updated).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) updated).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) updated).next();
                    o1 = bridge.Runtime.cast(o1, api.o2.SettingKey.class);
                    o3 = ((api.java.util.Map) o2).get(o1);
                    o3 = bridge.Runtime.cast(o3, api.o2.CatalogRow.class);
                    if (o3 != null) { block = 9; continue; }
                case 8:
                    block = 6; continue;
                case 9:
                    o3 = ((api.R2.SettingsSearchViewModel) self).o(o3);
                    if (o3 == null) { block = 6; continue; }
                case 10:
                    o4 = ((api.R2.SettingsSearchViewModel) self).settings;
                    ((api.java.util.Map) o4).put(o1, o3);
                    block = 6; continue;
                case 11:
                    updated = ((api.R2.SettingsSearchViewModel) self).settings;
                    updated = ((api.java.util.LinkedHashMap) updated).values();
                    o1 = "<get-values>(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(updated, o1);
                    updated = api.f7.q.Z0(updated);
                    o1 = ((api.R2.SettingsSearchViewModel) self).lastEmitted;
                    if (i0 != 0) { block = 15; continue; }
                case 12:
                    if (o1 == null) { block = 15; continue; }
                case 13:
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o1, updated);
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    return;
                case 15:
                    ((api.R2.SettingsSearchViewModel) self).lastEmitted = updated;
                    o0 = ((api.R2.SettingsSearchViewModel) self).configurationHolder;
                    o1 = api.R2.SettingsSearchViewModel$b.$allocate();
                    updated = ((api.R2.SettingsSearchViewModel) self).l(updated);
                    ((api.R2.SettingsSearchViewModel$b) o1).$init(updated);
                    ((api.C5.OptionalHolder) o0).e(o1);
                    updated = ((api.R2.SettingsSearchViewModel) self).configurationLiveData;
                    o0 = ((api.R2.SettingsSearchViewModel) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) updated).postValue(o0);
                    return;
            }
        }
    }

    /** l(Ljava/util/List;)Ljava/util/List; */
    public static Object l(Object self, Object allSettings) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R2.SettingsSearchViewModel) self).query;
                    i0 = api.N8.o.y(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 7; continue;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    allSettings = ((api.java.lang.Iterable) allSettings).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) allSettings).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) allSettings).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.q2.SearchableSetting.class);
                    o3 = ((api.R2.SettingsSearchViewModel) self).query;
                    i2 = ((api.q2.SearchableSetting) o2).d(o3);
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 3; continue;
                case 6:
                    allSettings = o0;
                case 7:
                    allSettings = ((api.R2.SettingsSearchViewModel) self).p(allSettings);
                    return allSettings;
            }
        }
    }

    /** m()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R2.SettingsSearchViewModel) self).configurationLiveData;
        return o0;
    }

    /** n(Ljava/lang/String;)V */
    public static void n(Object self, Object query) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "query";
        api.kotlin.jvm.internal.Intrinsics.g(query, o0);
        o0 = ((api.I2.CatalogViewModel) self).getSupply();
        o0 = ((api.o2.CatalogSupply) o0).getSingleThread();
        o1 = api.R2.SettingsSearchViewModel$d.$allocate();
        ((api.R2.SettingsSearchViewModel$d) o1).$init(query, self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** o(Lo2/k;)Lq2/c; */
    public static Object o(Object self, Object row) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f7.q.e(row);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 22; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.o2.CatalogRow.class);
                    o2 = ((api.o2.CatalogRow) row).a();
                    i2 = ((api.o2.SettingDescriptor) o2).getSearchable();
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    o0 = ((api.o2.CatalogRow) row).a();
                    o1 = ((api.R2.SettingsSearchViewModel) self).textResolver;
                    o2 = ((api.o2.SettingDescriptor) o0).getTitle();
                    o1 = ((api.q2.SettingsTextResolver) o1).a(o2);
                    o2 = ((api.o2.SettingDescriptor) o0).getSummary();
                    if (o2 == null) { block = 6; continue; }
                case 4:
                    o3 = ((api.R2.SettingsSearchViewModel) self).textResolver;
                    o2 = ((api.q2.SettingsTextResolver) o3).a(o2);
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o2 = api.f7.q.m();
                case 7:
                    o1 = api.f7.q.H0(o1, o2);
                    o2 = ((api.R2.SettingsSearchViewModel) self).overlay;
                    o2 = ((api.q2.SettingsSearchOverlay) o2).getByKey();
                    o3 = ((api.o2.SettingDescriptor) o0).getKey();
                    o2 = ((api.java.util.Map) o2).get(o3);
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    o2 = api.f7.q.m();
                case 9:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 10:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 12; continue; }
                case 11:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.o2.SettingText.class);
                    o5 = ((api.R2.SettingsSearchViewModel) self).textResolver;
                    o4 = ((api.q2.SettingsTextResolver) o5).a(o4);
                    api.f7.q.C(o3, o4);
                    block = 10; continue;
                case 12:
                    o1 = api.f7.q.H0(o1, o3);
                    o2 = ((api.R2.SettingsSearchViewModel) self).textResolver;
                    o3 = ((api.o2.SettingDescriptor) o0).getCategory();
                    o3 = ((api.o2.SettingCategory) o3).getScreen();
                    if (o3 == null) { block = 14; continue; }
                case 13:
                    o3 = ((api.o2.SettingCategory$a) o3).b();
                    if (o3 != null) { block = 15; continue; }
                case 14:
                    o3 = ((api.o2.SettingDescriptor) o0).getCategory();
                    o3 = ((api.o2.SettingCategory) o3).getTitle();
                case 15:
                    o2 = ((api.q2.SettingsTextResolver) o2).a(o3);
                    o2 = api.f7.q.n0(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    o2 = "";
                case 17:
                    o0 = ((api.o2.SettingDescriptor) o0).getCategory();
                    o0 = ((api.o2.SettingCategory) o0).getScreen();
                    if (o0 == null) { block = 20; continue; }
                case 18:
                    o0 = ((api.o2.SettingCategory$a) o0).a();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    o3 = ((api.R2.SettingsSearchViewModel) self).textResolver;
                    o0 = ((api.q2.SettingsTextResolver) o3).a(o0);
                    o0 = api.f7.q.n0(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    block = 21; continue;
                case 20:
                    i0 = 0;
                    o0 = null;
                case 21:
                    o1 = api.f7.q.c0(o1);
                    o3 = api.q2.SearchableSetting.$allocate();
                    ((api.q2.SearchableSetting) o3).$init(row, o2, o0, o1);
                    return o3;
                case 22:
                    row = api.f7.q.n0(o1);
                    row = bridge.Runtime.cast(row, api.q2.SearchableSetting.class);
                    return row;
            }
        }
    }

    /** p(Ljava/util/List;)Ljava/util/List; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 20; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.q2.SearchableSetting.class);
                    o2 = ((api.q2.SearchableSetting) o1).getRow();
                    o2 = ((api.o2.CatalogRow) o2).a();
                    o2 = ((api.o2.SettingDescriptor) o2).getCategory();
                    o3 = api.f7.q.y0(o0);
                    o3 = bridge.Runtime.cast(o3, api.java.util.ArrayList.class);
                    i4 = 0;
                    o4 = null;
                    if (o3 == null) { block = 7; continue; }
                case 3:
                    o5 = api.f7.q.n0(o3);
                    o5 = bridge.Runtime.cast(o5, api.q2.SearchableSetting.class);
                    if (o5 == null) { block = 7; continue; }
                case 4:
                    o5 = ((api.q2.SearchableSetting) o5).getRow();
                    if (o5 == null) { block = 7; continue; }
                case 5:
                    o5 = ((api.o2.CatalogRow) o5).a();
                    if (o5 == null) { block = 7; continue; }
                case 6:
                    o5 = ((api.o2.SettingDescriptor) o5).getCategory();
                    block = 8; continue;
                case 7:
                    o5 = o4;
                case 8:
                    if (o3 == null) { block = 19; continue; }
                case 9:
                    if (o5 == null) { block = 11; continue; }
                case 10:
                    o6 = ((api.o2.SettingCategory) o5).getScreen();
                    block = 12; continue;
                case 11:
                    o6 = o4;
                case 12:
                    o7 = ((api.o2.SettingCategory) o2).getScreen();
                    i6 = api.kotlin.jvm.internal.Intrinsics.b(o6, o7);
                    if (i6 == 0) { block = 19; continue; }
                case 13:
                    o6 = ((api.o2.SettingCategory) o2).getScreen();
                    if (o6 != null) { block = 18; continue; }
                case 14:
                    if (o5 == null) { block = 16; continue; }
                case 15:
                    o4 = ((api.o2.SettingCategory) o5).getId();
                case 16:
                    o2 = ((api.o2.SettingCategory) o2).getId();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o4, o2);
                    if (i2 != 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    ((api.java.util.ArrayList) o3).add(o1);
                    block = 1; continue;
                case 19:
                    o1 = new api.q2.SearchableSetting[] {(api.q2.SearchableSetting) o1};
                    o1 = api.f7.q.h(o1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 1; continue;
                case 20:
                    arg1 = api.R2.Comparisons$e.$allocate();
                    ((api.R2.Comparisons$e) arg1).$init();
                    arg1 = api.f7.q.S0(o0, arg1);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 21:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 26; continue; }
                case 22:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.ArrayList.class);
                    o2 = api.f7.q.l0(o1);
                    o2 = bridge.Runtime.cast(o2, api.q2.SearchableSetting.class);
                    o3 = ((api.q2.SearchableSetting) o2).getRow();
                    o3 = ((api.o2.CatalogRow) o3).a();
                    o3 = ((api.o2.SettingDescriptor) o3).getCategory();
                    o4 = api.R2.SettingsSearchViewModel$c$a.$allocate();
                    o3 = ((api.o2.SettingCategory) o3).getId();
                    o5 = ((api.q2.SearchableSetting) o2).getCategoryTitle();
                    o2 = ((api.q2.SearchableSetting) o2).getCategorySummary();
                    ((api.R2.SettingsSearchViewModel$c$a) o4).$init(o3, o5, o2);
                    o2 = api.f7.q.e(o4);
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o1, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 23:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 25; continue; }
                case 24:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.q2.SearchableSetting.class);
                    o5 = api.R2.SettingsSearchViewModel$c$b.$allocate();
                    ((api.R2.SettingsSearchViewModel$c$b) o5).$init(o4);
                    ((api.java.util.Collection) o3).add(o5);
                    block = 23; continue;
                case 25:
                    o1 = api.f7.q.H0(o2, o3);
                    api.f7.q.C(o0, o1);
                    block = 21; continue;
                case 26:
                    return o0;
            }
        }
    }
}
