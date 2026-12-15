package lowered.P;

/** DnsSettingsImpExData.kt (P.c) */
public final class DnsSettingsImpExData {
    /** LP/c$a; */
    public static Object O;
    /** Ljava/util/List; */
    public Object allUserRules;
    /** Ljava/util/List; */
    public Object disabledUserRules;
    /** Lcom/adguard/android/storage/DnsBootstrapUpstreamsType; */
    public Object dnsBootstrapUpstreamsType;
    /** Ljava/util/List; */
    public Object filtersWithPaths;
    /** Ljava/lang/Boolean; */
    public Object blockEch;
    /** Ljava/lang/Boolean; */
    public Object tryHttp3ForDoH;
    /** Ljava/lang/Boolean; */
    public Object enableServfailOnUpstreamsFailure;
    /** Ljava/lang/Boolean; */
    public Object enableFallbackForNonFallbackDomains;
    /** Ljava/lang/Boolean; */
    public Object enableUpstreamsValidation;
    /** Ljava/util/List; */
    public Object outboundProxyUpstreams;
    /** Ljava/lang/Boolean; */
    public Object filterSecureDnsEnabled;
    /** Lcom/adguard/android/storage/FilterSecureDnsType; */
    public Object filterSecureDnsType;
    /** Ljava/lang/Boolean; */
    public Object postQuantumCryptographyEnabled;
    /** Ljava/lang/Boolean; */
    public Object useSystemDnsResolverForAutomaticDns;
    /** Ljava/lang/Boolean; */
    public Object dnsModuleEnabled;
    /** Ljava/lang/Boolean; */
    public Object dnsFilteringEnabled;
    /** Ljava/lang/Integer; */
    public Object selectedServerId;
    /** Ly4/b; */
    public Object selectedServer;
    /** Ljava/util/List; */
    public Object customServers;
    /** Ljava/util/Map; */
    public Object preferredServersByUser;
    /** Lcom/adguard/android/storage/DnsFallbackUpstreamsType; */
    public Object fallbackUpstreamsType;
    /** Ljava/util/List; */
    public Object fallbackUpstreams;
    /** Ljava/util/List; */
    public Object bootstrapUpstreams;
    /** Ljava/util/List; */
    public Object fallbackDomains;
    /** Ljava/lang/Boolean; */
    public Object detectSearchDomains;
    /** Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public Object adBlockRulesBlockingMode;
    /** Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public Object hostsRulesBlockingMode;
    /** Ljava/lang/Long; */
    public Object requestTimeout;
    /** Ljava/lang/Long; */
    public Object blockedResponseTtlSecs;
    public String customBlockingIpv4;
    public String customBlockingIpv6;
    /** Ljava/lang/Long; */
    public Object dnsCacheSize;
    /** Ljava/lang/Boolean; */
    public Object userFiltersEnabled;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.P.DnsSettingsImpExData$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.P.DnsSettingsImpExData$a) o0).$init(o1);
        api.P.DnsSettingsImpExData.O = o0;
        return;
    }

    /** <init>(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ly4/b;Ljava/util/List;Ljava/util/Map;Lcom/adguard/android/storage/DnsFallbackUpstreamsType;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Lcom/adguard/android/storage/FilterSecureDnsType;Ljava/lang/Boolean;Ljava/lang/Boolean;)V */
    public static void initialize(Object self, Object dnsModuleEnabled, Object dnsFilteringEnabled, Object selectedServerId, Object selectedServer, Object customServers, Object preferredServersByUser, Object fallbackUpstreamsType, Object fallbackUpstreams, Object bootstrapUpstreams, Object fallbackDomains, Object detectSearchDomains, Object adBlockRulesBlockingMode, Object hostsRulesBlockingMode, Object requestTimeout, Object blockedResponseTtlSecs, Object customBlockingIpv4, Object customBlockingIpv6, Object dnsCacheSize, Object userFiltersEnabled, Object allUserRules, Object disabledUserRules, Object dnsBootstrapUpstreamsType, Object filtersWithPaths, Object blockEch, Object tryHttp3ForDoH, Object enableServfailOnUpstreamsFailure, Object enableFallbackForNonFallbackDomains, Object enableUpstreamsValidation, Object outboundProxyUpstreams, Object filterSecureDnsEnabled, Object filterSecureDnsType, Object postQuantumCryptographyEnabled, Object useSystemDnsResolverForAutomaticDns) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = self;
        ((api.java.lang.Object) self).$init();
        o1 = dnsModuleEnabled;
        ((api.P.DnsSettingsImpExData) o0).dnsModuleEnabled = o1;
        o1 = dnsFilteringEnabled;
        ((api.P.DnsSettingsImpExData) o0).dnsFilteringEnabled = o1;
        o1 = selectedServerId;
        ((api.P.DnsSettingsImpExData) o0).selectedServerId = o1;
        o1 = selectedServer;
        ((api.P.DnsSettingsImpExData) o0).selectedServer = o1;
        o1 = customServers;
        ((api.P.DnsSettingsImpExData) o0).customServers = o1;
        o1 = preferredServersByUser;
        ((api.P.DnsSettingsImpExData) o0).preferredServersByUser = o1;
        o1 = fallbackUpstreamsType;
        ((api.P.DnsSettingsImpExData) o0).fallbackUpstreamsType = o1;
        o1 = fallbackUpstreams;
        ((api.P.DnsSettingsImpExData) o0).fallbackUpstreams = o1;
        o1 = bootstrapUpstreams;
        ((api.P.DnsSettingsImpExData) o0).bootstrapUpstreams = o1;
        o1 = fallbackDomains;
        ((api.P.DnsSettingsImpExData) o0).fallbackDomains = o1;
        o1 = detectSearchDomains;
        ((api.P.DnsSettingsImpExData) o0).detectSearchDomains = o1;
        o1 = adBlockRulesBlockingMode;
        ((api.P.DnsSettingsImpExData) o0).adBlockRulesBlockingMode = o1;
        o1 = hostsRulesBlockingMode;
        ((api.P.DnsSettingsImpExData) o0).hostsRulesBlockingMode = o1;
        o1 = requestTimeout;
        ((api.P.DnsSettingsImpExData) o0).requestTimeout = o1;
        o1 = blockedResponseTtlSecs;
        ((api.P.DnsSettingsImpExData) o0).blockedResponseTtlSecs = o1;
        o1 = customBlockingIpv4;
        ((api.P.DnsSettingsImpExData) o0).customBlockingIpv4 = o1;
        o1 = customBlockingIpv6;
        ((api.P.DnsSettingsImpExData) o0).customBlockingIpv6 = o1;
        o1 = dnsCacheSize;
        ((api.P.DnsSettingsImpExData) o0).dnsCacheSize = o1;
        o1 = userFiltersEnabled;
        ((api.P.DnsSettingsImpExData) o0).userFiltersEnabled = o1;
        o1 = allUserRules;
        ((api.P.DnsSettingsImpExData) o0).allUserRules = o1;
        o1 = disabledUserRules;
        ((api.P.DnsSettingsImpExData) o0).disabledUserRules = o1;
        o1 = dnsBootstrapUpstreamsType;
        ((api.P.DnsSettingsImpExData) o0).dnsBootstrapUpstreamsType = o1;
        o1 = filtersWithPaths;
        ((api.P.DnsSettingsImpExData) o0).filtersWithPaths = o1;
        o1 = blockEch;
        ((api.P.DnsSettingsImpExData) o0).blockEch = o1;
        o1 = tryHttp3ForDoH;
        ((api.P.DnsSettingsImpExData) o0).tryHttp3ForDoH = o1;
        o1 = enableServfailOnUpstreamsFailure;
        ((api.P.DnsSettingsImpExData) o0).enableServfailOnUpstreamsFailure = o1;
        o1 = enableFallbackForNonFallbackDomains;
        ((api.P.DnsSettingsImpExData) o0).enableFallbackForNonFallbackDomains = o1;
        o1 = enableUpstreamsValidation;
        ((api.P.DnsSettingsImpExData) o0).enableUpstreamsValidation = o1;
        o1 = outboundProxyUpstreams;
        ((api.P.DnsSettingsImpExData) o0).outboundProxyUpstreams = o1;
        o1 = filterSecureDnsEnabled;
        ((api.P.DnsSettingsImpExData) o0).filterSecureDnsEnabled = o1;
        o1 = filterSecureDnsType;
        ((api.P.DnsSettingsImpExData) o0).filterSecureDnsType = o1;
        o1 = postQuantumCryptographyEnabled;
        ((api.P.DnsSettingsImpExData) o0).postQuantumCryptographyEnabled = o1;
        o1 = useSystemDnsResolverForAutomaticDns;
        ((api.P.DnsSettingsImpExData) o0).useSystemDnsResolverForAutomaticDns = o1;
        return;
    }

    /** b(LP/c;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ly4/b;Ljava/util/List;Ljava/util/Map;Lcom/adguard/android/storage/DnsFallbackUpstreamsType;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Lcom/adguard/android/storage/FilterSecureDnsType;Ljava/lang/Boolean;Ljava/lang/Boolean;IILjava/lang/Object;)LP/c; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13, Object arg14, Object arg15, Object arg16, Object arg17, Object arg18, Object arg19, Object arg20, Object arg21, Object arg22, Object arg23, Object arg24, Object arg25, Object arg26, Object arg27, Object arg28, Object arg29, Object arg30, Object arg31, Object arg32, Object arg33, Object arg34, int arg35, int arg36, Object arg37) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = arg35;
                    i2 = i1 & 1;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.P.DnsSettingsImpExData) o0).dnsModuleEnabled;
                    block = 3; continue;
                case 2:
                    o2 = arg2;
                case 3:
                    i3 = i1 & 2;
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.P.DnsSettingsImpExData) o0).dnsFilteringEnabled;
                    block = 6; continue;
                case 5:
                    o3 = arg3;
                case 6:
                    i4 = i1 & 4;
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o4 = ((api.P.DnsSettingsImpExData) o0).selectedServerId;
                    block = 9; continue;
                case 8:
                    o4 = arg4;
                case 9:
                    i5 = i1 & 8;
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o5 = ((api.P.DnsSettingsImpExData) o0).selectedServer;
                    block = 12; continue;
                case 11:
                    o5 = arg5;
                case 12:
                    i6 = i1 & 16;
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    o6 = ((api.P.DnsSettingsImpExData) o0).customServers;
                    block = 15; continue;
                case 14:
                    o6 = arg6;
                case 15:
                    i7 = i1 & 32;
                    if (i7 == 0) { block = 17; continue; }
                case 16:
                    o7 = ((api.P.DnsSettingsImpExData) o0).preferredServersByUser;
                    block = 18; continue;
                case 17:
                    o7 = arg7;
                case 18:
                    i8 = i1 & 64;
                    if (i8 == 0) { block = 20; continue; }
                case 19:
                    o8 = ((api.P.DnsSettingsImpExData) o0).fallbackUpstreamsType;
                    block = 21; continue;
                case 20:
                    o8 = arg8;
                case 21:
                    i9 = i1 & 128;
                    if (i9 == 0) { block = 23; continue; }
                case 22:
                    o9 = ((api.P.DnsSettingsImpExData) o0).fallbackUpstreams;
                    block = 24; continue;
                case 23:
                    o9 = arg9;
                case 24:
                    i10 = i1 & 256;
                    if (i10 == 0) { block = 26; continue; }
                case 25:
                    o10 = ((api.P.DnsSettingsImpExData) o0).bootstrapUpstreams;
                    block = 27; continue;
                case 26:
                    o10 = arg10;
                case 27:
                    i11 = i1 & 512;
                    if (i11 == 0) { block = 29; continue; }
                case 28:
                    o11 = ((api.P.DnsSettingsImpExData) o0).fallbackDomains;
                    block = 30; continue;
                case 29:
                    o11 = arg11;
                case 30:
                    i12 = i1 & 1024;
                    if (i12 == 0) { block = 32; continue; }
                case 31:
                    o12 = ((api.P.DnsSettingsImpExData) o0).detectSearchDomains;
                    block = 33; continue;
                case 32:
                    o12 = arg12;
                case 33:
                    i13 = i1 & 2048;
                    if (i13 == 0) { block = 35; continue; }
                case 34:
                    o13 = ((api.P.DnsSettingsImpExData) o0).adBlockRulesBlockingMode;
                    block = 36; continue;
                case 35:
                    o13 = arg13;
                case 36:
                    i14 = i1 & 4096;
                    if (i14 == 0) { block = 38; continue; }
                case 37:
                    o14 = ((api.P.DnsSettingsImpExData) o0).hostsRulesBlockingMode;
                    block = 39; continue;
                case 38:
                    o14 = arg14;
                case 39:
                    i15 = i1 & 8192;
                    if (i15 == 0) { block = 41; continue; }
                case 40:
                    o15 = ((api.P.DnsSettingsImpExData) o0).requestTimeout;
                    block = 42; continue;
                case 41:
                    o15 = arg15;
                case 42:
                    arg15 = o15;
                    i15 = i1 & 16384;
                    if (i15 == 0) { block = 44; continue; }
                case 43:
                    o15 = ((api.P.DnsSettingsImpExData) o0).blockedResponseTtlSecs;
                    block = 45; continue;
                case 44:
                    o15 = arg16;
                case 45:
                    i16 = 32768;
                    i16 = i1 & i16;
                    arg16 = o15;
                    if (i16 == 0) { block = 47; continue; }
                case 46:
                    o15 = ((api.P.DnsSettingsImpExData) o0).customBlockingIpv4;
                    block = 48; continue;
                case 47:
                    o15 = arg17;
                case 48:
                    i16 = 0x10000;
                    i16 = i1 & i16;
                    arg17 = o15;
                    if (i16 == 0) { block = 50; continue; }
                case 49:
                    o15 = ((api.P.DnsSettingsImpExData) o0).customBlockingIpv6;
                    block = 51; continue;
                case 50:
                    o15 = arg18;
                case 51:
                    i16 = 0x20000;
                    i16 = i1 & i16;
                    arg18 = o15;
                    if (i16 == 0) { block = 53; continue; }
                case 52:
                    o15 = ((api.P.DnsSettingsImpExData) o0).dnsCacheSize;
                    block = 54; continue;
                case 53:
                    o15 = arg19;
                case 54:
                    i16 = 0x40000;
                    i16 = i1 & i16;
                    arg19 = o15;
                    if (i16 == 0) { block = 56; continue; }
                case 55:
                    o15 = ((api.P.DnsSettingsImpExData) o0).userFiltersEnabled;
                    block = 57; continue;
                case 56:
                    o15 = arg20;
                case 57:
                    i16 = 0x80000;
                    i16 = i1 & i16;
                    arg20 = o15;
                    if (i16 == 0) { block = 59; continue; }
                case 58:
                    o15 = ((api.P.DnsSettingsImpExData) o0).allUserRules;
                    block = 60; continue;
                case 59:
                    o15 = arg21;
                case 60:
                    i16 = 0x100000;
                    i16 = i1 & i16;
                    arg21 = o15;
                    if (i16 == 0) { block = 62; continue; }
                case 61:
                    o15 = ((api.P.DnsSettingsImpExData) o0).disabledUserRules;
                    block = 63; continue;
                case 62:
                    o15 = arg22;
                case 63:
                    i16 = 0x200000;
                    i16 = i1 & i16;
                    arg22 = o15;
                    if (i16 == 0) { block = 65; continue; }
                case 64:
                    o15 = ((api.P.DnsSettingsImpExData) o0).dnsBootstrapUpstreamsType;
                    block = 66; continue;
                case 65:
                    o15 = arg23;
                case 66:
                    i16 = 0x400000;
                    i16 = i1 & i16;
                    arg23 = o15;
                    if (i16 == 0) { block = 68; continue; }
                case 67:
                    o15 = ((api.P.DnsSettingsImpExData) o0).filtersWithPaths;
                    block = 69; continue;
                case 68:
                    o15 = arg24;
                case 69:
                    i16 = 0x800000;
                    i16 = i1 & i16;
                    arg24 = o15;
                    if (i16 == 0) { block = 71; continue; }
                case 70:
                    o15 = ((api.P.DnsSettingsImpExData) o0).blockEch;
                    block = 72; continue;
                case 71:
                    o15 = arg25;
                case 72:
                    i16 = 0x1000000;
                    i16 = i1 & i16;
                    arg25 = o15;
                    if (i16 == 0) { block = 74; continue; }
                case 73:
                    o15 = ((api.P.DnsSettingsImpExData) o0).tryHttp3ForDoH;
                    block = 75; continue;
                case 74:
                    o15 = arg26;
                case 75:
                    i16 = 0x2000000;
                    i16 = i1 & i16;
                    arg26 = o15;
                    if (i16 == 0) { block = 77; continue; }
                case 76:
                    o15 = ((api.P.DnsSettingsImpExData) o0).enableServfailOnUpstreamsFailure;
                    block = 78; continue;
                case 77:
                    o15 = arg27;
                case 78:
                    i16 = 0x4000000;
                    i16 = i1 & i16;
                    arg27 = o15;
                    if (i16 == 0) { block = 80; continue; }
                case 79:
                    o15 = ((api.P.DnsSettingsImpExData) o0).enableFallbackForNonFallbackDomains;
                    block = 81; continue;
                case 80:
                    o15 = arg28;
                case 81:
                    i16 = 0x8000000;
                    i16 = i1 & i16;
                    arg28 = o15;
                    if (i16 == 0) { block = 83; continue; }
                case 82:
                    o15 = ((api.P.DnsSettingsImpExData) o0).enableUpstreamsValidation;
                    block = 84; continue;
                case 83:
                    o15 = arg29;
                case 84:
                    i16 = 0x10000000;
                    i16 = i1 & i16;
                    arg29 = o15;
                    if (i16 == 0) { block = 86; continue; }
                case 85:
                    o15 = ((api.P.DnsSettingsImpExData) o0).outboundProxyUpstreams;
                    block = 87; continue;
                case 86:
                    o15 = arg30;
                case 87:
                    i16 = 0x20000000;
                    i16 = i1 & i16;
                    arg30 = o15;
                    if (i16 == 0) { block = 89; continue; }
                case 88:
                    o15 = ((api.P.DnsSettingsImpExData) o0).filterSecureDnsEnabled;
                    block = 90; continue;
                case 89:
                    o15 = arg31;
                case 90:
                    i16 = 0x40000000;
                    i16 = i1 & i16;
                    arg31 = o15;
                    if (i16 == 0) { block = 92; continue; }
                case 91:
                    o15 = ((api.P.DnsSettingsImpExData) o0).filterSecureDnsType;
                    block = 93; continue;
                case 92:
                    o15 = arg32;
                case 93:
                    i16 = -2147483648;
                    i1 = i1 & i16;
                    if (i1 == 0) { block = 95; continue; }
                case 94:
                    o1 = ((api.P.DnsSettingsImpExData) o0).postQuantumCryptographyEnabled;
                    block = 96; continue;
                case 95:
                    o1 = arg33;
                case 96:
                    i16 = arg36 & 1;
                    arg33 = o1;
                    if (i16 == 0) { block = 98; continue; }
                case 97:
                    o1 = ((api.P.DnsSettingsImpExData) o0).useSystemDnsResolverForAutomaticDns;
                    block = 99; continue;
                case 98:
                    o1 = arg34;
                case 99:
                    arg2 = o2;
                    arg3 = o3;
                    arg4 = o4;
                    arg5 = o5;
                    arg6 = o6;
                    arg7 = o7;
                    arg8 = o8;
                    arg9 = o9;
                    arg10 = o10;
                    arg11 = o11;
                    arg12 = o12;
                    arg13 = o13;
                    arg14 = o14;
                    arg32 = o15;
                    arg34 = o1;
                    o0 = ((api.P.DnsSettingsImpExData) arg1).a(arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, arg11, arg12, arg13, arg14, arg15, arg16, arg17, arg18, arg19, arg20, arg21, arg22, arg23, arg24, arg25, arg26, arg27, arg28, arg29, arg30, arg31, arg32, arg33, arg34);
                    return o0;
            }
        }
    }

    /** A()Ljava/util/List; */
    public static Object getOutboundProxyUpstreams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).outboundProxyUpstreams;
        return o0;
    }

    /** B()Ljava/lang/Boolean; */
    public static Object getPostQuantumCryptographyEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).postQuantumCryptographyEnabled;
        return o0;
    }

    /** C()Ljava/util/Map; */
    public static Object getPreferredServersByUser(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).preferredServersByUser;
        return o0;
    }

    /** D()Ljava/lang/Long; */
    public static Object getRequestTimeout(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).requestTimeout;
        return o0;
    }

    /** E()Ly4/b; */
    public static Object getSelectedServer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).selectedServer;
        return o0;
    }

    /** F()Ljava/lang/Integer; */
    public static Object getSelectedServerId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).selectedServerId;
        return o0;
    }

    /** G()Ljava/lang/Boolean; */
    public static Object getTryHttp3ForDoH(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).tryHttp3ForDoH;
        return o0;
    }

    /** H()Ljava/lang/Boolean; */
    public static Object getUseSystemDnsResolverForAutomaticDns(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).useSystemDnsResolverForAutomaticDns;
        return o0;
    }

    /** I()Ljava/lang/Boolean; */
    public static Object getUserFiltersEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).userFiltersEnabled;
        return o0;
    }

    /** a(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ly4/b;Ljava/util/List;Ljava/util/Map;Lcom/adguard/android/storage/DnsFallbackUpstreamsType;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Lcom/adguard/android/storage/FilterSecureDnsType;Ljava/lang/Boolean;Ljava/lang/Boolean;)LP/c; */
    public static Object a(Object self, Object dnsModuleEnabled, Object dnsFilteringEnabled, Object selectedServerId, Object selectedServer, Object customServers, Object preferredServersByUser, Object fallbackUpstreamsType, Object fallbackUpstreams, Object bootstrapUpstreams, Object fallbackDomains, Object detectSearchDomains, Object adBlockRulesBlockingMode, Object hostsRulesBlockingMode, Object requestTimeout, Object blockedResponseTtlSecs, Object customBlockingIpv4, Object customBlockingIpv6, Object dnsCacheSize, Object userFiltersEnabled, Object allUserRules, Object disabledUserRules, Object dnsBootstrapUpstreamsType, Object filtersWithPaths, Object blockEch, Object tryHttp3ForDoH, Object enableServfailOnUpstreamsFailure, Object enableFallbackForNonFallbackDomains, Object enableUpstreamsValidation, Object outboundProxyUpstreams, Object filterSecureDnsEnabled, Object filterSecureDnsType, Object postQuantumCryptographyEnabled, Object useSystemDnsResolverForAutomaticDns) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null;
        o1 = dnsModuleEnabled;
        o2 = dnsFilteringEnabled;
        o3 = selectedServerId;
        o4 = selectedServer;
        o5 = customServers;
        o6 = preferredServersByUser;
        o7 = fallbackUpstreamsType;
        o8 = fallbackUpstreams;
        o9 = bootstrapUpstreams;
        o10 = fallbackDomains;
        o11 = detectSearchDomains;
        o12 = adBlockRulesBlockingMode;
        o13 = hostsRulesBlockingMode;
        o14 = requestTimeout;
        o15 = blockedResponseTtlSecs;
        o16 = customBlockingIpv4;
        o17 = customBlockingIpv6;
        o18 = dnsCacheSize;
        o19 = userFiltersEnabled;
        o20 = allUserRules;
        o21 = disabledUserRules;
        o22 = dnsBootstrapUpstreamsType;
        o23 = filtersWithPaths;
        o24 = blockEch;
        o25 = tryHttp3ForDoH;
        o26 = enableServfailOnUpstreamsFailure;
        o27 = enableFallbackForNonFallbackDomains;
        o28 = enableUpstreamsValidation;
        o29 = outboundProxyUpstreams;
        o30 = filterSecureDnsEnabled;
        o31 = filterSecureDnsType;
        o32 = postQuantumCryptographyEnabled;
        o33 = useSystemDnsResolverForAutomaticDns;
        o34 = api.P.DnsSettingsImpExData.$allocate();
        o0 = o34;
        ((api.P.DnsSettingsImpExData) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23, o24, o25, o26, o27, o28, o29, o30, o31, o32, o33);
        return o34;
    }

    /** c()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public static Object getAdBlockRulesBlockingMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).adBlockRulesBlockingMode;
        return o0;
    }

    /** d()Ljava/util/List; */
    public static Object getAllUserRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).allUserRules;
        return o0;
    }

    /** e()Ljava/lang/Boolean; */
    public static Object getBlockEch(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).blockEch;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.P.DnsSettingsImpExData ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.P.DnsSettingsImpExData.class);
                    o1 = ((api.P.DnsSettingsImpExData) self).dnsModuleEnabled;
                    o3 = ((api.P.DnsSettingsImpExData) other).dnsModuleEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.P.DnsSettingsImpExData) self).dnsFilteringEnabled;
                    o3 = ((api.P.DnsSettingsImpExData) other).dnsFilteringEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.P.DnsSettingsImpExData) self).selectedServerId;
                    o3 = ((api.P.DnsSettingsImpExData) other).selectedServerId;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.P.DnsSettingsImpExData) self).selectedServer;
                    o3 = ((api.P.DnsSettingsImpExData) other).selectedServer;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.P.DnsSettingsImpExData) self).customServers;
                    o3 = ((api.P.DnsSettingsImpExData) other).customServers;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.P.DnsSettingsImpExData) self).preferredServersByUser;
                    o3 = ((api.P.DnsSettingsImpExData) other).preferredServersByUser;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.P.DnsSettingsImpExData) self).fallbackUpstreamsType;
                    o3 = ((api.P.DnsSettingsImpExData) other).fallbackUpstreamsType;
                    if (o1 == o3) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.P.DnsSettingsImpExData) self).fallbackUpstreams;
                    o3 = ((api.P.DnsSettingsImpExData) other).fallbackUpstreams;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    o1 = ((api.P.DnsSettingsImpExData) self).bootstrapUpstreams;
                    o3 = ((api.P.DnsSettingsImpExData) other).bootstrapUpstreams;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.P.DnsSettingsImpExData) self).fallbackDomains;
                    o3 = ((api.P.DnsSettingsImpExData) other).fallbackDomains;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    o1 = ((api.P.DnsSettingsImpExData) self).detectSearchDomains;
                    o3 = ((api.P.DnsSettingsImpExData) other).detectSearchDomains;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    o1 = ((api.P.DnsSettingsImpExData) self).adBlockRulesBlockingMode;
                    o3 = ((api.P.DnsSettingsImpExData) other).adBlockRulesBlockingMode;
                    if (o1 == o3) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    o1 = ((api.P.DnsSettingsImpExData) self).hostsRulesBlockingMode;
                    o3 = ((api.P.DnsSettingsImpExData) other).hostsRulesBlockingMode;
                    if (o1 == o3) { block = 30; continue; }
                case 29:
                    return i2;
                case 30:
                    o1 = ((api.P.DnsSettingsImpExData) self).requestTimeout;
                    o3 = ((api.P.DnsSettingsImpExData) other).requestTimeout;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 32; continue; }
                case 31:
                    return i2;
                case 32:
                    o1 = ((api.P.DnsSettingsImpExData) self).blockedResponseTtlSecs;
                    o3 = ((api.P.DnsSettingsImpExData) other).blockedResponseTtlSecs;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 34; continue; }
                case 33:
                    return i2;
                case 34:
                    o1 = ((api.P.DnsSettingsImpExData) self).customBlockingIpv4;
                    o3 = ((api.P.DnsSettingsImpExData) other).customBlockingIpv4;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 36; continue; }
                case 35:
                    return i2;
                case 36:
                    o1 = ((api.P.DnsSettingsImpExData) self).customBlockingIpv6;
                    o3 = ((api.P.DnsSettingsImpExData) other).customBlockingIpv6;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 38; continue; }
                case 37:
                    return i2;
                case 38:
                    o1 = ((api.P.DnsSettingsImpExData) self).dnsCacheSize;
                    o3 = ((api.P.DnsSettingsImpExData) other).dnsCacheSize;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 40; continue; }
                case 39:
                    return i2;
                case 40:
                    o1 = ((api.P.DnsSettingsImpExData) self).userFiltersEnabled;
                    o3 = ((api.P.DnsSettingsImpExData) other).userFiltersEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 42; continue; }
                case 41:
                    return i2;
                case 42:
                    o1 = ((api.P.DnsSettingsImpExData) self).allUserRules;
                    o3 = ((api.P.DnsSettingsImpExData) other).allUserRules;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 44; continue; }
                case 43:
                    return i2;
                case 44:
                    o1 = ((api.P.DnsSettingsImpExData) self).disabledUserRules;
                    o3 = ((api.P.DnsSettingsImpExData) other).disabledUserRules;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 46; continue; }
                case 45:
                    return i2;
                case 46:
                    o1 = ((api.P.DnsSettingsImpExData) self).dnsBootstrapUpstreamsType;
                    o3 = ((api.P.DnsSettingsImpExData) other).dnsBootstrapUpstreamsType;
                    if (o1 == o3) { block = 48; continue; }
                case 47:
                    return i2;
                case 48:
                    o1 = ((api.P.DnsSettingsImpExData) self).filtersWithPaths;
                    o3 = ((api.P.DnsSettingsImpExData) other).filtersWithPaths;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 50; continue; }
                case 49:
                    return i2;
                case 50:
                    o1 = ((api.P.DnsSettingsImpExData) self).blockEch;
                    o3 = ((api.P.DnsSettingsImpExData) other).blockEch;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 52; continue; }
                case 51:
                    return i2;
                case 52:
                    o1 = ((api.P.DnsSettingsImpExData) self).tryHttp3ForDoH;
                    o3 = ((api.P.DnsSettingsImpExData) other).tryHttp3ForDoH;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 54; continue; }
                case 53:
                    return i2;
                case 54:
                    o1 = ((api.P.DnsSettingsImpExData) self).enableServfailOnUpstreamsFailure;
                    o3 = ((api.P.DnsSettingsImpExData) other).enableServfailOnUpstreamsFailure;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 56; continue; }
                case 55:
                    return i2;
                case 56:
                    o1 = ((api.P.DnsSettingsImpExData) self).enableFallbackForNonFallbackDomains;
                    o3 = ((api.P.DnsSettingsImpExData) other).enableFallbackForNonFallbackDomains;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 58; continue; }
                case 57:
                    return i2;
                case 58:
                    o1 = ((api.P.DnsSettingsImpExData) self).enableUpstreamsValidation;
                    o3 = ((api.P.DnsSettingsImpExData) other).enableUpstreamsValidation;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 60; continue; }
                case 59:
                    return i2;
                case 60:
                    o1 = ((api.P.DnsSettingsImpExData) self).outboundProxyUpstreams;
                    o3 = ((api.P.DnsSettingsImpExData) other).outboundProxyUpstreams;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 62; continue; }
                case 61:
                    return i2;
                case 62:
                    o1 = ((api.P.DnsSettingsImpExData) self).filterSecureDnsEnabled;
                    o3 = ((api.P.DnsSettingsImpExData) other).filterSecureDnsEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 64; continue; }
                case 63:
                    return i2;
                case 64:
                    o1 = ((api.P.DnsSettingsImpExData) self).filterSecureDnsType;
                    o3 = ((api.P.DnsSettingsImpExData) other).filterSecureDnsType;
                    if (o1 == o3) { block = 66; continue; }
                case 65:
                    return i2;
                case 66:
                    o1 = ((api.P.DnsSettingsImpExData) self).postQuantumCryptographyEnabled;
                    o3 = ((api.P.DnsSettingsImpExData) other).postQuantumCryptographyEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 68; continue; }
                case 67:
                    return i2;
                case 68:
                    o1 = ((api.P.DnsSettingsImpExData) self).useSystemDnsResolverForAutomaticDns;
                    other = ((api.P.DnsSettingsImpExData) other).useSystemDnsResolverForAutomaticDns;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o1, other);
                    if (iA1 != 0) { block = 70; continue; }
                case 69:
                    return i2;
                case 70:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/Long; */
    public static Object getBlockedResponseTtlSecs(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).blockedResponseTtlSecs;
        return o0;
    }

    /** g()Ljava/util/List; */
    public static Object getBootstrapUpstreams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).bootstrapUpstreams;
        return o0;
    }

    /** h()Ljava/lang/String; */
    public static Object getCustomBlockingIpv4(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).customBlockingIpv4;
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
                    o0 = ((api.P.DnsSettingsImpExData) self).dnsModuleEnabled;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).dnsFilteringEnabled;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).selectedServerId;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).selectedServer;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).customServers;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    i2 = i1;
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).preferredServersByUser;
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    i2 = i1;
                    block = 18; continue;
                case 17:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 18:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).fallbackUpstreamsType;
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    i2 = i1;
                    block = 21; continue;
                case 20:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 21:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).fallbackUpstreams;
                    if (o2 != null) { block = 23; continue; }
                case 22:
                    i2 = i1;
                    block = 24; continue;
                case 23:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 24:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).bootstrapUpstreams;
                    if (o2 != null) { block = 26; continue; }
                case 25:
                    i2 = i1;
                    block = 27; continue;
                case 26:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 27:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).fallbackDomains;
                    if (o2 != null) { block = 29; continue; }
                case 28:
                    i2 = i1;
                    block = 30; continue;
                case 29:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 30:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).detectSearchDomains;
                    if (o2 != null) { block = 32; continue; }
                case 31:
                    i2 = i1;
                    block = 33; continue;
                case 32:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 33:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).adBlockRulesBlockingMode;
                    if (o2 != null) { block = 35; continue; }
                case 34:
                    i2 = i1;
                    block = 36; continue;
                case 35:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 36:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).hostsRulesBlockingMode;
                    if (o2 != null) { block = 38; continue; }
                case 37:
                    i2 = i1;
                    block = 39; continue;
                case 38:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 39:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).requestTimeout;
                    if (o2 != null) { block = 41; continue; }
                case 40:
                    i2 = i1;
                    block = 42; continue;
                case 41:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 42:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).blockedResponseTtlSecs;
                    if (o2 != null) { block = 44; continue; }
                case 43:
                    i2 = i1;
                    block = 45; continue;
                case 44:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 45:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).customBlockingIpv4;
                    if (o2 != null) { block = 47; continue; }
                case 46:
                    i2 = i1;
                    block = 48; continue;
                case 47:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 48:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).customBlockingIpv6;
                    if (o2 != null) { block = 50; continue; }
                case 49:
                    i2 = i1;
                    block = 51; continue;
                case 50:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 51:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).dnsCacheSize;
                    if (o2 != null) { block = 53; continue; }
                case 52:
                    i2 = i1;
                    block = 54; continue;
                case 53:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 54:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).userFiltersEnabled;
                    if (o2 != null) { block = 56; continue; }
                case 55:
                    i2 = i1;
                    block = 57; continue;
                case 56:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 57:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).allUserRules;
                    if (o2 != null) { block = 59; continue; }
                case 58:
                    i2 = i1;
                    block = 60; continue;
                case 59:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 60:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).disabledUserRules;
                    if (o2 != null) { block = 62; continue; }
                case 61:
                    i2 = i1;
                    block = 63; continue;
                case 62:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 63:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).dnsBootstrapUpstreamsType;
                    if (o2 != null) { block = 65; continue; }
                case 64:
                    i2 = i1;
                    block = 66; continue;
                case 65:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 66:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).filtersWithPaths;
                    if (o2 != null) { block = 68; continue; }
                case 67:
                    i2 = i1;
                    block = 69; continue;
                case 68:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 69:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).blockEch;
                    if (o2 != null) { block = 71; continue; }
                case 70:
                    i2 = i1;
                    block = 72; continue;
                case 71:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 72:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).tryHttp3ForDoH;
                    if (o2 != null) { block = 74; continue; }
                case 73:
                    i2 = i1;
                    block = 75; continue;
                case 74:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 75:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).enableServfailOnUpstreamsFailure;
                    if (o2 != null) { block = 77; continue; }
                case 76:
                    i2 = i1;
                    block = 78; continue;
                case 77:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 78:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).enableFallbackForNonFallbackDomains;
                    if (o2 != null) { block = 80; continue; }
                case 79:
                    i2 = i1;
                    block = 81; continue;
                case 80:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 81:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).enableUpstreamsValidation;
                    if (o2 != null) { block = 83; continue; }
                case 82:
                    i2 = i1;
                    block = 84; continue;
                case 83:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 84:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).outboundProxyUpstreams;
                    if (o2 != null) { block = 86; continue; }
                case 85:
                    i2 = i1;
                    block = 87; continue;
                case 86:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 87:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).filterSecureDnsEnabled;
                    if (o2 != null) { block = 89; continue; }
                case 88:
                    i2 = i1;
                    block = 90; continue;
                case 89:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 90:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).filterSecureDnsType;
                    if (o2 != null) { block = 92; continue; }
                case 91:
                    i2 = i1;
                    block = 93; continue;
                case 92:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 93:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).postQuantumCryptographyEnabled;
                    if (o2 != null) { block = 95; continue; }
                case 94:
                    i2 = i1;
                    block = 96; continue;
                case 95:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 96:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P.DnsSettingsImpExData) self).useSystemDnsResolverForAutomaticDns;
                    if (o2 != null) { block = 98; continue; }
                case 97:
                    block = 99; continue;
                case 98:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 99:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()Ljava/lang/String; */
    public static Object getCustomBlockingIpv6(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).customBlockingIpv6;
        return o0;
    }

    /** j()Ljava/util/List; */
    public static Object getCustomServers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).customServers;
        return o0;
    }

    /** k()Ljava/lang/Boolean; */
    public static Object getDetectSearchDomains(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).detectSearchDomains;
        return o0;
    }

    /** l()Ljava/util/List; */
    public static Object getDisabledUserRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).disabledUserRules;
        return o0;
    }

    /** m()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType; */
    public static Object getDnsBootstrapUpstreamsType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).dnsBootstrapUpstreamsType;
        return o0;
    }

    /** n()Ljava/lang/Long; */
    public static Object getDnsCacheSize(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).dnsCacheSize;
        return o0;
    }

    /** o()Ljava/lang/Boolean; */
    public static Object getDnsFilteringEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).dnsFilteringEnabled;
        return o0;
    }

    /** p()Ljava/lang/Boolean; */
    public static Object getDnsModuleEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).dnsModuleEnabled;
        return o0;
    }

    /** q()Ljava/lang/Boolean; */
    public static Object getEnableFallbackForNonFallbackDomains(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).enableFallbackForNonFallbackDomains;
        return o0;
    }

    /** r()Ljava/lang/Boolean; */
    public static Object getEnableServfailOnUpstreamsFailure(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).enableServfailOnUpstreamsFailure;
        return o0;
    }

    /** s()Ljava/lang/Boolean; */
    public static Object getEnableUpstreamsValidation(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).enableUpstreamsValidation;
        return o0;
    }

    /** serialize(Lf3/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    o0 = api.J.DataKey.DnsModuleEnabled;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.P.DnsSettingsImpExData) self).dnsModuleEnabled;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.DnsFilteringEnabled;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.P.DnsSettingsImpExData) self).dnsFilteringEnabled;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.SelectedServerId;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.P.DnsSettingsImpExData) self).selectedServerId;
                    ((api.f3.SerializedJsonView) view).g(o0, o1);
                    o0 = ((api.P.DnsSettingsImpExData) self).preferredServersByUser;
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    i2 = ((api.java.util.Map) o0).size();
                    i2 = api.n6.L.d(i2);
                    ((api.java.util.LinkedHashMap) o1).$init(i2);
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    o3 = api.java.lang.String.valueOf$2(i3);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    ((api.java.util.Map) o1).put(o3, o2);
                    block = 2; continue;
                case 4:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    i2 = ((api.java.util.Map) o1).size();
                    i2 = api.n6.L.d(i2);
                    ((api.java.util.LinkedHashMap) o0).$init(i2);
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.L2.DnsServerType.class);
                    o2 = ((api.java.lang.Enum) o2).name();
                    ((api.java.util.Map) o0).put(o3, o2);
                    block = 5; continue;
                case 7:
                    o1 = api.J.DataKey.PreferredServersByUser;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o2 = api.e3.PrimitiveValueMapSerializer.$allocate();
                    ((api.e3.PrimitiveValueMapSerializer) o2).$init(o0);
                    ((api.f3.SerializedJsonView) view).n(o1, o2);
                case 8:
                    o0 = api.J.DataKey.DetectSearchDomains;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.P.DnsSettingsImpExData) self).detectSearchDomains;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.RequestTimeout;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.P.DnsSettingsImpExData) self).requestTimeout;
                    ((api.f3.SerializedJsonView) view).c(o0, o1);
                    o0 = api.J.DataKey.BlockedResponseTtlSecs;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.P.DnsSettingsImpExData) self).blockedResponseTtlSecs;
                    ((api.f3.SerializedJsonView) view).c(o0, o1);
                    o0 = api.J.DataKey.CustomBlockingIpv4;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.P.DnsSettingsImpExData) self).customBlockingIpv4;
                    ((api.f3.SerializedJsonView) view).b(o0, o1);
                    o0 = api.J.DataKey.CustomBlockingIpv6;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.P.DnsSettingsImpExData) self).customBlockingIpv6;
                    ((api.f3.SerializedJsonView) view).b(o0, o1);
                    o0 = api.J.DataKey.DnsCacheSize;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.P.DnsSettingsImpExData) self).dnsCacheSize;
                    ((api.f3.SerializedJsonView) view).c(o0, o1);
                    o0 = api.J.DataKey.DnsUserFiltersEnabled;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.P.DnsSettingsImpExData) self).userFiltersEnabled;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.DnsBlockEch;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.P.DnsSettingsImpExData) self).blockEch;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.DnsTryHttp3ForDoH;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.P.DnsSettingsImpExData) self).tryHttp3ForDoH;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.DnsEnableServfailOnUpstreamsFailure;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.P.DnsSettingsImpExData) self).enableServfailOnUpstreamsFailure;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.DnsEnableFallbackForNonFallbackDomains;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.P.DnsSettingsImpExData) self).enableFallbackForNonFallbackDomains;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.DnsEnableUpstreamsValidation;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.P.DnsSettingsImpExData) self).enableUpstreamsValidation;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.FilterSecureDnsEnabled;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.P.DnsSettingsImpExData) self).filterSecureDnsEnabled;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.PostQuantumCryptographyEnabled;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.P.DnsSettingsImpExData) self).postQuantumCryptographyEnabled;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.UseSystemDnsResolverForAutomaticDns;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.P.DnsSettingsImpExData) self).useSystemDnsResolverForAutomaticDns;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = ((api.P.DnsSettingsImpExData) self).customServers;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o1 = api.J.DataKey.CustomServers;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    ((api.f3.SerializedJsonView) view).m(o1, o0);
                case 10:
                    o0 = ((api.P.DnsSettingsImpExData) self).fallbackUpstreamsType;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o1 = api.J.DataKey.FallbackUpstreamsType;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o0 = ((api.java.lang.Enum) o0).name();
                    ((api.f3.SerializedJsonView) view).b(o1, o0);
                case 12:
                    o0 = ((api.P.DnsSettingsImpExData) self).adBlockRulesBlockingMode;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o1 = api.J.DataKey.AdBlockRulesBlockingMode;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o0 = ((api.java.lang.Enum) o0).name();
                    ((api.f3.SerializedJsonView) view).b(o1, o0);
                case 14:
                    o0 = ((api.P.DnsSettingsImpExData) self).hostsRulesBlockingMode;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    o1 = api.J.DataKey.HostsRulesBlockingMode;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o0 = ((api.java.lang.Enum) o0).name();
                    ((api.f3.SerializedJsonView) view).b(o1, o0);
                case 16:
                    o0 = ((api.P.DnsSettingsImpExData) self).dnsBootstrapUpstreamsType;
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    o1 = api.J.DataKey.DnsBootstrapUpstreamsType;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o0 = ((api.java.lang.Enum) o0).name();
                    ((api.f3.SerializedJsonView) view).b(o1, o0);
                case 18:
                    o0 = ((api.P.DnsSettingsImpExData) self).filterSecureDnsType;
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    o1 = api.J.DataKey.FilterSecureDnsType;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o0 = ((api.java.lang.Enum) o0).name();
                    ((api.f3.SerializedJsonView) view).b(o1, o0);
                case 20:
                    o0 = ((api.P.DnsSettingsImpExData) self).fallbackUpstreams;
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    o1 = api.J.DataKey.FallbackUpstreams;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o2 = api.P.DnsSettingsImpExData$f.e;
                    ((api.f3.SerializedJsonView) view).e(o1, o0, o2);
                case 22:
                    o0 = ((api.P.DnsSettingsImpExData) self).bootstrapUpstreams;
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    o1 = api.J.DataKey.BootstrapUpstreams;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o2 = api.P.DnsSettingsImpExData$g.e;
                    ((api.f3.SerializedJsonView) view).e(o1, o0, o2);
                case 24:
                    o0 = ((api.P.DnsSettingsImpExData) self).fallbackDomains;
                    if (o0 == null) { block = 26; continue; }
                case 25:
                    o1 = api.J.DataKey.FallbackDomains;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o2 = api.P.DnsSettingsImpExData$b.e;
                    ((api.f3.SerializedJsonView) view).e(o1, o0, o2);
                case 26:
                    o0 = ((api.P.DnsSettingsImpExData) self).allUserRules;
                    if (o0 == null) { block = 28; continue; }
                case 27:
                    o1 = api.J.DataKey.DnsAllUserRules;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o2 = api.P.DnsSettingsImpExData$c.e;
                    ((api.f3.SerializedJsonView) view).e(o1, o0, o2);
                case 28:
                    o0 = ((api.P.DnsSettingsImpExData) self).disabledUserRules;
                    if (o0 == null) { block = 30; continue; }
                case 29:
                    o1 = api.J.DataKey.DnsDisabledUserRules;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o2 = api.P.DnsSettingsImpExData$d.e;
                    ((api.f3.SerializedJsonView) view).e(o1, o0, o2);
                case 30:
                    o0 = ((api.P.DnsSettingsImpExData) self).outboundProxyUpstreams;
                    if (o0 == null) { block = 32; continue; }
                case 31:
                    o1 = api.J.DataKey.OutboundProxyDnsUpstreams;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o2 = api.P.DnsSettingsImpExData$e.e;
                    ((api.f3.SerializedJsonView) view).e(o1, o0, o2);
                case 32:
                    return;
            }
        }
    }

    /** t()Ljava/util/List; */
    public static Object getFallbackDomains(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).fallbackDomains;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null;
        o0 = self;
        o1 = ((api.P.DnsSettingsImpExData) o0).dnsModuleEnabled;
        o2 = ((api.P.DnsSettingsImpExData) o0).dnsFilteringEnabled;
        o3 = ((api.P.DnsSettingsImpExData) o0).selectedServerId;
        o4 = ((api.P.DnsSettingsImpExData) o0).selectedServer;
        o5 = ((api.P.DnsSettingsImpExData) o0).customServers;
        o6 = ((api.P.DnsSettingsImpExData) o0).preferredServersByUser;
        o7 = ((api.P.DnsSettingsImpExData) o0).fallbackUpstreamsType;
        o8 = ((api.P.DnsSettingsImpExData) o0).fallbackUpstreams;
        o9 = ((api.P.DnsSettingsImpExData) o0).bootstrapUpstreams;
        o10 = ((api.P.DnsSettingsImpExData) o0).fallbackDomains;
        o11 = ((api.P.DnsSettingsImpExData) o0).detectSearchDomains;
        o12 = ((api.P.DnsSettingsImpExData) o0).adBlockRulesBlockingMode;
        o13 = ((api.P.DnsSettingsImpExData) o0).hostsRulesBlockingMode;
        o14 = ((api.P.DnsSettingsImpExData) o0).requestTimeout;
        o15 = ((api.P.DnsSettingsImpExData) o0).blockedResponseTtlSecs;
        o16 = o15;
        o15 = ((api.P.DnsSettingsImpExData) o0).customBlockingIpv4;
        o17 = o15;
        o15 = ((api.P.DnsSettingsImpExData) o0).customBlockingIpv6;
        o18 = o15;
        o15 = ((api.P.DnsSettingsImpExData) o0).dnsCacheSize;
        o19 = o15;
        o15 = ((api.P.DnsSettingsImpExData) o0).userFiltersEnabled;
        o20 = o15;
        o15 = ((api.P.DnsSettingsImpExData) o0).allUserRules;
        o21 = o15;
        o15 = ((api.P.DnsSettingsImpExData) o0).disabledUserRules;
        o22 = o15;
        o15 = ((api.P.DnsSettingsImpExData) o0).dnsBootstrapUpstreamsType;
        o23 = o15;
        o15 = ((api.P.DnsSettingsImpExData) o0).filtersWithPaths;
        o24 = o15;
        o15 = ((api.P.DnsSettingsImpExData) o0).blockEch;
        o25 = o15;
        o15 = ((api.P.DnsSettingsImpExData) o0).tryHttp3ForDoH;
        o26 = o15;
        o15 = ((api.P.DnsSettingsImpExData) o0).enableServfailOnUpstreamsFailure;
        o27 = o15;
        o15 = ((api.P.DnsSettingsImpExData) o0).enableFallbackForNonFallbackDomains;
        o28 = o15;
        o15 = ((api.P.DnsSettingsImpExData) o0).enableUpstreamsValidation;
        o29 = o15;
        o15 = ((api.P.DnsSettingsImpExData) o0).outboundProxyUpstreams;
        o30 = o15;
        o15 = ((api.P.DnsSettingsImpExData) o0).filterSecureDnsEnabled;
        o31 = o15;
        o15 = ((api.P.DnsSettingsImpExData) o0).filterSecureDnsType;
        o32 = o15;
        o15 = ((api.P.DnsSettingsImpExData) o0).postQuantumCryptographyEnabled;
        o33 = o15;
        o15 = ((api.P.DnsSettingsImpExData) o0).useSystemDnsResolverForAutomaticDns;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o34 = o15;
        o15 = "DnsSettingsImpExData(dnsModuleEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o15);
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", dnsFilteringEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o2);
        o1 = ", selectedServerId=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o3);
        o1 = ", selectedServer=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o4);
        o1 = ", customServers=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o5);
        o1 = ", preferredServersByUser=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o6);
        o1 = ", fallbackUpstreamsType=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o7);
        o1 = ", fallbackUpstreams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o8);
        o1 = ", bootstrapUpstreams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o9);
        o1 = ", fallbackDomains=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o10);
        o1 = ", detectSearchDomains=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o11);
        o1 = ", adBlockRulesBlockingMode=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o12);
        o1 = ", hostsRulesBlockingMode=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o13);
        o1 = ", requestTimeout=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o14);
        o1 = ", blockedResponseTtlSecs=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o16;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", customBlockingIpv4=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o17;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", customBlockingIpv6=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o18;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", dnsCacheSize=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o19;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", userFiltersEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o20;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", allUserRules=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o21;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", disabledUserRules=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o22;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", dnsBootstrapUpstreamsType=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o23;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", filtersWithPaths=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o24;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", blockEch=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o25;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", tryHttp3ForDoH=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o26;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", enableServfailOnUpstreamsFailure=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o27;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", enableFallbackForNonFallbackDomains=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o28;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", enableUpstreamsValidation=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o29;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", outboundProxyUpstreams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o30;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", filterSecureDnsEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o31;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", filterSecureDnsType=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o32;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", postQuantumCryptographyEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o33;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", useSystemDnsResolverForAutomaticDns=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o34;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** u()Ljava/util/List; */
    public static Object getFallbackUpstreams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).fallbackUpstreams;
        return o0;
    }

    /** v()Lcom/adguard/android/storage/DnsFallbackUpstreamsType; */
    public static Object getFallbackUpstreamsType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).fallbackUpstreamsType;
        return o0;
    }

    /** w()Ljava/lang/Boolean; */
    public static Object getFilterSecureDnsEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).filterSecureDnsEnabled;
        return o0;
    }

    /** x()Lcom/adguard/android/storage/FilterSecureDnsType; */
    public static Object getFilterSecureDnsType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).filterSecureDnsType;
        return o0;
    }

    /** y()Ljava/util/List; */
    public static Object getFiltersWithPaths(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).filtersWithPaths;
        return o0;
    }

    /** z()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public static Object getHostsRulesBlockingMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P.DnsSettingsImpExData) self).hostsRulesBlockingMode;
        return o0;
    }
}
