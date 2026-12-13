.class public final Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;
.super Lkotlin/jvm/internal/r;
.source "FilterDetailsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "LI2/x$a;",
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
        "LI2/x$a;",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

.field public final synthetic i:Landroid/view/View;

.field public final synthetic j:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

.field public final synthetic l:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->i:Landroid/view/View;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->l:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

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


# virtual methods
.method public final a(LC5/b;)V
    .locals 49
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/x$a;",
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
    const-string v2, "it"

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
    check-cast v2, LI2/x$a;

    .line 15
    .line 16
    const/4 v3, 0x3

    .line 17
    const/4 v4, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    if-eqz v2, :cond_8

    .line 20
    .line 21
    invoke-virtual {v2}, LI2/x$a;->f()Lp1/d;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    if-nez v2, :cond_0

    .line 26
    .line 27
    goto/16 :goto_5

    .line 28
    .line 29
    :cond_0
    invoke-virtual {v2}, Lp1/d;->a()Lp1/a;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    invoke-virtual {v6}, Lp1/a;->c()Lcom/adguard/android/model/filter/FilterGroup;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    if-nez v6, :cond_1

    .line 38
    .line 39
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 40
    .line 41
    invoke-static {v1, v5, v4, v3, v4}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->b(Landroidx/fragment/app/Fragment;ZLt7/a;ILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$b;

    .line 46
    .line 47
    iget-object v7, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 48
    .line 49
    invoke-direct {v3, v7, v6, v1}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$b;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;Lcom/adguard/android/model/filter/FilterGroup;LC5/b;)V

    .line 50
    .line 51
    .line 52
    new-instance v7, LA2/a;

    .line 53
    .line 54
    iget-object v8, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->i:Landroid/view/View;

    .line 55
    .line 56
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 57
    .line 58
    .line 59
    move-result-object v8

    .line 60
    const-string v15, "getContext(...)"

    .line 61
    .line 62
    invoke-static {v8, v15}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    sget v9, Le/l;->U6:I

    .line 66
    .line 67
    new-array v10, v5, [Ljava/lang/Object;

    .line 68
    .line 69
    const/16 v14, 0x3f

    .line 70
    .line 71
    if-nez v9, :cond_2

    .line 72
    .line 73
    move-object v9, v4

    .line 74
    goto :goto_0

    .line 75
    :cond_2
    invoke-static {v10, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v10

    .line 79
    invoke-virtual {v8, v9, v10}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v8

    .line 83
    invoke-static {v8, v14}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 84
    .line 85
    .line 86
    move-result-object v8

    .line 87
    move-object v9, v8

    .line 88
    :goto_0
    iget-object v8, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 89
    .line 90
    sget v17, Le/l;->P6:I

    .line 91
    .line 92
    new-array v10, v5, [Ljava/lang/Object;

    .line 93
    .line 94
    const/16 v20, 0x4

    .line 95
    .line 96
    const/16 v21, 0x0

    .line 97
    .line 98
    const/16 v19, 0x0

    .line 99
    .line 100
    move-object/from16 v16, v8

    .line 101
    .line 102
    move-object/from16 v18, v10

    .line 103
    .line 104
    invoke-static/range {v16 .. v21}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v10

    .line 108
    new-instance v11, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$i;

    .line 109
    .line 110
    iget-object v8, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 111
    .line 112
    invoke-direct {v11, v8, v2}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$i;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;Lp1/d;)V

    .line 113
    .line 114
    .line 115
    new-instance v12, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$j;

    .line 116
    .line 117
    iget-object v8, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 118
    .line 119
    invoke-direct {v12, v8}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$j;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;)V

    .line 120
    .line 121
    .line 122
    new-instance v13, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$k;

    .line 123
    .line 124
    invoke-direct {v13, v3, v1, v6}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$k;-><init>(Lt7/a;LC5/b;Lcom/adguard/android/model/filter/FilterGroup;)V

    .line 125
    .line 126
    .line 127
    const/16 v19, 0x3e0

    .line 128
    .line 129
    const/16 v20, 0x0

    .line 130
    .line 131
    const/16 v16, 0x0

    .line 132
    .line 133
    const/16 v17, 0x0

    .line 134
    .line 135
    const/16 v18, 0x0

    .line 136
    .line 137
    const/16 v21, 0x0

    .line 138
    .line 139
    const/16 v22, 0x0

    .line 140
    .line 141
    move-object v8, v7

    .line 142
    move v4, v14

    .line 143
    move-object/from16 v14, v16

    .line 144
    .line 145
    move-object v4, v15

    .line 146
    move-object/from16 v15, v17

    .line 147
    .line 148
    move/from16 v16, v18

    .line 149
    .line 150
    move/from16 v17, v21

    .line 151
    .line 152
    move/from16 v18, v22

    .line 153
    .line 154
    invoke-direct/range {v8 .. v20}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 155
    .line 156
    .line 157
    new-instance v8, LA2/a;

    .line 158
    .line 159
    iget-object v9, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->i:Landroid/view/View;

    .line 160
    .line 161
    invoke-virtual {v9}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 162
    .line 163
    .line 164
    move-result-object v9

    .line 165
    invoke-static {v9, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    sget v10, Le/l;->R6:I

    .line 169
    .line 170
    new-array v11, v5, [Ljava/lang/Object;

    .line 171
    .line 172
    if-nez v10, :cond_3

    .line 173
    .line 174
    const/16 v24, 0x0

    .line 175
    .line 176
    goto :goto_1

    .line 177
    :cond_3
    invoke-static {v11, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v11

    .line 181
    invoke-virtual {v9, v10, v11}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v9

    .line 185
    const/16 v10, 0x3f

    .line 186
    .line 187
    invoke-static {v9, v10}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 188
    .line 189
    .line 190
    move-result-object v9

    .line 191
    move-object/from16 v24, v9

    .line 192
    .line 193
    :goto_1
    iget-object v9, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 194
    .line 195
    sget v10, Le/l;->P6:I

    .line 196
    .line 197
    new-array v11, v5, [Ljava/lang/Object;

    .line 198
    .line 199
    const/4 v13, 0x4

    .line 200
    const/4 v14, 0x0

    .line 201
    const/4 v12, 0x0

    .line 202
    invoke-static/range {v9 .. v14}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v25

    .line 206
    new-instance v9, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$l;

    .line 207
    .line 208
    iget-object v10, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 209
    .line 210
    invoke-direct {v9, v10, v2}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$l;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;Lp1/d;)V

    .line 211
    .line 212
    .line 213
    new-instance v10, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$m;

    .line 214
    .line 215
    iget-object v11, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 216
    .line 217
    invoke-direct {v10, v11}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$m;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;)V

    .line 218
    .line 219
    .line 220
    new-instance v11, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$n;

    .line 221
    .line 222
    invoke-direct {v11, v3, v1, v6}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$n;-><init>(Lt7/a;LC5/b;Lcom/adguard/android/model/filter/FilterGroup;)V

    .line 223
    .line 224
    .line 225
    const/16 v34, 0x3e0

    .line 226
    .line 227
    const/16 v35, 0x0

    .line 228
    .line 229
    const/16 v29, 0x0

    .line 230
    .line 231
    const/16 v30, 0x0

    .line 232
    .line 233
    const/16 v31, 0x0

    .line 234
    .line 235
    const/16 v32, 0x0

    .line 236
    .line 237
    const/16 v33, 0x0

    .line 238
    .line 239
    move-object/from16 v23, v8

    .line 240
    .line 241
    move-object/from16 v26, v9

    .line 242
    .line 243
    move-object/from16 v27, v10

    .line 244
    .line 245
    move-object/from16 v28, v11

    .line 246
    .line 247
    invoke-direct/range {v23 .. v35}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 248
    .line 249
    .line 250
    new-instance v9, LA2/a;

    .line 251
    .line 252
    iget-object v10, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->i:Landroid/view/View;

    .line 253
    .line 254
    invoke-virtual {v10}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 255
    .line 256
    .line 257
    move-result-object v10

    .line 258
    invoke-static {v10, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    sget v11, Le/l;->S6:I

    .line 262
    .line 263
    new-array v12, v5, [Ljava/lang/Object;

    .line 264
    .line 265
    if-nez v11, :cond_4

    .line 266
    .line 267
    const/16 v37, 0x0

    .line 268
    .line 269
    goto :goto_2

    .line 270
    :cond_4
    invoke-static {v12, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v12

    .line 274
    invoke-virtual {v10, v11, v12}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v10

    .line 278
    const/16 v11, 0x3f

    .line 279
    .line 280
    invoke-static {v10, v11}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 281
    .line 282
    .line 283
    move-result-object v10

    .line 284
    move-object/from16 v37, v10

    .line 285
    .line 286
    :goto_2
    iget-object v10, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 287
    .line 288
    sget v11, Le/l;->P6:I

    .line 289
    .line 290
    new-array v12, v5, [Ljava/lang/Object;

    .line 291
    .line 292
    const/4 v14, 0x4

    .line 293
    const/4 v15, 0x0

    .line 294
    const/4 v13, 0x0

    .line 295
    invoke-static/range {v10 .. v15}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v38

    .line 299
    new-instance v10, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$o;

    .line 300
    .line 301
    iget-object v11, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 302
    .line 303
    invoke-direct {v10, v11, v2}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$o;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;Lp1/d;)V

    .line 304
    .line 305
    .line 306
    new-instance v11, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$p;

    .line 307
    .line 308
    iget-object v12, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 309
    .line 310
    invoke-direct {v11, v12}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$p;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;)V

    .line 311
    .line 312
    .line 313
    new-instance v12, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$q;

    .line 314
    .line 315
    invoke-direct {v12, v3, v1, v6}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$q;-><init>(Lt7/a;LC5/b;Lcom/adguard/android/model/filter/FilterGroup;)V

    .line 316
    .line 317
    .line 318
    const/16 v47, 0x3e0

    .line 319
    .line 320
    const/16 v48, 0x0

    .line 321
    .line 322
    const/16 v42, 0x0

    .line 323
    .line 324
    const/16 v43, 0x0

    .line 325
    .line 326
    const/16 v44, 0x0

    .line 327
    .line 328
    const/16 v45, 0x0

    .line 329
    .line 330
    const/16 v46, 0x0

    .line 331
    .line 332
    move-object/from16 v36, v9

    .line 333
    .line 334
    move-object/from16 v39, v10

    .line 335
    .line 336
    move-object/from16 v40, v11

    .line 337
    .line 338
    move-object/from16 v41, v12

    .line 339
    .line 340
    invoke-direct/range {v36 .. v48}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 341
    .line 342
    .line 343
    new-instance v10, LA2/a;

    .line 344
    .line 345
    iget-object v11, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->i:Landroid/view/View;

    .line 346
    .line 347
    invoke-virtual {v11}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 348
    .line 349
    .line 350
    move-result-object v11

    .line 351
    invoke-static {v11, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 352
    .line 353
    .line 354
    sget v12, Le/l;->V6:I

    .line 355
    .line 356
    new-array v13, v5, [Ljava/lang/Object;

    .line 357
    .line 358
    if-nez v12, :cond_5

    .line 359
    .line 360
    const/16 v24, 0x0

    .line 361
    .line 362
    goto :goto_3

    .line 363
    :cond_5
    invoke-static {v13, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object v13

    .line 367
    invoke-virtual {v11, v12, v13}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object v11

    .line 371
    const/16 v12, 0x3f

    .line 372
    .line 373
    invoke-static {v11, v12}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 374
    .line 375
    .line 376
    move-result-object v11

    .line 377
    move-object/from16 v24, v11

    .line 378
    .line 379
    :goto_3
    iget-object v11, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 380
    .line 381
    sget v12, Le/l;->P6:I

    .line 382
    .line 383
    new-array v13, v5, [Ljava/lang/Object;

    .line 384
    .line 385
    const/4 v15, 0x4

    .line 386
    const/16 v16, 0x0

    .line 387
    .line 388
    const/4 v14, 0x0

    .line 389
    invoke-static/range {v11 .. v16}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object v25

    .line 393
    new-instance v11, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$c;

    .line 394
    .line 395
    iget-object v12, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 396
    .line 397
    invoke-direct {v11, v12, v2}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$c;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;Lp1/d;)V

    .line 398
    .line 399
    .line 400
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$d;

    .line 401
    .line 402
    iget-object v12, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 403
    .line 404
    invoke-direct {v2, v12}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$d;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;)V

    .line 405
    .line 406
    .line 407
    new-instance v12, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$e;

    .line 408
    .line 409
    invoke-direct {v12, v3, v1, v6}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$e;-><init>(Lt7/a;LC5/b;Lcom/adguard/android/model/filter/FilterGroup;)V

    .line 410
    .line 411
    .line 412
    const/16 v34, 0x3e0

    .line 413
    .line 414
    const/16 v35, 0x0

    .line 415
    .line 416
    const/16 v29, 0x0

    .line 417
    .line 418
    const/16 v30, 0x0

    .line 419
    .line 420
    const/16 v31, 0x0

    .line 421
    .line 422
    const/16 v32, 0x0

    .line 423
    .line 424
    const/16 v33, 0x0

    .line 425
    .line 426
    move-object/from16 v23, v10

    .line 427
    .line 428
    move-object/from16 v26, v11

    .line 429
    .line 430
    move-object/from16 v27, v2

    .line 431
    .line 432
    move-object/from16 v28, v12

    .line 433
    .line 434
    invoke-direct/range {v23 .. v35}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 435
    .line 436
    .line 437
    new-instance v2, LA2/a;

    .line 438
    .line 439
    iget-object v11, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->i:Landroid/view/View;

    .line 440
    .line 441
    invoke-virtual {v11}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 442
    .line 443
    .line 444
    move-result-object v11

    .line 445
    invoke-static {v11, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 446
    .line 447
    .line 448
    sget v4, Le/l;->T6:I

    .line 449
    .line 450
    new-array v12, v5, [Ljava/lang/Object;

    .line 451
    .line 452
    if-nez v4, :cond_6

    .line 453
    .line 454
    const/16 v37, 0x0

    .line 455
    .line 456
    goto :goto_4

    .line 457
    :cond_6
    invoke-static {v12, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 458
    .line 459
    .line 460
    move-result-object v12

    .line 461
    invoke-virtual {v11, v4, v12}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 462
    .line 463
    .line 464
    move-result-object v4

    .line 465
    const/16 v11, 0x3f

    .line 466
    .line 467
    invoke-static {v4, v11}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 468
    .line 469
    .line 470
    move-result-object v4

    .line 471
    move-object/from16 v37, v4

    .line 472
    .line 473
    :goto_4
    iget-object v11, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 474
    .line 475
    sget v12, Le/l;->Q6:I

    .line 476
    .line 477
    new-array v13, v5, [Ljava/lang/Object;

    .line 478
    .line 479
    const/4 v15, 0x4

    .line 480
    const/16 v16, 0x0

    .line 481
    .line 482
    const/4 v14, 0x0

    .line 483
    invoke-static/range {v11 .. v16}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 484
    .line 485
    .line 486
    move-result-object v38

    .line 487
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$f;

    .line 488
    .line 489
    iget-object v11, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 490
    .line 491
    invoke-direct {v4, v11}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$f;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;)V

    .line 492
    .line 493
    .line 494
    new-instance v11, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$g;

    .line 495
    .line 496
    iget-object v12, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 497
    .line 498
    invoke-direct {v11, v12}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$g;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;)V

    .line 499
    .line 500
    .line 501
    new-instance v12, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$h;

    .line 502
    .line 503
    invoke-direct {v12, v3, v6}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$h;-><init>(Lt7/a;Lcom/adguard/android/model/filter/FilterGroup;)V

    .line 504
    .line 505
    .line 506
    const/16 v47, 0x3e0

    .line 507
    .line 508
    const/16 v48, 0x0

    .line 509
    .line 510
    const/16 v42, 0x0

    .line 511
    .line 512
    const/16 v43, 0x0

    .line 513
    .line 514
    const/16 v44, 0x0

    .line 515
    .line 516
    const/16 v45, 0x0

    .line 517
    .line 518
    const/16 v46, 0x0

    .line 519
    .line 520
    move-object/from16 v36, v2

    .line 521
    .line 522
    move-object/from16 v39, v4

    .line 523
    .line 524
    move-object/from16 v40, v11

    .line 525
    .line 526
    move-object/from16 v41, v12

    .line 527
    .line 528
    invoke-direct/range {v36 .. v48}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 529
    .line 530
    .line 531
    filled-new-array {v7, v8, v9, v10, v2}, [LA2/a;

    .line 532
    .line 533
    .line 534
    move-result-object v2

    .line 535
    invoke-static {v2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 536
    .line 537
    .line 538
    move-result-object v2

    .line 539
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 540
    .line 541
    new-instance v4, LA2/b;

    .line 542
    .line 543
    iget-object v6, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->i:Landroid/view/View;

    .line 544
    .line 545
    invoke-direct {v4, v6, v2}, LA2/b;-><init>(Landroid/view/View;Ljava/util/List;)V

    .line 546
    .line 547
    .line 548
    invoke-static {v3, v4}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;->M(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;LA2/b;)V

    .line 549
    .line 550
    .line 551
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 552
    .line 553
    invoke-static {v2}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;->I(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;)LN4/Q;

    .line 554
    .line 555
    .line 556
    move-result-object v2

    .line 557
    if-eqz v2, :cond_7

    .line 558
    .line 559
    invoke-virtual {v2}, LN4/Q;->a()V

    .line 560
    .line 561
    .line 562
    return-void

    .line 563
    :cond_7
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 564
    .line 565
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 566
    .line 567
    const-string v4, "$recycler"

    .line 568
    .line 569
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 570
    .line 571
    .line 572
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 573
    .line 574
    const-string v6, "$collapsingView"

    .line 575
    .line 576
    invoke-static {v4, v6}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 577
    .line 578
    .line 579
    invoke-static {v2, v3, v4, v1}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;->O(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;LC5/b;)LN4/Q;

    .line 580
    .line 581
    .line 582
    move-result-object v1

    .line 583
    invoke-static {v2, v1}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;->L(Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;LN4/Q;)V

    .line 584
    .line 585
    .line 586
    sget-object v1, Lh5/a;->a:Lh5/a;

    .line 587
    .line 588
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->l:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 589
    .line 590
    const-string v3, "$progress"

    .line 591
    .line 592
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 593
    .line 594
    .line 595
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 596
    .line 597
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->k:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 598
    .line 599
    const/4 v6, 0x2

    .line 600
    new-array v6, v6, [Landroid/view/View;

    .line 601
    .line 602
    aput-object v3, v6, v5

    .line 603
    .line 604
    const/4 v3, 0x1

    .line 605
    aput-object v4, v6, v3

    .line 606
    .line 607
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$a;

    .line 608
    .line 609
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->l:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 610
    .line 611
    invoke-direct {v3, v4}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j$a;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V

    .line 612
    .line 613
    .line 614
    invoke-virtual {v1, v2, v6, v3}, Lh5/a;->n(Landroid/view/View;[Landroid/view/View;Lt7/a;)Landroid/animation/Animator;

    .line 615
    .line 616
    .line 617
    return-void

    .line 618
    :cond_8
    :goto_5
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 619
    .line 620
    const/4 v2, 0x0

    .line 621
    invoke-static {v1, v5, v2, v3, v2}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->b(Landroidx/fragment/app/Fragment;ZLt7/a;ILjava/lang/Object;)V

    .line 622
    .line 623
    .line 624
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$j;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
