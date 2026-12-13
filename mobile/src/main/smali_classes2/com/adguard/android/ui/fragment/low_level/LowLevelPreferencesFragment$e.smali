.class public final Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$e;
.super Lkotlin/jvm/internal/r;
.source "LowLevelPreferencesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "Ljava/util/List<",
        "+",
        "Lo2/k;",
        ">;>;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "LC5/b;",
        "",
        "Lo2/k;",
        "holder",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;

.field public final synthetic i:Landroid/view/View;

.field public final synthetic j:Landroid/os/Parcelable;

.field public final synthetic k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;Landroid/view/View;Landroid/os/Parcelable;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$e;->e:Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$e;->i:Landroid/view/View;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$e;->j:Landroid/os/Parcelable;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$e;->k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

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
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "Ljava/util/List<",
            "Lo2/k;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "holder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$e;->e:Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;->C(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;)LN4/Q;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, LN4/Q;->a()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$e;->e:Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$e;->i:Landroid/view/View;

    .line 21
    .line 22
    invoke-static {v0, v1, p1}, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;->I(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;Landroid/view/View;LC5/b;)LN4/Q;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;->H(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;LN4/Q;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$e;->e:Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;->E(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;)Landroidx/recyclerview/widget/RecyclerView;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$e;->i:Landroid/view/View;

    .line 38
    .line 39
    iget-object v7, p0, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$e;->k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 40
    .line 41
    sget-object v0, Lh5/a;->a:Lh5/a;

    .line 42
    .line 43
    sget v1, Le/f;->x7:I

    .line 44
    .line 45
    invoke-virtual {v6, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const-string v2, "findViewById(...)"

    .line 50
    .line 51
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const/4 v4, 0x4

    .line 55
    const/4 v5, 0x0

    .line 56
    const/4 v3, 0x0

    .line 57
    move-object v2, p1

    .line 58
    invoke-static/range {v0 .. v5}, Lh5/a;->p(Lh5/a;Landroid/view/View;Landroid/view/View;Lt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 59
    .line 60
    .line 61
    new-instance v0, LN4/N;

    .line 62
    .line 63
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    const-string v2, "getContext(...)"

    .line 68
    .line 69
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    sget v3, Le/b;->z:I

    .line 73
    .line 74
    invoke-static {v1, v3}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-static {v3, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    sget v2, Le/b;->A:I

    .line 86
    .line 87
    invoke-static {v3, v2}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    new-instance v3, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$e$a;

    .line 92
    .line 93
    invoke-direct {v3, v7}, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$e$a;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V

    .line 94
    .line 95
    .line 96
    invoke-direct {v0, p1, v1, v2, v3}, LN4/N;-><init>(Landroidx/recyclerview/widget/RecyclerView;IILt7/a;)V

    .line 97
    .line 98
    .line 99
    :cond_1
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$e;->j:Landroid/os/Parcelable;

    .line 100
    .line 101
    if-eqz p1, :cond_3

    .line 102
    .line 103
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$e;->e:Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;

    .line 104
    .line 105
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;->E(Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;)Landroidx/recyclerview/widget/RecyclerView;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    if-eqz p1, :cond_2

    .line 110
    .line 111
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    if-eqz p1, :cond_2

    .line 116
    .line 117
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$e;->j:Landroid/os/Parcelable;

    .line 118
    .line 119
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 120
    .line 121
    .line 122
    :cond_2
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$e;->e:Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment;

    .line 123
    .line 124
    invoke-static {p1}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->c(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    if-eqz p1, :cond_3

    .line 129
    .line 130
    invoke-virtual {p1}, Landroidx/navigation/NavController;->getCurrentBackStackEntry()Landroidx/navigation/NavBackStackEntry;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    if-eqz p1, :cond_3

    .line 135
    .line 136
    invoke-virtual {p1}, Landroidx/navigation/NavBackStackEntry;->getSavedStateHandle()Landroidx/lifecycle/SavedStateHandle;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    if-eqz p1, :cond_3

    .line 141
    .line 142
    const-string v0, "is_collapsing_view_collapsed"

    .line 143
    .line 144
    invoke-virtual {p1, v0}, Landroidx/lifecycle/SavedStateHandle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 149
    .line 150
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    if-eqz p1, :cond_3

    .line 155
    .line 156
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$e;->k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 157
    .line 158
    const/4 v0, 0x0

    .line 159
    invoke-virtual {p1, v0, v0}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->setExpanded(ZZ)V

    .line 160
    .line 161
    .line 162
    :cond_3
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFragment$e;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
