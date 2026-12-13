.class public final LS2/b$p;
.super Lkotlin/jvm/internal/r;
.source "HttpsFilteredAppsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS2/b;->z()LS2/b$h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LS2/b$h;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LS2/b$h;",
        "a",
        "()LS2/b$h;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LS2/b;


# direct methods
.method public constructor <init>(LS2/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS2/b$p;->e:LS2/b;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()LS2/b$h;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LS2/b$p;->e:LS2/b;

    .line 4
    .line 5
    invoke-static {v1}, LS2/b;->f(LS2/b;)LK0/a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x3

    .line 11
    invoke-static {v1, v2, v2, v3, v2}, LK0/a$b;->a(LK0/a;LK0/a$a;LK0/a$e;ILjava/lang/Object;)LN0/k;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v1}, LM0/a;->a(LN0/k;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    iget-object v2, v0, LS2/b$p;->e:LS2/b;

    .line 20
    .line 21
    invoke-static {v2}, LS2/b;->a(LS2/b;)Lh/d;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-virtual {v2, v3}, Lh/d;->a(Z)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    iget-object v4, v0, LS2/b$p;->e:LS2/b;

    .line 31
    .line 32
    new-instance v5, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    if-eqz v6, :cond_2

    .line 46
    .line 47
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    move-object v7, v6

    .line 52
    check-cast v7, Lh/d$d;

    .line 53
    .line 54
    if-nez v1, :cond_1

    .line 55
    .line 56
    invoke-static {v4}, LS2/b;->b(LS2/b;)Lr/a;

    .line 57
    .line 58
    .line 59
    move-result-object v8

    .line 60
    invoke-virtual {v7}, Lh/d$d;->b()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    invoke-virtual {v8, v7}, Lr/a;->a(Ljava/lang/String;)Z

    .line 65
    .line 66
    .line 67
    move-result v7

    .line 68
    if-eqz v7, :cond_0

    .line 69
    .line 70
    :cond_1
    invoke-interface {v5, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    iget-object v2, v0, LS2/b$p;->e:LS2/b;

    .line 75
    .line 76
    new-instance v8, Ljava/util/ArrayList;

    .line 77
    .line 78
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 79
    .line 80
    .line 81
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    :cond_3
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    const/4 v6, 0x1

    .line 90
    if-eqz v5, :cond_4

    .line 91
    .line 92
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    move-object v7, v5

    .line 97
    check-cast v7, Lh/d$d;

    .line 98
    .line 99
    invoke-virtual {v7}, Lh/d$d;->c()I

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    invoke-static {v2, v7}, LS2/b;->g(LS2/b;I)Z

    .line 104
    .line 105
    .line 106
    move-result v7

    .line 107
    xor-int/2addr v6, v7

    .line 108
    if-eqz v6, :cond_3

    .line 109
    .line 110
    invoke-interface {v8, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_4
    iget-object v2, v0, LS2/b$p;->e:LS2/b;

    .line 115
    .line 116
    invoke-static {v2}, LS2/b;->c(LS2/b;)LJ/h;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    if-eqz v2, :cond_7

    .line 121
    .line 122
    invoke-virtual {v2}, LJ/h;->b()Z

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    if-ne v2, v6, :cond_7

    .line 127
    .line 128
    iget-object v2, v0, LS2/b$p;->e:LS2/b;

    .line 129
    .line 130
    invoke-static {v2}, LS2/b;->e(LS2/b;)LJ/i;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    invoke-interface {v2}, LJ/i;->S8()Ljava/util/List;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    new-instance v4, Ljava/util/ArrayList;

    .line 139
    .line 140
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 141
    .line 142
    .line 143
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    :cond_5
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 148
    .line 149
    .line 150
    move-result v7

    .line 151
    if-eqz v7, :cond_6

    .line 152
    .line 153
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v7

    .line 157
    move-object v9, v7

    .line 158
    check-cast v9, Lh/d$d;

    .line 159
    .line 160
    invoke-virtual {v9}, Lh/d$d;->b()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v9

    .line 164
    invoke-interface {v2, v9}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v9

    .line 168
    if-nez v9, :cond_5

    .line 169
    .line 170
    invoke-interface {v4, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    goto :goto_2

    .line 174
    :cond_6
    move-object v7, v4

    .line 175
    goto :goto_4

    .line 176
    :cond_7
    iget-object v2, v0, LS2/b$p;->e:LS2/b;

    .line 177
    .line 178
    invoke-static {v2}, LS2/b;->e(LS2/b;)LJ/i;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    invoke-interface {v2}, LJ/i;->a4()Ljava/util/List;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    new-instance v4, Ljava/util/ArrayList;

    .line 187
    .line 188
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 189
    .line 190
    .line 191
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 192
    .line 193
    .line 194
    move-result-object v5

    .line 195
    :cond_8
    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 196
    .line 197
    .line 198
    move-result v7

    .line 199
    if-eqz v7, :cond_6

    .line 200
    .line 201
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v7

    .line 205
    move-object v9, v7

    .line 206
    check-cast v9, Lh/d$d;

    .line 207
    .line 208
    invoke-virtual {v9}, Lh/d$d;->b()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v9

    .line 212
    invoke-interface {v2, v9}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v9

    .line 216
    if-eqz v9, :cond_8

    .line 217
    .line 218
    invoke-interface {v4, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    goto :goto_3

    .line 222
    :goto_4
    invoke-static {v8, v7}, Lf7/q;->D0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;

    .line 223
    .line 224
    .line 225
    move-result-object v2

    .line 226
    new-instance v4, Ljava/util/LinkedHashMap;

    .line 227
    .line 228
    invoke-direct {v4}, Ljava/util/LinkedHashMap;-><init>()V

    .line 229
    .line 230
    .line 231
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 232
    .line 233
    .line 234
    move-result-object v5

    .line 235
    :goto_5
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 236
    .line 237
    .line 238
    move-result v9

    .line 239
    if-eqz v9, :cond_a

    .line 240
    .line 241
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object v9

    .line 245
    move-object v10, v9

    .line 246
    check-cast v10, Lh/d$d;

    .line 247
    .line 248
    invoke-virtual {v10}, Lh/d$d;->c()I

    .line 249
    .line 250
    .line 251
    move-result v10

    .line 252
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 253
    .line 254
    .line 255
    move-result-object v10

    .line 256
    invoke-interface {v4, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v11

    .line 260
    if-nez v11, :cond_9

    .line 261
    .line 262
    new-instance v11, Ljava/util/ArrayList;

    .line 263
    .line 264
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 265
    .line 266
    .line 267
    invoke-interface {v4, v10, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    :cond_9
    check-cast v11, Ljava/util/List;

    .line 271
    .line 272
    invoke-interface {v11, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    goto :goto_5

    .line 276
    :cond_a
    new-instance v5, Le7/n;

    .line 277
    .line 278
    new-instance v9, Ljava/util/HashMap;

    .line 279
    .line 280
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 281
    .line 282
    .line 283
    new-instance v10, Ljava/util/ArrayList;

    .line 284
    .line 285
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 286
    .line 287
    .line 288
    invoke-direct {v5, v9, v10}, Le7/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    invoke-interface {v4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 292
    .line 293
    .line 294
    move-result-object v4

    .line 295
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 296
    .line 297
    .line 298
    move-result-object v4

    .line 299
    :cond_b
    :goto_6
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 300
    .line 301
    .line 302
    move-result v9

    .line 303
    if-eqz v9, :cond_d

    .line 304
    .line 305
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v9

    .line 309
    check-cast v9, Ljava/util/Map$Entry;

    .line 310
    .line 311
    invoke-interface {v9}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v10

    .line 315
    check-cast v10, Ljava/lang/Number;

    .line 316
    .line 317
    invoke-virtual {v10}, Ljava/lang/Number;->intValue()I

    .line 318
    .line 319
    .line 320
    move-result v10

    .line 321
    invoke-interface {v9}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object v9

    .line 325
    check-cast v9, Ljava/util/List;

    .line 326
    .line 327
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 328
    .line 329
    .line 330
    move-result v11

    .line 331
    if-le v11, v6, :cond_c

    .line 332
    .line 333
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 334
    .line 335
    .line 336
    move-result-object v10

    .line 337
    invoke-virtual {v5}, Le7/n;->c()Ljava/lang/Object;

    .line 338
    .line 339
    .line 340
    move-result-object v11

    .line 341
    check-cast v11, Ljava/util/Map;

    .line 342
    .line 343
    invoke-interface {v11, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    goto :goto_6

    .line 347
    :cond_c
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 348
    .line 349
    .line 350
    move-result v10

    .line 351
    if-ne v10, v6, :cond_b

    .line 352
    .line 353
    invoke-virtual {v5}, Le7/n;->d()Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v10

    .line 357
    check-cast v10, Ljava/util/ArrayList;

    .line 358
    .line 359
    invoke-static {v9}, Lf7/q;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 360
    .line 361
    .line 362
    move-result-object v9

    .line 363
    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 364
    .line 365
    .line 366
    goto :goto_6

    .line 367
    :cond_d
    invoke-virtual {v5}, Le7/n;->a()Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v4

    .line 371
    check-cast v4, Ljava/util/HashMap;

    .line 372
    .line 373
    invoke-virtual {v5}, Le7/n;->b()Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    move-result-object v5

    .line 377
    check-cast v5, Ljava/util/ArrayList;

    .line 378
    .line 379
    iget-object v9, v0, LS2/b$p;->e:LS2/b;

    .line 380
    .line 381
    new-instance v10, Ljava/util/ArrayList;

    .line 382
    .line 383
    invoke-interface {v4}, Ljava/util/Map;->size()I

    .line 384
    .line 385
    .line 386
    move-result v11

    .line 387
    invoke-direct {v10, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 388
    .line 389
    .line 390
    invoke-interface {v4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 391
    .line 392
    .line 393
    move-result-object v4

    .line 394
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 395
    .line 396
    .line 397
    move-result-object v4

    .line 398
    :goto_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 399
    .line 400
    .line 401
    move-result v11

    .line 402
    if-eqz v11, :cond_12

    .line 403
    .line 404
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 405
    .line 406
    .line 407
    move-result-object v11

    .line 408
    check-cast v11, Ljava/util/Map$Entry;

    .line 409
    .line 410
    invoke-interface {v11}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 411
    .line 412
    .line 413
    move-result-object v12

    .line 414
    check-cast v12, Ljava/lang/Number;

    .line 415
    .line 416
    invoke-virtual {v12}, Ljava/lang/Number;->intValue()I

    .line 417
    .line 418
    .line 419
    move-result v14

    .line 420
    invoke-interface {v11}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 421
    .line 422
    .line 423
    move-result-object v11

    .line 424
    move-object v15, v11

    .line 425
    check-cast v15, Ljava/util/List;

    .line 426
    .line 427
    invoke-static {v9, v14}, LS2/b;->h(LS2/b;I)Z

    .line 428
    .line 429
    .line 430
    move-result v16

    .line 431
    invoke-static {v9, v14}, LS2/b;->g(LS2/b;I)Z

    .line 432
    .line 433
    .line 434
    move-result v17

    .line 435
    if-nez v1, :cond_11

    .line 436
    .line 437
    instance-of v11, v15, Ljava/util/Collection;

    .line 438
    .line 439
    if-eqz v11, :cond_e

    .line 440
    .line 441
    invoke-interface {v15}, Ljava/util/Collection;->isEmpty()Z

    .line 442
    .line 443
    .line 444
    move-result v11

    .line 445
    if-eqz v11, :cond_e

    .line 446
    .line 447
    goto :goto_8

    .line 448
    :cond_e
    invoke-interface {v15}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 449
    .line 450
    .line 451
    move-result-object v11

    .line 452
    :cond_f
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 453
    .line 454
    .line 455
    move-result v12

    .line 456
    if-eqz v12, :cond_10

    .line 457
    .line 458
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 459
    .line 460
    .line 461
    move-result-object v12

    .line 462
    check-cast v12, Lh/d$d;

    .line 463
    .line 464
    invoke-static {v9}, LS2/b;->b(LS2/b;)Lr/a;

    .line 465
    .line 466
    .line 467
    move-result-object v13

    .line 468
    invoke-virtual {v12}, Lh/d$d;->b()Ljava/lang/String;

    .line 469
    .line 470
    .line 471
    move-result-object v12

    .line 472
    invoke-virtual {v13, v12}, Lr/a;->a(Ljava/lang/String;)Z

    .line 473
    .line 474
    .line 475
    move-result v12

    .line 476
    if-eqz v12, :cond_f

    .line 477
    .line 478
    goto :goto_9

    .line 479
    :cond_10
    :goto_8
    move/from16 v18, v3

    .line 480
    .line 481
    goto :goto_a

    .line 482
    :cond_11
    :goto_9
    move/from16 v18, v6

    .line 483
    .line 484
    :goto_a
    new-instance v11, LS2/b$d;

    .line 485
    .line 486
    move-object v13, v11

    .line 487
    invoke-direct/range {v13 .. v18}, LS2/b$d;-><init>(ILjava/util/List;ZZZ)V

    .line 488
    .line 489
    .line 490
    invoke-interface {v10, v11}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 491
    .line 492
    .line 493
    goto :goto_7

    .line 494
    :cond_12
    iget-object v4, v0, LS2/b$p;->e:LS2/b;

    .line 495
    .line 496
    new-instance v11, Ljava/util/ArrayList;

    .line 497
    .line 498
    const/16 v9, 0xa

    .line 499
    .line 500
    invoke-static {v5, v9}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 501
    .line 502
    .line 503
    move-result v9

    .line 504
    invoke-direct {v11, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 505
    .line 506
    .line 507
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 508
    .line 509
    .line 510
    move-result-object v5

    .line 511
    :goto_b
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 512
    .line 513
    .line 514
    move-result v9

    .line 515
    if-eqz v9, :cond_15

    .line 516
    .line 517
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 518
    .line 519
    .line 520
    move-result-object v9

    .line 521
    check-cast v9, Lh/d$d;

    .line 522
    .line 523
    new-instance v12, LS2/b$e;

    .line 524
    .line 525
    invoke-virtual {v9}, Lh/d$d;->c()I

    .line 526
    .line 527
    .line 528
    move-result v13

    .line 529
    invoke-static {v4, v13}, LS2/b;->h(LS2/b;I)Z

    .line 530
    .line 531
    .line 532
    move-result v13

    .line 533
    invoke-virtual {v9}, Lh/d$d;->c()I

    .line 534
    .line 535
    .line 536
    move-result v14

    .line 537
    invoke-static {v4, v14}, LS2/b;->g(LS2/b;I)Z

    .line 538
    .line 539
    .line 540
    move-result v14

    .line 541
    if-nez v1, :cond_14

    .line 542
    .line 543
    invoke-static {v4}, LS2/b;->b(LS2/b;)Lr/a;

    .line 544
    .line 545
    .line 546
    move-result-object v15

    .line 547
    invoke-virtual {v9}, Lh/d$d;->b()Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object v3

    .line 551
    invoke-virtual {v15, v3}, Lr/a;->a(Ljava/lang/String;)Z

    .line 552
    .line 553
    .line 554
    move-result v3

    .line 555
    if-eqz v3, :cond_13

    .line 556
    .line 557
    goto :goto_c

    .line 558
    :cond_13
    const/4 v3, 0x0

    .line 559
    goto :goto_d

    .line 560
    :cond_14
    :goto_c
    move v3, v6

    .line 561
    :goto_d
    invoke-direct {v12, v9, v13, v14, v3}, LS2/b$e;-><init>(Lh/d$d;ZZZ)V

    .line 562
    .line 563
    .line 564
    invoke-interface {v11, v12}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 565
    .line 566
    .line 567
    const/4 v3, 0x0

    .line 568
    goto :goto_b

    .line 569
    :cond_15
    new-instance v1, LS2/b$h;

    .line 570
    .line 571
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 572
    .line 573
    .line 574
    move-result v2

    .line 575
    xor-int/2addr v2, v6

    .line 576
    move-object v6, v1

    .line 577
    move-object v9, v10

    .line 578
    move-object v10, v11

    .line 579
    move v11, v2

    .line 580
    invoke-direct/range {v6 .. v11}, LS2/b$h;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Z)V

    .line 581
    .line 582
    .line 583
    return-object v1
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LS2/b$p;->a()LS2/b$h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
