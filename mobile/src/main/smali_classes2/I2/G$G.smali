.class public final LI2/G$G;
.super Lkotlin/jvm/internal/r;
.source "HomeViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/G;->u0(Lz/e;)V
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
.field public final synthetic e:LI2/G;

.field public final synthetic i:Lz/e;


# direct methods
.method public constructor <init>(LI2/G;Lz/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/G$G;->e:LI2/G;

    .line 2
    .line 3
    iput-object p2, p0, LI2/G$G;->i:Lz/e;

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
    invoke-virtual {p0}, LI2/G$G;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 21

    move-object/from16 v0, p0

    .line 2
    iget-object v1, v0, LI2/G$G;->e:LI2/G;

    invoke-static {v1}, LI2/G;->g(LI2/G;)Lcom/adguard/android/management/filtering/a;

    move-result-object v1

    invoke-interface {v1}, Lcom/adguard/android/management/filtering/a;->p7()Ljava/util/Set;

    move-result-object v1

    .line 3
    iget-object v2, v0, LI2/G$G;->e:LI2/G;

    invoke-static {v2}, LI2/G;->r(LI2/G;)LQ0/a;

    move-result-object v2

    invoke-interface {v2}, LQ0/a;->b()Z

    move-result v11

    .line 4
    iget-object v2, v0, LI2/G$G;->e:LI2/G;

    invoke-static {v2}, LI2/G;->g(LI2/G;)Lcom/adguard/android/management/filtering/a;

    move-result-object v2

    sget-object v3, Lcom/adguard/android/model/filter/FilterGroup;->Annoyances:Lcom/adguard/android/model/filter/FilterGroup;

    invoke-interface {v2, v3}, Lcom/adguard/android/management/filtering/a;->X5(Lcom/adguard/android/model/filter/FilterGroup;)Ljava/util/List;

    move-result-object v2

    .line 5
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 6
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, Lp1/d;

    .line 7
    invoke-virtual {v5}, Lp1/d;->c()Lp1/b;

    move-result-object v5

    invoke-virtual {v5}, Lp1/b;->a()Z

    move-result v5

    if-eqz v5, :cond_0

    .line 8
    invoke-interface {v3, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 9
    :cond_1
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 10
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_2
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/4 v4, 0x1

    if-eqz v3, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v5, v3

    check-cast v5, Lp1/d;

    .line 11
    invoke-virtual {v5}, Lp1/d;->b()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {v1, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v5

    xor-int/2addr v4, v5

    if-eqz v4, :cond_2

    .line 12
    invoke-interface {v8, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 13
    :cond_3
    iget-object v1, v0, LI2/G$G;->e:LI2/G;

    invoke-virtual {v1}, LI2/G;->Z()Lg5/l;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/lifecycle/LiveData;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LI2/G$n;

    if-eqz v1, :cond_4

    invoke-virtual {v1}, LI2/G$n;->p()Z

    move-result v1

    if-nez v1, :cond_4

    if-eqz v11, :cond_4

    iget-object v1, v0, LI2/G$G;->e:LI2/G;

    sget-object v2, Lz/d;->FirewallActivated:Lz/d;

    iget-object v3, v0, LI2/G$G;->i:Lz/e;

    invoke-virtual {v1, v2, v3}, LM5/a;->a(LJ3/g;LJ3/k;)V

    .line 14
    :cond_4
    iget-object v1, v0, LI2/G$G;->e:LI2/G;

    invoke-static {v1}, LI2/G;->e(LI2/G;)Lx/a;

    move-result-object v1

    invoke-interface {v1}, Lx/a;->b()Z

    move-result v1

    xor-int/lit8 v14, v1, 0x1

    xor-int/lit8 v15, v1, 0x1

    xor-int/lit8 v16, v1, 0x1

    xor-int/lit8 v18, v1, 0x1

    .line 15
    iget-object v1, v0, LI2/G$G;->e:LI2/G;

    invoke-static {v1}, LI2/G;->q(LI2/G;)LK0/a;

    move-result-object v1

    const/4 v2, 0x3

    const/4 v3, 0x0

    invoke-static {v1, v3, v3, v2, v3}, LK0/a$b;->a(LK0/a;LK0/a$a;LK0/a$e;ILjava/lang/Object;)LN0/k;

    move-result-object v1

    invoke-static {v1}, LM0/a;->b(LN0/k;)LL0/b;

    move-result-object v1

    .line 16
    iget-object v2, v0, LI2/G$G;->e:LI2/G;

    invoke-virtual {v2}, LI2/G;->Z()Lg5/l;

    move-result-object v2

    .line 17
    new-instance v13, LI2/G$n;

    .line 18
    iget-object v3, v0, LI2/G$G;->e:LI2/G;

    invoke-static {v3}, LI2/G;->g(LI2/G;)Lcom/adguard/android/management/filtering/a;

    move-result-object v3

    invoke-interface {v3}, Lcom/adguard/android/management/filtering/a;->p0()Z

    move-result v5

    .line 19
    iget-object v3, v0, LI2/G$G;->e:LI2/G;

    invoke-static {v3}, LI2/G;->g(LI2/G;)Lcom/adguard/android/management/filtering/a;

    move-result-object v3

    invoke-interface {v3}, Lcom/adguard/android/management/filtering/a;->I2()Z

    move-result v6

    .line 20
    iget-object v3, v0, LI2/G$G;->e:LI2/G;

    invoke-static {v3}, LI2/G;->g(LI2/G;)Lcom/adguard/android/management/filtering/a;

    move-result-object v3

    invoke-interface {v3}, Lcom/adguard/android/management/filtering/a;->u()Z

    move-result v7

    .line 21
    iget-object v3, v0, LI2/G$G;->e:LI2/G;

    invoke-static {v3}, LI2/G;->f(LI2/G;)Ly/c;

    move-result-object v3

    invoke-interface {v3}, Ly/c;->d2()Z

    move-result v9

    .line 22
    iget-object v3, v0, LI2/G$G;->e:LI2/G;

    invoke-static {v3}, LI2/G;->h(LI2/G;)LH/x;

    move-result-object v3

    invoke-interface {v3}, LH/x;->G2()Z

    move-result v10

    .line 23
    iget-object v3, v0, LI2/G$G;->e:LI2/G;

    invoke-static {v3}, LI2/G;->n(LI2/G;)LD1/h;

    move-result-object v3

    const-string v12, "home_view_model"

    invoke-interface {v3, v12}, LD1/h;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    .line 24
    iget-object v3, v0, LI2/G$G;->e:LI2/G;

    invoke-virtual {v3}, LI2/G;->O()Z

    move-result v19

    .line 25
    iget-object v3, v0, LI2/G$G;->e:LI2/G;

    invoke-static {v3}, LI2/G;->F(LI2/G;)Z

    move-result v3

    if-eqz v3, :cond_6

    if-eqz v1, :cond_5

    invoke-virtual {v1}, LL0/b;->a()Z

    move-result v3

    if-ne v3, v4, :cond_5

    goto :goto_2

    :cond_5
    move/from16 v20, v4

    goto :goto_3

    :cond_6
    :goto_2
    const/4 v3, 0x0

    move/from16 v20, v3

    :goto_3
    const/16 v17, 0x1

    move-object v3, v13

    move-object v4, v1

    move-object v1, v13

    move/from16 v13, v19

    move/from16 v19, v20

    .line 26
    invoke-direct/range {v3 .. v19}, LI2/G$n;-><init>(LL0/b;ZZZLjava/util/List;ZZZLjava/lang/String;ZZZZZZZ)V

    .line 27
    invoke-virtual {v2, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
