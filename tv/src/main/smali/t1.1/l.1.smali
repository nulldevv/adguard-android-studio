.class public interface abstract Lt1/l;
.super Ljava/lang/Object;
.source "DnsSettingsStorage.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\t\n\u0002\u0008(\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008f\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0003\u0010\u0004\"\u0004\u0008\u0005\u0010\u0006R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0008\u0010\u0004\"\u0004\u0008\t\u0010\u0006R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u000b8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000c\u0010\r\"\u0004\u0008\u000e\u0010\u000fR$\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0013\u0010\u0014\"\u0004\u0008\u0015\u0010\u0016R\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u00188&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0019\u0010\u001a\"\u0004\u0008\u001b\u0010\u001cR$\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001e\u0010\u0014\"\u0004\u0008\u001f\u0010\u0016R$\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008!\u0010\u0014\"\u0004\u0008\"\u0010\u0016R\u001e\u0010&\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008$\u0010\u0004\"\u0004\u0008%\u0010\u0006R\u001e\u0010)\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\'\u0010\u0004\"\u0004\u0008(\u0010\u0006R\u001e\u0010/\u001a\u0004\u0018\u00010*8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008+\u0010,\"\u0004\u0008-\u0010.R\u001e\u00102\u001a\u0004\u0018\u00010*8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00080\u0010,\"\u0004\u00081\u0010.R\u001e\u00108\u001a\u0004\u0018\u0001038&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00084\u00105\"\u0004\u00086\u00107R\u001e\u0010;\u001a\u0004\u0018\u0001038&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00089\u00105\"\u0004\u0008:\u00107R\u001e\u0010@\u001a\u0004\u0018\u00010\u00128&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008<\u0010=\"\u0004\u0008>\u0010?R\u001e\u0010C\u001a\u0004\u0018\u00010\u00128&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008A\u0010=\"\u0004\u0008B\u0010?R\u001e\u0010F\u001a\u0004\u0018\u0001038&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008D\u00105\"\u0004\u0008E\u00107R\u001e\u0010I\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008G\u0010\u0004\"\u0004\u0008H\u0010\u0006R\u001e\u0010L\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008J\u0010\u0004\"\u0004\u0008K\u0010\u0006R\u001e\u0010O\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008M\u0010\u0004\"\u0004\u0008N\u0010\u0006R\u001e\u0010R\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008P\u0010\u0004\"\u0004\u0008Q\u0010\u0006R\u001e\u0010U\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008S\u0010\u0004\"\u0004\u0008T\u0010\u0006R$\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008V\u0010\u0014\"\u0004\u0008W\u0010\u0016R\u001e\u0010[\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008Y\u0010\u0004\"\u0004\u0008Z\u0010\u0006R\u001e\u0010a\u001a\u0004\u0018\u00010\\8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008]\u0010^\"\u0004\u0008_\u0010`R\u001e\u0010d\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008b\u0010\u0004\"\u0004\u0008c\u0010\u0006\u00a8\u0006e"
    }
    d2 = {
        "Lt1/l;",
        "",
        "",
        "R",
        "()Ljava/lang/Boolean;",
        "B0",
        "(Ljava/lang/Boolean;)V",
        "dnsModuleEnabled",
        "l0",
        "setDnsFilteringEnabled",
        "dnsFilteringEnabled",
        "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;",
        "D0",
        "()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;",
        "setFallbackUpstreamsType",
        "(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V",
        "fallbackUpstreamsType",
        "",
        "",
        "w0",
        "()Ljava/util/List;",
        "setFallbackUpstreams",
        "(Ljava/util/List;)V",
        "fallbackUpstreams",
        "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;",
        "v0",
        "()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;",
        "setBootstrapUpstreamsType",
        "(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V",
        "bootstrapUpstreamsType",
        "p0",
        "setBootstrapUpstreams",
        "bootstrapUpstreams",
        "q0",
        "setFallbackDomains",
        "fallbackDomains",
        "F0",
        "setDetectSearchDomains",
        "detectSearchDomains",
        "r0",
        "setUseSystemDnsResolverForAutomaticDns",
        "useSystemDnsResolverForAutomaticDns",
        "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
        "A0",
        "()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
        "setAdBlockRulesBlockingMode",
        "(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V",
        "adBlockRulesBlockingMode",
        "I0",
        "setHostsRulesBlockingMode",
        "hostsRulesBlockingMode",
        "",
        "m0",
        "()Ljava/lang/Long;",
        "setRequestTimeout",
        "(Ljava/lang/Long;)V",
        "requestTimeout",
        "x0",
        "setBlockedResponseTtlSecs",
        "blockedResponseTtlSecs",
        "t0",
        "()Ljava/lang/String;",
        "setCustomBlockingIpv4",
        "(Ljava/lang/String;)V",
        "customBlockingIpv4",
        "n0",
        "setCustomBlockingIpv6",
        "customBlockingIpv6",
        "C0",
        "setDnsCacheSize",
        "dnsCacheSize",
        "s0",
        "setTryHttp3ForDoH",
        "tryHttp3ForDoH",
        "o0",
        "setEnableFallbackForNonFallbackDomains",
        "enableFallbackForNonFallbackDomains",
        "y0",
        "setEnableServfailOnUpstreamsFailure",
        "enableServfailOnUpstreamsFailure",
        "H0",
        "setEnableUpstreamsValidation",
        "enableUpstreamsValidation",
        "u0",
        "setBlockEch",
        "blockEch",
        "E0",
        "setOutboundProxyUpstreams",
        "outboundProxyUpstreams",
        "G0",
        "setFilterSecureDnsEnabled",
        "filterSecureDnsEnabled",
        "Lcom/adguard/android/storage/FilterSecureDnsType;",
        "z0",
        "()Lcom/adguard/android/storage/FilterSecureDnsType;",
        "setFilterSecureDnsType",
        "(Lcom/adguard/android/storage/FilterSecureDnsType;)V",
        "filterSecureDnsType",
        "J0",
        "setPostQuantumCryptographyEnabled",
        "postQuantumCryptographyEnabled",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# virtual methods
.method public abstract A0()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
.end method

.method public abstract B0(Ljava/lang/Boolean;)V
.end method

.method public abstract C0()Ljava/lang/Long;
.end method

.method public abstract D0()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;
.end method

.method public abstract E0()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract F0()Ljava/lang/Boolean;
.end method

.method public abstract G0()Ljava/lang/Boolean;
.end method

.method public abstract H0()Ljava/lang/Boolean;
.end method

.method public abstract I0()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
.end method

.method public abstract J0()Ljava/lang/Boolean;
.end method

.method public abstract R()Ljava/lang/Boolean;
.end method

.method public abstract l0()Ljava/lang/Boolean;
.end method

.method public abstract m0()Ljava/lang/Long;
.end method

.method public abstract n0()Ljava/lang/String;
.end method

.method public abstract o0()Ljava/lang/Boolean;
.end method

.method public abstract p0()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract q0()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract r0()Ljava/lang/Boolean;
.end method

.method public abstract s0()Ljava/lang/Boolean;
.end method

.method public abstract t0()Ljava/lang/String;
.end method

.method public abstract u0()Ljava/lang/Boolean;
.end method

.method public abstract v0()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;
.end method

.method public abstract w0()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract x0()Ljava/lang/Long;
.end method

.method public abstract y0()Ljava/lang/Boolean;
.end method

.method public abstract z0()Lcom/adguard/android/storage/FilterSecureDnsType;
.end method
