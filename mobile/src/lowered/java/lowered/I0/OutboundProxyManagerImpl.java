package lowered.I0;

/** OutboundProxyManagerImpl.kt (I0.f) */
public final class OutboundProxyManagerImpl {
    /** LI0/f$e; */
    public static Object o;
    /** LC3/n; */
    public static Object p;
    /** Landroid/content/Context; */
    public Object context;
    /** LE1/J; */
    public Object storage;
    /** Lm/b; */
    public Object automationManager;
    /** Lh/d; */
    public Object appsProvider;
    /** LF5/f; */
    public Object localization;
    /** Lm3/e; */
    public Object bus;
    /** Ly1/l; */
    public Object socketProtectorHolder;
    /** LI0/b; */
    public Object orbotSupporter;
    /** Lm3/L; */
    public Object singleThreadForPermissions;
    /** LI0/f$f; */
    public Object outboundProxyAutomatableModuleAssistant;
    /** Le7/g; */
    public Object assistant;
    /** Lj3/a; */
    public Object rulesBox;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I0.OutboundProxyManagerImpl$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I0.OutboundProxyManagerImpl$e) o0).$init(o1);
        api.I0.OutboundProxyManagerImpl.o = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.I0.OutboundProxyManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.I0.OutboundProxyManagerImpl.p = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LE1/J;Lm/b;Lh/d;LF5/f;Lm3/e;Ly1/l;Lm3/N;)V */
    public static void initialize(Object self, Object context, Object storage, Object automationManager, Object appsProvider, Object localization, Object bus, Object socketProtectorHolder, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.g(storage, o0);
        o0 = "automationManager";
        api.kotlin.jvm.internal.Intrinsics.g(automationManager, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(appsProvider, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.g(localization, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "socketProtectorHolder";
        api.kotlin.jvm.internal.Intrinsics.g(socketProtectorHolder, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I0.OutboundProxyManagerImpl) self).context = context;
        ((api.I0.OutboundProxyManagerImpl) self).storage = storage;
        ((api.I0.OutboundProxyManagerImpl) self).automationManager = automationManager;
        ((api.I0.OutboundProxyManagerImpl) self).appsProvider = appsProvider;
        ((api.I0.OutboundProxyManagerImpl) self).localization = localization;
        ((api.I0.OutboundProxyManagerImpl) self).bus = bus;
        ((api.I0.OutboundProxyManagerImpl) self).socketProtectorHolder = socketProtectorHolder;
        storage = "outbound-proxy-manager-permissions";
        storage = ((api.m3.Threading) threading).b(storage);
        ((api.I0.OutboundProxyManagerImpl) self).singleThreadForPermissions = storage;
        automationManager = api.I0.OutboundProxyManagerImpl$f.$allocate();
        ((api.I0.OutboundProxyManagerImpl$f) automationManager).$init(self);
        ((api.I0.OutboundProxyManagerImpl) self).outboundProxyAutomatableModuleAssistant = automationManager;
        appsProvider = api.I0.OutboundProxyManagerImpl$h.e;
        appsProvider = api.e7.h.b(appsProvider);
        ((api.I0.OutboundProxyManagerImpl) self).assistant = appsProvider;
        appsProvider = api.j3.CacheBox.$allocate();
        o1 = api.j3.CacheExpire$b.b;
        o4 = api.I0.OutboundProxyManagerImpl$o.$allocate();
        ((api.I0.OutboundProxyManagerImpl$o) o4).$init(self);
        i5 = 6;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = appsProvider;
        ((api.j3.CacheBox) o0).$init(o1, i2, i3, o4, i5, o6);
        ((api.I0.OutboundProxyManagerImpl) self).rulesBox = appsProvider;
        appsProvider = api.I0.OutboundProxyManagerImpl$a.e;
        ((api.m3.WorkExecutor$P) storage).d(appsProvider);
        appsProvider = api.I0.OrbotSupporter.$allocate();
        ((api.I0.OrbotSupporter) appsProvider).$init(context, bus);
        ((api.I0.OutboundProxyManagerImpl) self).orbotSupporter = appsProvider;
        ((api.I0.OutboundProxyManagerImpl$f) automationManager).b();
        o5 = api.I0.OutboundProxyManagerImpl$b.$allocate();
        ((api.I0.OutboundProxyManagerImpl$b) o5).$init(self);
        context = api.h.AppsProvider$e.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(context);
        i4 = 1;
        o0 = bus;
        ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        context = api.I0.OutboundProxyManagerImpl$c.e;
        ((api.m3.WorkExecutor$P) storage).d(context);
        return;
    }

    /** A5(LI0/f;)LE1/J; */
    public static Object A5(Object arg1) throws Throwable {
        arg1 = ((api.I0.OutboundProxyManagerImpl) arg1).storage;
        return arg1;
    }

    /** D(LI0/f;Z)Z */
    public static int D(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I0.OutboundProxyManagerImpl) arg1).fa(arg2);
        return iA0;
    }

    /** Fb(Lh/d$e;)V */
    public static void Fb(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I0.OutboundProxyManagerImpl) self).singleThreadForPermissions;
        o1 = api.I0.OutboundProxyManagerImpl$j.$allocate();
        ((api.I0.OutboundProxyManagerImpl$j) o1).$init(self, event);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** K1(LI0/f;)Lm/b; */
    public static Object K1(Object arg1) throws Throwable {
        arg1 = ((api.I0.OutboundProxyManagerImpl) arg1).automationManager;
        return arg1;
    }

    /** Mb(LI0/f;I)Z */
    public static int Mb(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        iA0 = ((api.I0.OutboundProxyManagerImpl) arg1).Gb(arg2);
        return iA0;
    }

    /** N6(LI0/f;Ljava/lang/String;)Z */
    public static int N6(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I0.OutboundProxyManagerImpl) arg1).Ib(arg2);
        return iA0;
    }

    /** O2()LC3/n; */
    public static Object O2() throws Throwable {
        Object o0 = null;
        o0 = api.I0.OutboundProxyManagerImpl.p;
        return o0;
    }

    /** R0(LI0/f;Ljava/lang/String;)Z */
    public static int R0(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I0.OutboundProxyManagerImpl) arg1).wb(arg2);
        return iA0;
    }

    /** S2(LI0/f;)Lj3/a; */
    public static Object S2(Object arg1) throws Throwable {
        arg1 = ((api.I0.OutboundProxyManagerImpl) arg1).rulesBox;
        return arg1;
    }

    /** U0(LI0/f;)Lh/d; */
    public static Object U0(Object arg1) throws Throwable {
        arg1 = ((api.I0.OutboundProxyManagerImpl) arg1).appsProvider;
        return arg1;
    }

    /** c2(LI0/f;)Lm3/e; */
    public static Object c2(Object arg1) throws Throwable {
        arg1 = ((api.I0.OutboundProxyManagerImpl) arg1).bus;
        return arg1;
    }

    /** e2(LI0/f;)Landroid/content/Context; */
    public static Object e2(Object arg1) throws Throwable {
        arg1 = ((api.I0.OutboundProxyManagerImpl) arg1).context;
        return arg1;
    }

    /** fa(Z)Z */
    public static int fa(Object self, int enable) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.I0.OutboundProxyManagerImpl) self).getOutboundProxyEnabled();
                    if (enable != i0) { block = 2; continue; }
                case 1:
                    enable = 0;
                    oA1 = null;
                    return enable;
                case 2:
                    ((api.I0.OutboundProxyManagerImpl) self).setOutboundProxyEnabled(enable);
                    enable = 1;
                    return enable;
            }
        }
    }

    /** o7(LI0/f;Lkotlin/jvm/functions/Function1;)V */
    public static void o7(Object arg1, Object arg2) throws Throwable {
        ((api.I0.OutboundProxyManagerImpl) arg1).Ob(arg2);
        return;
    }

    /** s6(LI0/f;Lh/d$e;)V */
    public static void s6(Object arg1, Object arg2) throws Throwable {
        ((api.I0.OutboundProxyManagerImpl) arg1).Fb(arg2);
        return;
    }

    /** z(LI0/f;I)Z */
    public static int z(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.I0.OutboundProxyManagerImpl.Mb(arg1, arg2);
        return iA0;
    }

    /** Ab()LI0/f$d; */
    public static Object getAssistant(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I0.OutboundProxyManagerImpl) self).assistant;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I0.OutboundProxyManagerImpl$d.class);
        return o0;
    }

    /** Bb()Ljava/util/Map; */
    public static Object getOutboundProxyPermissions(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I0.OutboundProxyManagerImpl) self).singleThreadForPermissions;
        o1 = api.I0.OutboundProxyManagerImpl$k.$allocate();
        ((api.I0.OutboundProxyManagerImpl$k) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        o0 = ((api.m3.Future) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }

    /** C4()V */
    public static void C4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.I0.OutboundProxyManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.OutboundProxySettingsStorage) o0).r2(o1);
        return;
    }

    /** C7(LI0/c;Z)Ljava/util/List; */
    public static Object C7(Object self, Object outboundProxy, int select) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).getProxies();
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
                    o3 = bridge.Runtime.cast(o3, api.I0.OutboundProxy.class);
                    o3 = ((api.I0.OutboundProxy) o3).getId();
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    block = 7; continue;
                case 6:
                    i3 = i2;
                case 7:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.I0.OutboundProxy.class);
                    o5 = ((api.I0.OutboundProxy) o5).getId();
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
                    o0 = bridge.Runtime.cast(o0, api.I0.OutboundProxy.class);
                    if (o0 == null) { block = 17; continue; }
                case 15:
                    o0 = ((api.I0.OutboundProxy) o0).getId();
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    i2 = ((api.java.lang.Integer) o0).intValue();
                case 17:
                    i2 = i2 + 1;
                    o0 = api.java.lang.Integer.valueOf(i2);
                    ((api.I0.OutboundProxy) outboundProxy).setId(o0);
                    if (select != 0) { block = 19; continue; }
                case 18:
                    oA2 = ((api.I0.OutboundProxyManagerImpl) self).getSelectedProxyId();
                    if (oA2 != null) { block = 20; continue; }
                case 19:
                    oA2 = ((api.I0.OutboundProxy) outboundProxy).getId();
                    ((api.I0.OutboundProxyManagerImpl) self).setSelectedProxyId(oA2);
                case 20:
                    oA2 = ((api.I0.OutboundProxyManagerImpl) self).getProxies();
                    outboundProxy = api.f7.q.I0(oA2, outboundProxy);
                    return outboundProxy;
            }
        }
    }

    /** Cb()Ljava/util/List; */
    public static Object getOutboundProxyPermissionsList(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).storage;
                    o0 = ((api.E1.OutboundProxySettingsStorage) o0).q2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.f7.q.m();
                case 2:
                    return o0;
            }
        }
    }

    /** Db(Ljava/lang/String;)LI0/c$a; */
    public static Object Db(Object self, Object extra) throws Throwable {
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
                    o5 = ((api.I0.OutboundProxyManagerImpl) self).Nb(o0);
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
                    o0 = api.N8.o.m(o0);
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
                    o0 = api.N8.o.b1(o0);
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
                    o0 = api.N8.o.b1(o0);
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
                    extra = api.N8.o.b1(extra);
                    if (extra == null) { block = 24; continue; }
                case 23:
                    iA1 = ((api.java.lang.Boolean) extra).booleanValue();
                    i11 = iA1;
                    block = 25; continue;
                case 24:
                    i11 = i1;
                case 25:
                    extra = api.I0.OutboundProxy$a.$allocate();
                    i12 = 32;
                    i13 = 0;
                    o13 = null;
                    i8 = 0;
                    o8 = null;
                    o2 = extra;
                    ((api.I0.OutboundProxy$a) o2).$init(o3, i4, o5, o6, o7, i8, i9, i10, i11, i12, o13);
                    return extra;
                case 26:
                    return o1;
            }
        }
    }

    /** E7(LI0/c;Z)V */
    public static void E7(Object self, Object outboundProxy, int select) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "outboundProxy";
                    api.kotlin.jvm.internal.Intrinsics.g(outboundProxy, o0);
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).Jb(outboundProxy);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).C7(outboundProxy, select);
                case 2:
                    ((api.I0.OutboundProxyManagerImpl) self).setProxies(o0);
                    return;
            }
        }
    }

    /** Ea()V */
    public static void Ea(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.I0.OutboundProxyManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.OutboundProxySettingsStorage) o0).u2(o1);
        return;
    }

    /** Eb()Ljava/lang/Integer; */
    public static Object getSelectedProxyId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I0.OutboundProxyManagerImpl) self).storage;
        o0 = ((api.E1.OutboundProxySettingsStorage) o0).v2();
        return o0;
    }

    /** F4()Z */
    public static int F4(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I0.OutboundProxyManagerImpl) self).orbotSupporter;
        i0 = ((api.I0.OrbotSupporter) o0).c();
        return i0;
    }

    /** Ga(Z)V */
    public static void setAllowToFilterDnsRequests(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.I0.OutboundProxyManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.OutboundProxySettingsStorage) o0).t2(oA1);
        return;
    }

    /** Gb(I)Z */
    public static int Gb(Object self, int fd) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).socketProtectorHolder;
                    o0 = ((api.y1.VpnSocketProtectorHolder) o0).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.I0.OutboundProxyManagerImpl.p;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The VPN service is not running, no need to protect the test socket ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(fd);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).info(oA1);
                    fd = 1;
                    return fd;
                case 2:
                    fd = ((api.y1.VpnSocketProtector) o0).a(fd);
                    return fd;
            }
        }
    }

    /** Hb()Ljava/util/List; */
    public static Object Hb(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I0.OutboundProxyManagerImpl) self).singleThreadForPermissions;
        o1 = api.I0.OutboundProxyManagerImpl$l.$allocate();
        ((api.I0.OutboundProxyManagerImpl$l) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        o0 = ((api.m3.Future) o0).c();
        o0 = bridge.Runtime.cast(o0, api.C5.OptionalHolder.class);
        o0 = ((api.C5.OptionalHolder) o0).a();
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** Ib(Ljava/lang/String;)Z */
    public static int Ib(Object self, Object extra) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).Db(extra);
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).zb(o0);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.I0.OutboundProxy) o0).getId();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    iA1 = ((api.java.lang.Integer) o0).intValue();
                    block = 8; continue;
                case 3:
                    extra = ((api.I0.OutboundProxyManagerImpl) self).yb(extra);
                    if (extra == null) { block = 5; continue; }
                case 4:
                    extra = ((api.I0.OutboundProxy) extra).getId();
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    extra = null;
                case 6:
                    if (extra == null) { block = 9; continue; }
                case 7:
                    iA1 = ((api.java.lang.Integer) extra).intValue();
                case 8:
                    ((api.I0.OutboundProxyManagerImpl) self).n9(iA1);
                    iA1 = 1;
                    return iA1;
                case 9:
                    iA1 = 0;
                    extra = null;
                    return iA1;
            }
        }
    }

    /** Jb(LI0/c;)Ljava/util/List; */
    public static Object Jb(Object self, Object outboundProxy) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).getProxies();
                    o0 = api.f7.q.b1(o0);
                    o1 = ((api.java.util.List) o0).iterator();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.I0.OutboundProxy.class);
                    o3 = ((api.I0.OutboundProxy) o3).getId();
                    o4 = ((api.I0.OutboundProxy) outboundProxy).getId();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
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

    /** Kb(Ljava/util/List;)V */
    public static void setOutboundProxyPermissionsList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.I0.OutboundProxyManagerImpl) self).storage;
        ((api.E1.OutboundProxySettingsStorage) o0).s2(arg1);
        return;
    }

    /** Lb(Ljava/util/List;)V */
    public static void setProxies(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.I0.OutboundProxyManagerImpl) self).storage;
        ((api.E1.OutboundProxySettingsStorage) o0).r2(arg1);
        return;
    }

    /** Ma()V */
    public static void Ma(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.I0.OutboundProxyManagerImpl) self).setSelectedProxyId(o0);
        return;
    }

    /** N7(I)LI0/c; */
    public static Object N7(Object self, int id) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).getProxies();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.I0.OutboundProxy.class);
                    o2 = ((api.I0.OutboundProxy) o2).getId();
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
                    o1 = bridge.Runtime.cast(o1, api.I0.OutboundProxy.class);
                    return o1;
            }
        }
    }

    /** Nb(Ljava/lang/String;)Lcom/adguard/corelibs/network/OutboundProxyMode; */
    public static Object Nb(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).localization;
                    o0 = ((api.F5.Localization) o0).a();
                    o0 = ((api.F5.LocaleInfo) o0).b();
                    o0 = ((api.F5.Locale) o0).a();
                    arg1 = ((api.java.lang.String) arg1).toLowerCase(o0);
                    o0 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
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

    /** O6(LI0/c;I)V */
    public static void O6(Object self, Object outboundProxy, int position) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "outboundProxy";
                    api.kotlin.jvm.internal.Intrinsics.g(outboundProxy, o0);
                    if (position < 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).getProxies();
                    i0 = ((api.java.util.List) o0).size();
                    if (position >= i0) { block = 3; continue; }
                case 2:
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).getProxies();
                    o0 = api.f7.q.b1(o0);
                    ((api.java.util.List) o0).add(position, outboundProxy);
                    block = 4; continue;
                case 3:
                    oA2 = ((api.I0.OutboundProxyManagerImpl) self).getProxies();
                    o0 = api.f7.q.I0(oA2, outboundProxy);
                case 4:
                    ((api.I0.OutboundProxyManagerImpl) self).setProxies(o0);
                    return;
            }
        }
    }

    /** Ob(Lkotlin/jvm/functions/Function1;)V */
    public static void Ob(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.I0.OutboundProxyManagerImpl) self).getOutboundProxyPermissionsList();
        o0 = api.f7.q.b1(o0);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        ((api.I0.OutboundProxyManagerImpl) self).setOutboundProxyPermissionsList(o0);
        return;
    }

    /** P4(LI0/c;)Lcom/adguard/corelibs/proxy/ProxyUtils$TestProxyStatus; */
    public static Object P4(Object self, Object outboundProxy) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = "outboundProxy";
        api.kotlin.jvm.internal.Intrinsics.g(outboundProxy, o0);
        outboundProxy = api.I0.Extensions.a(outboundProxy);
        o0 = api.I0.e.$allocate();
        ((api.I0.e) o0).$init(self);
        i1 = 10;
        outboundProxy = api.com.adguard.corelibs.proxy.ProxyUtils.testProxy(outboundProxy, i1, o0);
        o0 = api.I0.OutboundProxyManagerImpl.p;
        o1 = ((api.java.lang.Enum) outboundProxy).name();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Test Outbound Proxy connection result ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.C3.Logger) o0).debug(o1);
        return outboundProxy;
    }

    /** S4(I)Z */
    public static int S4(Object self, int uid) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.I0.OutboundProxyManagerImpl) self).singleThreadForPermissions;
        o1 = api.I0.OutboundProxyManagerImpl$i.$allocate();
        ((api.I0.OutboundProxyManagerImpl$i) o1).$init(self, uid);
        oA1 = api.m3.WorkExecutor$Q.a(o0, o1);
        oA1 = ((api.m3.Future) oA1).c();
        oA1 = bridge.Runtime.cast(oA1, api.java.lang.Boolean.class);
        uid = ((api.java.lang.Boolean) oA1).booleanValue();
        return uid;
    }

    /** S6(Ljava/util/List;Z)Lm3/s; */
    public static Object S6(Object self, Object uids, int processThroughOutboundProxy) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "uids";
        api.kotlin.jvm.internal.Intrinsics.g(uids, o0);
        o0 = ((api.I0.OutboundProxyManagerImpl) self).singleThreadForPermissions;
        o1 = api.I0.OutboundProxyManagerImpl$q.$allocate();
        ((api.I0.OutboundProxyManagerImpl$q) o1).$init(self, uids, processThroughOutboundProxy);
        uids = api.m3.WorkExecutor$Q.a(o0, o1);
        return uids;
    }

    /** T9(Lb0/a;)V */
    public static void T9(Object self, Object params) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.Intrinsics.g(params, o0);
                    o0 = ((api.b0.OutboundProxySettingsImpExData) params).getOutboundProxyEnabled();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.I0.OutboundProxyManagerImpl) self).getOutboundProxyEnabled();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.I0.OutboundProxyManagerImpl) self).setOutboundProxyEnabled(i0);
                case 3:
                    o0 = ((api.b0.OutboundProxySettingsImpExData) params).getProxies();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o1 = ((api.I0.OutboundProxyManagerImpl) self).getProxies();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    ((api.I0.OutboundProxyManagerImpl) self).setProxies(o0);
                case 6:
                    o0 = ((api.b0.OutboundProxySettingsImpExData) params).getSelectedProxyId();
                    if (o0 == null) { block = 11; continue; }
                case 7:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = ((api.I0.OutboundProxyManagerImpl) self).getSelectedProxyId();
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    if (i1 == i0) { block = 11; continue; }
                case 10:
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.I0.OutboundProxyManagerImpl) self).setSelectedProxyId(o0);
                case 11:
                    o0 = ((api.b0.OutboundProxySettingsImpExData) params).getAllowToFilterDnsRequests();
                    if (o0 == null) { block = 14; continue; }
                case 12:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.I0.OutboundProxyManagerImpl) self).getAllowToFilterDnsRequests();
                    if (i1 == i0) { block = 14; continue; }
                case 13:
                    ((api.I0.OutboundProxyManagerImpl) self).setAllowToFilterDnsRequests(i0);
                case 14:
                    params = ((api.b0.OutboundProxySettingsImpExData) params).getPermissionsList();
                    if (params == null) { block = 16; continue; }
                case 15:
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).singleThreadForPermissions;
                    o1 = api.I0.OutboundProxyManagerImpl$g.$allocate();
                    ((api.I0.OutboundProxyManagerImpl$g) o1).$init(self, params);
                    params = api.m3.WorkExecutor$Q.a(o0, o1);
                    ((api.m3.Future) params).c();
                case 16:
                    return;
            }
        }
    }

    /** V8(I)Lm3/s; */
    public static Object V8(Object self, int uid) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.I0.OutboundProxyManagerImpl) self).singleThreadForPermissions;
        o1 = api.I0.OutboundProxyManagerImpl$m.$allocate();
        ((api.I0.OutboundProxyManagerImpl$m) o1).$init(self, uid);
        oA1 = api.m3.WorkExecutor$Q.a(o0, o1);
        return oA1;
    }

    /** Va()V */
    public static void Va(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I0.OutboundProxyManagerImpl) self).orbotSupporter;
        ((api.I0.OrbotSupporter) o0).e();
        return;
    }

    /** b(Z)LI0/d$b; */
    public static Object b(Object self, int integrationEnabled) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).getSelectedProxy();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o2 = api.I0.OutboundProxyManager$b$a.$allocate();
                    ((api.I0.OutboundProxyManager$b$a) o2).$init(o0);
                    i0 = ((api.I0.OutboundProxyManagerImpl) self).getOutboundProxyEnabled();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    if (integrationEnabled != 0) { block = 4; continue; }
                case 3:
                    o1 = o2;
                case 4:
                    oA1 = ((api.I0.OutboundProxyManagerImpl) self).getOutboundProxyPermissions();
                    o0 = api.I0.OutboundProxyManager$b.$allocate();
                    ((api.I0.OutboundProxyManager$b) o0).$init(o1, oA1);
                    return o0;
            }
        }
    }

    /** f0()Z */
    public static int getOutboundProxyEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).storage;
                    o0 = ((api.E1.OutboundProxySettingsStorage) o0).f0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).getAssistant();
                    i0 = ((api.I0.OutboundProxyManagerImpl$d) o0).getDefaultOutboundProxyEnabled();
                case 3:
                    return i0;
            }
        }
    }

    /** f4()Z */
    public static int f4(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I0.OutboundProxyManagerImpl) self).orbotSupporter;
        i0 = ((api.I0.OrbotSupporter) o0).f();
        return i0;
    }

    /** f6()Lm3/s; */
    public static Object f6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I0.OutboundProxyManagerImpl) self).singleThreadForPermissions;
        o1 = api.I0.OutboundProxyManagerImpl$n.$allocate();
        ((api.I0.OutboundProxyManagerImpl$n) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        return o0;
    }

    /** h5()LI0/c; */
    public static Object getSelectedProxy(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).getSelectedProxyId();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).N7(i0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** j9(IZ)Lm3/s; */
    public static Object j9(Object self, int uid, int processThroughOutboundProxy) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.I0.OutboundProxyManagerImpl) self).singleThreadForPermissions;
        o1 = api.I0.OutboundProxyManagerImpl$p.$allocate();
        ((api.I0.OutboundProxyManagerImpl$p) o1).$init(self, uid, processThroughOutboundProxy);
        oA1 = api.m3.WorkExecutor$Q.a(o0, o1);
        return oA1;
    }

    /** k()Z */
    public static int getAllowToFilterDnsRequests(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).storage;
                    o0 = ((api.E1.OutboundProxySettingsStorage) o0).k();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).getAssistant();
                    i0 = ((api.I0.OutboundProxyManagerImpl$d) o0).getDefaultAllowToFilterDnsRequests();
                case 3:
                    return i0;
            }
        }
    }

    /** n6()V */
    public static void n6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.I0.OutboundProxyManagerImpl) self).storage;
        i1 = 0;
        o1 = null;
        ((api.E1.OutboundProxySettingsStorage) o0).t2(o1);
        return;
    }

    /** n9(I)I */
    public static int n9(Object self, int id) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).N7(id);
                    i1 = -1;
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    o2 = ((api.I0.OutboundProxyManagerImpl) self).getSelectedProxyId();
                    if (o2 != null) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    if (i2 != id) { block = 5; continue; }
                case 4:
                    i2 = 0;
                    o2 = null;
                    ((api.I0.OutboundProxyManagerImpl) self).setSelectedProxyId(o2);
                case 5:
                    o2 = ((api.I0.OutboundProxyManagerImpl) self).getProxies();
                    o2 = ((api.java.util.List) o2).iterator();
                    i3 = 0;
                    o3 = null;
                case 6:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 12; continue; }
                case 7:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.I0.OutboundProxy.class);
                    o4 = ((api.I0.OutboundProxy) o4).getId();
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
                    oA1 = ((api.I0.OutboundProxyManagerImpl) self).getProxies();
                    oA1 = api.f7.q.E0(oA1, o0);
                    ((api.I0.OutboundProxyManagerImpl) self).setProxies(oA1);
                case 13:
                    return i1;
            }
        }
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.b0.OutboundProxySettingsImpExData.class);
        ((api.I0.OutboundProxyManagerImpl) self).T9(arg1);
        return;
    }

    /** p2()Ljava/util/List; */
    public static Object getProxies(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).storage;
                    o0 = ((api.E1.OutboundProxySettingsStorage) o0).p2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).getAssistant();
                    o0 = ((api.I0.OutboundProxyManagerImpl$d) o0).getDefaultProxies();
                case 2:
                    return o0;
            }
        }
    }

    /** s8(Z)V */
    public static void setOutboundProxyEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.I0.OutboundProxyManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.OutboundProxySettingsStorage) o0).u2(oA1);
        return;
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I0.OutboundProxyManagerImpl) self).xb();
        return o0;
    }

    /** w1(Ljava/lang/Integer;)V */
    public static void setSelectedProxyId(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.I0.OutboundProxyManagerImpl) self).storage;
        ((api.E1.OutboundProxySettingsStorage) o0).w1(arg1);
        return;
    }

    /** wb(Ljava/lang/String;)Z */
    public static int wb(Object self, Object extra) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o3 = ((api.I0.OutboundProxyManagerImpl) self).Db(extra);
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).zb(o3);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.I0.OutboundProxy) o0).getId();
                    if (o0 != null) { block = 5; continue; }
                case 2:
                    extra = ((api.I0.OutboundProxyManagerImpl) self).yb(extra);
                    if (extra == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.I0.OutboundProxy) extra).getId();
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
                    o7 = api.I0.OutboundProxy.$allocate();
                    o2 = ((api.I0.OutboundProxy$a) o3).getProxyHost();
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i1 = 0;
                    o1 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = o7;
                    ((api.I0.OutboundProxy) o0).$init(o1, o2, o3, i4, i5, o6);
                    ((api.I0.OutboundProxyManagerImpl) self).E7(o7, iA1);
                    return iA1;
                case 9:
                    ((api.I0.OutboundProxyManagerImpl) self).setSelectedProxyId(o0);
                    return iA1;
            }
        }
    }

    /** xb()Lb0/a; */
    public static Object xb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        o6 = api.b0.OutboundProxySettingsImpExData.$allocate();
        i0 = ((api.I0.OutboundProxyManagerImpl) self).getOutboundProxyEnabled();
        o1 = api.java.lang.Boolean.valueOf(i0);
        o2 = ((api.I0.OutboundProxyManagerImpl) self).getProxies();
        o3 = ((api.I0.OutboundProxyManagerImpl) self).getSelectedProxyId();
        i0 = ((api.I0.OutboundProxyManagerImpl) self).getAllowToFilterDnsRequests();
        o4 = api.java.lang.Boolean.valueOf(i0);
        o5 = ((api.I0.OutboundProxyManagerImpl) self).Hb();
        o0 = o6;
        ((api.b0.OutboundProxySettingsImpExData) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** yb(Ljava/lang/String;)LI0/c; */
    public static Object yb(Object self, Object name) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).getProxies();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.I0.OutboundProxy.class);
                    o2 = ((api.I0.OutboundProxy) o2).getName();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, name);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.I0.OutboundProxy.class);
                    return o1;
            }
        }
    }

    /** zb(LI0/c$a;)LI0/c; */
    public static Object zb(Object self, Object proxySettings) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I0.OutboundProxyManagerImpl) self).getProxies();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.I0.OutboundProxy.class);
                    o2 = ((api.I0.OutboundProxy) o2).getSettings();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, proxySettings);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.I0.OutboundProxy.class);
                    return o1;
            }
        }
    }
}
