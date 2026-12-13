.class public final Ld1/j$b;
.super Lkotlin/jvm/internal/r;
.source "SubdomainStatisticsAssistant.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ld1/j;->c(LL5/l;Ljava/lang/String;)Lc1/q;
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

.field public final synthetic n:Lkotlin/jvm/internal/F;

.field public final synthetic o:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lc1/i;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic p:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lc1/i;",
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


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/HashMap;)V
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
            "Lkotlin/jvm/internal/F;",
            "Ljava/util/ArrayList<",
            "Lc1/i;",
            ">;",
            "Ljava/util/ArrayList<",
            "Lc1/i;",
            ">;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lc1/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ld1/j$b;->e:Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    iput-object p2, p0, Ld1/j$b;->i:Lkotlin/jvm/internal/F;

    .line 4
    .line 5
    iput-object p3, p0, Ld1/j$b;->j:Lkotlin/jvm/internal/F;

    .line 6
    .line 7
    iput-object p4, p0, Ld1/j$b;->k:Lkotlin/jvm/internal/F;

    .line 8
    .line 9
    iput-object p5, p0, Ld1/j$b;->l:Lkotlin/jvm/internal/F;

    .line 10
    .line 11
    iput-object p6, p0, Ld1/j$b;->m:Lkotlin/jvm/internal/F;

    .line 12
    .line 13
    iput-object p7, p0, Ld1/j$b;->n:Lkotlin/jvm/internal/F;

    .line 14
    .line 15
    iput-object p8, p0, Ld1/j$b;->o:Ljava/util/ArrayList;

    .line 16
    .line 17
    iput-object p9, p0, Ld1/j$b;->p:Ljava/util/ArrayList;

    .line 18
    .line 19
    iput-object p10, p0, Ld1/j$b;->q:Ljava/util/HashMap;

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final a(Lh4/e;)V
    .locals 28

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
    sget-object v2, LC1/b;->ColumnPackageName:LC1/b;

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
    if-nez v2, :cond_0

    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    sget-object v3, LC1/b;->ColumnBytesSaved:LC1/b;

    .line 24
    .line 25
    invoke-virtual {v3}, LC1/b;->getKey()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-interface {v0, v3}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    if-eqz v3, :cond_9

    .line 34
    .line 35
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 36
    .line 37
    .line 38
    move-result-wide v7

    .line 39
    sget-object v3, LC1/b;->ColumnBytesSent:LC1/b;

    .line 40
    .line 41
    invoke-virtual {v3}, LC1/b;->getKey()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-interface {v0, v3}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    if-eqz v3, :cond_8

    .line 50
    .line 51
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 52
    .line 53
    .line 54
    move-result-wide v11

    .line 55
    sget-object v3, LC1/b;->ColumnBytesReceived:LC1/b;

    .line 56
    .line 57
    invoke-virtual {v3}, LC1/b;->getKey()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-interface {v0, v3}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    if-eqz v3, :cond_7

    .line 66
    .line 67
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 68
    .line 69
    .line 70
    move-result-wide v9

    .line 71
    sget-object v3, LC1/b;->ColumnTotalRequests:LC1/b;

    .line 72
    .line 73
    invoke-virtual {v3}, LC1/b;->getKey()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-interface {v0, v3}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    if-eqz v3, :cond_6

    .line 82
    .line 83
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 84
    .line 85
    .line 86
    move-result-wide v22

    .line 87
    sget-object v3, LC1/b;->ColumnBlockedAds:LC1/b;

    .line 88
    .line 89
    invoke-virtual {v3}, LC1/b;->getKey()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-interface {v0, v3}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    if-eqz v3, :cond_5

    .line 98
    .line 99
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 100
    .line 101
    .line 102
    move-result-wide v24

    .line 103
    sget-object v3, LC1/b;->ColumnBlockedTrackers:LC1/b;

    .line 104
    .line 105
    invoke-virtual {v3}, LC1/b;->getKey()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    invoke-interface {v0, v3}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    if-eqz v3, :cond_4

    .line 114
    .line 115
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 116
    .line 117
    .line 118
    move-result-wide v26

    .line 119
    sget-object v3, LC1/b;->ColumnAverageTime:LC1/b;

    .line 120
    .line 121
    invoke-virtual {v3}, LC1/b;->getKey()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    invoke-interface {v0, v3}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    if-eqz v0, :cond_3

    .line 130
    .line 131
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 132
    .line 133
    .line 134
    move-result-wide v5

    .line 135
    iget-object v0, v1, Ld1/j$b;->e:Lkotlin/jvm/internal/F;

    .line 136
    .line 137
    iget-wide v3, v0, Lkotlin/jvm/internal/F;->e:J

    .line 138
    .line 139
    add-long/2addr v3, v11

    .line 140
    iput-wide v3, v0, Lkotlin/jvm/internal/F;->e:J

    .line 141
    .line 142
    iget-object v0, v1, Ld1/j$b;->i:Lkotlin/jvm/internal/F;

    .line 143
    .line 144
    iget-wide v3, v0, Lkotlin/jvm/internal/F;->e:J

    .line 145
    .line 146
    add-long/2addr v3, v9

    .line 147
    iput-wide v3, v0, Lkotlin/jvm/internal/F;->e:J

    .line 148
    .line 149
    iget-object v0, v1, Ld1/j$b;->j:Lkotlin/jvm/internal/F;

    .line 150
    .line 151
    iget-wide v3, v0, Lkotlin/jvm/internal/F;->e:J

    .line 152
    .line 153
    add-long/2addr v3, v7

    .line 154
    iput-wide v3, v0, Lkotlin/jvm/internal/F;->e:J

    .line 155
    .line 156
    iget-object v0, v1, Ld1/j$b;->k:Lkotlin/jvm/internal/F;

    .line 157
    .line 158
    iget-wide v3, v0, Lkotlin/jvm/internal/F;->e:J

    .line 159
    .line 160
    add-long v3, v3, v24

    .line 161
    .line 162
    iput-wide v3, v0, Lkotlin/jvm/internal/F;->e:J

    .line 163
    .line 164
    iget-object v0, v1, Ld1/j$b;->l:Lkotlin/jvm/internal/F;

    .line 165
    .line 166
    iget-wide v3, v0, Lkotlin/jvm/internal/F;->e:J

    .line 167
    .line 168
    add-long v3, v3, v26

    .line 169
    .line 170
    iput-wide v3, v0, Lkotlin/jvm/internal/F;->e:J

    .line 171
    .line 172
    iget-object v0, v1, Ld1/j$b;->m:Lkotlin/jvm/internal/F;

    .line 173
    .line 174
    iget-wide v3, v0, Lkotlin/jvm/internal/F;->e:J

    .line 175
    .line 176
    add-long v3, v3, v22

    .line 177
    .line 178
    iput-wide v3, v0, Lkotlin/jvm/internal/F;->e:J

    .line 179
    .line 180
    iget-object v0, v1, Ld1/j$b;->n:Lkotlin/jvm/internal/F;

    .line 181
    .line 182
    iget-wide v3, v0, Lkotlin/jvm/internal/F;->e:J

    .line 183
    .line 184
    cmp-long v3, v5, v3

    .line 185
    .line 186
    if-gez v3, :cond_1

    .line 187
    .line 188
    iput-wide v5, v0, Lkotlin/jvm/internal/F;->e:J

    .line 189
    .line 190
    goto :goto_0

    .line 191
    :catchall_0
    move-exception v0

    .line 192
    goto/16 :goto_1

    .line 193
    .line 194
    :cond_1
    :goto_0
    iget-object v0, v1, Ld1/j$b;->o:Ljava/util/ArrayList;

    .line 195
    .line 196
    new-instance v3, Lc1/i;

    .line 197
    .line 198
    move-object v13, v3

    .line 199
    move-wide v14, v5

    .line 200
    move-wide/from16 v16, v24

    .line 201
    .line 202
    move-wide/from16 v18, v26

    .line 203
    .line 204
    move-wide/from16 v20, v22

    .line 205
    .line 206
    invoke-direct/range {v13 .. v21}, Lc1/i;-><init>(JJJJ)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    iget-object v0, v1, Ld1/j$b;->p:Ljava/util/ArrayList;

    .line 213
    .line 214
    new-instance v3, Lc1/i;

    .line 215
    .line 216
    move-object v4, v3

    .line 217
    invoke-direct/range {v4 .. v12}, Lc1/i;-><init>(JJJJ)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    iget-object v0, v1, Ld1/j$b;->q:Ljava/util/HashMap;

    .line 224
    .line 225
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v3

    .line 229
    if-nez v3, :cond_2

    .line 230
    .line 231
    new-instance v11, Lc1/c;

    .line 232
    .line 233
    const-wide/16 v7, 0x0

    .line 234
    .line 235
    const-wide/16 v9, 0x0

    .line 236
    .line 237
    const-wide/16 v5, 0x0

    .line 238
    .line 239
    move-object v3, v11

    .line 240
    move-object v4, v2

    .line 241
    invoke-direct/range {v3 .. v10}, Lc1/c;-><init>(Ljava/lang/String;JJJ)V

    .line 242
    .line 243
    .line 244
    invoke-interface {v0, v2, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-object v3, v11

    .line 248
    :cond_2
    move-object v13, v3

    .line 249
    check-cast v13, Lc1/c;

    .line 250
    .line 251
    move-wide/from16 v14, v24

    .line 252
    .line 253
    move-wide/from16 v16, v26

    .line 254
    .line 255
    move-wide/from16 v18, v22

    .line 256
    .line 257
    invoke-virtual/range {v13 .. v19}, Lc1/c;->d(JJJ)V

    .line 258
    .line 259
    .line 260
    goto :goto_2

    .line 261
    :cond_3
    invoke-static {}, Ld1/j;->a()LC3/n;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    const-string v2, "Failed to get average time"

    .line 266
    .line 267
    invoke-interface {v0, v2}, LC3/n;->error(Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    return-void

    .line 271
    :cond_4
    invoke-static {}, Ld1/j;->a()LC3/n;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    const-string v2, "Failed to get blocked trackers"

    .line 276
    .line 277
    invoke-interface {v0, v2}, LC3/n;->error(Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    return-void

    .line 281
    :cond_5
    invoke-static {}, Ld1/j;->a()LC3/n;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    const-string v2, "Failed to get blocked ads"

    .line 286
    .line 287
    invoke-interface {v0, v2}, LC3/n;->error(Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    return-void

    .line 291
    :cond_6
    invoke-static {}, Ld1/j;->a()LC3/n;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    const-string v2, "Failed to get total requests"

    .line 296
    .line 297
    invoke-interface {v0, v2}, LC3/n;->error(Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    return-void

    .line 301
    :cond_7
    invoke-static {}, Ld1/j;->a()LC3/n;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    const-string v2, "Failed to get bytes received"

    .line 306
    .line 307
    invoke-interface {v0, v2}, LC3/n;->error(Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    return-void

    .line 311
    :cond_8
    invoke-static {}, Ld1/j;->a()LC3/n;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    const-string v2, "Failed to get bytes sent"

    .line 316
    .line 317
    invoke-interface {v0, v2}, LC3/n;->error(Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    return-void

    .line 321
    :cond_9
    invoke-static {}, Ld1/j;->a()LC3/n;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    const-string v2, "Failed to get bytes saved"

    .line 326
    .line 327
    invoke-interface {v0, v2}, LC3/n;->error(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 328
    .line 329
    .line 330
    return-void

    .line 331
    :goto_1
    invoke-static {}, Ld1/j;->a()LC3/n;

    .line 332
    .line 333
    .line 334
    move-result-object v2

    .line 335
    const-string v3, "An error occurred while accessing the cursor\'s row"

    .line 336
    .line 337
    invoke-interface {v2, v3, v0}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 338
    .line 339
    .line 340
    :goto_2
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lh4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ld1/j$b;->a(Lh4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
