package lowered.I2;

/** AllowListViewModel.kt (I2.g) */
public final class AllowListViewModel {
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** LK/a; */
    public Object iconsProvider;
    /** LD1/h; */
    public Object links;
    /** Lc1/n; */
    public Object statisticsManager;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** LC5/b; */
    public Object configurationHolder;
    /** Lm3/L; */
    public Object singleThread;
    /** LW2/c; */
    public Object assistant;

    /** <init>(Lcom/adguard/android/management/filtering/a;LK/a;LD1/h;Lc1/n;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object filteringManager, Object iconsProvider, Object links, Object statisticsManager, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA5 = 0;
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "iconsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(iconsProvider, o0);
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(links, o0);
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.Intrinsics.g(statisticsManager, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.M5.TelemetryViewModel) self).$init(eventsManager);
        ((api.I2.AllowListViewModel) self).filteringManager = filteringManager;
        ((api.I2.AllowListViewModel) self).iconsProvider = iconsProvider;
        ((api.I2.AllowListViewModel) self).links = links;
        ((api.I2.AllowListViewModel) self).statisticsManager = statisticsManager;
        filteringManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) filteringManager).$init();
        ((api.I2.AllowListViewModel) self).configurationLiveData = filteringManager;
        filteringManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        iconsProvider = null;
        iA5 = 1;
        ((api.C5.OptionalHolder) filteringManager).$init(iconsProvider, iA5, iconsProvider);
        ((api.I2.AllowListViewModel) self).configurationHolder = filteringManager;
        filteringManager = "allow-list-view-model";
        filteringManager = ((api.m3.Threading) threading).b(filteringManager);
        ((api.I2.AllowListViewModel) self).singleThread = filteringManager;
        filteringManager = api.W2.AppsAndCompaniesStatisticsAssistant.$allocate();
        iconsProvider = ((api.D1.Links) links).I();
        links = ((api.c1.n) statisticsManager).getDomainsWithCompanies();
        ((api.W2.AppsAndCompaniesStatisticsAssistant) filteringManager).$init(iconsProvider, links);
        ((api.I2.AllowListViewModel) self).assistant = filteringManager;
        return;
    }

    /** c(LI2/g;Ljava/lang/String;)Le7/n; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.I2.AllowListViewModel) arg1).i(arg2);
        return arg1;
    }

    /** d(LI2/g;)LW2/c; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.AllowListViewModel) arg1).assistant;
        return arg1;
    }

    /** e(LI2/g;)Lcom/adguard/android/management/filtering/a; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.I2.AllowListViewModel) arg1).filteringManager;
        return arg1;
    }

    /** f(LI2/g;)LK/a; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.I2.AllowListViewModel) arg1).iconsProvider;
        return arg1;
    }

    /** g(LI2/g;)V */
    public static void g(Object arg1) throws Throwable {
        ((api.I2.AllowListViewModel) arg1).s();
        return;
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = ((api.I2.AllowListViewModel) self).filteringManager;
        i0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getAllowListEnabled();
        o1 = api.I2.AllowListViewModel$b.$allocate();
        o2 = api.X4.ViewColorStrategyExtensions.j(i0);
        ((api.I2.AllowListViewModel$b) o1).$init(i0, o2);
        o0 = ((api.I2.AllowListViewModel) self).configurationHolder;
        ((api.C5.OptionalHolder) o0).e(o1);
        o0 = ((api.I2.AllowListViewModel) self).configurationLiveData;
        o1 = ((api.I2.AllowListViewModel) self).configurationHolder;
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }

