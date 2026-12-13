.class public final LM3/a$e;
.super Lkotlin/jvm/internal/r;
.source "DataDeliveryBlock.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM3/a;->i(LM3/b;Z)LB6/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Ljava/util/List<",
        "LL3/p<",
        "*>;>;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0004\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "",
        "LL3/p;",
        "invoke",
        "()Ljava/util/List;",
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
.field public final synthetic e:LM3/a;

.field public final synthetic i:Z


# direct methods
.method public constructor <init>(LM3/a;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LM3/a$e;->e:LM3/a;

    .line 2
    .line 3
    iput-boolean p2, p0, LM3/a$e;->i:Z

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LM3/a$e;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LL3/p<",
            "*>;>;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, LM3/a$e;->e:LM3/a;

    iget-boolean v1, p0, LM3/a$e;->i:Z

    monitor-enter v0

    .line 3
    :try_start_0
    invoke-static {v0}, LM3/a;->b(LM3/a;)Ljava/util/List;

    move-result-object v2

    if-nez v2, :cond_0

    invoke-static {v0}, LM3/a;->f(LM3/a;)Ljava/util/List;

    move-result-object v2

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_3

    :cond_0
    :goto_0
    if-eqz v2, :cond_2

    if-eqz v1, :cond_1

    goto :goto_1

    .line 4
    :cond_1
    invoke-static {v0, v2}, LM3/a;->a(LM3/a;Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    :goto_1
    if-eqz v2, :cond_2

    goto :goto_2

    .line 5
    :cond_2
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-static {}, LM3/a;->c()LF2/a;

    move-result-object v1

    const-string v3, "Primary entities don\'t exist for the \'Get Actual\' strategy"

    invoke-virtual {v1, v3}, LF2/a;->l(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    :goto_2
    monitor-exit v0

    return-object v2

    :goto_3
    monitor-exit v0

    throw v1
.end method
