.class public final Ly2/h;
.super Ljava/lang/Object;
.source "MobileDeepLinkHandler.kt"

# interfaces
.implements Ly2/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ly2/h$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J1\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Ly2/h;",
        "Ly2/f;",
        "Lm3/e;",
        "bus",
        "Ly2/d;",
        "launcher",
        "<init>",
        "(Lm3/e;Ly2/d;)V",
        "Landroid/content/Context;",
        "context",
        "Ly2/c;",
        "action",
        "Landroid/net/Uri;",
        "sourceUri",
        "",
        "flags",
        "Ly2/g;",
        "a",
        "(Landroid/content/Context;Ly2/c;Landroid/net/Uri;I)Ly2/g;",
        "Lm3/e;",
        "b",
        "Ly2/d;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lm3/e;

.field public final b:Ly2/d;


# direct methods
.method public constructor <init>(Lm3/e;Ly2/d;)V
    .locals 1

    const-string v0, "bus"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "launcher"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Ly2/h;->a:Lm3/e;

    .line 3
    iput-object p2, p0, Ly2/h;->b:Ly2/d;

    return-void
.end method

.method public synthetic constructor <init>(Lm3/e;Ly2/d;ILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 4
    sget-object p2, Ly2/b;->a:Ly2/b;

    .line 5
    :cond_0
    invoke-direct {p0, p1, p2}, Ly2/h;-><init>(Lm3/e;Ly2/d;)V

    return-void
.end method

.method public static final synthetic b(Ly2/h;)Ly2/d;
    .locals 0

    .line 1
    iget-object p0, p0, Ly2/h;->b:Ly2/d;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a(Landroid/content/Context;Ly2/c;Landroid/net/Uri;I)Ly2/g;
    .locals 8

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "action"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Ly2/c$i;->a:Ly2/c$i;

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const-string v4, "navigate to apps management"

    .line 20
    .line 21
    invoke-static {p0}, Ly2/h;->b(Ly2/h;)Ly2/d;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-class v3, Lcom/adguard/android/ui/activity/MainActivity;

    .line 26
    .line 27
    move-object v2, p1

    .line 28
    move-object v5, p3

    .line 29
    move v6, p4

    .line 30
    invoke-interface/range {v1 .. v6}, Ly2/d;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Landroid/net/Uri;I)V

    .line 31
    .line 32
    .line 33
    sget-object p1, Ly2/g$a;->a:Ly2/g$a;

    .line 34
    .line 35
    goto/16 :goto_0

    .line 36
    .line 37
    :cond_0
    sget-object v0, Ly2/c$j;->a:Ly2/c$j;

    .line 38
    .line 39
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    const-string v4, "navigate to apps operating through proxy"

    .line 46
    .line 47
    invoke-static {p0}, Ly2/h;->b(Ly2/h;)Ly2/d;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    const-class v3, Lcom/adguard/android/ui/activity/MainActivity;

    .line 52
    .line 53
    move-object v2, p1

    .line 54
    move-object v5, p3

    .line 55
    move v6, p4

    .line 56
    invoke-interface/range {v1 .. v6}, Ly2/d;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Landroid/net/Uri;I)V

    .line 57
    .line 58
    .line 59
    sget-object p1, Ly2/g$a;->a:Ly2/g$a;

    .line 60
    .line 61
    goto/16 :goto_0

    .line 62
    .line 63
    :cond_1
    instance-of v0, p2, Ly2/c$c;

    .line 64
    .line 65
    if-eqz v0, :cond_2

    .line 66
    .line 67
    iget-object v0, p0, Ly2/h;->a:Lm3/e;

    .line 68
    .line 69
    new-instance v1, Lh2/a;

    .line 70
    .line 71
    check-cast p2, Ly2/c$c;

    .line 72
    .line 73
    invoke-virtual {p2}, Ly2/c$c;->a()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {p2}, Ly2/c$c;->b()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-direct {v1, v2, p2}, Lh2/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    const-class p2, Lh2/a;

    .line 85
    .line 86
    invoke-static {p2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    invoke-interface {v0, p2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    invoke-static {p0}, Ly2/h;->b(Ly2/h;)Ly2/d;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    const-class v4, Lcom/adguard/android/ui/activity/MainActivity;

    .line 98
    .line 99
    const-string v5, "navigate to dns servers"

    .line 100
    .line 101
    move-object v3, p1

    .line 102
    move-object v6, p3

    .line 103
    move v7, p4

    .line 104
    invoke-interface/range {v2 .. v7}, Ly2/d;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Landroid/net/Uri;I)V

    .line 105
    .line 106
    .line 107
    sget-object p1, Ly2/g$a;->a:Ly2/g$a;

    .line 108
    .line 109
    goto/16 :goto_0

    .line 110
    .line 111
    :cond_2
    instance-of v0, p2, Ly2/c$d;

    .line 112
    .line 113
    if-eqz v0, :cond_3

    .line 114
    .line 115
    iget-object v0, p0, Ly2/h;->a:Lm3/e;

    .line 116
    .line 117
    new-instance v1, Lh2/b;

    .line 118
    .line 119
    check-cast p2, Ly2/c$d;

    .line 120
    .line 121
    invoke-virtual {p2}, Ly2/c$d;->a()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    invoke-direct {v1, p2}, Lh2/b;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    const-class p2, Lh2/b;

    .line 129
    .line 130
    invoke-static {p2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    invoke-interface {v0, p2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    invoke-static {p0}, Ly2/h;->b(Ly2/h;)Ly2/d;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    const-class v4, Lcom/adguard/android/ui/activity/MainActivity;

    .line 142
    .line 143
    const-string v5, "navigate to dns servers"

    .line 144
    .line 145
    move-object v3, p1

    .line 146
    move-object v6, p3

    .line 147
    move v7, p4

    .line 148
    invoke-interface/range {v2 .. v7}, Ly2/d;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Landroid/net/Uri;I)V

    .line 149
    .line 150
    .line 151
    sget-object p1, Ly2/g$a;->a:Ly2/g$a;

    .line 152
    .line 153
    goto/16 :goto_0

    .line 154
    .line 155
    :cond_3
    instance-of v0, p2, Ly2/c$b;

    .line 156
    .line 157
    if-eqz v0, :cond_4

    .line 158
    .line 159
    iget-object v0, p0, Ly2/h;->a:Lm3/e;

    .line 160
    .line 161
    new-instance v1, LX1/a;

    .line 162
    .line 163
    check-cast p2, Ly2/c$b;

    .line 164
    .line 165
    invoke-virtual {p2}, Ly2/c$b;->a()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object p2

    .line 169
    invoke-direct {v1, p2}, LX1/a;-><init>(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    const-class p2, LX1/a;

    .line 173
    .line 174
    invoke-static {p2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 175
    .line 176
    .line 177
    move-result-object p2

    .line 178
    invoke-interface {v0, p2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    invoke-static {p0}, Ly2/h;->b(Ly2/h;)Ly2/d;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    const-class v4, Lcom/adguard/android/ui/activity/MainActivity;

    .line 186
    .line 187
    const-string v5, "navigate to custom filter group"

    .line 188
    .line 189
    move-object v3, p1

    .line 190
    move-object v6, p3

    .line 191
    move v7, p4

    .line 192
    invoke-interface/range {v2 .. v7}, Ly2/d;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Landroid/net/Uri;I)V

    .line 193
    .line 194
    .line 195
    sget-object p1, Ly2/g$a;->a:Ly2/g$a;

    .line 196
    .line 197
    goto/16 :goto_0

    .line 198
    .line 199
    :cond_4
    instance-of v0, p2, Ly2/c$f;

    .line 200
    .line 201
    if-eqz v0, :cond_5

    .line 202
    .line 203
    iget-object v0, p0, Ly2/h;->a:Lm3/e;

    .line 204
    .line 205
    new-instance v1, LP1/a;

    .line 206
    .line 207
    check-cast p2, Ly2/c$f;

    .line 208
    .line 209
    invoke-virtual {p2}, Ly2/c$f;->a()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object p2

    .line 213
    invoke-direct {v1, p2}, LP1/a;-><init>(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    const-class p2, LP1/a;

    .line 217
    .line 218
    invoke-static {p2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 219
    .line 220
    .line 221
    move-result-object p2

    .line 222
    invoke-interface {v0, p2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    invoke-static {p0}, Ly2/h;->b(Ly2/h;)Ly2/d;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    const-class v4, Lcom/adguard/android/ui/activity/MainActivity;

    .line 230
    .line 231
    const-string v5, "navigate to apply settings fragment"

    .line 232
    .line 233
    move-object v3, p1

    .line 234
    move-object v6, p3

    .line 235
    move v7, p4

    .line 236
    invoke-interface/range {v2 .. v7}, Ly2/d;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Landroid/net/Uri;I)V

    .line 237
    .line 238
    .line 239
    sget-object p1, Ly2/g$a;->a:Ly2/g$a;

    .line 240
    .line 241
    goto/16 :goto_0

    .line 242
    .line 243
    :cond_5
    sget-object v0, Ly2/c$l;->a:Ly2/c$l;

    .line 244
    .line 245
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v0

    .line 249
    if-eqz v0, :cond_6

    .line 250
    .line 251
    const-string v4, "navigate to about license"

    .line 252
    .line 253
    invoke-static {p0}, Ly2/h;->b(Ly2/h;)Ly2/d;

    .line 254
    .line 255
    .line 256
    move-result-object v1

    .line 257
    const-class v3, Lcom/adguard/android/ui/activity/MainActivity;

    .line 258
    .line 259
    move-object v2, p1

    .line 260
    move-object v5, p3

    .line 261
    move v6, p4

    .line 262
    invoke-interface/range {v1 .. v6}, Ly2/d;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Landroid/net/Uri;I)V

    .line 263
    .line 264
    .line 265
    sget-object p1, Ly2/g$a;->a:Ly2/g$a;

    .line 266
    .line 267
    goto/16 :goto_0

    .line 268
    .line 269
    :cond_6
    instance-of v0, p2, Ly2/c$a;

    .line 270
    .line 271
    if-eqz v0, :cond_7

    .line 272
    .line 273
    iget-object v0, p0, Ly2/h;->a:Lm3/e;

    .line 274
    .line 275
    new-instance v1, Lw2/a;

    .line 276
    .line 277
    check-cast p2, Ly2/c$a;

    .line 278
    .line 279
    invoke-virtual {p2}, Ly2/c$a;->a()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object p2

    .line 283
    invoke-direct {v1, p2}, Lw2/a;-><init>(Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    const-class p2, Lw2/a;

    .line 287
    .line 288
    invoke-static {p2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 289
    .line 290
    .line 291
    move-result-object p2

    .line 292
    invoke-interface {v0, p2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 293
    .line 294
    .line 295
    invoke-static {p0}, Ly2/h;->b(Ly2/h;)Ly2/d;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    const-class v4, Lcom/adguard/android/ui/activity/MainActivity;

    .line 300
    .line 301
    const-string v5, "navigate to about license"

    .line 302
    .line 303
    move-object v3, p1

    .line 304
    move-object v6, p3

    .line 305
    move v7, p4

    .line 306
    invoke-interface/range {v2 .. v7}, Ly2/d;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Landroid/net/Uri;I)V

    .line 307
    .line 308
    .line 309
    sget-object p1, Ly2/g$a;->a:Ly2/g$a;

    .line 310
    .line 311
    goto/16 :goto_0

    .line 312
    .line 313
    :cond_7
    instance-of v0, p2, Ly2/c$g;

    .line 314
    .line 315
    if-eqz v0, :cond_a

    .line 316
    .line 317
    check-cast p2, Ly2/c$g;

    .line 318
    .line 319
    invoke-virtual {p2}, Ly2/c$g;->a()Ly2/a;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    sget-object v1, Ly2/h$a;->a:[I

    .line 324
    .line 325
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 326
    .line 327
    .line 328
    move-result v0

    .line 329
    aget v0, v1, v0

    .line 330
    .line 331
    const/4 v1, 0x1

    .line 332
    const-class v2, Lw2/c;

    .line 333
    .line 334
    if-eq v0, v1, :cond_9

    .line 335
    .line 336
    const/4 v1, 0x2

    .line 337
    if-ne v0, v1, :cond_8

    .line 338
    .line 339
    iget-object v0, p0, Ly2/h;->a:Lm3/e;

    .line 340
    .line 341
    new-instance v1, Lw2/c;

    .line 342
    .line 343
    invoke-virtual {p2}, Ly2/c$g;->b()Lw2/b;

    .line 344
    .line 345
    .line 346
    move-result-object p2

    .line 347
    invoke-direct {v1, p2}, Lw2/c;-><init>(Lw2/b;)V

    .line 348
    .line 349
    .line 350
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 351
    .line 352
    .line 353
    move-result-object p2

    .line 354
    invoke-interface {v0, p2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 355
    .line 356
    .line 357
    invoke-static {p0}, Ly2/h;->b(Ly2/h;)Ly2/d;

    .line 358
    .line 359
    .line 360
    move-result-object v2

    .line 361
    const-class v4, Lcom/adguard/android/ui/activity/PromoActivity;

    .line 362
    .line 363
    const/4 v5, 0x0

    .line 364
    move-object v3, p1

    .line 365
    move-object v6, p3

    .line 366
    move v7, p4

    .line 367
    invoke-interface/range {v2 .. v7}, Ly2/d;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Landroid/net/Uri;I)V

    .line 368
    .line 369
    .line 370
    sget-object p1, Ly2/g$a;->a:Ly2/g$a;

    .line 371
    .line 372
    goto/16 :goto_0

    .line 373
    .line 374
    :cond_8
    new-instance p1, Le7/l;

    .line 375
    .line 376
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 377
    .line 378
    .line 379
    throw p1

    .line 380
    :cond_9
    iget-object v0, p0, Ly2/h;->a:Lm3/e;

    .line 381
    .line 382
    new-instance v1, Lw2/c;

    .line 383
    .line 384
    invoke-virtual {p2}, Ly2/c$g;->b()Lw2/b;

    .line 385
    .line 386
    .line 387
    move-result-object p2

    .line 388
    invoke-direct {v1, p2}, Lw2/c;-><init>(Lw2/b;)V

    .line 389
    .line 390
    .line 391
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 392
    .line 393
    .line 394
    move-result-object p2

    .line 395
    invoke-interface {v0, p2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 396
    .line 397
    .line 398
    invoke-static {p0}, Ly2/h;->b(Ly2/h;)Ly2/d;

    .line 399
    .line 400
    .line 401
    move-result-object v2

    .line 402
    const-class v4, Lcom/adguard/android/ui/activity/MainActivity;

    .line 403
    .line 404
    const-string v5, "navigate to about license"

    .line 405
    .line 406
    move-object v3, p1

    .line 407
    move-object v6, p3

    .line 408
    move v7, p4

    .line 409
    invoke-interface/range {v2 .. v7}, Ly2/d;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Landroid/net/Uri;I)V

    .line 410
    .line 411
    .line 412
    sget-object p1, Ly2/g$a;->a:Ly2/g$a;

    .line 413
    .line 414
    goto/16 :goto_0

    .line 415
    .line 416
    :cond_a
    sget-object v0, Ly2/c$k;->a:Ly2/c$k;

    .line 417
    .line 418
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 419
    .line 420
    .line 421
    move-result v0

    .line 422
    if-eqz v0, :cond_b

    .line 423
    .line 424
    const-string v4, "navigate to firewall quick actions"

    .line 425
    .line 426
    invoke-static {p0}, Ly2/h;->b(Ly2/h;)Ly2/d;

    .line 427
    .line 428
    .line 429
    move-result-object v1

    .line 430
    const-class v3, Lcom/adguard/android/ui/activity/MainActivity;

    .line 431
    .line 432
    move-object v2, p1

    .line 433
    move-object v5, p3

    .line 434
    move v6, p4

    .line 435
    invoke-interface/range {v1 .. v6}, Ly2/d;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Landroid/net/Uri;I)V

    .line 436
    .line 437
    .line 438
    sget-object p1, Ly2/g$a;->a:Ly2/g$a;

    .line 439
    .line 440
    goto :goto_0

    .line 441
    :cond_b
    instance-of v0, p2, Ly2/c$e;

    .line 442
    .line 443
    if-eqz v0, :cond_c

    .line 444
    .line 445
    iget-object v0, p0, Ly2/h;->a:Lm3/e;

    .line 446
    .line 447
    new-instance v1, LW1/q;

    .line 448
    .line 449
    check-cast p2, Ly2/c$e;

    .line 450
    .line 451
    invoke-virtual {p2}, Ly2/c$e;->a()Ljava/lang/String;

    .line 452
    .line 453
    .line 454
    move-result-object p2

    .line 455
    invoke-direct {v1, p2}, LW1/q;-><init>(Ljava/lang/String;)V

    .line 456
    .line 457
    .line 458
    const-class p2, LW1/q;

    .line 459
    .line 460
    invoke-static {p2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 461
    .line 462
    .line 463
    move-result-object p2

    .line 464
    invoke-interface {v0, p2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 465
    .line 466
    .line 467
    invoke-static {p0}, Ly2/h;->b(Ly2/h;)Ly2/d;

    .line 468
    .line 469
    .line 470
    move-result-object v2

    .line 471
    const-class v4, Lcom/adguard/android/ui/activity/MainActivity;

    .line 472
    .line 473
    const-string v5, "navigate to extensions"

    .line 474
    .line 475
    move-object v3, p1

    .line 476
    move-object v6, p3

    .line 477
    move v7, p4

    .line 478
    invoke-interface/range {v2 .. v7}, Ly2/d;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Landroid/net/Uri;I)V

    .line 479
    .line 480
    .line 481
    sget-object p1, Ly2/g$a;->a:Ly2/g$a;

    .line 482
    .line 483
    goto :goto_0

    .line 484
    :cond_c
    instance-of v0, p2, Ly2/c$h;

    .line 485
    .line 486
    if-eqz v0, :cond_d

    .line 487
    .line 488
    iget-object v0, p0, Ly2/h;->a:Lm3/e;

    .line 489
    .line 490
    new-instance v1, LP1/v0;

    .line 491
    .line 492
    check-cast p2, Ly2/c$h;

    .line 493
    .line 494
    invoke-virtual {p2}, Ly2/c$h;->a()Ljava/util/Map;

    .line 495
    .line 496
    .line 497
    move-result-object p2

    .line 498
    invoke-direct {v1, p2}, LP1/v0;-><init>(Ljava/util/Map;)V

    .line 499
    .line 500
    .line 501
    const-class p2, LP1/v0;

    .line 502
    .line 503
    invoke-static {p2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 504
    .line 505
    .line 506
    move-result-object p2

    .line 507
    invoke-interface {v0, p2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 508
    .line 509
    .line 510
    invoke-static {p0}, Ly2/h;->b(Ly2/h;)Ly2/d;

    .line 511
    .line 512
    .line 513
    move-result-object v2

    .line 514
    const-class v4, Lcom/adguard/android/ui/activity/MainActivity;

    .line 515
    .line 516
    const-string v5, "navigate to import settings by link"

    .line 517
    .line 518
    move-object v3, p1

    .line 519
    move-object v6, p3

    .line 520
    move v7, p4

    .line 521
    invoke-interface/range {v2 .. v7}, Ly2/d;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;Landroid/net/Uri;I)V

    .line 522
    .line 523
    .line 524
    sget-object p1, Ly2/g$a;->a:Ly2/g$a;

    .line 525
    .line 526
    :goto_0
    return-object p1

    .line 527
    :cond_d
    new-instance p1, Le7/l;

    .line 528
    .line 529
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 530
    .line 531
    .line 532
    throw p1
.end method
