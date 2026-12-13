.class public final LW3/f$e;
.super Lkotlin/jvm/internal/r;
.source "Respawner.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LW3/f;->g(LW3/e;)Lm3/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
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
.field public final synthetic e:LW3/e;


# direct methods
.method public constructor <init>(LW3/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LW3/f$e;->e:LW3/e;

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
    invoke-virtual {p0}, LW3/f$e;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    :try_start_0
    invoke-static {}, LW3/f;->a()LC3/a;

    move-result-object v0

    const-string v1, "Configuring User Space modules..."

    invoke-virtual {v0, v1}, LC3/a;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, LW3/f$e;->e:LW3/e;

    invoke-interface {v0}, LW3/e;->e()V

    .line 4
    invoke-static {}, LW3/f;->a()LC3/a;

    move-result-object v0

    const-string v1, "User Space modules configured, warming up User Space modules..."

    invoke-virtual {v0, v1}, LC3/a;->info(Ljava/lang/String;)V

    .line 5
    iget-object v0, p0, LW3/f$e;->e:LW3/e;

    invoke-interface {v0}, LW3/e;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 6
    invoke-static {}, LW3/f;->a()LC3/a;

    move-result-object v0

    const-string v1, "User Space modules warmed up. Spawning has been completed"

    invoke-virtual {v0, v1}, LC3/a;->info(Ljava/lang/String;)V

    .line 7
    invoke-static {}, LW3/f;->c()Ljava/lang/Object;

    move-result-object v0

    .line 8
    monitor-enter v0

    .line 9
    :try_start_1
    sget-object v1, LW3/f$a;->Active:LW3/f$a;

    invoke-static {v1}, LW3/f;->d(LW3/f$a;)V

    .line 10
    invoke-static {}, LW3/f;->b()Lm3/B;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lm3/B;->b(Ljava/lang/Object;)V

    .line 11
    sget-object v1, Le7/E;->a:Le7/E;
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
    invoke-static {}, LW3/f;->a()LC3/a;

    move-result-object v1

    const-string v2, "User Space modules have failed; spawning cannot be retried"

    invoke-virtual {v1, v2, v0}, LC3/a;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 14
    invoke-static {}, LW3/f;->c()Ljava/lang/Object;

    move-result-object v1

    .line 15
    monitor-enter v1

    .line 16
    :try_start_2
    sget-object v2, LW3/f$a;->Failed:LW3/f$a;

    invoke-static {v2}, LW3/f;->d(LW3/f$a;)V

    sget-object v2, Le7/E;->a:Le7/E;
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
