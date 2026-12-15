package lowered.I2;

/** AssistantViewModel.kt (I2.m) */
public final class AssistantViewModel {
    /** LG/n; */
    public Object filteringLogManager;
    /** Lh/d; */
    public Object appsProvider;
    /** LK/a; */
    public Object iconsProvider;
    /** LD1/h; */
    public Object links;
    /** Lr/a; */
    public Object browsersManager;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** Lc1/n; */
    public Object statisticsManager;
    /** Lg5/l; */
    public Object liveData;
    /** LI2/m$a; */
    public Object selectedApp;
    /** LI2/m$c; */
    public Object selectedWebsite;
    /** LC5/b; */
    public Object configurationHolder;
    /** Lm3/L; */
    public Object singleThread;
    /** Lj3/a; */
    public Object appNames;
    /** LW2/c; */
    public Object assistant;

    /** <init>(LG/n;Lh/d;LK/a;LD1/h;Lr/a;Lcom/adguard/android/management/filtering/a;Lc1/n;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object filteringLogManager, Object appsProvider, Object iconsProvider, Object links, Object browsersManager, Object filteringManager, Object statisticsManager, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null;
        int i2 = 0, i3 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0;
        o0 = self;
        o1 = filteringLogManager;
        o2 = appsProvider;
        o3 = iconsProvider;
        o4 = links;
        o5 = browsersManager;
        o6 = filteringManager;
        o7 = statisticsManager;
        o8 = eventsManager;
        o9 = threading;
        o10 = "filteringLogManager";
        api.kotlin.jvm.internal.Intrinsics.g(o1, o10);
        o10 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(o2, o10);
        o10 = "iconsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(o3, o10);
        o10 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(o4, o10);
        o10 = "browsersManager";
        api.kotlin.jvm.internal.Intrinsics.g(o5, o10);
        o10 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(o6, o10);
        o10 = "statisticsManager";
        api.kotlin.jvm.internal.Intrinsics.g(o7, o10);
        o10 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(o8, o10);
        o10 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(o9, o10);
        ((api.M5.TelemetryViewModel) self).$init(o8);
        ((api.I2.AssistantViewModel) o0).filteringLogManager = o1;
        ((api.I2.AssistantViewModel) o0).appsProvider = o2;
        ((api.I2.AssistantViewModel) o0).iconsProvider = o3;
        ((api.I2.AssistantViewModel) o0).links = o4;
        ((api.I2.AssistantViewModel) o0).browsersManager = o5;
        ((api.I2.AssistantViewModel) o0).filteringManager = o6;
        ((api.I2.AssistantViewModel) o0).statisticsManager = o7;
        o1 = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) o1).$init();
        ((api.I2.AssistantViewModel) o0).liveData = o1;
        o1 = api.C5.OptionalHolder.$allocate();
        i2 = 0;
        o2 = null;
        i3 = 1;
        ((api.C5.OptionalHolder) o1).$init(o2, i3, o2);
        ((api.I2.AssistantViewModel) o0).configurationHolder = o1;
        o1 = "assistant-vm";
        o1 = ((api.m3.Threading) o9).b(o1);
        ((api.I2.AssistantViewModel) o0).singleThread = o1;
        o1 = api.j3.CacheBox.$allocate();
        o9 = api.j3.CacheExpire$b.b;
        o12 = api.I2.AssistantViewModel$d.$allocate();
        ((api.I2.AssistantViewModel$d) o12).$init(self);
        i13 = 6;
        i14 = 0;
        o14 = null;
        i10 = 0;
        o10 = null;
        i11 = 0;
        o11 = null;
        o8 = o1;
        ((api.j3.CacheBox) o8).$init(o9, i10, i11, o12, i13, o14);
        ((api.I2.AssistantViewModel) o0).appNames = o1;
        o1 = api.W2.AppsAndCompaniesStatisticsAssistant.$allocate();
        o2 = ((api.D1.Links) links).I();
        o3 = ((api.c1.n) statisticsManager).getDomainsWithCompanies();
        ((api.W2.AppsAndCompaniesStatisticsAssistant) o1).$init(o2, o3);
        ((api.I2.AssistantViewModel) o0).assistant = o1;
        return;
    }

    /** c(LI2/m;)Lh/d; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.AssistantViewModel) arg1).appsProvider;
        return arg1;
    }

    /** d(LI2/m;)LW2/c; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.AssistantViewModel) arg1).assistant;
        return arg1;
    }

    /** e(LI2/m;)LC5/b; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.I2.AssistantViewModel) arg1).configurationHolder;
        return arg1;
    }

    /** f(LI2/m;)LG/n; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.I2.AssistantViewModel) arg1).filteringLogManager;
        return arg1;
    }

    /** g(LI2/m;)LK/a; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.I2.AssistantViewModel) arg1).iconsProvider;
        return arg1;
    }

    /** h(LI2/m;LG/h$c;Ljava/util/List;Ljava/util/Set;)V */
    public static void h(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.I2.AssistantViewModel) arg1).w(arg2, arg3, arg4);
        return;
    }

    /** i(LI2/m;LG/h$d;Ljava/util/List;Ljava/util/Set;)V */
    public static void i(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.I2.AssistantViewModel) arg1).x(arg2, arg3, arg4);
        return;
    }

    /** j(LI2/m;LG/h$f;Ljava/util/List;Ljava/util/Set;)V */
    public static void j(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.I2.AssistantViewModel) arg1).y(arg2, arg3, arg4);
        return;
    }

    /** k(LI2/m;LG/h$h;Ljava/util/List;Ljava/util/Set;)V */
    public static void k(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.I2.AssistantViewModel) arg1).z(arg2, arg3, arg4);
        return;
    }

    /** l(LI2/m;LG/h$o;Ljava/util/List;Ljava/util/Set;Ljava/util/List;Ljava/util/Set;)V */
    public static void l(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        ((api.I2.AssistantViewModel) arg1).A(arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** m(LI2/m;LG/h$s;Ljava/util/List;Ljava/util/Set;)V */
    public static void m(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.I2.AssistantViewModel) arg1).B(arg2, arg3, arg4);
        return;
    }

    /** o(LI2/m;Ljava/lang/String;JLjava/util/List;Ljava/util/Set;LH/w;ILjava/lang/Object;)V */
    public static void o(Object arg1, Object arg2, long arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null;
        int iA6 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg7 = arg7 & 16;
                    if (arg7 == 0) { block = 2; continue; }
                case 1:
                    iA6 = 0;
                    arg6 = null;
                case 2:
                    o6 = arg6;
                    o0 = arg1;
                    o1 = arg2;
                    l2 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    ((api.I2.AssistantViewModel) o0).n(o1, l2, o4, o5, o6);
                    return;
            }
        }
    }

    /** r(Ljava/lang/String;)Le7/n; */
    public static Object r(Object self, Object serverAddress) throws Throwable {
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
                    o1 = ((api.I2.AssistantViewModel) self).statisticsManager;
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

    /** A(LG/h$o;Ljava/util/List;Ljava/util/Set;Ljava/util/List;Ljava/util/Set;)V */
    public static void A(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA2 = 0, iA3 = 0;
        long l3 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogEvents$o) arg1).b();
                    o2 = ((api.G.ProxyRequestInfo) o0).getPackageName();
                    o0 = ((api.G.FilteringLogEvents$o) arg1).b();
                    l3 = ((api.G.ProxyRequestInfo) o0).getCreationTime();
                    i8 = 16;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o1 = self;
                    o5 = arg2;
                    o6 = arg3;
                    api.I2.AssistantViewModel.o(o1, o2, l3, o5, o6, o7, i8, o9);
                    arg2 = ((api.G.FilteringLogEvents$o) arg1).b();
                    arg2 = ((api.G.ProxyRequestInfo) arg2).getResourceTypes();
                    arg3 = ((api.I2.AssistantViewModel) self).browsersManager;
                    o0 = ((api.G.FilteringLogEvents$o) arg1).b();
                    o0 = ((api.G.ProxyRequestInfo) o0).getPackageName();
                    iA3 = ((api.r.BrowsersManager) arg3).a(o0);
                    if (iA3 == 0) { block = 6; continue; }
                case 1:
                    if (arg2 == null) { block = 6; continue; }
                case 2:
                    arg3 = api.d3.ResourceType.DOCUMENT;
                    iA3 = ((api.java.util.AbstractCollection) arg2).contains(arg3);
                    if (iA3 != 0) { block = 5; continue; }
                case 3:
                    arg3 = api.d3.ResourceType.SUBDOCUMENT;
                    iA2 = ((api.java.util.AbstractCollection) arg2).contains(arg3);
                    if (iA2 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg2 = ((api.G.FilteringLogEvents$o) arg1).b();
                    o1 = ((api.G.ProxyRequestInfo) arg2).getDomain();
                    arg2 = ((api.G.FilteringLogEvents$o) arg1).b();
                    l4 = ((api.G.ProxyRequestInfo) arg2).getCreationTime();
                    i6 = (arg1 instanceof api.G.FilteringLogEvents$g ? 1 : 0);
                    o0 = self;
                    o2 = arg5;
                    o3 = arg4;
                    ((api.I2.AssistantViewModel) o0).q(o1, o2, o3, l4, i6);
                case 6:
                    return;
            }
        }
    }

    /** B(LG/h$s;Ljava/util/List;Ljava/util/Set;)V */
    public static void B(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i6 = 0, i7 = 0, i8 = 0;
        long l2 = 0L;
        o1 = ((api.G.FilteringLogEvents$s) arg1).getPackageName();
        l2 = ((api.G.FilteringLogEvents$s) arg1).getCreationTime();
        i7 = 16;
        i8 = 0;
        o8 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        o4 = arg2;
        o5 = arg3;
        api.I2.AssistantViewModel.o(o0, o1, l2, o4, o5, o6, i7, o8);
        return;
    }

    /** C(Ljava/lang/String;)Z */
    public static int C(Object self, Object domain) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        o0 = "domain";
        api.kotlin.jvm.internal.Intrinsics.g(domain, o0);
        o0 = ((api.I2.AssistantViewModel) self).filteringManager;
        o1 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getAllowListRules();
        o0 = "\n";
        o2 = new api.java.lang.String[] {(api.java.lang.String) o0};
        i5 = 6;
        i6 = 0;
        o6 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = api.N8.o.D0(o1, o2, i3, i4, i5, o6);
        o2 = ((api.I2.AssistantViewModel) self).filteringManager;
        o3 = ((api.com.adguard.android.management.filtering.FilteringManager) o2).getDisabledAllowListRules();
        o4 = new api.java.lang.String[] {(api.java.lang.String) o0};
        i7 = 6;
        i8 = 0;
        o8 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = api.N8.o.D0(o3, o4, i5, i6, i7, o8);
        o0 = api.f7.q.d1(o0);
        o0 = api.f7.q.D0(o1, o0);
        o0 = api.f7.q.X0(o0);
        iA1 = ((api.java.util.HashSet) o0).contains(domain);
        return iA1;
    }

    /** D()V */
    public static void D(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AssistantViewModel) self).singleThread;
        o1 = api.I2.AssistantViewModel$e.$allocate();
        ((api.I2.AssistantViewModel$e) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** E(Ljava/lang/String;Lt1/c;Lkotlin/jvm/functions/Function1;)V */
    public static void E(Object self, Object normalizedDomain, Object company, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "normalizedDomain";
        api.kotlin.jvm.internal.Intrinsics.g(normalizedDomain, o0);
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = ((api.I2.AssistantViewModel) self).singleThread;
        o1 = api.I2.AssistantViewModel$f.$allocate();
        ((api.I2.AssistantViewModel$f) o1).$init(company, self, normalizedDomain, arg3);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** F(Ljava/lang/String;)V */
    public static void F(Object self, Object domain) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o18 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = domain;
                    o2 = "domain";
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o2);
                    o2 = ((api.I2.AssistantViewModel) o0).filteringManager;
                    o3 = ((api.com.adguard.android.management.filtering.FilteringManager) o2).getAllowListRules();
                    o9 = "\n";
                    o4 = new api.java.lang.String[] {(api.java.lang.String) o9};
                    i7 = 6;
                    i8 = 0;
                    o8 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o3 = api.N8.o.D0(o3, o4, i5, i6, i7, o8);
                    o10 = api.f7.q.E0(o3, o1);
                    i17 = 62;
                    i18 = 0;
                    o18 = null;
                    o11 = "\n";
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    o3 = api.f7.q.u0(o10, o11, o12, o13, i14, o15, o16, i17, o18);
                    ((api.com.adguard.android.management.filtering.FilteringManager) o2).setAllowListRules(o3);
                    o2 = ((api.I2.AssistantViewModel) o0).filteringManager;
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManager) o2).getDisabledAllowListRules();
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    o2 = api.x3.CharSequenceExtensions.e(o2, o9, i5, i3, o4);
                    o3 = api.f7.q.X0(o2);
                    i3 = ((api.java.util.HashSet) o3).contains(o1);
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    o3 = ((api.I2.AssistantViewModel) o0).filteringManager;
                    o4 = api.f7.q.E0(o2, o1);
                    i11 = 62;
                    i12 = 0;
                    o12 = null;
                    o5 = "\n";
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o1 = api.f7.q.u0(o4, o5, o6, o7, i8, o9, o10, i11, o12);
                    ((api.com.adguard.android.management.filtering.FilteringManager) o3).setDisabledAllowListRules(o1);
                case 2:
                    return;
            }
        }
    }

    /** G(LI2/m$a;)V */
    public static void setSelectedApp(Object self, Object arg1) throws Throwable {
        ((api.I2.AssistantViewModel) self).selectedApp = arg1;
        return;
    }

    /** H(LI2/m$c;)V */
    public static void setSelectedWebsite(Object self, Object arg1) throws Throwable {
        ((api.I2.AssistantViewModel) self).selectedWebsite = arg1;
        return;
    }

    /** n(Ljava/lang/String;JLjava/util/List;Ljava/util/Set;LH/w;)V */
    public static void n(Object self, Object packageName, long creationTime, Object apps, Object addedApps, Object firewallBlockingStrategy) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o7 = null;
        int i3 = 0, iA5 = 0;
        long l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AssistantViewModel) self).s(packageName);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    iA5 = ((api.java.util.Set) addedApps).add(packageName);
                    if (iA5 != 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    addedApps = api.I2.AssistantViewModel$a.$allocate();
                    o1 = ((api.e7.Tuples$n) o0).c();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o1).intValue();
                    o0 = ((api.e7.Tuples$n) o0).d();
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o1 = addedApps;
                    o2 = packageName;
                    l5 = creationTime;
                    o7 = firewallBlockingStrategy;
                    ((api.I2.AssistantViewModel$a) o1).$init(o2, i3, o4, l5, o7);
                    ((api.java.util.List) apps).add(addedApps);
                    return;
            }
        }
    }

    /** p(Ljava/lang/String;)V */
    public static void p(Object self, Object domain) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "domain";
                    api.kotlin.jvm.internal.Intrinsics.g(domain, o0);
                    o0 = ((api.I2.AssistantViewModel) self).filteringManager;
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getDisabledAllowListRules();
                    o1 = "\n";
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    o0 = api.x3.CharSequenceExtensions.e(o0, o1, i2, i3, o4);
                    o5 = api.f7.q.X0(o0);
                    i5 = ((api.java.util.HashSet) o5).contains(domain);
                    if (i5 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.I2.AssistantViewModel) self).filteringManager;
                    o2 = api.f7.q.E0(o0, domain);
                    i9 = 62;
                    i10 = 0;
                    o10 = null;
                    o3 = "\n";
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    domain = api.f7.q.u0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
                    ((api.com.adguard.android.management.filtering.FilteringManager) o1).setDisabledAllowListRules(domain);
                    block = 3; continue;
                case 2:
                    o0 = ((api.I2.AssistantViewModel) self).filteringManager;
                    o5 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getAllowListRules();
                    o1 = api.x3.CharSequenceExtensions.e(o5, o1, i2, i3, o4);
                    o2 = api.f7.q.I0(o1, domain);
                    i9 = 62;
                    i10 = 0;
                    o10 = null;
                    o3 = "\n";
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    domain = api.f7.q.u0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
                    ((api.com.adguard.android.management.filtering.FilteringManager) o0).setAllowListRules(domain);
                case 3:
                    return;
            }
        }
    }

    /** q(Ljava/lang/String;Ljava/util/Set;Ljava/util/List;JZ)V */
    public static void q(Object self, Object domain, Object addedWebsites, Object websites, long creationTime, int blocked) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (domain == null) { block = 8; continue; }
                case 1:
                    o0 = api.G5.Networker.n;
                    i1 = 2;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i0 = api.G5.NetworkerCommonPart.d(o0, domain, i4, i1, o3);
                    if (i0 != 0) { block = 8; continue; }
                case 2:
                    i0 = ((api.java.util.Set) addedWebsites).add(domain);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o0 = ((api.I2.AssistantViewModel) self).r(domain);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.e7.Tuples$n) o0).a();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o0 = ((api.e7.Tuples$n) o0).b();
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.t1.Company.class);
                    o7 = api.I2.AssistantViewModel$c.$allocate();
                    o0 = o7;
                    o1 = domain;
                    o2 = o3;
                    o3 = o4;
                    l4 = creationTime;
                    i6 = blocked;
                    ((api.I2.AssistantViewModel$c) o0).$init(o1, o2, o3, l4, i6);
                    block = 7; continue;
                case 6:
                    o7 = api.I2.AssistantViewModel$c.$allocate();
                    i3 = 0;
                    o3 = null;
                    o0 = o7;
                    o1 = domain;
                    o2 = domain;
                    l4 = creationTime;
                    i6 = blocked;
                    ((api.I2.AssistantViewModel$c) o0).$init(o1, o2, o3, l4, i6);
                case 7:
                    ((api.java.util.List) websites).add(o7);
                case 8:
                    return;
            }
        }
    }

    /** s(Ljava/lang/String;)Le7/n; */
    public static Object s(Object self, Object packageName) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AssistantViewModel) self).appNames;
                    o0 = ((api.j3.CacheBox) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    packageName = ((api.java.util.Map) o0).get(packageName);
                    packageName = bridge.Runtime.cast(packageName, api.e7.Tuples$n.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    packageName = null;
                case 3:
                    return packageName;
            }
        }
    }

    /** t()Lg5/l; */
    public static Object getLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AssistantViewModel) self).liveData;
        return o0;
    }

    /** u()LI2/m$a; */
    public static Object getSelectedApp(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AssistantViewModel) self).selectedApp;
        return o0;
    }

    /** v()LI2/m$c; */
    public static Object getSelectedWebsite(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AssistantViewModel) self).selectedWebsite;
        return o0;
    }

    /** w(LG/h$c;Ljava/util/List;Ljava/util/Set;)V */
    public static void w(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null;
        long l2 = 0L;
        o1 = ((api.G.FilteringLogEvents$c) arg1).getPackageName();
        l2 = ((api.G.FilteringLogEvents$c) arg1).getCreationTime();
        o6 = ((api.G.FilteringLogEvents$c) arg1).getFirewallBlockingStrategy();
        o0 = self;
        o4 = arg2;
        o5 = arg3;
        ((api.I2.AssistantViewModel) o0).n(o1, l2, o4, o5, o6);
        return;
    }

    /** x(LG/h$d;Ljava/util/List;Ljava/util/Set;)V */
    public static void x(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i6 = 0, i7 = 0, i8 = 0;
        long l2 = 0L;
        o1 = ((api.G.FilteringLogEvents$d) arg1).getPackageName();
        l2 = ((api.G.FilteringLogEvents$d) arg1).getCreationTime();
        i7 = 16;
        i8 = 0;
        o8 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        o4 = arg2;
        o5 = arg3;
        api.I2.AssistantViewModel.o(o0, o1, l2, o4, o5, o6, i7, o8);
        return;
    }

    /** y(LG/h$f;Ljava/util/List;Ljava/util/Set;)V */
    public static void y(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i6 = 0, i7 = 0, i8 = 0;
        long l2 = 0L;
        o1 = ((api.G.FilteringLogEvents$f) arg1).getPackageName();
        l2 = ((api.G.FilteringLogEvents$f) arg1).getCreationTime();
        i7 = 16;
        i8 = 0;
        o8 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        o4 = arg2;
        o5 = arg3;
        api.I2.AssistantViewModel.o(o0, o1, l2, o4, o5, o6, i7, o8);
        return;
    }

    /** z(LG/h$h;Ljava/util/List;Ljava/util/Set;)V */
    public static void z(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i6 = 0, i7 = 0, i8 = 0;
        long l2 = 0L;
        o1 = ((api.G.FilteringLogEvents$h) arg1).getPackageName();
        l2 = ((api.G.FilteringLogEvents$h) arg1).getCreationTime();
        i7 = 16;
        i8 = 0;
        o8 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        o4 = arg2;
        o5 = arg3;
        api.I2.AssistantViewModel.o(o0, o1, l2, o4, o5, o6, i7, o8);
        return;
    }
}
