.class public final Lt1/m;
.super Ljava/lang/Object;
.source "DnsSettingsStorageImpl.kt"

# interfaces
.implements Lt1/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lt1/m$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u000c\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0008\"\n\u0002\u0010\t\n\u0002\u0008:\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u0000 \u008e\u00012\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000fR.\u0010\u0018\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\"\u0004\u0008\u0016\u0010\u0017R.\u0010\u001c\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0019\u0010\u0013\u001a\u0004\u0008\u001a\u0010\u0015\"\u0004\u0008\u001b\u0010\u0017R:\u0010%\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008!\u0010\"\"\u0004\u0008#\u0010$R:\u0010)\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008&\u0010 \u001a\u0004\u0008\'\u0010\"\"\u0004\u0008(\u0010$R:\u0010-\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008*\u0010 \u001a\u0004\u0008+\u0010\"\"\u0004\u0008,\u0010$R.\u00101\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008.\u0010\u0013\u001a\u0004\u0008/\u0010\u0015\"\u0004\u00080\u0010\u0017R.\u00105\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u00082\u0010\u0013\u001a\u0004\u00083\u0010\u0015\"\u0004\u00084\u0010\u0017R.\u0010<\u001a\u0004\u0018\u00010\n2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\n8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u00086\u00107\u001a\u0004\u00088\u00109\"\u0004\u0008:\u0010;R.\u0010@\u001a\u0004\u0018\u00010\n2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\n8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008=\u00107\u001a\u0004\u0008>\u00109\"\u0004\u0008?\u0010;R.\u0010H\u001a\u0004\u0018\u00010A2\u0008\u0010\u0011\u001a\u0004\u0018\u00010A8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008B\u0010C\u001a\u0004\u0008D\u0010E\"\u0004\u0008F\u0010GR.\u0010L\u001a\u0004\u0018\u00010A2\u0008\u0010\u0011\u001a\u0004\u0018\u00010A8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008I\u0010C\u001a\u0004\u0008J\u0010E\"\u0004\u0008K\u0010GR.\u0010S\u001a\u0004\u0018\u00010\u001e2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u001e8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008M\u0010N\u001a\u0004\u0008O\u0010P\"\u0004\u0008Q\u0010RR.\u0010W\u001a\u0004\u0018\u00010\u001e2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u001e8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008T\u0010N\u001a\u0004\u0008U\u0010P\"\u0004\u0008V\u0010RR.\u0010[\u001a\u0004\u0018\u00010A2\u0008\u0010\u0011\u001a\u0004\u0018\u00010A8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008X\u0010C\u001a\u0004\u0008Y\u0010E\"\u0004\u0008Z\u0010GR.\u0010_\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\\\u0010\u0013\u001a\u0004\u0008]\u0010\u0015\"\u0004\u0008^\u0010\u0017R:\u0010c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008`\u0010 \u001a\u0004\u0008a\u0010\"\"\u0004\u0008b\u0010$R.\u0010g\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008d\u0010\u0013\u001a\u0004\u0008e\u0010\u0015\"\u0004\u0008f\u0010\u0017R.\u0010k\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008h\u0010\u0013\u001a\u0004\u0008i\u0010\u0015\"\u0004\u0008j\u0010\u0017R.\u0010o\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008l\u0010\u0013\u001a\u0004\u0008m\u0010\u0015\"\u0004\u0008n\u0010\u0017R.\u0010s\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008p\u0010\u0013\u001a\u0004\u0008q\u0010\u0015\"\u0004\u0008r\u0010\u0017R.\u0010w\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008t\u0010\u0013\u001a\u0004\u0008u\u0010\u0015\"\u0004\u0008v\u0010\u0017R.\u0010{\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008x\u0010\u0013\u001a\u0004\u0008y\u0010\u0015\"\u0004\u0008z\u0010\u0017R*\u0010\u0081\u0001\u001a\u0004\u0018\u00010|2\u0008\u0010\u0011\u001a\u0004\u0018\u00010|8V@VX\u0096\u000e\u00a2\u0006\r\u001a\u0004\u0008}\u0010~\"\u0005\u0008\u007f\u0010\u0080\u0001R/\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0082\u00012\t\u0010\u0011\u001a\u0005\u0018\u00010\u0082\u00018V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0083\u0001\u0010\u0084\u0001\"\u0006\u0008\u0085\u0001\u0010\u0086\u0001R/\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u0088\u00012\t\u0010\u0011\u001a\u0005\u0018\u00010\u0088\u00018V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0089\u0001\u0010\u008a\u0001\"\u0006\u0008\u008b\u0001\u0010\u008c\u0001\u00a8\u0006\u008f\u0001"
    }
    d2 = {
        "Lt1/m;",
        "Lt1/l;",
        "Lr3/b;",
        "prefsAdapter",
        "La3/c;",
        "jsonSerializer",
        "<init>",
        "(Lr3/b;La3/c;)V",
        "",
        "blockingType",
        "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
        "b",
        "(Ljava/lang/Integer;)Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
        "a",
        "Lr3/b;",
        "La3/c;",
        "",
        "value",
        "c",
        "Ljava/lang/Boolean;",
        "R",
        "()Ljava/lang/Boolean;",
        "B0",
        "(Ljava/lang/Boolean;)V",
        "dnsModuleEnabled",
        "d",
        "l0",
        "setDnsFilteringEnabled",
        "dnsFilteringEnabled",
        "",
        "",
        "e",
        "Ljava/util/List;",
        "w0",
        "()Ljava/util/List;",
        "setFallbackUpstreams",
        "(Ljava/util/List;)V",
        "fallbackUpstreams",
        "f",
        "p0",
        "setBootstrapUpstreams",
        "bootstrapUpstreams",
        "g",
        "q0",
        "setFallbackDomains",
        "fallbackDomains",
        "h",
        "F0",
        "setDetectSearchDomains",
        "detectSearchDomains",
        "i",
        "r0",
        "setUseSystemDnsResolverForAutomaticDns",
        "useSystemDnsResolverForAutomaticDns",
        "j",
        "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
        "A0",
        "()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
        "setAdBlockRulesBlockingMode",
        "(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V",
        "adBlockRulesBlockingMode",
        "k",
        "I0",
        "setHostsRulesBlockingMode",
        "hostsRulesBlockingMode",
        "",
        "l",
        "Ljava/lang/Long;",
        "m0",
        "()Ljava/lang/Long;",
        "setRequestTimeout",
        "(Ljava/lang/Long;)V",
        "requestTimeout",
        "m",
        "x0",
        "setBlockedResponseTtlSecs",
        "blockedResponseTtlSecs",
        "n",
        "Ljava/lang/String;",
        "t0",
        "()Ljava/lang/String;",
        "setCustomBlockingIpv4",
        "(Ljava/lang/String;)V",
        "customBlockingIpv4",
        "o",
        "n0",
        "setCustomBlockingIpv6",
        "customBlockingIpv6",
        "p",
        "C0",
        "setDnsCacheSize",
        "dnsCacheSize",
        "q",
        "u0",
        "setBlockEch",
        "blockEch",
        "r",
        "E0",
        "setOutboundProxyUpstreams",
        "outboundProxyUpstreams",
        "s",
        "s0",
        "setTryHttp3ForDoH",
        "tryHttp3ForDoH",
        "t",
        "y0",
        "setEnableServfailOnUpstreamsFailure",
        "enableServfailOnUpstreamsFailure",
        "u",
        "o0",
        "setEnableFallbackForNonFallbackDomains",
        "enableFallbackForNonFallbackDomains",
        "v",
        "H0",
        "setEnableUpstreamsValidation",
        "enableUpstreamsValidation",
        "w",
        "G0",
        "setFilterSecureDnsEnabled",
        "filterSecureDnsEnabled",
        "x",
        "J0",
        "setPostQuantumCryptographyEnabled",
        "postQuantumCryptographyEnabled",
        "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;",
        "D0",
        "()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;",
        "setFallbackUpstreamsType",
        "(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V",
        "fallbackUpstreamsType",
        "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;",
        "v0",
        "()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;",
        "setBootstrapUpstreamsType",
        "(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V",
        "bootstrapUpstreamsType",
        "Lcom/adguard/android/storage/FilterSecureDnsType;",
        "z0",
        "()Lcom/adguard/android/storage/FilterSecureDnsType;",
        "setFilterSecureDnsType",
        "(Lcom/adguard/android/storage/FilterSecureDnsType;)V",
        "filterSecureDnsType",
        "y",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final y:Lt1/m$a;

.field public static final z:LF2/n;


# instance fields
.field public final a:Lr3/b;

.field public final b:La3/c;

.field public c:Ljava/lang/Boolean;

.field public d:Ljava/lang/Boolean;

.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public h:Ljava/lang/Boolean;

.field public i:Ljava/lang/Boolean;

.field public j:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

.field public k:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

.field public l:Ljava/lang/Long;

.field public m:Ljava/lang/Long;

.field public n:Ljava/lang/String;

.field public o:Ljava/lang/String;

.field public p:Ljava/lang/Long;

.field public q:Ljava/lang/Boolean;

.field public r:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public s:Ljava/lang/Boolean;

.field public t:Ljava/lang/Boolean;

.field public u:Ljava/lang/Boolean;

.field public v:Ljava/lang/Boolean;

.field public w:Ljava/lang/Boolean;

.field public x:Ljava/lang/Boolean;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lt1/m$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lt1/m$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lt1/m;->y:Lt1/m$a;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, Lt1/l;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lt1/m;->z:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lr3/b;La3/c;)V
    .locals 1

    .line 1
    const-string v0, "prefsAdapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "jsonSerializer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lt1/m;->a:Lr3/b;

    .line 15
    .line 16
    iput-object p2, p0, Lt1/m;->b:La3/c;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic a(Lt1/m;)La3/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lt1/m;->b:La3/c;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public A0()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->DnsAdBlockingRulesBlockingType:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/m;->j:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    invoke-virtual {v2}, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;->getCode()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v2, 0x0

    .line 19
    :goto_0
    invoke-interface {v0, v1, v2}, Lr3/b;->p(Lh3/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0, v0}, Lt1/m;->b(Ljava/lang/Integer;)Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method public B0(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->DnsEnabled:Lo1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lr3/b;->q(Lh3/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public C0()Ljava/lang/Long;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->DnsCacheSize:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/m;->p:Ljava/lang/Long;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->e(Lh3/c;Ljava/lang/Long;)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public D0()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->DnsFallbackUpstreamsType:Lo1/p;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/android/storage/DnsFallbackUpstreamsType;->Companion:Lcom/adguard/android/storage/DnsFallbackUpstreamsType$Companion;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->j(Lh3/c;Lt4/e$a;)Lt4/e;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/adguard/android/storage/DnsFallbackUpstreamsType;

    .line 12
    .line 13
    return-object v0
.end method

.method public E0()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->DnsOutboundProxyAutomaticUpstreams:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/m;->r:Ljava/util/List;

    .line 6
    .line 7
    new-instance v3, Lt1/m$e;

    .line 8
    .line 9
    invoke-direct {v3, p0}, Lt1/m$e;-><init>(Lt1/m;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1, v2, v3}, Lr3/b;->o(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/util/List;

    .line 17
    .line 18
    return-object v0
.end method

.method public F0()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->DnsDetectSearchDomains:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/m;->h:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public G0()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->FilterSecureDnsEnabled:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/m;->w:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public H0()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->EnableUpstreamsValidation:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/m;->v:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public I0()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->DnsHostsRulesBlockingType:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/m;->k:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    invoke-virtual {v2}, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;->getCode()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v2, 0x0

    .line 19
    :goto_0
    invoke-interface {v0, v1, v2}, Lr3/b;->p(Lh3/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0, v0}, Lt1/m;->b(Ljava/lang/Integer;)Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method public J0()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->PostQuantumCryptographyEnabled:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/m;->x:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public R()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->DnsEnabled:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/m;->c:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final b(Ljava/lang/Integer;)Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    invoke-static {p1}, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;->fromCode(I)Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 9
    .line 10
    .line 11
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    :catchall_0
    :cond_0
    return-object v0
.end method

.method public l0()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->DnsFilteringEnabled:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/m;->d:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public m0()Ljava/lang/Long;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->DnsRequestTimeout:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/m;->l:Ljava/lang/Long;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->e(Lh3/c;Ljava/lang/Long;)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public n0()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->DnsCustomBlockingIpv6:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/m;->o:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->c(Lh3/c;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public o0()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->EnableFallbackForNonFallbackDomains:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/m;->u:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public p0()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->DnsBootstrapUpstreams:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/m;->f:Ljava/util/List;

    .line 6
    .line 7
    new-instance v3, Lt1/m$b;

    .line 8
    .line 9
    invoke-direct {v3, p0}, Lt1/m$b;-><init>(Lt1/m;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1, v2, v3}, Lr3/b;->o(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/util/List;

    .line 17
    .line 18
    return-object v0
.end method

.method public q0()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->DnsFallbackDomains:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/m;->g:Ljava/util/List;

    .line 6
    .line 7
    new-instance v3, Lt1/m$c;

    .line 8
    .line 9
    invoke-direct {v3, p0}, Lt1/m$c;-><init>(Lt1/m;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1, v2, v3}, Lr3/b;->o(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/util/List;

    .line 17
    .line 18
    return-object v0
.end method

.method public r0()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->DnsUseSystemDnsResolverForAutomaticDns:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/m;->i:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public s0()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->TryHttp3ForDoH:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/m;->s:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public t0()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->DnsCustomBlockingIpv4:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/m;->n:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->c(Lh3/c;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public u0()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->DnsBlockEch:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/m;->q:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public v0()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->DnsBootstrapUpstreamsType:Lo1/p;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;->Companion:Lcom/adguard/android/storage/DnsBootstrapUpstreamsType$Companion;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->j(Lh3/c;Lt4/e$a;)Lt4/e;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;

    .line 12
    .line 13
    return-object v0
.end method

.method public w0()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->DnsFallbackUpstreams:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/m;->e:Ljava/util/List;

    .line 6
    .line 7
    new-instance v3, Lt1/m$d;

    .line 8
    .line 9
    invoke-direct {v3, p0}, Lt1/m$d;-><init>(Lt1/m;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1, v2, v3}, Lr3/b;->o(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/util/List;

    .line 17
    .line 18
    return-object v0
.end method

.method public x0()Ljava/lang/Long;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->DnsBlockedResponseTtlSecs:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/m;->m:Ljava/lang/Long;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->e(Lh3/c;Ljava/lang/Long;)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public y0()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->EnableServfailOnUpstreamsFailure:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/m;->t:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public z0()Lcom/adguard/android/storage/FilterSecureDnsType;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/m;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->FilterSecureDnsType:Lo1/p;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/android/storage/FilterSecureDnsType;->Companion:Lcom/adguard/android/storage/FilterSecureDnsType$Companion;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->j(Lh3/c;Lt4/e$a;)Lt4/e;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/adguard/android/storage/FilterSecureDnsType;

    .line 12
    .line 13
    return-object v0
.end method
