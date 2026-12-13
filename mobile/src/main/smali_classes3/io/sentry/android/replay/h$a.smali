.class public final Lio/sentry/android/replay/h$a;
.super Ljava/lang/Object;
.source "ReplayCache.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/sentry/android/replay/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\r\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\t\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ?\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u001c\u0008\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bH\u0000\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00128\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00128\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00128\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00128\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u0014R\u0014\u0010\u001a\u001a\u00020\u00128\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u0014R\u0014\u0010\u001b\u001a\u00020\u00128\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u0014R\u0014\u0010\u001c\u001a\u00020\u00128\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u0014R\u0014\u0010\u001d\u001a\u00020\u00128\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u0014R\u0014\u0010\u001e\u001a\u00020\u00128\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u0014\u00a8\u0006\u001f"
    }
    d2 = {
        "Lio/sentry/android/replay/h$a;",
        "",
        "<init>",
        "()V",
        "Lio/sentry/q2;",
        "options",
        "Lio/sentry/protocol/r;",
        "replayId",
        "Ljava/io/File;",
        "d",
        "(Lio/sentry/q2;Lio/sentry/protocol/r;)Ljava/io/File;",
        "Lkotlin/Function2;",
        "Lio/sentry/android/replay/s;",
        "Lio/sentry/android/replay/h;",
        "replayCacheProvider",
        "Lio/sentry/android/replay/c;",
        "c",
        "(Lio/sentry/q2;Lio/sentry/protocol/r;Lkotlin/jvm/functions/Function2;)Lio/sentry/android/replay/c;",
        "",
        "ONGOING_SEGMENT",
        "Ljava/lang/String;",
        "SEGMENT_KEY_BIT_RATE",
        "SEGMENT_KEY_FRAME_RATE",
        "SEGMENT_KEY_HEIGHT",
        "SEGMENT_KEY_ID",
        "SEGMENT_KEY_REPLAY_ID",
        "SEGMENT_KEY_REPLAY_RECORDING",
        "SEGMENT_KEY_REPLAY_SCREEN_AT_START",
        "SEGMENT_KEY_REPLAY_TYPE",
        "SEGMENT_KEY_TIMESTAMP",
        "SEGMENT_KEY_WIDTH",
        "sentry-android-replay_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lio/sentry/android/replay/h$a;-><init>()V

    return-void
.end method

.method public static synthetic a(Lio/sentry/android/replay/h;Ljava/io/File;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lio/sentry/android/replay/h$a;->b(Lio/sentry/android/replay/h;Ljava/io/File;Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final b(Lio/sentry/android/replay/h;Ljava/io/File;Ljava/lang/String;)Z
    .locals 11

    .line 1
    const-string v0, "$cache"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "name"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    const/4 v1, 0x0

    .line 13
    const-string v2, ".jpg"

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-static {p2, v2, v3, v0, v1}, LN8/o;->w(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    new-instance v5, Ljava/io/File;

    .line 23
    .line 24
    invoke-direct {v5, p1, p2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-static {v5}, Lq7/i;->n(Ljava/io/File;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, LN8/o;->o(Ljava/lang/String;)Ljava/lang/Long;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 38
    .line 39
    .line 40
    move-result-wide v6

    .line 41
    const/4 v9, 0x4

    .line 42
    const/4 v10, 0x0

    .line 43
    const/4 v8, 0x0

    .line 44
    move-object v4, p0

    .line 45
    invoke-static/range {v4 .. v10}, Lio/sentry/android/replay/h;->v(Lio/sentry/android/replay/h;Ljava/io/File;JLjava/lang/String;ILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    :cond_0
    return v3
.end method


# virtual methods
.method public final c(Lio/sentry/q2;Lio/sentry/protocol/r;Lkotlin/jvm/functions/Function2;)Lio/sentry/android/replay/c;
    .locals 25
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/sentry/q2;",
            "Lio/sentry/protocol/r;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Lio/sentry/protocol/r;",
            "-",
            "Lio/sentry/android/replay/s;",
            "Lio/sentry/android/replay/h;",
            ">;)",
            "Lio/sentry/android/replay/c;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    const-string v3, ""

    .line 8
    .line 9
    const-string v4, "options"

    .line 10
    .line 11
    invoke-static {v0, v4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v4, "replayId"

    .line 15
    .line 16
    invoke-static {v1, v4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual/range {p0 .. p2}, Lio/sentry/android/replay/h$a;->d(Lio/sentry/q2;Lio/sentry/protocol/r;)Ljava/io/File;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    new-instance v5, Ljava/io/File;

    .line 24
    .line 25
    const-string v6, ".ongoing_segment"

    .line 26
    .line 27
    invoke-direct {v5, v4, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    const/4 v7, 0x0

    .line 35
    if-nez v6, :cond_0

    .line 36
    .line 37
    invoke-virtual/range {p1 .. p1}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sget-object v2, Lio/sentry/h2;->DEBUG:Lio/sentry/h2;

    .line 42
    .line 43
    const-string v3, "No ongoing segment found for replay: %s"

    .line 44
    .line 45
    filled-new-array/range {p2 .. p2}, [Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-interface {v0, v2, v3, v1}, Lio/sentry/ILogger;->c(Lio/sentry/h2;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-static {v4}, Lio/sentry/util/e;->a(Ljava/io/File;)Z

    .line 53
    .line 54
    .line 55
    return-object v7

    .line 56
    :cond_0
    new-instance v6, Ljava/util/LinkedHashMap;

    .line 57
    .line 58
    invoke-direct {v6}, Ljava/util/LinkedHashMap;-><init>()V

    .line 59
    .line 60
    .line 61
    sget-object v8, LN8/d;->b:Ljava/nio/charset/Charset;

    .line 62
    .line 63
    new-instance v9, Ljava/io/InputStreamReader;

    .line 64
    .line 65
    new-instance v10, Ljava/io/FileInputStream;

    .line 66
    .line 67
    invoke-direct {v10, v5}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 68
    .line 69
    .line 70
    invoke-direct {v9, v10, v8}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 71
    .line 72
    .line 73
    instance-of v5, v9, Ljava/io/BufferedReader;

    .line 74
    .line 75
    if-eqz v5, :cond_1

    .line 76
    .line 77
    check-cast v9, Ljava/io/BufferedReader;

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_1
    new-instance v5, Ljava/io/BufferedReader;

    .line 81
    .line 82
    const/16 v8, 0x2000

    .line 83
    .line 84
    invoke-direct {v5, v9, v8}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V

    .line 85
    .line 86
    .line 87
    move-object v9, v5

    .line 88
    :goto_0
    :try_start_0
    invoke-static {v9}, Lq7/o;->d(Ljava/io/BufferedReader;)LM8/h;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    invoke-interface {v5}, LM8/h;->iterator()Ljava/util/Iterator;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 97
    .line 98
    .line 99
    move-result v8

    .line 100
    const/4 v10, 0x1

    .line 101
    const/4 v11, 0x0

    .line 102
    if-eqz v8, :cond_2

    .line 103
    .line 104
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v8

    .line 108
    move-object v12, v8

    .line 109
    check-cast v12, Ljava/lang/String;

    .line 110
    .line 111
    const-string v8, "="

    .line 112
    .line 113
    filled-new-array {v8}, [Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v13

    .line 117
    const/16 v16, 0x2

    .line 118
    .line 119
    const/16 v17, 0x0

    .line 120
    .line 121
    const/4 v14, 0x0

    .line 122
    const/4 v15, 0x2

    .line 123
    invoke-static/range {v12 .. v17}, LN8/o;->D0(Ljava/lang/CharSequence;[Ljava/lang/String;ZIILjava/lang/Object;)Ljava/util/List;

    .line 124
    .line 125
    .line 126
    move-result-object v8

    .line 127
    invoke-interface {v8, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v11

    .line 131
    check-cast v11, Ljava/lang/String;

    .line 132
    .line 133
    invoke-interface {v8, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v8

    .line 137
    check-cast v8, Ljava/lang/String;

    .line 138
    .line 139
    invoke-static {v11, v8}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 140
    .line 141
    .line 142
    move-result-object v8

    .line 143
    invoke-virtual {v8}, Le7/n;->c()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v10

    .line 147
    invoke-virtual {v8}, Le7/n;->d()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v8

    .line 151
    invoke-interface {v6, v10, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 152
    .line 153
    .line 154
    goto :goto_1

    .line 155
    :catchall_0
    move-exception v0

    .line 156
    move-object v1, v0

    .line 157
    goto/16 :goto_10

    .line 158
    .line 159
    :cond_2
    invoke-static {v9, v7}, Lq7/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 160
    .line 161
    .line 162
    const-string v5, "config.height"

    .line 163
    .line 164
    invoke-virtual {v6, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    check-cast v5, Ljava/lang/String;

    .line 169
    .line 170
    if-eqz v5, :cond_3

    .line 171
    .line 172
    invoke-static {v5}, LN8/o;->m(Ljava/lang/String;)Ljava/lang/Integer;

    .line 173
    .line 174
    .line 175
    move-result-object v5

    .line 176
    goto :goto_2

    .line 177
    :cond_3
    move-object v5, v7

    .line 178
    :goto_2
    const-string v8, "config.width"

    .line 179
    .line 180
    invoke-virtual {v6, v8}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v8

    .line 184
    check-cast v8, Ljava/lang/String;

    .line 185
    .line 186
    if-eqz v8, :cond_4

    .line 187
    .line 188
    invoke-static {v8}, LN8/o;->m(Ljava/lang/String;)Ljava/lang/Integer;

    .line 189
    .line 190
    .line 191
    move-result-object v8

    .line 192
    goto :goto_3

    .line 193
    :cond_4
    move-object v8, v7

    .line 194
    :goto_3
    const-string v9, "config.frame-rate"

    .line 195
    .line 196
    invoke-virtual {v6, v9}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v9

    .line 200
    check-cast v9, Ljava/lang/String;

    .line 201
    .line 202
    if-eqz v9, :cond_5

    .line 203
    .line 204
    invoke-static {v9}, LN8/o;->m(Ljava/lang/String;)Ljava/lang/Integer;

    .line 205
    .line 206
    .line 207
    move-result-object v9

    .line 208
    goto :goto_4

    .line 209
    :cond_5
    move-object v9, v7

    .line 210
    :goto_4
    const-string v12, "config.bit-rate"

    .line 211
    .line 212
    invoke-virtual {v6, v12}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v12

    .line 216
    check-cast v12, Ljava/lang/String;

    .line 217
    .line 218
    if-eqz v12, :cond_6

    .line 219
    .line 220
    invoke-static {v12}, LN8/o;->m(Ljava/lang/String;)Ljava/lang/Integer;

    .line 221
    .line 222
    .line 223
    move-result-object v12

    .line 224
    goto :goto_5

    .line 225
    :cond_6
    move-object v12, v7

    .line 226
    :goto_5
    const-string v13, "segment.id"

    .line 227
    .line 228
    invoke-virtual {v6, v13}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v13

    .line 232
    check-cast v13, Ljava/lang/String;

    .line 233
    .line 234
    if-eqz v13, :cond_7

    .line 235
    .line 236
    invoke-static {v13}, LN8/o;->m(Ljava/lang/String;)Ljava/lang/Integer;

    .line 237
    .line 238
    .line 239
    move-result-object v13

    .line 240
    goto :goto_6

    .line 241
    :cond_7
    move-object v13, v7

    .line 242
    :goto_6
    :try_start_1
    const-string v14, "segment.timestamp"

    .line 243
    .line 244
    invoke-virtual {v6, v14}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v14

    .line 248
    check-cast v14, Ljava/lang/String;

    .line 249
    .line 250
    if-nez v14, :cond_8

    .line 251
    .line 252
    move-object v14, v3

    .line 253
    :cond_8
    invoke-static {v14}, Lio/sentry/j;->e(Ljava/lang/String;)Ljava/util/Date;

    .line 254
    .line 255
    .line 256
    move-result-object v14
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 257
    goto :goto_7

    .line 258
    :catchall_1
    move-object v14, v7

    .line 259
    :goto_7
    :try_start_2
    const-string v15, "replay.type"

    .line 260
    .line 261
    invoke-virtual {v6, v15}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v15

    .line 265
    check-cast v15, Ljava/lang/String;

    .line 266
    .line 267
    if-nez v15, :cond_9

    .line 268
    .line 269
    goto :goto_8

    .line 270
    :cond_9
    move-object v3, v15

    .line 271
    :goto_8
    invoke-static {v3}, Lio/sentry/r2$b;->valueOf(Ljava/lang/String;)Lio/sentry/r2$b;

    .line 272
    .line 273
    .line 274
    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 275
    goto :goto_9

    .line 276
    :catchall_2
    move-object v3, v7

    .line 277
    :goto_9
    if-eqz v5, :cond_15

    .line 278
    .line 279
    if-eqz v8, :cond_15

    .line 280
    .line 281
    if-eqz v9, :cond_15

    .line 282
    .line 283
    if-eqz v12, :cond_15

    .line 284
    .line 285
    if-eqz v13, :cond_15

    .line 286
    .line 287
    const/4 v15, -0x1

    .line 288
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 289
    .line 290
    .line 291
    move-result v11

    .line 292
    if-eq v11, v15, :cond_15

    .line 293
    .line 294
    if-eqz v14, :cond_15

    .line 295
    .line 296
    if-nez v3, :cond_a

    .line 297
    .line 298
    goto/16 :goto_f

    .line 299
    .line 300
    :cond_a
    new-instance v11, Lio/sentry/android/replay/s;

    .line 301
    .line 302
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 303
    .line 304
    .line 305
    move-result v18

    .line 306
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 307
    .line 308
    .line 309
    move-result v19

    .line 310
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 311
    .line 312
    .line 313
    move-result v22

    .line 314
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 315
    .line 316
    .line 317
    move-result v23

    .line 318
    const/high16 v20, 0x3f800000    # 1.0f

    .line 319
    .line 320
    const/high16 v21, 0x3f800000    # 1.0f

    .line 321
    .line 322
    move-object/from16 v17, v11

    .line 323
    .line 324
    invoke-direct/range {v17 .. v23}, Lio/sentry/android/replay/s;-><init>(IIFFII)V

    .line 325
    .line 326
    .line 327
    if-eqz v2, :cond_b

    .line 328
    .line 329
    invoke-interface {v2, v1, v11}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v2

    .line 333
    check-cast v2, Lio/sentry/android/replay/h;

    .line 334
    .line 335
    if-nez v2, :cond_c

    .line 336
    .line 337
    :cond_b
    new-instance v2, Lio/sentry/android/replay/h;

    .line 338
    .line 339
    invoke-direct {v2, v0, v1, v11}, Lio/sentry/android/replay/h;-><init>(Lio/sentry/q2;Lio/sentry/protocol/r;Lio/sentry/android/replay/s;)V

    .line 340
    .line 341
    .line 342
    :cond_c
    invoke-virtual {v2}, Lio/sentry/android/replay/h;->p0()Ljava/io/File;

    .line 343
    .line 344
    .line 345
    move-result-object v5

    .line 346
    if-eqz v5, :cond_d

    .line 347
    .line 348
    new-instance v8, Lio/sentry/android/replay/g;

    .line 349
    .line 350
    invoke-direct {v8, v2}, Lio/sentry/android/replay/g;-><init>(Lio/sentry/android/replay/h;)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v5, v8}, Ljava/io/File;->listFiles(Ljava/io/FilenameFilter;)[Ljava/io/File;

    .line 354
    .line 355
    .line 356
    :cond_d
    invoke-virtual {v2}, Lio/sentry/android/replay/h;->f0()Ljava/util/List;

    .line 357
    .line 358
    .line 359
    move-result-object v5

    .line 360
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 361
    .line 362
    .line 363
    move-result v5

    .line 364
    if-eqz v5, :cond_e

    .line 365
    .line 366
    invoke-virtual/range {p1 .. p1}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 367
    .line 368
    .line 369
    move-result-object v0

    .line 370
    sget-object v2, Lio/sentry/h2;->DEBUG:Lio/sentry/h2;

    .line 371
    .line 372
    const-string v3, "No frames found for replay: %s, deleting the replay"

    .line 373
    .line 374
    filled-new-array/range {p2 .. p2}, [Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    move-result-object v1

    .line 378
    invoke-interface {v0, v2, v3, v1}, Lio/sentry/ILogger;->c(Lio/sentry/h2;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 379
    .line 380
    .line 381
    invoke-static {v4}, Lio/sentry/util/e;->a(Ljava/io/File;)Z

    .line 382
    .line 383
    .line 384
    return-object v7

    .line 385
    :cond_e
    invoke-virtual {v2}, Lio/sentry/android/replay/h;->f0()Ljava/util/List;

    .line 386
    .line 387
    .line 388
    move-result-object v1

    .line 389
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 390
    .line 391
    .line 392
    move-result v4

    .line 393
    if-le v4, v10, :cond_f

    .line 394
    .line 395
    new-instance v4, Lio/sentry/android/replay/h$a$a;

    .line 396
    .line 397
    invoke-direct {v4}, Lio/sentry/android/replay/h$a$a;-><init>()V

    .line 398
    .line 399
    .line 400
    invoke-static {v1, v4}, Lf7/q;->B(Ljava/util/List;Ljava/util/Comparator;)V

    .line 401
    .line 402
    .line 403
    :cond_f
    sget-object v1, Lio/sentry/r2$b;->SESSION:Lio/sentry/r2$b;

    .line 404
    .line 405
    if-ne v3, v1, :cond_10

    .line 406
    .line 407
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 408
    .line 409
    .line 410
    move-result v4

    .line 411
    move/from16 v19, v4

    .line 412
    .line 413
    goto :goto_a

    .line 414
    :cond_10
    const/16 v19, 0x0

    .line 415
    .line 416
    :goto_a
    if-ne v3, v1, :cond_11

    .line 417
    .line 418
    :goto_b
    move-object/from16 v18, v14

    .line 419
    .line 420
    goto :goto_c

    .line 421
    :cond_11
    invoke-virtual {v2}, Lio/sentry/android/replay/h;->f0()Ljava/util/List;

    .line 422
    .line 423
    .line 424
    move-result-object v1

    .line 425
    invoke-static {v1}, Lf7/q;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 426
    .line 427
    .line 428
    move-result-object v1

    .line 429
    check-cast v1, Lio/sentry/android/replay/i;

    .line 430
    .line 431
    invoke-virtual {v1}, Lio/sentry/android/replay/i;->c()J

    .line 432
    .line 433
    .line 434
    move-result-wide v4

    .line 435
    invoke-static {v4, v5}, Lio/sentry/j;->d(J)Ljava/util/Date;

    .line 436
    .line 437
    .line 438
    move-result-object v14

    .line 439
    const-string v1, "{\n                // in \u2026.timestamp)\n            }"

    .line 440
    .line 441
    invoke-static {v14, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 442
    .line 443
    .line 444
    goto :goto_b

    .line 445
    :goto_c
    invoke-virtual {v2}, Lio/sentry/android/replay/h;->f0()Ljava/util/List;

    .line 446
    .line 447
    .line 448
    move-result-object v1

    .line 449
    invoke-static {v1}, Lf7/q;->w0(Ljava/util/List;)Ljava/lang/Object;

    .line 450
    .line 451
    .line 452
    move-result-object v1

    .line 453
    check-cast v1, Lio/sentry/android/replay/i;

    .line 454
    .line 455
    invoke-virtual {v1}, Lio/sentry/android/replay/i;->c()J

    .line 456
    .line 457
    .line 458
    move-result-wide v4

    .line 459
    invoke-virtual/range {v18 .. v18}, Ljava/util/Date;->getTime()J

    .line 460
    .line 461
    .line 462
    move-result-wide v12

    .line 463
    sub-long/2addr v4, v12

    .line 464
    const/16 v1, 0x3e8

    .line 465
    .line 466
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 467
    .line 468
    .line 469
    move-result v8

    .line 470
    div-int/2addr v1, v8

    .line 471
    int-to-long v8, v1

    .line 472
    add-long v20, v4, v8

    .line 473
    .line 474
    const-string v1, "replay.recording"

    .line 475
    .line 476
    invoke-virtual {v6, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 477
    .line 478
    .line 479
    move-result-object v1

    .line 480
    check-cast v1, Ljava/lang/String;

    .line 481
    .line 482
    if-eqz v1, :cond_14

    .line 483
    .line 484
    new-instance v4, Ljava/io/StringReader;

    .line 485
    .line 486
    invoke-direct {v4, v1}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    .line 487
    .line 488
    .line 489
    invoke-virtual/range {p1 .. p1}, Lio/sentry/q2;->getSerializer()Lio/sentry/Z;

    .line 490
    .line 491
    .line 492
    move-result-object v0

    .line 493
    const-class v1, Lio/sentry/a1;

    .line 494
    .line 495
    invoke-interface {v0, v4, v1}, Lio/sentry/Z;->c(Ljava/io/Reader;Ljava/lang/Class;)Ljava/lang/Object;

    .line 496
    .line 497
    .line 498
    move-result-object v0

    .line 499
    check-cast v0, Lio/sentry/a1;

    .line 500
    .line 501
    if-eqz v0, :cond_12

    .line 502
    .line 503
    invoke-virtual {v0}, Lio/sentry/a1;->a()Ljava/util/List;

    .line 504
    .line 505
    .line 506
    move-result-object v1

    .line 507
    goto :goto_d

    .line 508
    :cond_12
    move-object v1, v7

    .line 509
    :goto_d
    if-eqz v1, :cond_13

    .line 510
    .line 511
    new-instance v7, Ljava/util/LinkedList;

    .line 512
    .line 513
    invoke-virtual {v0}, Lio/sentry/a1;->a()Ljava/util/List;

    .line 514
    .line 515
    .line 516
    move-result-object v0

    .line 517
    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 518
    .line 519
    .line 520
    invoke-direct {v7, v0}, Ljava/util/LinkedList;-><init>(Ljava/util/Collection;)V

    .line 521
    .line 522
    .line 523
    :cond_13
    if-eqz v7, :cond_14

    .line 524
    .line 525
    goto :goto_e

    .line 526
    :cond_14
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 527
    .line 528
    .line 529
    move-result-object v7

    .line 530
    :goto_e
    new-instance v0, Lio/sentry/android/replay/c;

    .line 531
    .line 532
    const-string v1, "replay.screen-at-start"

    .line 533
    .line 534
    invoke-virtual {v6, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 535
    .line 536
    .line 537
    move-result-object v1

    .line 538
    move-object/from16 v23, v1

    .line 539
    .line 540
    check-cast v23, Ljava/lang/String;

    .line 541
    .line 542
    new-instance v1, Lio/sentry/android/replay/h$a$b;

    .line 543
    .line 544
    invoke-direct {v1}, Lio/sentry/android/replay/h$a$b;-><init>()V

    .line 545
    .line 546
    .line 547
    invoke-static {v7, v1}, Lf7/q;->S0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 548
    .line 549
    .line 550
    move-result-object v24

    .line 551
    move-object v15, v0

    .line 552
    move-object/from16 v16, v11

    .line 553
    .line 554
    move-object/from16 v17, v2

    .line 555
    .line 556
    move-object/from16 v22, v3

    .line 557
    .line 558
    invoke-direct/range {v15 .. v24}, Lio/sentry/android/replay/c;-><init>(Lio/sentry/android/replay/s;Lio/sentry/android/replay/h;Ljava/util/Date;IJLio/sentry/r2$b;Ljava/lang/String;Ljava/util/List;)V

    .line 559
    .line 560
    .line 561
    return-object v0

    .line 562
    :cond_15
    :goto_f
    invoke-virtual/range {p1 .. p1}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 563
    .line 564
    .line 565
    move-result-object v0

    .line 566
    sget-object v2, Lio/sentry/h2;->DEBUG:Lio/sentry/h2;

    .line 567
    .line 568
    const-string v3, "Incorrect segment values found for replay: %s, deleting the replay"

    .line 569
    .line 570
    filled-new-array/range {p2 .. p2}, [Ljava/lang/Object;

    .line 571
    .line 572
    .line 573
    move-result-object v1

    .line 574
    invoke-interface {v0, v2, v3, v1}, Lio/sentry/ILogger;->c(Lio/sentry/h2;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 575
    .line 576
    .line 577
    invoke-static {v4}, Lio/sentry/util/e;->a(Ljava/io/File;)Z

    .line 578
    .line 579
    .line 580
    return-object v7

    .line 581
    :goto_10
    :try_start_3
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 582
    :catchall_3
    move-exception v0

    .line 583
    move-object v2, v0

    .line 584
    invoke-static {v9, v1}, Lq7/c;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 585
    .line 586
    .line 587
    throw v2
.end method

.method public final d(Lio/sentry/q2;Lio/sentry/protocol/r;)Ljava/io/File;
    .locals 3

    .line 1
    const-string v0, "options"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "replayId"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lio/sentry/q2;->getCacheDirPath()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v0, Ljava/io/File;

    .line 25
    .line 26
    invoke-virtual {p1}, Lio/sentry/q2;->getCacheDirPath()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-static {p1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    new-instance v1, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v2, "replay_"

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    invoke-direct {v0, p1, p2}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_1
    :goto_0
    invoke-virtual {p1}, Lio/sentry/q2;->getLogger()Lio/sentry/ILogger;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    sget-object p2, Lio/sentry/h2;->WARNING:Lio/sentry/h2;

    .line 62
    .line 63
    const/4 v0, 0x0

    .line 64
    new-array v0, v0, [Ljava/lang/Object;

    .line 65
    .line 66
    const-string v1, "SentryOptions.cacheDirPath is not set, session replay is no-op"

    .line 67
    .line 68
    invoke-interface {p1, p2, v1, v0}, Lio/sentry/ILogger;->c(Lio/sentry/h2;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    const/4 v0, 0x0

    .line 72
    :goto_1
    return-object v0
.end method
