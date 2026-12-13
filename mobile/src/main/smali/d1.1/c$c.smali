.class public final Ld1/c$c;
.super Lkotlin/jvm/internal/r;
.source "ApplicationStatisticsAssistant.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ld1/c;->d(LL5/l;Ljava/lang/String;)Lc1/d;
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

.field public final synthetic o:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lc1/i;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic p:Lkotlin/jvm/internal/F;

.field public final synthetic q:Ld1/c;

.field public final synthetic r:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lc1/e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Ljava/util/ArrayList;Ljava/util/ArrayList;Lkotlin/jvm/internal/F;Ld1/c;Ljava/util/HashMap;)V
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
            "Ljava/util/ArrayList<",
            "Lc1/i;",
            ">;",
            "Lkotlin/jvm/internal/F;",
            "Ld1/c;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lc1/e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ld1/c$c;->e:Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    iput-object p2, p0, Ld1/c$c;->i:Lkotlin/jvm/internal/F;

    .line 4
    .line 5
    iput-object p3, p0, Ld1/c$c;->j:Lkotlin/jvm/internal/F;

    .line 6
    .line 7
    iput-object p4, p0, Ld1/c$c;->k:Lkotlin/jvm/internal/F;

    .line 8
    .line 9
    iput-object p5, p0, Ld1/c$c;->l:Lkotlin/jvm/internal/F;

    .line 10
    .line 11
    iput-object p6, p0, Ld1/c$c;->m:Lkotlin/jvm/internal/F;

    .line 12
    .line 13
    iput-object p7, p0, Ld1/c$c;->n:Ljava/util/ArrayList;

    .line 14
    .line 15
    iput-object p8, p0, Ld1/c$c;->o:Ljava/util/ArrayList;

    .line 16
    .line 17
    iput-object p9, p0, Ld1/c$c;->p:Lkotlin/jvm/internal/F;

    .line 18
    .line 19
    iput-object p10, p0, Ld1/c$c;->q:Ld1/c;

    .line 20
    .line 21
    iput-object p11, p0, Ld1/c$c;->r:Ljava/util/HashMap;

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
    .locals 29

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
    sget-object v2, LC1/b;->ColumnBytesSent:LC1/b;

    .line 11
    .line 12
    invoke-virtual {v2}, LC1/b;->getKey()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-interface {v0, v2}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-eqz v2, :cond_9

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 23
    .line 24
    .line 25
    move-result-wide v6

    .line 26
    sget-object v2, LC1/b;->ColumnBytesReceived:LC1/b;

    .line 27
    .line 28
    invoke-virtual {v2}, LC1/b;->getKey()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-interface {v0, v2}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    if-eqz v2, :cond_8

    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 39
    .line 40
    .line 41
    move-result-wide v8

    .line 42
    sget-object v2, LC1/b;->ColumnBytesSaved:LC1/b;

    .line 43
    .line 44
    invoke-virtual {v2}, LC1/b;->getKey()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-interface {v0, v2}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    if-eqz v2, :cond_7

    .line 53
    .line 54
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 55
    .line 56
    .line 57
    move-result-wide v10

    .line 58
    sget-object v2, LC1/b;->ColumnBlockedAds:LC1/b;

    .line 59
    .line 60
    invoke-virtual {v2}, LC1/b;->getKey()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-interface {v0, v2}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    if-eqz v2, :cond_6

    .line 69
    .line 70
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 71
    .line 72
    .line 73
    move-result-wide v21

    .line 74
    sget-object v2, LC1/b;->ColumnBlockedTrackers:LC1/b;

    .line 75
    .line 76
    invoke-virtual {v2}, LC1/b;->getKey()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-interface {v0, v2}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    if-eqz v2, :cond_5

    .line 85
    .line 86
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 87
    .line 88
    .line 89
    move-result-wide v23

    .line 90
    sget-object v2, LC1/b;->ColumnTotalRequests:LC1/b;

    .line 91
    .line 92
    invoke-virtual {v2}, LC1/b;->getKey()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-interface {v0, v2}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    if-eqz v2, :cond_4

    .line 101
    .line 102
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 103
    .line 104
    .line 105
    move-result-wide v25

    .line 106
    sget-object v2, LC1/b;->ColumnAverageTime:LC1/b;

    .line 107
    .line 108
    invoke-virtual {v2}, LC1/b;->getKey()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-interface {v0, v2}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    if-eqz v2, :cond_3

    .line 117
    .line 118
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 119
    .line 120
    .line 121
    move-result-wide v27

    .line 122
    iget-object v2, v1, Ld1/c$c;->e:Lkotlin/jvm/internal/F;

    .line 123
    .line 124
    iget-wide v3, v2, Lkotlin/jvm/internal/F;->e:J

    .line 125
    .line 126
    add-long/2addr v3, v6

    .line 127
    iput-wide v3, v2, Lkotlin/jvm/internal/F;->e:J

    .line 128
    .line 129
    iget-object v2, v1, Ld1/c$c;->i:Lkotlin/jvm/internal/F;

    .line 130
    .line 131
    iget-wide v3, v2, Lkotlin/jvm/internal/F;->e:J

    .line 132
    .line 133
    add-long/2addr v3, v8

    .line 134
    iput-wide v3, v2, Lkotlin/jvm/internal/F;->e:J

    .line 135
    .line 136
    iget-object v2, v1, Ld1/c$c;->j:Lkotlin/jvm/internal/F;

    .line 137
    .line 138
    iget-wide v3, v2, Lkotlin/jvm/internal/F;->e:J

    .line 139
    .line 140
    add-long/2addr v3, v10

    .line 141
    iput-wide v3, v2, Lkotlin/jvm/internal/F;->e:J

    .line 142
    .line 143
    iget-object v2, v1, Ld1/c$c;->k:Lkotlin/jvm/internal/F;

    .line 144
    .line 145
    iget-wide v3, v2, Lkotlin/jvm/internal/F;->e:J

    .line 146
    .line 147
    add-long v3, v3, v21

    .line 148
    .line 149
    iput-wide v3, v2, Lkotlin/jvm/internal/F;->e:J

    .line 150
    .line 151
    iget-object v2, v1, Ld1/c$c;->l:Lkotlin/jvm/internal/F;

    .line 152
    .line 153
    iget-wide v3, v2, Lkotlin/jvm/internal/F;->e:J

    .line 154
    .line 155
    add-long v3, v3, v23

    .line 156
    .line 157
    iput-wide v3, v2, Lkotlin/jvm/internal/F;->e:J

    .line 158
    .line 159
    iget-object v2, v1, Ld1/c$c;->m:Lkotlin/jvm/internal/F;

    .line 160
    .line 161
    iget-wide v3, v2, Lkotlin/jvm/internal/F;->e:J

    .line 162
    .line 163
    add-long v3, v3, v25

    .line 164
    .line 165
    iput-wide v3, v2, Lkotlin/jvm/internal/F;->e:J

    .line 166
    .line 167
    iget-object v2, v1, Ld1/c$c;->n:Ljava/util/ArrayList;

    .line 168
    .line 169
    new-instance v3, Lc1/i;

    .line 170
    .line 171
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 172
    .line 173
    .line 174
    move-result-wide v13

    .line 175
    move-object v12, v3

    .line 176
    move-wide/from16 v15, v21

    .line 177
    .line 178
    move-wide/from16 v17, v23

    .line 179
    .line 180
    move-wide/from16 v19, v25

    .line 181
    .line 182
    invoke-direct/range {v12 .. v20}, Lc1/i;-><init>(JJJJ)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    iget-object v2, v1, Ld1/c$c;->o:Ljava/util/ArrayList;

    .line 189
    .line 190
    new-instance v12, Lc1/i;

    .line 191
    .line 192
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 193
    .line 194
    .line 195
    move-result-wide v4

    .line 196
    move-object v3, v12

    .line 197
    invoke-direct/range {v3 .. v11}, Lc1/i;-><init>(JJJJ)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v2, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    iget-object v2, v1, Ld1/c$c;->p:Lkotlin/jvm/internal/F;

    .line 204
    .line 205
    iget-wide v3, v2, Lkotlin/jvm/internal/F;->e:J

    .line 206
    .line 207
    cmp-long v5, v3, v27

    .line 208
    .line 209
    if-lez v5, :cond_0

    .line 210
    .line 211
    move-wide/from16 v3, v27

    .line 212
    .line 213
    :cond_0
    iput-wide v3, v2, Lkotlin/jvm/internal/F;->e:J

    .line 214
    .line 215
    sget-object v2, Ld1/c$b;->ColumnCompanyId:Ld1/c$b;

    .line 216
    .line 217
    invoke-virtual {v2}, Ld1/c$b;->getKey()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    invoke-interface {v0, v2}, Lh4/e;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    if-eqz v0, :cond_1

    .line 226
    .line 227
    invoke-static {v0}, Lx3/v;->e(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    check-cast v0, Ljava/lang/String;

    .line 232
    .line 233
    goto :goto_0

    .line 234
    :catchall_0
    move-exception v0

    .line 235
    goto/16 :goto_1

    .line 236
    .line 237
    :cond_1
    const/4 v0, 0x0

    .line 238
    :goto_0
    if-eqz v0, :cond_a

    .line 239
    .line 240
    iget-object v2, v1, Ld1/c$c;->q:Ld1/c;

    .line 241
    .line 242
    invoke-static {v2}, Ld1/c;->a(Ld1/c;)LW2/c;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    invoke-virtual {v2, v0}, LW2/c;->e(Ljava/lang/String;)Lt1/c;

    .line 247
    .line 248
    .line 249
    move-result-object v13

    .line 250
    if-eqz v13, :cond_a

    .line 251
    .line 252
    iget-object v0, v1, Ld1/c$c;->r:Ljava/util/HashMap;

    .line 253
    .line 254
    iget-object v2, v1, Ld1/c$c;->q:Ld1/c;

    .line 255
    .line 256
    invoke-virtual {v13}, Lt1/c;->e()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v3

    .line 260
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v4

    .line 264
    if-nez v4, :cond_2

    .line 265
    .line 266
    new-instance v4, Lc1/e;

    .line 267
    .line 268
    invoke-static {v2}, Ld1/c;->a(Ld1/c;)LW2/c;

    .line 269
    .line 270
    .line 271
    move-result-object v2

    .line 272
    invoke-virtual {v13}, Lt1/c;->f()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v5

    .line 276
    invoke-virtual {v2, v5}, LW2/c;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v14

    .line 280
    move-object v12, v4

    .line 281
    move-wide/from16 v15, v21

    .line 282
    .line 283
    move-wide/from16 v17, v23

    .line 284
    .line 285
    move-wide/from16 v19, v25

    .line 286
    .line 287
    invoke-direct/range {v12 .. v20}, Lc1/e;-><init>(Lt1/c;Ljava/lang/String;JJJ)V

    .line 288
    .line 289
    .line 290
    invoke-interface {v0, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    :cond_2
    check-cast v4, Lc1/e;

    .line 294
    .line 295
    goto :goto_2

    .line 296
    :cond_3
    invoke-static {}, Ld1/c;->b()LC3/n;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    const-string v2, "Failed to get average time"

    .line 301
    .line 302
    invoke-interface {v0, v2}, LC3/n;->error(Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    return-void

    .line 306
    :cond_4
    invoke-static {}, Ld1/c;->b()LC3/n;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    const-string v2, "Failed to get total requests"

    .line 311
    .line 312
    invoke-interface {v0, v2}, LC3/n;->error(Ljava/lang/String;)V

    .line 313
    .line 314
    .line 315
    return-void

    .line 316
    :cond_5
    invoke-static {}, Ld1/c;->b()LC3/n;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    const-string v2, "Failed to get blocked trackers"

    .line 321
    .line 322
    invoke-interface {v0, v2}, LC3/n;->error(Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    return-void

    .line 326
    :cond_6
    invoke-static {}, Ld1/c;->b()LC3/n;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    const-string v2, "Failed to get blocked ads"

    .line 331
    .line 332
    invoke-interface {v0, v2}, LC3/n;->error(Ljava/lang/String;)V

    .line 333
    .line 334
    .line 335
    return-void

    .line 336
    :cond_7
    invoke-static {}, Ld1/c;->b()LC3/n;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    const-string v2, "Failed to get bytes saved"

    .line 341
    .line 342
    invoke-interface {v0, v2}, LC3/n;->error(Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    return-void

    .line 346
    :cond_8
    invoke-static {}, Ld1/c;->b()LC3/n;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    const-string v2, "Failed to get bytes received"

    .line 351
    .line 352
    invoke-interface {v0, v2}, LC3/n;->error(Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    return-void

    .line 356
    :cond_9
    invoke-static {}, Ld1/c;->b()LC3/n;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    const-string v2, "Failed to get bytes sent"

    .line 361
    .line 362
    invoke-interface {v0, v2}, LC3/n;->error(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 363
    .line 364
    .line 365
    return-void

    .line 366
    :goto_1
    invoke-static {}, Ld1/c;->b()LC3/n;

    .line 367
    .line 368
    .line 369
    move-result-object v2

    .line 370
    const-string v3, "An error occurred while accessing the cursor\'s row"

    .line 371
    .line 372
    invoke-interface {v2, v3, v0}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 373
    .line 374
    .line 375
    :cond_a
    :goto_2
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lh4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ld1/c$c;->a(Lh4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
