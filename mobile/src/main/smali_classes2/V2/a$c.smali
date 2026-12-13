.class public final LV2/a$c;
.super Lkotlin/jvm/internal/r;
.source "AllApplicationsStatisticsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV2/a;->g()V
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
.field public final synthetic e:LV2/a;


# direct methods
.method public constructor <init>(LV2/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV2/a$c;->e:LV2/a;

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
    invoke-virtual {p0}, LV2/a$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 15

    .line 2
    iget-object v0, p0, LV2/a$c;->e:LV2/a;

    invoke-static {v0}, LV2/a;->e(LV2/a;)Lj1/c;

    move-result-object v0

    invoke-interface {v0}, Lj1/c;->F2()Lcom/adguard/android/storage/DatePeriod;

    move-result-object v0

    .line 3
    iget-object v1, p0, LV2/a$c;->e:LV2/a;

    invoke-static {v1}, LV2/a;->e(LV2/a;)Lj1/c;

    move-result-object v1

    invoke-interface {v1}, Lj1/c;->s()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    move-result-object v1

    .line 4
    iget-object v2, p0, LV2/a$c;->e:LV2/a;

    invoke-static {v2}, LV2/a;->a(LV2/a;)Lh/d;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Lh/d;->a(Z)Ljava/util/List;

    move-result-object v2

    .line 5
    iget-object v3, p0, LV2/a$c;->e:LV2/a;

    invoke-static {v3}, LV2/a;->d(LV2/a;)Lc1/n;

    move-result-object v3

    invoke-static {v0}, Lg/e;->b(Lcom/adguard/android/storage/DatePeriod;)LL5/l;

    move-result-object v4

    invoke-virtual {v3, v4}, Lc1/n;->D(LL5/l;)Ljava/util/List;

    move-result-object v3

    .line 6
    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 7
    iget-object v5, p0, LV2/a$c;->e:LV2/a;

    .line 8
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lc1/a;

    .line 9
    invoke-static {v5}, LV2/a;->b(LV2/a;)LW2/c;

    move-result-object v7

    invoke-virtual {v7, v4, v6, v2}, LW2/c;->b(Ljava/util/HashMap;Lc1/a;Ljava/util/List;)V

    goto :goto_0

    .line 10
    :cond_0
    iget-object v2, p0, LV2/a$c;->e:LV2/a;

    invoke-static {v2}, LV2/a;->b(LV2/a;)LW2/c;

    move-result-object v2

    .line 11
    invoke-virtual {v4}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v3

    const-string v4, "<get-values>(...)"

    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, v3, v1}, LW2/c;->i(Ljava/util/Collection;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)Ljava/util/List;

    move-result-object v2

    .line 12
    new-instance v3, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v2, v4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 13
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .line 14
    check-cast v4, LW2/a;

    .line 15
    new-instance v14, LV2/a$a;

    invoke-virtual {v4}, LW2/a;->b()Lh/d$d;

    move-result-object v5

    invoke-virtual {v5}, Lh/d$d;->b()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4}, LW2/a;->b()Lh/d$d;

    move-result-object v5

    invoke-virtual {v5}, Lh/d$d;->a()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v4}, LW2/a;->a()J

    move-result-wide v8

    invoke-virtual {v4}, LW2/a;->d()J

    move-result-wide v10

    invoke-virtual {v4}, LW2/a;->c()J

    move-result-wide v12

    move-object v5, v14

    invoke-direct/range {v5 .. v13}, LV2/a$a;-><init>(Ljava/lang/String;Ljava/lang/String;JJJ)V

    .line 16
    invoke-interface {v3, v14}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 17
    :cond_1
    iget-object v2, p0, LV2/a$c;->e:LV2/a;

    invoke-static {v2}, LV2/a;->c(LV2/a;)LC5/b;

    move-result-object v2

    new-instance v4, LV2/a$b;

    invoke-direct {v4, v3, v0, v1}, LV2/a$b;-><init>(Ljava/util/List;Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V

    invoke-virtual {v2, v4}, LC5/b;->e(Ljava/lang/Object;)V

    .line 18
    iget-object v0, p0, LV2/a$c;->e:LV2/a;

    invoke-virtual {v0}, LV2/a;->f()Lg5/l;

    move-result-object v0

    iget-object v1, p0, LV2/a$c;->e:LV2/a;

    invoke-static {v1}, LV2/a;->c(LV2/a;)LC5/b;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
