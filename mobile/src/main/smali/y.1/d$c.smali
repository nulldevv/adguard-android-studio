.class public final Ly/d$c;
.super Ljava/lang/Object;
.source "DnsFilteringManagerImpl.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ly/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010!\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\t\n\u0002\u0010$\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u00c2\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R#\u0010\n\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0008\u0010\tR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\r\u001a\u0004\u0008\u0012\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\r\u001a\u0004\u0008\u0015\u0010\u000fR\u0017\u0010\u0019\u001a\u00020\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\r\u001a\u0004\u0008\u0018\u0010\u000fR\u0017\u0010\u001f\u001a\u00020\u001a8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001eR\u0017\u0010\"\u001a\u00020\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u0008 \u0010\r\u001a\u0004\u0008!\u0010\u000fR\u001d\u0010)\u001a\u0008\u0012\u0004\u0012\u00020$0#8\u0006\u00a2\u0006\u000c\n\u0004\u0008%\u0010&\u001a\u0004\u0008\'\u0010(R\u0017\u0010/\u001a\u00020*8\u0006\u00a2\u0006\u000c\n\u0004\u0008+\u0010,\u001a\u0004\u0008-\u0010.R\u0017\u00104\u001a\u0002008\u0006\u00a2\u0006\u000c\n\u0004\u00081\u00102\u001a\u0004\u0008\u0017\u00103R\u0017\u00106\u001a\u0008\u0012\u0004\u0012\u00020$0#8F\u00a2\u0006\u0006\u001a\u0004\u00085\u0010(R\u0017\u00107\u001a\u0008\u0012\u0004\u0012\u00020$0#8F\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010(R5\u0010:\u001a&\u0012\u000c\u0012\n \u0005*\u0004\u0018\u00010$0$ \u0005*\u0012\u0012\u000c\u0012\n \u0005*\u0004\u0018\u00010$0$\u0018\u00010#088F\u00a2\u0006\u0006\u001a\u0004\u00089\u0010(R\u0011\u0010;\u001a\u00020\u000b8F\u00a2\u0006\u0006\u001a\u0004\u0008%\u0010\u000fR\u0019\u0010?\u001a\n \u0005*\u0004\u0018\u00010<0<8F\u00a2\u0006\u0006\u001a\u0004\u0008=\u0010>R\u0011\u0010B\u001a\u00020@8F\u00a2\u0006\u0006\u001a\u0004\u0008\u000c\u0010AR\u0019\u0010D\u001a\n \u0005*\u0004\u0018\u00010$0$8F\u00a2\u0006\u0006\u001a\u0004\u0008\u001b\u0010CR\u0019\u0010E\u001a\n \u0005*\u0004\u0018\u00010$0$8F\u00a2\u0006\u0006\u001a\u0004\u0008 \u0010CR\u0011\u0010F\u001a\u00020@8F\u00a2\u0006\u0006\u001a\u0004\u00081\u0010AR\u0011\u0010G\u001a\u00020\u000b8F\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u000fR\u0017\u0010H\u001a\u0008\u0012\u0004\u0012\u00020$0#8F\u00a2\u0006\u0006\u001a\u0004\u0008\u0006\u0010(R\u0017\u0010I\u001a\u0008\u0012\u0004\u0012\u00020$0#8F\u00a2\u0006\u0006\u001a\u0004\u0008+\u0010(R\u001d\u0010O\u001a\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020L0J8F\u00a2\u0006\u0006\u001a\u0004\u0008M\u0010N\u00a8\u0006P"
    }
    d2 = {
        "Ly/d$c;",
        "",
        "<init>",
        "()V",
        "Lcom/adguard/dnslibs/proxy/DnsProxySettings;",
        "kotlin.jvm.PlatformType",
        "b",
        "Le7/g;",
        "l",
        "()Lcom/adguard/dnslibs/proxy/DnsProxySettings;",
        "DNS_LIBS",
        "",
        "c",
        "Z",
        "w",
        "()Z",
        "TRY_HTTP3_FOR_DOH",
        "d",
        "o",
        "ENABLE_SERVFAIL_ON_UPSTREAMS_FAILURE",
        "e",
        "m",
        "ENABLE_FALLBACK_FOR_NON_FALLBACK_DOMAINS",
        "f",
        "n",
        "ENABLE_PARALLEL_UPSTREAM_QUERIES",
        "Lcom/adguard/android/storage/FilterSecureDnsType;",
        "g",
        "Lcom/adguard/android/storage/FilterSecureDnsType;",
        "s",
        "()Lcom/adguard/android/storage/FilterSecureDnsType;",
        "FILTER_SECURE_DNS_TYPE",
        "h",
        "u",
        "POST_QUANTUM_CRYPTOGRAPHY_ENABLED",
        "",
        "",
        "i",
        "Ljava/util/List;",
        "t",
        "()Ljava/util/List;",
        "OUTBOUND_PROXY_UPSTREAMS",
        "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;",
        "j",
        "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;",
        "r",
        "()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;",
        "FALLBACK_UPSTREAMS_TYPE",
        "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;",
        "k",
        "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;",
        "()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;",
        "BOOTSTRAP_UPSTREAMS_TYPE",
        "q",
        "FALLBACK_UPSTREAMS",
        "BOOTSTRAP_UPSTREAMS",
        "",
        "p",
        "FALLBACK_DOMAINS",
        "DETECT_SEARCH_DOMAINS",
        "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
        "a",
        "()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
        "AD_BLOCK_RULES_BLOCKING_MODE",
        "",
        "()J",
        "BLOCKED_RESPONSE_TTL_SECS",
        "()Ljava/lang/String;",
        "CUSTOM_BLOCKING_IPV4",
        "CUSTOM_BLOCKING_IPV6",
        "DNS_CACHE_SIZE",
        "BLOCK_ECH",
        "ALL_USER_RULES",
        "DISABLED_USER_RULES",
        "",
        "",
        "LI3/c;",
        "v",
        "()Ljava/util/Map;",
        "PREFERRED_SERVERS_BY_USER",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final a:Ly/d$c;

.field public static final b:Le7/g;

.field public static final c:Z

.field public static final d:Z

.field public static final e:Z

.field public static final f:Z

.field public static final g:Lcom/adguard/android/storage/FilterSecureDnsType;

.field public static final h:Z

.field public static final i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final j:Lcom/adguard/android/storage/DnsFallbackUpstreamsType;

.field public static final k:Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Ly/d$c;

    .line 2
    .line 3
    invoke-direct {v0}, Ly/d$c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ly/d$c;->a:Ly/d$c;

    .line 7
    .line 8
    sget-object v1, Ly/d$c$a;->e:Ly/d$c$a;

    .line 9
    .line 10
    invoke-static {v1}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sput-object v1, Ly/d$c;->b:Le7/g;

    .line 15
    .line 16
    invoke-virtual {v0}, Ly/d$c;->l()Lcom/adguard/dnslibs/proxy/DnsProxySettings;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->isEnableHttp3()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    sput-boolean v1, Ly/d$c;->c:Z

    .line 25
    .line 26
    invoke-virtual {v0}, Ly/d$c;->l()Lcom/adguard/dnslibs/proxy/DnsProxySettings;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->isEnableServfailOnUpstreamsFailure()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    sput-boolean v1, Ly/d$c;->d:Z

    .line 35
    .line 36
    invoke-virtual {v0}, Ly/d$c;->l()Lcom/adguard/dnslibs/proxy/DnsProxySettings;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->isEnableFallbackOnUpstreamsFailure()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    sput-boolean v1, Ly/d$c;->e:Z

    .line 45
    .line 46
    invoke-virtual {v0}, Ly/d$c;->l()Lcom/adguard/dnslibs/proxy/DnsProxySettings;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v1}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->isEnableParallelUpstreamQueries()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    sput-boolean v1, Ly/d$c;->f:Z

    .line 55
    .line 56
    sget-object v1, Lcom/adguard/android/storage/FilterSecureDnsType;->FilterOnTheFly:Lcom/adguard/android/storage/FilterSecureDnsType;

    .line 57
    .line 58
    sput-object v1, Ly/d$c;->g:Lcom/adguard/android/storage/FilterSecureDnsType;

    .line 59
    .line 60
    invoke-virtual {v0}, Ly/d$c;->l()Lcom/adguard/dnslibs/proxy/DnsProxySettings;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->isEnablePostQuantumCryptography()Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    sput-boolean v0, Ly/d$c;->h:Z

    .line 69
    .line 70
    const-string v0, "[2a10:50c0::1:ff]"

    .line 71
    .line 72
    const-string v1, "[2a10:50c0::2:ff]"

    .line 73
    .line 74
    const-string v2, "94.140.14.140"

    .line 75
    .line 76
    const-string v3, "94.140.14.141"

    .line 77
    .line 78
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-static {v0}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    sput-object v0, Ly/d$c;->i:Ljava/util/List;

    .line 87
    .line 88
    sget-object v0, Lcom/adguard/android/storage/DnsFallbackUpstreamsType;->Automatic:Lcom/adguard/android/storage/DnsFallbackUpstreamsType;

    .line 89
    .line 90
    sput-object v0, Ly/d$c;->j:Lcom/adguard/android/storage/DnsFallbackUpstreamsType;

    .line 91
    .line 92
    sget-object v0, Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;->Automatic:Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;

    .line 93
    .line 94
    sput-object v0, Ly/d$c;->k:Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;

    .line 95
    .line 96
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ly/d$c;->l()Lcom/adguard/dnslibs/proxy/DnsProxySettings;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->getAdblockRulesBlockingMode()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final b()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final c()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Ly/d$c;->l()Lcom/adguard/dnslibs/proxy/DnsProxySettings;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->getBlockedResponseTtlSecs()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public final d()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Ly/d$c;->l()Lcom/adguard/dnslibs/proxy/DnsProxySettings;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->isBlockEch()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final e()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final f()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;
    .locals 1

    .line 1
    sget-object v0, Ly/d$c;->k:Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ly/d$c;->l()Lcom/adguard/dnslibs/proxy/DnsProxySettings;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->getCustomBlockingIpv4()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ly/d$c;->l()Lcom/adguard/dnslibs/proxy/DnsProxySettings;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->getCustomBlockingIpv6()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final i()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Ly/d$c;->l()Lcom/adguard/dnslibs/proxy/DnsProxySettings;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->isDetectSearchDomains()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final j()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final k()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Ly/d$c;->l()Lcom/adguard/dnslibs/proxy/DnsProxySettings;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->getDnsCacheSize()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public final l()Lcom/adguard/dnslibs/proxy/DnsProxySettings;
    .locals 1

    .line 1
    sget-object v0, Ly/d$c;->b:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/adguard/dnslibs/proxy/DnsProxySettings;

    .line 8
    .line 9
    return-object v0
