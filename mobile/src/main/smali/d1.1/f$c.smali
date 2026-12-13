.class public final Ld1/f$c;
.super Lkotlin/jvm/internal/r;
.source "DomainStatisticsAssistant.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ld1/f;->c(LL5/l;Ljava/lang/String;)Lc1/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lh4/e;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lh4/e;",
        "row",
        "Le7/E;",
        "a",
        "(Lh4/e;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lkotlin/jvm/internal/F;

.field public final synthetic i:Lkotlin/jvm/internal/F;

.field public final synthetic j:Lkotlin/jvm/internal/F;

.field public final synthetic k:Lkotlin/jvm/internal/F;

.field public final synthetic l:Lkotlin/jvm/internal/F;

.field public final synthetic m:Lkotlin/jvm/internal/F;

.field public final synthetic n:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lc1/i;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic o:Ljava/lang/String;

.field public final synthetic p:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lc1/g;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic q:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lc1/c;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic r:Lkotlin/jvm/internal/F;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Ljava/util/ArrayList;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/HashMap;Lkotlin/jvm/internal/F;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/F;",
            "Lkotlin/jvm/internal/F;",
            "Lkotlin/jvm/internal/F;",
            "Lkotlin/jvm/internal/F;",
            "Lkotlin/jvm/internal/F;",
            "Lkotlin/jvm/internal/F;",
            "Ljava/util/ArrayList<",
            "Lc1/i;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lc1/g;",
            ">;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lc1/c;",
            ">;",
            "Lkotlin/jvm/internal/F;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ld1/f$c;->e:Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    iput-object p2, p0, Ld1/f$c;->i:Lkotlin/jvm/internal/F;

    .line 4
    .line 5
    iput-object p3, p0, Ld1/f$c;->j:Lkotlin/jvm/internal/F;

    .line 6
    .line 7
    iput-object p4, p0, Ld1/f$c;->k:Lkotlin/jvm/internal/F;

    .line 8
    .line 9
    iput-object p5, p0, Ld1/f$c;->l:Lkotlin/jvm/internal/F;

    .line 10
    .line 11
    iput-object p6, p0, Ld1/f$c;->m:Lkotlin/jvm/internal/F;

    .line 12
    .line 13
    iput-object p7, p0, Ld1/f$c;->n:Ljava/util/ArrayList;

    .line 14
    .line 15
    iput-object p8, p0, Ld1/f$c;->o:Ljava/lang/String;

    .line 16
    .line 17
    iput-object p9, p0, Ld1/f$c;->p:Ljava/util/HashMap;

    .line 18
    .line 19
    iput-object p10, p0, Ld1/f$c;->q:Ljava/util/HashMap;

    .line 20
    .line 21
    iput-object p11, p0, Ld1/f$c;->r:Lkotlin/jvm/internal/F;

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 25
    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final a(Lh4/e;)V
    .locals 30

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const-string v2, "row"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :try_start_0
    sget-object v2, LC1/b;->ColumnServerAddress:LC1/b;

    .line 11
    .line 12
    invoke-virtual {v2}, LC1/b;->getKey()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-interface {v0, v2}, Lh4/e;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    sget-object v3, LC1/b;->ColumnPackageName:LC1/b;

    .line 21
    .line 22
    invoke-virtual {v3}, LC1/b;->getKey()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-interface {v0, v3}, Lh4/e;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v12

    .line 30
    if-eqz v2, :cond_c

    .line 31
    .line 32
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-nez v3, :cond_0

    .line 37
    .line 38
    goto/16 :goto_2

    .line 39
    .line 40
    :cond_0
    if-eqz v12, :cond_c

    .line 41
    .line 42
    invoke-interface {v12}, Ljava/lang/CharSequence;->length()I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-nez v3, :cond_1

    .line 47
    .line 48
    goto/16 :goto_2

    .line 49
    .line 50
    :cond_1
    sget-object v3, LC1/b;->ColumnAverageTime:LC1/b;

    .line 51
    .line 52
    invoke-virtual {v3}, LC1/b;->getKey()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-interface {v0, v3}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    if-eqz v3, :cond_b

    .line 61
    .line 62
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 63
    .line 64
    .line 65
    move-result-wide v9

    .line 66
    sget-object v3, LC1/b;->ColumnBlockedAds:LC1/b;

    .line 67
    .line 68
    invoke-virtual {v3}, LC1/b;->getKey()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-interface {v0, v3}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    if-eqz v3, :cond_a

    .line 77
    .line 78
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 79
    .line 80
    .line 81
    move-result-wide v22

    .line 82
    sget-object v3, LC1/b;->ColumnBlockedTrackers:LC1/b;

    .line 83
    .line 84
    invoke-virtual {v3}, LC1/b;->getKey()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    invoke-interface {v0, v3}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    if-eqz v3, :cond_9

    .line 93
    .line 94
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 95
    .line 96
    .line 97
    move-result-wide v24

    .line 98
    sget-object v3, LC1/b;->ColumnTotalRequests:LC1/b;

    .line 99
    .line 100
    invoke-virtual {v3}, LC1/b;->getKey()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    invoke-interface {v0, v3}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    if-eqz v3, :cond_8

    .line 109
    .line 110
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 111
    .line 112
    .line 113
    move-result-wide v26

    .line 114
    sget-object v3, LC1/b;->ColumnBytesSaved:LC1/b;

    .line 115
    .line 116
    invoke-virtual {v3}, LC1/b;->getKey()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    invoke-interface {v0, v3}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    if-eqz v3, :cond_7

    .line 125
    .line 126
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 127
    .line 128
    .line 129
    move-result-wide v3

    .line 130
    sget-object v5, LC1/b;->ColumnBytesSent:LC1/b;

    .line 131
    .line 132
    invoke-virtual {v5}, LC1/b;->getKey()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    invoke-interface {v0, v5}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    if-eqz v5, :cond_6

    .line 141
    .line 142
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 143
    .line 144
    .line 145
    move-result-wide v5

    .line 146
    sget-object v7, LC1/b;->ColumnBytesReceived:LC1/b;

    .line 147
    .line 148
    invoke-virtual {v7}, LC1/b;->getKey()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v7

    .line 152
    invoke-interface {v0, v7}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    if-eqz v0, :cond_5

    .line 157
    .line 158
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 159
    .line 160
    .line 161
    move-result-wide v7

    .line 162
    iget-object v0, v1, Ld1/f$c;->e:Lkotlin/jvm/internal/F;

    .line 163
    .line 164
    iget-wide v13, v0, Lkotlin/jvm/internal/F;->e:J

    .line 165
    .line 166
    add-long/2addr v13, v5

    .line 167
    iput-wide v13, v0, Lkotlin/jvm/internal/F;->e:J

    .line 168
    .line 169
    iget-object v0, v1, Ld1/f$c;->i:Lkotlin/jvm/internal/F;

    .line 170
    .line 171
    iget-wide v13, v0, Lkotlin/jvm/internal/F;->e:J

    .line 172
    .line 173
    add-long/2addr v13, v7

    .line 174
    iput-wide v13, v0, Lkotlin/jvm/internal/F;->e:J

    .line 175
    .line 176
    iget-object v0, v1, Ld1/f$c;->j:Lkotlin/jvm/internal/F;

    .line 177
    .line 178
    iget-wide v13, v0, Lkotlin/jvm/internal/F;->e:J

    .line 179
    .line 180
    add-long/2addr v13, v3

    .line 181
    iput-wide v13, v0, Lkotlin/jvm/internal/F;->e:J

    .line 182
    .line 183
    iget-object v0, v1, Ld1/f$c;->k:Lkotlin/jvm/internal/F;

    .line 184
    .line 185
    iget-wide v13, v0, Lkotlin/jvm/internal/F;->e:J

    .line 186
    .line 187
    add-long v13, v13, v22

    .line 188
    .line 189
    iput-wide v13, v0, Lkotlin/jvm/internal/F;->e:J

    .line 190
    .line 191
    iget-object v0, v1, Ld1/f$c;->l:Lkotlin/jvm/internal/F;

    .line 192
    .line 193
    iget-wide v13, v0, Lkotlin/jvm/internal/F;->e:J

    .line 194
    .line 195
    add-long v13, v13, v24

    .line 196
    .line 197
    iput-wide v13, v0, Lkotlin/jvm/internal/F;->e:J

    .line 198
    .line 199
    iget-object v0, v1, Ld1/f$c;->m:Lkotlin/jvm/internal/F;

    .line 200
    .line 201
    iget-wide v13, v0, Lkotlin/jvm/internal/F;->e:J

    .line 202
    .line 203
    add-long v13, v13, v26

    .line 204
    .line 205
    iput-wide v13, v0, Lkotlin/jvm/internal/F;->e:J

    .line 206
    .line 207
    iget-object v0, v1, Ld1/f$c;->n:Ljava/util/ArrayList;

    .line 208
    .line 209
    new-instance v11, Lc1/i;

    .line 210
    .line 211
    move-object v13, v11

    .line 212
    move-wide v14, v9

    .line 213
    move-wide/from16 v16, v22

    .line 214
    .line 215
    move-wide/from16 v18, v24

    .line 216
    .line 217
    move-wide/from16 v20, v26

    .line 218
    .line 219
    invoke-direct/range {v13 .. v21}, Lc1/i;-><init>(JJJJ)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v0, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    iget-object v0, v1, Ld1/f$c;->n:Ljava/util/ArrayList;

    .line 226
    .line 227
    new-instance v11, Lc1/i;

    .line 228
    .line 229
    move-object v13, v11

    .line 230
    move-wide v14, v9

    .line 231
    move-wide/from16 v16, v3

    .line 232
    .line 233
    move-wide/from16 v18, v5

    .line 234
    .line 235
    move-wide/from16 v20, v7

    .line 236
    .line 237
    invoke-direct/range {v13 .. v21}, Lc1/i;-><init>(JJJJ)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v0, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    iget-object v0, v1, Ld1/f$c;->o:Ljava/lang/String;

    .line 244
    .line 245
    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v0

    .line 249
    if-nez v0, :cond_3

    .line 250
    .line 251
    iget-object v0, v1, Ld1/f$c;->p:Ljava/util/HashMap;

    .line 252
    .line 253
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v3

    .line 257
    if-nez v3, :cond_2

    .line 258
    .line 259
    new-instance v11, Lc1/g;

    .line 260
    .line 261
    const-wide/16 v7, 0x0

    .line 262
    .line 263
    const-wide/16 v13, 0x0

    .line 264
    .line 265
    const-wide/16 v5, 0x0

    .line 266
    .line 267
    move-object v3, v11

    .line 268
    move-object v4, v2

    .line 269
    move-wide/from16 v28, v9

    .line 270
    .line 271
    move-wide v9, v13

    .line 272
    invoke-direct/range {v3 .. v10}, Lc1/g;-><init>(Ljava/lang/String;JJJ)V

    .line 273
    .line 274
    .line 275
    invoke-interface {v0, v2, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-object v3, v11

    .line 279
    goto :goto_0

    .line 280
    :catchall_0
    move-exception v0

    .line 281
    goto/16 :goto_3

    .line 282
    .line 283
    :cond_2
    move-wide/from16 v28, v9

    .line 284
    .line 285
    :goto_0
    move-object v13, v3

    .line 286
    check-cast v13, Lc1/g;

    .line 287
    .line 288
    move-wide/from16 v14, v22

    .line 289
    .line 290
    move-wide/from16 v16, v24

    .line 291
    .line 292
    move-wide/from16 v18, v26

    .line 293
    .line 294
    invoke-virtual/range {v13 .. v19}, Lc1/g;->e(JJJ)V

    .line 295
    .line 296
    .line 297
    goto :goto_1

    .line 298
    :cond_3
    move-wide/from16 v28, v9

    .line 299
    .line 300
    :goto_1
    iget-object v0, v1, Ld1/f$c;->q:Ljava/util/HashMap;

    .line 301
    .line 302
    invoke-interface {v0, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object v2

    .line 306
    if-nez v2, :cond_4

    .line 307
    .line 308
    new-instance v2, Lc1/c;

    .line 309
    .line 310
    const-wide/16 v8, 0x0

    .line 311
    .line 312
    const-wide/16 v10, 0x0

    .line 313
    .line 314
    const-wide/16 v6, 0x0

    .line 315
    .line 316
    move-object v4, v2

    .line 317
    move-object v5, v12

    .line 318
    invoke-direct/range {v4 .. v11}, Lc1/c;-><init>(Ljava/lang/String;JJJ)V

    .line 319
    .line 320
    .line 321
    invoke-interface {v0, v12, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    :cond_4
    move-object v13, v2

    .line 325
    check-cast v13, Lc1/c;

    .line 326
    .line 327
    move-wide/from16 v14, v22

    .line 328
    .line 329
    move-wide/from16 v16, v24

    .line 330
    .line 331
    move-wide/from16 v18, v26

    .line 332
    .line 333
    invoke-virtual/range {v13 .. v19}, Lc1/c;->d(JJJ)V

    .line 334
    .line 335
    .line 336
    iget-object v0, v1, Ld1/f$c;->r:Lkotlin/jvm/internal/F;

    .line 337
    .line 338
    iget-wide v2, v0, Lkotlin/jvm/internal/F;->e:J

    .line 339
    .line 340
    move-wide/from16 v4, v28

    .line 341
    .line 342
    cmp-long v2, v4, v2

    .line 343
    .line 344
    if-gez v2, :cond_d

    .line 345
    .line 346
    iput-wide v4, v0, Lkotlin/jvm/internal/F;->e:J

    .line 347
    .line 348
    goto :goto_4

    .line 349
    :cond_5
    invoke-static {}, Ld1/f;->a()LC3/n;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    const-string v2, "Failed to get bytes received"

    .line 354
    .line 355
    invoke-interface {v0, v2}, LC3/n;->error(Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    return-void

    .line 359
    :cond_6
    invoke-static {}, Ld1/f;->a()LC3/n;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    const-string v2, "Failed to get bytes sent"

    .line 364
    .line 365
    invoke-interface {v0, v2}, LC3/n;->error(Ljava/lang/String;)V

    .line 366
    .line 367
    .line 368
    return-void

    .line 369
    :cond_7
    invoke-static {}, Ld1/f;->a()LC3/n;

    .line 370
    .line 371
    .line 372
    move-result-object v0

    .line 373
    const-string v2, "Failed to get bytes saved"

    .line 374
    .line 375
    invoke-interface {v0, v2}, LC3/n;->error(Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    return-void

    .line 379
    :cond_8
    invoke-static {}, Ld1/f;->a()LC3/n;

    .line 380
    .line 381
    .line 382
    move-result-object v0

    .line 383
    const-string v2, "Failed to get total requests"

    .line 384
    .line 385
    invoke-interface {v0, v2}, LC3/n;->error(Ljava/lang/String;)V

    .line 386
    .line 387
    .line 388
    return-void

    .line 389
    :cond_9
    invoke-static {}, Ld1/f;->a()LC3/n;

    .line 390
    .line 391
    .line 392
    move-result-object v0

    .line 393
    const-string v2, "Failed to get blocked trackers"

    .line 394
    .line 395
    invoke-interface {v0, v2}, LC3/n;->error(Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    return-void

    .line 399
    :cond_a
    invoke-static {}, Ld1/f;->a()LC3/n;

    .line 400
    .line 401
    .line 402
    move-result-object v0

    .line 403
    const-string v2, "Failed to get blocked ads"

    .line 404
    .line 405
    invoke-interface {v0, v2}, LC3/n;->error(Ljava/lang/String;)V

    .line 406
    .line 407
    .line 408
    return-void

    .line 409
    :cond_b
    invoke-static {}, Ld1/f;->a()LC3/n;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    const-string v2, "Failed to get average time"

    .line 414
    .line 415
    invoke-interface {v0, v2}, LC3/n;->error(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 416
    .line 417
    .line 418
    :cond_c
    :goto_2
    return-void

    .line 419
    :goto_3
    invoke-static {}, Ld1/f;->a()LC3/n;

    .line 420
    .line 421
    .line 422
    move-result-object v2

    .line 423
    const-string v3, "An error occurred while accessing the cursor\'s row"

    .line 424
    .line 425
    invoke-interface {v2, v3, v0}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 426
    .line 427
    .line 428
    :cond_d
    :goto_4
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lh4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ld1/f$c;->a(Lh4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
