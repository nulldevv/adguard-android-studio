.class public final LI2/k$b;
.super Lkotlin/jvm/internal/r;
.source "NetworkConnectivityChecker.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/k;->q(J)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm6/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LI2/k;


# direct methods
.method public constructor <init>(LI2/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/k$b;->e:LI2/k;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/k$b;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, LI2/k$b;->e:LI2/k;

    invoke-static {v0}, LI2/k;->b(LI2/k;)LI2/i;

    move-result-object v0

    iget-object v1, p0, LI2/k$b;->e:LI2/k;

    invoke-virtual {v1}, LI2/k;->k()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, v1}, LI2/i;->a(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_0

    .line 3
    sget-object v0, LI2/j;->Available:LI2/j;

    iget-object v3, p0, LI2/k$b;->e:LI2/k;

    invoke-static {v3, v1}, LI2/k;->h(LI2/k;I)V

    goto :goto_1

    :cond_0
    if-nez v0, :cond_6

    .line 4
    iget-object v0, p0, LI2/k$b;->e:LI2/k;

    invoke-static {v0}, LI2/k;->a(LI2/k;)I

    move-result v3

    add-int/2addr v3, v2

    invoke-static {v0, v3}, LI2/k;->h(LI2/k;I)V

    invoke-static {v0}, LI2/k;->a(LI2/k;)I

    move-result v0

    iget-object v3, p0, LI2/k$b;->e:LI2/k;

    invoke-static {v3}, LI2/k;->c(LI2/k;)I

    move-result v3

    if-ge v0, v3, :cond_1

    move v0, v2

    goto :goto_0

    :cond_1
    move v0, v1

    :goto_0
    if-ne v0, v2, :cond_2

    .line 5
    sget-object v0, LI2/j;->Connecting:LI2/j;

    iget-object v3, p0, LI2/k$b;->e:LI2/k;

    .line 6
    invoke-static {v3}, LI2/k;->e(LI2/k;)J

    move-result-wide v4

    invoke-virtual {v3, v4, v5}, LI2/k;->q(J)V

    goto :goto_1

    :cond_2
    if-nez v0, :cond_5

    .line 7
    sget-object v0, LI2/j;->Unavailable:LI2/j;

    iget-object v3, p0, LI2/k$b;->e:LI2/k;

    invoke-static {v3, v1}, LI2/k;->h(LI2/k;I)V

    .line 8
    :goto_1
    iget-object v3, p0, LI2/k$b;->e:LI2/k;

    invoke-static {v3}, LI2/k;->f(LI2/k;)Ljava/lang/Object;

    move-result-object v3

    iget-object v4, p0, LI2/k$b;->e:LI2/k;

    monitor-enter v3

    .line 9
    :try_start_0
    invoke-static {v4}, LI2/k;->g(LI2/k;)Lp2/G;

    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v4, :cond_3

    move v1, v2

    .line 10
    :cond_3
    monitor-exit v3

    if-eqz v1, :cond_4

    .line 11
    iget-object v1, p0, LI2/k$b;->e:LI2/k;

    invoke-virtual {v1, v0}, LI2/k;->n(LI2/j;)V

    .line 12
    iget-object v0, p0, LI2/k$b;->e:LI2/k;

    invoke-static {v0}, LI2/k;->d(LI2/k;)LB6/a;

    move-result-object v0

    invoke-interface {v0}, LB6/a;->invoke()Ljava/lang/Object;

    :cond_4
    return-void

    :catchall_0
    move-exception v0

    .line 13
    monitor-exit v3

    throw v0

    .line 14
    :cond_5
    new-instance v0, Lm6/l;

    invoke-direct {v0}, Lm6/l;-><init>()V

    throw v0

    :cond_6
    new-instance v0, Lm6/l;

    invoke-direct {v0}, Lm6/l;-><init>()V

    throw v0
.end method
