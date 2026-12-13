.class public final LE1/Q;
.super Ljava/lang/Object;
.source "ProtectionSettingsStorageImpl.kt"

# interfaces
.implements LE1/P;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000b\n\u0002\u0008\u000b\n\u0002\u0010\u000e\n\u0002\u0008\u000f\n\u0002\u0010\u0008\n\u0002\u0008\u000f\n\u0002\u0010\t\n\u0002\u0008#\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000fR:\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016\"\u0004\u0008\u0017\u0010\u0018R.\u0010!\u001a\u0004\u0018\u00010\u001a2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001e\"\u0004\u0008\u001f\u0010 R.\u0010%\u001a\u0004\u0018\u00010\u001a2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\"\u0010\u001c\u001a\u0004\u0008#\u0010\u001e\"\u0004\u0008$\u0010 R.\u0010-\u001a\u0004\u0018\u00010&2\u0008\u0010\u0012\u001a\u0004\u0018\u00010&8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\'\u0010(\u001a\u0004\u0008)\u0010*\"\u0004\u0008+\u0010,R.\u00101\u001a\u0004\u0018\u00010&2\u0008\u0010\u0012\u001a\u0004\u0018\u00010&8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008.\u0010(\u001a\u0004\u0008/\u0010*\"\u0004\u00080\u0010,R\u001b\u00105\u001a\u00020&8VX\u0096\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00082\u00103\u001a\u0004\u00084\u0010*R.\u0010=\u001a\u0004\u0018\u0001062\u0008\u0010\u0012\u001a\u0004\u0018\u0001068V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u00087\u00108\u001a\u0004\u00089\u0010:\"\u0004\u0008;\u0010<R.\u0010A\u001a\u0004\u0018\u00010\u001a2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008>\u0010\u001c\u001a\u0004\u0008?\u0010\u001e\"\u0004\u0008@\u0010 R.\u0010E\u001a\u0004\u0018\u00010\u001a2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008B\u0010\u001c\u001a\u0004\u0008C\u0010\u001e\"\u0004\u0008D\u0010 R.\u0010M\u001a\u0004\u0018\u00010F2\u0008\u0010\u0012\u001a\u0004\u0018\u00010F8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008G\u0010H\u001a\u0004\u0008I\u0010J\"\u0004\u0008K\u0010LR.\u0010Q\u001a\u0004\u0018\u00010F2\u0008\u0010\u0012\u001a\u0004\u0018\u00010F8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008N\u0010H\u001a\u0004\u0008O\u0010J\"\u0004\u0008P\u0010LR.\u0010U\u001a\u0004\u0018\u00010\u001a2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008R\u0010\u001c\u001a\u0004\u0008S\u0010\u001e\"\u0004\u0008T\u0010 R.\u0010Y\u001a\u0004\u0018\u00010&2\u0008\u0010\u0012\u001a\u0004\u0018\u00010&8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008V\u0010(\u001a\u0004\u0008W\u0010*\"\u0004\u0008X\u0010,R.\u0010]\u001a\u0004\u0018\u00010&2\u0008\u0010\u0012\u001a\u0004\u0018\u00010&8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008Z\u0010(\u001a\u0004\u0008[\u0010*\"\u0004\u0008\\\u0010,R.\u0010a\u001a\u0004\u0018\u00010\u001a2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u001a8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008^\u0010\u001c\u001a\u0004\u0008_\u0010\u001e\"\u0004\u0008`\u0010 R.\u0010e\u001a\u0004\u0018\u0001062\u0008\u0010\u0012\u001a\u0004\u0018\u0001068V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008b\u00108\u001a\u0004\u0008c\u0010:\"\u0004\u0008d\u0010<R.\u0010i\u001a\u0004\u0018\u0001062\u0008\u0010\u0012\u001a\u0004\u0018\u0001068V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008f\u00108\u001a\u0004\u0008g\u0010:\"\u0004\u0008h\u0010<R(\u0010o\u001a\u0004\u0018\u00010j2\u0008\u0010\u0012\u001a\u0004\u0018\u00010j8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008k\u0010l\"\u0004\u0008m\u0010n\u00a8\u0006p"
    }
    d2 = {
        "LE1/Q;",
        "LE1/P;",
        "Lo4/b;",
        "prefsAdapter",
        "LX3/c;",
        "jsonSerializer",
        "Ll4/c;",
        "fsAdapter",
        "<init>",
        "(Lo4/b;LX3/c;Ll4/c;)V",
        "a",
        "Lo4/b;",
        "b",
        "LX3/c;",
        "c",
        "Ll4/c;",
        "",
        "Lz1/o;",
        "value",
        "d",
        "Ljava/util/List;",
        "x",
        "()Ljava/util/List;",
        "J3",
        "(Ljava/util/List;)V",
        "portRanges",
        "",
        "e",
        "Ljava/lang/Boolean;",
        "Q1",
        "()Ljava/lang/Boolean;",
        "E3",
        "(Ljava/lang/Boolean;)V",
        "removedHtmlLogEnabled",
        "f",
        "T1",
        "A3",
        "scriptletsDebuggingEnabled",
        "",
        "g",
        "Ljava/lang/String;",
        "L1",
        "()Ljava/lang/String;",
        "b2",
        "(Ljava/lang/String;)V",
        "excludedPackagesAndUids",
        "h",
        "X",
        "w0",
        "quicBypassPackages",
        "i",
        "Le7/g;",
        "f2",
        "certificatesCacheDir",
        "",
        "j",
        "Ljava/lang/Integer;",
        "y0",
        "()Ljava/lang/Integer;",
        "K3",
        "(Ljava/lang/Integer;)V",
        "proxyPort",
        "k",
        "u0",
        "x3",
        "reconfigureAutoProxyOnNetworkChange",
        "l",
        "d0",
        "H3",
        "lastTimeProtectionEnabled",
        "",
        "m",
        "Ljava/lang/Long;",
        "h3",
        "()Ljava/lang/Long;",
        "B3",
        "(Ljava/lang/Long;)V",
        "vpnRevocationRecoveryDelay",
        "n",
        "h1",
        "C3",
        "vpnRevocationRecoveryRescheduleDelay",
        "o",
        "F1",
        "z3",
        "ipv6FilteringEnabled",
        "p",
        "s1",
        "G3",
        "excludedIPv4Routes",
        "q",
        "v0",
        "F3",
        "excludedIPv6Routes",
        "r",
        "O",
        "I3",
        "tcpKeepAliveProbes",
        "s",
        "K0",
        "D3",
        "tcpKeepAliveIdleTimeSeconds",
        "t",
        "V",
        "y3",
        "tcpKeepAliveTimeoutSeconds",
        "Lcom/adguard/android/storage/RoutingMode;",
        "w3",
        "()Lcom/adguard/android/storage/RoutingMode;",
        "b3",
        "(Lcom/adguard/android/storage/RoutingMode;)V",
        "routingMode",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lo4/b;

.field public final b:LX3/c;

.field public final c:Ll4/c;

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz1/o;",
            ">;"
        }
    .end annotation
