.class public final Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;
.super Lkotlin/jvm/internal/r;
.source "QuickActionsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "LI2/W$e;",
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
        "LI2/W$e;",
        "configuration",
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

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;

.field public final synthetic j:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic k:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public final synthetic n:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final synthetic o:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

.field public final synthetic p:Landroid/widget/TextView;

.field public final synthetic q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;


# direct methods
.method public constructor <init>(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ljava/lang/String;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Landroid/widget/TextView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->e:Landroid/widget/ImageView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->i:Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->l:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->m:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->n:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 14
    .line 15
    iput-object p8, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->o:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 16
    .line 17
    iput-object p9, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->p:Landroid/widget/TextView;

    .line 18
    .line 19
    iput-object p10, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final a(LC5/b;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/W$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "configuration"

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
    check-cast v1, LI2/W$e;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1}, LI2/W$e;->e()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v1, v0

    .line 21
    :goto_0
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->e:Landroid/widget/ImageView;

    .line 22
    .line 23
    const-string v3, "$icon"

    .line 24
    .line 25
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, LC5/b;->a()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, LI2/W$e;

    .line 33
    .line 34
    if-eqz v3, :cond_1

    .line 35
    .line 36
    invoke-virtual {v3}, LI2/W$e;->d()LX4/a;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    const/4 v3, 0x0

    .line 42
    :goto_1
    invoke-static {v2, v3}, LX4/b;->g(Landroid/widget/ImageView;LX4/a;)V

    .line 43
    .line 44
    .line 45
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->i:Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;

    .line 46
    .line 47
    invoke-static {v2}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->G(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;)LN4/Q;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    if-eqz v2, :cond_2

    .line 52
    .line 53
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->i:Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;

    .line 54
    .line 55
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->p:Landroid/widget/TextView;

    .line 56
    .line 57
    invoke-virtual {v2}, LN4/Q;->a()V

    .line 58
    .line 59
    .line 60
    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-static {p1, v0, v1}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->N(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;Landroid/widget/TextView;I)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_2
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->i:Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;

    .line 68
    .line 69
    invoke-static {v2, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->P(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;LC5/b;)V

    .line 70
    .line 71
    .line 72
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->i:Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;

    .line 73
    .line 74
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 75
    .line 76
    const-string v4, "$recyclerView"

    .line 77
    .line 78
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 82
    .line 83
    const-string v5, "$search"

    .line 84
    .line 85
    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-static {v2, v3, v4, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->O(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LC5/b;)LN4/Q;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-static {v2, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->M(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;LN4/Q;)V

    .line 93
    .line 94
    .line 95
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->l:Ljava/lang/String;

    .line 96
    .line 97
    if-eqz p1, :cond_3

    .line 98
    .line 99
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 100
    .line 101
    invoke-virtual {v2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setText(Ljava/lang/CharSequence;)V

    .line 102
    .line 103
    .line 104
    :cond_3
    sget-object v3, Lh5/a;->a:Lh5/a;

    .line 105
    .line 106
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->m:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 107
    .line 108
    const-string p1, "$preloader"

    .line 109
    .line 110
    invoke-static {v4, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->n:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 114
    .line 115
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 116
    .line 117
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->o:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 118
    .line 119
    const/4 v6, 0x3

    .line 120
    new-array v6, v6, [Landroid/view/View;

    .line 121
    .line 122
    aput-object p1, v6, v0

    .line 123
    .line 124
    const/4 p1, 0x1

    .line 125
    aput-object v2, v6, p1

    .line 126
    .line 127
    const/4 p1, 0x2

    .line 128
    aput-object v5, v6, p1

    .line 129
    .line 130
    const/4 v7, 0x4

    .line 131
    const/4 v8, 0x0

    .line 132
    const/4 p1, 0x0

    .line 133
    move-object v5, v6

    .line 134
    move-object v6, p1

    .line 135
    invoke-static/range {v3 .. v8}, Lh5/a;->q(Lh5/a;Landroid/view/View;[Landroid/view/View;Lt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 136
    .line 137
    .line 138
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->i:Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;

    .line 139
    .line 140
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->p:Landroid/widget/TextView;

    .line 141
    .line 142
    const-string v2, "$counter"

    .line 143
    .line 144
    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    invoke-static {p1, v0, v1}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;->N(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;Landroid/widget/TextView;I)V

    .line 148
    .line 149
    .line 150
    sget-object v3, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;->a:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;

    .line 151
    .line 152
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->o:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 153
    .line 154
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 155
    .line 156
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 157
    .line 158
    sget-object p1, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 159
    .line 160
    sget v0, Le/f;->z9:I

    .line 161
    .line 162
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    sget v1, Le/f;->V5:I

    .line 167
    .line 168
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    sget v2, Le/f;->m9:I

    .line 173
    .line 174
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    sget v7, Le/f;->w8:I

    .line 179
    .line 180
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 181
    .line 182
    .line 183
    move-result-object v7

    .line 184
    filled-new-array {v0, v1, v2, v7}, [Ljava/lang/Integer;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    invoke-static {v0}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    invoke-static {p1, v0}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-static {v0}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 197
    .line 198
    .line 199
    move-result-object v7

    .line 200
    sget v0, Le/f;->k2:I

    .line 201
    .line 202
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    sget v1, Le/f;->l2:I

    .line 207
    .line 208
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    filled-new-array {v0, v1}, [Ljava/lang/Integer;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    invoke-static {v0}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    invoke-static {p1, v0}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    invoke-static {p1}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 225
    .line 226
    .line 227
    move-result-object v8

    .line 228
    invoke-virtual/range {v3 .. v8}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;->a(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ljava/util/Map;Ljava/util/Map;)V

    .line 229
    .line 230
    .line 231
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$g;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
