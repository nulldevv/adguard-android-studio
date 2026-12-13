.class public final Lt1/Q;
.super Ljava/lang/Object;
.source "ProtectionSettingsStorageImpl.kt"

# interfaces
.implements Lt1/P;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000b\n\u0002\u0008\u000b\n\u0002\u0010\u000e\n\u0002\u0008\r\n\u0002\u0010\u0008\n\u0002\u0008\u000c\n\u0002\u0010\t\n\u0002\u0008\u001b\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000fR:\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016\"\u0004\u0008\u0017\u0010\u0018R.\u0010!\u001a\u0004\u0018\u00010\u001a2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001e\"\u0004\u0008\u001f\u0010 R.\u0010%\u001a\u0004\u0018\u00010\u001a2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\"\u0010\u001c\u001a\u0004\u0008#\u0010\u001e\"\u0004\u0008$\u0010 R.\u0010-\u001a\u0004\u0018\u00010&2\u0008\u0010\u0012\u001a\u0004\u0018\u00010&8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\'\u0010(\u001a\u0004\u0008)\u0010*\"\u0004\u0008+\u0010,R.\u00100\u001a\u0004\u0018\u00010&2\u0008\u0010\u0012\u001a\u0004\u0018\u00010&8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001d\u0010(\u001a\u0004\u0008.\u0010*\"\u0004\u0008/\u0010,R\u001b\u00103\u001a\u00020&8VX\u0096\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008#\u00101\u001a\u0004\u00082\u0010*R.\u00109\u001a\u0004\u0018\u0001042\u0008\u0010\u0012\u001a\u0004\u0018\u0001048V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0015\u00105\u001a\u0004\u0008\u0013\u00106\"\u0004\u00087\u00108R.\u0010=\u001a\u0004\u0018\u00010\u001a2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008:\u0010\u001c\u001a\u0004\u0008;\u0010\u001e\"\u0004\u0008<\u0010 R.\u0010@\u001a\u0004\u0018\u00010\u001a2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008>\u0010\u001c\u001a\u0004\u0008?\u0010\u001e\"\u0004\u0008:\u0010 R.\u0010H\u001a\u0004\u0018\u00010A2\u0008\u0010\u0012\u001a\u0004\u0018\u00010A8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008B\u0010C\u001a\u0004\u0008D\u0010E\"\u0004\u0008F\u0010GR.\u0010L\u001a\u0004\u0018\u00010A2\u0008\u0010\u0012\u001a\u0004\u0018\u00010A8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008I\u0010C\u001a\u0004\u0008J\u0010E\"\u0004\u0008K\u0010GR.\u0010O\u001a\u0004\u0018\u00010\u001a2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008M\u0010\u001c\u001a\u0004\u0008\'\u0010\u001e\"\u0004\u0008N\u0010 R.\u0010Q\u001a\u0004\u0018\u00010&2\u0008\u0010\u0012\u001a\u0004\u0018\u00010&8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008.\u0010(\u001a\u0004\u0008\"\u0010*\"\u0004\u0008P\u0010,R.\u0010T\u001a\u0004\u0018\u00010&2\u0008\u0010\u0012\u001a\u0004\u0018\u00010&8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008R\u0010(\u001a\u0004\u0008\u000e\u0010*\"\u0004\u0008S\u0010,R.\u0010V\u001a\u0004\u0018\u00010\u001a2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008?\u0010\u001c\u001a\u0004\u0008\n\u0010\u001e\"\u0004\u0008U\u0010 R.\u0010Y\u001a\u0004\u0018\u0001042\u0008\u0010\u0012\u001a\u0004\u0018\u0001048V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008W\u00105\u001a\u0004\u0008\u001b\u00106\"\u0004\u0008X\u00108R.\u0010\\\u001a\u0004\u0018\u0001042\u0008\u0010\u0012\u001a\u0004\u0018\u0001048V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008Z\u00105\u001a\u0004\u0008\u000c\u00106\"\u0004\u0008[\u00108R(\u0010b\u001a\u0004\u0018\u00010]2\u0008\u0010\u0012\u001a\u0004\u0018\u00010]8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008^\u0010_\"\u0004\u0008`\u0010a\u00a8\u0006c"
    }
    d2 = {
        "Lt1/Q;",
        "Lt1/P;",
        "Lr3/b;",
        "prefsAdapter",
        "La3/c;",
        "jsonSerializer",
        "Lo3/a;",
        "fsAdapter",
        "<init>",
        "(Lr3/b;La3/c;Lo3/a;)V",
        "a",
        "Lr3/b;",
        "b",
        "La3/c;",
        "c",
        "Lo3/a;",
        "",
        "Lo1/o;",
        "value",
        "d",
        "Ljava/util/List;",
        "j",
        "()Ljava/util/List;",
        "setPortRanges",
        "(Ljava/util/List;)V",
        "portRanges",
        "",
        "e",
        "Ljava/lang/Boolean;",
        "h",
        "()Ljava/lang/Boolean;",
        "setRemovedHtmlLogEnabled",
        "(Ljava/lang/Boolean;)V",
        "removedHtmlLogEnabled",
        "f",
        "i",
        "setScriptletsDebuggingEnabled",
        "scriptletsDebuggingEnabled",
        "",
        "g",
        "Ljava/lang/String;",
        "K",
        "()Ljava/lang/String;",
        "setExcludedPackagesAndUids",
        "(Ljava/lang/String;)V",
        "excludedPackagesAndUids",
        "p",
        "setQuicBypassPackages",
        "quicBypassPackages",
        "Lm6/g;",
        "S",
        "certificatesCacheDir",
        "",
        "Ljava/lang/Integer;",
        "()Ljava/lang/Integer;",
        "setProxyPort",
        "(Ljava/lang/Integer;)V",
        "proxyPort",
        "k",
        "v",
        "setReconfigureAutoProxyOnNetworkChange",
        "reconfigureAutoProxyOnNetworkChange",
        "l",
        "r",
        "lastTimeProtectionEnabled",
        "",
        "m",
        "Ljava/lang/Long;",
        "k0",
        "()Ljava/lang/Long;",
        "setVpnRevocationRecoveryDelay",
        "(Ljava/lang/Long;)V",
        "vpnRevocationRecoveryDelay",
        "n",
        "C",
        "setVpnRevocationRecoveryRescheduleDelay",
        "vpnRevocationRecoveryRescheduleDelay",
        "o",
        "setIpv6FilteringEnabled",
        "ipv6FilteringEnabled",
        "setExcludedIPv4Routes",
        "excludedIPv4Routes",
        "q",
        "setExcludedIPv6Routes",
        "excludedIPv6Routes",
        "setTcpKeepAliveProbes",
        "tcpKeepAliveProbes",
        "s",
        "setTcpKeepAliveIdleTimeSeconds",
        "tcpKeepAliveIdleTimeSeconds",
        "t",
        "setTcpKeepAliveTimeoutSeconds",
        "tcpKeepAliveTimeoutSeconds",
        "Lcom/adguard/android/storage/RoutingMode;",
        "q0",
        "()Lcom/adguard/android/storage/RoutingMode;",
        "setRoutingMode",
        "(Lcom/adguard/android/storage/RoutingMode;)V",
        "routingMode",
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
.field public final a:Lr3/b;

.field public final b:La3/c;

.field public final c:Lo3/a;

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lo1/o;",
            ">;"
        }
    .end annotation
