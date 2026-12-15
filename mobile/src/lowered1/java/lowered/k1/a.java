package lowered.k1;

/** FiltersUpdater.kt (k1.a) */
public final class a {
    /** Lk1/a$a; */
    public static Object p;
    /** LC3/n; */
    public static Object q;
    /** Landroid/content/Context; */
    public Object context;
    /** LE/d; */
    public Object flmCrud;
    /** LE/f; */
    public Object flmUpdate;
    /** Lp0/a; */
    public Object localizationManager;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** Ly/c; */
    public Object dnsFilteringManager;
    /** Lm3/N; */
    public Object threading;
    /** Lt7/a; */
    public Object onDnsFiltersUpdated;
    /** Lt7/a; */
    public Object onStandardFiltersUpdated;
    /** LM3/b; */
    public Object updatableDnsFiltersWithLocalesModule;
    /** LM3/b; */
    public Object updatableFiltersWithLocalesModule;
    /** LM3/b; */
    public Object updatableForcedDnsFiltersWithLocalesModule;
    /** LM3/b; */
    public Object updatableForcedFiltersWithLocalesModule;
    /** LM3/b; */
    public Object updatableDnsFiltersModule;
    /** LM3/b; */
    public Object updatableFiltersModule;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.k1.FiltersUpdater$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.k1.FiltersUpdater$a) o0).$init(o1);
        api.k1.a.p = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.k1.a.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.k1.a.q = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LE/d;LE/f;Lp0/a;Lcom/adguard/android/management/filtering/a;Ly/c;Lm3/N;)V */
    public static void initialize(Object self, Object context, Object flmCrud, Object flmUpdate, Object localizationManager, Object filteringManager, Object dnsFilteringManager, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA3 = 0, iA4 = 0, iA5 = 0, iA6 = 0, iA7 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "flmCrud";
        api.kotlin.jvm.internal.Intrinsics.g(flmCrud, o0);
        o0 = "flmUpdate";
        api.kotlin.jvm.internal.Intrinsics.g(flmUpdate, o0);
        o0 = "localizationManager";
        api.kotlin.jvm.internal.Intrinsics.g(localizationManager, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(dnsFilteringManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.k1.a) self).context = context;
        ((api.k1.a) self).flmCrud = flmCrud;
        ((api.k1.a) self).flmUpdate = flmUpdate;
        ((api.k1.a) self).localizationManager = localizationManager;
        ((api.k1.a) self).filteringManager = filteringManager;
        ((api.k1.a) self).dnsFilteringManager = dnsFilteringManager;
        ((api.k1.a) self).threading = threading;
        threading = api.k1.a$b.$allocate();
        iA5 = 2;
        iA6 = 0;
        dnsFilteringManager = null;
        flmUpdate = "dns-filters-with-locales";
        iA4 = 0;
        localizationManager = null;
        context = threading;
        flmCrud = self;
        ((api.k1.a$b) context).$init(flmCrud, flmUpdate, iA4, iA5, dnsFilteringManager);
        ((api.k1.a) self).updatableDnsFiltersWithLocalesModule = threading;
        context = api.k1.a$c.$allocate();
        i4 = 2;
        i5 = 0;
        o5 = null;
        o2 = "filters-with-locales";
        i3 = 0;
        o3 = null;
        o0 = context;
        o1 = self;
        ((api.k1.a$c) o0).$init(o1, o2, i3, i4, o5);
        ((api.k1.a) self).updatableFiltersWithLocalesModule = context;
        context = api.k1.a$b.$allocate();
        flmCrud = "dns-filters-forced-with-locales";
        iA3 = 1;
        ((api.k1.a$b) context).$init(self, flmCrud, iA3);
        ((api.k1.a) self).updatableForcedDnsFiltersWithLocalesModule = context;
        context = api.k1.a$c.$allocate();
        flmCrud = "filters-forced-with-locales";
        ((api.k1.a$c) context).$init(self, flmCrud, iA3);
        ((api.k1.a) self).updatableForcedFiltersWithLocalesModule = context;
        context = api.k1.a$b.$allocate();
        o2 = "dns-filters";
        o0 = context;
        ((api.k1.a$b) o0).$init(o1, o2, i3, i4, o5);
        ((api.k1.a) self).updatableDnsFiltersModule = context;
        context = api.k1.a$c.$allocate();
        iA6 = 2;
        iA7 = 0;
        threading = null;
        localizationManager = "filters";
        iA5 = 0;
        filteringManager = null;
        flmCrud = context;
        flmUpdate = self;
        ((api.k1.a$c) flmCrud).$init(flmUpdate, localizationManager, iA5, iA6, threading);
        ((api.k1.a) self).updatableFiltersModule = context;
        return;
    }

    /** a(Lk1/a;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.k1.a) arg1).i();
        return;
    }

    /** b(Lk1/a;)V */
    public static void b(Object arg1) throws Throwable {
        ((api.k1.a) arg1).j();
        return;
    }

    /** c(Lk1/a;)Ly/c; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.k1.a) arg1).dnsFilteringManager;
        return arg1;
    }

    /** d(Lk1/a;)Lcom/adguard/android/management/filtering/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.k1.a) arg1).filteringManager;
        return arg1;
    }

    /** e(Lk1/a;)LE/f; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.k1.a) arg1).flmUpdate;
        return arg1;
    }

    /** f()LC3/n; */
    public static Object f() throws Throwable {
        Object o0 = null;
        o0 = api.k1.a.q;
        return o0;
    }

    /** g(Lk1/a;)Lp0/a; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.k1.a) arg1).localizationManager;
        return arg1;
    }

    /** h(Lk1/a;)Lm3/N; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.k1.a) arg1).threading;
        return arg1;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k1.a) self).context;
                    o1 = "flm_staged_filter_states";
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.android.content.Context) o0).getSharedPreferences(o1, i2);
                    i1 = 0;
                    o1 = null;
                    o2 = "dns_enabled_ids";
                    o1 = ((api.android.content.SharedPreferences) o0).getStringSet(o2, o1);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i3 = ((api.java.util.Set) o1).isEmpty();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 8; continue; }
                case 6:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o4);
                    o4 = api.N8.o.m(o4);
                    if (o4 == null) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o3).add(o4);
                    block = 5; continue;
                case 8:
                    i1 = ((api.java.util.Collection) o3).isEmpty();
                    i4 = 1;
                    i1 = i1 ^ i4;
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o1 = api.k1.a.q;
                    i5 = ((api.java.util.List) o3).size();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Applying staged DNS filter states for ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(i5);
                    o5 = " filters";
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.Logger) o1).debug(o5);
                    o1 = ((api.k1.a) self).flmCrud;
                    ((api.E.FlmFilterCrudDelegate) o1).c(o3, i4);
                case 10:
                    o0 = ((api.android.content.SharedPreferences) o0).edit();
                    o0 = ((api.android.content.SharedPreferences$Editor) o0).remove(o2);
                    ((api.android.content.SharedPreferences$Editor) o0).apply();
                    return;
            }
        }
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k1.a) self).context;
                    o1 = "flm_staged_filter_states";
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.android.content.Context) o0).getSharedPreferences(o1, i2);
                    i1 = 0;
                    o1 = null;
                    o2 = "enabled_ids";
                    o1 = ((api.android.content.SharedPreferences) o0).getStringSet(o2, o1);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i3 = ((api.java.util.Set) o1).isEmpty();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 8; continue; }
                case 6:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o4);
                    o4 = api.N8.o.m(o4);
                    if (o4 == null) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o3).add(o4);
                    block = 5; continue;
                case 8:
                    i1 = ((api.java.util.Collection) o3).isEmpty();
                    i4 = 1;
                    i1 = i1 ^ i4;
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o1 = api.k1.a.q;
                    i5 = ((api.java.util.List) o3).size();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Applying staged filter states for ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(i5);
                    o5 = " filters";
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.Logger) o1).debug(o5);
                    o1 = ((api.k1.a) self).flmCrud;
                    ((api.E.FlmFilterCrudDelegate) o1).d(o3, i4);
                case 10:
                    o0 = ((api.android.content.SharedPreferences) o0).edit();
                    o0 = ((api.android.content.SharedPreferences$Editor) o0).remove(o2);
                    ((api.android.content.SharedPreferences$Editor) o0).apply();
                    return;
            }
        }
    }

    /** k()Lt7/a; */
    public static Object getOnDnsFiltersUpdated(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k1.a) self).onDnsFiltersUpdated;
        return o0;
    }

    /** l()Lt7/a; */
    public static Object getOnStandardFiltersUpdated(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k1.a) self).onStandardFiltersUpdated;
        return o0;
    }

    /** m()LM3/b; */
    public static Object getUpdatableDnsFiltersModule(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k1.a) self).updatableDnsFiltersModule;
        return o0;
    }

    /** n()LM3/b; */
    public static Object getUpdatableDnsFiltersWithLocalesModule(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k1.a) self).updatableDnsFiltersWithLocalesModule;
        return o0;
    }

    /** o()LM3/b; */
    public static Object getUpdatableFiltersModule(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k1.a) self).updatableFiltersModule;
        return o0;
    }

    /** p()LM3/b; */
    public static Object getUpdatableFiltersWithLocalesModule(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k1.a) self).updatableFiltersWithLocalesModule;
        return o0;
    }

    /** q()LM3/b; */
    public static Object getUpdatableForcedDnsFiltersWithLocalesModule(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k1.a) self).updatableForcedDnsFiltersWithLocalesModule;
        return o0;
    }

    /** r()LM3/b; */
    public static Object getUpdatableForcedFiltersWithLocalesModule(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k1.a) self).updatableForcedFiltersWithLocalesModule;
        return o0;
    }

    /** s(Lt7/a;)V */
    public static void setOnDnsFiltersUpdated(Object self, Object arg1) throws Throwable {
        ((api.k1.a) self).onDnsFiltersUpdated = arg1;
        return;
    }

    /** t(Lt7/a;)V */
    public static void setOnStandardFiltersUpdated(Object self, Object arg1) throws Throwable {
        ((api.k1.a) self).onStandardFiltersUpdated = arg1;
        return;
    }
}
