.class public final La8/d;
.super Ljava/lang/Object;
.source "typeEnhancement.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        La8/d$a;,
        La8/d$b;
    }
.end annotation


# instance fields
.field public final a:LV7/c;


# direct methods
.method public constructor <init>(LV7/c;)V
    .locals 1

    .line 1
    const-string v0, "javaResolverSettings"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, La8/d;->a:LV7/c;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic c(La8/d;LA8/O;Lkotlin/jvm/functions/Function1;ILa8/o;ZZILjava/lang/Object;)La8/d$b;
    .locals 9

    .line 1
    and-int/lit8 v0, p7, 0x8

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move v7, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move v7, p5

    .line 9
    :goto_0
    and-int/lit8 v0, p7, 0x10

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    move v8, v1

    .line 14
    goto :goto_1

    .line 15
    :cond_1
    move v8, p6

    .line 16
    :goto_1
    move-object v2, p0

    .line 17
    move-object v3, p1

    .line 18
    move-object v4, p2

    .line 19
    move v5, p3

    .line 20
    move-object v6, p4

    .line 21
    invoke-virtual/range {v2 .. v8}, La8/d;->b(LA8/O;Lkotlin/jvm/functions/Function1;ILa8/o;ZZ)La8/d$b;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method


# virtual methods
.method public final a(LA8/G;Lkotlin/jvm/functions/Function1;Z)LA8/G;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LA8/G;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "La8/e;",
            ">;Z)",
            "LA8/G;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "qualifiers"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LA8/G;->M0()LA8/w0;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-virtual {p0, p1, p2, v0, p3}, La8/d;->d(LA8/w0;Lkotlin/jvm/functions/Function1;IZ)La8/d$a;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, La8/d$a;->b()LA8/G;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public final b(LA8/O;Lkotlin/jvm/functions/Function1;ILa8/o;ZZ)La8/d$b;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LA8/O;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "La8/e;",
            ">;I",
            "La8/o;",
            "ZZ)",
            "La8/d$b;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    move/from16 v3, p6

    .line 8
    .line 9
    invoke-static/range {p4 .. p4}, La8/p;->a(La8/o;)Z

    .line 10
    .line 11
    .line 12
    move-result v4

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x1

    .line 15
    if-eqz v3, :cond_1

    .line 16
    .line 17
    if-nez p5, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v7, v5

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    :goto_0
    move v7, v6

    .line 23
    :goto_1
    const/4 v8, 0x0

    .line 24
    if-nez v4, :cond_2

    .line 25
    .line 26
    invoke-virtual/range {p1 .. p1}, LA8/G;->H0()Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    if-eqz v4, :cond_2

    .line 35
    .line 36
    new-instance v1, La8/d$b;

    .line 37
    .line 38
    invoke-direct {v1, v8, v6, v5}, La8/d$b;-><init>(LA8/O;IZ)V

    .line 39
    .line 40
    .line 41
    return-object v1

    .line 42
    :cond_2
    invoke-virtual/range {p1 .. p1}, LA8/G;->J0()LA8/h0;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-interface {v4}, LA8/h0;->r()LJ7/h;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    if-nez v4, :cond_3

    .line 51
    .line 52
    new-instance v1, La8/d$b;

    .line 53
    .line 54
    invoke-direct {v1, v8, v6, v5}, La8/d$b;-><init>(LA8/O;IZ)V

    .line 55
    .line 56
    .line 57
    return-object v1

    .line 58
    :cond_3
    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    .line 60
    .line 61
    move-result-object v9

    .line 62
    invoke-interface {v1, v9}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v9

    .line 66
    check-cast v9, La8/e;

    .line 67
    .line 68
    invoke-static {v4, v9, v2}, La8/r;->b(LJ7/h;La8/e;La8/o;)LJ7/h;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-static {v9, v2}, La8/r;->d(La8/e;La8/o;)Ljava/lang/Boolean;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    if-eqz v4, :cond_5

    .line 77
    .line 78
    invoke-interface {v4}, LJ7/h;->h()LA8/h0;

    .line 79
    .line 80
    .line 81
    move-result-object v10

    .line 82
    if-nez v10, :cond_4

    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_4
    :goto_2
    move-object v12, v10

    .line 86
    goto :goto_4

    .line 87
    :cond_5
    :goto_3
    invoke-virtual/range {p1 .. p1}, LA8/G;->J0()LA8/h0;

    .line 88
    .line 89
    .line 90
    move-result-object v10

    .line 91
    goto :goto_2

    .line 92
    :goto_4
    invoke-static {v12}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    add-int/lit8 v10, p3, 0x1

    .line 96
    .line 97
    invoke-virtual/range {p1 .. p1}, LA8/G;->H0()Ljava/util/List;

    .line 98
    .line 99
    .line 100
    move-result-object v11

    .line 101
    invoke-interface {v12}, LA8/h0;->getParameters()Ljava/util/List;

    .line 102
    .line 103
    .line 104
    move-result-object v13

    .line 105
    const-string v14, "getParameters(...)"

    .line 106
    .line 107
    invoke-static {v13, v14}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 111
    .line 112
    .line 113
    move-result-object v14

    .line 114
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 115
    .line 116
    .line 117
    move-result-object v15

    .line 118
    new-instance v6, Ljava/util/ArrayList;

    .line 119
    .line 120
    const/16 v5, 0xa

    .line 121
    .line 122
    invoke-static {v11, v5}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 123
    .line 124
    .line 125
    move-result v11

    .line 126
    invoke-static {v13, v5}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 127
    .line 128
    .line 129
    move-result v13

    .line 130
    invoke-static {v11, v13}, Ljava/lang/Math;->min(II)I

    .line 131
    .line 132
    .line 133
    move-result v11

    .line 134
    invoke-direct {v6, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 135
    .line 136
    .line 137
    :goto_5
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    .line 138
    .line 139
    .line 140
    move-result v11

    .line 141
    if-eqz v11, :cond_c

    .line 142
    .line 143
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    .line 144
    .line 145
    .line 146
    move-result v11

    .line 147
    if-eqz v11, :cond_c

    .line 148
    .line 149
    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v11

    .line 153
    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v13

    .line 157
    check-cast v13, LJ7/g0;

    .line 158
    .line 159
    check-cast v11, LA8/l0;

    .line 160
    .line 161
    if-nez v7, :cond_6

    .line 162
    .line 163
    new-instance v5, La8/d$a;

    .line 164
    .line 165
    move/from16 p5, v7

    .line 166
    .line 167
    const/4 v7, 0x0

    .line 168
    invoke-direct {v5, v8, v7}, La8/d$a;-><init>(LA8/G;I)V

    .line 169
    .line 170
    .line 171
    goto :goto_6

    .line 172
    :cond_6
    move/from16 p5, v7

    .line 173
    .line 174
    invoke-interface {v11}, LA8/l0;->b()Z

    .line 175
    .line 176
    .line 177
    move-result v5

    .line 178
    if-nez v5, :cond_7

    .line 179
    .line 180
    invoke-interface {v11}, LA8/l0;->getType()LA8/G;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    invoke-virtual {v5}, LA8/G;->M0()LA8/w0;

    .line 185
    .line 186
    .line 187
    move-result-object v5

    .line 188
    invoke-virtual {v0, v5, v1, v10, v3}, La8/d;->d(LA8/w0;Lkotlin/jvm/functions/Function1;IZ)La8/d$a;

    .line 189
    .line 190
    .line 191
    move-result-object v5

    .line 192
    goto :goto_6

    .line 193
    :cond_7
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 194
    .line 195
    .line 196
    move-result-object v5

    .line 197
    invoke-interface {v1, v5}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v5

    .line 201
    check-cast v5, La8/e;

    .line 202
    .line 203
    invoke-virtual {v5}, La8/e;->d()La8/h;

    .line 204
    .line 205
    .line 206
    move-result-object v5

    .line 207
    sget-object v7, La8/h;->FORCE_FLEXIBILITY:La8/h;

    .line 208
    .line 209
    if-ne v5, v7, :cond_8

    .line 210
    .line 211
    invoke-interface {v11}, LA8/l0;->getType()LA8/G;

    .line 212
    .line 213
    .line 214
    move-result-object v5

    .line 215
    invoke-virtual {v5}, LA8/G;->M0()LA8/w0;

    .line 216
    .line 217
    .line 218
    move-result-object v5

    .line 219
    new-instance v7, La8/d$a;

    .line 220
    .line 221
    invoke-static {v5}, LA8/D;->c(LA8/G;)LA8/O;

    .line 222
    .line 223
    .line 224
    move-result-object v8

    .line 225
    const/4 v1, 0x0

    .line 226
    invoke-virtual {v8, v1}, LA8/O;->Q0(Z)LA8/O;

    .line 227
    .line 228
    .line 229
    move-result-object v8

    .line 230
    invoke-static {v5}, LA8/D;->d(LA8/G;)LA8/O;

    .line 231
    .line 232
    .line 233
    move-result-object v1

    .line 234
    const/4 v5, 0x1

    .line 235
    invoke-virtual {v1, v5}, LA8/O;->Q0(Z)LA8/O;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    invoke-static {v8, v1}, LA8/H;->d(LA8/O;LA8/O;)LA8/w0;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    invoke-direct {v7, v1, v5}, La8/d$a;-><init>(LA8/G;I)V

    .line 244
    .line 245
    .line 246
    move-object v5, v7

    .line 247
    goto :goto_6

    .line 248
    :cond_8
    const/4 v5, 0x1

    .line 249
    new-instance v1, La8/d$a;

    .line 250
    .line 251
    const/4 v7, 0x0

    .line 252
    invoke-direct {v1, v7, v5}, La8/d$a;-><init>(LA8/G;I)V

    .line 253
    .line 254
    .line 255
    move-object v5, v1

    .line 256
    :goto_6
    invoke-virtual {v5}, La8/d$a;->a()I

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    add-int/2addr v10, v1

    .line 261
    invoke-virtual {v5}, La8/d$a;->b()LA8/G;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    const-string v7, "getProjectionKind(...)"

    .line 266
    .line 267
    if-eqz v1, :cond_9

    .line 268
    .line 269
    invoke-virtual {v5}, La8/d$a;->b()LA8/G;

    .line 270
    .line 271
    .line 272
    move-result-object v1

    .line 273
    invoke-interface {v11}, LA8/l0;->a()LA8/x0;

    .line 274
    .line 275
    .line 276
    move-result-object v5

    .line 277
    invoke-static {v5, v7}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    invoke-static {v1, v5, v13}, LF8/a;->f(LA8/G;LA8/x0;LJ7/g0;)LA8/l0;

    .line 281
    .line 282
    .line 283
    move-result-object v7

    .line 284
    goto :goto_7

    .line 285
    :cond_9
    if-eqz v4, :cond_a

    .line 286
    .line 287
    invoke-interface {v11}, LA8/l0;->b()Z

    .line 288
    .line 289
    .line 290
    move-result v1

    .line 291
    if-nez v1, :cond_a

    .line 292
    .line 293
    invoke-interface {v11}, LA8/l0;->getType()LA8/G;

    .line 294
    .line 295
    .line 296
    move-result-object v1

    .line 297
    const-string v5, "getType(...)"

    .line 298
    .line 299
    invoke-static {v1, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    invoke-interface {v11}, LA8/l0;->a()LA8/x0;

    .line 303
    .line 304
    .line 305
    move-result-object v5

    .line 306
    invoke-static {v5, v7}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    invoke-static {v1, v5, v13}, LF8/a;->f(LA8/G;LA8/x0;LJ7/g0;)LA8/l0;

    .line 310
    .line 311
    .line 312
    move-result-object v7

    .line 313
    goto :goto_7

    .line 314
    :cond_a
    if-eqz v4, :cond_b

    .line 315
    .line 316
    invoke-static {v13}, LA8/t0;->s(LJ7/g0;)LA8/l0;

    .line 317
    .line 318
    .line 319
    move-result-object v7

    .line 320
    goto :goto_7

    .line 321
    :cond_b
    const/4 v7, 0x0

    .line 322
    :goto_7
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    move-object/from16 v1, p2

    .line 326
    .line 327
    move/from16 v7, p5

    .line 328
    .line 329
    const/16 v5, 0xa

    .line 330
    .line 331
    const/4 v8, 0x0

    .line 332
    goto/16 :goto_5

    .line 333
    .line 334
    :cond_c
    sub-int v10, v10, p3

    .line 335
    .line 336
    if-nez v4, :cond_e

    .line 337
    .line 338
    if-nez v2, :cond_e

    .line 339
    .line 340
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 341
    .line 342
    .line 343
    move-result v1

    .line 344
    if-eqz v1, :cond_d

    .line 345
    .line 346
    goto :goto_9

    .line 347
    :cond_d
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 348
    .line 349
    .line 350
    move-result-object v1

    .line 351
    :goto_8
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 352
    .line 353
    .line 354
    move-result v3

    .line 355
    if-eqz v3, :cond_f

    .line 356
    .line 357
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move-result-object v3

    .line 361
    check-cast v3, LA8/l0;

    .line 362
    .line 363
    if-nez v3, :cond_e

    .line 364
    .line 365
    goto :goto_8

    .line 366
    :cond_e
    const/4 v7, 0x0

    .line 367
    goto :goto_a

    .line 368
    :cond_f
    :goto_9
    new-instance v1, La8/d$b;

    .line 369
    .line 370
    const/4 v2, 0x0

    .line 371
    const/4 v7, 0x0

    .line 372
    invoke-direct {v1, v7, v10, v2}, La8/d$b;-><init>(LA8/O;IZ)V

    .line 373
    .line 374
    .line 375
    return-object v1

    .line 376
    :goto_a
    invoke-virtual/range {p1 .. p1}, LA8/G;->getAnnotations()LK7/g;

    .line 377
    .line 378
    .line 379
    move-result-object v1

    .line 380
    invoke-static {}, La8/r;->c()La8/c;

    .line 381
    .line 382
    .line 383
    move-result-object v3

    .line 384
    if-eqz v4, :cond_10

    .line 385
    .line 386
    goto :goto_b

    .line 387
    :cond_10
    move-object v3, v7

    .line 388
    :goto_b
    invoke-static {}, La8/r;->g()LK7/g;

    .line 389
    .line 390
    .line 391
    move-result-object v4

    .line 392
    if-eqz v2, :cond_11

    .line 393
    .line 394
    move-object v8, v4

    .line 395
    goto :goto_c

    .line 396
    :cond_11
    move-object v8, v7

    .line 397
    :goto_c
    const/4 v4, 0x3

    .line 398
    new-array v4, v4, [LK7/g;

    .line 399
    .line 400
    const/4 v5, 0x0

    .line 401
    aput-object v1, v4, v5

    .line 402
    .line 403
    const/4 v1, 0x1

    .line 404
    aput-object v3, v4, v1

    .line 405
    .line 406
    const/4 v3, 0x2

    .line 407
    aput-object v8, v4, v3

    .line 408
    .line 409
    invoke-static {v4}, Lf7/q;->r([Ljava/lang/Object;)Ljava/util/List;

    .line 410
    .line 411
    .line 412
    move-result-object v3

    .line 413
    invoke-static {v3}, La8/r;->a(Ljava/util/List;)LK7/g;

    .line 414
    .line 415
    .line 416
    move-result-object v3

    .line 417
    invoke-static {v3}, LA8/e0;->b(LK7/g;)LA8/d0;

    .line 418
    .line 419
    .line 420
    move-result-object v11

    .line 421
    invoke-virtual/range {p1 .. p1}, LA8/G;->H0()Ljava/util/List;

    .line 422
    .line 423
    .line 424
    move-result-object v3

    .line 425
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 426
    .line 427
    .line 428
    move-result-object v4

    .line 429
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 430
    .line 431
    .line 432
    move-result-object v7

    .line 433
    new-instance v13, Ljava/util/ArrayList;

    .line 434
    .line 435
    const/16 v8, 0xa

    .line 436
    .line 437
    invoke-static {v6, v8}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 438
    .line 439
    .line 440
    move-result v6

    .line 441
    invoke-static {v3, v8}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 442
    .line 443
    .line 444
    move-result v3

    .line 445
    invoke-static {v6, v3}, Ljava/lang/Math;->min(II)I

    .line 446
    .line 447
    .line 448
    move-result v3

    .line 449
    invoke-direct {v13, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 450
    .line 451
    .line 452
    :goto_d
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 453
    .line 454
    .line 455
    move-result v3

    .line 456
    if-eqz v3, :cond_13

    .line 457
    .line 458
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 459
    .line 460
    .line 461
    move-result v3

    .line 462
    if-eqz v3, :cond_13

    .line 463
    .line 464
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    move-result-object v3

    .line 468
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 469
    .line 470
    .line 471
    move-result-object v6

    .line 472
    check-cast v6, LA8/l0;

    .line 473
    .line 474
    check-cast v3, LA8/l0;

    .line 475
    .line 476
    if-nez v3, :cond_12

    .line 477
    .line 478
    goto :goto_e

    .line 479
    :cond_12
    move-object v6, v3

    .line 480
    :goto_e
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 481
    .line 482
    .line 483
    goto :goto_d

    .line 484
    :cond_13
    if-eqz v2, :cond_14

    .line 485
    .line 486
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 487
    .line 488
    .line 489
    move-result v3

    .line 490
    :goto_f
    move v14, v3

    .line 491
    goto :goto_10

    .line 492
    :cond_14
    invoke-virtual/range {p1 .. p1}, LA8/G;->K0()Z

    .line 493
    .line 494
    .line 495
    move-result v3

    .line 496
    goto :goto_f

    .line 497
    :goto_10
    const/16 v16, 0x10

    .line 498
    .line 499
    const/16 v17, 0x0

    .line 500
    .line 501
    const/4 v15, 0x0

    .line 502
    invoke-static/range {v11 .. v17}, LA8/H;->j(LA8/d0;LA8/h0;Ljava/util/List;ZLB8/g;ILjava/lang/Object;)LA8/O;

    .line 503
    .line 504
    .line 505
    move-result-object v3

    .line 506
    invoke-virtual {v9}, La8/e;->b()Z

    .line 507
    .line 508
    .line 509
    move-result v4

    .line 510
    if-eqz v4, :cond_15

    .line 511
    .line 512
    invoke-virtual {v0, v3}, La8/d;->e(LA8/O;)LA8/O;

    .line 513
    .line 514
    .line 515
    move-result-object v3

    .line 516
    :cond_15
    if-eqz v2, :cond_16

    .line 517
    .line 518
    invoke-virtual {v9}, La8/e;->e()Z

    .line 519
    .line 520
    .line 521
    move-result v2

    .line 522
    if-eqz v2, :cond_16

    .line 523
    .line 524
    move v5, v1

    .line 525
    :cond_16
    new-instance v1, La8/d$b;

    .line 526
    .line 527
    invoke-direct {v1, v3, v10, v5}, La8/d$b;-><init>(LA8/O;IZ)V

    .line 528
    .line 529
    .line 530
    return-object v1
.end method

.method public final d(LA8/w0;Lkotlin/jvm/functions/Function1;IZ)La8/d$a;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LA8/w0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "La8/e;",
            ">;IZ)",
            "La8/d$a;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, LA8/I;->a(LA8/G;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    new-instance p1, La8/d$a;

    .line 9
    .line 10
    const/4 p2, 0x1

    .line 11
    invoke-direct {p1, v1, p2}, La8/d$a;-><init>(LA8/G;I)V

    .line 12
    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_0
    instance-of v0, p1, LA8/A;

    .line 16
    .line 17
    if-eqz v0, :cond_c

    .line 18
    .line 19
    instance-of v0, p1, LA8/N;

    .line 20
    .line 21
    move-object v9, p1

    .line 22
    check-cast v9, LA8/A;

    .line 23
    .line 24
    invoke-virtual {v9}, LA8/A;->R0()LA8/O;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    sget-object v6, La8/o;->FLEXIBLE_LOWER:La8/o;

    .line 29
    .line 30
    move-object v2, p0

    .line 31
    move-object v4, p2

    .line 32
    move v5, p3

    .line 33
    move v7, v0

    .line 34
    move v8, p4

    .line 35
    invoke-virtual/range {v2 .. v8}, La8/d;->b(LA8/O;Lkotlin/jvm/functions/Function1;ILa8/o;ZZ)La8/d$b;

    .line 36
    .line 37
    .line 38
    move-result-object v10

    .line 39
    invoke-virtual {v9}, LA8/A;->S0()LA8/O;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    sget-object v6, La8/o;->FLEXIBLE_UPPER:La8/o;

    .line 44
    .line 45
    invoke-virtual/range {v2 .. v8}, La8/d;->b(LA8/O;Lkotlin/jvm/functions/Function1;ILa8/o;ZZ)La8/d$b;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-virtual {v10}, La8/d$b;->b()I

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2}, La8/d$b;->b()I

    .line 53
    .line 54
    .line 55
    invoke-virtual {v10}, La8/d$b;->c()LA8/O;

    .line 56
    .line 57
    .line 58
    move-result-object p3

    .line 59
    if-nez p3, :cond_1

    .line 60
    .line 61
    invoke-virtual {p2}, La8/d$b;->c()LA8/O;

    .line 62
    .line 63
    .line 64
    move-result-object p3

    .line 65
    if-nez p3, :cond_1

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    invoke-virtual {v10}, La8/d$b;->a()Z

    .line 69
    .line 70
    .line 71
    move-result p3

    .line 72
    if-nez p3, :cond_8

    .line 73
    .line 74
    invoke-virtual {p2}, La8/d$b;->a()Z

    .line 75
    .line 76
    .line 77
    move-result p3

    .line 78
    if-eqz p3, :cond_2

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    if-eqz v0, :cond_5

    .line 82
    .line 83
    new-instance v1, LX7/h;

    .line 84
    .line 85
    invoke-virtual {v10}, La8/d$b;->c()LA8/O;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    if-nez p1, :cond_3

    .line 90
    .line 91
    invoke-virtual {v9}, LA8/A;->R0()LA8/O;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    :cond_3
    invoke-virtual {p2}, La8/d$b;->c()LA8/O;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    if-nez p2, :cond_4

    .line 100
    .line 101
    invoke-virtual {v9}, LA8/A;->S0()LA8/O;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    :cond_4
    invoke-direct {v1, p1, p2}, LX7/h;-><init>(LA8/O;LA8/O;)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_5
    invoke-virtual {v10}, La8/d$b;->c()LA8/O;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    if-nez p1, :cond_6

    .line 114
    .line 115
    invoke-virtual {v9}, LA8/A;->R0()LA8/O;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    :cond_6
    invoke-virtual {p2}, La8/d$b;->c()LA8/O;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    if-nez p2, :cond_7

    .line 124
    .line 125
    invoke-virtual {v9}, LA8/A;->S0()LA8/O;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    :cond_7
    invoke-static {p1, p2}, LA8/H;->d(LA8/O;LA8/O;)LA8/w0;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    goto :goto_1

    .line 134
    :cond_8
    :goto_0
    invoke-virtual {p2}, La8/d$b;->c()LA8/O;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    if-eqz p2, :cond_a

    .line 139
    .line 140
    invoke-virtual {v10}, La8/d$b;->c()LA8/O;

    .line 141
    .line 142
    .line 143
    move-result-object p3

    .line 144
    if-nez p3, :cond_9

    .line 145
    .line 146
    move-object p3, p2

    .line 147
    :cond_9
    invoke-static {p3, p2}, LA8/H;->d(LA8/O;LA8/O;)LA8/w0;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    if-nez p2, :cond_b

    .line 152
    .line 153
    :cond_a
    invoke-virtual {v10}, La8/d$b;->c()LA8/O;

    .line 154
    .line 155
    .line 156
    move-result-object p2

    .line 157
    invoke-static {p2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    :cond_b
    invoke-static {p1, p2}, LA8/v0;->d(LA8/w0;LA8/G;)LA8/w0;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    :goto_1
    new-instance p1, La8/d$a;

    .line 165
    .line 166
    invoke-virtual {v10}, La8/d$b;->b()I

    .line 167
    .line 168
    .line 169
    move-result p2

    .line 170
    invoke-direct {p1, v1, p2}, La8/d$a;-><init>(LA8/G;I)V

    .line 171
    .line 172
    .line 173
    goto :goto_3

    .line 174
    :cond_c
    instance-of v0, p1, LA8/O;

    .line 175
    .line 176
    if-eqz v0, :cond_e

    .line 177
    .line 178
    move-object v2, p1

    .line 179
    check-cast v2, LA8/O;

    .line 180
    .line 181
    sget-object v5, La8/o;->INFLEXIBLE:La8/o;

    .line 182
    .line 183
    const/16 v8, 0x8

    .line 184
    .line 185
    const/4 v9, 0x0

    .line 186
    const/4 v6, 0x0

    .line 187
    move-object v1, p0

    .line 188
    move-object v3, p2

    .line 189
    move v4, p3

    .line 190
    move v7, p4

    .line 191
    invoke-static/range {v1 .. v9}, La8/d;->c(La8/d;LA8/O;Lkotlin/jvm/functions/Function1;ILa8/o;ZZILjava/lang/Object;)La8/d$b;

    .line 192
    .line 193
    .line 194
    move-result-object p2

    .line 195
    new-instance p3, La8/d$a;

    .line 196
    .line 197
    invoke-virtual {p2}, La8/d$b;->a()Z

    .line 198
    .line 199
    .line 200
    move-result p4

    .line 201
    if-eqz p4, :cond_d

    .line 202
    .line 203
    invoke-virtual {p2}, La8/d$b;->c()LA8/O;

    .line 204
    .line 205
    .line 206
    move-result-object p4

    .line 207
    invoke-static {p1, p4}, LA8/v0;->d(LA8/w0;LA8/G;)LA8/w0;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    goto :goto_2

    .line 212
    :cond_d
    invoke-virtual {p2}, La8/d$b;->c()LA8/O;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    :goto_2
    invoke-virtual {p2}, La8/d$b;->b()I

    .line 217
    .line 218
    .line 219
    move-result p2

    .line 220
    invoke-direct {p3, p1, p2}, La8/d$a;-><init>(LA8/G;I)V

    .line 221
    .line 222
    .line 223
    move-object p1, p3

    .line 224
    :goto_3
    return-object p1

    .line 225
    :cond_e
    new-instance p1, Le7/l;

    .line 226
    .line 227
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 228
    .line 229
    .line 230
    throw p1
.end method

.method public final e(LA8/O;)LA8/O;
    .locals 1

    .line 1
    iget-object v0, p0, La8/d;->a:LV7/c;

    .line 2
    .line 3
    invoke-interface {v0}, LV7/c;->a()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    invoke-static {p1, v0}, LA8/T;->h(LA8/O;Z)LA8/O;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance v0, La8/g;

    .line 16
    .line 17
    invoke-direct {v0, p1}, La8/g;-><init>(LA8/O;)V

    .line 18
    .line 19
    .line 20
    move-object p1, v0

    .line 21
    :goto_0
    return-object p1
.end method