.end field

.field public e:Ljava/lang/Boolean;

.field public f:Ljava/lang/Boolean;

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/String;

.field public final i:Lm6/g;

.field public j:Ljava/lang/Integer;

.field public k:Ljava/lang/Boolean;

.field public l:Ljava/lang/Boolean;

.field public m:Ljava/lang/Long;

.field public n:Ljava/lang/Long;

.field public o:Ljava/lang/Boolean;

.field public p:Ljava/lang/String;

.field public q:Ljava/lang/String;

.field public r:Ljava/lang/Boolean;

.field public s:Ljava/lang/Integer;

.field public t:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(Lr3/b;La3/c;Lo3/a;)V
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
    const-string v0, "fsAdapter"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lt1/Q;->a:Lr3/b;

    .line 20
    .line 21
    iput-object p2, p0, Lt1/Q;->b:La3/c;

    .line 22
    .line 23
    iput-object p3, p0, Lt1/Q;->c:Lo3/a;

    .line 24
    .line 25
    new-instance p1, Lt1/Q$a;

    .line 26
    .line 27
    invoke-direct {p1, p0}, Lt1/Q$a;-><init>(Lt1/Q;)V

    .line 28
    .line 29
    .line 30
    invoke-static {p1}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Lt1/Q;->i:Lm6/g;

    .line 35
    .line 36
    return-void
