.class public final LI2/e;
.super Ljava/lang/Object;
.source "ConnectivityManager.kt"

# interfaces
.implements LI2/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI2/e$a;,
        LI2/e$b;,
        LI2/e$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u0000 \u00122\u00020\u0001:\u0003%\')B1\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rB+\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000c\u0010\u0010J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ%\u0010#\u001a\u00020 2\u000c\u0010!\u001a\u0008\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\"\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008)\u0010*R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010,R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010.R\u0016\u00102\u001a\u0004\u0018\u00010/8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00080\u00101R\u0016\u00106\u001a\u0004\u0018\u0001038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00084\u00105R$\u0010<\u001a\u0012\u0012\u0004\u0012\u00020807j\u0008\u0012\u0004\u0012\u000208`98\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008:\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u0010?R*\u0010G\u001a\u00020A2\u0006\u0010B\u001a\u00020A8\u0016@RX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0015\u0010C\u001a\u0004\u0008%\u0010D\"\u0004\u0008E\u0010F\u00a8\u0006H"
    }
    d2 = {
        "LI2/e;",
        "LI2/h;",
        "Landroid/content/Context;",
        "context",
        "Lp2/e;",
        "bus",
        "LI2/i;",
        "internetChecker",
        "Lp2/O;",
        "scheduler",
        "Lp2/K;",
        "serialForConnectivityState",
        "<init>",
        "(Landroid/content/Context;Lp2/e;LI2/i;Lp2/O;Lp2/K;)V",
        "Lp2/M;",
        "threading",
        "(Landroid/content/Context;Lp2/e;Lp2/M;LI2/i;)V",
        "",
        "k",
        "()Ljava/lang/String;",
        "LI2/e$c;",
        "j",
        "()LI2/e$c;",
        "Lm6/E;",
        "n",
        "()V",
        "Landroid/net/NetworkCapabilities;",
        "networkCapabilities",
        "",
        "l",
        "(Landroid/net/NetworkCapabilities;)Z",
        "",
        "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        "activeTypes",
        "currentNetworkType",
        "m",
        "(Ljava/util/List;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        "a",
        "Landroid/content/Context;",
        "b",
        "Lp2/e;",
        "c",
        "LI2/i;",
        "d",
        "Lp2/O;",
        "e",
        "Lp2/K;",
        "Landroid/net/ConnectivityManager;",
        "f",
        "Landroid/net/ConnectivityManager;",
        "androidManager",
        "Landroid/net/wifi/WifiManager;",
        "g",
        "Landroid/net/wifi/WifiManager;",
        "wifiManager",
        "Ljava/util/ArrayList;",
        "LI2/k;",
        "Lkotlin/collections/ArrayList;",
        "h",
        "Ljava/util/ArrayList;",
        "networkConnectivityCheckers",
        "",
        "i",
        "Ljava/lang/Object;",
        "connectivitySync",
        "LI2/f;",
        "value",
        "LI2/f;",
        "()LI2/f;",
        "o",
        "(LI2/f;)V",
        "connectivityState",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final k:LI2/e$a;

.field public static final l:LF2/n;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lp2/e;

.field public final c:LI2/i;

.field public final d:Lp2/O;

.field public final e:Lp2/K;

.field public final f:Landroid/net/ConnectivityManager;

.field public final g:Landroid/net/wifi/WifiManager;

.field public final h:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "LI2/k;",
            ">;"
        }
    .end annotation
.end field

.field public final i:Ljava/lang/Object;

