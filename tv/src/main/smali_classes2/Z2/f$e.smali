.class public final LZ2/f$e;
.super Lkotlin/jvm/internal/r;
.source "Respawner.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ2/f;->g(LZ2/e;)Lp2/r;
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
.field public final synthetic e:LZ2/e;


# direct methods
.method public constructor <init>(LZ2/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ2/f$e;->e:LZ2/e;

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
    invoke-virtual {p0}, LZ2/f$e;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    :try_start_0
    invoke-static {}, LZ2/f;->a()LF2/a;

    move-result-object v0

    const-string v1, "Configuring User Space modules..."

    invoke-virtual {v0, v1}, LF2/a;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, LZ2/f$e;->e:LZ2/e;

    invoke-interface {v0}, LZ2/e;->e()V

    .line 4
    invoke-static {}, LZ2/f;->a()LF2/a;

    move-result-object v0

    const-string v1, "User Space modules configured, warming up User Space modules..."

    invoke-virtual {v0, v1}, LF2/a;->info(Ljava/lang/String;)V

    .line 5
    iget-object v0, p0, LZ2/f$e;->e:LZ2/e;

    invoke-interface {v0}, LZ2/e;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 6
    invoke-static {}, LZ2/f;->a()LF2/a;

    move-result-object v0

    const-string v1, "User Space modules warmed up. Spawning has been completed"

    invoke-virtual {v0, v1}, LF2/a;->info(Ljava/lang/String;)V

    .line 7
    invoke-static {}, LZ2/f;->c()Ljava/lang/Object;

    move-result-object v0

    .line 8
    monitor-enter v0

    .line 9
    :try_start_1
    sget-object v1, LZ2/f$a;->Active:LZ2/f$a;

    invoke-static {v1}, LZ2/f;->d(LZ2/f$a;)V

    .line 10
    invoke-static {}, LZ2/f;->b()Lp2/A;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lp2/A;->b(Ljava/lang/Object;)V

    .line 11
    sget-object v1, Lm6/E;->a:Lm6/E;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 12
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1

    :catchall_1
    move-exception v0

    .line 13
    invoke-static {}, LZ2/f;->a()LF2/a;

    move-result-object v1

    const-string v2, "User Space modules have failed; spawning cannot be retried"

    invoke-virtual {v1, v2, v0}, LF2/a;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 14
    invoke-static {}, LZ2/f;->c()Ljava/lang/Object;

    move-result-object v1

    .line 15
    monitor-enter v1

    .line 16
    :try_start_2
    sget-object v2, LZ2/f$a;->Failed:LZ2/f$a;

    invoke-static {v2}, LZ2/f;->d(LZ2/f$a;)V

    sget-object v2, Lm6/E;->a:Lm6/E;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 17
    monitor-exit v1

    .line 18
    throw v0

    :catchall_2
    move-exception v0

    .line 19
    monitor-exit v1

    throw v0
.end method