    /** h(Ljava/lang/String;)Lm3/s; */
    public static Object h(Object self, Object domain) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AllowListViewModel) self).singleThread;
        o1 = api.I2.AllowListViewModel$c.$allocate();
        ((api.I2.AllowListViewModel$c) o1).$init(domain, self);
        domain = api.m3.WorkExecutor$Q.a(o0, o1);
        return domain;
    }

    /** i(Ljava/lang/String;)Le7/n; */
    public static Object i(Object self, Object serverAddress) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    o2 = api.N8.o.l1(serverAddress);
                    i3 = 46;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    block = 4; continue;
                case 2:
                    i2 = ((api.java.lang.Character) o2).charValue();
                    if (i2 != i3) { block = 4; continue; }
                case 3:
                    serverAddress = api.N8.o.i1(serverAddress, i1);
                case 4:
                    o4 = serverAddress;
                    o5 = new char[i1];
                    ((char[]) o5)[i0] = (char) i3;
                    i8 = 6;
                    i9 = 0;
                    o9 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    serverAddress = api.N8.o.C0(o4, o5, i6, i7, i8, o9);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    i2 = ((api.java.util.List) serverAddress).isEmpty();
                    if (i2 != 0) { block = 10; continue; }
                case 5:
                    i2 = ((api.java.util.List) serverAddress).size();
                    serverAddress = ((api.java.util.List) serverAddress).listIterator(i2);
                case 6:
                    i2 = ((api.java.util.ListIterator) serverAddress).hasPrevious();
                    if (i2 == 0) { block = 10; continue; }
                case 7:
                    o2 = ((api.java.util.ListIterator) serverAddress).previous();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.f7.q.n0(o1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    if (o3 == null) { block = 9; continue; }
                case 8:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ".";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.util.ArrayList) o1).add(i0, o2);
                    block = 6; continue;
                case 9:
                    ((api.java.util.ArrayList) o1).add(o2);
                    block = 6; continue;
                case 10:
                    serverAddress = ((api.java.lang.Iterable) o1).iterator();
                case 11:
                    i0 = ((api.java.util.Iterator) serverAddress).hasNext();
                    if (i0 == 0) { block = 14; continue; }
                case 12:
                    o0 = ((api.java.util.Iterator) serverAddress).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = ((api.I2.AllowListViewModel) self).statisticsManager;
                    o1 = ((api.c1.n) o1).getDomainsWithCompanies();
                    o1 = ((api.java.util.Map) o1).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.t1.Company.class);
                    if (o1 == null) { block = 11; continue; }
                case 13:
                    serverAddress = api.e7.Tuples$t.a(o0, o1);
                    return serverAddress;
                case 14:
                    iA1 = 0;
                    serverAddress = null;
                    return serverAddress;
            }
        }
    }

    /** j()Z */
    public static int j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.I2.AllowListViewModel) self).singleThread;
        o1 = api.I2.AllowListViewModel$d.$allocate();
        ((api.I2.AllowListViewModel$d) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        o0 = ((api.m3.Future) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** k()Z */
    public static int k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.I2.AllowListViewModel) self).singleThread;
        o1 = api.I2.AllowListViewModel$e.$allocate();
        ((api.I2.AllowListViewModel$e) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        o0 = ((api.m3.Future) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** l(Ljava/lang/String;Ljava/lang/String;Z)Lm3/s; */
    public static Object l(Object self, Object oldDomain, Object newDomain, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "oldDomain";
        api.kotlin.jvm.internal.Intrinsics.g(oldDomain, o0);
        o0 = ((api.I2.AllowListViewModel) self).singleThread;
        o1 = api.I2.AllowListViewModel$f.$allocate();
        ((api.I2.AllowListViewModel$f) o1).$init(newDomain, oldDomain, self, enabled);
        oldDomain = api.m3.WorkExecutor$Q.a(o0, o1);
        return oldDomain;
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.I2.AllowListViewModel) self).singleThread;
        o1 = api.I2.AllowListViewModel$g.$allocate();
        ((api.I2.AllowListViewModel$g) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        o0 = ((api.m3.Future) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** n()Ljava/util/List; */
    public static Object getAllowList(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        o0 = ((api.I2.AllowListViewModel) self).filteringManager;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getAllowListRules();
        i1 = 2;
        i2 = 0;
        o2 = null;
        o3 = "\n";
        i4 = 0;
        o4 = null;
        o0 = api.x3.CharSequenceExtensions.e(o0, o3, i4, i1, o2);
        return o0;
    }

    /** o()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AllowListViewModel) self).configurationLiveData;
        return o0;
    }

    /** p()Ljava/util/List; */
    public static Object getDisabledAllowList(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        o0 = ((api.I2.AllowListViewModel) self).filteringManager;
        o0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getDisabledAllowListRules();
        i1 = 2;
        i2 = 0;
        o2 = null;
        o3 = "\n";
        i4 = 0;
        o4 = null;
        o0 = api.x3.CharSequenceExtensions.e(o0, o3, i4, i1, o2);
        return o0;
    }

    /** q(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void q(Object self, Object host, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "host";
        api.kotlin.jvm.internal.Intrinsics.g(host, o0);
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = ((api.I2.AllowListViewModel) self).singleThread;
        o1 = api.I2.AllowListViewModel$h.$allocate();
        ((api.I2.AllowListViewModel$h) o1).$init(self, host, arg2);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** r()V */
    public static void r(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AllowListViewModel) self).singleThread;
        o1 = api.I2.AllowListViewModel$i.$allocate();
        ((api.I2.AllowListViewModel$i) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** t(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void t(Object self, Object rule, Object payload) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        o0 = "payload";
        api.kotlin.jvm.internal.Intrinsics.g(payload, o0);
        o0 = ((api.I2.AllowListViewModel) self).singleThread;
        o1 = api.I2.AllowListViewModel$j.$allocate();
        ((api.I2.AllowListViewModel$j) o1).$init(self, rule, payload);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** u(ILjava/lang/String;Z)V */
    public static void u(Object self, int idx, Object rule, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        o0 = ((api.I2.AllowListViewModel) self).singleThread;
        o1 = api.I2.AllowListViewModel$k.$allocate();
        ((api.I2.AllowListViewModel$k) o1).$init(self, idx, rule, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** v(Z)V */
    public static void v(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AllowListViewModel) self).singleThread;
        o1 = api.I2.AllowListViewModel$l.$allocate();
        ((api.I2.AllowListViewModel$l) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** w(Ljava/lang/String;Z)V */
    public static void w(Object self, Object rule, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        o0 = ((api.I2.AllowListViewModel) self).singleThread;
        o1 = api.I2.AllowListViewModel$m.$allocate();
        ((api.I2.AllowListViewModel$m) o1).$init(self, rule, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
