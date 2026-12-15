package lowered.C0;

/** OutboundProxyManagerImpl.kt (C0.e) */
public final class OutboundProxyManagerImpl {
    /** LC0/e$e; */
    public static Object o;
    /** LF2/n; */
    public static Object p;
    /** Landroid/content/Context; */
    public Object context;
    /** Lt1/J; */
    public Object storage;
    /** Lk/b; */
    public Object automationManager;
    /** Lh/d; */
    public Object appsProvider;
    /** LB4/f; */
    public Object localization;
    /** Lp2/e; */
    public Object bus;
    /** Ln1/l; */
    public Object socketProtectorHolder;
    /** LC0/b; */
    public Object orbotSupporter;
    /** Lp2/K; */
    public Object singleThreadForPermissions;
    /** LC0/e$f; */
    public Object outboundProxyAutomatableModuleAssistant;
    /** Lm6/g; */
    public Object assistant;
    /** Lm2/a; */
    public Object rulesBox;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.C0.OutboundProxyManagerImpl$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.C0.OutboundProxyManagerImpl$e) o0).$init(o1);
        api.C0.OutboundProxyManagerImpl.o = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.C0.OutboundProxyManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.C0.OutboundProxyManagerImpl.p = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lt1/J;Lk/b;Lh/d;LB4/f;Lp2/e;Ln1/l;Lp2/M;)V */
    public static void initialize(Object self, Object context, Object storage, Object automationManager, Object appsProvider, Object localization, Object bus, Object socketProtectorHolder, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.f(storage, o0);
        o0 = "automationManager";
        api.kotlin.jvm.internal.Intrinsics.f(automationManager, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.f(appsProvider, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.f(localization, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        o0 = "socketProtectorHolder";
        api.kotlin.jvm.internal.Intrinsics.f(socketProtectorHolder, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.C0.OutboundProxyManagerImpl) self).context = context;
        ((api.C0.OutboundProxyManagerImpl) self).storage = storage;
        ((api.C0.OutboundProxyManagerImpl) self).automationManager = automationManager;
        ((api.C0.OutboundProxyManagerImpl) self).appsProvider = appsProvider;
        ((api.C0.OutboundProxyManagerImpl) self).localization = localization;
        ((api.C0.OutboundProxyManagerImpl) self).bus = bus;
        ((api.C0.OutboundProxyManagerImpl) self).socketProtectorHolder = socketProtectorHolder;
        storage = "outbound-proxy-manager-permissions";
        storage = ((api.p2.Threading) threading).b(storage);
        ((api.C0.OutboundProxyManagerImpl) self).singleThreadForPermissions = storage;
        automationManager = api.C0.OutboundProxyManagerImpl$f.$allocate();
        ((api.C0.OutboundProxyManagerImpl$f) automationManager).$init(self);
        ((api.C0.OutboundProxyManagerImpl) self).outboundProxyAutomatableModuleAssistant = automationManager;
        appsProvider = api.C0.OutboundProxyManagerImpl$g.e;
        appsProvider = api.m6.h.a(appsProvider);
        ((api.C0.OutboundProxyManagerImpl) self).assistant = appsProvider;
        appsProvider = api.m2.CacheBox.$allocate();
        o1 = api.m2.CacheExpire$b.b;
        o4 = api.C0.OutboundProxyManagerImpl$k.$allocate();
        ((api.C0.OutboundProxyManagerImpl$k) o4).$init(self);
        i5 = 6;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = appsProvider;
        ((api.m2.CacheBox) o0).$init(o1, i2, i3, o4, i5, o6);
        ((api.C0.OutboundProxyManagerImpl) self).rulesBox = appsProvider;
        appsProvider = api.C0.OutboundProxyManagerImpl$a.e;
        ((api.p2.WorkExecutor$O) storage).a(appsProvider);
        appsProvider = api.C0.OrbotSupporter.$allocate();
        ((api.C0.OrbotSupporter) appsProvider).$init(context, bus);
        ((api.C0.OutboundProxyManagerImpl) self).orbotSupporter = appsProvider;
        ((api.C0.OutboundProxyManagerImpl$f) automationManager).b();
        o5 = api.C0.OutboundProxyManagerImpl$b.$allocate();
        ((api.C0.OutboundProxyManagerImpl$b) o5).$init(self);
        context = api.h.AppsProvider$e.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(context);
        i4 = 1;
        o0 = bus;
        ((api.p2.Bus) o0).c(o1, i2, i3, i4, o5);
        context = api.C0.OutboundProxyManagerImpl$c.e;
        ((api.p2.WorkExecutor$O) storage).a(context);
        return;
    }

    /** O0(LC0/e;Ljava/lang/String;)Z */
    public static int O0(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.C0.OutboundProxyManagerImpl) arg1).d2(arg2);
        return iA0;
    }

    /** R1(LC0/e;)Lh/d; */
    public static Object R1(Object arg1) throws Throwable {
        arg1 = ((api.C0.OutboundProxyManagerImpl) arg1).appsProvider;
        return arg1;
    }

    /** S1(LC0/e;)Lk/b; */
    public static Object S1(Object arg1) throws Throwable {
        arg1 = ((api.C0.OutboundProxyManagerImpl) arg1).automationManager;
        return arg1;
    }

    /** T1(LC0/e;)Lp2/e; */
    public static Object T1(Object arg1) throws Throwable {
        arg1 = ((api.C0.OutboundProxyManagerImpl) arg1).bus;
        return arg1;
    }

    /** U1(LC0/e;)Landroid/content/Context; */
    public static Object U1(Object arg1) throws Throwable {
        arg1 = ((api.C0.OutboundProxyManagerImpl) arg1).context;
        return arg1;
    }

    /** V1()LF2/n; */
    public static Object V1() throws Throwable {
        Object o0 = null;
        o0 = api.C0.OutboundProxyManagerImpl.p;
        return o0;
    }

    /** W1(LC0/e;)Lm2/a; */
    public static Object W1(Object arg1) throws Throwable {
        arg1 = ((api.C0.OutboundProxyManagerImpl) arg1).rulesBox;
        return arg1;
    }

    /** X1(LC0/e;)Lt1/J; */
    public static Object X1(Object arg1) throws Throwable {
        arg1 = ((api.C0.OutboundProxyManagerImpl) arg1).storage;
        return arg1;
    }

    /** Y1(LC0/e;Lh/d$e;)V */
    public static void Y1(Object arg1, Object arg2) throws Throwable {
        ((api.C0.OutboundProxyManagerImpl) arg1).p2(arg2);
        return;
    }

    /** Z1(LC0/e;Ljava/lang/String;)Z */
    public static int Z1(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.C0.OutboundProxyManagerImpl) arg1).r2(arg2);
        return iA0;
    }

    /** a2(LC0/e;Lkotlin/jvm/functions/Function1;)V */
    public static void a2(Object arg1, Object arg2) throws Throwable {
        ((api.C0.OutboundProxyManagerImpl) arg1).z2(arg2);
        return;
    }

    /** c2(Z)Z */
    public static int c2(Object self, int enable) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.C0.OutboundProxyManagerImpl) self).getOutboundProxyEnabled();
                    if (enable != i0) { block = 2; continue; }
                case 1:
                    enable = 0;
                    oA1 = null;
                    return enable;
                case 2:
                    ((api.C0.OutboundProxyManagerImpl) self).setOutboundProxyEnabled(enable);
                    enable = 1;
                    return enable;
            }
        }
    }

    /** p2(Lh/d$e;)V */
    public static void p2(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.C0.OutboundProxyManagerImpl) self).singleThreadForPermissions;
        o1 = api.C0.OutboundProxyManagerImpl$h.$allocate();
        ((api.C0.OutboundProxyManagerImpl$h) o1).$init(self, event);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** z0(LC0/e;Z)Z */
    public static int z0(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.C0.OutboundProxyManagerImpl) arg1).c2(arg2);
        return iA0;
    }

    /** E0()LC0/c; */
    public static Object getSelectedProxy(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.OutboundProxyManagerImpl) self).getSelectedProxyId();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o0 = ((api.C0.OutboundProxyManagerImpl) self).m2(i0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** J1()V */
    public static void J1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C0.OutboundProxyManagerImpl) self).orbotSupporter;
        ((api.C0.OrbotSupporter) o0).d();
        return;
    }

    /** P1()Ljava/lang/Object; */
    public static Object P1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C0.OutboundProxyManagerImpl) self).e2();
        return o0;
    }

    /** b(Z)LC0/d$b; */
    public static Object b(Object self, int integrationEnabled) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.OutboundProxyManagerImpl) self).getSelectedProxy();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o2 = api.C0.OutboundProxyManager$b$a.$allocate();
                    ((api.C0.OutboundProxyManager$b$a) o2).$init(o0);
                    i0 = ((api.C0.OutboundProxyManagerImpl) self).getOutboundProxyEnabled();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    if (integrationEnabled != 0) { block = 4; continue; }
                case 3:
                    o1 = o2;
                case 4:
                    oA1 = ((api.C0.OutboundProxyManagerImpl) self).getOutboundProxyPermissions();
                    o0 = api.C0.OutboundProxyManager$b.$allocate();
                    ((api.C0.OutboundProxyManager$b) o0).$init(o1, oA1);
                    return o0;
            }
        }
    }

    /** b2(LC0/c;Z)Ljava/util/List; */
    public static Object b2(Object self, Object outboundProxy, int select) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.OutboundProxyManagerImpl) self).getProxies();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 14; continue;
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    o0 = o1;
                    block = 14; continue;
                case 4:
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.C0.OutboundProxy.class);
                    o3 = ((api.C0.OutboundProxy) o3).getId();
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    block = 7; continue;
                case 6:
                    i3 = i2;
                case 7:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.C0.OutboundProxy.class);
                    o5 = ((api.C0.OutboundProxy) o5).getId();
                    if (o5 == null) { block = 9; continue; }
                case 8:
                    i5 = ((api.java.lang.Integer) o5).intValue();
                    block = 10; continue;
                case 9:
                    i5 = i2;
                case 10:
                    if (i3 >= i5) { block = 12; continue; }
                case 11:
                    o1 = o4;
                    i3 = i5;
                case 12:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 != 0) { block = 7; continue; }
                case 13:
                    block = 3; continue;
                case 14:
                    o0 = bridge.Runtime.cast(o0, api.C0.OutboundProxy.class);
                    if (o0 == null) { block = 17; continue; }
                case 15:
                    o0 = ((api.C0.OutboundProxy) o0).getId();
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    i2 = ((api.java.lang.Integer) o0).intValue();
                case 17:
                    i2 = i2 + 1;
                    o0 = api.java.lang.Integer.valueOf(i2);
                    ((api.C0.OutboundProxy) outboundProxy).setId(o0);
                    if (select != 0) { block = 19; continue; }
                case 18:
                    oA2 = ((api.C0.OutboundProxyManagerImpl) self).getSelectedProxyId();
                    if (oA2 != null) { block = 20; continue; }
                case 19:
                    oA2 = ((api.C0.OutboundProxy) outboundProxy).getId();
                    ((api.C0.OutboundProxyManagerImpl) self).setSelectedProxyId(oA2);
                case 20:
                    oA2 = ((api.C0.OutboundProxyManagerImpl) self).getProxies();
                    outboundProxy = api.n6.q.I0(oA2, outboundProxy);
                    return outboundProxy;
            }
        }
    }

    /** d2(Ljava/lang/String;)Z */
    public static int d2(Object self, Object extra) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o3 = ((api.C0.OutboundProxyManagerImpl) self).n2(extra);
                    o0 = ((api.C0.OutboundProxyManagerImpl) self).g2(o3);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.C0.OutboundProxy) o0).getId();
                    if (o0 != null) { block = 5; continue; }
                case 2:
                    extra = ((api.C0.OutboundProxyManagerImpl) self).f2(extra);
                    if (extra == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.C0.OutboundProxy) extra).getId();
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    iA1 = 1;
                    if (o0 != null) { block = 9; continue; }
                case 6:
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    iA1 = 0;
                    extra = null;
                    return iA1;
                case 8:
                    o7 = api.C0.OutboundProxy.$allocate();
                    o2 = ((api.C0.OutboundProxy$a) o3).getProxyHost();
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i1 = 0;
                    o1 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = o7;
                    ((api.C0.OutboundProxy) o0).$init(o1, o2, o3, i4, i5, o6);
                    ((api.C0.OutboundProxyManagerImpl) self).u2(o7, iA1);
                    return iA1;
                case 9:
                    ((api.C0.OutboundProxyManagerImpl) self).setSelectedProxyId(o0);
                    return iA1;
            }
        }
    }

    /** e2()LX/a; */
    public static Object e2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        o6 = api.X.OutboundProxySettingsImpExData.$allocate();
        i0 = ((api.C0.OutboundProxyManagerImpl) self).getOutboundProxyEnabled();
        o1 = api.java.lang.Boolean.valueOf(i0);
        o2 = ((api.C0.OutboundProxyManagerImpl) self).getProxies();
        o3 = ((api.C0.OutboundProxyManagerImpl) self).getSelectedProxyId();
        i0 = ((api.C0.OutboundProxyManagerImpl) self).getAllowToFilterDnsRequests();
        o4 = api.java.lang.Boolean.valueOf(i0);
        o5 = ((api.C0.OutboundProxyManagerImpl) self).q2();
        o0 = o6;
        ((api.X.OutboundProxySettingsImpExData) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** f2(Ljava/lang/String;)LC0/c; */
    public static Object f2(Object self, Object name) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.OutboundProxyManagerImpl) self).getProxies();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.C0.OutboundProxy.class);
                    o2 = ((api.C0.OutboundProxy) o2).getName();
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, name);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.C0.OutboundProxy.class);
                    return o1;
            }
        }
    }

    /** g2(LC0/c$a;)LC0/c; */
    public static Object g2(Object self, Object proxySettings) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.OutboundProxyManagerImpl) self).getProxies();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.C0.OutboundProxy.class);
                    o2 = ((api.C0.OutboundProxy) o2).getSettings();
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, proxySettings);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.C0.OutboundProxy.class);
                    return o1;
            }
        }
    }

    /** h2()Z */
    public static int getAllowToFilterDnsRequests(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.OutboundProxyManagerImpl) self).storage;
                    o0 = ((api.t1.OutboundProxySettingsStorage) o0).a();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.C0.OutboundProxyManagerImpl) self).getAssistant();
                    i0 = ((api.C0.OutboundProxyManagerImpl$d) o0).getDefaultAllowToFilterDnsRequests();
                case 3:
                    return i0;
            }
        }
    }

    /** i2()LC0/e$d; */
    public static Object getAssistant(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C0.OutboundProxyManagerImpl) self).assistant;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.C0.OutboundProxyManagerImpl$d.class);
        return o0;
    }

    /** j2()Ljava/util/Map; */
    public static Object getOutboundProxyPermissions(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.C0.OutboundProxyManagerImpl) self).singleThreadForPermissions;
        o1 = api.C0.OutboundProxyManagerImpl$i.$allocate();
        ((api.C0.OutboundProxyManagerImpl$i) o1).$init(self);
        o0 = api.p2.WorkExecutor$P.a(o0, o1);
        o0 = ((api.p2.Future) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }

    /** k2()Ljava/util/List; */
    public static Object getOutboundProxyPermissionsList(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.OutboundProxyManagerImpl) self).storage;
                    o0 = ((api.t1.OutboundProxySettingsStorage) o0).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.n6.q.m();
                case 2:
                    return o0;
            }
        }
    }

    /** l2()Ljava/util/List; */
    public static Object getProxies(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.OutboundProxyManagerImpl) self).storage;
                    o0 = ((api.t1.OutboundProxySettingsStorage) o0).g();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.C0.OutboundProxyManagerImpl) self).getAssistant();
                    o0 = ((api.C0.OutboundProxyManagerImpl$d) o0).getDefaultProxies();
                case 2:
                    return o0;
            }
        }
    }

    /** m2(I)LC0/c; */
    public static Object m2(Object self, int id) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.OutboundProxyManagerImpl) self).getProxies();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.C0.OutboundProxy.class);
                    o2 = ((api.C0.OutboundProxy) o2).getId();
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    if (i2 != id) { block = 1; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    o1 = bridge.Runtime.cast(o1, api.C0.OutboundProxy.class);
                    return o1;
            }
        }
    }

    /** n2(Ljava/lang/String;)LC0/c$a; */
    public static Object n2(Object self, Object extra) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o13 = null;
        int i0 = 0, i1 = 0, i4 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "?";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(extra);
                    extra = ((api.java.lang.StringBuilder) o0).$toString();
                    extra = api.android.net.Uri.parse(extra);
                    o0 = "type";
                    o0 = ((api.android.net.Uri) extra).getQueryParameter(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 26; continue; }
                case 1:
                    o5 = ((api.C0.OutboundProxyManagerImpl) self).y2(o0);
                    if (o5 != null) { block = 3; continue; }
                case 2:
                    block = 26; continue;
                case 3:
                    o0 = "host";
                    o3 = ((api.android.net.Uri) extra).getQueryParameter(o0);
                    if (o3 != null) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    o0 = "port";
                    o0 = ((api.android.net.Uri) extra).getQueryParameter(o0);
                    if (o0 == null) { block = 26; continue; }
                case 6:
                    o0 = api.V7.o.m(o0);
                    if (o0 == null) { block = 26; continue; }
                case 7:
                    i4 = ((api.java.lang.Integer) o0).intValue();
                    o0 = "username";
                    o0 = ((api.android.net.Uri) extra).getQueryParameter(o0);
                    o1 = "";
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    o6 = o1;
                    block = 10; continue;
                case 9:
                    o6 = o0;
                case 10:
                    o0 = "password";
                    o0 = ((api.android.net.Uri) extra).getQueryParameter(o0);
                    if (o0 != null) { block = 12; continue; }
                case 11:
                    o7 = o1;
                    block = 13; continue;
                case 12:
                    o7 = o0;
                case 13:
                    o0 = "udp";
                    o0 = ((api.android.net.Uri) extra).getQueryParameter(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 16; continue; }
                case 14:
                    o0 = api.V7.o.b1(o0);
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i10 = i0;
                    block = 17; continue;
                case 16:
                    i10 = i1;
                case 17:
                    o0 = "trust";
                    o0 = ((api.android.net.Uri) extra).getQueryParameter(o0);
                    if (o0 == null) { block = 20; continue; }
                case 18:
                    o0 = api.V7.o.b1(o0);
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i9 = i0;
                    block = 21; continue;
                case 20:
                    i9 = i1;
                case 21:
                    o0 = "fakeDnsEnabled";
                    extra = ((api.android.net.Uri) extra).getQueryParameter(o0);
                    if (extra == null) { block = 24; continue; }
                case 22:
                    extra = api.V7.o.b1(extra);
                    if (extra == null) { block = 24; continue; }
                case 23:
                    iA1 = ((api.java.lang.Boolean) extra).booleanValue();
                    i11 = iA1;
                    block = 25; continue;
                case 24:
                    i11 = i1;
                case 25:
                    extra = api.C0.OutboundProxy$a.$allocate();
                    i12 = 32;
                    i13 = 0;
                    o13 = null;
                    i8 = 0;
                    o8 = null;
                    o2 = extra;
                    ((api.C0.OutboundProxy$a) o2).$init(o3, i4, o5, o6, o7, i8, i9, i10, i11, i12, o13);
                    return extra;
                case 26:
                    return o1;
            }
        }
    }

    /** o2()Ljava/lang/Integer; */
    public static Object getSelectedProxyId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C0.OutboundProxyManagerImpl) self).storage;
        o0 = ((api.t1.OutboundProxySettingsStorage) o0).h();
        return o0;
    }

    /** q2()Ljava/util/List; */
    public static Object q2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.C0.OutboundProxyManagerImpl) self).singleThreadForPermissions;
        o1 = api.C0.OutboundProxyManagerImpl$j.$allocate();
        ((api.C0.OutboundProxyManagerImpl$j) o1).$init(self);
        o0 = api.p2.WorkExecutor$P.a(o0, o1);
        o0 = ((api.p2.Future) o0).c();
        o0 = bridge.Runtime.cast(o0, api.y4.OptionalHolder.class);
        o0 = ((api.y4.OptionalHolder) o0).a();
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** r2(Ljava/lang/String;)Z */
    public static int r2(Object self, Object extra) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.OutboundProxyManagerImpl) self).n2(extra);
                    o0 = ((api.C0.OutboundProxyManagerImpl) self).g2(o0);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.C0.OutboundProxy) o0).getId();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    iA1 = ((api.java.lang.Integer) o0).intValue();
                    block = 8; continue;
                case 3:
                    extra = ((api.C0.OutboundProxyManagerImpl) self).f2(extra);
                    if (extra == null) { block = 5; continue; }
                case 4:
                    extra = ((api.C0.OutboundProxy) extra).getId();
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    extra = null;
                case 6:
                    if (extra == null) { block = 9; continue; }
                case 7:
                    iA1 = ((api.java.lang.Integer) extra).intValue();
                case 8:
                    ((api.C0.OutboundProxyManagerImpl) self).s2(iA1);
                    iA1 = 1;
                    return iA1;
                case 9:
                    iA1 = 0;
                    extra = null;
                    return iA1;
            }
        }
    }

    /** s()Z */
    public static int getOutboundProxyEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.OutboundProxyManagerImpl) self).storage;
                    o0 = ((api.t1.OutboundProxySettingsStorage) o0).s();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.C0.OutboundProxyManagerImpl) self).getAssistant();
                    i0 = ((api.C0.OutboundProxyManagerImpl$d) o0).getDefaultOutboundProxyEnabled();
                case 3:
                    return i0;
            }
        }
    }

    /** s1(Z)V */
    public static void setOutboundProxyEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.C0.OutboundProxyManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.t1.OutboundProxySettingsStorage) o0).e(oA1);
        return;
    }

    /** s2(I)I */
    public static int s2(Object self, int id) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.OutboundProxyManagerImpl) self).m2(id);
                    i1 = -1;
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    o2 = ((api.C0.OutboundProxyManagerImpl) self).getSelectedProxyId();
                    if (o2 != null) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    if (i2 != id) { block = 5; continue; }
                case 4:
                    i2 = 0;
                    o2 = null;
                    ((api.C0.OutboundProxyManagerImpl) self).setSelectedProxyId(o2);
                case 5:
                    o2 = ((api.C0.OutboundProxyManagerImpl) self).getProxies();
                    o2 = ((api.java.util.List) o2).iterator();
                    i3 = 0;
                    o3 = null;
                case 6:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 12; continue; }
                case 7:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.C0.OutboundProxy.class);
                    o4 = ((api.C0.OutboundProxy) o4).getId();
                    if (o4 != null) { block = 9; continue; }
                case 8:
                    block = 11; continue;
                case 9:
                    i4 = ((api.java.lang.Integer) o4).intValue();
                    if (i4 != id) { block = 11; continue; }
                case 10:
                    i1 = i3;
                    block = 12; continue;
                case 11:
                    i3 = i3 + 1;
                    block = 6; continue;
                case 12:
                    oA1 = ((api.C0.OutboundProxyManagerImpl) self).getProxies();
                    oA1 = api.n6.q.E0(oA1, o0);
                    ((api.C0.OutboundProxyManagerImpl) self).setProxies(oA1);
                case 13:
                    return i1;
            }
        }
    }

    /** t2(LC0/c;)Ljava/util/List; */
    public static Object t2(Object self, Object outboundProxy) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.OutboundProxyManagerImpl) self).getProxies();
                    o0 = api.n6.q.b1(o0);
                    o1 = ((api.java.util.List) o0).iterator();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.C0.OutboundProxy.class);
                    o3 = ((api.C0.OutboundProxy) o3).getId();
                    o4 = ((api.C0.OutboundProxy) outboundProxy).getId();
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o3, o4);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    i2 = -1;
                case 6:
                    o1 = api.java.lang.Integer.valueOf(i2);
                    i2 = ((api.java.lang.Number) o1).intValue();
                    i3 = 0;
                    o3 = null;
                    if (i2 < 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o1 = o3;
                case 9:
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    ((api.java.util.List) o0).set(i1, outboundProxy);
                    return o0;
                case 11:
                    return o3;
            }
        }
    }

    /** u2(LC0/c;Z)V */
    public static void u2(Object self, Object outboundProxy, int select) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "outboundProxy";
                    api.kotlin.jvm.internal.Intrinsics.f(outboundProxy, o0);
                    o0 = ((api.C0.OutboundProxyManagerImpl) self).t2(outboundProxy);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.C0.OutboundProxyManagerImpl) self).b2(outboundProxy, select);
                case 2:
                    ((api.C0.OutboundProxyManagerImpl) self).setProxies(o0);
                    return;
            }
        }
    }

    /** v2(Ljava/util/List;)V */
    public static void setOutboundProxyPermissionsList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.C0.OutboundProxyManagerImpl) self).storage;
        ((api.t1.OutboundProxySettingsStorage) o0).d(arg1);
        return;
    }

    /** w2(Ljava/util/List;)V */
    public static void setProxies(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.C0.OutboundProxyManagerImpl) self).storage;
        ((api.t1.OutboundProxySettingsStorage) o0).c(arg1);
        return;
    }

    /** x2(Ljava/lang/Integer;)V */
    public static void setSelectedProxyId(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.C0.OutboundProxyManagerImpl) self).storage;
        ((api.t1.OutboundProxySettingsStorage) o0).f(arg1);
        return;
    }

    /** y2(Ljava/lang/String;)Lcom/adguard/corelibs/network/OutboundProxyMode; */
    public static Object y2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.OutboundProxyManagerImpl) self).localization;
                    o0 = ((api.B4.Localization) o0).a();
                    o0 = ((api.B4.LocaleInfo) o0).b();
                    o0 = ((api.B4.Locale) o0).a();
                    arg1 = ((api.java.lang.String) arg1).toLowerCase(o0);
                    o0 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    switch (i0) {
                        case -897048347: block = 11; continue;
                        case -897048346: block = 8; continue;
                        case 3213448: block = 5; continue;
                        case 99617003: block = 2; continue;
                    }
                case 1:
                    block = 12; continue;
                case 2:
                    o0 = "https";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 12; continue;
                case 4:
                    arg1 = api.com.adguard.corelibs.network.OutboundProxyMode.HTTPS_CONNECT;
                    block = 14; continue;
                case 5:
                    o0 = "http";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    arg1 = api.com.adguard.corelibs.network.OutboundProxyMode.HTTP_CONNECT;
                    block = 14; continue;
                case 8:
                    o0 = "socks5";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    arg1 = api.com.adguard.corelibs.network.OutboundProxyMode.SOCKS5;
                    block = 14; continue;
                case 11:
                    o0 = "socks4";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    iA1 = 0;
                    arg1 = null;
                    block = 14; continue;
                case 13:
                    arg1 = api.com.adguard.corelibs.network.OutboundProxyMode.SOCKS4;
                case 14:
                    return arg1;
            }
        }
    }

    /** z2(Lkotlin/jvm/functions/Function1;)V */
    public static void z2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.C0.OutboundProxyManagerImpl) self).getOutboundProxyPermissionsList();
        o0 = api.n6.q.b1(o0);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        ((api.C0.OutboundProxyManagerImpl) self).setOutboundProxyPermissionsList(o0);
        return;
    }
}
