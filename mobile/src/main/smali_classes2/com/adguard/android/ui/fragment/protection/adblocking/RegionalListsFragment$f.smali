.class public final Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;
.super Lkotlin/jvm/internal/r;
.source "RegionalListsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "LI2/X$a;",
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
        "LI2/X$a;",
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
.field public final synthetic e:Landroid/widget/ImageView;

.field public final synthetic i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

.field public final synthetic j:Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;

.field public final synthetic k:Landroid/view/View;

.field public final synthetic l:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic m:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public final synthetic n:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

.field public final synthetic o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;


# direct methods
.method public constructor <init>(Landroid/widget/ImageView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->e:Landroid/widget/ImageView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->j:Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->k:Landroid/view/View;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->l:Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->m:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->n:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 14
    .line 15
    iput-object p8, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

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
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/X$a;",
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
    invoke-virtual {p1}, LC5/b;->a()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, LI2/X$a;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->e:Landroid/widget/ImageView;

    .line 16
    .line 17
    const-string v2, "$icon"

    .line 18
    .line 19
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, LI2/X$a;->b()LX4/a;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-static {v1, v2}, LX4/b;->g(Landroid/widget/ImageView;LX4/a;)V

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 30
    .line 31
    const-string v2, "$mainSwitch"

    .line 32
    .line 33
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, LI2/X$a;->b()LX4/a;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-static {v1, v2}, LX4/b;->h(Lp5/m;LX4/a;)V

    .line 41
    .line 42
    .line 43
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 44
    .line 45
    invoke-virtual {v0}, LI2/X$a;->b()LX4/a;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    sget v3, Le/e;->z1:I

    .line 50
    .line 51
    sget v4, Le/e;->A1:I

    .line 52
    .line 53
    invoke-static {v1, v2, v3, v4}, LX4/b;->i(Lp5/a;LX4/a;II)V

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 57
    .line 58
    invoke-virtual {v0}, LI2/X$a;->c()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f$a;

    .line 63
    .line 64
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->j:Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;

    .line 65
    .line 66
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->k:Landroid/view/View;

    .line 67
    .line 68
    invoke-direct {v2, v3, v4}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f$a;-><init>(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;Landroid/view/View;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1, v0, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->w(ZLkotlin/jvm/functions/Function1;)V

    .line 72
    .line 73
    .line 74
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->j:Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;

    .line 75
    .line 76
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->D(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;)LN4/Q;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    if-eqz v0, :cond_1

    .line 81
    .line 82
    invoke-virtual {v0}, LN4/Q;->a()V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->j:Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;

    .line 87
    .line 88
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->k:Landroid/view/View;

    .line 89
    .line 90
    invoke-static {v0, v1, p1}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->K(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;Landroid/view/View;LC5/b;)V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->j:Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;

    .line 94
    .line 95
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->l:Landroidx/recyclerview/widget/RecyclerView;

    .line 96
    .line 97
    const-string v2, "$recyclerView"

    .line 98
    .line 99
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-static {v0, v1, p1}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->J(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->I(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;LN4/Q;)V

    .line 107
    .line 108
    .line 109
    sget-object p1, Lh5/a;->a:Lh5/a;

    .line 110
    .line 111
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->m:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 112
    .line 113
    const-string v1, "$preloader"

    .line 114
    .line 115
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->l:Landroidx/recyclerview/widget/RecyclerView;

    .line 119
    .line 120
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->n:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 121
    .line 122
    const/4 v3, 0x2

    .line 123
    new-array v3, v3, [Landroid/view/View;

    .line 124
    .line 125
    const/4 v4, 0x0

    .line 126
    aput-object v1, v3, v4

    .line 127
    .line 128
    const/4 v1, 0x1

    .line 129
    aput-object v2, v3, v1

    .line 130
    .line 131
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f$b;

    .line 132
    .line 133
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->m:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 134
    .line 135
    invoke-direct {v1, v2}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f$b;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p1, v0, v3, v1}, Lh5/a;->n(Landroid/view/View;[Landroid/view/View;Lt7/a;)Landroid/animation/Animator;

    .line 139
    .line 140
    .line 141
    sget-object v4, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;->a:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;

    .line 142
    .line 143
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->n:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 144
    .line 145
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->j:Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;

    .line 146
    .line 147
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;->E(Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 148
    .line 149
    .line 150
    move-result-object v6

    .line 151
    iget-object v7, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->o:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 152
    .line 153
    sget-object p1, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 154
    .line 155
    sget v0, Le/f;->z9:I

    .line 156
    .line 157
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    sget v1, Le/f;->V5:I

    .line 162
    .line 163
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    sget v2, Le/f;->m9:I

    .line 168
    .line 169
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 170
    .line 171
    .line 172
    move-result-object v2

    .line 173
    sget v3, Le/f;->w8:I

    .line 174
    .line 175
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/Integer;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-static {v0}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    invoke-static {p1, v0}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    invoke-static {v0}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 192
    .line 193
    .line 194
    move-result-object v8

    .line 195
    sget v0, Le/f;->k2:I

    .line 196
    .line 197
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    sget v1, Le/f;->l2:I

    .line 202
    .line 203
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    filled-new-array {v0, v1}, [Ljava/lang/Integer;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    invoke-static {v0}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    invoke-static {p1, v0}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    invoke-static {p1}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 220
    .line 221
    .line 222
    move-result-object v9

    .line 223
    invoke-virtual/range {v4 .. v9}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;->a(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ljava/util/Map;Ljava/util/Map;)V

    .line 224
    .line 225
    .line 226
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment$f;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
