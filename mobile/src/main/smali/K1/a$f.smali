.class public final LK1/a$f;
.super Ljava/lang/Object;
.source "FilteringLogEvent_N92_fabac9d7.kt"

# interfaces
.implements LX3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK1/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "f"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LX3/a<",
        "LK1/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "LK1/a$f;",
        "LX3/a;",
        "LK1/a;",
        "<init>",
        "()V",
        "Lc4/a;",
        "view",
        "b",
        "(Lc4/a;)LK1/a;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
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
    invoke-direct {p0}, LK1/a$f;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lc4/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LK1/a$f;->b(Lc4/a;)LK1/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Lc4/a;)LK1/a;
    .locals 6

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-interface {p1}, Lc4/a;->i()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x1

    .line 13
    const-wide/16 v3, 0x0

    .line 14
    .line 15
    if-eqz v0, :cond_c

    .line 16
    .line 17
    invoke-static {v0}, Lf7/q;->n0(Ljava/util/List;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/lang/String;

    .line 22
    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    goto/16 :goto_2

    .line 26
    .line 27
    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    sparse-switch v5, :sswitch_data_0

    .line 32
    .line 33
    .line 34
    goto/16 :goto_0

    .line 35
    .line 36
    :sswitch_0
    const-string v5, "dnsRequest"

    .line 37
    .line 38
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-nez v5, :cond_1

    .line 43
    .line 44
    goto/16 :goto_0

    .line 45
    .line 46
    :cond_1
    sget-object v5, LK1/a$f$a;->e:LK1/a$f$a;

    .line 47
    .line 48
    invoke-interface {p1, v0, v5}, Lc4/a;->k(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, LK1/a$g;

    .line 53
    .line 54
    if-nez p1, :cond_b

    .line 55
    .line 56
    new-instance p1, LK1/a$g;

    .line 57
    .line 58
    invoke-direct {p1, v3, v4, v2, v1}, LK1/a$g;-><init>(JILkotlin/jvm/internal/h;)V

    .line 59
    .line 60
    .line 61
    goto/16 :goto_1

    .line 62
    .line 63
    :sswitch_1
    const-string v5, "blockedByFirewallRequest"

    .line 64
    .line 65
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    if-nez v5, :cond_2

    .line 70
    .line 71
    goto/16 :goto_0

    .line 72
    .line 73
    :cond_2
    sget-object v5, LK1/a$f$b;->e:LK1/a$f$b;

    .line 74
    .line 75
    invoke-interface {p1, v0, v5}, Lc4/a;->k(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    check-cast p1, LK1/a$a;

    .line 80
    .line 81
    if-nez p1, :cond_b

    .line 82
    .line 83
    new-instance p1, LK1/a$a;

    .line 84
    .line 85
    invoke-direct {p1, v3, v4, v2, v1}, LK1/a$a;-><init>(JILkotlin/jvm/internal/h;)V

    .line 86
    .line 87
    .line 88
    goto/16 :goto_1

    .line 89
    .line 90
    :sswitch_2
    const-string v5, "blockedStunRequest"

    .line 91
    .line 92
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    if-nez v5, :cond_3

    .line 97
    .line 98
    goto/16 :goto_0

    .line 99
    .line 100
    :cond_3
    sget-object v5, LK1/a$f$e;->e:LK1/a$f$e;

    .line 101
    .line 102
    invoke-interface {p1, v0, v5}, Lc4/a;->k(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    check-cast p1, LK1/a$d;

    .line 107
    .line 108
    if-nez p1, :cond_b

    .line 109
    .line 110
    new-instance p1, LK1/a$d;

    .line 111
    .line 112
    invoke-direct {p1, v3, v4, v2, v1}, LK1/a$d;-><init>(JILkotlin/jvm/internal/h;)V

    .line 113
    .line 114
    .line 115
    goto/16 :goto_1

    .line 116
    .line 117
    :sswitch_3
    const-string v5, "blockedGQuicRequest"

    .line 118
    .line 119
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    if-nez v5, :cond_4

    .line 124
    .line 125
    goto/16 :goto_0

    .line 126
    .line 127
    :cond_4
    sget-object v5, LK1/a$f$d;->e:LK1/a$f$d;

    .line 128
    .line 129
    invoke-interface {p1, v0, v5}, Lc4/a;->k(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    check-cast p1, LK1/a$c;

    .line 134
    .line 135
    if-nez p1, :cond_b

    .line 136
    .line 137
    new-instance p1, LK1/a$c;

    .line 138
    .line 139
    invoke-direct {p1, v3, v4, v2, v1}, LK1/a$c;-><init>(JILkotlin/jvm/internal/h;)V

    .line 140
    .line 141
    .line 142
    goto/16 :goto_1

    .line 143
    .line 144
    :sswitch_4
    const-string v5, "removedHtmlElement"

    .line 145
    .line 146
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v5

    .line 150
    if-nez v5, :cond_5

    .line 151
    .line 152
    goto/16 :goto_0

    .line 153
    .line 154
    :cond_5
    sget-object v5, LK1/a$f$i;->e:LK1/a$f$i;

    .line 155
    .line 156
    invoke-interface {p1, v0, v5}, Lc4/a;->k(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    check-cast p1, LK1/a$j;

    .line 161
    .line 162
    if-nez p1, :cond_b

    .line 163
    .line 164
    new-instance p1, LK1/a$j;

    .line 165
    .line 166
    invoke-direct {p1, v3, v4, v2, v1}, LK1/a$j;-><init>(JILkotlin/jvm/internal/h;)V

    .line 167
    .line 168
    .line 169
    goto/16 :goto_1

    .line 170
    .line 171
    :sswitch_5
    const-string v5, "blockedByNetworkRuleRequest"

    .line 172
    .line 173
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v5

    .line 177
    if-nez v5, :cond_6

    .line 178
    .line 179
    goto :goto_0

    .line 180
    :cond_6
    sget-object v5, LK1/a$f$c;->e:LK1/a$f$c;

    .line 181
    .line 182
    invoke-interface {p1, v0, v5}, Lc4/a;->k(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    check-cast p1, LK1/a$b;

    .line 187
    .line 188
    if-nez p1, :cond_b

    .line 189
    .line 190
    new-instance p1, LK1/a$b;

    .line 191
    .line 192
    invoke-direct {p1, v3, v4, v2, v1}, LK1/a$b;-><init>(JILkotlin/jvm/internal/h;)V

    .line 193
    .line 194
    .line 195
    goto/16 :goto_1

    .line 196
    .line 197
    :sswitch_6
    const-string/jumbo v5, "whitelistedByNetworkRuleRequest"

    .line 198
    .line 199
    .line 200
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v5

    .line 204
    if-nez v5, :cond_7

    .line 205
    .line 206
    goto :goto_0

    .line 207
    :cond_7
    sget-object v5, LK1/a$f$g;->e:LK1/a$f$g;

    .line 208
    .line 209
    invoke-interface {p1, v0, v5}, Lc4/a;->k(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    check-cast p1, LK1/a$k;

    .line 214
    .line 215
    if-nez p1, :cond_b

    .line 216
    .line 217
    new-instance p1, LK1/a$k;

    .line 218
    .line 219
    invoke-direct {p1, v3, v4, v2, v1}, LK1/a$k;-><init>(JILkotlin/jvm/internal/h;)V

    .line 220
    .line 221
    .line 222
    goto :goto_1

    .line 223
    :sswitch_7
    const-string v5, "modifiedCookie"

    .line 224
    .line 225
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result v5

    .line 229
    if-nez v5, :cond_8

    .line 230
    .line 231
    goto :goto_0

    .line 232
    :cond_8
    sget-object v5, LK1/a$f$j;->e:LK1/a$f$j;

    .line 233
    .line 234
    invoke-interface {p1, v0, v5}, Lc4/a;->k(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    check-cast p1, LK1/a$h;

    .line 239
    .line 240
    if-nez p1, :cond_b

    .line 241
    .line 242
    new-instance p1, LK1/a$h;

    .line 243
    .line 244
    invoke-direct {p1, v3, v4, v2, v1}, LK1/a$h;-><init>(JILkotlin/jvm/internal/h;)V

    .line 245
    .line 246
    .line 247
    goto :goto_1

    .line 248
    :sswitch_8
    const-string v5, "bypassedRequest"

    .line 249
    .line 250
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v5

    .line 254
    if-nez v5, :cond_9

    .line 255
    .line 256
    goto :goto_0

    .line 257
    :cond_9
    sget-object v5, LK1/a$f$f;->e:LK1/a$f$f;

    .line 258
    .line 259
    invoke-interface {p1, v0, v5}, Lc4/a;->k(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object p1

    .line 263
    check-cast p1, LK1/a$e;

    .line 264
    .line 265
    if-nez p1, :cond_b

    .line 266
    .line 267
    new-instance p1, LK1/a$e;

    .line 268
    .line 269
    invoke-direct {p1, v3, v4, v2, v1}, LK1/a$e;-><init>(JILkotlin/jvm/internal/h;)V

    .line 270
    .line 271
    .line 272
    goto :goto_1

    .line 273
    :sswitch_9
    const-string v5, "processedProxyRequest"

    .line 274
    .line 275
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v5

    .line 279
    if-nez v5, :cond_a

    .line 280
    .line 281
    :goto_0
    new-instance p1, LK1/a$c;

    .line 282
    .line 283
    invoke-direct {p1, v3, v4, v2, v1}, LK1/a$c;-><init>(JILkotlin/jvm/internal/h;)V

    .line 284
    .line 285
    .line 286
    goto :goto_1

    .line 287
    :cond_a
    sget-object v5, LK1/a$f$h;->e:LK1/a$f$h;

    .line 288
    .line 289
    invoke-interface {p1, v0, v5}, Lc4/a;->k(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object p1

    .line 293
    check-cast p1, LK1/a$i;

    .line 294
    .line 295
    if-nez p1, :cond_b

    .line 296
    .line 297
    new-instance p1, LK1/a$i;

    .line 298
    .line 299
    invoke-direct {p1, v3, v4, v2, v1}, LK1/a$i;-><init>(JILkotlin/jvm/internal/h;)V

    .line 300
    .line 301
    .line 302
    :cond_b
    :goto_1
    return-object p1

    .line 303
    :cond_c
    :goto_2
    new-instance p1, LK1/a$c;

    .line 304
    .line 305
    invoke-direct {p1, v3, v4, v2, v1}, LK1/a$c;-><init>(JILkotlin/jvm/internal/h;)V

    .line 306
    .line 307
    .line 308
    return-object p1

    .line 309
    :sswitch_data_0
    .sparse-switch
        -0x79b01d51 -> :sswitch_9
        -0x3d538af8 -> :sswitch_8
        -0x12d00173 -> :sswitch_7
        -0x25d5e1e -> :sswitch_6
        0x230da8 -> :sswitch_5
        0x1a625c51 -> :sswitch_4
        0x3918eb96 -> :sswitch_3
        0x5a61b6e9 -> :sswitch_2
        0x602cf38c -> :sswitch_1
        0x70c69526 -> :sswitch_0
    .end sparse-switch
.end method
