.class public final LV2/d$b;
.super Lkotlin/jvm/internal/r;
.source "AllSubdomainsStatisticsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV2/d;->e(Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LV2/d$b$a;
    }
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
.field public final synthetic e:LV2/d;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(LV2/d;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV2/d$b;->e:LV2/d;

    .line 2
    .line 3
    iput-object p2, p0, LV2/d$b;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LV2/d$b;->j:Ljava/lang/String;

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
    invoke-virtual {p0}, LV2/d$b;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 8

    .line 2
    iget-object v0, p0, LV2/d$b;->e:LV2/d;

    invoke-static {v0}, LV2/d;->c(LV2/d;)Lj1/c;

    move-result-object v0

    invoke-interface {v0}, Lj1/c;->F2()Lcom/adguard/android/storage/DatePeriod;

    move-result-object v4

    .line 3
    iget-object v0, p0, LV2/d$b;->e:LV2/d;

    invoke-static {v0}, LV2/d;->c(LV2/d;)Lj1/c;

    move-result-object v0

    invoke-interface {v0}, Lj1/c;->k3()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    move-result-object v5

    .line 4
    iget-object v0, p0, LV2/d$b;->e:LV2/d;

    invoke-static {v0}, LV2/d;->b(LV2/d;)Lc1/n;

    move-result-object v0

    invoke-static {v4}, Lg/e;->b(Lcom/adguard/android/storage/DatePeriod;)LL5/l;

    move-result-object v1

    iget-object v2, p0, LV2/d$b;->i:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lc1/n;->Y(LL5/l;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    .line 6
    new-instance v1, LV2/d$b$b;

    invoke-direct {v1, v5}, LV2/d$b$b;-><init>(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V

    invoke-static {v0, v1}, Lf7/q;->S0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v6

    .line 7
    iget-object v0, p0, LV2/d$b;->e:LV2/d;

    invoke-static {v0}, LV2/d;->a(LV2/d;)LC5/b;

    move-result-object v0

    new-instance v7, LV2/d$a;

    .line 8
    iget-object v2, p0, LV2/d$b;->j:Ljava/lang/String;

    .line 9
    iget-object v3, p0, LV2/d$b;->i:Ljava/lang/String;

    move-object v1, v7

    .line 10
    invoke-direct/range {v1 .. v6}, LV2/d$a;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ljava/util/List;)V

    invoke-virtual {v0, v7}, LC5/b;->e(Ljava/lang/Object;)V

    .line 11
    iget-object v0, p0, LV2/d$b;->e:LV2/d;

    invoke-virtual {v0}, LV2/d;->d()Lg5/l;

    move-result-object v0

    iget-object v1, p0, LV2/d$b;->e:LV2/d;

    invoke-static {v1}, LV2/d;->a(LV2/d;)LC5/b;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
