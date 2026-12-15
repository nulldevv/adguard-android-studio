package lowered.N0;

/** Configuration.kt (N0.a) */
public final class Configuration {
    public boolean activeIPv6InterfaceExists;
    /** Lw/b$d; */
    public Object paramsFromDnsFiltering;
    /** Lcom/adguard/android/management/filtering/a$c; */
    public Object paramsFromFiltering;
    /** LS0/a$b; */
    public Object paramsFromProtectionSettings;
    /** Lf1/a$a; */
    public Object paramsFromVpnSettings;
    /** LA/f$a; */
    public Object paramsFromExtensions;
    /** LC0/d$b; */
    public Object paramsFromOutboundProxy;
    /** LH/g$c; */
    public Object paramsFromHttpsFiltering;
    /** Lc1/h$b; */
    public Object paramsFromRouting;
    /** Li0/e; */
    public Object functionalityState;
    public boolean fullFunctionalityAvailable;
    /** LN0/f; */
    public Object permissionsChecker;
    /** LW2/a; */
    public Object excludedApps;
    /** LW2/a; */
    public Object bypassQuicPackageExclusions;
    /** Lr/c; */
    public Object connectionsManager;
    /** LC0/c; */
    public Object outboundProxyConfiguration;
    /** Ljava/util/List; */
    public Object networkRules;
    /** Ljava/lang/Integer; */
    public Object localDnsProxyTcpPort;
    /** Ljava/lang/Integer; */
    public Object localDnsProxyTcpPortForFilterSecureDns;
    /** Ljava/lang/Integer; */
    public Object localDnsProxyTcpPortForEchClient;

    /** <init>(ZLw/b$d;Lcom/adguard/android/management/filtering/a$c;LS0/a$b;Lf1/a$a;LA/f$a;LC0/d$b;LH/g$c;Lc1/h$b;Li0/e;ZLN0/f;LW2/a;LW2/a;Lr/c;LC0/c;)V */
    public static void initialize(Object self, int activeIPv6InterfaceExists, Object paramsFromDnsFiltering, Object paramsFromFiltering, Object paramsFromProtectionSettings, Object paramsFromVpnSettings, Object paramsFromExtensions, Object paramsFromOutboundProxy, Object paramsFromHttpsFiltering, Object paramsFromRouting, Object functionalityState, int fullFunctionalityAvailable, Object permissionsChecker, Object excludedApps, Object bypassQuicPackageExclusions, Object connectionsManager, Object outboundProxyConfiguration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i9 = 0;
        o0 = self;
        o1 = paramsFromFiltering;
        o2 = paramsFromProtectionSettings;
        o3 = paramsFromOutboundProxy;
        o4 = paramsFromRouting;
        o5 = permissionsChecker;
        o6 = excludedApps;
        o7 = bypassQuicPackageExclusions;
        o8 = connectionsManager;
        o9 = "paramsFromFiltering";
        api.kotlin.jvm.internal.Intrinsics.f(paramsFromFiltering, o9);
        o9 = "paramsFromProtectionSettings";
        api.kotlin.jvm.internal.Intrinsics.f(paramsFromProtectionSettings, o9);
        o9 = "paramsFromOutboundProxy";
        api.kotlin.jvm.internal.Intrinsics.f(o3, o9);
        o9 = "paramsFromRouting";
        api.kotlin.jvm.internal.Intrinsics.f(o4, o9);
        o9 = "permissionsChecker";
        api.kotlin.jvm.internal.Intrinsics.f(o5, o9);
        o9 = "excludedApps";
        api.kotlin.jvm.internal.Intrinsics.f(o6, o9);
        o9 = "bypassQuicPackageExclusions";
        api.kotlin.jvm.internal.Intrinsics.f(o7, o9);
        o9 = "connectionsManager";
        api.kotlin.jvm.internal.Intrinsics.f(o8, o9);
        ((api.java.lang.Object) self).$init();
        i9 = activeIPv6InterfaceExists;
        ((api.N0.Configuration) o0).activeIPv6InterfaceExists = i9;
        o9 = paramsFromDnsFiltering;
        ((api.N0.Configuration) o0).paramsFromDnsFiltering = o9;
        ((api.N0.Configuration) o0).paramsFromFiltering = o1;
        ((api.N0.Configuration) o0).paramsFromProtectionSettings = o2;
        o1 = paramsFromVpnSettings;
        ((api.N0.Configuration) o0).paramsFromVpnSettings = o1;
        o1 = paramsFromExtensions;
        ((api.N0.Configuration) o0).paramsFromExtensions = o1;
        ((api.N0.Configuration) o0).paramsFromOutboundProxy = o3;
        o1 = paramsFromHttpsFiltering;
        ((api.N0.Configuration) o0).paramsFromHttpsFiltering = o1;
        ((api.N0.Configuration) o0).paramsFromRouting = o4;
        o1 = functionalityState;
        ((api.N0.Configuration) o0).functionalityState = o1;
        i1 = fullFunctionalityAvailable;
        ((api.N0.Configuration) o0).fullFunctionalityAvailable = i1;
        ((api.N0.Configuration) o0).permissionsChecker = o5;
        ((api.N0.Configuration) o0).excludedApps = o6;
        ((api.N0.Configuration) o0).bypassQuicPackageExclusions = o7;
        ((api.N0.Configuration) o0).connectionsManager = o8;
        o1 = outboundProxyConfiguration;
        ((api.N0.Configuration) o0).outboundProxyConfiguration = o1;
        o1 = api.n6.q.m();
        ((api.N0.Configuration) o0).networkRules = o1;
        return;
    }

