.class public final Lw/b$d;
.super Ljava/lang/Object;
.source "DnsFilteringManager.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lw/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0008\n\u0002\u00081\u0008\u0086\u0008\u0018\u00002\u00020\u0001B\u00c3\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0004\u0012\u0006\u0010\u0018\u001a\u00020\u0007\u0012\u0006\u0010\u0019\u001a\u00020\u0007\u0012\u0006\u0010\u001a\u001a\u00020\u0004\u0012\u0006\u0010\u001b\u001a\u00020\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u0012\u0006\u0010\u001d\u001a\u00020\u0002\u0012\u0006\u0010\u001e\u001a\u00020\u0002\u0012\u0006\u0010\u001f\u001a\u00020\u0002\u0012\u000c\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000c\u0010!\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000c\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000c\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010$\u001a\u00020\u0002\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010\'\u001a\u00020\u0002\u0012\u0006\u0010(\u001a\u00020\u0002\u00a2\u0006\u0004\u0008)\u0010*J\u0010\u0010+\u001a\u00020\u0007H\u00d6\u0001\u00a2\u0006\u0004\u0008+\u0010,J\u0010\u0010.\u001a\u00020-H\u00d6\u0001\u00a2\u0006\u0004\u0008.\u0010/J\u001a\u00101\u001a\u00020\u00022\u0008\u00100\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u00081\u00102R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u00083\u00104\u001a\u0004\u00085\u00106R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u00085\u00107\u001a\u0004\u00088\u00109R\u001f\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008:\u0010;\u001a\u0004\u0008<\u0010=R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008>\u0010;\u001a\u0004\u0008?\u0010=R\u0017\u0010\n\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008@\u00104\u001a\u0004\u0008A\u00106R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008B\u0010;\u001a\u0004\u0008C\u0010=R\u001d\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008?\u0010;\u001a\u0004\u0008D\u0010=R\u0017\u0010\r\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008E\u00107\u001a\u0004\u0008F\u00109R\u0017\u0010\u000e\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008G\u00107\u001a\u0004\u0008H\u00109R\u001d\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008I\u0010;\u001a\u0004\u0008J\u0010=R\u0017\u0010\u0012\u001a\u00020\u00118\u0006\u00a2\u0006\u000c\n\u0004\u0008K\u0010L\u001a\u0004\u00083\u0010MR\u0017\u0010\u0013\u001a\u00020\u00118\u0006\u00a2\u0006\u000c\n\u0004\u0008N\u0010L\u001a\u0004\u0008O\u0010MR\u0017\u0010\u0014\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008P\u00104\u001a\u0004\u0008K\u00106R\u0017\u0010\u0015\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008Q\u00104\u001a\u0004\u0008@\u00106R\u0017\u0010\u0016\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008R\u00104\u001a\u0004\u0008S\u00106R\u0017\u0010\u0017\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008T\u00107\u001a\u0004\u0008B\u00109R\u0017\u0010\u0018\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008A\u0010U\u001a\u0004\u0008E\u0010,R\u0017\u0010\u0019\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008D\u0010U\u001a\u0004\u0008G\u0010,R\u0017\u0010\u001a\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008C\u00107\u001a\u0004\u0008N\u00109R\u0017\u0010\u001b\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008J\u00104\u001a\u0004\u0008:\u00106R\u0017\u0010\u001c\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008V\u00104\u001a\u0004\u0008W\u00106R\u0017\u0010\u001d\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008X\u00104\u001a\u0004\u0008T\u00106R\u0017\u0010\u001e\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008O\u00104\u001a\u0004\u0008P\u00106R\u0017\u0010\u001f\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008H\u00104\u001a\u0004\u0008Q\u00106R\u001d\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008Y\u0010;\u001a\u0004\u0008Y\u0010=R\u001d\u0010!\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00068\u0006\u00a2\u0006\u000c\n\u0004\u00088\u0010;\u001a\u0004\u0008I\u0010=R\u001d\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008Z\u0010;\u001a\u0004\u0008[\u0010=R\u001d\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008[\u0010;\u001a\u0004\u0008Z\u0010=R\u0017\u0010$\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008W\u00104\u001a\u0004\u0008V\u00106R\u0017\u0010&\u001a\u00020%8\u0006\u00a2\u0006\u000c\n\u0004\u0008<\u0010\\\u001a\u0004\u0008X\u0010]R\u0017\u0010\'\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008F\u00104\u001a\u0004\u0008R\u00106R\u0017\u0010(\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008S\u00104\u001a\u0004\u0008>\u00106\u00a8\u0006^"
    }
    d2 = {
        "Lw/b$d;",
        "",
        "",
        "automaticDns",
        "",
        "requestTimeout",
        "",
        "",
        "upstreams",
        "bootstrapUpstreams",
        "fallbackDisabled",
        "fallbackUpstreams",
        "fallbackDomains",
        "waitTimeForDNS64",
        "maxTriesForDNS64",
        "Lcom/adguard/dnslibs/proxy/FilterParams;",
        "filterParams",
        "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
        "adblockRulesBlockingMode",
        "hostsRulesBlockingMode",
        "detectSearchDomains",
        "blockIPv6",
        "isIPv6Available",
        "blockedResponseTtlSecs",
        "customBlockingIpv4",
        "customBlockingIpv6",
        "dnsCacheSize",
        "blockEch",
        "tryHttp3ForDoH",
        "enableServfailOnUpstreamsFailure",
        "enableFallbackForNonFallbackDomains",
        "enableParallelUpstreamQueries",
        "outboundProxyUpstreams",
        "defaultUpstreams",
        "systemUpstreamsWithoutVpnInterfaces",
        "systemUpstreamsWithVpnInterfaces",
        "filterSecureDnsEnabled",
        "Lcom/adguard/android/storage/FilterSecureDnsType;",
        "filterSecureDnsType",
        "enablePostQuantumCryptography",
        "blockH3Alpn",
        "<init>",
        "(ZJLjava/util/List;Ljava/util/List;ZLjava/util/List;Ljava/util/List;JJLjava/util/List;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;ZZZJLjava/lang/String;Ljava/lang/String;JZZZZZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLcom/adguard/android/storage/FilterSecureDnsType;ZZ)V",
        "toString",
        "()Ljava/lang/String;",
        "",
        "hashCode",
        "()I",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "a",
        "Z",
        "b",
        "()Z",
        "J",
        "z",
        "()J",
        "c",
        "Ljava/util/List;",
        "D",
        "()Ljava/util/List;",
        "d",
        "g",
        "e",
        "q",
        "f",
        "s",
        "r",
        "h",
        "E",
        "i",
        "x",
        "j",
        "t",
        "k",
        "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
        "()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
        "l",
        "w",
        "m",
        "n",
        "o",
        "F",
        "p",
        "Ljava/lang/String;",
        "u",
        "C",
        "v",
        "y",
        "A",
        "B",
        "Lcom/adguard/android/storage/FilterSecureDnsType;",
        "()Lcom/adguard/android/storage/FilterSecureDnsType;",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final A:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final B:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final C:Z

.field public final D:Lcom/adguard/android/storage/FilterSecureDnsType;

.field public final E:Z

.field public final F:Z

.field public final a:Z

.field public final b:J

.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Z

.field public final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final h:J

.field public final i:J

.field public final j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adguard/dnslibs/proxy/FilterParams;",
            ">;"
        }
    .end annotation
