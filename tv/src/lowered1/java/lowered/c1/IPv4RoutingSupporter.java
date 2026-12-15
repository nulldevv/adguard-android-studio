package lowered.c1;

/** IPv4RoutingSupporter.kt (c1.a) */
public final class IPv4RoutingSupporter {
    /** LF2/n; */
    public Object log;
    /** LB6/a; */
    public Object iptablesExecutableFileCode;
    /** Lkotlin/jvm/functions/Function1; */
    public Object runCommand;
    /** Lc1/i; */
    public Object kit;
    /** Lm2/a; */
    public Object iptablesPathBox;

    /** <init>(LF2/n;LB6/a;LB6/a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object log, Object iptablesExecutableFileCode, Object ip6tablesExecutableFileCode, Object runCommand) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        o0 = "log";
        api.kotlin.jvm.internal.Intrinsics.f(log, o0);
        o0 = "iptablesExecutableFileCode";
        api.kotlin.jvm.internal.Intrinsics.f(iptablesExecutableFileCode, o0);
        o0 = "ip6tablesExecutableFileCode";
        api.kotlin.jvm.internal.Intrinsics.f(ip6tablesExecutableFileCode, o0);
        o0 = "runCommand";
        api.kotlin.jvm.internal.Intrinsics.f(runCommand, o0);
        ((api.java.lang.Object) self).$init();
        ((api.c1.IPv4RoutingSupporter) self).log = log;
        ((api.c1.IPv4RoutingSupporter) self).iptablesExecutableFileCode = iptablesExecutableFileCode;
        ((api.c1.IPv4RoutingSupporter) self).runCommand = runCommand;
        iptablesExecutableFileCode = api.c1.SupporterKit.$allocate();
        ((api.c1.SupporterKit) iptablesExecutableFileCode).$init(log, ip6tablesExecutableFileCode);
        ((api.c1.IPv4RoutingSupporter) self).kit = iptablesExecutableFileCode;
        log = api.m2.CacheBox.$allocate();
        o1 = api.m2.CacheExpire$b.b;
        o4 = api.c1.IPv4RoutingSupporter$b.$allocate();
        ((api.c1.IPv4RoutingSupporter$b) o4).$init(self);
        i5 = 6;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = log;
        ((api.m2.CacheBox) o0).$init(o1, i2, i3, o4, i5, o6);
        ((api.c1.IPv4RoutingSupporter) self).iptablesPathBox = log;
        return;
    }

    /** a(Lc1/a;)LB6/a; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.c1.IPv4RoutingSupporter) arg1).iptablesExecutableFileCode;
        return arg1;
    }

    /** b(Lc1/a;)Lc1/i; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.c1.IPv4RoutingSupporter) arg1).kit;
        return arg1;
    }

    /** c(Ljava/lang/String;Ljava/util/List;)V */
    public static void c(Object self, Object iptables, Object quicPorts) throws Throwable {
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
                    o1 = ((api.c1.IPv4RoutingSupporter) self).runCommand;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(iptables);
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

    /** d(Ljava/lang/String;Ljava/util/List;)V */
    public static void d(Object self, Object iptables, Object redirectPorts) throws Throwable {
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
                    o1 = ((api.c1.IPv4RoutingSupporter) self).runCommand;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(iptables);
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

    /** e(Ljava/lang/String;Ljava/util/Map;)V */
    public static void e(Object self, Object iptables, Object excludedUidsWithPackageNames) throws Throwable {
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
                    o1 = ((api.c1.IPv4RoutingSupporter) self).runCommand;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(iptables);
                    o3 = " -t nat -A ADGUARD_OUTPUT -m owner --uid-owner ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    o3 = " -j RETURN";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o1 = ((api.c1.IPv4RoutingSupporter) self).runCommand;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(iptables);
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

    /** f(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V */
    public static void f(Object self, Object iptables, Object excludedForQuicUidsWithPackageNames, Object quicPorts) throws Throwable {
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
                    o3 = ((api.c1.IPv4RoutingSupporter) self).runCommand;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(iptables);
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

    /** g(Ljava/lang/String;Ljava/util/List;)V */
    public static void g(Object self, Object iptables, Object networksToExclude) throws Throwable {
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
                    o1 = ((api.c1.IPv4RoutingSupporter) self).runCommand;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(iptables);
                    o3 = " -t nat -A ADGUARD_OUTPUT -d ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = " -j RETURN";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                    block = 1; continue;
                case 3:
                    networksToExclude = ((api.c1.IPv4RoutingSupporter) self).runCommand;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(iptables);
                    iptables = " -t nat -A ADGUARD_OUTPUT -d 127.0.0.1 -j RETURN";
                    ((api.java.lang.StringBuilder) o0).append(iptables);
                    iptables = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.kotlin.jvm.functions.Function1) networksToExclude).invoke(iptables);
                    return;
            }
        }
    }

