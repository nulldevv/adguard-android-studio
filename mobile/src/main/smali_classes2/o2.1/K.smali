.class public final Lo2/K;
.super Ljava/lang/Object;
.source "HttpsFilteredWebsitesCatalog.kt"

# interfaces
.implements Lo2/G0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo2/K$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001:\u0001\u0008B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lo2/K;",
        "Lo2/G0;",
        "LJ/i;",
        "httpsFilteringManager",
        "<init>",
        "(LJ/i;)V",
        "",
        "Lo2/y0;",
        "a",
        "()Ljava/util/List;",
        "e",
        "LJ/i;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final e:LJ/i;


# direct methods
.method public constructor <init>(LJ/i;)V
    .locals 1

    .line 1
    const-string v0, "httpsFilteringManager"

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
    iput-object p1, p0, Lo2/K;->e:LJ/i;

    .line 10
    .line 11
    return-void
.end method

.method public static final synthetic c(Lo2/K;)LJ/i;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/K;->e:LJ/i;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 59
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lo2/y0;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v12, Lo2/K$k;

    .line 4
    .line 5
    invoke-direct {v12, v0}, Lo2/K$k;-><init>(Lo2/K;)V

    .line 6
    .line 7
    .line 8
    new-instance v13, Lo2/K$j;

    .line 9
    .line 10
    invoke-direct {v13, v0}, Lo2/K$j;-><init>(Lo2/K;)V

    .line 11
    .line 12
    .line 13
    new-instance v1, Lo2/A0$d;

    .line 14
    .line 15
    sget-object v2, Lo2/K0;->HttpsFilteringEnabled:Lo2/K0;

    .line 16
    .line 17
    invoke-direct {v1, v2}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 18
    .line 19
    .line 20
    new-instance v2, Lo2/A0$d;

    .line 21
    .line 22
    sget-object v3, Lo2/K0;->NetworkHttpsFiltering:Lo2/K0;

    .line 23
    .line 24
    invoke-direct {v2, v3}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 25
    .line 26
    .line 27
    filled-new-array {v1, v2}, [Lo2/A0$d;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v1}, Lf7/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 32
    .line 33
    .line 34
    move-result-object v14

    .line 35
    new-instance v1, Lo2/A0$d;

    .line 36
    .line 37
    sget-object v15, Lo2/K0;->HttpsFilteredWebsitesExclusions:Lo2/K0;

    .line 38
    .line 39
    invoke-direct {v1, v15}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 40
    .line 41
    .line 42
    invoke-static {v1}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 43
    .line 44
    .line 45
    move-result-object v27

    .line 46
    new-instance v11, Lo2/A0$d;

    .line 47
    .line 48
    sget-object v1, Lo2/K0;->HttpsFilteredWebsitesFilterWithEvCertificate:Lo2/K0;

    .line 49
    .line 50
    invoke-direct {v11, v1}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 51
    .line 52
    .line 53
    sget-object v41, Lo2/u0;->a:Lo2/u0;

    .line 54
    .line 55
    invoke-virtual/range {v41 .. v41}, Lo2/u0;->h()Lo2/v0;

    .line 56
    .line 57
    .line 58
    move-result-object v30

    .line 59
    new-instance v10, Lo2/F0$g;

    .line 60
    .line 61
    sget v1, Le/l;->Pe:I

    .line 62
    .line 63
    const/4 v9, 0x0

    .line 64
    const/4 v8, 0x2

    .line 65
    invoke-direct {v10, v1, v9, v8, v9}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 66
    .line 67
    .line 68
    new-instance v7, Lo2/F0$g;

    .line 69
    .line 70
    sget v1, Le/l;->Oe:I

    .line 71
    .line 72
    invoke-direct {v7, v1, v9, v8, v9}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 73
    .line 74
    .line 75
    new-instance v37, Lo2/p0;

    .line 76
    .line 77
    sget-object v6, Lz1/p;->HttpsFilteringEnabled:Lz1/p;

    .line 78
    .line 79
    sget-object v1, Lz1/p;->FilterWithEvCertificate:Lz1/p;

    .line 80
    .line 81
    filled-new-array {v6, v1}, [Lz1/p;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-static {v1}, Lf7/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 86
    .line 87
    .line 88
    move-result-object v16

    .line 89
    const/16 v17, 0x9b

    .line 90
    .line 91
    const/16 v18, 0x0

    .line 92
    .line 93
    const/4 v2, 0x0

    .line 94
    const/4 v3, 0x0

    .line 95
    const/4 v5, 0x0

    .line 96
    const/16 v19, 0x0

    .line 97
    .line 98
    const/16 v20, 0x0

    .line 99
    .line 100
    move-object/from16 v1, v37

    .line 101
    .line 102
    move-object v4, v12

    .line 103
    move-object/from16 v42, v6

    .line 104
    .line 105
    move-object/from16 v6, v19

    .line 106
    .line 107
    move-object/from16 v19, v7

    .line 108
    .line 109
    move-object v7, v14

    .line 110
    move-object/from16 v8, v16

    .line 111
    .line 112
    move-object/from16 v9, v20

    .line 113
    .line 114
    move-object/from16 v16, v10

    .line 115
    .line 116
    move/from16 v10, v17

    .line 117
    .line 118
    move-object/from16 v17, v11

    .line 119
    .line 120
    move-object/from16 v11, v18

    .line 121
    .line 122
    invoke-direct/range {v1 .. v11}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 123
    .line 124
    .line 125
    new-instance v1, Lo2/K$b;

    .line 126
    .line 127
    invoke-direct {v1, v0}, Lo2/K$b;-><init>(Lo2/K;)V

    .line 128
    .line 129
    .line 130
    new-instance v2, Lo2/K$c;

    .line 131
    .line 132
    invoke-direct {v2, v0}, Lo2/K$c;-><init>(Lo2/K;)V

    .line 133
    .line 134
    .line 135
    invoke-static {v1, v2}, Lo2/M0;->b(Lt7/a;Lkotlin/jvm/functions/Function1;)Lo2/t0$g;

    .line 136
    .line 137
    .line 138
    move-result-object v36

    .line 139
    new-instance v11, Lo2/y0;

    .line 140
    .line 141
    const/16 v39, 0x270

    .line 142
    .line 143
    const/16 v40, 0x0

    .line 144
    .line 145
    const/16 v33, 0x0

    .line 146
    .line 147
    const/16 v34, 0x0

    .line 148
    .line 149
    const/16 v35, 0x0

    .line 150
    .line 151
    const/16 v38, 0x0

    .line 152
    .line 153
    move-object/from16 v28, v11

    .line 154
    .line 155
    move-object/from16 v29, v17

    .line 156
    .line 157
    move-object/from16 v31, v16

    .line 158
    .line 159
    move-object/from16 v32, v19

    .line 160
    .line 161
    invoke-direct/range {v28 .. v40}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 162
    .line 163
    .line 164
    new-instance v10, Lo2/A0$d;

    .line 165
    .line 166
    invoke-direct {v10, v15}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual/range {v41 .. v41}, Lo2/u0;->h()Lo2/v0;

    .line 170
    .line 171
    .line 172
    move-result-object v47

    .line 173
    new-instance v15, Lo2/F0$g;

    .line 174
    .line 175
    sget v1, Le/l;->Ne:I

    .line 176
    .line 177
    const/4 v8, 0x2

    .line 178
    const/4 v9, 0x0

    .line 179
    invoke-direct {v15, v1, v9, v8, v9}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 180
    .line 181
    .line 182
    new-instance v7, Lo2/F0$g;

    .line 183
    .line 184
    sget v1, Le/l;->Me:I

    .line 185
    .line 186
    invoke-direct {v7, v1, v9, v8, v9}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 187
    .line 188
    .line 189
    new-instance v54, Lo2/p0;

    .line 190
    .line 191
    sget-object v6, Lz1/p;->HttpsFilteringMode:Lz1/p;

    .line 192
    .line 193
    move-object/from16 v1, v42

    .line 194
    .line 195
    filled-new-array {v1, v6}, [Lz1/p;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    invoke-static {v1}, Lf7/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 200
    .line 201
    .line 202
    move-result-object v16

    .line 203
    const/16 v17, 0x9b

    .line 204
    .line 205
    const/4 v2, 0x0

    .line 206
    const/16 v19, 0x0

    .line 207
    .line 208
    move-object/from16 v1, v54

    .line 209
    .line 210
    move-object v12, v6

    .line 211
    move-object/from16 v6, v19

    .line 212
    .line 213
    move-object/from16 v19, v7

    .line 214
    .line 215
    move-object v7, v14

    .line 216
    move v14, v8

    .line 217
    move-object/from16 v8, v16

    .line 218
    .line 219
    move-object/from16 v9, v20

    .line 220
    .line 221
    move-object/from16 v16, v10

    .line 222
    .line 223
    move/from16 v10, v17

    .line 224
    .line 225
    move-object/from16 v58, v11

    .line 226
    .line 227
    move-object/from16 v11, v18

    .line 228
    .line 229
    invoke-direct/range {v1 .. v11}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 230
    .line 231
    .line 232
    new-instance v1, Lo2/K$d;

    .line 233
    .line 234
    invoke-direct {v1, v13}, Lo2/K$d;-><init>(Lt7/a;)V

    .line 235
    .line 236
    .line 237
    new-instance v2, Lo2/K$e;

    .line 238
    .line 239
    invoke-direct {v2, v0}, Lo2/K$e;-><init>(Lo2/K;)V

    .line 240
    .line 241
    .line 242
    invoke-static {v1, v2}, Lo2/M0;->b(Lt7/a;Lkotlin/jvm/functions/Function1;)Lo2/t0$g;

    .line 243
    .line 244
    .line 245
    move-result-object v53

    .line 246
    new-instance v1, Lo2/y0;

    .line 247
    .line 248
    const/16 v56, 0x270

    .line 249
    .line 250
    const/16 v57, 0x0

    .line 251
    .line 252
    const/16 v50, 0x0

    .line 253
    .line 254
    const/16 v51, 0x0

    .line 255
    .line 256
    const/16 v52, 0x0

    .line 257
    .line 258
    const/16 v55, 0x0

    .line 259
    .line 260
    move-object/from16 v45, v1

    .line 261
    .line 262
    move-object/from16 v46, v16

    .line 263
    .line 264
    move-object/from16 v48, v15

    .line 265
    .line 266
    move-object/from16 v49, v19

    .line 267
    .line 268
    invoke-direct/range {v45 .. v57}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 269
    .line 270
    .line 271
    new-instance v2, Lo2/A0$d;

    .line 272
    .line 273
    sget-object v3, Lo2/K0;->HttpsFilteredWebsitesAllowlist:Lo2/K0;

    .line 274
    .line 275
    invoke-direct {v2, v3}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 276
    .line 277
    .line 278
    invoke-virtual/range {v41 .. v41}, Lo2/u0;->h()Lo2/v0;

    .line 279
    .line 280
    .line 281
    move-result-object v30

    .line 282
    new-instance v3, Lo2/F0$g;

    .line 283
    .line 284
    sget v4, Le/l;->Je:I

    .line 285
    .line 286
    const/4 v5, 0x0

    .line 287
    invoke-direct {v3, v4, v5, v14, v5}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 288
    .line 289
    .line 290
    new-instance v4, Lo2/F0$g;

    .line 291
    .line 292
    sget v6, Le/l;->Ie:I

    .line 293
    .line 294
    invoke-direct {v4, v6, v5, v14, v5}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 295
    .line 296
    .line 297
    new-instance v37, Lo2/p0;

    .line 298
    .line 299
    new-instance v6, Lo2/K$f;

    .line 300
    .line 301
    invoke-direct {v6, v13}, Lo2/K$f;-><init>(Lt7/a;)V

    .line 302
    .line 303
    .line 304
    invoke-static {v12}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 305
    .line 306
    .line 307
    move-result-object v23

    .line 308
    const/16 v25, 0x8f

    .line 309
    .line 310
    const/16 v26, 0x0

    .line 311
    .line 312
    const/16 v17, 0x0

    .line 313
    .line 314
    const/16 v19, 0x0

    .line 315
    .line 316
    const/16 v24, 0x0

    .line 317
    .line 318
    move-object/from16 v16, v37

    .line 319
    .line 320
    move-object/from16 v21, v6

    .line 321
    .line 322
    move-object/from16 v22, v27

    .line 323
    .line 324
    invoke-direct/range {v16 .. v26}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 325
    .line 326
    .line 327
    new-instance v6, Lo2/t0$d;

    .line 328
    .line 329
    new-instance v7, Lo2/B0;

    .line 330
    .line 331
    sget v8, Le/f;->S4:I

    .line 332
    .line 333
    sget-object v9, Lo2/K$g;->e:Lo2/K$g;

    .line 334
    .line 335
    invoke-direct {v7, v8, v9}, Lo2/B0;-><init>(ILkotlin/jvm/functions/Function1;)V

    .line 336
    .line 337
    .line 338
    invoke-direct {v6, v7}, Lo2/t0$d;-><init>(Lo2/B0;)V

    .line 339
    .line 340
    .line 341
    new-instance v7, Lo2/y0;

    .line 342
    .line 343
    move-object/from16 v28, v7

    .line 344
    .line 345
    move-object/from16 v29, v2

    .line 346
    .line 347
    move-object/from16 v31, v3

    .line 348
    .line 349
    move-object/from16 v32, v4

    .line 350
    .line 351
    move-object/from16 v36, v6

    .line 352
    .line 353
    invoke-direct/range {v28 .. v40}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 354
    .line 355
    .line 356
    new-instance v2, Lo2/A0$d;

    .line 357
    .line 358
    sget-object v3, Lo2/K0;->HttpsFilteredWebsitesBlocklist:Lo2/K0;

    .line 359
    .line 360
    invoke-direct {v2, v3}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 361
    .line 362
    .line 363
    invoke-virtual/range {v41 .. v41}, Lo2/u0;->h()Lo2/v0;

    .line 364
    .line 365
    .line 366
    move-result-object v44

    .line 367
    new-instance v3, Lo2/F0$g;

    .line 368
    .line 369
    sget v4, Le/l;->Le:I

    .line 370
    .line 371
    invoke-direct {v3, v4, v5, v14, v5}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 372
    .line 373
    .line 374
    new-instance v4, Lo2/F0$g;

    .line 375
    .line 376
    sget v6, Le/l;->Ke:I

    .line 377
    .line 378
    invoke-direct {v4, v6, v5, v14, v5}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 379
    .line 380
    .line 381
    new-instance v51, Lo2/p0;

    .line 382
    .line 383
    new-instance v5, Lo2/K$h;

    .line 384
    .line 385
    invoke-direct {v5, v13}, Lo2/K$h;-><init>(Lt7/a;)V

    .line 386
    .line 387
    .line 388
    invoke-static {v12}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 389
    .line 390
    .line 391
    move-result-object v23

    .line 392
    move-object/from16 v16, v51

    .line 393
    .line 394
    move-object/from16 v21, v5

    .line 395
    .line 396
    invoke-direct/range {v16 .. v26}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 397
    .line 398
    .line 399
    new-instance v5, Lo2/t0$d;

    .line 400
    .line 401
    new-instance v6, Lo2/B0;

    .line 402
    .line 403
    sget v8, Le/f;->S4:I

    .line 404
    .line 405
    sget-object v9, Lo2/K$i;->e:Lo2/K$i;

    .line 406
    .line 407
    invoke-direct {v6, v8, v9}, Lo2/B0;-><init>(ILkotlin/jvm/functions/Function1;)V

    .line 408
    .line 409
    .line 410
    invoke-direct {v5, v6}, Lo2/t0$d;-><init>(Lo2/B0;)V

    .line 411
    .line 412
    .line 413
    new-instance v6, Lo2/y0;

    .line 414
    .line 415
    const/16 v53, 0x270

    .line 416
    .line 417
    const/16 v54, 0x0

    .line 418
    .line 419
    const/16 v47, 0x0

    .line 420
    .line 421
    const/16 v48, 0x0

    .line 422
    .line 423
    const/16 v49, 0x0

    .line 424
    .line 425
    const/16 v52, 0x0

    .line 426
    .line 427
    move-object/from16 v42, v6

    .line 428
    .line 429
    move-object/from16 v43, v2

    .line 430
    .line 431
    move-object/from16 v45, v3

    .line 432
    .line 433
    move-object/from16 v46, v4

    .line 434
    .line 435
    move-object/from16 v50, v5

    .line 436
    .line 437
    invoke-direct/range {v42 .. v54}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 438
    .line 439
    .line 440
    move-object/from16 v2, v58

    .line 441
    .line 442
    filled-new-array {v2, v1, v7, v6}, [Lo2/y0;

    .line 443
    .line 444
    .line 445
    move-result-object v1

    .line 446
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 447
    .line 448
    .line 449
    move-result-object v1

    .line 450
    return-object v1
.end method

.method public b(Lo2/l;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo2/l;",
            ")",
            "Ljava/util/List<",
            "Lo2/k;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lo2/G0$a;->a(Lo2/G0;Lo2/l;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