    /** a()Z */
    public static int getActiveIPv6InterfaceExists(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.N0.Configuration) self).activeIPv6InterfaceExists;
        return i0;
    }

    /** b()LW2/a; */
    public static Object getBypassQuicPackageExclusions(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.Configuration) self).bypassQuicPackageExclusions;
        return o0;
    }

    /** c()Lr/c; */
    public static Object getConnectionsManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.Configuration) self).connectionsManager;
        return o0;
    }

    /** d()LW2/a; */
    public static Object getExcludedApps(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.Configuration) self).excludedApps;
        return o0;
    }

    /** e()Z */
    public static int getFullFunctionalityAvailable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.N0.Configuration) self).fullFunctionalityAvailable;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    if (other == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.lang.Object) other).$getClass();
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o2 = api.N0.Configuration.class;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o2, o1);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    return i2;
                case 7:
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.protection.Configuration";
                    api.kotlin.jvm.internal.Intrinsics.d(other, o1);
                    other = bridge.Runtime.cast(other, api.N0.Configuration.class);
                    i1 = ((api.N0.Configuration) self).activeIPv6InterfaceExists;
                    i3 = ((api.N0.Configuration) other).activeIPv6InterfaceExists;
                    if (i1 == i3) { block = 9; continue; }
                case 8:
                    return i2;
                case 9:
                    o1 = ((api.N0.Configuration) self).paramsFromDnsFiltering;
                    o3 = ((api.N0.Configuration) other).paramsFromDnsFiltering;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 11; continue; }
                case 10:
                    return i2;
                case 11:
                    o1 = ((api.N0.Configuration) self).paramsFromFiltering;
                    o3 = ((api.N0.Configuration) other).paramsFromFiltering;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 13; continue; }
                case 12:
                    return i2;
                case 13:
                    o1 = ((api.N0.Configuration) self).paramsFromProtectionSettings;
                    o3 = ((api.N0.Configuration) other).paramsFromProtectionSettings;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 15; continue; }
                case 14:
                    return i2;
                case 15:
                    o1 = ((api.N0.Configuration) self).paramsFromVpnSettings;
                    o3 = ((api.N0.Configuration) other).paramsFromVpnSettings;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 17; continue; }
                case 16:
                    return i2;
                case 17:
                    o1 = ((api.N0.Configuration) self).paramsFromExtensions;
                    o3 = ((api.N0.Configuration) other).paramsFromExtensions;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 19; continue; }
                case 18:
                    return i2;
                case 19:
                    o1 = ((api.N0.Configuration) self).paramsFromOutboundProxy;
                    o3 = ((api.N0.Configuration) other).paramsFromOutboundProxy;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 21; continue; }
                case 20:
                    return i2;
                case 21:
                    o1 = ((api.N0.Configuration) self).paramsFromHttpsFiltering;
                    o3 = ((api.N0.Configuration) other).paramsFromHttpsFiltering;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 23; continue; }
                case 22:
                    return i2;
                case 23:
                    o1 = ((api.N0.Configuration) self).paramsFromRouting;
                    o3 = ((api.N0.Configuration) other).paramsFromRouting;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 25; continue; }
                case 24:
                    return i2;
                case 25:
                    o1 = ((api.N0.Configuration) self).functionalityState;
                    o3 = ((api.N0.Configuration) other).functionalityState;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 27; continue; }
                case 26:
                    return i2;
                case 27:
                    i1 = ((api.N0.Configuration) self).fullFunctionalityAvailable;
                    i3 = ((api.N0.Configuration) other).fullFunctionalityAvailable;
                    if (i1 == i3) { block = 29; continue; }
                case 28:
                    return i2;
                case 29:
                    o1 = ((api.N0.Configuration) self).permissionsChecker;
                    o3 = ((api.N0.Configuration) other).permissionsChecker;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 31; continue; }
                case 30:
                    return i2;
                case 31:
                    o1 = ((api.N0.Configuration) self).excludedApps;
                    o3 = ((api.N0.Configuration) other).excludedApps;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 33; continue; }
                case 32:
                    return i2;
                case 33:
                    o1 = ((api.N0.Configuration) self).bypassQuicPackageExclusions;
                    o3 = ((api.N0.Configuration) other).bypassQuicPackageExclusions;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 35; continue; }
                case 34:
                    return i2;
                case 35:
                    o1 = ((api.N0.Configuration) self).networkRules;
                    other = ((api.N0.Configuration) other).networkRules;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o1, other);
                    if (iA1 != 0) { block = 37; continue; }
                case 36:
                    return i2;
                case 37:
                    return i0;
            }
        }
    }

    /** f()Li0/e; */
    public static Object getFunctionalityState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.Configuration) self).functionalityState;
        return o0;
    }

    /** g()Ljava/lang/Integer; */
    public static Object getLocalDnsProxyTcpPort(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.Configuration) self).localDnsProxyTcpPort;
        return o0;
    }

    /** h()Ljava/lang/Integer; */
    public static Object getLocalDnsProxyTcpPortForEchClient(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.Configuration) self).localDnsProxyTcpPortForEchClient;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N0.Configuration) self).paramsFromDnsFiltering;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    i0 = i0 * 31;
                    i2 = ((api.N0.Configuration) self).activeIPv6InterfaceExists;
                    i2 = api.java.lang.Boolean.$hashCode(i2);
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.N0.Configuration) self).paramsFromFiltering;
                    i2 = ((api.com.adguard.android.management.filtering.FilteringManager$c) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.N0.Configuration) self).paramsFromProtectionSettings;
                    i2 = ((api.S0.ProtectionSettingsManager$b) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.N0.Configuration) self).paramsFromVpnSettings;
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.N0.Configuration) self).paramsFromExtensions;
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    block = 9; continue;
                case 8:
                    i2 = i1;
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.N0.Configuration) self).paramsFromOutboundProxy;
                    i2 = ((api.C0.OutboundProxyManager$b) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.N0.Configuration) self).paramsFromHttpsFiltering;
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    block = 12; continue;
                case 11:
                    i2 = i1;
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.N0.Configuration) self).paramsFromRouting;
                    i2 = ((api.c1.RoutingManager$b) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.N0.Configuration) self).functionalityState;
                    if (o2 == null) { block = 14; continue; }
                case 13:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 14:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.N0.Configuration) self).fullFunctionalityAvailable;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.N0.Configuration) self).permissionsChecker;
                    i1 = ((api.N0.PermissionsChecker) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.N0.Configuration) self).excludedApps;
                    i1 = ((api.W2.ExcludedApps) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.N0.Configuration) self).bypassQuicPackageExclusions;
                    i1 = ((api.W2.ExcludedApps) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.N0.Configuration) self).networkRules;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()Ljava/lang/Integer; */
    public static Object getLocalDnsProxyTcpPortForFilterSecureDns(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.Configuration) self).localDnsProxyTcpPortForFilterSecureDns;
        return o0;
    }

    /** j()Ljava/util/List; */
    public static Object getNetworkRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.Configuration) self).networkRules;
        return o0;
    }

    /** k()LC0/c; */
    public static Object getOutboundProxyConfiguration(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.Configuration) self).outboundProxyConfiguration;
        return o0;
    }

    /** l()Lw/b$d; */
    public static Object getParamsFromDnsFiltering(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.Configuration) self).paramsFromDnsFiltering;
        return o0;
    }

    /** m()LA/f$a; */
    public static Object getParamsFromExtensions(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.Configuration) self).paramsFromExtensions;
        return o0;
    }

    /** n()Lcom/adguard/android/management/filtering/a$c; */
    public static Object getParamsFromFiltering(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.Configuration) self).paramsFromFiltering;
        return o0;
    }

    /** o()LH/g$c; */
    public static Object getParamsFromHttpsFiltering(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.Configuration) self).paramsFromHttpsFiltering;
        return o0;
    }

    /** p()LC0/d$b; */
    public static Object getParamsFromOutboundProxy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.Configuration) self).paramsFromOutboundProxy;
        return o0;
    }

    /** q()LS0/a$b; */
    public static Object getParamsFromProtectionSettings(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.Configuration) self).paramsFromProtectionSettings;
        return o0;
    }

    /** r()Lc1/h$b; */
    public static Object getParamsFromRouting(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.Configuration) self).paramsFromRouting;
        return o0;
    }

    /** s()Lf1/a$a; */
    public static Object getParamsFromVpnSettings(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.Configuration) self).paramsFromVpnSettings;
        return o0;
    }

    /** t()LN0/f; */
    public static Object getPermissionsChecker(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.Configuration) self).permissionsChecker;
        return o0;
    }

    /** u(Z)V */
    public static void setActiveIPv6InterfaceExists(Object self, int arg1) throws Throwable {
        ((api.N0.Configuration) self).activeIPv6InterfaceExists = arg1;
        return;
    }

    /** v(Ljava/lang/Integer;)V */
    public static void setLocalDnsProxyTcpPort(Object self, Object arg1) throws Throwable {
        ((api.N0.Configuration) self).localDnsProxyTcpPort = arg1;
        return;
    }

    /** w(Ljava/lang/Integer;)V */
    public static void setLocalDnsProxyTcpPortForEchClient(Object self, Object arg1) throws Throwable {
        ((api.N0.Configuration) self).localDnsProxyTcpPortForEchClient = arg1;
        return;
    }

    /** x(Ljava/lang/Integer;)V */
    public static void setLocalDnsProxyTcpPortForFilterSecureDns(Object self, Object arg1) throws Throwable {
        ((api.N0.Configuration) self).localDnsProxyTcpPortForFilterSecureDns = arg1;
        return;
    }

    /** y(Ljava/util/List;)V */
    public static void setNetworkRules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.N0.Configuration) self).networkRules = arg1;
        return;
    }

    /** z(Lw/b$d;)V */
    public static void setParamsFromDnsFiltering(Object self, Object arg1) throws Throwable {
        ((api.N0.Configuration) self).paramsFromDnsFiltering = arg1;
        return;
    }
}
