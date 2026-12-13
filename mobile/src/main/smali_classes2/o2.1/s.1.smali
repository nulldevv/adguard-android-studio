.class public final Lo2/s;
.super Ljava/lang/Object;
.source "FilteringSettingsCatalog.kt"

# interfaces
.implements Lo2/G0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0015\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\nH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "Lo2/s;",
        "Lo2/G0;",
        "Lcom/adguard/android/management/filtering/a;",
        "filteringManager",
        "LC/d;",
        "extensionsManager",
        "LK0/a;",
        "plusManager",
        "<init>",
        "(Lcom/adguard/android/management/filtering/a;LC/d;LK0/a;)V",
        "",
        "Lo2/y0;",
        "a",
        "()Ljava/util/List;",
        "Lo2/F0;",
        "g",
        "()Lo2/F0;",
        "e",
        "Lcom/adguard/android/management/filtering/a;",
        "i",
        "LC/d;",
        "j",
        "LK0/a;",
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
.field public final e:Lcom/adguard/android/management/filtering/a;

.field public final i:LC/d;

.field public final j:LK0/a;


# direct methods
.method public constructor <init>(Lcom/adguard/android/management/filtering/a;LC/d;LK0/a;)V
    .locals 1

    .line 1
    const-string v0, "filteringManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "extensionsManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "plusManager"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lo2/s;->e:Lcom/adguard/android/management/filtering/a;

    .line 20
    .line 21
    iput-object p2, p0, Lo2/s;->i:LC/d;

    .line 22
    .line 23
    iput-object p3, p0, Lo2/s;->j:LK0/a;

    .line 24
    .line 25
    return-void
.end method

