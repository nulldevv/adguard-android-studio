.class public final Lcom/adguard/android/ui/view/ConstructTTTS$a;
.super Lkotlin/jvm/internal/r;
.source "ConstructTTTS.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/view/ConstructTTTS;->p(Landroid/util/AttributeSet;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroid/content/res/TypedArray;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroid/content/res/TypedArray;",
        "Le7/E;",
        "a",
        "(Landroid/content/res/TypedArray;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/view/ConstructTTTS;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/view/ConstructTTTS;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/view/ConstructTTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTTS;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/res/TypedArray;)V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    const-string v1, "$this$useStyledAttributes"

    .line 6
    .line 7
    invoke-static {v8, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v15, Lcom/adguard/android/ui/view/ConstructTTTS$a$h;

    .line 11
    .line 12
    iget-object v1, v0, Lcom/adguard/android/ui/view/ConstructTTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTTS;

    .line 13
    .line 14
    invoke-direct {v15, v1}, Lcom/adguard/android/ui/view/ConstructTTTS$a$h;-><init>(Lcom/adguard/android/ui/view/ConstructTTTS;)V

    .line 15
    .line 16
    .line 17
    iget-object v14, v0, Lcom/adguard/android/ui/view/ConstructTTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTTS;

    .line 18
    .line 19
    sget v1, Le/n;->R1:I

    .line 20
    .line 21
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v17

    .line 25
    sget v1, Le/n;->P1:I

    .line 26
    .line 27
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 28
    .line 29
    .line 30
    move-result-object v10

    .line 31
    sget v2, Le/n;->Q1:I

    .line 32
    .line 33
    iget-object v1, v0, Lcom/adguard/android/ui/view/ConstructTTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTTS;

    .line 34
    .line 35
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    const-string v13, "getContext(...)"

    .line 40
    .line 41
    invoke-static {v3, v13}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    sget v4, Le/b;->q:I

    .line 45
    .line 46
    const/16 v6, 0x8

    .line 47
    .line 48
    const/4 v7, 0x0

    .line 49
    const/4 v5, 0x0

    .line 50
    move-object/from16 v1, p1

    .line 51
    .line 52
    invoke-static/range {v1 .. v7}, Lcom/adguard/mobile/multikit/common/ui/extension/o;->c(Landroid/content/res/TypedArray;ILandroid/content/Context;IIILjava/lang/Object;)F

    .line 53
    .line 54
    .line 55
    move-result v12

    .line 56
    sget v1, Le/n;->O1:I

    .line 57
    .line 58
    const/4 v11, 0x0

    .line 59
    invoke-virtual {v8, v1, v11}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 60
    .line 61
    .line 62
    move-result v16

    .line 63
    sget v1, Le/n;->N1:I

    .line 64
    .line 65
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v18

    .line 69
    sget v1, Le/n;->K1:I

    .line 70
    .line 71
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 72
    .line 73
    .line 74
    move-result-object v19

    .line 75
    sget v2, Le/n;->M1:I

    .line 76
    .line 77
    iget-object v1, v0, Lcom/adguard/android/ui/view/ConstructTTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTTS;

    .line 78
    .line 79
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    invoke-static {v3, v13}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    sget v4, Le/b;->v:I

    .line 87
    .line 88
    move-object/from16 v1, p1

    .line 89
    .line 90
    invoke-static/range {v1 .. v7}, Lcom/adguard/mobile/multikit/common/ui/extension/o;->c(Landroid/content/res/TypedArray;ILandroid/content/Context;IIILjava/lang/Object;)F

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    sget v2, Le/n;->L1:I

    .line 95
    .line 96
    invoke-virtual {v8, v2, v11}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    sget v3, Le/n;->J1:I

    .line 101
    .line 102
    invoke-virtual {v8, v3, v11}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    sget v4, Le/n;->T1:I

    .line 107
    .line 108
    invoke-virtual {v8, v4}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    sget v5, Le/n;->S1:I

    .line 113
    .line 114
    invoke-virtual {v8, v5}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 115
    .line 116
    .line 117
    move-result-object v20

    .line 118
    new-instance v5, Lcom/adguard/android/ui/view/ConstructTTTS$a$a;

    .line 119
    .line 120
    iget-object v6, v0, Lcom/adguard/android/ui/view/ConstructTTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTTS;

    .line 121
    .line 122
    invoke-direct {v5, v6}, Lcom/adguard/android/ui/view/ConstructTTTS$a$a;-><init>(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    new-instance v6, LH2/i;

    .line 126
    .line 127
    move-object v9, v6

    .line 128
    move v7, v11

    .line 129
    move-object/from16 v11, v19

    .line 130
    .line 131
    move-object v7, v13

    .line 132
    move v13, v1

    .line 133
    move-object v1, v14

    .line 134
    move v14, v2

    .line 135
    move-object/from16 v23, v15

    .line 136
    .line 137
    move/from16 v15, v16

    .line 138
    .line 139
    move/from16 v16, v3

    .line 140
    .line 141
    move-object/from16 v19, v4

    .line 142
    .line 143
    move-object/from16 v21, v5

    .line 144
    .line 145
    move-object/from16 v22, v23

    .line 146
    .line 147
    invoke-direct/range {v9 .. v22}, LH2/i;-><init>(Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;FFIZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;Lkotlin/jvm/functions/Function1;Lt7/a;)V

    .line 148
    .line 149
    .line 150
    invoke-static {v1, v6}, Lcom/adguard/android/ui/view/ConstructTTTS;->y(Lcom/adguard/android/ui/view/ConstructTTTS;LH2/i;)V

    .line 151
    .line 152
    .line 153
    iget-object v15, v0, Lcom/adguard/android/ui/view/ConstructTTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTTS;

    .line 154
    .line 155
    sget v1, Le/n;->x1:I

    .line 156
    .line 157
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v17

    .line 161
    sget v1, Le/n;->v1:I

    .line 162
    .line 163
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 164
    .line 165
    .line 166
    move-result-object v10

    .line 167
    sget v2, Le/n;->w1:I

    .line 168
    .line 169
    iget-object v1, v0, Lcom/adguard/android/ui/view/ConstructTTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTTS;

    .line 170
    .line 171
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    invoke-static {v3, v7}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    sget v4, Le/b;->q:I

    .line 179
    .line 180
    const/16 v6, 0x8

    .line 181
    .line 182
    const/4 v9, 0x0

    .line 183
    const/4 v5, 0x0

    .line 184
    move-object/from16 v1, p1

    .line 185
    .line 186
    move-object v14, v7

    .line 187
    const/4 v13, 0x0

    .line 188
    move-object v7, v9

    .line 189
    invoke-static/range {v1 .. v7}, Lcom/adguard/mobile/multikit/common/ui/extension/o;->c(Landroid/content/res/TypedArray;ILandroid/content/Context;IIILjava/lang/Object;)F

    .line 190
    .line 191
    .line 192
    move-result v12

    .line 193
    sget v1, Le/n;->u1:I

    .line 194
    .line 195
    invoke-virtual {v8, v1, v13}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 196
    .line 197
    .line 198
    move-result v16

    .line 199
    sget v1, Le/n;->t1:I

    .line 200
    .line 201
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v18

    .line 205
    sget v1, Le/n;->q1:I

    .line 206
    .line 207
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 208
    .line 209
    .line 210
    move-result-object v11

    .line 211
    sget v2, Le/n;->s1:I

    .line 212
    .line 213
    iget-object v1, v0, Lcom/adguard/android/ui/view/ConstructTTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTTS;

    .line 214
    .line 215
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    invoke-static {v3, v14}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    sget v4, Le/b;->v:I

    .line 223
    .line 224
    const/4 v7, 0x0

    .line 225
    move-object/from16 v1, p1

    .line 226
    .line 227
    invoke-static/range {v1 .. v7}, Lcom/adguard/mobile/multikit/common/ui/extension/o;->c(Landroid/content/res/TypedArray;ILandroid/content/Context;IIILjava/lang/Object;)F

    .line 228
    .line 229
    .line 230
    move-result v1

    .line 231
    sget v2, Le/n;->p1:I

    .line 232
    .line 233
    invoke-virtual {v8, v2, v13}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 234
    .line 235
    .line 236
    move-result v2

    .line 237
    sget v3, Le/n;->r1:I

    .line 238
    .line 239
    invoke-virtual {v8, v3, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 240
    .line 241
    .line 242
    move-result v3

    .line 243
    sget v4, Le/n;->z1:I

    .line 244
    .line 245
    invoke-virtual {v8, v4}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 246
    .line 247
    .line 248
    move-result-object v19

    .line 249
    sget v4, Le/n;->y1:I

    .line 250
    .line 251
    invoke-virtual {v8, v4}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 252
    .line 253
    .line 254
    move-result-object v20

    .line 255
    new-instance v4, Lcom/adguard/android/ui/view/ConstructTTTS$a$b;

    .line 256
    .line 257
    iget-object v5, v0, Lcom/adguard/android/ui/view/ConstructTTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTTS;

    .line 258
    .line 259
    invoke-direct {v4, v5}, Lcom/adguard/android/ui/view/ConstructTTTS$a$b;-><init>(Ljava/lang/Object;)V

    .line 260
    .line 261
    .line 262
    new-instance v5, LH2/b;

    .line 263
    .line 264
    move-object v9, v5

    .line 265
    move v7, v13

    .line 266
    move v13, v1

    .line 267
    move-object v6, v14

    .line 268
    move v14, v3

    .line 269
    move-object v1, v15

    .line 270
    move/from16 v15, v16

    .line 271
    .line 272
    move/from16 v16, v2

    .line 273
    .line 274
    move-object/from16 v21, v4

    .line 275
    .line 276
    invoke-direct/range {v9 .. v22}, LH2/b;-><init>(Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;FFIZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;Lkotlin/jvm/functions/Function1;Lt7/a;)V

    .line 277
    .line 278
    .line 279
    invoke-static {v1, v5}, Lcom/adguard/android/ui/view/ConstructTTTS;->w(Lcom/adguard/android/ui/view/ConstructTTTS;LH2/b;)V

    .line 280
    .line 281
    .line 282
    iget-object v15, v0, Lcom/adguard/android/ui/view/ConstructTTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTTS;

    .line 283
    .line 284
    sget v1, Le/n;->m1:I

    .line 285
    .line 286
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v17

    .line 290
    sget v1, Le/n;->k1:I

    .line 291
    .line 292
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 293
    .line 294
    .line 295
    move-result-object v10

    .line 296
    sget v2, Le/n;->l1:I

    .line 297
    .line 298
    iget-object v1, v0, Lcom/adguard/android/ui/view/ConstructTTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTTS;

    .line 299
    .line 300
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 301
    .line 302
    .line 303
    move-result-object v3

    .line 304
    invoke-static {v3, v6}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    sget v4, Le/b;->q:I

    .line 308
    .line 309
    const/16 v9, 0x8

    .line 310
    .line 311
    const/4 v11, 0x0

    .line 312
    const/4 v5, 0x0

    .line 313
    move-object/from16 v1, p1

    .line 314
    .line 315
    move-object v14, v6

    .line 316
    move v6, v9

    .line 317
    move v13, v7

    .line 318
    move-object v7, v11

    .line 319
    invoke-static/range {v1 .. v7}, Lcom/adguard/mobile/multikit/common/ui/extension/o;->c(Landroid/content/res/TypedArray;ILandroid/content/Context;IIILjava/lang/Object;)F

    .line 320
    .line 321
    .line 322
    move-result v12

    .line 323
    sget v1, Le/n;->j1:I

    .line 324
    .line 325
    invoke-virtual {v8, v1, v13}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 326
    .line 327
    .line 328
    move-result v16

    .line 329
    sget v1, Le/n;->i1:I

    .line 330
    .line 331
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v18

    .line 335
    sget v1, Le/n;->f1:I

    .line 336
    .line 337
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 338
    .line 339
    .line 340
    move-result-object v11

    .line 341
    sget v2, Le/n;->h1:I

    .line 342
    .line 343
    iget-object v1, v0, Lcom/adguard/android/ui/view/ConstructTTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTTS;

    .line 344
    .line 345
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 346
    .line 347
    .line 348
    move-result-object v3

    .line 349
    invoke-static {v3, v14}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    sget v4, Le/b;->v:I

    .line 353
    .line 354
    const/16 v6, 0x8

    .line 355
    .line 356
    const/4 v7, 0x0

    .line 357
    move-object/from16 v1, p1

    .line 358
    .line 359
    invoke-static/range {v1 .. v7}, Lcom/adguard/mobile/multikit/common/ui/extension/o;->c(Landroid/content/res/TypedArray;ILandroid/content/Context;IIILjava/lang/Object;)F

    .line 360
    .line 361
    .line 362
    move-result v1

    .line 363
    sget v2, Le/n;->e1:I

    .line 364
    .line 365
    invoke-virtual {v8, v2, v13}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 366
    .line 367
    .line 368
    move-result v2

    .line 369
    sget v3, Le/n;->g1:I

    .line 370
    .line 371
    invoke-virtual {v8, v3, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 372
    .line 373
    .line 374
    move-result v3

    .line 375
    sget v4, Le/n;->o1:I

    .line 376
    .line 377
    invoke-virtual {v8, v4}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 378
    .line 379
    .line 380
    move-result-object v19

    .line 381
    sget v4, Le/n;->n1:I

    .line 382
    .line 383
    invoke-virtual {v8, v4}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 384
    .line 385
    .line 386
    move-result-object v20

    .line 387
    new-instance v4, Lcom/adguard/android/ui/view/ConstructTTTS$a$c;

    .line 388
    .line 389
    iget-object v5, v0, Lcom/adguard/android/ui/view/ConstructTTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTTS;

    .line 390
    .line 391
    invoke-direct {v4, v5}, Lcom/adguard/android/ui/view/ConstructTTTS$a$c;-><init>(Ljava/lang/Object;)V

    .line 392
    .line 393
    .line 394
    new-instance v5, LH2/a;

    .line 395
    .line 396
    move-object v9, v5

    .line 397
    move v6, v13

    .line 398
    move v13, v1

    .line 399
    move-object v1, v14

    .line 400
    move v14, v3

    .line 401
    move-object v3, v15

    .line 402
    move/from16 v15, v16

    .line 403
    .line 404
    move/from16 v16, v2

    .line 405
    .line 406
    move-object/from16 v21, v4

    .line 407
    .line 408
    invoke-direct/range {v9 .. v22}, LH2/a;-><init>(Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;FFIZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;Lkotlin/jvm/functions/Function1;Lt7/a;)V

    .line 409
    .line 410
    .line 411
    invoke-static {v3, v5}, Lcom/adguard/android/ui/view/ConstructTTTS;->v(Lcom/adguard/android/ui/view/ConstructTTTS;LH2/a;)V

    .line 412
    .line 413
    .line 414
    iget-object v2, v0, Lcom/adguard/android/ui/view/ConstructTTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTTS;

    .line 415
    .line 416
    new-instance v3, LH2/g;

    .line 417
    .line 418
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 419
    .line 420
    .line 421
    move-result-object v4

    .line 422
    invoke-static {v4, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 423
    .line 424
    .line 425
    sget v5, Le/b;->f:I

    .line 426
    .line 427
    invoke-static {v4, v5}, Ly3/l;->c(Landroid/content/Context;I)Landroid/content/Context;

    .line 428
    .line 429
    .line 430
    move-result-object v4

    .line 431
    iget-object v5, v0, Lcom/adguard/android/ui/view/ConstructTTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTTS;

    .line 432
    .line 433
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 434
    .line 435
    .line 436
    move-result-object v5

    .line 437
    invoke-static {v5, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 438
    .line 439
    .line 440
    sget v1, Le/b;->p:I

    .line 441
    .line 442
    invoke-static {v4, v5, v1}, Lcom/adguard/mobile/multikit/common/ui/extension/e;->e(Landroid/content/Context;Landroid/content/Context;I)Landroid/content/Context;

    .line 443
    .line 444
    .line 445
    move-result-object v1

    .line 446
    sget v4, Le/n;->E1:I

    .line 447
    .line 448
    invoke-virtual {v8, v4, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 449
    .line 450
    .line 451
    move-result v9

    .line 452
    sget v4, Le/n;->G1:I

    .line 453
    .line 454
    invoke-virtual {v8, v4, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 455
    .line 456
    .line 457
    move-result v10

    .line 458
    sget v4, Le/n;->I1:I

    .line 459
    .line 460
    invoke-virtual {v8, v4, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 461
    .line 462
    .line 463
    move-result v11

    .line 464
    sget v4, Le/n;->H1:I

    .line 465
    .line 466
    const/4 v5, 0x1

    .line 467
    invoke-virtual {v8, v4, v5}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 468
    .line 469
    .line 470
    move-result v12

    .line 471
    sget v4, Le/n;->C1:I

    .line 472
    .line 473
    invoke-virtual {v8, v4, v6}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 474
    .line 475
    .line 476
    move-result v13

    .line 477
    sget v4, Le/n;->F1:I

    .line 478
    .line 479
    invoke-virtual {v8, v4, v5}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 480
    .line 481
    .line 482
    move-result v14

    .line 483
    sget v4, Le/n;->B1:I

    .line 484
    .line 485
    invoke-virtual {v8, v4, v6}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 486
    .line 487
    .line 488
    move-result v15

    .line 489
    sget v4, Le/n;->D1:I

    .line 490
    .line 491
    invoke-virtual {v8, v4, v5}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 492
    .line 493
    .line 494
    move-result v16

    .line 495
    sget v4, Le/n;->A1:I

    .line 496
    .line 497
    invoke-virtual {v8, v4, v6}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 498
    .line 499
    .line 500
    move-result v17

    .line 501
    new-instance v4, Lcom/adguard/android/ui/view/ConstructTTTS$a$d;

    .line 502
    .line 503
    iget-object v5, v0, Lcom/adguard/android/ui/view/ConstructTTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTTS;

    .line 504
    .line 505
    invoke-direct {v4, v5}, Lcom/adguard/android/ui/view/ConstructTTTS$a$d;-><init>(Ljava/lang/Object;)V

    .line 506
    .line 507
    .line 508
    move-object v7, v3

    .line 509
    move-object v8, v1

    .line 510
    move-object/from16 v18, v4

    .line 511
    .line 512
    invoke-direct/range {v7 .. v18}, LH2/g;-><init>(Landroid/content/Context;IIIIIIIIILkotlin/jvm/functions/Function1;)V

    .line 513
    .line 514
    .line 515
    invoke-static {v2, v3}, Lcom/adguard/android/ui/view/ConstructTTTS;->x(Lcom/adguard/android/ui/view/ConstructTTTS;LH2/g;)V

    .line 516
    .line 517
    .line 518
    new-instance v1, Lcom/adguard/android/ui/view/ConstructTTTS$a$i;

    .line 519
    .line 520
    iget-object v2, v0, Lcom/adguard/android/ui/view/ConstructTTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTTS;

    .line 521
    .line 522
    invoke-direct {v1, v2}, Lcom/adguard/android/ui/view/ConstructTTTS$a$i;-><init>(Lcom/adguard/android/ui/view/ConstructTTTS;)V

    .line 523
    .line 524
    .line 525
    iget-object v2, v0, Lcom/adguard/android/ui/view/ConstructTTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTTS;

    .line 526
    .line 527
    invoke-static {v2}, Lcom/adguard/android/ui/view/ConstructTTTS;->t(Lcom/adguard/android/ui/view/ConstructTTTS;)LH2/i;

    .line 528
    .line 529
    .line 530
    move-result-object v2

    .line 531
    const/4 v3, 0x0

    .line 532
    if-nez v2, :cond_0

    .line 533
    .line 534
    const-string v2, "startTextBlockWrapper"

    .line 535
    .line 536
    invoke-static {v2}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 537
    .line 538
    .line 539
    move-object v2, v3

    .line 540
    :cond_0
    new-instance v4, Lcom/adguard/android/ui/view/ConstructTTTS$a$e;

    .line 541
    .line 542
    invoke-direct {v4, v1}, Lcom/adguard/android/ui/view/ConstructTTTS$a$e;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 543
    .line 544
    .line 545
    invoke-virtual {v2, v4}, LH2/l;->f(Lkotlin/jvm/functions/Function1;)V

    .line 546
    .line 547
    .line 548
    iget-object v2, v0, Lcom/adguard/android/ui/view/ConstructTTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTTS;

    .line 549
    .line 550
    invoke-static {v2}, Lcom/adguard/android/ui/view/ConstructTTTS;->s(Lcom/adguard/android/ui/view/ConstructTTTS;)LH2/b;

    .line 551
    .line 552
    .line 553
    move-result-object v2

    .line 554
    if-nez v2, :cond_1

    .line 555
    .line 556
    const-string v2, "middleTextBlockWrapper"

    .line 557
    .line 558
    invoke-static {v2}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 559
    .line 560
    .line 561
    move-object v2, v3

    .line 562
    :cond_1
    new-instance v4, Lcom/adguard/android/ui/view/ConstructTTTS$a$f;

    .line 563
    .line 564
    invoke-direct {v4, v1}, Lcom/adguard/android/ui/view/ConstructTTTS$a$f;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 565
    .line 566
    .line 567
    invoke-virtual {v2, v4}, LH2/l;->f(Lkotlin/jvm/functions/Function1;)V

    .line 568
    .line 569
    .line 570
    iget-object v2, v0, Lcom/adguard/android/ui/view/ConstructTTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTTS;

    .line 571
    .line 572
    invoke-static {v2}, Lcom/adguard/android/ui/view/ConstructTTTS;->r(Lcom/adguard/android/ui/view/ConstructTTTS;)LH2/a;

    .line 573
    .line 574
    .line 575
    move-result-object v2

    .line 576
    if-nez v2, :cond_2

    .line 577
    .line 578
    const-string v2, "endTextBlockWrapper"

    .line 579
    .line 580
    invoke-static {v2}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 581
    .line 582
    .line 583
    goto :goto_0

    .line 584
    :cond_2
    move-object v3, v2

    .line 585
    :goto_0
    new-instance v2, Lcom/adguard/android/ui/view/ConstructTTTS$a$g;

    .line 586
    .line 587
    invoke-direct {v2, v1}, Lcom/adguard/android/ui/view/ConstructTTTS$a$g;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 588
    .line 589
    .line 590
    invoke-virtual {v3, v2}, LH2/l;->f(Lkotlin/jvm/functions/Function1;)V

    .line 591
    .line 592
    .line 593
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/content/res/TypedArray;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/view/ConstructTTTS$a;->a(Landroid/content/res/TypedArray;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
