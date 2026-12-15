package lowered.c1;

/** StatisticsManager.kt (c1.n) */
public final class n {
    /** Lc1/n$b; */
    public static Object B;
    /** LC3/n; */
    public static Object C;
    public static long D;
    /** Ljava/util/HashSet; */
    public Object trackersCompanyCategories;
    /** LF3/e; */
    public Object connectivityManager;
    /** Lr/a; */
    public Object browsersManager;
    /** LA1/e; */
    public Object storage;
    /** Lh4/a; */
    public Object dbAdapter;
    /** Lz1/d; */
    public Object companiesDataProvider;
    /** Lm3/L; */
    public Object singleThread;
    /** Ljava/util/concurrent/atomic/AtomicLong; */
    public Object tempStatisticsIdFactory;
    /** Ljava/util/HashMap; */
    public Object tempStatistics;
    /** Ljava/util/HashSet; */
    public Object statisticsIdsToRemove;
    /** Ljava/lang/Object; */
    public Object mergeTemporaryStatisticsAndFlushToken;
    /** Lm3/H; */
    public Object mergeTemporaryStatisticsAndFlushTask;
    /** Ljava/util/HashMap; */
    public Object serverAddressSyntheticIdsWithLastTimeToCountSavedBytes;
    /** LW2/c; */
    public Object appsAndCompaniesStatisticsAssistant;
    /** Ld1/g; */
    public Object indexAssistant;
    /** Ld1/c; */
    public Object applicationStatisticsAssistant;
    /** Ld1/k; */
    public Object subdomainsByDomainStatisticsAssistant;
    /** Ld1/d; */
    public Object companyDomainsStatisticsAssistant;
    /** Ld1/j; */
    public Object subdomainStatisticsAssistant;
    /** Ld1/f; */
    public Object domainStatisticsAssistant;
    /** Ld1/e; */
    public Object companyStatisticsAssistant;
    /** Ld1/i; */
    public Object simplifiedConnectionsStatisticsAssistant;
    /** Ld1/b; */
    public Object aggregatedCompaniesStatisticsAssistant;
    /** Ld1/a; */
    public Object aggregatedAppStatisticsAssistant;
    /** Ld1/h; */
    public Object persistentStatisticsMergeAssistant;
    /** Ljava/util/HashMap; */
    public Object reduceStrategies;
    /** Lf1/a; */
    public Object reduceAssistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l0 = 0L;
        o0 = api.c1.StatisticsManager$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.c1.StatisticsManager$b) o0).$init(o1);
        api.c1.n.B = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.c1.n.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.c1.n.C = o0;
        l0 = 60000L;
        api.c1.n.D = l0;
        return;
    }

    /** <init>(LF3/e;Lr/a;LA1/e;Lc1/l;LD1/h;Lh4/a;Lz1/d;LF5/f;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object connectivityManager, Object browsersManager, Object storage, Object statisticsDataResolver, Object links, Object dbAdapter, Object companiesDataProvider, Object localization, Object bus, Object threading) throws Throwable {
        Object o0 = null;
        int iA6 = 0, iA7 = 0;
        long l0 = 0L;
        o0 = "connectivityManager";
        api.kotlin.jvm.internal.Intrinsics.g(connectivityManager, o0);
        o0 = "browsersManager";
        api.kotlin.jvm.internal.Intrinsics.g(browsersManager, o0);
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.g(storage, o0);
        o0 = "statisticsDataResolver";
        api.kotlin.jvm.internal.Intrinsics.g(statisticsDataResolver, o0);
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(links, o0);
        o0 = "dbAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(dbAdapter, o0);
        o0 = "companiesDataProvider";
        api.kotlin.jvm.internal.Intrinsics.g(companiesDataProvider, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.g(localization, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.c1.n) self).connectivityManager = connectivityManager;
        ((api.c1.n) self).browsersManager = browsersManager;
        ((api.c1.n) self).storage = storage;
        ((api.c1.n) self).dbAdapter = dbAdapter;
        ((api.c1.n) self).companiesDataProvider = companiesDataProvider;
        connectivityManager = "statistics";
        connectivityManager = ((api.m3.Threading) threading).b(connectivityManager);
        ((api.c1.n) self).singleThread = connectivityManager;
        browsersManager = api.java.util.concurrent.atomic.AtomicLong.$allocate();
        l0 = 0L;
        ((api.java.util.concurrent.atomic.AtomicLong) browsersManager).$init(l0);
        ((api.c1.n) self).tempStatisticsIdFactory = browsersManager;
        browsersManager = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) browsersManager).$init();
        ((api.c1.n) self).tempStatistics = browsersManager;
        browsersManager = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) browsersManager).$init();
        ((api.c1.n) self).statisticsIdsToRemove = browsersManager;
        browsersManager = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) browsersManager).$init();
        ((api.c1.n) self).serverAddressSyntheticIdsWithLastTimeToCountSavedBytes = browsersManager;
        browsersManager = api.W2.AppsAndCompaniesStatisticsAssistant.$allocate();
        storage = ((api.D1.Links) links).I();
        links = ((api.c1.n) self).getDomainsWithCompanies();
        ((api.W2.AppsAndCompaniesStatisticsAssistant) browsersManager).$init(storage, links);
        ((api.c1.n) self).appsAndCompaniesStatisticsAssistant = browsersManager;
        storage = api.d1.IndexAssistant.$allocate();
        ((api.d1.IndexAssistant) storage).$init(dbAdapter);
        ((api.c1.n) self).indexAssistant = storage;
        storage = api.d1.ApplicationStatisticsAssistant.$allocate();
        links = api.c1.StatisticsManager$e.$allocate();
        ((api.c1.StatisticsManager$e) links).$init(self);
        ((api.d1.ApplicationStatisticsAssistant) storage).$init(browsersManager, links);
        ((api.c1.n) self).applicationStatisticsAssistant = storage;
        storage = api.d1.SubdomainsByDomainStatisticsAssistant.$allocate();
        links = api.c1.StatisticsManager$C.$allocate();
        ((api.c1.StatisticsManager$C) links).$init(self);
        ((api.d1.SubdomainsByDomainStatisticsAssistant) storage).$init(links);
        ((api.c1.n) self).subdomainsByDomainStatisticsAssistant = storage;
        storage = api.d1.CompanyDomainsStatisticsAssistant.$allocate();
        links = api.c1.StatisticsManager$g.$allocate();
        ((api.c1.StatisticsManager$g) links).$init(self);
        ((api.d1.CompanyDomainsStatisticsAssistant) storage).$init(links);
        ((api.c1.n) self).companyDomainsStatisticsAssistant = storage;
        storage = api.d1.SubdomainStatisticsAssistant.$allocate();
        links = api.c1.StatisticsManager$B.$allocate();
        ((api.c1.StatisticsManager$B) links).$init(self);
        ((api.d1.SubdomainStatisticsAssistant) storage).$init(links);
        ((api.c1.n) self).subdomainStatisticsAssistant = storage;
        storage = api.d1.DomainStatisticsAssistant.$allocate();
        links = api.c1.StatisticsManager$j.$allocate();
        ((api.c1.StatisticsManager$j) links).$init(self);
        ((api.d1.DomainStatisticsAssistant) storage).$init(links);
        ((api.c1.n) self).domainStatisticsAssistant = storage;
        storage = api.d1.CompanyStatisticsAssistant.$allocate();
        links = api.c1.StatisticsManager$h.$allocate();
        ((api.c1.StatisticsManager$h) links).$init(self);
        ((api.d1.CompanyStatisticsAssistant) storage).$init(statisticsDataResolver, links);
        ((api.c1.n) self).companyStatisticsAssistant = storage;
        storage = api.d1.SimplifiedConnectionsStatisticsAssistant.$allocate();
        links = api.c1.StatisticsManager$A.$allocate();
        ((api.c1.StatisticsManager$A) links).$init(self);
        ((api.d1.SimplifiedConnectionsStatisticsAssistant) storage).$init(localization, statisticsDataResolver, links);
        ((api.c1.n) self).simplifiedConnectionsStatisticsAssistant = storage;
        storage = api.d1.AggregatedCompaniesStatisticsAssistant.$allocate();
        links = api.c1.StatisticsManager$d.$allocate();
        ((api.c1.StatisticsManager$d) links).$init(self);
        ((api.d1.AggregatedCompaniesStatisticsAssistant) storage).$init(browsersManager, links);
        ((api.c1.n) self).aggregatedCompaniesStatisticsAssistant = storage;
        browsersManager = api.d1.AggregatedAppStatisticsAssistant.$allocate();
        storage = api.c1.StatisticsManager$c.$allocate();
        ((api.c1.StatisticsManager$c) storage).$init(self);
        ((api.d1.AggregatedAppStatisticsAssistant) browsersManager).$init(statisticsDataResolver, storage);
        ((api.c1.n) self).aggregatedAppStatisticsAssistant = browsersManager;
        browsersManager = api.d1.PersistentStatisticsMergeAssistant.$allocate();
        ((api.d1.PersistentStatisticsMergeAssistant) browsersManager).$init(dbAdapter);
        ((api.c1.n) self).persistentStatisticsMergeAssistant = browsersManager;
        browsersManager = api.f1.ReduceType.CurrentProtectionSession;
        storage = api.g1.CurrentProtectionSessionStrategy.$allocate();
        ((api.g1.CurrentProtectionSessionStrategy) storage).$init(bus, threading);
        browsersManager = api.e7.Tuples$t.a(browsersManager, storage);
        storage = api.f1.ReduceType.SimplifiedConnectionsStatistics;
        statisticsDataResolver = api.h1.SimplifiedConnectionsStatisticsReducer.$allocate();
        links = api.h1.SimplifiedConnectionsStatisticsBundle.$allocate();
        ((api.h1.SimplifiedConnectionsStatisticsBundle) links).$init();
        iA6 = 0;
        dbAdapter = null;
        iA7 = 2;
        ((api.h1.SimplifiedConnectionsStatisticsReducer) statisticsDataResolver).$init(links, dbAdapter, iA7, dbAdapter);
        storage = api.e7.Tuples$t.a(storage, statisticsDataResolver);
        browsersManager = new api.e7.Tuples$n[] {(api.e7.Tuples$n) browsersManager, (api.e7.Tuples$n) storage};
        browsersManager = api.f7.L.j(browsersManager);
        ((api.c1.n) self).reduceStrategies = browsersManager;
        storage = api.f1.ReduceAssistant.$allocate();
        ((api.f1.ReduceAssistant) storage).$init(browsersManager, bus, threading);
        ((api.c1.n) self).reduceAssistant = storage;
        browsersManager = api.com.adguard.android.model.statistics.generated.CompanyCategory.SITE_ANALYTICS;
        storage = api.com.adguard.android.model.statistics.generated.CompanyCategory.MOBILE_ANALYTICS;
        statisticsDataResolver = api.com.adguard.android.model.statistics.generated.CompanyCategory.TELEMETRY;
        browsersManager = new api.com.adguard.android.model.statistics.generated.CompanyCategory[] {(api.com.adguard.android.model.statistics.generated.CompanyCategory) browsersManager, (api.com.adguard.android.model.statistics.generated.CompanyCategory) storage, (api.com.adguard.android.model.statistics.generated.CompanyCategory) statisticsDataResolver};
        browsersManager = api.f7.V.e(browsersManager);
        ((api.c1.n) self).trackersCompanyCategories = browsersManager;
        browsersManager = api.c1.StatisticsManager$a.$allocate();
        ((api.c1.StatisticsManager$a) browsersManager).$init(self);
        ((api.m3.WorkExecutor$P) connectivityManager).d(browsersManager);
        connectivityManager = api.c1.n.C;
        browsersManager = "Statistics manager is initialized";
        ((api.C3.Logger) connectivityManager).info(browsersManager);
        return;
    }

    /** F(Lc1/n;LL5/l;Ljava/lang/String;ILjava/lang/Object;)Ljava/util/List; */
    public static Object F(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg3 = null;
                case 2:
                    arg1 = ((api.c1.n) arg1).E(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** a(Lc1/n;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.c1.n) arg1).C();
        return;
    }

    /** b(Lc1/n;)Ld1/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.c1.n) arg1).aggregatedAppStatisticsAssistant;
        return arg1;
    }

    /** b0(Lc1/n;Ljava/lang/String;Ljava/lang/String;JJJJJILjava/lang/Object;)J */
    public static long b0(Object arg1, Object arg2, Object arg3, long arg4, long arg5, long arg6, long arg7, long arg8, int arg9, Object arg10) throws Throwable {
        Object o3 = null, o4 = null, o5 = null;
        int i0 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg9 & 4;
                    l1 = 0L;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l6 = l1;
                    block = 3; continue;
                case 2:
                    l6 = arg4;
                case 3:
                    i0 = arg9 & 8;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    l8 = l1;
                    block = 6; continue;
                case 5:
                    l8 = arg5;
                case 6:
                    i0 = arg9 & 16;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    l3 = 1L;
                    l10 = l3;
                    block = 9; continue;
                case 8:
                    l10 = arg6;
                case 9:
                    i0 = arg9 & 32;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    l12 = l1;
                    block = 12; continue;
                case 11:
                    l12 = arg7;
                case 12:
                    i0 = arg9 & 64;
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    l14 = l1;
                    block = 15; continue;
                case 14:
                    l14 = arg8;
                case 15:
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    l0 = ((api.c1.n) o3).a0(o4, o5, l6, l8, l10, l12, l14);
                    return l0;
            }
        }
    }

    /** c(Lc1/n;)Ld1/b; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.c1.n) arg1).aggregatedCompaniesStatisticsAssistant;
        return arg1;
    }

    /** d(Lc1/n;)Ld1/c; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.c1.n) arg1).applicationStatisticsAssistant;
        return arg1;
    }

    /** e(Lc1/n;)Ld1/d; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.c1.n) arg1).companyDomainsStatisticsAssistant;
        return arg1;
    }

    /** f(Lc1/n;)Ld1/e; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.c1.n) arg1).companyStatisticsAssistant;
        return arg1;
    }

    /** g(Lc1/n;)Ld1/f; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.c1.n) arg1).domainStatisticsAssistant;
        return arg1;
    }

    /** g0(Lc1/n;JLjava/lang/String;JJJJJILjava/lang/Object;)V */
    public static void g0(Object arg1, long arg2, Object arg3, long arg4, long arg5, long arg6, long arg7, long arg8, int arg9, Object arg10) throws Throwable {
        Object o3 = null, o6 = null;
        int i0 = 0;
        long l1 = 0L, l3 = 0L, l4 = 0L, l7 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l15 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg9 & 4;
                    l1 = 0L;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l7 = l1;
                    block = 3; continue;
                case 2:
                    l7 = arg4;
                case 3:
                    i0 = arg9 & 8;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    l9 = l1;
                    block = 6; continue;
                case 5:
                    l9 = arg5;
                case 6:
                    i0 = arg9 & 16;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    l3 = 1L;
                    l11 = l3;
                    block = 9; continue;
                case 8:
                    l11 = arg6;
                case 9:
                    i0 = arg9 & 32;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    l13 = l1;
                    block = 12; continue;
                case 11:
                    l13 = arg7;
                case 12:
                    i0 = arg9 & 64;
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    l15 = l1;
                    block = 15; continue;
                case 14:
                    l15 = arg8;
                case 15:
                    o3 = arg1;
                    l4 = arg2;
                    o6 = arg3;
                    ((api.c1.n) o3).f0(l4, o6, l7, l9, l11, l13, l15);
                    return;
            }
        }
    }

    /** h(Lc1/n;)Ld1/g; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.c1.n) arg1).indexAssistant;
        return arg1;
    }

    /** i()LC3/n; */
    public static Object i() throws Throwable {
        Object o0 = null;
        o0 = api.c1.n.C;
        return o0;
    }

    /** j(Lc1/n;)Ljava/lang/Object; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.c1.n) arg1).mergeTemporaryStatisticsAndFlushToken;
        return arg1;
    }

    /** k(Lc1/n;)Lf1/a; */
    public static Object k(Object arg1) throws Throwable {
        arg1 = ((api.c1.n) arg1).reduceAssistant;
        return arg1;
    }

    /** l(Lc1/n;)Lm3/L; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.c1.n) arg1).singleThread;
        return arg1;
    }

    /** m(Lc1/n;)Ljava/util/HashSet; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.c1.n) arg1).statisticsIdsToRemove;
        return arg1;
    }

    /** n(Lc1/n;)LA1/e; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.c1.n) arg1).storage;
        return arg1;
    }

    /** o(Lc1/n;)Ld1/j; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.c1.n) arg1).subdomainStatisticsAssistant;
        return arg1;
    }

    /** p(Lc1/n;)Ld1/k; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.c1.n) arg1).subdomainsByDomainStatisticsAssistant;
        return arg1;
    }

    /** q(Lc1/n;)Ljava/util/HashMap; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.c1.n) arg1).tempStatistics;
        return arg1;
    }

    /** r(Lc1/n;)V */
    public static void r(Object arg1) throws Throwable {
        ((api.c1.n) arg1).J();
        return;
    }

    /** s(Lc1/n;)V */
    public static void s(Object arg1) throws Throwable {
        ((api.c1.n) arg1).N();
        return;
    }

    /** t(Lc1/n;)V */
    public static void t(Object arg1) throws Throwable {
        ((api.c1.n) arg1).P();
        return;
    }

    /** u(Lc1/n;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void u(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.c1.n) arg1).Q(arg2, arg3);
        return;
    }

    /** v(Lc1/n;Lm3/H;)V */
    public static void v(Object arg1, Object arg2) throws Throwable {
        ((api.c1.n) arg1).mergeTemporaryStatisticsAndFlushTask = arg2;
        return;
    }

    /** w(Lc1/n;Ljava/lang/Object;)V */
    public static void w(Object arg1, Object arg2) throws Throwable {
        ((api.c1.n) arg1).mergeTemporaryStatisticsAndFlushToken = arg2;
        return;
    }

    /** x(Lc1/n;)V */
    public static void x(Object arg1) throws Throwable {
        ((api.c1.n) arg1).c0();
        return;
    }

    /** y(Lc1/n;Lc1/k;Ljava/lang/String;JJJJJ)Le7/s; */
    public static Object y(Object arg1, Object arg2, Object arg3, long arg4, long arg5, long arg6, long arg7, long arg8) throws Throwable {
        arg1 = ((api.c1.n) arg1).d0(arg2, arg3, arg4, arg5, arg6, arg7, arg8);
        return arg1;
    }

    /** A(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;Ljava/lang/String;ZZ)J */
    public static long A(Object self, Object networkType, Object packageName, int isAppBrowser, int tracker) throws Throwable {
        Object oA3 = null, oA4 = null;
        int iA1 = 0, iA2 = 0;
        long l0 = 0L, l2 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 5L;
                    if (tracker != 0) { block = 2; continue; }
                case 1:
                    tracker = 3;
                    l2 = (long) tracker;
                    l0 = l0 * l2;
                case 2:
                    oA4 = "com.adguard.dns";
                    iA2 = api.kotlin.jvm.internal.Intrinsics.b(oA4, packageName);
                    if (iA2 == 0) { block = 5; continue; }
                case 3:
                    iA1 = 10;
                    lA1 = (long) iA1;
                case 4:
                    l0 = l0 * lA1;
                    block = 9; continue;
                case 5:
                    iA2 = 2;
                    if (isAppBrowser == 0) { block = 7; continue; }
                case 6:
                    lA1 = (long) iA2;
                    block = 4; continue;
                case 7:
                    oA3 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.Cellular;
                    if (networkType != oA3) { block = 9; continue; }
                case 8:
                    lA1 = (long) iA2;
                    l0 = l0 / lA1;
                case 9:
                    iA1 = 1024;
                    lA1 = (long) iA1;
                    l0 = l0 * lA1;
                    return l0;
            }
        }
    }

    /** B()V */
    public static void B(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.c1.n) self).singleThread;
        o1 = api.c1.StatisticsManager$f.$allocate();
        ((api.c1.StatisticsManager$f) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** C()V */
    public static void C(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0;
        long l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.c1.n.C;
                    o1 = "Request \'debounce temporary statistics merge once\' received";
                    ((api.C3.Logger) o0).debug(o1);
                    o0 = ((api.c1.n) self).mergeTemporaryStatisticsAndFlushToken;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) o0).$init();
                    ((api.c1.n) self).mergeTemporaryStatisticsAndFlushToken = o0;
                case 3:
                    try {
                        o1 = ((api.c1.n) self).singleThread;
                        l2 = api.c1.n.D;
                        o4 = api.c1.StatisticsManager$i.$allocate();
                        ((api.c1.StatisticsManager$i) o4).$init(self, o0);
                        o1 = ((api.m3.WorkExecutor$P) o1).a(l2, o4);
                        o2 = ((api.c1.n) self).mergeTemporaryStatisticsAndFlushToken;
                        if (o2 != o0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        ((api.c1.n) self).mergeTemporaryStatisticsAndFlushTask = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o1 = caughtError;
                    block = 8; continue;
                case 7:
                    return;
                case 8:
                    o2 = ((api.c1.n) self).mergeTemporaryStatisticsAndFlushToken;
                    if (o2 != o0) { block = 10; continue; }
                case 9:
                    i0 = 0;
                    o0 = null;
                    ((api.c1.n) self).mergeTemporaryStatisticsAndFlushToken = o0;
                    ((api.c1.n) self).mergeTemporaryStatisticsAndFlushTask = o0;
                case 10:
                    throw (Throwable) o1;
            }
        }
    }

    /** D(LL5/l;)Ljava/util/List; */
    public static Object D(Object self, Object period) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "period";
        api.kotlin.jvm.internal.Intrinsics.g(period, o0);
        o0 = ((api.c1.n) self).singleThread;
        o1 = api.c1.StatisticsManager$k.$allocate();
        ((api.c1.StatisticsManager$k) o1).$init(self, period);
        period = api.m3.WorkExecutor$Q.a(o0, o1);
        period = ((api.m3.Future) period).c();
        period = bridge.Runtime.cast(period, api.java.util.List.class);
        return period;
    }

    /** E(LL5/l;Ljava/lang/String;)Ljava/util/List; */
    public static Object E(Object self, Object period, Object packageName) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "period";
        api.kotlin.jvm.internal.Intrinsics.g(period, o0);
        o0 = ((api.c1.n) self).singleThread;
        o1 = api.c1.StatisticsManager$l.$allocate();
        ((api.c1.StatisticsManager$l) o1).$init(self, period, packageName);
        period = api.m3.WorkExecutor$Q.a(o0, o1);
        period = ((api.m3.Future) period).c();
        period = bridge.Runtime.cast(period, api.java.util.List.class);
        return period;
    }

    /** G()Ljava/util/Map; */
    public static Object getDomainsWithCompanies(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c1.n) self).companiesDataProvider;
        o0 = ((api.z1.CompaniesDataProvider) o0).f();
        return o0;
    }

    /** H()Ljava/lang/Long; */
    public static Object H(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c1.n) self).dbAdapter;
                    o1 = api.C1.StatisticsTableInfo.c;
                    o2 = "SELECT MIN(average_time) AS min_time FROM statistics";
                    o0 = ((api.h4.DatabaseAdapter) o0).A(o1, o2);
                    o0 = ((api.e4.StorageValue) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.h4.RowIterator.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    try {
                        o2 = ((api.h4.RowIterator) o0).V();
                        if (o2 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o3 = "min_time";
                        o2 = ((api.h4.Row) o2).a(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 7; continue;
                case 5:
                    o1 = caughtError;
                    block = 8; continue;
                case 6:
                    o2 = o1;
                case 7:
                    api.r7.AutoCloseableJVM.a(o0, o1);
                    return o2;
                case 8:
                    try {
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    o2 = caughtError;
                    api.r7.AutoCloseableJVM.a(o0, o1);
                    throw (Throwable) o2;
            }
        }
    }

    /** I(LL5/l;)Ljava/util/List; */
    public static Object I(Object self, Object period) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "period";
                    api.kotlin.jvm.internal.Intrinsics.g(period, o0);
                    o0 = ((api.c1.n) self).reduceStrategies;
                    o1 = api.f1.ReduceType.SimplifiedConnectionsStatistics;
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.g1.ReduceStrategy.class);
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    i1 = (o0 instanceof api.h1.SimplifiedConnectionsStatisticsReducer ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.h1.SimplifiedConnectionsStatisticsReducer.class);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    if (o0 == null) { block = 10; continue; }
                case 5:
                    i1 = ((api.h1.SimplifiedConnectionsStatisticsReducer) o0).getInflated();
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.c1.n) self).singleThread;
                    o2 = api.c1.StatisticsManager$m.e;
                    o1 = api.m3.WorkExecutor$Q.a(o1, o2);
                    ((api.m3.Future) o1).c();
                case 7:
                    o0 = ((api.h1.SimplifiedConnectionsStatisticsReducer) o0).i();
                    if (o0 == null) { block = 10; continue; }
                case 8:
                    period = ((api.h1.SimplifiedConnectionsStatisticsBundle) o0).d(period);
                    if (period == null) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    period = api.f7.q.m();
                case 11:
                    return period;
            }
        }
    }

    /** J()V */
    public static void J(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null, o12 = null, o14 = null, o15 = null, o16 = null, o17 = null, o19 = null, o20 = null, o21 = null;
        int i3 = 0, i4 = 0, i7 = 0, i8 = 0, i10 = 0, i13 = 0, i15 = 0, i18 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = api.c1.n.C;
                    o2 = "Request \'inflate reducers\' received";
                    ((api.C3.Logger) o1).info(o2);
                    l1 = api.java.lang.System.currentTimeMillis();
                    o3 = api.L5.TimeRangeUnit$d.$allocate();
                    ((api.L5.TimeRangeUnit$d) o3).$init();
                    o4 = api.L5.TimeRangeUnit$f.$allocate();
                    ((api.L5.TimeRangeUnit$f) o4).$init();
                    o5 = api.L5.TimeRangeUnit$e.$allocate();
                    ((api.L5.TimeRangeUnit$e) o5).$init();
                    o6 = api.L5.a.$allocate();
                    ((api.L5.a) o6).$init();
                    i7 = 4;
                    o7 = new api.L5.TimeRangeUnit$l[i7];
                    i8 = 0;
                    o8 = null;
                    ((Object[]) o7)[i8] = o3;
                    i13 = 1;
                    ((Object[]) o7)[i13] = o4;
                    i3 = 2;
                    ((Object[]) o7)[i3] = o5;
                    i3 = 3;
                    ((Object[]) o7)[i3] = o6;
                    o14 = api.f7.q.p(o7);
                    o3 = ((api.c1.n) o0).reduceStrategies;
                    o4 = api.f1.ReduceType.SimplifiedConnectionsStatistics;
                    o3 = ((api.java.util.HashMap) o3).get(o4);
                    o3 = bridge.Runtime.cast(o3, api.g1.ReduceStrategy.class);
                    if (o3 == null) { block = 20; continue; }
                case 1:
                    i4 = (o3 instanceof api.h1.SimplifiedConnectionsStatisticsReducer ? 1 : 0);
                    i15 = 0;
                    o15 = null;
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    o3 = bridge.Runtime.cast(o3, api.h1.SimplifiedConnectionsStatisticsReducer.class);
                    o12 = o3;
                    block = 4; continue;
                case 3:
                    o12 = o15;
                case 4:
                    if (o12 == null) { block = 20; continue; }
                case 5:
                    o16 = ((api.c1.n) self).H();
                    o17 = ((api.java.util.Collection) o14).iterator();
                    i18 = i8;
                case 6:
                    i3 = ((api.java.util.Iterator) o17).hasNext();
                    if (i3 == 0) { block = 19; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) o17).next();
                    if (i18 != 0) { block = 9; continue; }
                case 8:
                    o4 = o15;
                    block = 10; continue;
                case 9:
                    i4 = i18 + -1;
                    o4 = api.f7.q.f0(o14, i4);
                case 10:
                    o19 = o3;
                    o19 = bridge.Runtime.cast(o19, api.L5.TimeRangeUnit$l.class);
                    o4 = bridge.Runtime.cast(o4, api.L5.TimeRangeUnit$l.class);
                    if (o4 == null) { block = 12; continue; }
                case 11:
                    o3 = api.L5.TimeRangeUnit$b.$allocate();
                    l6 = ((api.L5.TimeRangeUnit$l) o19).c();
                    l8 = ((api.L5.TimeRangeUnit$l) o4).c();
                    i10 = 0;
                    o10 = null;
                    o11 = ((api.L5.TimeRangeUnit$l) o19).f();
                    o5 = o3;
                    ((api.L5.TimeRangeUnit$b) o5).$init(l6, l8, i10, o11);
                    o20 = o3;
                    block = 13; continue;
                case 12:
                    o20 = o19;
                case 13:
                    if (o16 == null) { block = 17; continue; }
                case 14:
                    l3 = ((api.L5.TimeRangeUnit$l) o20).e();
                    l5 = ((api.java.lang.Long) o16).longValue();
                    i3 = Long.compare(l3, l5);
                    if (i3 < 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    o21 = o12;
                    block = 18; continue;
                case 17:
                    o3 = ((api.c1.n) o0).simplifiedConnectionsStatisticsAssistant;
                    l5 = ((api.L5.TimeRangeUnit$l) o20).c();
                    l7 = ((api.L5.TimeRangeUnit$l) o20).e();
                    i4 = 1;
                    l9 = l1;
                    o11 = o12;
                    o21 = o12;
                    o12 = o19;
                    ((api.d1.SimplifiedConnectionsStatisticsAssistant) o3).d(i4, l5, l7, l9, o11, o12);
                    o3 = ((api.c1.n) o0).simplifiedConnectionsStatisticsAssistant;
                    l5 = ((api.L5.TimeRangeUnit$l) o20).c();
                    l7 = ((api.L5.TimeRangeUnit$l) o20).e();
                    i4 = 0;
                    o4 = null;
                    o11 = o21;
                    ((api.d1.SimplifiedConnectionsStatisticsAssistant) o3).d(i4, l5, l7, l9, o11, o12);
                case 18:
                    i18 = i18 + 1;
                    o12 = o21;
                    block = 6; continue;
                case 19:
                    o3 = o12;
                    ((api.h1.SimplifiedConnectionsStatisticsReducer) o3).setInflated(i13);
                    o1 = api.c1.n.C;
                    o2 = "Request \'inflate reducers\' processed";
                    ((api.C3.Logger) o1).info(o2);
                case 20:
                    return;
            }
        }
    }

    /** K(Ljava/lang/String;)Z */
    public static int K(Object self, Object domain) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (domain != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.c1.n) self).appsAndCompaniesStatisticsAssistant;
                    domain = ((api.W2.AppsAndCompaniesStatisticsAssistant) o1).a(domain);
                    if (domain == null) { block = 6; continue; }
                case 3:
                    domain = ((api.e7.Tuples$n) domain).d();
                    domain = bridge.Runtime.cast(domain, api.t1.Company.class);
                    if (domain == null) { block = 6; continue; }
                case 4:
                    domain = ((api.t1.Company) domain).a();
                    if (domain == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.c1.n) self).trackersCompanyCategories;
                    i0 = ((api.java.util.HashSet) o0).contains(domain);
                case 6:
                    return i0;
            }
        }
    }

    /** L(J)V */
    public static void L(Object self, long id) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.c1.n) self).singleThread;
        o1 = api.c1.StatisticsManager$n.$allocate();
        ((api.c1.StatisticsManager$n) o1).$init(self, id);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** M(Ljava/util/Collection;)V */
    public static void M(Object self, Object ids) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "ids";
        api.kotlin.jvm.internal.Intrinsics.g(ids, o0);
        o0 = ((api.c1.n) self).singleThread;
        o1 = api.c1.n$o.$allocate();
        ((api.c1.n$o) o1).$init(self, ids);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** N()V */
    public static void N(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.c1.n.C;
                    o1 = "Request \'merge persistent statistics and flush\' received";
                    ((api.C3.Logger) o0).info(o1);
                    o1 = ((api.c1.n) self).indexAssistant;
                    ((api.d1.IndexAssistant) o1).b();
                    ((api.c1.n) self).P();
                    o1 = ((api.c1.n) self).persistentStatisticsMergeAssistant;
                    o2 = ((api.c1.n) self).H();
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    l2 = ((api.java.lang.Long) o2).longValue();
                    block = 3; continue;
                case 2:
                    l2 = 0L;
                case 3:
                    ((api.d1.PersistentStatisticsMergeAssistant) o1).a(l2);
                    o1 = "Request \'merge persistent statistics and flush\' processed";
                    ((api.C3.Logger) o0).info(o1);
                    o0 = ((api.c1.n) self).indexAssistant;
                    ((api.d1.IndexAssistant) o0).a();
                    return;
            }
        }
    }

    /** O()V */
    public static void O(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.c1.n) self).singleThread;
        o1 = api.c1.n$p.$allocate();
        ((api.c1.n$p) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** P()V */
    public static void P(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o12 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        long l4 = 0L, l5 = 0L, l7 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l20 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = api.c1.n.C;
                    o2 = "Request \'merge temporary statistics and flush\' received";
                    ((api.C3.Logger) o0).info(o2);
                    o0 = ((api.c1.n) o1).reduceAssistant;
                    ((api.f1.ReduceAssistant) o0).e();
                    o0 = api.L5.TimeRangeUnit$d.$allocate();
                    ((api.L5.TimeRangeUnit$d) o0).$init();
                    o0 = ((api.L5.TimeRangeUnit$l) o0).f();
                    o2 = ((api.c1.n) o1).tempStatistics;
                    o3 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o3).$init();
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 13; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o4).getValue();
                    o4 = bridge.Runtime.cast(o4, api.c1.StatisticsData.class);
                    l5 = ((api.c1.StatisticsData) o4).g();
                    l7 = 0L;
                    i5 = Long.compare(l5, l7);
                    if (i5 != 0) { block = 10; continue; }
                case 3:
                    l5 = ((api.c1.StatisticsData) o4).e();
                    i5 = Long.compare(l5, l7);
                    if (i5 != 0) { block = 10; continue; }
                case 4:
                    l5 = ((api.c1.StatisticsData) o4).f();
                    i5 = Long.compare(l5, l7);
                    if (i5 != 0) { block = 10; continue; }
                case 5:
                    l5 = ((api.c1.StatisticsData) o4).b();
                    i5 = Long.compare(l5, l7);
                    if (i5 != 0) { block = 10; continue; }
                case 6:
                    l5 = ((api.c1.StatisticsData) o4).c();
                    i5 = Long.compare(l5, l7);
                    if (i5 != 0) { block = 10; continue; }
                case 7:
                    l5 = ((api.c1.StatisticsData) o4).d();
                    i5 = Long.compare(l5, l7);
                    if (i5 != 0) { block = 10; continue; }
                case 8:
                    l5 = ((api.c1.StatisticsData) o4).l();
                    i5 = Long.compare(l5, l7);
                    if (i5 != 0) { block = 10; continue; }
                case 9:
                    block = 1; continue;
                case 10:
                    l5 = ((api.c1.StatisticsData) o4).k();
                    l10 = ((api.L5.TruncateUnit$n) o0).a(l5);
                    o5 = ((api.c1.StatisticsData) o4).i();
                    o6 = ((api.c1.StatisticsData) o4).j();
                    o7 = ((api.c1.StatisticsData) o4).h();
                    i7 = ((api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType) o7).getCode();
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    ((api.java.lang.StringBuilder) o8).append(o5);
                    o5 = "_";
                    ((api.java.lang.StringBuilder) o8).append(o5);
                    ((api.java.lang.StringBuilder) o8).append(o6);
                    ((api.java.lang.StringBuilder) o8).append(o5);
                    ((api.java.lang.StringBuilder) o8).append(i7);
                    ((api.java.lang.StringBuilder) o8).append(o5);
                    ((api.java.lang.StringBuilder) o8).append(l10);
                    o5 = ((api.java.lang.StringBuilder) o8).$toString();
                    o6 = ((api.java.util.Map) o3).get(o5);
                    if (o6 != null) { block = 12; continue; }
                case 11:
                    o7 = api.B1.PersistentStatisticsData.l;
                    o8 = ((api.c1.StatisticsData) o4).i();
                    o9 = ((api.c1.StatisticsData) o4).h();
                    o12 = ((api.c1.StatisticsData) o4).j();
                    o6 = ((api.B1.PersistentStatisticsData$a) o7).a(o8, o9, l10, o12);
                    ((api.java.util.Map) o3).put(o5, o6);
                case 12:
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.B1.PersistentStatisticsData.class);
                    l8 = ((api.c1.StatisticsData) o4).g();
                    l10 = ((api.c1.StatisticsData) o4).e();
                    l12 = ((api.c1.StatisticsData) o4).f();
                    l14 = ((api.c1.StatisticsData) o4).b();
                    l16 = ((api.c1.StatisticsData) o4).c();
                    l18 = ((api.c1.StatisticsData) o4).d();
                    l20 = ((api.c1.StatisticsData) o4).l();
                    ((api.B1.PersistentStatisticsData) o7).l(l8, l10, l12, l14, l16, l18, l20);
                    ((api.c1.StatisticsData) o4).m();
                    block = 1; continue;
                case 13:
                    try {
                        o0 = ((api.c1.n) o1).storage;
                        o2 = ((api.java.util.HashMap) o3).values();
                        o4 = "<get-values>(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o2, o4);
                        ((api.A1.StatisticsStorage) o0).a(o2);
                        o0 = ((api.c1.n) o1).statisticsIdsToRemove;
                        i0 = ((api.java.util.HashSet) o0).size();
                        o2 = ((api.c1.n) o1).statisticsIdsToRemove;
                        o2 = ((api.java.lang.Iterable) o2).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 14:
                    try {
                        i4 = ((api.java.util.Iterator) o2).hasNext();
                        if (i4 == 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    try {
                        o4 = ((api.java.util.Iterator) o2).next();
                        o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                        l4 = ((api.java.lang.Number) o4).longValue();
                        o6 = ((api.c1.n) o1).tempStatistics;
                        o4 = api.java.lang.Long.valueOf(l4);
                        ((api.java.util.HashMap) o6).remove(o4);
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    try {
                        o0 = caughtError;
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 17:
                    try {
                        o2 = ((api.c1.n) o1).statisticsIdsToRemove;
                        ((api.java.util.HashSet) o2).clear();
                        o2 = api.c1.n.C;
                        i3 = ((api.java.util.HashMap) o3).size();
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "All finished temporary statistics flushed, data count to flush: ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(i3);
                        o3 = ", IDs count to remove: ";
                        ((api.java.lang.StringBuilder) o4).append(o3);
                        ((api.java.lang.StringBuilder) o4).append(i0);
                        o0 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.C3.Logger) o2).info(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 18:
                    block = 20; continue;
                case 19:
                    o2 = api.c1.n.C;
                    o3 = "Can\'t merge temporary statistics and flush";
                    ((api.C3.Logger) o2).error(o3, o0);
                case 20:
                    return;
            }
        }
    }

    /** Q(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void Q(Object self, Object query, Object process) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c1.n) self).dbAdapter;
                    o1 = api.C1.StatisticsTableInfo.c;
                    query = ((api.h4.DatabaseAdapter) o0).A(o1, query);
                    query = ((api.e4.StorageValue) query).a();
                    query = bridge.Runtime.cast(query, api.h4.RowIterator.class);
                    if (query == null) { block = 9; continue; }
                case 1:
                    try {
                        o0 = ((api.java.lang.Iterable) query).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        ((api.kotlin.jvm.functions.Function1) process).invoke(o1);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        process = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        process = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    iA2 = 0;
                    process = null;
                    api.r7.AutoCloseableJVM.a(query, process);
                    block = 9; continue;
                case 7:
                    try {
                        throw (Throwable) process;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    o0 = caughtError;
                    api.r7.AutoCloseableJVM.a(query, process);
                    throw (Throwable) o0;
                case 9:
                    return;
            }
        }
    }

    /** R()Lm3/s; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.c1.n.C;
        o1 = "Request \'process recording stop and flush temporary statistics\' received";
        ((api.C3.Logger) o0).info(o1);
        o0 = ((api.c1.n) self).singleThread;
        o1 = api.c1.StatisticsManager$q.$allocate();
        ((api.c1.StatisticsManager$q) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        return o0;
    }

    /** S()V */
    public static void S(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.c1.n.C;
        o1 = "Request \'process recording stop and flush temporary statistics\' received";
        ((api.C3.Logger) o0).info(o1);
        o0 = ((api.c1.n) self).singleThread;
        o1 = api.c1.StatisticsManager$r.$allocate();
        ((api.c1.StatisticsManager$r) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** T(LL5/l;Ljava/lang/String;)Lc1/d; */
    public static Object T(Object self, Object timeRangeUnit, Object packageName) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "timeRangeUnit";
        api.kotlin.jvm.internal.Intrinsics.g(timeRangeUnit, o0);
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.g(packageName, o0);
        o0 = ((api.c1.n) self).singleThread;
        o1 = api.c1.StatisticsManager$s.$allocate();
        ((api.c1.StatisticsManager$s) o1).$init(self, timeRangeUnit, packageName);
        timeRangeUnit = api.m3.WorkExecutor$Q.a(o0, o1);
        timeRangeUnit = ((api.m3.Future) timeRangeUnit).c();
        timeRangeUnit = bridge.Runtime.cast(timeRangeUnit, api.c1.ApplicationStatistics.class);
        return timeRangeUnit;
    }

    /** U(LL5/l;Ljava/lang/String;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Lc1/f; */
    public static Object U(Object self, Object period, Object company, Object networkTypeForDataUsage) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "period";
        api.kotlin.jvm.internal.Intrinsics.g(period, o0);
        o0 = "company";
        api.kotlin.jvm.internal.Intrinsics.g(company, o0);
        o0 = ((api.c1.n) self).singleThread;
        o1 = api.c1.StatisticsManager$t.$allocate();
        ((api.c1.StatisticsManager$t) o1).$init(self, period, company, networkTypeForDataUsage);
        period = api.m3.WorkExecutor$Q.a(o0, o1);
        period = ((api.m3.Future) period).c();
        period = bridge.Runtime.cast(period, api.c1.CompanyStatistics.class);
        return period;
    }

    /** V(LL5/l;Ljava/lang/String;)Lc1/h; */
    public static Object V(Object self, Object period, Object domain) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "period";
        api.kotlin.jvm.internal.Intrinsics.g(period, o0);
        o0 = "domain";
        api.kotlin.jvm.internal.Intrinsics.g(domain, o0);
        o0 = ((api.c1.n) self).singleThread;
        o1 = api.c1.StatisticsManager$u.$allocate();
        ((api.c1.StatisticsManager$u) o1).$init(self, period, domain);
        period = api.m3.WorkExecutor$Q.a(o0, o1);
        period = ((api.m3.Future) period).c();
        period = bridge.Runtime.cast(period, api.c1.DomainStatistics.class);
        return period;
    }

    /** W(LL5/l;Ljava/lang/String;)Ljava/util/Map; */
    public static Object W(Object self, Object timeRangeUnit, Object company) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "timeRangeUnit";
        api.kotlin.jvm.internal.Intrinsics.g(timeRangeUnit, o0);
        o0 = "company";
        api.kotlin.jvm.internal.Intrinsics.g(company, o0);
        o0 = ((api.c1.n) self).singleThread;
        o1 = api.c1.StatisticsManager$v.$allocate();
        ((api.c1.StatisticsManager$v) o1).$init(self, timeRangeUnit, company);
        timeRangeUnit = api.m3.WorkExecutor$Q.a(o0, o1);
        timeRangeUnit = ((api.m3.Future) timeRangeUnit).c();
        timeRangeUnit = bridge.Runtime.cast(timeRangeUnit, api.java.util.Map.class);
        return timeRangeUnit;
    }

    /** X(LL5/l;Ljava/lang/String;)Lc1/q; */
    public static Object X(Object self, Object period, Object subdomain) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "period";
        api.kotlin.jvm.internal.Intrinsics.g(period, o0);
        o0 = "subdomain";
        api.kotlin.jvm.internal.Intrinsics.g(subdomain, o0);
        o0 = ((api.c1.n) self).singleThread;
        o1 = api.c1.StatisticsManager$w.$allocate();
        ((api.c1.StatisticsManager$w) o1).$init(self, period, subdomain);
        period = api.m3.WorkExecutor$Q.a(o0, o1);
        period = ((api.m3.Future) period).c();
        period = bridge.Runtime.cast(period, api.c1.SubdomainStatistics.class);
        return period;
    }

    /** Y(LL5/l;Ljava/lang/String;)Ljava/util/Map; */
    public static Object Y(Object self, Object timeRangeUnit, Object domain) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "timeRangeUnit";
        api.kotlin.jvm.internal.Intrinsics.g(timeRangeUnit, o0);
        o0 = "domain";
        api.kotlin.jvm.internal.Intrinsics.g(domain, o0);
        o0 = ((api.c1.n) self).singleThread;
        o1 = api.c1.StatisticsManager$x.$allocate();
        ((api.c1.StatisticsManager$x) o1).$init(self, timeRangeUnit, domain);
        timeRangeUnit = api.m3.WorkExecutor$Q.a(o0, o1);
        timeRangeUnit = ((api.m3.Future) timeRangeUnit).c();
        timeRangeUnit = bridge.Runtime.cast(timeRangeUnit, api.java.util.Map.class);
        return timeRangeUnit;
    }

    /** Z(Ljava/lang/String;Ljava/lang/String;)J */
    public static long Z(Object self, Object packageName, Object serverAddress) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o10 = null;
        long l3 = 0L, l8 = 0L;
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.g(packageName, o0);
        o0 = "serverAddress";
        api.kotlin.jvm.internal.Intrinsics.g(serverAddress, o0);
        o0 = ((api.c1.n) self).tempStatisticsIdFactory;
        l8 = ((api.java.util.concurrent.atomic.AtomicLong) o0).getAndIncrement();
        o0 = ((api.c1.n) self).connectivityManager;
        o0 = ((api.F3.ConnectivityManager) o0).getConnectivityState();
        o6 = ((api.F3.ConnectivityState$f) o0).b();
        o0 = ((api.c1.n) self).singleThread;
        o10 = api.c1.StatisticsManager$y.$allocate();
        o1 = o10;
        o2 = self;
        l3 = l8;
        o5 = packageName;
        o7 = serverAddress;
        ((api.c1.StatisticsManager$y) o1).$init(o2, l3, o5, o6, o7);
        ((api.m3.WorkExecutor$P) o0).d(o10);
        return l8;
    }

    /** a0(Ljava/lang/String;Ljava/lang/String;JJJJJ)J */
    public static long a0(Object self, Object packageName, Object serverAddress, long blockedAdsOrTrackers, long blockedThreats, long totalRequests, long bytesSent, long bytesReceived) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o20 = null, o21 = null, o22 = null;
        long l2 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l16 = 0L, l18 = 0L;
        o0 = self;
        o1 = self;
        o7 = self;
        o4 = packageName;
        o6 = serverAddress;
        l8 = blockedAdsOrTrackers;
        l10 = blockedThreats;
        l12 = totalRequests;
        l14 = bytesSent;
        l16 = bytesReceived;
        o2 = "packageName";
        o3 = packageName;
        api.kotlin.jvm.internal.Intrinsics.g(o3, o2);
        o2 = ((api.c1.n) o0).tempStatisticsIdFactory;
        l18 = ((api.java.util.concurrent.atomic.AtomicLong) o2).getAndIncrement();
        l2 = l18;
        o5 = ((api.c1.n) o0).connectivityManager;
        o5 = ((api.F3.ConnectivityManager) o5).getConnectivityState();
        o5 = ((api.F3.ConnectivityState$f) o5).b();
        o20 = o1;
        o1 = ((api.c1.n) o0).singleThread;
        packageName = o1;
        o1 = api.c1.StatisticsManager$z.$allocate();
        o0 = o1;
        o21 = packageName;
        o22 = o1;
        o1 = o20;
        ((api.c1.StatisticsManager$z) o0).$init(o1, l2, o4, o5, o6, o7, l8, l10, l12, l14, l16);
        o0 = o21;
        o1 = o22;
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return l18;
    }

    /** c0()V */
    public static void c0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c1.n) self).mergeTemporaryStatisticsAndFlushTask;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.m3.ScheduledWork) o0).cancel();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.c1.n) self).mergeTemporaryStatisticsAndFlushTask = o0;
                    ((api.c1.n) self).mergeTemporaryStatisticsAndFlushToken = o0;
                    o0 = ((api.c1.n) self).statisticsIdsToRemove;
                    o1 = ((api.c1.n) self).tempStatistics;
                    o1 = ((api.java.util.HashMap) o1).keySet();
                    ((api.java.util.AbstractCollection) o0).addAll(o1);
                    ((api.c1.n) self).P();
                    o0 = ((api.c1.n) self).serverAddressSyntheticIdsWithLastTimeToCountSavedBytes;
                    ((api.java.util.HashMap) o0).clear();
                    return;
            }
        }
    }

    /** d0(Lc1/k;Ljava/lang/String;JJJJJ)Le7/s; */
    public static Object d0(Object self, Object arg1, Object arg2, long arg3, long arg4, long arg5, long arg6, long arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o8 = null;
        int i5 = 0, i9 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l6 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o8 = self;
                    o4 = arg2;
                    i9 = ((api.c1.n) self).K(arg2);
                    o2 = ((api.c1.StatisticsData) arg1).h();
                    o3 = ((api.c1.StatisticsData) arg1).i();
                    o1 = self;
                    i5 = i9;
                    l6 = arg3;
                    l1 = ((api.c1.n) o1).z(o2, o3, o4, i5, l6);
                    l3 = ((api.c1.StatisticsData) arg1).f();
                    l3 = l3 + l1;
                    ((api.c1.StatisticsData) arg1).r(l3);
                    l3 = 0L;
                    if (i9 == 0) { block = 2; continue; }
                case 1:
                    l5 = ((api.c1.StatisticsData) arg1).d();
                    l5 = l5 + arg3;
                    ((api.c1.StatisticsData) arg1).p(l5);
                    l5 = l3;
                    l3 = arg3;
                    block = 3; continue;
                case 2:
                    l5 = ((api.c1.StatisticsData) arg1).b();
                    l5 = l5 + arg3;
                    ((api.c1.StatisticsData) arg1).n(l5);
                    l5 = arg3;
                case 3:
                    l9 = ((api.c1.StatisticsData) arg1).c();
                    l9 = l9 + arg4;
                    ((api.c1.StatisticsData) arg1).o(l9);
                    l9 = ((api.c1.StatisticsData) arg1).g();
                    l9 = l9 + arg6;
                    ((api.c1.StatisticsData) arg1).s(l9);
                    l9 = ((api.c1.StatisticsData) arg1).e();
                    l9 = l9 + arg7;
                    ((api.c1.StatisticsData) arg1).q(l9);
                    l9 = ((api.c1.StatisticsData) arg1).l();
                    l9 = l9 + arg5;
                    ((api.c1.StatisticsData) arg1).t(l9);
                    o0 = api.e7.Tuples$s.$allocate();
                    o3 = api.java.lang.Long.valueOf(l3);
                    o4 = api.java.lang.Long.valueOf(l5);
                    o1 = api.java.lang.Long.valueOf(l1);
                    ((api.e7.Tuples$s) o0).$init(o3, o4, o1);
                    return o0;
            }
        }
    }

    /** e0(JJJ)V */
    public static void e0(Object self, long id, long bytesSent, long bytesReceived) throws Throwable {
        Object o0 = null, o1 = null, o8 = null, o9 = null, o10 = null;
        long l2 = 0L, l4 = 0L, l6 = 0L;
        o8 = self;
        o9 = ((api.c1.n) o8).singleThread;
        o10 = api.c1.StatisticsManager$o.$allocate();
        o0 = o10;
        o1 = self;
        l2 = id;
        l4 = bytesSent;
        l6 = bytesReceived;
        ((api.c1.StatisticsManager$o) o0).$init(o1, l2, l4, l6);
        ((api.m3.WorkExecutor$P) o9).d(o10);
        return;
    }

    /** f0(JLjava/lang/String;JJJJJ)V */
    public static void f0(Object self, long id, Object serverAddress, long blockedAdsOrTrackers, long blockedThreats, long totalRequests, long bytesSent, long bytesReceived) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o14 = null, o16 = null;
        long l3 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L;
        o0 = api.c1.n.l(self);
        o14 = api.c1.StatisticsManager$p.$allocate();
        o1 = o14;
        o2 = self;
        l3 = id;
        o5 = serverAddress;
        l6 = blockedAdsOrTrackers;
        l8 = blockedThreats;
        l10 = totalRequests;
        l12 = bytesSent;
        o16 = o14;
        l14 = bytesReceived;
        ((api.c1.StatisticsManager$p) o1).$init(o2, l3, o5, l6, l8, l10, l12, l14);
        o1 = o16;
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** z(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;Ljava/lang/String;Ljava/lang/String;ZJ)J */
    public static long z(Object self, Object networkType, Object packageName, Object serverAddress, int tracker, long blockedAdsOrTrackers) throws Throwable {
        Object o2 = null, oA6 = null;
        int i2 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L, l5 = 0L, lA2 = 0L, lA4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i2 = Long.compare(blockedAdsOrTrackers, l0);
                    if (i2 > 0) { block = 2; continue; }
                case 1:
                    return l0;
                case 2:
                    o2 = ((api.c1.n) self).browsersManager;
                    i2 = ((api.r.BrowsersManager) o2).a(packageName);
                    l3 = ((api.c1.n) self).A(networkType, packageName, i2, tracker);
                    blockedAdsOrTrackers = blockedAdsOrTrackers * l3;
                    networkType = api.x7.Random$c.e;
                    l5 = 1L;
                    blockedAdsOrTrackers = blockedAdsOrTrackers + l5;
                    lA4 = ((api.x7.Random$a) networkType).g(l3, blockedAdsOrTrackers);
                    if (serverAddress == null) { block = 11; continue; }
                case 3:
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 11; continue;
                case 5:
                    networkType = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) networkType).$init();
                    ((api.java.lang.StringBuilder) networkType).append(packageName);
                    packageName = "_";
                    ((api.java.lang.StringBuilder) networkType).append(packageName);
                    ((api.java.lang.StringBuilder) networkType).append(serverAddress);
                    networkType = ((api.java.lang.StringBuilder) networkType).$toString();
                    lA2 = api.java.lang.System.currentTimeMillis();
                    oA6 = ((api.c1.n) self).serverAddressSyntheticIdsWithLastTimeToCountSavedBytes;
                    oA6 = ((api.java.util.HashMap) oA6).get(networkType);
                    oA6 = bridge.Runtime.cast(oA6, api.java.lang.Long.class);
                    if (oA6 != null) { block = 7; continue; }
                case 6:
                    packageName = api.java.lang.Long.valueOf(lA2);
                    serverAddress = ((api.c1.n) self).serverAddressSyntheticIdsWithLastTimeToCountSavedBytes;
                    ((api.java.util.Map) serverAddress).put(networkType, packageName);
                    return lA4;
                case 7:
                    l2 = ((api.java.lang.Number) oA6).longValue();
                    lA2 = lA2 - l2;
                    l2 = 500L;
                    iA1 = Long.compare(lA2, l2);
                    if (iA1 >= 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    l0 = lA4;
                case 10:
                    return l0;
                case 11:
                    return lA4;
            }
        }
    }
}
