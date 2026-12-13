.class public abstract LP3/i;
.super LP3/c;
.source "MethodsImpl.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<B:",
        "LP3/i<",
        "TB;>;>",
        "LP3/c<",
        "TB;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0012\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008&\u0018\u0000*\u000e\u0008\u0000\u0010\u0001*\u0008\u0012\u0004\u0012\u00028\u00000\u00002\u0008\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001b\u0010\t\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\r\u001a\u00028\u00002\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0014\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0014\u00a2\u0006\u0004\u0008\u0012\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u0016\u0010\u000c\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\tR\u0018\u0010\u0008\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "LP3/i;",
        "B",
        "LP3/c;",
        "Ljava/io/OutputStream;",
        "out",
        "<init>",
        "(Ljava/io/OutputStream;)V",
        "",
        "body",
        "J",
        "([B)LP3/i;",
        "",
        "limit",
        "K",
        "(J)LP3/i;",
        "Le7/E;",
        "k",
        "()V",
        "C",
        "n",
        "Ljava/io/OutputStream;",
        "o",
        "p",
        "[B",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final n:Ljava/io/OutputStream;

.field public o:J

.field public p:[B


# direct methods
.method public constructor <init>(Ljava/io/OutputStream;)V
    .locals 2

    .line 1
    const-string v0, "out"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LP3/c;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LP3/i;->n:Ljava/io/OutputStream;

    .line 10
    .line 11
    const-wide/16 v0, -0x1

    .line 12
    .line 13
    iput-wide v0, p0, LP3/i;->o:J

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public C()V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v2, 0x2

    .line 4
    invoke-virtual/range {p0 .. p0}, LP3/a;->v()LP3/v;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x0

    .line 11
    invoke-static {v0, v3, v4, v5}, LP3/v;->g(LP3/v;ZILjava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    sget-object v0, LP3/l;->a:LP3/l$a;

    .line 15
    .line 16
    invoke-virtual {v0}, LP3/l$a;->b()LC3/n;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v6, Lx5/y;->a:Lx5/y;

    .line 21
    .line 22
    invoke-virtual/range {p0 .. p0}, LP3/a;->z()Ljava/net/URL;

    .line 23
    .line 24
    .line 25
    move-result-object v7

    .line 26
    invoke-virtual {v7}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v7

    .line 30
    const-string v8, "toString(...)"

    .line 31
    .line 32
    invoke-static {v7, v8}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v6, v7}, Lx5/y;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    new-instance v7, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string v8, "Start binary downloading from "

    .line 45
    .line 46
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    invoke-interface {v0, v6}, LC3/n;->debug(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    :try_start_0
    invoke-virtual/range {p0 .. p0}, LP3/a;->z()Ljava/net/URL;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    const-string v6, "null cannot be cast to non-null type java.net.HttpURLConnection"

    .line 68
    .line 69
    invoke-static {v0, v6}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    move-object v6, v0

    .line 73
    check-cast v6, Ljava/net/HttpURLConnection;

    .line 74
    .line 75
    const-string v0, "POST"

    .line 76
    .line 77
    invoke-virtual {v6, v0}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual/range {p0 .. p0}, LP3/a;->s()Ljava/util/Map;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v1, v6, v0}, LP3/a;->i(Ljava/net/HttpURLConnection;Ljava/util/Map;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual/range {p0 .. p0}, LP3/a;->y()I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    invoke-virtual {v6, v0}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 92
    .line 93
    .line 94
    invoke-virtual/range {p0 .. p0}, LP3/a;->w()I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    invoke-virtual {v6, v0}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v6, v4}, Ljava/net/URLConnection;->setDoOutput(Z)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v6}, Ljava/net/URLConnection;->connect()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_3
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 105
    .line 106
    .line 107
    :try_start_1
    iget-object v0, v1, LP3/i;->p:[B

    .line 108
    .line 109
    const-wide/16 v7, 0x0

    .line 110
    .line 111
    if-eqz v0, :cond_0

    .line 112
    .line 113
    new-instance v0, Lz3/b;

    .line 114
    .line 115
    invoke-virtual {v6}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    .line 116
    .line 117
    .line 118
    move-result-object v9

    .line 119
    const-string v10, "getOutputStream(...)"

    .line 120
    .line 121
    invoke-static {v9, v10}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    invoke-direct {v0, v9}, Lz3/b;-><init>(Ljava/io/OutputStream;)V

    .line 125
    .line 126
    .line 127
    iget-object v9, v1, LP3/i;->p:[B

    .line 128
    .line 129
    invoke-virtual {v0, v9}, Lz3/e;->write([B)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0}, Lz3/e;->flush()V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0}, Lz3/b;->p()J

    .line 136
    .line 137
    .line 138
    move-result-wide v9

    .line 139
    goto :goto_2

    .line 140
    :catchall_0
    move-exception v0

    .line 141
    move-object/from16 v16, v5

    .line 142
    .line 143
    :goto_0
    move-object v5, v6

    .line 144
    goto/16 :goto_8

    .line 145
    .line 146
    :catch_0
    move-exception v0

    .line 147
    move-object/from16 v16, v5

    .line 148
    .line 149
    :goto_1
    move-object v5, v6

    .line 150
    goto/16 :goto_5

    .line 151
    .line 152
    :cond_0
    move-wide v9, v7

    .line 153
    :goto_2
    invoke-virtual/range {p0 .. p0}, LP3/a;->v()LP3/v;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-virtual {v6}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 158
    .line 159
    .line 160
    move-result v11

    .line 161
    invoke-virtual {v0, v11}, LP3/v;->k(I)V

    .line 162
    .line 163
    .line 164
    new-instance v11, Lz3/a;

    .line 165
    .line 166
    invoke-virtual {v6}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    const-string v12, "getInputStream(...)"

    .line 171
    .line 172
    invoke-static {v0, v12}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    invoke-direct {v11, v0}, Lz3/a;-><init>(Ljava/io/InputStream;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 176
    .line 177
    .line 178
    :try_start_2
    const-string v0, "gzip"

    .line 179
    .line 180
    const-string v5, "Content-Encoding"

    .line 181
    .line 182
    invoke-virtual {v6, v5}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v5

    .line 186
    invoke-static {v0, v5}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v0

    .line 190
    if-eqz v0, :cond_1

    .line 191
    .line 192
    new-instance v0, Ljava/util/zip/GZIPInputStream;

    .line 193
    .line 194
    invoke-direct {v0, v11}, Ljava/util/zip/GZIPInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 195
    .line 196
    .line 197
    move-object v5, v0

    .line 198
    goto :goto_3

    .line 199
    :catchall_1
    move-exception v0

    .line 200
    move-object v5, v6

    .line 201
    move-object/from16 v16, v11

    .line 202
    .line 203
    goto/16 :goto_8

    .line 204
    .line 205
    :catch_1
    move-exception v0

    .line 206
    move-object v5, v6

    .line 207
    move-object/from16 v16, v11

    .line 208
    .line 209
    goto/16 :goto_5

    .line 210
    .line 211
    :cond_1
    move-object v5, v11

    .line 212
    :goto_3
    const/16 v0, 0x1000

    .line 213
    .line 214
    :try_start_3
    new-array v0, v0, [B

    .line 215
    .line 216
    new-instance v12, Lkotlin/jvm/internal/E;

    .line 217
    .line 218
    invoke-direct {v12}, Lkotlin/jvm/internal/E;-><init>()V

    .line 219
    .line 220
    .line 221
    :goto_4
    invoke-virtual {v5, v0}, Ljava/io/InputStream;->read([B)I

    .line 222
    .line 223
    .line 224
    move-result v13

    .line 225
    iput v13, v12, Lkotlin/jvm/internal/E;->e:I

    .line 226
    .line 227
    const/4 v14, -0x1

    .line 228
    if-eq v13, v14, :cond_4

    .line 229
    .line 230
    iget-wide v13, v1, LP3/i;->o:J

    .line 231
    .line 232
    const-wide/16 v15, -0x1

    .line 233
    .line 234
    cmp-long v13, v13, v15

    .line 235
    .line 236
    if-eqz v13, :cond_2

    .line 237
    .line 238
    invoke-virtual {v11}, Lz3/a;->p()J

    .line 239
    .line 240
    .line 241
    move-result-wide v13
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 242
    move-object/from16 v16, v5

    .line 243
    .line 244
    :try_start_4
    iget-wide v4, v1, LP3/i;->o:J

    .line 245
    .line 246
    cmp-long v4, v13, v4

    .line 247
    .line 248
    if-lez v4, :cond_3

    .line 249
    .line 250
    invoke-virtual/range {p0 .. p0}, LP3/a;->v()LP3/v;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    new-instance v4, LP3/s;

    .line 255
    .line 256
    iget-wide v9, v1, LP3/i;->o:J

    .line 257
    .line 258
    invoke-virtual/range {p0 .. p0}, LP3/a;->q()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v5

    .line 262
    invoke-direct {v4, v9, v10, v5}, LP3/s;-><init>(JLjava/lang/String;)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v0, v4}, LP3/v;->h(Ljava/lang/Exception;)V

    .line 266
    .line 267
    .line 268
    sget-object v0, LP3/l;->a:LP3/l$a;

    .line 269
    .line 270
    invoke-virtual/range {p0 .. p0}, LP3/a;->z()Ljava/net/URL;

    .line 271
    .line 272
    .line 273
    move-result-object v4

    .line 274
    invoke-virtual {v0, v4, v11, v7, v8}, LP3/l$a;->c(Ljava/net/URL;Lz3/a;J)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 275
    .line 276
    .line 277
    iget-object v0, v1, LP3/i;->n:Ljava/io/OutputStream;

    .line 278
    .line 279
    new-array v2, v2, [Ljava/io/Closeable;

    .line 280
    .line 281
    aput-object v0, v2, v3

    .line 282
    .line 283
    const/4 v3, 0x1

    .line 284
    aput-object v16, v2, v3

    .line 285
    .line 286
    invoke-virtual {v1, v6, v2}, LP3/a;->o(Ljava/net/HttpURLConnection;[Ljava/io/Closeable;)V

    .line 287
    .line 288
    .line 289
    return-void

    .line 290
    :catchall_2
    move-exception v0

    .line 291
    goto/16 :goto_0

    .line 292
    .line 293
    :catch_2
    move-exception v0

    .line 294
    goto/16 :goto_1

    .line 295
    .line 296
    :cond_2
    move-object/from16 v16, v5

    .line 297
    .line 298
    :cond_3
    :try_start_5
    iget-object v4, v1, LP3/i;->n:Ljava/io/OutputStream;

    .line 299
    .line 300
    iget v5, v12, Lkotlin/jvm/internal/E;->e:I

    .line 301
    .line 302
    invoke-virtual {v4, v0, v3, v5}, Ljava/io/OutputStream;->write([BII)V

    .line 303
    .line 304
    .line 305
    move-object/from16 v5, v16

    .line 306
    .line 307
    const/4 v4, 0x1

    .line 308
    goto :goto_4

    .line 309
    :cond_4
    move-object/from16 v16, v5

    .line 310
    .line 311
    sget-object v0, LP3/l;->a:LP3/l$a;

    .line 312
    .line 313
    invoke-virtual/range {p0 .. p0}, LP3/a;->z()Ljava/net/URL;

    .line 314
    .line 315
    .line 316
    move-result-object v4

    .line 317
    invoke-virtual {v0, v4, v11, v9, v10}, LP3/l$a;->c(Ljava/net/URL;Lz3/a;J)V

    .line 318
    .line 319
    .line 320
    invoke-virtual/range {p0 .. p0}, LP3/a;->v()LP3/v;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    invoke-virtual {v0}, LP3/v;->m()V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 325
    .line 326
    .line 327
    iget-object v0, v1, LP3/i;->n:Ljava/io/OutputStream;

    .line 328
    .line 329
    new-array v2, v2, [Ljava/io/Closeable;

    .line 330
    .line 331
    aput-object v0, v2, v3

    .line 332
    .line 333
    const/4 v3, 0x1

    .line 334
    aput-object v16, v2, v3

    .line 335
    .line 336
    invoke-virtual {v1, v6, v2}, LP3/a;->o(Ljava/net/HttpURLConnection;[Ljava/io/Closeable;)V

    .line 337
    .line 338
    .line 339
    goto/16 :goto_7

    .line 340
    .line 341
    :catchall_3
    move-exception v0

    .line 342
    move-object/from16 v16, v5

    .line 343
    .line 344
    goto :goto_8

    .line 345
    :catch_3
    move-exception v0

    .line 346
    move-object/from16 v16, v5

    .line 347
    .line 348
    :goto_5
    :try_start_6
    sget-object v4, LP3/l;->a:LP3/l$a;

    .line 349
    .line 350
    invoke-virtual {v4}, LP3/l$a;->b()LC3/n;

    .line 351
    .line 352
    .line 353
    move-result-object v6

    .line 354
    invoke-interface {v6}, LC3/n;->c()Z

    .line 355
    .line 356
    .line 357
    move-result v6

    .line 358
    if-eqz v6, :cond_5

    .line 359
    .line 360
    invoke-virtual {v4}, LP3/l$a;->b()LC3/n;

    .line 361
    .line 362
    .line 363
    move-result-object v4

    .line 364
    sget-object v6, Lx5/y;->a:Lx5/y;

    .line 365
    .line 366
    invoke-virtual/range {p0 .. p0}, LP3/a;->q()Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v7

    .line 370
    invoke-virtual {v6, v7}, Lx5/y;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object v6

    .line 374
    new-instance v7, Ljava/lang/StringBuilder;

    .line 375
    .line 376
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 377
    .line 378
    .line 379
    const-string v8, "Error downloading from "

    .line 380
    .line 381
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 385
    .line 386
    .line 387
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v6

    .line 391
    invoke-interface {v4, v6, v0}, LC3/n;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 392
    .line 393
    .line 394
    goto :goto_6

    .line 395
    :catchall_4
    move-exception v0

    .line 396
    goto :goto_8

    .line 397
    :cond_5
    invoke-virtual {v4}, LP3/l$a;->b()LC3/n;

    .line 398
    .line 399
    .line 400
    move-result-object v4

    .line 401
    sget-object v6, Lx5/y;->a:Lx5/y;

    .line 402
    .line 403
    invoke-virtual/range {p0 .. p0}, LP3/a;->q()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v7

    .line 407
    invoke-virtual {v6, v7}, Lx5/y;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object v6

    .line 411
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v7

    .line 415
    new-instance v8, Ljava/lang/StringBuilder;

    .line 416
    .line 417
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 418
    .line 419
    .line 420
    const-string v9, "Cannot download from "

    .line 421
    .line 422
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 423
    .line 424
    .line 425
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 426
    .line 427
    .line 428
    const-string v6, ": "

    .line 429
    .line 430
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 431
    .line 432
    .line 433
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 434
    .line 435
    .line 436
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 437
    .line 438
    .line 439
    move-result-object v6

    .line 440
    invoke-interface {v4, v6}, LC3/n;->warn(Ljava/lang/String;)V

    .line 441
    .line 442
    .line 443
    :goto_6
    invoke-virtual/range {p0 .. p0}, LP3/a;->v()LP3/v;

    .line 444
    .line 445
    .line 446
    move-result-object v4

    .line 447
    invoke-virtual {v4, v0}, LP3/v;->h(Ljava/lang/Exception;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 448
    .line 449
    .line 450
    iget-object v0, v1, LP3/i;->n:Ljava/io/OutputStream;

    .line 451
    .line 452
    new-array v2, v2, [Ljava/io/Closeable;

    .line 453
    .line 454
    aput-object v0, v2, v3

    .line 455
    .line 456
    const/4 v3, 0x1

    .line 457
    aput-object v16, v2, v3

    .line 458
    .line 459
    invoke-virtual {v1, v5, v2}, LP3/a;->o(Ljava/net/HttpURLConnection;[Ljava/io/Closeable;)V

    .line 460
    .line 461
    .line 462
    :goto_7
    return-void

    .line 463
    :goto_8
    iget-object v4, v1, LP3/i;->n:Ljava/io/OutputStream;

    .line 464
    .line 465
    new-array v2, v2, [Ljava/io/Closeable;

    .line 466
    .line 467
    aput-object v4, v2, v3

    .line 468
    .line 469
    const/4 v3, 0x1

    .line 470
    aput-object v16, v2, v3

    .line 471
    .line 472
    invoke-virtual {v1, v5, v2}, LP3/a;->o(Ljava/net/HttpURLConnection;[Ljava/io/Closeable;)V

    .line 473
    .line 474
    .line 475
    throw v0
.end method

.method public final J([B)LP3/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B)",
            "LP3/i<",
            "TB;>;"
        }
    .end annotation

    .line 1
    const-string v0, "body"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LP3/i;->p:[B

    .line 7
    .line 8
    return-object p0
.end method

.method public K(J)LP3/i;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)TB;"
        }
    .end annotation

    .line 1
    iput-wide p1, p0, LP3/i;->o:J

    .line 2
    .line 3
    const-string p1, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.DownloadImpl.PostBuilder"

    .line 4
    .line 5
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public k()V
    .locals 0

    .line 1
    return-void
.end method
