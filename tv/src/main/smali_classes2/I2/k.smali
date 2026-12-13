.class public final LI2/k;
.super Ljava/lang/Object;
.source "NetworkConnectivityChecker.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI2/k$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008%\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0000\u0018\u0000 ?2\u00020\u0001:\u0001\u001bBY\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r\u0012\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f\u0012\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u0011\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR\u0017\u0010\u0002\u001a\u00020\u00018\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001eR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008!\u0010\"\"\u0004\u0008#\u0010$R\"\u0010\u0008\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008%\u0010&\u001a\u0004\u0008\'\u0010(\"\u0004\u0008)\u0010*R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010,R\u0014\u0010\u000c\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010.R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u00100R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00081\u00102R\u001a\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u00104R\u0016\u00105\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0019\u00100R\u0014\u00107\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00086\u0010\u001cR\u0018\u0010:\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001d\u00109R\u0014\u0010;\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010\u001cR*\u0010\u0004\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\u00038F@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\'\u0010=\u001a\u0004\u00086\u0010>\"\u0004\u0008?\u0010@\u00a8\u0006A"
    }
    d2 = {
        "LI2/k;",
        "",
        "network",
        "LI2/j;",
        "internetState",
        "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        "networkType",
        "",
        "roaming",
        "LI2/i;",
        "internetChecker",
        "Lp2/O;",
        "scheduler",
        "",
        "maxRetryCount",
        "",
        "recheckDelay",
        "Lkotlin/Function0;",
        "Lm6/E;",
        "onStateUpdated",
        "<init>",
        "(Ljava/lang/Object;LI2/j;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;ZLI2/i;Lp2/O;IJLB6/a;)V",
        "delay",
        "q",
        "(J)V",
        "i",
        "()V",
        "a",
        "Ljava/lang/Object;",
        "k",
        "()Ljava/lang/Object;",
        "b",
        "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        "l",
        "()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
        "o",
        "(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V",
        "c",
        "Z",
        "m",
        "()Z",
        "p",
        "(Z)V",
        "d",
        "LI2/i;",
        "e",
        "Lp2/O;",
        "f",
        "I",
        "g",
        "J",
        "h",
        "LB6/a;",
        "internetCheckCount",
        "j",
        "throttleSync",
        "Lp2/G;",
        "Lp2/G;",
        "throttleTask",
        "internetStateSync",
        "value",
        "LI2/j;",
        "()LI2/j;",
        "n",
        "(LI2/j;)V",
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
.field public static final n:LI2/k$a;


# instance fields
.field public final a:Ljava/lang/Object;

.field public b:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

.field public c:Z

.field public final d:LI2/i;

.field public final e:Lp2/O;

.field public final f:I

.field public final g:J

.field public final h:LB6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB6/a<",
            "Lm6/E;",
            ">;"
        }
    .end annotation
.end field

.field public i:I

.field public final j:Ljava/lang/Object;

.field public k:Lp2/G;

.field public final l:Ljava/lang/Object;

.field public m:LI2/j;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LI2/k$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LI2/k$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LI2/k;->n:LI2/k$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;LI2/j;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;ZLI2/i;Lp2/O;IJLB6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LI2/j;",
            "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;",
            "Z",
            "LI2/i;",
            "Lp2/O;",
            "IJ",
            "LB6/a<",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    const-string v0, "network"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "internetState"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "networkType"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "internetChecker"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "scheduler"

    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onStateUpdated"

    invoke-static {p10, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LI2/k;->a:Ljava/lang/Object;

    .line 3
    iput-object p3, p0, LI2/k;->b:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 4
    iput-boolean p4, p0, LI2/k;->c:Z

    .line 5
    iput-object p5, p0, LI2/k;->d:LI2/i;

    .line 6
    iput-object p6, p0, LI2/k;->e:Lp2/O;

    .line 7
    iput p7, p0, LI2/k;->f:I

    .line 8
    iput-wide p8, p0, LI2/k;->g:J

    .line 9
    iput-object p10, p0, LI2/k;->h:LB6/a;

    .line 10
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI2/k;->j:Ljava/lang/Object;

    .line 11
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI2/k;->l:Ljava/lang/Object;

    .line 12
    iput-object p2, p0, LI2/k;->m:LI2/j;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;LI2/j;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;ZLI2/i;Lp2/O;IJLB6/a;ILkotlin/jvm/internal/h;)V
    .locals 13

    move/from16 v0, p11

    and-int/lit8 v1, v0, 0x40

    if-eqz v1, :cond_0

    const/4 v1, 0x5

    move v9, v1

    goto :goto_0

    :cond_0
    move/from16 v9, p7

    :goto_0
    and-int/lit16 v0, v0, 0x80

    if-eqz v0, :cond_1

    const-wide/16 v0, 0x3e8

    move-wide v10, v0

    goto :goto_1

    :cond_1
    move-wide/from16 v10, p8

    :goto_1
    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object/from16 v5, p3

    move/from16 v6, p4

    move-object/from16 v7, p5

    move-object/from16 v8, p6

    move-object/from16 v12, p10

    .line 13
    invoke-direct/range {v2 .. v12}, LI2/k;-><init>(Ljava/lang/Object;LI2/j;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;ZLI2/i;Lp2/O;IJLB6/a;)V

    return-void
