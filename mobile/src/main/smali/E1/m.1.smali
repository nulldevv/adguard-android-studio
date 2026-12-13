.class public final LE1/m;
.super Ljava/lang/Object;
.source "DnsSettingsStorageImpl.kt"

# interfaces
.implements LE1/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LE1/m$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u000c\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0008\"\n\u0002\u0010\t\n\u0002\u00089\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u0000 \u008c\u00012\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000fR.\u0010\u0018\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\"\u0004\u0008\u0016\u0010\u0017R.\u0010\u001c\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0019\u0010\u0013\u001a\u0004\u0008\u001a\u0010\u0015\"\u0004\u0008\u001b\u0010\u0017R:\u0010%\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008!\u0010\"\"\u0004\u0008#\u0010$R:\u0010)\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008&\u0010 \u001a\u0004\u0008\'\u0010\"\"\u0004\u0008(\u0010$R:\u0010-\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008*\u0010 \u001a\u0004\u0008+\u0010\"\"\u0004\u0008,\u0010$R.\u00101\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008.\u0010\u0013\u001a\u0004\u0008/\u0010\u0015\"\u0004\u00080\u0010\u0017R.\u00105\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u00082\u0010\u0013\u001a\u0004\u00083\u0010\u0015\"\u0004\u00084\u0010\u0017R.\u0010<\u001a\u0004\u0018\u00010\n2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\n8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u00086\u00107\u001a\u0004\u00088\u00109\"\u0004\u0008:\u0010;R.\u0010@\u001a\u0004\u0018\u00010\n2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\n8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008=\u00107\u001a\u0004\u0008>\u00109\"\u0004\u0008?\u0010;R.\u0010H\u001a\u0004\u0018\u00010A2\u0008\u0010\u0011\u001a\u0004\u0018\u00010A8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008B\u0010C\u001a\u0004\u0008D\u0010E\"\u0004\u0008F\u0010GR.\u0010L\u001a\u0004\u0018\u00010A2\u0008\u0010\u0011\u001a\u0004\u0018\u00010A8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008I\u0010C\u001a\u0004\u0008J\u0010E\"\u0004\u0008K\u0010GR.\u0010S\u001a\u0004\u0018\u00010\u001e2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u001e8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008M\u0010N\u001a\u0004\u0008O\u0010P\"\u0004\u0008Q\u0010RR.\u0010W\u001a\u0004\u0018\u00010\u001e2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u001e8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008T\u0010N\u001a\u0004\u0008U\u0010P\"\u0004\u0008V\u0010RR.\u0010[\u001a\u0004\u0018\u00010A2\u0008\u0010\u0011\u001a\u0004\u0018\u00010A8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008X\u0010C\u001a\u0004\u0008Y\u0010E\"\u0004\u0008Z\u0010GR.\u0010_\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\\\u0010\u0013\u001a\u0004\u0008]\u0010\u0015\"\u0004\u0008^\u0010\u0017R:\u0010c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008`\u0010 \u001a\u0004\u0008a\u0010\"\"\u0004\u0008b\u0010$R.\u0010g\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008d\u0010\u0013\u001a\u0004\u0008e\u0010\u0015\"\u0004\u0008f\u0010\u0017R.\u0010j\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008D\u0010\u0013\u001a\u0004\u0008h\u0010\u0015\"\u0004\u0008i\u0010\u0017R.\u0010n\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008k\u0010\u0013\u001a\u0004\u0008l\u0010\u0015\"\u0004\u0008m\u0010\u0017R.\u0010r\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008o\u0010\u0013\u001a\u0004\u0008p\u0010\u0015\"\u0004\u0008q\u0010\u0017R.\u0010v\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008s\u0010\u0013\u001a\u0004\u0008t\u0010\u0015\"\u0004\u0008u\u0010\u0017R.\u0010z\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008w\u0010\u0013\u001a\u0004\u0008x\u0010\u0015\"\u0004\u0008y\u0010\u0017R)\u0010\u0080\u0001\u001a\u0004\u0018\u00010{2\u0008\u0010\u0011\u001a\u0004\u0018\u00010{8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008|\u0010}\"\u0004\u0008~\u0010\u007fR/\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0081\u00012\t\u0010\u0011\u001a\u0005\u0018\u00010\u0081\u00018V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0082\u0001\u0010\u0083\u0001\"\u0006\u0008\u0084\u0001\u0010\u0085\u0001R.\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0087\u00012\t\u0010\u0011\u001a\u0005\u0018\u00010\u0087\u00018V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0006\u0008\u0088\u0001\u0010\u0089\u0001\"\u0005\u0008o\u0010\u008a\u0001\u00a8\u0006\u008d\u0001"
    }
    d2 = {
        "LE1/m;",
        "LE1/l;",
        "Lo4/b;",
        "prefsAdapter",
        "LX3/c;",
        "jsonSerializer",
        "<init>",
        "(Lo4/b;LX3/c;)V",
        "",
        "blockingType",
        "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
        "b",
        "(Ljava/lang/Integer;)Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
        "a",
        "Lo4/b;",
        "LX3/c;",
        "",
        "value",
        "c",
        "Ljava/lang/Boolean;",
        "d2",
        "()Ljava/lang/Boolean;",
        "T3",
        "(Ljava/lang/Boolean;)V",
        "dnsModuleEnabled",
        "d",
        "i3",
        "J3",
        "dnsFilteringEnabled",
        "",
        "",
        "e",
        "Ljava/util/List;",
        "J0",
        "()Ljava/util/List;",
        "W3",
        "(Ljava/util/List;)V",
        "fallbackUpstreams",
        "f",
        "L",
        "N3",
        "bootstrapUpstreams",
        "g",
        "P",
        "W0",
        "fallbackDomains",
        "h",
        "x2",
        "M3",
        "detectSearchDomains",
        "i",
        "R",
        "L3",
        "useSystemDnsResolverForAutomaticDns",
        "j",
        "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
        "J1",
        "()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
        "e1",
        "(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V",
        "adBlockRulesBlockingMode",
        "k",
        "m3",
        "n0",
        "hostsRulesBlockingMode",
        "",
        "l",
        "Ljava/lang/Long;",
        "t",
        "()Ljava/lang/Long;",
        "Q3",
        "(Ljava/lang/Long;)V",
        "requestTimeout",
        "m",
        "f1",
        "S3",
        "blockedResponseTtlSecs",
        "n",
        "Ljava/lang/String;",
        "W",
        "()Ljava/lang/String;",
        "H3",
        "(Ljava/lang/String;)V",
        "customBlockingIpv4",
        "o",
        "B",
        "X3",
        "customBlockingIpv6",
        "p",
        "W1",
        "I3",
        "dnsCacheSize",
        "q",
        "r0",
        "V3",
        "blockEch",
        "r",
        "i2",
        "U2",
        "outboundProxyUpstreams",
        "s",
        "U",
        "R3",
        "tryHttp3ForDoH",
        "r1",
        "U3",
        "enableServfailOnUpstreamsFailure",
        "u",
        "G",
        "K3",
        "enableFallbackForNonFallbackDomains",
        "v",
        "M2",
        "G3",
        "enableUpstreamsValidation",
        "w",
        "L2",
        "O3",
        "filterSecureDnsEnabled",
        "x",
        "E3",
        "P3",
        "postQuantumCryptographyEnabled",
        "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;",
        "X1",
        "()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;",
        "F3",
        "(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V",
        "fallbackUpstreamsType",
        "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;",
        "A0",
        "()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;",
        "i1",
        "(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V",
        "bootstrapUpstreamsType",
        "Lcom/adguard/android/storage/FilterSecureDnsType;",
        "B1",
        "()Lcom/adguard/android/storage/FilterSecureDnsType;",
        "(Lcom/adguard/android/storage/FilterSecureDnsType;)V",
        "filterSecureDnsType",
        "y",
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
.field public static final y:LE1/m$a;

.field public static final z:LC3/n;


# instance fields
.field public final a:Lo4/b;

.field public final b:LX3/c;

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
    new-instance v0, LE1/m$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LE1/m$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LE1/m;->y:LE1/m$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, LE1/l;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LE1/m;->z:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lo4/b;LX3/c;)V
    .locals 1

    .line 1
    const-string v0, "prefsAdapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "jsonSerializer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LE1/m;->a:Lo4/b;

    .line 15
    .line 16
    iput-object p2, p0, LE1/m;->b:LX3/c;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic a(LE1/m;)LX3/c;
    .locals 0

    .line 1
    iget-object p0, p0, LE1/m;->b:LX3/c;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public A0()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsBootstrapUpstreamsType:Lz1/p;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;->Companion:Lcom/adguard/android/storage/DnsBootstrapUpstreamsType$Companion;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->p(Le4/c;Lx5/e$a;)Lx5/e;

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

