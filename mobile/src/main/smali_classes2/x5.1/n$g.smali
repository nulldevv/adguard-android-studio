.class public final Lx5/n$g;
.super Lkotlin/jvm/internal/r;
.source "MemCache.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lx5/n;->l(Ljava/lang/Object;Lt7/a;Lkotlin/jvm/functions/Function1;Z)V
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
        "\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\u0008\u0000\u0010\u0000\"\u0008\u0008\u0001\u0010\u0002*\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "K",
        "",
        "V",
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
.field public final synthetic e:Lx5/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lx5/n<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field public final synthetic i:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TK;"
        }
    .end annotation
.end field

.field public final synthetic j:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "TV;>;"
        }
    .end annotation
.end field

.field public final synthetic k:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "TV;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:Z


# direct methods
.method public constructor <init>(Lx5/n;Ljava/lang/Object;Lt7/a;Lkotlin/jvm/functions/Function1;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx5/n<",
            "TK;TV;>;TK;",
            "Lt7/a<",
            "+TV;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-TV;",
            "Le7/E;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lx5/n$g;->e:Lx5/n;

    .line 2
    .line 3
    iput-object p2, p0, Lx5/n$g;->i:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lx5/n$g;->j:Lt7/a;

    .line 6
    .line 7
    iput-object p4, p0, Lx5/n$g;->k:Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    iput-boolean p5, p0, Lx5/n$g;->l:Z

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lx5/n$g;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 7

    .line 2
    iget-object v0, p0, Lx5/n$g;->e:Lx5/n;

    invoke-static {v0}, Lx5/n;->e(Lx5/n;)Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Lx5/n$g;->e:Lx5/n;

    iget-object v2, p0, Lx5/n$g;->i:Ljava/lang/Object;

    iget-object v3, p0, Lx5/n$g;->k:Lkotlin/jvm/functions/Function1;

    iget-boolean v4, p0, Lx5/n$g;->l:Z

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {v1, v2}, Lx5/n;->b(Lx5/n;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-static {v1, v2, v3, v4}, Lx5/n;->a(Lx5/n;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    goto :goto_2

    .line 5
    :cond_0
    monitor-exit v0

    .line 6
    iget-object v0, p0, Lx5/n$g;->e:Lx5/n;

    iget-object v1, p0, Lx5/n$g;->i:Ljava/lang/Object;

    iget-object v2, p0, Lx5/n$g;->j:Lt7/a;

    invoke-static {v0, v1, v2}, Lx5/n;->d(Lx5/n;Ljava/lang/Object;Lt7/a;)Lm3/s;

    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lm3/s;->c()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LC5/b;

    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v0

    .line 8
    iget-object v1, p0, Lx5/n$g;->e:Lx5/n;

    invoke-static {v1}, Lx5/n;->e(Lx5/n;)Ljava/lang/Object;

    move-result-object v1

    iget-object v2, p0, Lx5/n$g;->e:Lx5/n;

    iget-object v3, p0, Lx5/n$g;->i:Ljava/lang/Object;

    iget-object v4, p0, Lx5/n$g;->k:Lkotlin/jvm/functions/Function1;

    iget-boolean v5, p0, Lx5/n$g;->l:Z

    .line 9
    monitor-enter v1

    if-eqz v0, :cond_1

    .line 10
    :try_start_1
    invoke-static {v2, v3, v0}, Lx5/n;->f(Lx5/n;Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :catchall_1
    move-exception v0

    goto :goto_1

    .line 11
    :cond_1
    :goto_0
    invoke-static {v2}, Lx5/n;->c(Lx5/n;)Ljava/util/HashMap;

    move-result-object v6

    invoke-virtual {v6, v3}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    invoke-static {v2, v0, v4, v5}, Lx5/n;->a(Lx5/n;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Z)V

    .line 13
    sget-object v0, Le7/E;->a:Le7/E;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 14
    monitor-exit v1

    return-void

    :goto_1
    monitor-exit v1

    throw v0

    .line 15
    :goto_2
    monitor-exit v0

    throw v1
.end method
