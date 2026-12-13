.class public final Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;
.super Lkotlin/jvm/internal/r;
.source "FiltersGroupFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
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
        "LI2/z$a;",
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
        "LI2/z$a;",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

.field public final synthetic i:Landroid/view/View;

.field public final synthetic j:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic k:Lcom/adguard/android/model/filter/FilterGroup;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/android/model/filter/FilterGroup;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->i:Landroid/view/View;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->k:Lcom/adguard/android/model/filter/FilterGroup;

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
    .locals 48
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/z$a;",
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
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 11
    .line 12
    invoke-static {v2}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->B(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)LN4/Q;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-virtual {v2}, LN4/Q;->a()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$a;

    .line 23
    .line 24
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 25
    .line 26
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->k:Lcom/adguard/android/model/filter/FilterGroup;

    .line 27
    .line 28
    invoke-direct {v2, v3, v4, v1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lcom/adguard/android/model/filter/FilterGroup;LC5/b;)V

    .line 29
    .line 30
    .line 31
    new-instance v3, LA2/a;

    .line 32
    .line 33
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->i:Landroid/view/View;

    .line 34
    .line 35
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    const-string v15, "getContext(...)"

    .line 40
    .line 41
    invoke-static {v4, v15}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    sget v5, Le/l;->h7:I

    .line 45
    .line 46
    const/4 v14, 0x0

    .line 47
    new-array v6, v14, [Ljava/lang/Object;

    .line 48
    .line 49
    const/16 v13, 0x3f

    .line 50
    .line 51
    const/16 v18, 0x0

    .line 52
    .line 53
    if-nez v5, :cond_1

    .line 54
    .line 55
    move-object/from16 v6, v18

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    invoke-static {v6, v14}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    invoke-virtual {v4, v5, v6}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-static {v4, v13}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    move-object v6, v4

    .line 71
    :goto_0
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->i:Landroid/view/View;

    .line 72
    .line 73
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    sget v5, Le/l;->c7:I

    .line 78
    .line 79
    invoke-virtual {v4, v5}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    new-instance v8, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$i;

    .line 84
    .line 85
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 86
    .line 87
    iget-object v5, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->k:Lcom/adguard/android/model/filter/FilterGroup;

    .line 88
    .line 89
    invoke-direct {v8, v4, v5}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$i;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lcom/adguard/android/model/filter/FilterGroup;)V

    .line 90
    .line 91
    .line 92
    new-instance v9, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$j;

    .line 93
    .line 94
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 95
    .line 96
    invoke-direct {v9, v4}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$j;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)V

    .line 97
    .line 98
    .line 99
    new-instance v10, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$k;

    .line 100
    .line 101
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->k:Lcom/adguard/android/model/filter/FilterGroup;

    .line 102
    .line 103
    invoke-direct {v10, v2, v1, v4}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$k;-><init>(Lt7/a;LC5/b;Lcom/adguard/android/model/filter/FilterGroup;)V

    .line 104
    .line 105
    .line 106
    const/16 v16, 0x2e0

    .line 107
    .line 108
    const/16 v17, 0x0

    .line 109
    .line 110
    const/4 v11, 0x0

    .line 111
    const/4 v12, 0x0

    .line 112
    const/4 v4, 0x0

    .line 113
    const/16 v19, 0x1

    .line 114
    .line 115
    const/16 v20, 0x0

    .line 116
    .line 117
    move-object v5, v3

    .line 118
    move v13, v4

    .line 119
    move v4, v14

    .line 120
    move/from16 v14, v19

    .line 121
    .line 122
    move-object v4, v15

    .line 123
    move/from16 v15, v20

    .line 124
    .line 125
    invoke-direct/range {v5 .. v17}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 126
    .line 127
    .line 128
    new-instance v5, LA2/a;

    .line 129
    .line 130
    iget-object v6, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->i:Landroid/view/View;

    .line 131
    .line 132
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    invoke-static {v6, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    sget v7, Le/l;->e7:I

    .line 140
    .line 141
    const/4 v8, 0x0

    .line 142
    new-array v9, v8, [Ljava/lang/Object;

    .line 143
    .line 144
    if-nez v7, :cond_2

    .line 145
    .line 146
    move-object/from16 v23, v18

    .line 147
    .line 148
    const/16 v7, 0x3f

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_2
    invoke-static {v9, v8}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v9

    .line 155
    invoke-virtual {v6, v7, v9}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v6

    .line 159
    const/16 v7, 0x3f

    .line 160
    .line 161
    invoke-static {v6, v7}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 162
    .line 163
    .line 164
    move-result-object v6

    .line 165
    move-object/from16 v23, v6

    .line 166
    .line 167
    :goto_1
    iget-object v6, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->i:Landroid/view/View;

    .line 168
    .line 169
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 170
    .line 171
    .line 172
    move-result-object v6

    .line 173
    sget v8, Le/l;->c7:I

    .line 174
    .line 175
    invoke-virtual {v6, v8}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 176
    .line 177
    .line 178
    move-result-object v24

    .line 179
    new-instance v6, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$l;

    .line 180
    .line 181
    iget-object v8, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 182
    .line 183
    iget-object v9, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->k:Lcom/adguard/android/model/filter/FilterGroup;

    .line 184
    .line 185
    invoke-direct {v6, v8, v9}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$l;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lcom/adguard/android/model/filter/FilterGroup;)V

    .line 186
    .line 187
    .line 188
    new-instance v8, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$m;

    .line 189
    .line 190
    iget-object v9, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 191
    .line 192
    invoke-direct {v8, v9}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$m;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)V

    .line 193
    .line 194
    .line 195
    new-instance v9, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$n;

    .line 196
    .line 197
    iget-object v10, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->k:Lcom/adguard/android/model/filter/FilterGroup;

    .line 198
    .line 199
    invoke-direct {v9, v2, v1, v10}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$n;-><init>(Lt7/a;LC5/b;Lcom/adguard/android/model/filter/FilterGroup;)V

    .line 200
    .line 201
    .line 202
    const/16 v33, 0x2e0

    .line 203
    .line 204
    const/16 v34, 0x0

    .line 205
    .line 206
    const/16 v28, 0x0

    .line 207
    .line 208
    const/16 v29, 0x0

    .line 209
    .line 210
    const/16 v30, 0x0

    .line 211
    .line 212
    const/16 v31, 0x1

    .line 213
    .line 214
    const/16 v32, 0x0

    .line 215
    .line 216
    move-object/from16 v22, v5

    .line 217
    .line 218
    move-object/from16 v25, v6

    .line 219
    .line 220
    move-object/from16 v26, v8

    .line 221
    .line 222
    move-object/from16 v27, v9

    .line 223
    .line 224
    invoke-direct/range {v22 .. v34}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 225
    .line 226
    .line 227
    new-instance v6, LA2/a;

    .line 228
    .line 229
    iget-object v8, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->i:Landroid/view/View;

    .line 230
    .line 231
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 232
    .line 233
    .line 234
    move-result-object v8

    .line 235
    invoke-static {v8, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    sget v9, Le/l;->f7:I

    .line 239
    .line 240
    const/4 v10, 0x0

    .line 241
    new-array v11, v10, [Ljava/lang/Object;

    .line 242
    .line 243
    if-nez v9, :cond_3

    .line 244
    .line 245
    move-object/from16 v36, v18

    .line 246
    .line 247
    goto :goto_2

    .line 248
    :cond_3
    invoke-static {v11, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object v11

    .line 252
    invoke-virtual {v8, v9, v11}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v8

    .line 256
    invoke-static {v8, v7}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 257
    .line 258
    .line 259
    move-result-object v8

    .line 260
    move-object/from16 v36, v8

    .line 261
    .line 262
    :goto_2
    iget-object v8, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->i:Landroid/view/View;

    .line 263
    .line 264
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 265
    .line 266
    .line 267
    move-result-object v8

    .line 268
    sget v9, Le/l;->c7:I

    .line 269
    .line 270
    invoke-virtual {v8, v9}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 271
    .line 272
    .line 273
    move-result-object v37

    .line 274
    new-instance v8, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$o;

    .line 275
    .line 276
    iget-object v9, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 277
    .line 278
    iget-object v10, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->k:Lcom/adguard/android/model/filter/FilterGroup;

    .line 279
    .line 280
    invoke-direct {v8, v9, v10}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$o;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lcom/adguard/android/model/filter/FilterGroup;)V

    .line 281
    .line 282
    .line 283
    new-instance v9, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$p;

    .line 284
    .line 285
    iget-object v10, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 286
    .line 287
    invoke-direct {v9, v10}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$p;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)V

    .line 288
    .line 289
    .line 290
    new-instance v10, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$q;

    .line 291
    .line 292
    iget-object v11, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->k:Lcom/adguard/android/model/filter/FilterGroup;

    .line 293
    .line 294
    invoke-direct {v10, v2, v1, v11}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$q;-><init>(Lt7/a;LC5/b;Lcom/adguard/android/model/filter/FilterGroup;)V

    .line 295
    .line 296
    .line 297
    const/16 v46, 0x2e0

    .line 298
    .line 299
    const/16 v47, 0x0

    .line 300
    .line 301
    const/16 v41, 0x0

    .line 302
    .line 303
    const/16 v42, 0x0

    .line 304
    .line 305
    const/16 v43, 0x0

    .line 306
    .line 307
    const/16 v44, 0x1

    .line 308
    .line 309
    const/16 v45, 0x0

    .line 310
    .line 311
    move-object/from16 v35, v6

    .line 312
    .line 313
    move-object/from16 v38, v8

    .line 314
    .line 315
    move-object/from16 v39, v9

    .line 316
    .line 317
    move-object/from16 v40, v10

    .line 318
    .line 319
    invoke-direct/range {v35 .. v47}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 320
    .line 321
    .line 322
    new-instance v8, LA2/a;

    .line 323
    .line 324
    iget-object v9, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->i:Landroid/view/View;

    .line 325
    .line 326
    invoke-virtual {v9}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 327
    .line 328
    .line 329
    move-result-object v9

    .line 330
    invoke-static {v9, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    sget v10, Le/l;->i7:I

    .line 334
    .line 335
    const/4 v11, 0x0

    .line 336
    new-array v12, v11, [Ljava/lang/Object;

    .line 337
    .line 338
    if-nez v10, :cond_4

    .line 339
    .line 340
    move-object/from16 v21, v18

    .line 341
    .line 342
    goto :goto_3

    .line 343
    :cond_4
    invoke-static {v12, v11}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    move-result-object v12

    .line 347
    invoke-virtual {v9, v10, v12}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v9

    .line 351
    invoke-static {v9, v7}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 352
    .line 353
    .line 354
    move-result-object v9

    .line 355
    move-object/from16 v21, v9

    .line 356
    .line 357
    :goto_3
    iget-object v9, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->i:Landroid/view/View;

    .line 358
    .line 359
    invoke-virtual {v9}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 360
    .line 361
    .line 362
    move-result-object v9

    .line 363
    sget v10, Le/l;->c7:I

    .line 364
    .line 365
    invoke-virtual {v9, v10}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 366
    .line 367
    .line 368
    move-result-object v22

    .line 369
    new-instance v9, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$b;

    .line 370
    .line 371
    iget-object v10, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 372
    .line 373
    iget-object v11, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->k:Lcom/adguard/android/model/filter/FilterGroup;

    .line 374
    .line 375
    invoke-direct {v9, v10, v11}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$b;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Lcom/adguard/android/model/filter/FilterGroup;)V

    .line 376
    .line 377
    .line 378
    new-instance v10, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$c;

    .line 379
    .line 380
    iget-object v11, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 381
    .line 382
    invoke-direct {v10, v11}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$c;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)V

    .line 383
    .line 384
    .line 385
    new-instance v11, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$d;

    .line 386
    .line 387
    iget-object v12, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->k:Lcom/adguard/android/model/filter/FilterGroup;

    .line 388
    .line 389
    invoke-direct {v11, v2, v1, v12}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$d;-><init>(Lt7/a;LC5/b;Lcom/adguard/android/model/filter/FilterGroup;)V

    .line 390
    .line 391
    .line 392
    const/16 v31, 0x2e0

    .line 393
    .line 394
    const/16 v32, 0x0

    .line 395
    .line 396
    const/16 v26, 0x0

    .line 397
    .line 398
    const/16 v27, 0x0

    .line 399
    .line 400
    const/16 v28, 0x0

    .line 401
    .line 402
    const/16 v29, 0x1

    .line 403
    .line 404
    const/16 v30, 0x0

    .line 405
    .line 406
    move-object/from16 v20, v8

    .line 407
    .line 408
    move-object/from16 v23, v9

    .line 409
    .line 410
    move-object/from16 v24, v10

    .line 411
    .line 412
    move-object/from16 v25, v11

    .line 413
    .line 414
    invoke-direct/range {v20 .. v32}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 415
    .line 416
    .line 417
    iget-object v9, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->i:Landroid/view/View;

    .line 418
    .line 419
    invoke-virtual {v9}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 420
    .line 421
    .line 422
    move-result-object v9

    .line 423
    invoke-static {v9, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    sget v4, Le/l;->g7:I

    .line 427
    .line 428
    const/4 v10, 0x0

    .line 429
    new-array v11, v10, [Ljava/lang/Object;

    .line 430
    .line 431
    if-nez v4, :cond_5

    .line 432
    .line 433
    :goto_4
    move-object/from16 v20, v18

    .line 434
    .line 435
    goto :goto_5

    .line 436
    :cond_5
    invoke-static {v11, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object v10

    .line 440
    invoke-virtual {v9, v4, v10}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v4

    .line 444
    invoke-static {v4, v7}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 445
    .line 446
    .line 447
    move-result-object v18

    .line 448
    goto :goto_4

    .line 449
    :goto_5
    iget-object v4, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->i:Landroid/view/View;

    .line 450
    .line 451
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 452
    .line 453
    .line 454
    move-result-object v4

    .line 455
    sget v7, Le/l;->d7:I

    .line 456
    .line 457
    invoke-virtual {v4, v7}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 458
    .line 459
    .line 460
    move-result-object v21

    .line 461
    new-instance v4, LA2/a;

    .line 462
    .line 463
    new-instance v7, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$e;

    .line 464
    .line 465
    iget-object v9, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 466
    .line 467
    invoke-direct {v7, v9}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$e;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)V

    .line 468
    .line 469
    .line 470
    new-instance v9, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$f;

    .line 471
    .line 472
    iget-object v10, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 473
    .line 474
    invoke-direct {v9, v10}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$f;-><init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)V

    .line 475
    .line 476
    .line 477
    new-instance v10, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$g;

    .line 478
    .line 479
    iget-object v11, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->k:Lcom/adguard/android/model/filter/FilterGroup;

    .line 480
    .line 481
    invoke-direct {v10, v2, v11}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$g;-><init>(Lt7/a;Lcom/adguard/android/model/filter/FilterGroup;)V

    .line 482
    .line 483
    .line 484
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$h;

    .line 485
    .line 486
    iget-object v11, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->k:Lcom/adguard/android/model/filter/FilterGroup;

    .line 487
    .line 488
    iget-object v12, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 489
    .line 490
    invoke-direct {v2, v11, v12}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i$h;-><init>(Lcom/adguard/android/model/filter/FilterGroup;Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)V

    .line 491
    .line 492
    .line 493
    const/16 v30, 0x2a0

    .line 494
    .line 495
    const/16 v31, 0x0

    .line 496
    .line 497
    const/16 v25, 0x0

    .line 498
    .line 499
    const/16 v27, 0x0

    .line 500
    .line 501
    const/16 v28, 0x1

    .line 502
    .line 503
    const/16 v29, 0x0

    .line 504
    .line 505
    move-object/from16 v19, v4

    .line 506
    .line 507
    move-object/from16 v22, v7

    .line 508
    .line 509
    move-object/from16 v23, v9

    .line 510
    .line 511
    move-object/from16 v24, v10

    .line 512
    .line 513
    move-object/from16 v26, v2

    .line 514
    .line 515
    invoke-direct/range {v19 .. v31}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 516
    .line 517
    .line 518
    filled-new-array {v3, v5, v6, v8, v4}, [LA2/a;

    .line 519
    .line 520
    .line 521
    move-result-object v2

    .line 522
    invoke-static {v2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 523
    .line 524
    .line 525
    move-result-object v2

    .line 526
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 527
    .line 528
    new-instance v4, LA2/b;

    .line 529
    .line 530
    iget-object v5, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->i:Landroid/view/View;

    .line 531
    .line 532
    invoke-direct {v4, v5, v2}, LA2/b;-><init>(Landroid/view/View;Ljava/util/List;)V

    .line 533
    .line 534
    .line 535
    invoke-static {v3, v4}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->J(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;LA2/b;)V

    .line 536
    .line 537
    .line 538
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->e:Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;

    .line 539
    .line 540
    iget-object v3, v0, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->j:Landroidx/recyclerview/widget/RecyclerView;

    .line 541
    .line 542
    const-string v4, "$recyclerView"

    .line 543
    .line 544
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 545
    .line 546
    .line 547
    invoke-static {v2, v3, v1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->K(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;

    .line 548
    .line 549
    .line 550
    move-result-object v1

    .line 551
    invoke-static {v2, v1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;->I(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;LN4/Q;)V

    .line 552
    .line 553
    .line 554
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC5/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment$i;->a(LC5/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
