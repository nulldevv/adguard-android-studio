package lowered.i1;

/** IPv6RoutingOverTransparentProxySupporter.kt (i1.e) */
public final class IPv6RoutingOverTransparentProxySupporter {
    /** Li1/i; */
    public Object kit;
    /** LC3/n; */
    public Object log;
    /** Lq4/a; */
    public Object fsAdapter;
    /** Lt7/a; */
    public Object initSocketBinaryFilePath;
    /** Lkotlin/jvm/functions/Function1; */
    public Object runCommand;
    /** Lj3/a; */
    public Object initSocketBinaryFilePathBox;

    /** <init>(Li1/i;LC3/n;Lq4/a;Lt7/a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object kit, Object log, Object fsAdapter, Object initSocketBinaryFilePath, Object runCommand) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        o0 = "kit";
        api.kotlin.jvm.internal.Intrinsics.g(kit, o0);
        o0 = "log";
        api.kotlin.jvm.internal.Intrinsics.g(log, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(fsAdapter, o0);
        o0 = "initSocketBinaryFilePath";
        api.kotlin.jvm.internal.Intrinsics.g(initSocketBinaryFilePath, o0);
        o0 = "runCommand";
        api.kotlin.jvm.internal.Intrinsics.g(runCommand, o0);
        ((api.java.lang.Object) self).$init();
        ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).kit = kit;
        ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).log = log;
        ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).fsAdapter = fsAdapter;
        ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).initSocketBinaryFilePath = initSocketBinaryFilePath;
        ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).runCommand = runCommand;
        kit = api.j3.CacheBox.$allocate();
        o2 = api.j3.CacheExpire$b.b;
        o5 = api.i1.IPv6RoutingOverTransparentProxySupporter$b.$allocate();
        ((api.i1.IPv6RoutingOverTransparentProxySupporter$b) o5).$init(self);
        i6 = 6;
        i7 = 0;
        o7 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = kit;
        ((api.j3.CacheBox) o1).$init(o2, i3, i4, o5, i6, o7);
        ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).initSocketBinaryFilePathBox = kit;
        return;
    }

    /** a(Li1/e;ILjava/lang/String;Ljava/lang/String;)V */
    public static void a(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        api.i1.IPv6RoutingOverTransparentProxySupporter.m(arg1, arg2, arg3, arg4);
        return;
    }

