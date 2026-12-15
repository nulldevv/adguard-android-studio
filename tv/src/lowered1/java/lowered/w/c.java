package lowered.w;

/** DnsFilteringManagerImpl.kt (w.c) */
public final class c {
    /** Lw/c$b; */
    public static Object q;
    /** LF2/n; */
    public static Object r;
    /** Landroid/content/Context; */
    public Object context;
    /** Lt1/l; */
    public Object dnsSettingsStorage;
    /** Lt1/i; */
    public Object dnsFiltersStorage;
    /** LK2/f; */
    public Object dnsServersStorage;
    /** Lk/b; */
    public Object automationManager;
    /** LB4/f; */
    public Object localization;
    /** Lp2/e; */
    public Object bus;
    /** LK2/d; */
    public Object dnsServersManager;
    /** LC/d; */
    public Object flmCrud;
    /** LC/f; */
    public Object flmUpdate;
    /** Lz2/b; */
    public Object routingProvider;
    /** LK2/g; */
    public Object dnsValidator;
    /** Lp2/M; */
    public Object threading;
    /** Lw/c$d; */
    public Object dnsFilteringAutomatableModuleAssistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.w.DnsFilteringManagerImpl$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.w.DnsFilteringManagerImpl$b) o0).$init(o1);
        api.w.c.q = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.w.c.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.w.c.r = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lt1/l;Lt1/i;LK2/f;Lk/b;LB4/f;Lp2/e;LK2/d;LC/d;LC/f;Lz2/b;LK2/g;Lp2/M;)V */
    public static void initialize(Object self, Object context, Object dnsSettingsStorage, Object dnsFiltersStorage, Object dnsServersStorage, Object automationManager, Object localization, Object bus, Object dnsServersManager, Object flmCrud, Object flmUpdate, Object routingProvider, Object dnsValidator, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "dnsSettingsStorage";
        api.kotlin.jvm.internal.Intrinsics.f(dnsSettingsStorage, o0);
        o0 = "dnsFiltersStorage";
        api.kotlin.jvm.internal.Intrinsics.f(dnsFiltersStorage, o0);
        o0 = "dnsServersStorage";
        api.kotlin.jvm.internal.Intrinsics.f(dnsServersStorage, o0);
        o0 = "automationManager";
        api.kotlin.jvm.internal.Intrinsics.f(automationManager, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.f(localization, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        o0 = "dnsServersManager";
        api.kotlin.jvm.internal.Intrinsics.f(dnsServersManager, o0);
        o0 = "flmCrud";
        api.kotlin.jvm.internal.Intrinsics.f(flmCrud, o0);
        o0 = "flmUpdate";
        api.kotlin.jvm.internal.Intrinsics.f(flmUpdate, o0);
        o0 = "routingProvider";
        api.kotlin.jvm.internal.Intrinsics.f(routingProvider, o0);
        o0 = "dnsValidator";
        api.kotlin.jvm.internal.Intrinsics.f(dnsValidator, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.w.c) self).context = context;
        ((api.w.c) self).dnsSettingsStorage = dnsSettingsStorage;
        ((api.w.c) self).dnsFiltersStorage = dnsFiltersStorage;
        ((api.w.c) self).dnsServersStorage = dnsServersStorage;
        ((api.w.c) self).automationManager = automationManager;
        ((api.w.c) self).localization = localization;
        ((api.w.c) self).bus = bus;
        ((api.w.c) self).dnsServersManager = dnsServersManager;
        ((api.w.c) self).flmCrud = flmCrud;
        ((api.w.c) self).flmUpdate = flmUpdate;
        ((api.w.c) self).routingProvider = routingProvider;
        ((api.w.c) self).dnsValidator = dnsValidator;
        ((api.w.c) self).threading = threading;
        context = api.w.DnsFilteringManagerImpl$d.$allocate();
        ((api.w.DnsFilteringManagerImpl$d) context).$init(self);
        ((api.w.c) self).dnsFilteringAutomatableModuleAssistant = context;
        context = ((api.p2.Threading) threading).getBackground();
        dnsSettingsStorage = api.w.DnsFilteringManagerImpl$a$c$a.$allocate();
        ((api.w.DnsFilteringManagerImpl$a$c$a) dnsSettingsStorage).$init(self);
        ((api.p2.WorkExecutor$O) context).a(dnsSettingsStorage);
        return;
    }

    /** G2(Ljava/util/List;)V */
    public static void setAllUserRules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.w.c) self).dnsFiltersStorage;
        ((api.t1.DnsFiltersStorage) o0).f(arg1);
        return;
    }

    /** H2(Ljava/util/List;)V */
    public static void setDisabledUserRules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.w.c) self).dnsFiltersStorage;
        ((api.t1.DnsFiltersStorage) o0).h(arg1);
        return;
    }

    /** O0(Lw/c;Ljava/lang/String;J)Z */
    public static int O0(Object arg1, Object arg2, long arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.w.c) arg1).b2(arg2, arg3);
        return iA0;
    }

    /** R1(Lw/c;Ljava/lang/String;Lw/b$b;)Z */
    public static int R1(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.w.c) arg1).c2(arg2, arg3);
        return iA0;
    }

    /** S1(Lw/c;)Lk/b; */
    public static Object S1(Object arg1) throws Throwable {
        arg1 = ((api.w.c) arg1).automationManager;
        return arg1;
    }

    /** T1()Lw/c$b; */
    public static Object T1() throws Throwable {
        Object o0 = null;
        o0 = api.w.c.q;
        return o0;
    }

    /** U1(Lw/c;)Landroid/content/Context; */
    public static Object U1(Object arg1) throws Throwable {
        arg1 = ((api.w.c) arg1).context;
        return arg1;
    }

    /** V1(Lw/c;)Lw/c$d; */
    public static Object V1(Object arg1) throws Throwable {
        arg1 = ((api.w.c) arg1).dnsFilteringAutomatableModuleAssistant;
        return arg1;
    }

    /** W1(Lw/c;)LC/f; */
    public static Object W1(Object arg1) throws Throwable {
        arg1 = ((api.w.c) arg1).flmUpdate;
        return arg1;
    }

    /** X1()LF2/n; */
    public static Object X1() throws Throwable {
        Object o0 = null;
        o0 = api.w.c.r;
        return o0;
    }

    /** Y1(Lw/c;)V */
    public static void Y1(Object arg1) throws Throwable {
        ((api.w.c) arg1).F2();
        return;
    }

    /** Z1()Ljava/util/List; */
    public static Object Z1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).flmCrud;
                    o0 = ((api.C.FlmFilterCrudDelegate) o0).d();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.flm.protobuf.StoredFilterMetadata.class);
                    i3 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) o3).getId();
                    i4 = -2147483648;
                    if (i3 == i4) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = api.C.FlmModelMapper.d(o1);
                    return o0;
            }
        }
    }

    /** s2()Ljava/lang/String; */
    public static Object s2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = ((api.w.c) self).getAllUserRules();
        o1 = ((api.w.c) self).getDisabledUserRules();
        o1 = api.n6.q.d1(o1);
        o2 = api.n6.q.D0(o0, o1);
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
        o0 = api.n6.q.v0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
        return o0;
    }

    /** z0(Lw/c;Z)Z */
    public static int z0(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.w.c) arg1).a2(arg2);
        return iA0;
    }

    /** A2()Z */
    public static int getPostQuantumCryptographyEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).J0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.w.DnsFilteringManagerImpl$c.a;
                    i0 = ((api.w.DnsFilteringManagerImpl$c) o0).getPOST_QUANTUM_CRYPTOGRAPHY_ENABLED();
                case 3:
                    return i0;
            }
        }
    }

    /** B2()J */
    public static long getRequestTimeout(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).m0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    block = 3; continue;
                case 2:
                    l0 = 5000L;
                case 3:
                    return l0;
            }
        }
    }

    /** C2()Z */
    public static int getSystemResolverUsedForAutomaticDns(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.w.c) self).getUseSystemDnsResolverForAutomaticDns();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = api.n2.AndroidVersion.a;
                    i0 = ((api.n2.AndroidVersion) o0).isAndroidQOrNewer();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.w.c) self).routingProvider;
                    i0 = ((api.z2.LocalVpnRoutingProvider) o0).z0();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** D(Ljava/lang/String;)V */
    public static void D(Object self, Object rule) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "rule";
                        api.kotlin.jvm.internal.Intrinsics.f(rule, o0);
                        o0 = ((api.w.c) self).getAllUserRules();
                        i0 = ((api.java.util.List) o0).contains(rule);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        o0 = ((api.w.c) self).getDisabledUserRules();
                        i0 = ((api.java.util.List) o0).contains(rule);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    bridge.Runtime.unlock(self);
                    return;
                case 7:
                    try {
                        o0 = ((api.w.c) self).getDisabledUserRules();
                        rule = api.n6.q.I0(o0, rule);
                        ((api.w.c) self).setDisabledUserRules(rule);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(self);
                    return;
                case 9:
                    rule = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) rule;
            }
        }
    }

    /** D2()Z */
    public static int getTryHttp3ForDoH(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).s0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.w.DnsFilteringManagerImpl$c.a;
                    i0 = ((api.w.DnsFilteringManagerImpl$c) o0).getTRY_HTTP3_FOR_DOH();
                case 3:
                    return i0;
            }
        }
    }

    /** E1(ZZ)Ljava/util/List; */
    public static Object E1(Object self, int skipVpnInterfaces, int useFallbackDns) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.w.c) self).getSystemResolverUsedForAutomaticDns();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    oA1 = "system://";
                    oA1 = api.n6.q.e(oA1);
                    return oA1;
                case 2:
                    o0 = ((api.w.c) self).context;
                    oA1 = api.com.adguard.corelibs.network.CoreNetworkUtils.getSystemDnsServers(o0, skipVpnInterfaces, useFallbackDns);
                    if (oA1 != null) { block = 4; continue; }
                case 3:
                    oA1 = api.n6.q.m();
                case 4:
                    return oA1;
            }
        }
    }

    /** E2()Z */
    public static int getUseSystemDnsResolverForAutomaticDns(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).r0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }

    /** F1(Lg1/b;Z)V */
    public static void F1(Object self, Object filterWithMeta, int enabled) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filterWithMeta";
                    api.kotlin.jvm.internal.Intrinsics.f(filterWithMeta, o0);
                    o0 = ((api.w.c) self).flmCrud;
                    i1 = ((api.g1.DnsFilterWithMeta) filterWithMeta).b();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o1 = api.n6.q.e(o1);
                    ((api.C.FlmFilterCrudDelegate) o0).a(o1, enabled);
                    ((api.w.c) self).F2();
                    if (enabled == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.w.c) self).threading;
                    oA2 = ((api.p2.Threading) oA2).getBackground();
                    o0 = api.w.DnsFilteringManagerImpl$g.$allocate();
                    ((api.w.DnsFilteringManagerImpl$g) o0).$init(self, filterWithMeta);
                    ((api.p2.WorkExecutor$O) oA2).a(o0);
                case 2:
                    return;
            }
        }
    }

    /** F2()V */
    public static void F2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.w.c) self).bus;
        o1 = api.h3.StorageChanged.$allocate();
        o2 = api.o1.StorageKey.DnsFiltersMeta;
        ((api.h3.StorageChanged) o1).$init(o2);
        o2 = api.h3.StorageChanged.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        ((api.p2.Bus) o0).b(o2, o1);
        return;
    }

    /** G0(LL2/b;)V */
    public static void setSelectedServer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.w.c) self).dnsServersManager;
        ((api.K2.DnsServersManager) o0).o(arg1);
        return;
    }

    /** H(Ljava/lang/String;)V */
    public static void H(Object self, Object rule) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "rule";
                        api.kotlin.jvm.internal.Intrinsics.f(rule, o0);
                        o0 = ((api.w.c) self).getDisabledUserRules();
                        i0 = ((api.java.util.List) o0).contains(rule);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    try {
                        o0 = ((api.w.c) self).getDisabledUserRules();
                        rule = api.n6.q.E0(o0, rule);
                        ((api.w.c) self).setDisabledUserRules(rule);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return;
                case 6:
                    rule = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) rule;
            }
        }
    }

    /** H0(Ljava/lang/String;)LL2/b; */
    public static Object H0(Object self, Object name) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.f(name, o0);
                    o0 = ((api.w.c) self).getCustomServers();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.L2.DnsServer.class);
                    o2 = ((api.L2.DnsServer) o2).getName();
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, name);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.L2.DnsServer.class);
                    return o1;
            }
        }
    }

    /** I()Lw/b$c; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.w.DnsFilteringManager$c.$allocate();
        i1 = 2;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o1 = api.w.DnsFilteringManager$a.a(self, i3, i3, i1, o2);
        ((api.w.DnsFilteringManager$c) o0).$init(o1);
        return o0;
    }

    /** I2(LL2/b;)Lw/d; */
    public static Object I2(Object self, Object server) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.w.c) self).getEnableUpstreamsValidation();
                    o0 = api.A2.BooleanExtensions.a(i0);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.w.DnsUpstreamsValidationResult$b.a;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    server = ((api.L2.DnsServer) server).getUpstreams();
                    server = api.A2.CollectionExtensions.b(server);
                    server = bridge.Runtime.cast(server, api.java.util.List.class);
                    if (server == null) { block = 5; continue; }
                case 4:
                    l0 = ((api.w.c) self).getRequestTimeout();
                    o0 = ((api.w.c) self).J2(server, l0);
                    block = 6; continue;
                case 5:
                    o0 = api.w.DnsUpstreamsValidationResult$a.a;
                case 6:
                    return o0;
            }
        }
    }

    /** J2(Ljava/util/List;J)Lw/d; */
    public static Object J2(Object self, Object upstreams, long timeout) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        long l8 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = api.w.DnsUpstreamsValidationResult$a.a;
                    o2 = api.w.c.r;
                case 1:
                    try {
                        o0 = api.w.DnsFilteringManagerImpl$e.e;
                        i3 = ((api.java.util.List) upstreams).size();
                        o0 = ((api.w.DnsFilteringManagerImpl$a$e$a) o0).a(i3);
                        o3 = ((api.m6.Tuples$n) o0).a();
                        o3 = bridge.Runtime.cast(o3, api.w.DnsFilteringManagerImpl$e.class);
                        o0 = ((api.m6.Tuples$n) o0).b();
                        o0 = bridge.Runtime.cast(o0, api.y4.Holder.class);
                        o10 = ((api.java.lang.Iterable) upstreams).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        i4 = ((api.java.util.Iterator) o10).hasNext();
                        if (i4 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        o4 = ((api.java.util.Iterator) o10).next();
                        o7 = o4;
                        o7 = bridge.Runtime.cast(o7, api.java.lang.String.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    o11 = self;
                case 5:
                    try {
                        o4 = ((api.w.c) o11).threading;
                        o12 = ((api.p2.Threading) o4).getBackground();
                        o13 = api.w.DnsFilteringManagerImpl$h.$allocate();
                        o4 = o13;
                        o5 = o3;
                        o6 = self;
                        l8 = timeout;
                        ((api.w.DnsFilteringManagerImpl$h) o4).$init(o5, o6, o7, l8);
                        ((api.p2.WorkExecutor$O) o12).a(o13);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o0 = caughtError;
                        o11 = self;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o11 = self;
                        ((api.w.DnsFilteringManagerImpl$e) o3).a();
                        o0 = ((api.y4.Holder) o0).a();
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                        i0 = ((api.java.lang.Boolean) o0).booleanValue();
                        if (i0 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o0 = api.w.DnsUpstreamsValidationResult$b.a;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        o0 = api.w.DnsUpstreamsValidationResult$a.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    return o0;
                case 12:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Upstreams ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = upstreams;
                    ((api.java.lang.StringBuilder) o3).append$2(upstreams);
                    o4 = " validation failed";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.F2.Logger) o2).error(o3, o0);
                    return o1;
            }
        }
    }

    /** L()Ljava/util/List; */
    public static Object getCustomServers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w.c) self).dnsServersManager;
        o0 = ((api.K2.DnsServersManager) o0).i();
        o0 = ((api.K2.DnsServersManager$c) o0).b();
        return o0;
    }

    /** M0()Ljava/util/List; */
    public static Object getFiltersWithMeta(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w.c) self).Z1();
        return o0;
    }

    /** O1(ZZZ)Lw/b$d; */
    public static Object O1(Object self, int ipv6FilteringEnabled, int httpsFilteringEnabled, int http3FilteringEnabled) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o10 = null, o11 = null, o16 = null, o17 = null, o18 = null, o24 = null, o25 = null, o33 = null, o34 = null, o35 = null, o36 = null, o38 = null, o41 = null;
        int i1 = 0, i2 = 0, i4 = 0, i9 = 0, i11 = 0, i19 = 0, i20 = 0, i21 = 0, i28 = 0, i29 = 0, i30 = 0, i31 = 0, i32 = 0, i37 = 0, i39 = 0, i40 = 0;
        long l5 = 0L, l12 = 0L, l14 = 0L, l22 = 0L, l26 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (httpsFilteringEnabled == 0) { block = 3; continue; }
                case 1:
                    if (http3FilteringEnabled != 0) { block = 3; continue; }
                case 2:
                    i40 = i1;
                    block = 4; continue;
                case 3:
                    i40 = i2;
                case 4:
                    o3 = ((api.w.c) self).getSelectedServer();
                    i4 = 2;
                    i11 = 0;
                    o11 = null;
                    o35 = api.w.DnsFilteringManager$a.a(o0, i1, i2, i4, o11);
                    o36 = api.w.DnsFilteringManager$a.a(o0, i2, i2, i4, o11);
                    o4 = ((api.w.c) self).getFallbackUpstreamsType();
                    o5 = api.com.adguard.android.storage.DnsFallbackUpstreamsType.None;
                    if (o4 != o5) { block = 6; continue; }
                case 5:
                    i9 = i1;
                    block = 7; continue;
                case 6:
                    i9 = i2;
                case 7:
                    if (i9 == 0) { block = 9; continue; }
                case 8:
                    i19 = i2;
                    block = 10; continue;
                case 9:
                    i4 = ((api.w.c) self).getDetectSearchDomains();
                    i19 = i4;
                case 10:
                    if (o3 != null) { block = 12; continue; }
                case 11:
                    i4 = i1;
                    block = 13; continue;
                case 12:
                    i4 = i2;
                case 13:
                    l5 = ((api.w.c) self).getRequestTimeout();
                    if (o3 == null) { block = 16; continue; }
                case 14:
                    o1 = ((api.L2.DnsServer) o3).getUpstreams();
                    if (o1 == null) { block = 16; continue; }
                case 15:
                    o1 = api.A2.CollectionExtensions.b(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    o7 = o1;
                    block = 17; continue;
                case 16:
                    o7 = o11;
                case 17:
                    o1 = ((api.w.c) self).getBootstrapUpstreams();
                    o1 = api.A2.CollectionExtensions.b(o1);
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    o2 = ((api.w.c) self).getBootstrapUpstreamsType();
                    o3 = api.com.adguard.android.storage.DnsBootstrapUpstreamsType.CustomDns;
                    if (o2 != o3) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    o1 = o11;
                case 20:
                    o8 = o1;
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    o1 = ((api.w.c) self).getFallbackUpstreams();
                    o1 = api.A2.CollectionExtensions.b(o1);
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    o2 = ((api.w.c) self).getFallbackUpstreamsType();
                    o3 = api.com.adguard.android.storage.DnsFallbackUpstreamsType.CustomDns;
                    if (o2 != o3) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    o1 = o11;
                case 23:
                    o10 = o1;
                    o10 = bridge.Runtime.cast(o10, api.java.util.List.class);
                    o1 = ((api.w.c) self).getFallbackDomains();
                    o16 = ((api.w.c) self).d2();
                    o17 = ((api.w.c) self).getAdBlockRulesBlockingMode();
                    o18 = ((api.w.c) self).getHostsRulesBlockingMode();
                    i20 = ipv6FilteringEnabled ^ 1;
                    l22 = ((api.w.c) self).getBlockedResponseTtlSecs();
                    o24 = ((api.w.c) self).getCustomBlockingIpv4();
                    o25 = ((api.w.c) self).getCustomBlockingIpv6();
                    l26 = ((api.w.c) self).getDnsCacheSize();
                    i28 = ((api.w.c) self).getBlockEch();
                    i29 = ((api.w.c) self).getTryHttp3ForDoH();
                    i30 = ((api.w.c) self).getEnableServfailOnUpstreamsFailure();
                    i31 = ((api.w.c) self).getEnableFallbackForNonFallbackDomains();
                    o2 = api.w.DnsFilteringManagerImpl$c.a;
                    i32 = ((api.w.DnsFilteringManagerImpl$c) o2).getENABLE_PARALLEL_UPSTREAM_QUERIES();
                    o2 = ((api.w.c) self).getOutboundProxyUpstreams();
                    o2 = api.A2.CollectionExtensions.b(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    if (o2 != null) { block = 25; continue; }
                case 24:
                    o2 = ((api.w.c) self).getDefaultOutboundProxyUpstreams();
                case 25:
                    o33 = o2;
                    o34 = ((api.w.c) self).getDefaultOutboundProxyUpstreams();
                    i37 = ((api.w.c) self).getFilterSecureDnsEnabled();
                    o38 = ((api.w.c) self).getFilterSecureDnsType();
                    i39 = ((api.w.c) self).getPostQuantumCryptographyEnabled();
                    o2 = api.w.DnsFilteringManager$d.$allocate();
                    o3 = o2;
                    l12 = 2000L;
                    l14 = 5L;
                    o41 = o11;
                    o11 = o1;
                    i21 = ipv6FilteringEnabled;
                    ((api.w.DnsFilteringManager$d) o3).$init(i4, l5, o7, o8, i9, o10, o11, l12, l14, o16, o17, o18, i19, i20, i21, l22, o24, o25, l26, i28, i29, i30, i31, i32, o33, o34, o35, o36, i37, o38, i39, i40);
                    i1 = ((api.w.c) self).getDnsModuleEnabled();
                    if (i1 == 0) { block = 27; continue; }
                case 26:
                    o11 = o2;
                    block = 28; continue;
                case 27:
                    o11 = o41;
                case 28:
                    return o11;
            }
        }
    }

    /** P1()Ljava/lang/Object; */
    public static Object P1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w.c) self).e2();
        return o0;
    }

    /** R()Z */
    public static int getDnsModuleEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).R();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }

    /** R0(LL2/b;)Z */
    public static int R0(Object self, Object server) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "server";
                    api.kotlin.jvm.internal.Intrinsics.f(server, o0);
                    o0 = ((api.w.c) self).dnsServersManager;
                    o0 = ((api.K2.DnsServersManager) o0).i();
                    o0 = ((api.K2.DnsServersManager$c) o0).b();
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.L2.DnsServer.class);
                    i1 = ((api.L2.DnsServer) o1).getId();
                    i3 = ((api.L2.DnsServer) server).getId();
                    if (i1 != i3) { block = 4; continue; }
                case 6:
                    i2 = 1;
                case 7:
                    return i2;
            }
        }
    }

    /** U(Z)V */
    public static void setUserFiltersEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.w.c) self).dnsFiltersStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.t1.DnsFiltersStorage) o0).i(oA1);
        return;
    }

    /** W0(Z)V */
    public static void setDnsModuleEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.w.c) self).dnsSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.t1.DnsSettingsStorage) o0).B0(oA1);
        return;
    }

    /** a()Ljava/util/List; */
    public static Object getAllUserRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsFiltersStorage;
                    o0 = ((api.t1.DnsFiltersStorage) o0).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.w.DnsFilteringManagerImpl$c.a;
                    o0 = ((api.w.DnsFilteringManagerImpl$c) o0).getALL_USER_RULES();
                case 2:
                    return o0;
            }
        }
    }

    /** a2(Z)Z */
    public static int a2(Object self, int enable) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.w.c) self).getDnsModuleEnabled();
                    if (enable != i0) { block = 2; continue; }
                case 1:
                    oA1 = api.w.c.r;
                    o0 = "DNS module already enabled, skip changing enabled state";
                    ((api.F2.Logger) oA1).debug(o0);
                    enable = 0;
                    oA1 = null;
                    return enable;
                case 2:
                    ((api.w.c) self).setDnsModuleEnabled(enable);
                    enable = 1;
                    return enable;
            }
        }
    }

    /** b2(Ljava/lang/String;J)Z */
    public static int b2(Object self, Object upstream, long timeout) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.com.adguard.dnslibs.proxy.UpstreamSettings.$allocate();
                        ((api.com.adguard.dnslibs.proxy.UpstreamSettings) o1).$init();
                        ((api.com.adguard.dnslibs.proxy.UpstreamSettings) o1).setAddress(upstream);
                        iA1 = 2;
                        i2 = 0;
                        o2 = null;
                        upstream = api.w.DnsFilteringManager$a.a(self, i0, i0, iA1, o2);
                        ((api.com.adguard.dnslibs.proxy.UpstreamSettings) o1).setBootstrap(upstream);
                        iA1 = 1;
                        api.com.adguard.dnslibs.proxy.DnsProxy.testUpstream(o1, timeout, iA1, i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    i0 = iA1;
                case 3:
                    return i0;
            }
        }
    }

    /** c()Ljava/util/List; */
    public static Object getDisabledUserRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsFiltersStorage;
                    o0 = ((api.t1.DnsFiltersStorage) o0).c();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.w.DnsFilteringManagerImpl$c.a;
                    o0 = ((api.w.DnsFilteringManagerImpl$c) o0).getDISABLED_USER_RULES();
                case 2:
                    return o0;
            }
        }
    }

    /** c2(Ljava/lang/String;Lw/b$b;)Z */
    public static int c2(Object self, Object dnsServer, Object strategy) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) dnsServer).length();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    dnsServer = api.w.c.r;
                    strategy = "Passed DNS server is empty";
                    ((api.F2.Logger) dnsServer).debug(strategy);
                    return i1;
                case 2:
                    o0 = api.w.c.r;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Try to choose DNS server with name/upstreams ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(dnsServer);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o0).debug(o2);
                    o2 = "system";
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(dnsServer, o2);
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    ((api.w.c) self).setSelectedServer(o3);
                    dnsServer = "Selected System DNS server";
                    ((api.F2.Logger) o0).debug(dnsServer);
                    return i4;
                case 4:
                    o0 = ((api.w.c) self).getProviders();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o5 = o2;
                    o5 = bridge.Runtime.cast(o5, api.L2.DnsProvider.class);
                    o6 = ((api.w.c) self).localization;
                    o5 = ((api.L2.DnsProvider) o5).e(o6);
                    i5 = api.V7.o.x(o5, dnsServer, i4);
                    if (i5 == 0) { block = 5; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o2 = o3;
                case 9:
                    o2 = bridge.Runtime.cast(o2, api.L2.DnsProvider.class);
                    if (o2 == null) { block = 13; continue; }
                case 10:
                    strategy = ((api.w.c) self).dnsServersManager;
                    o0 = ((api.K2.DnsServersManager) strategy).i();
                    strategy = ((api.K2.DnsServersManager) strategy).j(o2, o0);
                    if (strategy == null) { block = 12; continue; }
                case 11:
                    ((api.w.c) self).setSelectedServer(strategy);
                    strategy = api.w.c.r;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Selected DNS provider ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(dnsServer);
                    dnsServer = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.Logger) strategy).debug(dnsServer);
                    return i4;
                case 12:
                    strategy = api.w.c.r;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "No DNS server associated with ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(dnsServer);
                    dnsServer = " name";
                    ((api.java.lang.StringBuilder) o0).append(dnsServer);
                    dnsServer = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.Logger) strategy).debug(dnsServer);
                    return i1;
                case 13:
                    o0 = ((api.w.c) self).getCustomServers();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 14:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 17; continue; }
                case 15:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o5 = o2;
                    o5 = bridge.Runtime.cast(o5, api.L2.DnsServer.class);
                    o5 = ((api.L2.DnsServer) o5).getName();
                    o6 = api.java.util.Locale.ROOT;
                    o5 = ((api.java.lang.String) o5).toLowerCase(o6);
                    o7 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o7);
                    o6 = ((api.java.lang.String) dnsServer).toLowerCase(o6);
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o7);
                    i5 = api.kotlin.jvm.internal.Intrinsics.a(o5, o6);
                    if (i5 == 0) { block = 14; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    o2 = o3;
                case 18:
                    o2 = bridge.Runtime.cast(o2, api.L2.DnsServer.class);
                    o0 = "Selected DNS server: ";
                    if (o2 == null) { block = 20; continue; }
                case 19:
                    ((api.w.c) self).setSelectedServer(o2);
                    dnsServer = api.w.c.r;
                    strategy = ((api.L2.DnsServer) o2).getName();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    ((api.java.lang.StringBuilder) o1).append(strategy);
                    strategy = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.Logger) dnsServer).debug(strategy);
                    return i4;
                case 20:
                    o2 = ",";
                    i5 = 2;
                    dnsServer = api.A2.CharSequenceExtensions.e(dnsServer, o2, i1, i5, o3);
                    o2 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.n6.q.x(dnsServer, i5);
                    ((api.java.util.ArrayList) o2).$init(i5);
                    dnsServer = ((api.java.lang.Iterable) dnsServer).iterator();
                case 21:
                    i5 = ((api.java.util.Iterator) dnsServer).hasNext();
                    if (i5 == 0) { block = 23; continue; }
                case 22:
                    o5 = ((api.java.util.Iterator) dnsServer).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o6 = "://";
                    o5 = api.A2.StringExtensions.c(o5, o6);
                    ((api.java.util.Collection) o2).add(o5);
                    block = 21; continue;
                case 23:
                    dnsServer = ((api.w.c) self).getCustomServers();
                    dnsServer = ((api.java.lang.Iterable) dnsServer).iterator();
                case 24:
                    i5 = ((api.java.util.Iterator) dnsServer).hasNext();
                    if (i5 == 0) { block = 33; continue; }
                case 25:
                    o5 = ((api.java.util.Iterator) dnsServer).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.L2.DnsServer.class);
                    o6 = ((api.L2.DnsServer) o6).getUpstreams();
                    if (o6 == null) { block = 24; continue; }
                case 26:
                    i7 = ((api.java.util.Collection) o6).size();
                    i8 = ((api.java.util.Collection) o2).size();
                    if (i7 == i8) { block = 28; continue; }
                case 27:
                    block = 24; continue;
                case 28:
                    o6 = api.n6.q.b1(o6);
                    o7 = ((api.java.util.Collection) o2).iterator();
                case 29:
                    i8 = ((api.java.util.Iterator) o7).hasNext();
                    if (i8 == 0) { block = 34; continue; }
                case 30:
                    o8 = ((api.java.util.Iterator) o7).next();
                    i9 = ((api.java.util.List) o6).contains(o8);
                    if (i9 != 0) { block = 32; continue; }
                case 31:
                    block = 24; continue;
                case 32:
                    ((api.java.util.List) o6).remove(o8);
                    block = 29; continue;
                case 33:
                    o5 = o3;
                case 34:
                    o5 = bridge.Runtime.cast(o5, api.L2.DnsServer.class);
                    if (o5 == null) { block = 36; continue; }
                case 35:
                    ((api.w.c) self).setSelectedServer(o5);
                    dnsServer = api.w.c.r;
                    strategy = ((api.L2.DnsServer) o5).getName();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    ((api.java.lang.StringBuilder) o1).append(strategy);
                    strategy = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.Logger) dnsServer).debug(strategy);
                    return i4;
                case 36:
                    dnsServer = ((api.w.c) self).getProviders();
                    dnsServer = ((api.java.lang.Iterable) dnsServer).iterator();
                case 37:
                    i0 = ((api.java.util.Iterator) dnsServer).hasNext();
                    if (i0 == 0) { block = 51; continue; }
                case 38:
                    o0 = ((api.java.util.Iterator) dnsServer).next();
                    o0 = bridge.Runtime.cast(o0, api.L2.DnsProvider.class);
                    o5 = ((api.L2.DnsProvider) o0).getServers();
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 39:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 48; continue; }
                case 40:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.L2.FeaturedDnsServer.class);
                    o7 = ((api.L2.DnsServer) o7).getUpstreams();
                    if (o7 == null) { block = 39; continue; }
                case 41:
                    i8 = ((api.java.util.Collection) o7).size();
                    i9 = ((api.java.util.Collection) o2).size();
                    if (i8 == i9) { block = 43; continue; }
                case 42:
                    block = 39; continue;
                case 43:
                    o7 = api.n6.q.b1(o7);
                    o8 = ((api.java.util.Collection) o2).iterator();
                case 44:
                    i9 = ((api.java.util.Iterator) o8).hasNext();
                    if (i9 == 0) { block = 49; continue; }
                case 45:
                    o9 = ((api.java.util.Iterator) o8).next();
                    i10 = ((api.java.util.List) o7).contains(o9);
                    if (i10 != 0) { block = 47; continue; }
                case 46:
                    block = 39; continue;
                case 47:
                    ((api.java.util.List) o7).remove(o9);
                    block = 44; continue;
                case 48:
                    o6 = o3;
                case 49:
                    o6 = bridge.Runtime.cast(o6, api.L2.FeaturedDnsServer.class);
                    if (o6 == null) { block = 37; continue; }
                case 50:
                    ((api.w.c) self).setSelectedServer(o6);
                    dnsServer = api.w.c.r;
                    strategy = ((api.w.c) self).localization;
                    strategy = ((api.L2.DnsProvider) o0).e(strategy);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Selected DNS provider: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(strategy);
                    strategy = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.Logger) dnsServer).debug(strategy);
                    return i4;
                case 51:
                    dnsServer = api.g.DnsUpstreamExtensions.a(o2);
                    if (dnsServer != null) { block = 53; continue; }
                case 52:
                    dnsServer = api.w.c.r;
                    strategy = "Received incorrect DNS server name or DNS server type";
                    ((api.F2.Logger) dnsServer).debug(strategy);
                    return i1;
                case 53:
                    i0 = (strategy instanceof api.w.DnsFilteringManager$b$a ? 1 : 0);
                    if (i0 == 0) { block = 55; continue; }
                case 54:
                    strategy = bridge.Runtime.cast(strategy, api.w.DnsFilteringManager$b$a.class);
                    strategy = ((api.w.DnsFilteringManager$b$a) strategy).a();
                    o0 = ((api.w.c) self).dnsServersManager;
                    ((api.K2.DnsServersManager) o0).e(strategy, o2, dnsServer);
                    dnsServer = api.w.c.r;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "DNS server ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(strategy);
                    strategy = " selected";
                    ((api.java.lang.StringBuilder) o0).append(strategy);
                    strategy = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.Logger) dnsServer).debug(strategy);
                    return i4;
                case 55:
                    dnsServer = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) dnsServer).$init();
                    throw (Throwable) dnsServer;
            }
        }
    }

    /** d()Z */
    public static int getUserFiltersEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsFiltersStorage;
                    o0 = ((api.t1.DnsFiltersStorage) o0).d();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }

    /** d2()Ljava/util/List; */
    public static Object d2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l8 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.w.c) self).getDnsFilteringEnabled();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.n6.q.m();
                    return o0;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = api.java.io.File.$allocate();
                    o3 = ((api.w.c) self).context;
                    o3 = ((api.android.content.Context) o3).getFilesDir();
                    o4 = "dns_filters";
                    ((api.java.io.File) o2).$init(o3, o4);
                    ((api.java.io.File) o2).mkdirs();
                    o3 = ((api.w.c) self).getFiltersWithMeta();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 3:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 6; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.g1.DnsFilterWithMeta.class);
                    o6 = ((api.g1.DnsFilterWithMeta) o6).c();
                    i6 = ((api.g1.DnsFilterMeta) o6).a();
                    if (i6 == 0) { block = 3; continue; }
                case 5:
                    ((api.java.util.Collection) o4).add(o5);
                    block = 3; continue;
                case 6:
                    o3 = ((api.java.lang.Iterable) o4).iterator();
                case 7:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 15; continue; }
                case 8:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.g1.DnsFilterWithMeta.class);
                    o5 = api.java.io.File.$allocate();
                    i6 = ((api.g1.DnsFilterWithMeta) o4).b();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "filter_";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(i6);
                    o6 = ".txt";
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    o6 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.java.io.File) o5).$init(o2, o6);
                    o6 = ((api.w.c) self).flmCrud;
                    i7 = ((api.g1.DnsFilterWithMeta) o4).b();
                    o8 = ((api.java.io.File) o5).getAbsolutePath();
                    o9 = "getAbsolutePath(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o9);
                    i6 = ((api.C.FlmFilterCrudDelegate) o6).f(i7, o8);
                    i7 = 0;
                    o7 = null;
                    if (i6 == 0) { block = 11; continue; }
                case 9:
                    i6 = ((api.java.io.File) o5).exists();
                    if (i6 == 0) { block = 11; continue; }
                case 10:
                    o6 = api.com.adguard.dnslibs.proxy.FilterParams.$allocate();
                    i4 = ((api.g1.DnsFilterWithMeta) o4).b();
                    o5 = ((api.java.io.File) o5).getAbsolutePath();
                    ((api.com.adguard.dnslibs.proxy.FilterParams) o6).$init(i4, o5, i7);
                    ((api.java.util.ArrayList) o0).add(o6);
                    block = 7; continue;
                case 11:
                    i6 = ((api.java.io.File) o5).exists();
                    if (i6 == 0) { block = 14; continue; }
                case 12:
                    l8 = ((api.java.io.File) o5).length();
                    l10 = 0L;
                    i6 = Long.compare(l8, l10);
                    if (i6 <= 0) { block = 14; continue; }
                case 13:
                    o6 = api.w.c.r;
                    i8 = ((api.g1.DnsFilterWithMeta) o4).b();
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    o10 = "Reusing existing DNS filter ";
                    ((api.java.lang.StringBuilder) o9).append(o10);
                    ((api.java.lang.StringBuilder) o9).append(i8);
                    o8 = ": rules not available in FLM DB";
                    ((api.java.lang.StringBuilder) o9).append(o8);
                    o8 = ((api.java.lang.StringBuilder) o9).$toString();
                    ((api.F2.Logger) o6).warn(o8);
                    o6 = api.com.adguard.dnslibs.proxy.FilterParams.$allocate();
                    i4 = ((api.g1.DnsFilterWithMeta) o4).b();
                    o5 = ((api.java.io.File) o5).getAbsolutePath();
                    ((api.com.adguard.dnslibs.proxy.FilterParams) o6).$init(i4, o5, i7);
                    ((api.java.util.ArrayList) o0).add(o6);
                    block = 7; continue;
                case 14:
                    o5 = api.w.c.r;
                    i6 = ((api.g1.DnsFilterWithMeta) o4).b();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Skipping DNS filter ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(i6);
                    o6 = ": rules not available on disk";
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    o6 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.F2.Logger) o5).warn(o6);
                    i4 = ((api.g1.DnsFilterWithMeta) o4).b();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    ((api.java.util.List) o1).add(o4);
                    block = 7; continue;
                case 15:
                    i2 = ((api.java.util.Collection) o1).isEmpty();
                    i3 = 1;
                    i2 = i2 ^ i3;
                    if (i2 == 0) { block = 17; continue; }
                case 16:
                    o2 = ((api.w.c) self).threading;
                    o2 = ((api.p2.Threading) o2).getBackground();
                    o4 = api.w.c$e.$allocate();
                    ((api.w.c$e) o4).$init(o1, self);
                    ((api.p2.WorkExecutor$O) o2).a(o4);
                case 17:
                    i1 = ((api.w.c) self).getUserFiltersEnabled();
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    o1 = api.com.adguard.dnslibs.proxy.FilterParams.$allocate();
                    i2 = -1;
                    o4 = ((api.w.c) self).s2();
                    ((api.com.adguard.dnslibs.proxy.FilterParams) o1).$init(i2, o4, i3);
                    ((api.java.util.ArrayList) o0).add(o1);
                case 19:
                    return o0;
            }
        }
    }

    /** e2()LP/c; */
    public static Object e2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null;
        int i1 = 0, i2 = 0, i3 = 0, i14 = 0, i15 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = api.java.io.File.$allocate();
                    o2 = ((api.w.c) o0).context;
                    o2 = ((api.android.content.Context) o2).getFilesDir();
                    o3 = "dns_filters";
                    ((api.java.io.File) o1).$init(o2, o3);
                    ((api.java.io.File) o1).mkdirs();
                    i2 = ((api.w.c) self).getDnsModuleEnabled();
                    o4 = api.java.lang.Boolean.valueOf(i2);
                    i2 = ((api.w.c) self).getDnsFilteringEnabled();
                    o5 = api.java.lang.Boolean.valueOf(i2);
                    o2 = ((api.w.c) o0).dnsServersStorage;
                    o6 = ((api.K2.DnsServersStorage) o2).t0();
                    o8 = ((api.w.c) self).getCustomServers();
                    o2 = ((api.w.c) o0).dnsServersStorage;
                    o9 = ((api.K2.DnsServersStorage) o2).r0();
                    o10 = ((api.w.c) self).getFallbackUpstreamsType();
                    o11 = ((api.w.c) self).getFallbackUpstreams();
                    o12 = ((api.w.c) self).getBootstrapUpstreams();
                    o13 = ((api.w.c) self).getFallbackDomains();
                    i2 = ((api.w.c) self).getDetectSearchDomains();
                    o14 = api.java.lang.Boolean.valueOf(i2);
                    o15 = ((api.w.c) self).getAdBlockRulesBlockingMode();
                    o16 = ((api.w.c) self).getHostsRulesBlockingMode();
                    l2 = ((api.w.c) self).getRequestTimeout();
                    o17 = api.java.lang.Long.valueOf(l2);
                    l2 = ((api.w.c) self).getBlockedResponseTtlSecs();
                    o18 = api.java.lang.Long.valueOf(l2);
                    o19 = ((api.w.c) self).getCustomBlockingIpv4();
                    o20 = ((api.w.c) self).getCustomBlockingIpv6();
                    l2 = ((api.w.c) self).getDnsCacheSize();
                    o21 = api.java.lang.Long.valueOf(l2);
                    i2 = ((api.w.c) self).getUserFiltersEnabled();
                    o22 = api.java.lang.Boolean.valueOf(i2);
                    o23 = ((api.w.c) self).getAllUserRules();
                    o24 = ((api.w.c) self).getDisabledUserRules();
                    o25 = ((api.w.c) self).getBootstrapUpstreamsType();
                    o2 = ((api.w.c) self).Z1();
                    o7 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.n6.q.x(o2, i3);
                    ((api.java.util.ArrayList) o7).$init(i3);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.g1.DnsFilterWithMeta.class);
                    o26 = o2;
                    o2 = api.java.io.File.$allocate();
                    o37 = o15;
                    i15 = ((api.g1.DnsFilterWithMeta) o3).b();
                    o38 = o14;
                    o14 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o14).$init();
                    o39 = o13;
                    o13 = "filter_";
                    ((api.java.lang.StringBuilder) o14).append(o13);
                    ((api.java.lang.StringBuilder) o14).append(i15);
                    o13 = ".txt";
                    ((api.java.lang.StringBuilder) o14).append(o13);
                    o13 = ((api.java.lang.StringBuilder) o14).$toString();
                    ((api.java.io.File) o2).$init(o1, o13);
                    o2 = ((api.java.io.File) o2).getAbsolutePath();
                    o13 = ((api.w.c) o0).flmCrud;
                    i14 = ((api.g1.DnsFilterWithMeta) o3).b();
                    api.kotlin.jvm.internal.Intrinsics.c(o2);
                    ((api.C.FlmFilterCrudDelegate) o13).f(i14, o2);
                    o2 = api.m6.Tuples$t.a(o3, o2);
                    ((api.java.util.Collection) o7).add(o2);
                    o2 = o26;
                    o15 = o37;
                    o14 = o38;
                    o13 = o39;
                    block = 1; continue;
                case 3:
                    o39 = o13;
                    o38 = o14;
                    o37 = o15;
                    i1 = ((api.w.c) self).getBlockEch();
                    o27 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.w.c) self).getTryHttp3ForDoH();
                    o28 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.w.c) self).getEnableServfailOnUpstreamsFailure();
                    o29 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.w.c) self).getEnableFallbackForNonFallbackDomains();
                    o30 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.w.c) self).getEnableUpstreamsValidation();
                    o31 = api.java.lang.Boolean.valueOf(i1);
                    o32 = ((api.w.c) self).getOutboundProxyUpstreams();
                    i1 = ((api.w.c) self).getFilterSecureDnsEnabled();
                    o33 = api.java.lang.Boolean.valueOf(i1);
                    o34 = ((api.w.c) self).getFilterSecureDnsType();
                    i1 = ((api.w.c) self).getPostQuantumCryptographyEnabled();
                    o35 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.w.c) self).getUseSystemDnsResolverForAutomaticDns();
                    o36 = api.java.lang.Boolean.valueOf(i1);
                    o1 = api.P.DnsSettingsImpExData.$allocate();
                    o3 = o1;
                    i2 = 0;
                    o2 = null;
                    o26 = o7;
                    o7 = o2;
                    ((api.P.DnsSettingsImpExData) o3).$init(o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29, o30, o31, o32, o33, o34, o35, o36);
                    return o1;
            }
        }
    }

    /** f2()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public static Object getAdBlockRulesBlockingMode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).A0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.w.DnsFilteringManagerImpl$c.a;
                    o0 = ((api.w.DnsFilteringManagerImpl$c) o0).getAD_BLOCK_RULES_BLOCKING_MODE();
                    o1 = "<get-AD_BLOCK_RULES_BLOCKING_MODE>(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                case 2:
                    return o0;
            }
        }
    }

    /** g1()LL2/b; */
    public static Object getSelectedServer(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsServersStorage;
                    o0 = ((api.K2.DnsServersStorage) o0).t0();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o2 = ((api.w.c) self).dnsServersManager;
                    o2 = ((api.K2.DnsServersManager) o2).i();
                    o3 = ((api.K2.DnsServersManager$c) o2).b();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 2:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 3:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.L2.DnsServer.class);
                    i5 = ((api.L2.DnsServer) o5).getId();
                    if (i5 != i0) { block = 2; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o4 = o1;
                case 6:
                    o4 = bridge.Runtime.cast(o4, api.L2.DnsServer.class);
                    if (o4 != null) { block = 12; continue; }
                case 7:
                    o2 = ((api.K2.DnsServersManager$c) o2).d();
                    o2 = api.n6.q.Z(o2);
                    o3 = api.w.DnsFilteringManagerImpl$f.e;
                    o2 = api.U7.k.s(o2, o3);
                    o2 = ((api.U7.Sequence) o2).iterator();
                case 8:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.L2.FeaturedDnsServer.class);
                    i4 = ((api.L2.DnsServer) o4).getId();
                    if (i4 != i0) { block = 8; continue; }
                case 10:
                    o1 = o3;
                case 11:
                    o1 = bridge.Runtime.cast(o1, api.L2.DnsServer.class);
                    block = 13; continue;
                case 12:
                    o1 = o4;
                case 13:
                    return o1;
            }
        }
    }

    /** g2()Z */
    public static int getBlockEch(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).u0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.w.DnsFilteringManagerImpl$c.a;
                    i0 = ((api.w.DnsFilteringManagerImpl$c) o0).getBLOCK_ECH();
                case 3:
                    return i0;
            }
        }
    }

    /** h2()J */
    public static long getBlockedResponseTtlSecs(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).x0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    block = 3; continue;
                case 2:
                    o0 = api.w.DnsFilteringManagerImpl$c.a;
                    l0 = ((api.w.DnsFilteringManagerImpl$c) o0).getBLOCKED_RESPONSE_TTL_SECS();
                case 3:
                    return l0;
            }
        }
    }

    /** i1(LL2/b;)LL2/a; */
    public static Object i1(Object self, Object server) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "server";
                    api.kotlin.jvm.internal.Intrinsics.f(server, o0);
                    o0 = ((api.w.c) self).getProviders();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.L2.DnsProvider.class);
                    o2 = ((api.L2.DnsProvider) o2).getServers();
                    i3 = (o2 instanceof api.java.util.Collection ? 1 : 0);
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    i3 = ((api.java.util.Collection) o2).isEmpty();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    block = 1; continue;
                case 5:
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 6:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 1; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.L2.FeaturedDnsServer.class);
                    i3 = ((api.L2.DnsServer) o3).getId();
                    i4 = ((api.L2.DnsServer) server).getId();
                    if (i3 != i4) { block = 6; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i1 = 0;
                    o1 = null;
                case 10:
                    o1 = bridge.Runtime.cast(o1, api.L2.DnsProvider.class);
                    return o1;
            }
        }
    }

    /** i2()Ljava/util/List; */
    public static Object getBootstrapUpstreams(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).p0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.w.DnsFilteringManagerImpl$c.a;
                    o0 = ((api.w.DnsFilteringManagerImpl$c) o0).getBOOTSTRAP_UPSTREAMS();
                case 2:
                    return o0;
            }
        }
    }

    /** j0(Ljava/lang/String;)V */
    public static void j0(Object self, Object rule) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "rule";
                        api.kotlin.jvm.internal.Intrinsics.f(rule, o0);
                        o0 = ((api.w.c) self).getDisabledUserRules();
                        o0 = api.n6.q.E0(o0, rule);
                        ((api.w.c) self).setDisabledUserRules(o0);
                        o0 = ((api.w.c) self).getAllUserRules();
                        rule = api.n6.q.E0(o0, rule);
                        ((api.w.c) self).setAllUserRules(rule);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    rule = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) rule;
            }
        }
    }

    /** j2()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType; */
    public static Object getBootstrapUpstreamsType(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).v0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.w.DnsFilteringManagerImpl$c.a;
                    o0 = ((api.w.DnsFilteringManagerImpl$c) o0).getBOOTSTRAP_UPSTREAMS_TYPE();
                case 2:
                    return o0;
            }
        }
    }

    /** k1(LL2/b;)LL2/b; */
    public static Object k1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "server";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.w.c) self).I2(arg1);
                    o1 = api.w.DnsUpstreamsValidationResult$b.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.w.c.r;
                    iA1 = ((api.L2.DnsServer) arg1).getId();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to validate server ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o0).debug(arg1);
                    return o1;
                case 2:
                    o0 = ((api.w.c) self).dnsServersManager;
                    o0 = ((api.K2.DnsServersManager) o0).i();
                    o0 = ((api.K2.DnsServersManager$c) o0).b();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.L2.DnsServer.class);
                    i3 = ((api.L2.DnsServer) o3).getId();
                    i4 = ((api.L2.DnsServer) arg1).getId();
                    if (i3 != i4) { block = 3; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o2 = o1;
                case 7:
                    o2 = bridge.Runtime.cast(o2, api.L2.DnsServer.class);
                    if (o2 == null) { block = 15; continue; }
                case 8:
                    o0 = ((api.w.c) self).dnsServersManager;
                    i2 = ((api.L2.DnsServer) arg1).getId();
                    o3 = ((api.L2.DnsServer) arg1).getName();
                    o4 = ((api.L2.DnsServer) arg1).getUpstreams();
                    ((api.K2.DnsServersManager) o0).p(i2, o3, o4);
                    o0 = ((api.w.c) self).dnsServersManager;
                    o0 = ((api.K2.DnsServersManager) o0).i();
                    o0 = ((api.K2.DnsServersManager$c) o0).b();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 9:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 10:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.L2.DnsServer.class);
                    i3 = ((api.L2.DnsServer) o3).getId();
                    i4 = ((api.L2.DnsServer) arg1).getId();
                    if (i3 != i4) { block = 9; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o2 = o1;
                case 13:
                    o2 = bridge.Runtime.cast(o2, api.L2.DnsServer.class);
                    if (o2 == null) { block = 18; continue; }
                case 14:
                    arg1 = ((api.w.c) self).dnsServersManager;
                    ((api.K2.DnsServersManager) arg1).o(o2);
                    o1 = o2;
                    block = 18; continue;
                case 15:
                    o0 = ((api.w.c) self).dnsServersManager;
                    o1 = ((api.L2.DnsServer) arg1).getName();
                    o2 = ((api.L2.DnsServer) arg1).getUpstreams();
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    o2 = api.n6.q.m();
                case 17:
                    arg1 = ((api.L2.DnsServer) arg1).getType();
                    o1 = ((api.K2.DnsServersManager) o0).e(o1, o2, arg1);
                case 18:
                    return o1;
            }
        }
    }

    /** k2()Ljava/lang/String; */
    public static Object getCustomBlockingIpv4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).t0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.w.DnsFilteringManagerImpl$c.a;
                    o0 = ((api.w.DnsFilteringManagerImpl$c) o0).getCUSTOM_BLOCKING_IPV4();
                    o1 = "<get-CUSTOM_BLOCKING_IPV4>(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                case 2:
                    return o0;
            }
        }
    }

    /** l0()Z */
    public static int getDnsFilteringEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).l0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }

    /** l2()Ljava/lang/String; */
    public static Object getCustomBlockingIpv6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).n0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.w.DnsFilteringManagerImpl$c.a;
                    o0 = ((api.w.DnsFilteringManagerImpl$c) o0).getCUSTOM_BLOCKING_IPV6();
                    o1 = "<get-CUSTOM_BLOCKING_IPV6>(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                case 2:
                    return o0;
            }
        }
    }

    /** m2()Ljava/util/List; */
    public static Object getDefaultOutboundProxyUpstreams(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.w.DnsFilteringManagerImpl$c.a;
        o0 = ((api.w.DnsFilteringManagerImpl$c) o0).getOUTBOUND_PROXY_UPSTREAMS();
        return o0;
    }

    /** n2()Z */
    public static int getDetectSearchDomains(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).F0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.w.DnsFilteringManagerImpl$c.a;
                    i0 = ((api.w.DnsFilteringManagerImpl$c) o0).getDETECT_SEARCH_DOMAINS();
                case 3:
                    return i0;
            }
        }
    }

    /** o2()J */
    public static long getDnsCacheSize(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).C0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    block = 3; continue;
                case 2:
                    o0 = api.w.DnsFilteringManagerImpl$c.a;
                    l0 = ((api.w.DnsFilteringManagerImpl$c) o0).getDNS_CACHE_SIZE();
                case 3:
                    return l0;
            }
        }
    }

    /** p0()Ljava/util/List; */
    public static Object getProviders(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w.c) self).dnsServersManager;
        o0 = ((api.K2.DnsServersManager) o0).i();
        o0 = ((api.K2.DnsServersManager$c) o0).d();
        return o0;
    }

    /** p2()Z */
    public static int getEnableFallbackForNonFallbackDomains(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).o0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.w.DnsFilteringManagerImpl$c.a;
                    i0 = ((api.w.DnsFilteringManagerImpl$c) o0).getENABLE_FALLBACK_FOR_NON_FALLBACK_DOMAINS();
                case 3:
                    return i0;
            }
        }
    }

    /** q2()Z */
    public static int getEnableServfailOnUpstreamsFailure(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).y0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.w.DnsFilteringManagerImpl$c.a;
                    i0 = ((api.w.DnsFilteringManagerImpl$c) o0).getENABLE_SERVFAIL_ON_UPSTREAMS_FAILURE();
                case 3:
                    return i0;
            }
        }
    }

    /** r1(I)V */
    public static void r1(Object self, int id) throws Throwable {
        Object o0 = null;
        o0 = ((api.w.c) self).dnsServersManager;
        ((api.K2.DnsServersManager) o0).n(id);
        return;
    }

    /** r2()Z */
    public static int getEnableUpstreamsValidation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).H0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }

    /** t(Ljava/lang/String;)V */
    public static void t(Object self, Object rule) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "rule";
                        api.kotlin.jvm.internal.Intrinsics.f(rule, o0);
                        o0 = ((api.w.c) self).getAllUserRules();
                        rule = api.n6.q.I0(o0, rule);
                        ((api.w.c) self).setAllUserRules(rule);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    rule = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) rule;
            }
        }
    }

    /** t2()Ljava/util/List; */
    public static Object getFallbackDomains(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).q0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.w.DnsFilteringManagerImpl$c.a;
                    o0 = ((api.w.DnsFilteringManagerImpl$c) o0).getFALLBACK_DOMAINS();
                    o1 = "<get-FALLBACK_DOMAINS>(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                case 2:
                    return o0;
            }
        }
    }

    /** u0(I)Lg1/b; */
    public static Object u0(Object self, int id) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).getFiltersWithMeta();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.g1.DnsFilterWithMeta.class);
                    i2 = ((api.g1.DnsFilterWithMeta) o2).b();
                    if (i2 != id) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.g1.DnsFilterWithMeta.class);
                    return o1;
            }
        }
    }

    /** u2()Ljava/util/List; */
    public static Object getFallbackUpstreams(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).w0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.w.DnsFilteringManagerImpl$c.a;
                    o0 = ((api.w.DnsFilteringManagerImpl$c) o0).getFALLBACK_UPSTREAMS();
                case 2:
                    return o0;
            }
        }
    }

    /** v2()Lcom/adguard/android/storage/DnsFallbackUpstreamsType; */
    public static Object getFallbackUpstreamsType(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).D0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.w.DnsFilteringManagerImpl$c.a;
                    o0 = ((api.w.DnsFilteringManagerImpl$c) o0).getFALLBACK_UPSTREAMS_TYPE();
                case 2:
                    return o0;
            }
        }
    }

    /** w2()Z */
    public static int getFilterSecureDnsEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).G0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
            }
        }
    }

    /** x2()Lcom/adguard/android/storage/FilterSecureDnsType; */
    public static Object getFilterSecureDnsType(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).z0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.w.DnsFilteringManagerImpl$c.a;
                    o0 = ((api.w.DnsFilteringManagerImpl$c) o0).getFILTER_SECURE_DNS_TYPE();
                case 2:
                    return o0;
            }
        }
    }

    /** y2()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public static Object getHostsRulesBlockingMode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).I0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.w.DnsFilteringManagerImpl$c.a;
                    o0 = ((api.w.DnsFilteringManagerImpl$c) o0).getAD_BLOCK_RULES_BLOCKING_MODE();
                    o1 = "<get-AD_BLOCK_RULES_BLOCKING_MODE>(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                case 2:
                    return o0;
            }
        }
    }

    /** z2()Ljava/util/List; */
    public static Object getOutboundProxyUpstreams(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w.c) self).dnsSettingsStorage;
                    o0 = ((api.t1.DnsSettingsStorage) o0).E0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.n6.q.m();
                case 2:
                    return o0;
            }
        }
    }
}