.end field

.field public final k:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

.field public final l:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

.field public final m:Z

.field public final n:Z

.field public final o:Z

.field public final p:J

.field public final q:Ljava/lang/String;

.field public final r:Ljava/lang/String;

.field public final s:J

.field public final t:Z

.field public final u:Z

.field public final v:Z

.field public final w:Z

.field public final x:Z

.field public final y:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final z:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ZJLjava/util/List;Ljava/util/List;ZLjava/util/List;Ljava/util/List;JJLjava/util/List;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;ZZZJLjava/lang/String;Ljava/lang/String;JZZZZZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLcom/adguard/android/storage/FilterSecureDnsType;ZZ)V
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZJ",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;Z",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;JJ",
            "Ljava/util/List<",
            "+",
            "Lcom/adguard/dnslibs/proxy/FilterParams;",
            ">;",
            "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
            "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
            "ZZZJ",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "JZZZZZ",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;Z",
            "Lcom/adguard/android/storage/FilterSecureDnsType;",
            "ZZ)V"
        }
    .end annotation

    move-object v0, p0

    move-object/from16 v1, p8

    move-object/from16 v2, p13

    move-object/from16 v3, p14

    move-object/from16 v4, p15

    move-object/from16 v5, p21

    move-object/from16 v6, p22

    move-object/from16 v7, p30

    move-object/from16 v8, p31

    move-object/from16 v9, p32

    move-object/from16 v10, p33

    move-object/from16 v11, p35

    const-string v12, "fallbackDomains"

    invoke-static {v1, v12}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "filterParams"

    invoke-static {v2, v12}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "adblockRulesBlockingMode"

    invoke-static {v3, v12}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "hostsRulesBlockingMode"

    invoke-static {v4, v12}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "customBlockingIpv4"

    invoke-static {v5, v12}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "customBlockingIpv6"

    invoke-static {v6, v12}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "outboundProxyUpstreams"

    invoke-static {v7, v12}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "defaultUpstreams"

    invoke-static {v8, v12}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v12, "systemUpstreamsWithoutVpnInterfaces"

    invoke-static {v9, v12}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v12, "systemUpstreamsWithVpnInterfaces"

    invoke-static {v10, v12}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v12, "filterSecureDnsType"

    invoke-static {v11, v12}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    move v12, p1

    .line 2
    iput-boolean v12, v0, Lw/b$d;->a:Z

    move-wide/from16 v12, p2

    .line 3
    iput-wide v12, v0, Lw/b$d;->b:J

    move-object/from16 v12, p4

    .line 4
    iput-object v12, v0, Lw/b$d;->c:Ljava/util/List;

    move-object/from16 v12, p5

    .line 5
    iput-object v12, v0, Lw/b$d;->d:Ljava/util/List;

    move/from16 v12, p6

    .line 6
    iput-boolean v12, v0, Lw/b$d;->e:Z

    move-object/from16 v12, p7

    .line 7
    iput-object v12, v0, Lw/b$d;->f:Ljava/util/List;

    .line 8
    iput-object v1, v0, Lw/b$d;->g:Ljava/util/List;

    move-wide/from16 v12, p9

    .line 9
    iput-wide v12, v0, Lw/b$d;->h:J

    move-wide/from16 v12, p11

    .line 10
    iput-wide v12, v0, Lw/b$d;->i:J

    .line 11
    iput-object v2, v0, Lw/b$d;->j:Ljava/util/List;

    .line 12
    iput-object v3, v0, Lw/b$d;->k:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 13
    iput-object v4, v0, Lw/b$d;->l:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    move/from16 v1, p16

    .line 14
    iput-boolean v1, v0, Lw/b$d;->m:Z

    move/from16 v1, p17

    .line 15
    iput-boolean v1, v0, Lw/b$d;->n:Z

    move/from16 v1, p18

    .line 16
    iput-boolean v1, v0, Lw/b$d;->o:Z

    move-wide/from16 v1, p19

    .line 17
    iput-wide v1, v0, Lw/b$d;->p:J

    .line 18
    iput-object v5, v0, Lw/b$d;->q:Ljava/lang/String;

    .line 19
    iput-object v6, v0, Lw/b$d;->r:Ljava/lang/String;

    move-wide/from16 v1, p23

    .line 20
    iput-wide v1, v0, Lw/b$d;->s:J

    move/from16 v1, p25

    .line 21
    iput-boolean v1, v0, Lw/b$d;->t:Z

    move/from16 v1, p26

    .line 22
    iput-boolean v1, v0, Lw/b$d;->u:Z

    move/from16 v1, p27

    .line 23
    iput-boolean v1, v0, Lw/b$d;->v:Z

    move/from16 v1, p28

    .line 24
    iput-boolean v1, v0, Lw/b$d;->w:Z

    move/from16 v1, p29

    .line 25
    iput-boolean v1, v0, Lw/b$d;->x:Z

    .line 26
    iput-object v7, v0, Lw/b$d;->y:Ljava/util/List;

    .line 27
    iput-object v8, v0, Lw/b$d;->z:Ljava/util/List;

    .line 28
    iput-object v9, v0, Lw/b$d;->A:Ljava/util/List;

    .line 29
    iput-object v10, v0, Lw/b$d;->B:Ljava/util/List;

    move/from16 v1, p34

    .line 30
    iput-boolean v1, v0, Lw/b$d;->C:Z

    .line 31
    iput-object v11, v0, Lw/b$d;->D:Lcom/adguard/android/storage/FilterSecureDnsType;

    move/from16 v1, p36

    .line 32
    iput-boolean v1, v0, Lw/b$d;->E:Z

    move/from16 v1, p37

    .line 33
    iput-boolean v1, v0, Lw/b$d;->F:Z

    return-void