.end method

.method public final m()Z
    .locals 1

    .line 1
    sget-boolean v0, Ly/d$c;->e:Z

    .line 2
    .line 3
    return v0
.end method

.method public final n()Z
    .locals 1

    .line 1
    sget-boolean v0, Ly/d$c;->f:Z

    .line 2
    .line 3
    return v0
.end method

.method public final o()Z
    .locals 1

    .line 1
    sget-boolean v0, Ly/d$c;->d:Z

    .line 2
    .line 3
    return v0
.end method

.method public final p()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ly/d$c;->l()Lcom/adguard/dnslibs/proxy/DnsProxySettings;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/adguard/dnslibs/proxy/DnsProxySettings;->getFallbackDomains()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final q()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final r()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;
    .locals 1

    .line 1
    sget-object v0, Ly/d$c;->j:Lcom/adguard/android/storage/DnsFallbackUpstreamsType;

    .line 2
    .line 3
    return-object v0
.end method

.method public final s()Lcom/adguard/android/storage/FilterSecureDnsType;
    .locals 1

    .line 1
    sget-object v0, Ly/d$c;->g:Lcom/adguard/android/storage/FilterSecureDnsType;

    .line 2
    .line 3
    return-object v0
.end method

.method public final t()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Ly/d$c;->i:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final u()Z
    .locals 1

    .line 1
    sget-boolean v0, Ly/d$c;->h:Z

    .line 2
    .line 3
    return v0
.end method

.method public final v()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "LI3/c;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lf7/L;->h()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final w()Z
    .locals 1

    .line 1
    sget-boolean v0, Ly/d$c;->c:Z

    .line 2
    .line 3
    return v0
.end method
