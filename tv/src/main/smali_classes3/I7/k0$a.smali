.class public final LI7/k0$a;
.super Ljava/lang/Object;
.source "TypeParameterUpperBoundEraser.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI7/k0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 2
    invoke-direct {p0}, LI7/k0$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(LI7/G;LI7/q0;Ljava/util/Set;Z)LI7/G;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI7/G;",
            "LI7/q0;",
            "Ljava/util/Set<",
            "+",
            "LR6/g0;",
            ">;Z)",
            "LI7/G;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    const-string v2, "<this>"

    .line 6
    .line 7
    move-object/from16 v3, p1

    .line 8
    .line 9
    invoke-static {v3, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v2, "substitutor"

    .line 13
    .line 14
    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual/range {p1 .. p1}, LI7/G;->M0()LI7/w0;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    instance-of v4, v2, LI7/A;

    .line 22
    .line 23
    const/4 v5, 0x2

    .line 24
    const-string v6, "getType(...)"

    .line 25
    .line 26
    const/16 v9, 0xa

    .line 27
    .line 28
    const-string v10, "getParameters(...)"

    .line 29
    .line 30
    const/4 v11, 0x0

    .line 31
    if-eqz v4, :cond_e

    .line 32
    .line 33
    move-object v4, v2

    .line 34
    check-cast v4, LI7/A;

    .line 35
    .line 36
    invoke-virtual {v4}, LI7/A;->R0()LI7/O;

    .line 37
    .line 38
    .line 39
    move-result-object v12

    .line 40
    invoke-virtual {v12}, LI7/G;->J0()LI7/h0;

    .line 41
    .line 42
    .line 43
    move-result-object v13

    .line 44
    invoke-interface {v13}, LI7/h0;->getParameters()Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object v13

    .line 48
    invoke-interface {v13}, Ljava/util/List;->isEmpty()Z

    .line 49
    .line 50
    .line 51
    move-result v13

    .line 52
    if-nez v13, :cond_6

    .line 53
    .line 54
    invoke-virtual {v12}, LI7/G;->J0()LI7/h0;

    .line 55
    .line 56
    .line 57
    move-result-object v13

    .line 58
    invoke-interface {v13}, LI7/h0;->q()LR6/h;

    .line 59
    .line 60
    .line 61
    move-result-object v13

    .line 62
    if-nez v13, :cond_0

    .line 63
    .line 64
    goto/16 :goto_3

    .line 65
    .line 66
    :cond_0
    invoke-virtual {v12}, LI7/G;->J0()LI7/h0;

    .line 67
    .line 68
    .line 69
    move-result-object v13

    .line 70
    invoke-interface {v13}, LI7/h0;->getParameters()Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object v13

    .line 74
    invoke-static {v13, v10}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    new-instance v14, Ljava/util/ArrayList;

    .line 78
    .line 79
    invoke-static {v13, v9}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    .line 80
    .line 81
    .line 82
    move-result v15

    .line 83
    invoke-direct {v14, v15}, Ljava/util/ArrayList;-><init>(I)V

    .line 84
    .line 85
    .line 86
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 87
    .line 88
    .line 89
    move-result-object v13

    .line 90
    :goto_0
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 91
    .line 92
    .line 93
    move-result v15

    .line 94
    if-eqz v15, :cond_5

    .line 95
    .line 96
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v15

    .line 100
    check-cast v15, LR6/g0;

    .line 101
    .line 102
    invoke-virtual/range {p1 .. p1}, LI7/G;->H0()Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v7

    .line 106
    invoke-interface {v15}, LR6/g0;->f()I

    .line 107
    .line 108
    .line 109
    move-result v8

    .line 110
    invoke-static {v7, v8}, Ln6/q;->p0(Ljava/util/List;I)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v7

    .line 114
    check-cast v7, LI7/l0;

    .line 115
    .line 116
    if-eqz p4, :cond_1

    .line 117
    .line 118
    if-eqz v7, :cond_1

    .line 119
    .line 120
    invoke-interface {v7}, LI7/l0;->getType()LI7/G;

    .line 121
    .line 122
    .line 123
    move-result-object v8

    .line 124
    if-eqz v8, :cond_1

    .line 125
    .line 126
    invoke-static {v8}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    invoke-static {v8}, LN7/a;->e(LI7/G;)Z

    .line 130
    .line 131
    .line 132
    move-result v8

    .line 133
    if-nez v8, :cond_1

    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_1
    if-eqz v1, :cond_2

    .line 137
    .line 138
    invoke-interface {v1, v15}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v8

    .line 142
    if-eqz v8, :cond_2

    .line 143
    .line 144
    const/4 v8, 0x1

    .line 145
    goto :goto_1

    .line 146
    :cond_2
    const/4 v8, 0x0

    .line 147
    :goto_1
    if-eqz v7, :cond_3

    .line 148
    .line 149
    if-nez v8, :cond_3

    .line 150
    .line 151
    invoke-virtual/range {p2 .. p2}, LI7/q0;->j()LI7/o0;

    .line 152
    .line 153
    .line 154
    move-result-object v8

    .line 155
    invoke-interface {v7}, LI7/l0;->getType()LI7/G;

    .line 156
    .line 157
    .line 158
    move-result-object v9

    .line 159
    invoke-static {v9, v6}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v8, v9}, LI7/o0;->e(LI7/G;)LI7/l0;

    .line 163
    .line 164
    .line 165
    move-result-object v8

    .line 166
    if-nez v8, :cond_4

    .line 167
    .line 168
    :cond_3
    new-instance v7, LI7/V;

    .line 169
    .line 170
    invoke-direct {v7, v15}, LI7/V;-><init>(LR6/g0;)V

    .line 171
    .line 172
    .line 173
    :cond_4
    :goto_2
    invoke-interface {v14, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    const/16 v9, 0xa

    .line 177
    .line 178
    goto :goto_0

    .line 179
    :cond_5
    invoke-static {v12, v14, v11, v5, v11}, LI7/p0;->f(LI7/O;Ljava/util/List;LI7/d0;ILjava/lang/Object;)LI7/O;

    .line 180
    .line 181
    .line 182
    move-result-object v12

    .line 183
    :cond_6
    :goto_3
    invoke-virtual {v4}, LI7/A;->S0()LI7/O;

    .line 184
    .line 185
    .line 186
    move-result-object v4

    .line 187
    invoke-virtual {v4}, LI7/G;->J0()LI7/h0;

    .line 188
    .line 189
    .line 190
    move-result-object v7

    .line 191
    invoke-interface {v7}, LI7/h0;->getParameters()Ljava/util/List;

    .line 192
    .line 193
    .line 194
    move-result-object v7

    .line 195
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 196
    .line 197
    .line 198
    move-result v7

    .line 199
    if-nez v7, :cond_d

    .line 200
    .line 201
    invoke-virtual {v4}, LI7/G;->J0()LI7/h0;

    .line 202
    .line 203
    .line 204
    move-result-object v7

    .line 205
    invoke-interface {v7}, LI7/h0;->q()LR6/h;

    .line 206
    .line 207
    .line 208
    move-result-object v7

    .line 209
    if-nez v7, :cond_7

    .line 210
    .line 211
    goto/16 :goto_7

    .line 212
    .line 213
    :cond_7
    invoke-virtual {v4}, LI7/G;->J0()LI7/h0;

    .line 214
    .line 215
    .line 216
    move-result-object v7

    .line 217
    invoke-interface {v7}, LI7/h0;->getParameters()Ljava/util/List;

    .line 218
    .line 219
    .line 220
    move-result-object v7

    .line 221
    invoke-static {v7, v10}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    new-instance v8, Ljava/util/ArrayList;

    .line 225
    .line 226
    const/16 v9, 0xa

    .line 227
    .line 228
    invoke-static {v7, v9}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    .line 229
    .line 230
    .line 231
    move-result v9

    .line 232
    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 233
    .line 234
    .line 235
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 236
    .line 237
    .line 238
    move-result-object v7

    .line 239
    :goto_4
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 240
    .line 241
    .line 242
    move-result v9

    .line 243
    if-eqz v9, :cond_c

    .line 244
    .line 245
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v9

    .line 249
    check-cast v9, LR6/g0;

    .line 250
    .line 251
    invoke-virtual/range {p1 .. p1}, LI7/G;->H0()Ljava/util/List;

    .line 252
    .line 253
    .line 254
    move-result-object v10

    .line 255
    invoke-interface {v9}, LR6/g0;->f()I

    .line 256
    .line 257
    .line 258
    move-result v13

    .line 259
    invoke-static {v10, v13}, Ln6/q;->p0(Ljava/util/List;I)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v10

    .line 263
    check-cast v10, LI7/l0;

    .line 264
    .line 265
    if-eqz p4, :cond_8

    .line 266
    .line 267
    if-eqz v10, :cond_8

    .line 268
    .line 269
    invoke-interface {v10}, LI7/l0;->getType()LI7/G;

    .line 270
    .line 271
    .line 272
    move-result-object v13

    .line 273
    if-eqz v13, :cond_8

    .line 274
    .line 275
    invoke-static {v13}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 276
    .line 277
    .line 278
    invoke-static {v13}, LN7/a;->e(LI7/G;)Z

    .line 279
    .line 280
    .line 281
    move-result v13

    .line 282
    if-nez v13, :cond_8

    .line 283
    .line 284
    goto :goto_6

    .line 285
    :cond_8
    if-eqz v1, :cond_9

    .line 286
    .line 287
    invoke-interface {v1, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 288
    .line 289
    .line 290
    move-result v13

    .line 291
    if-eqz v13, :cond_9

    .line 292
    .line 293
    const/4 v13, 0x1

    .line 294
    goto :goto_5

    .line 295
    :cond_9
    const/4 v13, 0x0

    .line 296
    :goto_5
    if-eqz v10, :cond_a

    .line 297
    .line 298
    if-nez v13, :cond_a

    .line 299
    .line 300
    invoke-virtual/range {p2 .. p2}, LI7/q0;->j()LI7/o0;

    .line 301
    .line 302
    .line 303
    move-result-object v13

    .line 304
    invoke-interface {v10}, LI7/l0;->getType()LI7/G;

    .line 305
    .line 306
    .line 307
    move-result-object v14

    .line 308
    invoke-static {v14, v6}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v13, v14}, LI7/o0;->e(LI7/G;)LI7/l0;

    .line 312
    .line 313
    .line 314
    move-result-object v13

    .line 315
    if-nez v13, :cond_b

    .line 316
    .line 317
    :cond_a
    new-instance v10, LI7/V;

    .line 318
    .line 319
    invoke-direct {v10, v9}, LI7/V;-><init>(LR6/g0;)V

    .line 320
    .line 321
    .line 322
    :cond_b
    :goto_6
    invoke-interface {v8, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    goto :goto_4

    .line 326
    :cond_c
    invoke-static {v4, v8, v11, v5, v11}, LI7/p0;->f(LI7/O;Ljava/util/List;LI7/d0;ILjava/lang/Object;)LI7/O;

    .line 327
    .line 328
    .line 329
    move-result-object v4

    .line 330
    :cond_d
    :goto_7
    invoke-static {v12, v4}, LI7/H;->d(LI7/O;LI7/O;)LI7/w0;

    .line 331
    .line 332
    .line 333
    move-result-object v1

    .line 334
    goto/16 :goto_c

    .line 335
    .line 336
    :cond_e
    instance-of v4, v2, LI7/O;

    .line 337
    .line 338
    if-eqz v4, :cond_16

    .line 339
    .line 340
    move-object v4, v2

    .line 341
    check-cast v4, LI7/O;

    .line 342
    .line 343
    invoke-virtual {v4}, LI7/G;->J0()LI7/h0;

    .line 344
    .line 345
    .line 346
    move-result-object v7

    .line 347
    invoke-interface {v7}, LI7/h0;->getParameters()Ljava/util/List;

    .line 348
    .line 349
    .line 350
    move-result-object v7

    .line 351
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 352
    .line 353
    .line 354
    move-result v7

    .line 355
    if-nez v7, :cond_15

    .line 356
    .line 357
    invoke-virtual {v4}, LI7/G;->J0()LI7/h0;

    .line 358
    .line 359
    .line 360
    move-result-object v7

    .line 361
    invoke-interface {v7}, LI7/h0;->q()LR6/h;

    .line 362
    .line 363
    .line 364
    move-result-object v7

    .line 365
    if-nez v7, :cond_f

    .line 366
    .line 367
    goto/16 :goto_b

    .line 368
    .line 369
    :cond_f
    invoke-virtual {v4}, LI7/G;->J0()LI7/h0;

    .line 370
    .line 371
    .line 372
    move-result-object v7

    .line 373
    invoke-interface {v7}, LI7/h0;->getParameters()Ljava/util/List;

    .line 374
    .line 375
    .line 376
    move-result-object v7

    .line 377
    invoke-static {v7, v10}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 378
    .line 379
    .line 380
    new-instance v8, Ljava/util/ArrayList;

    .line 381
    .line 382
    const/16 v9, 0xa

    .line 383
    .line 384
    invoke-static {v7, v9}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    .line 385
    .line 386
    .line 387
    move-result v9

    .line 388
    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 389
    .line 390
    .line 391
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 392
    .line 393
    .line 394
    move-result-object v7

    .line 395
    :goto_8
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 396
    .line 397
    .line 398
    move-result v9

    .line 399
    if-eqz v9, :cond_14

    .line 400
    .line 401
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    move-result-object v9

    .line 405
    check-cast v9, LR6/g0;

    .line 406
    .line 407
    invoke-virtual/range {p1 .. p1}, LI7/G;->H0()Ljava/util/List;

    .line 408
    .line 409
    .line 410
    move-result-object v10

    .line 411
    invoke-interface {v9}, LR6/g0;->f()I

    .line 412
    .line 413
    .line 414
    move-result v12

    .line 415
    invoke-static {v10, v12}, Ln6/q;->p0(Ljava/util/List;I)Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v10

    .line 419
    check-cast v10, LI7/l0;

    .line 420
    .line 421
    if-eqz p4, :cond_10

    .line 422
    .line 423
    if-eqz v10, :cond_10

    .line 424
    .line 425
    invoke-interface {v10}, LI7/l0;->getType()LI7/G;

    .line 426
    .line 427
    .line 428
    move-result-object v12

    .line 429
    if-eqz v12, :cond_10

    .line 430
    .line 431
    invoke-static {v12}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 432
    .line 433
    .line 434
    invoke-static {v12}, LN7/a;->e(LI7/G;)Z

    .line 435
    .line 436
    .line 437
    move-result v12

    .line 438
    if-nez v12, :cond_10

    .line 439
    .line 440
    goto :goto_a

    .line 441
    :cond_10
    if-eqz v1, :cond_11

    .line 442
    .line 443
    invoke-interface {v1, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 444
    .line 445
    .line 446
    move-result v12

    .line 447
    if-eqz v12, :cond_11

    .line 448
    .line 449
    const/4 v12, 0x1

    .line 450
    goto :goto_9

    .line 451
    :cond_11
    const/4 v12, 0x0

    .line 452
    :goto_9
    if-eqz v10, :cond_12

    .line 453
    .line 454
    if-nez v12, :cond_12

    .line 455
    .line 456
    invoke-virtual/range {p2 .. p2}, LI7/q0;->j()LI7/o0;

    .line 457
    .line 458
    .line 459
    move-result-object v12

    .line 460
    invoke-interface {v10}, LI7/l0;->getType()LI7/G;

    .line 461
    .line 462
    .line 463
    move-result-object v13

    .line 464
    invoke-static {v13, v6}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 465
    .line 466
    .line 467
    invoke-virtual {v12, v13}, LI7/o0;->e(LI7/G;)LI7/l0;

    .line 468
    .line 469
    .line 470
    move-result-object v12

    .line 471
    if-nez v12, :cond_13

    .line 472
    .line 473
    :cond_12
    new-instance v10, LI7/V;

    .line 474
    .line 475
    invoke-direct {v10, v9}, LI7/V;-><init>(LR6/g0;)V

    .line 476
    .line 477
    .line 478
    :cond_13
    :goto_a
    invoke-interface {v8, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 479
    .line 480
    .line 481
    goto :goto_8

    .line 482
    :cond_14
    invoke-static {v4, v8, v11, v5, v11}, LI7/p0;->f(LI7/O;Ljava/util/List;LI7/d0;ILjava/lang/Object;)LI7/O;

    .line 483
    .line 484
    .line 485
    move-result-object v1

    .line 486
    goto :goto_c

    .line 487
    :cond_15
    :goto_b
    move-object v1, v4

    .line 488
    :goto_c
    invoke-static {v1, v2}, LI7/v0;->b(LI7/w0;LI7/G;)LI7/w0;

    .line 489
    .line 490
    .line 491
    move-result-object v1

    .line 492
    sget-object v2, LI7/x0;->OUT_VARIANCE:LI7/x0;

    .line 493
    .line 494
    invoke-virtual {v0, v1, v2}, LI7/q0;->n(LI7/G;LI7/x0;)LI7/G;

    .line 495
    .line 496
    .line 497
    move-result-object v0

    .line 498
    const-string v1, "safeSubstitute(...)"

    .line 499
    .line 500
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 501
    .line 502
    .line 503
    return-object v0

    .line 504
    :cond_16
    new-instance v0, Lm6/l;

    .line 505
    .line 506
    invoke-direct {v0}, Lm6/l;-><init>()V

    .line 507
    .line 508
    .line 509
    throw v0
.end method