.end method


# virtual methods
.method public final A()Ljava/util/List;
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
    iget-object v0, p0, Lw/b$d;->B:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final B()Ljava/util/List;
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
    iget-object v0, p0, Lw/b$d;->A:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final C()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lw/b$d;->u:Z

    .line 2
    .line 3
    return v0
.end method

.method public final D()Ljava/util/List;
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
    iget-object v0, p0, Lw/b$d;->c:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final E()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lw/b$d;->h:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final F()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lw/b$d;->o:Z

    .line 2
    .line 3
    return v0
.end method

.method public final a()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
    .locals 1

    .line 1
    iget-object v0, p0, Lw/b$d;->k:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lw/b$d;->a:Z

    .line 2
    .line 3
    return v0
.end method

.method public final c()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lw/b$d;->t:Z

    .line 2
    .line 3
    return v0
.end method

.method public final d()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lw/b$d;->F:Z

    .line 2
    .line 3
    return v0
.end method

.method public final e()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lw/b$d;->n:Z

    .line 2
    .line 3
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lw/b$d;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lw/b$d;

    .line 12
    .line 13
    iget-boolean v1, p0, Lw/b$d;->a:Z

    .line 14
    .line 15
    iget-boolean v3, p1, Lw/b$d;->a:Z

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-wide v3, p0, Lw/b$d;->b:J

    .line 21
    .line 22
    iget-wide v5, p1, Lw/b$d;->b:J

    .line 23
    .line 24
    cmp-long v1, v3, v5

    .line 25
    .line 26
    if-eqz v1, :cond_3

    .line 27
    .line 28
    return v2

    .line 29
    :cond_3
    iget-object v1, p0, Lw/b$d;->c:Ljava/util/List;

    .line 30
    .line 31
    iget-object v3, p1, Lw/b$d;->c:Ljava/util/List;

    .line 32
    .line 33
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_4

    .line 38
    .line 39
    return v2

    .line 40
    :cond_4
    iget-object v1, p0, Lw/b$d;->d:Ljava/util/List;

    .line 41
    .line 42
    iget-object v3, p1, Lw/b$d;->d:Ljava/util/List;

    .line 43
    .line 44
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-nez v1, :cond_5

    .line 49
    .line 50
    return v2

    .line 51
    :cond_5
    iget-boolean v1, p0, Lw/b$d;->e:Z

    .line 52
    .line 53
    iget-boolean v3, p1, Lw/b$d;->e:Z

    .line 54
    .line 55
    if-eq v1, v3, :cond_6

    .line 56
    .line 57
    return v2

    .line 58
    :cond_6
    iget-object v1, p0, Lw/b$d;->f:Ljava/util/List;

    .line 59
    .line 60
    iget-object v3, p1, Lw/b$d;->f:Ljava/util/List;

    .line 61
    .line 62
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-nez v1, :cond_7

    .line 67
    .line 68
    return v2

    .line 69
    :cond_7
    iget-object v1, p0, Lw/b$d;->g:Ljava/util/List;

    .line 70
    .line 71
    iget-object v3, p1, Lw/b$d;->g:Ljava/util/List;

    .line 72
    .line 73
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-nez v1, :cond_8

    .line 78
    .line 79
    return v2

    .line 80
    :cond_8
    iget-wide v3, p0, Lw/b$d;->h:J

    .line 81
    .line 82
    iget-wide v5, p1, Lw/b$d;->h:J

    .line 83
    .line 84
    cmp-long v1, v3, v5

    .line 85
    .line 86
    if-eqz v1, :cond_9

    .line 87
    .line 88
    return v2

    .line 89
    :cond_9
    iget-wide v3, p0, Lw/b$d;->i:J

    .line 90
    .line 91
    iget-wide v5, p1, Lw/b$d;->i:J

    .line 92
    .line 93
    cmp-long v1, v3, v5

    .line 94
    .line 95
    if-eqz v1, :cond_a

    .line 96
    .line 97
    return v2

    .line 98
    :cond_a
    iget-object v1, p0, Lw/b$d;->j:Ljava/util/List;

    .line 99
    .line 100
    iget-object v3, p1, Lw/b$d;->j:Ljava/util/List;

    .line 101
    .line 102
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    if-nez v1, :cond_b

    .line 107
    .line 108
    return v2

    .line 109
    :cond_b
    iget-object v1, p0, Lw/b$d;->k:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 110
    .line 111
    iget-object v3, p1, Lw/b$d;->k:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 112
    .line 113
    if-eq v1, v3, :cond_c

    .line 114
    .line 115
    return v2

    .line 116
    :cond_c
    iget-object v1, p0, Lw/b$d;->l:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 117
    .line 118
    iget-object v3, p1, Lw/b$d;->l:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 119
    .line 120
    if-eq v1, v3, :cond_d

    .line 121
    .line 122
    return v2

    .line 123
    :cond_d
    iget-boolean v1, p0, Lw/b$d;->m:Z

    .line 124
    .line 125
    iget-boolean v3, p1, Lw/b$d;->m:Z

    .line 126
    .line 127
    if-eq v1, v3, :cond_e

    .line 128
    .line 129
    return v2

    .line 130
    :cond_e
    iget-boolean v1, p0, Lw/b$d;->n:Z

    .line 131
    .line 132
    iget-boolean v3, p1, Lw/b$d;->n:Z

    .line 133
    .line 134
    if-eq v1, v3, :cond_f

    .line 135
    .line 136
    return v2

    .line 137
    :cond_f
    iget-boolean v1, p0, Lw/b$d;->o:Z

    .line 138
    .line 139
    iget-boolean v3, p1, Lw/b$d;->o:Z

    .line 140
    .line 141
    if-eq v1, v3, :cond_10

    .line 142
    .line 143
    return v2

    .line 144
    :cond_10
    iget-wide v3, p0, Lw/b$d;->p:J

    .line 145
    .line 146
    iget-wide v5, p1, Lw/b$d;->p:J

    .line 147
    .line 148
    cmp-long v1, v3, v5

    .line 149
    .line 150
    if-eqz v1, :cond_11

    .line 151
    .line 152
    return v2

    .line 153
    :cond_11
    iget-object v1, p0, Lw/b$d;->q:Ljava/lang/String;

    .line 154
    .line 155
    iget-object v3, p1, Lw/b$d;->q:Ljava/lang/String;

    .line 156
    .line 157
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    if-nez v1, :cond_12

    .line 162
    .line 163
    return v2

    .line 164
    :cond_12
    iget-object v1, p0, Lw/b$d;->r:Ljava/lang/String;

    .line 165
    .line 166
    iget-object v3, p1, Lw/b$d;->r:Ljava/lang/String;

    .line 167
    .line 168
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    if-nez v1, :cond_13

    .line 173
    .line 174
    return v2

    .line 175
    :cond_13
    iget-wide v3, p0, Lw/b$d;->s:J

    .line 176
    .line 177
    iget-wide v5, p1, Lw/b$d;->s:J

    .line 178
    .line 179
    cmp-long v1, v3, v5

    .line 180
    .line 181
    if-eqz v1, :cond_14

    .line 182
    .line 183
    return v2

    .line 184
    :cond_14
    iget-boolean v1, p0, Lw/b$d;->t:Z

    .line 185
    .line 186
    iget-boolean v3, p1, Lw/b$d;->t:Z

    .line 187
    .line 188
    if-eq v1, v3, :cond_15

    .line 189
    .line 190
    return v2

    .line 191
    :cond_15
    iget-boolean v1, p0, Lw/b$d;->u:Z

    .line 192
    .line 193
    iget-boolean v3, p1, Lw/b$d;->u:Z

    .line 194
    .line 195
    if-eq v1, v3, :cond_16

    .line 196
    .line 197
    return v2

    .line 198
    :cond_16
    iget-boolean v1, p0, Lw/b$d;->v:Z

    .line 199
    .line 200
    iget-boolean v3, p1, Lw/b$d;->v:Z

    .line 201
    .line 202
    if-eq v1, v3, :cond_17

    .line 203
    .line 204
    return v2

    .line 205
    :cond_17
    iget-boolean v1, p0, Lw/b$d;->w:Z

    .line 206
    .line 207
    iget-boolean v3, p1, Lw/b$d;->w:Z

    .line 208
    .line 209
    if-eq v1, v3, :cond_18

    .line 210
    .line 211
    return v2

    .line 212
    :cond_18
    iget-boolean v1, p0, Lw/b$d;->x:Z

    .line 213
    .line 214
    iget-boolean v3, p1, Lw/b$d;->x:Z

    .line 215
    .line 216
    if-eq v1, v3, :cond_19

    .line 217
    .line 218
    return v2

    .line 219
    :cond_19
    iget-object v1, p0, Lw/b$d;->y:Ljava/util/List;

    .line 220
    .line 221
    iget-object v3, p1, Lw/b$d;->y:Ljava/util/List;

    .line 222
    .line 223
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result v1

    .line 227
    if-nez v1, :cond_1a

    .line 228
    .line 229
    return v2

    .line 230
    :cond_1a
    iget-object v1, p0, Lw/b$d;->z:Ljava/util/List;

    .line 231
    .line 232
    iget-object v3, p1, Lw/b$d;->z:Ljava/util/List;

    .line 233
    .line 234
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    move-result v1

    .line 238
    if-nez v1, :cond_1b

    .line 239
    .line 240
    return v2

    .line 241
    :cond_1b
    iget-object v1, p0, Lw/b$d;->A:Ljava/util/List;

    .line 242
    .line 243
    iget-object v3, p1, Lw/b$d;->A:Ljava/util/List;

    .line 244
    .line 245
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v1

    .line 249
    if-nez v1, :cond_1c

    .line 250
    .line 251
    return v2

    .line 252
    :cond_1c
    iget-object v1, p0, Lw/b$d;->B:Ljava/util/List;

    .line 253
    .line 254
    iget-object v3, p1, Lw/b$d;->B:Ljava/util/List;

    .line 255
    .line 256
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    if-nez v1, :cond_1d

    .line 261
    .line 262
    return v2

    .line 263
    :cond_1d
    iget-boolean v1, p0, Lw/b$d;->C:Z

    .line 264
    .line 265
    iget-boolean v3, p1, Lw/b$d;->C:Z

    .line 266
    .line 267
    if-eq v1, v3, :cond_1e

    .line 268
    .line 269
    return v2

    .line 270
    :cond_1e
    iget-object v1, p0, Lw/b$d;->D:Lcom/adguard/android/storage/FilterSecureDnsType;

    .line 271
    .line 272
    iget-object v3, p1, Lw/b$d;->D:Lcom/adguard/android/storage/FilterSecureDnsType;

    .line 273
    .line 274
    if-eq v1, v3, :cond_1f

    .line 275
    .line 276
    return v2

    .line 277
    :cond_1f
    iget-boolean v1, p0, Lw/b$d;->E:Z

    .line 278
    .line 279
    iget-boolean v3, p1, Lw/b$d;->E:Z

    .line 280
    .line 281
    if-eq v1, v3, :cond_20

    .line 282
    .line 283
    return v2

    .line 284
    :cond_20
    iget-boolean v1, p0, Lw/b$d;->F:Z

    .line 285
    .line 286
    iget-boolean p1, p1, Lw/b$d;->F:Z

    .line 287
    .line 288
    if-eq v1, p1, :cond_21

    .line 289
    .line 290
    return v2

    .line 291
    :cond_21
    return v0
