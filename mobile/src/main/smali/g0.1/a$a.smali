.class public final Lg0/a$a;
.super Ljava/lang/Object;
.source "SettingsImpExData.kt"

# interfaces
.implements LX3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LX3/a<",
        "Lg0/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lg0/a$a;",
        "LX3/a;",
        "Lg0/a;",
        "<init>",
        "()V",
        "c",
        "()Lg0/a;",
        "Lc4/a;",
        "view",
        "b",
        "(Lc4/a;)Lg0/a;",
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
    invoke-direct {p0}, Lg0/a$a;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lc4/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lg0/a$a;->b(Lc4/a;)Lg0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Lc4/a;)Lg0/a;
    .locals 30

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
    sget-object v1, LL/c;->LogLevel:LL/c;

    .line 10
    .line 11
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const/4 v2, 0x0

    .line 20
    const/4 v3, 0x0

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    invoke-static {}, Lcom/adguard/android/storage/LogLevel;->values()[Lcom/adguard/android/storage/LogLevel;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    array-length v5, v4

    .line 28
    move v6, v2

    .line 29
    :goto_0
    if-ge v6, v5, :cond_1

    .line 30
    .line 31
    aget-object v7, v4, v6

    .line 32
    .line 33
    invoke-virtual {v7}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v8

    .line 37
    invoke-static {v8, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v8

    .line 41
    if-eqz v8, :cond_0

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_0
    add-int/lit8 v6, v6, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    move-object v7, v3

    .line 48
    :goto_1
    move-object v9, v7

    .line 49
    goto :goto_2

    .line 50
    :cond_2
    move-object v9, v3

    .line 51
    :goto_2
    sget-object v1, LL/c;->PrivacyPolicy:LL/c;

    .line 52
    .line 53
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 58
    .line 59
    .line 60
    move-result-object v10

    .line 61
    sget-object v1, LL/c;->AutomaticCrashReporting:LL/c;

    .line 62
    .line 63
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 68
    .line 69
    .line 70
    move-result-object v11

    .line 71
    sget-object v1, LL/c;->TechnicalAndInteractionData:LL/c;

    .line 72
    .line 73
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 78
    .line 79
    .line 80
    move-result-object v12

    .line 81
    sget-object v1, LL/c;->OnboardingFirstShown:LL/c;

    .line 82
    .line 83
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 88
    .line 89
    .line 90
    move-result-object v13

    .line 91
    sget-object v1, LL/c;->OnboardingSecondShown:LL/c;

    .line 92
    .line 93
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 98
    .line 99
    .line 100
    move-result-object v14

    .line 101
    sget-object v1, LL/c;->ProtectionHasBeenStartedOnce:LL/c;

    .line 102
    .line 103
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 108
    .line 109
    .line 110
    move-result-object v15

    .line 111
    sget-object v1, LL/c;->UserEmail:LL/c;

    .line 112
    .line 113
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v16

    .line 121
    sget-object v1, LL/c;->AutoStart:LL/c;

    .line 122
    .line 123
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 128
    .line 129
    .line 130
    move-result-object v17

    .line 131
    sget-object v1, LL/c;->HighContrastTheme:LL/c;

    .line 132
    .line 133
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 138
    .line 139
    .line 140
    move-result-object v18

    .line 141
    sget-object v1, LL/c;->Theme:LL/c;

    .line 142
    .line 143
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    if-eqz v1, :cond_5

    .line 152
    .line 153
    invoke-static {}, Lcom/adguard/android/storage/Theme;->values()[Lcom/adguard/android/storage/Theme;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    array-length v5, v4

    .line 158
    move v6, v2

    .line 159
    :goto_3
    if-ge v6, v5, :cond_4

    .line 160
    .line 161
    aget-object v7, v4, v6

    .line 162
    .line 163
    invoke-virtual {v7}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v8

    .line 167
    invoke-static {v8, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v8

    .line 171
    if-eqz v8, :cond_3

    .line 172
    .line 173
    goto :goto_4

    .line 174
    :cond_3
    add-int/lit8 v6, v6, 0x1

    .line 175
    .line 176
    goto :goto_3

    .line 177
    :cond_4
    move-object v7, v3

    .line 178
    :goto_4
    move-object/from16 v19, v7

    .line 179
    .line 180
    goto :goto_5

    .line 181
    :cond_5
    move-object/from16 v19, v3

    .line 182
    .line 183
    :goto_5
    sget-object v1, LL/c;->WatchdogPeriod:LL/c;

    .line 184
    .line 185
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-interface {v0, v1}, Lc4/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 190
    .line 191
    .line 192
    move-result-object v20

    .line 193
    sget-object v1, LL/c;->WatchdogEnabled:LL/c;

    .line 194
    .line 195
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 200
    .line 201
    .line 202
    move-result-object v21

    .line 203
    sget-object v1, LL/c;->LanguageCode:LL/c;

    .line 204
    .line 205
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v22

    .line 213
    sget-object v1, LL/c;->AutoUpdatePeriod:LL/c;

    .line 214
    .line 215
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v1

    .line 219
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    if-eqz v1, :cond_8

    .line 224
    .line 225
    invoke-static {}, Lcom/adguard/android/storage/AutoUpdatePeriod;->values()[Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 226
    .line 227
    .line 228
    move-result-object v4

    .line 229
    array-length v5, v4

    .line 230
    move v6, v2

    .line 231
    :goto_6
    if-ge v6, v5, :cond_7

    .line 232
    .line 233
    aget-object v7, v4, v6

    .line 234
    .line 235
    invoke-virtual {v7}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v8

    .line 239
    invoke-static {v8, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v8

    .line 243
    if-eqz v8, :cond_6

    .line 244
    .line 245
    goto :goto_7

    .line 246
    :cond_6
    add-int/lit8 v6, v6, 0x1

    .line 247
    .line 248
    goto :goto_6

    .line 249
    :cond_7
    move-object v7, v3

    .line 250
    :goto_7
    move-object/from16 v23, v7

    .line 251
    .line 252
    goto :goto_8

    .line 253
    :cond_8
    move-object/from16 v23, v3

    .line 254
    .line 255
    :goto_8
    sget-object v1, LL/c;->UpdateChannel:LL/c;

    .line 256
    .line 257
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    if-eqz v1, :cond_b

    .line 266
    .line 267
    invoke-static {}, Lcom/adguard/android/storage/UpdateChannel;->values()[Lcom/adguard/android/storage/UpdateChannel;

    .line 268
    .line 269
    .line 270
    move-result-object v4

    .line 271
    array-length v5, v4

    .line 272
    move v6, v2

    .line 273
    :goto_9
    if-ge v6, v5, :cond_a

    .line 274
    .line 275
    aget-object v7, v4, v6

    .line 276
    .line 277
    invoke-virtual {v7}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v8

    .line 281
    invoke-static {v8, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v8

    .line 285
    if-eqz v8, :cond_9

    .line 286
    .line 287
    goto :goto_a

    .line 288
    :cond_9
    add-int/lit8 v6, v6, 0x1

    .line 289
    .line 290
    goto :goto_9

    .line 291
    :cond_a
    move-object v7, v3

    .line 292
    :goto_a
    move-object/from16 v24, v7

    .line 293
    .line 294
    goto :goto_b

    .line 295
    :cond_b
    move-object/from16 v24, v3

    .line 296
    .line 297
    :goto_b
    sget-object v1, LL/c;->AutoUpdateEnabled:LL/c;

    .line 298
    .line 299
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v1

    .line 303
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 304
    .line 305
    .line 306
    move-result-object v25

    .line 307
    sget-object v1, LL/c;->UpdateNotificationShowsCount:LL/c;

    .line 308
    .line 309
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    invoke-interface {v0, v1}, Lc4/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 314
    .line 315
    .line 316
    move-result-object v26

    .line 317
    sget-object v1, LL/c;->UpdateOnlyViaWiFi:LL/c;

    .line 318
    .line 319
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v1

    .line 323
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 324
    .line 325
    .line 326
    move-result-object v27

    .line 327
    sget-object v1, LL/c;->UseSimplifiedUiMode:LL/c;

    .line 328
    .line 329
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v1

    .line 333
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 334
    .line 335
    .line 336
    move-result-object v28

    .line 337
    sget-object v1, LL/c;->PauseProtectionDuration:LL/c;

    .line 338
    .line 339
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v0

    .line 347
    if-eqz v0, :cond_d

    .line 348
    .line 349
    invoke-static {}, Lcom/adguard/android/management/protection/PauseDuration;->values()[Lcom/adguard/android/management/protection/PauseDuration;

    .line 350
    .line 351
    .line 352
    move-result-object v1

    .line 353
    array-length v4, v1

    .line 354
    :goto_c
    if-ge v2, v4, :cond_d

    .line 355
    .line 356
    aget-object v5, v1, v2

    .line 357
    .line 358
    invoke-virtual {v5}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v6

    .line 362
    invoke-static {v6, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 363
    .line 364
    .line 365
    move-result v6

    .line 366
    if-eqz v6, :cond_c

    .line 367
    .line 368
    move-object v3, v5

    .line 369
    goto :goto_d

    .line 370
    :cond_c
    add-int/lit8 v2, v2, 0x1

    .line 371
    .line 372
    goto :goto_c

    .line 373
    :cond_d
    :goto_d
    move-object/from16 v29, v3

    .line 374
    .line 375
    new-instance v0, Lg0/a;

    .line 376
    .line 377
    move-object v8, v0

    .line 378
    invoke-direct/range {v8 .. v29}, Lg0/a;-><init>(Lcom/adguard/android/storage/LogLevel;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/storage/Theme;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lcom/adguard/android/storage/AutoUpdatePeriod;Lcom/adguard/android/storage/UpdateChannel;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/management/protection/PauseDuration;)V

    .line 379
    .line 380
    .line 381
    return-object v0
.end method

.method public final c()Lg0/a;
    .locals 23

    .line 1
    new-instance v22, Lg0/a;

    .line 2
    .line 3
    move-object/from16 v0, v22

    .line 4
    .line 5
    const/16 v20, 0x0

    .line 6
    .line 7
    const/16 v21, 0x0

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
    const/16 v17, 0x0

    .line 27
    .line 28
    const/16 v18, 0x0

    .line 29
    .line 30
    const/16 v19, 0x0

    .line 31
    .line 32
    invoke-direct/range {v0 .. v21}, Lg0/a;-><init>(Lcom/adguard/android/storage/LogLevel;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/storage/Theme;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lcom/adguard/android/storage/AutoUpdatePeriod;Lcom/adguard/android/storage/UpdateChannel;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/management/protection/PauseDuration;)V

    .line 33
    .line 34
    .line 35
    return-object v22
.end method
