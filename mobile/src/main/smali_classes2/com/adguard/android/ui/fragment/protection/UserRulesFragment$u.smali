.class public final Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;
.super Lkotlin/jvm/internal/r;
.source "UserRulesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "LX2/c$d;",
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
        "LX2/c$d;",
        "configurationHolder",
        "Le7/E;",
        "b",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

.field public final synthetic i:Landroid/view/View;

.field public final synthetic j:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

.field public final synthetic l:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->i:Landroid/view/View;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->l:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static synthetic a(Landroid/view/View;LX2/c$d;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->c(Landroid/view/View;LX2/c$d;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Landroid/view/View;LX2/c$d;Landroid/view/View;)V
    .locals 7

    .line 1
    const-string p2, "$view"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "$configuration"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lg5/k;->a:Lg5/k;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string p0, "getContext(...)"

    .line 18
    .line 19
    invoke-static {v1, p0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, LX2/c$d;->e()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const/16 v5, 0xc

    .line 27
    .line 28
    const/4 v6, 0x0

    .line 29
    const/4 v3, 0x0

    .line 30
    const/4 v4, 0x0

    .line 31
    invoke-static/range {v0 .. v6}, Lg5/k;->F(Lg5/k;Landroid/content/Context;Ljava/lang/String;Landroid/view/View;ZILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final b(LC5/b;)V
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LX2/c$d;",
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
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    const-string v4, "configurationHolder"

    .line 8
    .line 9
    invoke-static {v1, v4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual/range {p1 .. p1}, LC5/b;->a()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    check-cast v4, LX2/c$d;

    .line 17
    .line 18
    if-nez v4, :cond_0

    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v5, v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 22
    .line 23
    iget-object v6, v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->i:Landroid/view/View;

    .line 24
    .line 25
    invoke-static {v5, v6, v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->Y(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/view/View;LC5/b;)V

    .line 26
    .line 27
    .line 28
    iget-object v5, v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 29
    .line 30
    invoke-static {v5}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->I(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)LN4/Q;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    if-eqz v5, :cond_2

    .line 35
    .line 36
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 37
    .line 38
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->F(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)Landroid/widget/ImageView;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    invoke-virtual {v4}, LX2/c$d;->b()LX4/a;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-static {v1, v2}, LX4/b;->g(Landroid/widget/ImageView;LX4/a;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    invoke-virtual {v5}, LN4/Q;->a()V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_2
    iget-object v5, v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 56
    .line 57
    iget-object v6, v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->i:Landroid/view/View;

    .line 58
    .line 59
    invoke-static {v5, v6, v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->V(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/view/View;LC5/b;)LN4/Q;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-static {v5, v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->R(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LN4/Q;)V

    .line 64
    .line 65
    .line 66
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->i:Landroid/view/View;

    .line 67
    .line 68
    sget v5, Le/f;->x7:I

    .line 69
    .line 70
    invoke-virtual {v1, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    check-cast v1, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 75
    .line 76
    iget-object v5, v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->i:Landroid/view/View;

    .line 77
    .line 78
    sget v6, Le/f;->E3:I

    .line 79
    .line 80
    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    check-cast v5, Landroid/widget/ImageView;

    .line 85
    .line 86
    if-eqz v5, :cond_3

    .line 87
    .line 88
    iget-object v6, v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->i:Landroid/view/View;

    .line 89
    .line 90
    new-instance v7, Ld2/y;

    .line 91
    .line 92
    invoke-direct {v7, v6, v4}, Ld2/y;-><init>(Landroid/view/View;LX2/c$d;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v5, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 96
    .line 97
    .line 98
    :cond_3
    iget-object v5, v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->i:Landroid/view/View;

    .line 99
    .line 100
    sget v6, Le/f;->I5:I

    .line 101
    .line 102
    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    iget-object v6, v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 107
    .line 108
    check-cast v5, Landroid/widget/LinearLayout;

    .line 109
    .line 110
    invoke-virtual {v6}, Landroidx/fragment/app/Fragment;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 111
    .line 112
    .line 113
    move-result-object v7

    .line 114
    invoke-static {v6, v4}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->G(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;)I

    .line 115
    .line 116
    .line 117
    move-result v8

    .line 118
    const/4 v9, 0x0

    .line 119
    invoke-virtual {v7, v8, v9}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 120
    .line 121
    .line 122
    move-result-object v7

    .line 123
    sget v8, Le/f;->V5:I

    .line 124
    .line 125
    invoke-virtual {v7, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 126
    .line 127
    .line 128
    move-result-object v8

    .line 129
    check-cast v8, Landroid/widget/ImageView;

    .line 130
    .line 131
    invoke-static {v6, v8}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->Q(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/widget/ImageView;)V

    .line 132
    .line 133
    .line 134
    invoke-static {v6}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->F(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)Landroid/widget/ImageView;

    .line 135
    .line 136
    .line 137
    move-result-object v8

    .line 138
    if-eqz v8, :cond_4

    .line 139
    .line 140
    invoke-virtual {v4}, LX2/c$d;->b()LX4/a;

    .line 141
    .line 142
    .line 143
    move-result-object v9

    .line 144
    invoke-static {v8, v9}, LX4/b;->g(Landroid/widget/ImageView;LX4/a;)V

    .line 145
    .line 146
    .line 147
    :cond_4
    sget v8, Le/f;->z9:I

    .line 148
    .line 149
    invoke-virtual {v7, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 150
    .line 151
    .line 152
    move-result-object v8

    .line 153
    check-cast v8, Landroid/widget/TextView;

    .line 154
    .line 155
    if-eqz v8, :cond_5

    .line 156
    .line 157
    invoke-static {v6, v4}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->M(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;)I

    .line 158
    .line 159
    .line 160
    move-result v6

    .line 161
    invoke-virtual {v8, v6}, Landroid/widget/TextView;->setText(I)V

    .line 162
    .line 163
    .line 164
    :cond_5
    invoke-virtual {v5, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 165
    .line 166
    .line 167
    iget-object v5, v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->i:Landroid/view/View;

    .line 168
    .line 169
    sget v6, Le/f;->l2:I

    .line 170
    .line 171
    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 172
    .line 173
    .line 174
    move-result-object v5

    .line 175
    check-cast v5, Landroid/widget/TextView;

    .line 176
    .line 177
    if-eqz v5, :cond_6

    .line 178
    .line 179
    iget-object v6, v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 180
    .line 181
    invoke-static {v6, v4}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->M(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;)I

    .line 182
    .line 183
    .line 184
    move-result v4

    .line 185
    invoke-virtual {v5, v4}, Landroid/widget/TextView;->setText(I)V

    .line 186
    .line 187
    .line 188
    :cond_6
    sget-object v6, Lh5/a;->a:Lh5/a;

    .line 189
    .line 190
    new-array v7, v3, [Landroid/view/View;

    .line 191
    .line 192
    aput-object v1, v7, v2

    .line 193
    .line 194
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 195
    .line 196
    iget-object v5, v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 197
    .line 198
    const/4 v8, 0x2

    .line 199
    new-array v9, v8, [Landroid/view/View;

    .line 200
    .line 201
    aput-object v4, v9, v2

    .line 202
    .line 203
    aput-object v5, v9, v3

    .line 204
    .line 205
    new-instance v11, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u$a;

    .line 206
    .line 207
    invoke-direct {v11, v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u$a;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V

    .line 208
    .line 209
    .line 210
    const/16 v12, 0xa

    .line 211
    .line 212
    const/4 v13, 0x0

    .line 213
    const/4 v8, 0x0

    .line 214
    const/4 v10, 0x0

    .line 215
    invoke-static/range {v6 .. v13}, Lh5/a;->r(Lh5/a;[Landroid/view/View;Z[Landroid/view/View;ZLt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 216
    .line 217
    .line 218
    sget-object v14, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;->a:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;

    .line 219
    .line 220
    iget-object v15, v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 221
    .line 222
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 223
    .line 224
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->J(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 225
    .line 226
    .line 227
    move-result-object v16

    .line 228
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->l:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 229
    .line 230
    sget-object v2, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 231
    .line 232
    sget v3, Le/f;->z9:I

    .line 233
    .line 234
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 235
    .line 236
    .line 237
    move-result-object v4

    .line 238
    sget v3, Le/f;->V5:I

    .line 239
    .line 240
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 241
    .line 242
    .line 243
    move-result-object v5

    .line 244
    sget v3, Le/f;->m9:I

    .line 245
    .line 246
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 247
    .line 248
    .line 249
    move-result-object v6

    .line 250
    sget v3, Le/f;->A6:I

    .line 251
    .line 252
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 253
    .line 254
    .line 255
    move-result-object v7

    .line 256
    sget v3, Le/f;->X2:I

    .line 257
    .line 258
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 259
    .line 260
    .line 261
    move-result-object v8

    .line 262
    sget v3, Le/f;->z8:I

    .line 263
    .line 264
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 265
    .line 266
    .line 267
    move-result-object v9

    .line 268
    filled-new-array/range {v4 .. v9}, [Ljava/lang/Integer;

    .line 269
    .line 270
    .line 271
    move-result-object v3

    .line 272
    invoke-static {v3}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 273
    .line 274
    .line 275
    move-result-object v3

    .line 276
    invoke-static {v2, v3}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 277
    .line 278
    .line 279
    move-result-object v3

    .line 280
    invoke-static {v3}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 281
    .line 282
    .line 283
    move-result-object v18

    .line 284
    sget v3, Le/f;->k2:I

    .line 285
    .line 286
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 287
    .line 288
    .line 289
    move-result-object v3

    .line 290
    sget v4, Le/f;->l2:I

    .line 291
    .line 292
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 293
    .line 294
    .line 295
    move-result-object v4

    .line 296
    filled-new-array {v3, v4}, [Ljava/lang/Integer;

    .line 297
    .line 298
    .line 299
    move-result-object v3

    .line 300
    invoke-static {v3}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 301
    .line 302
    .line 303
    move-result-object v3

    .line 304
    invoke-static {v2, v3}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 305
    .line 306
    .line 307
    move-result-object v2

    .line 308
    invoke-static {v2}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 309
    .line 310
    .line 311
    move-result-object v19

    .line 312
    move-object/from16 v17, v1

    .line 313
    .line 314
    invoke-virtual/range {v14 .. v19}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;->a(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ljava/util/Map;Ljava/util/Map;)V

    .line 315
    .line 316
    .line 317
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$u;->b(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