.method public B()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsCustomBlockingIpv6:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/m;->o:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->n(Le4/c;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public B1()Lcom/adguard/android/storage/FilterSecureDnsType;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->FilterSecureDnsType:Lz1/p;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/android/storage/FilterSecureDnsType;->Companion:Lcom/adguard/android/storage/FilterSecureDnsType$Companion;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->p(Le4/c;Lx5/e$a;)Lx5/e;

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

.method public E3()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->PostQuantumCryptographyEnabled:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/m;->x:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public F3(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsFallbackUpstreamsType:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->d(Le4/c;Lx5/e;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public G()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->EnableFallbackForNonFallbackDomains:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/m;->u:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public G3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->EnableUpstreamsValidation:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public H3(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsCustomBlockingIpv4:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->j(Le4/c;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public I3(Ljava/lang/Long;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsCacheSize:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->b(Le4/c;Ljava/lang/Long;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public J0()Ljava/util/List;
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
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsFallbackUpstreams:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/m;->e:Ljava/util/List;

    .line 6
    .line 7
    new-instance v3, LE1/m$f;

    .line 8
    .line 9
    invoke-direct {v3, p0}, LE1/m$f;-><init>(LE1/m;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1, v2, v3}, Lo4/b;->c(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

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

.method public J1()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsAdBlockingRulesBlockingType:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/m;->j:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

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
    invoke-interface {v0, v1, v2}, Lo4/b;->h(Le4/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0, v0}, LE1/m;->b(Ljava/lang/Integer;)Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method public J3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsFilteringEnabled:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public K3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->EnableFallbackForNonFallbackDomains:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public L()Ljava/util/List;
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
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsBootstrapUpstreams:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/m;->f:Ljava/util/List;

    .line 6
    .line 7
    new-instance v3, LE1/m$b;

    .line 8
    .line 9
    invoke-direct {v3, p0}, LE1/m$b;-><init>(LE1/m;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1, v2, v3}, Lo4/b;->c(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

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

.method public L2()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->FilterSecureDnsEnabled:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/m;->w:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public L3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsUseSystemDnsResolverForAutomaticDns:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public M2()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->EnableUpstreamsValidation:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/m;->v:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public M3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsDetectSearchDomains:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public N3(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsBootstrapUpstreams:Lz1/p;

    .line 4
    .line 5
    invoke-static {p1}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance v2, LE1/m$c;

    .line 10
    .line 11
    invoke-direct {v2, p0}, LE1/m$c;-><init>(LE1/m;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1, p1, v2}, Lo4/b;->i(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public O3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->FilterSecureDnsEnabled:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public P()Ljava/util/List;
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
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsFallbackDomains:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/m;->g:Ljava/util/List;

    .line 6
    .line 7
    new-instance v3, LE1/m$d;

    .line 8
    .line 9
    invoke-direct {v3, p0}, LE1/m$d;-><init>(LE1/m;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1, v2, v3}, Lo4/b;->c(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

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

.method public P3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->PostQuantumCryptographyEnabled:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public Q3(Ljava/lang/Long;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsRequestTimeout:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->b(Le4/c;Ljava/lang/Long;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public R()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsUseSystemDnsResolverForAutomaticDns:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/m;->i:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public R3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->TryHttp3ForDoH:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public S3(Ljava/lang/Long;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsBlockedResponseTtlSecs:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->b(Le4/c;Ljava/lang/Long;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public T3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsEnabled:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public U()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->TryHttp3ForDoH:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/m;->s:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public U2(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsOutboundProxyAutomaticUpstreams:Lz1/p;

    .line 4
    .line 5
    new-instance v2, LE1/m$i;

    .line 6
    .line 7
    invoke-direct {v2, p0}, LE1/m$i;-><init>(LE1/m;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1, p1, v2}, Lo4/b;->i(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public U3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->EnableServfailOnUpstreamsFailure:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public V3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsBlockEch:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public W()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsCustomBlockingIpv4:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/m;->n:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->n(Le4/c;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public W0(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsFallbackDomains:Lz1/p;

    .line 4
    .line 5
    invoke-static {p1}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance v2, LE1/m$e;

    .line 10
    .line 11
    invoke-direct {v2, p0}, LE1/m$e;-><init>(LE1/m;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1, p1, v2}, Lo4/b;->i(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public W1()Ljava/lang/Long;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsCacheSize:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/m;->p:Ljava/lang/Long;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->g(Le4/c;Ljava/lang/Long;)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public W3(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsFallbackUpstreams:Lz1/p;

    .line 4
    .line 5
    invoke-static {p1}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance v2, LE1/m$g;

    .line 10
    .line 11
    invoke-direct {v2, p0}, LE1/m$g;-><init>(LE1/m;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1, p1, v2}, Lo4/b;->i(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public X1()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsFallbackUpstreamsType:Lz1/p;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/android/storage/DnsFallbackUpstreamsType;->Companion:Lcom/adguard/android/storage/DnsFallbackUpstreamsType$Companion;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->p(Le4/c;Lx5/e$a;)Lx5/e;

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

.method public X3(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsCustomBlockingIpv6:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->j(Le4/c;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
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

.method public d2()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsEnabled:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/m;->c:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public e1(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsAdBlockingRulesBlockingType:Lz1/p;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;->getCode()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    invoke-interface {v0, v1, p1}, Lo4/b;->t(Le4/c;Ljava/lang/Integer;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public f1()Ljava/lang/Long;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsBlockedResponseTtlSecs:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/m;->m:Ljava/lang/Long;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->g(Le4/c;Ljava/lang/Long;)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public i1(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsBootstrapUpstreamsType:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->d(Le4/c;Lx5/e;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public i2()Ljava/util/List;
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
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsOutboundProxyAutomaticUpstreams:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/m;->r:Ljava/util/List;

    .line 6
    .line 7
    new-instance v3, LE1/m$h;

    .line 8
    .line 9
    invoke-direct {v3, p0}, LE1/m$h;-><init>(LE1/m;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1, v2, v3}, Lo4/b;->c(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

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

.method public i3()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsFilteringEnabled:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/m;->d:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public m3()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsHostsRulesBlockingType:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/m;->k:Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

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
    invoke-interface {v0, v1, v2}, Lo4/b;->h(Le4/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0, v0}, LE1/m;->b(Ljava/lang/Integer;)Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method public n0(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsHostsRulesBlockingType:Lz1/p;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;->getCode()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    invoke-interface {v0, v1, p1}, Lo4/b;->t(Le4/c;Ljava/lang/Integer;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public r0()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsBlockEch:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/m;->q:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public r1()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->EnableServfailOnUpstreamsFailure:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/m;->t:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public t()Ljava/lang/Long;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsRequestTimeout:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/m;->l:Ljava/lang/Long;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->g(Le4/c;Ljava/lang/Long;)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public v(Lcom/adguard/android/storage/FilterSecureDnsType;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->FilterSecureDnsType:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->d(Le4/c;Lx5/e;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public x2()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/m;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->DnsDetectSearchDomains:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/m;->h:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
