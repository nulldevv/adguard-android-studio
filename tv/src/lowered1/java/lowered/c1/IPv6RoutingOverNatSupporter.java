package lowered.c1;

/** IPv6RoutingOverNatSupporter.kt (c1.c) */
public final class IPv6RoutingOverNatSupporter {
    /** Lc1/i; */
    public Object kit;
    /** LF2/n; */
    public Object log;
    /** Lkotlin/jvm/functions/Function1; */
    public Object runCommand;

    /** <init>(Lc1/i;LF2/n;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object kit, Object log, Object runCommand) throws Throwable {
        Object o0 = null;
        o0 = "kit";
        api.kotlin.jvm.internal.Intrinsics.f(kit, o0);
        o0 = "log";
        api.kotlin.jvm.internal.Intrinsics.f(log, o0);
        o0 = "runCommand";
        api.kotlin.jvm.internal.Intrinsics.f(runCommand, o0);
        ((api.java.lang.Object) self).$init();
        ((api.c1.IPv6RoutingOverNatSupporter) self).kit = kit;
        ((api.c1.IPv6RoutingOverNatSupporter) self).log = log;
        ((api.c1.IPv6RoutingOverNatSupporter) self).runCommand = runCommand;
        return;
    }

    /** a(Ljava/lang/String;Ljava/util/List;)V */
    public static void a(Object self, Object ip6tables, Object quicPorts) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    quicPorts = ((api.java.lang.Iterable) quicPorts).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) quicPorts).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) quicPorts).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = ((api.c1.IPv6RoutingOverNatSupporter) self).runCommand;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(ip6tables);
                    o3 = " -A ADGUARD_OUTPUT -p udp --dport ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    o0 = " -j REJECT";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** b(Ljava/lang/String;Ljava/util/List;)V */
    public static void b(Object self, Object ip6tables, Object redirectPorts) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    redirectPorts = ((api.java.lang.Iterable) redirectPorts).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) redirectPorts).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) redirectPorts).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = ((api.c1.IPv6RoutingOverNatSupporter) self).runCommand;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(ip6tables);
                    o3 = " -A ADGUARD_INPUT -p tcp --dport ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    o0 = " \'!\' -i lo -j REJECT --reject-with tcp-reset";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** c(Ljava/lang/String;Ljava/util/Map;)V */
    public static void c(Object self, Object ip6tables, Object excludedUidsWithPackageNames) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    excludedUidsWithPackageNames = ((api.java.util.Map) excludedUidsWithPackageNames).entrySet();
                    excludedUidsWithPackageNames = ((api.java.util.Set) excludedUidsWithPackageNames).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) excludedUidsWithPackageNames).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) excludedUidsWithPackageNames).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o0 = ((api.java.util.Map$Entry) o0).getKey();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = ((api.c1.IPv6RoutingOverNatSupporter) self).runCommand;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(ip6tables);
                    o3 = " -t nat -A ADGUARD_OUTPUT -m owner --uid-owner ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    o3 = " -j RETURN";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o1 = ((api.c1.IPv6RoutingOverNatSupporter) self).runCommand;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(ip6tables);
                    o4 = " -A ADGUARD_OUTPUT -m owner --uid-owner ";
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** d(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V */
    public static void d(Object self, Object ip6tables, Object excludedForQuicUidsWithPackageNames, Object quicPorts) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    excludedForQuicUidsWithPackageNames = ((api.java.util.Map) excludedForQuicUidsWithPackageNames).entrySet();
                    excludedForQuicUidsWithPackageNames = ((api.java.util.Set) excludedForQuicUidsWithPackageNames).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) excludedForQuicUidsWithPackageNames).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) excludedForQuicUidsWithPackageNames).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o0 = ((api.java.util.Map$Entry) o0).getKey();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = ((api.java.lang.Iterable) quicPorts).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 1; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o3 = ((api.c1.IPv6RoutingOverNatSupporter) self).runCommand;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(ip6tables);
                    o5 = " -A ADGUARD_OUTPUT -p udp -m owner --uid-owner ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i0);
                    o5 = " --dport ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i2);
                    o2 = " -j RETURN";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.kotlin.jvm.functions.Function1) o3).invoke(o2);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** e(Ljava/lang/String;Ljava/util/List;)V */
    public static void e(Object self, Object ip6tables, Object networksToExclude) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    networksToExclude = ((api.java.lang.Iterable) networksToExclude).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) networksToExclude).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) networksToExclude).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = ((api.c1.IPv6RoutingOverNatSupporter) self).runCommand;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(ip6tables);
                    o3 = " -t nat -A ADGUARD_OUTPUT -d ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = " -j RETURN";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                    block = 1; continue;
                case 3:
                    networksToExclude = ((api.c1.IPv6RoutingOverNatSupporter) self).runCommand;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(ip6tables);
                    ip6tables = " -t nat -A ADGUARD_OUTPUT -d ::1 -j RETURN";
                    ((api.java.lang.StringBuilder) o0).append(ip6tables);
                    ip6tables = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.kotlin.jvm.functions.Function1) networksToExclude).invoke(ip6tables);
                    return;
            }
        }
    }

    /** f(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z */
    public static int f(Object self, Object excludedUidsWithPackageNames, Object dnsRedirectRules, Object networksToExclude, Object excludedForQuicUidsWithPackageNames, Object quicPorts, Object redirectPorts, Object suitableRedirectRulesExceptDns) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "excludedUidsWithPackageNames";
                    api.kotlin.jvm.internal.Intrinsics.f(excludedUidsWithPackageNames, o0);
                    o0 = "dnsRedirectRules";
                    api.kotlin.jvm.internal.Intrinsics.f(dnsRedirectRules, o0);
                    o0 = "networksToExclude";
                    api.kotlin.jvm.internal.Intrinsics.f(networksToExclude, o0);
                    o0 = "excludedForQuicUidsWithPackageNames";
                    api.kotlin.jvm.internal.Intrinsics.f(excludedForQuicUidsWithPackageNames, o0);
                    o0 = "quicPorts";
                    api.kotlin.jvm.internal.Intrinsics.f(quicPorts, o0);
                    o0 = "redirectPorts";
                    api.kotlin.jvm.internal.Intrinsics.f(redirectPorts, o0);
                    o0 = "suitableRedirectRulesExceptDns";
                    api.kotlin.jvm.internal.Intrinsics.f(suitableRedirectRulesExceptDns, o0);
                    o0 = ((api.c1.IPv6RoutingOverNatSupporter) self).log;
                    o1 = "Request \'configure IPv6 system routes using a nat table\' received";
                    ((api.F2.Logger) o0).info(o1);
                    o0 = ((api.c1.IPv6RoutingOverNatSupporter) self).kit;
                    o0 = ((api.c1.SupporterKit) o0).getIp6tablesPathBox();
                    o0 = ((api.m2.CacheBox) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    excludedUidsWithPackageNames = ((api.c1.IPv6RoutingOverNatSupporter) self).log;
                    dnsRedirectRules = "The \'ip6tables\' file is not found, can\'t configure routes";
                    ((api.F2.Logger) excludedUidsWithPackageNames).error(dnsRedirectRules);
                    iA1 = 0;
                    excludedUidsWithPackageNames = null;
                    return iA1;
                case 2:
                    ((api.c1.IPv6RoutingOverNatSupporter) self).g(o0);
                    ((api.c1.IPv6RoutingOverNatSupporter) self).c(o0, excludedUidsWithPackageNames);
                    ((api.c1.IPv6RoutingOverNatSupporter) self).h(o0, dnsRedirectRules);
                    ((api.c1.IPv6RoutingOverNatSupporter) self).e(o0, networksToExclude);
                    ((api.c1.IPv6RoutingOverNatSupporter) self).d(o0, excludedForQuicUidsWithPackageNames, quicPorts);
                    ((api.c1.IPv6RoutingOverNatSupporter) self).a(o0, quicPorts);
                    ((api.c1.IPv6RoutingOverNatSupporter) self).b(o0, redirectPorts);
                    ((api.c1.IPv6RoutingOverNatSupporter) self).h(o0, suitableRedirectRulesExceptDns);
                    excludedUidsWithPackageNames = ((api.c1.IPv6RoutingOverNatSupporter) self).log;
                    dnsRedirectRules = "System IPv6 routes have been configured successfully";
                    ((api.F2.Logger) excludedUidsWithPackageNames).info(dnsRedirectRules);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** g(Ljava/lang/String;)V */
    public static void g(Object self, Object ip6tables) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.c1.IPv6RoutingOverNatSupporter) self).runCommand;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(ip6tables);
        o2 = " -t nat -N ADGUARD_OUTPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.c1.IPv6RoutingOverNatSupporter) self).runCommand;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(ip6tables);
        o2 = " -t nat -I OUTPUT -j ADGUARD_OUTPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.c1.IPv6RoutingOverNatSupporter) self).runCommand;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(ip6tables);
        o2 = " -N ADGUARD_OUTPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.c1.IPv6RoutingOverNatSupporter) self).runCommand;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(ip6tables);
        o2 = " -I OUTPUT -j ADGUARD_OUTPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.c1.IPv6RoutingOverNatSupporter) self).runCommand;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(ip6tables);
        o2 = " -N ADGUARD_INPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.c1.IPv6RoutingOverNatSupporter) self).runCommand;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(ip6tables);
        ip6tables = " -I INPUT -j ADGUARD_INPUT";
        ((api.java.lang.StringBuilder) o1).append(ip6tables);
        ip6tables = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(ip6tables);
        return;
    }

    /** h(Ljava/lang/String;Ljava/util/List;)V */
    public static void h(Object self, Object ip6tables, Object redirectRules) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    redirectRules = ((api.java.lang.Iterable) redirectRules).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) redirectRules).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) redirectRules).next();
                    o0 = bridge.Runtime.cast(o0, api.N0.NetworkRule.class);
                    o1 = ((api.N0.NetworkRule) o0).f();
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    i1 = ((api.java.net.InetSocketAddress) o1).getPort();
                    o2 = ((api.N0.NetworkRule) o0).c();
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    o2 = "::0/0";
                case 5:
                    o3 = ((api.N0.NetworkRule) o0).d();
                    o3 = api.g.PortRangeExtensions.a(o3);
                    o0 = ((api.N0.NetworkRule) o0).e();
                    o4 = api.c1.IPv6RoutingOverNatSupporter$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o4)[i0];
                    i4 = 1;
                    o5 = " -j REDIRECT --to ";
                    o6 = " --dport ";
                    if (i0 == i4) { block = 9; continue; }
                case 6:
                    i4 = 2;
                    if (i0 == i4) { block = 8; continue; }
                case 7:
                    block = 1; continue;
                case 8:
                    o0 = ((api.c1.IPv6RoutingOverNatSupporter) self).runCommand;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(ip6tables);
                    o7 = " -t nat -A ADGUARD_OUTPUT -p udp -d ";
                    ((api.java.lang.StringBuilder) o4).append(o7);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(o6);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i1);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    block = 1; continue;
                case 9:
                    o0 = ((api.c1.IPv6RoutingOverNatSupporter) self).runCommand;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(ip6tables);
                    o7 = " -t nat -A ADGUARD_OUTPUT -p tcp -d ";
                    ((api.java.lang.StringBuilder) o4).append(o7);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(o6);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i1);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    block = 1; continue;
                case 10:
                    return;
            }
        }
    }
}
