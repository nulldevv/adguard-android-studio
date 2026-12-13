.class public final LW0/c;
.super Ljava/lang/Object;
.source "ProxyServerWrapper.kt"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LW0/c$a;,
        LW0/c$b;,
        LW0/c$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ce\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0000\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0007\u0018\u0000 Y2\u00020\u0001:\u0002Z[B\u0099\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u00a2\u0006\u0004\u0008&\u0010\'J\u0015\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(\u00a2\u0006\u0004\u0008+\u0010,J\u000f\u0010.\u001a\u00020-H\u0000\u00a2\u0006\u0004\u0008.\u0010/J\u000f\u00101\u001a\u000200H\u0016\u00a2\u0006\u0004\u00081\u00102J%\u00109\u001a\u0002002\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207\u00a2\u0006\u0004\u00089\u0010:J\u0017\u0010;\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0002\u00a2\u0006\u0004\u0008;\u0010,J7\u0010@\u001a\u00020?2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020=2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008@\u0010AR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008B\u0010CR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008D\u0010ER\u0018\u0010H\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008F\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008J\u0010KR\u0016\u0010O\u001a\u00020*8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008M\u0010NR\u0014\u0010S\u001a\u00020P8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Q\u0010RR\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008.\u0010TR\u0013\u0010X\u001a\u0004\u0018\u00010U8F\u00a2\u0006\u0006\u001a\u0004\u0008V\u0010W\u00a8\u0006\\"
    }
    d2 = {
        "LW0/c;",
        "Ljava/io/Closeable;",
        "Landroid/content/Context;",
        "context",
        "Lcom/adguard/android/storage/RoutingMode;",
        "routingMode",
        "Li1/g;",
        "ipv6RoutingStrategy",
        "Lt/c;",
        "connectionsManager",
        "Lo0/a;",
        "processInfoProvider",
        "Lr/a;",
        "browsersManager",
        "Lcom/adguard/corelibs/proxy/ProxyServerConfig;",
        "proxyServerConfiguration",
        "LJ/l;",
        "httpsFilteringState",
        "LT0/f;",
        "permissionsChecker",
        "LG/n;",
        "filteringLogManager",
        "Lc1/n;",
        "statisticsManager",
        "LH/x;",
        "firewallManager",
        "Li1/h;",
        "routingManager",
        "Lp/a;",
        "batteryManager",
        "LT0/g;",
        "protectionManager",
        "Ly1/l;",
        "socketProtectorHolder",
        "Ly1/c;",
        "connectionIdFinderHolder",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Landroid/content/Context;Lcom/adguard/android/storage/RoutingMode;Li1/g;Lt/c;Lo0/a;Lr/a;Lcom/adguard/corelibs/proxy/ProxyServerConfig;LJ/l;LT0/f;LG/n;Lc1/n;LH/x;Li1/h;Lp/a;LT0/g;Ly1/l;Ly1/c;Lm3/N;)V",
        "Ljava/net/InetSocketAddress;",
        "addressToStart",
        "",
        "N",
        "(Ljava/net/InetSocketAddress;)Z",
        "Lcom/adguard/filter/NativeNetworkFilter;",
        "n",
        "()Lcom/adguard/filter/NativeNetworkFilter;",
        "Le7/E;",
        "close",
        "()V",
        "",
        "sessionId",
        "",
        "requestId",
        "",
        "message",
        "K",
        "(JS[B)V",
        "R",
        "iPv6RoutingStrategy",
        "LW0/a;",
        "eventsListener",
        "Lcom/adguard/corelibs/proxy/ProxyServer;",
        "p",
        "(Lcom/adguard/android/storage/RoutingMode;Li1/g;Lcom/adguard/corelibs/proxy/ProxyServerConfig;LW0/a;Li1/h;)Lcom/adguard/corelibs/proxy/ProxyServer;",
        "e",
        "Landroid/content/Context;",
        "i",
        "Ly1/l;",
        "j",
        "Lcom/adguard/corelibs/proxy/ProxyServer;",
        "proxyServer",
        "",
        "k",
        "Ljava/lang/Object;",
        "sync",
        "l",
        "Z",
        "started",
        "Ljava/util/concurrent/ExecutorService;",
        "m",
        "Ljava/util/concurrent/ExecutorService;",
        "eventsSingleThread",
        "LW0/a;",
        "",
        "D",
        "()Ljava/lang/Integer;",
        "listenPort",
        "o",
        "a",
        "b",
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
.field public static final o:LW0/c$a;

