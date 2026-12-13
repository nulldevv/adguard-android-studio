.class public final LA0/a;
.super Ln4/a;
.source "Adaptation_N92.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LA0/a$a;,
        LA0/a$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0006\u0018\u0000 \u00112\u00020\u0001:\u0002\t\u0012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0014\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u0010\u00a8\u0006\u0013"
    }
    d2 = {
        "LA0/a;",
        "Ln4/a;",
        "Ln4/g;",
        "adapterFactory",
        "LX3/c;",
        "jsonSerializer",
        "<init>",
        "(Ln4/g;LX3/c;)V",
        "Ln4/b;",
        "a",
        "()Ln4/b;",
        "LK1/a;",
        "event",
        "",
        "d",
        "(LK1/a;)J",
        "LX3/c;",
        "e",
        "b",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:LA0/a$a;

.field public static final f:LC3/n;


# instance fields
.field public final d:LX3/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LA0/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LA0/a$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LA0/a;->e:LA0/a$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, LA0/a;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LA0/a;->f:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Ln4/g;LX3/c;)V
    .locals 1

    .line 1
    const-string v0, "adapterFactory"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "jsonSerializer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1}, Ln4/a;-><init>(Ln4/g;)V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, LA0/a;->d:LX3/c;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public a()Ln4/b;
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v2, ", will keep it"

    .line 4
    .line 5
    sget-object v0, LA0/a;->f:LC3/n;

    .line 6
    .line 7
    const-string v3, "Applying adaptation N92: reducing filtering_log table size to 10000 rows"

    .line 8
    .line 9
    invoke-interface {v0, v3}, LC3/n;->info(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    new-instance v3, Lh4/c;

    .line 13
    .line 14
    invoke-virtual/range {p0 .. p0}, Ln4/a;->c()Ln4/g;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    invoke-interface {v4}, Ln4/g;->d()Ll4/c;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    invoke-interface {v4}, Ll4/c;->s()Ll4/e;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    const-string v5, "databases"

    .line 27
    .line 28
    invoke-interface {v4, v5}, Ll4/e;->b(Ljava/lang/String;)Ll4/e;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    const-string v5, "base.db"

    .line 33
    .line 34
    invoke-interface {v4, v5}, Ll4/e;->b(Ljava/lang/String;)Ll4/e;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-direct {v3, v4}, Lh4/c;-><init>(Ll4/e;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual/range {p0 .. p0}, Ln4/a;->c()Ln4/g;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-interface {v4, v3}, Ln4/g;->a(Lh4/c;)Lh4/a;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    sget-object v4, LK1/b;->c:LK1/b;

    .line 50
    .line 51
    const-string v5, "SELECT COUNT(*) FROM filtering_log"

    .line 52
    .line 53
    invoke-interface {v3, v4, v5}, Lh4/a;->A(Lh4/d;Ljava/lang/String;)Le4/e;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    invoke-virtual {v5}, Le4/e;->a()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    check-cast v5, Lh4/g;

    .line 62
    .line 63
    const/4 v6, 0x0

    .line 64
    const/4 v7, 0x0

    .line 65
    if-eqz v5, :cond_0

    .line 66
    .line 67
    :try_start_0
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v8

    .line 71
    check-cast v8, Lh4/e;

    .line 72
    .line 73
    invoke-interface {v8, v7}, Lh4/e;->getLong(I)Ljava/lang/Long;

    .line 74
    .line 75
    .line 76
    move-result-object v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    invoke-static {v5, v6}, Lr7/a;->a(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 78
    .line 79
    .line 80
    if-eqz v8, :cond_0

    .line 81
    .line 82
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 83
    .line 84
    .line 85
    move-result-wide v8

    .line 86
    goto :goto_0

    .line 87
    :catchall_0
    move-exception v0

    .line 88
    move-object v2, v0

    .line 89
    :try_start_1
    throw v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 90
    :catchall_1
    move-exception v0

    .line 91
    move-object v3, v0

    .line 92
    invoke-static {v5, v2}, Lr7/a;->a(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 93
    .line 94
    .line 95
    throw v3

    .line 96
    :cond_0
    const-wide/16 v8, 0x0

    .line 97
    .line 98
    :goto_0
    new-instance v5, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 101
    .line 102
    .line 103
    const-string v10, "Current records count: "

    .line 104
    .line 105
    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v5, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    invoke-interface {v0, v5}, LC3/n;->info(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    const-wide/16 v10, 0x2710

    .line 119
    .line 120
    cmp-long v5, v8, v10

    .line 121
    .line 122
    if-gtz v5, :cond_1

    .line 123
    .line 124
    const-string v2, "No cleanup needed, records count is within limit"

    .line 125
    .line 126
    invoke-interface {v0, v2}, LC3/n;->info(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    sget-object v0, Ln4/b$a;->a:Ln4/b$a;

    .line 130
    .line 131
    return-object v0

    .line 132
    :cond_1
    const-string v0, "SELECT id, event FROM filtering_log"

    .line 133
    .line 134
    invoke-interface {v3, v4, v0}, Lh4/a;->A(Lh4/d;Ljava/lang/String;)Le4/e;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-virtual {v0}, Le4/e;->a()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    move-object v4, v0

    .line 143
    check-cast v4, Lh4/g;

    .line 144
    .line 145
    if-nez v4, :cond_2

    .line 146
    .line 147
    new-instance v0, Ln4/b$c;

    .line 148
    .line 149
    const-string v2, "Failed to select records from filtering log table"

    .line 150
    .line 151
    invoke-direct {v0, v2}, Ln4/b$c;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    return-object v0

    .line 155
    :cond_2
    new-instance v5, Ljava/util/ArrayList;

    .line 156
    .line 157
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 158
    .line 159
    .line 160
    :cond_3
    :goto_1
    :try_start_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    if-eqz v0, :cond_6

    .line 165
    .line 166
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    check-cast v0, Lh4/e;

    .line 171
    .line 172
    invoke-interface {v0, v7}, Lh4/e;->getLong(I)Ljava/lang/Long;

    .line 173
    .line 174
    .line 175
    move-result-object v8

    .line 176
    if-eqz v8, :cond_3

    .line 177
    .line 178
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 179
    .line 180
    .line 181
    move-result-wide v8

    .line 182
    const/4 v10, 0x1

    .line 183
    invoke-interface {v0, v10}, Lh4/e;->c(I)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 187
    if-nez v0, :cond_4

    .line 188
    .line 189
    goto :goto_1

    .line 190
    :cond_4
    :try_start_3
    iget-object v10, v1, LA0/a;->d:LX3/c;

    .line 191
    .line 192
    sget-object v11, LA0/a$d;->e:LA0/a$d;

    .line 193
    .line 194
    invoke-interface {v10, v0, v11}, LX3/c;->a(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    check-cast v0, LK1/a;

    .line 199
    .line 200
    if-eqz v0, :cond_5

    .line 201
    .line 202
    invoke-virtual {v1, v0}, LA0/a;->d(LK1/a;)J

    .line 203
    .line 204
    .line 205
    move-result-wide v10

    .line 206
    new-instance v0, LA0/a$b;

    .line 207
    .line 208
    invoke-direct {v0, v8, v9, v10, v11}, LA0/a$b;-><init>(JJ)V

    .line 209
    .line 210
    .line 211
    invoke-interface {v5, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    goto :goto_1

    .line 215
    :catchall_2
    move-exception v0

    .line 216
    move-object v2, v0

    .line 217
    goto/16 :goto_6

    .line 218
    .line 219
    :catch_0
    move-exception v0

    .line 220
    goto :goto_2

    .line 221
    :cond_5
    sget-object v0, LA0/a;->f:LC3/n;

    .line 222
    .line 223
    new-instance v10, Ljava/lang/StringBuilder;

    .line 224
    .line 225
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 226
    .line 227
    .line 228
    const-string v11, "Failed to deserialize event for id="

    .line 229
    .line 230
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v10, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v10

    .line 243
    invoke-interface {v0, v10}, LC3/n;->warn(Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 244
    .line 245
    .line 246
    goto :goto_1

    .line 247
    :goto_2
    :try_start_4
    sget-object v10, LA0/a;->f:LC3/n;

    .line 248
    .line 249
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    new-instance v11, Ljava/lang/StringBuilder;

    .line 254
    .line 255
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 256
    .line 257
    .line 258
    const-string v12, "Exception while deserializing event for id="

    .line 259
    .line 260
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    invoke-virtual {v11, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    const-string v8, ": "

    .line 267
    .line 268
    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    invoke-interface {v10, v0}, LC3/n;->warn(Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    goto :goto_1

    .line 285
    :cond_6
    sget-object v0, Le7/E;->a:Le7/E;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 286
    .line 287
    invoke-static {v4, v6}, Lr7/a;->a(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 288
    .line 289
    .line 290
    new-instance v0, LA0/a$c;

    .line 291
    .line 292
    invoke-direct {v0}, LA0/a$c;-><init>()V

    .line 293
    .line 294
    .line 295
    invoke-static {v5, v0}, Lf7/q;->S0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 296
    .line 297
    .line 298
    move-result-object v0

    .line 299
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 300
    .line 301
    .line 302
    move-result v2

    .line 303
    add-int/lit16 v2, v2, -0x2710

    .line 304
    .line 305
    invoke-static {v2, v7}, Lz7/l;->c(II)I

    .line 306
    .line 307
    .line 308
    move-result v2

    .line 309
    invoke-static {v0, v2}, Lf7/q;->U0(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 310
    .line 311
    .line 312
    move-result-object v0

    .line 313
    new-instance v2, Ljava/util/ArrayList;

    .line 314
    .line 315
    const/16 v4, 0xa

    .line 316
    .line 317
    invoke-static {v0, v4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 318
    .line 319
    .line 320
    move-result v4

    .line 321
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 322
    .line 323
    .line 324
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 329
    .line 330
    .line 331
    move-result v4

    .line 332
    if-eqz v4, :cond_7

    .line 333
    .line 334
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v4

    .line 338
    check-cast v4, LA0/a$b;

    .line 339
    .line 340
    invoke-virtual {v4}, LA0/a$b;->a()J

    .line 341
    .line 342
    .line 343
    move-result-wide v4

    .line 344
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 345
    .line 346
    .line 347
    move-result-object v4

    .line 348
    invoke-interface {v2, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 349
    .line 350
    .line 351
    goto :goto_3

    .line 352
    :cond_7
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 353
    .line 354
    .line 355
    move-result v0

    .line 356
    if-eqz v0, :cond_8

    .line 357
    .line 358
    sget-object v0, LA0/a;->f:LC3/n;

    .line 359
    .line 360
    const-string v2, "No records to delete after parsing"

    .line 361
    .line 362
    invoke-interface {v0, v2}, LC3/n;->info(Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    sget-object v0, Ln4/b$a;->a:Ln4/b$a;

    .line 366
    .line 367
    return-object v0

    .line 368
    :cond_8
    sget-object v0, LA0/a;->f:LC3/n;

    .line 369
    .line 370
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 371
    .line 372
    .line 373
    move-result v4

    .line 374
    new-instance v5, Ljava/lang/StringBuilder;

    .line 375
    .line 376
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 377
    .line 378
    .line 379
    const-string v6, "Deleting "

    .line 380
    .line 381
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 385
    .line 386
    .line 387
    const-string v4, " old records"

    .line 388
    .line 389
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 390
    .line 391
    .line 392
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 393
    .line 394
    .line 395
    move-result-object v4

    .line 396
    invoke-interface {v0, v4}, LC3/n;->info(Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    const/16 v0, 0x1f4

    .line 400
    .line 401
    invoke-static {v2, v0}, Lf7/q;->a0(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 402
    .line 403
    .line 404
    move-result-object v0

    .line 405
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 406
    .line 407
    .line 408
    move-result-object v0

    .line 409
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 410
    .line 411
    .line 412
    move-result v2

    .line 413
    if-eqz v2, :cond_a

    .line 414
    .line 415
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v2

    .line 419
    check-cast v2, Ljava/util/List;

    .line 420
    .line 421
    const/16 v15, 0x3e

    .line 422
    .line 423
    const/16 v16, 0x0

    .line 424
    .line 425
    const-string v9, ","

    .line 426
    .line 427
    const/4 v10, 0x0

    .line 428
    const/4 v11, 0x0

    .line 429
    const/4 v12, 0x0

    .line 430
    const/4 v13, 0x0

    .line 431
    const/4 v14, 0x0

    .line 432
    move-object v8, v2

    .line 433
    invoke-static/range {v8 .. v16}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object v4

    .line 437
    sget-object v5, LK1/b;->c:LK1/b;

    .line 438
    .line 439
    new-instance v6, Ljava/lang/StringBuilder;

    .line 440
    .line 441
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 442
    .line 443
    .line 444
    const-string v8, "DELETE FROM filtering_log WHERE id IN ("

    .line 445
    .line 446
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 447
    .line 448
    .line 449
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 450
    .line 451
    .line 452
    const-string v4, ")"

    .line 453
    .line 454
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 455
    .line 456
    .line 457
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 458
    .line 459
    .line 460
    move-result-object v4

    .line 461
    invoke-interface {v3, v5, v4}, Lh4/a;->u0(Lh4/d;Ljava/lang/String;)Z

    .line 462
    .line 463
    .line 464
    move-result v4

    .line 465
    if-eqz v4, :cond_9

    .line 466
    .line 467
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 468
    .line 469
    .line 470
    move-result v2

    .line 471
    add-int/2addr v7, v2

    .line 472
    goto :goto_4

    .line 473
    :cond_9
    sget-object v4, LA0/a;->f:LC3/n;

    .line 474
    .line 475
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 476
    .line 477
    .line 478
    move-result v2

    .line 479
    new-instance v5, Ljava/lang/StringBuilder;

    .line 480
    .line 481
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 482
    .line 483
    .line 484
    const-string v6, "Failed to delete batch of "

    .line 485
    .line 486
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 487
    .line 488
    .line 489
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 490
    .line 491
    .line 492
    const-string v2, " records"

    .line 493
    .line 494
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 495
    .line 496
    .line 497
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 498
    .line 499
    .line 500
    move-result-object v2

    .line 501
    invoke-interface {v4, v2}, LC3/n;->warn(Ljava/lang/String;)V

    .line 502
    .line 503
    .line 504
    goto :goto_4

    .line 505
    :cond_a
    sget-object v0, LA0/a;->f:LC3/n;

    .line 506
    .line 507
    new-instance v2, Ljava/lang/StringBuilder;

    .line 508
    .line 509
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 510
    .line 511
    .line 512
    const-string v3, "Successfully deleted "

    .line 513
    .line 514
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 515
    .line 516
    .line 517
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 518
    .line 519
    .line 520
    const-string v3, " old records from filtering_log"

    .line 521
    .line 522
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 523
    .line 524
    .line 525
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    move-result-object v2

    .line 529
    invoke-interface {v0, v2}, LC3/n;->info(Ljava/lang/String;)V

    .line 530
    .line 531
    .line 532
    if-lez v7, :cond_b

    .line 533
    .line 534
    sget-object v0, Ln4/b$a;->a:Ln4/b$a;

    .line 535
    .line 536
    goto :goto_5

    .line 537
    :cond_b
    new-instance v0, Ln4/b$c;

    .line 538
    .line 539
    const-string v2, "Failed to delete any records"

    .line 540
    .line 541
    invoke-direct {v0, v2}, Ln4/b$c;-><init>(Ljava/lang/String;)V

    .line 542
    .line 543
    .line 544
    :goto_5
    return-object v0

    .line 545
    :goto_6
    :try_start_5
    throw v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 546
    :catchall_3
    move-exception v0

    .line 547
    move-object v3, v0

    .line 548
    invoke-static {v4, v2}, Lr7/a;->a(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 549
    .line 550
    .line 551
    throw v3
.end method

.method public final d(LK1/a;)J
    .locals 2

    .line 1
    instance-of v0, p1, LK1/a$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, LK1/a$a;

    .line 6
    .line 7
    invoke-virtual {p1}, LK1/a$a;->a()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    instance-of v0, p1, LK1/a$b;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    check-cast p1, LK1/a$b;

    .line 17
    .line 18
    invoke-virtual {p1}, LK1/a$b;->a()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    instance-of v0, p1, LK1/a$c;

    .line 24
    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    check-cast p1, LK1/a$c;

    .line 28
    .line 29
    invoke-virtual {p1}, LK1/a$c;->a()J

    .line 30
    .line 31
    .line 32
    move-result-wide v0

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    instance-of v0, p1, LK1/a$d;

    .line 35
    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    check-cast p1, LK1/a$d;

    .line 39
    .line 40
    invoke-virtual {p1}, LK1/a$d;->a()J

    .line 41
    .line 42
    .line 43
    move-result-wide v0

    .line 44
    goto :goto_0

    .line 45
    :cond_3
    instance-of v0, p1, LK1/a$e;

    .line 46
    .line 47
    if-eqz v0, :cond_4

    .line 48
    .line 49
    check-cast p1, LK1/a$e;

    .line 50
    .line 51
    invoke-virtual {p1}, LK1/a$e;->a()J

    .line 52
    .line 53
    .line 54
    move-result-wide v0

    .line 55
    goto :goto_0

    .line 56
    :cond_4
    instance-of v0, p1, LK1/a$k;

    .line 57
    .line 58
    if-eqz v0, :cond_5

    .line 59
    .line 60
    check-cast p1, LK1/a$k;

    .line 61
    .line 62
    invoke-virtual {p1}, LK1/a$k;->a()J

    .line 63
    .line 64
    .line 65
    move-result-wide v0

    .line 66
    goto :goto_0

    .line 67
    :cond_5
    instance-of v0, p1, LK1/a$i;

    .line 68
    .line 69
    if-eqz v0, :cond_6

    .line 70
    .line 71
    check-cast p1, LK1/a$i;

    .line 72
    .line 73
    invoke-virtual {p1}, LK1/a$i;->a()J

    .line 74
    .line 75
    .line 76
    move-result-wide v0

    .line 77
    goto :goto_0

    .line 78
    :cond_6
    instance-of v0, p1, LK1/a$j;

    .line 79
    .line 80
    if-eqz v0, :cond_7

    .line 81
    .line 82
    check-cast p1, LK1/a$j;

    .line 83
    .line 84
    invoke-virtual {p1}, LK1/a$j;->a()J

    .line 85
    .line 86
    .line 87
    move-result-wide v0

    .line 88
    goto :goto_0

    .line 89
    :cond_7
    instance-of v0, p1, LK1/a$h;

    .line 90
    .line 91
    if-eqz v0, :cond_8

    .line 92
    .line 93
    check-cast p1, LK1/a$h;

    .line 94
    .line 95
    invoke-virtual {p1}, LK1/a$h;->a()J

    .line 96
    .line 97
    .line 98
    move-result-wide v0

    .line 99
    goto :goto_0

    .line 100
    :cond_8
    instance-of v0, p1, LK1/a$g;

    .line 101
    .line 102
    if-eqz v0, :cond_9

    .line 103
    .line 104
    check-cast p1, LK1/a$g;

    .line 105
    .line 106
    invoke-virtual {p1}, LK1/a$g;->a()J

    .line 107
    .line 108
    .line 109
    move-result-wide v0

    .line 110
    :goto_0
    return-wide v0

    .line 111
    :cond_9
    new-instance p1, Le7/l;

    .line 112
    .line 113
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 114
    .line 115
    .line 116
    throw p1
.end method
