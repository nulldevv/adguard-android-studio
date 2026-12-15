package lowered.e1;

/** FiltersUpdater.kt (e1.a) */
public final class a {
    /** Le1/a$a; */
    public static Object p;
    /** LF2/n; */
    public static Object q;
    /** Landroid/content/Context; */
    public Object context;
    /** LC/d; */
    public Object flmCrud;
    /** LC/f; */
    public Object flmUpdate;
    /** Lk0/a; */
    public Object localizationManager;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** Lw/b; */
    public Object dnsFilteringManager;
    /** Lp2/M; */
    public Object threading;
    /** LB6/a; */
    public Object onDnsFiltersUpdated;
    /** LB6/a; */
    public Object onStandardFiltersUpdated;
    /** LP2/b; */
    public Object updatableDnsFiltersWithLocalesModule;
    /** LP2/b; */
    public Object updatableFiltersWithLocalesModule;
    /** LP2/b; */
    public Object updatableForcedDnsFiltersWithLocalesModule;
    /** LP2/b; */
    public Object updatableForcedFiltersWithLocalesModule;
    /** LP2/b; */
    public Object updatableDnsFiltersModule;
    /** LP2/b; */
    public Object updatableFiltersModule;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.e1.FiltersUpdater$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.e1.FiltersUpdater$a) o0).$init(o1);
        api.e1.a.p = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.e1.a.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.e1.a.q = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LC/d;LC/f;Lk0/a;Lcom/adguard/android/management/filtering/a;Lw/b;Lp2/M;)V */
    public static void initialize(Object self, Object context, Object flmCrud, Object flmUpdate, Object localizationManager, Object filteringManager, Object dnsFilteringManager, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA3 = 0, iA4 = 0, iA5 = 0, iA6 = 0, iA7 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "flmCrud";
        api.kotlin.jvm.internal.Intrinsics.f(flmCrud, o0);
        o0 = "flmUpdate";
        api.kotlin.jvm.internal.Intrinsics.f(flmUpdate, o0);
        o0 = "localizationManager";
        api.kotlin.jvm.internal.Intrinsics.f(localizationManager, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.f(filteringManager, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.f(dnsFilteringManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.e1.a) self).context = context;
        ((api.e1.a) self).flmCrud = flmCrud;
        ((api.e1.a) self).flmUpdate = flmUpdate;
        ((api.e1.a) self).localizationManager = localizationManager;
        ((api.e1.a) self).filteringManager = filteringManager;
        ((api.e1.a) self).dnsFilteringManager = dnsFilteringManager;
        ((api.e1.a) self).threading = threading;
        threading = api.e1.a$b.$allocate();
        iA5 = 2;
        iA6 = 0;
        dnsFilteringManager = null;
        flmUpdate = "dns-filters-with-locales";
        iA4 = 0;
        localizationManager = null;
        context = threading;
        flmCrud = self;
        ((api.e1.a$b) context).$init(flmCrud, flmUpdate, iA4, iA5, dnsFilteringManager);
        ((api.e1.a) self).updatableDnsFiltersWithLocalesModule = threading;
        context = api.e1.a$c.$allocate();
        i4 = 2;
        i5 = 0;
        o5 = null;
        o2 = "filters-with-locales";
        i3 = 0;
        o3 = null;
        o0 = context;
        o1 = self;
        ((api.e1.a$c) o0).$init(o1, o2, i3, i4, o5);
        ((api.e1.a) self).updatableFiltersWithLocalesModule = context;
        context = api.e1.a$b.$allocate();
        flmCrud = "dns-filters-forced-with-locales";
        iA3 = 1;
        ((api.e1.a$b) context).$init(self, flmCrud, iA3);
        ((api.e1.a) self).updatableForcedDnsFiltersWithLocalesModule = context;
        context = api.e1.a$c.$allocate();
        flmCrud = "filters-forced-with-locales";
        ((api.e1.a$c) context).$init(self, flmCrud, iA3);
        ((api.e1.a) self).updatableForcedFiltersWithLocalesModule = context;
        context = api.e1.a$b.$allocate();
        o2 = "dns-filters";
        o0 = context;
        ((api.e1.a$b) o0).$init(o1, o2, i3, i4, o5);
        ((api.e1.a) self).updatableDnsFiltersModule = context;
        context = api.e1.a$c.$allocate();
        iA6 = 2;
        iA7 = 0;
        threading = null;
        localizationManager = "filters";
        iA5 = 0;
        filteringManager = null;
        flmCrud = context;
        flmUpdate = self;
        ((api.e1.a$c) flmCrud).$init(flmUpdate, localizationManager, iA5, iA6, threading);
        ((api.e1.a) self).updatableFiltersModule = context;
        return;
    }

    /** a(Le1/a;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.e1.a) arg1).i();
        return;
    }

    /** b(Le1/a;)V */
    public static void b(Object arg1) throws Throwable {
        ((api.e1.a) arg1).j();
        return;
    }

    /** c(Le1/a;)Lw/b; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.e1.a) arg1).dnsFilteringManager;
        return arg1;
    }

    /** d(Le1/a;)Lcom/adguard/android/management/filtering/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.e1.a) arg1).filteringManager;
        return arg1;
    }

    /** e(Le1/a;)LC/f; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.e1.a) arg1).flmUpdate;
        return arg1;
    }

    /** f()LF2/n; */
    public static Object f() throws Throwable {
        Object o0 = null;
        o0 = api.e1.a.q;
        return o0;
    }

    /** g(Le1/a;)Lk0/a; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.e1.a) arg1).localizationManager;
        return arg1;
    }

    /** h(Le1/a;)Lp2/M; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.e1.a) arg1).threading;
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
                    o0 = ((api.e1.a) self).context;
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
                    api.kotlin.jvm.internal.Intrinsics.c(o4);
                    o4 = api.V7.o.m(o4);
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
                    o1 = api.e1.a.q;
                    i5 = ((api.java.util.List) o3).size();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Applying staged DNS filter states for ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(i5);
                    o5 = " filters";
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.F2.Logger) o1).debug(o5);
                    o1 = ((api.e1.a) self).flmCrud;
                    ((api.C.FlmFilterCrudDelegate) o1).a(o3, i4);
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
                    o0 = ((api.e1.a) self).context;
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
                    api.kotlin.jvm.internal.Intrinsics.c(o4);
                    o4 = api.V7.o.m(o4);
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
                    o1 = api.e1.a.q;
                    i5 = ((api.java.util.List) o3).size();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Applying staged filter states for ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(i5);
                    o5 = " filters";
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.F2.Logger) o1).debug(o5);
                    o1 = ((api.e1.a) self).flmCrud;
                    ((api.C.FlmFilterCrudDelegate) o1).b(o3, i4);
                case 10:
                    o0 = ((api.android.content.SharedPreferences) o0).edit();
                    o0 = ((api.android.content.SharedPreferences$Editor) o0).remove(o2);
                    ((api.android.content.SharedPreferences$Editor) o0).apply();
                    return;
            }
        }
    }

    /** k()LB6/a; */
    public static Object getOnDnsFiltersUpdated(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e1.a) self).onDnsFiltersUpdated;
        return o0;
    }

    /** l()LB6/a; */
    public static Object getOnStandardFiltersUpdated(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e1.a) self).onStandardFiltersUpdated;
        return o0;
    }

    /** m()LP2/b; */
    public static Object getUpdatableDnsFiltersModule(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e1.a) self).updatableDnsFiltersModule;
        return o0;
    }

    /** n()LP2/b; */
    public static Object getUpdatableDnsFiltersWithLocalesModule(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e1.a) self).updatableDnsFiltersWithLocalesModule;
        return o0;
    }

    /** o()LP2/b; */
    public static Object getUpdatableFiltersModule(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e1.a) self).updatableFiltersModule;
        return o0;
    }

    /** p()LP2/b; */
    public static Object getUpdatableFiltersWithLocalesModule(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e1.a) self).updatableFiltersWithLocalesModule;
        return o0;
    }

    /** q()LP2/b; */
    public static Object getUpdatableForcedDnsFiltersWithLocalesModule(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e1.a) self).updatableForcedDnsFiltersWithLocalesModule;
        return o0;
    }

    /** r()LP2/b; */
    public static Object getUpdatableForcedFiltersWithLocalesModule(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e1.a) self).updatableForcedFiltersWithLocalesModule;
        return o0;
    }

    /** s(LB6/a;)V */
    public static void setOnDnsFiltersUpdated(Object self, Object arg1) throws Throwable {
        ((api.e1.a) self).onDnsFiltersUpdated = arg1;
        return;
    }

    /** t(LB6/a;)V */
    public static void setOnStandardFiltersUpdated(Object self, Object arg1) throws Throwable {
        ((api.e1.a) self).onStandardFiltersUpdated = arg1;
        return;
    }
}
