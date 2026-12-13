.class public final Lc1/h;
.super Ljava/lang/Object;
.source "RoutingManager.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc1/h$a;,
        Lc1/h$b;,
        Lc1/h$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ae\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0012\n\u0002\u0008\u0006\u0018\u0000 72\u00020\u0001:\u0002>AB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005JO\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n2\u000c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\n2\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\r0\n2\u0006\u0010\u0010\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J+\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u000c\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u0019\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ%\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001f\u00a2\u0006\u0004\u0008\"\u0010#J\u0089\u0001\u0010,\u001a\u00020\u00112\u0018\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\r0\n0$2\u000c\u0010&\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n2\u000c\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020\r0\n2\u0018\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\r0\n0$2\u000c\u0010)\u001a\u0008\u0012\u0004\u0012\u00020\u00170\n2\u000c\u0010*\u001a\u0008\u0012\u0004\u0012\u00020\u00170\n2\u000c\u0010+\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\nH\u0002\u00a2\u0006\u0004\u0008,\u0010-J\u0091\u0001\u0010.\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\r0\n0$2\u000c\u0010&\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n2\u000c\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020\r0\n2\u0018\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\r0\n0$2\u000c\u0010)\u001a\u0008\u0012\u0004\u0012\u00020\u00170\n2\u000c\u0010*\u001a\u0008\u0012\u0004\u0012\u00020\u00170\n2\u000c\u0010+\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\nH\u0002\u00a2\u0006\u0004\u0008.\u0010/J\u0017\u00101\u001a\u00020\u00142\u0006\u00100\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u00081\u00102JO\u00107\u001a>\u0012\u0004\u0012\u00020\u0017\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r04j\u0008\u0012\u0004\u0012\u00020\r`503j\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r04j\u0008\u0012\u0004\u0012\u00020\r`5`6*\u00020\u0008H\u0002\u00a2\u0006\u0004\u00087\u00108J\u001f\u00109\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n*\u0008\u0012\u0004\u0012\u00020\u000b0\nH\u0002\u00a2\u0006\u0004\u00089\u0010:J-\u0010<\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n*\u0008\u0012\u0004\u0012\u00020\u000b0\n2\u000c\u0010;\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\nH\u0002\u00a2\u0006\u0004\u0008<\u0010=R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u0010?R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008A\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008E\u0010FR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008I\u0010JR\u0014\u0010O\u001a\u00020L8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008M\u0010NR\u0014\u0010R\u001a\u00020P8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008.\u0010QR\u0014\u0010U\u001a\u00020S8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010TR\u0016\u0010X\u001a\u0004\u0018\u00010\r8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008V\u0010WR\u0014\u0010\\\u001a\u00020Y8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008Z\u0010[R\u0014\u0010^\u001a\u00020Y8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008]\u0010[\u00a8\u0006_"
    }
    d2 = {
        "Lc1/h;",
        "",
        "Lt3/a;",
        "fsAdapter",
        "<init>",
        "(Lt3/a;)V",
        "Lc1/g;",
        "strategy",
        "LW2/a;",
        "excludedApps",
        "",
        "LN0/b;",
        "redirectRules",
        "",
        "ipv4NetworksToExclude",
        "ipv6NetworksToExclude",
        "excludedForQuicApps",
        "",
        "p",
        "(Lc1/g;LW2/a;Ljava/util/List;Ljava/util/List;Ljava/util/List;LW2/a;)Z",
        "Lm6/E;",
        "q",
        "()V",
        "",
        "fd",
        "Lkotlin/Function0;",
        "processBeforeMakeSocketTransparent",
        "n",
        "(ILc1/g;LB6/a;)Z",
        "activeIPv6NetworkInterfaceExists",
        "ipv6FilteringEnabled",
        "Lcom/adguard/android/storage/RoutingMode;",
        "routingMode",
        "Lc1/h$b;",
        "g",
        "(ZZLcom/adguard/android/storage/RoutingMode;)Lc1/h$b;",
        "",
        "excludedUidsWithPackageNames",
        "dnsRedirectRules",
        "networksToExclude",
        "excludedForQuicUidsWithPackageNames",
        "quicPorts",
        "redirectPorts",
        "suitableRedirectRulesExceptDns",
        "o",
        "(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z",
        "f",
        "(Lc1/g;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z",
        "command",
        "r",
        "(Ljava/lang/String;)V",
        "Ljava/util/HashMap;",
        "Ljava/util/ArrayList;",
        "Lkotlin/collections/ArrayList;",
        "Lkotlin/collections/HashMap;",
        "h",
        "(LW2/a;)Ljava/util/HashMap;",
        "i",
        "(Ljava/util/List;)Ljava/util/List;",
        "rulesToExcept",
        "j",
        "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;",
        "a",
        "Lt3/a;",
        "Lc1/i;",
        "b",
        "Lc1/i;",
        "supporterKit",
        "Lc1/a;",
        "c",
        "Lc1/a;",
        "ipv4RoutingSupporter",
        "Lc1/f;",
        "d",
        "Lc1/f;",
        "ipv6RoutingResetSupporter",
        "Lc1/b;",
        "e",
        "Lc1/b;",
        "ipv6RoutingDisableSupporter",
        "Lc1/c;",
        "Lc1/c;",
        "ipv6RoutingOverNatSupporter",
        "Lc1/e;",
        "Lc1/e;",
        "ipv6RoutingOverTransparentProxySupporter",
        "k",
        "()Ljava/lang/String;",
        "initTransparentSocketBinaryFilePath",
        "",
        "l",
        "()[B",
        "ip6tablesExecutableFileCode",
        "m",
        "iptablesExecutableFileCode",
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
.field public static final h:Lc1/h$a;

.field public static final i:LF2/n;


# instance fields
.field public final a:Lt3/a;

.field public final b:Lc1/i;

.field public final c:Lc1/a;

.field public final d:Lc1/f;

.field public final e:Lc1/b;

.field public final f:Lc1/c;

.field public final g:Lc1/e;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lc1/h$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lc1/h$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lc1/h;->h:Lc1/h$a;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, Lc1/h;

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
    sput-object v0, Lc1/h;->i:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lt3/a;)V
    .locals 7

    .line 1
    const-string v0, "fsAdapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lc1/h;->a:Lt3/a;

    .line 10
    .line 11
    new-instance v2, Lc1/i;

    .line 12
    .line 13
    sget-object v3, Lc1/h;->i:LF2/n;

    .line 14
    .line 15
    new-instance v0, Lc1/h$n;

    .line 16
    .line 17
    invoke-direct {v0, p0}, Lc1/h$n;-><init>(Lc1/h;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {v2, v3, v0}, Lc1/i;-><init>(LF2/n;LB6/a;)V

    .line 21
    .line 22
    .line 23
    iput-object v2, p0, Lc1/h;->b:Lc1/i;

    .line 24
    .line 25
    new-instance v0, Lc1/a;

    .line 26
    .line 27
    new-instance v1, Lc1/h$d;

    .line 28
    .line 29
    invoke-direct {v1, p0}, Lc1/h$d;-><init>(Lc1/h;)V

    .line 30
    .line 31
    .line 32
    new-instance v4, Lc1/h$e;

    .line 33
    .line 34
    invoke-direct {v4, p0}, Lc1/h$e;-><init>(Lc1/h;)V

    .line 35
    .line 36
    .line 37
    new-instance v5, Lc1/h$f;

    .line 38
    .line 39
    invoke-direct {v5, p0}, Lc1/h$f;-><init>(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-direct {v0, v3, v1, v4, v5}, Lc1/a;-><init>(LF2/n;LB6/a;LB6/a;Lkotlin/jvm/functions/Function1;)V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lc1/h;->c:Lc1/a;

    .line 46
    .line 47
    new-instance v0, Lc1/f;

    .line 48
    .line 49
    new-instance v1, Lc1/h$k;

    .line 50
    .line 51
    invoke-direct {v1, p0}, Lc1/h$k;-><init>(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-direct {v0, v2, v3, v1}, Lc1/f;-><init>(Lc1/i;LF2/n;Lkotlin/jvm/functions/Function1;)V

    .line 55
    .line 56
    .line 57
    iput-object v0, p0, Lc1/h;->d:Lc1/f;

    .line 58
    .line 59
    new-instance v0, Lc1/b;

    .line 60
    .line 61
    new-instance v1, Lc1/h$g;

    .line 62
    .line 63
    invoke-direct {v1, p0}, Lc1/h$g;-><init>(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    invoke-direct {v0, v2, v3, v1}, Lc1/b;-><init>(Lc1/i;LF2/n;Lkotlin/jvm/functions/Function1;)V

    .line 67
    .line 68
    .line 69
    iput-object v0, p0, Lc1/h;->e:Lc1/b;

    .line 70
    .line 71
    new-instance v0, Lc1/c;

    .line 72
    .line 73
    new-instance v1, Lc1/h$h;

    .line 74
    .line 75
    invoke-direct {v1, p0}, Lc1/h$h;-><init>(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    invoke-direct {v0, v2, v3, v1}, Lc1/c;-><init>(Lc1/i;LF2/n;Lkotlin/jvm/functions/Function1;)V

    .line 79
    .line 80
    .line 81
    iput-object v0, p0, Lc1/h;->f:Lc1/c;

    .line 82
    .line 83
    new-instance v0, Lc1/e;

    .line 84
    .line 85
    new-instance v5, Lc1/h$i;

    .line 86
    .line 87
    invoke-direct {v5, p0}, Lc1/h$i;-><init>(Lc1/h;)V

    .line 88
    .line 89
    .line 90
    new-instance v6, Lc1/h$j;

    .line 91
    .line 92
    invoke-direct {v6, p0}, Lc1/h$j;-><init>(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    move-object v1, v0

    .line 96
    move-object v4, p1

    .line 97
    invoke-direct/range {v1 .. v6}, Lc1/e;-><init>(Lc1/i;LF2/n;Lt3/a;LB6/a;Lkotlin/jvm/functions/Function1;)V

    .line 98
    .line 99
    .line 100
    iput-object v0, p0, Lc1/h;->g:Lc1/e;

    .line 101
    .line 102
    return-void
.end method

.method public static final synthetic a(Lc1/h;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lc1/h;->k()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(Lc1/h;)[B
    .locals 0

    .line 1
    invoke-virtual {p0}, Lc1/h;->l()[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c(Lc1/h;)[B
    .locals 0

    .line 1
    invoke-virtual {p0}, Lc1/h;->m()[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic d()LF2/n;
    .locals 1

    .line 1
    sget-object v0, Lc1/h;->i:LF2/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic e(Lc1/h;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lc1/h;->r(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final f(Lc1/g;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc1/g;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "+",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;",
            "Ljava/util/List<",
            "LN0/b;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "+",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/util/List<",
            "LN0/b;",
            ">;)Z"
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    sget-object v1, Lc1/h;->i:LF2/n;

    .line 3
    .line 4
    invoke-virtual {p1}, Lc1/g;->getExplanation()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    new-instance v3, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v4, "Request \'apply an IPV6 routing strategy\' received, strategy: "

    .line 14
    .line 15
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-interface {v1, v2}, LF2/n;->info(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    sget-object v1, Lc1/h$c;->a:[I

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    aget v1, v1, v2

    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    const/4 v3, 0x0

    .line 38
    if-eq v1, v2, :cond_5

    .line 39
    .line 40
    const/4 v4, 0x2

    .line 41
    if-eq v1, v4, :cond_4

    .line 42
    .line 43
    const/4 v2, 0x3

    .line 44
    if-eq v1, v2, :cond_2

    .line 45
    .line 46
    const/4 v2, 0x4

    .line 47
    if-ne v1, v2, :cond_1

    .line 48
    .line 49
    iget-object v1, v0, Lc1/h;->d:Lc1/f;

    .line 50
    .line 51
    invoke-virtual {v1}, Lc1/f;->a()Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-nez v1, :cond_0

    .line 56
    .line 57
    return v3

    .line 58
    :cond_0
    iget-object v4, v0, Lc1/h;->f:Lc1/c;

    .line 59
    .line 60
    move-object v5, p2

    .line 61
    move-object v6, p3

    .line 62
    move-object/from16 v7, p4

    .line 63
    .line 64
    move-object/from16 v8, p5

    .line 65
    .line 66
    move-object/from16 v9, p6

    .line 67
    .line 68
    move-object/from16 v10, p7

    .line 69
    .line 70
    move-object/from16 v11, p8

    .line 71
    .line 72
    invoke-virtual/range {v4 .. v11}, Lc1/c;->f(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    goto :goto_0

    .line 77
    :cond_1
    new-instance v1, Lm6/l;

    .line 78
    .line 79
    invoke-direct {v1}, Lm6/l;-><init>()V

    .line 80
    .line 81
    .line 82
    throw v1

    .line 83
    :cond_2
    iget-object v1, v0, Lc1/h;->d:Lc1/f;

    .line 84
    .line 85
    invoke-virtual {v1}, Lc1/f;->a()Z

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-nez v1, :cond_3

    .line 90
    .line 91
    return v3

    .line 92
    :cond_3
    iget-object v4, v0, Lc1/h;->g:Lc1/e;

    .line 93
    .line 94
    move-object v5, p2

    .line 95
    move-object v6, p3

    .line 96
    move-object/from16 v7, p4

    .line 97
    .line 98
    move-object/from16 v8, p5

    .line 99
    .line 100
    move-object/from16 v9, p6

    .line 101
    .line 102
    move-object/from16 v10, p7

    .line 103
    .line 104
    move-object/from16 v11, p8

    .line 105
    .line 106
    invoke-virtual/range {v4 .. v11}, Lc1/e;->h(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    goto :goto_0

    .line 111
    :cond_4
    return v2

    .line 112
    :cond_5
    iget-object v1, v0, Lc1/h;->d:Lc1/f;

    .line 113
    .line 114
    invoke-virtual {v1}, Lc1/f;->a()Z

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    if-nez v1, :cond_6

    .line 119
    .line 120
    return v3

    .line 121
    :cond_6
    iget-object v1, v0, Lc1/h;->e:Lc1/b;

    .line 122
    .line 123
    invoke-virtual {v1}, Lc1/b;->a()Z

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    :goto_0
    return v1
.end method

.method public final g(ZZLcom/adguard/android/storage/RoutingMode;)Lc1/h$b;
    .locals 1

    .line 1
    const-string v0, "routingMode"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/storage/RoutingMode;->AutoProxy:Lcom/adguard/android/storage/RoutingMode;

    .line 7
    .line 8
    if-eq p3, v0, :cond_0

    .line 9
    .line 10
    sget-object p1, Lc1/g;->DoNothing:Lc1/g;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    if-nez p2, :cond_1

    .line 14
    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    sget-object p1, Lc1/g;->DisableRouting:Lc1/g;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    if-nez p2, :cond_2

    .line 21
    .line 22
    sget-object p1, Lc1/g;->DoNothing:Lc1/g;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_2
    if-nez p1, :cond_3

    .line 26
    .line 27
    sget-object p1, Lc1/g;->DoNothing:Lc1/g;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_3
    iget-object p1, p0, Lc1/h;->b:Lc1/i;

    .line 31
    .line 32
    invoke-virtual {p1}, Lc1/i;->c()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_4

    .line 37
    .line 38
    sget-object p1, Lc1/g;->RouteUsingNatTable:Lc1/g;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_4
    sget-object p1, Lc1/g;->RouteUsingTransparentProxy:Lc1/g;

    .line 42
    .line 43
    :goto_0
    new-instance p2, Lc1/h$b;

    .line 44
    .line 45
    invoke-direct {p2, p1}, Lc1/h$b;-><init>(Lc1/g;)V

    .line 46
    .line 47
    .line 48
    return-object p2
.end method

.method public final h(LW2/a;)Ljava/util/HashMap;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LW2/a;",
            ")",
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LW2/a;->a()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/util/Map$Entry;

    .line 29
    .line 30
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Ljava/lang/String;

    .line 35
    .line 36
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Ljava/lang/Number;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    if-nez v3, :cond_0

    .line 55
    .line 56
    new-instance v3, Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-interface {v0, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    :cond_0
    check-cast v3, Ljava/util/ArrayList;

    .line 65
    .line 66
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    return-object v0
.end method

.method public final i(Ljava/util/List;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LN0/b;",
            ">;)",
            "Ljava/util/List<",
            "LN0/b;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_3

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    move-object v2, v1

    .line 21
    check-cast v2, LN0/b;

    .line 22
    .line 23
    invoke-virtual {v2}, LN0/b;->e()Lcom/adguard/corelibs/network/Protocol;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    sget-object v4, Lcom/adguard/corelibs/network/Protocol;->UDP:Lcom/adguard/corelibs/network/Protocol;

    .line 28
    .line 29
    if-eq v3, v4, :cond_1

    .line 30
    .line 31
    invoke-virtual {v2}, LN0/b;->e()Lcom/adguard/corelibs/network/Protocol;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    sget-object v4, Lcom/adguard/corelibs/network/Protocol;->TCP:Lcom/adguard/corelibs/network/Protocol;

    .line 36
    .line 37
    if-eq v3, v4, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-virtual {v2}, LN0/b;->f()Ljava/net/InetSocketAddress;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    if-eqz v3, :cond_0

    .line 45
    .line 46
    invoke-virtual {v3}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    if-eqz v3, :cond_0

    .line 51
    .line 52
    invoke-virtual {v3}, Ljava/net/InetAddress;->isLinkLocalAddress()Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-nez v3, :cond_0

    .line 57
    .line 58
    invoke-virtual {v2}, LN0/b;->d()Lo1/o;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-virtual {v3}, Lo1/o;->b()I

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    const/16 v4, 0x35

    .line 67
    .line 68
    if-ne v3, v4, :cond_0

    .line 69
    .line 70
    invoke-virtual {v2}, LN0/b;->d()Lo1/o;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v2}, Lo1/o;->c()I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-eq v2, v4, :cond_2

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_3
    return-object v0
.end method

.method public final j(Ljava/util/List;Ljava/util/List;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LN0/b;",
            ">;",
            "Ljava/util/List<",
            "LN0/b;",
            ">;)",
            "Ljava/util/List<",
            "LN0/b;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_3

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    move-object v2, v1

    .line 21
    check-cast v2, LN0/b;

    .line 22
    .line 23
    invoke-interface {p2, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    invoke-virtual {v2}, LN0/b;->e()Lcom/adguard/corelibs/network/Protocol;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    sget-object v4, Lcom/adguard/corelibs/network/Protocol;->TCP:Lcom/adguard/corelibs/network/Protocol;

    .line 35
    .line 36
    if-eq v3, v4, :cond_2

    .line 37
    .line 38
    invoke-virtual {v2}, LN0/b;->e()Lcom/adguard/corelibs/network/Protocol;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    sget-object v4, Lcom/adguard/corelibs/network/Protocol;->UDP:Lcom/adguard/corelibs/network/Protocol;

    .line 43
    .line 44
    if-eq v3, v4, :cond_2

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    invoke-virtual {v2}, LN0/b;->f()Ljava/net/InetSocketAddress;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    if-eqz v2, :cond_0

    .line 52
    .line 53
    invoke-virtual {v2}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    if-eqz v2, :cond_0

    .line 58
    .line 59
    invoke-virtual {v2}, Ljava/net/InetAddress;->isLinkLocalAddress()Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-nez v2, :cond_0

    .line 64
    .line 65
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    return-object v0
.end method

.method public final k()Ljava/lang/String;
    .locals 6

    .line 1
    sget-object v0, Landroid/os/Build;->CPU_ABI:Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "/init_transparent_socket/"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v2, "/init_socket"

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Lc1/h;->a:Lt3/a;

    .line 26
    .line 27
    invoke-interface {v2}, Lo3/a;->q()Lo3/c;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-interface {v2, v1}, Lo3/c;->b(Ljava/lang/String;)Lo3/c;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-interface {v1}, Lo3/c;->a()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    iget-object v3, p0, Lc1/h;->a:Lt3/a;

    .line 40
    .line 41
    invoke-interface {v3, v1}, Lo3/a;->r(Lo3/c;)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    const/4 v4, 0x0

    .line 46
    if-eqz v3, :cond_0

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    move-object v2, v4

    .line 50
    :goto_0
    if-eqz v2, :cond_1

    .line 51
    .line 52
    return-object v2

    .line 53
    :cond_1
    sget-object v2, Lt4/b;->a:Lt4/b;

    .line 54
    .line 55
    new-instance v3, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v5, "/preset/routes_equipment/init_transparent_socket/"

    .line 61
    .line 62
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string v5, "/adguard_ipv6_proxy_init"

    .line 69
    .line 70
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-virtual {v2, v3}, Lt4/p;->b(Ljava/lang/String;)[B

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    if-nez v2, :cond_2

    .line 82
    .line 83
    sget-object v1, Lc1/h;->i:LF2/n;

    .line 84
    .line 85
    new-instance v2, Ljava/lang/StringBuilder;

    .line 86
    .line 87
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 88
    .line 89
    .line 90
    const-string v3, "The \'adguard_ipv6_proxy_init\' file has not been found, the \'"

    .line 91
    .line 92
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string v0, "\' arch is not supported yet"

    .line 99
    .line 100
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-interface {v1, v0}, LF2/n;->error(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    return-object v4

    .line 111
    :cond_2
    iget-object v0, p0, Lc1/h;->a:Lt3/a;

    .line 112
    .line 113
    invoke-interface {v0, v1, v2}, Lo3/a;->o(Lo3/c;[B)Z

    .line 114
    .line 115
    .line 116
    invoke-interface {v1}, Lo3/c;->a()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    return-object v0
.end method

.method public final l()[B
    .locals 2

    .line 1
    sget-object v0, Lt4/b;->a:Lt4/b;

    .line 2
    .line 3
    const-string v1, "/preset/routes_equipment/ip6tables"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lt4/p;->b(Ljava/lang/String;)[B

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    new-array v0, v0, [B

    .line 13
    .line 14
    :cond_0
    return-object v0
.end method

.method public final m()[B
    .locals 2

    .line 1
    sget-object v0, Lt4/b;->a:Lt4/b;

    .line 2
    .line 3
    const-string v1, "/preset/routes_equipment/iptables"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lt4/p;->b(Ljava/lang/String;)[B

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    new-array v0, v0, [B

    .line 13
    .line 14
    :cond_0
    return-object v0
.end method

.method public final n(ILc1/g;LB6/a;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lc1/g;",
            "LB6/a<",
            "Lm6/E;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "strategy"

    .line 2
    .line 3
    .line 4
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "processBeforeMakeSocketTransparent"

    .line 8
    .line 9
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sget-object v0, Lc1/g;->RouteUsingTransparentProxy:Lc1/g;

    .line 13
    .line 14
    if-eq p2, v0, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    return p1

    .line 18
    :cond_0
    iget-object p2, p0, Lc1/h;->g:Lc1/e;

    .line 19
    .line 20
    invoke-virtual {p2, p1, p3}, Lc1/e;->l(ILB6/a;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    return p1
.end method

.method public final o(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "+",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;",
            "Ljava/util/List<",
            "LN0/b;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "+",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/util/List<",
            "LN0/b;",
            ">;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lc1/h;->c:Lc1/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lc1/a;->k()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    iget-object v0, p0, Lc1/h;->c:Lc1/a;

    .line 12
    .line 13
    move-object v1, p1

    .line 14
    move-object v2, p2

    .line 15
    move-object v3, p3

    .line 16
    move-object v4, p4

    .line 17
    move-object v5, p5

    .line 18
    move-object v6, p6

    .line 19
    move-object v7, p7

    .line 20
    invoke-virtual/range {v0 .. v7}, Lc1/a;->h(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    return p1
.end method

.method public final p(Lc1/g;LW2/a;Ljava/util/List;Ljava/util/List;Ljava/util/List;LW2/a;)Z
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc1/g;",
            "LW2/a;",
            "Ljava/util/List<",
            "LN0/b;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "LW2/a;",
            ")Z"
        }
    .end annotation

    .line 1
    move-object/from16 v9, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    move-object/from16 v1, p3

    .line 6
    .line 7
    move-object/from16 v2, p6

    .line 8
    .line 9
    const-string/jumbo v3, "strategy"

    .line 10
    .line 11
    .line 12
    move-object/from16 v8, p1

    .line 13
    .line 14
    invoke-static {v8, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v3, "excludedApps"

    .line 18
    .line 19
    invoke-static {v0, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v3, "redirectRules"

    .line 23
    .line 24
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v3, "ipv4NetworksToExclude"

    .line 28
    .line 29
    move-object/from16 v4, p4

    .line 30
    .line 31
    invoke-static {v4, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string v3, "ipv6NetworksToExclude"

    .line 35
    .line 36
    move-object/from16 v10, p5

    .line 37
    .line 38
    invoke-static {v10, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v3, "excludedForQuicApps"

    .line 42
    .line 43
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    sget-object v3, Lc1/h;->i:LF2/n;

    .line 47
    .line 48
    const-string v5, "Request \'reset and configure system routes\' received"

    .line 49
    .line 50
    invoke-interface {v3, v5}, LF2/n;->info(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v9, v0}, Lc1/h;->h(LW2/a;)Ljava/util/HashMap;

    .line 54
    .line 55
    .line 56
    move-result-object v11

    .line 57
    invoke-virtual {v9, v1}, Lc1/h;->i(Ljava/util/List;)Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v12

    .line 61
    invoke-virtual {v9, v2}, Lc1/h;->h(LW2/a;)Ljava/util/HashMap;

    .line 62
    .line 63
    .line 64
    move-result-object v13

    .line 65
    const/16 v0, 0x50

    .line 66
    .line 67
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    const/16 v2, 0x1bb

    .line 72
    .line 73
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    filled-new-array {v0, v2}, [Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-static {v0}, Ln6/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object v14

    .line 85
    invoke-virtual {v9, v1, v12}, Lc1/h;->j(Ljava/util/List;Ljava/util/List;)Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    new-instance v15, Ljava/util/ArrayList;

    .line 90
    .line 91
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 92
    .line 93
    .line 94
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-eqz v1, :cond_1

    .line 103
    .line 104
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    move-object v2, v1

    .line 109
    check-cast v2, LN0/b;

    .line 110
    .line 111
    invoke-virtual {v2}, LN0/b;->e()Lcom/adguard/corelibs/network/Protocol;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    sget-object v3, Lcom/adguard/corelibs/network/Protocol;->TCP:Lcom/adguard/corelibs/network/Protocol;

    .line 116
    .line 117
    if-ne v2, v3, :cond_0

    .line 118
    .line 119
    invoke-interface {v15, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 124
    .line 125
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 126
    .line 127
    .line 128
    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    :cond_2
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    const/4 v3, 0x0

    .line 137
    if-eqz v2, :cond_4

    .line 138
    .line 139
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    check-cast v2, LN0/b;

    .line 144
    .line 145
    invoke-virtual {v2}, LN0/b;->f()Ljava/net/InetSocketAddress;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    if-eqz v2, :cond_3

    .line 150
    .line 151
    invoke-virtual {v2}, Ljava/net/InetSocketAddress;->getPort()I

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    :cond_3
    if-eqz v3, :cond_2

    .line 160
    .line 161
    invoke-interface {v0, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    goto :goto_1

    .line 165
    :cond_4
    new-instance v1, Ljava/util/ArrayList;

    .line 166
    .line 167
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 168
    .line 169
    .line 170
    invoke-interface {v15}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    :cond_5
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 175
    .line 176
    .line 177
    move-result v5

    .line 178
    if-eqz v5, :cond_7

    .line 179
    .line 180
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    check-cast v5, LN0/b;

    .line 185
    .line 186
    invoke-virtual {v5}, LN0/b;->f()Ljava/net/InetSocketAddress;

    .line 187
    .line 188
    .line 189
    move-result-object v5

    .line 190
    if-eqz v5, :cond_6

    .line 191
    .line 192
    invoke-virtual {v5}, Ljava/net/InetSocketAddress;->getPort()I

    .line 193
    .line 194
    .line 195
    move-result v5

    .line 196
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 197
    .line 198
    .line 199
    move-result-object v5

    .line 200
    goto :goto_3

    .line 201
    :cond_6
    move-object v5, v3

    .line 202
    :goto_3
    if-eqz v5, :cond_5

    .line 203
    .line 204
    invoke-interface {v1, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    goto :goto_2

    .line 208
    :cond_7
    invoke-static {v0, v1}, Ln6/q;->H0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 209
    .line 210
    .line 211
    move-result-object v16

    .line 212
    move-object/from16 v0, p0

    .line 213
    .line 214
    move-object v1, v11

    .line 215
    move-object v2, v12

    .line 216
    move-object/from16 v3, p4

    .line 217
    .line 218
    move-object v4, v13

    .line 219
    move-object v5, v14

    .line 220
    move-object/from16 v6, v16

    .line 221
    .line 222
    move-object v7, v15

    .line 223
    invoke-virtual/range {v0 .. v7}, Lc1/h;->o(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z

    .line 224
    .line 225
    .line 226
    move-result v0

    .line 227
    const/16 v17, 0x0

    .line 228
    .line 229
    if-nez v0, :cond_8

    .line 230
    .line 231
    return v17

    .line 232
    :cond_8
    move-object/from16 v0, p0

    .line 233
    .line 234
    move-object/from16 v1, p1

    .line 235
    .line 236
    move-object v2, v11

    .line 237
    move-object v3, v12

    .line 238
    move-object/from16 v4, p5

    .line 239
    .line 240
    move-object v5, v13

    .line 241
    move-object v6, v14

    .line 242
    move-object/from16 v7, v16

    .line 243
    .line 244
    move-object v8, v15

    .line 245
    invoke-virtual/range {v0 .. v8}, Lc1/h;->f(Lc1/g;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z

    .line 246
    .line 247
    .line 248
    move-result v0

    .line 249
    if-nez v0, :cond_9

    .line 250
    .line 251
    return v17

    .line 252
    :cond_9
    sget-object v0, Lc1/h;->i:LF2/n;

    .line 253
    .line 254
    const-string v1, "System routes have been configured successfully"

    .line 255
    .line 256
    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    const/4 v0, 0x1

    .line 260
    return v0
.end method

.method public final q()V
    .locals 1

    .line 1
    iget-object v0, p0, Lc1/h;->c:Lc1/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lc1/a;->k()Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lc1/h;->d:Lc1/f;

    .line 7
    .line 8
    invoke-virtual {v0}, Lc1/f;->a()Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final r(Ljava/lang/String;)V
    .locals 4

    .line 1
    sget-object v0, Lc1/h;->i:LF2/n;

    .line 2
    .line 3
    :try_start_0
    sget-object v1, LE4/e;->a:LE4/e;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, LE4/e;->b(Ljava/lang/String;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lc1/h$l;->e:Lc1/h$l;

    .line 10
    .line 11
    new-instance v3, Lc1/h$m;

    .line 12
    .line 13
    invoke-direct {v3, p1, v1}, Lc1/h$m;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v2, v3}, LX2/b;->a(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    new-instance v2, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v3, "Failed to run command "

    .line 27
    .line 28
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-interface {v0, p1, v1}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    :goto_0
    return-void
.end method
