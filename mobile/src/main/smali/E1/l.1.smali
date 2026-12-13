.class public interface abstract LE1/l;
.super Ljava/lang/Object;
.source "DnsSettingsStorage.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\t\n\u0002\u0008(\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008f\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0003\u0010\u0004\"\u0004\u0008\u0005\u0010\u0006R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0008\u0010\u0004\"\u0004\u0008\t\u0010\u0006R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u000b8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000c\u0010\r\"\u0004\u0008\u000e\u0010\u000fR$\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0013\u0010\u0014\"\u0004\u0008\u0015\u0010\u0016R\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u00188&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0019\u0010\u001a\"\u0004\u0008\u001b\u0010\u001cR$\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001e\u0010\u0014\"\u0004\u0008\u001f\u0010\u0016R$\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008!\u0010\u0014\"\u0004\u0008\"\u0010\u0016R\u001e\u0010&\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008$\u0010\u0004\"\u0004\u0008%\u0010\u0006R\u001e\u0010)\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\'\u0010\u0004\"\u0004\u0008(\u0010\u0006R\u001e\u0010/\u001a\u0004\u0018\u00010*8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008+\u0010,\"\u0004\u0008-\u0010.R\u001e\u00102\u001a\u0004\u0018\u00010*8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00080\u0010,\"\u0004\u00081\u0010.R\u001e\u00108\u001a\u0004\u0018\u0001038&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00084\u00105\"\u0004\u00086\u00107R\u001e\u0010;\u001a\u0004\u0018\u0001038&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00089\u00105\"\u0004\u0008:\u00107R\u001e\u0010@\u001a\u0004\u0018\u00010\u00128&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008<\u0010=\"\u0004\u0008>\u0010?R\u001e\u0010C\u001a\u0004\u0018\u00010\u00128&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008A\u0010=\"\u0004\u0008B\u0010?R\u001e\u0010F\u001a\u0004\u0018\u0001038&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008D\u00105\"\u0004\u0008E\u00107R\u001e\u0010I\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008G\u0010\u0004\"\u0004\u0008H\u0010\u0006R\u001e\u0010L\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008J\u0010\u0004\"\u0004\u0008K\u0010\u0006R\u001e\u0010O\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008M\u0010\u0004\"\u0004\u0008N\u0010\u0006R\u001e\u0010R\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008P\u0010\u0004\"\u0004\u0008Q\u0010\u0006R\u001e\u0010U\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008S\u0010\u0004\"\u0004\u0008T\u0010\u0006R$\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008V\u0010\u0014\"\u0004\u0008W\u0010\u0016R\u001e\u0010[\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008Y\u0010\u0004\"\u0004\u0008Z\u0010\u0006R\u001e\u0010a\u001a\u0004\u0018\u00010\\8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008]\u0010^\"\u0004\u0008_\u0010`R\u001e\u0010d\u001a\u0004\u0018\u00010\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008b\u0010\u0004\"\u0004\u0008c\u0010\u0006\u00a8\u0006e"
    }
    d2 = {
        "LE1/l;",
        "",
        "",
        "d2",
        "()Ljava/lang/Boolean;",
        "T3",
        "(Ljava/lang/Boolean;)V",
        "dnsModuleEnabled",
        "i3",
        "J3",
        "dnsFilteringEnabled",
        "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;",
        "X1",
        "()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;",
        "F3",
        "(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V",
        "fallbackUpstreamsType",
        "",
        "",
        "J0",
        "()Ljava/util/List;",
        "W3",
        "(Ljava/util/List;)V",
        "fallbackUpstreams",
        "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;",
        "A0",
        "()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;",
        "i1",
        "(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V",
        "bootstrapUpstreamsType",
        "L",
        "N3",
        "bootstrapUpstreams",
        "P",
        "W0",
        "fallbackDomains",
        "x2",
        "M3",
        "detectSearchDomains",
        "R",
        "L3",
        "useSystemDnsResolverForAutomaticDns",
        "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
        "J1",
        "()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
        "e1",
        "(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V",
        "adBlockRulesBlockingMode",
        "m3",
        "n0",
        "hostsRulesBlockingMode",
        "",
        "t",
        "()Ljava/lang/Long;",
        "Q3",
        "(Ljava/lang/Long;)V",
        "requestTimeout",
        "f1",
        "S3",
        "blockedResponseTtlSecs",
        "W",
        "()Ljava/lang/String;",
        "H3",
        "(Ljava/lang/String;)V",
        "customBlockingIpv4",
        "B",
        "X3",
        "customBlockingIpv6",
        "W1",
        "I3",
        "dnsCacheSize",
        "U",
        "R3",
        "tryHttp3ForDoH",
        "G",
        "K3",
        "enableFallbackForNonFallbackDomains",
        "r1",
        "U3",
        "enableServfailOnUpstreamsFailure",
        "M2",
        "G3",
        "enableUpstreamsValidation",
        "r0",
        "V3",
        "blockEch",
        "i2",
        "U2",
        "outboundProxyUpstreams",
        "L2",
        "O3",
        "filterSecureDnsEnabled",
        "Lcom/adguard/android/storage/FilterSecureDnsType;",
        "B1",
        "()Lcom/adguard/android/storage/FilterSecureDnsType;",
        "v",
        "(Lcom/adguard/android/storage/FilterSecureDnsType;)V",
        "filterSecureDnsType",
        "E3",
        "P3",
        "postQuantumCryptographyEnabled",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# virtual methods
.method public abstract A0()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;
.end method

.method public abstract B()Ljava/lang/String;
.end method

.method public abstract B1()Lcom/adguard/android/storage/FilterSecureDnsType;
.end method

.method public abstract E3()Ljava/lang/Boolean;
.end method

.method public abstract F3(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V
.end method

.method public abstract G()Ljava/lang/Boolean;
.end method

.method public abstract G3(Ljava/lang/Boolean;)V
.end method

.method public abstract H3(Ljava/lang/String;)V
.end method

.method public abstract I3(Ljava/lang/Long;)V
.end method

.method public abstract J0()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract J1()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
.end method

.method public abstract J3(Ljava/lang/Boolean;)V
.end method

.method public abstract K3(Ljava/lang/Boolean;)V
.end method

.method public abstract L()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract L2()Ljava/lang/Boolean;
.end method

.method public abstract L3(Ljava/lang/Boolean;)V
.end method

.method public abstract M2()Ljava/lang/Boolean;
.end method

.method public abstract M3(Ljava/lang/Boolean;)V
.end method

.method public abstract N3(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract O3(Ljava/lang/Boolean;)V
.end method

.method public abstract P()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract P3(Ljava/lang/Boolean;)V
.end method

.method public abstract Q3(Ljava/lang/Long;)V
.end method

.method public abstract R()Ljava/lang/Boolean;
.end method

.method public abstract R3(Ljava/lang/Boolean;)V
.end method

.method public abstract S3(Ljava/lang/Long;)V
.end method

.method public abstract T3(Ljava/lang/Boolean;)V
.end method

.method public abstract U()Ljava/lang/Boolean;
.end method

.method public abstract U2(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract U3(Ljava/lang/Boolean;)V
.end method

.method public abstract V3(Ljava/lang/Boolean;)V
.end method

.method public abstract W()Ljava/lang/String;
.end method

.method public abstract W0(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract W1()Ljava/lang/Long;
.end method

.method public abstract W3(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract X1()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;
.end method

.method public abstract X3(Ljava/lang/String;)V
.end method

.method public abstract d2()Ljava/lang/Boolean;
.end method

.method public abstract e1(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V
.end method

.method public abstract f1()Ljava/lang/Long;
.end method

.method public abstract i1(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V
.end method

.method public abstract i2()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract i3()Ljava/lang/Boolean;
.end method

.method public abstract m3()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
.end method

.method public abstract n0(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V
.end method

.method public abstract r0()Ljava/lang/Boolean;
.end method

.method public abstract r1()Ljava/lang/Boolean;
.end method

.method public abstract t()Ljava/lang/Long;
.end method

.method public abstract v(Lcom/adguard/android/storage/FilterSecureDnsType;)V
.end method

.method public abstract x2()Ljava/lang/Boolean;
.end method
