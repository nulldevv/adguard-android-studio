.class public abstract LP3/k;
.super LP3/j;
.source "MethodsImpl.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "B:",
        "LP3/k<",
        "TT;TB;>;>",
        "LP3/j<",
        "TT;TB;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0008\u0005\u0008&\u0018\u0000*\u0004\u0008\u0000\u0010\u0001*\u0014\u0008\u0001\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003B3\u0012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0010\u0008\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00028\u00012\u0006\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0014\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0014\u00a2\u0006\u0004\u0008\u0013\u0010\u0012R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u0016\u0010\r\u001a\u00020\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u000e\u00a8\u0006\u001a"
    }
    d2 = {
        "LP3/k;",
        "T",
        "B",
        "LP3/j;",
        "Ljava/lang/Class;",
        "clazz",
        "LX3/a;",
        "deserializable",
        "LX3/c;",
        "jsonSerializer",
        "<init>",
        "(Ljava/lang/Class;LX3/a;LX3/c;)V",
        "",
        "limit",
        "J",
        "(J)LP3/k;",
        "Le7/E;",
        "k",
        "()V",
        "C",
        "",
        "",
        "n",
        "Ljava/util/Map;",
        "parameters",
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
.field public final n:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public o:J


# direct methods
.method public constructor <init>(Ljava/lang/Class;LX3/a;LX3/c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TT;>;",
            "LX3/a<",
            "TT;>;",
            "LX3/c;",
            ")V"
        }
    .end annotation

    const-string v0, "clazz"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1, p2, p3}, LP3/j;-><init>(Ljava/lang/Class;LX3/a;LX3/c;)V

    .line 2
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LP3/k;->n:Ljava/util/Map;

    const-wide/16 p1, -0x1

    .line 3
    iput-wide p1, p0, LP3/k;->o:J

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Class;LX3/a;LX3/c;ILkotlin/jvm/internal/h;)V
    .locals 1

    and-int/lit8 p5, p4, 0x2

    const/4 v0, 0x0

    if-eqz p5, :cond_0

    move-object p2, v0

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    move-object p3, v0

    .line 4
    :cond_1
    invoke-direct {p0, p1, p2, p3}, LP3/k;-><init>(Ljava/lang/Class;LX3/a;LX3/c;)V

    return-void
.end method


