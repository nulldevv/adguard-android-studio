package lowered.t1;

/** DnsSettingsStorageImpl.kt (t1.m) */
public final class DnsSettingsStorageImpl {
    /** Lt1/m$a; */
    public static Object y;
    /** LF2/n; */
    public static Object z;
    /** Lr3/b; */
    public Object prefsAdapter;
    /** La3/c; */
    public Object jsonSerializer;
    /** Ljava/lang/Boolean; */
    public Object dnsModuleEnabled;
    /** Ljava/lang/Boolean; */
    public Object dnsFilteringEnabled;
    /** Ljava/util/List; */
    public Object fallbackUpstreams;
    /** Ljava/util/List; */
    public Object bootstrapUpstreams;
    /** Ljava/util/List; */
    public Object fallbackDomains;
    /** Ljava/lang/Boolean; */
    public Object detectSearchDomains;
    /** Ljava/lang/Boolean; */
    public Object useSystemDnsResolverForAutomaticDns;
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
    public Object blockEch;
    /** Ljava/util/List; */
    public Object outboundProxyUpstreams;
    /** Ljava/lang/Boolean; */
    public Object tryHttp3ForDoH;
    /** Ljava/lang/Boolean; */
    public Object enableServfailOnUpstreamsFailure;
    /** Ljava/lang/Boolean; */
    public Object enableFallbackForNonFallbackDomains;
    /** Ljava/lang/Boolean; */
    public Object enableUpstreamsValidation;
    /** Ljava/lang/Boolean; */
    public Object filterSecureDnsEnabled;
    /** Ljava/lang/Boolean; */
    public Object postQuantumCryptographyEnabled;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.t1.DnsSettingsStorageImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.t1.DnsSettingsStorageImpl$a) o0).$init(o1);
        api.t1.DnsSettingsStorageImpl.y = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.t1.DnsSettingsStorage.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.t1.DnsSettingsStorageImpl.z = o0;
        return;
    }

    /** <init>(Lr3/b;La3/c;)V */
    public static void initialize(Object self, Object prefsAdapter, Object jsonSerializer) throws Throwable {
        Object o0 = null;
        o0 = "prefsAdapter";
        api.kotlin.jvm.internal.Intrinsics.f(prefsAdapter, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.f(jsonSerializer, o0);
        ((api.java.lang.Object) self).$init();
        ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter = prefsAdapter;
        ((api.t1.DnsSettingsStorageImpl) self).jsonSerializer = jsonSerializer;
        return;
    }

    /** a(Lt1/m;)La3/c; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.t1.DnsSettingsStorageImpl) arg1).jsonSerializer;
        return arg1;
    }

    /** A0()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public static Object getAdBlockRulesBlockingMode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
                    o1 = api.o1.StorageKey.DnsAdBlockingRulesBlockingType;
                    o2 = ((api.t1.DnsSettingsStorageImpl) self).adBlockRulesBlockingMode;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    i2 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings$BlockingMode) o2).getCode();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    block = 3; continue;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    o0 = ((api.r3.PreferencesAdapter) o0).p(o1, o2);
                    o0 = ((api.t1.DnsSettingsStorageImpl) self).b(o0);
                    return o0;
            }
        }
    }

    /** B0(Ljava/lang/Boolean;)V */
    public static void setDnsModuleEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.DnsEnabled;
        ((api.r3.PreferencesAdapter) o0).q(o1, arg1);
        return;
    }

    /** C0()Ljava/lang/Long; */
    public static Object getDnsCacheSize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.DnsCacheSize;
        o2 = ((api.t1.DnsSettingsStorageImpl) self).dnsCacheSize;
        o0 = ((api.r3.PreferencesAdapter) o0).e(o1, o2);
        return o0;
    }

    /** D0()Lcom/adguard/android/storage/DnsFallbackUpstreamsType; */
    public static Object getFallbackUpstreamsType(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.DnsFallbackUpstreamsType;
        o2 = api.com.adguard.android.storage.DnsFallbackUpstreamsType.Companion;
        o0 = ((api.r3.PreferencesAdapter) o0).j(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.DnsFallbackUpstreamsType.class);
        return o0;
    }

    /** E0()Ljava/util/List; */
    public static Object getOutboundProxyUpstreams(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.DnsOutboundProxyAutomaticUpstreams;
        o2 = ((api.t1.DnsSettingsStorageImpl) self).outboundProxyUpstreams;
        o3 = api.t1.DnsSettingsStorageImpl$e.$allocate();
        ((api.t1.DnsSettingsStorageImpl$e) o3).$init(self);
        o0 = ((api.r3.PreferencesAdapter) o0).o(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** F0()Ljava/lang/Boolean; */
    public static Object getDetectSearchDomains(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.DnsDetectSearchDomains;
        o2 = ((api.t1.DnsSettingsStorageImpl) self).detectSearchDomains;
        o0 = ((api.r3.PreferencesAdapter) o0).a(o1, o2);
        return o0;
    }

    /** G0()Ljava/lang/Boolean; */
    public static Object getFilterSecureDnsEnabled(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.FilterSecureDnsEnabled;
        o2 = ((api.t1.DnsSettingsStorageImpl) self).filterSecureDnsEnabled;
        o0 = ((api.r3.PreferencesAdapter) o0).a(o1, o2);
        return o0;
    }

    /** H0()Ljava/lang/Boolean; */
    public static Object getEnableUpstreamsValidation(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.EnableUpstreamsValidation;
        o2 = ((api.t1.DnsSettingsStorageImpl) self).enableUpstreamsValidation;
        o0 = ((api.r3.PreferencesAdapter) o0).a(o1, o2);
        return o0;
    }

    /** I0()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public static Object getHostsRulesBlockingMode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
                    o1 = api.o1.StorageKey.DnsHostsRulesBlockingType;
                    o2 = ((api.t1.DnsSettingsStorageImpl) self).hostsRulesBlockingMode;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    i2 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings$BlockingMode) o2).getCode();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    block = 3; continue;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    o0 = ((api.r3.PreferencesAdapter) o0).p(o1, o2);
                    o0 = ((api.t1.DnsSettingsStorageImpl) self).b(o0);
                    return o0;
            }
        }
    }

    /** J0()Ljava/lang/Boolean; */
    public static Object getPostQuantumCryptographyEnabled(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.PostQuantumCryptographyEnabled;
        o2 = ((api.t1.DnsSettingsStorageImpl) self).postQuantumCryptographyEnabled;
        o0 = ((api.r3.PreferencesAdapter) o0).a(o1, o2);
        return o0;
    }

    /** R()Ljava/lang/Boolean; */
    public static Object getDnsModuleEnabled(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.DnsEnabled;
        o2 = ((api.t1.DnsSettingsStorageImpl) self).dnsModuleEnabled;
        o0 = ((api.r3.PreferencesAdapter) o0).a(o1, o2);
        return o0;
    }

    /** b(Ljava/lang/Integer;)Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public static Object b(Object self, Object blockingType) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (blockingType == null) { block = 2; continue; }
                case 1:
                    try {
                        iA1 = ((api.java.lang.Number) blockingType).intValue();
                        o0 = api.com.adguard.dnslibs.proxy.DnsProxySettings$BlockingMode.fromCode(iA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return o0;
            }
        }
    }

    /** l0()Ljava/lang/Boolean; */
    public static Object getDnsFilteringEnabled(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.DnsFilteringEnabled;
        o2 = ((api.t1.DnsSettingsStorageImpl) self).dnsFilteringEnabled;
        o0 = ((api.r3.PreferencesAdapter) o0).a(o1, o2);
        return o0;
    }

    /** m0()Ljava/lang/Long; */
    public static Object getRequestTimeout(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.DnsRequestTimeout;
        o2 = ((api.t1.DnsSettingsStorageImpl) self).requestTimeout;
        o0 = ((api.r3.PreferencesAdapter) o0).e(o1, o2);
        return o0;
    }

    /** n0()Ljava/lang/String; */
    public static Object getCustomBlockingIpv6(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.DnsCustomBlockingIpv6;
        o2 = ((api.t1.DnsSettingsStorageImpl) self).customBlockingIpv6;
        o0 = ((api.r3.PreferencesAdapter) o0).c(o1, o2);
        return o0;
    }

    /** o0()Ljava/lang/Boolean; */
    public static Object getEnableFallbackForNonFallbackDomains(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.EnableFallbackForNonFallbackDomains;
        o2 = ((api.t1.DnsSettingsStorageImpl) self).enableFallbackForNonFallbackDomains;
        o0 = ((api.r3.PreferencesAdapter) o0).a(o1, o2);
        return o0;
    }

    /** p0()Ljava/util/List; */
    public static Object getBootstrapUpstreams(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.DnsBootstrapUpstreams;
        o2 = ((api.t1.DnsSettingsStorageImpl) self).bootstrapUpstreams;
        o3 = api.t1.DnsSettingsStorageImpl$b.$allocate();
        ((api.t1.DnsSettingsStorageImpl$b) o3).$init(self);
        o0 = ((api.r3.PreferencesAdapter) o0).o(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** q0()Ljava/util/List; */
    public static Object getFallbackDomains(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.DnsFallbackDomains;
        o2 = ((api.t1.DnsSettingsStorageImpl) self).fallbackDomains;
        o3 = api.t1.DnsSettingsStorageImpl$c.$allocate();
        ((api.t1.DnsSettingsStorageImpl$c) o3).$init(self);
        o0 = ((api.r3.PreferencesAdapter) o0).o(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** r0()Ljava/lang/Boolean; */
    public static Object getUseSystemDnsResolverForAutomaticDns(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.DnsUseSystemDnsResolverForAutomaticDns;
        o2 = ((api.t1.DnsSettingsStorageImpl) self).useSystemDnsResolverForAutomaticDns;
        o0 = ((api.r3.PreferencesAdapter) o0).a(o1, o2);
        return o0;
    }

    /** s0()Ljava/lang/Boolean; */
    public static Object getTryHttp3ForDoH(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.TryHttp3ForDoH;
        o2 = ((api.t1.DnsSettingsStorageImpl) self).tryHttp3ForDoH;
        o0 = ((api.r3.PreferencesAdapter) o0).a(o1, o2);
        return o0;
    }

    /** t0()Ljava/lang/String; */
    public static Object getCustomBlockingIpv4(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.DnsCustomBlockingIpv4;
        o2 = ((api.t1.DnsSettingsStorageImpl) self).customBlockingIpv4;
        o0 = ((api.r3.PreferencesAdapter) o0).c(o1, o2);
        return o0;
    }

    /** u0()Ljava/lang/Boolean; */
    public static Object getBlockEch(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.DnsBlockEch;
        o2 = ((api.t1.DnsSettingsStorageImpl) self).blockEch;
        o0 = ((api.r3.PreferencesAdapter) o0).a(o1, o2);
        return o0;
    }

    /** v0()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType; */
    public static Object getBootstrapUpstreamsType(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.DnsBootstrapUpstreamsType;
        o2 = api.com.adguard.android.storage.DnsBootstrapUpstreamsType.Companion;
        o0 = ((api.r3.PreferencesAdapter) o0).j(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.DnsBootstrapUpstreamsType.class);
        return o0;
    }

    /** w0()Ljava/util/List; */
    public static Object getFallbackUpstreams(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.DnsFallbackUpstreams;
        o2 = ((api.t1.DnsSettingsStorageImpl) self).fallbackUpstreams;
        o3 = api.t1.DnsSettingsStorageImpl$d.$allocate();
        ((api.t1.DnsSettingsStorageImpl$d) o3).$init(self);
        o0 = ((api.r3.PreferencesAdapter) o0).o(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** x0()Ljava/lang/Long; */
    public static Object getBlockedResponseTtlSecs(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.DnsBlockedResponseTtlSecs;
        o2 = ((api.t1.DnsSettingsStorageImpl) self).blockedResponseTtlSecs;
        o0 = ((api.r3.PreferencesAdapter) o0).e(o1, o2);
        return o0;
    }

    /** y0()Ljava/lang/Boolean; */
    public static Object getEnableServfailOnUpstreamsFailure(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.EnableServfailOnUpstreamsFailure;
        o2 = ((api.t1.DnsSettingsStorageImpl) self).enableServfailOnUpstreamsFailure;
        o0 = ((api.r3.PreferencesAdapter) o0).a(o1, o2);
        return o0;
    }

    /** z0()Lcom/adguard/android/storage/FilterSecureDnsType; */
    public static Object getFilterSecureDnsType(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.t1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.o1.StorageKey.FilterSecureDnsType;
        o2 = api.com.adguard.android.storage.FilterSecureDnsType.Companion;
        o0 = ((api.r3.PreferencesAdapter) o0).j(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.FilterSecureDnsType.class);
        return o0;
    }
}