.field public volatile j:LI2/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LI2/e$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LI2/e$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LI2/e;->k:LI2/e$a;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, LI2/e;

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
    sput-object v0, LI2/e;->l:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lp2/e;LI2/i;Lp2/O;Lp2/K;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LI2/e;->a:Landroid/content/Context;

    .line 3
    iput-object p2, p0, LI2/e;->b:Lp2/e;

    .line 4
    iput-object p3, p0, LI2/e;->c:LI2/i;

    .line 5
    iput-object p4, p0, LI2/e;->d:Lp2/O;

    .line 6
    iput-object p5, p0, LI2/e;->e:Lp2/K;

    .line 7
    const-class p2, Landroid/net/ConnectivityManager;

    invoke-static {p1, p2}, Landroidx/core/content/ContextCompat;->getSystemService(Landroid/content/Context;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/net/ConnectivityManager;

    iput-object p2, p0, LI2/e;->f:Landroid/net/ConnectivityManager;

    .line 8
    const-class p3, Landroid/net/wifi/WifiManager;

    invoke-static {p1, p3}, Landroidx/core/content/ContextCompat;->getSystemService(Landroid/content/Context;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/net/wifi/WifiManager;

    iput-object p1, p0, LI2/e;->g:Landroid/net/wifi/WifiManager;

    .line 9
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LI2/e;->h:Ljava/util/ArrayList;

    .line 10
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI2/e;->i:Ljava/lang/Object;

    .line 11
    new-instance p1, LI2/l;

    invoke-direct {p1}, LI2/l;-><init>()V

    iput-object p1, p0, LI2/e;->j:LI2/f;

    .line 12
    sget-object p1, LI2/e;->l:LF2/n;

    const-string p3, "Connectivity manager is initializing..."

    invoke-interface {p1, p3}, LF2/n;->info(Ljava/lang/String;)V

    if-eqz p2, :cond_0

    .line 13
    new-instance p3, Landroid/net/NetworkRequest$Builder;

    invoke-direct {p3}, Landroid/net/NetworkRequest$Builder;-><init>()V

    .line 14
    invoke-virtual {p3}, Landroid/net/NetworkRequest$Builder;->build()Landroid/net/NetworkRequest;

    move-result-object p3

    .line 15
    :try_start_0
    new-instance p4, LI2/e$b;

    invoke-direct {p4, p0}, LI2/e$b;-><init>(LI2/e;)V

    invoke-virtual {p2, p3, p4}, Landroid/net/ConnectivityManager;->registerNetworkCallback(Landroid/net/NetworkRequest;Landroid/net/ConnectivityManager$NetworkCallback;)V

    .line 16
    const-string p2, "Connectivity manager registered the network callback successful"

    invoke-interface {p1, p2}, LF2/n;->info(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 17
    sget-object p2, LI2/e;->l:LF2/n;

    const-string p3, "Error occurred while Connectivity manager registering"

    invoke-interface {p2, p3, p1}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    .line 18
    :cond_0
    sget-object p2, Ln2/a;->a:Ln2/a;

    invoke-virtual {p2}, Ln2/a;->b()Ljava/lang/String;

    move-result-object p2

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string p4, "Can\'t register a network callback, this Android version doesn\'t have the Connectivity manager, current: "

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, p2}, LF2/n;->error(Ljava/lang/String;)V

    .line 19
    :goto_0
    sget-object p1, LI2/e;->l:LF2/n;

    const-string p2, "Connectivity manager is initialized"

    invoke-interface {p1, p2}, LF2/n;->info(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lp2/e;Lp2/M;LI2/i;)V
    .locals 7

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bus"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "threading"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "internetChecker"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    invoke-interface {p3}, Lp2/M;->getBackground()Lp2/O;

    move-result-object v5

    .line 25
    const-string v0, "connectivity-state-update"

    invoke-interface {p3, v0}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    move-result-object v6

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p4

    .line 26
    invoke-direct/range {v1 .. v6}, LI2/e;-><init>(Landroid/content/Context;Lp2/e;LI2/i;Lp2/O;Lp2/K;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Lp2/e;Lp2/M;LI2/i;ILkotlin/jvm/internal/h;)V
    .locals 6

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    .line 20
    new-instance p4, LI2/b;

    .line 21
    const-class p5, Landroid/net/ConnectivityManager;

    invoke-static {p1, p5}, Landroidx/core/content/ContextCompat;->getSystemService(Landroid/content/Context;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p5

    move-object v1, p5

    check-cast v1, Landroid/net/ConnectivityManager;

    const/4 v4, 0x2

    const/4 v5, 0x0

    const-wide/16 v2, 0x0

    move-object v0, p4

    .line 22
    invoke-direct/range {v0 .. v5}, LI2/b;-><init>(Landroid/net/ConnectivityManager;JILkotlin/jvm/internal/h;)V

    .line 23
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, LI2/e;-><init>(Landroid/content/Context;Lp2/e;Lp2/M;LI2/i;)V

    return-void
.end method

.method public static final synthetic b(LI2/e;)LI2/i;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/e;->c:LI2/i;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c()LF2/n;
    .locals 1

    .line 1
    sget-object v0, LI2/e;->l:LF2/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic d(LI2/e;)Ljava/util/ArrayList;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/e;->h:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(LI2/e;)Lp2/O;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/e;->d:Lp2/O;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(LI2/e;Landroid/net/NetworkCapabilities;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/e;->l(Landroid/net/NetworkCapabilities;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic g(LI2/e;Ljava/util/List;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LI2/e;->m(Ljava/util/List;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic h(LI2/e;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LI2/e;->n()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic i(LI2/e;LI2/f;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI2/e;->o(LI2/f;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a()LI2/f;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/e;->j:LI2/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j()LI2/e$c;
    .locals 2

    .line 1
    new-instance v0, LI2/e$c;

    .line 2
    .line 3
    invoke-virtual {p0}, LI2/e;->a()LI2/f;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, LI2/e$c;-><init>(LI2/f;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final k()Ljava/lang/String;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, LI2/e;->g:Landroid/net/wifi/WifiManager;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {v1}, Landroid/net/wifi/WifiManager;->getConnectionInfo()Landroid/net/wifi/WifiInfo;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v1}, Landroid/net/wifi/WifiInfo;->getSSID()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    const-string v2, "<unknown ssid>"

    .line 19
    .line 20
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    xor-int/lit8 v2, v2, 0x1

    .line 25
    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    move-object v0, v1

    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception v1

    .line 31
    sget-object v2, LI2/e;->l:LF2/n;

    .line 32
    .line 33
    const-string v3, "Failed to get Wi-Fi connection info"

    .line 34
    .line 35
    invoke-interface {v2, v3, v1}, LF2/n;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    :goto_0
    return-object v0
.end method

.method public final l(Landroid/net/NetworkCapabilities;)Z
    .locals 1

    .line 1
    const/16 v0, 0x12

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/net/NetworkCapabilities;->hasCapability(I)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    xor-int/lit8 p1, p1, 0x1

    .line 8
    .line 9
    return p1
.end method

.method public final m(Ljava/util/List;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
            ">;",
            "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
            ")",
            "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, LA2/g;->a(Ljava/util/Collection;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    if-eqz p1, :cond_2

    .line 10
    .line 11
    invoke-interface {p1, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_1
    invoke-static {p1}, Ln6/q;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    move-object p2, p1

    .line 23
    check-cast p2, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 24
    .line 25
    :goto_1
    if-eqz p2, :cond_2

    .line 26
    .line 27
    goto :goto_2

    .line 28
    :cond_2
    sget-object p2, Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;->None:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 29
    .line 30
    :goto_2
    return-object p2
.end method

.method public final n()V
    .locals 2

    .line 1
    iget-object v0, p0, LI2/e;->e:Lp2/K;

    .line 2
    .line 3
    new-instance v1, LI2/e$d;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LI2/e$d;-><init>(LI2/e;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final o(LI2/f;)V
    .locals 5

    .line 1
    iget-object v0, p0, LI2/e;->i:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LI2/e;->j:LI2/f;

    .line 5
    .line 6
    invoke-static {v1, p1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    sget-object p1, LI2/e;->l:LF2/n;

    .line 13
    .line 14
    const-string v1, "Network information hasn\'t been changed, let\'s do not notify about the network is changed to anybody"

    .line 15
    .line 16
    invoke-interface {p1, v1}, LF2/n;->debug(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    monitor-exit v0

    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    :try_start_1
    sget-object v1, LI2/e;->l:LF2/n;

    .line 24
    .line 25
    iget-object v2, p0, LI2/e;->j:LI2/f;

    .line 26
    .line 27
    new-instance v3, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string v4, "Network info changed, old: "

    .line 33
    .line 34
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v2, ", new: "

    .line 41
    .line 42
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-interface {v1, v2}, LF2/n;->info(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    iget-object v1, p0, LI2/e;->b:Lp2/e;

    .line 56
    .line 57
    const-class v2, LI2/f;

    .line 58
    .line 59
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-interface {v1, v2, p1}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    iget-object v1, p0, LI2/e;->b:Lp2/e;

    .line 67
    .line 68
    new-instance v2, LI2/g;

    .line 69
    .line 70
    iget-object v3, p0, LI2/e;->j:LI2/f;

    .line 71
    .line 72
    invoke-direct {v2, v3, p1}, LI2/g;-><init>(LI2/f;LI2/f;)V

    .line 73
    .line 74
    .line 75
    const-class v3, LI2/g;

    .line 76
    .line 77
    invoke-static {v3}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-interface {v1, v3, v2}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    iput-object p1, p0, LI2/e;->j:LI2/f;

    .line 85
    .line 86
    sget-object p1, Lm6/E;->a:Lm6/E;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 87
    .line 88
    monitor-exit v0

    .line 89
    return-void

    .line 90
    :goto_0
    monitor-exit v0

    .line 91
    throw p1
.end method
