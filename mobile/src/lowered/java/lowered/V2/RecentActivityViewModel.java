package lowered.V2;

/** RecentActivityViewModel.kt (V2.l) */
public final class RecentActivityViewModel {
    /** LV2/l$f; */
    public static Object r;
    /** LG/n; */
    public Object filteringLogManager;
    /** Lh/d; */
    public Object appsProvider;
    /** La1/a; */
    public Object settingsManager;
    /** Lm3/e; */
    public Object bus;
    /** LC5/a; */
    public Object eventsHolder;
    /** LC5/a; */
    public Object companiesHolder;
    /** LC5/a; */
    public Object packageNamesToLabelsHolder;
    /** Ljava/util/Set; */
    public Object injectionHosts;
    /** LW2/c; */
    public Object assistant;
    /** Lm3/L; */
    public Object companiesUpdateSingleThread;
    /** Lm3/O; */
    public Object recyclerUpdates;
    public String currentSearchQuery;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.V2.RecentActivityViewModel$f.$allocate();
        i1 = 0;
        o1 = null;
        ((api.V2.RecentActivityViewModel$f) o0).$init(o1);
        api.V2.RecentActivityViewModel.r = o0;
        return;
    }

    /** <init>(LD1/h;Lc1/n;LG/n;Lh/d;La1/a;Lm3/e;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object links, Object statisticsManager, Object filteringLogManager, Object appsProvider, Object settingsManager, Object bus, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA2 = 0, iA5 = 0, iA6 = 0, iA7 = 0;
        long l2 = 0L, l4 = 0L;
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(links, o0);
        o0 = "statisticsManager";
        api.kotlin.jvm.internal.Intrinsics.g(statisticsManager, o0);
        o0 = "filteringLogManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringLogManager, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(appsProvider, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(settingsManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = "recent-activity";
        ((api.M5.UiStateViewModel) self).$init(eventsManager, o0, threading);
        ((api.V2.RecentActivityViewModel) self).filteringLogManager = filteringLogManager;
        ((api.V2.RecentActivityViewModel) self).appsProvider = appsProvider;
        ((api.V2.RecentActivityViewModel) self).settingsManager = settingsManager;
        ((api.V2.RecentActivityViewModel) self).bus = bus;
        filteringLogManager = api.C5.Holder.$allocate();
        appsProvider = api.f7.q.m();
        ((api.C5.Holder) filteringLogManager).$init(appsProvider);
        ((api.V2.RecentActivityViewModel) self).eventsHolder = filteringLogManager;
        filteringLogManager = api.C5.Holder.$allocate();
        appsProvider = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) appsProvider).$init();
        ((api.C5.Holder) filteringLogManager).$init(appsProvider);
        ((api.V2.RecentActivityViewModel) self).companiesHolder = filteringLogManager;
        filteringLogManager = api.C5.Holder.$allocate();
        appsProvider = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) appsProvider).$init();
        ((api.C5.Holder) filteringLogManager).$init(appsProvider);
        ((api.V2.RecentActivityViewModel) self).packageNamesToLabelsHolder = filteringLogManager;
        filteringLogManager = api.com.adguard.corelibs.proxy.ProxyUtils.getDefaultFilteringSettings();
        appsProvider = ((api.com.adguard.corelibs.proxy.DefaultFilteringSettings) filteringLogManager).getInjectionsHost();
        filteringLogManager = ((api.com.adguard.corelibs.proxy.DefaultFilteringSettings) filteringLogManager).getAltInjectionsHost();
        filteringLogManager = new api.java.lang.String[] {(api.java.lang.String) appsProvider, (api.java.lang.String) filteringLogManager};
        filteringLogManager = api.f7.V.i(filteringLogManager);
        ((api.V2.RecentActivityViewModel) self).injectionHosts = filteringLogManager;
        filteringLogManager = api.W2.AppsAndCompaniesStatisticsAssistant.$allocate();
        links = ((api.D1.Links) links).I();
        statisticsManager = ((api.c1.n) statisticsManager).getDomainsWithCompanies();
        ((api.W2.AppsAndCompaniesStatisticsAssistant) filteringLogManager).$init(links, statisticsManager);
        ((api.V2.RecentActivityViewModel) self).assistant = filteringLogManager;
        links = "recent-activity-view-model-companies";
        links = ((api.m3.Threading) threading).b(links);
        ((api.V2.RecentActivityViewModel) self).companiesUpdateSingleThread = links;
        links = api.m3.ThrottleDebouncer.$allocate();
        o1 = ((api.m3.Threading) threading).getBackground();
        l2 = 500L;
        l4 = 100L;
        o0 = links;
        ((api.m3.ThrottleDebouncer) o0).$init(o1, l2, l4);
        ((api.V2.RecentActivityViewModel) self).recyclerUpdates = links;
        links = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) links).$init();
        ((api.V2.RecentActivityViewModel) self).subscriptions = links;
        o5 = api.V2.RecentActivityViewModel$a.$allocate();
        ((api.V2.RecentActivityViewModel$a) o5).$init(self);
        statisticsManager = api.G.FilteringLogUpdatedEvent.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(statisticsManager);
        i2 = 0;
        o2 = null;
        i3 = 1;
        i4 = 1;
        o0 = bus;
        statisticsManager = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) links).add(statisticsManager);
        o5 = api.V2.RecentActivityViewModel$b.$allocate();
        ((api.V2.RecentActivityViewModel$b) o5).$init(self);
        statisticsManager = api.h.AppsProvider$e.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(statisticsManager);
        i3 = 0;
        o3 = null;
        statisticsManager = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) links).add(statisticsManager);
        o5 = api.V2.RecentActivityViewModel$c.$allocate();
        ((api.V2.RecentActivityViewModel$c) o5).$init(self);
        statisticsManager = api.u1.SystemLocaleChangeReceiver$b.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(statisticsManager);
        statisticsManager = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) links).add(statisticsManager);
        o5 = api.V2.RecentActivityViewModel$d.$allocate();
        ((api.V2.RecentActivityViewModel$d) o5).$init(self);
        statisticsManager = api.G.FilteringLogManager$f.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(statisticsManager);
        statisticsManager = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) links).add(statisticsManager);
        threading = api.V2.RecentActivityViewModel$e.$allocate();
        ((api.V2.RecentActivityViewModel$e) threading).$init(self);
        statisticsManager = api.G.FilteringLogManager$d.class;
        appsProvider = api.kotlin.jvm.internal.Reflection.b(statisticsManager);
        iA5 = 0;
        settingsManager = null;
        iA2 = 0;
        statisticsManager = null;
        iA7 = 1;
        filteringLogManager = bus;
        iA6 = iA2;
        statisticsManager = ((api.m3.Bus$e) filteringLogManager).b(appsProvider, iA5, iA6, iA7, threading);
        ((api.java.util.ArrayList) links).add(statisticsManager);
        return;
    }

    /** A(LV2/l;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/Set;)Z */
    public static int A(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.V2.RecentActivityViewModel) arg1).a0(arg2, arg3, arg4);
        return iA0;
    }

    /** B(LV2/l;Lh/d$e;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        ((api.V2.RecentActivityViewModel) arg1).b0(arg2);
        return;
    }

    /** C(LV2/l;LG/n$f;)V */
    public static void C(Object arg1, Object arg2) throws Throwable {
        ((api.V2.RecentActivityViewModel) arg1).c0(arg2);
        return;
    }

    /** D(LV2/l;LG/n$d;)V */
    public static void D(Object arg1, Object arg2) throws Throwable {
        ((api.V2.RecentActivityViewModel) arg1).d0(arg2);
        return;
    }

    /** E(LV2/l;LG/o;)V */
    public static void E(Object arg1, Object arg2) throws Throwable {
        ((api.V2.RecentActivityViewModel) arg1).e0(arg2);
        return;
    }

    /** F(LV2/l;Lu1/f$b;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        ((api.V2.RecentActivityViewModel) arg1).f0(arg2);
        return;
    }

    /** G(LV2/l;Ljava/util/List;)Ljava/util/HashMap; */
    public static Object G(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.V2.RecentActivityViewModel) arg1).g0(arg2);
        return arg1;
    }

    /** H(LV2/l;)V */
    public static void H(Object arg1) throws Throwable {
        ((api.V2.RecentActivityViewModel) arg1).h0();
        return;
    }

    /** I(LV2/l;Ljava/util/List;)V */
    public static void I(Object arg1, Object arg2) throws Throwable {
        ((api.V2.RecentActivityViewModel) arg1).i0(arg2);
        return;
    }

    /** J(LV2/l;)V */
    public static void J(Object arg1) throws Throwable {
        ((api.V2.RecentActivityViewModel) arg1).k0();
        return;
    }

    /** K(LV2/l;Ljava/lang/String;)V */
    public static void K(Object arg1, Object arg2) throws Throwable {
        ((api.V2.RecentActivityViewModel) arg1).currentSearchQuery = arg2;
        return;
    }

    /** L(LV2/l;LG/h;JZ)LV2/l$i; */
    public static Object L(Object arg1, Object arg2, long arg3, int arg4) throws Throwable {
        arg1 = ((api.V2.RecentActivityViewModel) arg1).n0(arg2, arg3, arg4);
        return arg1;
    }

    /** f0(Lu1/f$b;)V */
    public static void f0(Object self, Object event) throws Throwable {
        Object o0 = null;
        event = ((api.M5.UiStateViewModel) self).getSerial();
        o0 = api.V2.RecentActivityViewModel$s.$allocate();
        ((api.V2.RecentActivityViewModel$s) o0).$init(self);
        ((api.m3.WorkExecutor$P) event).d(o0);
        return;
    }

    /** m(LV2/l;LV2/l$g;)LV2/l$g; */
    public static Object m(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.M5.UiStateViewModel) arg1).c(arg2);
        arg1 = bridge.Runtime.cast(arg1, api.V2.RecentActivityViewModel$g.class);
        return arg1;
    }

    /** n(LV2/l;LM8/h;)LM8/h; */
    public static Object n(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.V2.RecentActivityViewModel) arg1).S(arg2);
        return arg1;
    }

    /** o(LV2/l;Ljava/lang/String;)Lkotlin/jvm/functions/Function1; */
    public static Object o(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.V2.RecentActivityViewModel) arg1).V(arg2);
        return arg1;
    }

    /** p(LV2/l;)LC5/a; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.V2.RecentActivityViewModel) arg1).companiesHolder;
        return arg1;
    }

    /** q(LV2/l;)Ljava/lang/String; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.V2.RecentActivityViewModel) arg1).currentSearchQuery;
        return arg1;
    }

    /** r(LV2/l;LG/h;)Ljava/lang/String; */
    public static Object r(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.V2.RecentActivityViewModel) arg1).X(arg2);
        return arg1;
    }

    /** s(LV2/l;)LC5/a; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.V2.RecentActivityViewModel) arg1).eventsHolder;
        return arg1;
    }

    /** t(LV2/l;)LG/n; */
    public static Object t(Object arg1) throws Throwable {
        arg1 = ((api.V2.RecentActivityViewModel) arg1).filteringLogManager;
        return arg1;
    }

    /** u(LV2/l;)Ljava/util/Set; */
    public static Object u(Object arg1) throws Throwable {
        arg1 = ((api.V2.RecentActivityViewModel) arg1).injectionHosts;
        return arg1;
    }

    /** v(LV2/l;)Lf5/a; */
    public static Object v(Object arg1) throws Throwable {
        arg1 = ((api.M5.UiStateViewModel) arg1).getModelAdapter();
        return arg1;
    }

    /** w(LV2/l;)LC5/a; */
    public static Object w(Object arg1) throws Throwable {
        arg1 = ((api.V2.RecentActivityViewModel) arg1).packageNamesToLabelsHolder;
        return arg1;
    }

    /** x(LV2/l;)Lm3/L; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.M5.UiStateViewModel) arg1).getSerial();
        return arg1;
    }

    /** y(LV2/l;)La1/a; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.V2.RecentActivityViewModel) arg1).settingsManager;
        return arg1;
    }

    /** z(LV2/l;LG/h;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/HashMap;)Z */
    public static int z(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.V2.RecentActivityViewModel) arg1).Y(arg2, arg3, arg4, arg5);
        return iA0;
    }

    /** M()V */
    public static void M(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.RecentActivityViewModel) self).filteringLogManager;
        ((api.G.FilteringLogManager) o0).Nb();
        return;
    }

    /** N()V */
    public static void N(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M5.UiStateViewModel) self).getSerial();
        o1 = api.V2.RecentActivityViewModel$k.$allocate();
        ((api.V2.RecentActivityViewModel$k) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** O(Ljava/lang/String;Ljava/lang/String;)Z */
    public static int O(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i1 = 1;
                    iA1 = api.N8.o.N(arg1, arg2, i1);
                    if (iA1 != i1) { block = 3; continue; }
                case 2:
                    i0 = i1;
                case 3:
                    return i0;
            }
        }
    }

    /** P(Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;Ljava/lang/String;)Z */
    public static int P(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).url;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.adguard.filter.NativeFilterRule) o1).ruleText;
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    i1 = ((api.V2.RecentActivityViewModel) self).O(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 6:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).referrer;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o1 = ((api.com.adguard.filter.NativeFilterRule) o1).ruleText;
                    block = 9; continue;
                case 8:
                    o1 = o2;
                case 9:
                    i1 = ((api.V2.RecentActivityViewModel) self).O(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 10:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).basicContent;
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    o2 = ((api.com.adguard.filter.NativeFilterRule) o1).ruleText;
                case 12:
                    i1 = ((api.V2.RecentActivityViewModel) self).O(o2, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 13:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).replace;
                    i1 = ((api.V2.RecentActivityViewModel) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 14:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).urltransform;
                    i1 = ((api.V2.RecentActivityViewModel) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 15:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).csp;
                    i1 = ((api.V2.RecentActivityViewModel) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 16:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).cookie;
                    i1 = ((api.V2.RecentActivityViewModel) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 17:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).stealth;
                    i1 = ((api.V2.RecentActivityViewModel) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 18:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).badfilter;
                    i1 = ((api.V2.RecentActivityViewModel) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 19:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).removeparam;
                    i1 = ((api.V2.RecentActivityViewModel) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 20:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).removeheader;
                    i1 = ((api.V2.RecentActivityViewModel) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 21:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).hls;
                    i1 = ((api.V2.RecentActivityViewModel) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 22:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).jsonprune;
                    i1 = ((api.V2.RecentActivityViewModel) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 23:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).permissions;
                    i1 = ((api.V2.RecentActivityViewModel) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 24:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).referrerpolicy;
                    i1 = ((api.V2.RecentActivityViewModel) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 25:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).extension;
                    i1 = ((api.V2.RecentActivityViewModel) self).R(o1, arg2);
                    if (i1 != 0) { block = 27; continue; }
                case 26:
                    arg1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).xmlprune;
                    iA1 = ((api.V2.RecentActivityViewModel) self).R(arg1, arg2);
                    if (iA1 == 0) { block = 28; continue; }
                case 27:
                    i0 = 1;
                case 28:
                    return i0;
            }
        }
    }

    /** Q(Ljava/util/Map;Ljava/lang/String;)Z */
    public static int Q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 12; continue; }
                case 1:
                    i1 = ((api.java.util.Map) arg1).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    i2 = (o1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    i2 = ((api.java.util.Collection) o1).isEmpty();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    block = 4; continue;
                case 8:
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 9:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 10:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i3 = 1;
                    i2 = api.N8.o.N(o2, arg2, i3);
                    if (i2 == 0) { block = 9; continue; }
                case 11:
                    i0 = i3;
                case 12:
                    return i0;
            }
        }
    }

    /** R([Lcom/adguard/filter/NativeFilterRule;Ljava/lang/String;)Z */
    public static int R(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = i0;
                case 2:
                    if (i2 >= i1) { block = 6; continue; }
                case 3:
                    o3 = ((Object[]) arg1)[i2];
                    o3 = ((api.com.adguard.filter.NativeFilterRule) o3).ruleText;
                    o4 = "ruleText";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    i4 = 1;
                    i3 = api.N8.o.N(o3, arg2, i4);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    i0 = i4;
                    block = 6; continue;
                case 5:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 6:
                    return i0;
            }
        }
    }

    /** S(LM8/h;)LM8/h; */
    public static Object S(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) o0).$init();
        o1 = api.V2.RecentActivityViewModel$l.$allocate();
        ((api.V2.RecentActivityViewModel$l) o1).$init(o0);
        arg1 = api.M8.k.o(arg1, o1);
        return arg1;
    }

    /** T(Landroid/net/Uri;)V */
    public static void T(Object self, Object uri) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "uri";
        api.kotlin.jvm.internal.Intrinsics.g(uri, o0);
        o0 = ((api.M5.UiStateViewModel) self).getSerial();
        o1 = api.V2.RecentActivityViewModel$m.$allocate();
        ((api.V2.RecentActivityViewModel$m) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        o0 = ((api.V2.RecentActivityViewModel) self).filteringLogManager;
        ((api.G.FilteringLogManager) o0).Qb(uri);
        return;
    }

    /** U(Ljava/lang/String;)Le7/n; */
    public static Object U(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    o1 = ":";
                    o3 = new api.java.lang.String[] {(api.java.lang.String) o1};
                    i6 = 6;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = arg1;
                    arg1 = api.N8.o.D0(o2, o3, i4, i5, i6, o7);
                    if (arg1 == null) { block = 7; continue; }
                case 2:
                    i1 = ((api.java.util.List) arg1).size();
                    i2 = 2;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = o0;
                case 5:
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.java.util.List) arg1).get(i0);
                    i1 = 1;
                    arg1 = ((api.java.util.List) arg1).get(i1);
                    arg1 = api.e7.Tuples$t.a(o0, arg1);
                    return arg1;
                case 7:
                    return o0;
            }
        }
    }

    /** V(Ljava/lang/String;)Lkotlin/jvm/functions/Function1; */
    public static Object V(Object self, Object searchQuery) throws Throwable {
        Object o0 = null;
        o0 = api.V2.RecentActivityViewModel$n.$allocate();
        ((api.V2.RecentActivityViewModel$n) o0).$init(searchQuery, self);
        return o0;
    }

    /** W()Ljava/lang/String; */
    public static Object W(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.RecentActivityViewModel) self).filteringLogManager;
        o0 = ((api.G.FilteringLogManager) o0).Tb();
        return o0;
    }

    /** X(LG/h;)Ljava/lang/String; */
    public static Object X(Object self, Object event) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (event instanceof api.G.FilteringLogEvents$c ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$c.class);
                    event = ((api.G.FilteringLogEvents$c) event).getDomain();
                    block = 18; continue;
                case 2:
                    i0 = (event instanceof api.G.FilteringLogEvents$d ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$d.class);
                    event = ((api.G.FilteringLogEvents$d) event).getDomain();
                    block = 18; continue;
                case 4:
                    i0 = (event instanceof api.G.FilteringLogEvents$f ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$f.class);
                    event = ((api.G.FilteringLogEvents$f) event).getDomain();
                    block = 18; continue;
                case 6:
                    i0 = (event instanceof api.G.FilteringLogEvents$h ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$h.class);
                    event = ((api.G.FilteringLogEvents$h) event).getDomain();
                    block = 18; continue;
                case 8:
                    i0 = (event instanceof api.G.FilteringLogEvents$s ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$s.class);
                    event = ((api.G.FilteringLogEvents$s) event).getDomain();
                    block = 18; continue;
                case 10:
                    i0 = (event instanceof api.G.FilteringLogEvents$o ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$o.class);
                    event = ((api.G.FilteringLogEvents$o) event).b();
                    event = ((api.G.ProxyRequestInfo) event).getDomain();
                    block = 18; continue;
                case 12:
                    i0 = (event instanceof api.G.FilteringLogEvents$r ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$r.class);
                    event = ((api.G.FilteringLogEvents$r) event).getDomain();
                    block = 18; continue;
                case 14:
                    i0 = (event instanceof api.G.FilteringLogEvents$n ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$n.class);
                    event = ((api.G.FilteringLogEvents$n) event).getDomain();
                    block = 18; continue;
                case 16:
                    i0 = (event instanceof api.G.FilteringLogEvents$k ? 1 : 0);
                    if (i0 == 0) { block = 19; continue; }
                case 17:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$k.class);
                    event = ((api.G.FilteringLogEvents$k) event).b();
                    event = ((api.G.DnsRequestInfo) event).getDomain();
                case 18:
                    return event;
                case 19:
                    event = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) event).$init();
                    throw (Throwable) event;
            }
        }
    }

    /** Y(LG/h;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/HashMap;)Z */
    public static int Y(Object self, Object event, Object query, Object packageNamesToLabels, Object companies) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    companies = ((api.V2.RecentActivityViewModel) self).Z(event, query, companies);
                    if (companies == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Boolean) companies).booleanValue();
                    return iA1;
                case 2:
                    iA4 = (event instanceof api.G.FilteringLogEvents$c ? 1 : 0);
                    if (iA4 == 0) { block = 4; continue; }
                case 3:
                    o0 = event;
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$c.class);
                    o0 = ((api.G.FilteringLogEvents$c) o0).getPackageName();
                    block = 20; continue;
                case 4:
                    i0 = (event instanceof api.G.FilteringLogEvents$d ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = event;
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$d.class);
                    o0 = ((api.G.FilteringLogEvents$d) o0).getPackageName();
                    block = 20; continue;
                case 6:
                    i0 = (event instanceof api.G.FilteringLogEvents$f ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = event;
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$f.class);
                    o0 = ((api.G.FilteringLogEvents$f) o0).getPackageName();
                    block = 20; continue;
                case 8:
                    i0 = (event instanceof api.G.FilteringLogEvents$h ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = event;
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$h.class);
                    o0 = ((api.G.FilteringLogEvents$h) o0).getPackageName();
                    block = 20; continue;
                case 10:
                    i0 = (event instanceof api.G.FilteringLogEvents$s ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o0 = event;
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$s.class);
                    o0 = ((api.G.FilteringLogEvents$s) o0).getPackageName();
                    block = 20; continue;
                case 12:
                    i0 = (event instanceof api.G.FilteringLogEvents$o ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o0 = event;
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$o.class);
                    o0 = ((api.G.FilteringLogEvents$o) o0).b();
                    o0 = ((api.G.ProxyRequestInfo) o0).getPackageName();
                    block = 20; continue;
                case 14:
                    i0 = (event instanceof api.G.FilteringLogEvents$r ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    o0 = event;
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$r.class);
                    o0 = ((api.G.FilteringLogEvents$r) o0).getPackageName();
                    block = 20; continue;
                case 16:
                    i0 = (event instanceof api.G.FilteringLogEvents$n ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    o0 = event;
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$n.class);
                    o0 = ((api.G.FilteringLogEvents$n) o0).getPackageName();
                    block = 20; continue;
                case 18:
                    i0 = (event instanceof api.G.FilteringLogEvents$k ? 1 : 0);
                    if (i0 == 0) { block = 84; continue; }
                case 19:
                    o0 = event;
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$k.class);
                    o0 = ((api.G.FilteringLogEvents$k) o0).b();
                    o0 = ((api.G.DnsRequestInfo) o0).getPackageName();
                case 20:
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i1 = api.N8.o.P(o0, query, i2, i1, o3);
                    i4 = 1;
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    return i4;
                case 22:
                    packageNamesToLabels = ((api.java.util.HashMap) packageNamesToLabels).get(o0);
                    packageNamesToLabels = bridge.Runtime.cast(packageNamesToLabels, api.java.lang.String.class);
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 == 0) { block = 24; continue; }
                case 23:
                    return i4;
                case 24:
                    if (iA4 == 0) { block = 29; continue; }
                case 25:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$c.class);
                    packageNamesToLabels = ((api.G.FilteringLogEvents$c) event).getDomain();
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 26:
                    packageNamesToLabels = ((api.G.FilteringLogEvents$c) event).getRequestUrl();
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 27:
                    event = ((api.G.FilteringLogEvents$c) event).getDestinationAddress();
                    event = api.java.lang.String.valueOf(event);
                    iA1 = ((api.V2.RecentActivityViewModel) self).O(event, query);
                    if (iA1 == 0) { block = 82; continue; }
                case 28:
                    i2 = i4;
                    block = 82; continue;
                case 29:
                    iA3 = (event instanceof api.G.FilteringLogEvents$d ? 1 : 0);
                    if (iA3 == 0) { block = 37; continue; }
                case 30:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$d.class);
                    packageNamesToLabels = ((api.G.FilteringLogEvents$d) event).getDomain();
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 31:
                    packageNamesToLabels = ((api.G.FilteringLogEvents$d) event).getRequestUrl();
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 32:
                    packageNamesToLabels = ((api.G.FilteringLogEvents$d) event).getDestinationAddress();
                    packageNamesToLabels = api.java.lang.String.valueOf(packageNamesToLabels);
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 33:
                    event = ((api.G.FilteringLogEvents$d) event).getAppliedRule();
                    if (event == null) { block = 35; continue; }
                case 34:
                    o3 = ((api.com.adguard.filter.NativeFilterRule) event).ruleText;
                case 35:
                    iA1 = ((api.V2.RecentActivityViewModel) self).O(o3, query);
                    if (iA1 == 0) { block = 82; continue; }
                case 36:
                    block = 28; continue;
                case 37:
                    iA3 = (event instanceof api.G.FilteringLogEvents$f ? 1 : 0);
                    if (iA3 == 0) { block = 42; continue; }
                case 38:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$f.class);
                    packageNamesToLabels = ((api.G.FilteringLogEvents$f) event).getDomain();
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 39:
                    packageNamesToLabels = ((api.G.FilteringLogEvents$f) event).getRequestUrl();
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 40:
                    event = ((api.G.FilteringLogEvents$f) event).getDestinationAddress();
                    event = api.java.lang.String.valueOf(event);
                    iA1 = ((api.V2.RecentActivityViewModel) self).O(event, query);
                    if (iA1 == 0) { block = 82; continue; }
                case 41:
                    block = 28; continue;
                case 42:
                    iA3 = (event instanceof api.G.FilteringLogEvents$h ? 1 : 0);
                    if (iA3 == 0) { block = 47; continue; }
                case 43:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$h.class);
                    packageNamesToLabels = ((api.G.FilteringLogEvents$h) event).getDomain();
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 44:
                    packageNamesToLabels = ((api.G.FilteringLogEvents$h) event).getRequestUrl();
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 45:
                    event = ((api.G.FilteringLogEvents$h) event).getDestinationAddress();
                    event = api.java.lang.String.valueOf(event);
                    iA1 = ((api.V2.RecentActivityViewModel) self).O(event, query);
                    if (iA1 == 0) { block = 82; continue; }
                case 46:
                    block = 28; continue;
                case 47:
                    iA3 = (event instanceof api.G.FilteringLogEvents$s ? 1 : 0);
                    if (iA3 == 0) { block = 55; continue; }
                case 48:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$s.class);
                    packageNamesToLabels = ((api.G.FilteringLogEvents$s) event).getDomain();
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 49:
                    packageNamesToLabels = ((api.G.FilteringLogEvents$s) event).getRequestUrl();
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 50:
                    packageNamesToLabels = ((api.G.FilteringLogEvents$s) event).getDestinationAddress();
                    packageNamesToLabels = api.java.lang.String.valueOf(packageNamesToLabels);
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 51:
                    event = ((api.G.FilteringLogEvents$s) event).getAppliedRule();
                    if (event == null) { block = 53; continue; }
                case 52:
                    o3 = ((api.com.adguard.filter.NativeFilterRule) event).ruleText;
                case 53:
                    iA1 = ((api.V2.RecentActivityViewModel) self).O(o3, query);
                    if (iA1 == 0) { block = 82; continue; }
                case 54:
                    block = 28; continue;
                case 55:
                    iA3 = (event instanceof api.G.FilteringLogEvents$o ? 1 : 0);
                    if (iA3 == 0) { block = 63; continue; }
                case 56:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$o.class);
                    packageNamesToLabels = ((api.G.FilteringLogEvents$o) event).b();
                    packageNamesToLabels = ((api.G.ProxyRequestInfo) packageNamesToLabels).getDomain();
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 57:
                    packageNamesToLabels = ((api.G.FilteringLogEvents$o) event).b();
                    packageNamesToLabels = ((api.G.ProxyRequestInfo) packageNamesToLabels).getRequestUrl();
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 58:
                    packageNamesToLabels = ((api.G.FilteringLogEvents$o) event).b();
                    packageNamesToLabels = ((api.G.ProxyRequestInfo) packageNamesToLabels).getDestinationAddress();
                    packageNamesToLabels = api.java.lang.String.valueOf(packageNamesToLabels);
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 59:
                    packageNamesToLabels = ((api.G.FilteringLogEvents$o) event).b();
                    packageNamesToLabels = ((api.G.ProxyRequestInfo) packageNamesToLabels).getReferrerUrl();
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 60:
                    packageNamesToLabels = ((api.G.FilteringLogEvents$o) event).b();
                    packageNamesToLabels = ((api.G.ProxyRequestInfo) packageNamesToLabels).getRedirectUrl();
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 61:
                    event = ((api.G.FilteringLogEvents$o) event).b();
                    event = ((api.G.ProxyRequestInfo) event).getAppliedRules();
                    iA1 = ((api.V2.RecentActivityViewModel) self).P(event, query);
                    if (iA1 == 0) { block = 82; continue; }
                case 62:
                    block = 28; continue;
                case 63:
                    iA3 = (event instanceof api.G.FilteringLogEvents$r ? 1 : 0);
                    if (iA3 == 0) { block = 71; continue; }
                case 64:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$r.class);
                    packageNamesToLabels = ((api.G.FilteringLogEvents$r) event).getDomain();
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 65:
                    packageNamesToLabels = ((api.G.FilteringLogEvents$r) event).getRequestUrl();
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 66:
                    packageNamesToLabels = ((api.G.FilteringLogEvents$r) event).getHtmlElement();
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 67:
                    event = ((api.G.FilteringLogEvents$r) event).getAppliedRule();
                    if (event == null) { block = 69; continue; }
                case 68:
                    o3 = ((api.com.adguard.filter.NativeFilterRule) event).ruleText;
                case 69:
                    iA1 = ((api.V2.RecentActivityViewModel) self).O(o3, query);
                    if (iA1 == 0) { block = 82; continue; }
                case 70:
                    block = 28; continue;
                case 71:
                    iA3 = (event instanceof api.G.FilteringLogEvents$n ? 1 : 0);
                    if (iA3 == 0) { block = 76; continue; }
                case 72:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$n.class);
                    packageNamesToLabels = ((api.G.FilteringLogEvents$n) event).getDomain();
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 73:
                    packageNamesToLabels = ((api.G.FilteringLogEvents$n) event).getRequestUrl();
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 74:
                    event = ((api.G.FilteringLogEvents$n) event).getAppliedRules();
                    iA1 = ((api.V2.RecentActivityViewModel) self).R(event, query);
                    if (iA1 == 0) { block = 82; continue; }
                case 75:
                    block = 28; continue;
                case 76:
                    iA3 = (event instanceof api.G.FilteringLogEvents$k ? 1 : 0);
                    if (iA3 == 0) { block = 83; continue; }
                case 77:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$k.class);
                    packageNamesToLabels = ((api.G.FilteringLogEvents$k) event).b();
                    packageNamesToLabels = ((api.G.DnsRequestInfo) packageNamesToLabels).getDomain();
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 78:
                    packageNamesToLabels = ((api.G.FilteringLogEvents$k) event).b();
                    packageNamesToLabels = ((api.G.DnsRequestInfo) packageNamesToLabels).getRequestUrl();
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 79:
                    packageNamesToLabels = ((api.G.FilteringLogEvents$k) event).b();
                    packageNamesToLabels = ((api.G.DnsRequestInfo) packageNamesToLabels).getAnswer();
                    iA3 = ((api.V2.RecentActivityViewModel) self).O(packageNamesToLabels, query);
                    if (iA3 != 0) { block = 28; continue; }
                case 80:
                    event = ((api.G.FilteringLogEvents$k) event).c();
                    iA1 = ((api.V2.RecentActivityViewModel) self).Q(event, query);
                    if (iA1 == 0) { block = 82; continue; }
                case 81:
                    block = 28; continue;
                case 82:
                    return i2;
                case 83:
                    event = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) event).$init();
                    throw (Throwable) event;
                case 84:
                    event = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) event).$init();
                    throw (Throwable) event;
            }
        }
    }

    /** Z(LG/h;Ljava/lang/String;Ljava/util/HashMap;)Ljava/lang/Boolean; */
    public static Object Z(Object self, Object event, Object query, Object companies) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    query = ((api.V2.RecentActivityViewModel) self).U(query);
                    i0 = 0;
                    o0 = null;
                    if (query != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.e7.Tuples$n) query).a();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    query = ((api.e7.Tuples$n) query).b();
                    query = bridge.Runtime.cast(query, api.java.lang.String.class);
                    o2 = "company";
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i1 == 0) { block = 16; continue; }
                case 3:
                    i1 = (event instanceof api.G.FilteringLogEvents$o ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$o.class);
                    event = ((api.G.FilteringLogEvents$o) event).b();
                    event = ((api.G.ProxyRequestInfo) event).getDomain();
                    if (event == null) { block = 15; continue; }
                case 5:
                    event = ((api.java.util.HashMap) companies).get(event);
                    event = bridge.Runtime.cast(event, api.t1.Company.class);
                    if (event == null) { block = 15; continue; }
                case 6:
                    o0 = ((api.t1.Company) event).e();
                    block = 15; continue;
                case 7:
                    i1 = (event instanceof api.G.FilteringLogEvents$r ? 1 : 0);
                    if (i1 == 0) { block = 11; continue; }
                case 8:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$r.class);
                    event = ((api.G.FilteringLogEvents$r) event).getDomain();
                    if (event == null) { block = 15; continue; }
                case 9:
                    event = ((api.java.util.HashMap) companies).get(event);
                    event = bridge.Runtime.cast(event, api.t1.Company.class);
                    if (event == null) { block = 15; continue; }
                case 10:
                    o0 = ((api.t1.Company) event).e();
                    block = 15; continue;
                case 11:
                    i1 = (event instanceof api.G.FilteringLogEvents$k ? 1 : 0);
                    if (i1 == 0) { block = 15; continue; }
                case 12:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$k.class);
                    event = ((api.G.FilteringLogEvents$k) event).b();
                    event = ((api.G.DnsRequestInfo) event).getDomain();
                    if (event == null) { block = 15; continue; }
                case 13:
                    event = ((api.java.util.HashMap) companies).get(event);
                    event = bridge.Runtime.cast(event, api.t1.Company.class);
                    if (event == null) { block = 15; continue; }
                case 14:
                    o0 = ((api.t1.Company) event).e();
                case 15:
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, query);
                    o0 = api.java.lang.Boolean.valueOf(iA1);
                case 16:
                    return o0;
            }
        }
    }

    /** a0(Ljava/lang/String;Ljava/util/HashMap;Ljava/util/Set;)Z */
    public static int a0(Object self, Object domain, Object companies, Object filterCompanies) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Set) filterCompanies).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    domain = ((api.java.util.HashMap) companies).get(domain);
                    domain = bridge.Runtime.cast(domain, api.t1.Company.class);
                    if (domain != null) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    domain = null;
                    return iA1;
                case 4:
                    domain = ((api.t1.Company) domain).e();
                    iA1 = ((api.java.util.Set) filterCompanies).contains(domain);
                    return iA1;
            }
        }
    }

    /** b0(Lh/d$e;)V */
    public static void b0(Object self, Object event) throws Throwable {
        Object o0 = null;
        event = ((api.M5.UiStateViewModel) self).getSerial();
        o0 = api.V2.RecentActivityViewModel$o.$allocate();
        ((api.V2.RecentActivityViewModel$o) o0).$init(self);
        ((api.m3.WorkExecutor$P) event).d(o0);
        return;
    }

    /** c0(LG/n$f;)V */
    public static void c0(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.G.FilteringLogManager$f) event).a();
                    event = api.java.lang.Integer.valueOf(iA1);
                    i0 = ((api.java.lang.Number) event).intValue();
                    if (i0 < 0) { block = 3; continue; }
                case 1:
                    i1 = 100;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    event = null;
                case 4:
                    if (event == null) { block = 6; continue; }
                case 5:
                    iA1 = ((api.java.lang.Number) event).intValue();
                    o0 = api.V2.RecentActivityViewModel$h$c.$allocate();
                    ((api.V2.RecentActivityViewModel$h$c) o0).$init(iA1);
                    block = 7; continue;
                case 6:
                    o0 = api.V2.RecentActivityViewModel$h$b.a;
                case 7:
                    event = ((api.M5.UiStateViewModel) self).getSerial();
                    o1 = api.V2.RecentActivityViewModel$p.$allocate();
                    ((api.V2.RecentActivityViewModel$p) o1).$init(self, o0);
                    ((api.m3.WorkExecutor$P) event).d(o1);
                    return;
            }
        }
    }

    /** d()LM5/b$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.RecentActivityViewModel) self).k();
        return o0;
    }

    /** d0(LG/n$d;)V */
    public static void d0(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M5.UiStateViewModel) self).getSerial();
        o1 = api.V2.RecentActivityViewModel$q.$allocate();
        ((api.V2.RecentActivityViewModel$q) o1).$init(event, self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** e(LM5/b$a;LM5/b$a;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.V2.RecentActivityViewModel$g.class);
        arg2 = bridge.Runtime.cast(arg2, api.V2.RecentActivityViewModel$g.class);
        ((api.V2.RecentActivityViewModel) self).l(arg1, arg2);
        return;
    }

    /** e0(LG/o;)V */
    public static void e0(Object self, Object event) throws Throwable {
        Object o0 = null;
        event = ((api.V2.RecentActivityViewModel) self).recyclerUpdates;
        o0 = api.V2.RecentActivityViewModel$r.$allocate();
        ((api.V2.RecentActivityViewModel$r) o0).$init(self);
        ((api.m3.ThrottleDebouncer) event).t(o0);
        return;
    }

    /** g0(Ljava/util/List;)Ljava/util/HashMap; */
    public static Object g0(Object self, Object events) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    events = ((api.java.lang.Iterable) events).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) events).hasNext();
                    if (i1 == 0) { block = 14; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) events).next();
                    o1 = bridge.Runtime.cast(o1, api.e7.Tuples$n.class);
                    o1 = ((api.e7.Tuples$n) o1).d();
                    o1 = bridge.Runtime.cast(o1, api.G.h.class);
                    i2 = (o1 instanceof api.G.FilteringLogEvents$k ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$k.class);
                    o1 = ((api.G.FilteringLogEvents$k) o1).b();
                    o1 = ((api.G.DnsRequestInfo) o1).getDomain();
                    block = 8; continue;
                case 4:
                    i2 = (o1 instanceof api.G.FilteringLogEvents$o ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$o.class);
                    o1 = ((api.G.FilteringLogEvents$o) o1).b();
                    o1 = ((api.G.ProxyRequestInfo) o1).getDomain();
                    block = 8; continue;
                case 6:
                    i2 = (o1 instanceof api.G.FilteringLogEvents$r ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 7:
                    o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$r.class);
                    o1 = ((api.G.FilteringLogEvents$r) o1).getDomain();
                case 8:
                    o2 = ((api.java.util.Map) o0).get(o1);
                    if (o2 != null) { block = 1; continue; }
                case 9:
                    o2 = ((api.V2.RecentActivityViewModel) self).assistant;
                    o2 = ((api.W2.AppsAndCompaniesStatisticsAssistant) o2).a(o1);
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    block = 1; continue;
                case 11:
                    o3 = ((api.e7.Tuples$n) o2).a();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.e7.Tuples$n) o2).b();
                    o2 = bridge.Runtime.cast(o2, api.t1.Company.class);
                    if (o1 != null) { block = 13; continue; }
                case 12:
                    o1 = o3;
                case 13:
                    ((api.java.util.Map) o0).put(o1, o2);
                    block = 1; continue;
                case 14:
                    return o0;
            }
        }
    }

    /** h0()V */
    public static void h0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        ((api.V2.RecentActivityViewModel) self).j0();
        o0 = ((api.M5.UiStateViewModel) self).getModelAdapter();
        o1 = api.V2.RecentActivityViewModel$t.e;
        o2 = ((api.V2.RecentActivityViewModel) self).currentSearchQuery;
        o2 = ((api.V2.RecentActivityViewModel) self).V(o2);
        ((api.f5.DataModelUiAdapter) o0).e(o1, o2);
        return;
    }

    /** i0(Ljava/util/List;)V */
    public static void i0(Object self, Object events) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.RecentActivityViewModel) self).filteringLogManager;
                    o0 = ((api.G.FilteringLogManager) o0).getFilterCompanies();
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.V2.RecentActivityViewModel) self).companiesHolder;
                    o0 = ((api.C5.Holder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.java.util.HashMap.class);
                    i0 = ((api.java.util.HashMap) o0).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.V2.RecentActivityViewModel) self).companiesHolder;
                    events = ((api.V2.RecentActivityViewModel) self).g0(events);
                    ((api.C5.Holder) o0).b(events);
                    return;
                case 3:
                    o0 = ((api.V2.RecentActivityViewModel) self).companiesUpdateSingleThread;
                    o1 = api.V2.RecentActivityViewModel$u.$allocate();
                    ((api.V2.RecentActivityViewModel$u) o1).$init(self, events);
                    ((api.m3.WorkExecutor$P) o0).d(o1);
                    return;
            }
        }
    }

    /** j0()V */
    public static void j0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = ((api.V2.RecentActivityViewModel) self).appsProvider;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = api.h.ManagedAppsProvider$a.a(o1, i4, i2, o3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.h.AppsProvider$d.class);
                    o3 = ((api.h.AppsProvider$d) o2).b();
                    o2 = ((api.h.AppsProvider$d) o2).a();
                    ((api.java.util.Map) o0).put(o3, o2);
                    block = 1; continue;
                case 3:
                    o1 = ((api.V2.RecentActivityViewModel) self).packageNamesToLabelsHolder;
                    ((api.C5.Holder) o1).b(o0);
                    return;
            }
        }
    }

    /** k()LV2/l$g; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o6 = api.V2.RecentActivityViewModel$g.$allocate();
        i4 = 7;
        i5 = 0;
        o5 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = o6;
        ((api.V2.RecentActivityViewModel$g) o0).$init(o1, o2, i3, i4, o5);
        return o6;
    }

    /** k0()V */
    public static void k0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M5.UiStateViewModel) self).getSerial();
        o1 = api.V2.RecentActivityViewModel$v.$allocate();
        ((api.V2.RecentActivityViewModel$v) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** l(LV2/l$g;LV2/l$g;)V */
    public static void l(Object self, Object previousConfiguration, Object configuration) throws Throwable {
        Object o0 = null;
        o0 = "configuration";
        api.kotlin.jvm.internal.Intrinsics.g(configuration, o0);
        ((api.M5.UiStateViewModel) self).$parent$e(previousConfiguration, configuration);
        previousConfiguration = ((api.V2.RecentActivityViewModel) self).filteringLogManager;
        previousConfiguration = ((api.G.FilteringLogManager) previousConfiguration).ic();
        configuration = ((api.V2.RecentActivityViewModel) self).eventsHolder;
        ((api.C5.Holder) configuration).b(previousConfiguration);
        ((api.V2.RecentActivityViewModel) self).j0();
        ((api.V2.RecentActivityViewModel) self).i0(previousConfiguration);
        return;
    }

    /** l0(Ljava/lang/String;)V */
    public static void l0(Object self, Object searchQuery) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M5.UiStateViewModel) self).getSerial();
        o1 = api.V2.RecentActivityViewModel$w.$allocate();
        ((api.V2.RecentActivityViewModel$w) o1).$init(self, searchQuery);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** m0(Ljava/lang/String;)V */
    public static void m0(Object self, Object searchQuery) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.V2.RecentActivityViewModel) self).recyclerUpdates;
        o1 = api.V2.RecentActivityViewModel$x.$allocate();
        ((api.V2.RecentActivityViewModel$x) o1).$init(self, searchQuery);
        ((api.m3.ThrottleDebouncer) o0).t(o1);
        return;
    }

    /** n0(LG/h;JZ)LV2/l$i; */
    public static Object n0(Object self, Object arg1, long arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o13 = null, o15 = null;
        int i2 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        long l4 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    i2 = (o1 instanceof api.G.FilteringLogEvents$c ? 1 : 0);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = api.V2.RecentActivityViewModel$i.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$c.class);
                    o6 = ((api.G.FilteringLogEvents$c) o1).getPackageName();
                    o7 = ((api.G.FilteringLogEvents$c) o1).getDomain();
                    o8 = ((api.G.FilteringLogEvents$c) o1).getRequestUrl();
                    o9 = api.V2.RecentActivityViewModel$j.Danger;
                    l10 = ((api.G.FilteringLogEvents$c) o1).getCreationTime();
                    i14 = 128;
                    i15 = 0;
                    o15 = null;
                    i13 = 0;
                    o13 = null;
                    o3 = o2;
                    l4 = arg2;
                    i12 = arg3;
                    ((api.V2.RecentActivityViewModel$i) o3).$init(l4, o6, o7, o8, o9, l10, i12, i13, i14, o15);
                    block = 23; continue;
                case 2:
                    i2 = (o1 instanceof api.G.FilteringLogEvents$d ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = api.V2.RecentActivityViewModel$i.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$d.class);
                    o6 = ((api.G.FilteringLogEvents$d) o1).getPackageName();
                    o7 = ((api.G.FilteringLogEvents$d) o1).getDomain();
                    o8 = ((api.G.FilteringLogEvents$d) o1).getRequestUrl();
                    o9 = api.V2.RecentActivityViewModel$j.Danger;
                    l10 = ((api.G.FilteringLogEvents$d) o1).getCreationTime();
                    i14 = 128;
                    i15 = 0;
                    o15 = null;
                    i13 = 0;
                    o13 = null;
                    o3 = o2;
                    l4 = arg2;
                    i12 = arg3;
                    ((api.V2.RecentActivityViewModel$i) o3).$init(l4, o6, o7, o8, o9, l10, i12, i13, i14, o15);
                    block = 23; continue;
                case 4:
                    i2 = (o1 instanceof api.G.FilteringLogEvents$f ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = api.V2.RecentActivityViewModel$i.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$f.class);
                    o6 = ((api.G.FilteringLogEvents$f) o1).getPackageName();
                    o7 = ((api.G.FilteringLogEvents$f) o1).getDomain();
                    o8 = ((api.G.FilteringLogEvents$f) o1).getRequestUrl();
                    o9 = api.V2.RecentActivityViewModel$j.Danger;
                    l10 = ((api.G.FilteringLogEvents$f) o1).getCreationTime();
                    i14 = 128;
                    i15 = 0;
                    o15 = null;
                    i13 = 0;
                    o13 = null;
                    o3 = o2;
                    l4 = arg2;
                    i12 = arg3;
                    ((api.V2.RecentActivityViewModel$i) o3).$init(l4, o6, o7, o8, o9, l10, i12, i13, i14, o15);
                    block = 23; continue;
                case 6:
                    i2 = (o1 instanceof api.G.FilteringLogEvents$h ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = api.V2.RecentActivityViewModel$i.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$h.class);
                    o6 = ((api.G.FilteringLogEvents$h) o1).getPackageName();
                    o7 = ((api.G.FilteringLogEvents$h) o1).getDomain();
                    o8 = ((api.G.FilteringLogEvents$h) o1).getRequestUrl();
                    o9 = api.V2.RecentActivityViewModel$j.Default;
                    l10 = ((api.G.FilteringLogEvents$h) o1).getCreationTime();
                    i14 = 128;
                    i15 = 0;
                    o15 = null;
                    i13 = 0;
                    o13 = null;
                    o3 = o2;
                    l4 = arg2;
                    i12 = arg3;
                    ((api.V2.RecentActivityViewModel$i) o3).$init(l4, o6, o7, o8, o9, l10, i12, i13, i14, o15);
                    block = 23; continue;
                case 8:
                    i2 = (o1 instanceof api.G.FilteringLogEvents$s ? 1 : 0);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o2 = api.V2.RecentActivityViewModel$i.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$s.class);
                    o6 = ((api.G.FilteringLogEvents$s) o1).getPackageName();
                    o7 = ((api.G.FilteringLogEvents$s) o1).getDomain();
                    o8 = ((api.G.FilteringLogEvents$s) o1).getRequestUrl();
                    o9 = api.V2.RecentActivityViewModel$j.Good;
                    l10 = ((api.G.FilteringLogEvents$s) o1).getCreationTime();
                    i14 = 128;
                    i15 = 0;
                    o15 = null;
                    i13 = 0;
                    o13 = null;
                    o3 = o2;
                    l4 = arg2;
                    i12 = arg3;
                    ((api.V2.RecentActivityViewModel$i) o3).$init(l4, o6, o7, o8, o9, l10, i12, i13, i14, o15);
                    block = 23; continue;
                case 10:
                    i2 = (o1 instanceof api.G.FilteringLogEvents$o ? 1 : 0);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o2 = api.V2.RecentActivityViewModel$i.$allocate();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.G.FilteringLogEvents$o.class);
                    o4 = ((api.G.FilteringLogEvents$o) o3).b();
                    o6 = ((api.G.ProxyRequestInfo) o4).getPackageName();
                    o4 = ((api.G.FilteringLogEvents$o) o3).b();
                    o7 = ((api.G.ProxyRequestInfo) o4).getDomain();
                    o4 = ((api.G.FilteringLogEvents$o) o3).b();
                    o8 = ((api.G.ProxyRequestInfo) o4).getRequestUrl();
                    o9 = ((api.V2.RecentActivityViewModel) o0).p0(o3);
                    o3 = ((api.G.FilteringLogEvents$o) o3).b();
                    l10 = ((api.G.ProxyRequestInfo) o3).getCreationTime();
                    i13 = (o1 instanceof api.G.FilteringLogEvents$l ? 1 : 0);
                    o3 = o2;
                    l4 = arg2;
                    i12 = arg3;
                    ((api.V2.RecentActivityViewModel$i) o3).$init(l4, o6, o7, o8, o9, l10, i12, i13);
                    block = 23; continue;
                case 12:
                    i2 = (o1 instanceof api.G.FilteringLogEvents$r ? 1 : 0);
                    if (i2 == 0) { block = 17; continue; }
                case 13:
                    o2 = api.V2.RecentActivityViewModel$i.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$r.class);
                    o6 = ((api.G.FilteringLogEvents$r) o1).getPackageName();
                    o7 = ((api.G.FilteringLogEvents$r) o1).getDomain();
                    o3 = ((api.G.FilteringLogEvents$r) o1).getBlockedUrl();
                    if (o3 != null) { block = 16; continue; }
                case 14:
                    o3 = ((api.G.FilteringLogEvents$r) o1).getRequestUrl();
                    if (o3 != null) { block = 16; continue; }
                case 15:
                    o3 = ((api.G.FilteringLogEvents$r) o1).getReferrerUrl();
                case 16:
                    o8 = o3;
                    o9 = api.V2.RecentActivityViewModel$j.Warning;
                    l10 = ((api.G.FilteringLogEvents$r) o1).getCreationTime();
                    i14 = 128;
                    i15 = 0;
                    o15 = null;
                    i13 = 0;
                    o13 = null;
                    o3 = o2;
                    l4 = arg2;
                    i12 = arg3;
                    ((api.V2.RecentActivityViewModel$i) o3).$init(l4, o6, o7, o8, o9, l10, i12, i13, i14, o15);
                    block = 23; continue;
                case 17:
                    i2 = (o1 instanceof api.G.FilteringLogEvents$n ? 1 : 0);
                    if (i2 == 0) { block = 21; continue; }
                case 18:
                    o2 = api.V2.RecentActivityViewModel$i.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$n.class);
                    o6 = ((api.G.FilteringLogEvents$n) o1).getPackageName();
                    o7 = ((api.G.FilteringLogEvents$n) o1).getDomain();
                    o3 = ((api.G.FilteringLogEvents$n) o1).getRequestUrl();
                    if (o3 != null) { block = 20; continue; }
                case 19:
                    o3 = ((api.G.FilteringLogEvents$n) o1).getOriginalCookieValue();
                case 20:
                    o8 = o3;
                    o9 = api.V2.RecentActivityViewModel$j.MinimalWarning;
                    l10 = ((api.G.FilteringLogEvents$n) o1).getCreationTime();
                    i14 = 128;
                    i15 = 0;
                    o15 = null;
                    i13 = 0;
                    o13 = null;
                    o3 = o2;
                    l4 = arg2;
                    i12 = arg3;
                    ((api.V2.RecentActivityViewModel$i) o3).$init(l4, o6, o7, o8, o9, l10, i12, i13, i14, o15);
                    block = 23; continue;
                case 21:
                    i2 = (o1 instanceof api.G.FilteringLogEvents$k ? 1 : 0);
                    if (i2 == 0) { block = 24; continue; }
                case 22:
                    o2 = api.V2.RecentActivityViewModel$i.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.G.FilteringLogEvents$k.class);
                    o3 = ((api.G.FilteringLogEvents$k) o1).b();
                    o6 = ((api.G.DnsRequestInfo) o3).getPackageName();
                    o3 = ((api.G.FilteringLogEvents$k) o1).b();
                    o3 = ((api.G.DnsRequestInfo) o3).getDomain();
                    o7 = api.m2.RequestDetailsExtensions.l(o3);
                    o3 = ((api.G.FilteringLogEvents$k) o1).b();
                    o8 = ((api.G.DnsRequestInfo) o3).getAnswer();
                    o9 = ((api.V2.RecentActivityViewModel) o0).o0(o1);
                    o1 = ((api.G.FilteringLogEvents$k) o1).b();
                    l10 = ((api.G.DnsRequestInfo) o1).getStartTime();
                    i14 = 128;
                    i15 = 0;
                    o15 = null;
                    i13 = 0;
                    o13 = null;
                    o3 = o2;
                    l4 = arg2;
                    i12 = arg3;
                    ((api.V2.RecentActivityViewModel$i) o3).$init(l4, o6, o7, o8, o9, l10, i12, i13, i14, o15);
                case 23:
                    return o2;
                case 24:
                    o1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o1).$init();
                    throw (Throwable) o1;
            }
        }
    }

    /** o0(LG/h$k;)LV2/l$j; */
    public static Object o0(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.G.FilteringLogEvents$e ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.V2.RecentActivityViewModel$j.Danger;
                    block = 6; continue;
                case 2:
                    i0 = (arg1 instanceof api.G.FilteringLogEvents$a ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.V2.RecentActivityViewModel$j.Good;
                    block = 6; continue;
                case 4:
                    iA1 = (arg1 instanceof api.G.FilteringLogEvents$p ? 1 : 0);
                    if (iA1 == 0) { block = 7; continue; }
                case 5:
                    arg1 = api.V2.RecentActivityViewModel$j.Default;
                case 6:
                    return arg1;
                case 7:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.M5.ViewModel) self).onCleared();
        o0 = ((api.V2.RecentActivityViewModel) self).bus;
        o1 = ((api.V2.RecentActivityViewModel) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        o0 = ((api.V2.RecentActivityViewModel) self).recyclerUpdates;
        ((api.m3.ThrottleDebouncer) o0).k();
        return;
    }

    /** p0(LG/h$o;)LV2/l$j; */
    public static Object p0(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.G.FilteringLogEvents$g ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.V2.RecentActivityViewModel$j.Danger;
                    block = 12; continue;
                case 2:
                    i0 = (arg1 instanceof api.G.FilteringLogEvents$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.V2.RecentActivityViewModel$j.Good;
                    block = 12; continue;
                case 4:
                    i0 = (arg1 instanceof api.G.FilteringLogEvents$m ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.V2.RecentActivityViewModel$j.MinimalWarning;
                    block = 12; continue;
                case 6:
                    i0 = (arg1 instanceof api.G.FilteringLogEvents$j ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.V2.RecentActivityViewModel$j.Warning;
                    block = 12; continue;
                case 8:
                    i0 = (arg1 instanceof api.G.FilteringLogEvents$q ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    iA1 = (arg1 instanceof api.G.FilteringLogEvents$l ? 1 : 0);
                    if (iA1 == 0) { block = 13; continue; }
                case 11:
                    arg1 = api.V2.RecentActivityViewModel$j.Default;
                case 12:
                    return arg1;
                case 13:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
