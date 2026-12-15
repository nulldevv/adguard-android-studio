package lowered.E1;

/** DnsSettingsStorageImpl.kt (E1.m) */
public final class DnsSettingsStorageImpl {
    /** LE1/m$a; */
    public static Object y;
    /** LC3/n; */
    public static Object z;
    /** Lo4/b; */
    public Object prefsAdapter;
    /** LX3/c; */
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
        o0 = api.E1.DnsSettingsStorageImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.E1.DnsSettingsStorageImpl$a) o0).$init(o1);
        api.E1.DnsSettingsStorageImpl.y = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.E1.DnsSettingsStorage.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.E1.DnsSettingsStorageImpl.z = o0;
        return;
    }

    /** <init>(Lo4/b;LX3/c;)V */
    public static void initialize(Object self, Object prefsAdapter, Object jsonSerializer) throws Throwable {
        Object o0 = null;
        o0 = "prefsAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(prefsAdapter, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.g(jsonSerializer, o0);
        ((api.java.lang.Object) self).$init();
        ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter = prefsAdapter;
        ((api.E1.DnsSettingsStorageImpl) self).jsonSerializer = jsonSerializer;
        return;
    }

    /** a(LE1/m;)LX3/c; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.E1.DnsSettingsStorageImpl) arg1).jsonSerializer;
        return arg1;
    }

    /** A0()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType; */
    public static Object getBootstrapUpstreamsType(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsBootstrapUpstreamsType;
        o2 = api.com.adguard.android.storage.DnsBootstrapUpstreamsType.Companion;
        o0 = ((api.o4.PreferencesAdapter) o0).p(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.DnsBootstrapUpstreamsType.class);
        return o0;
    }

    /** B()Ljava/lang/String; */
    public static Object getCustomBlockingIpv6(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsCustomBlockingIpv6;
        o2 = ((api.E1.DnsSettingsStorageImpl) self).customBlockingIpv6;
        o0 = ((api.o4.PreferencesAdapter) o0).n(o1, o2);
        return o0;
    }

    /** B1()Lcom/adguard/android/storage/FilterSecureDnsType; */
    public static Object getFilterSecureDnsType(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.FilterSecureDnsType;
        o2 = api.com.adguard.android.storage.FilterSecureDnsType.Companion;
        o0 = ((api.o4.PreferencesAdapter) o0).p(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.FilterSecureDnsType.class);
        return o0;
    }

    /** E3()Ljava/lang/Boolean; */
    public static Object getPostQuantumCryptographyEnabled(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.PostQuantumCryptographyEnabled;
        o2 = ((api.E1.DnsSettingsStorageImpl) self).postQuantumCryptographyEnabled;
        o0 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
        return o0;
    }

    /** F3(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V */
    public static void setFallbackUpstreamsType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsFallbackUpstreamsType;
        ((api.o4.PreferencesAdapter) o0).d(o1, arg1);
        return;
    }

    /** G()Ljava/lang/Boolean; */
    public static Object getEnableFallbackForNonFallbackDomains(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.EnableFallbackForNonFallbackDomains;
        o2 = ((api.E1.DnsSettingsStorageImpl) self).enableFallbackForNonFallbackDomains;
        o0 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
        return o0;
    }

    /** G3(Ljava/lang/Boolean;)V */
    public static void setEnableUpstreamsValidation(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.EnableUpstreamsValidation;
        ((api.o4.PreferencesAdapter) o0).m(o1, arg1);
        return;
    }

    /** H3(Ljava/lang/String;)V */
    public static void setCustomBlockingIpv4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsCustomBlockingIpv4;
        ((api.o4.PreferencesAdapter) o0).j(o1, arg1);
        return;
    }

    /** I3(Ljava/lang/Long;)V */
    public static void setDnsCacheSize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsCacheSize;
        ((api.o4.PreferencesAdapter) o0).b(o1, arg1);
        return;
    }

    /** J0()Ljava/util/List; */
    public static Object getFallbackUpstreams(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsFallbackUpstreams;
        o2 = ((api.E1.DnsSettingsStorageImpl) self).fallbackUpstreams;
        o3 = api.E1.DnsSettingsStorageImpl$f.$allocate();
        ((api.E1.DnsSettingsStorageImpl$f) o3).$init(self);
        o0 = ((api.o4.PreferencesAdapter) o0).c(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** J1()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public static Object getAdBlockRulesBlockingMode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
                    o1 = api.z1.StorageKey.DnsAdBlockingRulesBlockingType;
                    o2 = ((api.E1.DnsSettingsStorageImpl) self).adBlockRulesBlockingMode;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    i2 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings$BlockingMode) o2).getCode();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    block = 3; continue;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    o0 = ((api.o4.PreferencesAdapter) o0).h(o1, o2);
                    o0 = ((api.E1.DnsSettingsStorageImpl) self).b(o0);
                    return o0;
            }
        }
    }

    /** J3(Ljava/lang/Boolean;)V */
    public static void setDnsFilteringEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsFilteringEnabled;
        ((api.o4.PreferencesAdapter) o0).m(o1, arg1);
        return;
    }

    /** K3(Ljava/lang/Boolean;)V */
    public static void setEnableFallbackForNonFallbackDomains(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.EnableFallbackForNonFallbackDomains;
        ((api.o4.PreferencesAdapter) o0).m(o1, arg1);
        return;
    }

    /** L()Ljava/util/List; */
    public static Object getBootstrapUpstreams(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsBootstrapUpstreams;
        o2 = ((api.E1.DnsSettingsStorageImpl) self).bootstrapUpstreams;
        o3 = api.E1.DnsSettingsStorageImpl$b.$allocate();
        ((api.E1.DnsSettingsStorageImpl$b) o3).$init(self);
        o0 = ((api.o4.PreferencesAdapter) o0).c(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** L2()Ljava/lang/Boolean; */
    public static Object getFilterSecureDnsEnabled(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.FilterSecureDnsEnabled;
        o2 = ((api.E1.DnsSettingsStorageImpl) self).filterSecureDnsEnabled;
        o0 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
        return o0;
    }

    /** L3(Ljava/lang/Boolean;)V */
    public static void setUseSystemDnsResolverForAutomaticDns(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsUseSystemDnsResolverForAutomaticDns;
        ((api.o4.PreferencesAdapter) o0).m(o1, arg1);
        return;
    }

    /** M2()Ljava/lang/Boolean; */
    public static Object getEnableUpstreamsValidation(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.EnableUpstreamsValidation;
        o2 = ((api.E1.DnsSettingsStorageImpl) self).enableUpstreamsValidation;
        o0 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
        return o0;
    }

    /** M3(Ljava/lang/Boolean;)V */
    public static void setDetectSearchDomains(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsDetectSearchDomains;
        ((api.o4.PreferencesAdapter) o0).m(o1, arg1);
        return;
    }

    /** N3(Ljava/util/List;)V */
    public static void setBootstrapUpstreams(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsBootstrapUpstreams;
        arg1 = api.x3.CollectionExtensions.b(arg1);
        o2 = api.E1.DnsSettingsStorageImpl$c.$allocate();
        ((api.E1.DnsSettingsStorageImpl$c) o2).$init(self);
        ((api.o4.PreferencesAdapter) o0).i(o1, arg1, o2);
        return;
    }

    /** O3(Ljava/lang/Boolean;)V */
    public static void setFilterSecureDnsEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.FilterSecureDnsEnabled;
        ((api.o4.PreferencesAdapter) o0).m(o1, arg1);
        return;
    }

    /** P()Ljava/util/List; */
    public static Object getFallbackDomains(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsFallbackDomains;
        o2 = ((api.E1.DnsSettingsStorageImpl) self).fallbackDomains;
        o3 = api.E1.DnsSettingsStorageImpl$d.$allocate();
        ((api.E1.DnsSettingsStorageImpl$d) o3).$init(self);
        o0 = ((api.o4.PreferencesAdapter) o0).c(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** P3(Ljava/lang/Boolean;)V */
    public static void setPostQuantumCryptographyEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.PostQuantumCryptographyEnabled;
        ((api.o4.PreferencesAdapter) o0).m(o1, arg1);
        return;
    }

    /** Q3(Ljava/lang/Long;)V */
    public static void setRequestTimeout(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsRequestTimeout;
        ((api.o4.PreferencesAdapter) o0).b(o1, arg1);
        return;
    }

    /** R()Ljava/lang/Boolean; */
    public static Object getUseSystemDnsResolverForAutomaticDns(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsUseSystemDnsResolverForAutomaticDns;
        o2 = ((api.E1.DnsSettingsStorageImpl) self).useSystemDnsResolverForAutomaticDns;
        o0 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
        return o0;
    }

    /** R3(Ljava/lang/Boolean;)V */
    public static void setTryHttp3ForDoH(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.TryHttp3ForDoH;
        ((api.o4.PreferencesAdapter) o0).m(o1, arg1);
        return;
    }

    /** S3(Ljava/lang/Long;)V */
    public static void setBlockedResponseTtlSecs(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsBlockedResponseTtlSecs;
        ((api.o4.PreferencesAdapter) o0).b(o1, arg1);
        return;
    }

    /** T3(Ljava/lang/Boolean;)V */
    public static void setDnsModuleEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsEnabled;
        ((api.o4.PreferencesAdapter) o0).m(o1, arg1);
        return;
    }

    /** U()Ljava/lang/Boolean; */
    public static Object getTryHttp3ForDoH(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.TryHttp3ForDoH;
        o2 = ((api.E1.DnsSettingsStorageImpl) self).tryHttp3ForDoH;
        o0 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
        return o0;
    }

    /** U2(Ljava/util/List;)V */
    public static void setOutboundProxyUpstreams(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsOutboundProxyAutomaticUpstreams;
        o2 = api.E1.DnsSettingsStorageImpl$i.$allocate();
        ((api.E1.DnsSettingsStorageImpl$i) o2).$init(self);
        ((api.o4.PreferencesAdapter) o0).i(o1, arg1, o2);
        return;
    }

    /** U3(Ljava/lang/Boolean;)V */
    public static void setEnableServfailOnUpstreamsFailure(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.EnableServfailOnUpstreamsFailure;
        ((api.o4.PreferencesAdapter) o0).m(o1, arg1);
        return;
    }

    /** V3(Ljava/lang/Boolean;)V */
    public static void setBlockEch(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsBlockEch;
        ((api.o4.PreferencesAdapter) o0).m(o1, arg1);
        return;
    }

    /** W()Ljava/lang/String; */
    public static Object getCustomBlockingIpv4(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsCustomBlockingIpv4;
        o2 = ((api.E1.DnsSettingsStorageImpl) self).customBlockingIpv4;
        o0 = ((api.o4.PreferencesAdapter) o0).n(o1, o2);
        return o0;
    }

    /** W0(Ljava/util/List;)V */
    public static void setFallbackDomains(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsFallbackDomains;
        arg1 = api.x3.CollectionExtensions.b(arg1);
        o2 = api.E1.DnsSettingsStorageImpl$e.$allocate();
        ((api.E1.DnsSettingsStorageImpl$e) o2).$init(self);
        ((api.o4.PreferencesAdapter) o0).i(o1, arg1, o2);
        return;
    }

    /** W1()Ljava/lang/Long; */
    public static Object getDnsCacheSize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsCacheSize;
        o2 = ((api.E1.DnsSettingsStorageImpl) self).dnsCacheSize;
        o0 = ((api.o4.PreferencesAdapter) o0).g(o1, o2);
        return o0;
    }

    /** W3(Ljava/util/List;)V */
    public static void setFallbackUpstreams(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsFallbackUpstreams;
        arg1 = api.x3.CollectionExtensions.b(arg1);
        o2 = api.E1.DnsSettingsStorageImpl$g.$allocate();
        ((api.E1.DnsSettingsStorageImpl$g) o2).$init(self);
        ((api.o4.PreferencesAdapter) o0).i(o1, arg1, o2);
        return;
    }

    /** X1()Lcom/adguard/android/storage/DnsFallbackUpstreamsType; */
    public static Object getFallbackUpstreamsType(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsFallbackUpstreamsType;
        o2 = api.com.adguard.android.storage.DnsFallbackUpstreamsType.Companion;
        o0 = ((api.o4.PreferencesAdapter) o0).p(o1, o2);
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.DnsFallbackUpstreamsType.class);
        return o0;
    }

    /** X3(Ljava/lang/String;)V */
    public static void setCustomBlockingIpv6(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsCustomBlockingIpv6;
        ((api.o4.PreferencesAdapter) o0).j(o1, arg1);
        return;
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

    /** d2()Ljava/lang/Boolean; */
    public static Object getDnsModuleEnabled(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsEnabled;
        o2 = ((api.E1.DnsSettingsStorageImpl) self).dnsModuleEnabled;
        o0 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
        return o0;
    }

    /** e1(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V */
    public static void setAdBlockRulesBlockingMode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
                    o1 = api.z1.StorageKey.DnsAdBlockingRulesBlockingType;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings$BlockingMode) arg1).getCode();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    ((api.o4.PreferencesAdapter) o0).t(o1, arg1);
                    return;
            }
        }
    }

    /** f1()Ljava/lang/Long; */
    public static Object getBlockedResponseTtlSecs(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsBlockedResponseTtlSecs;
        o2 = ((api.E1.DnsSettingsStorageImpl) self).blockedResponseTtlSecs;
        o0 = ((api.o4.PreferencesAdapter) o0).g(o1, o2);
        return o0;
    }

    /** i1(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V */
    public static void setBootstrapUpstreamsType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsBootstrapUpstreamsType;
        ((api.o4.PreferencesAdapter) o0).d(o1, arg1);
        return;
    }

    /** i2()Ljava/util/List; */
    public static Object getOutboundProxyUpstreams(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsOutboundProxyAutomaticUpstreams;
        o2 = ((api.E1.DnsSettingsStorageImpl) self).outboundProxyUpstreams;
        o3 = api.E1.DnsSettingsStorageImpl$h.$allocate();
        ((api.E1.DnsSettingsStorageImpl$h) o3).$init(self);
        o0 = ((api.o4.PreferencesAdapter) o0).c(o1, o2, o3);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** i3()Ljava/lang/Boolean; */
    public static Object getDnsFilteringEnabled(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsFilteringEnabled;
        o2 = ((api.E1.DnsSettingsStorageImpl) self).dnsFilteringEnabled;
        o0 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
        return o0;
    }

    /** m3()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public static Object getHostsRulesBlockingMode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
                    o1 = api.z1.StorageKey.DnsHostsRulesBlockingType;
                    o2 = ((api.E1.DnsSettingsStorageImpl) self).hostsRulesBlockingMode;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    i2 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings$BlockingMode) o2).getCode();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    block = 3; continue;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    o0 = ((api.o4.PreferencesAdapter) o0).h(o1, o2);
                    o0 = ((api.E1.DnsSettingsStorageImpl) self).b(o0);
                    return o0;
            }
        }
    }

    /** n0(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V */
    public static void setHostsRulesBlockingMode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
                    o1 = api.z1.StorageKey.DnsHostsRulesBlockingType;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.adguard.dnslibs.proxy.DnsProxySettings$BlockingMode) arg1).getCode();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    ((api.o4.PreferencesAdapter) o0).t(o1, arg1);
                    return;
            }
        }
    }

    /** r0()Ljava/lang/Boolean; */
    public static Object getBlockEch(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsBlockEch;
        o2 = ((api.E1.DnsSettingsStorageImpl) self).blockEch;
        o0 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
        return o0;
    }

    /** r1()Ljava/lang/Boolean; */
    public static Object getEnableServfailOnUpstreamsFailure(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.EnableServfailOnUpstreamsFailure;
        o2 = ((api.E1.DnsSettingsStorageImpl) self).enableServfailOnUpstreamsFailure;
        o0 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
        return o0;
    }

    /** t()Ljava/lang/Long; */
    public static Object getRequestTimeout(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsRequestTimeout;
        o2 = ((api.E1.DnsSettingsStorageImpl) self).requestTimeout;
        o0 = ((api.o4.PreferencesAdapter) o0).g(o1, o2);
        return o0;
    }

    /** v(Lcom/adguard/android/storage/FilterSecureDnsType;)V */
    public static void setFilterSecureDnsType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.FilterSecureDnsType;
        ((api.o4.PreferencesAdapter) o0).d(o1, arg1);
        return;
    }

    /** x2()Ljava/lang/Boolean; */
    public static Object getDetectSearchDomains(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.E1.DnsSettingsStorageImpl) self).prefsAdapter;
        o1 = api.z1.StorageKey.DnsDetectSearchDomains;
        o2 = ((api.E1.DnsSettingsStorageImpl) self).detectSearchDomains;
        o0 = ((api.o4.PreferencesAdapter) o0).s(o1, o2);
        return o0;
    }
}
