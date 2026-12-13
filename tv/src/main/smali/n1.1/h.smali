.class public final Ln1/h;
.super Ljava/lang/Object;
.source "NativeStackEventsListener.kt"

# interfaces
.implements Lcom/adguard/corelibs/tcpip/NativeTcpIpStackListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ln1/h$a;,
        Ln1/h$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u001d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0000\u0018\u0000 C2\u00020\u0001:\u000236BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\'\u0010!\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u001f\u0010#\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008#\u0010\u001bJ\u0017\u0010$\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008$\u0010\u001eJ\'\u0010%\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008%\u0010\"J?\u00100\u001a\u00020/2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\u0006\u0010.\u001a\u00020-H\u0002\u00a2\u0006\u0004\u00080\u00101J?\u00102\u001a\u00020/2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\u0006\u0010.\u001a\u00020-H\u0002\u00a2\u0006\u0004\u00082\u00101J?\u00103\u001a\u00020/2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\u0006\u0010.\u001a\u00020-H\u0002\u00a2\u0006\u0004\u00083\u00101J1\u00106\u001a\u0004\u0018\u00010/2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010)\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\u0006\u00105\u001a\u000204H\u0002\u00a2\u0006\u0004\u00086\u00107J)\u00108\u001a\u0004\u0018\u00010/2\u0006\u0010)\u001a\u00020(2\u0006\u0010\'\u001a\u00020&2\u0006\u00105\u001a\u000204H\u0002\u00a2\u0006\u0004\u00088\u00109J7\u0010;\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\'\u001a\u00020&2\u0006\u0010)\u001a\u00020*2\u0006\u0010.\u001a\u00020-2\u0006\u0010:\u001a\u00020/H\u0002\u00a2\u0006\u0004\u0008;\u0010<J/\u0010=\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010,\u001a\u00020*2\u0006\u0010)\u001a\u00020*2\u0006\u0010:\u001a\u00020/H\u0002\u00a2\u0006\u0004\u0008=\u0010>J\'\u0010?\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020-2\u0006\u0010\'\u001a\u00020&2\u0006\u0010:\u001a\u00020/H\u0002\u00a2\u0006\u0004\u0008?\u0010@J\u001f\u0010A\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\'\u001a\u00020&H\u0002\u00a2\u0006\u0004\u0008A\u0010BJ\'\u0010C\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008C\u0010\"J\u0017\u0010D\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008D\u0010\u001eJ\u0017\u0010E\u001a\u00020-2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008E\u0010FJ+\u0010H\u001a\u0004\u0018\u00010\u0007*\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010G\u001a\u00020(2\u0006\u0010\'\u001a\u00020&H\u0002\u00a2\u0006\u0004\u0008H\u0010IR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u0010JR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00086\u0010KR\u001a\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u0010LR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u0010MR\u0014\u0010\u000c\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00080\u0010NR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008H\u0010OR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008E\u0010PR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008;\u0010QR8\u0010V\u001a&\u0012\u0004\u0012\u00020\u0015\u0012\u0008\u0012\u00060\u0015j\u0002`S0Rj\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0008\u0012\u00060\u0015j\u0002`S`T8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008?\u0010UR \u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020X0W8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008A\u0010YR \u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020[0W8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008D\u0010Y\u00a8\u0006]"
    }
    d2 = {
        "Ln1/h;",
        "Lcom/adguard/corelibs/tcpip/NativeTcpIpStackListener;",
        "Lr/c;",
        "connectionsManager",
        "Ln1/b;",
        "connectionFilter",
        "",
        "LN0/b;",
        "networkRules",
        "LN0/f;",
        "permissionsChecker",
        "LW2/a;",
        "bypassQuicPackageExclusions",
        "LE/l;",
        "filteringLogManager",
        "LF/x;",
        "firewallManager",
        "LW0/d;",
        "statisticsManager",
        "<init>",
        "(Lr/c;Ln1/b;Ljava/util/List;LN0/f;LW2/a;LE/l;LF/x;LW0/d;)V",
        "",
        "id",
        "Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;",
        "info",
        "Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;",
        "onTcpConnectRequest",
        "(JLcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;)Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;",
        "Lm6/E;",
        "onTcpClosed",
        "(J)V",
        "bytesSent",
        "bytesReceived",
        "onTcpStatistics",
        "(JJJ)V",
        "onUdpConnectRequest",
        "onUdpClosed",
        "onUdpStatistics",
        "Lcom/adguard/corelibs/network/Protocol;",
        "protocol",
        "Ljava/net/InetSocketAddress;",
        "destAddress",
        "",
        "destAddressAsString",
        "packageName",
        "Lcom/adguard/corelibs/proxy/ConnectionInfo;",
        "connectionInfo",
        "Ln1/i;",
        "e",
        "(JLcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ln1/i;",
        "d",
        "a",
        "",
        "throughOutboundProxy",
        "b",
        "(JLjava/lang/String;Ljava/lang/String;Z)Ln1/i;",
        "c",
        "(Ljava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;Z)Ln1/i;",
        "strategy",
        "h",
        "(JLcom/adguard/corelibs/network/Protocol;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;Ln1/i;)V",
        "m",
        "(JLjava/lang/String;Ljava/lang/String;Ln1/i;)V",
        "i",
        "(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;Ln1/i;)V",
        "j",
        "(JLcom/adguard/corelibs/network/Protocol;)V",
        "l",
        "k",
        "g",
        "(Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;)Lcom/adguard/corelibs/proxy/ConnectionInfo;",
        "remoteAddress",
        "f",
        "(Ljava/util/List;Ljava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;)LN0/b;",
        "Lr/c;",
        "Ln1/b;",
        "Ljava/util/List;",
        "LN0/f;",
        "LW2/a;",
        "LE/l;",
        "LF/x;",
        "LW0/d;",
        "Ljava/util/HashMap;",
        "Lcom/adguard/android/management/statistics/StatisticsId;",
        "Lkotlin/collections/HashMap;",
        "Ljava/util/HashMap;",
        "connectionIdsWithStatisticsIds",
        "Ljava/util/concurrent/ConcurrentHashMap;",
        "Ln1/h$b;",
        "Ljava/util/concurrent/ConcurrentHashMap;",
        "connectionIdsWithStatistics",
        "Lcom/adguard/filter/NativeFilterRule;",
        "whitelistedByRuleConnectionUIDs",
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
.field public static final l:Ln1/h$a;

.field public static final m:LF2/n;


# instance fields
.field public final a:Lr/c;

.field public final b:Ln1/b;

.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LN0/b;",
            ">;"
        }
    .end annotation
.end field

.field public final d:LN0/f;

.field public final e:LW2/a;

.field public final f:LE/l;

