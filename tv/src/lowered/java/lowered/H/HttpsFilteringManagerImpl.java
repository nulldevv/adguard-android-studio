package lowered.H;

/** HttpsFilteringManagerImpl.kt (H.h) */
public final class HttpsFilteringManagerImpl {
    /** LH/h$d; */
    public static Object p;
    /** LF2/a; */
    public static Object q;
    /** Lt1/B; */
    public Object storage;
    /** Ls1/a; */
    public Object configurations;
    /** Lj0/a; */
    public Object processInfoProvider;
    /** LD/b; */
    public Object permissionsProvider;
    /** Lh/d; */
    public Object appsProvider;
    /** Lt3/a; */
    public Object fsAdapter;
    /** Lp2/e; */
    public Object bus;
    /** Lp2/M; */
    public Object threading;
    /** Lm6/g; */
    public Object assistant;
    /** LH/e; */
    public Object httpCertificateAssistant;
    /** Ljava/lang/Object; */
    public Object stateSync;
    /** Lp2/K; */
    public Object singleThreadForPermissions;
    /** LH/i; */
    public Object httpsFilteringState;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.H.HttpsFilteringManagerImpl$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.H.HttpsFilteringManagerImpl$d) o0).$init(o1);
        api.H.HttpsFilteringManagerImpl.p = o0;
        o0 = api.F2.AsyncLoggerDecorator.$allocate();
        o1 = api.F2.LoggerFactory.a;
        o2 = api.H.HttpsFilteringManagerImpl.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.F2.LoggerFactory) o1).b(o2);
        ((api.F2.AsyncLoggerDecorator) o0).$init(o1);
        api.H.HttpsFilteringManagerImpl.q = o0;
        return;
    }

    /** <init>(Lt1/B;Ls1/a;Lj0/a;LD/b;Lh/d;Lt3/a;Lp2/e;Lp2/M;)V */
    public static void initialize(Object self, Object storage, Object configurations, Object processInfoProvider, Object permissionsProvider, Object appsProvider, Object fsAdapter, Object bus, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA3 = 0, iA4 = 0, iA5 = 0;
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.f(storage, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.Intrinsics.f(configurations, o0);
        o0 = "processInfoProvider";
        api.kotlin.jvm.internal.Intrinsics.f(processInfoProvider, o0);
        o0 = "permissionsProvider";
        api.kotlin.jvm.internal.Intrinsics.f(permissionsProvider, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.f(appsProvider, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.f(fsAdapter, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.H.HttpsFilteringManagerImpl) self).storage = storage;
        ((api.H.HttpsFilteringManagerImpl) self).configurations = configurations;
        ((api.H.HttpsFilteringManagerImpl) self).processInfoProvider = processInfoProvider;
        ((api.H.HttpsFilteringManagerImpl) self).permissionsProvider = permissionsProvider;
        ((api.H.HttpsFilteringManagerImpl) self).appsProvider = appsProvider;
        ((api.H.HttpsFilteringManagerImpl) self).fsAdapter = fsAdapter;
        ((api.H.HttpsFilteringManagerImpl) self).bus = bus;
        ((api.H.HttpsFilteringManagerImpl) self).threading = threading;
        processInfoProvider = api.H.HttpsFilteringManagerImpl$f.e;
        processInfoProvider = api.m6.h.a(processInfoProvider);
        ((api.H.HttpsFilteringManagerImpl) self).assistant = processInfoProvider;
        processInfoProvider = api.H.HttpCertificateAssistant.$allocate();
        ((api.H.HttpCertificateAssistant) processInfoProvider).$init(storage, configurations);
        ((api.H.HttpsFilteringManagerImpl) self).httpCertificateAssistant = processInfoProvider;
        storage = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) storage).$init();
        ((api.H.HttpsFilteringManagerImpl) self).stateSync = storage;
        storage = "https-filtering-manager-permissions";
        storage = ((api.p2.Threading) threading).b(storage);
        ((api.H.HttpsFilteringManagerImpl) self).singleThreadForPermissions = storage;
        o5 = api.H.HttpsFilteringManagerImpl$a.$allocate();
        ((api.H.HttpsFilteringManagerImpl$a) o5).$init(self);
        storage = api.H.CheckHttpsCaEvent.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(storage);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = bus;
        ((api.p2.Bus) o0).c(o1, i2, i3, i4, o5);
        fsAdapter = api.H.HttpsFilteringManagerImpl$b.$allocate();
        ((api.H.HttpsFilteringManagerImpl$b) fsAdapter).$init(self);
        storage = api.h.AppsProvider$e.class;
        configurations = api.kotlin.jvm.internal.Reflection.b(storage);
        iA3 = 0;
        processInfoProvider = null;
        iA4 = 0;
        permissionsProvider = null;
        iA5 = 1;
        storage = bus;
        ((api.p2.Bus) storage).c(configurations, iA3, iA4, iA5, fsAdapter);
        storage = api.H.HttpsFilteringManagerImpl.q;
        configurations = "HTTPS filtering manager is initialized";
        ((api.F2.AsyncLoggerDecorator) storage).info(configurations);
        return;
    }

    /** O0(LH/h;)LD/b; */
    public static Object O0(Object arg1) throws Throwable {
        arg1 = ((api.H.HttpsFilteringManagerImpl) arg1).permissionsProvider;
        return arg1;
    }

    /** R1(LH/h;Lh/d$e;)V */
    public static void R1(Object arg1, Object arg2) throws Throwable {
        ((api.H.HttpsFilteringManagerImpl) arg1).q2(arg2);
        return;
    }

    /** S1(LH/h;LH/d;)V */
    public static void S1(Object arg1, Object arg2) throws Throwable {
        ((api.H.HttpsFilteringManagerImpl) arg1).r2(arg2);
        return;
    }

    /** q2(Lh/d$e;)V */
    public static void q2(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H.HttpsFilteringManagerImpl) self).singleThreadForPermissions;
        o1 = api.H.HttpsFilteringManagerImpl$g.$allocate();
        ((api.H.HttpsFilteringManagerImpl$g) o1).$init(self, event);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** z0(LH/h;)Lp2/e; */
    public static Object z0(Object arg1) throws Throwable {
        arg1 = ((api.H.HttpsFilteringManagerImpl) arg1).bus;
        return arg1;
    }

    /** I()LH/g$b; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.H.HttpsFilteringManager$b.$allocate();
        o1 = ((api.H.HttpsFilteringManagerImpl) self).s2();
        ((api.H.HttpsFilteringManager$b) o0).$init(o1);
        return o0;
    }

    /** P1()Ljava/lang/Object; */
    public static Object P1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.HttpsFilteringManagerImpl) self).W1();
        return o0;
    }

    /** T1(Ljava/lang/String;Z)Ljava/lang/String; */
    public static Object T1(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, oA2 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "\"";
                    if (arg2 == 0) { block = 6; continue; }
                case 1:
                    oA2 = ((api.H.HttpsFilteringManagerImpl) self).getExcludedSubdomainsAllowlistRules();
                    arg2 = ((api.java.util.List) oA2).contains(arg1);
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    arg2 = 2;
                    i1 = 0;
                    o1 = null;
                    o2 = "$app=";
                    i3 = 0;
                    o3 = null;
                    arg2 = api.V7.o.P(arg1, o2, i3, arg2, o1);
                    if (arg2 != 0) { block = 5; continue; }
                case 4:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    block = 8; continue;
                case 5:
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o2 = "$app";
                    o3 = "\"$app";
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    arg1 = api.V7.o.G(o1, o2, o3, i4, i5, o6);
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    block = 8; continue;
                case 6:
                    oA2 = ((api.H.HttpsFilteringManagerImpl) self).getExcludedSubdomainsBlocklistRules();
                    arg2 = ((api.java.util.List) oA2).contains(arg1);
                    if (arg2 == 0) { block = 8; continue; }
                case 7:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                case 8:
                    return arg1;
            }
        }
    }

    /** U1()Ljava/util/List; */
    public static Object U1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).getAllowlist();
                    o1 = ((api.H.HttpsFilteringManagerImpl) self).getAllowlistCustomRules();
                    o0 = api.n6.q.H0(o0, o1);
                    o1 = ((api.H.HttpsFilteringManagerImpl) self).getDisabledAllowlistCustomRules();
                    o1 = api.n6.q.d1(o1);
                    o0 = api.n6.q.D0(o0, o1);
                    o1 = ((api.H.HttpsFilteringManagerImpl) self).getDisabledAllowlistDefaultRules();
                    o1 = api.n6.q.d1(o1);
                    o0 = api.n6.q.D0(o0, o1);
                    o1 = ((api.H.HttpsFilteringManagerImpl) self).getDeletedAllowlistDefaultRules();
                    o1 = api.n6.q.d1(o1);
                    o0 = api.n6.q.D0(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i3 = 1;
                    o2 = ((api.H.HttpsFilteringManagerImpl) self).T1(o2, i3);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** V1()Ljava/util/List; */
    public static Object V1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).getBlocklist();
                    o1 = ((api.H.HttpsFilteringManagerImpl) self).getDisabledBlocklistRules();
                    o1 = api.n6.q.d1(o1);
                    o0 = api.n6.q.D0(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i3 = 0;
                    o3 = null;
                    o2 = ((api.H.HttpsFilteringManagerImpl) self).T1(o2, i3);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** W1()LU/a; */
    public static Object W1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null;
        int i1 = 0, i15 = 0, i20 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.H.HttpsFilteringManagerImpl) o0).storage;
                    o3 = ((api.t1.HttpsFilteringSettingsStorage) o1).n();
                    i1 = ((api.H.HttpsFilteringManagerImpl) self).getFilterWithEvCertificate();
                    o4 = api.java.lang.Boolean.valueOf(i1);
                    o5 = ((api.H.HttpsFilteringManagerImpl) self).getMode();
                    i1 = ((api.H.HttpsFilteringManagerImpl) self).getAllowlistEnabled();
                    o6 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.H.HttpsFilteringManagerImpl) self).getBlocklistEnabled();
                    o7 = api.java.lang.Boolean.valueOf(i1);
                    o8 = ((api.H.HttpsFilteringManagerImpl) self).getAllowlist();
                    o9 = ((api.H.HttpsFilteringManagerImpl) self).getBlocklist();
                    o10 = ((api.H.HttpsFilteringManagerImpl) self).getDeletedAllowlistDefaultRules();
                    o11 = ((api.H.HttpsFilteringManagerImpl) self).getDisabledAllowlistDefaultRules();
                    o12 = ((api.H.HttpsFilteringManagerImpl) self).getAllowlistCustomRules();
                    o13 = ((api.H.HttpsFilteringManagerImpl) self).getDisabledAllowlistCustomRules();
                    o14 = ((api.H.HttpsFilteringManagerImpl) self).getDisabledBlocklistRules();
                    o15 = ((api.H.HttpsFilteringManagerImpl) self).getExcludedSubdomainsAllowlistRules();
                    o16 = ((api.H.HttpsFilteringManagerImpl) self).getExcludedSubdomainsBlocklistRules();
                    i1 = ((api.H.HttpsFilteringManagerImpl) self).getEnableEch();
                    o17 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.H.HttpsFilteringManagerImpl) self).getHttp3FilteringEnabled();
                    o18 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.H.HttpsFilteringManagerImpl) self).getOcspCheckEnabled();
                    o19 = api.java.lang.Boolean.valueOf(i1);
                    o1 = ((api.H.HttpsFilteringManagerImpl) self).h1();
                    o1 = ((api.java.util.Map) o1).values();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i20 = ((api.java.util.Iterator) o1).hasNext();
                    if (i20 == 0) { block = 6; continue; }
                case 2:
                    o20 = ((api.java.util.Iterator) o1).next();
                    o20 = bridge.Runtime.cast(o20, api.D.FilteringPermissionsBundle.class);
                    o0 = ((api.o1.PersistentFilteringPermissionsBundle) o20).getPackageNames();
                    o21 = o1;
                    o1 = api.java.util.ArrayList.$allocate();
                    o22 = o15;
                    i15 = 10;
                    i15 = api.n6.q.x(o0, i15);
                    ((api.java.util.ArrayList) o1).$init(i15);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i15 = ((api.java.util.Iterator) o0).hasNext();
                    if (i15 == 0) { block = 5; continue; }
                case 4:
                    o15 = ((api.java.util.Iterator) o0).next();
                    o15 = bridge.Runtime.cast(o15, api.java.lang.String.class);
                    o23 = o0;
                    o0 = ((api.o1.PersistentFilteringPermissionsBundle) o20).getFilterHttpsTraffic();
                    o0 = api.m6.Tuples$t.a(o15, o0);
                    ((api.java.util.Collection) o1).add(o0);
                    o0 = o23;
                    block = 3; continue;
                case 5:
                    api.n6.q.C(o2, o1);
                    o0 = self;
                    o1 = o21;
                    o15 = o22;
                    block = 1; continue;
                case 6:
                    o22 = o15;
                    o20 = api.n6.L.s(o2);
                    o0 = api.U.HttpsFilteringSettingsImpExData.$allocate();
                    o2 = o0;
                    ((api.U.HttpsFilteringSettingsImpExData) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20);
                    return o0;
            }
        }
    }

    /** X1()Ljava/util/List; */
    public static Object getAllowlist(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.t1.HttpsFilteringSettingsStorage) o0).p();
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = api.t4.AssetsProvider.a;
                    o1 = "/preset/https/ssl_allow_list.txt";
                    i2 = 1;
                    o0 = ((api.t4.AssetsProvider) o0).e(o1, i2);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).getAssistant();
                    o0 = ((api.H.HttpsFilteringManagerImpl$c) o0).a();
                case 3:
                    return o0;
            }
        }
    }

    /** Y1()Ljava/util/List; */
    public static Object getAllowlistCustomRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.t1.HttpsFilteringSettingsStorage) o0).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).getAssistant();
                    o0 = ((api.H.HttpsFilteringManagerImpl$c) o0).b();
                case 2:
                    return o0;
            }
        }
    }

    /** Z1()Z */
    public static int getAllowlistEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.t1.HttpsFilteringSettingsStorage) o0).k();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).getAssistant();
                    i0 = ((api.H.HttpsFilteringManagerImpl$c) o0).c();
                case 3:
                    return i0;
            }
        }
    }

    /** a2()LH/h$c; */
    public static Object getAssistant(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.HttpsFilteringManagerImpl) self).assistant;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.H.HttpsFilteringManagerImpl$c.class);
        return o0;
    }

    /** b2()Ljava/util/List; */
    public static Object getBlocklist(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.t1.HttpsFilteringSettingsStorage) o0).r();
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = api.t4.AssetsProvider.a;
                    o1 = "/preset/https/ssl_block_list.txt";
                    i2 = 1;
                    o0 = ((api.t4.AssetsProvider) o0).e(o1, i2);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).getAssistant();
                    o0 = ((api.H.HttpsFilteringManagerImpl$c) o0).d();
                case 3:
                    return o0;
            }
        }
    }

    /** c2()Z */
    public static int getBlocklistEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.t1.HttpsFilteringSettingsStorage) o0).l();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).getAssistant();
                    i0 = ((api.H.HttpsFilteringManagerImpl$c) o0).e();
                case 3:
                    return i0;
            }
        }
    }

    /** d2()Ljava/util/List; */
    public static Object getDeletedAllowlistDefaultRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.t1.HttpsFilteringSettingsStorage) o0).s();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).getAssistant();
                    o0 = ((api.H.HttpsFilteringManagerImpl$c) o0).f();
                case 2:
                    return o0;
            }
        }
    }

    /** e0()LH/g$c; */
    public static Object e0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o10 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o2 = ((api.H.HttpsFilteringManagerImpl) self).s2();
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).getMode();
                    o1 = api.H.HttpsFilteringManagerImpl$e.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 5; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != i1) { block = 4; continue; }
                case 2:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).V1();
                case 3:
                    o3 = o0;
                    block = 6; continue;
                case 4:
                    o0 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 5:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).U1();
                    block = 3; continue;
                case 6:
                    o10 = api.H.HttpsFilteringManager$c.$allocate();
                    o1 = ((api.H.HttpsFilteringManagerImpl) self).getMode();
                    i4 = ((api.H.HttpsFilteringManagerImpl) self).getFilterWithEvCertificate();
                    i5 = ((api.H.HttpsFilteringManagerImpl) self).getEnableEch();
                    i6 = ((api.H.HttpsFilteringManagerImpl) self).getOcspCheckEnabled();
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).getAssistant();
                    i7 = ((api.H.HttpsFilteringManagerImpl$c) o0).k();
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).getAssistant();
                    i8 = ((api.H.HttpsFilteringManagerImpl$c) o0).l();
                    i9 = ((api.H.HttpsFilteringManagerImpl) self).getHttp3FilteringEnabled();
                    o0 = o10;
                    ((api.H.HttpsFilteringManager$c) o0).$init(o1, o2, o3, i4, i5, i6, i7, i8, i9);
                    o0 = ((api.H.HttpsFilteringManager$c) o10).h();
                    i1 = ((api.H.HttpsFilteringState) o0).getHttpsFilteringAvailable();
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    i0 = ((api.H.HttpsFilteringState) o0).getHttpsFilteringEnabled();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i10 = 0;
                    o10 = null;
                case 10:
                    return o10;
            }
        }
    }

    /** e2()Ljava/util/List; */
    public static Object getDisabledAllowlistCustomRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.t1.HttpsFilteringSettingsStorage) o0).g();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).getAssistant();
                    o0 = ((api.H.HttpsFilteringManagerImpl$c) o0).g();
                case 2:
                    return o0;
            }
        }
    }

    /** f2()Ljava/util/List; */
    public static Object getDisabledAllowlistDefaultRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.t1.HttpsFilteringSettingsStorage) o0).h();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).getAssistant();
                    o0 = ((api.H.HttpsFilteringManagerImpl$c) o0).h();
                case 2:
                    return o0;
            }
        }
    }

    /** g2()Ljava/util/List; */
    public static Object getDisabledBlocklistRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.t1.HttpsFilteringSettingsStorage) o0).o();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).getAssistant();
                    o0 = ((api.H.HttpsFilteringManagerImpl$c) o0).i();
                case 2:
                    return o0;
            }
        }
    }

    /** h1()Ljava/util/Map; */
    public static Object h1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H.HttpsFilteringManagerImpl) self).singleThreadForPermissions;
        o1 = api.H.HttpsFilteringManagerImpl$h.$allocate();
        ((api.H.HttpsFilteringManagerImpl$h) o1).$init(self);
        o0 = api.p2.WorkExecutor$P.a(o0, o1);
        o0 = ((api.p2.Future) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }

    /** h2()Z */
    public static int getEnableEch(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.t1.HttpsFilteringSettingsStorage) o0).m();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).getAssistant();
                    i0 = ((api.H.HttpsFilteringManagerImpl$c) o0).j();
                case 3:
                    return i0;
            }
        }
    }

    /** i2()Ljava/util/List; */
    public static Object getExcludedSubdomainsAllowlistRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.t1.HttpsFilteringSettingsStorage) o0).e();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).getAssistant();
                    o0 = ((api.H.HttpsFilteringManagerImpl$c) o0).m();
                case 2:
                    return o0;
            }
        }
    }

    /** j2()Ljava/util/List; */
    public static Object getExcludedSubdomainsBlocklistRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.t1.HttpsFilteringSettingsStorage) o0).t();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).getAssistant();
                    o0 = ((api.H.HttpsFilteringManagerImpl$c) o0).n();
                case 2:
                    return o0;
            }
        }
    }

    /** k2()Ljava/util/List; */
    public static Object getFilterHttpsTrafficDefaultInclusions(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.HttpsFilteringManagerImpl) self).permissionsProvider;
        o0 = ((api.D.PermissionsProvider) o0).getFilterHttpsTrafficDefaultInclusions();
        return o0;
    }

    /** l2()Z */
    public static int getFilterWithEvCertificate(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.t1.HttpsFilteringSettingsStorage) o0).c();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).getAssistant();
                    i0 = ((api.H.HttpsFilteringManagerImpl$c) o0).o();
                case 3:
                    return i0;
            }
        }
    }

    /** m2()Z */
    public static int getHttp3FilteringEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.t1.HttpsFilteringSettingsStorage) o0).q();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).getAssistant();
                    i0 = ((api.H.HttpsFilteringManagerImpl$c) o0).p();
                case 3:
                    return i0;
            }
        }
    }

    /** n2()Z */
    public static int getHttpsFilteringEnabledState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.t1.HttpsFilteringSettingsStorage) o0).n();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).getAssistant();
                    i0 = ((api.H.HttpsFilteringManagerImpl$c) o0).q();
                case 3:
                    return i0;
            }
        }
    }

    /** o2()Lcom/adguard/android/management/https/HttpsFilteringMode; */
    public static Object getMode(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.t1.HttpsFilteringSettingsStorage) o0).j();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).getAssistant();
                    o0 = ((api.H.HttpsFilteringManagerImpl$c) o0).r();
                case 2:
                    return o0;
            }
        }
    }

    /** p2()Z */
    public static int getOcspCheckEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).storage;
                    o0 = ((api.t1.HttpsFilteringSettingsStorage) o0).u();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).getAssistant();
                    i0 = ((api.H.HttpsFilteringManagerImpl$c) o0).s();
                case 3:
                    return i0;
            }
        }
    }

    /** r2(LH/d;)V */
    public static void r2(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        event = api.H.HttpsFilteringManagerImpl.q;
        o0 = "HTTPS CA state may changed, let\'s reset the cache";
        ((api.F2.AsyncLoggerDecorator) event).debug(o0);
        event = ((api.H.HttpsFilteringManagerImpl) self).httpCertificateAssistant;
        ((api.H.HttpCertificateAssistant) event).o();
        event = api.H.HttpsFilteringState.$allocate();
        i0 = ((api.H.HttpsFilteringManagerImpl) self).getHttpsFilteringEnabledState();
        o1 = ((api.H.HttpsFilteringManagerImpl) self).httpCertificateAssistant;
        o1 = ((api.H.HttpCertificateAssistant) o1).getCertificateInfo();
        ((api.H.HttpsFilteringState) event).$init(i0, o1);
        ((api.H.HttpsFilteringManagerImpl) self).setHttpsFilteringState(event);
        return;
    }

    /** s2()LH/i; */
    public static Object s2(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        o0 = api.H.HttpsFilteringState.$allocate();
        i1 = ((api.H.HttpsFilteringManagerImpl) self).getHttpsFilteringEnabledState();
        o2 = ((api.H.HttpsFilteringManagerImpl) self).httpCertificateAssistant;
        o2 = ((api.H.HttpCertificateAssistant) o2).getCertificateInfo();
        ((api.H.HttpsFilteringState) o0).$init(i1, o2);
        ((api.H.HttpsFilteringManagerImpl) self).setHttpsFilteringState(o0);
        return o0;
    }

    /** t2(LH/i;)V */
    public static void setHttpsFilteringState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.HttpsFilteringManagerImpl) self).stateSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.H.HttpsFilteringManagerImpl) self).httpsFilteringState;
                        i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, arg1);
                        if (i1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.H.HttpsFilteringManagerImpl.q;
                        o2 = ((api.H.HttpsFilteringManagerImpl) self).httpsFilteringState;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "HTTPS Filtering state changed, old: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append$2(o2);
                        o2 = ", new: ";
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        ((api.java.lang.StringBuilder) o3).append$2(arg1);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.F2.AsyncLoggerDecorator) o1).info(o2);
                        ((api.H.HttpsFilteringManagerImpl) self).httpsFilteringState = arg1;
                        arg1 = ((api.H.HttpsFilteringManagerImpl) self).bus;
                        o1 = api.H.HttpsFilteringStateChangedEvent.a;
                        o2 = api.H.HttpsFilteringStateChangedEvent.class;
                        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                        ((api.p2.Bus) arg1).b(o2, o1);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        arg1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** x0()LH/f; */
    public static Object x0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = api.H.HttpsFilteringChecker.$allocate();
        o1 = ((api.H.HttpsFilteringManagerImpl) self).s2();
        o2 = ((api.H.HttpsFilteringManagerImpl) self).h1();
        o3 = ((api.H.HttpsFilteringManagerImpl) self).getFilterHttpsTrafficDefaultInclusions();
        o4 = ((api.H.HttpsFilteringManagerImpl) self).processInfoProvider;
        ((api.H.HttpsFilteringChecker) o0).$init(o1, o2, o3, o4);
        return o0;
    }
}