.end method

.method public static final synthetic a(LI2/k;)I
    .locals 0

    .line 1
    iget p0, p0, LI2/k;->i:I

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic b(LI2/k;)LI2/i;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/k;->d:LI2/i;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(LI2/k;)I
    .locals 0

    .line 1
    iget p0, p0, LI2/k;->f:I

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic d(LI2/k;)LB6/a;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/k;->h:LB6/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(LI2/k;)J
    .locals 2

    .line 1
    iget-wide v0, p0, LI2/k;->g:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static final synthetic f(LI2/k;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/k;->j:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic g(LI2/k;)Lp2/G;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/k;->k:Lp2/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic h(LI2/k;I)V
    .locals 0

    .line 1
    iput p1, p0, LI2/k;->i:I

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final i()V
    .locals 2

    .line 1
    iget-object v0, p0, LI2/k;->j:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LI2/k;->k:Lp2/G;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-interface {v1}, Lp2/G;->cancel()V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    :goto_0
    const/4 v1, 0x0

    .line 15
    iput-object v1, p0, LI2/k;->k:Lp2/G;

    .line 16
    .line 17
    sget-object v1, Lm6/E;->a:Lm6/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    monitor-exit v0

    .line 20
    return-void

    .line 21
    :goto_1
    monitor-exit v0

    .line 22
    throw v1
.end method

.method public final j()LI2/j;
    .locals 2

    .line 1
    iget-object v0, p0, LI2/k;->l:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LI2/k;->m:LI2/j;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return-object v1

    .line 8
    :catchall_0
    move-exception v1

    .line 9
    monitor-exit v0

    .line 10
    throw v1
.end method

.method public final k()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public final l()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/k;->b:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 2
    .line 3
    return-object v0
.end method

.method public final m()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LI2/k;->c:Z

    .line 2
    .line 3
    return v0
.end method

.method public final n(LI2/j;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI2/k;->l:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iput-object p1, p0, LI2/k;->m:LI2/j;

    .line 10
    .line 11
    sget-object p1, Lm6/E;->a:Lm6/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    monitor-exit v0

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    monitor-exit v0

    .line 17
    throw p1
.end method

.method public final o(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LI2/k;->b:Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;

    .line 7
    .line 8
    return-void
.end method

.method public final p(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LI2/k;->c:Z

    .line 2
    .line 3
    return-void
.end method

.method public final q(J)V
    .locals 3

    .line 1
    iget-object v0, p0, LI2/k;->j:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LI2/k;->k:Lp2/G;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-interface {v1}, Lp2/G;->cancel()V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    :goto_0
    iget-object v1, p0, LI2/k;->e:Lp2/O;

    .line 15
    .line 16
    new-instance v2, LI2/k$b;

    .line 17
    .line 18
    invoke-direct {v2, p0}, LI2/k$b;-><init>(LI2/k;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {v1, p1, p2, v2}, Lp2/O;->d(JLB6/a;)Lp2/G;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, LI2/k;->k:Lp2/G;

    .line 26
    .line 27
    sget-object p1, Lm6/E;->a:Lm6/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    monitor-exit v0

    .line 30
    return-void

    .line 31
    :goto_1
    monitor-exit v0

    .line 32
    throw p1
.end method
