package lowered.S0;

/** ProtectionSettingsManagerImpl.kt (S0.d) */
public final class ProtectionSettingsManagerImpl {
    /** LS0/d$b; */
    public static Object g;
    /** LF2/n; */
    public static Object h;
    /** Lt1/P; */
    public Object storage;
    /** LU0/a; */
    public Object settingsManager;
    /** LS0/b; */
    public Object assistant;
    /** Lp2/K; */
    public Object singleThread;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.S0.ProtectionSettingsManagerImpl$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.S0.ProtectionSettingsManagerImpl$b) o0).$init(o1);
        api.S0.ProtectionSettingsManagerImpl.g = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.S0.ProtectionSettingsManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.S0.ProtectionSettingsManagerImpl.h = o0;
        return;
    }

    /** <init>(Lt1/P;LU0/a;LS0/b;Lp2/e;Lp2/M;)V */
    public static void initialize(Object self, Object storage, Object settingsManager, Object assistant, Object bus, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.f(storage, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.Intrinsics.f(settingsManager, o0);
        o0 = "assistant";
        api.kotlin.jvm.internal.Intrinsics.f(assistant, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.S0.ProtectionSettingsManagerImpl) self).storage = storage;
        ((api.S0.ProtectionSettingsManagerImpl) self).settingsManager = settingsManager;
        ((api.S0.ProtectionSettingsManagerImpl) self).assistant = assistant;
        storage = "protection-settings-manager-initialization";
        storage = ((api.p2.Threading) threading).b(storage);
        ((api.S0.ProtectionSettingsManagerImpl) self).singleThread = storage;
        settingsManager = api.S0.ProtectionSettingsManagerImpl$a.$allocate();
        ((api.S0.ProtectionSettingsManagerImpl$a) settingsManager).$init(self, bus);
        ((api.p2.WorkExecutor$O) storage).a(settingsManager);
        return;
    }

    /** O0()LF2/n; */
    public static Object O0() throws Throwable {
        Object o0 = null;
        o0 = api.S0.ProtectionSettingsManagerImpl.h;
        return o0;
    }

    /** R1(LS0/d;Lh3/b;)V */
    public static void R1(Object arg1, Object arg2) throws Throwable {
        ((api.S0.ProtectionSettingsManagerImpl) arg1).i2(arg2);
        return;
    }

    /** S1(LS0/d;)V */
    public static void S1(Object arg1) throws Throwable {
        ((api.S0.ProtectionSettingsManagerImpl) arg1).j2();
        return;
    }

    /** i2(Lh3/b;)V */
    public static void i2(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h3.StorageChanged) event).a();
                    i1 = (o0 instanceof api.o1.StorageKey ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.o1.StorageKey.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.S0.ProtectionSettingsManagerImpl.h;
                    event = ((api.h3.StorageChanged) event).a();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown storage key: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(event);
                    event = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.Logger) o0).debug(event);
                    return;
                case 5:
                    event = api.S0.ProtectionSettingsManagerImpl$d.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    iA1 = ((int[]) event)[i0];
                    i0 = 1;
                    if (iA1 == i0) { block = 9; continue; }
                case 6:
                    i0 = 2;
                    if (iA1 == i0) { block = 9; continue; }
                case 7:
                    i0 = 3;
                    if (iA1 == i0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    ((api.S0.ProtectionSettingsManagerImpl) self).j2();
                case 10:
                    return;
            }
        }
    }

    /** C()J */
    public static long getVpnRevocationRecoveryRescheduleDelay(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.t1.ProtectionSettingsStorage) o0).C();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).assistant;
                    l0 = ((api.S0.ProtectionSettingsManagerAssistant) o0).a();
                case 3:
                    return l0;
            }
        }
    }

    /** K()Ljava/lang/String; */
    public static Object getExcludedPackagesAndUids(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.t1.ProtectionSettingsStorage) o0).K();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).W1();
                case 2:
                    return o0;
            }
        }
    }

    /** P1()Ljava/lang/Object; */
    public static Object P1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S0.ProtectionSettingsManagerImpl) self).T1();
        return o0;
    }

    /** S()Ljava/lang/String; */
    public static Object getCertificatesCacheDir(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S0.ProtectionSettingsManagerImpl) self).storage;
        o0 = ((api.t1.ProtectionSettingsStorage) o0).S();
        return o0;
    }

    /** T1()La0/a; */
    public static Object T1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i2 = 0, i3 = 0, i7 = 0, i8 = 0, i9 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l11 = 0L, l12 = 0L;
        o17 = api.a0.ProtectionSettingsImpExData.$allocate();
        o0 = o17;
        o1 = ((api.S0.ProtectionSettingsManagerImpl) self).getPortRanges();
        i2 = ((api.S0.ProtectionSettingsManagerImpl) self).getRemovedHtmlLogEnabled();
        o2 = api.java.lang.Boolean.valueOf(i2);
        i3 = ((api.S0.ProtectionSettingsManagerImpl) self).getScriptletsDebuggingEnabled();
        o3 = api.java.lang.Boolean.valueOf(i3);
        o4 = ((api.S0.ProtectionSettingsManagerImpl) self).getExcludedPackagesAndUids();
        o5 = ((api.S0.ProtectionSettingsManagerImpl) self).getExcludedIPv4Routes();
        o6 = ((api.S0.ProtectionSettingsManagerImpl) self).getExcludedIPv6Routes();
        i7 = ((api.S0.ProtectionSettingsManagerImpl) self).getIpv6FilteringEnabled();
        o7 = api.java.lang.Boolean.valueOf(i7);
        i8 = ((api.S0.ProtectionSettingsManagerImpl) self).getReconfigureAutoProxyOnNetworkChange();
        o8 = api.java.lang.Boolean.valueOf(i8);
        i9 = ((api.S0.ProtectionSettingsManagerImpl) self).getProxyPort();
        o9 = api.java.lang.Integer.valueOf(i9);
        o10 = ((api.S0.ProtectionSettingsManagerImpl) self).getRoutingMode();
        l11 = ((api.S0.ProtectionSettingsManagerImpl) self).getVpnRevocationRecoveryDelay();
        o11 = api.java.lang.Long.valueOf(l11);
        l12 = ((api.S0.ProtectionSettingsManagerImpl) self).getVpnRevocationRecoveryRescheduleDelay();
        o12 = api.java.lang.Long.valueOf(l12);
        o13 = ((api.S0.ProtectionSettingsManagerImpl) self).getQuicBypassPackages();
        i14 = ((api.S0.ProtectionSettingsManagerImpl) self).getTcpKeepAliveProbes();
        o14 = api.java.lang.Boolean.valueOf(i14);
        i15 = ((api.S0.ProtectionSettingsManagerImpl) self).getTcpKeepAliveIdleTimeSeconds();
        o15 = api.java.lang.Integer.valueOf(i15);
        i16 = ((api.S0.ProtectionSettingsManagerImpl) self).getTcpKeepAliveTimeoutSeconds();
        o16 = api.java.lang.Integer.valueOf(i16);
        ((api.a0.ProtectionSettingsImpExData) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16);
        return o17;
    }

    /** U1()Ljava/lang/String; */
    public static Object U1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.t4.AssetsProvider.a;
                    o1 = ((api.S0.ProtectionSettingsManagerImpl) self).assistant;
                    o1 = ((api.S0.ProtectionSettingsManagerAssistant) o1).k();
                    o1 = ((api.S0.ProtectionSettingsManagerImpl) self).a2(o1);
                    o0 = ((api.t4.AssetsProvider) o0).d(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                case 2:
                    return o0;
            }
        }
    }

    /** V0(Z)V */
    public static void setLastTimeProtectionEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.S0.ProtectionSettingsManagerImpl) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.t1.ProtectionSettingsStorage) o0).k(oA1);
        return;
    }

    /** V1()Ljava/lang/String; */
    public static Object V1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.t4.AssetsProvider.a;
                    o1 = "/preset/routes_equipment/ipv6_routes_exclusions.txt";
                    o0 = ((api.t4.AssetsProvider) o0).d(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                case 2:
                    return o0;
            }
        }
    }

    /** W1()Ljava/lang/String; */
    public static Object W1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.t4.AssetsProvider.a;
                    o1 = "/preset/pkg_exclusions.txt";
                    o0 = ((api.t4.AssetsProvider) o0).d(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                case 2:
                    return o0;
            }
        }
    }

    /** X1()Ljava/lang/String; */
    public static Object X1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.t4.AssetsProvider.a;
                    o1 = "/preset/quic_pkg_exclusions.txt";
                    o0 = ((api.t4.AssetsProvider) o0).d(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                case 2:
                    return o0;
            }
        }
    }

    /** Y1()Ljava/lang/String; */
    public static Object getExcludedIPv4Routes(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.t1.ProtectionSettingsStorage) o0).f();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).U1();
                case 2:
                    return o0;
            }
        }
    }

    /** Z1()Ljava/lang/String; */
    public static Object getExcludedIPv6Routes(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.t1.ProtectionSettingsStorage) o0).c();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).V1();
                case 2:
                    return o0;
            }
        }
    }

    /** a2(LS0/d$c;)Ljava/lang/String; */
    public static Object a2(Object self, Object list) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.S0.ProtectionSettingsManagerImpl$d.c;
                    iA1 = ((api.java.lang.Enum) list).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 != i0) { block = 4; continue; }
                case 3:
                    list = "/preset/routes_equipment/ipv4_routes_exclusions.txt";
                    block = 7; continue;
                case 4:
                    list = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) list).$init();
                    throw (Throwable) list;
                case 5:
                    list = "/preset/routes_equipment/ipv4_routes_exclusions_fujitsu.txt";
                    block = 7; continue;
                case 6:
                    list = "/preset/routes_equipment/ipv4_routes_exclusions_fujitsu_only_reserved.txt";
                case 7:
                    return list;
            }
        }
    }

    /** b2()Z */
    public static int getIpv6FilteringEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.t1.ProtectionSettingsStorage) o0).g();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).assistant;
                    i0 = ((api.S0.ProtectionSettingsManagerAssistant) o0).l();
                case 3:
                    return i0;
            }
        }
    }

    /** c2()I */
    public static int getProxyPort(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.t1.ProtectionSettingsStorage) o0).d();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).assistant;
                    i0 = ((api.S0.ProtectionSettingsManagerAssistant) o0).g();
                case 3:
                    return i0;
            }
        }
    }

    /** d2()Z */
    public static int getRemovedHtmlLogEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.t1.ProtectionSettingsStorage) o0).h();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).assistant;
                    i0 = ((api.S0.ProtectionSettingsManagerAssistant) o0).i();
                case 3:
                    return i0;
            }
        }
    }

    /** e0()LS0/a$b; */
    public static Object e0(Object self) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o9 = null;
        int i1 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0;
        o9 = api.S0.ProtectionSettingsManager$b.$allocate();
        i1 = ((api.S0.ProtectionSettingsManagerImpl) self).getProxyPort();
        o2 = ((api.S0.ProtectionSettingsManagerImpl) self).getRoutingMode();
        i3 = ((api.S0.ProtectionSettingsManagerImpl) self).getIpv6FilteringEnabled();
        o0 = ((api.S0.ProtectionSettingsManagerImpl) self).getExcludedIPv4Routes();
        o4 = api.A2.CharSequenceExtensions.c(o0);
        o0 = ((api.S0.ProtectionSettingsManagerImpl) self).getExcludedIPv6Routes();
        o5 = api.A2.CharSequenceExtensions.c(o0);
        i6 = ((api.S0.ProtectionSettingsManagerImpl) self).getTcpKeepAliveProbes();
        i7 = ((api.S0.ProtectionSettingsManagerImpl) self).getTcpKeepAliveIdleTimeSeconds();
        i8 = ((api.S0.ProtectionSettingsManagerImpl) self).getTcpKeepAliveTimeoutSeconds();
        o0 = o9;
        ((api.S0.ProtectionSettingsManager$b) o0).$init(i1, o2, i3, o4, o5, i6, i7, i8);
        return o9;
    }

    /** e2()Z */
    public static int getScriptletsDebuggingEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.t1.ProtectionSettingsStorage) o0).i();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).assistant;
                    i0 = ((api.S0.ProtectionSettingsManagerAssistant) o0).h();
                case 3:
                    return i0;
            }
        }
    }

    /** f2()I */
    public static int getTcpKeepAliveIdleTimeSeconds(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.t1.ProtectionSettingsStorage) o0).e();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).assistant;
                    i0 = ((api.S0.ProtectionSettingsManagerAssistant) o0).b();
                case 3:
                    return i0;
            }
        }
    }

    /** g2()Z */
    public static int getTcpKeepAliveProbes(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.t1.ProtectionSettingsStorage) o0).a();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).assistant;
                    i0 = ((api.S0.ProtectionSettingsManagerAssistant) o0).f();
                case 3:
                    return i0;
            }
        }
    }

    /** h2()I */
    public static int getTcpKeepAliveTimeoutSeconds(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.t1.ProtectionSettingsStorage) o0).b();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).assistant;
                    i0 = ((api.S0.ProtectionSettingsManagerAssistant) o0).m();
                case 3:
                    return i0;
            }
        }
    }

    /** j()Ljava/util/List; */
    public static Object getPortRanges(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.t1.ProtectionSettingsStorage) o0).j();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).assistant;
                    o0 = ((api.S0.ProtectionSettingsManagerAssistant) o0).c();
                case 2:
                    return o0;
            }
        }
    }

    /** j2()V */
    public static void j2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag.HTML_ELEMENT_IN_REMOVED_EVENT;
                    i1 = ((api.S0.ProtectionSettingsManagerImpl) self).getRemovedHtmlLogEnabled();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    o1 = api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag.SCRIPTLETS_DEBUG;
                    i3 = ((api.S0.ProtectionSettingsManagerImpl) self).getScriptletsDebuggingEnabled();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = o2;
                case 6:
                    o3 = api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag.CONTENTSCRIPT_DEBUG;
                    i4 = ((api.S0.ProtectionSettingsManagerImpl) self).getScriptletsDebuggingEnabled();
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o3 = o2;
                case 9:
                    o4 = api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag.PAGE_DEBUG_COMMENTS;
                    o5 = ((api.S0.ProtectionSettingsManagerImpl) self).settingsManager;
                    o5 = ((api.U0.SettingsManager) o5).F();
                    o6 = api.com.adguard.android.storage.LogLevel.Debug;
                    if (o5 != o6) { block = 11; continue; }
                case 10:
                    o2 = o4;
                case 11:
                    o0 = new api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag[] {(api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag) o0, (api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag) o1, (api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag) o3, (api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag) o2};
                    o0 = api.n6.q.r(o0);
                    o1 = "Flag name";
                    o2 = "Flag value";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2};
                    o1 = api.n6.q.p(o1);
                    o2 = api.S0.ProtectionSettingsManagerImpl$e.$allocate();
                    o3 = api.S0.ProtectionSettingsManagerImpl.h;
                    ((api.S0.ProtectionSettingsManagerImpl$e) o2).$init(o3);
                    o3 = api.S0.ProtectionSettingsManagerImpl$f.$allocate();
                    ((api.S0.ProtectionSettingsManagerImpl$f) o3).$init(o0);
                    api.X2.TablePrinterPackager$f.a(o1, o2, o3);
                    o1 = api.com.adguard.corelibs.CoreLibs$DeveloperModeFlag.class;
                    o1 = api.java.util.EnumSet.noneOf(o1);
                    ((api.java.util.AbstractCollection) o1).addAll(o0);
                    api.com.adguard.corelibs.CoreLibs.setDeveloperModeFlags(o1);
                    return;
            }
        }
    }

    /** k0()J */
    public static long getVpnRevocationRecoveryDelay(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.t1.ProtectionSettingsStorage) o0).k0();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).assistant;
                    l0 = ((api.S0.ProtectionSettingsManagerAssistant) o0).j();
                case 3:
                    return l0;
            }
        }
    }

    /** p()Ljava/lang/String; */
    public static Object getQuicBypassPackages(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.t1.ProtectionSettingsStorage) o0).p();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).X1();
                case 2:
                    return o0;
            }
        }
    }

    /** q0()Lcom/adguard/android/storage/RoutingMode; */
    public static Object getRoutingMode(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.t1.ProtectionSettingsStorage) o0).q0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).assistant;
                    o0 = ((api.S0.ProtectionSettingsManagerAssistant) o0).d();
                case 2:
                    return o0;
            }
        }
    }

    /** r()Z */
    public static int getLastTimeProtectionEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.t1.ProtectionSettingsStorage) o0).r();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).assistant;
                    i0 = ((api.S0.ProtectionSettingsManagerAssistant) o0).n();
                case 3:
                    return i0;
            }
        }
    }

    /** v()Z */
    public static int getReconfigureAutoProxyOnNetworkChange(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).storage;
                    o0 = ((api.t1.ProtectionSettingsStorage) o0).v();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.S0.ProtectionSettingsManagerImpl) self).assistant;
                    i0 = ((api.S0.ProtectionSettingsManagerAssistant) o0).e();
                case 3:
                    return i0;
            }
        }
    }

    /** z0()Z */
    public static int z0(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.S0.ProtectionSettingsManager$a.a(self);
        return i0;
    }
}
