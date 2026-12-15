package lowered.y;

/** DnsFilteringManager.kt (y.c$e) */
public final class DnsFilteringManager$e {
    /** Ljava/util/List; */
    public Object systemUpstreamsWithoutVpnInterfaces;
    /** Ljava/util/List; */
    public Object systemUpstreamsWithVpnInterfaces;
    public boolean filterSecureDnsEnabled;
    /** Lcom/adguard/android/storage/FilterSecureDnsType; */
    public Object filterSecureDnsType;
    public boolean enablePostQuantumCryptography;
    public boolean blockH3Alpn;
    public boolean automaticDns;
    public long requestTimeout;
    /** Ljava/util/List; */
    public Object upstreams;
    /** Ljava/util/List; */
    public Object bootstrapUpstreams;
    public boolean fallbackDisabled;
    /** Ljava/util/List; */
    public Object fallbackUpstreams;
    /** Ljava/util/List; */
    public Object fallbackDomains;
    public long waitTimeForDNS64;
    public long maxTriesForDNS64;
    /** Ljava/util/List; */
    public Object filterParams;
    /** Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public Object adblockRulesBlockingMode;
    /** Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public Object hostsRulesBlockingMode;
    public boolean detectSearchDomains;
    public boolean blockIPv6;
    public boolean isIPv6Available;
    public long blockedResponseTtlSecs;
    public String customBlockingIpv4;
    public String customBlockingIpv6;
    public long dnsCacheSize;
    public boolean blockEch;
    public boolean tryHttp3ForDoH;
    public boolean enableServfailOnUpstreamsFailure;
    public boolean enableFallbackForNonFallbackDomains;
    public boolean enableParallelUpstreamQueries;
    /** Ljava/util/List; */
    public Object outboundProxyUpstreams;
    /** Ljava/util/List; */
    public Object defaultUpstreams;

