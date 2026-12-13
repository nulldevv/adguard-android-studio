.class public LW8/f;
.super LP8/d0;
.source "Dispatcher.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008\u0010\u0018\u00002\u00020\u0001B/\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ#\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000c\u001a\u00020\u000b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000c\u001a\u00020\u000b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J+\u0010\u0017\u001a\u00020\u00102\n\u0010\u000f\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\u000c\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0015H\u0000\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008 \u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010\"R\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010$R\u0016\u0010\'\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008%\u0010&\u00a8\u0006("
    }
    d2 = {
        "LW8/f;",
        "LP8/d0;",
        "",
        "corePoolSize",
        "maxPoolSize",
        "",
        "idleWorkerKeepAliveNs",
        "",
        "schedulerName",
        "<init>",
        "(IIJLjava/lang/String;)V",
        "Lj7/g;",
        "context",
        "Ljava/lang/Runnable;",
        "Lkotlinx/coroutines/Runnable;",
        "block",
        "Le7/E;",
        "dispatch",
        "(Lj7/g;Ljava/lang/Runnable;)V",
        "dispatchYield",
        "LW8/i;",
        "",
        "tailDispatch",
        "E0",
        "(Ljava/lang/Runnable;LW8/i;Z)V",
        "close",
        "()V",
        "LW8/a;",
        "N",
        "()LW8/a;",
        "i",
        "I",
        "j",
        "k",
        "J",
        "l",
        "Ljava/lang/String;",
        "m",
        "LW8/a;",
        "coroutineScheduler",
        "kotlinx-coroutines-core"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field public final i:I

.field public final j:I

.field public final k:J

.field public final l:Ljava/lang/String;

.field public m:LW8/a;


# direct methods
.method public constructor <init>()V
    .locals 8

    const/16 v6, 0xf

    const/4 v7, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const-wide/16 v3, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    .line 1
    invoke-direct/range {v0 .. v7}, LW8/f;-><init>(IIJLjava/lang/String;ILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(IIJLjava/lang/String;)V
    .locals 0

    .line 7
    invoke-direct {p0}, LP8/d0;-><init>()V

    .line 8
    iput p1, p0, LW8/f;->i:I

    .line 9
    iput p2, p0, LW8/f;->j:I

    .line 10
    iput-wide p3, p0, LW8/f;->k:J

    .line 11
    iput-object p5, p0, LW8/f;->l:Ljava/lang/String;

    .line 12
    invoke-virtual {p0}, LW8/f;->N()LW8/a;

    move-result-object p1

    iput-object p1, p0, LW8/f;->m:LW8/a;

    return-void
.end method

.method public synthetic constructor <init>(IIJLjava/lang/String;ILkotlin/jvm/internal/h;)V
    .locals 3

    and-int/lit8 p7, p6, 0x1

    if-eqz p7, :cond_0

    .line 2
    sget p1, LW8/l;->c:I

    :cond_0
    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_1

    .line 3
    sget p2, LW8/l;->d:I

    :cond_1
    move p7, p2

    and-int/lit8 p2, p6, 0x4

    if-eqz p2, :cond_2

    .line 4
    sget-wide p3, LW8/l;->e:J

    :cond_2
    move-wide v0, p3

    and-int/lit8 p2, p6, 0x8

    if-eqz p2, :cond_3

    .line 5
    const-string p5, "CoroutineScheduler"

    :cond_3
    move-object v2, p5

    move-object p2, p0

    move p3, p1

    move p4, p7

    move-wide p5, v0

    move-object p7, v2

    .line 6
    invoke-direct/range {p2 .. p7}, LW8/f;-><init>(IIJLjava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final E0(Ljava/lang/Runnable;LW8/i;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LW8/f;->m:LW8/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, LW8/a;->D(Ljava/lang/Runnable;LW8/i;Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final N()LW8/a;
    .locals 7

    .line 1
    new-instance v6, LW8/a;

    .line 2
    .line 3
    iget v1, p0, LW8/f;->i:I

    .line 4
    .line 5
    iget v2, p0, LW8/f;->j:I

    .line 6
    .line 7
    iget-wide v3, p0, LW8/f;->k:J

    .line 8
    .line 9
    iget-object v5, p0, LW8/f;->l:Ljava/lang/String;

    .line 10
    .line 11
    move-object v0, v6

    .line 12
    invoke-direct/range {v0 .. v5}, LW8/a;-><init>(IIJLjava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-object v6
.end method

.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, LW8/f;->m:LW8/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LW8/a;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public dispatch(Lj7/g;Ljava/lang/Runnable;)V
    .locals 6

    .line 1
    iget-object v0, p0, LW8/f;->m:LW8/a;

    .line 2
    .line 3
    const/4 v4, 0x6

    .line 4
    const/4 v5, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    move-object v1, p2

    .line 8
    invoke-static/range {v0 .. v5}, LW8/a;->K(LW8/a;Ljava/lang/Runnable;LW8/i;ZILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public dispatchYield(Lj7/g;Ljava/lang/Runnable;)V
    .locals 6

    .line 1
    iget-object v0, p0, LW8/f;->m:LW8/a;

    .line 2
    .line 3
    const/4 v4, 0x2

    .line 4
    const/4 v5, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    move-object v1, p2

    .line 8
    invoke-static/range {v0 .. v5}, LW8/a;->K(LW8/a;Ljava/lang/Runnable;LW8/i;ZILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