.end field

.field public e:Ljava/lang/Boolean;

.field public f:Ljava/lang/Boolean;

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/String;

.field public final i:Le7/g;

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
.method public constructor <init>(Lo4/b;LX3/c;Ll4/c;)V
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
    const-string v0, "fsAdapter"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LE1/Q;->a:Lo4/b;

    .line 20
    .line 21
    iput-object p2, p0, LE1/Q;->b:LX3/c;

    .line 22
    .line 23
    iput-object p3, p0, LE1/Q;->c:Ll4/c;

    .line 24
    .line 25
    new-instance p1, LE1/Q$a;

    .line 26
    .line 27
    invoke-direct {p1, p0}, LE1/Q$a;-><init>(LE1/Q;)V

    .line 28
    .line 29
    .line 30
    invoke-static {p1}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, LE1/Q;->i:Le7/g;

    .line 35
    .line 36
    return-void
.end method

.method public static final synthetic a(LE1/Q;)Ll4/c;
    .locals 0

    .line 1
    iget-object p0, p0, LE1/Q;->c:Ll4/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b(LE1/Q;)LX3/c;
    .locals 0

    .line 1
    iget-object p0, p0, LE1/Q;->b:LX3/c;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public A3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ScriptletsDebuggingEnabled:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public B3(Ljava/lang/Long;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->VpnRevocationRecoveryDelay:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->b(Le4/c;Ljava/lang/Long;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public C3(Ljava/lang/Long;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->VpnRevocationRecoveryRescheduleDelay:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->b(Le4/c;Ljava/lang/Long;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public D3(Ljava/lang/Integer;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->TcpKeepAliveIdleTimeSeconds:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->t(Le4/c;Ljava/lang/Integer;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public E3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->RemovedHtmlLogEnabled:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public F1()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->IPv6FilteringEnabled:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/Q;->o:Ljava/lang/Boolean;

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

.method public F3(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ExcludedIPv6Routes:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->j(Le4/c;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public G3(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ExcludedIPv4Routes:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->j(Le4/c;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public H3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->LastTimeProtectionEnabled:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public I3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->TcpKeepAliveProbes:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public J3(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lz1/o;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->PortRanges:Lz1/p;

    .line 4
    .line 5
    new-instance v2, LE1/Q$c;

    .line 6
    .line 7
    invoke-direct {v2, p0}, LE1/Q$c;-><init>(LE1/Q;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1, p1, v2}, Lo4/b;->i(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public K0()Ljava/lang/Integer;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->TcpKeepAliveIdleTimeSeconds:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/Q;->s:Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->h(Le4/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public K3(Ljava/lang/Integer;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ProxyPort:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->t(Le4/c;Ljava/lang/Integer;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public L1()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ExcludedPackagesAndUids:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/Q;->g:Ljava/lang/String;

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

.method public O()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->TcpKeepAliveProbes:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/Q;->r:Ljava/lang/Boolean;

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

.method public Q1()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->RemovedHtmlLogEnabled:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/Q;->e:Ljava/lang/Boolean;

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

.method public T1()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ScriptletsDebuggingEnabled:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/Q;->f:Ljava/lang/Boolean;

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

.method public V()Ljava/lang/Integer;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->TcpKeepAliveTimeoutSeconds:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/Q;->t:Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->h(Le4/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public X()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->QuicBypassPackages:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/Q;->h:Ljava/lang/String;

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

.method public b2(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ExcludedPackagesAndUids:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->j(Le4/c;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public b3(Lcom/adguard/android/storage/RoutingMode;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->RoutingMode:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->d(Le4/c;Lx5/e;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public d0()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->LastTimeProtectionEnabled:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/Q;->l:Ljava/lang/Boolean;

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

.method public f2()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LE1/Q;->i:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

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

.method public h1()Ljava/lang/Long;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->VpnRevocationRecoveryRescheduleDelay:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/Q;->n:Ljava/lang/Long;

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

.method public h3()Ljava/lang/Long;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->VpnRevocationRecoveryDelay:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/Q;->m:Ljava/lang/Long;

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

.method public s1()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ExcludedIPv4Routes:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/Q;->p:Ljava/lang/String;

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

.method public u0()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ReconfigureAutoProxyOnNetworkChange:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/Q;->k:Ljava/lang/Boolean;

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

.method public v0()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ExcludedIPv6Routes:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/Q;->q:Ljava/lang/String;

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

.method public w0(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->QuicBypassPackages:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->j(Le4/c;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public w3()Lcom/adguard/android/storage/RoutingMode;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->RoutingMode:Lz1/p;

    .line 4
    .line 5
    sget-object v2, Lcom/adguard/android/storage/RoutingMode;->Companion:Lcom/adguard/android/storage/RoutingMode$Companion;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->p(Le4/c;Lx5/e$a;)Lx5/e;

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

.method public x()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lz1/o;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->PortRanges:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/Q;->d:Ljava/util/List;

    .line 6
    .line 7
    new-instance v3, LE1/Q$b;

    .line 8
    .line 9
    invoke-direct {v3, p0}, LE1/Q$b;-><init>(LE1/Q;)V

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

.method public x3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ReconfigureAutoProxyOnNetworkChange:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public y0()Ljava/lang/Integer;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ProxyPort:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/Q;->j:Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->h(Le4/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public y3(Ljava/lang/Integer;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->TcpKeepAliveTimeoutSeconds:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->t(Le4/c;Ljava/lang/Integer;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public z3(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/Q;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->IPv6FilteringEnabled:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
