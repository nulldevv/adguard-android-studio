.class public final Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$u;
.super Lkotlin/jvm/internal/r;
.source "StatisticsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC5/b<",
        "LV2/m$j;",
        ">;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "LC5/b;",
        "LV2/m$j;",
        "it",
        "Le7/E;",
        "a",
        "(LC5/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

.field public final synthetic i:Landroid/widget/ImageView;

.field public final synthetic j:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

.field public final synthetic k:Landroid/widget/ImageView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Landroid/widget/ImageView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$u;->e:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$u;->i:Landroid/widget/ImageView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$u;->j:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$u;->k:Landroid/widget/ImageView;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LC5/b;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LV2/m$j;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$u;->e:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$u;->i:Landroid/widget/ImageView;

    .line 9
    .line 10
    const-string v2, "$datePeriodOption"

    .line 11
    .line 12
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v1, p1}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->O(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Landroid/widget/ImageView;LC5/b;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$u;->e:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 19
    .line 20
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->H(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)LN4/Q;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0}, LN4/Q;->a()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$u;->e:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 31
    .line 32
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->N(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LC5/b;)LN4/Q;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->M(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;LN4/Q;)V

    .line 37
    .line 38
    .line 39
    sget-object p1, Lh5/a;->a:Lh5/a;

    .line 40
    .line 41
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$u;->e:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 42
    .line 43
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->F(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const/4 v1, 0x0

    .line 48
    if-nez v0, :cond_1

    .line 49
    .line 50
    const-string v0, "progress"

    .line 51
    .line 52
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    move-object v0, v1

    .line 56
    :cond_1
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$u;->e:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 57
    .line 58
    invoke-static {v2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->G(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)Landroidx/recyclerview/widget/RecyclerView;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    if-nez v2, :cond_2

    .line 63
    .line 64
    const-string v2, "recycler"

    .line 65
    .line 66
    invoke-static {v2}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_2
    move-object v1, v2

    .line 71
    :goto_0
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$u;->j:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 72
    .line 73
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$u;->k:Landroid/widget/ImageView;

    .line 74
    .line 75
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$u;->i:Landroid/widget/ImageView;

    .line 76
    .line 77
    const/4 v5, 0x4

    .line 78
    new-array v5, v5, [Landroid/view/View;

    .line 79
    .line 80
    const/4 v6, 0x0

    .line 81
    aput-object v1, v5, v6

    .line 82
    .line 83
    const/4 v1, 0x1

    .line 84
    aput-object v2, v5, v1

    .line 85
    .line 86
    const/4 v1, 0x2

    .line 87
    aput-object v3, v5, v1

    .line 88
    .line 89
    const/4 v1, 0x3

    .line 90
    aput-object v4, v5, v1

    .line 91
    .line 92
    new-instance v1, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$u$a;

    .line 93
    .line 94
    invoke-direct {v1, v3, v4}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$u$a;-><init>(Landroid/widget/ImageView;Landroid/widget/ImageView;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1, v0, v5, v1}, Lh5/a;->n(Landroid/view/View;[Landroid/view/View;Lt7/a;)Landroid/animation/Animator;

    .line 98
    .line 99
    .line 100
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$u;->e:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 101
    .line 102
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$u;->k:Landroid/widget/ImageView;

    .line 103
    .line 104
    const-string v1, "$option"

    .line 105
    .line 106
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-static {p1, v0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->P(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Landroid/view/View;)V

    .line 110
    .line 111
    .line 112
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$u;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
