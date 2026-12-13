.class public final Lq2/d;
.super Ljava/lang/Object;
.source "SettingsSearchOverlay.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R)\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u00080\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\n\u0010\u000c\u00a8\u0006\u000e"
    }
    d2 = {
        "Lq2/d;",
        "",
        "LD1/a;",
        "configurations",
        "<init>",
        "(LD1/a;)V",
        "",
        "Lo2/A0;",
        "",
        "Lo2/F0;",
        "a",
        "Ljava/util/Map;",
        "()Ljava/util/Map;",
        "byKey",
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
.field public final a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lo2/A0;",
            "Ljava/util/List<",
            "Lo2/F0;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LD1/a;)V
    .locals 30

    .line 1
    const-string v0, "configurations"

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lo2/A0$d;

    .line 12
    .line 13
    sget-object v2, Lo2/K0;->GeneralColorTheme:Lo2/K0;

    .line 14
    .line 15
    invoke-direct {v0, v2}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lcom/adguard/android/storage/Theme;->getEntries()Lm7/a;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    new-instance v3, Ljava/util/ArrayList;

    .line 23
    .line 24
    const/16 v4, 0xa

    .line 25
    .line 26
    invoke-static {v2, v4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    const/4 v6, 0x2

    .line 42
    const/4 v7, 0x0

    .line 43
    if-eqz v5, :cond_0

    .line 44
    .line 45
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    check-cast v5, Lcom/adguard/android/storage/Theme;

    .line 50
    .line 51
    new-instance v8, Lo2/F0$g;

    .line 52
    .line 53
    sget-object v9, Lo2/v;->a:Lo2/v;

    .line 54
    .line 55
    invoke-virtual {v9, v5}, Lo2/v;->e(Lcom/adguard/android/storage/Theme;)I

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    invoke-direct {v8, v5, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 60
    .line 61
    .line 62
    invoke-interface {v3, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    invoke-static {v0, v3}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 67
    .line 68
    .line 69
    move-result-object v9

    .line 70
    new-instance v0, Lo2/A0$d;

    .line 71
    .line 72
    sget-object v2, Lo2/K0;->GeneralLanguage:Lo2/K0;

    .line 73
    .line 74
    invoke-direct {v0, v2}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 75
    .line 76
    .line 77
    invoke-interface/range {p1 .. p1}, LD1/a;->q()Ljava/util/Map;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    new-instance v2, Ljava/util/ArrayList;

    .line 86
    .line 87
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 88
    .line 89
    .line 90
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    :cond_1
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    if-eqz v3, :cond_2

    .line 99
    .line 100
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    move-object v5, v3

    .line 105
    check-cast v5, Ljava/lang/Number;

    .line 106
    .line 107
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 108
    .line 109
    .line 110
    move-result v5

    .line 111
    sget v8, Le/l;->V1:I

    .line 112
    .line 113
    if-eq v5, v8, :cond_1

    .line 114
    .line 115
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_2
    new-instance v1, Ljava/util/ArrayList;

    .line 120
    .line 121
    invoke-static {v2, v4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 122
    .line 123
    .line 124
    move-result v3

    .line 125
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 126
    .line 127
    .line 128
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 133
    .line 134
    .line 135
    move-result v3

    .line 136
    if-eqz v3, :cond_3

    .line 137
    .line 138
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    check-cast v3, Ljava/lang/Number;

    .line 143
    .line 144
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    new-instance v5, Lo2/F0$g;

    .line 149
    .line 150
    invoke-direct {v5, v3, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 151
    .line 152
    .line 153
    invoke-interface {v1, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    goto :goto_2

    .line 157
    :cond_3
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 158
    .line 159
    .line 160
    move-result-object v10

    .line 161
    new-instance v0, Lo2/A0$d;

    .line 162
    .line 163
    sget-object v1, Lo2/K0;->UpdatesAutoUpdateFilters:Lo2/K0;

    .line 164
    .line 165
    invoke-direct {v0, v1}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 166
    .line 167
    .line 168
    invoke-static {}, Lcom/adguard/android/storage/AutoUpdatePeriod;->getEntries()Lm7/a;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    new-instance v2, Ljava/util/ArrayList;

    .line 173
    .line 174
    invoke-static {v1, v4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 179
    .line 180
    .line 181
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 186
    .line 187
    .line 188
    move-result v3

    .line 189
    if-eqz v3, :cond_4

    .line 190
    .line 191
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v3

    .line 195
    check-cast v3, Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 196
    .line 197
    new-instance v4, Lo2/F0$g;

    .line 198
    .line 199
    invoke-static {v3}, Lo2/P0;->a(Lcom/adguard/android/storage/AutoUpdatePeriod;)I

    .line 200
    .line 201
    .line 202
    move-result v3

    .line 203
    invoke-direct {v4, v3, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 204
    .line 205
    .line 206
    invoke-interface {v2, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    goto :goto_3

    .line 210
    :cond_4
    invoke-static {v0, v2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 211
    .line 212
    .line 213
    move-result-object v11

    .line 214
    new-instance v0, Lo2/A0$d;

    .line 215
    .line 216
    sget-object v1, Lo2/K0;->UpdatesChannel:Lo2/K0;

    .line 217
    .line 218
    invoke-direct {v0, v1}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 219
    .line 220
    .line 221
    invoke-static {}, Lcom/adguard/android/storage/UpdateChannel;->getEntries()Lm7/a;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    new-instance v2, Ljava/util/ArrayList;

    .line 226
    .line 227
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 228
    .line 229
    .line 230
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 231
    .line 232
    .line 233
    move-result-object v1

    .line 234
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 235
    .line 236
    .line 237
    move-result v3

    .line 238
    if-eqz v3, :cond_5

    .line 239
    .line 240
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v3

    .line 244
    check-cast v3, Lcom/adguard/android/storage/UpdateChannel;

    .line 245
    .line 246
    new-instance v4, Lo2/F0$g;

    .line 247
    .line 248
    invoke-static {v3}, Lo2/P0;->c(Lcom/adguard/android/storage/UpdateChannel;)I

    .line 249
    .line 250
    .line 251
    move-result v5

    .line 252
    invoke-direct {v4, v5, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 253
    .line 254
    .line 255
    new-instance v5, Lo2/F0$g;

    .line 256
    .line 257
    invoke-static {v3}, Lo2/P0;->b(Lcom/adguard/android/storage/UpdateChannel;)I

    .line 258
    .line 259
    .line 260
    move-result v3

    .line 261
    invoke-direct {v5, v3, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 262
    .line 263
    .line 264
    filled-new-array {v4, v5}, [Lo2/F0$g;

    .line 265
    .line 266
    .line 267
    move-result-object v3

    .line 268
    invoke-static {v3}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 269
    .line 270
    .line 271
    move-result-object v3

    .line 272
    invoke-static {v2, v3}, Lf7/q;->C(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 273
    .line 274
    .line 275
    goto :goto_4

    .line 276
    :cond_5
    invoke-static {v0, v2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 277
    .line 278
    .line 279
    move-result-object v12

    .line 280
    new-instance v0, Lo2/A0$d;

    .line 281
    .line 282
    sget-object v1, Lo2/K0;->AdvancedWatchdog:Lo2/K0;

    .line 283
    .line 284
    invoke-direct {v0, v1}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 285
    .line 286
    .line 287
    new-instance v1, Lo2/F0$g;

    .line 288
    .line 289
    sget v2, Le/l;->Js:I

    .line 290
    .line 291
    invoke-direct {v1, v2, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 292
    .line 293
    .line 294
    invoke-static {v1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 299
    .line 300
    .line 301
    move-result-object v13

    .line 302
    new-instance v0, Lo2/A0$d;

    .line 303
    .line 304
    sget-object v1, Lo2/K0;->LowLevelDnsFallbackUpstreams:Lo2/K0;

    .line 305
    .line 306
    invoke-direct {v0, v1}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 307
    .line 308
    .line 309
    new-instance v1, Lo2/F0$g;

    .line 310
    .line 311
    sget v2, Le/l;->Rn:I

    .line 312
    .line 313
    invoke-direct {v1, v2, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 314
    .line 315
    .line 316
    new-instance v2, Lo2/F0$g;

    .line 317
    .line 318
    sget v3, Le/l;->Wn:I

    .line 319
    .line 320
    invoke-direct {v2, v3, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 321
    .line 322
    .line 323
    new-instance v3, Lo2/F0$g;

    .line 324
    .line 325
    sget v4, Le/l;->Sn:I

    .line 326
    .line 327
    invoke-direct {v3, v4, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 328
    .line 329
    .line 330
    filled-new-array {v1, v2, v3}, [Lo2/F0$g;

    .line 331
    .line 332
    .line 333
    move-result-object v1

    .line 334
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 335
    .line 336
    .line 337
    move-result-object v1

    .line 338
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 339
    .line 340
    .line 341
    move-result-object v14

    .line 342
    new-instance v0, Lo2/A0$d;

    .line 343
    .line 344
    sget-object v1, Lo2/K0;->LowLevelDnsBootstrapUpstreams:Lo2/K0;

    .line 345
    .line 346
    invoke-direct {v0, v1}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 347
    .line 348
    .line 349
    new-instance v1, Lo2/F0$g;

    .line 350
    .line 351
    sget v2, Le/l;->En:I

    .line 352
    .line 353
    invoke-direct {v1, v2, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 354
    .line 355
    .line 356
    new-instance v2, Lo2/F0$g;

    .line 357
    .line 358
    sget v3, Le/l;->Sn:I

    .line 359
    .line 360
    invoke-direct {v2, v3, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 361
    .line 362
    .line 363
    filled-new-array {v1, v2}, [Lo2/F0$g;

    .line 364
    .line 365
    .line 366
    move-result-object v1

    .line 367
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 368
    .line 369
    .line 370
    move-result-object v1

    .line 371
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 372
    .line 373
    .line 374
    move-result-object v15

    .line 375
    new-instance v0, Lo2/A0$d;

    .line 376
    .line 377
    sget-object v1, Lo2/K0;->LowLevelDnsAdBlockRulesBlockingMode:Lo2/K0;

    .line 378
    .line 379
    invoke-direct {v0, v1}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 380
    .line 381
    .line 382
    new-instance v1, Lo2/F0$g;

    .line 383
    .line 384
    sget v2, Le/l;->Lm:I

    .line 385
    .line 386
    invoke-direct {v1, v2, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 387
    .line 388
    .line 389
    new-instance v2, Lo2/F0$g;

    .line 390
    .line 391
    sget v3, Le/l;->Km:I

    .line 392
    .line 393
    invoke-direct {v2, v3, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 394
    .line 395
    .line 396
    new-instance v3, Lo2/F0$g;

    .line 397
    .line 398
    sget v4, Le/l;->Om:I

    .line 399
    .line 400
    invoke-direct {v3, v4, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 401
    .line 402
    .line 403
    new-instance v4, Lo2/F0$g;

    .line 404
    .line 405
    sget v5, Le/l;->Im:I

    .line 406
    .line 407
    invoke-direct {v4, v5, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 408
    .line 409
    .line 410
    filled-new-array {v1, v2, v3, v4}, [Lo2/F0$g;

    .line 411
    .line 412
    .line 413
    move-result-object v1

    .line 414
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 415
    .line 416
    .line 417
    move-result-object v1

    .line 418
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 419
    .line 420
    .line 421
    move-result-object v16

    .line 422
    new-instance v0, Lo2/A0$d;

    .line 423
    .line 424
    sget-object v1, Lo2/K0;->LowLevelDnsHostsRulesBlockingMode:Lo2/K0;

    .line 425
    .line 426
    invoke-direct {v0, v1}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 427
    .line 428
    .line 429
    new-instance v1, Lo2/F0$g;

    .line 430
    .line 431
    sget v2, Le/l;->Lm:I

    .line 432
    .line 433
    invoke-direct {v1, v2, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 434
    .line 435
    .line 436
    new-instance v2, Lo2/F0$g;

    .line 437
    .line 438
    sget v3, Le/l;->Km:I

    .line 439
    .line 440
    invoke-direct {v2, v3, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 441
    .line 442
    .line 443
    new-instance v3, Lo2/F0$g;

    .line 444
    .line 445
    sget v4, Le/l;->Om:I

    .line 446
    .line 447
    invoke-direct {v3, v4, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 448
    .line 449
    .line 450
    new-instance v4, Lo2/F0$g;

    .line 451
    .line 452
    sget v5, Le/l;->Im:I

    .line 453
    .line 454
    invoke-direct {v4, v5, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 455
    .line 456
    .line 457
    filled-new-array {v1, v2, v3, v4}, [Lo2/F0$g;

    .line 458
    .line 459
    .line 460
    move-result-object v1

    .line 461
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 462
    .line 463
    .line 464
    move-result-object v1

    .line 465
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 466
    .line 467
    .line 468
    move-result-object v17

    .line 469
    new-instance v0, Lo2/A0$d;

    .line 470
    .line 471
    sget-object v1, Lo2/K0;->LowLevelDnsFilterSecureDns:Lo2/K0;

    .line 472
    .line 473
    invoke-direct {v0, v1}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 474
    .line 475
    .line 476
    new-instance v1, Lo2/F0$g;

    .line 477
    .line 478
    sget v2, Le/l;->bo:I

    .line 479
    .line 480
    invoke-direct {v1, v2, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 481
    .line 482
    .line 483
    new-instance v2, Lo2/F0$g;

    .line 484
    .line 485
    sget v3, Le/l;->Xo:I

    .line 486
    .line 487
    invoke-direct {v2, v3, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 488
    .line 489
    .line 490
    new-instance v3, Lo2/F0$g;

    .line 491
    .line 492
    sget v4, Le/l;->co:I

    .line 493
    .line 494
    invoke-direct {v3, v4, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 495
    .line 496
    .line 497
    new-instance v4, Lo2/F0$g;

    .line 498
    .line 499
    sget v5, Le/l;->bp:I

    .line 500
    .line 501
    invoke-direct {v4, v5, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 502
    .line 503
    .line 504
    filled-new-array {v1, v2, v3, v4}, [Lo2/F0$g;

    .line 505
    .line 506
    .line 507
    move-result-object v1

    .line 508
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 509
    .line 510
    .line 511
    move-result-object v1

    .line 512
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 513
    .line 514
    .line 515
    move-result-object v18

    .line 516
    new-instance v0, Lo2/A0$d;

    .line 517
    .line 518
    sget-object v1, Lo2/K0;->LowLevelDnsRequestTimeout:Lo2/K0;

    .line 519
    .line 520
    invoke-direct {v0, v1}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 521
    .line 522
    .line 523
    new-instance v1, Lo2/F0$g;

    .line 524
    .line 525
    sget v2, Le/l;->jo:I

    .line 526
    .line 527
    invoke-direct {v1, v2, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 528
    .line 529
    .line 530
    invoke-static {v1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 531
    .line 532
    .line 533
    move-result-object v1

    .line 534
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 535
    .line 536
    .line 537
    move-result-object v19

    .line 538
    new-instance v0, Lo2/A0$d;

    .line 539
    .line 540
    sget-object v1, Lo2/K0;->LowLevelProtectionTcpKeepAlive:Lo2/K0;

    .line 541
    .line 542
    invoke-direct {v0, v1}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 543
    .line 544
    .line 545
    new-instance v1, Lo2/F0$g;

    .line 546
    .line 547
    sget v2, Le/l;->Bp:I

    .line 548
    .line 549
    invoke-direct {v1, v2, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 550
    .line 551
    .line 552
    new-instance v2, Lo2/F0$g;

    .line 553
    .line 554
    sget v3, Le/l;->Fp:I

    .line 555
    .line 556
    invoke-direct {v2, v3, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 557
    .line 558
    .line 559
    filled-new-array {v1, v2}, [Lo2/F0$g;

    .line 560
    .line 561
    .line 562
    move-result-object v1

    .line 563
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 564
    .line 565
    .line 566
    move-result-object v1

    .line 567
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 568
    .line 569
    .line 570
    move-result-object v20

    .line 571
    new-instance v0, Lo2/A0$d;

    .line 572
    .line 573
    sget-object v1, Lo2/K0;->AdvancedLoggingLevel:Lo2/K0;

    .line 574
    .line 575
    invoke-direct {v0, v1}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 576
    .line 577
    .line 578
    new-instance v1, Lo2/F0$g;

    .line 579
    .line 580
    sget v2, Le/l;->rh:I

    .line 581
    .line 582
    invoke-direct {v1, v2, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 583
    .line 584
    .line 585
    new-instance v2, Lo2/F0$g;

    .line 586
    .line 587
    sget v3, Le/l;->qh:I

    .line 588
    .line 589
    invoke-direct {v2, v3, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 590
    .line 591
    .line 592
    new-instance v3, Lo2/F0$g;

    .line 593
    .line 594
    sget v4, Le/l;->oh:I

    .line 595
    .line 596
    invoke-direct {v3, v4, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 597
    .line 598
    .line 599
    new-instance v4, Lo2/F0$g;

    .line 600
    .line 601
    sget v5, Le/l;->nh:I

    .line 602
    .line 603
    const-string v8, ""

    .line 604
    .line 605
    invoke-static {v8}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 606
    .line 607
    .line 608
    move-result-object v8

    .line 609
    invoke-direct {v4, v5, v8}, Lo2/F0$g;-><init>(ILjava/util/List;)V

    .line 610
    .line 611
    .line 612
    filled-new-array {v1, v2, v3, v4}, [Lo2/F0$g;

    .line 613
    .line 614
    .line 615
    move-result-object v1

    .line 616
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 617
    .line 618
    .line 619
    move-result-object v1

    .line 620
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 621
    .line 622
    .line 623
    move-result-object v21

    .line 624
    new-instance v0, Lo2/A0$d;

    .line 625
    .line 626
    sget-object v1, Lo2/K0;->NetworkRoutingMode:Lo2/K0;

    .line 627
    .line 628
    invoke-direct {v0, v1}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 629
    .line 630
    .line 631
    new-instance v1, Lo2/F0$g;

    .line 632
    .line 633
    sget v2, Le/l;->Gy:I

    .line 634
    .line 635
    invoke-direct {v1, v2, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 636
    .line 637
    .line 638
    new-instance v2, Lo2/F0$g;

    .line 639
    .line 640
    sget v3, Le/l;->Hy:I

    .line 641
    .line 642
    invoke-direct {v2, v3, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 643
    .line 644
    .line 645
    new-instance v3, Lo2/F0$g;

    .line 646
    .line 647
    sget v4, Le/l;->Dy:I

    .line 648
    .line 649
    invoke-direct {v3, v4, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 650
    .line 651
    .line 652
    new-instance v4, Lo2/F0$g;

    .line 653
    .line 654
    sget v5, Le/l;->Fy:I

    .line 655
    .line 656
    invoke-direct {v4, v5, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 657
    .line 658
    .line 659
    new-instance v5, Lo2/F0$g;

    .line 660
    .line 661
    sget v8, Le/l;->Iy:I

    .line 662
    .line 663
    invoke-direct {v5, v8, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 664
    .line 665
    .line 666
    new-instance v8, Lo2/F0$g;

    .line 667
    .line 668
    move-object/from16 p1, v15

    .line 669
    .line 670
    sget v15, Le/l;->Ly:I

    .line 671
    .line 672
    invoke-direct {v8, v15, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 673
    .line 674
    .line 675
    new-instance v15, Lo2/F0$g;

    .line 676
    .line 677
    move-object/from16 v29, v14

    .line 678
    .line 679
    sget v14, Le/l;->My:I

    .line 680
    .line 681
    invoke-direct {v15, v14, v7, v6, v7}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 682
    .line 683
    .line 684
    move-object/from16 v22, v1

    .line 685
    .line 686
    move-object/from16 v23, v2

    .line 687
    .line 688
    move-object/from16 v24, v3

    .line 689
    .line 690
    move-object/from16 v25, v4

    .line 691
    .line 692
    move-object/from16 v26, v5

    .line 693
    .line 694
    move-object/from16 v27, v8

    .line 695
    .line 696
    move-object/from16 v28, v15

    .line 697
    .line 698
    filled-new-array/range {v22 .. v28}, [Lo2/F0$g;

    .line 699
    .line 700
    .line 701
    move-result-object v1

    .line 702
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 703
    .line 704
    .line 705
    move-result-object v1

    .line 706
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 707
    .line 708
    .line 709
    move-result-object v22

    .line 710
    move-object/from16 v14, v29

    .line 711
    .line 712
    move-object/from16 v15, p1

    .line 713
    .line 714
    filled-new-array/range {v9 .. v22}, [Le7/n;

    .line 715
    .line 716
    .line 717
    move-result-object v0

    .line 718
    invoke-static {v0}, Lf7/L;->k([Le7/n;)Ljava/util/Map;

    .line 719
    .line 720
    .line 721
    move-result-object v0

    .line 722
    move-object/from16 v1, p0

    .line 723
    .line 724
    iput-object v0, v1, Lq2/d;->a:Ljava/util/Map;

    .line 725
    .line 726
    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lo2/A0;",
            "Ljava/util/List<",
            "Lo2/F0;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lq2/d;->a:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method
