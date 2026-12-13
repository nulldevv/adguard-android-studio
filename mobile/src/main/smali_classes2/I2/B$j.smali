.class public final LI2/B$j;
.super Lkotlin/jvm/internal/r;
.source "FirewallAppRulesViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/B;->p(Lu1/f$b;)V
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
.field public final synthetic e:LI2/B;


# direct methods
.method public constructor <init>(LI2/B;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/B$j;->e:LI2/B;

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
    invoke-virtual {p0}, LI2/B$j;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 13

    .line 2
    iget-object v0, p0, LI2/B$j;->e:LI2/B;

    invoke-static {v0}, LI2/B;->c(LI2/B;)LC5/a;

    move-result-object v0

    invoke-virtual {v0}, LC5/a;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI2/B$f;

    .line 3
    invoke-virtual {v0}, LI2/B$f;->c()Ljava/util/List;

    move-result-object v0

    .line 4
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LI2/B$c;

    .line 6
    invoke-virtual {v3}, LI2/B$c;->c()Z

    move-result v3

    if-eqz v3, :cond_0

    .line 7
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 8
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v1, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 9
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 10
    check-cast v2, LI2/B$c;

    .line 11
    invoke-virtual {v2}, LI2/B$c;->d()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 12
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 13
    :cond_2
    invoke-static {v0}, Lf7/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v0

    .line 14
    iget-object v1, p0, LI2/B$j;->e:LI2/B;

    invoke-static {v1}, LI2/B;->c(LI2/B;)LC5/a;

    move-result-object v1

    iget-object v2, p0, LI2/B$j;->e:LI2/B;

    invoke-static {v2}, LI2/B;->c(LI2/B;)LC5/a;

    move-result-object v2

    invoke-virtual {v2}, LC5/a;->a()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LI2/B$f;

    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    move-result-object v5

    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    move-result-object v6

    const/16 v11, 0x79

    const/4 v12, 0x0

    const/4 v4, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-static/range {v3 .. v12}, LI2/B$f;->b(LI2/B$f;ZLjava/util/List;Ljava/util/List;ZZLX4/a;Ljava/lang/String;ILjava/lang/Object;)LI2/B$f;

    move-result-object v2

    invoke-virtual {v1, v2}, LC5/a;->b(Ljava/lang/Object;)V

    .line 15
    iget-object v1, p0, LI2/B$j;->e:LI2/B;

    invoke-virtual {v1}, LI2/B;->l()Lg5/l;

    move-result-object v1

    iget-object v2, p0, LI2/B$j;->e:LI2/B;

    invoke-static {v2}, LI2/B;->c(LI2/B;)LC5/a;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 16
    iget-object v1, p0, LI2/B$j;->e:LI2/B;

    invoke-static {v1, v0}, LI2/B;->g(LI2/B;Ljava/util/Set;)V

    return-void
.end method