# virtual methods
.method public C()V
    .locals 17

    .line 1
    move-object/from16 v10, p0

    .line 2
    .line 3
    sget-object v0, LP3/l;->a:LP3/l$a;

    .line 4
    .line 5
    invoke-virtual {v0}, LP3/l$a;->b()LC3/n;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lx5/y;->a:Lx5/y;

    .line 10
    .line 11
    invoke-virtual/range {p0 .. p0}, LP3/a;->z()Ljava/net/URL;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v3}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    const-string v4, "toString(...)"

    .line 20
    .line 21
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2, v3}, Lx5/y;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    new-instance v5, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v6, "Start performing GET request to "

    .line 34
    .line 35
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-interface {v1, v3}, LC3/n;->debug(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    :try_start_0
    invoke-virtual/range {p0 .. p0}, LP3/a;->z()Ljava/net/URL;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual/range {p0 .. p0}, LP3/a;->s()Ljava/util/Map;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    invoke-virtual/range {p0 .. p0}, LP3/a;->u()Z

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    invoke-virtual {v10, v3, v5, v6}, LP3/a;->B(Ljava/net/URL;Ljava/util/Map;Z)Ljava/net/HttpURLConnection;

    .line 62
    .line 63
    .line 64
    move-result-object v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 65
    if-nez v3, :cond_0

    .line 66
    .line 67
    :try_start_1
    invoke-virtual {v0}, LP3/l$a;->b()LC3/n;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual/range {p0 .. p0}, LP3/a;->z()Ljava/net/URL;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    invoke-virtual {v5}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    invoke-static {v5, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v2, v5}, Lx5/y;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    new-instance v4, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    .line 90
    .line 91
    const-string v5, "Failed to open connection with "

    .line 92
    .line 93
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-interface {v0, v2}, LC3/n;->debug(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 104
    .line 105
    .line 106
    filled-new-array {v1}, [Ljava/io/Closeable;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v10, v3, v0}, LP3/a;->o(Ljava/net/HttpURLConnection;[Ljava/io/Closeable;)V

    .line 111
    .line 112
    .line 113
    return-void

    .line 114
    :catchall_0
    move-exception v0

    .line 115
    move-object v12, v1

    .line 116
    :goto_0
    move-object v1, v3

    .line 117
    :goto_1
    const/4 v2, 0x1

    .line 118
    goto/16 :goto_8

    .line 119
    .line 120
    :catch_0
    move-exception v0

    .line 121
    move-object v12, v1

    .line 122
    :goto_2
    move-object v11, v3

    .line 123
    move-object v3, v0

    .line 124
    goto/16 :goto_5

    .line 125
    .line 126
    :cond_0
    :try_start_2
    new-instance v2, Lz3/a;

    .line 127
    .line 128
    invoke-virtual {v3}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    const-string v4, "getInputStream(...)"

    .line 133
    .line 134
    invoke-static {v0, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-direct {v2, v0}, Lz3/a;-><init>(Ljava/io/InputStream;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 138
    .line 139
    .line 140
    :try_start_3
    const-string v0, "gzip"

    .line 141
    .line 142
    const-string v1, "Content-Encoding"

    .line 143
    .line 144
    invoke-virtual {v3, v1}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    if-eqz v0, :cond_1

    .line 153
    .line 154
    new-instance v0, Ljava/util/zip/GZIPInputStream;

    .line 155
    .line 156
    invoke-direct {v0, v2}, Ljava/util/zip/GZIPInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 157
    .line 158
    .line 159
    move-object v1, v0

    .line 160
    goto :goto_3

    .line 161
    :catchall_1
    move-exception v0

    .line 162
    move-object v12, v2

    .line 163
    goto :goto_0

    .line 164
    :catch_1
    move-exception v0

    .line 165
    move-object v12, v2

    .line 166
    goto :goto_2

    .line 167
    :cond_1
    move-object v1, v2

    .line 168
    :goto_3
    :try_start_4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 169
    .line 170
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 171
    .line 172
    .line 173
    new-instance v4, Ljava/io/InputStreamReader;

    .line 174
    .line 175
    invoke-virtual/range {p0 .. p0}, LP3/a;->r()Ljava/nio/charset/Charset;

    .line 176
    .line 177
    .line 178
    move-result-object v5

    .line 179
    invoke-direct {v4, v1, v5}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 180
    .line 181
    .line 182
    const/16 v5, 0x1000

    .line 183
    .line 184
    new-array v5, v5, [C

    .line 185
    .line 186
    new-instance v6, Lkotlin/jvm/internal/E;

    .line 187
    .line 188
    invoke-direct {v6}, Lkotlin/jvm/internal/E;-><init>()V

    .line 189
    .line 190
    .line 191
    :goto_4
    invoke-virtual {v4, v5}, Ljava/io/Reader;->read([C)I

    .line 192
    .line 193
    .line 194
    move-result v7

    .line 195
    iput v7, v6, Lkotlin/jvm/internal/E;->e:I

    .line 196
    .line 197
    const/4 v8, -0x1

    .line 198
    const-wide/16 v13, 0x0

    .line 199
    .line 200
    if-eq v7, v8, :cond_3

    .line 201
    .line 202
    iget-wide v7, v10, LP3/k;->o:J

    .line 203
    .line 204
    const-wide/16 v15, -0x1

    .line 205
    .line 206
    cmp-long v7, v7, v15

    .line 207
    .line 208
    if-eqz v7, :cond_2

    .line 209
    .line 210
    invoke-virtual {v2}, Lz3/a;->p()J

    .line 211
    .line 212
    .line 213
    move-result-wide v7

    .line 214
    iget-wide v11, v10, LP3/k;->o:J

    .line 215
    .line 216
    cmp-long v7, v7, v11

    .line 217
    .line 218
    if-lez v7, :cond_2

    .line 219
    .line 220
    invoke-virtual/range {p0 .. p0}, LP3/a;->v()LP3/v;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    new-instance v4, LP3/s;

    .line 225
    .line 226
    iget-wide v5, v10, LP3/k;->o:J

    .line 227
    .line 228
    invoke-virtual/range {p0 .. p0}, LP3/a;->q()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v7

    .line 232
    invoke-direct {v4, v5, v6, v7}, LP3/s;-><init>(JLjava/lang/String;)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v0, v4}, LP3/v;->h(Ljava/lang/Exception;)V

    .line 236
    .line 237
    .line 238
    sget-object v0, LP3/l;->a:LP3/l$a;

    .line 239
    .line 240
    invoke-virtual/range {p0 .. p0}, LP3/a;->z()Ljava/net/URL;

    .line 241
    .line 242
    .line 243
    move-result-object v4

    .line 244
    invoke-virtual {v0, v4, v2, v13, v14}, LP3/l$a;->c(Ljava/net/URL;Lz3/a;J)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 245
    .line 246
    .line 247
    const/4 v2, 0x1

    .line 248
    new-array v0, v2, [Ljava/io/Closeable;

    .line 249
    .line 250
    const/4 v2, 0x0

    .line 251
    aput-object v1, v0, v2

    .line 252
    .line 253
    invoke-virtual {v10, v3, v0}, LP3/a;->o(Ljava/net/HttpURLConnection;[Ljava/io/Closeable;)V

    .line 254
    .line 255
    .line 256
    return-void

    .line 257
    :cond_2
    :try_start_5
    iget v7, v6, Lkotlin/jvm/internal/E;->e:I

    .line 258
    .line 259
    const/4 v8, 0x0

    .line 260
    invoke-virtual {v0, v5, v8, v7}, Ljava/lang/StringBuilder;->append([CII)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    goto :goto_4

    .line 264
    :cond_3
    sget-object v4, LP3/l;->a:LP3/l$a;

    .line 265
    .line 266
    invoke-virtual/range {p0 .. p0}, LP3/a;->z()Ljava/net/URL;

    .line 267
    .line 268
    .line 269
    move-result-object v5

    .line 270
    invoke-virtual {v4, v5, v2, v13, v14}, LP3/l$a;->c(Ljava/net/URL;Lz3/a;J)V

    .line 271
    .line 272
    .line 273
    invoke-virtual/range {p0 .. p0}, LP3/a;->v()LP3/v;

    .line 274
    .line 275
    .line 276
    move-result-object v2

    .line 277
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    invoke-virtual {v2, v0}, LP3/v;->j(Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    invoke-virtual/range {p0 .. p0}, LP3/a;->v()LP3/v;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    invoke-virtual {v0}, LP3/v;->m()V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 289
    .line 290
    .line 291
    const/4 v2, 0x1

    .line 292
    new-array v0, v2, [Ljava/io/Closeable;

    .line 293
    .line 294
    const/4 v2, 0x0

    .line 295
    aput-object v1, v0, v2

    .line 296
    .line 297
    invoke-virtual {v10, v3, v0}, LP3/a;->o(Ljava/net/HttpURLConnection;[Ljava/io/Closeable;)V

    .line 298
    .line 299
    .line 300
    goto/16 :goto_7

    .line 301
    .line 302
    :catchall_2
    move-exception v0

    .line 303
    move-object v12, v1

    .line 304
    goto/16 :goto_1

    .line 305
    .line 306
    :catch_2
    move-exception v0

    .line 307
    move-object v3, v0

    .line 308
    move-object v11, v1

    .line 309
    move-object v12, v11

    .line 310
    :goto_5
    :try_start_6
    sget-object v0, LP3/l;->a:LP3/l$a;

    .line 311
    .line 312
    invoke-virtual {v0}, LP3/l$a;->b()LC3/n;

    .line 313
    .line 314
    .line 315
    move-result-object v1

    .line 316
    invoke-interface {v1}, LC3/n;->c()Z

    .line 317
    .line 318
    .line 319
    move-result v1

    .line 320
    if-eqz v1, :cond_4

    .line 321
    .line 322
    invoke-virtual {v0}, LP3/l$a;->b()LC3/n;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    sget-object v1, Lx5/y;->a:Lx5/y;

    .line 327
    .line 328
    invoke-virtual/range {p0 .. p0}, LP3/a;->q()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v2

    .line 332
    invoke-virtual {v1, v2}, Lx5/y;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v1

    .line 336
    new-instance v2, Ljava/lang/StringBuilder;

    .line 337
    .line 338
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 339
    .line 340
    .line 341
    const-string v4, "Error performing GET request to "

    .line 342
    .line 343
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 344
    .line 345
    .line 346
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 347
    .line 348
    .line 349
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v1

    .line 353
    invoke-interface {v0, v1, v3}, LC3/n;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 354
    .line 355
    .line 356
    goto :goto_6

    .line 357
    :catchall_3
    move-exception v0

    .line 358
    move-object v1, v11

    .line 359
    goto/16 :goto_1

    .line 360
    .line 361
    :cond_4
    invoke-virtual {v0}, LP3/l$a;->b()LC3/n;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    sget-object v1, Lx5/y;->a:Lx5/y;

    .line 366
    .line 367
    invoke-virtual/range {p0 .. p0}, LP3/a;->q()Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object v2

    .line 371
    invoke-virtual {v1, v2}, Lx5/y;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v1

    .line 375
    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object v2

    .line 379
    new-instance v4, Ljava/lang/StringBuilder;

    .line 380
    .line 381
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 382
    .line 383
    .line 384
    const-string v5, "Cannot perform GET request to "

    .line 385
    .line 386
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 387
    .line 388
    .line 389
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 390
    .line 391
    .line 392
    const-string v1, ": "

    .line 393
    .line 394
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 395
    .line 396
    .line 397
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 398
    .line 399
    .line 400
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v1

    .line 404
    invoke-interface {v0, v1}, LC3/n;->warn(Ljava/lang/String;)V

    .line 405
    .line 406
    .line 407
    :goto_6
    sget-object v0, Lx5/y;->a:Lx5/y;

    .line 408
    .line 409
    invoke-virtual/range {p0 .. p0}, LP3/a;->q()Ljava/lang/String;

    .line 410
    .line 411
    .line 412
    move-result-object v1

    .line 413
    invoke-virtual {v0, v1}, Lx5/y;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object v0

    .line 417
    new-instance v1, Ljava/lang/StringBuilder;

    .line 418
    .line 419
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 420
    .line 421
    .line 422
    const-string v2, "Error downloading string from "

    .line 423
    .line 424
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 425
    .line 426
    .line 427
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 428
    .line 429
    .line 430
    const-string v0, " (try to get error response)"

    .line 431
    .line 432
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 433
    .line 434
    .line 435
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 436
    .line 437
    .line 438
    move-result-object v4

    .line 439
    const/16 v8, 0x18

    .line 440
    .line 441
    const/4 v9, 0x0

    .line 442
    const-wide/16 v5, 0x0

    .line 443
    .line 444
    const/4 v7, 0x0

    .line 445
    move-object/from16 v1, p0

    .line 446
    .line 447
    move-object v2, v11

    .line 448
    invoke-static/range {v1 .. v9}, LP3/a;->n(LP3/a;Ljava/net/HttpURLConnection;Ljava/lang/Exception;Ljava/lang/String;JLjava/nio/charset/Charset;ILjava/lang/Object;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 449
    .line 450
    .line 451
    const/4 v1, 0x1

    .line 452
    new-array v0, v1, [Ljava/io/Closeable;

    .line 453
    .line 454
    const/4 v1, 0x0

    .line 455
    aput-object v12, v0, v1

    .line 456
    .line 457
    invoke-virtual {v10, v11, v0}, LP3/a;->o(Ljava/net/HttpURLConnection;[Ljava/io/Closeable;)V

    .line 458
    .line 459
    .line 460
    :goto_7
    return-void

    .line 461
    :goto_8
    new-array v2, v2, [Ljava/io/Closeable;

    .line 462
    .line 463
    const/4 v3, 0x0

    .line 464
    aput-object v12, v2, v3

    .line 465
    .line 466
    invoke-virtual {v10, v1, v2}, LP3/a;->o(Ljava/net/HttpURLConnection;[Ljava/io/Closeable;)V

    .line 467
    .line 468
    .line 469
    throw v0
.end method

.method public J(J)LP3/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)TB;"
        }
    .end annotation

    .line 1
    iput-wide p1, p0, LP3/k;->o:J

    .line 2
    .line 3
    const-string p1, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.GetImpl.Builder"

    .line 4
    .line 5
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public k()V
    .locals 3

    .line 1
    sget-object v0, Lx5/y;->a:Lx5/y;

    .line 2
    .line 3
    invoke-virtual {p0}, LP3/a;->q()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, LP3/k;->n:Ljava/util/Map;

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2}, Lx5/y;->d(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0, v0}, LP3/a;->F(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