.end method

.method public static final synthetic l(Lt1/Q;)Lo3/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lt1/Q;->c:Lo3/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic m(Lt1/Q;)La3/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lt1/Q;->b:La3/c;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public C()Ljava/lang/Long;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/Q;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->VpnRevocationRecoveryRescheduleDelay:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/Q;->n:Ljava/lang/Long;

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

.method public K()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/Q;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->ExcludedPackagesAndUids:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/Q;->g:Ljava/lang/String;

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

.method public S()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lt1/Q;->i:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    return-object v0
.end method

.method public a()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/Q;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->TcpKeepAliveProbes:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/Q;->r:Ljava/lang/Boolean;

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

.method public b()Ljava/lang/Integer;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/Q;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->TcpKeepAliveTimeoutSeconds:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/Q;->t:Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->p(Lh3/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public c()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/Q;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->ExcludedIPv6Routes:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/Q;->q:Ljava/lang/String;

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

.method public d()Ljava/lang/Integer;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/Q;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->ProxyPort:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/Q;->j:Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->p(Lh3/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public e()Ljava/lang/Integer;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/Q;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->TcpKeepAliveIdleTimeSeconds:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/Q;->s:Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->p(Lh3/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public f()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/Q;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->ExcludedIPv4Routes:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/Q;->p:Ljava/lang/String;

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

.method public g()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/Q;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->IPv6FilteringEnabled:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/Q;->o:Ljava/lang/Boolean;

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

.method public h()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/Q;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->RemovedHtmlLogEnabled:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/Q;->e:Ljava/lang/Boolean;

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

.method public i()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/Q;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->ScriptletsDebuggingEnabled:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/Q;->f:Ljava/lang/Boolean;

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

.method public j()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lo1/o;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt1/Q;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->PortRanges:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/Q;->d:Ljava/util/List;

    .line 6
    .line 7
    new-instance v3, Lt1/Q$b;

    .line 8
    .line 9
    invoke-direct {v3, p0}, Lt1/Q$b;-><init>(Lt1/Q;)V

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

.method public k(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lt1/Q;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->LastTimeProtectionEnabled:Lo1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lr3/b;->q(Lh3/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public k0()Ljava/lang/Long;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/Q;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->VpnRevocationRecoveryDelay:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/Q;->m:Ljava/lang/Long;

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

.method public p()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/Q;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->QuicBypassPackages:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/Q;->h:Ljava/lang/String;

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

.method public q0()Lcom/adguard/android/storage/RoutingMode;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/Q;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->RoutingMode:Lo1/p;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/android/storage/RoutingMode;->Companion:Lcom/adguard/android/storage/RoutingMode$Companion;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->j(Lh3/c;Lt4/e$a;)Lt4/e;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/adguard/android/storage/RoutingMode;

    .line 12
    .line 13
    return-object v0
.end method

.method public r()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/Q;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->LastTimeProtectionEnabled:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/Q;->l:Ljava/lang/Boolean;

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

.method public v()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/Q;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->ReconfigureAutoProxyOnNetworkChange:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/Q;->k:Ljava/lang/Boolean;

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
