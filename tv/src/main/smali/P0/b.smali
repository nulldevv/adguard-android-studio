.class public final LP0/b;
.super Ljava/lang/Object;
.source "DnsProxyEventsListener.kt"

# interfaces
.implements Lcom/adguard/dnslibs/proxy/DnsProxyEvents;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP0/b$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\u0018\u0000 \u00162\u00020\u0001:\u0001\u0010B%\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000bH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0017"
    }
    d2 = {
        "LP0/b;",
        "Lcom/adguard/dnslibs/proxy/DnsProxyEvents;",
        "Landroid/util/SparseArray;",
        "",
        "upstreams",
        "LE/l;",
        "filteringLogManager",
        "LW0/d;",
        "statisticsManager",
        "<init>",
        "(Landroid/util/SparseArray;LE/l;LW0/d;)V",
        "Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;",
        "event",
        "Lm6/E;",
        "onRequestProcessed",
        "(Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;)V",
        "a",
        "Landroid/util/SparseArray;",
        "b",
        "LE/l;",
        "c",
        "LW0/d;",
        "d",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final d:LP0/b$a;

.field public static final e:LF2/n;


# instance fields
.field public final a:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final b:LE/l;

.field public final c:LW0/d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LP0/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LP0/b$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LP0/b;->d:LP0/b$a;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, LP0/b;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LP0/b;->e:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Landroid/util/SparseArray;LE/l;LW0/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Ljava/lang/String;",
            ">;",
            "LE/l;",
            "LW0/d;",
            ")V"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "upstreams"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "filteringLogManager"

    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string/jumbo v0, "statisticsManager"

    .line 13
    .line 14
    .line 15
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, LP0/b;->a:Landroid/util/SparseArray;

    .line 22
    .line 23
    iput-object p2, p0, LP0/b;->b:LE/l;

    .line 24
    .line 25
    iput-object p3, p0, LP0/b;->c:LW0/d;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public onRequestProcessed(Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;)V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    sget-object v3, LP0/b;->e:LF2/n;

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    :try_start_0
    const-string v0, "DNS request processed: nothing to post, received event is null"

    .line 10
    .line 11
    invoke-interface {v3, v0}, LF2/n;->warn(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    move-object v1, v3

    .line 17
    goto/16 :goto_2

    .line 18
    .line 19
    :cond_0
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getRules()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v4, "getRules(...)"

    .line 24
    .line 25
    invoke-static {v0, v4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    const/4 v4, 0x1

    .line 33
    xor-int/2addr v0, v4

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->isWhitelist()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const/4 v4, 0x0

    .line 44
    :goto_0
    iget-object v5, v1, LP0/b;->c:LW0/d;

    .line 45
    .line 46
    const-string v6, "com.adguard.dns"

    .line 47
    .line 48
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getDomain()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v7

    .line 52
    if-eqz v4, :cond_2

    .line 53
    .line 54
    const-wide/16 v8, 0x1

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_2
    const-wide/16 v8, 0x0

    .line 58
    .line 59
    :goto_1
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getBytesSent()I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    int-to-long v14, v0

    .line 64
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getBytesReceived()I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    int-to-long v12, v0

    .line 69
    const/16 v18, 0x18

    .line 70
    .line 71
    const/16 v19, 0x0

    .line 72
    .line 73
    const-wide/16 v10, 0x0

    .line 74
    .line 75
    const-wide/16 v16, 0x0

    .line 76
    .line 77
    move-wide/from16 v20, v12

    .line 78
    .line 79
    move-wide/from16 v12, v16

    .line 80
    .line 81
    move-wide/from16 v16, v20

    .line 82
    .line 83
    invoke-static/range {v5 .. v19}, LW0/d;->K(LW0/d;Ljava/lang/String;Ljava/lang/String;JJJJJILjava/lang/Object;)J

    .line 84
    .line 85
    .line 86
    move-result-wide v4

    .line 87
    iget-object v0, v1, LP0/b;->c:LW0/d;

    .line 88
    .line 89
    invoke-virtual {v0, v4, v5}, LW0/d;->A(J)V

    .line 90
    .line 91
    .line 92
    iget-object v0, v1, LP0/b;->b:LE/l;

    .line 93
    .line 94
    iget-object v4, v1, LP0/b;->a:Landroid/util/SparseArray;

    .line 95
    .line 96
    invoke-virtual {v0, v2, v4}, LE/l;->k2(Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;Landroid/util/SparseArray;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getDomain()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getType()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getStartTime()J

    .line 108
    .line 109
    .line 110
    move-result-wide v5

    .line 111
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getElapsed()I

    .line 112
    .line 113
    .line 114
    move-result v7

    .line 115
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getStatus()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v8

    .line 119
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getAnswer()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v9

    .line 123
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getOriginalAnswer()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v10

    .line 127
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getUpstreamId()Ljava/lang/Integer;

    .line 128
    .line 129
    .line 130
    move-result-object v11

    .line 131
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getBytesSent()I

    .line 132
    .line 133
    .line 134
    move-result v12

    .line 135
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getBytesReceived()I

    .line 136
    .line 137
    .line 138
    move-result v13

    .line 139
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getRules()Ljava/util/List;

    .line 140
    .line 141
    .line 142
    move-result-object v14

    .line 143
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getFilterListIds()[I

    .line 144
    .line 145
    .line 146
    move-result-object v15

    .line 147
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->isWhitelist()Z

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getError()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 155
    move-object/from16 v16, v3

    .line 156
    .line 157
    :try_start_1
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->isCacheHit()Z

    .line 158
    .line 159
    .line 160
    move-result v3

    .line 161
    move/from16 v17, v3

    .line 162
    .line 163
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->isDNSSEC()Z

    .line 164
    .line 165
    .line 166
    move-result v3

    .line 167
    move/from16 v18, v3

    .line 168
    .line 169
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getBlockingReason()Lcom/adguard/dnslibs/proxy/DnsBlockingReason;

    .line 170
    .line 171
    .line 172
    move-result-object v3

    .line 173
    move-object/from16 v19, v3

    .line 174
    .line 175
    new-instance v3, Ljava/lang/StringBuilder;

    .line 176
    .line 177
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 178
    .line 179
    .line 180
    move-object/from16 v20, v2

    .line 181
    .line 182
    const-string v2, "DNS Request processed: [domain="

    .line 183
    .line 184
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    const-string v0, ", type="

    .line 191
    .line 192
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    const-string v0, ", startTime="

    .line 199
    .line 200
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v3, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    const-string v0, ", elapsed="

    .line 207
    .line 208
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    const-string v0, ", status="

    .line 215
    .line 216
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    const-string v0, ", answer="

    .line 223
    .line 224
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    const-string v0, ", originalAnswer="

    .line 231
    .line 232
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    const-string v0, ", upstreamId="

    .line 239
    .line 240
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 241
    .line 242
    .line 243
    invoke-virtual {v3, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 244
    .line 245
    .line 246
    const-string v0, ", bytesSent="

    .line 247
    .line 248
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 252
    .line 253
    .line 254
    const-string v0, ", bytesReceived="

    .line 255
    .line 256
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    const-string v0, ", rules="

    .line 263
    .line 264
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 265
    .line 266
    .line 267
    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 268
    .line 269
    .line 270
    const-string v0, ", filterListIds="

    .line 271
    .line 272
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 273
    .line 274
    .line 275
    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 276
    .line 277
    .line 278
    const-string v0, ", whitelist="

    .line 279
    .line 280
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 281
    .line 282
    .line 283
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    const-string v0, ", error="

    .line 287
    .line 288
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    move-object/from16 v0, v20

    .line 292
    .line 293
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    const-string v0, ", cacheHit="

    .line 297
    .line 298
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 299
    .line 300
    .line 301
    move/from16 v0, v17

    .line 302
    .line 303
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 304
    .line 305
    .line 306
    const-string v0, ", dnssec="

    .line 307
    .line 308
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 309
    .line 310
    .line 311
    move/from16 v0, v18

    .line 312
    .line 313
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    const-string v0, ", blockingReason="

    .line 317
    .line 318
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    move-object/from16 v0, v19

    .line 322
    .line 323
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 324
    .line 325
    .line 326
    const-string v0, "]"

    .line 327
    .line 328
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 329
    .line 330
    .line 331
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 335
    move-object/from16 v1, v16

    .line 336
    .line 337
    :try_start_2
    invoke-interface {v1, v0}, LF2/n;->debug(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 338
    .line 339
    .line 340
    goto :goto_4

    .line 341
    :catchall_1
    move-exception v0

    .line 342
    goto :goto_2

    .line 343
    :catchall_2
    move-exception v0

    .line 344
    move-object/from16 v1, v16

    .line 345
    .line 346
    :goto_2
    if-eqz p1, :cond_3

    .line 347
    .line 348
    invoke-virtual/range {p1 .. p1}, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->getDomain()Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v2

    .line 352
    goto :goto_3

    .line 353
    :cond_3
    const/4 v2, 0x0

    .line 354
    :goto_3
    new-instance v3, Ljava/lang/StringBuilder;

    .line 355
    .line 356
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 357
    .line 358
    .line 359
    const-string v4, "DNS request processed: "

    .line 360
    .line 361
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 362
    .line 363
    .line 364
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 365
    .line 366
    .line 367
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object v2

    .line 371
    invoke-interface {v1, v2, v0}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 372
    .line 373
    .line 374
    :goto_4
    return-void
.end method