.method public static final synthetic c(Lo2/s;)Lo2/F0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lo2/s;->g()Lo2/F0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic d(Lo2/s;)LC/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/s;->i:LC/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(Lo2/s;)Lcom/adguard/android/management/filtering/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/s;->e:Lcom/adguard/android/management/filtering/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(Lo2/s;)LK0/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/s;->j:LK0/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 46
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
    new-instance v14, Lo2/y0;

    .line 4
    .line 5
    new-instance v2, Lo2/A0$d;

    .line 6
    .line 7
    sget-object v1, Lo2/K0;->FilteringFilters:Lo2/K0;

    .line 8
    .line 9
    invoke-direct {v2, v1}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 10
    .line 11
    .line 12
    sget-object v15, Lo2/u0;->a:Lo2/u0;

    .line 13
    .line 14
    invoke-virtual {v15}, Lo2/u0;->e()Lo2/v0;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    new-instance v4, Lo2/F0$g;

    .line 19
    .line 20
    sget v1, Le/l;->uk:I

    .line 21
    .line 22
    const/4 v13, 0x0

    .line 23
    const/4 v12, 0x2

    .line 24
    invoke-direct {v4, v1, v13, v12, v13}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 25
    .line 26
    .line 27
    new-instance v5, Lo2/F0$g;

    .line 28
    .line 29
    sget v1, Le/l;->qk:I

    .line 30
    .line 31
    invoke-direct {v5, v1, v13, v12, v13}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 32
    .line 33
    .line 34
    sget v1, Le/e;->l1:I

    .line 35
    .line 36
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v7

    .line 40
    new-instance v9, Lo2/t0$d;

    .line 41
    .line 42
    sget-object v16, Lo2/C0;->a:Lo2/C0;

    .line 43
    .line 44
    invoke-virtual/range {v16 .. v16}, Lo2/C0;->f()Lo2/B0;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-direct {v9, v1}, Lo2/t0$d;-><init>(Lo2/B0;)V

    .line 49
    .line 50
    .line 51
    const/16 v17, 0x350

    .line 52
    .line 53
    const/16 v18, 0x0

    .line 54
    .line 55
    const/4 v6, 0x0

    .line 56
    const/4 v8, 0x0

    .line 57
    const/4 v10, 0x0

    .line 58
    const/4 v11, 0x0

    .line 59
    move-object v1, v14

    .line 60
    move/from16 v12, v17

    .line 61
    .line 62
    move-object/from16 v17, v14

    .line 63
    .line 64
    move-object v14, v13

    .line 65
    move-object/from16 v13, v18

    .line 66
    .line 67
    invoke-direct/range {v1 .. v13}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 68
    .line 69
    .line 70
    new-instance v1, Lo2/A0$d;

    .line 71
    .line 72
    sget-object v2, Lo2/K0;->FilteringExtensions:Lo2/K0;

    .line 73
    .line 74
    invoke-direct {v1, v2}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v15}, Lo2/u0;->e()Lo2/v0;

    .line 78
    .line 79
    .line 80
    move-result-object v22

    .line 81
    new-instance v2, Lo2/F0$g;

    .line 82
    .line 83
    sget v3, Le/l;->tk:I

    .line 84
    .line 85
    const/4 v4, 0x2

    .line 86
    invoke-direct {v2, v3, v14, v4, v14}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 87
    .line 88
    .line 89
    sget v3, Le/e;->n2:I

    .line 90
    .line 91
    sget-object v5, Lz1/p;->ExtensionsEnabled:Lz1/p;

    .line 92
    .line 93
    sget-object v6, Lz1/p;->ExtensionInfos:Lz1/p;

    .line 94
    .line 95
    filled-new-array {v5, v6}, [Lz1/p;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    invoke-static {v5}, Lf7/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 100
    .line 101
    .line 102
    move-result-object v30

    .line 103
    new-instance v5, Lo2/p0;

    .line 104
    .line 105
    new-instance v6, Lo2/s$c;

    .line 106
    .line 107
    invoke-direct {v6, v0}, Lo2/s$c;-><init>(Lo2/s;)V

    .line 108
    .line 109
    .line 110
    new-instance v7, Lo2/s$d;

    .line 111
    .line 112
    invoke-direct {v7, v0}, Lo2/s$d;-><init>(Lo2/s;)V

    .line 113
    .line 114
    .line 115
    new-instance v8, Lo2/s$e;

    .line 116
    .line 117
    invoke-direct {v8, v0}, Lo2/s$e;-><init>(Lo2/s;)V

    .line 118
    .line 119
    .line 120
    const/16 v32, 0xb8

    .line 121
    .line 122
    const/16 v33, 0x0

    .line 123
    .line 124
    const/16 v27, 0x0

    .line 125
    .line 126
    const/16 v28, 0x0

    .line 127
    .line 128
    const/16 v29, 0x0

    .line 129
    .line 130
    const/16 v31, 0x0

    .line 131
    .line 132
    move-object/from16 v23, v5

    .line 133
    .line 134
    move-object/from16 v24, v6

    .line 135
    .line 136
    move-object/from16 v25, v7

    .line 137
    .line 138
    move-object/from16 v26, v8

    .line 139
    .line 140
    invoke-direct/range {v23 .. v33}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 141
    .line 142
    .line 143
    new-instance v6, Lo2/t0$d;

    .line 144
    .line 145
    new-instance v7, Lo2/B0;

    .line 146
    .line 147
    sget v8, Le/f;->F4:I

    .line 148
    .line 149
    invoke-direct {v7, v8, v14, v4, v14}, Lo2/B0;-><init>(ILkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V

    .line 150
    .line 151
    .line 152
    invoke-direct {v6, v7}, Lo2/t0$d;-><init>(Lo2/B0;)V

    .line 153
    .line 154
    .line 155
    new-instance v7, Lo2/y0;

    .line 156
    .line 157
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 158
    .line 159
    .line 160
    move-result-object v26

    .line 161
    const/16 v31, 0x258

    .line 162
    .line 163
    const/16 v32, 0x0

    .line 164
    .line 165
    const/16 v24, 0x0

    .line 166
    .line 167
    const/16 v25, 0x0

    .line 168
    .line 169
    const/16 v30, 0x0

    .line 170
    .line 171
    move-object/from16 v20, v7

    .line 172
    .line 173
    move-object/from16 v21, v1

    .line 174
    .line 175
    move-object/from16 v23, v2

    .line 176
    .line 177
    move-object/from16 v28, v6

    .line 178
    .line 179
    move-object/from16 v29, v5

    .line 180
    .line 181
    invoke-direct/range {v20 .. v32}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 182
    .line 183
    .line 184
    new-instance v1, Lo2/y0;

    .line 185
    .line 186
    new-instance v2, Lo2/A0$d;

    .line 187
    .line 188
    sget-object v3, Lo2/K0;->FilteringNetworkSettings:Lo2/K0;

    .line 189
    .line 190
    invoke-direct {v2, v3}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v15}, Lo2/u0;->e()Lo2/v0;

    .line 194
    .line 195
    .line 196
    move-result-object v35

    .line 197
    new-instance v3, Lo2/F0$g;

    .line 198
    .line 199
    sget v5, Le/l;->vk:I

    .line 200
    .line 201
    invoke-direct {v3, v5, v14, v4, v14}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 202
    .line 203
    .line 204
    new-instance v5, Lo2/F0$g;

    .line 205
    .line 206
    sget v6, Le/l;->rk:I

    .line 207
    .line 208
    invoke-direct {v5, v6, v14, v4, v14}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 209
    .line 210
    .line 211
    sget v6, Le/e;->h3:I

    .line 212
    .line 213
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 214
    .line 215
    .line 216
    move-result-object v39

    .line 217
    new-instance v6, Lo2/t0$d;

    .line 218
    .line 219
    invoke-virtual/range {v16 .. v16}, Lo2/C0;->l()Lo2/B0;

    .line 220
    .line 221
    .line 222
    move-result-object v8

    .line 223
    invoke-direct {v6, v8}, Lo2/t0$d;-><init>(Lo2/B0;)V

    .line 224
    .line 225
    .line 226
    const/16 v44, 0x350

    .line 227
    .line 228
    const/16 v45, 0x0

    .line 229
    .line 230
    const/16 v38, 0x0

    .line 231
    .line 232
    const/16 v40, 0x0

    .line 233
    .line 234
    const/16 v42, 0x0

    .line 235
    .line 236
    const/16 v43, 0x0

    .line 237
    .line 238
    move-object/from16 v33, v1

    .line 239
    .line 240
    move-object/from16 v34, v2

    .line 241
    .line 242
    move-object/from16 v36, v3

    .line 243
    .line 244
    move-object/from16 v37, v5

    .line 245
    .line 246
    move-object/from16 v41, v6

    .line 247
    .line 248
    invoke-direct/range {v33 .. v45}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 249
    .line 250
    .line 251
    new-instance v2, Lo2/y0;

    .line 252
    .line 253
    new-instance v3, Lo2/A0$d;

    .line 254
    .line 255
    sget-object v5, Lo2/K0;->FilteringWebsiteAllowlist:Lo2/K0;

    .line 256
    .line 257
    invoke-direct {v3, v5}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v15}, Lo2/u0;->e()Lo2/v0;

    .line 261
    .line 262
    .line 263
    move-result-object v20

    .line 264
    new-instance v5, Lo2/F0$g;

    .line 265
    .line 266
    sget v6, Le/l;->yk:I

    .line 267
    .line 268
    invoke-direct {v5, v6, v14, v4, v14}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 269
    .line 270
    .line 271
    sget v6, Le/e;->h3:I

    .line 272
    .line 273
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 274
    .line 275
    .line 276
    move-result-object v24

    .line 277
    new-instance v6, Lo2/B0;

    .line 278
    .line 279
    sget v8, Le/f;->g4:I

    .line 280
    .line 281
    invoke-direct {v6, v8, v14, v4, v14}, Lo2/B0;-><init>(ILkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V

    .line 282
    .line 283
    .line 284
    new-instance v8, Lo2/s$f;

    .line 285
    .line 286
    invoke-direct {v8, v0}, Lo2/s$f;-><init>(Lo2/s;)V

    .line 287
    .line 288
    .line 289
    new-instance v9, Lo2/s$g;

    .line 290
    .line 291
    invoke-direct {v9, v0}, Lo2/s$g;-><init>(Lo2/s;)V

    .line 292
    .line 293
    .line 294
    invoke-static {v6, v8, v9}, Lo2/M0;->a(Lo2/B0;Lt7/a;Lkotlin/jvm/functions/Function1;)Lo2/t0$e;

    .line 295
    .line 296
    .line 297
    move-result-object v26

    .line 298
    new-instance v6, Lo2/p0;

    .line 299
    .line 300
    new-instance v8, Lo2/s$h;

    .line 301
    .line 302
    invoke-direct {v8, v0}, Lo2/s$h;-><init>(Lo2/s;)V

    .line 303
    .line 304
    .line 305
    sget-object v30, Lo2/s$i;->e:Lo2/s$i;

    .line 306
    .line 307
    sget-object v9, Lz1/p;->AllowListEnabled:Lz1/p;

    .line 308
    .line 309
    sget-object v10, Lz1/p;->AllAllowListRules:Lz1/p;

    .line 310
    .line 311
    filled-new-array {v9, v10}, [Lz1/p;

    .line 312
    .line 313
    .line 314
    move-result-object v9

    .line 315
    invoke-static {v9}, Lf7/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 316
    .line 317
    .line 318
    move-result-object v34

    .line 319
    const/16 v36, 0xba

    .line 320
    .line 321
    const/16 v37, 0x0

    .line 322
    .line 323
    const/16 v29, 0x0

    .line 324
    .line 325
    const/16 v31, 0x0

    .line 326
    .line 327
    const/16 v33, 0x0

    .line 328
    .line 329
    const/16 v35, 0x0

    .line 330
    .line 331
    move-object/from16 v27, v6

    .line 332
    .line 333
    move-object/from16 v28, v8

    .line 334
    .line 335
    invoke-direct/range {v27 .. v37}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 336
    .line 337
    .line 338
    const/16 v29, 0x258

    .line 339
    .line 340
    const/16 v30, 0x0

    .line 341
    .line 342
    const/16 v22, 0x0

    .line 343
    .line 344
    const/16 v23, 0x0

    .line 345
    .line 346
    const/16 v28, 0x0

    .line 347
    .line 348
    move-object/from16 v18, v2

    .line 349
    .line 350
    move-object/from16 v19, v3

    .line 351
    .line 352
    move-object/from16 v21, v5

    .line 353
    .line 354
    invoke-direct/range {v18 .. v30}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 355
    .line 356
    .line 357
    new-instance v3, Lo2/y0;

    .line 358
    .line 359
    new-instance v5, Lo2/A0$d;

    .line 360
    .line 361
    sget-object v6, Lo2/K0;->FilteringUserRules:Lo2/K0;

    .line 362
    .line 363
    invoke-direct {v5, v6}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 364
    .line 365
    .line 366
    invoke-virtual {v15}, Lo2/u0;->e()Lo2/v0;

    .line 367
    .line 368
    .line 369
    move-result-object v33

    .line 370
    new-instance v6, Lo2/F0$g;

    .line 371
    .line 372
    sget v8, Le/l;->xk:I

    .line 373
    .line 374
    invoke-direct {v6, v8, v14, v4, v14}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 375
    .line 376
    .line 377
    new-instance v8, Lo2/F0$g;

    .line 378
    .line 379
    sget v9, Le/l;->wk:I

    .line 380
    .line 381
    invoke-direct {v8, v9, v14, v4, v14}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 382
    .line 383
    .line 384
    sget v4, Le/e;->l1:I

    .line 385
    .line 386
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 387
    .line 388
    .line 389
    move-result-object v37

    .line 390
    new-instance v4, Lo2/B0;

    .line 391
    .line 392
    sget v9, Le/f;->B5:I

    .line 393
    .line 394
    sget-object v10, Lo2/s$j;->e:Lo2/s$j;

    .line 395
    .line 396
    invoke-direct {v4, v9, v10}, Lo2/B0;-><init>(ILkotlin/jvm/functions/Function1;)V

    .line 397
    .line 398
    .line 399
    new-instance v9, Lo2/s$k;

    .line 400
    .line 401
    invoke-direct {v9, v0}, Lo2/s$k;-><init>(Lo2/s;)V

    .line 402
    .line 403
    .line 404
    new-instance v10, Lo2/s$a;

    .line 405
    .line 406
    invoke-direct {v10, v0}, Lo2/s$a;-><init>(Lo2/s;)V

    .line 407
    .line 408
    .line 409
    invoke-static {v4, v9, v10}, Lo2/M0;->a(Lo2/B0;Lt7/a;Lkotlin/jvm/functions/Function1;)Lo2/t0$e;

    .line 410
    .line 411
    .line 412
    move-result-object v39

    .line 413
    new-instance v40, Lo2/p0;

    .line 414
    .line 415
    sget-object v21, Lo2/s$b;->e:Lo2/s$b;

    .line 416
    .line 417
    sget-object v4, Lz1/p;->UserFilterEnabled:Lz1/p;

    .line 418
    .line 419
    invoke-static {v4}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 420
    .line 421
    .line 422
    move-result-object v25

    .line 423
    const/16 v27, 0xbb

    .line 424
    .line 425
    const/16 v28, 0x0

    .line 426
    .line 427
    const/16 v19, 0x0

    .line 428
    .line 429
    const/16 v20, 0x0

    .line 430
    .line 431
    const/16 v24, 0x0

    .line 432
    .line 433
    const/16 v26, 0x0

    .line 434
    .line 435
    move-object/from16 v18, v40

    .line 436
    .line 437
    invoke-direct/range {v18 .. v28}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 438
    .line 439
    .line 440
    const/16 v42, 0x250

    .line 441
    .line 442
    const/16 v43, 0x0

    .line 443
    .line 444
    const/16 v36, 0x0

    .line 445
    .line 446
    const/16 v41, 0x0

    .line 447
    .line 448
    move-object/from16 v31, v3

    .line 449
    .line 450
    move-object/from16 v32, v5

    .line 451
    .line 452
    move-object/from16 v34, v6

    .line 453
    .line 454
    move-object/from16 v35, v8

    .line 455
    .line 456
    invoke-direct/range {v31 .. v43}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 457
    .line 458
    .line 459
    move-object/from16 v4, v17

    .line 460
    .line 461
    filled-new-array {v4, v7, v1, v2, v3}, [Lo2/y0;

    .line 462
    .line 463
    .line 464
    move-result-object v1

    .line 465
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 466
    .line 467
    .line 468
    move-result-object v1

    .line 469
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

.method public final g()Lo2/F0;
    .locals 8

    .line 1
    iget-object v0, p0, Lo2/s;->e:Lcom/adguard/android/management/filtering/a;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/adguard/android/management/filtering/a;->D8()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x2

    .line 8
    const/4 v2, 0x0

    .line 9
    const-string v3, "\n"

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    invoke-static {v0, v3, v4, v1, v2}, Lx3/e;->e(Ljava/lang/CharSequence;Ljava/lang/String;ZILjava/lang/Object;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    new-instance v0, Lo2/F0$d;

    .line 21
    .line 22
    sget v2, Le/j;->f:I

    .line 23
    .line 24
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {v1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    const/16 v6, 0x8

    .line 33
    .line 34
    const/4 v7, 0x0

    .line 35
    const/4 v5, 0x0

    .line 36
    move-object v1, v0

    .line 37
    invoke-direct/range {v1 .. v7}, Lo2/F0$d;-><init>(IILjava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/h;)V

    .line 38
    .line 39
    .line 40
    return-object v0
.end method
