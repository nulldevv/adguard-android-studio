.class public final enum Lorg/jsoup/parser/c$v;
.super Lorg/jsoup/parser/c;
.source "HtmlTreeBuilderState.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/jsoup/parser/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4011
    name = null
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lorg/jsoup/parser/c;-><init>(Ljava/lang/String;ILorg/jsoup/parser/c$k;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method private inBodyEndTag(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z
    .locals 8

    .line 1
    invoke-virtual {p1}, Lorg/jsoup/parser/i;->d()Lorg/jsoup/parser/i$g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lorg/jsoup/parser/i$i;->D()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x1

    .line 17
    const-string v4, "br"

    .line 18
    .line 19
    const-string v5, "body"

    .line 20
    .line 21
    const/4 v6, 0x0

    .line 22
    const/4 v7, -0x1

    .line 23
    sparse-switch v2, :sswitch_data_0

    .line 24
    .line 25
    .line 26
    goto/16 :goto_0

    .line 27
    .line 28
    :sswitch_0
    const-string v2, "sarcasm"

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_0

    .line 35
    .line 36
    goto/16 :goto_0

    .line 37
    .line 38
    :cond_0
    const/16 v7, 0xf

    .line 39
    .line 40
    goto/16 :goto_0

    .line 41
    .line 42
    :sswitch_1
    const-string v2, "span"

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-nez v2, :cond_1

    .line 49
    .line 50
    goto/16 :goto_0

    .line 51
    .line 52
    :cond_1
    const/16 v7, 0xe

    .line 53
    .line 54
    goto/16 :goto_0

    .line 55
    .line 56
    :sswitch_2
    const-string v2, "html"

    .line 57
    .line 58
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-nez v2, :cond_2

    .line 63
    .line 64
    goto/16 :goto_0

    .line 65
    .line 66
    :cond_2
    const/16 v7, 0xd

    .line 67
    .line 68
    goto/16 :goto_0

    .line 69
    .line 70
    :sswitch_3
    const-string v2, "form"

    .line 71
    .line 72
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    if-nez v2, :cond_3

    .line 77
    .line 78
    goto/16 :goto_0

    .line 79
    .line 80
    :cond_3
    const/16 v7, 0xc

    .line 81
    .line 82
    goto/16 :goto_0

    .line 83
    .line 84
    :sswitch_4
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    if-nez v2, :cond_4

    .line 89
    .line 90
    goto/16 :goto_0

    .line 91
    .line 92
    :cond_4
    const/16 v7, 0xb

    .line 93
    .line 94
    goto/16 :goto_0

    .line 95
    .line 96
    :sswitch_5
    const-string v2, "li"

    .line 97
    .line 98
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    if-nez v2, :cond_5

    .line 103
    .line 104
    goto/16 :goto_0

    .line 105
    .line 106
    :cond_5
    const/16 v7, 0xa

    .line 107
    .line 108
    goto/16 :goto_0

    .line 109
    .line 110
    :sswitch_6
    const-string v2, "h6"

    .line 111
    .line 112
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    if-nez v2, :cond_6

    .line 117
    .line 118
    goto/16 :goto_0

    .line 119
    .line 120
    :cond_6
    const/16 v7, 0x9

    .line 121
    .line 122
    goto/16 :goto_0

    .line 123
    .line 124
    :sswitch_7
    const-string v2, "h5"

    .line 125
    .line 126
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    if-nez v2, :cond_7

    .line 131
    .line 132
    goto/16 :goto_0

    .line 133
    .line 134
    :cond_7
    const/16 v7, 0x8

    .line 135
    .line 136
    goto/16 :goto_0

    .line 137
    .line 138
    :sswitch_8
    const-string v2, "h4"

    .line 139
    .line 140
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    if-nez v2, :cond_8

    .line 145
    .line 146
    goto :goto_0

    .line 147
    :cond_8
    const/4 v7, 0x7

    .line 148
    goto :goto_0

    .line 149
    :sswitch_9
    const-string v2, "h3"

    .line 150
    .line 151
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    if-nez v2, :cond_9

    .line 156
    .line 157
    goto :goto_0

    .line 158
    :cond_9
    const/4 v7, 0x6

    .line 159
    goto :goto_0

    .line 160
    :sswitch_a
    const-string v2, "h2"

    .line 161
    .line 162
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v2

    .line 166
    if-nez v2, :cond_a

    .line 167
    .line 168
    goto :goto_0

    .line 169
    :cond_a
    const/4 v7, 0x5

    .line 170
    goto :goto_0

    .line 171
    :sswitch_b
    const-string v2, "h1"

    .line 172
    .line 173
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v2

    .line 177
    if-nez v2, :cond_b

    .line 178
    .line 179
    goto :goto_0

    .line 180
    :cond_b
    const/4 v7, 0x4

    .line 181
    goto :goto_0

    .line 182
    :sswitch_c
    const-string v2, "dt"

    .line 183
    .line 184
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v2

    .line 188
    if-nez v2, :cond_c

    .line 189
    .line 190
    goto :goto_0

    .line 191
    :cond_c
    const/4 v7, 0x3

    .line 192
    goto :goto_0

    .line 193
    :sswitch_d
    const-string v2, "dd"

    .line 194
    .line 195
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v2

    .line 199
    if-nez v2, :cond_d

    .line 200
    .line 201
    goto :goto_0

    .line 202
    :cond_d
    const/4 v7, 0x2

    .line 203
    goto :goto_0

    .line 204
    :sswitch_e
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v2

    .line 208
    if-nez v2, :cond_e

    .line 209
    .line 210
    goto :goto_0

    .line 211
    :cond_e
    move v7, v3

    .line 212
    goto :goto_0

    .line 213
    :sswitch_f
    const-string v2, "p"

    .line 214
    .line 215
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    move-result v2

    .line 219
    if-nez v2, :cond_f

    .line 220
    .line 221
    goto :goto_0

    .line 222
    :cond_f
    move v7, v6

    .line 223
    :goto_0
    packed-switch v7, :pswitch_data_0

    .line 224
    .line 225
    .line 226
    sget-object v0, Lorg/jsoup/parser/c$y;->s:[Ljava/lang/String;

    .line 227
    .line 228
    invoke-static {v1, v0}, Lk9/c;->d(Ljava/lang/String;[Ljava/lang/String;)Z

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    if-eqz v0, :cond_10

    .line 233
    .line 234
    invoke-direct {p0, p1, p2}, Lorg/jsoup/parser/c$v;->inBodyEndTagAdoption(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z

    .line 235
    .line 236
    .line 237
    move-result p1

    .line 238
    return p1

    .line 239
    :cond_10
    sget-object v0, Lorg/jsoup/parser/c$y;->r:[Ljava/lang/String;

    .line 240
    .line 241
    invoke-static {v1, v0}, Lk9/c;->d(Ljava/lang/String;[Ljava/lang/String;)Z

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    if-eqz v0, :cond_13

    .line 246
    .line 247
    invoke-virtual {p2, v1}, Lorg/jsoup/parser/b;->F(Ljava/lang/String;)Z

    .line 248
    .line 249
    .line 250
    move-result p1

    .line 251
    if-nez p1, :cond_11

    .line 252
    .line 253
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 254
    .line 255
    .line 256
    return v6

    .line 257
    :cond_11
    invoke-virtual {p2}, Lorg/jsoup/parser/b;->t()V

    .line 258
    .line 259
    .line 260
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->a()Ll9/h;

    .line 261
    .line 262
    .line 263
    move-result-object p1

    .line 264
    invoke-virtual {p1}, Ll9/h;->v0()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object p1

    .line 268
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    move-result p1

    .line 272
    if-nez p1, :cond_12

    .line 273
    .line 274
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 275
    .line 276
    .line 277
    :cond_12
    invoke-virtual {p2, v1}, Lorg/jsoup/parser/b;->l0(Ljava/lang/String;)Ll9/h;

    .line 278
    .line 279
    .line 280
    goto/16 :goto_2

    .line 281
    .line 282
    :cond_13
    sget-object v0, Lorg/jsoup/parser/c$y;->m:[Ljava/lang/String;

    .line 283
    .line 284
    invoke-static {v1, v0}, Lk9/c;->d(Ljava/lang/String;[Ljava/lang/String;)Z

    .line 285
    .line 286
    .line 287
    move-result v0

    .line 288
    if-eqz v0, :cond_16

    .line 289
    .line 290
    const-string p1, "name"

    .line 291
    .line 292
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/b;->F(Ljava/lang/String;)Z

    .line 293
    .line 294
    .line 295
    move-result p1

    .line 296
    if-nez p1, :cond_23

    .line 297
    .line 298
    invoke-virtual {p2, v1}, Lorg/jsoup/parser/b;->F(Ljava/lang/String;)Z

    .line 299
    .line 300
    .line 301
    move-result p1

    .line 302
    if-nez p1, :cond_14

    .line 303
    .line 304
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 305
    .line 306
    .line 307
    return v6

    .line 308
    :cond_14
    invoke-virtual {p2}, Lorg/jsoup/parser/b;->t()V

    .line 309
    .line 310
    .line 311
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->a()Ll9/h;

    .line 312
    .line 313
    .line 314
    move-result-object p1

    .line 315
    invoke-virtual {p1}, Ll9/h;->v0()Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object p1

    .line 319
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result p1

    .line 323
    if-nez p1, :cond_15

    .line 324
    .line 325
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 326
    .line 327
    .line 328
    :cond_15
    invoke-virtual {p2, v1}, Lorg/jsoup/parser/b;->l0(Ljava/lang/String;)Ll9/h;

    .line 329
    .line 330
    .line 331
    invoke-virtual {p2}, Lorg/jsoup/parser/b;->l()V

    .line 332
    .line 333
    .line 334
    goto/16 :goto_2

    .line 335
    .line 336
    :cond_16
    invoke-virtual {p0, p1, p2}, Lorg/jsoup/parser/c$v;->anyOtherEndTag(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z

    .line 337
    .line 338
    .line 339
    move-result p1

    .line 340
    return p1

    .line 341
    :pswitch_0
    invoke-virtual {p0, p1, p2}, Lorg/jsoup/parser/c$v;->anyOtherEndTag(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z

    .line 342
    .line 343
    .line 344
    move-result p1

    .line 345
    return p1

    .line 346
    :pswitch_1
    invoke-virtual {p2, v5}, Lorg/jsoup/parser/m;->g(Ljava/lang/String;)Z

    .line 347
    .line 348
    .line 349
    move-result p1

    .line 350
    if-eqz p1, :cond_23

    .line 351
    .line 352
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/b;->f(Lorg/jsoup/parser/i;)Z

    .line 353
    .line 354
    .line 355
    move-result p1

    .line 356
    return p1

    .line 357
    :pswitch_2
    invoke-virtual {p2}, Lorg/jsoup/parser/b;->y()Ll9/k;

    .line 358
    .line 359
    .line 360
    move-result-object p1

    .line 361
    const/4 v0, 0x0

    .line 362
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/b;->y0(Ll9/k;)V

    .line 363
    .line 364
    .line 365
    if-eqz p1, :cond_19

    .line 366
    .line 367
    invoke-virtual {p2, v1}, Lorg/jsoup/parser/b;->F(Ljava/lang/String;)Z

    .line 368
    .line 369
    .line 370
    move-result v0

    .line 371
    if-nez v0, :cond_17

    .line 372
    .line 373
    goto :goto_1

    .line 374
    :cond_17
    invoke-virtual {p2}, Lorg/jsoup/parser/b;->t()V

    .line 375
    .line 376
    .line 377
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->a()Ll9/h;

    .line 378
    .line 379
    .line 380
    move-result-object v0

    .line 381
    invoke-virtual {v0}, Ll9/h;->v0()Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 386
    .line 387
    .line 388
    move-result v0

    .line 389
    if-nez v0, :cond_18

    .line 390
    .line 391
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 392
    .line 393
    .line 394
    :cond_18
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/b;->s0(Ll9/h;)Z

    .line 395
    .line 396
    .line 397
    goto/16 :goto_2

    .line 398
    .line 399
    :cond_19
    :goto_1
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 400
    .line 401
    .line 402
    return v6

    .line 403
    :pswitch_3
    invoke-virtual {p2, v5}, Lorg/jsoup/parser/b;->F(Ljava/lang/String;)Z

    .line 404
    .line 405
    .line 406
    move-result p1

    .line 407
    if-nez p1, :cond_1a

    .line 408
    .line 409
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 410
    .line 411
    .line 412
    return v6

    .line 413
    :cond_1a
    sget-object p1, Lorg/jsoup/parser/c;->AfterBody:Lorg/jsoup/parser/c;

    .line 414
    .line 415
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/b;->C0(Lorg/jsoup/parser/c;)V

    .line 416
    .line 417
    .line 418
    goto/16 :goto_2

    .line 419
    .line 420
    :pswitch_4
    invoke-virtual {p2, v1}, Lorg/jsoup/parser/b;->E(Ljava/lang/String;)Z

    .line 421
    .line 422
    .line 423
    move-result p1

    .line 424
    if-nez p1, :cond_1b

    .line 425
    .line 426
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 427
    .line 428
    .line 429
    return v6

    .line 430
    :cond_1b
    invoke-virtual {p2, v1}, Lorg/jsoup/parser/b;->u(Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->a()Ll9/h;

    .line 434
    .line 435
    .line 436
    move-result-object p1

    .line 437
    invoke-virtual {p1}, Ll9/h;->v0()Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object p1

    .line 441
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 442
    .line 443
    .line 444
    move-result p1

    .line 445
    if-nez p1, :cond_1c

    .line 446
    .line 447
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 448
    .line 449
    .line 450
    :cond_1c
    invoke-virtual {p2, v1}, Lorg/jsoup/parser/b;->l0(Ljava/lang/String;)Ll9/h;

    .line 451
    .line 452
    .line 453
    goto/16 :goto_2

    .line 454
    .line 455
    :pswitch_5
    sget-object p1, Lorg/jsoup/parser/c$y;->i:[Ljava/lang/String;

    .line 456
    .line 457
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/b;->H([Ljava/lang/String;)Z

    .line 458
    .line 459
    .line 460
    move-result v0

    .line 461
    if-nez v0, :cond_1d

    .line 462
    .line 463
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 464
    .line 465
    .line 466
    return v6

    .line 467
    :cond_1d
    invoke-virtual {p2, v1}, Lorg/jsoup/parser/b;->u(Ljava/lang/String;)V

    .line 468
    .line 469
    .line 470
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->a()Ll9/h;

    .line 471
    .line 472
    .line 473
    move-result-object v0

    .line 474
    invoke-virtual {v0}, Ll9/h;->v0()Ljava/lang/String;

    .line 475
    .line 476
    .line 477
    move-result-object v0

    .line 478
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 479
    .line 480
    .line 481
    move-result v0

    .line 482
    if-nez v0, :cond_1e

    .line 483
    .line 484
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 485
    .line 486
    .line 487
    :cond_1e
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/b;->m0([Ljava/lang/String;)V

    .line 488
    .line 489
    .line 490
    goto :goto_2

    .line 491
    :pswitch_6
    invoke-virtual {p2, v1}, Lorg/jsoup/parser/b;->F(Ljava/lang/String;)Z

    .line 492
    .line 493
    .line 494
    move-result p1

    .line 495
    if-nez p1, :cond_1f

    .line 496
    .line 497
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 498
    .line 499
    .line 500
    return v6

    .line 501
    :cond_1f
    invoke-virtual {p2, v1}, Lorg/jsoup/parser/b;->u(Ljava/lang/String;)V

    .line 502
    .line 503
    .line 504
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->a()Ll9/h;

    .line 505
    .line 506
    .line 507
    move-result-object p1

    .line 508
    invoke-virtual {p1}, Ll9/h;->v0()Ljava/lang/String;

    .line 509
    .line 510
    .line 511
    move-result-object p1

    .line 512
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 513
    .line 514
    .line 515
    move-result p1

    .line 516
    if-nez p1, :cond_20

    .line 517
    .line 518
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 519
    .line 520
    .line 521
    :cond_20
    invoke-virtual {p2, v1}, Lorg/jsoup/parser/b;->l0(Ljava/lang/String;)Ll9/h;

    .line 522
    .line 523
    .line 524
    goto :goto_2

    .line 525
    :pswitch_7
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 526
    .line 527
    .line 528
    invoke-virtual {p2, v4}, Lorg/jsoup/parser/m;->h(Ljava/lang/String;)Z

    .line 529
    .line 530
    .line 531
    return v6

    .line 532
    :pswitch_8
    invoke-virtual {p2, v1}, Lorg/jsoup/parser/b;->D(Ljava/lang/String;)Z

    .line 533
    .line 534
    .line 535
    move-result p1

    .line 536
    if-nez p1, :cond_21

    .line 537
    .line 538
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 539
    .line 540
    .line 541
    invoke-virtual {p2, v1}, Lorg/jsoup/parser/m;->h(Ljava/lang/String;)Z

    .line 542
    .line 543
    .line 544
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/b;->f(Lorg/jsoup/parser/i;)Z

    .line 545
    .line 546
    .line 547
    move-result p1

    .line 548
    return p1

    .line 549
    :cond_21
    invoke-virtual {p2, v1}, Lorg/jsoup/parser/b;->u(Ljava/lang/String;)V

    .line 550
    .line 551
    .line 552
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->a()Ll9/h;

    .line 553
    .line 554
    .line 555
    move-result-object p1

    .line 556
    invoke-virtual {p1}, Ll9/h;->v0()Ljava/lang/String;

    .line 557
    .line 558
    .line 559
    move-result-object p1

    .line 560
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 561
    .line 562
    .line 563
    move-result p1

    .line 564
    if-nez p1, :cond_22

    .line 565
    .line 566
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 567
    .line 568
    .line 569
    :cond_22
    invoke-virtual {p2, v1}, Lorg/jsoup/parser/b;->l0(Ljava/lang/String;)Ll9/h;

    .line 570
    .line 571
    .line 572
    :cond_23
    :goto_2
    return v3

    .line 573
    :sswitch_data_0
    .sparse-switch
        0x70 -> :sswitch_f
        0xc50 -> :sswitch_e
        0xc80 -> :sswitch_d
        0xc90 -> :sswitch_c
        0xcc9 -> :sswitch_b
        0xcca -> :sswitch_a
        0xccb -> :sswitch_9
        0xccc -> :sswitch_8
        0xccd -> :sswitch_7
        0xcce -> :sswitch_6
        0xd7d -> :sswitch_5
        0x2e39a2 -> :sswitch_4
        0x300cc4 -> :sswitch_3
        0x3107ab -> :sswitch_2
        0x35f74a -> :sswitch_1
        0x6f67a51c -> :sswitch_0
    .end sparse-switch

    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method private inBodyEndTagAdoption(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z
    .locals 13

    .line 1
    invoke-virtual {p1}, Lorg/jsoup/parser/i;->d()Lorg/jsoup/parser/i$g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lorg/jsoup/parser/i$i;->D()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p2}, Lorg/jsoup/parser/b;->C()Ljava/util/ArrayList;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x0

    .line 14
    move v3, v2

    .line 15
    :goto_0
    const/16 v4, 0x8

    .line 16
    .line 17
    const/4 v5, 0x1

    .line 18
    if-ge v3, v4, :cond_11

    .line 19
    .line 20
    invoke-virtual {p2, v0}, Lorg/jsoup/parser/b;->v(Ljava/lang/String;)Ll9/h;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    if-nez v4, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0, p1, p2}, Lorg/jsoup/parser/c$v;->anyOtherEndTag(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    return p1

    .line 31
    :cond_0
    invoke-virtual {p2, v4}, Lorg/jsoup/parser/b;->h0(Ll9/h;)Z

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    if-nez v6, :cond_1

    .line 36
    .line 37
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, v4}, Lorg/jsoup/parser/b;->r0(Ll9/h;)V

    .line 41
    .line 42
    .line 43
    return v5

    .line 44
    :cond_1
    invoke-virtual {v4}, Ll9/h;->v0()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v6

    .line 48
    invoke-virtual {p2, v6}, Lorg/jsoup/parser/b;->F(Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    if-nez v6, :cond_2

    .line 53
    .line 54
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 55
    .line 56
    .line 57
    return v2

    .line 58
    :cond_2
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->a()Ll9/h;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    if-eq v6, v4, :cond_3

    .line 63
    .line 64
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 65
    .line 66
    .line 67
    :cond_3
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    const/4 v7, 0x0

    .line 72
    move v8, v2

    .line 73
    move v9, v8

    .line 74
    move-object v10, v7

    .line 75
    :goto_1
    if-ge v8, v6, :cond_6

    .line 76
    .line 77
    const/16 v11, 0x40

    .line 78
    .line 79
    if-ge v8, v11, :cond_6

    .line 80
    .line 81
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v11

    .line 85
    check-cast v11, Ll9/h;

    .line 86
    .line 87
    if-ne v11, v4, :cond_4

    .line 88
    .line 89
    add-int/lit8 v9, v8, -0x1

    .line 90
    .line 91
    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v9

    .line 95
    move-object v10, v9

    .line 96
    check-cast v10, Ll9/h;

    .line 97
    .line 98
    move v9, v5

    .line 99
    goto :goto_2

    .line 100
    :cond_4
    if-eqz v9, :cond_5

    .line 101
    .line 102
    invoke-virtual {p2, v11}, Lorg/jsoup/parser/b;->c0(Ll9/h;)Z

    .line 103
    .line 104
    .line 105
    move-result v12

    .line 106
    if-eqz v12, :cond_5

    .line 107
    .line 108
    move-object v7, v11

    .line 109
    goto :goto_3

    .line 110
    :cond_5
    :goto_2
    add-int/lit8 v8, v8, 0x1

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_6
    :goto_3
    if-nez v7, :cond_7

    .line 114
    .line 115
    invoke-virtual {v4}, Ll9/h;->v0()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/b;->l0(Ljava/lang/String;)Ll9/h;

    .line 120
    .line 121
    .line 122
    invoke-virtual {p2, v4}, Lorg/jsoup/parser/b;->r0(Ll9/h;)V

    .line 123
    .line 124
    .line 125
    return v5

    .line 126
    :cond_7
    move v5, v2

    .line 127
    move-object v6, v7

    .line 128
    move-object v8, v6

    .line 129
    :goto_4
    const/4 v9, 0x3

    .line 130
    if-ge v5, v9, :cond_c

    .line 131
    .line 132
    invoke-virtual {p2, v6}, Lorg/jsoup/parser/b;->h0(Ll9/h;)Z

    .line 133
    .line 134
    .line 135
    move-result v9

    .line 136
    if-eqz v9, :cond_8

    .line 137
    .line 138
    invoke-virtual {p2, v6}, Lorg/jsoup/parser/b;->k(Ll9/h;)Ll9/h;

    .line 139
    .line 140
    .line 141
    move-result-object v6

    .line 142
    :cond_8
    invoke-virtual {p2, v6}, Lorg/jsoup/parser/b;->a0(Ll9/h;)Z

    .line 143
    .line 144
    .line 145
    move-result v9

    .line 146
    if-nez v9, :cond_9

    .line 147
    .line 148
    invoke-virtual {p2, v6}, Lorg/jsoup/parser/b;->s0(Ll9/h;)Z

    .line 149
    .line 150
    .line 151
    goto :goto_5

    .line 152
    :cond_9
    if-ne v6, v4, :cond_a

    .line 153
    .line 154
    goto :goto_6

    .line 155
    :cond_a
    new-instance v9, Ll9/h;

    .line 156
    .line 157
    invoke-virtual {v6}, Ll9/h;->u()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v11

    .line 161
    sget-object v12, Lorg/jsoup/parser/f;->d:Lorg/jsoup/parser/f;

    .line 162
    .line 163
    invoke-static {v11, v12}, Lorg/jsoup/parser/h;->o(Ljava/lang/String;Lorg/jsoup/parser/f;)Lorg/jsoup/parser/h;

    .line 164
    .line 165
    .line 166
    move-result-object v11

    .line 167
    invoke-virtual {p2}, Lorg/jsoup/parser/b;->w()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v12

    .line 171
    invoke-direct {v9, v11, v12}, Ll9/h;-><init>(Lorg/jsoup/parser/h;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {p2, v6, v9}, Lorg/jsoup/parser/b;->u0(Ll9/h;Ll9/h;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {p2, v6, v9}, Lorg/jsoup/parser/b;->w0(Ll9/h;Ll9/h;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v8}, Ll9/h;->y0()Ll9/h;

    .line 181
    .line 182
    .line 183
    move-result-object v6

    .line 184
    if-eqz v6, :cond_b

    .line 185
    .line 186
    invoke-virtual {v8}, Ll9/m;->F()V

    .line 187
    .line 188
    .line 189
    :cond_b
    invoke-virtual {v9, v8}, Ll9/h;->T(Ll9/m;)Ll9/h;

    .line 190
    .line 191
    .line 192
    move-object v6, v9

    .line 193
    move-object v8, v6

    .line 194
    :goto_5
    add-int/lit8 v5, v5, 0x1

    .line 195
    .line 196
    goto :goto_4

    .line 197
    :cond_c
    :goto_6
    invoke-virtual {v10}, Ll9/h;->v0()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v5

    .line 201
    sget-object v6, Lorg/jsoup/parser/c$y;->t:[Ljava/lang/String;

    .line 202
    .line 203
    invoke-static {v5, v6}, Lk9/c;->d(Ljava/lang/String;[Ljava/lang/String;)Z

    .line 204
    .line 205
    .line 206
    move-result v5

    .line 207
    if-eqz v5, :cond_e

    .line 208
    .line 209
    invoke-virtual {v8}, Ll9/h;->y0()Ll9/h;

    .line 210
    .line 211
    .line 212
    move-result-object v5

    .line 213
    if-eqz v5, :cond_d

    .line 214
    .line 215
    invoke-virtual {v8}, Ll9/m;->F()V

    .line 216
    .line 217
    .line 218
    :cond_d
    invoke-virtual {p2, v8}, Lorg/jsoup/parser/b;->S(Ll9/m;)V

    .line 219
    .line 220
    .line 221
    goto :goto_7

    .line 222
    :cond_e
    invoke-virtual {v8}, Ll9/h;->y0()Ll9/h;

    .line 223
    .line 224
    .line 225
    move-result-object v5

    .line 226
    if-eqz v5, :cond_f

    .line 227
    .line 228
    invoke-virtual {v8}, Ll9/m;->F()V

    .line 229
    .line 230
    .line 231
    :cond_f
    invoke-virtual {v10, v8}, Ll9/h;->T(Ll9/m;)Ll9/h;

    .line 232
    .line 233
    .line 234
    :goto_7
    new-instance v5, Ll9/h;

    .line 235
    .line 236
    invoke-virtual {v4}, Ll9/h;->H0()Lorg/jsoup/parser/h;

    .line 237
    .line 238
    .line 239
    move-result-object v6

    .line 240
    invoke-virtual {p2}, Lorg/jsoup/parser/b;->w()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v8

    .line 244
    invoke-direct {v5, v6, v8}, Ll9/h;-><init>(Lorg/jsoup/parser/h;Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v5}, Ll9/h;->e()Ll9/b;

    .line 248
    .line 249
    .line 250
    move-result-object v6

    .line 251
    invoke-virtual {v4}, Ll9/h;->e()Ll9/b;

    .line 252
    .line 253
    .line 254
    move-result-object v8

    .line 255
    invoke-virtual {v6, v8}, Ll9/b;->e(Ll9/b;)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v7}, Ll9/m;->j()Ljava/util/List;

    .line 259
    .line 260
    .line 261
    move-result-object v6

    .line 262
    new-array v8, v2, [Ll9/m;

    .line 263
    .line 264
    invoke-interface {v6, v8}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v6

    .line 268
    check-cast v6, [Ll9/m;

    .line 269
    .line 270
    array-length v8, v6

    .line 271
    move v9, v2

    .line 272
    :goto_8
    if-ge v9, v8, :cond_10

    .line 273
    .line 274
    aget-object v10, v6, v9

    .line 275
    .line 276
    invoke-virtual {v5, v10}, Ll9/h;->T(Ll9/m;)Ll9/h;

    .line 277
    .line 278
    .line 279
    add-int/lit8 v9, v9, 0x1

    .line 280
    .line 281
    goto :goto_8

    .line 282
    :cond_10
    invoke-virtual {v7, v5}, Ll9/h;->T(Ll9/m;)Ll9/h;

    .line 283
    .line 284
    .line 285
    invoke-virtual {p2, v4}, Lorg/jsoup/parser/b;->r0(Ll9/h;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {p2, v4}, Lorg/jsoup/parser/b;->s0(Ll9/h;)Z

    .line 289
    .line 290
    .line 291
    invoke-virtual {p2, v7, v5}, Lorg/jsoup/parser/b;->V(Ll9/h;Ll9/h;)V

    .line 292
    .line 293
    .line 294
    add-int/lit8 v3, v3, 0x1

    .line 295
    .line 296
    goto/16 :goto_0

    .line 297
    .line 298
    :cond_11
    return v5
.end method

.method private inBodyStartTag(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    .line 1
    invoke-virtual/range {p1 .. p1}, Lorg/jsoup/parser/i;->e()Lorg/jsoup/parser/i$h;

    move-result-object v2

    .line 2
    invoke-virtual {v2}, Lorg/jsoup/parser/i$i;->D()Ljava/lang/String;

    move-result-object v3

    .line 3
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v4

    const-string v5, "isindex"

    const-string v6, "input"

    const-string v7, "svg"

    const-string v8, "nobr"

    const-string v9, "form"

    const-string v10, "body"

    const-string v11, "li"

    const-string v12, "hr"

    const-string v13, "option"

    const-string v15, "button"

    const-string v14, "a"

    const/4 v0, 0x0

    const/16 v16, -0x1

    sparse-switch v4, :sswitch_data_0

    goto/16 :goto_1

    :sswitch_0
    const-string v4, "noembed"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_0

    goto/16 :goto_1

    :cond_0
    const/16 v4, 0x23

    :goto_0
    move/from16 v16, v4

    goto/16 :goto_1

    :sswitch_1
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1

    goto/16 :goto_1

    :cond_1
    const/16 v4, 0x22

    goto :goto_0

    :sswitch_2
    const-string v4, "plaintext"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    goto/16 :goto_1

    :cond_2
    const/16 v4, 0x21

    goto :goto_0

    :sswitch_3
    const-string v4, "listing"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_3

    goto/16 :goto_1

    :cond_3
    const/16 v4, 0x20

    goto :goto_0

    :sswitch_4
    const-string v4, "table"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_4

    goto/16 :goto_1

    :cond_4
    const/16 v4, 0x1f

    goto :goto_0

    :sswitch_5
    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_5

    goto/16 :goto_1

    :cond_5
    const/16 v4, 0x1e

    goto :goto_0

    :sswitch_6
    const-string v4, "image"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6

    goto/16 :goto_1

    :cond_6
    const/16 v4, 0x1d

    goto :goto_0

    :sswitch_7
    const-string v4, "span"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_7

    goto/16 :goto_1

    :cond_7
    const/16 v4, 0x1c

    goto :goto_0

    :sswitch_8
    invoke-virtual {v3, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_8

    goto/16 :goto_1

    :cond_8
    const/16 v4, 0x1b

    goto :goto_0

    :sswitch_9
    const-string v4, "math"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_9

    goto/16 :goto_1

    :cond_9
    const/16 v4, 0x1a

    goto :goto_0

    :sswitch_a
    const-string v4, "html"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_a

    goto/16 :goto_1

    :cond_a
    const/16 v4, 0x19

    goto :goto_0

    :sswitch_b
    invoke-virtual {v3, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_b

    goto/16 :goto_1

    :cond_b
    const/16 v4, 0x18

    goto/16 :goto_0

    :sswitch_c
    invoke-virtual {v3, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_c

    goto/16 :goto_1

    :cond_c
    const/16 v4, 0x17

    goto/16 :goto_0

    :sswitch_d
    const-string v4, "xmp"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_d

    goto/16 :goto_1

    :cond_d
    const/16 v4, 0x16

    goto/16 :goto_0

    :sswitch_e
    invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_e

    goto/16 :goto_1

    :cond_e
    const/16 v4, 0x15

    goto/16 :goto_0

    :sswitch_f
    const-string v4, "pre"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_f

    goto/16 :goto_1

    :cond_f
    const/16 v4, 0x14

    goto/16 :goto_0

    :sswitch_10
    const-string v4, "rt"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_10

    goto/16 :goto_1

    :cond_10
    const/16 v4, 0x13

    goto/16 :goto_0

    :sswitch_11
    const-string v4, "rp"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_11

    goto/16 :goto_1

    :cond_11
    const/16 v4, 0x12

    goto/16 :goto_0

    :sswitch_12
    invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_12

    goto/16 :goto_1

    :cond_12
    const/16 v4, 0x11

    goto/16 :goto_0

    :sswitch_13
    invoke-virtual {v3, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_13

    goto/16 :goto_1

    :cond_13
    const/16 v4, 0x10

    goto/16 :goto_0

    :sswitch_14
    const-string v4, "h6"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_14

    goto/16 :goto_1

    :cond_14
    const/16 v4, 0xf

    goto/16 :goto_0

    :sswitch_15
    const-string v4, "h5"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_15

    goto/16 :goto_1

    :cond_15
    const/16 v4, 0xe

    goto/16 :goto_0

    :sswitch_16
    const-string v4, "h4"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_16

    goto/16 :goto_1

    :cond_16
    const/16 v4, 0xd

    goto/16 :goto_0

    :sswitch_17
    const-string v4, "h3"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_17

    goto/16 :goto_1

    :cond_17
    const/16 v4, 0xc

    goto/16 :goto_0

    :sswitch_18
    const-string v4, "h2"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_18

    goto/16 :goto_1

    :cond_18
    const/16 v4, 0xb

    goto/16 :goto_0

    :sswitch_19
    const-string v4, "h1"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_19

    goto/16 :goto_1

    :cond_19
    const/16 v4, 0xa

    goto/16 :goto_0

    :sswitch_1a
    const-string v4, "dt"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1a

    goto/16 :goto_1

    :cond_1a
    const/16 v4, 0x9

    goto/16 :goto_0

    :sswitch_1b
    const-string v4, "dd"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1b

    goto/16 :goto_1

    :cond_1b
    const/16 v4, 0x8

    goto/16 :goto_0

    :sswitch_1c
    invoke-virtual {v3, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1c

    goto :goto_1

    :cond_1c
    const/4 v4, 0x7

    goto/16 :goto_0

    :sswitch_1d
    const-string v4, "optgroup"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1d

    goto :goto_1

    :cond_1d
    const/4 v4, 0x6

    goto/16 :goto_0

    :sswitch_1e
    const-string v4, "select"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1e

    goto :goto_1

    :cond_1e
    const/4 v4, 0x5

    goto/16 :goto_0

    :sswitch_1f
    const-string v4, "textarea"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1f

    goto :goto_1

    :cond_1f
    const/4 v4, 0x4

    goto/16 :goto_0

    :sswitch_20
    invoke-virtual {v3, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_20

    goto :goto_1

    :cond_20
    const/4 v4, 0x3

    goto/16 :goto_0

    :sswitch_21
    const-string v4, "iframe"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_21

    goto :goto_1

    :cond_21
    const/16 v16, 0x2

    goto :goto_1

    :sswitch_22
    invoke-virtual {v3, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_22

    goto :goto_1

    :cond_22
    const/16 v16, 0x1

    goto :goto_1

    :sswitch_23
    const-string v4, "frameset"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_23

    goto :goto_1

    :cond_23
    move/from16 v16, v0

    .line 4
    :goto_1
    const-string v4, "p"

    packed-switch v16, :pswitch_data_0

    sget-object v5, Lorg/jsoup/parser/c$y;->n:[Ljava/lang/String;

    invoke-static {v3, v5}, Lk9/c;->d(Ljava/lang/String;[Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_24

    .line 5
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->q0()V

    .line 6
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->Q(Lorg/jsoup/parser/i$h;)Ll9/h;

    .line 7
    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->r(Z)V

    :goto_2
    move-object/from16 v3, p0

    const/4 v4, 0x1

    goto/16 :goto_f

    .line 8
    :cond_24
    sget-object v5, Lorg/jsoup/parser/c$y;->h:[Ljava/lang/String;

    invoke-static {v3, v5}, Lk9/c;->d(Ljava/lang/String;[Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_26

    .line 9
    invoke-virtual {v1, v4}, Lorg/jsoup/parser/b;->D(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_25

    .line 10
    invoke-virtual {v1, v4}, Lorg/jsoup/parser/m;->g(Ljava/lang/String;)Z

    .line 11
    :cond_25
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->M(Lorg/jsoup/parser/i$h;)Ll9/h;

    goto :goto_2

    .line 12
    :cond_26
    sget-object v4, Lorg/jsoup/parser/c$y;->g:[Ljava/lang/String;

    invoke-static {v3, v4}, Lk9/c;->d(Ljava/lang/String;[Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_27

    .line 13
    sget-object v0, Lorg/jsoup/parser/c;->InHead:Lorg/jsoup/parser/c;

    move-object/from16 v2, p1

    invoke-virtual {v1, v2, v0}, Lorg/jsoup/parser/b;->n0(Lorg/jsoup/parser/i;Lorg/jsoup/parser/c;)Z

    move-result v0

    return v0

    .line 14
    :cond_27
    sget-object v4, Lorg/jsoup/parser/c$y;->l:[Ljava/lang/String;

    invoke-static {v3, v4}, Lk9/c;->d(Ljava/lang/String;[Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_28

    .line 15
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->q0()V

    .line 16
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->M(Lorg/jsoup/parser/i$h;)Ll9/h;

    move-result-object v0

    .line 17
    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->p0(Ll9/h;)V

    goto :goto_2

    .line 18
    :cond_28
    sget-object v4, Lorg/jsoup/parser/c$y;->m:[Ljava/lang/String;

    invoke-static {v3, v4}, Lk9/c;->d(Ljava/lang/String;[Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_29

    .line 19
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->q0()V

    .line 20
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->M(Lorg/jsoup/parser/i$h;)Ll9/h;

    .line 21
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->T()V

    .line 22
    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->r(Z)V

    goto :goto_2

    .line 23
    :cond_29
    sget-object v4, Lorg/jsoup/parser/c$y;->o:[Ljava/lang/String;

    invoke-static {v3, v4}, Lk9/c;->d(Ljava/lang/String;[Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_2a

    .line 24
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->Q(Lorg/jsoup/parser/i$h;)Ll9/h;

    goto :goto_2

    .line 25
    :cond_2a
    sget-object v4, Lorg/jsoup/parser/c$y;->q:[Ljava/lang/String;

    invoke-static {v3, v4}, Lk9/c;->d(Ljava/lang/String;[Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_2b

    move-object/from16 v3, p0

    .line 26
    invoke-virtual {v1, v3}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    return v0

    :cond_2b
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 27
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->q0()V

    .line 28
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->M(Lorg/jsoup/parser/i$h;)Ll9/h;

    :cond_2c
    :goto_3
    move v4, v15

    goto/16 :goto_f

    :pswitch_0
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 29
    invoke-static {v2, v1}, Lorg/jsoup/parser/c;->access$300(Lorg/jsoup/parser/i$h;Lorg/jsoup/parser/b;)V

    goto :goto_3

    :pswitch_1
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 30
    invoke-virtual {v1, v3}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 31
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->y()Ll9/k;

    move-result-object v4

    if-eqz v4, :cond_2d

    return v0

    .line 32
    :cond_2d
    invoke-virtual {v1, v9}, Lorg/jsoup/parser/m;->h(Ljava/lang/String;)Z

    .line 33
    iget-object v0, v2, Lorg/jsoup/parser/i$i;->j:Ll9/b;

    const-string v4, "action"

    invoke-virtual {v0, v4}, Ll9/b;->r(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2e

    .line 34
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->y()Ll9/k;

    move-result-object v0

    .line 35
    iget-object v7, v2, Lorg/jsoup/parser/i$i;->j:Ll9/b;

    invoke-virtual {v7, v4}, Ll9/b;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v0, v4, v7}, Ll9/h;->Y(Ljava/lang/String;Ljava/lang/String;)Ll9/h;

    .line 36
    :cond_2e
    invoke-virtual {v1, v12}, Lorg/jsoup/parser/m;->h(Ljava/lang/String;)Z

    .line 37
    const-string v0, "label"

    invoke-virtual {v1, v0}, Lorg/jsoup/parser/m;->h(Ljava/lang/String;)Z

    .line 38
    iget-object v4, v2, Lorg/jsoup/parser/i$i;->j:Ll9/b;

    const-string v7, "prompt"

    invoke-virtual {v4, v7}, Ll9/b;->r(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_2f

    .line 39
    iget-object v4, v2, Lorg/jsoup/parser/i$i;->j:Ll9/b;

    invoke-virtual {v4, v7}, Ll9/b;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    goto :goto_4

    .line 40
    :cond_2f
    const-string v4, "This is a searchable index. Enter search keywords: "

    .line 41
    :goto_4
    new-instance v7, Lorg/jsoup/parser/i$c;

    invoke-direct {v7}, Lorg/jsoup/parser/i$c;-><init>()V

    invoke-virtual {v7, v4}, Lorg/jsoup/parser/i$c;->p(Ljava/lang/String;)Lorg/jsoup/parser/i$c;

    move-result-object v4

    invoke-virtual {v1, v4}, Lorg/jsoup/parser/b;->f(Lorg/jsoup/parser/i;)Z

    .line 42
    new-instance v4, Ll9/b;

    invoke-direct {v4}, Ll9/b;-><init>()V

    .line 43
    iget-object v2, v2, Lorg/jsoup/parser/i$i;->j:Ll9/b;

    invoke-virtual {v2}, Ll9/b;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_30
    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_31

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ll9/a;

    .line 44
    invoke-virtual {v7}, Ll9/a;->b()Ljava/lang/String;

    move-result-object v8

    sget-object v10, Lorg/jsoup/parser/c$y;->p:[Ljava/lang/String;

    invoke-static {v8, v10}, Lk9/c;->d(Ljava/lang/String;[Ljava/lang/String;)Z

    move-result v8

    if-nez v8, :cond_30

    .line 45
    invoke-virtual {v4, v7}, Ll9/b;->C(Ll9/a;)Ll9/b;

    goto :goto_5

    .line 46
    :cond_31
    const-string v2, "name"

    invoke-virtual {v4, v2, v5}, Ll9/b;->B(Ljava/lang/String;Ljava/lang/String;)Ll9/b;

    .line 47
    invoke-virtual {v1, v6, v4}, Lorg/jsoup/parser/b;->i(Ljava/lang/String;Ll9/b;)Z

    .line 48
    invoke-virtual {v1, v0}, Lorg/jsoup/parser/m;->g(Ljava/lang/String;)Z

    .line 49
    invoke-virtual {v1, v12}, Lorg/jsoup/parser/m;->h(Ljava/lang/String;)Z

    .line 50
    invoke-virtual {v1, v9}, Lorg/jsoup/parser/m;->g(Ljava/lang/String;)Z

    goto/16 :goto_3

    :pswitch_2
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 51
    invoke-virtual {v1, v4}, Lorg/jsoup/parser/b;->D(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_32

    .line 52
    invoke-virtual {v1, v4}, Lorg/jsoup/parser/m;->g(Ljava/lang/String;)Z

    .line 53
    :cond_32
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->M(Lorg/jsoup/parser/i$h;)Ll9/h;

    .line 54
    iget-object v0, v1, Lorg/jsoup/parser/m;->c:Lorg/jsoup/parser/k;

    sget-object v1, Lorg/jsoup/parser/l;->PLAINTEXT:Lorg/jsoup/parser/l;

    invoke-virtual {v0, v1}, Lorg/jsoup/parser/k;->v(Lorg/jsoup/parser/l;)V

    goto/16 :goto_3

    :pswitch_3
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 55
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->x()Ll9/f;

    move-result-object v5

    invoke-virtual {v5}, Ll9/f;->U0()Ll9/f$b;

    move-result-object v5

    sget-object v6, Ll9/f$b;->quirks:Ll9/f$b;

    if-eq v5, v6, :cond_33

    invoke-virtual {v1, v4}, Lorg/jsoup/parser/b;->D(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_33

    .line 56
    invoke-virtual {v1, v4}, Lorg/jsoup/parser/m;->g(Ljava/lang/String;)Z

    .line 57
    :cond_33
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->M(Lorg/jsoup/parser/i$h;)Ll9/h;

    .line 58
    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->r(Z)V

    .line 59
    sget-object v0, Lorg/jsoup/parser/c;->InTable:Lorg/jsoup/parser/c;

    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->C0(Lorg/jsoup/parser/c;)V

    goto/16 :goto_3

    :pswitch_4
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 60
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->q0()V

    .line 61
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->Q(Lorg/jsoup/parser/i$h;)Ll9/h;

    move-result-object v2

    .line 62
    const-string v4, "type"

    invoke-virtual {v2, v4}, Ll9/m;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v4, "hidden"

    invoke-virtual {v2, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_2c

    .line 63
    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->r(Z)V

    goto/16 :goto_3

    :pswitch_5
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 64
    invoke-virtual {v1, v7}, Lorg/jsoup/parser/b;->z(Ljava/lang/String;)Ll9/h;

    move-result-object v0

    if-nez v0, :cond_34

    .line 65
    const-string v0, "img"

    invoke-virtual {v2, v0}, Lorg/jsoup/parser/i$i;->B(Ljava/lang/String;)Lorg/jsoup/parser/i$i;

    move-result-object v0

    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->f(Lorg/jsoup/parser/i;)Z

    move-result v0

    return v0

    .line 66
    :cond_34
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->M(Lorg/jsoup/parser/i$h;)Ll9/h;

    goto/16 :goto_3

    :pswitch_6
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 67
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->q0()V

    .line 68
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->M(Lorg/jsoup/parser/i$h;)Ll9/h;

    goto/16 :goto_3

    :pswitch_7
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 69
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->q0()V

    .line 70
    invoke-virtual {v1, v8}, Lorg/jsoup/parser/b;->F(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_35

    .line 71
    invoke-virtual {v1, v3}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 72
    invoke-virtual {v1, v8}, Lorg/jsoup/parser/m;->g(Ljava/lang/String;)Z

    .line 73
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->q0()V

    .line 74
    :cond_35
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->M(Lorg/jsoup/parser/i$h;)Ll9/h;

    move-result-object v0

    .line 75
    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->p0(Ll9/h;)V

    goto/16 :goto_3

    :pswitch_8
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 76
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->q0()V

    .line 77
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->M(Lorg/jsoup/parser/i$h;)Ll9/h;

    goto/16 :goto_3

    :pswitch_9
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 78
    invoke-virtual {v1, v3}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 79
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->C()Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll9/h;

    .line 80
    invoke-virtual {v2}, Lorg/jsoup/parser/i$i;->y()Ll9/b;

    move-result-object v1

    invoke-virtual {v1}, Ll9/b;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_36
    :goto_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2c

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ll9/a;

    .line 81
    invoke-virtual {v2}, Ll9/a;->b()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Ll9/m;->p(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_36

    .line 82
    invoke-virtual {v0}, Ll9/h;->e()Ll9/b;

    move-result-object v4

    invoke-virtual {v4, v2}, Ll9/b;->C(Ll9/a;)Ll9/b;

    goto :goto_6

    :pswitch_a
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 83
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->y()Ll9/k;

    move-result-object v5

    if-eqz v5, :cond_37

    .line 84
    invoke-virtual {v1, v3}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    return v0

    .line 85
    :cond_37
    invoke-virtual {v1, v4}, Lorg/jsoup/parser/b;->D(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_38

    .line 86
    invoke-virtual {v1, v4}, Lorg/jsoup/parser/m;->g(Ljava/lang/String;)Z

    .line 87
    :cond_38
    invoke-virtual {v1, v2, v15}, Lorg/jsoup/parser/b;->R(Lorg/jsoup/parser/i$h;Z)Ll9/k;

    goto/16 :goto_3

    :pswitch_b
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 88
    invoke-virtual {v1, v3}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 89
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->C()Ljava/util/ArrayList;

    move-result-object v4

    .line 90
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v5

    if-eq v5, v15, :cond_3b

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v6, 0x2

    if-le v5, v6, :cond_39

    invoke-virtual {v4, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ll9/h;

    invoke-virtual {v5}, Ll9/h;->v0()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_39

    goto :goto_8

    .line 91
    :cond_39
    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->r(Z)V

    .line 92
    invoke-virtual {v4, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll9/h;

    .line 93
    invoke-virtual {v2}, Lorg/jsoup/parser/i$i;->y()Ll9/b;

    move-result-object v1

    invoke-virtual {v1}, Ll9/b;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_3a
    :goto_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2c

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ll9/a;

    .line 94
    invoke-virtual {v2}, Ll9/a;->b()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Ll9/m;->p(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_3a

    .line 95
    invoke-virtual {v0}, Ll9/h;->e()Ll9/b;

    move-result-object v4

    invoke-virtual {v4, v2}, Ll9/b;->C(Ll9/a;)Ll9/b;

    goto :goto_7

    :cond_3b
    :goto_8
    return v0

    :pswitch_c
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 96
    invoke-virtual {v1, v4}, Lorg/jsoup/parser/b;->D(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_3c

    .line 97
    invoke-virtual {v1, v4}, Lorg/jsoup/parser/m;->g(Ljava/lang/String;)Z

    .line 98
    :cond_3c
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->q0()V

    .line 99
    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->r(Z)V

    .line 100
    invoke-static {v2, v1}, Lorg/jsoup/parser/c;->access$300(Lorg/jsoup/parser/i$h;Lorg/jsoup/parser/b;)V

    goto/16 :goto_3

    :pswitch_d
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 101
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->q0()V

    .line 102
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->M(Lorg/jsoup/parser/i$h;)Ll9/h;

    goto/16 :goto_3

    :pswitch_e
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 103
    invoke-virtual {v1, v4}, Lorg/jsoup/parser/b;->D(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_3d

    .line 104
    invoke-virtual {v1, v4}, Lorg/jsoup/parser/m;->g(Ljava/lang/String;)Z

    .line 105
    :cond_3d
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->M(Lorg/jsoup/parser/i$h;)Ll9/h;

    .line 106
    iget-object v2, v1, Lorg/jsoup/parser/m;->b:Lorg/jsoup/parser/a;

    const-string v4, "\n"

    invoke-virtual {v2, v4}, Lorg/jsoup/parser/a;->w(Ljava/lang/String;)Z

    .line 107
    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->r(Z)V

    goto/16 :goto_3

    :pswitch_f
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 108
    const-string v0, "ruby"

    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->F(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_2c

    .line 109
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->t()V

    .line 110
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/m;->a()Ll9/h;

    move-result-object v4

    invoke-virtual {v4}, Ll9/h;->v0()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_3e

    .line 111
    invoke-virtual {v1, v3}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 112
    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->k0(Ljava/lang/String;)V

    .line 113
    :cond_3e
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->M(Lorg/jsoup/parser/i$h;)Ll9/h;

    goto/16 :goto_3

    :pswitch_10
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 114
    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->r(Z)V

    .line 115
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->C()Ljava/util/ArrayList;

    move-result-object v0

    .line 116
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v5

    sub-int/2addr v5, v15

    :goto_9
    if-lez v5, :cond_41

    .line 117
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ll9/h;

    .line 118
    invoke-virtual {v6}, Ll9/h;->v0()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_3f

    .line 119
    invoke-virtual {v1, v11}, Lorg/jsoup/parser/m;->g(Ljava/lang/String;)Z

    goto :goto_a

    .line 120
    :cond_3f
    invoke-virtual {v1, v6}, Lorg/jsoup/parser/b;->c0(Ll9/h;)Z

    move-result v7

    if-eqz v7, :cond_40

    invoke-virtual {v6}, Ll9/h;->v0()Ljava/lang/String;

    move-result-object v6

    sget-object v7, Lorg/jsoup/parser/c$y;->j:[Ljava/lang/String;

    invoke-static {v6, v7}, Lk9/c;->d(Ljava/lang/String;[Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_40

    goto :goto_a

    :cond_40
    add-int/lit8 v5, v5, -0x1

    goto :goto_9

    .line 121
    :cond_41
    :goto_a
    invoke-virtual {v1, v4}, Lorg/jsoup/parser/b;->D(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_42

    .line 122
    invoke-virtual {v1, v4}, Lorg/jsoup/parser/m;->g(Ljava/lang/String;)Z

    .line 123
    :cond_42
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->M(Lorg/jsoup/parser/i$h;)Ll9/h;

    goto/16 :goto_3

    :pswitch_11
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 124
    invoke-virtual {v1, v4}, Lorg/jsoup/parser/b;->D(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_43

    .line 125
    invoke-virtual {v1, v4}, Lorg/jsoup/parser/m;->g(Ljava/lang/String;)Z

    .line 126
    :cond_43
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->Q(Lorg/jsoup/parser/i$h;)Ll9/h;

    .line 127
    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->r(Z)V

    goto/16 :goto_3

    :pswitch_12
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 128
    invoke-virtual {v1, v4}, Lorg/jsoup/parser/b;->D(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_44

    .line 129
    invoke-virtual {v1, v4}, Lorg/jsoup/parser/m;->g(Ljava/lang/String;)Z

    .line 130
    :cond_44
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/m;->a()Ll9/h;

    move-result-object v0

    invoke-virtual {v0}, Ll9/h;->v0()Ljava/lang/String;

    move-result-object v0

    sget-object v4, Lorg/jsoup/parser/c$y;->i:[Ljava/lang/String;

    invoke-static {v0, v4}, Lk9/c;->d(Ljava/lang/String;[Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_45

    .line 131
    invoke-virtual {v1, v3}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 132
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->j0()Ll9/h;

    .line 133
    :cond_45
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->M(Lorg/jsoup/parser/i$h;)Ll9/h;

    goto/16 :goto_3

    :pswitch_13
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 134
    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->r(Z)V

    .line 135
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->C()Ljava/util/ArrayList;

    move-result-object v0

    .line 136
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v5

    sub-int/2addr v5, v15

    :goto_b
    if-lez v5, :cond_48

    .line 137
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ll9/h;

    .line 138
    invoke-virtual {v6}, Ll9/h;->v0()Ljava/lang/String;

    move-result-object v7

    sget-object v8, Lorg/jsoup/parser/c$y;->k:[Ljava/lang/String;

    invoke-static {v7, v8}, Lk9/c;->d(Ljava/lang/String;[Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_46

    .line 139
    invoke-virtual {v6}, Ll9/h;->v0()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lorg/jsoup/parser/m;->g(Ljava/lang/String;)Z

    goto :goto_c

    .line 140
    :cond_46
    invoke-virtual {v1, v6}, Lorg/jsoup/parser/b;->c0(Ll9/h;)Z

    move-result v7

    if-eqz v7, :cond_47

    invoke-virtual {v6}, Ll9/h;->v0()Ljava/lang/String;

    move-result-object v6

    sget-object v7, Lorg/jsoup/parser/c$y;->j:[Ljava/lang/String;

    invoke-static {v6, v7}, Lk9/c;->d(Ljava/lang/String;[Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_47

    goto :goto_c

    :cond_47
    add-int/lit8 v5, v5, -0x1

    goto :goto_b

    .line 141
    :cond_48
    :goto_c
    invoke-virtual {v1, v4}, Lorg/jsoup/parser/b;->D(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_49

    .line 142
    invoke-virtual {v1, v4}, Lorg/jsoup/parser/m;->g(Ljava/lang/String;)Z

    .line 143
    :cond_49
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->M(Lorg/jsoup/parser/i$h;)Ll9/h;

    goto/16 :goto_3

    :pswitch_14
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 144
    invoke-virtual {v1, v14}, Lorg/jsoup/parser/b;->v(Ljava/lang/String;)Ll9/h;

    move-result-object v0

    if-eqz v0, :cond_4a

    .line 145
    invoke-virtual {v1, v3}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 146
    invoke-virtual {v1, v14}, Lorg/jsoup/parser/m;->g(Ljava/lang/String;)Z

    .line 147
    invoke-virtual {v1, v14}, Lorg/jsoup/parser/b;->z(Ljava/lang/String;)Ll9/h;

    move-result-object v0

    if-eqz v0, :cond_4a

    .line 148
    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->r0(Ll9/h;)V

    .line 149
    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->s0(Ll9/h;)Z

    .line 150
    :cond_4a
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->q0()V

    .line 151
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->M(Lorg/jsoup/parser/i$h;)Ll9/h;

    move-result-object v0

    .line 152
    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->p0(Ll9/h;)V

    goto/16 :goto_3

    :pswitch_15
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 153
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->q0()V

    .line 154
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->M(Lorg/jsoup/parser/i$h;)Ll9/h;

    .line 155
    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->r(Z)V

    .line 156
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->B0()Lorg/jsoup/parser/c;

    move-result-object v0

    .line 157
    sget-object v2, Lorg/jsoup/parser/c;->InTable:Lorg/jsoup/parser/c;

    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4c

    sget-object v2, Lorg/jsoup/parser/c;->InCaption:Lorg/jsoup/parser/c;

    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4c

    sget-object v2, Lorg/jsoup/parser/c;->InTableBody:Lorg/jsoup/parser/c;

    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4c

    sget-object v2, Lorg/jsoup/parser/c;->InRow:Lorg/jsoup/parser/c;

    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4c

    sget-object v2, Lorg/jsoup/parser/c;->InCell:Lorg/jsoup/parser/c;

    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4b

    goto :goto_d

    .line 158
    :cond_4b
    sget-object v0, Lorg/jsoup/parser/c;->InSelect:Lorg/jsoup/parser/c;

    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->C0(Lorg/jsoup/parser/c;)V

    goto/16 :goto_3

    .line 159
    :cond_4c
    :goto_d
    sget-object v0, Lorg/jsoup/parser/c;->InSelectInTable:Lorg/jsoup/parser/c;

    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->C0(Lorg/jsoup/parser/c;)V

    goto/16 :goto_3

    :pswitch_16
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 160
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->M(Lorg/jsoup/parser/i$h;)Ll9/h;

    .line 161
    invoke-virtual {v2}, Lorg/jsoup/parser/i$i;->z()Z

    move-result v2

    if-nez v2, :cond_2c

    .line 162
    iget-object v2, v1, Lorg/jsoup/parser/m;->c:Lorg/jsoup/parser/k;

    sget-object v4, Lorg/jsoup/parser/l;->Rcdata:Lorg/jsoup/parser/l;

    invoke-virtual {v2, v4}, Lorg/jsoup/parser/k;->v(Lorg/jsoup/parser/l;)V

    .line 163
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->e0()V

    .line 164
    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->r(Z)V

    .line 165
    sget-object v0, Lorg/jsoup/parser/c;->Text:Lorg/jsoup/parser/c;

    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->C0(Lorg/jsoup/parser/c;)V

    goto/16 :goto_3

    :pswitch_17
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 166
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/m;->a()Ll9/h;

    move-result-object v0

    invoke-virtual {v0}, Ll9/h;->v0()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4d

    .line 167
    invoke-virtual {v1, v13}, Lorg/jsoup/parser/m;->g(Ljava/lang/String;)Z

    .line 168
    :cond_4d
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->q0()V

    .line 169
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->M(Lorg/jsoup/parser/i$h;)Ll9/h;

    goto/16 :goto_3

    :pswitch_18
    move-object/from16 v3, p0

    const/4 v15, 0x1

    .line 170
    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->r(Z)V

    .line 171
    invoke-static {v2, v1}, Lorg/jsoup/parser/c;->access$300(Lorg/jsoup/parser/i$h;Lorg/jsoup/parser/b;)V

    goto/16 :goto_3

    :pswitch_19
    move-object/from16 v3, p0

    const/4 v4, 0x1

    .line 172
    invoke-virtual {v1, v15}, Lorg/jsoup/parser/b;->D(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_4e

    .line 173
    invoke-virtual {v1, v3}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 174
    invoke-virtual {v1, v15}, Lorg/jsoup/parser/m;->g(Ljava/lang/String;)Z

    .line 175
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->f(Lorg/jsoup/parser/i;)Z

    goto :goto_f

    .line 176
    :cond_4e
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->q0()V

    .line 177
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->M(Lorg/jsoup/parser/i$h;)Ll9/h;

    .line 178
    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->r(Z)V

    goto :goto_f

    :pswitch_1a
    move-object/from16 v3, p0

    const/4 v4, 0x1

    .line 179
    invoke-virtual {v1, v3}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 180
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->C()Ljava/util/ArrayList;

    move-result-object v5

    .line 181
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v6

    if-eq v6, v4, :cond_53

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v6

    const/4 v7, 0x2

    if-le v6, v7, :cond_4f

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ll9/h;

    invoke-virtual {v6}, Ll9/h;->v0()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4f

    goto :goto_10

    .line 182
    :cond_4f
    invoke-virtual/range {p2 .. p2}, Lorg/jsoup/parser/b;->s()Z

    move-result v6

    if-nez v6, :cond_50

    return v0

    .line 183
    :cond_50
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll9/h;

    .line 184
    invoke-virtual {v0}, Ll9/h;->y0()Ll9/h;

    move-result-object v6

    if-eqz v6, :cond_51

    .line 185
    invoke-virtual {v0}, Ll9/m;->F()V

    .line 186
    :cond_51
    :goto_e
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-le v0, v4, :cond_52

    .line 187
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v0

    sub-int/2addr v0, v4

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    goto :goto_e

    .line 188
    :cond_52
    invoke-virtual {v1, v2}, Lorg/jsoup/parser/b;->M(Lorg/jsoup/parser/i$h;)Ll9/h;

    .line 189
    sget-object v0, Lorg/jsoup/parser/c;->InFrameset:Lorg/jsoup/parser/c;

    invoke-virtual {v1, v0}, Lorg/jsoup/parser/b;->C0(Lorg/jsoup/parser/c;)V

    :goto_f
    return v4

    :cond_53
    :goto_10
    return v0

    :sswitch_data_0
    .sparse-switch
        -0x620c002b -> :sswitch_23
        -0x521dd8ce -> :sswitch_22
        -0x47007d5c -> :sswitch_21
        -0x3c35778b -> :sswitch_20
        -0x3bcc48c6 -> :sswitch_1f
        -0x3600cb04 -> :sswitch_1e
        -0x4d08054 -> :sswitch_1d
        0x61 -> :sswitch_1c
        0xc80 -> :sswitch_1b
        0xc90 -> :sswitch_1a
        0xcc9 -> :sswitch_19
        0xcca -> :sswitch_18
        0xccb -> :sswitch_17
        0xccc -> :sswitch_16
        0xccd -> :sswitch_15
        0xcce -> :sswitch_14
        0xd0a -> :sswitch_13
        0xd7d -> :sswitch_12
        0xe3e -> :sswitch_11
        0xe42 -> :sswitch_10
        0x1b2a3 -> :sswitch_f
        0x1be64 -> :sswitch_e
        0x1d01b -> :sswitch_d
        0x2e39a2 -> :sswitch_c
        0x300cc4 -> :sswitch_b
        0x3107ab -> :sswitch_a
        0x330708 -> :sswitch_9
        0x33add1 -> :sswitch_8
        0x35f74a -> :sswitch_7
        0x5faa95b -> :sswitch_6
        0x5fb57ca -> :sswitch_5
        0x6903bce -> :sswitch_4
        0xad8ba84 -> :sswitch_3
        0x759d29f7 -> :sswitch_2
        0x7ca6c5e8 -> :sswitch_1
        0x7e19b1b8 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_17
        :pswitch_14
        :pswitch_13
        :pswitch_13
        :pswitch_12
        :pswitch_12
        :pswitch_12
        :pswitch_12
        :pswitch_12
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_e
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public anyOtherEndTag(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z
    .locals 5

    .line 1
    invoke-virtual {p1}, Lorg/jsoup/parser/i;->d()Lorg/jsoup/parser/i$g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p1, p1, Lorg/jsoup/parser/i$i;->c:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p2}, Lorg/jsoup/parser/b;->C()Ljava/util/ArrayList;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x1

    .line 16
    sub-int/2addr v1, v2

    .line 17
    :goto_0
    if-ltz v1, :cond_3

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Ll9/h;

    .line 24
    .line 25
    invoke-virtual {v3}, Ll9/h;->v0()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    invoke-virtual {v4, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_1

    .line 34
    .line 35
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/b;->u(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p2}, Lorg/jsoup/parser/m;->a()Ll9/h;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Ll9/h;->v0()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_0

    .line 51
    .line 52
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 53
    .line 54
    .line 55
    :cond_0
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/b;->l0(Ljava/lang/String;)Ll9/h;

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    invoke-virtual {p2, v3}, Lorg/jsoup/parser/b;->c0(Ll9/h;)Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-eqz v3, :cond_2

    .line 64
    .line 65
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 66
    .line 67
    .line 68
    const/4 p1, 0x0

    .line 69
    return p1

    .line 70
    :cond_2
    add-int/lit8 v1, v1, -0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    :goto_1
    return v2
.end method

.method public process(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z
    .locals 4

    .line 1
    sget-object v0, Lorg/jsoup/parser/c$p;->a:[I

    .line 2
    .line 3
    iget-object v1, p1, Lorg/jsoup/parser/i;->a:Lorg/jsoup/parser/i$j;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    aget v0, v0, v1

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_6

    .line 13
    .line 14
    const/4 v2, 0x2

    .line 15
    const/4 v3, 0x0

    .line 16
    if-eq v0, v2, :cond_5

    .line 17
    .line 18
    const/4 v2, 0x3

    .line 19
    if-eq v0, v2, :cond_4

    .line 20
    .line 21
    const/4 v2, 0x4

    .line 22
    if-eq v0, v2, :cond_3

    .line 23
    .line 24
    const/4 v2, 0x5

    .line 25
    if-eq v0, v2, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {p1}, Lorg/jsoup/parser/i;->a()Lorg/jsoup/parser/i$c;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Lorg/jsoup/parser/i$c;->q()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {}, Lorg/jsoup/parser/c;->access$400()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 47
    .line 48
    .line 49
    return v3

    .line 50
    :cond_1
    invoke-virtual {p2}, Lorg/jsoup/parser/b;->s()Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    invoke-static {p1}, Lorg/jsoup/parser/c;->access$100(Lorg/jsoup/parser/i;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_2

    .line 61
    .line 62
    invoke-virtual {p2}, Lorg/jsoup/parser/b;->q0()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/b;->O(Lorg/jsoup/parser/i$c;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    invoke-virtual {p2}, Lorg/jsoup/parser/b;->q0()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/b;->O(Lorg/jsoup/parser/i$c;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p2, v3}, Lorg/jsoup/parser/b;->r(Z)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_3
    invoke-direct {p0, p1, p2}, Lorg/jsoup/parser/c$v;->inBodyEndTag(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    return p1

    .line 84
    :cond_4
    invoke-direct {p0, p1, p2}, Lorg/jsoup/parser/c$v;->inBodyStartTag(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    return p1

    .line 89
    :cond_5
    invoke-virtual {p2, p0}, Lorg/jsoup/parser/b;->q(Lorg/jsoup/parser/c;)V

    .line 90
    .line 91
    .line 92
    return v3

    .line 93
    :cond_6
    invoke-virtual {p1}, Lorg/jsoup/parser/i;->b()Lorg/jsoup/parser/i$d;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {p2, p1}, Lorg/jsoup/parser/b;->P(Lorg/jsoup/parser/i$d;)V

    .line 98
    .line 99
    .line 100
    :goto_0
    return v1
.end method
