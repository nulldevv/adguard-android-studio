.class public abstract LS2/h;
.super LS2/d;
.source "MethodsImpl.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<B:",
        "LS2/h<",
        "TB;>;>",
        "LS2/d<",
        "TB;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008&\u0018\u0000*\u000e\u0008\u0000\u0010\u0001*\u0008\u0012\u0004\u0012\u00028\u00000\u00002\u0008\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00028\u00002\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0014\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014\u00a2\u0006\u0004\u0008\u000e\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "LS2/h;",
        "B",
        "LS2/d;",
        "LS2/e;",
        "holder",
        "<init>",
        "(LS2/e;)V",
        "",
        "offset",
        "J",
        "(I)LS2/h;",
        "Lm6/E;",
        "k",
        "()V",
        "C",
        "n",
        "LS2/e;",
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
.field public final n:LS2/e;


# direct methods
.method public constructor <init>(LS2/e;)V
    .locals 1

    .line 1
    const-string v0, "holder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LS2/d;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LS2/h;->n:LS2/e;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public C()V
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    sget-object v2, LS2/l;->a:LS2/l$a;

    .line 4
    .line 5
    invoke-virtual {v2}, LS2/l$a;->b()LF2/n;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    sget-object v4, Lt4/x;->a:Lt4/x;

    .line 10
    .line 11
    invoke-virtual {p0}, LS2/a;->z()Ljava/net/URL;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    invoke-virtual {v5}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    const-string v6, "toString(...)"

    .line 20
    .line 21
    invoke-static {v5, v6}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v4, v5}, Lt4/x;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    new-instance v7, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v8, "Start binary downloading from "

    .line 34
    .line 35
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v5, " by ChunkBuilder"

    .line 42
    .line 43
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v7

    .line 50
    invoke-interface {v3, v7}, LF2/n;->debug(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    iget-object v3, p0, LS2/h;->n:LS2/e;

    .line 54
    .line 55
    sget-object v7, LS2/f;->InProgress:LS2/f;

    .line 56
    .line 57
    invoke-virtual {v3, v7}, LS2/e;->d(LS2/f;)V

    .line 58
    .line 59
    .line 60
    const/4 v3, 0x0

    .line 61
    :try_start_0
    invoke-virtual {p0}, LS2/a;->z()Ljava/net/URL;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    invoke-virtual {p0}, LS2/a;->s()Ljava/util/Map;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    invoke-virtual {p0, v7, v8, v1}, LS2/a;->B(Ljava/net/URL;Ljava/util/Map;Z)Ljava/net/HttpURLConnection;

    .line 70
    .line 71
    .line 72
    move-result-object v7
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 73
    if-nez v7, :cond_0

    .line 74
    .line 75
    :try_start_1
    iget-object v8, p0, LS2/h;->n:LS2/e;

    .line 76
    .line 77
    sget-object v9, LS2/f;->Canceled:LS2/f;

    .line 78
    .line 79
    sget-object v10, LS2/f$a;->NoOpenConnection:LS2/f$a;

    .line 80
    .line 81
    invoke-virtual {v9, v10}, LS2/f;->with(LS2/f$a;)LS2/f;

    .line 82
    .line 83
    .line 84
    move-result-object v9

    .line 85
    invoke-virtual {v8, v9}, LS2/e;->d(LS2/f;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v2}, LS2/l$a;->b()LF2/n;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-virtual {p0}, LS2/a;->z()Ljava/net/URL;

    .line 93
    .line 94
    .line 95
    move-result-object v8

    .line 96
    invoke-virtual {v8}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v8

    .line 100
    invoke-static {v8, v6}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v4, v8}, Lt4/x;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    new-instance v6, Ljava/lang/StringBuilder;

    .line 108
    .line 109
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 110
    .line 111
    .line 112
    const-string v8, "Failed to download binary from "

    .line 113
    .line 114
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    invoke-interface {v2, v4}, LF2/n;->debug(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 128
    .line 129
    .line 130
    filled-new-array {v3}, [Ljava/io/Closeable;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-virtual {p0, v7, v0}, LS2/a;->o(Ljava/net/HttpURLConnection;[Ljava/io/Closeable;)V

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    :catchall_0
    move-exception v2

    .line 139
    move-object v4, v3

    .line 140
    :goto_0
    move-object v3, v7

    .line 141
    goto/16 :goto_8

    .line 142
    .line 143
    :catch_0
    move-exception v2

    .line 144
    move-object v4, v3

    .line 145
    :goto_1
    move-object v3, v7

    .line 146
    goto/16 :goto_5

    .line 147
    .line 148
    :cond_0
    :try_start_2
    invoke-virtual {v7}, Ljava/net/URLConnection;->getContentLength()I

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    iget-object v4, p0, LS2/h;->n:LS2/e;

    .line 153
    .line 154
    invoke-virtual {v4, v2}, LS2/e;->c(I)V

    .line 155
    .line 156
    .line 157
    new-instance v4, LC2/a;

    .line 158
    .line 159
    invoke-virtual {v7}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    const-string v6, "getInputStream(...)"

    .line 164
    .line 165
    invoke-static {v5, v6}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    invoke-direct {v4, v5}, LC2/a;-><init>(Ljava/io/InputStream;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 169
    .line 170
    .line 171
    :try_start_3
    const-string v3, "gzip"

    .line 172
    .line 173
    const-string v5, "Content-Encoding"

    .line 174
    .line 175
    invoke-virtual {v7, v5}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v5

    .line 179
    invoke-static {v3, v5}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v3

    .line 183
    if-eqz v3, :cond_1

    .line 184
    .line 185
    new-instance v3, Ljava/util/zip/GZIPInputStream;

    .line 186
    .line 187
    invoke-direct {v3, v4}, Ljava/util/zip/GZIPInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 188
    .line 189
    .line 190
    goto :goto_2

    .line 191
    :catchall_1
    move-exception v2

    .line 192
    goto :goto_0

    .line 193
    :catch_1
    move-exception v2

    .line 194
    goto :goto_1

    .line 195
    :cond_1
    move-object v3, v4

    .line 196
    :goto_2
    const/16 v5, 0x1000

    .line 197
    .line 198
    :try_start_4
    new-array v6, v5, [B

    .line 199
    .line 200
    move v8, v0

    .line 201
    :goto_3
    iget-object v9, p0, LS2/h;->n:LS2/e;

    .line 202
    .line 203
    invoke-virtual {v9}, LS2/e;->a()Z

    .line 204
    .line 205
    .line 206
    move-result v9

    .line 207
    if-nez v9, :cond_2

    .line 208
    .line 209
    if-ge v8, v2, :cond_2

    .line 210
    .line 211
    invoke-virtual {v3, v6, v0, v5}, Ljava/io/InputStream;->read([BII)I

    .line 212
    .line 213
    .line 214
    move-result v9

    .line 215
    const/4 v10, -0x1

    .line 216
    if-eq v9, v10, :cond_2

    .line 217
    .line 218
    iget-object v10, p0, LS2/h;->n:LS2/e;

    .line 219
    .line 220
    invoke-virtual {v10, v9, v6}, LS2/e;->b(I[B)V

    .line 221
    .line 222
    .line 223
    add-int/2addr v8, v9

    .line 224
    goto :goto_3

    .line 225
    :cond_2
    sget-object v2, LS2/l;->a:LS2/l$a;

    .line 226
    .line 227
    invoke-virtual {p0}, LS2/a;->z()Ljava/net/URL;

    .line 228
    .line 229
    .line 230
    move-result-object v5

    .line 231
    const-wide/16 v8, 0x0

    .line 232
    .line 233
    invoke-virtual {v2, v5, v4, v8, v9}, LS2/l$a;->c(Ljava/net/URL;LC2/a;J)V

    .line 234
    .line 235
    .line 236
    iget-object v2, p0, LS2/h;->n:LS2/e;

    .line 237
    .line 238
    invoke-virtual {v2}, LS2/e;->a()Z

    .line 239
    .line 240
    .line 241
    move-result v2

    .line 242
    if-eqz v2, :cond_3

    .line 243
    .line 244
    iget-object v2, p0, LS2/h;->n:LS2/e;

    .line 245
    .line 246
    sget-object v4, LS2/f;->Canceled:LS2/f;

    .line 247
    .line 248
    sget-object v5, LS2/f$a;->ByUser:LS2/f$a;

    .line 249
    .line 250
    invoke-virtual {v4, v5}, LS2/f;->with(LS2/f$a;)LS2/f;

    .line 251
    .line 252
    .line 253
    move-result-object v4

    .line 254
    invoke-virtual {v2, v4}, LS2/e;->d(LS2/f;)V

    .line 255
    .line 256
    .line 257
    goto :goto_4

    .line 258
    :cond_3
    iget-object v2, p0, LS2/h;->n:LS2/e;

    .line 259
    .line 260
    sget-object v4, LS2/f;->Done:LS2/f;

    .line 261
    .line 262
    invoke-virtual {v2, v4}, LS2/e;->d(LS2/f;)V

    .line 263
    .line 264
    .line 265
    :goto_4
    invoke-virtual {p0}, LS2/a;->v()LS2/v;

    .line 266
    .line 267
    .line 268
    move-result-object v2

    .line 269
    invoke-virtual {v2}, LS2/v;->m()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 270
    .line 271
    .line 272
    new-array v1, v1, [Ljava/io/Closeable;

    .line 273
    .line 274
    aput-object v3, v1, v0

    .line 275
    .line 276
    invoke-virtual {p0, v7, v1}, LS2/a;->o(Ljava/net/HttpURLConnection;[Ljava/io/Closeable;)V

    .line 277
    .line 278
    .line 279
    goto/16 :goto_7

    .line 280
    .line 281
    :catchall_2
    move-exception v2

    .line 282
    move-object v4, v3

    .line 283
    goto/16 :goto_8

    .line 284
    .line 285
    :catch_2
    move-exception v2

    .line 286
    move-object v4, v3

    .line 287
    :goto_5
    :try_start_5
    sget-object v5, LS2/l;->a:LS2/l$a;

    .line 288
    .line 289
    invoke-virtual {v5}, LS2/l$a;->b()LF2/n;

    .line 290
    .line 291
    .line 292
    move-result-object v6

    .line 293
    invoke-interface {v6}, LF2/n;->d()Z

    .line 294
    .line 295
    .line 296
    move-result v6

    .line 297
    if-eqz v6, :cond_4

    .line 298
    .line 299
    invoke-virtual {v5}, LS2/l$a;->b()LF2/n;

    .line 300
    .line 301
    .line 302
    move-result-object v5

    .line 303
    sget-object v6, Lt4/x;->a:Lt4/x;

    .line 304
    .line 305
    invoke-virtual {p0}, LS2/a;->q()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v7

    .line 309
    invoke-virtual {v6, v7}, Lt4/x;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v6

    .line 313
    new-instance v7, Ljava/lang/StringBuilder;

    .line 314
    .line 315
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 316
    .line 317
    .line 318
    const-string v8, "Error downloading from "

    .line 319
    .line 320
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    .line 323
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 324
    .line 325
    .line 326
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v6

    .line 330
    invoke-interface {v5, v6, v2}, LF2/n;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 331
    .line 332
    .line 333
    goto :goto_6

    .line 334
    :catchall_3
    move-exception v2

    .line 335
    goto :goto_8

    .line 336
    :cond_4
    invoke-virtual {v5}, LS2/l$a;->b()LF2/n;

    .line 337
    .line 338
    .line 339
    move-result-object v5

    .line 340
    sget-object v6, Lt4/x;->a:Lt4/x;

    .line 341
    .line 342
    invoke-virtual {p0}, LS2/a;->q()Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v7

    .line 346
    invoke-virtual {v6, v7}, Lt4/x;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object v6

    .line 350
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v7

    .line 354
    new-instance v8, Ljava/lang/StringBuilder;

    .line 355
    .line 356
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 357
    .line 358
    .line 359
    const-string v9, "Cannot download from "

    .line 360
    .line 361
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 362
    .line 363
    .line 364
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 365
    .line 366
    .line 367
    const-string v6, ": "

    .line 368
    .line 369
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 370
    .line 371
    .line 372
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 373
    .line 374
    .line 375
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object v6

    .line 379
    invoke-interface {v5, v6}, LF2/n;->warn(Ljava/lang/String;)V

    .line 380
    .line 381
    .line 382
    :goto_6
    invoke-virtual {p0}, LS2/a;->v()LS2/v;

    .line 383
    .line 384
    .line 385
    move-result-object v5

    .line 386
    invoke-virtual {v5, v2}, LS2/v;->h(Ljava/lang/Exception;)V

    .line 387
    .line 388
    .line 389
    iget-object v2, p0, LS2/h;->n:LS2/e;

    .line 390
    .line 391
    sget-object v5, LS2/f;->Canceled:LS2/f;

    .line 392
    .line 393
    sget-object v6, LS2/f$a;->ByException:LS2/f$a;

    .line 394
    .line 395
    invoke-virtual {v5, v6}, LS2/f;->with(LS2/f$a;)LS2/f;

    .line 396
    .line 397
    .line 398
    move-result-object v5

    .line 399
    invoke-virtual {v2, v5}, LS2/e;->d(LS2/f;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 400
    .line 401
    .line 402
    new-array v1, v1, [Ljava/io/Closeable;

    .line 403
    .line 404
    aput-object v4, v1, v0

    .line 405
    .line 406
    invoke-virtual {p0, v3, v1}, LS2/a;->o(Ljava/net/HttpURLConnection;[Ljava/io/Closeable;)V

    .line 407
    .line 408
    .line 409
    :goto_7
    return-void

    .line 410
    :goto_8
    new-array v1, v1, [Ljava/io/Closeable;

    .line 411
    .line 412
    aput-object v4, v1, v0

    .line 413
    .line 414
    invoke-virtual {p0, v3, v1}, LS2/a;->o(Ljava/net/HttpURLConnection;[Ljava/io/Closeable;)V

    .line 415
    .line 416
    .line 417
    throw v2
.end method

.method public J(I)LS2/h;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TB;"
        }
    .end annotation

    .line 1
    if-lez p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v1, "bytes="

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p1, "-"

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const-string v0, "Range"

    .line 26
    .line 27
    invoke-virtual {p0, v0, p1}, LS2/a;->g(Ljava/lang/String;Ljava/lang/String;)LS2/a;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, LS2/h;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const-string p1, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.DownloadImpl.ChunkBuilder"

    .line 35
    .line 36
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    move-object p1, p0

    .line 40
    :goto_0
    return-object p1
.end method

.method public k()V
    .locals 0

    .line 1
    return-void
.end method
