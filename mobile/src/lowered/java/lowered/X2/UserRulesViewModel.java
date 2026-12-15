package lowered.X2;

/** UserRulesViewModel.kt (X2.c) */
public final class UserRulesViewModel {
    /** LX2/c$b; */
    public static Object p;
    /** LC3/n; */
    public static Object q;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** Ly/c; */
    public Object dnsFilteringManager;
    /** LY0/c; */
    public Object protectionSettingsManager;
    /** Lw3/f; */
    public Object privateDnsConflictManager;
    /** LD1/h; */
    public Object links;
    /** LI0/d; */
    public Object outboundProxyManager;
    /** Lq4/a; */
    public Object fsAdapter;
    /** Lm3/e; */
    public Object bus;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** LC5/b; */
    public Object configurationHolder;
    /** Lm3/L; */
    public Object singleThread;
    /** LX2/a; */
    public Object userRulesType;
    /** LX2/c$f; */
    public Object userRulesImpExAssistant;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.X2.UserRulesViewModel$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.X2.UserRulesViewModel$b) o0).$init(o1);
        api.X2.UserRulesViewModel.p = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.X2.UserRulesViewModel.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.X2.UserRulesViewModel.q = o0;
        return;
    }

    /** <init>(Lcom/adguard/android/management/filtering/a;Ly/c;LY0/c;Lw3/f;LD1/h;LI0/d;Lq4/a;Lm3/e;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object filteringManager, Object dnsFilteringManager, Object protectionSettingsManager, Object privateDnsConflictManager, Object links, Object outboundProxyManager, Object fsAdapter, Object bus, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0, iA4 = 0, iA5 = 0, iA6 = 0;
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(dnsFilteringManager, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.g(protectionSettingsManager, o0);
        o0 = "privateDnsConflictManager";
        api.kotlin.jvm.internal.Intrinsics.g(privateDnsConflictManager, o0);
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(links, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.Intrinsics.g(outboundProxyManager, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(fsAdapter, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.M5.TelemetryViewModel) self).$init(eventsManager);
        ((api.X2.UserRulesViewModel) self).filteringManager = filteringManager;
        ((api.X2.UserRulesViewModel) self).dnsFilteringManager = dnsFilteringManager;
        ((api.X2.UserRulesViewModel) self).protectionSettingsManager = protectionSettingsManager;
        ((api.X2.UserRulesViewModel) self).privateDnsConflictManager = privateDnsConflictManager;
        ((api.X2.UserRulesViewModel) self).links = links;
        ((api.X2.UserRulesViewModel) self).outboundProxyManager = outboundProxyManager;
        ((api.X2.UserRulesViewModel) self).fsAdapter = fsAdapter;
        ((api.X2.UserRulesViewModel) self).bus = bus;
        filteringManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) filteringManager).$init();
        ((api.X2.UserRulesViewModel) self).configurationLiveData = filteringManager;
        filteringManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        dnsFilteringManager = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) filteringManager).$init(dnsFilteringManager, iA3, dnsFilteringManager);
        ((api.X2.UserRulesViewModel) self).configurationHolder = filteringManager;
        filteringManager = "user-rules-view-model";
        filteringManager = ((api.m3.Threading) threading).b(filteringManager);
        ((api.X2.UserRulesViewModel) self).singleThread = filteringManager;
        filteringManager = api.X2.UserRulesViewModel$f.$allocate();
        ((api.X2.UserRulesViewModel$f) filteringManager).$init(self);
        ((api.X2.UserRulesViewModel) self).userRulesImpExAssistant = filteringManager;
        filteringManager = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) filteringManager).$init();
        ((api.X2.UserRulesViewModel) self).subscriptions = filteringManager;
        fsAdapter = api.X2.UserRulesViewModel$a.$allocate();
        ((api.X2.UserRulesViewModel$a) fsAdapter).$init(self);
        dnsFilteringManager = api.w3.PrivateDnsConflict$e.class;
        protectionSettingsManager = api.kotlin.jvm.internal.Reflection.b(dnsFilteringManager);
        iA4 = 0;
        privateDnsConflictManager = null;
        iA5 = 0;
        links = null;
        iA6 = 1;
        dnsFilteringManager = bus;
        dnsFilteringManager = ((api.m3.Bus$e) dnsFilteringManager).b(protectionSettingsManager, iA4, iA5, iA6, fsAdapter);
        ((api.java.util.ArrayList) filteringManager).add(dnsFilteringManager);
        return;
    }

    /** N(Lw3/e;)V */
    public static void N(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$y.$allocate();
        ((api.X2.UserRulesViewModel$y) o1).$init(self, event);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** Q(LX2/c;LX2/a;Lw3/c;ILjava/lang/Object;)V */
    public static void Q(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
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
                    ((api.X2.UserRulesViewModel) arg1).P(arg2, arg3);
                    return;
            }
        }
    }

    /** S(LX2/c;Lw3/c;ILjava/lang/Object;)V */
    public static void S(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                case 2:
                    ((api.X2.UserRulesViewModel) arg1).R(arg2);
                    return;
            }
        }
    }

    /** c(LX2/c;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)LX2/c$c; */
    public static Object c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.X2.UserRulesViewModel) arg1).u(arg2, arg3, arg4);
        return arg1;
    }

    /** d(LX2/c;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;)LX2/c$c; */
    public static Object d(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        arg1 = ((api.X2.UserRulesViewModel) arg1).C(arg2, arg3, arg4, arg5, arg6, arg7);
        return arg1;
    }

    /** e(LX2/c;Ljava/util/List;Ljava/util/List;)LX2/c$h; */
    public static Object e(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.X2.UserRulesViewModel) arg1).J(arg2, arg3);
        return arg1;
    }

    /** f(LX2/c;)Ly/c; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.X2.UserRulesViewModel) arg1).dnsFilteringManager;
        return arg1;
    }

    /** g(LX2/c;)Lcom/adguard/android/management/filtering/a; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.X2.UserRulesViewModel) arg1).filteringManager;
        return arg1;
    }

    /** h(LX2/c;)Lq4/a; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.X2.UserRulesViewModel) arg1).fsAdapter;
        return arg1;
    }

    /** i()LC3/n; */
    public static Object i() throws Throwable {
        Object o0 = null;
        o0 = api.X2.UserRulesViewModel.q;
        return o0;
    }

    /** j(LX2/c;)LI0/d; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.X2.UserRulesViewModel) arg1).outboundProxyManager;
        return arg1;
    }

    /** k(LX2/c;)LX2/c$f; */
    public static Object k(Object arg1) throws Throwable {
        arg1 = ((api.X2.UserRulesViewModel) arg1).userRulesImpExAssistant;
        return arg1;
    }

    /** l(LX2/c;)LX2/a; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.X2.UserRulesViewModel) arg1).userRulesType;
        return arg1;
    }

    /** m(LX2/c;Lw3/e;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        ((api.X2.UserRulesViewModel) arg1).N(arg2);
        return;
    }

    /** n(LX2/c;Lw3/c;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        ((api.X2.UserRulesViewModel) arg1).R(arg2);
        return;
    }

    /** o(LX2/c;)V */
    public static void o(Object arg1) throws Throwable {
        ((api.X2.UserRulesViewModel) arg1).T();
        return;
    }

    /** p(LX2/c;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)I */
    public static int p(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.X2.UserRulesViewModel) arg1).W(arg2, arg3, arg4);
        return iA0;
    }

    /** q(LX2/c;ILjava/lang/String;ZLjava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;)V */
    public static void q(Object arg1, int arg2, Object arg3, int arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        ((api.X2.UserRulesViewModel) arg1).Z(arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** r(LX2/c;LX2/a;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        ((api.X2.UserRulesViewModel) arg1).userRulesType = arg2;
        return;
    }

    /** A(Ljava/lang/String;Ljava/lang/String;Z)LX2/c$c; */
    public static Object A(Object self, Object oldRule, Object newRule, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "oldRule";
        api.kotlin.jvm.internal.Intrinsics.g(oldRule, o0);
        o0 = "newRule";
        api.kotlin.jvm.internal.Intrinsics.g(newRule, o0);
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$q.$allocate();
        ((api.X2.UserRulesViewModel$q) o1).$init(self, oldRule, newRule, enabled);
        oldRule = api.m3.WorkExecutor$Q.a(o0, o1);
        oldRule = ((api.m3.Future) oldRule).c();
        oldRule = bridge.Runtime.cast(oldRule, api.X2.UserRulesViewModel$c.class);
        return oldRule;
    }

    /** B(Ljava/lang/String;Ljava/lang/String;Z)LX2/c$c; */
    public static Object B(Object self, Object oldRule, Object newRule, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "oldRule";
        api.kotlin.jvm.internal.Intrinsics.g(oldRule, o0);
        o0 = "newRule";
        api.kotlin.jvm.internal.Intrinsics.g(newRule, o0);
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$r.$allocate();
        ((api.X2.UserRulesViewModel$r) o1).$init(self, oldRule, newRule, enabled);
        oldRule = api.m3.WorkExecutor$Q.a(o0, o1);
        oldRule = ((api.m3.Future) oldRule).c();
        oldRule = bridge.Runtime.cast(oldRule, api.X2.UserRulesViewModel$c.class);
        return oldRule;
    }

    /** C(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;)LX2/c$c; */
    public static Object C(Object self, Object old, Object arg2, int enabled, Object allRules, Object disabledRules, Object replaceRules) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 20; continue; }
                case 1:
                    i0 = api.N8.o.y(arg2);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 20; continue;
                case 3:
                    o0 = api.N8.o.k0(arg2);
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 1;
                    if (i0 <= i1) { block = 5; continue; }
                case 4:
                    old = api.X2.UserRulesViewModel$c$a.$allocate();
                    arg2 = api.X2.UserRulesViewModel$c$a$a.MoreThanOne;
                    ((api.X2.UserRulesViewModel$c$a) old).$init(arg2);
                    return old;
                case 5:
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg2, old);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    old = api.X2.UserRulesViewModel$c$b.a;
                    return old;
                case 7:
                    allRules = api.f7.q.b1(allRules);
                    o0 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) arg2).toLowerCase(o0);
                    o1 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(allRules, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o3 = ((api.java.lang.Iterable) allRules).iterator();
                case 8:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o5 = api.java.util.Locale.ROOT;
                    o4 = ((api.java.lang.String) o4).toLowerCase(o5);
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o1);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 8; continue;
                case 10:
                    i0 = ((api.java.util.List) o2).contains(o0);
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    i0 = ((api.X2.UserRulesViewModel) self).M(arg2);
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    old = api.X2.UserRulesViewModel$c$a.$allocate();
                    arg2 = api.X2.UserRulesViewModel$c$a$a.Duplicate;
                    ((api.X2.UserRulesViewModel$c$a) old).$init(arg2);
                    return old;
                case 13:
                    try {
                        i0 = ((api.java.util.List) allRules).indexOf(old);
                        ((api.java.util.List) allRules).remove(i0);
                        ((api.java.util.List) allRules).add(i0, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    block = 16; continue;
                case 15:
                    ((api.java.util.List) allRules).remove(old);
                    ((api.java.util.List) allRules).add(arg2);
                case 16:
                    if (enabled != 0) { block = 19; continue; }
                case 17:
                    disabledRules = api.f7.q.b1(disabledRules);
                    ((api.java.util.List) disabledRules).remove(old);
                    iA1 = ((api.java.util.List) disabledRules).contains(arg2);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    ((api.java.util.List) disabledRules).add(arg2);
                case 19:
                    ((api.kotlin.jvm.functions.Function2) replaceRules).invoke(allRules, disabledRules);
                    old = api.X2.UserRulesViewModel$c$b.a;
                    return old;
                case 20:
                    old = api.X2.UserRulesViewModel$c$a.$allocate();
                    arg2 = api.X2.UserRulesViewModel$c$a$a.Empty;
                    ((api.X2.UserRulesViewModel$c$a) old).$init(arg2);
                    return old;
            }
        }
    }

    /** D()Z */
    public static int D(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$s.$allocate();
        ((api.X2.UserRulesViewModel$s) o1).$init(self);
        o0 = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** E()Z */
    public static int E(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$t.$allocate();
        ((api.X2.UserRulesViewModel$t) o1).$init(self);
        o0 = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** F(LX2/a;Landroid/net/Uri;)LX2/c$e; */
    public static Object F(Object self, Object userRulesType, Object uri) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "userRulesType";
        api.kotlin.jvm.internal.Intrinsics.g(userRulesType, o0);
        o0 = "uri";
        api.kotlin.jvm.internal.Intrinsics.g(uri, o0);
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$u.$allocate();
        ((api.X2.UserRulesViewModel$u) o1).$init(self, userRulesType, uri);
        userRulesType = api.m3.WorkExecutor$Q.a(o0, o1);
        userRulesType = ((api.m3.Future) userRulesType).c();
        userRulesType = bridge.Runtime.cast(userRulesType, api.X2.UserRulesViewModel$e.class);
        return userRulesType;
    }

    /** G(LX2/a;)Ljava/lang/String; */
    public static Object G(Object self, Object userRulesType) throws Throwable {
        Object o0 = null;
        o0 = "userRulesType";
        api.kotlin.jvm.internal.Intrinsics.g(userRulesType, o0);
        o0 = ((api.X2.UserRulesViewModel) self).userRulesImpExAssistant;
        userRulesType = ((api.X2.UserRulesViewModel$f) o0).c(userRulesType);
        return userRulesType;
    }

    /** H()LX2/c$h; */
    public static Object H(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$v.$allocate();
        ((api.X2.UserRulesViewModel$v) o1).$init(self);
        o0 = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.X2.UserRulesViewModel$h.class);
        return o0;
    }

    /** I()LX2/c$h; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$w.$allocate();
        ((api.X2.UserRulesViewModel$w) o1).$init(self);
        o0 = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.X2.UserRulesViewModel$h.class);
        return o0;
    }

    /** J(Ljava/util/List;Ljava/util/List;)LX2/c$h; */
    public static Object J(Object self, Object allRules, Object disabledRules) throws Throwable {
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) allRules).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    allRules = api.X2.UserRulesViewModel$h.NoRules;
                    return allRules;
                case 2:
                    i0 = ((api.java.util.List) disabledRules).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    allRules = api.X2.UserRulesViewModel$h.AllEnabled;
                    return allRules;
                case 4:
                    iA1 = ((api.java.util.List) allRules).size();
                    iA2 = ((api.java.util.List) disabledRules).size();
                    if (iA1 != iA2) { block = 6; continue; }
                case 5:
                    allRules = api.X2.UserRulesViewModel$h.AllDisabled;
                    return allRules;
                case 6:
                    allRules = api.X2.UserRulesViewModel$h.Mixed;
                    return allRules;
            }
        }
    }

    /** K()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X2.UserRulesViewModel) self).configurationLiveData;
        return o0;
    }

    /** L(LX2/a;Landroid/net/Uri;)LX2/c$g; */
    public static Object L(Object self, Object userRulesType, Object uri) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "userRulesType";
        api.kotlin.jvm.internal.Intrinsics.g(userRulesType, o0);
        o0 = "uri";
        api.kotlin.jvm.internal.Intrinsics.g(uri, o0);
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$x.$allocate();
        ((api.X2.UserRulesViewModel$x) o1).$init(self, userRulesType, uri);
        userRulesType = api.m3.WorkExecutor$Q.a(o0, o1);
        userRulesType = ((api.m3.Future) userRulesType).c();
        userRulesType = bridge.Runtime.cast(userRulesType, api.X2.UserRulesViewModel$g.class);
        return userRulesType;
    }

    /** M(Ljava/lang/String;)Z */
    public static int M(Object self, Object rule) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        i0 = 2;
        i1 = 0;
        o1 = null;
        o2 = "!";
        i3 = 0;
        o3 = null;
        iA1 = api.N8.o.K(rule, o2, i3, i0, o1);
        return iA1;
    }

    /** O(LX2/a;)V */
    public static void O(Object self, Object userRulesType) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "userRulesType";
        api.kotlin.jvm.internal.Intrinsics.g(userRulesType, o0);
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$z.$allocate();
        ((api.X2.UserRulesViewModel$z) o1).$init(self, userRulesType);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** P(LX2/a;Lw3/c;)V */
    public static void P(Object self, Object userRulesType, Object privateDnsConflict) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X2.UserRulesViewModel$i.a;
                    iA1 = ((api.java.lang.Enum) userRulesType).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    ((api.X2.UserRulesViewModel) self).R(privateDnsConflict);
                    block = 5; continue;
                case 4:
                    ((api.X2.UserRulesViewModel) self).T();
                case 5:
                    return;
            }
        }
    }

    /** R(Lw3/c;)V */
    public static void R(Object self, Object privateDnsConflict) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o13 = null;
        int i0 = 0, i1 = 0, i2 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (privateDnsConflict != null) { block = 2; continue; }
                case 1:
                    privateDnsConflict = ((api.X2.UserRulesViewModel) self).privateDnsConflictManager;
                    i2 = 0;
                    o2 = null;
                    privateDnsConflict = api.w3.PrivateDnsConflictManager$a.a(privateDnsConflict, i0, i1, o2);
                case 2:
                    i2 = (privateDnsConflict instanceof api.w3.PrivateDnsConflict$c ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i11 = i0;
                    block = 6; continue;
                case 4:
                    iA1 = (privateDnsConflict instanceof api.w3.PrivateDnsConflict$b ? 1 : 0);
                    if (iA1 == 0) { block = 23; continue; }
                case 5:
                    i11 = i1;
                case 6:
                    privateDnsConflict = ((api.X2.UserRulesViewModel) self).outboundProxyManager;
                    o13 = ((api.I0.OutboundProxyManager) privateDnsConflict).h5();
                    if (o13 == null) { block = 11; continue; }
                case 7:
                    privateDnsConflict = ((api.I0.OutboundProxy) o13).getSettings();
                    if (privateDnsConflict == null) { block = 11; continue; }
                case 8:
                    iA1 = ((api.I0.OutboundProxy$a) privateDnsConflict).getFakeDnsEnabled();
                    if (iA1 != i1) { block = 11; continue; }
                case 9:
                    privateDnsConflict = ((api.X2.UserRulesViewModel) self).outboundProxyManager;
                    iA1 = ((api.I0.OutboundProxyManager) privateDnsConflict).f0();
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    i12 = i1;
                    block = 12; continue;
                case 11:
                    i12 = i0;
                case 12:
                    privateDnsConflict = ((api.X2.UserRulesViewModel) self).protectionSettingsManager;
                    privateDnsConflict = ((api.Y0.ProtectionSettingsManager) privateDnsConflict).w3();
                    o2 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (privateDnsConflict != o2) { block = 14; continue; }
                case 13:
                    i10 = i1;
                    block = 15; continue;
                case 14:
                    i10 = i0;
                case 15:
                    privateDnsConflict = ((api.X2.UserRulesViewModel) self).dnsFilteringManager;
                    iA1 = ((api.y.DnsFilteringManager) privateDnsConflict).d2();
                    o2 = ((api.X2.UserRulesViewModel) self).dnsFilteringManager;
                    i8 = ((api.y.DnsFilteringManager) o2).d();
                    o2 = ((api.X2.UserRulesViewModel) self).dnsFilteringManager;
                    i9 = ((api.y.DnsFilteringManager) o2).i3();
                    o2 = ((api.X2.UserRulesViewModel) self).dnsFilteringManager;
                    o5 = ((api.y.DnsFilteringManager) o2).a();
                    o2 = ((api.X2.UserRulesViewModel) self).dnsFilteringManager;
                    o6 = ((api.y.DnsFilteringManager) o2).c();
                    o2 = ((api.X2.UserRulesViewModel) self).links;
                    o7 = ((api.D1.Links) o2).T();
                    if (i12 != 0) { block = 22; continue; }
                case 16:
                    if (i10 != 0) { block = 22; continue; }
                case 17:
                    if (i11 != 0) { block = 22; continue; }
                case 18:
                    if (iA1 == 0) { block = 22; continue; }
                case 19:
                    if (i9 == 0) { block = 22; continue; }
                case 20:
                    if (i8 == 0) { block = 22; continue; }
                case 21:
                    i0 = i1;
                case 22:
                    o4 = api.X4.ViewColorStrategyExtensions.j(i0);
                    o0 = api.X2.UserRulesViewModel$d$a.$allocate();
                    o3 = api.java.lang.Boolean.valueOf(iA1);
                    o2 = o0;
                    ((api.X2.UserRulesViewModel$d$a) o2).$init(o3, o4, o5, o6, o7, i8, i9, i10, i11, i12, o13);
                    privateDnsConflict = ((api.X2.UserRulesViewModel) self).configurationHolder;
                    ((api.C5.OptionalHolder) privateDnsConflict).e(o0);
                    privateDnsConflict = ((api.X2.UserRulesViewModel) self).configurationLiveData;
                    o0 = ((api.X2.UserRulesViewModel) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) privateDnsConflict).postValue(o0);
                    return;
                case 23:
                    privateDnsConflict = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) privateDnsConflict).$init();
                    throw (Throwable) privateDnsConflict;
            }
        }
    }

    /** T()V */
    public static void T(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i6 = 0;
        o0 = ((api.X2.UserRulesViewModel) self).filteringManager;
        i6 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getUserFiltersEnabled();
        o0 = api.X2.UserRulesViewModel$d$b.$allocate();
        o2 = api.X4.ViewColorStrategyExtensions.j(i6);
        o1 = ((api.X2.UserRulesViewModel) self).filteringManager;
        o3 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getAllUserRules();
        o1 = ((api.X2.UserRulesViewModel) self).filteringManager;
        o4 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getDisabledUserRules();
        o1 = ((api.X2.UserRulesViewModel) self).links;
        o5 = ((api.D1.Links) o1).c();
        o1 = o0;
        ((api.X2.UserRulesViewModel$d$b) o1).$init(o2, o3, o4, o5, i6);
        o1 = ((api.X2.UserRulesViewModel) self).configurationHolder;
        ((api.C5.OptionalHolder) o1).e(o0);
        o0 = ((api.X2.UserRulesViewModel) self).configurationLiveData;
        o1 = ((api.X2.UserRulesViewModel) self).configurationHolder;
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }

    /** U(Ljava/lang/String;)I */
    public static int U(Object self, Object rule) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$A.$allocate();
        ((api.X2.UserRulesViewModel$A) o1).$init(self, rule);
        rule = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        rule = bridge.Runtime.cast(rule, api.java.lang.Number.class);
        iA1 = ((api.java.lang.Number) rule).intValue();
        return iA1;
    }

    /** V(Ljava/lang/String;)I */
    public static int V(Object self, Object rule) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$B.$allocate();
        ((api.X2.UserRulesViewModel$B) o1).$init(self, rule);
        rule = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        rule = bridge.Runtime.cast(rule, api.java.lang.Number.class);
        iA1 = ((api.java.lang.Number) rule).intValue();
        return iA1;
    }

    /** W(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)I */
    public static int W(Object self, Object rule, Object allRules, Object removeRule) throws Throwable {
        int iA2 = 0;
        iA2 = ((api.java.util.List) allRules).indexOf(rule);
        ((api.kotlin.jvm.functions.Function1) removeRule).invoke(rule);
        return iA2;
    }

    /** X(ILjava/lang/String;Z)V */
    public static void X(Object self, int idx, Object rule, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$C.$allocate();
        ((api.X2.UserRulesViewModel$C) o1).$init(self, idx, rule, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** Y(ILjava/lang/String;Z)V */
    public static void Y(Object self, int idx, Object rule, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$D.$allocate();
        ((api.X2.UserRulesViewModel$D) o1).$init(self, idx, rule, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** Z(ILjava/lang/String;ZLjava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;)V */
    public static void Z(Object self, int idx, Object rule, int enabled, Object allRules, Object disabledRules, Object replaceRules) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    allRules = api.f7.q.b1(allRules);
                    i0 = -1;
                    if (idx == i0) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.util.List) allRules).size();
                    if (i0 > idx) { block = 3; continue; }
                case 2:
                    idx = ((api.java.util.List) allRules).size();
                case 3:
                    ((api.java.util.List) allRules).add(idx, rule);
                    if (enabled == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    disabledRules = api.f7.q.I0(disabledRules, rule);
                case 6:
                    ((api.kotlin.jvm.functions.Function2) replaceRules).invoke(allRules, disabledRules);
                    return;
            }
        }
    }

    /** a0()V */
    public static void a0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$E.$allocate();
        ((api.X2.UserRulesViewModel$E) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** b0()V */
    public static void b0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$F.$allocate();
        ((api.X2.UserRulesViewModel$F) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** c0(Ljava/lang/String;Z)V */
    public static void c0(Object self, Object rule, int state) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$G.$allocate();
        ((api.X2.UserRulesViewModel$G) o1).$init(state, self, rule);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** d0(Z)V */
    public static void d0(Object self, int state) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$H.$allocate();
        ((api.X2.UserRulesViewModel$H) o1).$init(self, state);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** e0(Ljava/lang/String;Z)V */
    public static void e0(Object self, Object rule, int state) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$I.$allocate();
        ((api.X2.UserRulesViewModel$I) o1).$init(state, self, rule);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** f0(Z)V */
    public static void f0(Object self, int state) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$J.$allocate();
        ((api.X2.UserRulesViewModel$J) o1).$init(self, state);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.M5.ViewModel) self).onCleared();
        o0 = ((api.X2.UserRulesViewModel) self).bus;
        o1 = ((api.X2.UserRulesViewModel) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** s(Ljava/lang/String;)LX2/c$c; */
    public static Object s(Object self, Object rule) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$j.$allocate();
        ((api.X2.UserRulesViewModel$j) o1).$init(self, rule);
        rule = api.m3.WorkExecutor$Q.a(o0, o1);
        rule = ((api.m3.Future) rule).c();
        rule = bridge.Runtime.cast(rule, api.X2.UserRulesViewModel$c.class);
        return rule;
    }

    /** t(Ljava/lang/String;)LX2/c$c; */
    public static Object t(Object self, Object rule) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$k.$allocate();
        ((api.X2.UserRulesViewModel$k) o1).$init(self, rule);
        rule = api.m3.WorkExecutor$Q.a(o0, o1);
        rule = ((api.m3.Future) rule).c();
        rule = bridge.Runtime.cast(rule, api.X2.UserRulesViewModel$c.class);
        return rule;
    }

    /** u(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)LX2/c$c; */
    public static Object u(Object self, Object rule, Object allRules, Object addRule) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (rule == null) { block = 12; continue; }
                case 1:
                    i0 = api.N8.o.y(rule);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    o0 = api.N8.o.k0(rule);
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 1;
                    if (i0 <= i1) { block = 5; continue; }
                case 4:
                    rule = api.X2.UserRulesViewModel$c$a.$allocate();
                    allRules = api.X2.UserRulesViewModel$c$a$a.MoreThanOne;
                    ((api.X2.UserRulesViewModel$c$a) rule).$init(allRules);
                    return rule;
                case 5:
                    o0 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) rule).toLowerCase(o0);
                    o1 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(allRules, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    allRules = ((api.java.lang.Iterable) allRules).iterator();
                case 6:
                    i3 = ((api.java.util.Iterator) allRules).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) allRules).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = api.java.util.Locale.ROOT;
                    o3 = ((api.java.lang.String) o3).toLowerCase(o4);
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o1);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 6; continue;
                case 8:
                    iA2 = ((api.java.util.List) o2).contains(o0);
                    if (iA2 == 0) { block = 11; continue; }
                case 9:
                    iA2 = ((api.X2.UserRulesViewModel) self).M(rule);
                    if (iA2 != 0) { block = 11; continue; }
                case 10:
                    rule = api.X2.UserRulesViewModel$c$a.$allocate();
                    allRules = api.X2.UserRulesViewModel$c$a$a.Duplicate;
                    ((api.X2.UserRulesViewModel$c$a) rule).$init(allRules);
                    return rule;
                case 11:
                    ((api.kotlin.jvm.functions.Function1) addRule).invoke(rule);
                    rule = api.X2.UserRulesViewModel$c$b.a;
                    return rule;
                case 12:
                    rule = api.X2.UserRulesViewModel$c$a.$allocate();
                    allRules = api.X2.UserRulesViewModel$c$a$a.Empty;
                    ((api.X2.UserRulesViewModel$c$a) rule).$init(allRules);
                    return rule;
            }
        }
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$l.$allocate();
        ((api.X2.UserRulesViewModel$l) o1).$init(self);
        o0 = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** w()Z */
    public static int w(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$m.$allocate();
        ((api.X2.UserRulesViewModel$m) o1).$init(self);
        o0 = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** x()Z */
    public static int x(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$n.$allocate();
        ((api.X2.UserRulesViewModel$n) o1).$init(self);
        o0 = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** y()Z */
    public static int y(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$o.$allocate();
        ((api.X2.UserRulesViewModel$o) o1).$init(self);
        o0 = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** z()V */
    public static void z(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X2.UserRulesViewModel) self).singleThread;
        o1 = api.X2.UserRulesViewModel$p.$allocate();
        ((api.X2.UserRulesViewModel$p) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }
}
