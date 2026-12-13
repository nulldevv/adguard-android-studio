.class public abstract LP3/g;
.super LP3/c;
.source "MethodsImpl.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<B:",
        "LP3/g<",
        "TB;>;>",
        "LP3/c<",
        "TB;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008&\u0018\u0000*\u000e\u0008\u0000\u0010\u0001*\u0008\u0012\u0004\u0012\u00028\u00000\u00002\u0008\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00028\u00002\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0014\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014\u00a2\u0006\u0004\u0008\u000e\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R\u0016\u0010\u0008\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\t\u00a8\u0006\u0012"
    }
    d2 = {
        "LP3/g;",
        "B",
        "LP3/c;",
        "Ljava/io/OutputStream;",
        "out",
        "<init>",
        "(Ljava/io/OutputStream;)V",
        "",
        "limit",
        "J",
        "(J)LP3/g;",
        "Le7/E;",
        "k",
        "()V",
        "C",
        "n",
        "Ljava/io/OutputStream;",
        "o",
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
    iput-object p1, p0, LP3/g;->n:Ljava/io/OutputStream;

    .line 10
    .line 11
    const-wide/16 v0, -0x1

    .line 12
    .line 13
    iput-wide v0, p0, LP3/g;->o:J

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public C()V
    .locals 15

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0}, LP3/a;->v()LP3/v;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x0

    .line 9
    invoke-static {v1, v2, v3, v4}, LP3/v;->g(LP3/v;ZILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    sget-object v1, LP3/l;->a:LP3/l$a;

    .line 13
    .line 14
    invoke-virtual {v1}, LP3/l$a;->b()LC3/n;

    .line 15
    .line 16
    .line 17
    move-result-object v5

    .line 18
    sget-object v6, Lx5/y;->a:Lx5/y;

    .line 19
    .line 20
    invoke-virtual {p0}, LP3/a;->z()Ljava/net/URL;

    .line 21
    .line 22
    .line 23
    move-result-object v7

    .line 24
    invoke-virtual {v7}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v7

    .line 28
    const-string v8, "toString(...)"

    .line 29
    .line 30
    invoke-static {v7, v8}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v6, v7}, Lx5/y;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v7

    .line 37
    new-instance v9, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string v10, "Start binary downloading from "

    .line 43
    .line 44
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v7

    .line 54
    invoke-interface {v5, v7}, LC3/n;->debug(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    :try_start_0
    invoke-virtual {p0}, LP3/a;->z()Ljava/net/URL;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    invoke-virtual {p0}, LP3/a;->s()Ljava/util/Map;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    invoke-virtual {p0, v5, v7, v3}, LP3/a;->B(Ljava/net/URL;Ljava/util/Map;Z)Ljava/net/HttpURLConnection;

    .line 66
    .line 67
    .line 68
    move-result-object v5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 69
    if-nez v5, :cond_0

    .line 70
    .line 71
    :try_start_1
    invoke-virtual {v1}, LP3/l$a;->b()LC3/n;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {p0}, LP3/a;->z()Ljava/net/URL;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    invoke-virtual {v7}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    invoke-static {v7, v8}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v6, v7}, Lx5/y;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    new-instance v7, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 93
    .line 94
    .line 95
    const-string v8, "Failed to download binary from "

    .line 96
    .line 97
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    invoke-interface {v1, v6}, LC3/n;->debug(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 108
    .line 109
    .line 110
    iget-object v1, p0, LP3/g;->n:Ljava/io/OutputStream;

    .line 111
    .line 112
    new-array v0, v0, [Ljava/io/Closeable;

    .line 113
    .line 114
    aput-object v1, v0, v2

    .line 115
    .line 116
    aput-object v4, v0, v3

    .line 117
    .line 118
    invoke-virtual {p0, v5, v0}, LP3/a;->o(Ljava/net/HttpURLConnection;[Ljava/io/Closeable;)V

    .line 119
    .line 120
    .line 121
    return-void

    .line 122
    :catchall_0
    move-exception v1

    .line 123
    move-object v14, v5

    .line 124
    move-object v5, v4

    .line 125
    :goto_0
    move-object v4, v14

    .line 126
    goto/16 :goto_7

    .line 127
    .line 128
    :catch_0
    move-exception v1

    .line 129
    move-object v14, v5

    .line 130
    move-object v5, v4

    .line 131
    :goto_1
    move-object v4, v14

    .line 132
    goto/16 :goto_4

    .line 133
    .line 134
    :cond_0
    :try_start_2
    new-instance v1, Lz3/a;

    .line 135
    .line 136
    invoke-virtual {v5}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    const-string v7, "getInputStream(...)"

    .line 141
    .line 142
    invoke-static {v6, v7}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    invoke-direct {v1, v6}, Lz3/a;-><init>(Ljava/io/InputStream;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 146
    .line 147
    .line 148
    :try_start_3
    const-string v4, "gzip"

    .line 149
    .line 150
    const-string v6, "Content-Encoding"

    .line 151
    .line 152
    invoke-virtual {v5, v6}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v6

    .line 156
    invoke-static {v4, v6}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v4

    .line 160
    if-eqz v4, :cond_1

    .line 161
    .line 162
    new-instance v4, Ljava/util/zip/GZIPInputStream;

    .line 163
    .line 164
    invoke-direct {v4, v1}, Ljava/util/zip/GZIPInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 165
    .line 166
    .line 167
    goto :goto_2

    .line 168
    :catchall_1
    move-exception v4

    .line 169
    move-object v14, v5

    .line 170
    move-object v5, v1

    .line 171
    move-object v1, v4

    .line 172
    goto :goto_0

    .line 173
    :catch_1
    move-exception v4

    .line 174
    move-object v14, v5

    .line 175
    move-object v5, v1

    .line 176
    move-object v1, v4

    .line 177
    goto :goto_1

    .line 178
    :cond_1
    move-object v4, v1

    .line 179
    :goto_2
    const/16 v6, 0x1000

    .line 180
    .line 181
    :try_start_4
    new-array v6, v6, [B

    .line 182
    .line 183
    new-instance v7, Lkotlin/jvm/internal/E;

    .line 184
    .line 185
    invoke-direct {v7}, Lkotlin/jvm/internal/E;-><init>()V

    .line 186
    .line 187
    .line 188
    :goto_3
    invoke-virtual {v4, v6}, Ljava/io/InputStream;->read([B)I

    .line 189
    .line 190
    .line 191
    move-result v8

    .line 192
    iput v8, v7, Lkotlin/jvm/internal/E;->e:I

    .line 193
    .line 194
    const/4 v9, -0x1

    .line 195
    const-wide/16 v10, 0x0

    .line 196
    .line 197
    if-eq v8, v9, :cond_3

    .line 198
    .line 199
    iget-wide v8, p0, LP3/g;->o:J

    .line 200
    .line 201
    const-wide/16 v12, -0x1

    .line 202
    .line 203
    cmp-long v8, v8, v12

    .line 204
    .line 205
    if-eqz v8, :cond_2

    .line 206
    .line 207
    invoke-virtual {v1}, Lz3/a;->p()J

    .line 208
    .line 209
    .line 210
    move-result-wide v8

    .line 211
    iget-wide v12, p0, LP3/g;->o:J

    .line 212
    .line 213
    cmp-long v8, v8, v12

    .line 214
    .line 215
    if-lez v8, :cond_2

    .line 216
    .line 217
    invoke-virtual {p0}, LP3/a;->v()LP3/v;

    .line 218
    .line 219
    .line 220
    move-result-object v6

    .line 221
    new-instance v7, LP3/s;

    .line 222
    .line 223
    iget-wide v8, p0, LP3/g;->o:J

    .line 224
    .line 225
    invoke-virtual {p0}, LP3/a;->q()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v12

    .line 229
    invoke-direct {v7, v8, v9, v12}, LP3/s;-><init>(JLjava/lang/String;)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v6, v7}, LP3/v;->h(Ljava/lang/Exception;)V

    .line 233
    .line 234
    .line 235
    sget-object v6, LP3/l;->a:LP3/l$a;

    .line 236
    .line 237
    invoke-virtual {p0}, LP3/a;->z()Ljava/net/URL;

    .line 238
    .line 239
    .line 240
    move-result-object v7

    .line 241
    invoke-virtual {v6, v7, v1, v10, v11}, LP3/l$a;->c(Ljava/net/URL;Lz3/a;J)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 242
    .line 243
    .line 244
    iget-object v1, p0, LP3/g;->n:Ljava/io/OutputStream;

    .line 245
    .line 246
    new-array v0, v0, [Ljava/io/Closeable;

    .line 247
    .line 248
    aput-object v1, v0, v2

    .line 249
    .line 250
    aput-object v4, v0, v3

    .line 251
    .line 252
    invoke-virtual {p0, v5, v0}, LP3/a;->o(Ljava/net/HttpURLConnection;[Ljava/io/Closeable;)V

    .line 253
    .line 254
    .line 255
    return-void

    .line 256
    :cond_2
    :try_start_5
    iget-object v8, p0, LP3/g;->n:Ljava/io/OutputStream;

    .line 257
    .line 258
    iget v9, v7, Lkotlin/jvm/internal/E;->e:I

    .line 259
    .line 260
    invoke-virtual {v8, v6, v2, v9}, Ljava/io/OutputStream;->write([BII)V

    .line 261
    .line 262
    .line 263
    goto :goto_3

    .line 264
    :cond_3
    sget-object v6, LP3/l;->a:LP3/l$a;

    .line 265
    .line 266
    invoke-virtual {p0}, LP3/a;->z()Ljava/net/URL;

    .line 267
    .line 268
    .line 269
    move-result-object v7

    .line 270
    invoke-virtual {v6, v7, v1, v10, v11}, LP3/l$a;->c(Ljava/net/URL;Lz3/a;J)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {p0}, LP3/a;->v()LP3/v;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    invoke-virtual {v1}, LP3/v;->m()V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 278
    .line 279
    .line 280
    iget-object v1, p0, LP3/g;->n:Ljava/io/OutputStream;

    .line 281
    .line 282
    new-array v0, v0, [Ljava/io/Closeable;

    .line 283
    .line 284
    aput-object v1, v0, v2

    .line 285
    .line 286
    aput-object v4, v0, v3

    .line 287
    .line 288
    invoke-virtual {p0, v5, v0}, LP3/a;->o(Ljava/net/HttpURLConnection;[Ljava/io/Closeable;)V

    .line 289
    .line 290
    .line 291
    goto/16 :goto_6

    .line 292
    .line 293
    :catchall_2
    move-exception v1

    .line 294
    move-object v5, v4

    .line 295
    goto :goto_7

    .line 296
    :catch_2
    move-exception v1

    .line 297
    move-object v5, v4

    .line 298
    :goto_4
    :try_start_6
    sget-object v6, LP3/l;->a:LP3/l$a;

    .line 299
    .line 300
    invoke-virtual {v6}, LP3/l$a;->b()LC3/n;

    .line 301
    .line 302
    .line 303
    move-result-object v7

    .line 304
    invoke-interface {v7}, LC3/n;->c()Z

    .line 305
    .line 306
    .line 307
    move-result v7

    .line 308
    if-eqz v7, :cond_4

    .line 309
    .line 310
    invoke-virtual {v6}, LP3/l$a;->b()LC3/n;

    .line 311
    .line 312
    .line 313
    move-result-object v6

    .line 314
    sget-object v7, Lx5/y;->a:Lx5/y;

    .line 315
    .line 316
    invoke-virtual {p0}, LP3/a;->q()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v8

    .line 320
    invoke-virtual {v7, v8}, Lx5/y;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v7

    .line 324
    new-instance v8, Ljava/lang/StringBuilder;

    .line 325
    .line 326
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 327
    .line 328
    .line 329
    const-string v9, "Error downloading from "

    .line 330
    .line 331
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 332
    .line 333
    .line 334
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 335
    .line 336
    .line 337
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v7

    .line 341
    invoke-interface {v6, v7, v1}, LC3/n;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 342
    .line 343
    .line 344
    goto :goto_5

    .line 345
    :catchall_3
    move-exception v1

    .line 346
    goto :goto_7

    .line 347
    :cond_4
    invoke-virtual {v6}, LP3/l$a;->b()LC3/n;

    .line 348
    .line 349
    .line 350
    move-result-object v6

    .line 351
    sget-object v7, Lx5/y;->a:Lx5/y;

    .line 352
    .line 353
    invoke-virtual {p0}, LP3/a;->q()Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v8

    .line 357
    invoke-virtual {v7, v8}, Lx5/y;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v7

    .line 361
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v8

    .line 365
    new-instance v9, Ljava/lang/StringBuilder;

    .line 366
    .line 367
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 368
    .line 369
    .line 370
    const-string v10, "Cannot download from "

    .line 371
    .line 372
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 373
    .line 374
    .line 375
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 376
    .line 377
    .line 378
    const-string v7, ": "

    .line 379
    .line 380
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 381
    .line 382
    .line 383
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 384
    .line 385
    .line 386
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object v7

    .line 390
    invoke-interface {v6, v7}, LC3/n;->warn(Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    :goto_5
    invoke-virtual {p0}, LP3/a;->v()LP3/v;

    .line 394
    .line 395
    .line 396
    move-result-object v6

    .line 397
    invoke-virtual {v6, v1}, LP3/v;->h(Ljava/lang/Exception;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 398
    .line 399
    .line 400
    iget-object v1, p0, LP3/g;->n:Ljava/io/OutputStream;

    .line 401
    .line 402
    new-array v0, v0, [Ljava/io/Closeable;

    .line 403
    .line 404
    aput-object v1, v0, v2

    .line 405
    .line 406
    aput-object v5, v0, v3

    .line 407
    .line 408
    invoke-virtual {p0, v4, v0}, LP3/a;->o(Ljava/net/HttpURLConnection;[Ljava/io/Closeable;)V

    .line 409
    .line 410
    .line 411
    :goto_6
    return-void

    .line 412
    :goto_7
    iget-object v6, p0, LP3/g;->n:Ljava/io/OutputStream;

    .line 413
    .line 414
    new-array v0, v0, [Ljava/io/Closeable;

    .line 415
    .line 416
    aput-object v6, v0, v2

    .line 417
    .line 418
    aput-object v5, v0, v3

    .line 419
    .line 420
    invoke-virtual {p0, v4, v0}, LP3/a;->o(Ljava/net/HttpURLConnection;[Ljava/io/Closeable;)V

    .line 421
    .line 422
    .line 423
    throw v1
.end method

.method public J(J)LP3/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)TB;"
        }
    .end annotation

    .line 1
    iput-wide p1, p0, LP3/g;->o:J

    .line 2
    .line 3
    const-string p1, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.DownloadImpl.Builder"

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
