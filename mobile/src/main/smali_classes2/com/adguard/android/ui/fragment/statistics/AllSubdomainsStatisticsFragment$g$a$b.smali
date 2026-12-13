.class public final Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment$g$a$b;
.super Lkotlin/jvm/internal/r;
.source "AllSubdomainsStatisticsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment$g$a;->a(LD4/q;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;",
        "Ly4/b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;",
        "sortedBy",
        "Ly4/b;",
        "dialog",
        "Le7/E;",
        "a",
        "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ly4/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LV2/d$a;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Ljava/lang/String;


# direct methods
.method public constructor <init>(LV2/d$a;Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment$g$a$b;->e:LV2/d$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment$g$a$b;->i:Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment$g$a$b;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment$g$a$b;->k:Ljava/lang/String;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ly4/b;)V
    .locals 3

    .line 1
    const-string v0, "sortedBy"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "dialog"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment$g$a$b;->e:LV2/d$a;

    .line 12
    .line 13
    invoke-virtual {v0}, LV2/d$a;->d()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-ne p1, v0, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment$g$a$b;->i:Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;

    .line 21
    .line 22
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;->G(Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;)LV2/d;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment$g$a$b;->j:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment$g$a$b;->k:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, p1, v1, v2}, LV2/d;->h(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {p2}, Ly4/d;->dismiss()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;

    .line 2
    .line 3
    check-cast p2, Ly4/b;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment$g$a$b;->a(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ly4/b;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Le7/E;->a:Le7/E;

    .line 9
    .line 10
    return-object p1
.end method
