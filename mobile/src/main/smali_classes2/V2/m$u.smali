.class public final LV2/m$u;
.super Lkotlin/jvm/internal/r;
.source "StatisticsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV2/m;->u()V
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
.field public final synthetic e:LV2/m;


# direct methods
.method public constructor <init>(LV2/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV2/m$u;->e:LV2/m;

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
    invoke-virtual {p0}, LV2/m$u;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 13

    .line 2
    iget-object v0, p0, LV2/m$u;->e:LV2/m;

    invoke-static {v0}, LV2/m;->h(LV2/m;)Lj1/c;

    move-result-object v0

    invoke-interface {v0}, Lj1/c;->F2()Lcom/adguard/android/storage/DatePeriod;

    move-result-object v5

    .line 3
    iget-object v0, p0, LV2/m$u;->e:LV2/m;

    invoke-static {v0}, LV2/m;->d(LV2/m;)Lp/a;

    move-result-object v0

    new-instance v1, LL5/d;

    invoke-direct {v1}, LL5/d;-><init>()V

    invoke-virtual {v0, v1}, Lp/a;->t(LL5/l;)Lp/b;

    move-result-object v0

    .line 4
    invoke-virtual {v0}, Lp/b;->i()D

    move-result-wide v1

    invoke-virtual {v0}, Lp/b;->c()D

    move-result-wide v3

    add-double v11, v1, v3

    .line 5
    iget-object v0, p0, LV2/m$u;->e:LV2/m;

    invoke-static {v0}, LV2/m;->g(LV2/m;)Lc1/n;

    move-result-object v0

    invoke-static {v5}, Lg/e;->b(Lcom/adguard/android/storage/DatePeriod;)LL5/l;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc1/n;->D(LL5/l;)Ljava/util/List;

    move-result-object v3

    .line 6
    iget-object v0, p0, LV2/m$u;->e:LV2/m;

    invoke-static {v0}, LV2/m;->g(LV2/m;)Lc1/n;

    move-result-object v0

    invoke-static {v5}, Lg/e;->b(Lcom/adguard/android/storage/DatePeriod;)LL5/l;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v4, 0x2

    invoke-static {v0, v1, v2, v4, v2}, Lc1/n;->F(Lc1/n;LL5/l;Ljava/lang/String;ILjava/lang/Object;)Ljava/util/List;

    move-result-object v4

    .line 7
    iget-object v0, p0, LV2/m$u;->e:LV2/m;

    invoke-static {v0}, LV2/m;->g(LV2/m;)Lc1/n;

    move-result-object v0

    invoke-static {v5}, Lg/e;->b(Lcom/adguard/android/storage/DatePeriod;)LL5/l;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc1/n;->I(LL5/l;)Ljava/util/List;

    move-result-object v2

    .line 8
    iget-object v0, p0, LV2/m$u;->e:LV2/m;

    invoke-static {v0}, LV2/m;->e(LV2/m;)LC5/b;

    move-result-object v0

    iget-object v1, p0, LV2/m$u;->e:LV2/m;

    .line 9
    invoke-static {v1}, LV2/m;->h(LV2/m;)Lj1/c;

    move-result-object v6

    invoke-interface {v6}, Lj1/c;->n3()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    move-result-object v6

    .line 10
    iget-object v7, p0, LV2/m$u;->e:LV2/m;

    invoke-static {v7}, LV2/m;->h(LV2/m;)Lj1/c;

    move-result-object v7

    invoke-interface {v7}, Lj1/c;->V1()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    move-result-object v7

    .line 11
    iget-object v8, p0, LV2/m$u;->e:LV2/m;

    invoke-static {v8}, LV2/m;->h(LV2/m;)Lj1/c;

    move-result-object v8

    invoke-interface {v8}, Lj1/c;->s()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    move-result-object v8

    .line 12
    iget-object v9, p0, LV2/m$u;->e:LV2/m;

    invoke-static {v9}, LV2/m;->h(LV2/m;)Lj1/c;

    move-result-object v9

    invoke-interface {v9}, Lj1/c;->d1()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    move-result-object v9

    .line 13
    iget-object v10, p0, LV2/m$u;->e:LV2/m;

    invoke-static {v10}, LV2/m;->h(LV2/m;)Lj1/c;

    move-result-object v10

    invoke-interface {v10}, Lj1/c;->q0()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    move-result-object v10

    .line 14
    invoke-static/range {v1 .. v12}, LV2/m;->c(LV2/m;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;D)LV2/m$j;

    move-result-object v1

    invoke-virtual {v0, v1}, LC5/b;->e(Ljava/lang/Object;)V

    .line 15
    iget-object v0, p0, LV2/m$u;->e:LV2/m;

    invoke-virtual {v0}, LV2/m;->l()Lg5/l;

    move-result-object v0

    iget-object v1, p0, LV2/m$u;->e:LV2/m;

    invoke-static {v1}, LV2/m;->e(LV2/m;)LC5/b;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
