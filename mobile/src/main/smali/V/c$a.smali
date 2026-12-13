.class public final LV/c$a;
.super Ljava/lang/Object;
.source "FilteringSettingsImpExData.kt"

# interfaces
.implements LX3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LV/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LX3/a<",
        "LV/c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "LV/c$a;",
        "LX3/a;",
        "LV/c;",
        "<init>",
        "()V",
        "c",
        "()LV/c;",
        "Lc4/a;",
        "view",
        "b",
        "(Lc4/a;)LV/c;",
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
    invoke-direct {p0}, LV/c$a;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lc4/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LV/c$a;->b(Lc4/a;)LV/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Lc4/a;)LV/c;
    .locals 47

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
    sget-object v1, LL/c;->AdBlockingEnabled:LL/c;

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
    sget-object v1, LL/c;->AnnoyancesBlockingEnabled:LL/c;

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
    sget-object v1, LL/c;->BrowsingSecurityEnabled:LL/c;

    .line 30
    .line 31
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    sget-object v1, LL/c;->LanguageSpecificAdBlockingEnabled:LL/c;

    .line 40
    .line 41
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    sget-object v1, LL/c;->StealthModeEnabled:LL/c;

    .line 50
    .line 51
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    sget-object v1, LL/c;->SelfDestructingFirstPartyCookie:LL/c;

    .line 60
    .line 61
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    sget-object v1, LL/c;->FirstPartyCookieValue:LL/c;

    .line 70
    .line 71
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-interface {v0, v1}, Lc4/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object v9

    .line 79
    sget-object v1, LL/c;->SelfDestructingThirdPartyCookie:LL/c;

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
    move-result-object v10

    .line 89
    sget-object v1, LL/c;->ThirdPartyCookieValue:LL/c;

    .line 90
    .line 91
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-interface {v0, v1}, Lc4/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object v11

    .line 99
    sget-object v1, LL/c;->HideUserAgent:LL/c;

    .line 100
    .line 101
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 106
    .line 107
    .line 108
    move-result-object v12

    .line 109
    sget-object v1, LL/c;->CustomUserAgent:LL/c;

    .line 110
    .line 111
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v13

    .line 119
    sget-object v1, LL/c;->HideIpAddress:LL/c;

    .line 120
    .line 121
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 126
    .line 127
    .line 128
    move-result-object v14

    .line 129
    sget-object v1, LL/c;->CustomIpAddress:LL/c;

    .line 130
    .line 131
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v15

    .line 139
    sget-object v1, LL/c;->HideRefererFromThirdParties:LL/c;

    .line 140
    .line 141
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 146
    .line 147
    .line 148
    move-result-object v16

    .line 149
    sget-object v1, LL/c;->CustomReferer:LL/c;

    .line 150
    .line 151
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v17

    .line 159
    sget-object v1, LL/c;->BlockLocation:LL/c;

    .line 160
    .line 161
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 166
    .line 167
    .line 168
    move-result-object v18

    .line 169
    sget-object v1, LL/c;->BlockPushApi:LL/c;

    .line 170
    .line 171
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 176
    .line 177
    .line 178
    move-result-object v19

    .line 179
    sget-object v1, LL/c;->BlockWebRtc:LL/c;

    .line 180
    .line 181
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 186
    .line 187
    .line 188
    move-result-object v20

    .line 189
    sget-object v1, LL/c;->DisableThirdPartyRequestsAuthorization:LL/c;

    .line 190
    .line 191
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 196
    .line 197
    .line 198
    move-result-object v21

    .line 199
    sget-object v1, LL/c;->DisableCacheForThirdPartyRequests:LL/c;

    .line 200
    .line 201
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 206
    .line 207
    .line 208
    move-result-object v22

    .line 209
    sget-object v1, LL/c;->RemoveXClientDataHeader:LL/c;

    .line 210
    .line 211
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 216
    .line 217
    .line 218
    move-result-object v23

    .line 219
    sget-object v1, LL/c;->ProtectFromDpi:LL/c;

    .line 220
    .line 221
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 226
    .line 227
    .line 228
    move-result-object v24

    .line 229
    sget-object v1, LL/c;->ClientHelloSplitFragmentEnabled:LL/c;

    .line 230
    .line 231
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    invoke-interface {v0, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 236
    .line 237
    .line 238
    move-result-object v25

    .line 239
    sget-object v1, LL/c;->ClientHelloSplitFragmentSize:LL/c;

    .line 240
    .line 241
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    invoke-interface {v0, v1}, Lc4/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 246
    .line 247
    .line 248
    move-result-object v26

    .line 249
    sget-object v1, LL/c;->ClientHelloSplitStrategy:LL/c;

    .line 250
    .line 251
    invoke-virtual {v1}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v1

    .line 255
    invoke-interface {v0, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    if-eqz v1, :cond_6

    .line 260
    .line 261
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 262
    .line 263
    .line 264
    move-result v27

    .line 265
    sparse-switch v27, :sswitch_data_0

    .line 266
    .line 267
    .line 268
    goto :goto_0

    .line 269
    :sswitch_0
    const-string v2, "TcpFixed"

    .line 270
    .line 271
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    move-result v1

    .line 275
    if-nez v1, :cond_0

    .line 276
    .line 277
    goto :goto_0

    .line 278
    :cond_0
    sget-object v1, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;->TcpFixed:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

    .line 279
    .line 280
    goto :goto_2

    .line 281
    :sswitch_1
    const-string v2, "SniStart"

    .line 282
    .line 283
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    move-result v1

    .line 287
    if-nez v1, :cond_1

    .line 288
    .line 289
    goto :goto_0

    .line 290
    :cond_1
    sget-object v1, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;->SniStart:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

    .line 291
    .line 292
    goto :goto_2

    .line 293
    :sswitch_2
    const-string v2, "Fixed"

    .line 294
    .line 295
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    move-result v1

    .line 299
    if-nez v1, :cond_2

    .line 300
    .line 301
    goto :goto_0

    .line 302
    :cond_2
    sget-object v1, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;->Fixed:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

    .line 303
    .line 304
    goto :goto_2

    .line 305
    :sswitch_3
    const-string v2, "SniRandom"

    .line 306
    .line 307
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    move-result v1

    .line 311
    if-nez v1, :cond_3

    .line 312
    .line 313
    goto :goto_0

    .line 314
    :cond_3
    sget-object v1, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;->SniRandom:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

    .line 315
    .line 316
    goto :goto_2

    .line 317
    :sswitch_4
    const-string v2, "SniMiddle"

    .line 318
    .line 319
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result v1

    .line 323
    if-nez v1, :cond_4

    .line 324
    .line 325
    goto :goto_0

    .line 326
    :cond_4
    sget-object v1, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;->SniMiddle:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

    .line 327
    .line 328
    goto :goto_2

    .line 329
    :sswitch_5
    const-string v2, "SniEnd"

    .line 330
    .line 331
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    move-result v1

    .line 335
    if-nez v1, :cond_5

    .line 336
    .line 337
    :goto_0
    goto :goto_1

    .line 338
    :cond_5
    sget-object v1, Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;->SniEnd:Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;

    .line 339
    .line 340
    goto :goto_2

    .line 341
    :cond_6
    :goto_1
    const/4 v1, 0x0

    .line 342
    :goto_2
    sget-object v2, LL/c;->HttpSplitFragmentEnabled:LL/c;

    .line 343
    .line 344
    invoke-virtual {v2}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v2

    .line 348
    invoke-interface {v0, v2}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 349
    .line 350
    .line 351
    move-result-object v28

    .line 352
    sget-object v2, LL/c;->HttpSplitFragmentSize:LL/c;

    .line 353
    .line 354
    invoke-virtual {v2}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v2

    .line 358
    invoke-interface {v0, v2}, Lc4/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 359
    .line 360
    .line 361
    move-result-object v29

    .line 362
    sget-object v2, LL/c;->SplitDelayMs:LL/c;

    .line 363
    .line 364
    invoke-virtual {v2}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v2

    .line 368
    invoke-interface {v0, v2}, Lc4/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 369
    .line 370
    .line 371
    move-result-object v30

    .line 372
    sget-object v2, LL/c;->HttpSpaceJuggling:LL/c;

    .line 373
    .line 374
    invoke-virtual {v2}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v2

    .line 378
    invoke-interface {v0, v2}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 379
    .line 380
    .line 381
    move-result-object v31

    .line 382
    sget-object v2, LL/c;->IncreaseFirstPacketSize:LL/c;

    .line 383
    .line 384
    invoke-virtual {v2}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v2

    .line 388
    invoke-interface {v0, v2}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 389
    .line 390
    .line 391
    move-result-object v32

    .line 392
    sget-object v2, LL/c;->SendDoNotTrackSignals:LL/c;

    .line 393
    .line 394
    invoke-virtual {v2}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object v2

    .line 398
    invoke-interface {v0, v2}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 399
    .line 400
    .line 401
    move-result-object v33

    .line 402
    sget-object v2, LL/c;->HideSearchQuery:LL/c;

    .line 403
    .line 404
    invoke-virtual {v2}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v2

    .line 408
    invoke-interface {v0, v2}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 409
    .line 410
    .line 411
    move-result-object v34

    .line 412
    sget-object v2, LL/c;->WriteHar:LL/c;

    .line 413
    .line 414
    invoke-virtual {v2}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v2

    .line 418
    invoke-interface {v0, v2}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 419
    .line 420
    .line 421
    move-result-object v35

    .line 422
    sget-object v2, LL/c;->AdBlockingPermissionsList:LL/c;

    .line 423
    .line 424
    invoke-virtual {v2}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v2

    .line 428
    sget-object v36, Lb4/d;->j:Lb4/d$a;

    .line 429
    .line 430
    move-object/from16 v37, v1

    .line 431
    .line 432
    invoke-virtual/range {v36 .. v36}, Lb4/d$a;->a()LX3/a;

    .line 433
    .line 434
    .line 435
    move-result-object v1

    .line 436
    invoke-interface {v0, v2, v1}, Lc4/a;->q(Ljava/lang/String;LX3/a;)Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object v1

    .line 440
    check-cast v1, Ljava/util/Map;

    .line 441
    .line 442
    sget-object v2, LL/c;->TrafficFilteringPermissionsList:LL/c;

    .line 443
    .line 444
    invoke-virtual {v2}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object v2

    .line 448
    move-object/from16 v38, v1

    .line 449
    .line 450
    invoke-virtual/range {v36 .. v36}, Lb4/d$a;->a()LX3/a;

    .line 451
    .line 452
    .line 453
    move-result-object v1

    .line 454
    invoke-interface {v0, v2, v1}, Lc4/a;->q(Ljava/lang/String;LX3/a;)Ljava/lang/Object;

    .line 455
    .line 456
    .line 457
    move-result-object v1

    .line 458
    check-cast v1, Ljava/util/Map;

    .line 459
    .line 460
    sget-object v2, LL/c;->UserFiltersEnabled:LL/c;

    .line 461
    .line 462
    invoke-virtual {v2}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 463
    .line 464
    .line 465
    move-result-object v2

    .line 466
    invoke-interface {v0, v2}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 467
    .line 468
    .line 469
    move-result-object v39

    .line 470
    sget-object v2, LL/c;->AllUserRules:LL/c;

    .line 471
    .line 472
    invoke-virtual {v2}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    move-result-object v2

    .line 476
    move-object/from16 v40, v1

    .line 477
    .line 478
    sget-object v1, LV/c$a$a;->e:LV/c$a$a;

    .line 479
    .line 480
    invoke-interface {v0, v2, v1}, Lc4/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 481
    .line 482
    .line 483
    move-result-object v1

    .line 484
    if-eqz v1, :cond_7

    .line 485
    .line 486
    invoke-static {v1}, Lf7/q;->i0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 487
    .line 488
    .line 489
    move-result-object v1

    .line 490
    goto :goto_3

    .line 491
    :cond_7
    const/4 v1, 0x0

    .line 492
    :goto_3
    sget-object v2, LL/c;->DisabledUserRules:LL/c;

    .line 493
    .line 494
    invoke-virtual {v2}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 495
    .line 496
    .line 497
    move-result-object v2

    .line 498
    move-object/from16 v46, v1

    .line 499
    .line 500
    sget-object v1, LV/c$a$b;->e:LV/c$a$b;

    .line 501
    .line 502
    invoke-interface {v0, v2, v1}, Lc4/a;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 503
    .line 504
    .line 505
    move-result-object v1

    .line 506
    if-eqz v1, :cond_8

    .line 507
    .line 508
    invoke-static {v1}, Lf7/q;->i0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 509
    .line 510
    .line 511
    move-result-object v1

    .line 512
    goto :goto_4

    .line 513
    :cond_8
    const/4 v1, 0x0

    .line 514
    :goto_4
    sget-object v2, LL/c;->AllowListEnabled:LL/c;

    .line 515
    .line 516
    invoke-virtual {v2}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 517
    .line 518
    .line 519
    move-result-object v2

    .line 520
    invoke-interface {v0, v2}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 521
    .line 522
    .line 523
    move-result-object v41

    .line 524
    sget-object v2, LL/c;->AllAllowListRules:LL/c;

    .line 525
    .line 526
    invoke-virtual {v2}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 527
    .line 528
    .line 529
    move-result-object v2

    .line 530
    invoke-interface {v0, v2}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 531
    .line 532
    .line 533
    move-result-object v42

    .line 534
    sget-object v2, LL/c;->DisabledAllowListRules:LL/c;

    .line 535
    .line 536
    invoke-virtual {v2}, LL/c;->getIdentifier()Ljava/lang/String;

    .line 537
    .line 538
    .line 539
    move-result-object v2

    .line 540
    invoke-interface {v0, v2}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    move-result-object v43

    .line 544
    new-instance v0, LV/c;

    .line 545
    .line 546
    move-object v2, v0

    .line 547
    const/16 v44, 0x0

    .line 548
    .line 549
    const/16 v45, 0x0

    .line 550
    .line 551
    move-object/from16 v27, v37

    .line 552
    .line 553
    move-object/from16 v36, v38

    .line 554
    .line 555
    move-object/from16 v37, v40

    .line 556
    .line 557
    move-object/from16 v38, v39

    .line 558
    .line 559
    move-object/from16 v39, v46

    .line 560
    .line 561
    move-object/from16 v40, v1

    .line 562
    .line 563
    invoke-direct/range {v2 .. v45}, LV/c;-><init>(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 564
    .line 565
    .line 566
    return-object v0

    .line 567
    :sswitch_data_0
    .sparse-switch
        -0x6c1edf53 -> :sswitch_5
        -0xf44a77d -> :sswitch_4
        -0x7289c4f -> :sswitch_3
        0x40bf754 -> :sswitch_2
        0x20e3afb4 -> :sswitch_1
        0x4e166033 -> :sswitch_0
    .end sparse-switch
.end method

.method public final c()LV/c;
    .locals 45

    .line 1
    new-instance v44, LV/c;

    .line 2
    .line 3
    move-object/from16 v0, v44

    .line 4
    .line 5
    const/16 v42, 0x0

    .line 6
    .line 7
    const/16 v43, 0x0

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
    const/16 v20, 0x0

    .line 33
    .line 34
    const/16 v21, 0x0

    .line 35
    .line 36
    const/16 v22, 0x0

    .line 37
    .line 38
    const/16 v23, 0x0

    .line 39
    .line 40
    const/16 v24, 0x0

    .line 41
    .line 42
    const/16 v25, 0x0

    .line 43
    .line 44
    const/16 v26, 0x0

    .line 45
    .line 46
    const/16 v27, 0x0

    .line 47
    .line 48
    const/16 v28, 0x0

    .line 49
    .line 50
    const/16 v29, 0x0

    .line 51
    .line 52
    const/16 v30, 0x0

    .line 53
    .line 54
    const/16 v31, 0x0

    .line 55
    .line 56
    const/16 v32, 0x0

    .line 57
    .line 58
    const/16 v33, 0x0

    .line 59
    .line 60
    const/16 v34, 0x0

    .line 61
    .line 62
    const/16 v35, 0x0

    .line 63
    .line 64
    const/16 v36, 0x0

    .line 65
    .line 66
    const/16 v37, 0x0

    .line 67
    .line 68
    const/16 v38, 0x0

    .line 69
    .line 70
    const/16 v39, 0x0

    .line 71
    .line 72
    const/16 v40, 0x0

    .line 73
    .line 74
    const/16 v41, 0x0

    .line 75
    .line 76
    invoke-direct/range {v0 .. v43}, LV/c;-><init>(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 77
    .line 78
    .line 79
    return-object v44
.end method
