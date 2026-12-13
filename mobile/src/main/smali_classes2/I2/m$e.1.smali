.class public final LI2/m$e;
.super Lkotlin/jvm/internal/r;
.source "AssistantViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/m;->D()V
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
.field public final synthetic e:LI2/m;


# direct methods
.method public constructor <init>(LI2/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/m$e;->e:LI2/m;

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
    invoke-virtual {p0}, LI2/m$e;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 12

    .line 2
    iget-object v0, p0, LI2/m$e;->e:LI2/m;

    invoke-static {v0}, LI2/m;->e(LI2/m;)LC5/b;

    move-result-object v0

    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI2/m$b;

    if-eqz v0, :cond_0

    .line 3
    iget-object v1, p0, LI2/m$e;->e:LI2/m;

    invoke-virtual {v1}, LI2/m;->t()Lg5/l;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void

    .line 4
    :cond_0
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 5
    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 6
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 7
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 8
    iget-object v2, p0, LI2/m$e;->e:LI2/m;

    invoke-static {v2}, LI2/m;->f(LI2/m;)LG/n;

    move-result-object v2

    invoke-virtual {v2}, LG/n;->ic()Ljava/util/List;

    move-result-object v2

    .line 9
    new-instance v3, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v2, v4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 10
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .line 11
    check-cast v4, Le7/n;

    .line 12
    invoke-virtual {v4}, Le7/n;->d()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LG/h;

    .line 13
    invoke-interface {v3, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    const/16 v2, 0x1f4

    .line 14
    invoke-static {v3, v2}, Lf7/q;->U0(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v2

    iget-object v10, p0, LI2/m$e;->e:LI2/m;

    .line 15
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :cond_2
    :goto_1
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_9

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LG/h;

    .line 16
    instance-of v3, v2, LG/h$c;

    if-eqz v3, :cond_3

    check-cast v2, LG/h$c;

    invoke-static {v10, v2, v8, v0}, LI2/m;->h(LI2/m;LG/h$c;Ljava/util/List;Ljava/util/Set;)V

    goto :goto_1

    .line 17
    :cond_3
    instance-of v3, v2, LG/h$d;

    if-eqz v3, :cond_4

    check-cast v2, LG/h$d;

    invoke-static {v10, v2, v8, v0}, LI2/m;->i(LI2/m;LG/h$d;Ljava/util/List;Ljava/util/Set;)V

    goto :goto_1

    .line 18
    :cond_4
    instance-of v3, v2, LG/h$f;

    if-eqz v3, :cond_5

    check-cast v2, LG/h$f;

    invoke-static {v10, v2, v8, v0}, LI2/m;->j(LI2/m;LG/h$f;Ljava/util/List;Ljava/util/Set;)V

    goto :goto_1

    .line 19
    :cond_5
    instance-of v3, v2, LG/h$h;

    if-eqz v3, :cond_6

    check-cast v2, LG/h$h;

    invoke-static {v10, v2, v8, v0}, LI2/m;->k(LI2/m;LG/h$h;Ljava/util/List;Ljava/util/Set;)V

    goto :goto_1

    .line 20
    :cond_6
    instance-of v3, v2, LG/h$s;

    if-eqz v3, :cond_7

    check-cast v2, LG/h$s;

    invoke-static {v10, v2, v8, v0}, LI2/m;->m(LI2/m;LG/h$s;Ljava/util/List;Ljava/util/Set;)V

    goto :goto_1

    .line 21
    :cond_7
    instance-of v3, v2, LG/h$o;

    if-eqz v3, :cond_8

    move-object v3, v2

    check-cast v3, LG/h$o;

    move-object v2, v10

    move-object v4, v8

    move-object v5, v0

    move-object v6, v9

    move-object v7, v1

    invoke-static/range {v2 .. v7}, LI2/m;->l(LI2/m;LG/h$o;Ljava/util/List;Ljava/util/Set;Ljava/util/List;Ljava/util/Set;)V

    goto :goto_1

    .line 22
    :cond_8
    instance-of v3, v2, LG/h$k;

    if-nez v3, :cond_2

    .line 23
    instance-of v3, v2, LG/h$n;

    if-nez v3, :cond_2

    .line 24
    instance-of v2, v2, LG/h$r;

    goto :goto_1

    .line 25
    :cond_9
    iget-object v0, p0, LI2/m$e;->e:LI2/m;

    invoke-virtual {v0}, LI2/m;->t()Lg5/l;

    move-result-object v0

    new-instance v1, LI2/m$b;

    invoke-direct {v1, v8, v9}, LI2/m$b;-><init>(Ljava/util/List;Ljava/util/List;)V

    iget-object v2, p0, LI2/m$e;->e:LI2/m;

    invoke-static {v2}, LI2/m;->e(LI2/m;)LC5/b;

    move-result-object v2

    invoke-virtual {v2, v1}, LC5/b;->e(Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
