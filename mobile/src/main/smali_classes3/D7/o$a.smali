.class public final LD7/o$a;
.super Lkotlin/jvm/internal/r;
.source "KFunctionImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LD7/o;-><init>(LD7/n;Ljava/lang/String;Ljava/lang/String;LJ7/y;Ljava/lang/Object;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LE7/e<",
        "+",
        "Ljava/lang/reflect/Executable;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LE7/e;",
        "Ljava/lang/reflect/Executable;",
        "a",
        "()LE7/e;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LD7/o;


# direct methods
.method public constructor <init>(LD7/o;)V
    .locals 0

    .line 1
    iput-object p1, p0, LD7/o$a;->e:LD7/o;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()LE7/e;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LE7/e<",
            "Ljava/lang/reflect/Executable;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LD7/K;->a:LD7/K;

    .line 2
    .line 3
    iget-object v1, p0, LD7/o$a;->e:LD7/o;

    .line 4
    .line 5
    invoke-virtual {v1}, LD7/o;->T()LJ7/y;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, LD7/K;->g(LJ7/y;)LD7/h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    instance-of v1, v0, LD7/h$d;

    .line 14
    .line 15
    const/16 v2, 0xa

    .line 16
    .line 17
    if-eqz v1, :cond_2

    .line 18
    .line 19
    iget-object v1, p0, LD7/o$a;->e:LD7/o;

    .line 20
    .line 21
    invoke-virtual {v1}, LD7/j;->H()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    iget-object v0, p0, LD7/o$a;->e:LD7/o;

    .line 28
    .line 29
    invoke-virtual {v0}, LD7/o;->D()LD7/n;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v0}, Lkotlin/jvm/internal/e;->k()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    iget-object v0, p0, LD7/o$a;->e:LD7/o;

    .line 38
    .line 39
    invoke-virtual {v0}, LD7/j;->getParameters()Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    new-instance v5, Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-static {v0, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    invoke-direct {v5, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 50
    .line 51
    .line 52
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_0

    .line 61
    .line 62
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    check-cast v1, LA7/j;

    .line 67
    .line 68
    invoke-interface {v1}, LA7/j;->getName()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-static {v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    invoke-interface {v5, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    sget-object v6, LE7/a$a;->POSITIONAL_CALL:LE7/a$a;

    .line 80
    .line 81
    sget-object v7, LE7/a$b;->KOTLIN:LE7/a$b;

    .line 82
    .line 83
    new-instance v0, LE7/a;

    .line 84
    .line 85
    const/4 v8, 0x0

    .line 86
    const/16 v9, 0x10

    .line 87
    .line 88
    const/4 v10, 0x0

    .line 89
    move-object v3, v0

    .line 90
    invoke-direct/range {v3 .. v10}, LE7/a;-><init>(Ljava/lang/Class;Ljava/util/List;LE7/a$a;LE7/a$b;Ljava/util/List;ILkotlin/jvm/internal/h;)V

    .line 91
    .line 92
    .line 93
    return-object v0

    .line 94
    :cond_1
    iget-object v1, p0, LD7/o$a;->e:LD7/o;

    .line 95
    .line 96
    invoke-virtual {v1}, LD7/o;->D()LD7/n;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    check-cast v0, LD7/h$d;

    .line 101
    .line 102
    invoke-virtual {v0}, LD7/h$d;->b()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {v1, v0}, LD7/n;->w(Ljava/lang/String;)Ljava/lang/reflect/Constructor;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    goto/16 :goto_1

    .line 111
    .line 112
    :cond_2
    instance-of v1, v0, LD7/h$e;

    .line 113
    .line 114
    if-eqz v1, :cond_4

    .line 115
    .line 116
    iget-object v1, p0, LD7/o$a;->e:LD7/o;

    .line 117
    .line 118
    invoke-virtual {v1}, LD7/o;->T()LJ7/y;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-interface {v1}, LJ7/y;->b()LJ7/m;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    const-string v3, "getContainingDeclaration(...)"

    .line 127
    .line 128
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    invoke-static {v2}, Lm8/h;->d(LJ7/m;)Z

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    if-eqz v2, :cond_3

    .line 136
    .line 137
    instance-of v2, v1, LJ7/l;

    .line 138
    .line 139
    if-eqz v2, :cond_3

    .line 140
    .line 141
    check-cast v1, LJ7/l;

    .line 142
    .line 143
    invoke-interface {v1}, LJ7/l;->y()Z

    .line 144
    .line 145
    .line 146
    move-result v1

    .line 147
    if-eqz v1, :cond_3

    .line 148
    .line 149
    new-instance v1, LE7/j$b;

    .line 150
    .line 151
    iget-object v2, p0, LD7/o$a;->e:LD7/o;

    .line 152
    .line 153
    invoke-virtual {v2}, LD7/o;->T()LJ7/y;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    iget-object v3, p0, LD7/o$a;->e:LD7/o;

    .line 158
    .line 159
    invoke-virtual {v3}, LD7/o;->D()LD7/n;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    check-cast v0, LD7/h$e;

    .line 164
    .line 165
    invoke-virtual {v0}, LD7/h$e;->b()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    iget-object v4, p0, LD7/o$a;->e:LD7/o;

    .line 170
    .line 171
    invoke-virtual {v4}, LD7/o;->T()LJ7/y;

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    invoke-interface {v4}, LJ7/a;->i()Ljava/util/List;

    .line 176
    .line 177
    .line 178
    move-result-object v4

    .line 179
    const-string v5, "getValueParameters(...)"

    .line 180
    .line 181
    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    invoke-direct {v1, v2, v3, v0, v4}, LE7/j$b;-><init>(LJ7/y;LD7/n;Ljava/lang/String;Ljava/util/List;)V

    .line 185
    .line 186
    .line 187
    return-object v1

    .line 188
    :cond_3
    iget-object v1, p0, LD7/o$a;->e:LD7/o;

    .line 189
    .line 190
    invoke-virtual {v1}, LD7/o;->D()LD7/n;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    check-cast v0, LD7/h$e;

    .line 195
    .line 196
    invoke-virtual {v0}, LD7/h$e;->c()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    invoke-virtual {v0}, LD7/h$e;->b()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    invoke-virtual {v1, v2, v0}, LD7/n;->A(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    goto :goto_1

    .line 209
    :cond_4
    instance-of v1, v0, LD7/h$c;

    .line 210
    .line 211
    if-eqz v1, :cond_5

    .line 212
    .line 213
    check-cast v0, LD7/h$c;

    .line 214
    .line 215
    invoke-virtual {v0}, LD7/h$c;->b()Ljava/lang/reflect/Method;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    goto :goto_1

    .line 220
    :cond_5
    instance-of v1, v0, LD7/h$b;

    .line 221
    .line 222
    if-eqz v1, :cond_a

    .line 223
    .line 224
    check-cast v0, LD7/h$b;

    .line 225
    .line 226
    invoke-virtual {v0}, LD7/h$b;->b()Ljava/lang/reflect/Constructor;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    :goto_1
    instance-of v1, v0, Ljava/lang/reflect/Constructor;

    .line 231
    .line 232
    const/4 v2, 0x0

    .line 233
    if-eqz v1, :cond_6

    .line 234
    .line 235
    iget-object v1, p0, LD7/o$a;->e:LD7/o;

    .line 236
    .line 237
    check-cast v0, Ljava/lang/reflect/Constructor;

    .line 238
    .line 239
    invoke-virtual {v1}, LD7/o;->T()LJ7/y;

    .line 240
    .line 241
    .line 242
    move-result-object v3

    .line 243
    invoke-static {v1, v0, v3, v2}, LD7/o;->J(LD7/o;Ljava/lang/reflect/Constructor;LJ7/y;Z)LE7/f;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    goto :goto_2

    .line 248
    :cond_6
    instance-of v1, v0, Ljava/lang/reflect/Method;

    .line 249
    .line 250
    if-eqz v1, :cond_9

    .line 251
    .line 252
    check-cast v0, Ljava/lang/reflect/Method;

    .line 253
    .line 254
    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 255
    .line 256
    .line 257
    move-result v1

    .line 258
    invoke-static {v1}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    .line 259
    .line 260
    .line 261
    move-result v1

    .line 262
    if-nez v1, :cond_7

    .line 263
    .line 264
    iget-object v1, p0, LD7/o$a;->e:LD7/o;

    .line 265
    .line 266
    invoke-static {v1, v0}, LD7/o;->K(LD7/o;Ljava/lang/reflect/Method;)LE7/f$h;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    goto :goto_2

    .line 271
    :cond_7
    iget-object v1, p0, LD7/o$a;->e:LD7/o;

    .line 272
    .line 273
    invoke-virtual {v1}, LD7/o;->T()LJ7/y;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    invoke-interface {v1}, LK7/a;->getAnnotations()LK7/g;

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    invoke-static {}, LD7/N;->l()Li8/c;

    .line 282
    .line 283
    .line 284
    move-result-object v3

    .line 285
    invoke-interface {v1, v3}, LK7/g;->f(Li8/c;)LK7/c;

    .line 286
    .line 287
    .line 288
    move-result-object v1

    .line 289
    if-eqz v1, :cond_8

    .line 290
    .line 291
    iget-object v1, p0, LD7/o$a;->e:LD7/o;

    .line 292
    .line 293
    invoke-static {v1, v0}, LD7/o;->L(LD7/o;Ljava/lang/reflect/Method;)LE7/f$h;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    goto :goto_2

    .line 298
    :cond_8
    iget-object v1, p0, LD7/o$a;->e:LD7/o;

    .line 299
    .line 300
    invoke-static {v1, v0}, LD7/o;->M(LD7/o;Ljava/lang/reflect/Method;)LE7/f$h;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    :goto_2
    iget-object v1, p0, LD7/o$a;->e:LD7/o;

    .line 305
    .line 306
    invoke-virtual {v1}, LD7/o;->T()LJ7/y;

    .line 307
    .line 308
    .line 309
    move-result-object v1

    .line 310
    const/4 v3, 0x2

    .line 311
    const/4 v4, 0x0

    .line 312
    invoke-static {v0, v1, v2, v3, v4}, LE7/k;->i(LE7/e;LJ7/b;ZILjava/lang/Object;)LE7/e;

    .line 313
    .line 314
    .line 315
    move-result-object v0

    .line 316
    return-object v0

    .line 317
    :cond_9
    new-instance v1, LD7/F;

    .line 318
    .line 319
    new-instance v2, Ljava/lang/StringBuilder;

    .line 320
    .line 321
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 322
    .line 323
    .line 324
    const-string v3, "Could not compute caller for function: "

    .line 325
    .line 326
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 327
    .line 328
    .line 329
    iget-object v3, p0, LD7/o$a;->e:LD7/o;

    .line 330
    .line 331
    invoke-virtual {v3}, LD7/o;->T()LJ7/y;

    .line 332
    .line 333
    .line 334
    move-result-object v3

    .line 335
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 336
    .line 337
    .line 338
    const-string v3, " (member = "

    .line 339
    .line 340
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 341
    .line 342
    .line 343
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 344
    .line 345
    .line 346
    const/16 v0, 0x29

    .line 347
    .line 348
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 349
    .line 350
    .line 351
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    invoke-direct {v1, v0}, LD7/F;-><init>(Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    throw v1

    .line 359
    :cond_a
    instance-of v1, v0, LD7/h$a;

    .line 360
    .line 361
    if-eqz v1, :cond_c

    .line 362
    .line 363
    check-cast v0, LD7/h$a;

    .line 364
    .line 365
    invoke-virtual {v0}, LD7/h$a;->b()Ljava/util/List;

    .line 366
    .line 367
    .line 368
    move-result-object v8

    .line 369
    iget-object v0, p0, LD7/o$a;->e:LD7/o;

    .line 370
    .line 371
    invoke-virtual {v0}, LD7/o;->D()LD7/n;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    invoke-interface {v0}, Lkotlin/jvm/internal/e;->k()Ljava/lang/Class;

    .line 376
    .line 377
    .line 378
    move-result-object v4

    .line 379
    new-instance v5, Ljava/util/ArrayList;

    .line 380
    .line 381
    invoke-static {v8, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 382
    .line 383
    .line 384
    move-result v0

    .line 385
    invoke-direct {v5, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 386
    .line 387
    .line 388
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 389
    .line 390
    .line 391
    move-result-object v0

    .line 392
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 393
    .line 394
    .line 395
    move-result v1

    .line 396
    if-eqz v1, :cond_b

    .line 397
    .line 398
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    move-result-object v1

    .line 402
    check-cast v1, Ljava/lang/reflect/Method;

    .line 403
    .line 404
    invoke-virtual {v1}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    move-result-object v1

    .line 408
    invoke-interface {v5, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 409
    .line 410
    .line 411
    goto :goto_3

    .line 412
    :cond_b
    sget-object v6, LE7/a$a;->POSITIONAL_CALL:LE7/a$a;

    .line 413
    .line 414
    sget-object v7, LE7/a$b;->JAVA:LE7/a$b;

    .line 415
    .line 416
    new-instance v0, LE7/a;

    .line 417
    .line 418
    move-object v3, v0

    .line 419
    invoke-direct/range {v3 .. v8}, LE7/a;-><init>(Ljava/lang/Class;Ljava/util/List;LE7/a$a;LE7/a$b;Ljava/util/List;)V

    .line 420
    .line 421
    .line 422
    return-object v0

    .line 423
    :cond_c
    new-instance v0, Le7/l;

    .line 424
    .line 425
    invoke-direct {v0}, Le7/l;-><init>()V

    .line 426
    .line 427
    .line 428
    throw v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LD7/o$a;->a()LE7/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
