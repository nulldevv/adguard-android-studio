.class public final LV2/c$b;
.super Lkotlin/jvm/internal/r;
.source "AllDomainsStatisticsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV2/c;->e(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LV2/c$b$a;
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
.field public final synthetic e:LV2/c;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(LV2/c;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV2/c$b;->e:LV2/c;

    .line 2
    .line 3
    iput-object p2, p0, LV2/c$b;->i:Ljava/lang/String;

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
    invoke-virtual {p0}, LV2/c$b;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, LV2/c$b;->e:LV2/c;

    invoke-static {v0}, LV2/c;->c(LV2/c;)Lj1/c;

    move-result-object v0

    invoke-interface {v0}, Lj1/c;->F2()Lcom/adguard/android/storage/DatePeriod;

    move-result-object v0

    .line 3
    iget-object v1, p0, LV2/c$b;->e:LV2/c;

    invoke-static {v1}, LV2/c;->c(LV2/c;)Lj1/c;

    move-result-object v1

    invoke-interface {v1}, Lj1/c;->a1()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    move-result-object v1

    .line 4
    iget-object v2, p0, LV2/c$b;->e:LV2/c;

    invoke-static {v2}, LV2/c;->b(LV2/c;)Lc1/n;

    move-result-object v2

    invoke-static {v0}, Lg/e;->b(Lcom/adguard/android/storage/DatePeriod;)LL5/l;

    move-result-object v3

    iget-object v4, p0, LV2/c$b;->i:Ljava/lang/String;

    invoke-virtual {v2, v3, v4}, Lc1/n;->W(LL5/l;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v2

    .line 5
    invoke-interface {v2}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v2

    .line 6
    new-instance v3, LV2/c$b$b;

    invoke-direct {v3, v1}, LV2/c$b$b;-><init>(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V

    invoke-static {v2, v3}, Lf7/q;->S0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v2

    .line 7
    iget-object v3, p0, LV2/c$b;->e:LV2/c;

    invoke-static {v3}, LV2/c;->a(LV2/c;)LC5/b;

    move-result-object v3

    new-instance v4, LV2/c$a;

    .line 8
    iget-object v5, p0, LV2/c$b;->i:Ljava/lang/String;

    .line 9
    invoke-direct {v4, v5, v0, v1, v2}, LV2/c$a;-><init>(Ljava/lang/String;Lcom/adguard/android/storage/DatePeriod;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ljava/util/List;)V

    invoke-virtual {v3, v4}, LC5/b;->e(Ljava/lang/Object;)V

    .line 10
    iget-object v0, p0, LV2/c$b;->e:LV2/c;

    invoke-virtual {v0}, LV2/c;->d()Lg5/l;

    move-result-object v0

    iget-object v1, p0, LV2/c$b;->e:LV2/c;

    invoke-static {v1}, LV2/c;->a(LV2/c;)LC5/b;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
