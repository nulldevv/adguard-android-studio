.class public final LD7/o$b;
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
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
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
    iput-object p1, p0, LD7/o$b;->e:LD7/o;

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
    .locals 13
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
    iget-object v1, p0, LD7/o$b;->e:LD7/o;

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
    instance-of v1, v0, LD7/h$e;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x1

    .line 17
    if-eqz v1, :cond_2

    .line 18
    .line 19
    iget-object v1, p0, LD7/o$b;->e:LD7/o;

    .line 20
    .line 21
    invoke-virtual {v1}, LD7/o;->T()LJ7/y;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v1}, LJ7/y;->b()LJ7/m;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    const-string v5, "getContainingDeclaration(...)"

    .line 30
    .line 31
    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v4}, Lm8/h;->d(LJ7/m;)Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_1

    .line 39
    .line 40
    instance-of v4, v1, LJ7/l;

    .line 41
    .line 42
    if-eqz v4, :cond_1

    .line 43
    .line 44
    check-cast v1, LJ7/l;

    .line 45
    .line 46
    invoke-interface {v1}, LJ7/l;->y()Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_0

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    new-instance v0, LD7/F;

    .line 54
    .line 55
    new-instance v1, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    iget-object v2, p0, LD7/o$b;->e:LD7/o;

    .line 61
    .line 62
    invoke-virtual {v2}, LD7/o;->T()LJ7/y;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-interface {v2}, LJ7/y;->b()LJ7/m;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v2, " cannot have default arguments"

    .line 74
    .line 75
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-direct {v0, v1}, LD7/F;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw v0

    .line 86
    :cond_1
    :goto_0
    iget-object v1, p0, LD7/o$b;->e:LD7/o;

    .line 87
    .line 88
    invoke-virtual {v1}, LD7/o;->D()LD7/n;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    check-cast v0, LD7/h$e;

    .line 93
    .line 94
    invoke-virtual {v0}, LD7/h$e;->c()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    invoke-virtual {v0}, LD7/h$e;->b()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    iget-object v5, p0, LD7/o$b;->e:LD7/o;

    .line 103
    .line 104
    invoke-virtual {v5}, LD7/o;->C()LE7/e;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    invoke-interface {v5}, LE7/e;->getMember()Ljava/lang/reflect/Member;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    invoke-static {v5}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    invoke-interface {v5}, Ljava/lang/reflect/Member;->getModifiers()I

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    invoke-static {v5}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    xor-int/2addr v5, v3

    .line 124
    invoke-virtual {v1, v4, v0, v5}, LD7/n;->y(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/reflect/Method;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    goto/16 :goto_3

    .line 129
    .line 130
    :cond_2
    instance-of v1, v0, LD7/h$d;

    .line 131
    .line 132
    const/16 v4, 0xa

    .line 133
    .line 134
    if-eqz v1, :cond_5

    .line 135
    .line 136
    iget-object v1, p0, LD7/o$b;->e:LD7/o;

    .line 137
    .line 138
    invoke-virtual {v1}, LD7/j;->H()Z

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-eqz v1, :cond_4

    .line 143
    .line 144
    iget-object v0, p0, LD7/o$b;->e:LD7/o;

    .line 145
    .line 146
    invoke-virtual {v0}, LD7/o;->D()LD7/n;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-interface {v0}, Lkotlin/jvm/internal/e;->k()Ljava/lang/Class;

    .line 151
    .line 152
    .line 153
    move-result-object v6

    .line 154
    iget-object v0, p0, LD7/o$b;->e:LD7/o;

    .line 155
    .line 156
    invoke-virtual {v0}, LD7/j;->getParameters()Ljava/util/List;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    new-instance v7, Ljava/util/ArrayList;

    .line 161
    .line 162
    invoke-static {v0, v4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    invoke-direct {v7, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 167
    .line 168
    .line 169
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    if-eqz v1, :cond_3

    .line 178
    .line 179
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    check-cast v1, LA7/j;

    .line 184
    .line 185
    invoke-interface {v1}, LA7/j;->getName()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-static {v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    invoke-interface {v7, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_3
    sget-object v8, LE7/a$a;->CALL_BY_NAME:LE7/a$a;

    .line 197
    .line 198
    sget-object v9, LE7/a$b;->KOTLIN:LE7/a$b;

    .line 199
    .line 200
    new-instance v0, LE7/a;

    .line 201
    .line 202
    const/4 v10, 0x0

    .line 203
    const/16 v11, 0x10

    .line 204
    .line 205
    const/4 v12, 0x0

    .line 206
    move-object v5, v0

    .line 207
    invoke-direct/range {v5 .. v12}, LE7/a;-><init>(Ljava/lang/Class;Ljava/util/List;LE7/a$a;LE7/a$b;Ljava/util/List;ILkotlin/jvm/internal/h;)V

    .line 208
    .line 209
    .line 210
    return-object v0

    .line 211
    :cond_4
    iget-object v1, p0, LD7/o$b;->e:LD7/o;

    .line 212
    .line 213
    invoke-virtual {v1}, LD7/o;->D()LD7/n;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    check-cast v0, LD7/h$d;

    .line 218
    .line 219
    invoke-virtual {v0}, LD7/h$d;->b()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    invoke-virtual {v1, v0}, LD7/n;->x(Ljava/lang/String;)Ljava/lang/reflect/Constructor;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    goto :goto_3

    .line 228
    :cond_5
    instance-of v1, v0, LD7/h$a;

    .line 229
    .line 230
    if-eqz v1, :cond_7

    .line 231
    .line 232
    check-cast v0, LD7/h$a;

    .line 233
    .line 234
    invoke-virtual {v0}, LD7/h$a;->b()Ljava/util/List;

    .line 235
    .line 236
    .line 237
    move-result-object v10

    .line 238
    iget-object v0, p0, LD7/o$b;->e:LD7/o;

    .line 239
    .line 240
    invoke-virtual {v0}, LD7/o;->D()LD7/n;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    invoke-interface {v0}, Lkotlin/jvm/internal/e;->k()Ljava/lang/Class;

    .line 245
    .line 246
    .line 247
    move-result-object v6

    .line 248
    new-instance v7, Ljava/util/ArrayList;

    .line 249
    .line 250
    invoke-static {v10, v4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 251
    .line 252
    .line 253
    move-result v0

    .line 254
    invoke-direct {v7, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 255
    .line 256
    .line 257
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 262
    .line 263
    .line 264
    move-result v1

    .line 265
    if-eqz v1, :cond_6

    .line 266
    .line 267
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v1

    .line 271
    check-cast v1, Ljava/lang/reflect/Method;

    .line 272
    .line 273
    invoke-virtual {v1}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    invoke-interface {v7, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    goto :goto_2

    .line 281
    :cond_6
    sget-object v8, LE7/a$a;->CALL_BY_NAME:LE7/a$a;

    .line 282
    .line 283
    sget-object v9, LE7/a$b;->JAVA:LE7/a$b;

    .line 284
    .line 285
    new-instance v0, LE7/a;

    .line 286
    .line 287
    move-object v5, v0

    .line 288
    invoke-direct/range {v5 .. v10}, LE7/a;-><init>(Ljava/lang/Class;Ljava/util/List;LE7/a$a;LE7/a$b;Ljava/util/List;)V

    .line 289
    .line 290
    .line 291
    return-object v0

    .line 292
    :cond_7
    move-object v0, v2

    .line 293
    :goto_3
    instance-of v1, v0, Ljava/lang/reflect/Constructor;

    .line 294
    .line 295
    if-eqz v1, :cond_8

    .line 296
    .line 297
    iget-object v1, p0, LD7/o$b;->e:LD7/o;

    .line 298
    .line 299
    check-cast v0, Ljava/lang/reflect/Constructor;

    .line 300
    .line 301
    invoke-virtual {v1}, LD7/o;->T()LJ7/y;

    .line 302
    .line 303
    .line 304
    move-result-object v4

    .line 305
    invoke-static {v1, v0, v4, v3}, LD7/o;->J(LD7/o;Ljava/lang/reflect/Constructor;LJ7/y;Z)LE7/f;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    goto :goto_4

    .line 310
    :cond_8
    instance-of v1, v0, Ljava/lang/reflect/Method;

    .line 311
    .line 312
    if-eqz v1, :cond_a

    .line 313
    .line 314
    iget-object v1, p0, LD7/o$b;->e:LD7/o;

    .line 315
    .line 316
    invoke-virtual {v1}, LD7/o;->T()LJ7/y;

    .line 317
    .line 318
    .line 319
    move-result-object v1

    .line 320
    invoke-interface {v1}, LK7/a;->getAnnotations()LK7/g;

    .line 321
    .line 322
    .line 323
    move-result-object v1

    .line 324
    invoke-static {}, LD7/N;->l()Li8/c;

    .line 325
    .line 326
    .line 327
    move-result-object v4

    .line 328
    invoke-interface {v1, v4}, LK7/g;->f(Li8/c;)LK7/c;

    .line 329
    .line 330
    .line 331
    move-result-object v1

    .line 332
    if-eqz v1, :cond_9

    .line 333
    .line 334
    iget-object v1, p0, LD7/o$b;->e:LD7/o;

    .line 335
    .line 336
    invoke-virtual {v1}, LD7/o;->T()LJ7/y;

    .line 337
    .line 338
    .line 339
    move-result-object v1

    .line 340
    invoke-interface {v1}, LJ7/y;->b()LJ7/m;

    .line 341
    .line 342
    .line 343
    move-result-object v1

    .line 344
    const-string v4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    .line 345
    .line 346
    invoke-static {v1, v4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    check-cast v1, LJ7/e;

    .line 350
    .line 351
    invoke-interface {v1}, LJ7/e;->w()Z

    .line 352
    .line 353
    .line 354
    move-result v1

    .line 355
    if-nez v1, :cond_9

    .line 356
    .line 357
    iget-object v1, p0, LD7/o$b;->e:LD7/o;

    .line 358
    .line 359
    check-cast v0, Ljava/lang/reflect/Method;

    .line 360
    .line 361
    invoke-static {v1, v0}, LD7/o;->L(LD7/o;Ljava/lang/reflect/Method;)LE7/f$h;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    goto :goto_4

    .line 366
    :cond_9
    iget-object v1, p0, LD7/o$b;->e:LD7/o;

    .line 367
    .line 368
    check-cast v0, Ljava/lang/reflect/Method;

    .line 369
    .line 370
    invoke-static {v1, v0}, LD7/o;->M(LD7/o;Ljava/lang/reflect/Method;)LE7/f$h;

    .line 371
    .line 372
    .line 373
    move-result-object v0

    .line 374
    goto :goto_4

    .line 375
    :cond_a
    move-object v0, v2

    .line 376
    :goto_4
    if-eqz v0, :cond_b

    .line 377
    .line 378
    iget-object v1, p0, LD7/o$b;->e:LD7/o;

    .line 379
    .line 380
    invoke-virtual {v1}, LD7/o;->T()LJ7/y;

    .line 381
    .line 382
    .line 383
    move-result-object v1

    .line 384
    invoke-static {v0, v1, v3}, LE7/k;->h(LE7/e;LJ7/b;Z)LE7/e;

    .line 385
    .line 386
    .line 387
    move-result-object v2

    .line 388
    :cond_b
    return-object v2
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LD7/o$b;->a()LE7/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
