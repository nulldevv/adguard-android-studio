.class public final LH/y$g$a;
.super Lkotlin/jvm/internal/r;
.source "FirewallManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH/y$g;->f(Le7/n;J)V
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
.field public final synthetic e:LH/y$g;

.field public final synthetic i:Le7/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Le7/n<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:LH/y;


# direct methods
.method public constructor <init>(LH/y$g;Le7/n;LH/y;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LH/y$g;",
            "Le7/n<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;",
            "LH/y;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LH/y$g$a;->e:LH/y$g;

    .line 2
    .line 3
    iput-object p2, p0, LH/y$g$a;->i:Le7/n;

    .line 4
    .line 5
    iput-object p3, p0, LH/y$g$a;->j:LH/y;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LH/y$g$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 8

    .line 2
    iget-object v0, p0, LH/y$g$a;->e:LH/y$g;

    invoke-virtual {v0}, LH/y$g;->c()Ljava/util/HashSet;

    move-result-object v0

    iget-object v1, p0, LH/y$g$a;->e:LH/y$g;

    iget-object v2, p0, LH/y$g$a;->i:Le7/n;

    iget-object v3, p0, LH/y$g$a;->j:LH/y;

    monitor-enter v0

    .line 3
    :try_start_0
    invoke-virtual {v1}, LH/y$g;->c()Ljava/util/HashSet;

    move-result-object v4

    invoke-virtual {v4, v2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    .line 4
    invoke-static {v3}, LH/y;->xb(LH/y;)LQ0/a;

    move-result-object v3

    invoke-virtual {v2}, Le7/n;->c()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-interface {v3, v4}, LQ0/a;->a(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_0

    .line 5
    invoke-static {}, LH/y;->O2()LH/y$d;

    move-result-object v3

    invoke-virtual {v3}, LH/y$d;->a()LC3/n;

    move-result-object v3

    invoke-virtual {v2}, Le7/n;->c()Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v2}, Le7/n;->d()Ljava/lang/Object;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Application "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, " with uid "

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, " is not foreground anymore"

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v3, v4}, LC3/n;->debug(Ljava/lang/String;)V

    .line 6
    invoke-virtual {v1}, LH/y$g;->c()Ljava/util/HashSet;

    move-result-object v1

    invoke-virtual {v1, v2}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    .line 7
    :cond_0
    invoke-static {}, LH/y;->O2()LH/y$d;

    move-result-object v3

    invoke-virtual {v3}, LH/y$d;->a()LC3/n;

    move-result-object v3

    invoke-virtual {v2}, Le7/n;->c()Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v2}, Le7/n;->d()Ljava/lang/Object;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Application "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, " with uid "

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, " is still foreground, reschedule \'foreground state\' check"

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v3, v4}, LC3/n;->debug(Ljava/lang/String;)V

    const-wide/16 v3, 0x2710

    .line 8
    invoke-static {v1, v2, v3, v4}, LH/y$g;->a(LH/y$g;Le7/n;J)V

    .line 9
    :cond_1
    :goto_0
    sget-object v1, Le7/E;->a:Le7/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0

    throw v1
.end method
