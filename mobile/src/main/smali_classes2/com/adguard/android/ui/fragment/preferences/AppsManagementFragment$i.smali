.class public final Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;
.super Lkotlin/jvm/internal/r;
.source "AppsManagementFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "LI2/k$e;",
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
        "LI2/k$e;",
        "configurationHolder",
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
.field public final synthetic e:Landroid/widget/ImageView;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

.field public final synthetic j:Landroid/view/View;

.field public final synthetic k:Landroid/widget/ImageView;

.field public final synthetic l:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public final synthetic m:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

.field public final synthetic n:Landroid/os/Parcelable;

.field public final synthetic o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;


# direct methods
.method public constructor <init>(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Landroid/view/View;Landroid/widget/ImageView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Landroid/os/Parcelable;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;->e:Landroid/widget/ImageView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;->i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;->j:Landroid/view/View;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;->k:Landroid/widget/ImageView;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;->l:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;->m:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;->n:Landroid/os/Parcelable;

    .line 14
    .line 15
    iput-object p8, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final a(LC5/b;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/k$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "configurationHolder"

    .line 3
    .line 4
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, LC5/b;->a()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, LI2/k$e;

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;->e:Landroid/widget/ImageView;

    .line 17
    .line 18
    const-string v3, "$icon"

    .line 19
    .line 20
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, LI2/k$e;->c()LX4/a;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v2, v1}, LX4/b;->g(Landroid/widget/ImageView;LX4/a;)V

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;->i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 31
    .line 32
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;->j:Landroid/view/View;

    .line 33
    .line 34
    invoke-static {v1, v2, p1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;->c0(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Landroid/view/View;LC5/b;)V

    .line 35
    .line 36
    .line 37
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;->i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 38
    .line 39
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;->R(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;)LA2/b;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    invoke-virtual {v1}, LA2/b;->c()Z

    .line 46
    .line 47
    .line 48
    :cond_1
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;->i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 49
    .line 50
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;->N(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;)LN4/Q;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    if-eqz v1, :cond_2

    .line 55
    .line 56
    invoke-virtual {v1}, LN4/Q;->a()V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_2
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;->i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 61
    .line 62
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;->O(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;)Landroidx/recyclerview/widget/RecyclerView;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    if-eqz v1, :cond_5

    .line 67
    .line 68
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;->i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 69
    .line 70
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;->l:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 71
    .line 72
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;->k:Landroid/widget/ImageView;

    .line 73
    .line 74
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;->m:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 75
    .line 76
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;->j:Landroid/view/View;

    .line 77
    .line 78
    iget-object v7, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;->n:Landroid/os/Parcelable;

    .line 79
    .line 80
    iget-object v8, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 81
    .line 82
    invoke-static {v2, p1, v1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;->b0(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;LC5/b;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q;

    .line 83
    .line 84
    .line 85
    move-result-object v9

    .line 86
    invoke-static {v2, v9}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;->V(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;LN4/Q;)V

    .line 87
    .line 88
    .line 89
    sget-object v9, Lh5/a;->a:Lh5/a;

    .line 90
    .line 91
    invoke-static {v3}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    const/4 v10, 0x3

    .line 95
    new-array v10, v10, [Landroid/view/View;

    .line 96
    .line 97
    aput-object v1, v10, v0

    .line 98
    .line 99
    const/4 v11, 0x1

    .line 100
    aput-object v4, v10, v11

    .line 101
    .line 102
    const/4 v11, 0x2

    .line 103
    aput-object v5, v10, v11

    .line 104
    .line 105
    new-instance v11, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i$a;

    .line 106
    .line 107
    invoke-direct {v11, v4}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i$a;-><init>(Landroid/widget/ImageView;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v9, v3, v10, v11}, Lh5/a;->n(Landroid/view/View;[Landroid/view/View;Lt7/a;)Landroid/animation/Animator;

    .line 111
    .line 112
    .line 113
    new-instance v3, LN4/N;

    .line 114
    .line 115
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    const-string v9, "getContext(...)"

    .line 120
    .line 121
    invoke-static {v4, v9}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    sget v10, Le/b;->z:I

    .line 125
    .line 126
    invoke-static {v4, v10}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    invoke-static {v6, v9}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    sget v9, Le/b;->A:I

    .line 138
    .line 139
    invoke-static {v6, v9}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 140
    .line 141
    .line 142
    move-result v6

    .line 143
    new-instance v9, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i$b;

    .line 144
    .line 145
    invoke-direct {v9, v5}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i$b;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V

    .line 146
    .line 147
    .line 148
    invoke-direct {v3, v1, v4, v6, v9}, LN4/N;-><init>(Landroidx/recyclerview/widget/RecyclerView;IILt7/a;)V

    .line 149
    .line 150
    .line 151
    if-eqz v7, :cond_5

    .line 152
    .line 153
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    if-eqz v1, :cond_3

    .line 158
    .line 159
    invoke-virtual {v1, v7}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 160
    .line 161
    .line 162
    :cond_3
    invoke-static {v2}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->c(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    if-eqz v1, :cond_5

    .line 167
    .line 168
    invoke-virtual {v1}, Landroidx/navigation/NavController;->getCurrentBackStackEntry()Landroidx/navigation/NavBackStackEntry;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    if-eqz v1, :cond_5

    .line 173
    .line 174
    invoke-virtual {v1}, Landroidx/navigation/NavBackStackEntry;->getSavedStateHandle()Landroidx/lifecycle/SavedStateHandle;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    if-eqz v1, :cond_5

    .line 179
    .line 180
    const-string v2, "is_collapsing_view_collapsed"

    .line 181
    .line 182
    invoke-virtual {v1, v2}, Landroidx/lifecycle/SavedStateHandle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 187
    .line 188
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    if-eqz v1, :cond_5

    .line 193
    .line 194
    if-eqz v5, :cond_4

    .line 195
    .line 196
    invoke-virtual {v5, v0, v0}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->setExpanded(ZZ)V

    .line 197
    .line 198
    .line 199
    :cond_4
    if-eqz v8, :cond_5

    .line 200
    .line 201
    invoke-static {v8}, LW4/r;->c(Landroid/view/View;)V

    .line 202
    .line 203
    .line 204
    :cond_5
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;->i:Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;

    .line 205
    .line 206
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;->k:Landroid/widget/ImageView;

    .line 207
    .line 208
    const-string v2, "$option"

    .line 209
    .line 210
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    invoke-static {v0, v1, p1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;->a0(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Landroid/view/View;LC5/b;)V

    .line 214
    .line 215
    .line 216
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$i;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
