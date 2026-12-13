.class public final LY/a$a;
.super Ljava/lang/Object;
.source "HttpsFilteringSettingsImpExData.kt"

# interfaces
.implements LX3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LY/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LX3/a<",
        "LY/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "LY/a$a;",
        "LX3/a;",
        "LY/a;",
        "<init>",
        "()V",
        "c",
        "()LY/a;",
        "Lc4/a;",
        "view",
        "b",
        "(Lc4/a;)LY/a;",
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
    invoke-direct {p0}, LY/a$a;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lc4/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LY/a$a;->b(Lc4/a;)LY/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Lc4/a;)LY/a;
    .locals 21

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string/jumbo v1, "view"

    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, LL/c;->HttpsFilteringEnabled:LL/c;

    .line 10
    .line 11
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    sget-object v1, LL/c;->HttpsFilterWithEvCertificate:LL/c;

    .line 20
    .line 21
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    sget-object v1, LL/c;->HttpsMode:LL/c;

    .line 30
    .line 31
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    invoke-static {}, Lcom/adguard/android/management/https/HttpsFilteringMode;->values()[Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    array-length v6, v5

    .line 46
    const/4 v7, 0x0

    .line 47
    :goto_0
    if-ge v7, v6, :cond_1

    .line 48
    .line 49
    aget-object v8, v5, v7

    .line 50
    .line 51
    invoke-virtual {v8}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v9

    .line 55
    invoke-static {v9, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v9

    .line 59
    if-eqz v9, :cond_0

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_0
    add-int/lit8 v7, v7, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    const/4 v8, 0x0

    .line 66
    :goto_1
    move-object v5, v8

    .line 67
    goto :goto_2

    .line 68
    :cond_2
    const/4 v5, 0x0

    .line 69
    :goto_2
    sget-object v1, LL/c;->HttpsAllowListEnabled:LL/c;

    .line 70
    .line 71
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    sget-object v1, LL/c;->HttpsBlocklistEnabled:LL/c;

    .line 80
    .line 81
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    sget-object v1, LL/c;->HttpsAllowList:LL/c;

    .line 90
    .line 91
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    sget-object v8, LY/a$a$a;->e:LY/a$a$a;

    .line 96
    .line 97
    invoke-interface {v0, v1, v8}, Lc4/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    if-eqz v1, :cond_3

    .line 102
    .line 103
    invoke-static {v1}, Lf7/q;->i0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    move-object v8, v1

    .line 108
    goto :goto_3

    .line 109
    :cond_3
    const/4 v8, 0x0

    .line 110
    :goto_3
    sget-object v1, LL/c;->HttpsBlockList:LL/c;

    .line 111
    .line 112
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    sget-object v9, LY/a$a$b;->e:LY/a$a$b;

    .line 117
    .line 118
    invoke-interface {v0, v1, v9}, Lc4/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    if-eqz v1, :cond_4

    .line 123
    .line 124
    invoke-static {v1}, Lf7/q;->i0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    move-object v9, v1

    .line 129
    goto :goto_4

    .line 130
    :cond_4
    const/4 v9, 0x0

    .line 131
    :goto_4
    sget-object v1, LL/c;->DeletedHttpsAllowlistDefaultRules:LL/c;

    .line 132
    .line 133
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    sget-object v10, LY/a$a$c;->e:LY/a$a$c;

    .line 138
    .line 139
    invoke-interface {v0, v1, v10}, Lc4/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    if-eqz v1, :cond_5

    .line 144
    .line 145
    invoke-static {v1}, Lf7/q;->i0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    move-object v10, v1

    .line 150
    goto :goto_5

    .line 151
    :cond_5
    const/4 v10, 0x0

    .line 152
    :goto_5
    sget-object v1, LL/c;->DisabledHttpsAllowlistDefaultRules:LL/c;

    .line 153
    .line 154
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    sget-object v11, LY/a$a$d;->e:LY/a$a$d;

    .line 159
    .line 160
    invoke-interface {v0, v1, v11}, Lc4/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    if-eqz v1, :cond_6

    .line 165
    .line 166
    invoke-static {v1}, Lf7/q;->i0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    move-object v11, v1

    .line 171
    goto :goto_6

    .line 172
    :cond_6
    const/4 v11, 0x0

    .line 173
    :goto_6
    sget-object v1, LL/c;->HttpsAllowlistCustomRules:LL/c;

    .line 174
    .line 175
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    sget-object v12, LY/a$a$e;->e:LY/a$a$e;

    .line 180
    .line 181
    invoke-interface {v0, v1, v12}, Lc4/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    if-eqz v1, :cond_7

    .line 186
    .line 187
    invoke-static {v1}, Lf7/q;->i0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    move-object v12, v1

    .line 192
    goto :goto_7

    .line 193
    :cond_7
    const/4 v12, 0x0

    .line 194
    :goto_7
    sget-object v1, LL/c;->DisabledHttpsAllowlistCustomRules:LL/c;

    .line 195
    .line 196
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    sget-object v13, LY/a$a$f;->e:LY/a$a$f;

    .line 201
    .line 202
    invoke-interface {v0, v1, v13}, Lc4/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    if-eqz v1, :cond_8

    .line 207
    .line 208
    invoke-static {v1}, Lf7/q;->i0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    move-object v13, v1

    .line 213
    goto :goto_8

    .line 214
    :cond_8
    const/4 v13, 0x0

    .line 215
    :goto_8
    sget-object v1, LL/c;->DisabledHttpsBlocklistRules:LL/c;

    .line 216
    .line 217
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    sget-object v14, LY/a$a$g;->e:LY/a$a$g;

    .line 222
    .line 223
    invoke-interface {v0, v1, v14}, Lc4/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    if-eqz v1, :cond_9

    .line 228
    .line 229
    invoke-static {v1}, Lf7/q;->i0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    move-object v14, v1

    .line 234
    goto :goto_9

    .line 235
    :cond_9
    const/4 v14, 0x0

    .line 236
    :goto_9
    sget-object v1, LL/c;->ExcludedSubdomainsHttpsAllowlistRules:LL/c;

    .line 237
    .line 238
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    sget-object v15, LY/a$a$h;->e:LY/a$a$h;

    .line 243
    .line 244
    invoke-interface {v0, v1, v15}, Lc4/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    if-eqz v1, :cond_a

    .line 249
    .line 250
    invoke-static {v1}, Lf7/q;->i0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    move-object v15, v1

    .line 255
    goto :goto_a

    .line 256
    :cond_a
    const/4 v15, 0x0

    .line 257
    :goto_a
    sget-object v1, LL/c;->ExcludedSubdomainsHttpsBlocklistRules:LL/c;

    .line 258
    .line 259
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    sget-object v2, LY/a$a$i;->e:LY/a$a$i;

    .line 264
    .line 265
    invoke-interface {v0, v1, v2}, Lc4/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    if-eqz v1, :cond_b

    .line 270
    .line 271
    invoke-static {v1}, Lf7/q;->i0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    move-object/from16 v16, v1

    .line 276
    .line 277
    goto :goto_b

    .line 278
    :cond_b
    const/16 v16, 0x0

    .line 279
    .line 280
    :goto_b
    sget-object v1, LL/c;->EnableEch:LL/c;

    .line 281
    .line 282
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v1

    .line 286
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 287
    .line 288
    .line 289
    move-result-object v17

    .line 290
    sget-object v1, LL/c;->Http3FilteringEnabled:LL/c;

    .line 291
    .line 292
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v1

    .line 296
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 297
    .line 298
    .line 299
    move-result-object v18

    .line 300
    sget-object v1, LL/c;->OcspCheckEnabled:LL/c;

    .line 301
    .line 302
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v1

    .line 306
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 307
    .line 308
    .line 309
    move-result-object v19

    .line 310
    sget-object v1, LL/c;->HttpsFilteringPermissionsList:LL/c;

    .line 311
    .line 312
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v1

    .line 316
    sget-object v2, Lb4/d;->j:Lb4/d$a;

    .line 317
    .line 318
    invoke-virtual {v2}, Lb4/d$a;->a()LX3/a;

    .line 319
    .line 320
    .line 321
    move-result-object v2

    .line 322
    invoke-interface {v0, v1, v2}, Lc4/a;->q(Ljava/lang/String;LX3/a;)Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    move-object/from16 v20, v0

    .line 327
    .line 328
    check-cast v20, Ljava/util/Map;

    .line 329
    .line 330
    new-instance v0, LY/a;

    .line 331
    .line 332
    move-object v2, v0

    .line 333
    invoke-direct/range {v2 .. v20}, LY/a;-><init>(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;)V

    .line 334
    .line 335
    .line 336
    return-object v0
.end method

.method public final c()LY/a;
    .locals 20

    .line 1
    new-instance v19, LY/a;

    .line 2
    .line 3
    move-object/from16 v0, v19

    .line 4
    .line 5
    const/16 v17, 0x0

    .line 6
    .line 7
    const/16 v18, 0x0

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v7, 0x0

    .line 16
    const/4 v8, 0x0

    .line 17
    const/4 v9, 0x0

    .line 18
    const/4 v10, 0x0

    .line 19
    const/4 v11, 0x0

    .line 20
    const/4 v12, 0x0

    .line 21
    const/4 v13, 0x0

    .line 22
    const/4 v14, 0x0

    .line 23
    const/4 v15, 0x0

    .line 24
    const/16 v16, 0x0

    .line 25
    .line 26
    invoke-direct/range {v0 .. v18}, LY/a;-><init>(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;)V

    .line 27
    .line 28
    .line 29
    return-object v19
.end method
