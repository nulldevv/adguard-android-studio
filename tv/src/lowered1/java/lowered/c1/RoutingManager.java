package lowered.c1;

/** RoutingManager.kt (c1.h) */
public final class RoutingManager {
    /** Lc1/h$a; */
    public static Object h;
    /** LF2/n; */
    public static Object i;
    /** Lt3/a; */
    public Object fsAdapter;
    /** Lc1/i; */
    public Object supporterKit;
    /** Lc1/a; */
    public Object ipv4RoutingSupporter;
    /** Lc1/f; */
    public Object ipv6RoutingResetSupporter;
    /** Lc1/b; */
    public Object ipv6RoutingDisableSupporter;
    /** Lc1/c; */
    public Object ipv6RoutingOverNatSupporter;
    /** Lc1/e; */
    public Object ipv6RoutingOverTransparentProxySupporter;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.c1.RoutingManager$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.c1.RoutingManager$a) o0).$init(o1);
        api.c1.RoutingManager.h = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.c1.RoutingManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.c1.RoutingManager.i = o0;
        return;
    }

    /** <init>(Lt3/a;)V */
    public static void initialize(Object self, Object fsAdapter) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.f(fsAdapter, o0);
        ((api.java.lang.Object) self).$init();
        ((api.c1.RoutingManager) self).fsAdapter = fsAdapter;
        o2 = api.c1.SupporterKit.$allocate();
        o3 = api.c1.RoutingManager.i;
        o0 = api.c1.RoutingManager$n.$allocate();
        ((api.c1.RoutingManager$n) o0).$init(self);
        ((api.c1.SupporterKit) o2).$init(o3, o0);
        ((api.c1.RoutingManager) self).supporterKit = o2;
        o0 = api.c1.IPv4RoutingSupporter.$allocate();
        o1 = api.c1.RoutingManager$d.$allocate();
        ((api.c1.RoutingManager$d) o1).$init(self);
        o4 = api.c1.RoutingManager$e.$allocate();
        ((api.c1.RoutingManager$e) o4).$init(self);
        o5 = api.c1.RoutingManager$f.$allocate();
        ((api.c1.RoutingManager$f) o5).$init(self);
        ((api.c1.IPv4RoutingSupporter) o0).$init(o3, o1, o4, o5);
        ((api.c1.RoutingManager) self).ipv4RoutingSupporter = o0;
        o0 = api.c1.IPv6RoutingResetSupporter.$allocate();
        o1 = api.c1.RoutingManager$k.$allocate();
        ((api.c1.RoutingManager$k) o1).$init(self);
        ((api.c1.IPv6RoutingResetSupporter) o0).$init(o2, o3, o1);
        ((api.c1.RoutingManager) self).ipv6RoutingResetSupporter = o0;
        o0 = api.c1.IPv6RoutingDisableSupporter.$allocate();
        o1 = api.c1.RoutingManager$g.$allocate();
        ((api.c1.RoutingManager$g) o1).$init(self);
        ((api.c1.IPv6RoutingDisableSupporter) o0).$init(o2, o3, o1);
        ((api.c1.RoutingManager) self).ipv6RoutingDisableSupporter = o0;
        o0 = api.c1.IPv6RoutingOverNatSupporter.$allocate();
        o1 = api.c1.RoutingManager$h.$allocate();
        ((api.c1.RoutingManager$h) o1).$init(self);
        ((api.c1.IPv6RoutingOverNatSupporter) o0).$init(o2, o3, o1);
        ((api.c1.RoutingManager) self).ipv6RoutingOverNatSupporter = o0;
        o0 = api.c1.IPv6RoutingOverTransparentProxySupporter.$allocate();
        o5 = api.c1.RoutingManager$i.$allocate();
        ((api.c1.RoutingManager$i) o5).$init(self);
        o6 = api.c1.RoutingManager$j.$allocate();
        ((api.c1.RoutingManager$j) o6).$init(self);
        o1 = o0;
        o4 = fsAdapter;
        ((api.c1.IPv6RoutingOverTransparentProxySupporter) o1).$init(o2, o3, o4, o5, o6);
        ((api.c1.RoutingManager) self).ipv6RoutingOverTransparentProxySupporter = o0;
        return;
    }

    /** a(Lc1/h;)Ljava/lang/String; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.c1.RoutingManager) arg1).getInitTransparentSocketBinaryFilePath();
        return arg1;
    }

    /** b(Lc1/h;)[B */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.c1.RoutingManager) arg1).getIp6tablesExecutableFileCode();
        return arg1;
    }

    /** c(Lc1/h;)[B */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.c1.RoutingManager) arg1).getIptablesExecutableFileCode();
        return arg1;
    }

    /** d()LF2/n; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.c1.RoutingManager.i;
        return o0;
    }

    /** e(Lc1/h;Ljava/lang/String;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.c1.RoutingManager) arg1).r(arg2);
        return;
    }

    /** f(Lc1/g;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z */
    public static int f(Object self, Object arg1, Object excludedUidsWithPackageNames, Object dnsRedirectRules, Object networksToExclude, Object excludedForQuicUidsWithPackageNames, Object quicPorts, Object redirectPorts, Object suitableRedirectRulesExceptDns) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = api.c1.RoutingManager.i;
                    o2 = ((api.c1.IPv6RoutingStrategy) arg1).getExplanation();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Request \'apply an IPV6 routing strategy\' received, strategy: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.F2.Logger) o1).info(o2);
                    o1 = api.c1.RoutingManager$c.a;
                    i2 = ((api.java.lang.Enum) arg1).ordinal();
                    i1 = ((int[]) o1)[i2];
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i1 == i2) { block = 12; continue; }
                case 1:
                    i4 = 2;
                    if (i1 == i4) { block = 11; continue; }
                case 2:
                    i2 = 3;
                    if (i1 == i2) { block = 8; continue; }
                case 3:
                    i2 = 4;
                    if (i1 != i2) { block = 7; continue; }
                case 4:
                    o1 = ((api.c1.RoutingManager) o0).ipv6RoutingResetSupporter;
                    i1 = ((api.c1.IPv6RoutingResetSupporter) o1).a();
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i3;
                case 6:
                    o4 = ((api.c1.RoutingManager) o0).ipv6RoutingOverNatSupporter;
                    o5 = excludedUidsWithPackageNames;
                    o6 = dnsRedirectRules;
                    o7 = networksToExclude;
                    o8 = excludedForQuicUidsWithPackageNames;
                    o9 = quicPorts;
                    o10 = redirectPorts;
                    o11 = suitableRedirectRulesExceptDns;
                    i1 = ((api.c1.IPv6RoutingOverNatSupporter) o4).f(o5, o6, o7, o8, o9, o10, o11);
                    block = 15; continue;
                case 7:
                    o1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) o1).$init();
                    throw (Throwable) o1;
                case 8:
                    o1 = ((api.c1.RoutingManager) o0).ipv6RoutingResetSupporter;
                    i1 = ((api.c1.IPv6RoutingResetSupporter) o1).a();
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i3;
                case 10:
                    o4 = ((api.c1.RoutingManager) o0).ipv6RoutingOverTransparentProxySupporter;
                    o5 = excludedUidsWithPackageNames;
                    o6 = dnsRedirectRules;
                    o7 = networksToExclude;
                    o8 = excludedForQuicUidsWithPackageNames;
                    o9 = quicPorts;
                    o10 = redirectPorts;
                    o11 = suitableRedirectRulesExceptDns;
                    i1 = ((api.c1.IPv6RoutingOverTransparentProxySupporter) o4).h(o5, o6, o7, o8, o9, o10, o11);
                    block = 15; continue;
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.c1.RoutingManager) o0).ipv6RoutingResetSupporter;
                    i1 = ((api.c1.IPv6RoutingResetSupporter) o1).a();
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i3;
                case 14:
                    o1 = ((api.c1.RoutingManager) o0).ipv6RoutingDisableSupporter;
                    i1 = ((api.c1.IPv6RoutingDisableSupporter) o1).a();
                case 15:
                    return i1;
            }
        }
    }

    /** g(ZZLcom/adguard/android/storage/RoutingMode;)Lc1/h$b; */
    public static Object g(Object self, int activeIPv6NetworkInterfaceExists, int ipv6FilteringEnabled, Object routingMode) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "routingMode";
                    api.kotlin.jvm.internal.Intrinsics.f(routingMode, o0);
                    o0 = api.com.adguard.android.storage.RoutingMode.AutoProxy;
                    if (routingMode == o0) { block = 2; continue; }
                case 1:
                    oA1 = api.c1.IPv6RoutingStrategy.DoNothing;
                    block = 12; continue;
                case 2:
                    if (ipv6FilteringEnabled != 0) { block = 5; continue; }
                case 3:
                    if (activeIPv6NetworkInterfaceExists == 0) { block = 5; continue; }
                case 4:
                    oA1 = api.c1.IPv6RoutingStrategy.DisableRouting;
                    block = 12; continue;
                case 5:
                    if (ipv6FilteringEnabled != 0) { block = 7; continue; }
                case 6:
                    oA1 = api.c1.IPv6RoutingStrategy.DoNothing;
                    block = 12; continue;
                case 7:
                    if (activeIPv6NetworkInterfaceExists != 0) { block = 9; continue; }
                case 8:
                    oA1 = api.c1.IPv6RoutingStrategy.DoNothing;
                    block = 12; continue;
                case 9:
                    oA1 = ((api.c1.RoutingManager) self).supporterKit;
                    activeIPv6NetworkInterfaceExists = ((api.c1.SupporterKit) oA1).c();
                    if (activeIPv6NetworkInterfaceExists == 0) { block = 11; continue; }
                case 10:
                    oA1 = api.c1.IPv6RoutingStrategy.RouteUsingNatTable;
                    block = 12; continue;
                case 11:
                    oA1 = api.c1.IPv6RoutingStrategy.RouteUsingTransparentProxy;
                case 12:
                    oA2 = api.c1.RoutingManager$b.$allocate();
                    ((api.c1.RoutingManager$b) oA2).$init(oA1);
                    return oA2;
            }
        }
    }

    /** h(LW2/a;)Ljava/util/HashMap; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.W2.ExcludedApps) arg1).getAppsMap();
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o3 = ((api.java.util.Map) o0).get(o1);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    ((api.java.util.Map) o0).put(o1, o3);
                case 4:
                    o3 = bridge.Runtime.cast(o3, api.java.util.ArrayList.class);
                    ((api.java.util.ArrayList) o3).add(o2);
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** i(Ljava/util/List;)Ljava/util/List; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.N0.NetworkRule.class);
                    o3 = ((api.N0.NetworkRule) o2).e();
                    o4 = api.com.adguard.corelibs.network.Protocol.UDP;
                    if (o3 == o4) { block = 5; continue; }
                case 3:
                    o3 = ((api.N0.NetworkRule) o2).e();
                    o4 = api.com.adguard.corelibs.network.Protocol.TCP;
                    if (o3 == o4) { block = 5; continue; }
                case 4:
                    block = 1; continue;
                case 5:
                    o3 = ((api.N0.NetworkRule) o2).f();
                    if (o3 == null) { block = 1; continue; }
                case 6:
                    o3 = ((api.java.net.InetSocketAddress) o3).getAddress();
                    if (o3 == null) { block = 1; continue; }
                case 7:
                    i3 = ((api.java.net.InetAddress) o3).isLinkLocalAddress();
                    if (i3 != 0) { block = 1; continue; }
                case 8:
                    o3 = ((api.N0.NetworkRule) o2).d();
                    i3 = ((api.o1.PortRange) o3).b();
                    i4 = 53;
                    if (i3 != i4) { block = 1; continue; }
                case 9:
                    o2 = ((api.N0.NetworkRule) o2).d();
                    i2 = ((api.o1.PortRange) o2).c();
                    if (i2 == i4) { block = 11; continue; }
                case 10:
                    block = 1; continue;
                case 11:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 12:
                    return o0;
            }
        }
    }

    /** j(Ljava/util/List;Ljava/util/List;)Ljava/util/List; */
    public static Object j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.N0.NetworkRule.class);
                    i3 = ((api.java.util.List) arg2).contains(o2);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o3 = ((api.N0.NetworkRule) o2).e();
                    o4 = api.com.adguard.corelibs.network.Protocol.TCP;
                    if (o3 == o4) { block = 7; continue; }
                case 5:
                    o3 = ((api.N0.NetworkRule) o2).e();
                    o4 = api.com.adguard.corelibs.network.Protocol.UDP;
                    if (o3 == o4) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    o2 = ((api.N0.NetworkRule) o2).f();
                    if (o2 == null) { block = 1; continue; }
                case 8:
                    o2 = ((api.java.net.InetSocketAddress) o2).getAddress();
                    if (o2 == null) { block = 1; continue; }
                case 9:
                    i2 = ((api.java.net.InetAddress) o2).isLinkLocalAddress();
                    if (i2 != 0) { block = 1; continue; }
                case 10:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 11:
                    return o0;
            }
        }
    }

    /** k()Ljava/lang/String; */
    public static Object getInitTransparentSocketBinaryFilePath(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Build.CPU_ABI;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "/init_transparent_socket/";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "/init_socket";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = ((api.c1.RoutingManager) self).fsAdapter;
                    o2 = ((api.o3.FileSystemAdapter) o2).q();
                    o1 = ((api.o3.Url) o2).b(o1);
                    o2 = ((api.o3.Url) o1).a();
                    o3 = ((api.c1.RoutingManager) self).fsAdapter;
                    i3 = ((api.o3.FileSystemAdapter) o3).r(o1);
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o2 = o4;
                case 3:
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    return o2;
                case 5:
                    o2 = api.t4.AssetsProvider.a;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o5 = "/preset/routes_equipment/init_transparent_socket/";
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o5 = "/adguard_ipv6_proxy_init";
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    o2 = ((api.t4.PlatformSpecificAssetsProvider) o2).b(o3);
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    o1 = api.c1.RoutingManager.i;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The \'adguard_ipv6_proxy_init\' file has not been found, the \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = "\' arch is not supported yet";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o1).error(o0);
                    return o4;
                case 7:
                    o0 = ((api.c1.RoutingManager) self).fsAdapter;
                    ((api.o3.FileSystemAdapter) o0).o(o1, o2);
                    o0 = ((api.o3.Url) o1).a();
                    return o0;
            }
        }
    }

    /** l()[B */
    public static Object getIp6tablesExecutableFileCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.t4.AssetsProvider.a;
                    o1 = "/preset/routes_equipment/ip6tables";
                    o0 = ((api.t4.PlatformSpecificAssetsProvider) o0).b(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o0 = new byte[i0];
                case 2:
                    return o0;
            }
        }
    }

    /** m()[B */
    public static Object getIptablesExecutableFileCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.t4.AssetsProvider.a;
                    o1 = "/preset/routes_equipment/iptables";
                    o0 = ((api.t4.PlatformSpecificAssetsProvider) o0).b(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o0 = new byte[i0];
                case 2:
                    return o0;
            }
        }
    }

    /** n(ILc1/g;LB6/a;)Z */
    public static int n(Object self, int fd, Object strategy, Object processBeforeMakeSocketTransparent) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "strategy";
                    api.kotlin.jvm.internal.Intrinsics.f(strategy, o0);
                    o0 = "processBeforeMakeSocketTransparent";
                    api.kotlin.jvm.internal.Intrinsics.f(processBeforeMakeSocketTransparent, o0);
                    o0 = api.c1.IPv6RoutingStrategy.RouteUsingTransparentProxy;
                    if (strategy == o0) { block = 2; continue; }
                case 1:
                    fd = 1;
                    return fd;
                case 2:
                    strategy = ((api.c1.RoutingManager) self).ipv6RoutingOverTransparentProxySupporter;
                    fd = ((api.c1.IPv6RoutingOverTransparentProxySupporter) strategy).l(fd, processBeforeMakeSocketTransparent);
                    return fd;
            }
        }
    }

    /** o(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z */
    public static int o(Object self, Object excludedUidsWithPackageNames, Object dnsRedirectRules, Object networksToExclude, Object excludedForQuicUidsWithPackageNames, Object quicPorts, Object redirectPorts, Object suitableRedirectRulesExceptDns) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c1.RoutingManager) self).ipv4RoutingSupporter;
                    i0 = ((api.c1.IPv4RoutingSupporter) o0).k();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    excludedUidsWithPackageNames = null;
                    return iA1;
                case 2:
                    o0 = ((api.c1.RoutingManager) self).ipv4RoutingSupporter;
                    o1 = excludedUidsWithPackageNames;
                    o2 = dnsRedirectRules;
                    o3 = networksToExclude;
                    o4 = excludedForQuicUidsWithPackageNames;
                    o5 = quicPorts;
                    o6 = redirectPorts;
                    o7 = suitableRedirectRulesExceptDns;
                    iA1 = ((api.c1.IPv4RoutingSupporter) o0).h(o1, o2, o3, o4, o5, o6, o7);
                    return iA1;
            }
        }
    }

    /** p(Lc1/g;LW2/a;Ljava/util/List;Ljava/util/List;Ljava/util/List;LW2/a;)Z */
    public static int p(Object self, Object strategy, Object excludedApps, Object redirectRules, Object ipv4NetworksToExclude, Object ipv6NetworksToExclude, Object excludedForQuicApps) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    o0 = excludedApps;
                    o1 = redirectRules;
                    o2 = excludedForQuicApps;
                    o3 = "strategy";
                    o8 = strategy;
                    api.kotlin.jvm.internal.Intrinsics.f(o8, o3);
                    o3 = "excludedApps";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    o3 = "redirectRules";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
                    o3 = "ipv4NetworksToExclude";
                    o4 = ipv4NetworksToExclude;
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o3);
                    o3 = "ipv6NetworksToExclude";
                    o10 = ipv6NetworksToExclude;
                    api.kotlin.jvm.internal.Intrinsics.f(o10, o3);
                    o3 = "excludedForQuicApps";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o3 = api.c1.RoutingManager.i;
                    o5 = "Request \'reset and configure system routes\' received";
                    ((api.F2.Logger) o3).info(o5);
                    o11 = ((api.c1.RoutingManager) o9).h(o0);
                    o12 = ((api.c1.RoutingManager) o9).i(o1);
                    o13 = ((api.c1.RoutingManager) o9).h(o2);
                    i0 = 80;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i2 = 443;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o0 = new api.java.lang.Integer[] {(api.java.lang.Integer) o0, (api.java.lang.Integer) o2};
                    o14 = api.n6.q.p(o0);
                    o0 = ((api.c1.RoutingManager) o9).j(o1, o12);
                    o15 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o15).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.N0.NetworkRule.class);
                    o2 = ((api.N0.NetworkRule) o2).e();
                    o3 = api.com.adguard.corelibs.network.Protocol.TCP;
                    if (o2 != o3) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o15).add(o1);
                    block = 1; continue;
                case 4:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) o12).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 10; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.N0.NetworkRule.class);
                    o2 = ((api.N0.NetworkRule) o2).f();
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    i2 = ((api.java.net.InetSocketAddress) o2).getPort();
                    o3 = api.java.lang.Integer.valueOf(i2);
                case 8:
                    if (o3 == null) { block = 5; continue; }
                case 9:
                    ((api.java.util.Collection) o0).add(o3);
                    block = 5; continue;
                case 10:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.java.lang.Iterable) o15).iterator();
                case 11:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 17; continue; }
                case 12:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.N0.NetworkRule.class);
                    o5 = ((api.N0.NetworkRule) o5).f();
                    if (o5 == null) { block = 14; continue; }
                case 13:
                    i5 = ((api.java.net.InetSocketAddress) o5).getPort();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    block = 15; continue;
                case 14:
                    o5 = o3;
                case 15:
                    if (o5 == null) { block = 11; continue; }
                case 16:
                    ((api.java.util.Collection) o1).add(o5);
                    block = 11; continue;
                case 17:
                    o16 = api.n6.q.H0(o0, o1);
                    o0 = self;
                    o1 = o11;
                    o2 = o12;
                    o3 = ipv4NetworksToExclude;
                    o4 = o13;
                    o5 = o14;
                    o6 = o16;
                    o7 = o15;
                    i0 = ((api.c1.RoutingManager) o0).o(o1, o2, o3, o4, o5, o6, o7);
                    i17 = 0;
                    o17 = null;
                    if (i0 != 0) { block = 19; continue; }
                case 18:
                    return i17;
                case 19:
                    o0 = self;
                    o1 = strategy;
                    o2 = o11;
                    o3 = o12;
                    o4 = ipv6NetworksToExclude;
                    o5 = o13;
                    o6 = o14;
                    o7 = o16;
                    o8 = o15;
                    i0 = ((api.c1.RoutingManager) o0).f(o1, o2, o3, o4, o5, o6, o7, o8);
                    if (i0 != 0) { block = 21; continue; }
                case 20:
                    return i17;
                case 21:
                    o0 = api.c1.RoutingManager.i;
                    o1 = "System routes have been configured successfully";
                    ((api.F2.Logger) o0).info(o1);
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** q()V */
    public static void q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c1.RoutingManager) self).ipv4RoutingSupporter;
        ((api.c1.IPv4RoutingSupporter) o0).k();
        o0 = ((api.c1.RoutingManager) self).ipv6RoutingResetSupporter;
        ((api.c1.IPv6RoutingResetSupporter) o0).a();
        return;
    }

    /** r(Ljava/lang/String;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.c1.RoutingManager.i;
                case 1:
                    try {
                        o1 = api.E4.Scp343.a;
                        o1 = ((api.E4.Scp343) o1).b(arg1);
                        o2 = api.c1.RoutingManager$l.e;
                        o3 = api.c1.RoutingManager$m.$allocate();
                        ((api.c1.RoutingManager$m) o3).$init(arg1, o1);
                        api.X2.ListPrinterPackager$b.a(o2, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to run command ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o0).error(arg1, o1);
                case 4:
                    return;
            }
        }
    }
}
