.class public final LI2/W$m;
.super Lkotlin/jvm/internal/r;
.source "QuickActionsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/W;->y(LH/x$c;)V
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
.field public final synthetic e:LI2/W;


# direct methods
.method public constructor <init>(LI2/W;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/W$m;->e:LI2/W;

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
    invoke-virtual {p0}, LI2/W$m;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 18

    move-object/from16 v0, p0

    .line 2
    iget-object v1, v0, LI2/W$m;->e:LI2/W;

    invoke-static {v1}, LI2/W;->f(LI2/W;)LC5/b;

    move-result-object v1

    invoke-virtual {v1}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LI2/W$e;

    if-nez v1, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v2, v0, LI2/W$m;->e:LI2/W;

    invoke-static {v2}, LI2/W;->k(LI2/W;)LC5/b;

    move-result-object v2

    invoke-virtual {v2}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LI2/W$e;

    if-nez v2, :cond_1

    return-void

    .line 4
    :cond_1
    iget-object v3, v0, LI2/W$m;->e:LI2/W;

    invoke-static {v3}, LI2/W;->g(LI2/W;)LH/x;

    move-result-object v4

    invoke-interface {v4}, LH/x;->F8()Ljava/util/Map;

    move-result-object v4

    invoke-static {v3, v4}, LI2/W;->c(LI2/W;Ljava/util/Map;)Ljava/util/List;

    move-result-object v7

    .line 5
    iget-object v3, v0, LI2/W$m;->e:LI2/W;

    invoke-static {v3}, LI2/W;->e(LI2/W;)LI2/W$b;

    move-result-object v4

    invoke-static {v3, v7, v4}, LI2/W;->d(LI2/W;Ljava/util/List;LI2/W$b;)Ljava/util/List;

    move-result-object v3

    .line 6
    iget-object v4, v0, LI2/W$m;->e:LI2/W;

    invoke-static {v4}, LI2/W;->j(LI2/W;)LQ0/a;

    move-result-object v4

    invoke-interface {v4}, LQ0/a;->b()Z

    move-result v14

    .line 7
    iget-object v4, v0, LI2/W$m;->e:LI2/W;

    invoke-static {v4}, LI2/W;->g(LI2/W;)LH/x;

    move-result-object v4

    invoke-interface {v4}, LH/x;->G2()Z

    move-result v4

    .line 8
    iget-object v5, v0, LI2/W$m;->e:LI2/W;

    invoke-static {v5}, LI2/W;->g(LI2/W;)LH/x;

    move-result-object v5

    invoke-interface {v5}, LH/x;->Y2()Z

    move-result v13

    if-eqz v14, :cond_2

    if-eqz v4, :cond_2

    if-eqz v13, :cond_2

    const/4 v5, 0x1

    goto :goto_0

    :cond_2
    const/4 v5, 0x0

    .line 9
    :goto_0
    invoke-static {v5}, LX4/b;->j(Z)LX4/a;

    move-result-object v15

    .line 10
    iget-object v5, v0, LI2/W$m;->e:LI2/W;

    invoke-static {v5}, LI2/W;->h(LI2/W;)LD1/h;

    move-result-object v5

    const-string v6, "quick_actions_view_model"

    invoke-interface {v5, v6}, LD1/h;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v16

    .line 11
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    invoke-virtual {v1}, LI2/W$e;->a()Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    sub-int/2addr v3, v5

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    .line 12
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v5

    if-lez v5, :cond_3

    goto :goto_1

    :cond_3
    const/4 v3, 0x0

    .line 13
    :goto_1
    iget-object v5, v0, LI2/W$m;->e:LI2/W;

    invoke-static {v5}, LI2/W;->k(LI2/W;)LC5/b;

    move-result-object v12

    new-instance v11, LI2/W$e;

    if-eqz v3, :cond_4

    .line 14
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v2

    :goto_2
    move v8, v2

    goto :goto_3

    :cond_4
    invoke-virtual {v2}, LI2/W$e;->e()I

    move-result v2

    goto :goto_2

    :goto_3
    move-object v5, v11

    move-object v6, v15

    move v9, v4

    move v10, v13

    move-object v2, v11

    move v11, v14

    move/from16 v17, v13

    move-object v13, v12

    move-object/from16 v12, v16

    .line 15
    invoke-direct/range {v5 .. v12}, LI2/W$e;-><init>(LX4/a;Ljava/util/List;IZZZLjava/lang/String;)V

    invoke-virtual {v13, v2}, LC5/b;->e(Ljava/lang/Object;)V

    .line 16
    iget-object v2, v0, LI2/W$m;->e:LI2/W;

    invoke-static {v2, v14}, LI2/W;->n(LI2/W;Z)V

    if-nez v3, :cond_5

    .line 17
    iget-object v2, v0, LI2/W$m;->e:LI2/W;

    invoke-static {v2}, LI2/W;->f(LI2/W;)LC5/b;

    move-result-object v2

    new-instance v3, LI2/W$e;

    .line 18
    invoke-virtual {v1}, LI2/W$e;->a()Ljava/util/List;

    move-result-object v10

    .line 19
    invoke-virtual {v1}, LI2/W$e;->e()I

    move-result v11

    move-object v8, v3

    move-object v9, v15

    move v12, v4

    move/from16 v13, v17

    move-object/from16 v15, v16

    .line 20
    invoke-direct/range {v8 .. v15}, LI2/W$e;-><init>(LX4/a;Ljava/util/List;IZZZLjava/lang/String;)V

    invoke-virtual {v2, v3}, LC5/b;->e(Ljava/lang/Object;)V

    return-void

    .line 21
    :cond_5
    iget-object v2, v0, LI2/W$m;->e:LI2/W;

    invoke-static {v2}, LI2/W;->f(LI2/W;)LC5/b;

    move-result-object v2

    new-instance v5, LI2/W$e;

    .line 22
    invoke-virtual {v1}, LI2/W$e;->a()Ljava/util/List;

    move-result-object v10

    .line 23
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v11

    move-object v8, v5

    move-object v9, v15

    move v12, v4

    move/from16 v13, v17

    move-object/from16 v15, v16

    .line 24
    invoke-direct/range {v8 .. v15}, LI2/W$e;-><init>(LX4/a;Ljava/util/List;IZZZLjava/lang/String;)V

    invoke-virtual {v2, v5}, LC5/b;->e(Ljava/lang/Object;)V

    .line 25
    iget-object v1, v0, LI2/W$m;->e:LI2/W;

    invoke-virtual {v1}, LI2/W;->v()Lg5/l;

    move-result-object v1

    iget-object v2, v0, LI2/W$m;->e:LI2/W;

    invoke-static {v2}, LI2/W;->f(LI2/W;)LC5/b;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
