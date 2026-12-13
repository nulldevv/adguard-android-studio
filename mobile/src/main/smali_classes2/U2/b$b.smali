.class public final LU2/b$b;
.super Lkotlin/jvm/internal/r;
.source "StartupViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LU2/b;->u()V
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
.field public final synthetic e:LU2/b;


# direct methods
.method public constructor <init>(LU2/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU2/b$b;->e:LU2/b;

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
    invoke-virtual {p0}, LU2/b$b;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, LU2/b$b;->e:LU2/b;

    const/4 v1, 0x0

    invoke-static {v0, v1}, LU2/b;->i(LU2/b;LU2/a;)V

    .line 3
    iget-object v0, p0, LU2/b$b;->e:LU2/b;

    const/4 v2, 0x0

    invoke-static {v0, v2}, LU2/b;->j(LU2/b;Z)V

    .line 4
    invoke-static {}, LU2/b;->c()LC3/n;

    move-result-object v0

    iget-object v2, p0, LU2/b$b;->e:LU2/b;

    .line 5
    :try_start_0
    invoke-static {v2}, LU2/b;->d(LU2/b;)Lt7/a;

    move-result-object v2

    invoke-interface {v2}, Lt7/a;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ln4/h;

    invoke-interface {v2}, Ln4/h;->b()Ln4/k;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v2

    .line 6
    const-string v3, "Failed to read the migration state"

    .line 7
    invoke-interface {v0, v3, v2}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    move-object v0, v1

    .line 8
    :goto_0
    invoke-static {}, LU2/b;->c()LC3/n;

    move-result-object v2

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ln4/k;->a()Ljava/lang/String;

    move-result-object v3

    goto :goto_1

    :cond_0
    move-object v3, v1

    :goto_1
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Migration state before waiting: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v2, v3}, LC3/n;->info(Ljava/lang/String;)V

    .line 9
    instance-of v0, v0, Ln4/k$a;

    if-nez v0, :cond_1

    iget-object v0, p0, LU2/b$b;->e:LU2/b;

    sget-object v2, LU2/a$b;->a:LU2/a$b;

    invoke-static {v0, v2}, LU2/b;->g(LU2/b;LU2/a;)V

    .line 10
    :cond_1
    invoke-static {}, LU2/b;->c()LC3/n;

    move-result-object v0

    iget-object v2, p0, LU2/b$b;->e:LU2/b;

    .line 11
    :try_start_1
    invoke-static {v2}, LU2/b;->b(LU2/b;)Lv1/a;

    move-result-object v3

    invoke-interface {v3}, Lv1/a;->a()V

    .line 12
    invoke-static {v2}, LU2/b;->d(LU2/b;)Lt7/a;

    move-result-object v2

    invoke-interface {v2}, Lt7/a;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ln4/h;

    invoke-interface {v2}, Ln4/h;->a()Ln4/k$a;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v2

    .line 13
    const-string v3, "The migration failed to produce an outcome"

    .line 14
    invoke-interface {v0, v3, v2}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    move-object v0, v1

    .line 15
    :goto_2
    invoke-static {}, LU2/b;->c()LC3/n;

    move-result-object v2

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ln4/k;->a()Ljava/lang/String;

    move-result-object v1

    :cond_2
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Migration resolved: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v2, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 16
    iget-object v1, p0, LU2/b$b;->e:LU2/b;

    invoke-static {v1, v0}, LU2/b;->a(LU2/b;Ln4/k$a;)LU2/a;

    move-result-object v0

    invoke-static {v1, v0}, LU2/b;->g(LU2/b;LU2/a;)V

    return-void
.end method
