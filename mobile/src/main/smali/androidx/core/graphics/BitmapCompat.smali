.class public final Landroidx/core/graphics/BitmapCompat;
.super Ljava/lang/Object;
.source "BitmapCompat.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/graphics/BitmapCompat$Api27Impl;,
        Landroidx/core/graphics/BitmapCompat$Api29Impl;,
        Landroidx/core/graphics/BitmapCompat$Api31Impl;
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static createScaledBitmap(Landroid/graphics/Bitmap;IILandroid/graphics/Rect;Z)Landroid/graphics/Bitmap;
    .locals 20
    .param p0    # Landroid/graphics/Bitmap;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p3    # Landroid/graphics/Rect;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    if-lez v1, :cond_1f

    .line 10
    .line 11
    if-lez v2, :cond_1f

    .line 12
    .line 13
    if-eqz v3, :cond_1

    .line 14
    .line 15
    invoke-virtual/range {p3 .. p3}, Landroid/graphics/Rect;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    if-nez v4, :cond_0

    .line 20
    .line 21
    iget v4, v3, Landroid/graphics/Rect;->left:I

    .line 22
    .line 23
    if-ltz v4, :cond_0

    .line 24
    .line 25
    iget v4, v3, Landroid/graphics/Rect;->right:I

    .line 26
    .line 27
    invoke-virtual/range {p0 .. p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    if-gt v4, v5, :cond_0

    .line 32
    .line 33
    iget v4, v3, Landroid/graphics/Rect;->top:I

    .line 34
    .line 35
    if-ltz v4, :cond_0

    .line 36
    .line 37
    iget v4, v3, Landroid/graphics/Rect;->bottom:I

    .line 38
    .line 39
    invoke-virtual/range {p0 .. p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    if-gt v4, v5, :cond_0

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 47
    .line 48
    const-string v1, "srcRect must be contained by srcBm!"

    .line 49
    .line 50
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw v0

    .line 54
    :cond_1
    :goto_0
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 55
    .line 56
    invoke-static/range {p0 .. p0}, Landroidx/core/graphics/BitmapCompat$Api27Impl;->copyBitmapIfHardware(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    if-eqz v3, :cond_2

    .line 61
    .line 62
    invoke-virtual/range {p3 .. p3}, Landroid/graphics/Rect;->width()I

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    invoke-virtual/range {p0 .. p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    :goto_1
    if-eqz v3, :cond_3

    .line 72
    .line 73
    invoke-virtual/range {p3 .. p3}, Landroid/graphics/Rect;->height()I

    .line 74
    .line 75
    .line 76
    move-result v7

    .line 77
    goto :goto_2

    .line 78
    :cond_3
    invoke-virtual/range {p0 .. p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    :goto_2
    int-to-float v8, v1

    .line 83
    int-to-float v9, v6

    .line 84
    div-float/2addr v8, v9

    .line 85
    int-to-float v9, v2

    .line 86
    int-to-float v10, v7

    .line 87
    div-float/2addr v9, v10

    .line 88
    if-eqz v3, :cond_4

    .line 89
    .line 90
    iget v11, v3, Landroid/graphics/Rect;->left:I

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_4
    const/4 v11, 0x0

    .line 94
    :goto_3
    if-eqz v3, :cond_5

    .line 95
    .line 96
    iget v3, v3, Landroid/graphics/Rect;->top:I

    .line 97
    .line 98
    goto :goto_4

    .line 99
    :cond_5
    const/4 v3, 0x0

    .line 100
    :goto_4
    const/4 v12, 0x1

    .line 101
    if-nez v11, :cond_7

    .line 102
    .line 103
    if-nez v3, :cond_7

    .line 104
    .line 105
    invoke-virtual/range {p0 .. p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 106
    .line 107
    .line 108
    move-result v13

    .line 109
    if-ne v1, v13, :cond_7

    .line 110
    .line 111
    invoke-virtual/range {p0 .. p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 112
    .line 113
    .line 114
    move-result v13

    .line 115
    if-ne v2, v13, :cond_7

    .line 116
    .line 117
    invoke-virtual/range {p0 .. p0}, Landroid/graphics/Bitmap;->isMutable()Z

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-eqz v1, :cond_6

    .line 122
    .line 123
    if-ne v0, v5, :cond_6

    .line 124
    .line 125
    invoke-virtual/range {p0 .. p0}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-virtual {v0, v1, v12}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    return-object v0

    .line 134
    :cond_6
    return-object v5

    .line 135
    :cond_7
    new-instance v13, Landroid/graphics/Paint;

    .line 136
    .line 137
    invoke-direct {v13, v12}, Landroid/graphics/Paint;-><init>(I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v13, v12}, Landroid/graphics/Paint;->setFilterBitmap(Z)V

    .line 141
    .line 142
    .line 143
    const/16 v14, 0x1d

    .line 144
    .line 145
    if-lt v4, v14, :cond_8

    .line 146
    .line 147
    invoke-static {v13}, Landroidx/core/graphics/BitmapCompat$Api29Impl;->setPaintBlendMode(Landroid/graphics/Paint;)V

    .line 148
    .line 149
    .line 150
    goto :goto_5

    .line 151
    :cond_8
    new-instance v4, Landroid/graphics/PorterDuffXfermode;

    .line 152
    .line 153
    sget-object v14, Landroid/graphics/PorterDuff$Mode;->SRC:Landroid/graphics/PorterDuff$Mode;

    .line 154
    .line 155
    invoke-direct {v4, v14}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v13, v4}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 159
    .line 160
    .line 161
    :goto_5
    if-ne v6, v1, :cond_9

    .line 162
    .line 163
    if-ne v7, v2, :cond_9

    .line 164
    .line 165
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    invoke-static {v1, v2, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    new-instance v1, Landroid/graphics/Canvas;

    .line 174
    .line 175
    invoke-direct {v1, v0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 176
    .line 177
    .line 178
    neg-int v2, v11

    .line 179
    int-to-float v2, v2

    .line 180
    neg-int v3, v3

    .line 181
    int-to-float v3, v3

    .line 182
    invoke-virtual {v1, v5, v2, v3, v13}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 183
    .line 184
    .line 185
    return-object v0

    .line 186
    :cond_9
    const-wide/high16 v14, 0x4000000000000000L    # 2.0

    .line 187
    .line 188
    invoke-static {v14, v15}, Ljava/lang/Math;->log(D)D

    .line 189
    .line 190
    .line 191
    move-result-wide v14

    .line 192
    const/high16 v4, 0x3f800000    # 1.0f

    .line 193
    .line 194
    cmpl-float v16, v8, v4

    .line 195
    .line 196
    if-lez v16, :cond_a

    .line 197
    .line 198
    move/from16 v17, v11

    .line 199
    .line 200
    float-to-double v10, v8

    .line 201
    invoke-static {v10, v11}, Ljava/lang/Math;->log(D)D

    .line 202
    .line 203
    .line 204
    move-result-wide v10

    .line 205
    div-double/2addr v10, v14

    .line 206
    invoke-static {v10, v11}, Ljava/lang/Math;->ceil(D)D

    .line 207
    .line 208
    .line 209
    move-result-wide v10

    .line 210
    :goto_6
    double-to-int v8, v10

    .line 211
    goto :goto_7

    .line 212
    :cond_a
    move/from16 v17, v11

    .line 213
    .line 214
    float-to-double v10, v8

    .line 215
    invoke-static {v10, v11}, Ljava/lang/Math;->log(D)D

    .line 216
    .line 217
    .line 218
    move-result-wide v10

    .line 219
    div-double/2addr v10, v14

    .line 220
    invoke-static {v10, v11}, Ljava/lang/Math;->floor(D)D

    .line 221
    .line 222
    .line 223
    move-result-wide v10

    .line 224
    goto :goto_6

    .line 225
    :goto_7
    cmpl-float v4, v9, v4

    .line 226
    .line 227
    if-lez v4, :cond_b

    .line 228
    .line 229
    float-to-double v9, v9

    .line 230
    invoke-static {v9, v10}, Ljava/lang/Math;->log(D)D

    .line 231
    .line 232
    .line 233
    move-result-wide v9

    .line 234
    div-double/2addr v9, v14

    .line 235
    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    .line 236
    .line 237
    .line 238
    move-result-wide v9

    .line 239
    :goto_8
    double-to-int v4, v9

    .line 240
    goto :goto_9

    .line 241
    :cond_b
    float-to-double v9, v9

    .line 242
    invoke-static {v9, v10}, Ljava/lang/Math;->log(D)D

    .line 243
    .line 244
    .line 245
    move-result-wide v9

    .line 246
    div-double/2addr v9, v14

    .line 247
    invoke-static {v9, v10}, Ljava/lang/Math;->floor(D)D

    .line 248
    .line 249
    .line 250
    move-result-wide v9

    .line 251
    goto :goto_8

    .line 252
    :goto_9
    if-eqz p4, :cond_e

    .line 253
    .line 254
    invoke-static/range {p0 .. p0}, Landroidx/core/graphics/BitmapCompat$Api27Impl;->isAlreadyF16AndLinear(Landroid/graphics/Bitmap;)Z

    .line 255
    .line 256
    .line 257
    move-result v9

    .line 258
    if-nez v9, :cond_e

    .line 259
    .line 260
    if-lez v8, :cond_c

    .line 261
    .line 262
    invoke-static {v6, v1, v12, v8}, Landroidx/core/graphics/BitmapCompat;->sizeAtStep(IIII)I

    .line 263
    .line 264
    .line 265
    move-result v9

    .line 266
    goto :goto_a

    .line 267
    :cond_c
    move v9, v6

    .line 268
    :goto_a
    if-lez v4, :cond_d

    .line 269
    .line 270
    invoke-static {v7, v2, v12, v4}, Landroidx/core/graphics/BitmapCompat;->sizeAtStep(IIII)I

    .line 271
    .line 272
    .line 273
    move-result v10

    .line 274
    goto :goto_b

    .line 275
    :cond_d
    move v10, v7

    .line 276
    :goto_b
    invoke-static {v9, v10, v0, v12}, Landroidx/core/graphics/BitmapCompat$Api27Impl;->createBitmapWithSourceColorspace(IILandroid/graphics/Bitmap;Z)Landroid/graphics/Bitmap;

    .line 277
    .line 278
    .line 279
    move-result-object v9

    .line 280
    new-instance v10, Landroid/graphics/Canvas;

    .line 281
    .line 282
    invoke-direct {v10, v9}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 283
    .line 284
    .line 285
    move/from16 v11, v17

    .line 286
    .line 287
    neg-int v11, v11

    .line 288
    int-to-float v11, v11

    .line 289
    neg-int v3, v3

    .line 290
    int-to-float v3, v3

    .line 291
    invoke-virtual {v10, v5, v11, v3, v13}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 292
    .line 293
    .line 294
    move v10, v12

    .line 295
    const/4 v3, 0x0

    .line 296
    const/4 v11, 0x0

    .line 297
    move-object/from16 v19, v9

    .line 298
    .line 299
    move-object v9, v5

    .line 300
    move-object/from16 v5, v19

    .line 301
    .line 302
    goto :goto_c

    .line 303
    :cond_e
    move/from16 v11, v17

    .line 304
    .line 305
    const/4 v9, 0x0

    .line 306
    const/4 v10, 0x0

    .line 307
    :goto_c
    new-instance v14, Landroid/graphics/Rect;

    .line 308
    .line 309
    invoke-direct {v14, v11, v3, v6, v7}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 310
    .line 311
    .line 312
    new-instance v3, Landroid/graphics/Rect;

    .line 313
    .line 314
    invoke-direct {v3}, Landroid/graphics/Rect;-><init>()V

    .line 315
    .line 316
    .line 317
    move v15, v4

    .line 318
    move v11, v8

    .line 319
    :goto_d
    if-nez v11, :cond_11

    .line 320
    .line 321
    if-eqz v15, :cond_f

    .line 322
    .line 323
    goto :goto_e

    .line 324
    :cond_f
    if-eq v9, v0, :cond_10

    .line 325
    .line 326
    if-eqz v9, :cond_10

    .line 327
    .line 328
    invoke-virtual {v9}, Landroid/graphics/Bitmap;->recycle()V

    .line 329
    .line 330
    .line 331
    :cond_10
    return-object v5

    .line 332
    :cond_11
    :goto_e
    if-gez v11, :cond_12

    .line 333
    .line 334
    add-int/lit8 v11, v11, 0x1

    .line 335
    .line 336
    goto :goto_f

    .line 337
    :cond_12
    if-lez v11, :cond_13

    .line 338
    .line 339
    add-int/lit8 v11, v11, -0x1

    .line 340
    .line 341
    :cond_13
    :goto_f
    if-gez v15, :cond_14

    .line 342
    .line 343
    add-int/lit8 v15, v15, 0x1

    .line 344
    .line 345
    goto :goto_10

    .line 346
    :cond_14
    if-lez v15, :cond_15

    .line 347
    .line 348
    add-int/lit8 v15, v15, -0x1

    .line 349
    .line 350
    :cond_15
    :goto_10
    invoke-static {v6, v1, v11, v8}, Landroidx/core/graphics/BitmapCompat;->sizeAtStep(IIII)I

    .line 351
    .line 352
    .line 353
    move-result v12

    .line 354
    move-object/from16 v17, v5

    .line 355
    .line 356
    invoke-static {v7, v2, v15, v4}, Landroidx/core/graphics/BitmapCompat;->sizeAtStep(IIII)I

    .line 357
    .line 358
    .line 359
    move-result v5

    .line 360
    move-object/from16 v18, v13

    .line 361
    .line 362
    const/4 v13, 0x0

    .line 363
    invoke-virtual {v3, v13, v13, v12, v5}, Landroid/graphics/Rect;->set(IIII)V

    .line 364
    .line 365
    .line 366
    if-nez v11, :cond_16

    .line 367
    .line 368
    if-nez v15, :cond_16

    .line 369
    .line 370
    const/4 v5, 0x1

    .line 371
    goto :goto_11

    .line 372
    :cond_16
    move v5, v13

    .line 373
    :goto_11
    if-eqz v9, :cond_17

    .line 374
    .line 375
    invoke-virtual {v9}, Landroid/graphics/Bitmap;->getWidth()I

    .line 376
    .line 377
    .line 378
    move-result v12

    .line 379
    if-ne v12, v1, :cond_17

    .line 380
    .line 381
    invoke-virtual {v9}, Landroid/graphics/Bitmap;->getHeight()I

    .line 382
    .line 383
    .line 384
    move-result v12

    .line 385
    if-ne v12, v2, :cond_17

    .line 386
    .line 387
    const/4 v12, 0x1

    .line 388
    goto :goto_12

    .line 389
    :cond_17
    move v12, v13

    .line 390
    :goto_12
    if-eqz v9, :cond_1a

    .line 391
    .line 392
    if-eq v9, v0, :cond_1a

    .line 393
    .line 394
    if-eqz p4, :cond_18

    .line 395
    .line 396
    invoke-static {v9}, Landroidx/core/graphics/BitmapCompat$Api27Impl;->isAlreadyF16AndLinear(Landroid/graphics/Bitmap;)Z

    .line 397
    .line 398
    .line 399
    move-result v16

    .line 400
    if-eqz v16, :cond_1a

    .line 401
    .line 402
    :cond_18
    if-eqz v5, :cond_19

    .line 403
    .line 404
    if-eqz v12, :cond_1a

    .line 405
    .line 406
    if-eqz v10, :cond_19

    .line 407
    .line 408
    goto :goto_13

    .line 409
    :cond_19
    move-object v5, v9

    .line 410
    goto :goto_17

    .line 411
    :cond_1a
    :goto_13
    if-eq v9, v0, :cond_1b

    .line 412
    .line 413
    if-eqz v9, :cond_1b

    .line 414
    .line 415
    invoke-virtual {v9}, Landroid/graphics/Bitmap;->recycle()V

    .line 416
    .line 417
    .line 418
    :cond_1b
    if-lez v11, :cond_1c

    .line 419
    .line 420
    move v9, v10

    .line 421
    goto :goto_14

    .line 422
    :cond_1c
    move v9, v11

    .line 423
    :goto_14
    invoke-static {v6, v1, v9, v8}, Landroidx/core/graphics/BitmapCompat;->sizeAtStep(IIII)I

    .line 424
    .line 425
    .line 426
    move-result v9

    .line 427
    if-lez v15, :cond_1d

    .line 428
    .line 429
    move v12, v10

    .line 430
    goto :goto_15

    .line 431
    :cond_1d
    move v12, v15

    .line 432
    :goto_15
    invoke-static {v7, v2, v12, v4}, Landroidx/core/graphics/BitmapCompat;->sizeAtStep(IIII)I

    .line 433
    .line 434
    .line 435
    move-result v12

    .line 436
    if-eqz p4, :cond_1e

    .line 437
    .line 438
    if-nez v5, :cond_1e

    .line 439
    .line 440
    const/4 v5, 0x1

    .line 441
    goto :goto_16

    .line 442
    :cond_1e
    move v5, v13

    .line 443
    :goto_16
    invoke-static {v9, v12, v0, v5}, Landroidx/core/graphics/BitmapCompat$Api27Impl;->createBitmapWithSourceColorspace(IILandroid/graphics/Bitmap;Z)Landroid/graphics/Bitmap;

    .line 444
    .line 445
    .line 446
    move-result-object v5

    .line 447
    :goto_17
    new-instance v9, Landroid/graphics/Canvas;

    .line 448
    .line 449
    invoke-direct {v9, v5}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 450
    .line 451
    .line 452
    move-object/from16 v13, v17

    .line 453
    .line 454
    move-object/from16 v12, v18

    .line 455
    .line 456
    invoke-virtual {v9, v13, v14, v3, v12}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 457
    .line 458
    .line 459
    invoke-virtual {v14, v3}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 460
    .line 461
    .line 462
    move-object v9, v13

    .line 463
    move-object v13, v12

    .line 464
    const/4 v12, 0x1

    .line 465
    goto/16 :goto_d

    .line 466
    .line 467
    :cond_1f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 468
    .line 469
    const-string v1, "dstW and dstH must be > 0!"

    .line 470
    .line 471
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 472
    .line 473
    .line 474
    throw v0
.end method

.method public static getAllocationByteCount(Landroid/graphics/Bitmap;)I
    .locals 0
    .param p0    # Landroid/graphics/Bitmap;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getAllocationByteCount()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static hasMipMap(Landroid/graphics/Bitmap;)Z
    .locals 0
    .param p0    # Landroid/graphics/Bitmap;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->hasMipMap()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static setHasMipMap(Landroid/graphics/Bitmap;Z)V
    .locals 0
    .param p0    # Landroid/graphics/Bitmap;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0, p1}, Landroid/graphics/Bitmap;->setHasMipMap(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static sizeAtStep(IIII)I
    .locals 1
    .annotation build Landroidx/annotation/VisibleForTesting;
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    return p1

    .line 4
    :cond_0
    const/4 v0, 0x1

    .line 5
    if-lez p2, :cond_1

    .line 6
    .line 7
    sub-int/2addr p3, p2

    .line 8
    shl-int p1, v0, p3

    .line 9
    .line 10
    mul-int/2addr p0, p1

    .line 11
    return p0

    .line 12
    :cond_1
    neg-int p0, p2

    .line 13
    sub-int/2addr p0, v0

    .line 14
    shl-int p0, p1, p0

    .line 15
    .line 16
    return p0
.end method