.end method

.method public final f()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lw/b$d;->p:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final g()Ljava/util/List;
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
    iget-object v0, p0, Lw/b$d;->d:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lw/b$d;->q:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-boolean v0, p0, Lw/b$d;->a:Z

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-wide v1, p0, Lw/b$d;->b:J

    .line 10
    .line 11
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v0, v1

    .line 16
    mul-int/lit8 v0, v0, 0x1f

    .line 17
    .line 18
    iget-object v1, p0, Lw/b$d;->c:Ljava/util/List;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    move v1, v2

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    :goto_0
    add-int/2addr v0, v1

    .line 30
    mul-int/lit8 v0, v0, 0x1f

    .line 31
    .line 32
    iget-object v1, p0, Lw/b$d;->d:Ljava/util/List;

    .line 33
    .line 34
    if-nez v1, :cond_1

    .line 35
    .line 36
    move v1, v2

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    :goto_1
    add-int/2addr v0, v1

    .line 43
    mul-int/lit8 v0, v0, 0x1f

    .line 44
    .line 45
    iget-boolean v1, p0, Lw/b$d;->e:Z

    .line 46
    .line 47
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    add-int/2addr v0, v1

    .line 52
    mul-int/lit8 v0, v0, 0x1f

    .line 53
    .line 54
    iget-object v1, p0, Lw/b$d;->f:Ljava/util/List;

    .line 55
    .line 56
    if-nez v1, :cond_2

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    :goto_2
    add-int/2addr v0, v2

    .line 64
    mul-int/lit8 v0, v0, 0x1f

    .line 65
    .line 66
    iget-object v1, p0, Lw/b$d;->g:Ljava/util/List;

    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    add-int/2addr v0, v1

    .line 73
    mul-int/lit8 v0, v0, 0x1f

    .line 74
    .line 75
    iget-wide v1, p0, Lw/b$d;->h:J

    .line 76
    .line 77
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    add-int/2addr v0, v1

    .line 82
    mul-int/lit8 v0, v0, 0x1f

    .line 83
    .line 84
    iget-wide v1, p0, Lw/b$d;->i:J

    .line 85
    .line 86
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    add-int/2addr v0, v1

    .line 91
    mul-int/lit8 v0, v0, 0x1f

    .line 92
    .line 93
    iget-object v1, p0, Lw/b$d;->j:Ljava/util/List;

    .line 94
    .line 95
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    add-int/2addr v0, v1

    .line 100
    mul-int/lit8 v0, v0, 0x1f

    .line 101
    .line 102
    iget-object v1, p0, Lw/b$d;->k:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 103
    .line 104
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    add-int/2addr v0, v1

    .line 109
    mul-int/lit8 v0, v0, 0x1f

    .line 110
    .line 111
    iget-object v1, p0, Lw/b$d;->l:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 112
    .line 113
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    add-int/2addr v0, v1

    .line 118
    mul-int/lit8 v0, v0, 0x1f

    .line 119
    .line 120
    iget-boolean v1, p0, Lw/b$d;->m:Z

    .line 121
    .line 122
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    add-int/2addr v0, v1

    .line 127
    mul-int/lit8 v0, v0, 0x1f

    .line 128
    .line 129
    iget-boolean v1, p0, Lw/b$d;->n:Z

    .line 130
    .line 131
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    add-int/2addr v0, v1

    .line 136
    mul-int/lit8 v0, v0, 0x1f

    .line 137
    .line 138
    iget-boolean v1, p0, Lw/b$d;->o:Z

    .line 139
    .line 140
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    add-int/2addr v0, v1

    .line 145
    mul-int/lit8 v0, v0, 0x1f

    .line 146
    .line 147
    iget-wide v1, p0, Lw/b$d;->p:J

    .line 148
    .line 149
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    add-int/2addr v0, v1

    .line 154
    mul-int/lit8 v0, v0, 0x1f

    .line 155
    .line 156
    iget-object v1, p0, Lw/b$d;->q:Ljava/lang/String;

    .line 157
    .line 158
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    add-int/2addr v0, v1

    .line 163
    mul-int/lit8 v0, v0, 0x1f

    .line 164
    .line 165
    iget-object v1, p0, Lw/b$d;->r:Ljava/lang/String;

    .line 166
    .line 167
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    add-int/2addr v0, v1

    .line 172
    mul-int/lit8 v0, v0, 0x1f

    .line 173
    .line 174
    iget-wide v1, p0, Lw/b$d;->s:J

    .line 175
    .line 176
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 177
    .line 178
    .line 179
    move-result v1

    .line 180
    add-int/2addr v0, v1

    .line 181
    mul-int/lit8 v0, v0, 0x1f

    .line 182
    .line 183
    iget-boolean v1, p0, Lw/b$d;->t:Z

    .line 184
    .line 185
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 186
    .line 187
    .line 188
    move-result v1

    .line 189
    add-int/2addr v0, v1

    .line 190
    mul-int/lit8 v0, v0, 0x1f

    .line 191
    .line 192
    iget-boolean v1, p0, Lw/b$d;->u:Z

    .line 193
    .line 194
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 195
    .line 196
    .line 197
    move-result v1

    .line 198
    add-int/2addr v0, v1

    .line 199
    mul-int/lit8 v0, v0, 0x1f

    .line 200
    .line 201
    iget-boolean v1, p0, Lw/b$d;->v:Z

    .line 202
    .line 203
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 204
    .line 205
    .line 206
    move-result v1

    .line 207
    add-int/2addr v0, v1

    .line 208
    mul-int/lit8 v0, v0, 0x1f

    .line 209
    .line 210
    iget-boolean v1, p0, Lw/b$d;->w:Z

    .line 211
    .line 212
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 213
    .line 214
    .line 215
    move-result v1

    .line 216
    add-int/2addr v0, v1

    .line 217
    mul-int/lit8 v0, v0, 0x1f

    .line 218
    .line 219
    iget-boolean v1, p0, Lw/b$d;->x:Z

    .line 220
    .line 221
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    add-int/2addr v0, v1

    .line 226
    mul-int/lit8 v0, v0, 0x1f

    .line 227
    .line 228
    iget-object v1, p0, Lw/b$d;->y:Ljava/util/List;

    .line 229
    .line 230
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 231
    .line 232
    .line 233
    move-result v1

    .line 234
    add-int/2addr v0, v1

    .line 235
    mul-int/lit8 v0, v0, 0x1f

    .line 236
    .line 237
    iget-object v1, p0, Lw/b$d;->z:Ljava/util/List;

    .line 238
    .line 239
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 240
    .line 241
    .line 242
    move-result v1

    .line 243
    add-int/2addr v0, v1

    .line 244
    mul-int/lit8 v0, v0, 0x1f

    .line 245
    .line 246
    iget-object v1, p0, Lw/b$d;->A:Ljava/util/List;

    .line 247
    .line 248
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 249
    .line 250
    .line 251
    move-result v1

    .line 252
    add-int/2addr v0, v1

    .line 253
    mul-int/lit8 v0, v0, 0x1f

    .line 254
    .line 255
    iget-object v1, p0, Lw/b$d;->B:Ljava/util/List;

    .line 256
    .line 257
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 258
    .line 259
    .line 260
    move-result v1

    .line 261
    add-int/2addr v0, v1

    .line 262
    mul-int/lit8 v0, v0, 0x1f

    .line 263
    .line 264
    iget-boolean v1, p0, Lw/b$d;->C:Z

    .line 265
    .line 266
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 267
    .line 268
    .line 269
    move-result v1

    .line 270
    add-int/2addr v0, v1

    .line 271
    mul-int/lit8 v0, v0, 0x1f

    .line 272
    .line 273
    iget-object v1, p0, Lw/b$d;->D:Lcom/adguard/android/storage/FilterSecureDnsType;

    .line 274
    .line 275
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 276
    .line 277
    .line 278
    move-result v1

    .line 279
    add-int/2addr v0, v1

    .line 280
    mul-int/lit8 v0, v0, 0x1f

    .line 281
    .line 282
    iget-boolean v1, p0, Lw/b$d;->E:Z

    .line 283
    .line 284
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 285
    .line 286
    .line 287
    move-result v1

    .line 288
    add-int/2addr v0, v1

    .line 289
    mul-int/lit8 v0, v0, 0x1f

    .line 290
    .line 291
    iget-boolean v1, p0, Lw/b$d;->F:Z

    .line 292
    .line 293
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 294
    .line 295
    .line 296
    move-result v1

    .line 297
    add-int/2addr v0, v1

    .line 298
    return v0