.field public final g:LF/x;

.field public final h:LW0/d;

.field public final i:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public final j:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/Long;",
            "Ln1/h$b;",
            ">;"
        }
    .end annotation
.end field

.field public final k:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/Long;",
            "Lcom/adguard/filter/NativeFilterRule;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ln1/h$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ln1/h$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ln1/h;->l:Ln1/h$a;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, Ln1/h;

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
    sput-object v0, Ln1/h;->m:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lr/c;Ln1/b;Ljava/util/List;LN0/f;LW2/a;LE/l;LF/x;LW0/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr/c;",
            "Ln1/b;",
            "Ljava/util/List<",
            "LN0/b;",
            ">;",
            "LN0/f;",
            "LW2/a;",
            "LE/l;",
            "LF/x;",
            "LW0/d;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "connectionsManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "connectionFilter"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "networkRules"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "permissionsChecker"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "bypassQuicPackageExclusions"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "filteringLogManager"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "firewallManager"

    .line 32
    .line 33
    invoke-static {p7, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string/jumbo v0, "statisticsManager"

    .line 37
    .line 38
    .line 39
    invoke-static {p8, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, Ln1/h;->a:Lr/c;

    .line 46
    .line 47
    iput-object p2, p0, Ln1/h;->b:Ln1/b;

    .line 48
    .line 49
    iput-object p3, p0, Ln1/h;->c:Ljava/util/List;

    .line 50
    .line 51
    iput-object p4, p0, Ln1/h;->d:LN0/f;

    .line 52
    .line 53
    iput-object p5, p0, Ln1/h;->e:LW2/a;

    .line 54
    .line 55
    iput-object p6, p0, Ln1/h;->f:LE/l;

    .line 56
    .line 57
    iput-object p7, p0, Ln1/h;->g:LF/x;

    .line 58
    .line 59
    iput-object p8, p0, Ln1/h;->h:LW0/d;

    .line 60
    .line 61
    new-instance p1, Ljava/util/HashMap;

    .line 62
    .line 63
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object p1, p0, Ln1/h;->i:Ljava/util/HashMap;

    .line 67
    .line 68
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 69
    .line 70
    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 71
    .line 72
    .line 73
    iput-object p1, p0, Ln1/h;->j:Ljava/util/concurrent/ConcurrentHashMap;

    .line 74
    .line 75
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 76
    .line 77
    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 78
    .line 79
    .line 80
    iput-object p1, p0, Ln1/h;->k:Ljava/util/concurrent/ConcurrentHashMap;

    .line 81
    .line 82
    return-void
.end method


# virtual methods
.method public final a(JLcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ln1/i;
    .locals 8

    .line 1
    iget-object v0, p0, Ln1/h;->d:LN0/f;

    .line 2
    .line 3
    invoke-virtual {p7}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getUid()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0, v1}, LN0/f;->d(I)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const-string v1, "com.adguard.dns"

    .line 12
    .line 13
    invoke-static {p6, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0, p4, p3, v0}, Ln1/h;->c(Ljava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;Z)Ln1/i;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-nez p1, :cond_0

    .line 24
    .line 25
    sget-object p1, Ln1/i$g;->c:Ln1/i$g;

    .line 26
    .line 27
    :cond_0
    return-object p1

    .line 28
    :cond_1
    iget-object v1, p0, Ln1/h;->d:LN0/f;

    .line 29
    .line 30
    invoke-virtual {p7}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getUid()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    invoke-virtual {v1, v2}, LN0/f;->c(I)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    new-instance p1, Ln1/i$m;

    .line 41
    .line 42
    invoke-direct {p1, v0}, Ln1/i$m;-><init>(Z)V

    .line 43
    .line 44
    .line 45
    return-object p1

    .line 46
    :cond_2
    iget-object v1, p0, Ln1/h;->g:LF/x;

    .line 47
    .line 48
    invoke-virtual {p7}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getUid()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    invoke-interface {v1, v2}, LF/x;->a1(I)LF/A;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    instance-of v2, v1, LF/w;

    .line 57
    .line 58
    if-eqz v2, :cond_3

    .line 59
    .line 60
    new-instance p1, Ln1/i$j;

    .line 61
    .line 62
    invoke-virtual {p7}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getUid()I

    .line 63
    .line 64
    .line 65
    move-result p2

    .line 66
    check-cast v1, LF/w;

    .line 67
    .line 68
    invoke-direct {p1, p2, v1}, Ln1/i$j;-><init>(ILF/w;)V

    .line 69
    .line 70
    .line 71
    return-object p1

    .line 72
    :cond_3
    iget-object v1, p0, Ln1/h;->d:LN0/f;

    .line 73
    .line 74
    invoke-virtual {p7}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getUid()I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    invoke-static {p7}, Lg/b;->a(Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-virtual {v1, v2, v3}, LN0/f;->a(ILjava/lang/String;)Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-eqz v1, :cond_4

    .line 87
    .line 88
    new-instance p1, Ln1/i$a;

    .line 89
    .line 90
    invoke-direct {p1, v0}, Ln1/i$a;-><init>(Z)V

    .line 91
    .line 92
    .line 93
    return-object p1

    .line 94
    :cond_4
    invoke-virtual {p7}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getDstAddress()Ljava/net/InetSocketAddress;

    .line 95
    .line 96
    .line 97
    move-result-object p7

    .line 98
    if-nez p7, :cond_5

    .line 99
    .line 100
    new-instance p1, Ln1/i$i;

    .line 101
    .line 102
    invoke-direct {p1, v0}, Ln1/i$i;-><init>(Z)V

    .line 103
    .line 104
    .line 105
    return-object p1

    .line 106
    :cond_5
    move-object v2, p0

    .line 107
    move-wide v3, p1

    .line 108
    move-object v5, p5

    .line 109
    move-object v6, p6

    .line 110
    move v7, v0

    .line 111
    invoke-virtual/range {v2 .. v7}, Ln1/h;->b(JLjava/lang/String;Ljava/lang/String;Z)Ln1/i;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    if-eqz p1, :cond_6

    .line 116
    .line 117
    return-object p1

    .line 118
    :cond_6
    invoke-virtual {p0, p4, p3, v0}, Ln1/h;->c(Ljava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;Z)Ln1/i;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    if-eqz p1, :cond_7

    .line 123
    .line 124
    return-object p1

    .line 125
    :cond_7
    new-instance p1, Ln1/i$k;

    .line 126
    .line 127
    invoke-direct {p1, v0}, Ln1/i$k;-><init>(Z)V

    .line 128
    .line 129
    .line 130
    return-object p1
.end method

.method public final b(JLjava/lang/String;Ljava/lang/String;Z)Ln1/i;
    .locals 1

    .line 1
    iget-object v0, p0, Ln1/h;->b:Ln1/b;

    .line 2
    .line 3
    invoke-virtual {v0, p3, p4}, Ln1/b;->f(Ljava/lang/String;Ljava/lang/String;)Lcom/adguard/filter/NativeFilterRule;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    if-nez p3, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return-object p1

    .line 11
    :cond_0
    invoke-virtual {p3}, Lcom/adguard/filter/NativeFilterRule;->isBlockingRule()Z

    .line 12
    .line 13
    .line 14
    move-result p4

    .line 15
    if-nez p4, :cond_1

    .line 16
    .line 17
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object p2, p0, Ln1/h;->k:Ljava/util/concurrent/ConcurrentHashMap;

    .line 22
    .line 23
    invoke-interface {p2, p1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    new-instance p1, Ln1/i$h;

    .line 27
    .line 28
    invoke-direct {p1, p3, p5}, Ln1/i$h;-><init>(Lcom/adguard/filter/NativeFilterRule;Z)V

    .line 29
    .line 30
    .line 31
    return-object p1

    .line 32
    :cond_1
    new-instance p1, Ln1/i$d;

    .line 33
    .line 34
    invoke-direct {p1, p3}, Ln1/i$d;-><init>(Lcom/adguard/filter/NativeFilterRule;)V

    .line 35
    .line 36
    .line 37
    return-object p1
.end method

.method public final c(Ljava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;Z)Ln1/i;
    .locals 2

    .line 1
    iget-object v0, p0, Ln1/h;->c:Ljava/util/List;

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1, p2}, Ln1/h;->f(Ljava/util/List;Ljava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;)LN0/b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 p2, 0x0

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, LN0/b;->b()LN0/b$a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v0, p2

    .line 16
    :goto_0
    sget-object v1, LN0/b$a;->Redirect:LN0/b$a;

    .line 17
    .line 18
    if-ne v0, v1, :cond_1

    .line 19
    .line 20
    new-instance p2, Ln1/i$f;

    .line 21
    .line 22
    invoke-virtual {p1}, LN0/b;->f()Ljava/net/InetSocketAddress;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    xor-int/lit8 p3, p3, 0x1

    .line 27
    .line 28
    invoke-static {p1, p3}, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->redirect(Ljava/net/InetSocketAddress;Z)Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-string p3, "redirect(...)"

    .line 33
    .line 34
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-direct {p2, p1}, Ln1/i$f;-><init>(Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    return-object p2
.end method

.method public final d(JLcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ln1/i;
    .locals 2

    .line 1
    iget-object v0, p0, Ln1/h;->a:Lr/c;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lr/c;->n(I)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    sget-object p1, Ln1/i$l;->c:Ln1/i$l;

    .line 11
    .line 12
    return-object p1

    .line 13
    :cond_0
    invoke-virtual/range {p0 .. p7}, Ln1/h;->a(JLcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ln1/i;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final e(JLcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ln1/i;
    .locals 5

    .line 1
    iget-object v0, p0, Ln1/h;->a:Lr/c;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lr/c;->n(I)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    sget-object p1, Ln1/i$l;->c:Ln1/i$l;

    .line 11
    .line 12
    return-object p1

    .line 13
    :cond_0
    sget-object v0, Lcom/adguard/corelibs/network/Protocol;->UDP:Lcom/adguard/corelibs/network/Protocol;

    .line 14
    .line 15
    if-ne p3, v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p4}, Ljava/net/InetSocketAddress;->getPort()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/16 v2, 0x1bb

    .line 22
    .line 23
    if-ne v0, v2, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 v1, 0x0

    .line 27
    :goto_0
    iget-object v0, p0, Ln1/h;->d:LN0/f;

    .line 28
    .line 29
    invoke-virtual {p7}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getUid()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    invoke-virtual {v0, v2}, LN0/f;->d(I)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    sget-object v2, Lcom/adguard/corelibs/network/Protocol;->GQUIC:Lcom/adguard/corelibs/network/Protocol;

    .line 38
    .line 39
    if-eq p3, v2, :cond_6

    .line 40
    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_2
    sget-object v1, Lcom/adguard/corelibs/network/Protocol;->IQUIC:Lcom/adguard/corelibs/network/Protocol;

    .line 45
    .line 46
    if-ne p3, v1, :cond_c

    .line 47
    .line 48
    iget-object v1, p0, Ln1/h;->e:LW2/a;

    .line 49
    .line 50
    invoke-virtual {v1}, LW2/a;->a()Ljava/util/Map;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-interface {v1, p6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_c

    .line 59
    .line 60
    iget-object p1, p0, Ln1/h;->g:LF/x;

    .line 61
    .line 62
    invoke-virtual {p7}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getUid()I

    .line 63
    .line 64
    .line 65
    move-result p2

    .line 66
    invoke-interface {p1, p2}, LF/x;->a1(I)LF/A;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    instance-of p2, p1, LF/w;

    .line 71
    .line 72
    if-eqz p2, :cond_3

    .line 73
    .line 74
    new-instance p2, Ln1/i$j;

    .line 75
    .line 76
    invoke-virtual {p7}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getUid()I

    .line 77
    .line 78
    .line 79
    move-result p3

    .line 80
    check-cast p1, LF/w;

    .line 81
    .line 82
    invoke-direct {p2, p3, p1}, Ln1/i$j;-><init>(ILF/w;)V

    .line 83
    .line 84
    .line 85
    return-object p2

    .line 86
    :cond_3
    instance-of p2, p1, LF/v;

    .line 87
    .line 88
    if-eqz p2, :cond_4

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_4
    if-nez p1, :cond_5

    .line 92
    .line 93
    :goto_1
    new-instance p1, Ln1/i$e;

    .line 94
    .line 95
    invoke-direct {p1, p6, v0}, Ln1/i$e;-><init>(Ljava/lang/String;Z)V

    .line 96
    .line 97
    .line 98
    return-object p1

    .line 99
    :cond_5
    new-instance p1, Lm6/l;

    .line 100
    .line 101
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 102
    .line 103
    .line 104
    throw p1

    .line 105
    :cond_6
    :goto_2
    iget-object v3, p0, Ln1/h;->g:LF/x;

    .line 106
    .line 107
    invoke-virtual {p7}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getUid()I

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    invoke-interface {v3, v4}, LF/x;->a1(I)LF/A;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    instance-of v4, v3, LF/w;

    .line 116
    .line 117
    if-eqz v4, :cond_7

    .line 118
    .line 119
    new-instance p1, Ln1/i$j;

    .line 120
    .line 121
    invoke-virtual {p7}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getUid()I

    .line 122
    .line 123
    .line 124
    move-result p2

    .line 125
    check-cast v3, LF/w;

    .line 126
    .line 127
    invoke-direct {p1, p2, v3}, Ln1/i$j;-><init>(ILF/w;)V

    .line 128
    .line 129
    .line 130
    return-object p1

    .line 131
    :cond_7
    instance-of v4, v3, LF/v;

    .line 132
    .line 133
    if-eqz v4, :cond_8

    .line 134
    .line 135
    new-instance p1, Ln1/i$e;

    .line 136
    .line 137
    invoke-direct {p1, p6, v0}, Ln1/i$e;-><init>(Ljava/lang/String;Z)V

    .line 138
    .line 139
    .line 140
    return-object p1

    .line 141
    :cond_8
    if-nez v3, :cond_c

    .line 142
    .line 143
    iget-object v3, p0, Ln1/h;->g:LF/x;

    .line 144
    .line 145
    invoke-virtual {p7}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getUid()I

    .line 146
    .line 147
    .line 148
    move-result v4

    .line 149
    invoke-interface {v3, v4}, LF/x;->c1(I)Z

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    if-eqz v3, :cond_9

    .line 154
    .line 155
    new-instance p1, Ln1/i$e;

    .line 156
    .line 157
    invoke-direct {p1, p6, v0}, Ln1/i$e;-><init>(Ljava/lang/String;Z)V

    .line 158
    .line 159
    .line 160
    return-object p1

    .line 161
    :cond_9
    iget-object v3, p0, Ln1/h;->e:LW2/a;

    .line 162
    .line 163
    invoke-virtual {v3}, LW2/a;->a()Ljava/util/Map;

    .line 164
    .line 165
    .line 166
    move-result-object v3

    .line 167
    invoke-interface {v3, p6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v3

    .line 171
    if-eqz v3, :cond_a

    .line 172
    .line 173
    new-instance p1, Ln1/i$e;

    .line 174
    .line 175
    invoke-direct {p1, p6, v0}, Ln1/i$e;-><init>(Ljava/lang/String;Z)V

    .line 176
    .line 177
    .line 178
    return-object p1

    .line 179
    :cond_a
    if-ne p3, v2, :cond_b

    .line 180
    .line 181
    sget-object p1, Ln1/i$b;->c:Ln1/i$b;

    .line 182
    .line 183
    return-object p1

    .line 184
    :cond_b
    if-eqz v1, :cond_c

    .line 185
    .line 186
    sget-object p1, Ln1/i$c;->c:Ln1/i$c;

    .line 187
    .line 188
    return-object p1

    .line 189
    :cond_c
    invoke-virtual/range {p0 .. p7}, Ln1/h;->a(JLcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ln1/i;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    return-object p1
.end method

.method public final f(Ljava/util/List;Ljava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;)LN0/b;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LN0/b;",
            ">;",
            "Ljava/net/InetSocketAddress;",
            "Lcom/adguard/corelibs/network/Protocol;",
            ")",
            "LN0/b;"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p2}, Ljava/net/InetSocketAddress;->getPort()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    move-object v2, v1

    .line 28
    check-cast v2, LN0/b;

    .line 29
    .line 30
    invoke-static {v0}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2, v0, p2, p3}, LN0/b;->a(Ljava/lang/String;ILcom/adguard/corelibs/network/Protocol;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 v1, 0x0

    .line 41
    :goto_0
    check-cast v1, LN0/b;

    .line 42
    .line 43
    return-object v1
.end method

.method public final g(Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;)Lcom/adguard/corelibs/proxy/ConnectionInfo;
    .locals 5

    .line 1
    invoke-virtual {p1}, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->getRemoteAddress()Ljava/net/InetSocketAddress;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/net/InetSocketAddress;->getPort()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x35

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    new-instance v0, Lcom/adguard/corelibs/proxy/ConnectionInfo;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->getLocalAddress()Ljava/net/InetSocketAddress;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p1}, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->getRemoteAddress()Ljava/net/InetSocketAddress;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const/4 v2, 0x0

    .line 24
    const-string v3, "com.adguard.dns"

    .line 25
    .line 26
    invoke-direct {v0, v1, p1, v2, v3}, Lcom/adguard/corelibs/proxy/ConnectionInfo;-><init>(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;ILjava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_0
    iget-object v0, p0, Ln1/h;->a:Lr/c;

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->getLocalAddress()Ljava/net/InetSocketAddress;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const-string v2, "getLocalAddress(...)"

    .line 37
    .line 38
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->getRemoteAddress()Ljava/net/InetSocketAddress;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {p1}, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->getProtocol()Lcom/adguard/corelibs/network/Protocol;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    const-string v4, "getProtocol(...)"

    .line 50
    .line 51
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1, v2, v3}, Lr/c;->f(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;)Lcom/adguard/corelibs/proxy/ConnectionInfo;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    if-nez v0, :cond_1

    .line 59
    .line 60
    sget-object v0, Ln1/h;->m:LF2/n;

    .line 61
    .line 62
    new-instance v1, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    const-string v2, "Can\'t detect connection info ["

    .line 68
    .line 69
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string v2, "], using System instead"

    .line 76
    .line 77
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-interface {v0, v1}, LF2/n;->l(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    iget-object v0, p0, Ln1/h;->a:Lr/c;

    .line 88
    .line 89
    invoke-virtual {p1}, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->getLocalAddress()Ljava/net/InetSocketAddress;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {p1}, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->getRemoteAddress()Ljava/net/InetSocketAddress;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-virtual {v0, v1, v2}, Lr/c;->b(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;)Lcom/adguard/corelibs/proxy/ConnectionInfo;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    :cond_1
    invoke-virtual {p1}, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->getProtocol()Lcom/adguard/corelibs/network/Protocol;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    sget-object v2, Lcom/adguard/corelibs/network/Protocol;->UDP:Lcom/adguard/corelibs/network/Protocol;

    .line 106
    .line 107
    if-ne v1, v2, :cond_2

    .line 108
    .line 109
    new-instance v1, Lcom/adguard/corelibs/proxy/ConnectionInfo;

    .line 110
    .line 111
    invoke-virtual {p1}, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->getLocalAddress()Ljava/net/InetSocketAddress;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-virtual {p1}, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->getRemoteAddress()Ljava/net/InetSocketAddress;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getUid()I

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/ConnectionInfo;->getAppName()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-direct {v1, v2, p1, v3, v0}, Lcom/adguard/corelibs/proxy/ConnectionInfo;-><init>(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;ILjava/lang/String;)V

    .line 128
    .line 129
    .line 130
    move-object v0, v1

    .line 131
    :cond_2
    return-object v0
.end method

.method public final h(JLcom/adguard/corelibs/network/Protocol;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;Ln1/i;)V
    .locals 9

    .line 1
    sget-object v0, Ln1/h;->m:LF2/n;

    .line 2
    .line 3
    new-instance v8, Ln1/h$c;

    .line 4
    .line 5
    move-object v1, v8

    .line 6
    move-wide v2, p1

    .line 7
    move-object v4, p3

    .line 8
    move-object v5, p6

    .line 9
    move-object v6, p4

    .line 10
    move-object v7, p5

    .line 11
    invoke-direct/range {v1 .. v7}, Ln1/h$c;-><init>(JLcom/adguard/corelibs/network/Protocol;Ln1/i;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v8}, LF2/n;->e(LB6/a;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final i(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;Ln1/i;)V
    .locals 1

    .line 1
    instance-of v0, p3, Ln1/i$j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Ln1/h;->f:LE/l;

    .line 6
    .line 7
    check-cast p3, Ln1/i$j;

    .line 8
    .line 9
    invoke-virtual {p3}, Ln1/i$j;->c()LF/w;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    invoke-virtual {v0, p1, p2, p3}, LE/l;->q2(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;LF/w;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    instance-of v0, p3, Ln1/i$d;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Ln1/h;->f:LE/l;

    .line 22
    .line 23
    check-cast p3, Ln1/i$d;

    .line 24
    .line 25
    invoke-virtual {p3}, Ln1/i$d;->c()Lcom/adguard/filter/NativeFilterRule;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    invoke-virtual {v0, p1, p3, p2}, LE/l;->r2(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/filter/NativeFilterRule;Lcom/adguard/corelibs/network/Protocol;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    instance-of v0, p3, Ln1/i$b;

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    iget-object p3, p0, Ln1/h;->f:LE/l;

    .line 38
    .line 39
    invoke-virtual {p3, p1, p2}, LE/l;->l2(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    instance-of p3, p3, Ln1/i$c;

    .line 44
    .line 45
    if-eqz p3, :cond_3

    .line 46
    .line 47
    iget-object p3, p0, Ln1/h;->f:LE/l;

    .line 48
    .line 49
    invoke-virtual {p3, p1, p2}, LE/l;->l2(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;)V

    .line 50
    .line 51
    .line 52
    :cond_3
    :goto_0
    return-void
.end method

.method public final j(JLcom/adguard/corelibs/network/Protocol;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    iget-object v3, v0, Ln1/h;->a:Lr/c;

    .line 6
    .line 7
    invoke-virtual {v3, v1, v2}, Lr/c;->o(J)Z

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    if-nez v3, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v3, v0, Ln1/h;->a:Lr/c;

    .line 15
    .line 16
    invoke-virtual {v3, v1, v2}, Lr/c;->l(J)Lcom/adguard/corelibs/proxy/ConnectionInfo;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    if-nez v3, :cond_1

    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    iget-object v4, v0, Ln1/h;->j:Ljava/util/concurrent/ConcurrentHashMap;

    .line 24
    .line 25
    invoke-static/range {p1 .. p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    invoke-virtual {v4, v5}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    check-cast v4, Ln1/h$b;

    .line 34
    .line 35
    if-nez v4, :cond_2

    .line 36
    .line 37
    new-instance v4, Ln1/h$b;

    .line 38
    .line 39
    const-wide/16 v5, 0x0

    .line 40
    .line 41
    invoke-direct {v4, v5, v6, v5, v6}, Ln1/h$b;-><init>(JJ)V

    .line 42
    .line 43
    .line 44
    :cond_2
    invoke-virtual {v4}, Ln1/h$b;->a()J

    .line 45
    .line 46
    .line 47
    move-result-wide v12

    .line 48
    invoke-virtual {v4}, Ln1/h$b;->b()J

    .line 49
    .line 50
    .line 51
    move-result-wide v14

    .line 52
    iget-object v4, v0, Ln1/h;->k:Ljava/util/concurrent/ConcurrentHashMap;

    .line 53
    .line 54
    invoke-static/range {p1 .. p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v4, v1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Lcom/adguard/filter/NativeFilterRule;

    .line 63
    .line 64
    if-eqz v1, :cond_3

    .line 65
    .line 66
    iget-object v4, v0, Ln1/h;->f:LE/l;

    .line 67
    .line 68
    move-object v5, v3

    .line 69
    move-object/from16 v6, p3

    .line 70
    .line 71
    move-object v7, v1

    .line 72
    move-wide v8, v12

    .line 73
    move-wide v10, v14

    .line 74
    invoke-virtual/range {v4 .. v11}, LE/l;->t2(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;Lcom/adguard/filter/NativeFilterRule;JJ)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_3
    const/4 v1, 0x0

    .line 79
    :goto_0
    if-nez v1, :cond_4

    .line 80
    .line 81
    iget-object v4, v0, Ln1/h;->f:LE/l;

    .line 82
    .line 83
    move-object v5, v3

    .line 84
    move-object/from16 v6, p3

    .line 85
    .line 86
    move-wide v7, v12

    .line 87
    move-wide v9, v14

    .line 88
    invoke-virtual/range {v4 .. v10}, LE/l;->s2(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;JJ)V

    .line 89
    .line 90
    .line 91
    :cond_4
    return-void
.end method

.method public final k(J)V
    .locals 3

    .line 1
    iget-object v0, p0, Ln1/h;->a:Lr/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lr/c;->r(J)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ln1/h;->a:Lr/c;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {v0, v1}, Lr/c;->e(I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Ln1/h;->j:Ljava/util/concurrent/ConcurrentHashMap;

    .line 13
    .line 14
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Ln1/h;->k:Ljava/util/concurrent/ConcurrentHashMap;

    .line 22
    .line 23
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Ln1/h;->i:Ljava/util/HashMap;

    .line 31
    .line 32
    monitor-enter v0

    .line 33
    :try_start_0
    iget-object v1, p0, Ln1/h;->i:Ljava/util/HashMap;

    .line 34
    .line 35
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Ljava/lang/Long;

    .line 44
    .line 45
    if-eqz p1, :cond_0

    .line 46
    .line 47
    iget-object p2, p0, Ln1/h;->h:LW0/d;

    .line 48
    .line 49
    invoke-static {p1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 53
    .line 54
    .line 55
    move-result-wide v1

    .line 56
    invoke-virtual {p2, v1, v2}, LW0/d;->A(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :catchall_0
    move-exception p1

    .line 61
    goto :goto_1

    .line 62
    :cond_0
    :goto_0
    monitor-exit v0

    .line 63
    return-void

    .line 64
    :goto_1
    monitor-exit v0

    .line 65
    throw p1
.end method

.method public final declared-synchronized l(JJJ)V
    .locals 9

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x0

    .line 3
    .line 4
    :try_start_0
    invoke-static {v0, v1, p3, p4}, Ljava/lang/Math;->max(JJ)J

    .line 5
    .line 6
    .line 7
    move-result-wide v5

    .line 8
    invoke-static {v0, v1, p5, p6}, Ljava/lang/Math;->max(JJ)J

    .line 9
    .line 10
    .line 11
    move-result-wide v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    cmp-long p3, v5, v0

    .line 13
    .line 14
    if-nez p3, :cond_0

    .line 15
    .line 16
    cmp-long p3, v7, v0

    .line 17
    .line 18
    if-nez p3, :cond_0

    .line 19
    .line 20
    monitor-exit p0

    .line 21
    return-void

    .line 22
    :cond_0
    :try_start_1
    iget-object p3, p0, Ln1/h;->j:Ljava/util/concurrent/ConcurrentHashMap;

    .line 23
    .line 24
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 25
    .line 26
    .line 27
    move-result-object p4

    .line 28
    new-instance p5, Ln1/h$b;

    .line 29
    .line 30
    invoke-direct {p5, v0, v1, v0, v1}, Ln1/h$b;-><init>(JJ)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p3, p4, p5}, Ljava/util/concurrent/ConcurrentHashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    check-cast p3, Ln1/h$b;

    .line 38
    .line 39
    if-eqz p3, :cond_1

    .line 40
    .line 41
    invoke-virtual {p3}, Ln1/h$b;->d()J

    .line 42
    .line 43
    .line 44
    move-result-wide p4

    .line 45
    add-long/2addr p4, v5

    .line 46
    invoke-virtual {p3, p4, p5}, Ln1/h$b;->f(J)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p3}, Ln1/h$b;->c()J

    .line 50
    .line 51
    .line 52
    move-result-wide p4

    .line 53
    add-long/2addr p4, v7

    .line 54
    invoke-virtual {p3, p4, p5}, Ln1/h$b;->e(J)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :catchall_0
    move-exception p1

    .line 59
    goto :goto_1

    .line 60
    :cond_1
    :goto_0
    iget-object p3, p0, Ln1/h;->a:Lr/c;

    .line 61
    .line 62
    invoke-virtual {p3, p1, p2}, Lr/c;->p(J)Z

    .line 63
    .line 64
    .line 65
    move-result p3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 66
    if-eqz p3, :cond_2

    .line 67
    .line 68
    monitor-exit p0

    .line 69
    return-void

    .line 70
    :cond_2
    :try_start_2
    iget-object p3, p0, Ln1/h;->i:Ljava/util/HashMap;

    .line 71
    .line 72
    monitor-enter p3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 73
    :try_start_3
    iget-object p4, p0, Ln1/h;->i:Ljava/util/HashMap;

    .line 74
    .line 75
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p4, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    check-cast p1, Ljava/lang/Long;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 84
    .line 85
    if-nez p1, :cond_3

    .line 86
    .line 87
    :try_start_4
    monitor-exit p3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 88
    monitor-exit p0

    .line 89
    return-void

    .line 90
    :cond_3
    :try_start_5
    invoke-static {p1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 94
    .line 95
    .line 96
    move-result-wide v3

    .line 97
    iget-object v2, p0, Ln1/h;->h:LW0/d;

    .line 98
    .line 99
    invoke-virtual/range {v2 .. v8}, LW0/d;->N(JJJ)V

    .line 100
    .line 101
    .line 102
    sget-object p1, Lm6/E;->a:Lm6/E;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 103
    .line 104
    :try_start_6
    monitor-exit p3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 105
    monitor-exit p0

    .line 106
    return-void

    .line 107
    :catchall_1
    move-exception p1

    .line 108
    :try_start_7
    monitor-exit p3

    .line 109
    throw p1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 110
    :goto_1
    monitor-exit p0

    .line 111
    throw p1
.end method

.method public final m(JLjava/lang/String;Ljava/lang/String;Ln1/i;)V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p5

    .line 4
    .line 5
    iget-object v2, v1, Ln1/h;->i:Ljava/util/HashMap;

    .line 6
    .line 7
    monitor-enter v2

    .line 8
    :try_start_0
    instance-of v3, v0, Ln1/i$d;

    .line 9
    .line 10
    if-eqz v3, :cond_0

    .line 11
    .line 12
    invoke-static/range {p1 .. p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v3, v1, Ln1/h;->i:Ljava/util/HashMap;

    .line 17
    .line 18
    iget-object v4, v1, Ln1/h;->h:LW0/d;

    .line 19
    .line 20
    const/16 v17, 0x70

    .line 21
    .line 22
    const/16 v18, 0x0

    .line 23
    .line 24
    const-wide/16 v7, 0x1

    .line 25
    .line 26
    const-wide/16 v9, 0x0

    .line 27
    .line 28
    const-wide/16 v11, 0x0

    .line 29
    .line 30
    const-wide/16 v13, 0x0

    .line 31
    .line 32
    const-wide/16 v15, 0x0

    .line 33
    .line 34
    move-object/from16 v5, p3

    .line 35
    .line 36
    move-object/from16 v6, p4

    .line 37
    .line 38
    invoke-static/range {v4 .. v18}, LW0/d;->K(LW0/d;Ljava/lang/String;Ljava/lang/String;JJJJJILjava/lang/Object;)J

    .line 39
    .line 40
    .line 41
    move-result-wide v4

    .line 42
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-interface {v3, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    goto/16 :goto_1

    .line 50
    .line 51
    :catchall_0
    move-exception v0

    .line 52
    goto/16 :goto_2

    .line 53
    .line 54
    :cond_0
    instance-of v3, v0, Ln1/i$g;

    .line 55
    .line 56
    if-eqz v3, :cond_1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    instance-of v3, v0, Ln1/i$e;

    .line 60
    .line 61
    if-eqz v3, :cond_2

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    instance-of v3, v0, Ln1/i$m;

    .line 65
    .line 66
    if-eqz v3, :cond_3

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    instance-of v3, v0, Ln1/i$a;

    .line 70
    .line 71
    if-eqz v3, :cond_4

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_4
    instance-of v3, v0, Ln1/i$i;

    .line 75
    .line 76
    if-eqz v3, :cond_5

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_5
    instance-of v3, v0, Ln1/i$h;

    .line 80
    .line 81
    if-eqz v3, :cond_6

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_6
    instance-of v3, v0, Ln1/i$k;

    .line 85
    .line 86
    if-eqz v3, :cond_7

    .line 87
    .line 88
    :goto_0
    invoke-static/range {p1 .. p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    iget-object v3, v1, Ln1/h;->i:Ljava/util/HashMap;

    .line 93
    .line 94
    iget-object v4, v1, Ln1/h;->h:LW0/d;

    .line 95
    .line 96
    move-object/from16 v5, p3

    .line 97
    .line 98
    move-object/from16 v6, p4

    .line 99
    .line 100
    invoke-virtual {v4, v5, v6}, LW0/d;->I(Ljava/lang/String;Ljava/lang/String;)J

    .line 101
    .line 102
    .line 103
    move-result-wide v4

    .line 104
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    invoke-interface {v3, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_7
    instance-of v3, v0, Ln1/i$b;

    .line 113
    .line 114
    if-eqz v3, :cond_8

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_8
    instance-of v3, v0, Ln1/i$c;

    .line 118
    .line 119
    if-eqz v3, :cond_9

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_9
    instance-of v3, v0, Ln1/i$j;

    .line 123
    .line 124
    if-eqz v3, :cond_a

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_a
    instance-of v3, v0, Ln1/i$l;

    .line 128
    .line 129
    if-nez v3, :cond_c

    .line 130
    .line 131
    instance-of v0, v0, Ln1/i$f;

    .line 132
    .line 133
    if-eqz v0, :cond_b

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_b
    new-instance v0, Lm6/l;

    .line 137
    .line 138
    invoke-direct {v0}, Lm6/l;-><init>()V

    .line 139
    .line 140
    .line 141
    throw v0

    .line 142
    :cond_c
    :goto_1
    sget-object v0, Lm6/E;->a:Lm6/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 143
    .line 144
    monitor-exit v2

    .line 145
    return-void

    .line 146
    :goto_2
    monitor-exit v2

    .line 147
    throw v0
.end method

.method public onTcpClosed(J)V
    .locals 4

    .line 1
    const-string v0, "\'TCP connect closed\': id="

    .line 2
    .line 3
    sget-object v1, Ln1/h;->m:LF2/n;

    .line 4
    .line 5
    :try_start_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v2, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-interface {v1, v2}, LF2/n;->debug(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget-object v2, Lcom/adguard/corelibs/network/Protocol;->TCP:Lcom/adguard/corelibs/network/Protocol;

    .line 24
    .line 25
    invoke-virtual {p0, p1, p2, v2}, Ln1/h;->j(JLcom/adguard/corelibs/network/Protocol;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p1, p2}, Ln1/h;->k(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception v2

    .line 33
    new-instance v3, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v3, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string p1, ", unexpected exception"

    .line 45
    .line 46
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-interface {v1, p1, v2}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 54
    .line 55
    .line 56
    :goto_0
    return-void
.end method

.method public onTcpConnectRequest(JLcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;)Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;
    .locals 18

    .line 1
    move-object/from16 v9, p0

    .line 2
    .line 3
    move-wide/from16 v10, p1

    .line 4
    .line 5
    move-object/from16 v0, p3

    .line 6
    .line 7
    const-string v1, "getRemoteAddress(...)"

    .line 8
    .line 9
    const-string v2, "info"

    .line 10
    .line 11
    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    sget-object v12, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->BYPASS:Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

    .line 15
    .line 16
    sget-object v13, Ln1/h;->m:LF2/n;

    .line 17
    .line 18
    :try_start_0
    sget-object v14, Lcom/adguard/corelibs/network/Protocol;->TCP:Lcom/adguard/corelibs/network/Protocol;

    .line 19
    .line 20
    invoke-virtual {v9, v0}, Ln1/h;->g(Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;)Lcom/adguard/corelibs/proxy/ConnectionInfo;

    .line 21
    .line 22
    .line 23
    move-result-object v15

    .line 24
    invoke-static {v15}, Lg/b;->a(Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v16

    .line 28
    sget-object v2, LC4/e;->n:LC4/e;

    .line 29
    .line 30
    invoke-virtual/range {p3 .. p3}, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->getRemoteAddress()Ljava/net/InetSocketAddress;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-static {v3, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, v3}, LC4/e;->t(Ljava/net/InetSocketAddress;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v17

    .line 41
    invoke-virtual/range {p3 .. p3}, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->getRemoteAddress()Ljava/net/InetSocketAddress;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    invoke-static {v5, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    move-object/from16 v1, p0

    .line 49
    .line 50
    move-wide/from16 v2, p1

    .line 51
    .line 52
    move-object v4, v14

    .line 53
    move-object/from16 v6, v17

    .line 54
    .line 55
    move-object/from16 v7, v16

    .line 56
    .line 57
    move-object v8, v15

    .line 58
    invoke-virtual/range {v1 .. v8}, Ln1/h;->d(JLcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ln1/i;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iget-object v1, v9, Ln1/h;->a:Lr/c;

    .line 63
    .line 64
    invoke-virtual {v0}, Ln1/i;->b()Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v1, v10, v11, v15, v2}, Lr/c;->t(JLcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;)V

    .line 69
    .line 70
    .line 71
    move-object/from16 v1, p0

    .line 72
    .line 73
    move-wide/from16 v2, p1

    .line 74
    .line 75
    move-object v4, v14

    .line 76
    move-object/from16 v5, v17

    .line 77
    .line 78
    move-object v6, v15

    .line 79
    move-object v7, v0

    .line 80
    invoke-virtual/range {v1 .. v7}, Ln1/h;->h(JLcom/adguard/corelibs/network/Protocol;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;Ln1/i;)V

    .line 81
    .line 82
    .line 83
    move-object/from16 v1, p0

    .line 84
    .line 85
    move-wide/from16 v2, p1

    .line 86
    .line 87
    move-object/from16 v4, v16

    .line 88
    .line 89
    move-object/from16 v5, v17

    .line 90
    .line 91
    move-object v6, v0

    .line 92
    invoke-virtual/range {v1 .. v6}, Ln1/h;->m(JLjava/lang/String;Ljava/lang/String;Ln1/i;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v9, v15, v14, v0}, Ln1/h;->i(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;Ln1/i;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0}, Ln1/i;->b()Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

    .line 99
    .line 100
    .line 101
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 102
    return-object v0

    .line 103
    :catchall_0
    move-exception v0

    .line 104
    sget-object v1, Lcom/adguard/corelibs/network/Protocol;->TCP:Lcom/adguard/corelibs/network/Protocol;

    .line 105
    .line 106
    new-instance v2, Ljava/lang/StringBuilder;

    .line 107
    .line 108
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 109
    .line 110
    .line 111
    const-string v3, "\'Connect request\': id="

    .line 112
    .line 113
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v2, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    const-string v3, " protocol="

    .line 120
    .line 121
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    const-string v1, ", unexpected exception"

    .line 128
    .line 129
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-interface {v13, v1, v0}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 137
    .line 138
    .line 139
    invoke-static {v12}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    return-object v12
.end method

.method public onTcpStatistics(JJJ)V
    .locals 4

    .line 1
    const-string v0, "\'TCP statistics\': id="

    .line 2
    .line 3
    sget-object v1, Ln1/h;->m:LF2/n;

    .line 4
    .line 5
    :try_start_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v2, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v3, " sent="

    .line 17
    .line 18
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2, p3, p4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v3, " received="

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, p5, p6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-interface {v1, v2}, LF2/n;->debug(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual/range {p0 .. p6}, Ln1/h;->l(JJJ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception p3

    .line 44
    new-instance p4, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p4, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string p1, ", unexpected exception"

    .line 56
    .line 57
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-interface {v1, p1, p3}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 65
    .line 66
    .line 67
    :goto_0
    return-void
.end method

.method public onUdpClosed(J)V
    .locals 4

    .line 1
    const-string v0, "\'UDP connect closed\': id="

    .line 2
    .line 3
    sget-object v1, Ln1/h;->m:LF2/n;

    .line 4
    .line 5
    :try_start_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v2, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-interface {v1, v2}, LF2/n;->debug(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget-object v2, Lcom/adguard/corelibs/network/Protocol;->UDP:Lcom/adguard/corelibs/network/Protocol;

    .line 24
    .line 25
    invoke-virtual {p0, p1, p2, v2}, Ln1/h;->j(JLcom/adguard/corelibs/network/Protocol;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p1, p2}, Ln1/h;->k(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception v2

    .line 33
    new-instance v3, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v3, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string p1, ", unexpected exception"

    .line 45
    .line 46
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-interface {v1, p1, v2}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 54
    .line 55
    .line 56
    :goto_0
    return-void
.end method

.method public onUdpConnectRequest(JLcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;)Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;
    .locals 18

    .line 1
    move-object/from16 v9, p0

    .line 2
    .line 3
    move-wide/from16 v10, p1

    .line 4
    .line 5
    move-object/from16 v12, p3

    .line 6
    .line 7
    const-string v0, "getRemoteAddress(...)"

    .line 8
    .line 9
    const-string v1, "info"

    .line 10
    .line 11
    invoke-static {v12, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    sget-object v13, Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;->BYPASS:Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

    .line 15
    .line 16
    sget-object v14, Ln1/h;->m:LF2/n;

    .line 17
    .line 18
    :try_start_0
    invoke-virtual/range {p3 .. p3}, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->getProtocol()Lcom/adguard/corelibs/network/Protocol;

    .line 19
    .line 20
    .line 21
    move-result-object v15

    .line 22
    invoke-virtual {v9, v12}, Ln1/h;->g(Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;)Lcom/adguard/corelibs/proxy/ConnectionInfo;

    .line 23
    .line 24
    .line 25
    move-result-object v8

    .line 26
    invoke-static {v8}, Lg/b;->a(Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v16

    .line 30
    sget-object v1, LC4/e;->n:LC4/e;

    .line 31
    .line 32
    invoke-virtual/range {p3 .. p3}, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->getRemoteAddress()Ljava/net/InetSocketAddress;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v2}, LC4/e;->t(Ljava/net/InetSocketAddress;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v17

    .line 43
    invoke-static {v15}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual/range {p3 .. p3}, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->getRemoteAddress()Ljava/net/InetSocketAddress;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    move-object/from16 v1, p0

    .line 54
    .line 55
    move-wide/from16 v2, p1

    .line 56
    .line 57
    move-object v4, v15

    .line 58
    move-object/from16 v6, v17

    .line 59
    .line 60
    move-object/from16 v7, v16

    .line 61
    .line 62
    move-object v0, v8

    .line 63
    invoke-virtual/range {v1 .. v8}, Ln1/h;->e(JLcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ln1/i;

    .line 64
    .line 65
    .line 66
    move-result-object v8

    .line 67
    iget-object v1, v9, Ln1/h;->a:Lr/c;

    .line 68
    .line 69
    invoke-virtual {v8}, Ln1/i;->b()Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v1, v10, v11, v0, v2}, Lr/c;->t(JLcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;)V

    .line 74
    .line 75
    .line 76
    move-object/from16 v1, p0

    .line 77
    .line 78
    move-wide/from16 v2, p1

    .line 79
    .line 80
    move-object v4, v15

    .line 81
    move-object/from16 v5, v17

    .line 82
    .line 83
    move-object v6, v0

    .line 84
    move-object v7, v8

    .line 85
    invoke-virtual/range {v1 .. v7}, Ln1/h;->h(JLcom/adguard/corelibs/network/Protocol;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;Ln1/i;)V

    .line 86
    .line 87
    .line 88
    move-object/from16 v1, p0

    .line 89
    .line 90
    move-wide/from16 v2, p1

    .line 91
    .line 92
    move-object/from16 v4, v16

    .line 93
    .line 94
    move-object/from16 v5, v17

    .line 95
    .line 96
    move-object v6, v8

    .line 97
    invoke-virtual/range {v1 .. v6}, Ln1/h;->m(JLjava/lang/String;Ljava/lang/String;Ln1/i;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v9, v0, v15, v8}, Ln1/h;->i(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;Ln1/i;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v8}, Ln1/i;->b()Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;

    .line 104
    .line 105
    .line 106
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 107
    return-object v0

    .line 108
    :catchall_0
    move-exception v0

    .line 109
    invoke-virtual/range {p3 .. p3}, Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;->getProtocol()Lcom/adguard/corelibs/network/Protocol;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    new-instance v2, Ljava/lang/StringBuilder;

    .line 114
    .line 115
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 116
    .line 117
    .line 118
    const-string v3, "\'Connect request\': id="

    .line 119
    .line 120
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v2, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    const-string v3, " protocol="

    .line 127
    .line 128
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    const-string v1, ", unexpected exception"

    .line 135
    .line 136
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-interface {v14, v1, v0}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 144
    .line 145
    .line 146
    invoke-static {v13}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    return-object v13
.end method

.method public onUdpStatistics(JJJ)V
    .locals 4

    .line 1
    const-string v0, "\'UDP statistics\': id="

    .line 2
    .line 3
    sget-object v1, Ln1/h;->m:LF2/n;

    .line 4
    .line 5
    :try_start_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v2, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v3, " sent="

    .line 17
    .line 18
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2, p3, p4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v3, " received="

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, p5, p6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-interface {v1, v2}, LF2/n;->debug(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual/range {p0 .. p6}, Ln1/h;->l(JJJ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception p3

    .line 44
    new-instance p4, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p4, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string p1, ", unexpected exception"

    .line 56
    .line 57
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-interface {v1, p1, p3}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 65
    .line 66
    .line 67
    :goto_0
    return-void
.end method
