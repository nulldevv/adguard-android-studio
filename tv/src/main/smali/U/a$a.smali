.class public final LU/a$a;
.super Ljava/lang/Object;
.source "HttpsFilteringSettingsImpExData.kt"

# interfaces
.implements La3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LU/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "La3/a<",
        "LU/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "LU/a$a;",
        "La3/a;",
        "LU/a;",
        "<init>",
        "()V",
        "c",
        "()LU/a;",
        "Lf3/a;",
        "view",
        "b",
        "(Lf3/a;)LU/a;",
        "base_tvRelease"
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
    invoke-direct {p0}, LU/a$a;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lf3/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LU/a$a;->b(Lf3/a;)LU/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Lf3/a;)LU/a;
    .locals 21

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string/jumbo v1, "view"

    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, LJ/b;->HttpsFilteringEnabled:LJ/b;

    .line 10
    .line 11
    invoke-virtual {v1}, LJ/b;->getIdentifier()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v0, v1}, Lf3/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    sget-object v1, LJ/b;->HttpsFilterWithEvCertificate:LJ/b;

    .line 20
    .line 21
    invoke-virtual {v1}, LJ/b;->getIdentifier()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v0, v1}, Lf3/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    sget-object v1, LJ/b;->HttpsMode:LJ/b;

    .line 30
    .line 31
    invoke-virtual {v1}, LJ/b;->getIdentifier()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-interface {v0, v1}, Lf3/a;->o(Ljava/lang/String;)Ljava/lang/String;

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
    invoke-static {v9, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    sget-object v1, LJ/b;->HttpsAllowListEnabled:LJ/b;

    .line 70
    .line 71
    invoke-virtual {v1}, LJ/b;->getIdentifier()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-interface {v0, v1}, Lf3/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    sget-object v1, LJ/b;->HttpsBlocklistEnabled:LJ/b;

    .line 80
    .line 81
    invoke-virtual {v1}, LJ/b;->getIdentifier()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-interface {v0, v1}, Lf3/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    sget-object v1, LJ/b;->HttpsAllowList:LJ/b;

    .line 90
    .line 91
    invoke-virtual {v1}, LJ/b;->getIdentifier()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    sget-object v8, LU/a$a$a;->e:LU/a$a$a;

    .line 96
    .line 97
    invoke-interface {v0, v1, v8}, Lf3/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    if-eqz v1, :cond_3

    .line 102
    .line 103
    invoke-static {v1}, Ln6/q;->j0(Ljava/lang/Iterable;)Ljava/util/List;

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
    sget-object v1, LJ/b;->HttpsBlockList:LJ/b;

    .line 111
    .line 112
    invoke-virtual {v1}, LJ/b;->getIdentifier()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    sget-object v9, LU/a$a$b;->e:LU/a$a$b;

    .line 117
    .line 118
    invoke-interface {v0, v1, v9}, Lf3/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    if-eqz v1, :cond_4

    .line 123
    .line 124
    invoke-static {v1}, Ln6/q;->j0(Ljava/lang/Iterable;)Ljava/util/List;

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
    sget-object v1, LJ/b;->DeletedHttpsAllowlistDefaultRules:LJ/b;

    .line 132
    .line 133
    invoke-virtual {v1}, LJ/b;->getIdentifier()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    sget-object v10, LU/a$a$c;->e:LU/a$a$c;

    .line 138
    .line 139
    invoke-interface {v0, v1, v10}, Lf3/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    if-eqz v1, :cond_5

    .line 144
    .line 145
    invoke-static {v1}, Ln6/q;->j0(Ljava/lang/Iterable;)Ljava/util/List;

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
    sget-object v1, LJ/b;->DisabledHttpsAllowlistDefaultRules:LJ/b;

    .line 153
    .line 154
    invoke-virtual {v1}, LJ/b;->getIdentifier()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    sget-object v11, LU/a$a$d;->e:LU/a$a$d;

    .line 159
    .line 160
    invoke-interface {v0, v1, v11}, Lf3/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    if-eqz v1, :cond_6

    .line 165
    .line 166
    invoke-static {v1}, Ln6/q;->j0(Ljava/lang/Iterable;)Ljava/util/List;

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
    sget-object v1, LJ/b;->HttpsAllowlistCustomRules:LJ/b;

    .line 174
    .line 175
    invoke-virtual {v1}, LJ/b;->getIdentifier()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    sget-object v12, LU/a$a$e;->e:LU/a$a$e;

    .line 180
    .line 181
    invoke-interface {v0, v1, v12}, Lf3/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    if-eqz v1, :cond_7

    .line 186
    .line 187
    invoke-static {v1}, Ln6/q;->j0(Ljava/lang/Iterable;)Ljava/util/List;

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
    sget-object v1, LJ/b;->DisabledHttpsAllowlistCustomRules:LJ/b;

    .line 195
    .line 196
    invoke-virtual {v1}, LJ/b;->getIdentifier()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    sget-object v13, LU/a$a$f;->e:LU/a$a$f;

    .line 201
    .line 202
    invoke-interface {v0, v1, v13}, Lf3/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    if-eqz v1, :cond_8

    .line 207
    .line 208
    invoke-static {v1}, Ln6/q;->j0(Ljava/lang/Iterable;)Ljava/util/List;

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
    sget-object v1, LJ/b;->DisabledHttpsBlocklistRules:LJ/b;

    .line 216
    .line 217
    invoke-virtual {v1}, LJ/b;->getIdentifier()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    sget-object v14, LU/a$a$g;->e:LU/a$a$g;

    .line 222
    .line 223
    invoke-interface {v0, v1, v14}, Lf3/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    if-eqz v1, :cond_9

    .line 228
    .line 229
    invoke-static {v1}, Ln6/q;->j0(Ljava/lang/Iterable;)Ljava/util/List;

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
    sget-object v1, LJ/b;->ExcludedSubdomainsHttpsAllowlistRules:LJ/b;

    .line 237
    .line 238
    invoke-virtual {v1}, LJ/b;->getIdentifier()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    sget-object v15, LU/a$a$h;->e:LU/a$a$h;

    .line 243
    .line 244
    invoke-interface {v0, v1, v15}, Lf3/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    if-eqz v1, :cond_a

    .line 249
    .line 250
    invoke-static {v1}, Ln6/q;->j0(Ljava/lang/Iterable;)Ljava/util/List;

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
    sget-object v1, LJ/b;->ExcludedSubdomainsHttpsBlocklistRules:LJ/b;

    .line 258
    .line 259
    invoke-virtual {v1}, LJ/b;->getIdentifier()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    sget-object v2, LU/a$a$i;->e:LU/a$a$i;

    .line 264
    .line 265
    invoke-interface {v0, v1, v2}, Lf3/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    if-eqz v1, :cond_b

    .line 270
    .line 271
    invoke-static {v1}, Ln6/q;->j0(Ljava/lang/Iterable;)Ljava/util/List;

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
    sget-object v1, LJ/b;->EnableEch:LJ/b;

    .line 281
    .line 282
    invoke-virtual {v1}, LJ/b;->getIdentifier()Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v1

    .line 286
    invoke-interface {v0, v1}, Lf3/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 287
    .line 288
    .line 289
    move-result-object v17

    .line 290
    sget-object v1, LJ/b;->Http3FilteringEnabled:LJ/b;

    .line 291
    .line 292
    invoke-virtual {v1}, LJ/b;->getIdentifier()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v1

    .line 296
    invoke-interface {v0, v1}, Lf3/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 297
    .line 298
    .line 299
    move-result-object v18

    .line 300
    sget-object v1, LJ/b;->OcspCheckEnabled:LJ/b;

    .line 301
    .line 302
    invoke-virtual {v1}, LJ/b;->getIdentifier()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v1

    .line 306
    invoke-interface {v0, v1}, Lf3/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 307
    .line 308
    .line 309
    move-result-object v19

    .line 310
    sget-object v1, LJ/b;->HttpsFilteringPermissionsList:LJ/b;

    .line 311
    .line 312
    invoke-virtual {v1}, LJ/b;->getIdentifier()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v1

    .line 316
    sget-object v2, Le3/d;->j:Le3/d$a;

    .line 317
    .line 318
    invoke-virtual {v2}, Le3/d$a;->a()La3/a;

    .line 319
    .line 320
    .line 321
    move-result-object v2

    .line 322
    invoke-interface {v0, v1, v2}, Lf3/a;->p(Ljava/lang/String;La3/a;)Ljava/lang/Object;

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
    new-instance v0, LU/a;

    .line 331
    .line 332
    move-object v2, v0

    .line 333
    invoke-direct/range {v2 .. v20}, LU/a;-><init>(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;)V

    .line 334
    .line 335
    .line 336
    return-object v0
.end method

.method public final c()LU/a;
    .locals 20

    .line 1
    new-instance v19, LU/a;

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
    invoke-direct/range {v0 .. v18}, LU/a;-><init>(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;)V

    .line 27
    .line 28
    .line 29
    return-object v19
.end method