    /** b(Li1/e;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) arg1).n();
        return arg1;
    }

    /** m(Li1/e;ILjava/lang/String;Ljava/lang/String;)V */
    public static void m(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$transparentSocketPath";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "output";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    arg1 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) arg1).log;
                case 1:
                    try {
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = "Output ::: ";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append(arg4);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.C3.Logger) arg1).info(o0);
                        o0 = "Waiting for";
                        i1 = 2;
                        i2 = 0;
                        o2 = null;
                        i3 = 0;
                        o3 = null;
                        iA3 = api.N8.o.P(arg4, o0, i3, i1, o2);
                        if (iA3 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        api.com.adguard.android.util.Native.sendFdToSocket(arg2, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    oA1 = caughtError;
                    arg3 = "The error occurred while making socket transparent";
                    ((api.C3.Logger) arg1).error(arg3, oA1);
                case 5:
                    return;
            }
        }
    }

    /** c(Ljava/lang/String;Ljava/util/List;)V */
    public static void c(Object self, Object ip6tables, Object quicPorts) throws Throwable {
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
                    o1 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).runCommand;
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

    /** d(Ljava/lang/String;Ljava/util/List;)V */
    public static void d(Object self, Object ip6tables, Object redirectPorts) throws Throwable {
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
                    o1 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).runCommand;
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

    /** e(Ljava/lang/String;Ljava/util/Map;)V */
    public static void e(Object self, Object ip6tables, Object excludedUidsWithPackageNames) throws Throwable {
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
                    o1 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).runCommand;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(ip6tables);
                    o3 = " -t mangle -A ADGUARD_OUTPUT -m owner --uid-owner ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    o3 = " -j RETURN";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    o1 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).runCommand;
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

    /** f(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V */
    public static void f(Object self, Object ip6tables, Object excludedForQuicUidsWithPackageNames, Object quicPorts) throws Throwable {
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
                    o3 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).runCommand;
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

    /** g(Ljava/lang/String;Ljava/util/List;)V */
    public static void g(Object self, Object ip6tables, Object networksToExclude) throws Throwable {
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
                    o1 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).runCommand;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(ip6tables);
                    o3 = " -t mangle -A ADGUARD_OUTPUT -d ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = " -j RETURN";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                    block = 1; continue;
                case 3:
                    networksToExclude = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).runCommand;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(ip6tables);
                    ip6tables = " -t mangle -A ADGUARD_OUTPUT -d ::1 -j RETURN";
                    ((api.java.lang.StringBuilder) o0).append(ip6tables);
                    ip6tables = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.kotlin.jvm.functions.Function1) networksToExclude).invoke(ip6tables);
                    return;
            }
        }
    }

    /** h(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z */
    public static int h(Object self, Object excludedUidsWithPackageNames, Object dnsRedirectRules, Object networksToExclude, Object excludedForQuicUidsWithPackageNames, Object quicPorts, Object redirectPorts, Object suitableRedirectRulesExceptDns) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "excludedUidsWithPackageNames";
                    api.kotlin.jvm.internal.Intrinsics.g(excludedUidsWithPackageNames, o0);
                    o0 = "dnsRedirectRules";
                    api.kotlin.jvm.internal.Intrinsics.g(dnsRedirectRules, o0);
                    o0 = "networksToExclude";
                    api.kotlin.jvm.internal.Intrinsics.g(networksToExclude, o0);
                    o0 = "excludedForQuicUidsWithPackageNames";
                    api.kotlin.jvm.internal.Intrinsics.g(excludedForQuicUidsWithPackageNames, o0);
                    o0 = "quicPorts";
                    api.kotlin.jvm.internal.Intrinsics.g(quicPorts, o0);
                    o0 = "redirectPorts";
                    api.kotlin.jvm.internal.Intrinsics.g(redirectPorts, o0);
                    o0 = "suitableRedirectRulesExceptDns";
                    api.kotlin.jvm.internal.Intrinsics.g(suitableRedirectRulesExceptDns, o0);
                    o0 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).log;
                    o1 = "Request \'configure system IPv6 routes using transparent proxy\' received";
                    ((api.C3.Logger) o0).info(o1);
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = api.C5.Holder.$allocate();
                    i2 = 0;
                    o2 = null;
                    o3 = api.java.lang.Integer.valueOf(i2);
                    ((api.C5.Holder) o1).$init(o3);
                    o3 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).kit;
                    o3 = ((api.i1.SupporterKit) o3).getIp6tablesPathBox();
                    o3 = ((api.j3.CacheBox) o3).b();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    if (o3 != null) { block = 2; continue; }
                case 1:
                    excludedUidsWithPackageNames = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).log;
                    dnsRedirectRules = "The \'ip6tables\' file is not found, can\'t configure routes";
                    ((api.C3.Logger) excludedUidsWithPackageNames).error(dnsRedirectRules);
                    return i2;
                case 2:
                    o4 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).kit;
                    o4 = ((api.i1.SupporterKit) o4).getIproutePathBox();
                    o4 = ((api.j3.CacheBox) o4).b();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    excludedUidsWithPackageNames = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).log;
                    dnsRedirectRules = "The \'iproute\' file is not found, can\'t configure routes";
                    ((api.C3.Logger) excludedUidsWithPackageNames).error(dnsRedirectRules);
                    return i2;
                case 4:
                    o5 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).initSocketBinaryFilePathBox;
                    o5 = ((api.j3.CacheBox) o5).b();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    if (o5 != null) { block = 6; continue; }
                case 5:
                    excludedUidsWithPackageNames = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).log;
                    dnsRedirectRules = "The executable file to initialize transparent socket is not found, can\'t configure routes";
                    ((api.C3.Logger) excludedUidsWithPackageNames).error(dnsRedirectRules);
                    return i2;
                case 6:
                    ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).j(o3);
                    ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).e(o3, excludedUidsWithPackageNames);
                    excludedUidsWithPackageNames = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).runCommand;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o5 = " -t mangle -A ADGUARD_OUTPUT -p tcp -s fe80::/10 -j RETURN";
                    ((api.java.lang.StringBuilder) o2).append(o5);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) excludedUidsWithPackageNames).invoke(o2);
                    excludedUidsWithPackageNames = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).runCommand;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o5 = " -t mangle -A ADGUARD_PREROUTING -p tcp -m socket -j RETURN";
                    ((api.java.lang.StringBuilder) o2).append(o5);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) excludedUidsWithPackageNames).invoke(o2);
                    ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).o(dnsRedirectRules, o3, o0, o1);
                    ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).g(o3, networksToExclude);
                    ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).f(o3, excludedForQuicUidsWithPackageNames, quicPorts);
                    ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).c(o3, quicPorts);
                    ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).d(o3, redirectPorts);
                    ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).o(suitableRedirectRulesExceptDns, o3, o0, o1);
                    excludedUidsWithPackageNames = ((api.C5.Holder) o1).a();
                    excludedUidsWithPackageNames = bridge.Runtime.cast(excludedUidsWithPackageNames, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) excludedUidsWithPackageNames).intValue();
                    ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).i(o4, iA1);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** i(Ljava/lang/String;I)V */
    public static void i(Object self, Object iproute, int offsetCounter) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= offsetCounter) { block = 3; continue; }
                case 2:
                    i1 = i0 + 8000;
                    i2 = i0 + 26;
                    o3 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).runCommand;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(iproute);
                    o5 = " -6 rule add prio ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(i1);
                    o1 = " from all fwmark ";
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    ((api.java.lang.StringBuilder) o4).append(i2);
                    o1 = " lookup 800";
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.kotlin.jvm.functions.Function1) o3).invoke(o1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    oA2 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).runCommand;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(iproute);
                    iproute = " -6 route add local default dev lo table 800";
                    ((api.java.lang.StringBuilder) o0).append(iproute);
                    iproute = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.kotlin.jvm.functions.Function1) oA2).invoke(iproute);
                    return;
            }
        }
    }

    /** j(Ljava/lang/String;)V */
    public static void j(Object self, Object ip6tables) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).runCommand;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(ip6tables);
        o2 = " -t mangle -N ADGUARD_OUTPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).runCommand;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(ip6tables);
        o2 = " -t mangle -A OUTPUT -j ADGUARD_OUTPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).runCommand;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(ip6tables);
        o2 = " -N ADGUARD_OUTPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).runCommand;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(ip6tables);
        o2 = " -I OUTPUT -j ADGUARD_OUTPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).runCommand;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(ip6tables);
        o2 = " -t mangle -N ADGUARD_PREROUTING";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).runCommand;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(ip6tables);
        o2 = " -t mangle -A PREROUTING -j ADGUARD_PREROUTING";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).runCommand;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(ip6tables);
        o2 = " -N ADGUARD_INPUT";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).runCommand;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(ip6tables);
        ip6tables = " -I INPUT -j ADGUARD_INPUT";
        ((api.java.lang.StringBuilder) o1).append(ip6tables);
        ip6tables = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.kotlin.jvm.functions.Function1) o0).invoke(ip6tables);
        return;
    }

    /** k(LC5/a;)I */
    public static int k(Object self, Object offsetCounterHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C5.Holder) offsetCounterHolder).a();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    i1 = 8;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o1 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).log;
                    o2 = "Offset for fwmark and iproute rules is more than 8, it\'s dangerous! Contact developers or support.";
                    ((api.C3.Logger) o1).warn(o2);
                case 2:
                    o1 = ((api.C5.Holder) offsetCounterHolder).a();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                    i1 = i1 + 1;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.C5.Holder) offsetCounterHolder).b(o1);
                    return i0;
            }
        }
    }

    /** l(ILt7/a;)Z */
    public static int l(Object self, int fd, Object processBeforeMakeSocketTransparent) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "processBeforeMakeSocketTransparent";
                        api.kotlin.jvm.internal.Intrinsics.g(processBeforeMakeSocketTransparent, o0);
                        o0 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).initSocketBinaryFilePathBox;
                        o0 = ((api.j3.CacheBox) o0).b();
                        o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        processBeforeMakeSocketTransparent = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).log;
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = "The executable file to initialize transparent socket is not found, can\'t make the \'";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append(fd);
                        oA1 = "\' socket transparent";
                        ((api.java.lang.StringBuilder) o0).append(oA1);
                        oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.C3.Logger) processBeforeMakeSocketTransparent).error(oA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    fd = 0;
                    oA1 = null;
                    return fd;
                case 4:
                    oA1 = caughtError;
                    block = 7; continue;
                case 5:
                    try {
                        ((api.t7.Functions$a) processBeforeMakeSocketTransparent).invoke();
                        processBeforeMakeSocketTransparent = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).fsAdapter;
                        processBeforeMakeSocketTransparent = ((api.l4.FileSystemAdapter) processBeforeMakeSocketTransparent).s();
                        processBeforeMakeSocketTransparent = ((api.l4.Url) processBeforeMakeSocketTransparent).a();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        ((api.java.lang.StringBuilder) o1).append(processBeforeMakeSocketTransparent);
                        processBeforeMakeSocketTransparent = "/ipv6_proxy_init.sock";
                        ((api.java.lang.StringBuilder) o1).append(processBeforeMakeSocketTransparent);
                        processBeforeMakeSocketTransparent = ((api.java.lang.StringBuilder) o1).$toString();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        o0 = " ";
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        ((api.java.lang.StringBuilder) o1).append(processBeforeMakeSocketTransparent);
                        o0 = ((api.java.lang.StringBuilder) o1).$toString();
                        o1 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).log;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Running the \'";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        o3 = "\' command synchronously";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.Logger) o1).info(o2);
                        o1 = api.I5.Scp343.a;
                        o0 = new api.java.lang.String[] {(api.java.lang.String) o0};
                        o2 = api.i1.d.$allocate();
                        ((api.i1.d) o2).$init(self, fd, processBeforeMakeSocketTransparent);
                        ((api.I5.Scp343) o1).d(o0, o2);
                        fd = api.com.adguard.android.util.Native.isSocketTransparent0(fd);
                        processBeforeMakeSocketTransparent = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).log;
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = "The socket transparent make is finished, isOk=";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append$2(fd);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.C3.Logger) processBeforeMakeSocketTransparent).info(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return fd;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** n()Ljava/lang/String; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).initSocketBinaryFilePath;
                    o0 = ((api.t7.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = api.java.io.File.$allocate();
                    ((api.java.io.File) o2).$init(o0);
                    i2 = ((api.java.io.File) o2).exists();
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o1 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).runCommand;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "chmod 0755 ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.kotlin.jvm.functions.Function1) o1).invoke(o2);
                    return o0;
            }
        }
    }

    /** o(Ljava/util/List;Ljava/lang/String;Ljava/util/Map;LC5/a;)V */
    public static void o(Object self, Object redirectRules, Object ip6tables, Object portsWithOffsets, Object offsetCounterHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    redirectRules = ((api.java.lang.Iterable) redirectRules).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) redirectRules).hasNext();
                    if (i0 == 0) { block = 9; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) redirectRules).next();
                    o0 = bridge.Runtime.cast(o0, api.T0.NetworkRule.class);
                    o1 = ((api.T0.NetworkRule) o0).f();
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    i1 = ((api.java.net.InetSocketAddress) o1).getPort();
                    o2 = api.java.lang.Integer.valueOf(i1);
                    o3 = ((api.java.util.Map) portsWithOffsets).get(o2);
                    if (o3 != null) { block = 5; continue; }
                case 4:
                    i3 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).k(offsetCounterHolder);
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Map) portsWithOffsets).put(o2, o3);
                case 5:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o3).intValue();
                    i2 = i2 + 26;
                    o3 = ((api.T0.NetworkRule) o0).c();
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    o3 = "::0/0";
                case 7:
                    o4 = ((api.T0.NetworkRule) o0).d();
                    o4 = api.g.PortRangeExtensions.a(o4);
                    o0 = ((api.T0.NetworkRule) o0).e();
                    o5 = api.i1.IPv6RoutingOverTransparentProxySupporter$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o5)[i0];
                    i5 = 1;
                    if (i0 != i5) { block = 1; continue; }
                case 8:
                    o0 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).runCommand;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(ip6tables);
                    o6 = " -A ADGUARD_INPUT -m mark --mark ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(i2);
                    o6 = " -p tcp -d ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o6 = " --dport ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o7 = " -j ACCEPT";
                    ((api.java.lang.StringBuilder) o5).append(o7);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o5);
                    o0 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).runCommand;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(ip6tables);
                    o7 = " -t mangle -A ADGUARD_OUTPUT -p tcp -d ";
                    ((api.java.lang.StringBuilder) o5).append(o7);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o3 = " -j MARK --set-mark ";
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    ((api.java.lang.StringBuilder) o5).append(i2);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o3);
                    o0 = ((api.i1.IPv6RoutingOverTransparentProxySupporter) self).runCommand;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(ip6tables);
                    o4 = " -t mangle -A ADGUARD_PREROUTING -p tcp -m mark --mark ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = " -j TPROXY --on-port ";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append(i1);
                    o1 = " --on-ip ::1";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    block = 1; continue;
                case 9:
                    return;
            }
        }
    }
}