    /** h(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z */
    public static int h(Object self, Object excludedUidsWithPackageNames, Object dnsRedirectRules, Object networksToExclude, Object excludedForQuicUidsWithPackageNames, Object quicPorts, Object redirectPorts, Object suitableRedirectRulesExceptDns) throws Throwable {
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
                    o0 = ((api.c1.IPv4RoutingSupporter) self).log;
                    o1 = "Request \'configure system IPv4 routes\' received";
                    ((api.F2.Logger) o0).info(o1);
                    o0 = ((api.c1.IPv4RoutingSupporter) self).iptablesPathBox;
                    o0 = ((api.m2.CacheBox) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    excludedUidsWithPackageNames = ((api.c1.IPv4RoutingSupporter) self).log;
                    dnsRedirectRules = "The \'iptables\' file is not found, can\'t configure";
                    ((api.F2.Logger) excludedUidsWithPackageNames).warn(dnsRedirectRules);
                    iA1 = 0;
                    excludedUidsWithPackageNames = null;
                    return iA1;
                case 2:
                    ((api.c1.IPv4RoutingSupporter) self).i(o0);
                    ((api.c1.IPv4RoutingSupporter) self).e(o0, excludedUidsWithPackageNames);
                    ((api.c1.IPv4RoutingSupporter) self).j(o0, dnsRedirectRules);
                    ((api.c1.IPv4RoutingSupporter) self).g(o0, networksToExclude);
                    ((api.c1.IPv4RoutingSupporter) self).f(o0, excludedForQuicUidsWithPackageNames, quicPorts);
                    ((api.c1.IPv4RoutingSupporter) self).c(o0, quicPorts);
                    ((api.c1.IPv4RoutingSupporter) self).d(o0, redirectPorts);
                    ((api.c1.IPv4RoutingSupporter) self).j(o0, suitableRedirectRulesExceptDns);
                    excludedUidsWithPackageNames = ((api.c1.IPv4RoutingSupporter) self).log;
                    dnsRedirectRules = "System IPv4 routes have been configured successfully";
                    ((api.F2.Logger) excludedUidsWithPackageNames).info(dnsRedirectRules);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** i(Ljava/lang/String;)V */
    public static void i(Object self, Object iptables) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.c1.IPv4RoutingSupporter) self).runCommand;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(iptables);
        o2 = " -t nat -N ADGUARD_OUTPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.c1.IPv4RoutingSupporter) self).runCommand;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(iptables);
        o2 = " -t nat -I OUTPUT -j ADGUARD_OUTPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.c1.IPv4RoutingSupporter) self).runCommand;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(iptables);
        o2 = " -N ADGUARD_OUTPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.c1.IPv4RoutingSupporter) self).runCommand;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(iptables);
        o2 = " -I OUTPUT -j ADGUARD_OUTPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.c1.IPv4RoutingSupporter) self).runCommand;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(iptables);
        o2 = " -N ADGUARD_INPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.c1.IPv4RoutingSupporter) self).runCommand;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(iptables);
        iptables = " -I INPUT -j ADGUARD_INPUT";
        ((api.java.lang.StringBuilder) o1).append(iptables);
        iptables = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(iptables);
        return;
    }

    /** j(Ljava/lang/String;Ljava/util/List;)V */
    public static void j(Object self, Object iptables, Object redirectRules) throws Throwable {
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
                    o2 = "0.0.0.0/0";
                case 5:
                    o3 = ((api.N0.NetworkRule) o0).d();
                    o3 = api.g.PortRangeExtensions.a(o3);
                    o0 = ((api.N0.NetworkRule) o0).e();
                    o4 = api.c1.IPv4RoutingSupporter$a.a;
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
                    o0 = ((api.c1.IPv4RoutingSupporter) self).runCommand;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(iptables);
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
                    o0 = ((api.c1.IPv4RoutingSupporter) self).runCommand;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(iptables);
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

    /** k()Z */
    public static int k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c1.IPv4RoutingSupporter) self).log;
                    o1 = "Request \'reset system IPv4 routes\' received";
                    ((api.F2.Logger) o0).info(o1);
                    o0 = ((api.c1.IPv4RoutingSupporter) self).iptablesPathBox;
                    o0 = ((api.m2.CacheBox) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.c1.IPv4RoutingSupporter) self).log;
                    o1 = "The \'iptables\' file is not found, can\'t reset";
                    ((api.F2.Logger) o0).warn(o1);
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    o1 = ((api.c1.IPv4RoutingSupporter) self).runCommand;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o3 = " -t nat -D OUTPUT -j ADGUARD_OUTPUT";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o1 = ((api.c1.IPv4RoutingSupporter) self).runCommand;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o3 = " -t nat -F ADGUARD_OUTPUT";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o1 = ((api.c1.IPv4RoutingSupporter) self).runCommand;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o3 = " -t nat -X ADGUARD_OUTPUT";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o1 = ((api.c1.IPv4RoutingSupporter) self).runCommand;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o3 = " -D OUTPUT -j ADGUARD_OUTPUT";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o1 = ((api.c1.IPv4RoutingSupporter) self).runCommand;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o3 = " -F ADGUARD_OUTPUT";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o1 = ((api.c1.IPv4RoutingSupporter) self).runCommand;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o3 = " -X ADGUARD_OUTPUT";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o1 = ((api.c1.IPv4RoutingSupporter) self).runCommand;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o3 = " -D INPUT -j ADGUARD_INPUT";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o1 = ((api.c1.IPv4RoutingSupporter) self).runCommand;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o3 = " -F ADGUARD_INPUT";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o1 = ((api.c1.IPv4RoutingSupporter) self).runCommand;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = " -X ADGUARD_INPUT";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                    o0 = ((api.c1.IPv4RoutingSupporter) self).log;
                    o1 = "System IPv4 routes have been reset successfully";
                    ((api.F2.Logger) o0).info(o1);
                    i0 = 1;
                    return i0;
            }
        }
    }
}
