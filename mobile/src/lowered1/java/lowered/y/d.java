package lowered.y;

/** DnsFilteringManagerImpl.kt (y.d) */
public final class d {
    /** Ly/d$b; */
    public static Object q;
    /** LC3/n; */
    public static Object r;
    /** Landroid/content/Context; */
    public Object context;
    /** LE1/l; */
    public Object dnsSettingsStorage;
    /** LE1/i; */
    public Object dnsFiltersStorage;
    /** LH3/f; */
    public Object dnsServersStorage;
    /** Lm/b; */
    public Object automationManager;
    /** LF5/f; */
    public Object localization;
    /** Lm3/e; */
    public Object bus;
    /** LH3/d; */
    public Object dnsServersManager;
    /** LE/d; */
    public Object flmCrud;
    /** LE/f; */
    public Object flmUpdate;
    /** Lw3/b; */
    public Object routingProvider;
    /** LH3/g; */
    public Object dnsValidator;
    /** Lm3/N; */
    public Object threading;
    /** Ly/d$d; */
    public Object dnsFilteringAutomatableModuleAssistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.y.DnsFilteringManagerImpl$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.y.DnsFilteringManagerImpl$b) o0).$init(o1);
        api.y.d.q = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.y.d.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.y.d.r = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LE1/l;LE1/i;LH3/f;Lm/b;LF5/f;Lm3/e;LH3/d;LE/d;LE/f;Lw3/b;LH3/g;Lm3/N;)V */
    public static void initialize(Object self, Object context, Object dnsSettingsStorage, Object dnsFiltersStorage, Object dnsServersStorage, Object automationManager, Object localization, Object bus, Object dnsServersManager, Object flmCrud, Object flmUpdate, Object routingProvider, Object dnsValidator, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "dnsSettingsStorage";
        api.kotlin.jvm.internal.Intrinsics.g(dnsSettingsStorage, o0);
        o0 = "dnsFiltersStorage";
        api.kotlin.jvm.internal.Intrinsics.g(dnsFiltersStorage, o0);
        o0 = "dnsServersStorage";
        api.kotlin.jvm.internal.Intrinsics.g(dnsServersStorage, o0);
        o0 = "automationManager";
        api.kotlin.jvm.internal.Intrinsics.g(automationManager, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.g(localization, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "dnsServersManager";
        api.kotlin.jvm.internal.Intrinsics.g(dnsServersManager, o0);
        o0 = "flmCrud";
        api.kotlin.jvm.internal.Intrinsics.g(flmCrud, o0);
        o0 = "flmUpdate";
        api.kotlin.jvm.internal.Intrinsics.g(flmUpdate, o0);
        o0 = "routingProvider";
        api.kotlin.jvm.internal.Intrinsics.g(routingProvider, o0);
        o0 = "dnsValidator";
        api.kotlin.jvm.internal.Intrinsics.g(dnsValidator, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.y.d) self).context = context;
        ((api.y.d) self).dnsSettingsStorage = dnsSettingsStorage;
        ((api.y.d) self).dnsFiltersStorage = dnsFiltersStorage;
        ((api.y.d) self).dnsServersStorage = dnsServersStorage;
        ((api.y.d) self).automationManager = automationManager;
        ((api.y.d) self).localization = localization;
        ((api.y.d) self).bus = bus;
        ((api.y.d) self).dnsServersManager = dnsServersManager;
        ((api.y.d) self).flmCrud = flmCrud;
        ((api.y.d) self).flmUpdate = flmUpdate;
        ((api.y.d) self).routingProvider = routingProvider;
        ((api.y.d) self).dnsValidator = dnsValidator;
        ((api.y.d) self).threading = threading;
        context = api.y.DnsFilteringManagerImpl$d.$allocate();
        ((api.y.DnsFilteringManagerImpl$d) context).$init(self);
        ((api.y.d) self).dnsFilteringAutomatableModuleAssistant = context;
        context = ((api.m3.Threading) threading).getBackground();
        dnsSettingsStorage = api.y.DnsFilteringManagerImpl$a$d$a.$allocate();
        ((api.y.DnsFilteringManagerImpl$a$d$a) dnsSettingsStorage).$init(self);
        ((api.m3.WorkExecutor$P) context).d(dnsSettingsStorage);
        return;
    }

    /** A5(Ly/d;)LE/f; */
    public static Object A5(Object arg1) throws Throwable {
        arg1 = ((api.y.d) arg1).flmUpdate;
        return arg1;
    }

    /** Ab()Ljava/lang/String; */
    public static Object Ab(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = ((api.y.d) self).getAllUserRules();
        o1 = ((api.y.d) self).getDisabledUserRules();
        o1 = api.f7.q.d1(o1);
        o2 = api.f7.q.D0(o0, o1);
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
        o0 = api.f7.q.u0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
        return o0;
    }

    /** D(Ly/d;Ljava/lang/String;J)Z */
    public static int D(Object arg1, Object arg2, long arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.y.d) arg1).wb(arg2, arg3);
        return iA0;
    }

    /** Eb(Ljava/util/List;)V */
    public static void setAllUserRules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.d) self).dnsFiltersStorage;
        ((api.E1.DnsFiltersStorage) o0).f(arg1);
        return;
    }

    /** K1(Ly/d;)Lm3/e; */
    public static Object K1(Object arg1) throws Throwable {
        arg1 = ((api.y.d) arg1).bus;
        return arg1;
    }

    /** Kb(Ljava/util/List;)V */
    public static void setDisabledUserRules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.d) self).dnsFiltersStorage;
        ((api.E1.DnsFiltersStorage) o0).g(arg1);
        return;
    }

    /** N6(Ly/d;)V */
    public static void N6(Object arg1) throws Throwable {
        ((api.y.d) arg1).Bb();
        return;
    }

    /** O2(Ly/d;)Ly/d$d; */
    public static Object O2(Object arg1) throws Throwable {
        arg1 = ((api.y.d) arg1).dnsFilteringAutomatableModuleAssistant;
        return arg1;
    }

    /** R0(Ly/d;Ljava/lang/String;Ly/c$c;)Z */
    public static int R0(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.y.d) arg1).xb(arg2, arg3);
        return iA0;
    }

    /** S2(Ly/d;)LH3/g; */
    public static Object S2(Object arg1) throws Throwable {
        arg1 = ((api.y.d) arg1).dnsValidator;
        return arg1;
    }

    /** T9()Ljava/util/List; */
    public static Object T9(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).flmCrud;
                    o0 = ((api.E.FlmFilterCrudDelegate) o0).j();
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
                    o0 = api.E.FlmModelMapper.f(o1);
                    return o0;
            }
        }
    }

    /** U0(Ly/d;)Lm/b; */
    public static Object U0(Object arg1) throws Throwable {
        arg1 = ((api.y.d) arg1).automationManager;
        return arg1;
    }

    /** c2()Ly/d$b; */
    public static Object c2() throws Throwable {
        Object o0 = null;
        o0 = api.y.d.q;
        return o0;
    }

    /** e2(Ly/d;)Landroid/content/Context; */
    public static Object e2(Object arg1) throws Throwable {
        arg1 = ((api.y.d) arg1).context;
        return arg1;
    }

    /** s6()LC3/n; */
    public static Object s6() throws Throwable {
        Object o0 = null;
        o0 = api.y.d.r;
        return o0;
    }

    /** z(Ly/d;Z)Z */
    public static int z(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.y.d) arg1).fa(arg2);
        return iA0;
    }

    /** A0()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType; */
    public static Object getBootstrapUpstreamsType(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).A0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y.DnsFilteringManagerImpl$c.a;
                    o0 = ((api.y.DnsFilteringManagerImpl$c) o0).getBOOTSTRAP_UPSTREAMS_TYPE();
                case 2:
                    return o0;
            }
        }
    }

    /** A7()V */
    public static void A7(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).H3(o1);
        return;
    }

    /** B()Ljava/lang/String; */
    public static Object getCustomBlockingIpv6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).B();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y.DnsFilteringManagerImpl$c.a;
                    o0 = ((api.y.DnsFilteringManagerImpl$c) o0).getCUSTOM_BLOCKING_IPV6();
                    o1 = "<get-CUSTOM_BLOCKING_IPV6>(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                case 2:
                    return o0;
            }
        }
    }

    /** B1()Lcom/adguard/android/storage/FilterSecureDnsType; */
    public static Object getFilterSecureDnsType(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).B1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y.DnsFilteringManagerImpl$c.a;
                    o0 = ((api.y.DnsFilteringManagerImpl$c) o0).getFILTER_SECURE_DNS_TYPE();
                case 2:
                    return o0;
            }
        }
    }

    /** Bb()V */
    public static void Bb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.y.d) self).bus;
        o1 = api.e4.StorageChanged.$allocate();
        o2 = api.z1.StorageKey.DnsFiltersMeta;
        ((api.e4.StorageChanged) o1).$init(o2);
        o2 = api.e4.StorageChanged.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        ((api.m3.Bus$e) o0).a(o2, o1);
        return;
    }

    /** C0()Z */
    public static int C0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.y.d) self).getDisabledUserRules();
                        i0 = ((api.java.util.List) o0).size();
                        o1 = ((api.y.d) self).getAllUserRules();
                        i1 = ((api.java.util.List) o1).size();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    try {
                        o0 = ((api.y.d) self).getAllUserRules();
                        ((api.y.d) self).setDisabledUserRules(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    i0 = 1;
                    return i0;
                case 6:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** C5()Z */
    public static int getSystemResolverUsedForAutomaticDns(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.y.d) self).getUseSystemDnsResolverForAutomaticDns();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = api.k3.AndroidVersion.a;
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidQOrNewer();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.y.d) self).routingProvider;
                    i0 = ((api.w3.LocalVpnRoutingProvider) o0).s0();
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

    /** C6()V */
    public static void C6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).W0(o1);
        return;
    }

    /** C7(LT/c;)V */
    public static void C7(Object self, Object params) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i8 = 0, i9 = 0;
        long l0 = 0L, l2 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.Intrinsics.g(params, o0);
                    o0 = ((api.T.DnsSettingsImpExData) params).getDnsModuleEnabled();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).getDnsModuleEnabled();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.y.d) self).setDnsModuleEnabled(i0);
                case 3:
                    o0 = ((api.T.DnsSettingsImpExData) params).getDnsFilteringEnabled();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).getDnsFilteringEnabled();
                    if (i1 == i0) { block = 6; continue; }
                case 5:
                    ((api.y.d) self).setDnsFilteringEnabled(i0);
                case 6:
                    o0 = ((api.T.DnsSettingsImpExData) params).getSelectedServerId();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = ((api.y.d) self).dnsServersStorage;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.H3.DnsServersStorage) o1).v3(o0);
                case 8:
                    o0 = ((api.T.DnsSettingsImpExData) params).getSelectedServerId();
                    if (o0 != null) { block = 12; continue; }
                case 9:
                    o0 = ((api.T.DnsSettingsImpExData) params).getSelectedServer();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    o1 = ((api.y.d) self).getSelectedServer();
                    o2 = ((api.C5.OptionalHolder) o0).a();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I3.DnsServer.class);
                    ((api.y.d) self).setSelectedServer(o0);
                case 12:
                    o0 = ((api.T.DnsSettingsImpExData) params).getCustomServers();
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    o1 = ((api.y.d) self).getCustomServers();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 15; continue; }
                case 14:
                    ((api.y.d) self).setCustomServers(o0);
                case 15:
                    o0 = ((api.T.DnsSettingsImpExData) params).getFallbackUpstreamsType();
                    if (o0 == null) { block = 18; continue; }
                case 16:
                    o1 = ((api.y.d) self).getFallbackUpstreamsType();
                    if (o1 == o0) { block = 18; continue; }
                case 17:
                    ((api.y.d) self).setFallbackUpstreamsType(o0);
                case 18:
                    o0 = ((api.T.DnsSettingsImpExData) params).getFallbackUpstreams();
                    if (o0 == null) { block = 21; continue; }
                case 19:
                    o1 = ((api.y.d) self).getFallbackUpstreams();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 21; continue; }
                case 20:
                    ((api.y.d) self).setFallbackUpstreams(o0);
                case 21:
                    o0 = ((api.T.DnsSettingsImpExData) params).getBootstrapUpstreams();
                    if (o0 == null) { block = 24; continue; }
                case 22:
                    o1 = ((api.y.d) self).getBootstrapUpstreams();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    ((api.y.d) self).setBootstrapUpstreams(o0);
                case 24:
                    o0 = ((api.T.DnsSettingsImpExData) params).getDnsBootstrapUpstreamsType();
                    if (o0 == null) { block = 27; continue; }
                case 25:
                    o1 = ((api.y.d) self).getBootstrapUpstreamsType();
                    if (o1 == o0) { block = 27; continue; }
                case 26:
                    ((api.y.d) self).setBootstrapUpstreamsType(o0);
                case 27:
                    o0 = ((api.T.DnsSettingsImpExData) params).getFallbackDomains();
                    if (o0 == null) { block = 30; continue; }
                case 28:
                    o1 = ((api.y.d) self).getFallbackDomains();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 30; continue; }
                case 29:
                    ((api.y.d) self).setFallbackDomains(o0);
                case 30:
                    o0 = ((api.T.DnsSettingsImpExData) params).getDetectSearchDomains();
                    if (o0 == null) { block = 33; continue; }
                case 31:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).getDetectSearchDomains();
                    if (i1 == i0) { block = 33; continue; }
                case 32:
                    ((api.y.d) self).setDetectSearchDomains(i0);
                case 33:
                    o0 = ((api.T.DnsSettingsImpExData) params).getAdBlockRulesBlockingMode();
                    if (o0 == null) { block = 36; continue; }
                case 34:
                    o1 = ((api.y.d) self).getAdBlockRulesBlockingMode();
                    if (o1 == o0) { block = 36; continue; }
                case 35:
                    ((api.y.d) self).setAdBlockRulesBlockingMode(o0);
                case 36:
                    o0 = ((api.T.DnsSettingsImpExData) params).getHostsRulesBlockingMode();
                    if (o0 == null) { block = 39; continue; }
                case 37:
                    o1 = ((api.y.d) self).getHostsRulesBlockingMode();
                    if (o1 == o0) { block = 39; continue; }
                case 38:
                    ((api.y.d) self).setHostsRulesBlockingMode(o0);
                case 39:
                    o0 = ((api.T.DnsSettingsImpExData) params).getRequestTimeout();
                    if (o0 == null) { block = 42; continue; }
                case 40:
                    l0 = ((api.java.lang.Number) o0).longValue();
                    l2 = ((api.y.d) self).getRequestTimeout();
                    i2 = Long.compare(l2, l0);
                    if (i2 == 0) { block = 42; continue; }
                case 41:
                    o0 = api.java.lang.Long.valueOf(l0);
                    ((api.y.d) self).Nb(o0);
                case 42:
                    o0 = ((api.T.DnsSettingsImpExData) params).getBlockedResponseTtlSecs();
                    if (o0 == null) { block = 45; continue; }
                case 43:
                    l0 = ((api.java.lang.Number) o0).longValue();
                    l2 = ((api.y.d) self).getBlockedResponseTtlSecs();
                    i2 = Long.compare(l2, l0);
                    if (i2 == 0) { block = 45; continue; }
                case 44:
                    o0 = api.java.lang.Long.valueOf(l0);
                    ((api.y.d) self).Fb(o0);
                case 45:
                    o0 = ((api.T.DnsSettingsImpExData) params).getCustomBlockingIpv4();
                    if (o0 == null) { block = 48; continue; }
                case 46:
                    o1 = ((api.y.d) self).getCustomBlockingIpv4();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 48; continue; }
                case 47:
                    ((api.y.d) self).setCustomBlockingIpv4(o0);
                case 48:
                    o0 = ((api.T.DnsSettingsImpExData) params).getCustomBlockingIpv6();
                    if (o0 == null) { block = 51; continue; }
                case 49:
                    o1 = ((api.y.d) self).getCustomBlockingIpv6();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 51; continue; }
                case 50:
                    ((api.y.d) self).setCustomBlockingIpv6(o0);
                case 51:
                    o0 = ((api.T.DnsSettingsImpExData) params).getDnsCacheSize();
                    if (o0 == null) { block = 54; continue; }
                case 52:
                    l0 = ((api.java.lang.Number) o0).longValue();
                    l2 = ((api.y.d) self).getDnsCacheSize();
                    i2 = Long.compare(l2, l0);
                    if (i2 == 0) { block = 54; continue; }
                case 53:
                    o0 = api.java.lang.Long.valueOf(l0);
                    ((api.y.d) self).Lb(o0);
                case 54:
                    o0 = ((api.T.DnsSettingsImpExData) params).getUserFiltersEnabled();
                    if (o0 == null) { block = 57; continue; }
                case 55:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).getUserFiltersEnabled();
                    if (i1 == i0) { block = 57; continue; }
                case 56:
                    ((api.y.d) self).setUserFiltersEnabled(i0);
                case 57:
                    o0 = ((api.T.DnsSettingsImpExData) params).getAllUserRules();
                    if (o0 == null) { block = 60; continue; }
                case 58:
                    o1 = ((api.y.d) self).getAllUserRules();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 60; continue; }
                case 59:
                    ((api.y.d) self).setAllUserRules(o0);
                case 60:
                    o0 = ((api.T.DnsSettingsImpExData) params).getDisabledUserRules();
                    if (o0 == null) { block = 63; continue; }
                case 61:
                    o1 = ((api.y.d) self).getDisabledUserRules();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 63; continue; }
                case 62:
                    ((api.y.d) self).setDisabledUserRules(o0);
                case 63:
                    o0 = ((api.T.DnsSettingsImpExData) params).getBlockEch();
                    if (o0 == null) { block = 66; continue; }
                case 64:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).getBlockEch();
                    if (i1 == i0) { block = 66; continue; }
                case 65:
                    ((api.y.d) self).setBlockEch(i0);
                case 66:
                    o0 = ((api.T.DnsSettingsImpExData) params).getTryHttp3ForDoH();
                    if (o0 == null) { block = 69; continue; }
                case 67:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).getTryHttp3ForDoH();
                    if (i1 == i0) { block = 69; continue; }
                case 68:
                    ((api.y.d) self).setTryHttp3ForDoH(i0);
                case 69:
                    o0 = ((api.T.DnsSettingsImpExData) params).getEnableServfailOnUpstreamsFailure();
                    if (o0 == null) { block = 72; continue; }
                case 70:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).getEnableServfailOnUpstreamsFailure();
                    if (i1 == i0) { block = 72; continue; }
                case 71:
                    ((api.y.d) self).setEnableServfailOnUpstreamsFailure(i0);
                case 72:
                    o0 = ((api.T.DnsSettingsImpExData) params).getEnableFallbackForNonFallbackDomains();
                    if (o0 == null) { block = 75; continue; }
                case 73:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).getEnableFallbackForNonFallbackDomains();
                    if (i1 == i0) { block = 75; continue; }
                case 74:
                    ((api.y.d) self).setEnableFallbackForNonFallbackDomains(i0);
                case 75:
                    o0 = ((api.T.DnsSettingsImpExData) params).getEnableUpstreamsValidation();
                    if (o0 == null) { block = 78; continue; }
                case 76:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).getEnableUpstreamsValidation();
                    if (i1 == i0) { block = 78; continue; }
                case 77:
                    ((api.y.d) self).setEnableUpstreamsValidation(i0);
                case 78:
                    o0 = ((api.T.DnsSettingsImpExData) params).getOutboundProxyUpstreams();
                    if (o0 == null) { block = 81; continue; }
                case 79:
                    o1 = ((api.y.d) self).getOutboundProxyUpstreams();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 81; continue; }
                case 80:
                    ((api.y.d) self).setOutboundProxyUpstreams(o0);
                case 81:
                    o0 = ((api.T.DnsSettingsImpExData) params).getFilterSecureDnsType();
                    if (o0 == null) { block = 84; continue; }
                case 82:
                    o1 = ((api.y.d) self).getFilterSecureDnsType();
                    if (o1 == o0) { block = 84; continue; }
                case 83:
                    ((api.y.d) self).setFilterSecureDnsType(o0);
                case 84:
                    o0 = ((api.T.DnsSettingsImpExData) params).getFilterSecureDnsEnabled();
                    if (o0 == null) { block = 87; continue; }
                case 85:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).getFilterSecureDnsEnabled();
                    if (i1 == i0) { block = 87; continue; }
                case 86:
                    ((api.y.d) self).setFilterSecureDnsEnabled(i0);
                case 87:
                    o0 = ((api.T.DnsSettingsImpExData) params).getPostQuantumCryptographyEnabled();
                    if (o0 == null) { block = 90; continue; }
                case 88:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).getPostQuantumCryptographyEnabled();
                    if (i1 == i0) { block = 90; continue; }
                case 89:
                    ((api.y.d) self).setPostQuantumCryptographyEnabled(i0);
                case 90:
                    o0 = ((api.T.DnsSettingsImpExData) params).getUseSystemDnsResolverForAutomaticDns();
                    if (o0 == null) { block = 93; continue; }
                case 91:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).getUseSystemDnsResolverForAutomaticDns();
                    if (i1 == i0) { block = 93; continue; }
                case 92:
                    ((api.y.d) self).setUseSystemDnsResolverForAutomaticDns(i0);
                case 93:
                    o0 = ((api.T.DnsSettingsImpExData) params).getPreferredServersByUser();
                    if (o0 == null) { block = 96; continue; }
                case 94:
                    o1 = ((api.y.d) self).dnsServersStorage;
                    o1 = ((api.H3.DnsServersStorage) o1).w3();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o0);
                    if (i1 != 0) { block = 96; continue; }
                case 95:
                    o1 = ((api.y.d) self).dnsServersStorage;
                    ((api.H3.DnsServersStorage) o1).A3(o0);
                case 96:
                    params = ((api.T.DnsSettingsImpExData) params).getFiltersWithPaths();
                    if (params == null) { block = 126; continue; }
                case 97:
                    o0 = ((api.y.d) self).getFiltersWithMeta();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 98:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 101; continue; }
                case 99:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.o1.DnsFilterWithMeta.class);
                    o3 = ((api.o1.DnsFilterWithMeta) o3).a();
                    i3 = ((api.y.d) self).S7(o3);
                    if (i3 == 0) { block = 98; continue; }
                case 100:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 98; continue;
                case 101:
                    o0 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o1, i2);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 102:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 104; continue; }
                case 103:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.o1.DnsFilterWithMeta.class);
                    i2 = ((api.o1.DnsFilterWithMeta) o2).b();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 102; continue;
                case 104:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 106; continue; }
                case 105:
                    o1 = ((api.y.d) self).flmCrud;
                    ((api.E.FlmFilterCrudDelegate) o1).b(o0);
                case 106:
                    params = ((api.java.lang.Iterable) params).iterator();
                case 107:
                    i0 = ((api.java.util.Iterator) params).hasNext();
                    if (i0 == 0) { block = 126; continue; }
                case 108:
                    o0 = ((api.java.util.Iterator) params).next();
                    o0 = bridge.Runtime.cast(o0, api.e7.Tuples$n.class);
                    o1 = ((api.e7.Tuples$n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.o1.DnsFilterWithMeta.class);
                    o0 = ((api.e7.Tuples$n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o2 = ((api.o1.DnsFilterWithMeta) o1).a();
                    i2 = ((api.y.d) self).S7(o2);
                    if (i2 == 0) { block = 125; continue; }
                case 109:
                    o3 = ((api.y.d) self).flmCrud;
                    o2 = ((api.o1.DnsFilterWithMeta) o1).a();
                    o2 = ((api.p1.Filter) o2).getSubscriptionUrl();
                    if (o2 != null) { block = 111; continue; }
                case 110:
                    o2 = "";
                case 111:
                    o4 = o2;
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 113; continue; }
                case 112:
                    o5 = api.java.io.File.$allocate();
                    ((api.java.io.File) o5).$init(o0);
                    block = 114; continue;
                case 113:
                    o5 = o2;
                case 114:
                    o0 = ((api.o1.DnsFilterWithMeta) o1).a();
                    o0 = ((api.p1.Filter) o0).getLastTimeDownloaded();
                    if (o0 == null) { block = 116; continue; }
                case 115:
                    l6 = ((api.java.util.Date) o0).getTime();
                    i0 = 1000;
                    l8 = (long) i0;
                    l6 = l6 / l8;
                    block = 117; continue;
                case 116:
                    l6 = 0L;
                case 117:
                    o0 = ((api.o1.DnsFilterWithMeta) o1).c();
                    i8 = ((api.o1.DnsFilterMeta) o0).a();
                    o0 = ((api.o1.DnsFilterWithMeta) o1).a();
                    o0 = ((api.p1.Filter) o0).getName();
                    i9 = ((api.java.lang.CharSequence) o0).length();
                    if (i9 <= 0) { block = 119; continue; }
                case 118:
                    o10 = o0;
                    block = 120; continue;
                case 119:
                    o10 = o2;
                case 120:
                    o0 = ((api.o1.DnsFilterWithMeta) o1).a();
                    o0 = ((api.p1.Filter) o0).getDescription();
                    if (o0 == null) { block = 123; continue; }
                case 121:
                    i1 = ((api.java.lang.CharSequence) o0).length();
                    if (i1 <= 0) { block = 123; continue; }
                case 122:
                    o11 = o0;
                    block = 124; continue;
                case 123:
                    o11 = o2;
                case 124:
                    i9 = 0;
                    o9 = null;
                    ((api.E.FlmFilterCrudDelegate) o3).r(o4, o5, l6, i8, i9, o10, o11);
                    block = 107; continue;
                case 125:
                    o0 = ((api.y.d) self).flmCrud;
                    i2 = ((api.o1.DnsFilterWithMeta) o1).b();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o2 = api.f7.q.e(o2);
                    o1 = ((api.o1.DnsFilterWithMeta) o1).c();
                    i1 = ((api.o1.DnsFilterMeta) o1).a();
                    ((api.E.FlmFilterCrudDelegate) o0).c(o2, i1);
                    block = 107; continue;
                case 126:
                    return;
            }
        }
    }

    /** C8()V */
    public static void C8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).R3(o1);
        return;
    }

    /** Ca()V */
    public static void Ca(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).e1(o1);
        return;
    }

    /** Cb(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)Z */
    public static int Cb(Object self, Object value, Object write) throws Throwable {
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (value == null) { block = 3; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) value).longValue();
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 > 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    value = null;
                    return iA1;
                case 3:
                    ((api.kotlin.jvm.functions.Function1) write).invoke(value);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** D0()Z */
    public static int D0(Object self) throws Throwable {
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
                        o0 = ((api.y.d) self).getAllUserRules();
                        i0 = ((api.java.util.List) o0).isEmpty();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    try {
                        o0 = api.f7.q.m();
                        ((api.y.d) self).setAllUserRules(o0);
                        o0 = api.f7.q.m();
                        ((api.y.d) self).setDisabledUserRules(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    i0 = 1;
                    return i0;
                case 6:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** D4(Ljava/util/List;)Z */
    public static int D4(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, o0);
        o0 = api.y.DnsFilteringManagerImpl$p.$allocate();
        ((api.y.DnsFilteringManagerImpl$p) o0).$init(self);
        o1 = api.y.DnsFilteringManagerImpl$q.$allocate();
        ((api.y.DnsFilteringManagerImpl$q) o1).$init(self);
        iA1 = ((api.y.d) self).Ob(value, o0, o1);
        return iA1;
    }

    /** D7()LI3/b; */
    public static Object getSelectedServer(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsServersStorage;
                    o0 = ((api.H3.DnsServersStorage) o0).y3();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o2 = ((api.y.d) self).dnsServersManager;
                    o2 = ((api.H3.DnsServersManager) o2).k();
                    o3 = ((api.H3.DnsServersManager$c) o2).b();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 2:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 3:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.I3.DnsServer.class);
                    i5 = ((api.I3.DnsServer) o5).getId();
                    if (i5 != i0) { block = 2; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o4 = o1;
                case 6:
                    o4 = bridge.Runtime.cast(o4, api.I3.DnsServer.class);
                    if (o4 != null) { block = 12; continue; }
                case 7:
                    o2 = ((api.H3.DnsServersManager$c) o2).d();
                    o2 = api.f7.q.Z(o2);
                    o3 = api.y.DnsFilteringManagerImpl$g.e;
                    o2 = api.M8.k.s(o2, o3);
                    o2 = ((api.M8.Sequence) o2).iterator();
                case 8:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.I3.FeaturedDnsServer.class);
                    i4 = ((api.I3.DnsServer) o4).getId();
                    if (i4 != i0) { block = 8; continue; }
                case 10:
                    o1 = o3;
                case 11:
                    o1 = bridge.Runtime.cast(o1, api.I3.DnsServer.class);
                    block = 13; continue;
                case 12:
                    o1 = o4;
                case 13:
                    return o1;
            }
        }
    }

    /** Db()V */
    public static void Db(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).flmCrud;
                    o0 = ((api.E.FlmFilterCrudDelegate) o0).j();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.flm.protobuf.StoredFilterMetadata.class);
                    i2 = ((api.com.adguard.flm.protobuf.StoredFilterMetadata) o2).getId();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    i4 = -2147483648;
                    if (i3 == i4) { block = 4; continue; }
                case 6:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 4; continue;
                case 7:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    i2 = 1;
                    i1 = i1 ^ i2;
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.y.d) self).flmCrud;
                    i3 = 0;
                    o3 = null;
                    ((api.E.FlmFilterCrudDelegate) o1).c(o0, i3);
                case 9:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 10:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 13; continue; }
                case 11:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                    i4 = ((api.java.lang.Number) o4).intValue();
                    o5 = api.D.FilteringDefaults.a;
                    o5 = ((api.D.FilteringDefaults) o5).getDnsFilterListIds();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    i4 = ((api.java.util.List) o5).contains(o4);
                    if (i4 == 0) { block = 10; continue; }
                case 12:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 10; continue;
                case 13:
                    i0 = ((api.java.util.Collection) o1).isEmpty();
                    i0 = i0 ^ i2;
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    o0 = ((api.y.d) self).flmCrud;
                    ((api.E.FlmFilterCrudDelegate) o0).c(o1, i2);
                case 15:
                    ((api.y.d) self).Bb();
                    return;
            }
        }
    }

    /** E1(Ljava/lang/String;)V */
    public static void E1(Object self, Object rule) throws Throwable {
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
                        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
                        o0 = ((api.y.d) self).getDisabledUserRules();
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
                        o0 = ((api.y.d) self).getDisabledUserRules();
                        rule = api.f7.q.E0(o0, rule);
                        ((api.y.d) self).setDisabledUserRules(rule);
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

    /** E3()Z */
    public static int getPostQuantumCryptographyEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).E3();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.y.DnsFilteringManagerImpl$c.a;
                    i0 = ((api.y.DnsFilteringManagerImpl$c) o0).getPOST_QUANTUM_CRYPTOGRAPHY_ENABLED();
                case 3:
                    return i0;
            }
        }
    }

    /** E5()V */
    public static void E5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).S3(o1);
        return;
    }

    /** F3(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V */
    public static void setFallbackUpstreamsType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.y.d) self).dnsSettingsStorage;
        ((api.E1.DnsSettingsStorage) o0).F3(arg1);
        return;
    }

    /** Fb(Ljava/lang/Long;)V */
    public static void Fb(Object self, Object value) throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    if (value != null) { block = 2; continue; }
                case 1:
                    value = api.y.DnsFilteringManagerImpl$c.a;
                    l1 = ((api.y.DnsFilteringManagerImpl$c) value).getBLOCKED_RESPONSE_TTL_SECS();
                    value = api.java.lang.Long.valueOf(l1);
                case 2:
                    ((api.E1.DnsSettingsStorage) o0).S3(value);
                    return;
            }
        }
    }

    /** G()Z */
    public static int getEnableFallbackForNonFallbackDomains(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).G();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.y.DnsFilteringManagerImpl$c.a;
                    i0 = ((api.y.DnsFilteringManagerImpl$c) o0).getENABLE_FALLBACK_FOR_NON_FALLBACK_DOMAINS();
                case 3:
                    return i0;
            }
        }
    }

    /** G1()Ly/c$d; */
    public static Object G1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.y.DnsFilteringManager$d.$allocate();
        i1 = 2;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o1 = api.y.DnsFilteringManager$a.a(self, i3, i3, i1, o2);
        ((api.y.DnsFilteringManager$d) o0).$init(o1);
        return o0;
    }

    /** Gb(Ljava/util/List;)V */
    public static void setBootstrapUpstreams(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.y.d) self).dnsSettingsStorage;
        ((api.E1.DnsSettingsStorage) o0).N3(arg1);
        return;
    }

    /** H9(Ljava/lang/Long;)Z */
    public static int H9(Object self, Object value) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.y.DnsFilteringManagerImpl$s.$allocate();
        ((api.y.DnsFilteringManagerImpl$s) o0).$init(self);
        iA1 = ((api.y.d) self).Cb(value, o0);
        return iA1;
    }

    /** Hb(Ljava/lang/String;)V */
    public static void setCustomBlockingIpv4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    i1 = ((api.java.lang.CharSequence) arg1).length();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.y.DnsFilteringManagerImpl$c.a;
                    arg1 = ((api.y.DnsFilteringManagerImpl$c) arg1).getCUSTOM_BLOCKING_IPV4();
                case 2:
                    ((api.E1.DnsSettingsStorage) o0).H3(arg1);
                    return;
            }
        }
    }

    /** I5()V */
    public static void I5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).O3(o1);
        return;
    }

    /** Ib(Ljava/lang/String;)V */
    public static void setCustomBlockingIpv6(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    i1 = ((api.java.lang.CharSequence) arg1).length();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.y.DnsFilteringManagerImpl$c.a;
                    arg1 = ((api.y.DnsFilteringManagerImpl$c) arg1).getCUSTOM_BLOCKING_IPV6();
                case 2:
                    ((api.E1.DnsSettingsStorage) o0).X3(arg1);
                    return;
            }
        }
    }

    /** J0()Ljava/util/List; */
    public static Object getFallbackUpstreams(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).J0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y.DnsFilteringManagerImpl$c.a;
                    o0 = ((api.y.DnsFilteringManagerImpl$c) o0).getFALLBACK_UPSTREAMS();
                case 2:
                    return o0;
            }
        }
    }

    /** J1()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public static Object getAdBlockRulesBlockingMode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).J1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y.DnsFilteringManagerImpl$c.a;
                    o0 = ((api.y.DnsFilteringManagerImpl$c) o0).getAD_BLOCK_RULES_BLOCKING_MODE();
                    o1 = "<get-AD_BLOCK_RULES_BLOCKING_MODE>(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                case 2:
                    return o0;
            }
        }
    }

    /** J6(LI3/b;I)V */
    public static void J6(Object self, Object server, int position) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "server";
        api.kotlin.jvm.internal.Intrinsics.g(server, o0);
        o0 = ((api.y.d) self).dnsServersManager;
        i1 = 0;
        o1 = null;
        ((api.H3.DnsServersManager) o0).g(server, position, i1);
        return;
    }

    /** J9(Ly/f;)V */
    public static void J9(Object self, Object dnsSettings) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dnsSettings";
                    api.kotlin.jvm.internal.Intrinsics.g(dnsSettings, o0);
                    o0 = ((api.y.DnsSettings) dnsSettings).b();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I3.DnsServer.class);
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    o2 = ((api.y.d) self).getSelectedServer();
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    i2 = ((api.I3.DnsServer) o2).getId();
                    i3 = ((api.I3.DnsServer) o0).getId();
                    if (i2 != i3) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    ((api.y.d) self).setSelectedServer(o0);
                    block = 7; continue;
                case 6:
                    ((api.y.d) self).setSelectedServer(o1);
                case 7:
                    o0 = ((api.y.DnsSettings) dnsSettings).a();
                    i2 = 1;
                    if (o0 == null) { block = 28; continue; }
                case 8:
                    o3 = ((api.y.DnsSettings) dnsSettings).c();
                    o4 = api.java.lang.Boolean.TRUE;
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    if (i3 == 0) { block = 18; continue; }
                case 9:
                    o3 = ((api.y.d) self).getFiltersWithMeta();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 10:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 13; continue; }
                case 11:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.o1.DnsFilterWithMeta.class);
                    o6 = ((api.o1.DnsFilterWithMeta) o6).a();
                    i6 = ((api.y.d) self).S7(o6);
                    if (i6 == 0) { block = 10; continue; }
                case 12:
                    ((api.java.util.Collection) o4).add(o5);
                    block = 10; continue;
                case 13:
                    o3 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.f7.q.x(o4, i5);
                    ((api.java.util.ArrayList) o3).$init(i5);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 14:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 16; continue; }
                case 15:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.o1.DnsFilterWithMeta.class);
                    i5 = ((api.o1.DnsFilterWithMeta) o5).b();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    ((api.java.util.Collection) o3).add(o5);
                    block = 14; continue;
                case 16:
                    i4 = ((api.java.util.Collection) o3).isEmpty();
                    i4 = i4 ^ i2;
                    if (i4 == 0) { block = 18; continue; }
                case 17:
                    o4 = ((api.y.d) self).flmCrud;
                    ((api.E.FlmFilterCrudDelegate) o4).b(o3);
                case 18:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 19:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 28; continue; }
                case 20:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.y.DnsFilterInfo.class);
                    o4 = ((api.y.d) self).getFiltersWithMeta();
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 21:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 24; continue; }
                case 22:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.o1.DnsFilterWithMeta.class);
                    o6 = ((api.o1.DnsFilterWithMeta) o6).a();
                    o6 = ((api.p1.Filter) o6).getSubscriptionUrl();
                    o7 = ((api.y.DnsFilterInfo) o3).getUrl();
                    i6 = api.kotlin.jvm.internal.Intrinsics.b(o6, o7);
                    if (i6 == 0) { block = 21; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    o5 = o1;
                case 25:
                    o5 = bridge.Runtime.cast(o5, api.o1.DnsFilterWithMeta.class);
                    if (o5 == null) { block = 27; continue; }
                case 26:
                    ((api.y.d) self).Q7(o5, i2);
                    block = 19; continue;
                case 27:
                    ((api.y.d) self).o9(o3);
                    block = 19; continue;
                case 28:
                    o0 = ((api.y.DnsSettings) dnsSettings).e();
                    if (o0 == null) { block = 42; continue; }
                case 29:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o3 = ((api.y.d) self).getDisabledUserRules();
                    o3 = api.f7.q.b1(o3);
                    o0 = api.f7.q.d1(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 30:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 39; continue; }
                case 31:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o5 = ((api.y.d) self).getAllUserRules();
                    i5 = ((api.java.util.List) o5).contains(o4);
                    if (i5 == 0) { block = 38; continue; }
                case 32:
                    o5 = ((api.y.DnsSettings) dnsSettings).d();
                    o6 = api.java.lang.Boolean.TRUE;
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 == 0) { block = 34; continue; }
                case 33:
                    block = 38; continue;
                case 34:
                    o5 = ((api.y.DnsSettings) dnsSettings).d();
                    o6 = api.java.lang.Boolean.FALSE;
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 != 0) { block = 36; continue; }
                case 35:
                    o5 = ((api.y.DnsSettings) dnsSettings).d();
                    if (o5 != null) { block = 30; continue; }
                case 36:
                    o5 = ((api.y.d) self).getDisabledUserRules();
                    i5 = ((api.java.util.Collection) o5).isEmpty();
                    i5 = i5 ^ i2;
                    if (i5 == 0) { block = 30; continue; }
                case 37:
                    ((api.java.util.List) o3).remove(o4);
                    block = 30; continue;
                case 38:
                    ((api.java.util.List) o1).add(o4);
                    block = 30; continue;
                case 39:
                    dnsSettings = ((api.y.DnsSettings) dnsSettings).d();
                    o0 = api.java.lang.Boolean.TRUE;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(dnsSettings, o0);
                    if (iA1 == 0) { block = 41; continue; }
                case 40:
                    dnsSettings = api.f7.q.m();
                    ((api.y.d) self).b1(o1, dnsSettings);
                    block = 42; continue;
                case 41:
                    dnsSettings = ((api.y.d) self).getAllUserRules();
                    dnsSettings = api.f7.q.H0(dnsSettings, o1);
                    ((api.y.d) self).b1(dnsSettings, o3);
                case 42:
                    return;
            }
        }
    }

    /** Jb(Ljava/util/List;)V */
    public static void setCustomServers(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.y.d) self).dnsServersManager;
        ((api.H3.DnsServersManager) o0).q(arg1);
        return;
    }

    /** K7(Ljava/lang/String;)Z */
    public static int K7(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, o0);
        o0 = api.y.DnsFilteringManagerImpl$k.e;
        o1 = api.y.DnsFilteringManagerImpl$l.$allocate();
        ((api.y.DnsFilteringManagerImpl$l) o1).$init(self);
        iA1 = ((api.y.d) self).o7(value, o0, o1);
        return iA1;
    }

    /** K8()V */
    public static void K8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).v(o1);
        return;
    }

    /** L()Ljava/util/List; */
    public static Object getBootstrapUpstreams(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).L();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y.DnsFilteringManagerImpl$c.a;
                    o0 = ((api.y.DnsFilteringManagerImpl$c) o0).getBOOTSTRAP_UPSTREAMS();
                case 2:
                    return o0;
            }
        }
    }

    /** L2()Z */
    public static int getFilterSecureDnsEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).L2();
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

    /** L3(I)Lo1/b; */
    public static Object L3(Object self, int id) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).getFiltersWithMeta();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.o1.DnsFilterWithMeta.class);
                    i2 = ((api.o1.DnsFilterWithMeta) o2).b();
                    if (i2 != id) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.o1.DnsFilterWithMeta.class);
                    return o1;
            }
        }
    }

    /** L4()V */
    public static void L4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).N3(o1);
        return;
    }

    /** L6(Z)V */
    public static void setDnsModuleEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.DnsSettingsStorage) o0).T3(oA1);
        return;
    }

    /** Lb(Ljava/lang/Long;)V */
    public static void Lb(Object self, Object value) throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    if (value != null) { block = 2; continue; }
                case 1:
                    value = api.y.DnsFilteringManagerImpl$c.a;
                    l1 = ((api.y.DnsFilteringManagerImpl$c) value).getDNS_CACHE_SIZE();
                    value = api.java.lang.Long.valueOf(l1);
                case 2:
                    ((api.E1.DnsSettingsStorage) o0).I3(value);
                    return;
            }
        }
    }

    /** M2()Z */
    public static int getEnableUpstreamsValidation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).M2();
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

    /** M3()V */
    public static void M3(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.y.d) self).dnsServersStorage;
        o1 = api.y.DnsFilteringManagerImpl$c.a;
        o1 = ((api.y.DnsFilteringManagerImpl$c) o1).getPREFERRED_SERVERS_BY_USER();
        ((api.H3.DnsServersStorage) o0).A3(o1);
        o0 = api.f7.q.m();
        ((api.y.d) self).setCustomServers(o0);
        i0 = 0;
        o0 = null;
        ((api.y.d) self).setSelectedServer(o0);
        return;
    }

    /** Mb(Ljava/util/List;)V */
    public static void setFallbackUpstreams(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.y.d) self).dnsSettingsStorage;
        ((api.E1.DnsSettingsStorage) o0).W3(arg1);
        return;
    }

    /** N1()Ljava/util/List; */
    public static Object getCustomServers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.d) self).dnsServersManager;
        o0 = ((api.H3.DnsServersManager) o0).k();
        o0 = ((api.H3.DnsServersManager$c) o0).b();
        return o0;
    }

    /** N3(Z)V */
    public static void setUseSystemDnsResolverForAutomaticDns(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.DnsSettingsStorage) o0).L3(oA1);
        return;
    }

    /** Nb(Ljava/lang/Long;)V */
    public static void Nb(Object self, Object value) throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    if (value != null) { block = 2; continue; }
                case 1:
                    l1 = 5000L;
                    value = api.java.lang.Long.valueOf(l1);
                case 2:
                    ((api.E1.DnsSettingsStorage) o0).Q3(value);
                    return;
            }
        }
    }

    /** O9(Z)V */
    public static void setBlockEch(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.DnsSettingsStorage) o0).V3(oA1);
        return;
    }

    /** Oa(Z)V */
    public static void setTryHttp3ForDoH(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.DnsSettingsStorage) o0).R3(oA1);
        return;
    }

    /** Ob(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z */
    public static int Ob(Object self, Object value, Object isValid, Object write) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) value).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.java.util.Collection) value).isEmpty();
                    i2 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o0 = ((api.java.lang.Iterable) value).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o3 = ((api.kotlin.jvm.functions.Function1) isValid).invoke(o3);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Boolean.class);
                    i3 = ((api.java.lang.Boolean) o3).booleanValue();
                    i3 = i3 ^ i2;
                    if (i3 == 0) { block = 5; continue; }
                case 7:
                    return i1;
                case 8:
                    ((api.kotlin.jvm.functions.Function1) write).invoke(value);
                    return i2;
            }
        }
    }

    /** P()Ljava/util/List; */
    public static Object getFallbackDomains(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).P();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y.DnsFilteringManagerImpl$c.a;
                    o0 = ((api.y.DnsFilteringManagerImpl$c) o0).getFALLBACK_DOMAINS();
                    o1 = "<get-FALLBACK_DOMAINS>(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                case 2:
                    return o0;
            }
        }
    }

    /** P5(I)Ljava/util/List; */
    public static Object P5(Object self, int serverId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsServersManager;
                    o0 = ((api.H3.DnsServersManager) o0).k();
                    o0 = ((api.H3.DnsServersManager$c) o0).d();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.I3.DnsProvider.class);
                    o2 = ((api.I3.DnsProvider) o2).getServers();
                    api.f7.q.C(o1, o2);
                    block = 1; continue;
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    i3 = (o2 instanceof api.I3.FeaturedDnsServer ? 1 : 0);
                    if (i3 == 0) { block = 4; continue; }
                case 6:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 4; continue;
                case 7:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 8:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 9:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.I3.FeaturedDnsServer.class);
                    i2 = ((api.I3.DnsServer) o2).getId();
                    if (i2 != serverId) { block = 8; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i1 = 0;
                    o1 = null;
                case 12:
                    o1 = bridge.Runtime.cast(o1, api.I3.FeaturedDnsServer.class);
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    oA1 = ((api.I3.FeaturedDnsServer) o1).getFeatures();
                    if (oA1 != null) { block = 15; continue; }
                case 14:
                    oA1 = api.f7.q.m();
                case 15:
                    return oA1;
            }
        }
    }

    /** P9(LI3/b;)LI3/a; */
    public static Object P9(Object self, Object server) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "server";
                    api.kotlin.jvm.internal.Intrinsics.g(server, o0);
                    o0 = ((api.y.d) self).getProviders();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.I3.DnsProvider.class);
                    o2 = ((api.I3.DnsProvider) o2).getServers();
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
                    o3 = bridge.Runtime.cast(o3, api.I3.FeaturedDnsServer.class);
                    i3 = ((api.I3.DnsServer) o3).getId();
                    i4 = ((api.I3.DnsServer) server).getId();
                    if (i3 != i4) { block = 6; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i1 = 0;
                    o1 = null;
                case 10:
                    o1 = bridge.Runtime.cast(o1, api.I3.DnsProvider.class);
                    return o1;
            }
        }
    }

    /** Pb(LI3/b;)Ly/h; */
    public static Object Pb(Object self, Object server) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.y.d) self).getEnableUpstreamsValidation();
                    o0 = api.x3.BooleanExtensions.a(i0);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.y.DnsUpstreamsValidationResult$b.a;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    server = ((api.I3.DnsServer) server).getUpstreams();
                    server = api.x3.CollectionExtensions.b(server);
                    server = bridge.Runtime.cast(server, api.java.util.List.class);
                    if (server == null) { block = 5; continue; }
                case 4:
                    l0 = ((api.y.d) self).getRequestTimeout();
                    o0 = ((api.y.d) self).Qb(server, l0);
                    block = 6; continue;
                case 5:
                    o0 = api.y.DnsUpstreamsValidationResult$a.a;
                case 6:
                    return o0;
            }
        }
    }

    /** Q7(Lo1/b;Z)V */
    public static void Q7(Object self, Object filterWithMeta, int enabled) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filterWithMeta";
                    api.kotlin.jvm.internal.Intrinsics.g(filterWithMeta, o0);
                    o0 = ((api.y.d) self).flmCrud;
                    i1 = ((api.o1.DnsFilterWithMeta) filterWithMeta).b();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o1 = api.f7.q.e(o1);
                    ((api.E.FlmFilterCrudDelegate) o0).c(o1, enabled);
                    ((api.y.d) self).Bb();
                    if (enabled == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.y.d) self).threading;
                    oA2 = ((api.m3.Threading) oA2).getBackground();
                    o0 = api.y.DnsFilteringManagerImpl$r.$allocate();
                    ((api.y.DnsFilteringManagerImpl$r) o0).$init(self, filterWithMeta);
                    ((api.m3.WorkExecutor$P) oA2).d(o0);
                case 2:
                    return;
            }
        }
    }

    /** Q8()V */
    public static void Q8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).V3(o1);
        return;
    }

    /** Qb(Ljava/util/List;J)Ly/h; */
    public static Object Qb(Object self, Object upstreams, long timeout) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        long l8 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = api.y.DnsUpstreamsValidationResult$a.a;
                    o2 = api.y.d.r;
                case 1:
                    try {
                        o0 = api.y.DnsFilteringManagerImpl$i.e;
                        i3 = ((api.java.util.List) upstreams).size();
                        o0 = ((api.y.DnsFilteringManagerImpl$a$i$a) o0).a(i3);
                        o3 = ((api.e7.Tuples$n) o0).a();
                        o3 = bridge.Runtime.cast(o3, api.y.DnsFilteringManagerImpl$i.class);
                        o0 = ((api.e7.Tuples$n) o0).b();
                        o0 = bridge.Runtime.cast(o0, api.C5.Holder.class);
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
                        o4 = ((api.y.d) o11).threading;
                        o12 = ((api.m3.Threading) o4).getBackground();
                        o13 = api.y.DnsFilteringManagerImpl$t.$allocate();
                        o4 = o13;
                        o5 = o3;
                        o6 = self;
                        l8 = timeout;
                        ((api.y.DnsFilteringManagerImpl$t) o4).$init(o5, o6, o7, l8);
                        ((api.m3.WorkExecutor$P) o12).d(o13);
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
                        ((api.y.DnsFilteringManagerImpl$i) o3).a();
                        o0 = ((api.C5.Holder) o0).a();
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                        i0 = ((api.java.lang.Boolean) o0).booleanValue();
                        if (i0 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o0 = api.y.DnsUpstreamsValidationResult$b.a;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        o0 = api.y.DnsUpstreamsValidationResult$a.a;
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
                    ((api.C3.Logger) o2).error(o3, o0);
                    return o1;
            }
        }
    }

    /** R()Z */
    public static int getUseSystemDnsResolverForAutomaticDns(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).R();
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

    /** R3(I)LI3/b; */
    public static Object R3(Object self, int id) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).getCustomServers();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.I3.DnsServer.class);
                    i2 = ((api.I3.DnsServer) o2).getId();
                    if (i2 != id) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.I3.DnsServer.class);
                    return o1;
            }
        }
    }

    /** R4(Ljava/lang/Long;)Z */
    public static int R4(Object self, Object value) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.y.DnsFilteringManagerImpl$h.$allocate();
        ((api.y.DnsFilteringManagerImpl$h) o0).$init(self);
        iA1 = ((api.y.d) self).Cb(value, o0);
        return iA1;
    }

    /** S3()V */
    public static void S3(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).I3(o1);
        return;
    }

    /** S7(Lp1/a;)Z */
    public static int S7(Object self, Object filter) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filter";
                    api.kotlin.jvm.internal.Intrinsics.g(filter, o0);
                    filter = ((api.p1.Filter) filter).getGroup();
                    o0 = api.com.adguard.android.model.filter.FilterGroup.Custom;
                    if (filter != o0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    filter = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** T8(ILI3/c;)V */
    public static void T8(Object self, int providerId, Object serverType) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "serverType";
                        api.kotlin.jvm.internal.Intrinsics.g(serverType, o0);
                        o0 = ((api.y.d) self).dnsServersStorage;
                        o0 = ((api.H3.DnsServersStorage) o0).w3();
                        if (o0 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o0 = api.y.DnsFilteringManagerImpl$c.a;
                        o0 = ((api.y.DnsFilteringManagerImpl$c) o0).getPREFERRED_SERVERS_BY_USER();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.y.d) self).dnsServersStorage;
                        o0 = api.f7.L.w(o0);
                        oA1 = api.java.lang.Integer.valueOf(providerId);
                        ((api.java.util.Map) o0).put(oA1, serverType);
                        ((api.H3.DnsServersStorage) o1).A3(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return;
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** U()Z */
    public static int getTryHttp3ForDoH(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).U();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.y.DnsFilteringManagerImpl$c.a;
                    i0 = ((api.y.DnsFilteringManagerImpl$c) o0).getTRY_HTTP3_FOR_DOH();
                case 3:
                    return i0;
            }
        }
    }

    /** U2(Ljava/util/List;)V */
    public static void setOutboundProxyUpstreams(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.y.d) self).dnsSettingsStorage;
        arg1 = api.x3.CollectionExtensions.b(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.E1.DnsSettingsStorage) o0).U2(arg1);
        return;
    }

    /** V5()Ljava/util/List; */
    public static Object getFiltersWithMeta(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.d) self).T9();
        return o0;
    }

    /** W()Ljava/lang/String; */
    public static Object getCustomBlockingIpv4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).W();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y.DnsFilteringManagerImpl$c.a;
                    o0 = ((api.y.DnsFilteringManagerImpl$c) o0).getCUSTOM_BLOCKING_IPV4();
                    o1 = "<get-CUSTOM_BLOCKING_IPV4>(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                case 2:
                    return o0;
            }
        }
    }

    /** W0(Ljava/util/List;)V */
    public static void setFallbackDomains(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.y.d) self).dnsSettingsStorage;
        ((api.E1.DnsSettingsStorage) o0).W0(arg1);
        return;
    }

    /** W1()J */
    public static long getDnsCacheSize(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).W1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    block = 3; continue;
                case 2:
                    o0 = api.y.DnsFilteringManagerImpl$c.a;
                    l0 = ((api.y.DnsFilteringManagerImpl$c) o0).getDNS_CACHE_SIZE();
                case 3:
                    return l0;
            }
        }
    }

    /** X1()Lcom/adguard/android/storage/DnsFallbackUpstreamsType; */
    public static Object getFallbackUpstreamsType(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).X1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y.DnsFilteringManagerImpl$c.a;
                    o0 = ((api.y.DnsFilteringManagerImpl$c) o0).getFALLBACK_UPSTREAMS_TYPE();
                case 2:
                    return o0;
            }
        }
    }

    /** X3()V */
    public static void X3(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).Q3(o1);
        return;
    }

    /** X7(Z)V */
    public static void setPostQuantumCryptographyEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.DnsSettingsStorage) o0).P3(oA1);
        return;
    }

    /** Z9(LI3/b;)V */
    public static void setSelectedServer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.d) self).dnsServersManager;
        ((api.H3.DnsServersManager) o0).r(arg1);
        return;
    }

    /** a()Ljava/util/List; */
    public static Object getAllUserRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsFiltersStorage;
                    o0 = ((api.E1.DnsFiltersStorage) o0).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y.DnsFilteringManagerImpl$c.a;
                    o0 = ((api.y.DnsFilteringManagerImpl$c) o0).getALL_USER_RULES();
                case 2:
                    return o0;
            }
        }
    }

    /** a6()V */
    public static void a6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).M3(o1);
        return;
    }

    /** ab()V */
    public static void ab(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).U3(o1);
        return;
    }

    /** b1(Ljava/util/List;Ljava/util/List;)V */
    public static void b1(Object self, Object rules, Object disabledRules) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "rules";
                        api.kotlin.jvm.internal.Intrinsics.g(rules, o0);
                        o0 = "disabledRules";
                        api.kotlin.jvm.internal.Intrinsics.g(disabledRules, o0);
                        ((api.y.d) self).setAllUserRules(rules);
                        ((api.y.d) self).setDisabledUserRules(disabledRules);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    rules = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) rules;
            }
        }
    }

    /** b5(Z)V */
    public static void setDetectSearchDomains(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.DnsSettingsStorage) o0).M3(oA1);
        return;
    }

    /** c()Ljava/util/List; */
    public static Object getDisabledUserRules(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsFiltersStorage;
                    o0 = ((api.E1.DnsFiltersStorage) o0).c();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y.DnsFilteringManagerImpl$c.a;
                    o0 = ((api.y.DnsFilteringManagerImpl$c) o0).getDISABLED_USER_RULES();
                case 2:
                    return o0;
            }
        }
    }

    /** ca(ZZ)Ljava/util/List; */
    public static Object ca(Object self, int skipVpnInterfaces, int useFallbackDns) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.y.d) self).getSystemResolverUsedForAutomaticDns();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    oA1 = "system://";
                    oA1 = api.f7.q.e(oA1);
                    return oA1;
                case 2:
                    o0 = ((api.y.d) self).context;
                    oA1 = api.com.adguard.corelibs.network.CoreNetworkUtils.getSystemDnsServers(o0, skipVpnInterfaces, useFallbackDns);
                    if (oA1 != null) { block = 4; continue; }
                case 3:
                    oA1 = api.f7.q.m();
                case 4:
                    return oA1;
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
                    o0 = ((api.y.d) self).dnsFiltersStorage;
                    o0 = ((api.E1.DnsFiltersStorage) o0).d();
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

    /** d2()Z */
    public static int getDnsModuleEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).d2();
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

    /** d6()V */
    public static void d6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).G3(o1);
        return;
    }

    /** e1(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V */
    public static void setAdBlockRulesBlockingMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.y.d) self).dnsSettingsStorage;
        ((api.E1.DnsSettingsStorage) o0).e1(arg1);
        return;
    }

    /** e4()LI3/a; */
    public static Object getSystemProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.d) self).dnsServersManager;
        o0 = ((api.H3.DnsServersManager) o0).k();
        o0 = ((api.H3.DnsServersManager$c) o0).f();
        return o0;
    }

    /** f1()J */
    public static long getBlockedResponseTtlSecs(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).f1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    block = 3; continue;
                case 2:
                    o0 = api.y.DnsFilteringManagerImpl$c.a;
                    l0 = ((api.y.DnsFilteringManagerImpl$c) o0).getBLOCKED_RESPONSE_TTL_SECS();
                case 3:
                    return l0;
            }
        }
    }

    /** f7()V */
    public static void f7(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).getFiltersWithMeta();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.o1.DnsFilterWithMeta.class);
                    o3 = ((api.o1.DnsFilterWithMeta) o3).a();
                    i3 = ((api.y.d) self).S7(o3);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o1, i2);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.o1.DnsFilterWithMeta.class);
                    i2 = ((api.o1.DnsFilterWithMeta) o2).b();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Collection) o0).add(o2);
                    block = 5; continue;
                case 7:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    i2 = 1;
                    i1 = i1 ^ i2;
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.y.d) self).flmCrud;
                    ((api.E.FlmFilterCrudDelegate) o1).b(o0);
                case 9:
                    ((api.y.d) self).Db();
                    ((api.y.d) self).D0();
                    ((api.y.d) self).setUserFiltersEnabled(i2);
                    return;
            }
        }
    }

    /** fa(Z)Z */
    public static int fa(Object self, int enable) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.y.d) self).getDnsModuleEnabled();
                    if (enable != i0) { block = 2; continue; }
                case 1:
                    oA1 = api.y.d.r;
                    o0 = "DNS module already enabled, skip changing enabled state";
                    ((api.C3.Logger) oA1).debug(o0);
                    enable = 0;
                    oA1 = null;
                    return enable;
                case 2:
                    ((api.y.d) self).setDnsModuleEnabled(enable);
                    enable = 1;
                    return enable;
            }
        }
    }

    /** g3(Ljava/lang/String;)V */
    public static void g3(Object self, Object rule) throws Throwable {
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
                        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
                        o0 = ((api.y.d) self).getDisabledUserRules();
                        o0 = api.f7.q.E0(o0, rule);
                        ((api.y.d) self).setDisabledUserRules(o0);
                        o0 = ((api.y.d) self).getAllUserRules();
                        rule = api.f7.q.E0(o0, rule);
                        ((api.y.d) self).setAllUserRules(rule);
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

    /** g5()V */
    public static void g5(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).T3(o1);
        return;
    }

    /** g6(Z)V */
    public static void setEnableServfailOnUpstreamsFailure(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.DnsSettingsStorage) o0).U3(oA1);
        return;
    }

    /** g8()V */
    public static void g8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).F3(o1);
        return;
    }

    /** h0(Ljava/lang/String;)V */
    public static void h0(Object self, Object rule) throws Throwable {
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
                        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
                        o0 = ((api.y.d) self).getAllUserRules();
                        rule = api.f7.q.I0(o0, rule);
                        ((api.y.d) self).setAllUserRules(rule);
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

    /** h8()V */
    public static void h8(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).n0(o1);
        return;
    }

    /** i1(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V */
    public static void setBootstrapUpstreamsType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.y.d) self).dnsSettingsStorage;
        ((api.E1.DnsSettingsStorage) o0).i1(arg1);
        return;
    }

    /** i2()Ljava/util/List; */
    public static Object getOutboundProxyUpstreams(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).i2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.f7.q.m();
                case 2:
                    return o0;
            }
        }
    }

    /** i3()Z */
    public static int getDnsFilteringEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).i3();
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

    /** ia(Ljava/lang/String;)Z */
    public static int ia(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, o0);
        o0 = api.y.DnsFilteringManagerImpl$m.e;
        o1 = api.y.DnsFilteringManagerImpl$n.$allocate();
        ((api.y.DnsFilteringManagerImpl$n) o1).$init(self);
        iA1 = ((api.y.d) self).o7(value, o0, o1);
        return iA1;
    }

    /** ib(Ljava/lang/String;)Ly/b; */
    public static Object ib(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.g(url, o0);
                    o0 = ((api.y.d) self).flmCrud;
                    o0 = ((api.E.FlmFilterCrudDelegate) o0).e(url);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o9 = api.y.DnsFilterInfo.$allocate();
                    o3 = ((api.com.adguard.flm.protobuf.FilterListMetadataWithBody) o0).getFilter_body();
                    o2 = ((api.com.adguard.flm.protobuf.FilterListMetadataWithBody) o0).getMetadata();
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.com.adguard.flm.protobuf.FilterListMetadata) o2).getTitle();
                    o5 = o2;
                    block = 5; continue;
                case 4:
                    o5 = o1;
                case 5:
                    o2 = ((api.com.adguard.flm.protobuf.FilterListMetadataWithBody) o0).getMetadata();
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    o2 = ((api.com.adguard.flm.protobuf.FilterListMetadata) o2).getDescription();
                    o6 = o2;
                    block = 8; continue;
                case 7:
                    o6 = o1;
                case 8:
                    o2 = ((api.com.adguard.flm.protobuf.FilterListMetadataWithBody) o0).getMetadata();
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    o2 = ((api.com.adguard.flm.protobuf.FilterListMetadata) o2).getVersion();
                    o7 = o2;
                    block = 11; continue;
                case 10:
                    o7 = o1;
                case 11:
                    o0 = ((api.com.adguard.flm.protobuf.FilterListMetadataWithBody) o0).getMetadata();
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    o1 = ((api.com.adguard.flm.protobuf.FilterListMetadata) o0).getHomepage();
                case 13:
                    o8 = o1;
                    o2 = o9;
                    o4 = url;
                    ((api.y.DnsFilterInfo) o2).$init(o3, o4, o5, o6, o7, o8);
                    return o9;
            }
        }
    }

    /** j1(Ljava/lang/String;)V */
    public static void j1(Object self, Object rule) throws Throwable {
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
                        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
                        o0 = ((api.y.d) self).getAllUserRules();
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
                        o0 = ((api.y.d) self).getDisabledUserRules();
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
                        o0 = ((api.y.d) self).getDisabledUserRules();
                        rule = api.f7.q.I0(o0, rule);
                        ((api.y.d) self).setDisabledUserRules(rule);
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

    /** j2(Z)V */
    public static void setUserFiltersEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.y.d) self).dnsFiltersStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.DnsFiltersStorage) o0).h(oA1);
        return;
    }

    /** j4()V */
    public static void j4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).X3(o1);
        return;
    }

    /** ka()V */
    public static void ka(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).L3(o1);
        return;
    }

    /** l4()Ljava/util/List; */
    public static Object getDefaultOutboundProxyUpstreams(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.y.DnsFilteringManagerImpl$c.a;
        o0 = ((api.y.DnsFilteringManagerImpl$c) o0).getOUTBOUND_PROXY_UPSTREAMS();
        return o0;
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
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
                        o0 = ((api.y.d) self).getDisabledUserRules();
                        i0 = ((api.java.util.List) o0).isEmpty();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(self);
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    try {
                        o0 = api.f7.q.m();
                        ((api.y.d) self).setDisabledUserRules(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    i0 = 1;
                    return i0;
                case 6:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** m3()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public static Object getHostsRulesBlockingMode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).m3();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y.DnsFilteringManagerImpl$c.a;
                    o0 = ((api.y.DnsFilteringManagerImpl$c) o0).getAD_BLOCK_RULES_BLOCKING_MODE();
                    o1 = "<get-AD_BLOCK_RULES_BLOCKING_MODE>(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                case 2:
                    return o0;
            }
        }
    }

    /** m5(Z)V */
    public static void setDnsFilteringEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.DnsSettingsStorage) o0).J3(oA1);
        return;
    }

    /** mb(ZZZ)Ly/c$e; */
    public static Object mb(Object self, int ipv6FilteringEnabled, int httpsFilteringEnabled, int http3FilteringEnabled) throws Throwable {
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
                    o3 = ((api.y.d) self).getSelectedServer();
                    i4 = 2;
                    i11 = 0;
                    o11 = null;
                    o35 = api.y.DnsFilteringManager$a.a(o0, i1, i2, i4, o11);
                    o36 = api.y.DnsFilteringManager$a.a(o0, i2, i2, i4, o11);
                    o4 = ((api.y.d) self).getFallbackUpstreamsType();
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
                    i4 = ((api.y.d) self).getDetectSearchDomains();
                    i19 = i4;
                case 10:
                    if (o3 != null) { block = 12; continue; }
                case 11:
                    i4 = i1;
                    block = 13; continue;
                case 12:
                    i4 = i2;
                case 13:
                    l5 = ((api.y.d) self).getRequestTimeout();
                    if (o3 == null) { block = 16; continue; }
                case 14:
                    o1 = ((api.I3.DnsServer) o3).getUpstreams();
                    if (o1 == null) { block = 16; continue; }
                case 15:
                    o1 = api.x3.CollectionExtensions.b(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    o7 = o1;
                    block = 17; continue;
                case 16:
                    o7 = o11;
                case 17:
                    o1 = ((api.y.d) self).getBootstrapUpstreams();
                    o1 = api.x3.CollectionExtensions.b(o1);
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    o2 = ((api.y.d) self).getBootstrapUpstreamsType();
                    o3 = api.com.adguard.android.storage.DnsBootstrapUpstreamsType.CustomDns;
                    if (o2 != o3) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    o1 = o11;
                case 20:
                    o8 = o1;
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    o1 = ((api.y.d) self).getFallbackUpstreams();
                    o1 = api.x3.CollectionExtensions.b(o1);
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    o2 = ((api.y.d) self).getFallbackUpstreamsType();
                    o3 = api.com.adguard.android.storage.DnsFallbackUpstreamsType.CustomDns;
                    if (o2 != o3) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    o1 = o11;
                case 23:
                    o10 = o1;
                    o10 = bridge.Runtime.cast(o10, api.java.util.List.class);
                    o1 = ((api.y.d) self).getFallbackDomains();
                    o16 = ((api.y.d) self).yb();
                    o17 = ((api.y.d) self).getAdBlockRulesBlockingMode();
                    o18 = ((api.y.d) self).getHostsRulesBlockingMode();
                    i20 = ipv6FilteringEnabled ^ 1;
                    l22 = ((api.y.d) self).getBlockedResponseTtlSecs();
                    o24 = ((api.y.d) self).getCustomBlockingIpv4();
                    o25 = ((api.y.d) self).getCustomBlockingIpv6();
                    l26 = ((api.y.d) self).getDnsCacheSize();
                    i28 = ((api.y.d) self).getBlockEch();
                    i29 = ((api.y.d) self).getTryHttp3ForDoH();
                    i30 = ((api.y.d) self).getEnableServfailOnUpstreamsFailure();
                    i31 = ((api.y.d) self).getEnableFallbackForNonFallbackDomains();
                    o2 = api.y.DnsFilteringManagerImpl$c.a;
                    i32 = ((api.y.DnsFilteringManagerImpl$c) o2).getENABLE_PARALLEL_UPSTREAM_QUERIES();
                    o2 = ((api.y.d) self).getOutboundProxyUpstreams();
                    o2 = api.x3.CollectionExtensions.b(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    if (o2 != null) { block = 25; continue; }
                case 24:
                    o2 = ((api.y.d) self).getDefaultOutboundProxyUpstreams();
                case 25:
                    o33 = o2;
                    o34 = ((api.y.d) self).getDefaultOutboundProxyUpstreams();
                    i37 = ((api.y.d) self).getFilterSecureDnsEnabled();
                    o38 = ((api.y.d) self).getFilterSecureDnsType();
                    i39 = ((api.y.d) self).getPostQuantumCryptographyEnabled();
                    o2 = api.y.DnsFilteringManager$e.$allocate();
                    o3 = o2;
                    l12 = 2000L;
                    l14 = 5L;
                    o41 = o11;
                    o11 = o1;
                    i21 = ipv6FilteringEnabled;
                    ((api.y.DnsFilteringManager$e) o3).$init(i4, l5, o7, o8, i9, o10, o11, l12, l14, o16, o17, o18, i19, i20, i21, l22, o24, o25, l26, i28, i29, i30, i31, i32, o33, o34, o35, o36, i37, o38, i39, i40);
                    i1 = ((api.y.d) self).getDnsModuleEnabled();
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

    /** n0(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V */
    public static void setHostsRulesBlockingMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.y.d) self).dnsSettingsStorage;
        ((api.E1.DnsSettingsStorage) o0).n0(arg1);
        return;
    }

    /** n4()V */
    public static void n4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).K3(o1);
        return;
    }

    /** n5(Z)V */
    public static void setEnableUpstreamsValidation(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.DnsSettingsStorage) o0).G3(oA1);
        return;
    }

    /** n8(I)V */
    public static void n8(Object self, int id) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.d) self).dnsServersManager;
        ((api.H3.DnsServersManager) o0).p(id);
        return;
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.T.DnsSettingsImpExData.class);
        ((api.y.d) self).C7(arg1);
        return;
    }

    /** o3(Ljava/lang/String;)V */
    public static void o3(Object self, Object url) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = ((api.y.d) self).threading;
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.y.DnsFilteringManagerImpl$f.$allocate();
        ((api.y.DnsFilteringManagerImpl$f) o1).$init(self, url);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** o4()V */
    public static void o4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).i1(o1);
        return;
    }

    /** o6()V */
    public static void o6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).U2(o1);
        return;
    }

    /** o7(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z */
    public static int o7(Object self, Object value, Object isValid, Object write) throws Throwable {
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) value).length();
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    isValid = ((api.kotlin.jvm.functions.Function1) isValid).invoke(value);
                    isValid = bridge.Runtime.cast(isValid, api.java.lang.Boolean.class);
                    iA2 = ((api.java.lang.Boolean) isValid).booleanValue();
                    if (iA2 != 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    value = null;
                    return iA1;
                case 3:
                    ((api.kotlin.jvm.functions.Function1) write).invoke(value);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** o9(Ly/b;)Lo1/b; */
    public static Object o9(Object self, Object filterInfo) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        long l0 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filterInfo";
                    api.kotlin.jvm.internal.Intrinsics.g(filterInfo, o0);
                    o0 = ((api.y.DnsFilterInfo) filterInfo).getValidSubscriptionUrlOrNull();
                    o1 = ((api.y.DnsFilterInfo) filterInfo).getContent();
                    i1 = ((api.java.lang.CharSequence) o1).length();
                    i2 = 0;
                    o2 = null;
                    if (i1 <= 0) { block = 10; continue; }
                case 1:
                    o3 = ((api.y.d) self).flmCrud;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = "";
                case 3:
                    o4 = o0;
                    l0 = api.java.lang.System.currentTimeMillis();
                    i5 = 1000;
                    l5 = (long) i5;
                    l5 = l0 / l5;
                    o9 = ((api.y.DnsFilterInfo) filterInfo).getContent();
                    o0 = ((api.y.DnsFilterInfo) filterInfo).getTitle();
                    i1 = ((api.java.lang.CharSequence) o0).length();
                    if (i1 <= 0) { block = 5; continue; }
                case 4:
                    o10 = o0;
                    block = 6; continue;
                case 5:
                    o10 = o2;
                case 6:
                    filterInfo = ((api.y.DnsFilterInfo) filterInfo).getDescription();
                    i0 = ((api.java.lang.CharSequence) filterInfo).length();
                    if (i0 <= 0) { block = 8; continue; }
                case 7:
                    o11 = filterInfo;
                    block = 9; continue;
                case 8:
                    o11 = o2;
                case 9:
                    i7 = 1;
                    i8 = 0;
                    o8 = null;
                    filterInfo = ((api.E.FlmFilterCrudDelegate) o3).s(o4, l5, i7, i8, o9, o10, o11);
                    block = 19; continue;
                case 10:
                    if (o0 == null) { block = 18; continue; }
                case 11:
                    o1 = ((api.y.d) self).flmCrud;
                    o3 = ((api.y.DnsFilterInfo) filterInfo).getTitle();
                    i4 = ((api.java.lang.CharSequence) o3).length();
                    if (i4 <= 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    o3 = o2;
                case 14:
                    filterInfo = ((api.y.DnsFilterInfo) filterInfo).getDescription();
                    i4 = ((api.java.lang.CharSequence) filterInfo).length();
                    if (i4 <= 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    filterInfo = o2;
                case 17:
                    i4 = 0;
                    o4 = null;
                    filterInfo = ((api.E.FlmFilterCrudDelegate) o1).q(o0, i4, o3, filterInfo);
                    block = 19; continue;
                case 18:
                    filterInfo = api.y.d.r;
                    o0 = "DNS filter has no content and no URL";
                    ((api.C3.Logger) filterInfo).error(o0);
                    filterInfo = o2;
                case 19:
                    if (filterInfo == null) { block = 21; continue; }
                case 20:
                    ((api.y.d) self).Bb();
                    block = 22; continue;
                case 21:
                    filterInfo = o2;
                case 22:
                    if (filterInfo == null) { block = 24; continue; }
                case 23:
                    o2 = api.E.FlmModelMapper.d(filterInfo);
                case 24:
                    return o2;
            }
        }
    }

    /** oa(Ly/g;)V */
    public static void oa(Object self, Object dnsSettings) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dnsSettings";
                    api.kotlin.jvm.internal.Intrinsics.g(dnsSettings, o0);
                    o0 = ((api.y.DnsSettingsFromLink) dnsSettings).c();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).getDnsModuleEnabled();
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    ((api.y.d) self).setDnsModuleEnabled(i0);
                case 3:
                    o0 = ((api.y.DnsSettingsFromLink) dnsSettings).a();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = ((api.y.d) self).getDnsFilteringEnabled();
                    if (i1 == i0) { block = 6; continue; }
                case 5:
                    ((api.y.d) self).setDnsFilteringEnabled(i0);
                case 6:
                    o0 = ((api.y.DnsSettingsFromLink) dnsSettings).f();
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    o1 = ((api.y.d) self).getFallbackUpstreamsType();
                    if (o1 == o0) { block = 9; continue; }
                case 8:
                    ((api.y.d) self).setFallbackUpstreamsType(o0);
                case 9:
                    o0 = ((api.y.DnsSettingsFromLink) dnsSettings).e();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    l0 = ((api.java.lang.Number) o0).longValue();
                    l2 = ((api.y.d) self).getRequestTimeout();
                    i2 = Long.compare(l2, l0);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o0 = api.java.lang.Long.valueOf(l0);
                    ((api.y.d) self).Nb(o0);
                case 12:
                    o0 = ((api.y.DnsSettingsFromLink) dnsSettings).d();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o1 = api.y.DnsFilteringManager$c$a.a;
                    ((api.y.d) self).xb(o0, o1);
                case 14:
                    dnsSettings = ((api.y.DnsSettingsFromLink) dnsSettings).b();
                    if (dnsSettings == null) { block = 25; continue; }
                case 15:
                    dnsSettings = ((api.java.lang.Iterable) dnsSettings).iterator();
                case 16:
                    i0 = ((api.java.util.Iterator) dnsSettings).hasNext();
                    if (i0 == 0) { block = 25; continue; }
                case 17:
                    o0 = ((api.java.util.Iterator) dnsSettings).next();
                    o0 = bridge.Runtime.cast(o0, api.y.DnsFilterInfo.class);
                    o1 = ((api.y.d) self).getFiltersWithMeta();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 18:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 21; continue; }
                case 19:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.o1.DnsFilterWithMeta.class);
                    o3 = ((api.o1.DnsFilterWithMeta) o3).a();
                    o3 = ((api.p1.Filter) o3).getSubscriptionUrl();
                    o4 = ((api.y.DnsFilterInfo) o0).getUrl();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    if (i3 == 0) { block = 18; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    i2 = 0;
                    o2 = null;
                case 22:
                    o2 = bridge.Runtime.cast(o2, api.o1.DnsFilterWithMeta.class);
                    if (o2 == null) { block = 24; continue; }
                case 23:
                    i0 = 1;
                    ((api.y.d) self).Q7(o2, i0);
                    block = 16; continue;
                case 24:
                    ((api.y.d) self).o9(o0);
                    block = 16; continue;
                case 25:
                    return;
            }
        }
    }

    /** ob(LI3/b;)Z */
    public static int ob(Object self, Object server) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "server";
                    api.kotlin.jvm.internal.Intrinsics.g(server, o0);
                    o0 = ((api.y.d) self).dnsServersManager;
                    o0 = ((api.H3.DnsServersManager) o0).k();
                    o0 = ((api.H3.DnsServersManager$c) o0).b();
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
                    o1 = bridge.Runtime.cast(o1, api.I3.DnsServer.class);
                    i1 = ((api.I3.DnsServer) o1).getId();
                    i3 = ((api.I3.DnsServer) server).getId();
                    if (i1 != i3) { block = 4; continue; }
                case 6:
                    i2 = 1;
                case 7:
                    return i2;
            }
        }
    }

    /** q4(I)LI3/a; */
    public static Object q4(Object self, int id) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).getProviders();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.I3.DnsProvider.class);
                    i2 = ((api.I3.DnsProvider) o2).getId();
                    if (i2 != id) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.I3.DnsProvider.class);
                    return o1;
            }
        }
    }

    /** r0()Z */
    public static int getBlockEch(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).r0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.y.DnsFilteringManagerImpl$c.a;
                    i0 = ((api.y.DnsFilteringManagerImpl$c) o0).getBLOCK_ECH();
                case 3:
                    return i0;
            }
        }
    }

    /** r1()Z */
    public static int getEnableServfailOnUpstreamsFailure(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).r1();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.y.DnsFilteringManagerImpl$c.a;
                    i0 = ((api.y.DnsFilteringManagerImpl$c) o0).getENABLE_SERVFAIL_ON_UPSTREAMS_FAILURE();
                case 3:
                    return i0;
            }
        }
    }

    /** r6(Lo1/b;ILjava/lang/String;)Lo1/b; */
    public static Object r6(Object self, Object filterWithMeta, int position, Object filterBody) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, oA2 = null;
        int i4 = 0, i5 = 0, i9 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = "filterWithMeta";
                    api.kotlin.jvm.internal.Intrinsics.g(filterWithMeta, oA2);
                    oA2 = "filterBody";
                    api.kotlin.jvm.internal.Intrinsics.g(filterBody, oA2);
                    o0 = ((api.y.d) self).flmCrud;
                    oA2 = ((api.o1.DnsFilterWithMeta) filterWithMeta).a();
                    oA2 = ((api.p1.Filter) oA2).getSubscriptionUrl();
                    if (oA2 != null) { block = 2; continue; }
                case 1:
                    oA2 = "";
                case 2:
                    o1 = oA2;
                    oA2 = ((api.o1.DnsFilterWithMeta) filterWithMeta).a();
                    oA2 = ((api.p1.Filter) oA2).getLastTimeDownloaded();
                    if (oA2 == null) { block = 4; continue; }
                case 3:
                    l2 = ((api.java.util.Date) oA2).getTime();
                    position = 1000;
                    l4 = (long) position;
                    l2 = l2 / l4;
                    block = 5; continue;
                case 4:
                    l2 = 0L;
                case 5:
                    oA2 = ((api.o1.DnsFilterWithMeta) filterWithMeta).c();
                    i4 = ((api.o1.DnsFilterMeta) oA2).a();
                    oA2 = ((api.o1.DnsFilterWithMeta) filterWithMeta).a();
                    oA2 = ((api.p1.Filter) oA2).getName();
                    i5 = ((api.java.lang.CharSequence) oA2).length();
                    i9 = 0;
                    o9 = null;
                    if (i5 <= 0) { block = 7; continue; }
                case 6:
                    o7 = oA2;
                    block = 8; continue;
                case 7:
                    o7 = o9;
                case 8:
                    filterWithMeta = ((api.o1.DnsFilterWithMeta) filterWithMeta).a();
                    filterWithMeta = ((api.p1.Filter) filterWithMeta).getDescription();
                    if (filterWithMeta == null) { block = 13; continue; }
                case 9:
                    position = ((api.java.lang.CharSequence) filterWithMeta).length();
                    if (position <= 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    filterWithMeta = o9;
                case 12:
                    o8 = filterWithMeta;
                    block = 14; continue;
                case 13:
                    o8 = o9;
                case 14:
                    i5 = 0;
                    o5 = null;
                    o6 = filterBody;
                    filterWithMeta = ((api.E.FlmFilterCrudDelegate) o0).s(o1, l2, i4, i5, o6, o7, o8);
                    if (filterWithMeta != null) { block = 16; continue; }
                case 15:
                    return o9;
                case 16:
                    ((api.y.d) self).Bb();
                    filterWithMeta = api.E.FlmModelMapper.d(filterWithMeta);
                    return filterWithMeta;
            }
        }
    }

    /** r8(LI3/b;)LI3/b; */
    public static Object r8(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "server";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.y.d) self).Pb(arg1);
                    o1 = api.y.DnsUpstreamsValidationResult$b.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.y.d.r;
                    iA1 = ((api.I3.DnsServer) arg1).getId();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to validate server ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).debug(arg1);
                    return o1;
                case 2:
                    o0 = ((api.y.d) self).dnsServersManager;
                    o0 = ((api.H3.DnsServersManager) o0).k();
                    o0 = ((api.H3.DnsServersManager$c) o0).b();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.I3.DnsServer.class);
                    i3 = ((api.I3.DnsServer) o3).getId();
                    i4 = ((api.I3.DnsServer) arg1).getId();
                    if (i3 != i4) { block = 3; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o2 = o1;
                case 7:
                    o2 = bridge.Runtime.cast(o2, api.I3.DnsServer.class);
                    if (o2 == null) { block = 15; continue; }
                case 8:
                    o0 = ((api.y.d) self).dnsServersManager;
                    i2 = ((api.I3.DnsServer) arg1).getId();
                    o3 = ((api.I3.DnsServer) arg1).getName();
                    o4 = ((api.I3.DnsServer) arg1).getUpstreams();
                    ((api.H3.DnsServersManager) o0).s(i2, o3, o4);
                    o0 = ((api.y.d) self).dnsServersManager;
                    o0 = ((api.H3.DnsServersManager) o0).k();
                    o0 = ((api.H3.DnsServersManager$c) o0).b();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 9:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 10:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.I3.DnsServer.class);
                    i3 = ((api.I3.DnsServer) o3).getId();
                    i4 = ((api.I3.DnsServer) arg1).getId();
                    if (i3 != i4) { block = 9; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o2 = o1;
                case 13:
                    o2 = bridge.Runtime.cast(o2, api.I3.DnsServer.class);
                    if (o2 == null) { block = 18; continue; }
                case 14:
                    arg1 = ((api.y.d) self).dnsServersManager;
                    ((api.H3.DnsServersManager) arg1).r(o2);
                    o1 = o2;
                    block = 18; continue;
                case 15:
                    o0 = ((api.y.d) self).dnsServersManager;
                    o1 = ((api.I3.DnsServer) arg1).getName();
                    o2 = ((api.I3.DnsServer) arg1).getUpstreams();
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    o2 = api.f7.q.m();
                case 17:
                    arg1 = ((api.I3.DnsServer) arg1).getType();
                    o1 = ((api.H3.DnsServersManager) o0).e(o1, o2, arg1);
                case 18:
                    return o1;
            }
        }
    }

    /** r9(Ljava/util/List;)Z */
    public static int r9(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, o0);
        o0 = api.y.d$i.e;
        o1 = api.y.DnsFilteringManagerImpl$j.$allocate();
        ((api.y.DnsFilteringManagerImpl$j) o1).$init(self);
        iA1 = ((api.y.d) self).Ob(value, o0, o1);
        return iA1;
    }

    /** s4()V */
    public static void s4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).W3(o1);
        return;
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.d) self).zb();
        return o0;
    }

    /** t()J */
    public static long getRequestTimeout(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).t();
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

    /** t0(I)Ljava/lang/Integer; */
    public static Object t0(Object self, int id) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).flmCrud;
                    oA1 = api.java.lang.Integer.valueOf(id);
                    oA1 = api.f7.q.e(oA1);
                    oA1 = ((api.E.FlmFilterCrudDelegate) o0).i(oA1);
                    oA1 = api.f7.q.n0(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.com.adguard.flm.protobuf.RulesCountByFilter.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    id = ((api.com.adguard.flm.protobuf.RulesCountByFilter) oA1).getRules_count();
                    oA1 = api.java.lang.Integer.valueOf(id);
                    block = 3; continue;
                case 2:
                    id = 0;
                    oA1 = null;
                case 3:
                    return oA1;
            }
        }
    }

    /** tb(Z)V */
    public static void setFilterSecureDnsEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.DnsSettingsStorage) o0).O3(oA1);
        return;
    }

    /** u3()Ljava/util/List; */
    public static Object getProviders(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.d) self).dnsServersManager;
        o0 = ((api.H3.DnsServersManager) o0).k();
        o0 = ((api.H3.DnsServersManager$c) o0).d();
        return o0;
    }

    /** v(Lcom/adguard/android/storage/FilterSecureDnsType;)V */
    public static void setFilterSecureDnsType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.y.d) self).dnsSettingsStorage;
        ((api.E1.DnsSettingsStorage) o0).v(arg1);
        return;
    }

    /** v5(Z)V */
    public static void setEnableFallbackForNonFallbackDomains(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.E1.DnsSettingsStorage) o0).K3(oA1);
        return;
    }

    /** w5(Lo1/b;)LD/c; */
    public static Object w5(Object self, Object filterWithMeta) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filterWithMeta";
                    api.kotlin.jvm.internal.Intrinsics.g(filterWithMeta, o0);
                    o0 = ((api.y.d) self).getFiltersWithMeta();
                    o0 = ((api.java.util.List) o0).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.o1.DnsFilterWithMeta.class);
                    i2 = ((api.o1.DnsFilterWithMeta) o2).b();
                    i3 = ((api.o1.DnsFilterWithMeta) filterWithMeta).b();
                    if (i2 != i3) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    i1 = -1;
                case 6:
                    o0 = ((api.y.d) self).flmCrud;
                    i2 = ((api.o1.DnsFilterWithMeta) filterWithMeta).b();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o2 = api.f7.q.e(o2);
                    o0 = ((api.E.FlmFilterCrudDelegate) o0).h(o2);
                    o0 = api.f7.q.n0(o0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.flm.protobuf.FilterListRulesRaw.class);
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.adguard.flm.protobuf.FilterListRulesRaw) o0).getRules();
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    o0 = "";
                case 9:
                    o2 = ((api.y.d) self).flmCrud;
                    iA1 = ((api.o1.DnsFilterWithMeta) filterWithMeta).b();
                    filterWithMeta = api.java.lang.Integer.valueOf(iA1);
                    filterWithMeta = api.f7.q.e(filterWithMeta);
                    ((api.E.FlmFilterCrudDelegate) o2).b(filterWithMeta);
                    ((api.y.d) self).Bb();
                    filterWithMeta = api.D.FilterRemovalResult.$allocate();
                    ((api.D.FilterRemovalResult) filterWithMeta).$init(i1, o0);
                    return filterWithMeta;
            }
        }
    }

    /** wa()V */
    public static void wa(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).J3(o1);
        return;
    }

    /** wb(Ljava/lang/String;J)Z */
    public static int wb(Object self, Object upstream, long timeout) throws Throwable {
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
                        upstream = api.y.DnsFilteringManager$a.a(self, i0, i0, iA1, o2);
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

    /** x2()Z */
    public static int getDetectSearchDomains(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y.d) self).dnsSettingsStorage;
                    o0 = ((api.E1.DnsSettingsStorage) o0).x2();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = api.y.DnsFilteringManagerImpl$c.a;
                    i0 = ((api.y.DnsFilteringManagerImpl$c) o0).getDETECT_SEARCH_DOMAINS();
                case 3:
                    return i0;
            }
        }
    }

    /** xb(Ljava/lang/String;Ly/c$c;)Z */
    public static int xb(Object self, Object dnsServer, Object strategy) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) dnsServer).length();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    dnsServer = api.y.d.r;
                    strategy = "Passed DNS server is empty";
                    ((api.C3.Logger) dnsServer).debug(strategy);
                    return i1;
                case 2:
                    o0 = api.y.d.r;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Try to choose DNS server with name/upstreams ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(dnsServer);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).debug(o2);
                    o2 = "system";
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(dnsServer, o2);
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    ((api.y.d) self).setSelectedServer(o3);
                    dnsServer = "Selected System DNS server";
                    ((api.C3.Logger) o0).debug(dnsServer);
                    return i4;
                case 4:
                    o0 = ((api.y.d) self).getProviders();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o5 = o2;
                    o5 = bridge.Runtime.cast(o5, api.I3.DnsProvider.class);
                    o6 = ((api.y.d) self).localization;
                    o5 = ((api.I3.DnsProvider) o5).f(o6);
                    i5 = api.N8.o.x(o5, dnsServer, i4);
                    if (i5 == 0) { block = 5; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o2 = o3;
                case 9:
                    o2 = bridge.Runtime.cast(o2, api.I3.DnsProvider.class);
                    if (o2 == null) { block = 13; continue; }
                case 10:
                    strategy = ((api.y.d) self).dnsServersManager;
                    o0 = ((api.H3.DnsServersManager) strategy).k();
                    strategy = ((api.H3.DnsServersManager) strategy).l(o2, o0);
                    if (strategy == null) { block = 12; continue; }
                case 11:
                    ((api.y.d) self).setSelectedServer(strategy);
                    strategy = api.y.d.r;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Selected DNS provider ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(dnsServer);
                    dnsServer = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) strategy).debug(dnsServer);
                    return i4;
                case 12:
                    strategy = api.y.d.r;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "No DNS server associated with ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(dnsServer);
                    dnsServer = " name";
                    ((api.java.lang.StringBuilder) o0).append(dnsServer);
                    dnsServer = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) strategy).debug(dnsServer);
                    return i1;
                case 13:
                    o0 = ((api.y.d) self).getCustomServers();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 14:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 17; continue; }
                case 15:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o5 = o2;
                    o5 = bridge.Runtime.cast(o5, api.I3.DnsServer.class);
                    o5 = ((api.I3.DnsServer) o5).getName();
                    o6 = api.java.util.Locale.ROOT;
                    o5 = ((api.java.lang.String) o5).toLowerCase(o6);
                    o7 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o7);
                    o6 = ((api.java.lang.String) dnsServer).toLowerCase(o6);
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o7);
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 == 0) { block = 14; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    o2 = o3;
                case 18:
                    o2 = bridge.Runtime.cast(o2, api.I3.DnsServer.class);
                    o0 = "Selected DNS server: ";
                    if (o2 == null) { block = 20; continue; }
                case 19:
                    ((api.y.d) self).setSelectedServer(o2);
                    dnsServer = api.y.d.r;
                    strategy = ((api.I3.DnsServer) o2).getName();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    ((api.java.lang.StringBuilder) o1).append(strategy);
                    strategy = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) dnsServer).debug(strategy);
                    return i4;
                case 20:
                    o2 = ",";
                    i5 = 2;
                    o2 = api.x3.CharSequenceExtensions.e(dnsServer, o2, i1, i5, o3);
                    o5 = api.java.util.ArrayList.$allocate();
                    i6 = 10;
                    i6 = api.f7.q.x(o2, i6);
                    ((api.java.util.ArrayList) o5).$init(i6);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 21:
                    i6 = ((api.java.util.Iterator) o2).hasNext();
                    if (i6 == 0) { block = 23; continue; }
                case 22:
                    o6 = ((api.java.util.Iterator) o2).next();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o7 = "://";
                    o6 = api.x3.StringExtensions.c(o6, o7);
                    ((api.java.util.Collection) o5).add(o6);
                    block = 21; continue;
                case 23:
                    o2 = ((api.y.d) self).getCustomServers();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 24:
                    i6 = ((api.java.util.Iterator) o2).hasNext();
                    if (i6 == 0) { block = 33; continue; }
                case 25:
                    o6 = ((api.java.util.Iterator) o2).next();
                    o7 = o6;
                    o7 = bridge.Runtime.cast(o7, api.I3.DnsServer.class);
                    o7 = ((api.I3.DnsServer) o7).getUpstreams();
                    if (o7 == null) { block = 24; continue; }
                case 26:
                    i8 = ((api.java.util.Collection) o7).size();
                    i9 = ((api.java.util.Collection) o5).size();
                    if (i8 == i9) { block = 28; continue; }
                case 27:
                    block = 24; continue;
                case 28:
                    o7 = api.f7.q.b1(o7);
                    o8 = ((api.java.util.Collection) o5).iterator();
                case 29:
                    i9 = ((api.java.util.Iterator) o8).hasNext();
                    if (i9 == 0) { block = 34; continue; }
                case 30:
                    o9 = ((api.java.util.Iterator) o8).next();
                    i10 = ((api.java.util.List) o7).contains(o9);
                    if (i10 != 0) { block = 32; continue; }
                case 31:
                    block = 24; continue;
                case 32:
                    ((api.java.util.List) o7).remove(o9);
                    block = 29; continue;
                case 33:
                    o6 = o3;
                case 34:
                    o6 = bridge.Runtime.cast(o6, api.I3.DnsServer.class);
                    if (o6 == null) { block = 36; continue; }
                case 35:
                    ((api.y.d) self).setSelectedServer(o6);
                    dnsServer = api.y.d.r;
                    strategy = ((api.I3.DnsServer) o6).getName();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    ((api.java.lang.StringBuilder) o1).append(strategy);
                    strategy = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) dnsServer).debug(strategy);
                    return i4;
                case 36:
                    o0 = ((api.y.d) self).getProviders();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 37:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 51; continue; }
                case 38:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.I3.DnsProvider.class);
                    o6 = ((api.I3.DnsProvider) o2).getServers();
                    o6 = ((api.java.lang.Iterable) o6).iterator();
                case 39:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 48; continue; }
                case 40:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.I3.FeaturedDnsServer.class);
                    o8 = ((api.I3.DnsServer) o8).getUpstreams();
                    if (o8 == null) { block = 39; continue; }
                case 41:
                    i9 = ((api.java.util.Collection) o8).size();
                    i10 = ((api.java.util.Collection) o5).size();
                    if (i9 == i10) { block = 43; continue; }
                case 42:
                    block = 39; continue;
                case 43:
                    o8 = api.f7.q.b1(o8);
                    o9 = ((api.java.util.Collection) o5).iterator();
                case 44:
                    i10 = ((api.java.util.Iterator) o9).hasNext();
                    if (i10 == 0) { block = 49; continue; }
                case 45:
                    o10 = ((api.java.util.Iterator) o9).next();
                    i11 = ((api.java.util.List) o8).contains(o10);
                    if (i11 != 0) { block = 47; continue; }
                case 46:
                    block = 39; continue;
                case 47:
                    ((api.java.util.List) o8).remove(o10);
                    block = 44; continue;
                case 48:
                    o7 = o3;
                case 49:
                    o7 = bridge.Runtime.cast(o7, api.I3.FeaturedDnsServer.class);
                    if (o7 == null) { block = 37; continue; }
                case 50:
                    ((api.y.d) self).setSelectedServer(o7);
                    dnsServer = api.y.d.r;
                    strategy = ((api.y.d) self).localization;
                    strategy = ((api.I3.DnsProvider) o2).f(strategy);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Selected DNS provider: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(strategy);
                    strategy = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) dnsServer).debug(strategy);
                    return i4;
                case 51:
                    o0 = api.g.DnsUpstreamExtensions.a(o5);
                    if (o0 != null) { block = 53; continue; }
                case 52:
                    dnsServer = api.y.d.r;
                    strategy = "Received incorrect DNS server name or DNS server type";
                    ((api.C3.Logger) dnsServer).debug(strategy);
                    return i1;
                case 53:
                    i1 = (strategy instanceof api.y.DnsFilteringManager$c$b ? 1 : 0);
                    if (i1 == 0) { block = 55; continue; }
                case 54:
                    strategy = bridge.Runtime.cast(strategy, api.y.DnsFilteringManager$c$b.class);
                    dnsServer = ((api.y.DnsFilteringManager$c$b) strategy).a();
                    block = 56; continue;
                case 55:
                    iA2 = (strategy instanceof api.y.DnsFilteringManager$c$a ? 1 : 0);
                    if (iA2 == 0) { block = 57; continue; }
                case 56:
                    strategy = ((api.y.d) self).dnsServersManager;
                    ((api.H3.DnsServersManager) strategy).e(dnsServer, o5, o0);
                    strategy = api.y.d.r;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "DNS server ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(dnsServer);
                    dnsServer = " selected";
                    ((api.java.lang.StringBuilder) o0).append(dnsServer);
                    dnsServer = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.Logger) strategy).debug(dnsServer);
                    return i4;
                case 57:
                    dnsServer = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) dnsServer).$init();
                    throw (Throwable) dnsServer;
            }
        }
    }

    /** yb()Ljava/util/List; */
    public static Object yb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l8 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.y.d) self).getDnsFilteringEnabled();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.f7.q.m();
                    return o0;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = api.java.io.File.$allocate();
                    o3 = ((api.y.d) self).context;
                    o3 = ((api.android.content.Context) o3).getFilesDir();
                    o4 = "dns_filters";
                    ((api.java.io.File) o2).$init(o3, o4);
                    ((api.java.io.File) o2).mkdirs();
                    o3 = ((api.y.d) self).getFiltersWithMeta();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 3:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 6; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.o1.DnsFilterWithMeta.class);
                    o6 = ((api.o1.DnsFilterWithMeta) o6).c();
                    i6 = ((api.o1.DnsFilterMeta) o6).a();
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
                    o4 = bridge.Runtime.cast(o4, api.o1.DnsFilterWithMeta.class);
                    o5 = api.java.io.File.$allocate();
                    i6 = ((api.o1.DnsFilterWithMeta) o4).b();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "filter_";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(i6);
                    o6 = ".txt";
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    o6 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.java.io.File) o5).$init(o2, o6);
                    o6 = ((api.y.d) self).flmCrud;
                    i7 = ((api.o1.DnsFilterWithMeta) o4).b();
                    o8 = ((api.java.io.File) o5).getAbsolutePath();
                    o9 = "getAbsolutePath(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o8, o9);
                    i6 = ((api.E.FlmFilterCrudDelegate) o6).t(i7, o8);
                    i7 = 0;
                    o7 = null;
                    if (i6 == 0) { block = 11; continue; }
                case 9:
                    i6 = ((api.java.io.File) o5).exists();
                    if (i6 == 0) { block = 11; continue; }
                case 10:
                    o6 = api.com.adguard.dnslibs.proxy.FilterParams.$allocate();
                    i4 = ((api.o1.DnsFilterWithMeta) o4).b();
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
                    o6 = api.y.d.r;
                    i8 = ((api.o1.DnsFilterWithMeta) o4).b();
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    o10 = "Reusing existing DNS filter ";
                    ((api.java.lang.StringBuilder) o9).append(o10);
                    ((api.java.lang.StringBuilder) o9).append(i8);
                    o8 = ": rules not available in FLM DB";
                    ((api.java.lang.StringBuilder) o9).append(o8);
                    o8 = ((api.java.lang.StringBuilder) o9).$toString();
                    ((api.C3.Logger) o6).warn(o8);
                    o6 = api.com.adguard.dnslibs.proxy.FilterParams.$allocate();
                    i4 = ((api.o1.DnsFilterWithMeta) o4).b();
                    o5 = ((api.java.io.File) o5).getAbsolutePath();
                    ((api.com.adguard.dnslibs.proxy.FilterParams) o6).$init(i4, o5, i7);
                    ((api.java.util.ArrayList) o0).add(o6);
                    block = 7; continue;
                case 14:
                    o5 = api.y.d.r;
                    i6 = ((api.o1.DnsFilterWithMeta) o4).b();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Skipping DNS filter ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(i6);
                    o6 = ": rules not available on disk";
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    o6 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.Logger) o5).warn(o6);
                    i4 = ((api.o1.DnsFilterWithMeta) o4).b();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    ((api.java.util.List) o1).add(o4);
                    block = 7; continue;
                case 15:
                    i2 = ((api.java.util.Collection) o1).isEmpty();
                    i3 = 1;
                    i2 = i2 ^ i3;
                    if (i2 == 0) { block = 17; continue; }
                case 16:
                    o2 = ((api.y.d) self).threading;
                    o2 = ((api.m3.Threading) o2).getBackground();
                    o4 = api.y.DnsFilteringManagerImpl$e.$allocate();
                    ((api.y.DnsFilteringManagerImpl$e) o4).$init(o1, self);
                    ((api.m3.WorkExecutor$P) o2).d(o4);
                case 17:
                    i1 = ((api.y.d) self).getUserFiltersEnabled();
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    o1 = api.com.adguard.dnslibs.proxy.FilterParams.$allocate();
                    i2 = -1;
                    o4 = ((api.y.d) self).Ab();
                    ((api.com.adguard.dnslibs.proxy.FilterParams) o1).$init(i2, o4, i3);
                    ((api.java.util.ArrayList) o0).add(o1);
                case 19:
                    return o0;
            }
        }
    }

    /** z9()V */
    public static void z9(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.y.d) self).dnsSettingsStorage;
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorage) o0).P3(o1);
        return;
    }

    /** za(Ljava/lang/Long;)Z */
    public static int za(Object self, Object value) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.y.DnsFilteringManagerImpl$o.$allocate();
        ((api.y.DnsFilteringManagerImpl$o) o0).$init(self);
        iA1 = ((api.y.d) self).Cb(value, o0);
        return iA1;
    }

    /** zb()LT/c; */
    public static Object zb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null;
        int i1 = 0, i2 = 0, i3 = 0, i14 = 0, i15 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = api.java.io.File.$allocate();
                    o2 = ((api.y.d) o0).context;
                    o2 = ((api.android.content.Context) o2).getFilesDir();
                    o3 = "dns_filters";
                    ((api.java.io.File) o1).$init(o2, o3);
                    ((api.java.io.File) o1).mkdirs();
                    i2 = ((api.y.d) self).getDnsModuleEnabled();
                    o4 = api.java.lang.Boolean.valueOf(i2);
                    i2 = ((api.y.d) self).getDnsFilteringEnabled();
                    o5 = api.java.lang.Boolean.valueOf(i2);
                    o2 = ((api.y.d) o0).dnsServersStorage;
                    o6 = ((api.H3.DnsServersStorage) o2).y3();
                    o8 = ((api.y.d) self).getCustomServers();
                    o2 = ((api.y.d) o0).dnsServersStorage;
                    o9 = ((api.H3.DnsServersStorage) o2).w3();
                    o10 = ((api.y.d) self).getFallbackUpstreamsType();
                    o11 = ((api.y.d) self).getFallbackUpstreams();
                    o12 = ((api.y.d) self).getBootstrapUpstreams();
                    o13 = ((api.y.d) self).getFallbackDomains();
                    i2 = ((api.y.d) self).getDetectSearchDomains();
                    o14 = api.java.lang.Boolean.valueOf(i2);
                    o15 = ((api.y.d) self).getAdBlockRulesBlockingMode();
                    o16 = ((api.y.d) self).getHostsRulesBlockingMode();
                    l2 = ((api.y.d) self).getRequestTimeout();
                    o17 = api.java.lang.Long.valueOf(l2);
                    l2 = ((api.y.d) self).getBlockedResponseTtlSecs();
                    o18 = api.java.lang.Long.valueOf(l2);
                    o19 = ((api.y.d) self).getCustomBlockingIpv4();
                    o20 = ((api.y.d) self).getCustomBlockingIpv6();
                    l2 = ((api.y.d) self).getDnsCacheSize();
                    o21 = api.java.lang.Long.valueOf(l2);
                    i2 = ((api.y.d) self).getUserFiltersEnabled();
                    o22 = api.java.lang.Boolean.valueOf(i2);
                    o23 = ((api.y.d) self).getAllUserRules();
                    o24 = ((api.y.d) self).getDisabledUserRules();
                    o25 = ((api.y.d) self).getBootstrapUpstreamsType();
                    o2 = ((api.y.d) self).T9();
                    o7 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o2, i3);
                    ((api.java.util.ArrayList) o7).$init(i3);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.o1.DnsFilterWithMeta.class);
                    o26 = o2;
                    o2 = api.java.io.File.$allocate();
                    o37 = o15;
                    i15 = ((api.o1.DnsFilterWithMeta) o3).b();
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
                    o13 = ((api.y.d) o0).flmCrud;
                    i14 = ((api.o1.DnsFilterWithMeta) o3).b();
                    api.kotlin.jvm.internal.Intrinsics.d(o2);
                    ((api.E.FlmFilterCrudDelegate) o13).t(i14, o2);
                    o2 = api.e7.Tuples$t.a(o3, o2);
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
                    i1 = ((api.y.d) self).getBlockEch();
                    o27 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.y.d) self).getTryHttp3ForDoH();
                    o28 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.y.d) self).getEnableServfailOnUpstreamsFailure();
                    o29 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.y.d) self).getEnableFallbackForNonFallbackDomains();
                    o30 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.y.d) self).getEnableUpstreamsValidation();
                    o31 = api.java.lang.Boolean.valueOf(i1);
                    o32 = ((api.y.d) self).getOutboundProxyUpstreams();
                    i1 = ((api.y.d) self).getFilterSecureDnsEnabled();
                    o33 = api.java.lang.Boolean.valueOf(i1);
                    o34 = ((api.y.d) self).getFilterSecureDnsType();
                    i1 = ((api.y.d) self).getPostQuantumCryptographyEnabled();
                    o35 = api.java.lang.Boolean.valueOf(i1);
                    i1 = ((api.y.d) self).getUseSystemDnsResolverForAutomaticDns();
                    o36 = api.java.lang.Boolean.valueOf(i1);
                    o1 = api.T.DnsSettingsImpExData.$allocate();
                    o3 = o1;
                    i2 = 0;
                    o2 = null;
                    o26 = o7;
                    o7 = o2;
                    ((api.T.DnsSettingsImpExData) o3).$init(o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29, o30, o31, o32, o33, o34, o35, o36);
                    return o1;
            }
        }
    }
}
