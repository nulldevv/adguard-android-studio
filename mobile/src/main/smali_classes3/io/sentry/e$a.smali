.class public final Lio/sentry/e$a;
.super Ljava/lang/Object;
.source "Breadcrumb.java"

# interfaces
.implements Lio/sentry/h0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/sentry/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lio/sentry/h0<",
        "Lio/sentry/e;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lio/sentry/M0;Lio/sentry/ILogger;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lio/sentry/e$a;->b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/e;
    .locals 12

    .line 1
    invoke-interface {p1}, Lio/sentry/M0;->m()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lio/sentry/j;->c()Ljava/util/Date;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    move-object v3, v2

    .line 15
    move-object v4, v3

    .line 16
    move-object v5, v4

    .line 17
    move-object v6, v5

    .line 18
    move-object v7, v6

    .line 19
    :cond_0
    :goto_0
    invoke-interface {p1}, Lio/sentry/M0;->peek()Lio/sentry/vendor/gson/stream/b;

    .line 20
    .line 21
    .line 22
    move-result-object v8

    .line 23
    sget-object v9, Lio/sentry/vendor/gson/stream/b;->NAME:Lio/sentry/vendor/gson/stream/b;

    .line 24
    .line 25
    if-ne v8, v9, :cond_9

    .line 26
    .line 27
    invoke-interface {p1}, Lio/sentry/M0;->a0()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v8

    .line 31
    invoke-virtual {v8}, Ljava/lang/String;->hashCode()I

    .line 32
    .line 33
    .line 34
    invoke-virtual {v8}, Ljava/lang/String;->hashCode()I

    .line 35
    .line 36
    .line 37
    move-result v9

    .line 38
    const/4 v10, 0x0

    .line 39
    const/4 v11, -0x1

    .line 40
    sparse-switch v9, :sswitch_data_0

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :sswitch_0
    const-string v9, "message"

    .line 45
    .line 46
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v9

    .line 50
    if-nez v9, :cond_1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    const/4 v11, 0x6

    .line 54
    goto :goto_1

    .line 55
    :sswitch_1
    const-string v9, "level"

    .line 56
    .line 57
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v9

    .line 61
    if-nez v9, :cond_2

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_2
    const/4 v11, 0x5

    .line 65
    goto :goto_1

    .line 66
    :sswitch_2
    const-string v9, "timestamp"

    .line 67
    .line 68
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v9

    .line 72
    if-nez v9, :cond_3

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    const/4 v11, 0x4

    .line 76
    goto :goto_1

    .line 77
    :sswitch_3
    const-string v9, "category"

    .line 78
    .line 79
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v9

    .line 83
    if-nez v9, :cond_4

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_4
    const/4 v11, 0x3

    .line 87
    goto :goto_1

    .line 88
    :sswitch_4
    const-string v9, "type"

    .line 89
    .line 90
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v9

    .line 94
    if-nez v9, :cond_5

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_5
    const/4 v11, 0x2

    .line 98
    goto :goto_1

    .line 99
    :sswitch_5
    const-string v9, "data"

    .line 100
    .line 101
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v9

    .line 105
    if-nez v9, :cond_6

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_6
    const/4 v11, 0x1

    .line 109
    goto :goto_1

    .line 110
    :sswitch_6
    const-string v9, "origin"

    .line 111
    .line 112
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v9

    .line 116
    if-nez v9, :cond_7

    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_7
    move v11, v10

    .line 120
    :goto_1
    packed-switch v11, :pswitch_data_0

    .line 121
    .line 122
    .line 123
    if-nez v7, :cond_8

    .line 124
    .line 125
    new-instance v7, Ljava/util/concurrent/ConcurrentHashMap;

    .line 126
    .line 127
    invoke-direct {v7}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 128
    .line 129
    .line 130
    :cond_8
    invoke-interface {p1, p2, v7, v8}, Lio/sentry/M0;->T(Lio/sentry/ILogger;Ljava/util/Map;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    goto :goto_0

    .line 134
    :pswitch_0
    invoke-interface {p1}, Lio/sentry/M0;->P()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    goto :goto_0

    .line 139
    :pswitch_1
    :try_start_0
    new-instance v8, Lio/sentry/h2$a;

    .line 140
    .line 141
    invoke-direct {v8}, Lio/sentry/h2$a;-><init>()V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v8, p1, p2}, Lio/sentry/h2$a;->b(Lio/sentry/M0;Lio/sentry/ILogger;)Lio/sentry/h2;

    .line 145
    .line 146
    .line 147
    move-result-object v6
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 148
    goto/16 :goto_0

    .line 149
    .line 150
    :catch_0
    move-exception v8

    .line 151
    sget-object v9, Lio/sentry/h2;->ERROR:Lio/sentry/h2;

    .line 152
    .line 153
    const-string v11, "Error when deserializing SentryLevel"

    .line 154
    .line 155
    new-array v10, v10, [Ljava/lang/Object;

    .line 156
    .line 157
    invoke-interface {p2, v9, v8, v11, v10}, Lio/sentry/ILogger;->a(Lio/sentry/h2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    goto/16 :goto_0

    .line 161
    .line 162
    :pswitch_2
    invoke-interface {p1, p2}, Lio/sentry/M0;->d0(Lio/sentry/ILogger;)Ljava/util/Date;

    .line 163
    .line 164
    .line 165
    move-result-object v8

    .line 166
    if-eqz v8, :cond_0

    .line 167
    .line 168
    move-object v0, v8

    .line 169
    goto/16 :goto_0

    .line 170
    .line 171
    :pswitch_3
    invoke-interface {p1}, Lio/sentry/M0;->P()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    goto/16 :goto_0

    .line 176
    .line 177
    :pswitch_4
    invoke-interface {p1}, Lio/sentry/M0;->P()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    goto/16 :goto_0

    .line 182
    .line 183
    :pswitch_5
    invoke-interface {p1}, Lio/sentry/M0;->y0()Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v8

    .line 187
    check-cast v8, Ljava/util/Map;

    .line 188
    .line 189
    invoke-static {v8}, Lio/sentry/util/b;->d(Ljava/util/Map;)Ljava/util/Map;

    .line 190
    .line 191
    .line 192
    move-result-object v8

    .line 193
    if-eqz v8, :cond_0

    .line 194
    .line 195
    move-object v1, v8

    .line 196
    goto/16 :goto_0

    .line 197
    .line 198
    :pswitch_6
    invoke-interface {p1}, Lio/sentry/M0;->P()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v5

    .line 202
    goto/16 :goto_0

    .line 203
    .line 204
    :cond_9
    new-instance p2, Lio/sentry/e;

    .line 205
    .line 206
    invoke-direct {p2, v0}, Lio/sentry/e;-><init>(Ljava/util/Date;)V

    .line 207
    .line 208
    .line 209
    invoke-static {p2, v2}, Lio/sentry/e;->a(Lio/sentry/e;Ljava/lang/String;)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    invoke-static {p2, v3}, Lio/sentry/e;->b(Lio/sentry/e;Ljava/lang/String;)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    invoke-static {p2, v1}, Lio/sentry/e;->c(Lio/sentry/e;Ljava/util/Map;)Ljava/util/Map;

    .line 216
    .line 217
    .line 218
    invoke-static {p2, v4}, Lio/sentry/e;->d(Lio/sentry/e;Ljava/lang/String;)Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    invoke-static {p2, v5}, Lio/sentry/e;->e(Lio/sentry/e;Ljava/lang/String;)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    invoke-static {p2, v6}, Lio/sentry/e;->f(Lio/sentry/e;Lio/sentry/h2;)Lio/sentry/h2;

    .line 225
    .line 226
    .line 227
    invoke-virtual {p2, v7}, Lio/sentry/e;->r(Ljava/util/Map;)V

    .line 228
    .line 229
    .line 230
    invoke-interface {p1}, Lio/sentry/M0;->k()V

    .line 231
    .line 232
    .line 233
    return-object p2

    .line 234
    nop

    .line 235
    :sswitch_data_0
    .sparse-switch
        -0x3c1e50da -> :sswitch_6
        0x2eefaa -> :sswitch_5
        0x368f3a -> :sswitch_4
        0x302bcfe -> :sswitch_3
        0x3492916 -> :sswitch_2
        0x6219b84 -> :sswitch_1
        0x38eb0007 -> :sswitch_0
    .end sparse-switch

    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
