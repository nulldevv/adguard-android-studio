.class public final Lo2/L0;
.super Ljava/lang/Object;
.source "SupportSettingsCatalog.kt"

# interfaces
.implements Lo2/G0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0015\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lo2/L0;",
        "Lo2/G0;",
        "LD1/h;",
        "links",
        "Lm0/b;",
        "impExSettingsByLinkManager",
        "<init>",
        "(LD1/h;Lm0/b;)V",
        "",
        "Lo2/y0;",
        "a",
        "()Ljava/util/List;",
        "e",
        "LD1/h;",
        "i",
        "Lm0/b;",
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
.field public final e:LD1/h;

.field public final i:Lm0/b;


# direct methods
.method public constructor <init>(LD1/h;Lm0/b;)V
    .locals 1

    .line 1
    const-string v0, "links"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "impExSettingsByLinkManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lo2/L0;->e:LD1/h;

    .line 15
    .line 16
    iput-object p2, p0, Lo2/L0;->i:Lm0/b;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic c(Lo2/L0;)Lm0/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/L0;->i:Lm0/b;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 47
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
    iget-object v1, v0, Lo2/L0;->e:LD1/h;

    .line 4
    .line 5
    invoke-interface {v1}, LD1/h;->g0()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, v0, Lo2/L0;->e:LD1/h;

    .line 10
    .line 11
    invoke-interface {v2}, LD1/h;->u()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-object v3, v0, Lo2/L0;->e:LD1/h;

    .line 16
    .line 17
    invoke-interface {v3}, LD1/h;->c0()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    new-instance v15, Lo2/y0;

    .line 22
    .line 23
    new-instance v5, Lo2/A0$d;

    .line 24
    .line 25
    sget-object v4, Lo2/K0;->SupportFaq:Lo2/K0;

    .line 26
    .line 27
    invoke-direct {v5, v4}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 28
    .line 29
    .line 30
    sget-object v17, Lo2/u0;->a:Lo2/u0;

    .line 31
    .line 32
    invoke-virtual/range {v17 .. v17}, Lo2/u0;->t()Lo2/v0;

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    new-instance v7, Lo2/F0$g;

    .line 37
    .line 38
    sget v4, Le/l;->qs:I

    .line 39
    .line 40
    const/4 v14, 0x0

    .line 41
    const/4 v13, 0x2

    .line 42
    invoke-direct {v7, v4, v14, v13, v14}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 43
    .line 44
    .line 45
    new-instance v8, Lo2/F0$g;

    .line 46
    .line 47
    sget v4, Le/l;->ks:I

    .line 48
    .line 49
    invoke-direct {v8, v4, v14, v13, v14}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 50
    .line 51
    .line 52
    sget v4, Le/e;->x1:I

    .line 53
    .line 54
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v10

    .line 58
    new-instance v12, Lo2/t0$a;

    .line 59
    .line 60
    new-instance v4, Lo2/t0$c;

    .line 61
    .line 62
    new-instance v9, Lo2/L0$a;

    .line 63
    .line 64
    invoke-direct {v9, v1}, Lo2/L0$a;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-direct {v4, v9}, Lo2/t0$c;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 68
    .line 69
    .line 70
    invoke-direct {v12, v4}, Lo2/t0$a;-><init>(Lo2/t0$c;)V

    .line 71
    .line 72
    .line 73
    const/16 v1, 0x350

    .line 74
    .line 75
    const/16 v16, 0x0

    .line 76
    .line 77
    const/4 v9, 0x0

    .line 78
    const/4 v11, 0x0

    .line 79
    const/16 v18, 0x0

    .line 80
    .line 81
    const/16 v19, 0x0

    .line 82
    .line 83
    move-object v4, v15

    .line 84
    move-object/from16 v13, v18

    .line 85
    .line 86
    move/from16 v14, v19

    .line 87
    .line 88
    move-object/from16 v20, v15

    .line 89
    .line 90
    move v15, v1

    .line 91
    invoke-direct/range {v4 .. v16}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 92
    .line 93
    .line 94
    new-instance v1, Lo2/y0;

    .line 95
    .line 96
    new-instance v4, Lo2/A0$d;

    .line 97
    .line 98
    sget-object v5, Lo2/K0;->SupportReportIncorrectBlocking:Lo2/K0;

    .line 99
    .line 100
    invoke-direct {v4, v5}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual/range {v17 .. v17}, Lo2/u0;->t()Lo2/v0;

    .line 104
    .line 105
    .line 106
    move-result-object v23

    .line 107
    new-instance v5, Lo2/F0$g;

    .line 108
    .line 109
    sget v6, Le/l;->ts:I

    .line 110
    .line 111
    const/4 v7, 0x0

    .line 112
    const/4 v8, 0x2

    .line 113
    invoke-direct {v5, v6, v7, v8, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 114
    .line 115
    .line 116
    new-instance v6, Lo2/F0$g;

    .line 117
    .line 118
    sget v9, Le/l;->ns:I

    .line 119
    .line 120
    invoke-direct {v6, v9, v7, v8, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 121
    .line 122
    .line 123
    sget v9, Le/e;->f:I

    .line 124
    .line 125
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 126
    .line 127
    .line 128
    move-result-object v27

    .line 129
    new-instance v9, Lo2/t0$a;

    .line 130
    .line 131
    new-instance v10, Lo2/t0$c;

    .line 132
    .line 133
    new-instance v11, Lo2/L0$b;

    .line 134
    .line 135
    invoke-direct {v11, v0, v2}, Lo2/L0$b;-><init>(Lo2/L0;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-direct {v10, v11}, Lo2/t0$c;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 139
    .line 140
    .line 141
    invoke-direct {v9, v10}, Lo2/t0$a;-><init>(Lo2/t0$c;)V

    .line 142
    .line 143
    .line 144
    const/16 v32, 0x350

    .line 145
    .line 146
    const/16 v33, 0x0

    .line 147
    .line 148
    const/16 v26, 0x0

    .line 149
    .line 150
    const/16 v28, 0x0

    .line 151
    .line 152
    const/16 v30, 0x0

    .line 153
    .line 154
    const/16 v31, 0x0

    .line 155
    .line 156
    move-object/from16 v21, v1

    .line 157
    .line 158
    move-object/from16 v22, v4

    .line 159
    .line 160
    move-object/from16 v24, v5

    .line 161
    .line 162
    move-object/from16 v25, v6

    .line 163
    .line 164
    move-object/from16 v29, v9

    .line 165
    .line 166
    invoke-direct/range {v21 .. v33}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 167
    .line 168
    .line 169
    new-instance v2, Lo2/y0;

    .line 170
    .line 171
    new-instance v4, Lo2/A0$d;

    .line 172
    .line 173
    sget-object v5, Lo2/K0;->SupportReportBugs:Lo2/K0;

    .line 174
    .line 175
    invoke-direct {v4, v5}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual/range {v17 .. v17}, Lo2/u0;->t()Lo2/v0;

    .line 179
    .line 180
    .line 181
    move-result-object v36

    .line 182
    new-instance v5, Lo2/F0$g;

    .line 183
    .line 184
    sget v6, Le/l;->us:I

    .line 185
    .line 186
    invoke-direct {v5, v6, v7, v8, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 187
    .line 188
    .line 189
    new-instance v6, Lo2/F0$g;

    .line 190
    .line 191
    sget v9, Le/l;->os:I

    .line 192
    .line 193
    invoke-direct {v6, v9, v7, v8, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 194
    .line 195
    .line 196
    sget v9, Le/e;->q0:I

    .line 197
    .line 198
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 199
    .line 200
    .line 201
    move-result-object v40

    .line 202
    new-instance v9, Lo2/t0$d;

    .line 203
    .line 204
    new-instance v10, Lo2/B0;

    .line 205
    .line 206
    sget v11, Le/f;->r4:I

    .line 207
    .line 208
    sget-object v12, Lo2/L0$c;->e:Lo2/L0$c;

    .line 209
    .line 210
    invoke-direct {v10, v11, v12}, Lo2/B0;-><init>(ILkotlin/jvm/functions/Function1;)V

    .line 211
    .line 212
    .line 213
    invoke-direct {v9, v10}, Lo2/t0$d;-><init>(Lo2/B0;)V

    .line 214
    .line 215
    .line 216
    const/16 v45, 0x350

    .line 217
    .line 218
    const/16 v46, 0x0

    .line 219
    .line 220
    const/16 v39, 0x0

    .line 221
    .line 222
    const/16 v41, 0x0

    .line 223
    .line 224
    const/16 v43, 0x0

    .line 225
    .line 226
    const/16 v44, 0x0

    .line 227
    .line 228
    move-object/from16 v34, v2

    .line 229
    .line 230
    move-object/from16 v35, v4

    .line 231
    .line 232
    move-object/from16 v37, v5

    .line 233
    .line 234
    move-object/from16 v38, v6

    .line 235
    .line 236
    move-object/from16 v42, v9

    .line 237
    .line 238
    invoke-direct/range {v34 .. v46}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 239
    .line 240
    .line 241
    new-instance v4, Lo2/y0;

    .line 242
    .line 243
    new-instance v5, Lo2/A0$d;

    .line 244
    .line 245
    sget-object v6, Lo2/K0;->SupportFeatureRequest:Lo2/K0;

    .line 246
    .line 247
    invoke-direct {v5, v6}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual/range {v17 .. v17}, Lo2/u0;->t()Lo2/v0;

    .line 251
    .line 252
    .line 253
    move-result-object v23

    .line 254
    new-instance v6, Lo2/F0$g;

    .line 255
    .line 256
    sget v9, Le/l;->rs:I

    .line 257
    .line 258
    invoke-direct {v6, v9, v7, v8, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 259
    .line 260
    .line 261
    new-instance v9, Lo2/F0$g;

    .line 262
    .line 263
    sget v10, Le/l;->ls:I

    .line 264
    .line 265
    invoke-direct {v9, v10, v7, v8, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 266
    .line 267
    .line 268
    sget v10, Le/e;->q2:I

    .line 269
    .line 270
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 271
    .line 272
    .line 273
    move-result-object v27

    .line 274
    new-instance v10, Lo2/t0$d;

    .line 275
    .line 276
    new-instance v11, Lo2/B0;

    .line 277
    .line 278
    sget v12, Le/f;->r4:I

    .line 279
    .line 280
    sget-object v13, Lo2/L0$d;->e:Lo2/L0$d;

    .line 281
    .line 282
    invoke-direct {v11, v12, v13}, Lo2/B0;-><init>(ILkotlin/jvm/functions/Function1;)V

    .line 283
    .line 284
    .line 285
    invoke-direct {v10, v11}, Lo2/t0$d;-><init>(Lo2/B0;)V

    .line 286
    .line 287
    .line 288
    move-object/from16 v21, v4

    .line 289
    .line 290
    move-object/from16 v22, v5

    .line 291
    .line 292
    move-object/from16 v24, v6

    .line 293
    .line 294
    move-object/from16 v25, v9

    .line 295
    .line 296
    move-object/from16 v29, v10

    .line 297
    .line 298
    invoke-direct/range {v21 .. v33}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 299
    .line 300
    .line 301
    new-instance v5, Lo2/y0;

    .line 302
    .line 303
    new-instance v6, Lo2/A0$d;

    .line 304
    .line 305
    sget-object v9, Lo2/K0;->SupportRateApp:Lo2/K0;

    .line 306
    .line 307
    invoke-direct {v6, v9}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual/range {v17 .. v17}, Lo2/u0;->t()Lo2/v0;

    .line 311
    .line 312
    .line 313
    move-result-object v36

    .line 314
    new-instance v9, Lo2/F0$g;

    .line 315
    .line 316
    sget v10, Le/l;->ss:I

    .line 317
    .line 318
    invoke-direct {v9, v10, v7, v8, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 319
    .line 320
    .line 321
    new-instance v10, Lo2/F0$g;

    .line 322
    .line 323
    sget v11, Le/l;->ms:I

    .line 324
    .line 325
    invoke-direct {v10, v11, v7, v8, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 326
    .line 327
    .line 328
    sget v7, Le/e;->W2:I

    .line 329
    .line 330
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 331
    .line 332
    .line 333
    move-result-object v40

    .line 334
    new-instance v7, Lo2/t0$a;

    .line 335
    .line 336
    new-instance v8, Lo2/t0$c;

    .line 337
    .line 338
    new-instance v11, Lo2/L0$e;

    .line 339
    .line 340
    invoke-direct {v11, v3}, Lo2/L0$e;-><init>(Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    invoke-direct {v8, v11}, Lo2/t0$c;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 344
    .line 345
    .line 346
    invoke-direct {v7, v8}, Lo2/t0$a;-><init>(Lo2/t0$c;)V

    .line 347
    .line 348
    .line 349
    move-object/from16 v34, v5

    .line 350
    .line 351
    move-object/from16 v35, v6

    .line 352
    .line 353
    move-object/from16 v37, v9

    .line 354
    .line 355
    move-object/from16 v38, v10

    .line 356
    .line 357
    move-object/from16 v42, v7

    .line 358
    .line 359
    invoke-direct/range {v34 .. v46}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 360
    .line 361
    .line 362
    move-object/from16 v3, v20

    .line 363
    .line 364
    filled-new-array {v3, v1, v2, v4, v5}, [Lo2/y0;

    .line 365
    .line 366
    .line 367
    move-result-object v1

    .line 368
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 369
    .line 370
    .line 371
    move-result-object v1

    .line 372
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
