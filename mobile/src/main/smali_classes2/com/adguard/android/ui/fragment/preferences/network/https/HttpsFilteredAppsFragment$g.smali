.class public final Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;
.super Lkotlin/jvm/internal/r;
.source "HttpsFilteredAppsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "LS2/b$g;",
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
        "LS2/b$g;",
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

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;

.field public final synthetic j:Landroid/view/View;

.field public final synthetic k:Landroid/widget/ImageView;

.field public final synthetic l:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

.field public final synthetic m:Landroid/view/ViewGroup;

.field public final synthetic n:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public final synthetic o:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;Landroid/view/View;Landroid/widget/ImageView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Landroid/view/ViewGroup;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->e:Landroid/widget/ImageView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->j:Landroid/view/View;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->k:Landroid/widget/ImageView;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->l:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->m:Landroid/view/ViewGroup;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->n:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 14
    .line 15
    iput-object p8, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->o:Landroid/view/View;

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
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LS2/b$g;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "configurationHolder"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual/range {p1 .. p1}, LC5/b;->a()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    check-cast v2, LS2/b$g;

    .line 15
    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->e:Landroid/widget/ImageView;

    .line 20
    .line 21
    const-string v4, "$icon"

    .line 22
    .line 23
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2}, LS2/b$g;->c()LX4/a;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-static {v3, v2}, LX4/b;->g(Landroid/widget/ImageView;LX4/a;)V

    .line 31
    .line 32
    .line 33
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;

    .line 34
    .line 35
    invoke-static {v2, v1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;->Q(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;LC5/b;)V

    .line 36
    .line 37
    .line 38
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;

    .line 39
    .line 40
    invoke-static {v2}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;->H(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;)LN4/Q;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    if-eqz v2, :cond_1

    .line 45
    .line 46
    invoke-virtual {v2}, LN4/Q;->a()V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_1
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;

    .line 51
    .line 52
    invoke-static {v2, v1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;->P(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;LC5/b;)LN4/Q;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-static {v2, v1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;->N(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;LN4/Q;)V

    .line 57
    .line 58
    .line 59
    sget-object v1, Lh5/a;->a:Lh5/a;

    .line 60
    .line 61
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;

    .line 62
    .line 63
    invoke-static {v2}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;->G(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    const/4 v3, 0x0

    .line 68
    if-nez v2, :cond_2

    .line 69
    .line 70
    const-string v2, "preloader"

    .line 71
    .line 72
    invoke-static {v2}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    move-object v2, v3

    .line 76
    :cond_2
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;

    .line 77
    .line 78
    invoke-static {v4}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;->I(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;)Landroidx/recyclerview/widget/RecyclerView;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    const-string v5, "recyclerView"

    .line 83
    .line 84
    if-nez v4, :cond_3

    .line 85
    .line 86
    invoke-static {v5}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    move-object v4, v3

    .line 90
    :cond_3
    iget-object v6, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->j:Landroid/view/View;

    .line 91
    .line 92
    iget-object v7, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->k:Landroid/widget/ImageView;

    .line 93
    .line 94
    iget-object v8, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->l:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 95
    .line 96
    iget-object v9, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->m:Landroid/view/ViewGroup;

    .line 97
    .line 98
    const/4 v10, 0x5

    .line 99
    new-array v10, v10, [Landroid/view/View;

    .line 100
    .line 101
    const/4 v11, 0x0

    .line 102
    aput-object v4, v10, v11

    .line 103
    .line 104
    const/4 v4, 0x1

    .line 105
    aput-object v6, v10, v4

    .line 106
    .line 107
    const/4 v4, 0x2

    .line 108
    aput-object v7, v10, v4

    .line 109
    .line 110
    const/4 v4, 0x3

    .line 111
    aput-object v8, v10, v4

    .line 112
    .line 113
    const/4 v4, 0x4

    .line 114
    aput-object v9, v10, v4

    .line 115
    .line 116
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g$a;

    .line 117
    .line 118
    invoke-direct {v4, v6, v7}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g$a;-><init>(Landroid/view/View;Landroid/widget/ImageView;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1, v2, v10, v4}, Lh5/a;->n(Landroid/view/View;[Landroid/view/View;Lt7/a;)Landroid/animation/Animator;

    .line 122
    .line 123
    .line 124
    sget-object v11, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;->a:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;

    .line 125
    .line 126
    iget-object v12, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->l:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 127
    .line 128
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;

    .line 129
    .line 130
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;->J(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    if-nez v1, :cond_4

    .line 135
    .line 136
    const-string v1, "searchView"

    .line 137
    .line 138
    invoke-static {v1}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    move-object v13, v3

    .line 142
    goto :goto_0

    .line 143
    :cond_4
    move-object v13, v1

    .line 144
    :goto_0
    iget-object v14, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->n:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 145
    .line 146
    sget-object v1, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 147
    .line 148
    sget v2, Le/f;->z9:I

    .line 149
    .line 150
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    sget v4, Le/f;->V5:I

    .line 155
    .line 156
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    sget v6, Le/f;->w8:I

    .line 161
    .line 162
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 163
    .line 164
    .line 165
    move-result-object v6

    .line 166
    sget v7, Le/f;->m9:I

    .line 167
    .line 168
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 169
    .line 170
    .line 171
    move-result-object v7

    .line 172
    filled-new-array {v2, v4, v6, v7}, [Ljava/lang/Integer;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    invoke-static {v2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    invoke-static {v1, v2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    invoke-static {v2}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 185
    .line 186
    .line 187
    move-result-object v15

    .line 188
    sget v2, Le/f;->k2:I

    .line 189
    .line 190
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    sget v4, Le/f;->l2:I

    .line 195
    .line 196
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    filled-new-array {v2, v4}, [Ljava/lang/Integer;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    invoke-static {v2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 205
    .line 206
    .line 207
    move-result-object v2

    .line 208
    invoke-static {v1, v2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    invoke-static {v1}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 213
    .line 214
    .line 215
    move-result-object v16

    .line 216
    invoke-virtual/range {v11 .. v16}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;->a(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ljava/util/Map;Ljava/util/Map;)V

    .line 217
    .line 218
    .line 219
    new-instance v1, LN4/N;

    .line 220
    .line 221
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->i:Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;

    .line 222
    .line 223
    invoke-static {v2}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;->I(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;)Landroidx/recyclerview/widget/RecyclerView;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    if-nez v2, :cond_5

    .line 228
    .line 229
    invoke-static {v5}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    goto :goto_1

    .line 233
    :cond_5
    move-object v3, v2

    .line 234
    :goto_1
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->o:Landroid/view/View;

    .line 235
    .line 236
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    const-string v4, "getContext(...)"

    .line 241
    .line 242
    invoke-static {v2, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    sget v5, Le/b;->z:I

    .line 246
    .line 247
    invoke-static {v2, v5}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 248
    .line 249
    .line 250
    move-result v2

    .line 251
    iget-object v5, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->o:Landroid/view/View;

    .line 252
    .line 253
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 254
    .line 255
    .line 256
    move-result-object v5

    .line 257
    invoke-static {v5, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    sget v4, Le/b;->A:I

    .line 261
    .line 262
    invoke-static {v5, v4}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 263
    .line 264
    .line 265
    move-result v4

    .line 266
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g$b;

    .line 267
    .line 268
    iget-object v6, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->l:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 269
    .line 270
    invoke-direct {v5, v6}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g$b;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V

    .line 271
    .line 272
    .line 273
    invoke-direct {v1, v3, v2, v4, v5}, LN4/N;-><init>(Landroidx/recyclerview/widget/RecyclerView;IILt7/a;)V

    .line 274
    .line 275
    .line 276
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$g;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