.end method

.method public final i()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lw/b$d;->r:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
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
    iget-object v0, p0, Lw/b$d;->z:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lw/b$d;->m:Z

    .line 2
    .line 3
    return v0
.end method

.method public final l()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lw/b$d;->s:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final m()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lw/b$d;->w:Z

    .line 2
    .line 3
    return v0
.end method

.method public final n()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lw/b$d;->x:Z

    .line 2
    .line 3
    return v0
.end method

.method public final o()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lw/b$d;->E:Z

    .line 2
    .line 3
    return v0
.end method

.method public final p()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lw/b$d;->v:Z

    .line 2
    .line 3
    return v0
.end method

.method public final q()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lw/b$d;->e:Z

    .line 2
    .line 3
    return v0
.end method

.method public final r()Ljava/util/List;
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
    iget-object v0, p0, Lw/b$d;->g:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final s()Ljava/util/List;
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
    iget-object v0, p0, Lw/b$d;->f:Ljava/util/List;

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
            "Lcom/adguard/dnslibs/proxy/FilterParams;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw/b$d;->j:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 39

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, Lw/b$d;->a:Z

    .line 4
    .line 5
    iget-wide v2, v0, Lw/b$d;->b:J

    .line 6
    .line 7
    iget-object v4, v0, Lw/b$d;->c:Ljava/util/List;

    .line 8
    .line 9
    iget-object v5, v0, Lw/b$d;->d:Ljava/util/List;

    .line 10
    .line 11
    iget-boolean v6, v0, Lw/b$d;->e:Z

    .line 12
    .line 13
    iget-object v7, v0, Lw/b$d;->f:Ljava/util/List;

    .line 14
    .line 15
    iget-object v8, v0, Lw/b$d;->g:Ljava/util/List;

    .line 16
    .line 17
    iget-wide v9, v0, Lw/b$d;->h:J

    .line 18
    .line 19
    iget-wide v11, v0, Lw/b$d;->i:J

    .line 20
    .line 21
    iget-object v13, v0, Lw/b$d;->j:Ljava/util/List;

    .line 22
    .line 23
    iget-object v14, v0, Lw/b$d;->k:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 24
    .line 25
    iget-object v15, v0, Lw/b$d;->l:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 26
    .line 27
    move-object/from16 v16, v15

    .line 28
    .line 29
    iget-boolean v15, v0, Lw/b$d;->m:Z

    .line 30
    .line 31
    move/from16 v17, v15

    .line 32
    .line 33
    iget-boolean v15, v0, Lw/b$d;->n:Z

    .line 34
    .line 35
    move/from16 v18, v15

    .line 36
    .line 37
    iget-boolean v15, v0, Lw/b$d;->o:Z

    .line 38
    .line 39
    move-object/from16 v19, v14

    .line 40
    .line 41
    move/from16 v20, v15

    .line 42
    .line 43
    iget-wide v14, v0, Lw/b$d;->p:J

    .line 44
    .line 45
    move-wide/from16 v21, v14

    .line 46
    .line 47
    iget-object v14, v0, Lw/b$d;->q:Ljava/lang/String;

    .line 48
    .line 49
    iget-object v15, v0, Lw/b$d;->r:Ljava/lang/String;

    .line 50
    .line 51
    move-object/from16 v23, v14

    .line 52
    .line 53
    move-object/from16 v24, v15

    .line 54
    .line 55
    iget-wide v14, v0, Lw/b$d;->s:J

    .line 56
    .line 57
    move-wide/from16 v25, v14

    .line 58
    .line 59
    iget-boolean v14, v0, Lw/b$d;->t:Z

    .line 60
    .line 61
    iget-boolean v15, v0, Lw/b$d;->u:Z

    .line 62
    .line 63
    move/from16 v27, v15

    .line 64
    .line 65
    iget-boolean v15, v0, Lw/b$d;->v:Z

    .line 66
    .line 67
    move/from16 v28, v15

    .line 68
    .line 69
    iget-boolean v15, v0, Lw/b$d;->w:Z

    .line 70
    .line 71
    move/from16 v29, v15

    .line 72
    .line 73
    iget-boolean v15, v0, Lw/b$d;->x:Z

    .line 74
    .line 75
    move/from16 v30, v15

    .line 76
    .line 77
    iget-object v15, v0, Lw/b$d;->y:Ljava/util/List;

    .line 78
    .line 79
    move-object/from16 v31, v15

    .line 80
    .line 81
    iget-object v15, v0, Lw/b$d;->z:Ljava/util/List;

    .line 82
    .line 83
    move-object/from16 v32, v15

    .line 84
    .line 85
    iget-object v15, v0, Lw/b$d;->A:Ljava/util/List;

    .line 86
    .line 87
    move-object/from16 v33, v15

    .line 88
    .line 89
    iget-object v15, v0, Lw/b$d;->B:Ljava/util/List;

    .line 90
    .line 91
    move-object/from16 v34, v15

    .line 92
    .line 93
    iget-boolean v15, v0, Lw/b$d;->C:Z

    .line 94
    .line 95
    move/from16 v35, v15

    .line 96
    .line 97
    iget-object v15, v0, Lw/b$d;->D:Lcom/adguard/android/storage/FilterSecureDnsType;

    .line 98
    .line 99
    move-object/from16 v36, v15

    .line 100
    .line 101
    iget-boolean v15, v0, Lw/b$d;->E:Z

    .line 102
    .line 103
    move/from16 v37, v15

    .line 104
    .line 105
    iget-boolean v15, v0, Lw/b$d;->F:Z

    .line 106
    .line 107
    new-instance v0, Ljava/lang/StringBuilder;

    .line 108
    .line 109
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 110
    .line 111
    .line 112
    move/from16 v38, v15

    .line 113
    .line 114
    const-string v15, "ParamsForProtection(automaticDns="

    .line 115
    .line 116
    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    const-string v1, ", requestTimeout="

    .line 123
    .line 124
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    const-string v1, ", upstreams="

    .line 131
    .line 132
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    const-string v1, ", bootstrapUpstreams="

    .line 139
    .line 140
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    const-string v1, ", fallbackDisabled="

    .line 147
    .line 148
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    const-string v1, ", fallbackUpstreams="

    .line 155
    .line 156
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    const-string v1, ", fallbackDomains="

    .line 163
    .line 164
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    const-string v1, ", waitTimeForDNS64="

    .line 171
    .line 172
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v0, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    const-string v1, ", maxTriesForDNS64="

    .line 179
    .line 180
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v0, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    const-string v1, ", filterParams="

    .line 187
    .line 188
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    const-string v1, ", adblockRulesBlockingMode="

    .line 195
    .line 196
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    move-object/from16 v1, v19

    .line 200
    .line 201
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    const-string v1, ", hostsRulesBlockingMode="

    .line 205
    .line 206
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    move-object/from16 v1, v16

    .line 210
    .line 211
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    const-string v1, ", detectSearchDomains="

    .line 215
    .line 216
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    move/from16 v1, v17

    .line 220
    .line 221
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    const-string v1, ", blockIPv6="

    .line 225
    .line 226
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    move/from16 v1, v18

    .line 230
    .line 231
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    const-string v1, ", isIPv6Available="

    .line 235
    .line 236
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    move/from16 v1, v20

    .line 240
    .line 241
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    const-string v1, ", blockedResponseTtlSecs="

    .line 245
    .line 246
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 247
    .line 248
    .line 249
    move-wide/from16 v1, v21

    .line 250
    .line 251
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 252
    .line 253
    .line 254
    const-string v1, ", customBlockingIpv4="

    .line 255
    .line 256
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    move-object/from16 v1, v23

    .line 260
    .line 261
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    const-string v1, ", customBlockingIpv6="

    .line 265
    .line 266
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    move-object/from16 v1, v24

    .line 270
    .line 271
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    const-string v1, ", dnsCacheSize="

    .line 275
    .line 276
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 277
    .line 278
    .line 279
    move-wide/from16 v1, v25

    .line 280
    .line 281
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 282
    .line 283
    .line 284
    const-string v1, ", blockEch="

    .line 285
    .line 286
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 290
    .line 291
    .line 292
    const-string v1, ", tryHttp3ForDoH="

    .line 293
    .line 294
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    move/from16 v1, v27

    .line 298
    .line 299
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 300
    .line 301
    .line 302
    const-string v1, ", enableServfailOnUpstreamsFailure="

    .line 303
    .line 304
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    move/from16 v1, v28

    .line 308
    .line 309
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 310
    .line 311
    .line 312
    const-string v1, ", enableFallbackForNonFallbackDomains="

    .line 313
    .line 314
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 315
    .line 316
    .line 317
    move/from16 v1, v29

    .line 318
    .line 319
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 320
    .line 321
    .line 322
    const-string v1, ", enableParallelUpstreamQueries="

    .line 323
    .line 324
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 325
    .line 326
    .line 327
    move/from16 v1, v30

    .line 328
    .line 329
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    const-string v1, ", outboundProxyUpstreams="

    .line 333
    .line 334
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 335
    .line 336
    .line 337
    move-object/from16 v1, v31

    .line 338
    .line 339
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 340
    .line 341
    .line 342
    const-string v1, ", defaultUpstreams="

    .line 343
    .line 344
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 345
    .line 346
    .line 347
    move-object/from16 v1, v32

    .line 348
    .line 349
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 350
    .line 351
    .line 352
    const-string v1, ", systemUpstreamsWithoutVpnInterfaces="

    .line 353
    .line 354
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 355
    .line 356
    .line 357
    move-object/from16 v1, v33

    .line 358
    .line 359
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 360
    .line 361
    .line 362
    const-string v1, ", systemUpstreamsWithVpnInterfaces="

    .line 363
    .line 364
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 365
    .line 366
    .line 367
    move-object/from16 v1, v34

    .line 368
    .line 369
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 370
    .line 371
    .line 372
    const-string v1, ", filterSecureDnsEnabled="

    .line 373
    .line 374
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 375
    .line 376
    .line 377
    move/from16 v1, v35

    .line 378
    .line 379
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 380
    .line 381
    .line 382
    const-string v1, ", filterSecureDnsType="

    .line 383
    .line 384
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 385
    .line 386
    .line 387
    move-object/from16 v1, v36

    .line 388
    .line 389
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 390
    .line 391
    .line 392
    const-string v1, ", enablePostQuantumCryptography="

    .line 393
    .line 394
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 395
    .line 396
    .line 397
    move/from16 v1, v37

    .line 398
    .line 399
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 400
    .line 401
    .line 402
    const-string v1, ", blockH3Alpn="

    .line 403
    .line 404
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 405
    .line 406
    .line 407
    move/from16 v1, v38

    .line 408
    .line 409
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 410
    .line 411
    .line 412
    const-string v1, ")"

    .line 413
    .line 414
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 415
    .line 416
    .line 417
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    return-object v0
.end method

.method public final u()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lw/b$d;->C:Z

    .line 2
    .line 3
    return v0
.end method

.method public final v()Lcom/adguard/android/storage/FilterSecureDnsType;
    .locals 1

    .line 1
    iget-object v0, p0, Lw/b$d;->D:Lcom/adguard/android/storage/FilterSecureDnsType;

    .line 2
    .line 3
    return-object v0
.end method

.method public final w()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
    .locals 1

    .line 1
    iget-object v0, p0, Lw/b$d;->l:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 2
    .line 3
    return-object v0
.end method

.method public final x()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lw/b$d;->i:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final y()Ljava/util/List;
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
    iget-object v0, p0, Lw/b$d;->y:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final z()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lw/b$d;->b:J

    .line 2
    .line 3
    return-wide v0
.end method
