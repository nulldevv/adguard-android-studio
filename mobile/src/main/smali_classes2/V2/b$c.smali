.class public final LV2/b$c;
.super Lkotlin/jvm/internal/r;
.source "AllCompaniesStatisticsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV2/b;->g(Ljava/lang/String;)V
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
.field public final synthetic e:LV2/b;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(LV2/b;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV2/b$c;->e:LV2/b;

    .line 2
    .line 3
    iput-object p2, p0, LV2/b$c;->i:Ljava/lang/String;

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
    invoke-virtual {p0}, LV2/b$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 17

    move-object/from16 v0, p0

    .line 2
    iget-object v1, v0, LV2/b$c;->e:LV2/b;

    invoke-static {v1}, LV2/b;->d(LV2/b;)Lj1/c;

    move-result-object v1

    invoke-interface {v1}, Lj1/c;->F2()Lcom/adguard/android/storage/DatePeriod;

    move-result-object v1

    .line 3
    iget-object v2, v0, LV2/b$c;->e:LV2/b;

    invoke-static {v2}, LV2/b;->d(LV2/b;)Lj1/c;

    move-result-object v2

    invoke-interface {v2}, Lj1/c;->d1()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    move-result-object v2

    .line 4
    iget-object v3, v0, LV2/b$c;->e:LV2/b;

    invoke-static {v3}, LV2/b;->c(LV2/b;)Lc1/n;

    move-result-object v3

    invoke-static {v1}, Lg/e;->b(Lcom/adguard/android/storage/DatePeriod;)LL5/l;

    move-result-object v4

    iget-object v5, v0, LV2/b$c;->i:Ljava/lang/String;

    invoke-virtual {v3, v4, v5}, Lc1/n;->E(LL5/l;Ljava/lang/String;)Ljava/util/List;

    move-result-object v3

    .line 5
    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 6
    iget-object v5, v0, LV2/b$c;->e:LV2/b;

    .line 7
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lc1/b;

    .line 8
    invoke-static {v5}, LV2/b;->a(LV2/b;)LW2/c;

    move-result-object v7

    invoke-virtual {v7, v4, v6}, LW2/c;->c(Ljava/util/HashMap;Lc1/b;)V

    goto :goto_0

    .line 9
    :cond_0
    iget-object v3, v0, LV2/b$c;->e:LV2/b;

    invoke-static {v3}, LV2/b;->a(LV2/b;)LW2/c;

    move-result-object v3

    .line 10
    invoke-virtual {v4}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v4

    const-string v5, "<get-values>(...)"

    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3, v4, v2}, LW2/c;->j(Ljava/util/Collection;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)Ljava/util/List;

    move-result-object v3

    .line 11
    new-instance v4, Ljava/util/ArrayList;

    const/16 v5, 0xa

    invoke-static {v3, v5}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 12
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    .line 13
    check-cast v5, LW2/g;

    .line 14
    new-instance v14, LV2/b$a;

    invoke-virtual {v5}, LW2/g;->e()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v5}, LW2/g;->c()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5}, LW2/g;->d()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v5}, LW2/g;->a()J

    move-result-wide v10

    invoke-virtual {v5}, LW2/g;->b()J

    move-result-wide v12

    invoke-virtual {v5}, LW2/g;->f()J

    move-result-wide v15

    move-object v6, v14

    move-object v5, v14

    move-wide v14, v15

    invoke-direct/range {v6 .. v15}, LV2/b$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJ)V

    .line 15
    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 16
    :cond_1
    iget-object v3, v0, LV2/b$c;->e:LV2/b;

    invoke-static {v3}, LV2/b;->b(LV2/b;)LC5/b;

    move-result-object v3

    new-instance v5, LV2/b$b;

    invoke-direct {v5, v4, v1, v2}, LV2/b$b;-><init>(Ljava/util/List;Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V

    invoke-virtual {v3, v5}, LC5/b;->e(Ljava/lang/Object;)V

    .line 17
    iget-object v1, v0, LV2/b$c;->e:LV2/b;

    invoke-virtual {v1}, LV2/b;->e()Lg5/l;

    move-result-object v1

    iget-object v2, v0, LV2/b$c;->e:LV2/b;

    invoke-static {v2}, LV2/b;->b(LV2/b;)LC5/b;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
