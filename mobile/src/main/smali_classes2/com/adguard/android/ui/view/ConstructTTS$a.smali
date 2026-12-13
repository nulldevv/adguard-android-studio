.class public final Lcom/adguard/android/ui/view/ConstructTTS$a;
.super Lkotlin/jvm/internal/r;
.source "ConstructTTS.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/view/ConstructTTS;->p(Landroid/util/AttributeSet;II)V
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
.field public final synthetic e:Lcom/adguard/android/ui/view/ConstructTTS;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/view/ConstructTTS;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/view/ConstructTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTS;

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
    new-instance v15, Lcom/adguard/android/ui/view/ConstructTTS$a$f;

    .line 11
    .line 12
    iget-object v1, v0, Lcom/adguard/android/ui/view/ConstructTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTS;

    .line 13
    .line 14
    invoke-direct {v15, v1}, Lcom/adguard/android/ui/view/ConstructTTS$a$f;-><init>(Lcom/adguard/android/ui/view/ConstructTTS;)V

    .line 15
    .line 16
    .line 17
    iget-object v14, v0, Lcom/adguard/android/ui/view/ConstructTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTS;

    .line 18
    .line 19
    sget v1, Le/n;->Y0:I

    .line 20
    .line 21
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v17

    .line 25
    sget v1, Le/n;->W0:I

    .line 26
    .line 27
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 28
    .line 29
    .line 30
    move-result-object v10

    .line 31
    sget v2, Le/n;->X0:I

    .line 32
    .line 33
    iget-object v1, v0, Lcom/adguard/android/ui/view/ConstructTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTS;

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
    sget v1, Le/n;->V0:I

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
    sget v1, Le/n;->U0:I

    .line 64
    .line 65
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v18

    .line 69
    sget v1, Le/n;->R0:I

    .line 70
    .line 71
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 72
    .line 73
    .line 74
    move-result-object v19

    .line 75
    sget v2, Le/n;->T0:I

    .line 76
    .line 77
    iget-object v1, v0, Lcom/adguard/android/ui/view/ConstructTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTS;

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
    sget v2, Le/n;->S0:I

    .line 95
    .line 96
    invoke-virtual {v8, v2, v11}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    sget v3, Le/n;->Q0:I

    .line 101
    .line 102
    invoke-virtual {v8, v3, v11}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    sget v4, Le/n;->a1:I

    .line 107
    .line 108
    invoke-virtual {v8, v4}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    sget v5, Le/n;->Z0:I

    .line 113
    .line 114
    invoke-virtual {v8, v5}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 115
    .line 116
    .line 117
    move-result-object v20

    .line 118
    new-instance v5, Lcom/adguard/android/ui/view/ConstructTTS$a$a;

    .line 119
    .line 120
    iget-object v6, v0, Lcom/adguard/android/ui/view/ConstructTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTS;

    .line 121
    .line 122
    invoke-direct {v5, v6}, Lcom/adguard/android/ui/view/ConstructTTS$a$a;-><init>(Ljava/lang/Object;)V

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
    invoke-static {v1, v6}, Lcom/adguard/android/ui/view/ConstructTTS;->w(Lcom/adguard/android/ui/view/ConstructTTS;LH2/i;)V

    .line 151
    .line 152
    .line 153
    iget-object v15, v0, Lcom/adguard/android/ui/view/ConstructTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTS;

    .line 154
    .line 155
    sget v1, Le/n;->G0:I

    .line 156
    .line 157
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v17

    .line 161
    sget v1, Le/n;->E0:I

    .line 162
    .line 163
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 164
    .line 165
    .line 166
    move-result-object v10

    .line 167
    sget v2, Le/n;->F0:I

    .line 168
    .line 169
    iget-object v1, v0, Lcom/adguard/android/ui/view/ConstructTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTS;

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
    sget v1, Le/n;->D0:I

    .line 194
    .line 195
    invoke-virtual {v8, v1, v13}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 196
    .line 197
    .line 198
    move-result v16

    .line 199
    sget v1, Le/n;->C0:I

    .line 200
    .line 201
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v18

    .line 205
    sget v1, Le/n;->z0:I

    .line 206
    .line 207
    invoke-virtual {v8, v1}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 208
    .line 209
    .line 210
    move-result-object v11

    .line 211
    sget v2, Le/n;->B0:I

    .line 212
    .line 213
    iget-object v1, v0, Lcom/adguard/android/ui/view/ConstructTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTS;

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
    sget v2, Le/n;->y0:I

    .line 232
    .line 233
    invoke-virtual {v8, v2, v13}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 234
    .line 235
    .line 236
    move-result v2

    .line 237
    sget v3, Le/n;->A0:I

    .line 238
    .line 239
    invoke-virtual {v8, v3, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 240
    .line 241
    .line 242
    move-result v3

    .line 243
    sget v4, Le/n;->I0:I

    .line 244
    .line 245
    invoke-virtual {v8, v4}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 246
    .line 247
    .line 248
    move-result-object v19

    .line 249
    sget v4, Le/n;->H0:I

    .line 250
    .line 251
    invoke-virtual {v8, v4}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 252
    .line 253
    .line 254
    move-result-object v20

    .line 255
    new-instance v4, Lcom/adguard/android/ui/view/ConstructTTS$a$b;

    .line 256
    .line 257
    iget-object v5, v0, Lcom/adguard/android/ui/view/ConstructTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTS;

    .line 258
    .line 259
    invoke-direct {v4, v5}, Lcom/adguard/android/ui/view/ConstructTTS$a$b;-><init>(Ljava/lang/Object;)V

    .line 260
    .line 261
    .line 262
    new-instance v5, LH2/a;

    .line 263
    .line 264
    move-object v9, v5

    .line 265
    move v6, v13

    .line 266
    move v13, v1

    .line 267
    move-object v1, v14

    .line 268
    move v14, v3

    .line 269
    move-object v3, v15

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
    invoke-direct/range {v9 .. v22}, LH2/a;-><init>(Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;FFIZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;Lkotlin/jvm/functions/Function1;Lt7/a;)V

    .line 277
    .line 278
    .line 279
    invoke-static {v3, v5}, Lcom/adguard/android/ui/view/ConstructTTS;->u(Lcom/adguard/android/ui/view/ConstructTTS;LH2/a;)V

    .line 280
    .line 281
    .line 282
    iget-object v2, v0, Lcom/adguard/android/ui/view/ConstructTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTS;

    .line 283
    .line 284
    new-instance v3, LH2/e;

    .line 285
    .line 286
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 287
    .line 288
    .line 289
    move-result-object v4

    .line 290
    invoke-static {v4, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    sget v5, Le/b;->e:I

    .line 294
    .line 295
    invoke-static {v4, v5}, Ly3/l;->c(Landroid/content/Context;I)Landroid/content/Context;

    .line 296
    .line 297
    .line 298
    move-result-object v4

    .line 299
    iget-object v5, v0, Lcom/adguard/android/ui/view/ConstructTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTS;

    .line 300
    .line 301
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 302
    .line 303
    .line 304
    move-result-object v5

    .line 305
    invoke-static {v5, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    sget v1, Le/b;->p:I

    .line 309
    .line 310
    invoke-static {v4, v5, v1}, Lcom/adguard/mobile/multikit/common/ui/extension/e;->e(Landroid/content/Context;Landroid/content/Context;I)Landroid/content/Context;

    .line 311
    .line 312
    .line 313
    move-result-object v1

    .line 314
    sget v4, Le/n;->M0:I

    .line 315
    .line 316
    invoke-virtual {v8, v4, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 317
    .line 318
    .line 319
    move-result v9

    .line 320
    sget v4, Le/n;->N0:I

    .line 321
    .line 322
    invoke-virtual {v8, v4, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 323
    .line 324
    .line 325
    move-result v10

    .line 326
    sget v4, Le/n;->P0:I

    .line 327
    .line 328
    invoke-virtual {v8, v4, v6}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 329
    .line 330
    .line 331
    move-result v11

    .line 332
    sget v4, Le/n;->O0:I

    .line 333
    .line 334
    const/4 v5, 0x1

    .line 335
    invoke-virtual {v8, v4, v5}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 336
    .line 337
    .line 338
    move-result v12

    .line 339
    sget v4, Le/n;->K0:I

    .line 340
    .line 341
    invoke-virtual {v8, v4, v6}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 342
    .line 343
    .line 344
    move-result v13

    .line 345
    sget v4, Le/n;->L0:I

    .line 346
    .line 347
    invoke-virtual {v8, v4, v5}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 348
    .line 349
    .line 350
    move-result v14

    .line 351
    sget v4, Le/n;->J0:I

    .line 352
    .line 353
    invoke-virtual {v8, v4, v6}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 354
    .line 355
    .line 356
    move-result v15

    .line 357
    new-instance v4, Lcom/adguard/android/ui/view/ConstructTTS$a$c;

    .line 358
    .line 359
    iget-object v5, v0, Lcom/adguard/android/ui/view/ConstructTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTS;

    .line 360
    .line 361
    invoke-direct {v4, v5}, Lcom/adguard/android/ui/view/ConstructTTS$a$c;-><init>(Ljava/lang/Object;)V

    .line 362
    .line 363
    .line 364
    move-object v7, v3

    .line 365
    move-object v8, v1

    .line 366
    move-object/from16 v16, v4

    .line 367
    .line 368
    invoke-direct/range {v7 .. v16}, LH2/e;-><init>(Landroid/content/Context;IIIIIIILkotlin/jvm/functions/Function1;)V

    .line 369
    .line 370
    .line 371
    invoke-static {v2, v3}, Lcom/adguard/android/ui/view/ConstructTTS;->v(Lcom/adguard/android/ui/view/ConstructTTS;LH2/e;)V

    .line 372
    .line 373
    .line 374
    new-instance v1, Lcom/adguard/android/ui/view/ConstructTTS$a$g;

    .line 375
    .line 376
    iget-object v2, v0, Lcom/adguard/android/ui/view/ConstructTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTS;

    .line 377
    .line 378
    invoke-direct {v1, v2}, Lcom/adguard/android/ui/view/ConstructTTS$a$g;-><init>(Lcom/adguard/android/ui/view/ConstructTTS;)V

    .line 379
    .line 380
    .line 381
    iget-object v2, v0, Lcom/adguard/android/ui/view/ConstructTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTS;

    .line 382
    .line 383
    invoke-static {v2}, Lcom/adguard/android/ui/view/ConstructTTS;->s(Lcom/adguard/android/ui/view/ConstructTTS;)LH2/i;

    .line 384
    .line 385
    .line 386
    move-result-object v2

    .line 387
    const/4 v3, 0x0

    .line 388
    if-nez v2, :cond_0

    .line 389
    .line 390
    const-string v2, "startTextBlockWrapper"

    .line 391
    .line 392
    invoke-static {v2}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    move-object v2, v3

    .line 396
    :cond_0
    new-instance v4, Lcom/adguard/android/ui/view/ConstructTTS$a$d;

    .line 397
    .line 398
    invoke-direct {v4, v1}, Lcom/adguard/android/ui/view/ConstructTTS$a$d;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 399
    .line 400
    .line 401
    invoke-virtual {v2, v4}, LH2/l;->f(Lkotlin/jvm/functions/Function1;)V

    .line 402
    .line 403
    .line 404
    iget-object v2, v0, Lcom/adguard/android/ui/view/ConstructTTS$a;->e:Lcom/adguard/android/ui/view/ConstructTTS;

    .line 405
    .line 406
    invoke-static {v2}, Lcom/adguard/android/ui/view/ConstructTTS;->r(Lcom/adguard/android/ui/view/ConstructTTS;)LH2/a;

    .line 407
    .line 408
    .line 409
    move-result-object v2

    .line 410
    if-nez v2, :cond_1

    .line 411
    .line 412
    const-string v2, "endTextBlockWrapper"

    .line 413
    .line 414
    invoke-static {v2}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 415
    .line 416
    .line 417
    goto :goto_0

    .line 418
    :cond_1
    move-object v3, v2

    .line 419
    :goto_0
    new-instance v2, Lcom/adguard/android/ui/view/ConstructTTS$a$e;

    .line 420
    .line 421
    invoke-direct {v2, v1}, Lcom/adguard/android/ui/view/ConstructTTS$a$e;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 422
    .line 423
    .line 424
    invoke-virtual {v3, v2}, LH2/l;->f(Lkotlin/jvm/functions/Function1;)V

    .line 425
    .line 426
    .line 427
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/content/res/TypedArray;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/view/ConstructTTS$a;->a(Landroid/content/res/TypedArray;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
