.class public final LS2/b$j;
.super Lkotlin/jvm/internal/r;
.source "HttpsFilteredAppsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS2/b;->o(IZ)V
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
.field public final synthetic e:LS2/b;

.field public final synthetic i:I

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(LS2/b;IZ)V
    .locals 0

    .line 1
    iput-object p1, p0, LS2/b$j;->e:LS2/b;

    .line 2
    .line 3
    iput p2, p0, LS2/b$j;->i:I

    .line 4
    .line 5
    iput-boolean p3, p0, LS2/b$j;->j:Z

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
    invoke-virtual {p0}, LS2/b$j;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 7

    .line 2
    iget-object v0, p0, LS2/b$j;->e:LS2/b;

    invoke-static {v0}, LS2/b;->e(LS2/b;)LJ/i;

    move-result-object v0

    iget v1, p0, LS2/b$j;->i:I

    new-instance v2, LS2/b$j$a;

    iget-boolean v3, p0, LS2/b$j;->j:Z

    invoke-direct {v2, v3}, LS2/b$j$a;-><init>(Z)V

    invoke-interface {v0, v1, v2}, LJ/i;->T6(ILkotlin/jvm/functions/Function1;)Lm3/s;

    move-result-object v0

    invoke-virtual {v0}, Lm3/s;->c()Ljava/lang/Object;

    .line 3
    iget-object v0, p0, LS2/b$j;->e:LS2/b;

    invoke-static {v0}, LS2/b;->c(LS2/b;)LJ/h;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, LS2/b$j;->e:LS2/b;

    invoke-static {v1}, LS2/b;->e(LS2/b;)LJ/i;

    move-result-object v1

    invoke-interface {v1}, LJ/i;->C1()Ljava/util/Map;

    move-result-object v1

    invoke-virtual {v0, v1}, LJ/h;->e(Ljava/util/Map;)V

    .line 4
    :cond_0
    iget-object v0, p0, LS2/b$j;->e:LS2/b;

    invoke-static {v0}, LS2/b;->d(LS2/b;)LC5/b;

    move-result-object v0

    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LS2/b$g;

    if-eqz v0, :cond_6

    iget v1, p0, LS2/b$j;->i:I

    iget-boolean v2, p0, LS2/b$j;->j:Z

    .line 5
    invoke-virtual {v0}, LS2/b$g;->a()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    const/4 v5, 0x0

    if-eqz v4, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, LS2/b$d;

    invoke-virtual {v6}, LS2/b$d;->e()I

    move-result v6

    if-ne v6, v1, :cond_1

    goto :goto_0

    :cond_2
    move-object v4, v5

    :goto_0
    check-cast v4, LS2/b$d;

    if-eqz v4, :cond_3

    .line 6
    invoke-virtual {v4, v2}, LS2/b$d;->f(Z)V

    goto :goto_1

    .line 7
    :cond_3
    invoke-virtual {v0}, LS2/b$g;->b()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LS2/b$e;

    invoke-virtual {v4}, LS2/b$e;->a()Lh/d$d;

    move-result-object v4

    invoke-virtual {v4}, Lh/d$d;->c()I

    move-result v4

    if-ne v4, v1, :cond_4

    move-object v5, v3

    :cond_5
    check-cast v5, LS2/b$e;

    if-eqz v5, :cond_6

    .line 8
    invoke-virtual {v5, v2}, LS2/b$e;->e(Z)V

    :cond_6
    :goto_1
    return-void
.end method
