.class public final Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$e;
.super Lkotlin/jvm/internal/r;
.source "RecentActivityFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LV2/l$g;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LV2/l$g;",
        "configuration",
        "Le7/E;",
        "a",
        "(LV2/l$g;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Landroid/os/Parcelable;

.field public final synthetic k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Ljava/lang/String;Landroid/os/Parcelable;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$e;->e:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$e;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$e;->j:Landroid/os/Parcelable;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$e;->k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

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
.method public final a(LV2/l$g;)V
    .locals 9

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$e;->e:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->G(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$e;->e:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;

    .line 16
    .line 17
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->I(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)Landroidx/recyclerview/widget/RecyclerView;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    if-nez v5, :cond_1

    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$e;->e:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;

    .line 25
    .line 26
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->J(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    if-nez v3, :cond_2

    .line 31
    .line 32
    return-void

    .line 33
    :cond_2
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$e;->e:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;

    .line 34
    .line 35
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->E(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)LC5/c;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v1, p1}, LC5/c;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$e;->e:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;

    .line 43
    .line 44
    invoke-static {v1, p1}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->O(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;LV2/l$g;)V

    .line 45
    .line 46
    .line 47
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$e;->e:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;

    .line 48
    .line 49
    invoke-static {v1, p1}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->P(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;LV2/l$g;)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$e;->e:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;

    .line 53
    .line 54
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->H(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)LN4/Q;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    if-eqz p1, :cond_3

    .line 59
    .line 60
    invoke-virtual {p1}, LN4/Q;->a()V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_3
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$e;->e:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;

    .line 65
    .line 66
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->E(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)LC5/c;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-static {p1, v1, v5}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->S(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;LC5/c;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-static {p1, v1}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;->R(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;LN4/Q;)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$e;->i:Ljava/lang/String;

    .line 78
    .line 79
    if-eqz p1, :cond_4

    .line 80
    .line 81
    invoke-virtual {v3, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setText(Ljava/lang/CharSequence;)V

    .line 82
    .line 83
    .line 84
    :cond_4
    sget-object p1, Lh5/a;->a:Lh5/a;

    .line 85
    .line 86
    const/4 v1, 0x2

    .line 87
    new-array v1, v1, [Landroid/view/View;

    .line 88
    .line 89
    const/4 v2, 0x0

    .line 90
    aput-object v5, v1, v2

    .line 91
    .line 92
    const/4 v2, 0x1

    .line 93
    aput-object v3, v1, v2

    .line 94
    .line 95
    new-instance v8, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$e$a;

    .line 96
    .line 97
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$e;->j:Landroid/os/Parcelable;

    .line 98
    .line 99
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$e;->e:Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;

    .line 100
    .line 101
    iget-object v7, p0, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$e;->k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 102
    .line 103
    move-object v2, v8

    .line 104
    invoke-direct/range {v2 .. v7}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$e$a;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Landroid/os/Parcelable;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, v0, v1, v8}, Lh5/a;->n(Landroid/view/View;[Landroid/view/View;Lt7/a;)Landroid/animation/Animator;

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LV2/l$g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$e;->a(LV2/l$g;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