    /** <init>(ZJLjava/util/List;Ljava/util/List;ZLjava/util/List;Ljava/util/List;JJLjava/util/List;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;ZZZJLjava/lang/String;Ljava/lang/String;JZZZZZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLcom/adguard/android/storage/FilterSecureDnsType;ZZ)V */
    public static void initialize(Object self, int automaticDns, long requestTimeout, Object upstreams, Object bootstrapUpstreams, int fallbackDisabled, Object fallbackUpstreams, Object fallbackDomains, long waitTimeForDNS64, long maxTriesForDNS64, Object filterParams, Object adblockRulesBlockingMode, Object hostsRulesBlockingMode, int detectSearchDomains, int blockIPv6, int isIPv6Available, long blockedResponseTtlSecs, Object customBlockingIpv4, Object customBlockingIpv6, long dnsCacheSize, int blockEch, int tryHttp3ForDoH, int enableServfailOnUpstreamsFailure, int enableFallbackForNonFallbackDomains, int enableParallelUpstreamQueries, Object outboundProxyUpstreams, Object defaultUpstreams, Object systemUpstreamsWithoutVpnInterfaces, Object systemUpstreamsWithVpnInterfaces, int filterSecureDnsEnabled, Object filterSecureDnsType, int enablePostQuantumCryptography, int blockH3Alpn) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i1 = 0, i12 = 0;
        long l1 = 0L, l12 = 0L;
        o0 = self;
        o1 = fallbackDomains;
        o2 = filterParams;
        o3 = adblockRulesBlockingMode;
        o4 = hostsRulesBlockingMode;
        o5 = customBlockingIpv4;
        o6 = customBlockingIpv6;
        o7 = outboundProxyUpstreams;
        o8 = defaultUpstreams;
        o9 = systemUpstreamsWithoutVpnInterfaces;
        o10 = systemUpstreamsWithVpnInterfaces;
        o11 = filterSecureDnsType;
        o12 = "fallbackDomains";
        api.kotlin.jvm.internal.Intrinsics.g(o1, o12);
        o12 = "filterParams";
        api.kotlin.jvm.internal.Intrinsics.g(o2, o12);
        o12 = "adblockRulesBlockingMode";
        api.kotlin.jvm.internal.Intrinsics.g(o3, o12);
        o12 = "hostsRulesBlockingMode";
        api.kotlin.jvm.internal.Intrinsics.g(o4, o12);
        o12 = "customBlockingIpv4";
        api.kotlin.jvm.internal.Intrinsics.g(o5, o12);
        o12 = "customBlockingIpv6";
        api.kotlin.jvm.internal.Intrinsics.g(o6, o12);
        o12 = "outboundProxyUpstreams";
        api.kotlin.jvm.internal.Intrinsics.g(o7, o12);
        o12 = "defaultUpstreams";
        api.kotlin.jvm.internal.Intrinsics.g(o8, o12);
        o12 = "systemUpstreamsWithoutVpnInterfaces";
        api.kotlin.jvm.internal.Intrinsics.g(o9, o12);
        o12 = "systemUpstreamsWithVpnInterfaces";
        api.kotlin.jvm.internal.Intrinsics.g(o10, o12);
        o12 = "filterSecureDnsType";
        api.kotlin.jvm.internal.Intrinsics.g(o11, o12);
        ((api.java.lang.Object) self).$init();
        i12 = automaticDns;
        ((api.y.DnsFilteringManager$e) o0).automaticDns = i12;
        l12 = requestTimeout;
        ((api.y.DnsFilteringManager$e) o0).requestTimeout = l12;
        o12 = upstreams;
        ((api.y.DnsFilteringManager$e) o0).upstreams = o12;
        o12 = bootstrapUpstreams;
        ((api.y.DnsFilteringManager$e) o0).bootstrapUpstreams = o12;
        i12 = fallbackDisabled;
        ((api.y.DnsFilteringManager$e) o0).fallbackDisabled = i12;
        o12 = fallbackUpstreams;
        ((api.y.DnsFilteringManager$e) o0).fallbackUpstreams = o12;
        ((api.y.DnsFilteringManager$e) o0).fallbackDomains = o1;
        l12 = waitTimeForDNS64;
        ((api.y.DnsFilteringManager$e) o0).waitTimeForDNS64 = l12;
        l12 = maxTriesForDNS64;
        ((api.y.DnsFilteringManager$e) o0).maxTriesForDNS64 = l12;
        ((api.y.DnsFilteringManager$e) o0).filterParams = o2;
        ((api.y.DnsFilteringManager$e) o0).adblockRulesBlockingMode = o3;
        ((api.y.DnsFilteringManager$e) o0).hostsRulesBlockingMode = o4;
        i1 = detectSearchDomains;
        ((api.y.DnsFilteringManager$e) o0).detectSearchDomains = i1;
        i1 = blockIPv6;
        ((api.y.DnsFilteringManager$e) o0).blockIPv6 = i1;
        i1 = isIPv6Available;
        ((api.y.DnsFilteringManager$e) o0).isIPv6Available2 = i1;
        l1 = blockedResponseTtlSecs;
        ((api.y.DnsFilteringManager$e) o0).blockedResponseTtlSecs = l1;
        ((api.y.DnsFilteringManager$e) o0).customBlockingIpv4 = o5;
        ((api.y.DnsFilteringManager$e) o0).customBlockingIpv6 = o6;
        l1 = dnsCacheSize;
        ((api.y.DnsFilteringManager$e) o0).dnsCacheSize = l1;
        i1 = blockEch;
        ((api.y.DnsFilteringManager$e) o0).blockEch = i1;
        i1 = tryHttp3ForDoH;
        ((api.y.DnsFilteringManager$e) o0).tryHttp3ForDoH = i1;
        i1 = enableServfailOnUpstreamsFailure;
        ((api.y.DnsFilteringManager$e) o0).enableServfailOnUpstreamsFailure = i1;
        i1 = enableFallbackForNonFallbackDomains;
        ((api.y.DnsFilteringManager$e) o0).enableFallbackForNonFallbackDomains = i1;
        i1 = enableParallelUpstreamQueries;
        ((api.y.DnsFilteringManager$e) o0).enableParallelUpstreamQueries = i1;
        ((api.y.DnsFilteringManager$e) o0).outboundProxyUpstreams = o7;
        ((api.y.DnsFilteringManager$e) o0).defaultUpstreams = o8;
        ((api.y.DnsFilteringManager$e) o0).systemUpstreamsWithoutVpnInterfaces = o9;
        ((api.y.DnsFilteringManager$e) o0).systemUpstreamsWithVpnInterfaces = o10;
        i1 = filterSecureDnsEnabled;
        ((api.y.DnsFilteringManager$e) o0).filterSecureDnsEnabled = i1;
        ((api.y.DnsFilteringManager$e) o0).filterSecureDnsType = o11;
        i1 = enablePostQuantumCryptography;
        ((api.y.DnsFilteringManager$e) o0).enablePostQuantumCryptography = i1;
        i1 = blockH3Alpn;
        ((api.y.DnsFilteringManager$e) o0).blockH3Alpn = i1;
        return;
    }

    /** A()Ljava/util/List; */
    public static Object getSystemUpstreamsWithVpnInterfaces(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.DnsFilteringManager$e) self).systemUpstreamsWithVpnInterfaces;
        return o0;
    }

    /** B()Ljava/util/List; */
    public static Object getSystemUpstreamsWithoutVpnInterfaces(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.DnsFilteringManager$e) self).systemUpstreamsWithoutVpnInterfaces;
        return o0;
    }

    /** C()Z */
    public static int getTryHttp3ForDoH(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.DnsFilteringManager$e) self).tryHttp3ForDoH;
        return i0;
    }

    /** D()Ljava/util/List; */
    public static Object getUpstreams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.DnsFilteringManager$e) self).upstreams;
        return o0;
    }

    /** E()J */
    public static long getWaitTimeForDNS64(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.y.DnsFilteringManager$e) self).waitTimeForDNS64;
        return l0;
    }

    /** F()Z */
    public static int isIPv6Available(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.DnsFilteringManager$e) self).isIPv6Available2;
        return i0;
    }

    /** a()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public static Object getAdblockRulesBlockingMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.DnsFilteringManager$e) self).adblockRulesBlockingMode;
        return o0;
    }

    /** b()Z */
    public static int getAutomaticDns(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.DnsFilteringManager$e) self).automaticDns;
        return i0;
    }

    /** c()Z */
    public static int getBlockEch(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.DnsFilteringManager$e) self).blockEch;
        return i0;
    }

    /** d()Z */
    public static int getBlockH3Alpn(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.DnsFilteringManager$e) self).blockH3Alpn;
        return i0;
    }

    /** e()Z */
    public static int getBlockIPv6(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.DnsFilteringManager$e) self).blockIPv6;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.y.DnsFilteringManager$e ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.y.DnsFilteringManager$e.class);
                    i1 = ((api.y.DnsFilteringManager$e) self).automaticDns;
                    i3 = ((api.y.DnsFilteringManager$e) other).automaticDns;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    l3 = ((api.y.DnsFilteringManager$e) self).requestTimeout;
                    l5 = ((api.y.DnsFilteringManager$e) other).requestTimeout;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.y.DnsFilteringManager$e) self).upstreams;
                    o3 = ((api.y.DnsFilteringManager$e) other).upstreams;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.y.DnsFilteringManager$e) self).bootstrapUpstreams;
                    o3 = ((api.y.DnsFilteringManager$e) other).bootstrapUpstreams;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    i1 = ((api.y.DnsFilteringManager$e) self).fallbackDisabled;
                    i3 = ((api.y.DnsFilteringManager$e) other).fallbackDisabled;
                    if (i1 == i3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.y.DnsFilteringManager$e) self).fallbackUpstreams;
                    o3 = ((api.y.DnsFilteringManager$e) other).fallbackUpstreams;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.y.DnsFilteringManager$e) self).fallbackDomains;
                    o3 = ((api.y.DnsFilteringManager$e) other).fallbackDomains;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    l3 = ((api.y.DnsFilteringManager$e) self).waitTimeForDNS64;
                    l5 = ((api.y.DnsFilteringManager$e) other).waitTimeForDNS64;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    l3 = ((api.y.DnsFilteringManager$e) self).maxTriesForDNS64;
                    l5 = ((api.y.DnsFilteringManager$e) other).maxTriesForDNS64;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.y.DnsFilteringManager$e) self).filterParams;
                    o3 = ((api.y.DnsFilteringManager$e) other).filterParams;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    o1 = ((api.y.DnsFilteringManager$e) self).adblockRulesBlockingMode;
                    o3 = ((api.y.DnsFilteringManager$e) other).adblockRulesBlockingMode;
                    if (o1 == o3) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    o1 = ((api.y.DnsFilteringManager$e) self).hostsRulesBlockingMode;
                    o3 = ((api.y.DnsFilteringManager$e) other).hostsRulesBlockingMode;
                    if (o1 == o3) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    i1 = ((api.y.DnsFilteringManager$e) self).detectSearchDomains;
                    i3 = ((api.y.DnsFilteringManager$e) other).detectSearchDomains;
                    if (i1 == i3) { block = 30; continue; }
                case 29:
                    return i2;
                case 30:
                    i1 = ((api.y.DnsFilteringManager$e) self).blockIPv6;
                    i3 = ((api.y.DnsFilteringManager$e) other).blockIPv6;
                    if (i1 == i3) { block = 32; continue; }
                case 31:
                    return i2;
                case 32:
                    i1 = ((api.y.DnsFilteringManager$e) self).isIPv6Available2;
                    i3 = ((api.y.DnsFilteringManager$e) other).isIPv6Available2;
                    if (i1 == i3) { block = 34; continue; }
                case 33:
                    return i2;
                case 34:
                    l3 = ((api.y.DnsFilteringManager$e) self).blockedResponseTtlSecs;
                    l5 = ((api.y.DnsFilteringManager$e) other).blockedResponseTtlSecs;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 36; continue; }
                case 35:
                    return i2;
                case 36:
                    o1 = ((api.y.DnsFilteringManager$e) self).customBlockingIpv4;
                    o3 = ((api.y.DnsFilteringManager$e) other).customBlockingIpv4;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 38; continue; }
                case 37:
                    return i2;
                case 38:
                    o1 = ((api.y.DnsFilteringManager$e) self).customBlockingIpv6;
                    o3 = ((api.y.DnsFilteringManager$e) other).customBlockingIpv6;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 40; continue; }
                case 39:
                    return i2;
                case 40:
                    l3 = ((api.y.DnsFilteringManager$e) self).dnsCacheSize;
                    l5 = ((api.y.DnsFilteringManager$e) other).dnsCacheSize;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 42; continue; }
                case 41:
                    return i2;
                case 42:
                    i1 = ((api.y.DnsFilteringManager$e) self).blockEch;
                    i3 = ((api.y.DnsFilteringManager$e) other).blockEch;
                    if (i1 == i3) { block = 44; continue; }
                case 43:
                    return i2;
                case 44:
                    i1 = ((api.y.DnsFilteringManager$e) self).tryHttp3ForDoH;
                    i3 = ((api.y.DnsFilteringManager$e) other).tryHttp3ForDoH;
                    if (i1 == i3) { block = 46; continue; }
                case 45:
                    return i2;
                case 46:
                    i1 = ((api.y.DnsFilteringManager$e) self).enableServfailOnUpstreamsFailure;
                    i3 = ((api.y.DnsFilteringManager$e) other).enableServfailOnUpstreamsFailure;
                    if (i1 == i3) { block = 48; continue; }
                case 47:
                    return i2;
                case 48:
                    i1 = ((api.y.DnsFilteringManager$e) self).enableFallbackForNonFallbackDomains;
                    i3 = ((api.y.DnsFilteringManager$e) other).enableFallbackForNonFallbackDomains;
                    if (i1 == i3) { block = 50; continue; }
                case 49:
                    return i2;
                case 50:
                    i1 = ((api.y.DnsFilteringManager$e) self).enableParallelUpstreamQueries;
                    i3 = ((api.y.DnsFilteringManager$e) other).enableParallelUpstreamQueries;
                    if (i1 == i3) { block = 52; continue; }
                case 51:
                    return i2;
                case 52:
                    o1 = ((api.y.DnsFilteringManager$e) self).outboundProxyUpstreams;
                    o3 = ((api.y.DnsFilteringManager$e) other).outboundProxyUpstreams;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 54; continue; }
                case 53:
                    return i2;
                case 54:
                    o1 = ((api.y.DnsFilteringManager$e) self).defaultUpstreams;
                    o3 = ((api.y.DnsFilteringManager$e) other).defaultUpstreams;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 56; continue; }
                case 55:
                    return i2;
                case 56:
                    o1 = ((api.y.DnsFilteringManager$e) self).systemUpstreamsWithoutVpnInterfaces;
                    o3 = ((api.y.DnsFilteringManager$e) other).systemUpstreamsWithoutVpnInterfaces;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 58; continue; }
                case 57:
                    return i2;
                case 58:
                    o1 = ((api.y.DnsFilteringManager$e) self).systemUpstreamsWithVpnInterfaces;
                    o3 = ((api.y.DnsFilteringManager$e) other).systemUpstreamsWithVpnInterfaces;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 60; continue; }
                case 59:
                    return i2;
                case 60:
                    i1 = ((api.y.DnsFilteringManager$e) self).filterSecureDnsEnabled;
                    i3 = ((api.y.DnsFilteringManager$e) other).filterSecureDnsEnabled;
                    if (i1 == i3) { block = 62; continue; }
                case 61:
                    return i2;
                case 62:
                    o1 = ((api.y.DnsFilteringManager$e) self).filterSecureDnsType;
                    o3 = ((api.y.DnsFilteringManager$e) other).filterSecureDnsType;
                    if (o1 == o3) { block = 64; continue; }
                case 63:
                    return i2;
                case 64:
                    i1 = ((api.y.DnsFilteringManager$e) self).enablePostQuantumCryptography;
                    i3 = ((api.y.DnsFilteringManager$e) other).enablePostQuantumCryptography;
                    if (i1 == i3) { block = 66; continue; }
                case 65:
                    return i2;
                case 66:
                    i1 = ((api.y.DnsFilteringManager$e) self).blockH3Alpn;
                    iA1 = ((api.y.DnsFilteringManager$e) other).blockH3Alpn;
                    if (i1 == iA1) { block = 68; continue; }
                case 67:
                    return i2;
                case 68:
                    return i0;
            }
        }
    }

    /** f()J */
    public static long getBlockedResponseTtlSecs(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.y.DnsFilteringManager$e) self).blockedResponseTtlSecs;
        return l0;
    }

    /** g()Ljava/util/List; */
    public static Object getBootstrapUpstreams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.DnsFilteringManager$e) self).bootstrapUpstreams;
        return o0;
    }

    /** h()Ljava/lang/String; */
    public static Object getCustomBlockingIpv4(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.DnsFilteringManager$e) self).customBlockingIpv4;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.y.DnsFilteringManager$e) self).automaticDns;
                    i0 = api.java.lang.Boolean.$hashCode(i0);
                    i0 = i0 * 31;
                    l1 = ((api.y.DnsFilteringManager$e) self).requestTimeout;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.DnsFilteringManager$e) self).upstreams;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.DnsFilteringManager$e) self).bootstrapUpstreams;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.y.DnsFilteringManager$e) self).fallbackDisabled;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.DnsFilteringManager$e) self).fallbackUpstreams;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o1 = ((api.y.DnsFilteringManager$e) self).fallbackDomains;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.y.DnsFilteringManager$e) self).waitTimeForDNS64;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.y.DnsFilteringManager$e) self).maxTriesForDNS64;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.DnsFilteringManager$e) self).filterParams;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.DnsFilteringManager$e) self).adblockRulesBlockingMode;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.DnsFilteringManager$e) self).hostsRulesBlockingMode;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.y.DnsFilteringManager$e) self).detectSearchDomains;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.y.DnsFilteringManager$e) self).blockIPv6;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.y.DnsFilteringManager$e) self).isIPv6Available2;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.y.DnsFilteringManager$e) self).blockedResponseTtlSecs;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.DnsFilteringManager$e) self).customBlockingIpv4;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.DnsFilteringManager$e) self).customBlockingIpv6;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.y.DnsFilteringManager$e) self).dnsCacheSize;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.y.DnsFilteringManager$e) self).blockEch;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.y.DnsFilteringManager$e) self).tryHttp3ForDoH;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.y.DnsFilteringManager$e) self).enableServfailOnUpstreamsFailure;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.y.DnsFilteringManager$e) self).enableFallbackForNonFallbackDomains;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.y.DnsFilteringManager$e) self).enableParallelUpstreamQueries;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.DnsFilteringManager$e) self).outboundProxyUpstreams;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.DnsFilteringManager$e) self).defaultUpstreams;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.DnsFilteringManager$e) self).systemUpstreamsWithoutVpnInterfaces;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.DnsFilteringManager$e) self).systemUpstreamsWithVpnInterfaces;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.y.DnsFilteringManager$e) self).filterSecureDnsEnabled;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.DnsFilteringManager$e) self).filterSecureDnsType;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.y.DnsFilteringManager$e) self).enablePostQuantumCryptography;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.y.DnsFilteringManager$e) self).blockH3Alpn;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()Ljava/lang/String; */
    public static Object getCustomBlockingIpv6(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.DnsFilteringManager$e) self).customBlockingIpv6;
        return o0;
    }

    /** j()Ljava/util/List; */
    public static Object getDefaultUpstreams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.DnsFilteringManager$e) self).defaultUpstreams;
        return o0;
    }

    /** k()Z */
    public static int getDetectSearchDomains(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.DnsFilteringManager$e) self).detectSearchDomains;
        return i0;
    }

    /** l()J */
    public static long getDnsCacheSize(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.y.DnsFilteringManager$e) self).dnsCacheSize;
        return l0;
    }

    /** m()Z */
    public static int getEnableFallbackForNonFallbackDomains(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.DnsFilteringManager$e) self).enableFallbackForNonFallbackDomains;
        return i0;
    }

    /** n()Z */
    public static int getEnableParallelUpstreamQueries(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.DnsFilteringManager$e) self).enableParallelUpstreamQueries;
        return i0;
    }

    /** o()Z */
    public static int getEnablePostQuantumCryptography(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.DnsFilteringManager$e) self).enablePostQuantumCryptography;
        return i0;
    }

    /** p()Z */
    public static int getEnableServfailOnUpstreamsFailure(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.DnsFilteringManager$e) self).enableServfailOnUpstreamsFailure;
        return i0;
    }

    /** q()Z */
    public static int getFallbackDisabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.DnsFilteringManager$e) self).fallbackDisabled;
        return i0;
    }

    /** r()Ljava/util/List; */
    public static Object getFallbackDomains(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.DnsFilteringManager$e) self).fallbackDomains;
        return o0;
    }

    /** s()Ljava/util/List; */
    public static Object getFallbackUpstreams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.DnsFilteringManager$e) self).fallbackUpstreams;
        return o0;
    }

    /** t()Ljava/util/List; */
    public static Object getFilterParams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.DnsFilteringManager$e) self).filterParams;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o7 = null, o8 = null, o13 = null, o14 = null, o15 = null, o16 = null, o19 = null, o23 = null, o24 = null, o31 = null, o32 = null, o33 = null, o34 = null, o36 = null;
        int i1 = 0, i6 = 0, i14 = 0, i15 = 0, i17 = 0, i18 = 0, i20 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i35 = 0, i37 = 0, i38 = 0;
        long l1 = 0L, l2 = 0L, l9 = 0L, l11 = 0L, l14 = 0L, l21 = 0L, l25 = 0L;
        o0 = self;
        i1 = ((api.y.DnsFilteringManager$e) o0).automaticDns;
        l2 = ((api.y.DnsFilteringManager$e) o0).requestTimeout;
        o4 = ((api.y.DnsFilteringManager$e) o0).upstreams;
        o5 = ((api.y.DnsFilteringManager$e) o0).bootstrapUpstreams;
        i6 = ((api.y.DnsFilteringManager$e) o0).fallbackDisabled;
        o7 = ((api.y.DnsFilteringManager$e) o0).fallbackUpstreams;
        o8 = ((api.y.DnsFilteringManager$e) o0).fallbackDomains;
        l9 = ((api.y.DnsFilteringManager$e) o0).waitTimeForDNS64;
        l11 = ((api.y.DnsFilteringManager$e) o0).maxTriesForDNS64;
        o13 = ((api.y.DnsFilteringManager$e) o0).filterParams;
        o14 = ((api.y.DnsFilteringManager$e) o0).adblockRulesBlockingMode;
        o15 = ((api.y.DnsFilteringManager$e) o0).hostsRulesBlockingMode;
        o16 = o15;
        i15 = ((api.y.DnsFilteringManager$e) o0).detectSearchDomains;
        i17 = i15;
        i15 = ((api.y.DnsFilteringManager$e) o0).blockIPv6;
        i18 = i15;
        i15 = ((api.y.DnsFilteringManager$e) o0).isIPv6Available2;
        o19 = o14;
        i20 = i15;
        l14 = ((api.y.DnsFilteringManager$e) o0).blockedResponseTtlSecs;
        l21 = l14;
        o14 = ((api.y.DnsFilteringManager$e) o0).customBlockingIpv4;
        o15 = ((api.y.DnsFilteringManager$e) o0).customBlockingIpv6;
        o23 = o14;
        o24 = o15;
        l14 = ((api.y.DnsFilteringManager$e) o0).dnsCacheSize;
        l25 = l14;
        i14 = ((api.y.DnsFilteringManager$e) o0).blockEch;
        i15 = ((api.y.DnsFilteringManager$e) o0).tryHttp3ForDoH;
        i27 = i15;
        i15 = ((api.y.DnsFilteringManager$e) o0).enableServfailOnUpstreamsFailure;
        i28 = i15;
        i15 = ((api.y.DnsFilteringManager$e) o0).enableFallbackForNonFallbackDomains;
        i29 = i15;
        i15 = ((api.y.DnsFilteringManager$e) o0).enableParallelUpstreamQueries;
        i30 = i15;
        o15 = ((api.y.DnsFilteringManager$e) o0).outboundProxyUpstreams;
        o31 = o15;
        o15 = ((api.y.DnsFilteringManager$e) o0).defaultUpstreams;
        o32 = o15;
        o15 = ((api.y.DnsFilteringManager$e) o0).systemUpstreamsWithoutVpnInterfaces;
        o33 = o15;
        o15 = ((api.y.DnsFilteringManager$e) o0).systemUpstreamsWithVpnInterfaces;
        o34 = o15;
        i15 = ((api.y.DnsFilteringManager$e) o0).filterSecureDnsEnabled;
        i35 = i15;
        o15 = ((api.y.DnsFilteringManager$e) o0).filterSecureDnsType;
        o36 = o15;
        i15 = ((api.y.DnsFilteringManager$e) o0).enablePostQuantumCryptography;
        i37 = i15;
        i15 = ((api.y.DnsFilteringManager$e) o0).blockH3Alpn;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        i38 = i15;
        o15 = "ParamsForProtection(automaticDns=";
        ((api.java.lang.StringBuilder) o0).append(o15);
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", requestTimeout=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(l2);
        o1 = ", upstreams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o4);
        o1 = ", bootstrapUpstreams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o5);
        o1 = ", fallbackDisabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i6);
        o1 = ", fallbackUpstreams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o7);
        o1 = ", fallbackDomains=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o8);
        o1 = ", waitTimeForDNS64=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(l9);
        o1 = ", maxTriesForDNS64=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(l11);
        o1 = ", filterParams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o13);
        o1 = ", adblockRulesBlockingMode=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o19;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", hostsRulesBlockingMode=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o16;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", detectSearchDomains=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i17;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", blockIPv6=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i18;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", isIPv6Available=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i20;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", blockedResponseTtlSecs=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = l21;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", customBlockingIpv4=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o23;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", customBlockingIpv6=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o24;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", dnsCacheSize=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = l25;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", blockEch=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i14);
        o1 = ", tryHttp3ForDoH=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i27;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", enableServfailOnUpstreamsFailure=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i28;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", enableFallbackForNonFallbackDomains=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i29;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", enableParallelUpstreamQueries=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i30;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", outboundProxyUpstreams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o31;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", defaultUpstreams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o32;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", systemUpstreamsWithoutVpnInterfaces=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o33;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", systemUpstreamsWithVpnInterfaces=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o34;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", filterSecureDnsEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i35;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", filterSecureDnsType=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o36;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", enablePostQuantumCryptography=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i37;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", blockH3Alpn=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i38;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** u()Z */
    public static int getFilterSecureDnsEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.DnsFilteringManager$e) self).filterSecureDnsEnabled;
        return i0;
    }

    /** v()Lcom/adguard/android/storage/FilterSecureDnsType; */
    public static Object getFilterSecureDnsType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.DnsFilteringManager$e) self).filterSecureDnsType;
        return o0;
    }

    /** w()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public static Object getHostsRulesBlockingMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.DnsFilteringManager$e) self).hostsRulesBlockingMode;
        return o0;
    }

    /** x()J */
    public static long getMaxTriesForDNS64(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.y.DnsFilteringManager$e) self).maxTriesForDNS64;
        return l0;
    }

    /** y()Ljava/util/List; */
    public static Object getOutboundProxyUpstreams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.DnsFilteringManager$e) self).outboundProxyUpstreams;
        return o0;
    }

    /** z()J */
    public static long getRequestTimeout(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.y.DnsFilteringManager$e) self).requestTimeout;
        return l0;
    }
}