.field public static final p:I

.field public static final q:LC3/n;


# instance fields
.field public final e:Landroid/content/Context;

.field public final i:Ly1/l;

.field public j:Lcom/adguard/corelibs/proxy/ProxyServer;

.field public final k:Ljava/lang/Object;

.field public l:Z

.field public final m:Ljava/util/concurrent/ExecutorService;

.field public n:LW0/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LW0/c$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LW0/c$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LW0/c;->o:LW0/c$a;

    .line 8
    .line 9
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/Runtime;->availableProcessors()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x2

    .line 18
    div-int/2addr v0, v1

    .line 19
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    sput v0, LW0/c;->p:I

    .line 24
    .line 25
    sget-object v0, LC3/q;->a:LC3/q;

    .line 26
    .line 27
    const-class v1, LW0/c;

    .line 28
    .line 29
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    sput-object v0, LW0/c;->q:LC3/n;

    .line 38
    .line 39
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/adguard/android/storage/RoutingMode;Li1/g;Lt/c;Lo0/a;Lr/a;Lcom/adguard/corelibs/proxy/ProxyServerConfig;LJ/l;LT0/f;LG/n;Lc1/n;LH/x;Li1/h;Lp/a;LT0/g;Ly1/l;Ly1/c;Lm3/N;)V
    .locals 20

    move-object/from16 v6, p0

    move-object/from16 v0, p1

    move-object/from16 v1, p16

    move-object/from16 v2, p18

    const-string v3, "context"

    invoke-static {v0, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "routingMode"

    move-object/from16 v4, p2

    invoke-static {v4, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "ipv6RoutingStrategy"

    move-object/from16 v5, p3

    invoke-static {v5, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "connectionsManager"

    move-object/from16 v9, p4

    invoke-static {v9, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "processInfoProvider"

    move-object/from16 v10, p5

    invoke-static {v10, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "browsersManager"

    move-object/from16 v11, p6

    invoke-static {v11, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "proxyServerConfiguration"

    move-object/from16 v15, p7

    invoke-static {v15, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "permissionsChecker"

    move-object/from16 v13, p9

    invoke-static {v13, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "filteringLogManager"

    move-object/from16 v14, p10

    invoke-static {v14, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "statisticsManager"

    move-object/from16 v12, p11

    invoke-static {v12, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "firewallManager"

    move-object/from16 v8, p12

    invoke-static {v8, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "routingManager"

    move-object/from16 v7, p13

    invoke-static {v7, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "batteryManager"

    move-object/from16 v4, p14

    invoke-static {v4, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "protectionManager"

    move-object/from16 v4, p15

    invoke-static {v4, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "socketProtectorHolder"

    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "connectionIdFinderHolder"

    move-object/from16 v4, p17

    invoke-static {v4, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "threading"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object v0, v6, LW0/c;->e:Landroid/content/Context;

    .line 3
    iput-object v1, v6, LW0/c;->i:Ly1/l;

    .line 4
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, v6, LW0/c;->k:Ljava/lang/Object;

    .line 5
    const-string v0, "proxy-server"

    invoke-interface {v2, v0}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    move-result-object v0

    invoke-static {v0}, Lm3/u;->a(Lm3/P;)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    iput-object v0, v6, LW0/c;->m:Ljava/util/concurrent/ExecutorService;

    .line 6
    new-instance v3, LW0/a;

    move-object v7, v3

    move-object/from16 v8, p2

    move-object/from16 v12, p8

    move-object/from16 v15, p11

    move-object/from16 v16, p12

    move-object/from16 v17, p14

    move-object/from16 v18, p15

    move-object/from16 v19, p17

    invoke-direct/range {v7 .. v19}, LW0/a;-><init>(Lcom/adguard/android/storage/RoutingMode;Lt/c;Lo0/a;Lr/a;LJ/l;LT0/f;LG/n;Lc1/n;LH/x;Lp/a;LT0/g;Ly1/c;)V

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p7

    move-object v4, v7

    move-object/from16 v5, p13

    .line 7
    invoke-virtual/range {v0 .. v5}, LW0/c;->p(Lcom/adguard/android/storage/RoutingMode;Li1/g;Lcom/adguard/corelibs/proxy/ProxyServerConfig;LW0/a;Li1/h;)Lcom/adguard/corelibs/proxy/ProxyServer;

    move-result-object v0

    .line 8
    iput-object v0, v6, LW0/c;->j:Lcom/adguard/corelibs/proxy/ProxyServer;

    .line 9
    iput-object v7, v6, LW0/c;->n:LW0/a;

    return-void
.end method

.method public static synthetic f(Lkotlin/jvm/internal/E;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LW0/c;->v(Lkotlin/jvm/internal/E;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic i()LC3/n;
    .locals 1

    .line 1
    sget-object v0, LW0/c;->q:LC3/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final v(Lkotlin/jvm/internal/E;Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "$seLinuxEnforced"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "it"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, LN8/o;->m(Ljava/lang/String;)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    :goto_0
    iput p1, p0, Lkotlin/jvm/internal/E;->e:I

    .line 24
    .line 25
    sget-object p0, LW0/c;->q:LC3/n;

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    if-ne p1, v0, :cond_1

    .line 29
    .line 30
    const-string p1, "enforced"

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    const-string p1, "not enforced"

    .line 34
    .line 35
    :goto_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v1, "SELinux is "

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-interface {p0, p1}, LC3/n;->debug(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method


# virtual methods
.method public final D()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, LW0/c;->j:Lcom/adguard/corelibs/proxy/ProxyServer;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/ProxyServer;->getRuntimeProperties()Lcom/adguard/corelibs/proxy/ProxyServerProperties;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/adguard/corelibs/proxy/ProxyServerProperties;->getProxyListenPort()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    return-object v0
.end method

.method public final K(JS[B)V
    .locals 2

    .line 1
    const-string v0, "message"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LW0/c;->q:LC3/n;

    .line 7
    .line 8
    :try_start_0
    iget-object v1, p0, LW0/c;->j:Lcom/adguard/corelibs/proxy/ProxyServer;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v1, p1, p2, p3, p4}, Lcom/adguard/corelibs/proxy/ProxyServer;->handleDnsMessage(JS[B)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    const-string p2, "Failed to handle DNS message"

    .line 18
    .line 19
    invoke-interface {v0, p2, p1}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    :goto_0
    return-void
.end method

.method public final N(Ljava/net/InetSocketAddress;)Z
    .locals 1

    .line 1
    const-string v0, "addressToStart"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LW0/c;->k:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    invoke-virtual {p0, p1}, LW0/c;->R(Ljava/net/InetSocketAddress;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    iput-boolean p1, p0, LW0/c;->l:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    monitor-exit v0

    .line 16
    return p1

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    monitor-exit v0

    .line 19
    throw p1
.end method

.method public final R(Ljava/net/InetSocketAddress;)Z
    .locals 6

    .line 1
    sget-object v0, LW0/c;->q:LC3/n;

    .line 2
    .line 3
    const-string v1, "Request \'start a proxy server\' received"

    .line 4
    .line 5
    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, LW0/c;->j:Lcom/adguard/corelibs/proxy/ProxyServer;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    const-string p1, "Can\'t start proxy server, it has not been created"

    .line 14
    .line 15
    invoke-interface {v0, p1}, LC3/n;->info(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return v2

    .line 19
    :cond_0
    :try_start_0
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v3}, Ljava/net/InetAddress;->getAddress()[B

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getPort()I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    invoke-virtual {v1, v3, v4}, Lcom/adguard/corelibs/proxy/ProxyServer;->start([BI)Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    invoke-static {v1}, Lg/m;->a(Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    if-nez v3, :cond_2

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catch_0
    move-exception v0

    .line 45
    goto :goto_2

    .line 46
    :cond_1
    :goto_0
    const-string v3, "Unknown"

    .line 47
    .line 48
    :cond_2
    new-instance v4, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    const-string v5, "The proxy server start status: "

    .line 54
    .line 55
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-interface {v0, v3}, LC3/n;->info(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    const/4 v3, -0x1

    .line 69
    if-nez v1, :cond_3

    .line 70
    .line 71
    move p1, v3

    .line 72
    goto :goto_1

    .line 73
    :cond_3
    sget-object v4, LW0/c$c;->a:[I

    .line 74
    .line 75
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    aget p1, v4, v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 80
    .line 81
    :goto_1
    if-eq p1, v3, :cond_4

    .line 82
    .line 83
    const/4 v1, 0x2

    .line 84
    if-eq p1, v1, :cond_4

    .line 85
    .line 86
    const/4 v1, 0x3

    .line 87
    if-eq p1, v1, :cond_4

    .line 88
    .line 89
    iget-object p1, p0, LW0/c;->e:Landroid/content/Context;

    .line 90
    .line 91
    invoke-static {p1}, Lcom/adguard/corelibs/CoreLibs;->refreshNetworkParams(Landroid/content/Context;)V

    .line 92
    .line 93
    .line 94
    const-string p1, "Proxy server is started successfully"

    .line 95
    .line 96
    invoke-interface {v0, p1}, LC3/n;->info(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    const/4 p1, 0x1

    .line 100
    return p1

    .line 101
    :cond_4
    return v2

    .line 102
    :goto_2
    sget-object v1, LW0/c;->q:LC3/n;

    .line 103
    .line 104
    new-instance v3, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 107
    .line 108
    .line 109
    const-string v4, "The error occurred while starting a proxy server on the "

    .line 110
    .line 111
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    const-string p1, " address"

    .line 118
    .line 119
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-interface {v1, p1, v0}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 127
    .line 128
    .line 129
    return v2
.end method

.method public close()V
    .locals 4

    .line 1
    iget-object v0, p0, LW0/c;->k:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :try_start_0
    iput-boolean v1, p0, LW0/c;->l:Z

    .line 6
    .line 7
    sget-object v1, LW0/c;->q:LC3/n;

    .line 8
    .line 9
    const-string v2, "Request \'close a proxy server\' received"

    .line 10
    .line 11
    invoke-interface {v1, v2}, LC3/n;->info(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 12
    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    :try_start_1
    iget-object v3, p0, LW0/c;->j:Lcom/adguard/corelibs/proxy/ProxyServer;

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    invoke-static {v3}, Lx3/f;->a(Ljava/io/Closeable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v1

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    :goto_0
    :try_start_2
    iput-object v2, p0, LW0/c;->j:Lcom/adguard/corelibs/proxy/ProxyServer;

    .line 26
    .line 27
    iput-object v2, p0, LW0/c;->n:LW0/a;

    .line 28
    .line 29
    iget-object v2, p0, LW0/c;->m:Ljava/util/concurrent/ExecutorService;

    .line 30
    .line 31
    invoke-interface {v2}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 32
    .line 33
    .line 34
    const-string v2, "Proxy server is stopped successfully"

    .line 35
    .line 36
    invoke-interface {v1, v2}, LC3/n;->info(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    sget-object v1, Le7/E;->a:Le7/E;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 40
    .line 41
    monitor-exit v0

    .line 42
    return-void

    .line 43
    :catchall_1
    move-exception v1

    .line 44
    goto :goto_2

    .line 45
    :goto_1
    :try_start_3
    iput-object v2, p0, LW0/c;->j:Lcom/adguard/corelibs/proxy/ProxyServer;

    .line 46
    .line 47
    iput-object v2, p0, LW0/c;->n:LW0/a;

    .line 48
    .line 49
    iget-object v2, p0, LW0/c;->m:Ljava/util/concurrent/ExecutorService;

    .line 50
    .line 51
    invoke-interface {v2}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 52
    .line 53
    .line 54
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 55
    :goto_2
    monitor-exit v0

    .line 56
    throw v1
.end method

.method public final n()Lcom/adguard/filter/NativeNetworkFilter;
    .locals 6

    .line 1
    iget-object v0, p0, LW0/c;->k:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, LW0/c;->l:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_5

    .line 5
    .line 6
    if-eqz v1, :cond_3

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :try_start_1
    iget-object v2, p0, LW0/c;->j:Lcom/adguard/corelibs/proxy/ProxyServer;

    .line 10
    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    invoke-virtual {v2}, Lcom/adguard/corelibs/proxy/ProxyServer;->openProxyFilter()Lcom/adguard/corelibs/proxy/ProxyFilter;

    .line 14
    .line 15
    .line 16
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 17
    :try_start_2
    invoke-virtual {v2}, Lcom/adguard/corelibs/proxy/ProxyFilter;->cloneNetworkFilter()Lcom/adguard/filter/NativeNetworkFilter;

    .line 18
    .line 19
    .line 20
    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 21
    :try_start_3
    sget-object v4, Le7/E;->a:Le7/E;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 22
    .line 23
    :try_start_4
    invoke-static {v2, v1}, Lq7/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 24
    .line 25
    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    monitor-exit v0

    .line 29
    return-object v3

    .line 30
    :cond_0
    :try_start_5
    const-string v1, "Required value was null."

    .line 31
    .line 32
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 42
    :catchall_0
    move-exception v1

    .line 43
    goto :goto_1

    .line 44
    :catchall_1
    move-exception v1

    .line 45
    goto :goto_0

    .line 46
    :catchall_2
    move-exception v3

    .line 47
    move-object v5, v3

    .line 48
    move-object v3, v1

    .line 49
    move-object v1, v5

    .line 50
    :goto_0
    :try_start_6
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 51
    :catchall_3
    move-exception v4

    .line 52
    :try_start_7
    invoke-static {v2, v1}, Lq7/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    throw v4
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 56
    :catchall_4
    move-exception v2

    .line 57
    move-object v3, v1

    .line 58
    move-object v1, v2

    .line 59
    goto :goto_1

    .line 60
    :cond_1
    :try_start_8
    const-string v2, "Required value was null."

    .line 61
    .line 62
    new-instance v3, Ljava/lang/IllegalStateException;

    .line 63
    .line 64
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-direct {v3, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw v3
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 72
    :goto_1
    if-eqz v3, :cond_2

    .line 73
    .line 74
    :try_start_9
    invoke-interface {v3}, Ljava/io/Closeable;->close()V

    .line 75
    .line 76
    .line 77
    goto :goto_2

    .line 78
    :catchall_5
    move-exception v1

    .line 79
    goto :goto_3

    .line 80
    :cond_2
    :goto_2
    throw v1

    .line 81
    :cond_3
    const-string v1, "Proxy server is not running"

    .line 82
    .line 83
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 84
    .line 85
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw v2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 93
    :goto_3
    monitor-exit v0

    .line 94
    throw v1
.end method

.method public final p(Lcom/adguard/android/storage/RoutingMode;Li1/g;Lcom/adguard/corelibs/proxy/ProxyServerConfig;LW0/a;Li1/h;)Lcom/adguard/corelibs/proxy/ProxyServer;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    new-instance v4, Lkotlin/jvm/internal/E;

    .line 8
    .line 9
    invoke-direct {v4}, Lkotlin/jvm/internal/E;-><init>()V

    .line 10
    .line 11
    .line 12
    const/4 v5, 0x1

    .line 13
    iput v5, v4, Lkotlin/jvm/internal/E;->e:I

    .line 14
    .line 15
    sget-object v0, Lcom/adguard/android/storage/RoutingMode;->AutoProxy:Lcom/adguard/android/storage/RoutingMode;

    .line 16
    .line 17
    if-ne v2, v0, :cond_0

    .line 18
    .line 19
    sget-object v6, LW0/c;->q:LC3/n;

    .line 20
    .line 21
    :try_start_0
    sget-object v0, LI5/c;->a:LI5/c;

    .line 22
    .line 23
    const-string v7, "cat /sys/fs/selinux/enforce"

    .line 24
    .line 25
    filled-new-array {v7}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    new-instance v8, LW0/b;

    .line 30
    .line 31
    invoke-direct {v8, v4}, LW0/b;-><init>(Lkotlin/jvm/internal/E;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v7, v8}, LI5/c;->d([Ljava/lang/String;LI5/d$c;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    const-string v7, "Failed to get SELinux \'enforced\' state"

    .line 40
    .line 41
    invoke-interface {v6, v7, v0}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    :goto_0
    new-instance v15, LW0/c$d;

    .line 45
    .line 46
    invoke-direct {v15, v2, v3, v4}, LW0/c$d;-><init>(Lcom/adguard/android/storage/RoutingMode;Li1/g;Lkotlin/jvm/internal/E;)V

    .line 47
    .line 48
    .line 49
    sget-object v0, LW0/c$c;->b:[I

    .line 50
    .line 51
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    aget v0, v0, v2

    .line 56
    .line 57
    if-eq v0, v5, :cond_3

    .line 58
    .line 59
    const/4 v2, 0x2

    .line 60
    if-eq v0, v2, :cond_2

    .line 61
    .line 62
    const/4 v2, 0x3

    .line 63
    if-ne v0, v2, :cond_1

    .line 64
    .line 65
    new-instance v0, LX0/a$a;

    .line 66
    .line 67
    sget-object v2, LW0/c$e;->e:LW0/c$e;

    .line 68
    .line 69
    move-object/from16 v4, p5

    .line 70
    .line 71
    invoke-direct {v0, v4, v3, v2}, LX0/a$a;-><init>(Li1/h;Li1/g;Lt7/a;)V

    .line 72
    .line 73
    .line 74
    :goto_1
    move-object v14, v0

    .line 75
    goto :goto_2

    .line 76
    :cond_1
    new-instance v0, Le7/l;

    .line 77
    .line 78
    invoke-direct {v0}, Le7/l;-><init>()V

    .line 79
    .line 80
    .line 81
    throw v0

    .line 82
    :cond_2
    new-instance v0, LX0/a$b;

    .line 83
    .line 84
    invoke-direct {v0}, LX0/a$b;-><init>()V

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_3
    new-instance v0, LX0/a$c;

    .line 89
    .line 90
    iget-object v3, v1, LW0/c;->i:Ly1/l;

    .line 91
    .line 92
    const/4 v6, 0x2

    .line 93
    const/4 v7, 0x0

    .line 94
    const-wide/16 v4, 0x0

    .line 95
    .line 96
    move-object v2, v0

    .line 97
    invoke-direct/range {v2 .. v7}, LX0/a$c;-><init>(Ly1/l;JILkotlin/jvm/internal/h;)V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :goto_2
    new-instance v0, LW0/c$b;

    .line 102
    .line 103
    iget-object v9, v1, LW0/c;->e:Landroid/content/Context;

    .line 104
    .line 105
    sget v10, LW0/c;->p:I

    .line 106
    .line 107
    iget-object v13, v1, LW0/c;->m:Ljava/util/concurrent/ExecutorService;

    .line 108
    .line 109
    move-object v8, v0

    .line 110
    move-object/from16 v11, p3

    .line 111
    .line 112
    move-object/from16 v12, p4

    .line 113
    .line 114
    invoke-direct/range {v8 .. v15}, LW0/c$b;-><init>(Landroid/content/Context;ILcom/adguard/corelibs/proxy/ProxyServerConfig;Lcom/adguard/corelibs/proxy/ProxyServerListener;Ljava/util/concurrent/ExecutorService;LX0/a;Lkotlin/jvm/functions/Function1;)V

    .line 115
    .line 116
    .line 117
    return-object v0
.end method
