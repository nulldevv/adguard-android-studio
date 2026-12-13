.class public final LG7/d;
.super LU6/a;
.source "DeserializedClassDescriptor.kt"

# interfaces
.implements LR6/m;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG7/d$a;,
        LG7/d$b;,
        LG7/d$c;
    }
.end annotation


# instance fields
.field public final A:LH7/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH7/i<",
            "Ljava/util/Collection<",
            "LR6/d;",
            ">;>;"
        }
    .end annotation
.end field

.field public final B:LH7/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH7/j<",
            "LR6/e;",
            ">;"
        }
    .end annotation
.end field

.field public final C:LH7/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH7/i<",
            "Ljava/util/Collection<",
            "LR6/e;",
            ">;>;"
        }
    .end annotation
.end field

.field public final D:LH7/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH7/j<",
            "LR6/i0<",
            "LI7/O;",
            ">;>;"
        }
    .end annotation
.end field

.field public final E:LE7/A$a;

.field public final F:LS6/g;

.field public final m:Ll7/c;

.field public final n:Ln7/a;

.field public final o:LR6/b0;

.field public final p:Lq7/b;

.field public final q:LR6/E;

.field public final r:LR6/u;

.field public final s:LR6/f;

.field public final t:LE7/m;

.field public final u:LB7/i;

.field public final v:LG7/d$b;

.field public final w:LR6/Z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LR6/Z<",
            "LG7/d$a;",
            ">;"
        }
    .end annotation
.end field

.field public final x:LG7/d$c;

.field public final y:LR6/m;

.field public final z:LH7/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH7/j<",
            "LR6/d;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LE7/m;Ll7/c;Ln7/c;Ln7/a;LR6/b0;)V
    .locals 8

    .line 1
    const-string v0, "outerContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "classProto"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "nameResolver"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "metadataVersion"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "sourceElement"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, LE7/m;->h()LH7/n;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p2}, Ll7/c;->F0()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    invoke-static {p3, v1}, LE7/y;->a(Ln7/c;I)Lq7/b;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Lq7/b;->j()Lq7/f;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-direct {p0, v0, v1}, LU6/a;-><init>(LH7/n;Lq7/f;)V

    .line 43
    .line 44
    .line 45
    iput-object p2, p0, LG7/d;->m:Ll7/c;

    .line 46
    .line 47
    iput-object p4, p0, LG7/d;->n:Ln7/a;

    .line 48
    .line 49
    iput-object p5, p0, LG7/d;->o:LR6/b0;

    .line 50
    .line 51
    invoke-virtual {p2}, Ll7/c;->F0()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    invoke-static {p3, v0}, LE7/y;->a(Ln7/c;I)Lq7/b;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, LG7/d;->p:Lq7/b;

    .line 60
    .line 61
    sget-object v0, LE7/B;->a:LE7/B;

    .line 62
    .line 63
    sget-object v1, Ln7/b;->e:Ln7/b$d;

    .line 64
    .line 65
    invoke-virtual {p2}, Ll7/c;->E0()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    invoke-virtual {v1, v2}, Ln7/b$d;->d(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    check-cast v1, Ll7/k;

    .line 74
    .line 75
    invoke-virtual {v0, v1}, LE7/B;->b(Ll7/k;)LR6/E;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    iput-object v1, p0, LG7/d;->q:LR6/E;

    .line 80
    .line 81
    sget-object v1, Ln7/b;->d:Ln7/b$d;

    .line 82
    .line 83
    invoke-virtual {p2}, Ll7/c;->E0()I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    invoke-virtual {v1, v2}, Ln7/b$d;->d(I)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    check-cast v1, Ll7/x;

    .line 92
    .line 93
    invoke-static {v0, v1}, LE7/C;->a(LE7/B;Ll7/x;)LR6/u;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    iput-object v1, p0, LG7/d;->r:LR6/u;

    .line 98
    .line 99
    sget-object v1, Ln7/b;->f:Ln7/b$d;

    .line 100
    .line 101
    invoke-virtual {p2}, Ll7/c;->E0()I

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    invoke-virtual {v1, v2}, Ln7/b$d;->d(I)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    check-cast v1, Ll7/c$c;

    .line 110
    .line 111
    invoke-virtual {v0, v1}, LE7/B;->a(Ll7/c$c;)LR6/f;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    iput-object v0, p0, LG7/d;->s:LR6/f;

    .line 116
    .line 117
    invoke-virtual {p2}, Ll7/c;->h1()Ljava/util/List;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    const-string v1, "getTypeParameterList(...)"

    .line 122
    .line 123
    invoke-static {v3, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    new-instance v5, Ln7/g;

    .line 127
    .line 128
    invoke-virtual {p2}, Ll7/c;->i1()Ll7/t;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    const-string v2, "getTypeTable(...)"

    .line 133
    .line 134
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-direct {v5, v1}, Ln7/g;-><init>(Ll7/t;)V

    .line 138
    .line 139
    .line 140
    sget-object v1, Ln7/h;->b:Ln7/h$a;

    .line 141
    .line 142
    invoke-virtual {p2}, Ll7/c;->k1()Ll7/w;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    const-string v4, "getVersionRequirementTable(...)"

    .line 147
    .line 148
    invoke-static {v2, v4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v1, v2}, Ln7/h$a;->a(Ll7/w;)Ln7/h;

    .line 152
    .line 153
    .line 154
    move-result-object v6

    .line 155
    move-object v1, p1

    .line 156
    move-object v2, p0

    .line 157
    move-object v4, p3

    .line 158
    move-object v7, p4

    .line 159
    invoke-virtual/range {v1 .. v7}, LE7/m;->a(LR6/m;Ljava/util/List;Ln7/c;Ln7/g;Ln7/h;Ln7/a;)LE7/m;

    .line 160
    .line 161
    .line 162
    move-result-object p3

    .line 163
    iput-object p3, p0, LG7/d;->t:LE7/m;

    .line 164
    .line 165
    sget-object p4, LR6/f;->ENUM_CLASS:LR6/f;

    .line 166
    .line 167
    if-ne v0, p4, :cond_2

    .line 168
    .line 169
    sget-object v1, Ln7/b;->m:Ln7/b$b;

    .line 170
    .line 171
    invoke-virtual {p2}, Ll7/c;->E0()I

    .line 172
    .line 173
    .line 174
    move-result v2

    .line 175
    invoke-virtual {v1, v2}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    const-string v2, "get(...)"

    .line 180
    .line 181
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    if-nez v1, :cond_1

    .line 189
    .line 190
    invoke-virtual {p3}, LE7/m;->c()LE7/k;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    invoke-virtual {v1}, LE7/k;->i()LE7/q;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    invoke-interface {v1}, LE7/q;->a()Ljava/lang/Boolean;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 203
    .line 204
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v1

    .line 208
    if-eqz v1, :cond_0

    .line 209
    .line 210
    goto :goto_0

    .line 211
    :cond_0
    const/4 v1, 0x0

    .line 212
    goto :goto_1

    .line 213
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 214
    :goto_1
    new-instance v2, LB7/l;

    .line 215
    .line 216
    invoke-virtual {p3}, LE7/m;->h()LH7/n;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    invoke-direct {v2, v3, p0, v1}, LB7/l;-><init>(LH7/n;LR6/e;Z)V

    .line 221
    .line 222
    .line 223
    goto :goto_2

    .line 224
    :cond_2
    sget-object v2, LB7/h$b;->b:LB7/h$b;

    .line 225
    .line 226
    :goto_2
    iput-object v2, p0, LG7/d;->u:LB7/i;

    .line 227
    .line 228
    new-instance v1, LG7/d$b;

    .line 229
    .line 230
    invoke-direct {v1, p0}, LG7/d$b;-><init>(LG7/d;)V

    .line 231
    .line 232
    .line 233
    iput-object v1, p0, LG7/d;->v:LG7/d$b;

    .line 234
    .line 235
    sget-object v1, LR6/Z;->e:LR6/Z$a;

    .line 236
    .line 237
    invoke-virtual {p3}, LE7/m;->h()LH7/n;

    .line 238
    .line 239
    .line 240
    move-result-object v2

    .line 241
    invoke-virtual {p3}, LE7/m;->c()LE7/k;

    .line 242
    .line 243
    .line 244
    move-result-object v3

    .line 245
    invoke-virtual {v3}, LE7/k;->n()LJ7/l;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    invoke-interface {v3}, LJ7/l;->d()LJ7/g;

    .line 250
    .line 251
    .line 252
    move-result-object v3

    .line 253
    new-instance v4, LG7/d$i;

    .line 254
    .line 255
    invoke-direct {v4, p0}, LG7/d$i;-><init>(Ljava/lang/Object;)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v1, p0, v2, v3, v4}, LR6/Z$a;->a(LR6/e;LH7/n;LJ7/g;Lkotlin/jvm/functions/Function1;)LR6/Z;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    iput-object v1, p0, LG7/d;->w:LR6/Z;

    .line 263
    .line 264
    const/4 v1, 0x0

    .line 265
    if-ne v0, p4, :cond_3

    .line 266
    .line 267
    new-instance p4, LG7/d$c;

    .line 268
    .line 269
    invoke-direct {p4, p0}, LG7/d$c;-><init>(LG7/d;)V

    .line 270
    .line 271
    .line 272
    goto :goto_3

    .line 273
    :cond_3
    move-object p4, v1

    .line 274
    :goto_3
    iput-object p4, p0, LG7/d;->x:LG7/d$c;

    .line 275
    .line 276
    invoke-virtual {p1}, LE7/m;->e()LR6/m;

    .line 277
    .line 278
    .line 279
    move-result-object p1

    .line 280
    iput-object p1, p0, LG7/d;->y:LR6/m;

    .line 281
    .line 282
    invoke-virtual {p3}, LE7/m;->h()LH7/n;

    .line 283
    .line 284
    .line 285
    move-result-object p4

    .line 286
    new-instance v0, LG7/d$j;

    .line 287
    .line 288
    invoke-direct {v0, p0}, LG7/d$j;-><init>(LG7/d;)V

    .line 289
    .line 290
    .line 291
    invoke-interface {p4, v0}, LH7/n;->d(LB6/a;)LH7/j;

    .line 292
    .line 293
    .line 294
    move-result-object p4

    .line 295
    iput-object p4, p0, LG7/d;->z:LH7/j;

    .line 296
    .line 297
    invoke-virtual {p3}, LE7/m;->h()LH7/n;

    .line 298
    .line 299
    .line 300
    move-result-object p4

    .line 301
    new-instance v0, LG7/d$h;

    .line 302
    .line 303
    invoke-direct {v0, p0}, LG7/d$h;-><init>(LG7/d;)V

    .line 304
    .line 305
    .line 306
    invoke-interface {p4, v0}, LH7/n;->a(LB6/a;)LH7/i;

    .line 307
    .line 308
    .line 309
    move-result-object p4

    .line 310
    iput-object p4, p0, LG7/d;->A:LH7/i;

    .line 311
    .line 312
    invoke-virtual {p3}, LE7/m;->h()LH7/n;

    .line 313
    .line 314
    .line 315
    move-result-object p4

    .line 316
    new-instance v0, LG7/d$e;

    .line 317
    .line 318
    invoke-direct {v0, p0}, LG7/d$e;-><init>(LG7/d;)V

    .line 319
    .line 320
    .line 321
    invoke-interface {p4, v0}, LH7/n;->d(LB6/a;)LH7/j;

    .line 322
    .line 323
    .line 324
    move-result-object p4

    .line 325
    iput-object p4, p0, LG7/d;->B:LH7/j;

    .line 326
    .line 327
    invoke-virtual {p3}, LE7/m;->h()LH7/n;

    .line 328
    .line 329
    .line 330
    move-result-object p4

    .line 331
    new-instance v0, LG7/d$k;

    .line 332
    .line 333
    invoke-direct {v0, p0}, LG7/d$k;-><init>(LG7/d;)V

    .line 334
    .line 335
    .line 336
    invoke-interface {p4, v0}, LH7/n;->a(LB6/a;)LH7/i;

    .line 337
    .line 338
    .line 339
    move-result-object p4

    .line 340
    iput-object p4, p0, LG7/d;->C:LH7/i;

    .line 341
    .line 342
    invoke-virtual {p3}, LE7/m;->h()LH7/n;

    .line 343
    .line 344
    .line 345
    move-result-object p4

    .line 346
    new-instance v0, LG7/d$l;

    .line 347
    .line 348
    invoke-direct {v0, p0}, LG7/d$l;-><init>(LG7/d;)V

    .line 349
    .line 350
    .line 351
    invoke-interface {p4, v0}, LH7/n;->d(LB6/a;)LH7/j;

    .line 352
    .line 353
    .line 354
    move-result-object p4

    .line 355
    iput-object p4, p0, LG7/d;->D:LH7/j;

    .line 356
    .line 357
    new-instance p4, LE7/A$a;

    .line 358
    .line 359
    invoke-virtual {p3}, LE7/m;->g()Ln7/c;

    .line 360
    .line 361
    .line 362
    move-result-object v4

    .line 363
    invoke-virtual {p3}, LE7/m;->j()Ln7/g;

    .line 364
    .line 365
    .line 366
    move-result-object v5

    .line 367
    instance-of v0, p1, LG7/d;

    .line 368
    .line 369
    if-eqz v0, :cond_4

    .line 370
    .line 371
    check-cast p1, LG7/d;

    .line 372
    .line 373
    goto :goto_4

    .line 374
    :cond_4
    move-object p1, v1

    .line 375
    :goto_4
    if-eqz p1, :cond_5

    .line 376
    .line 377
    iget-object v1, p1, LG7/d;->E:LE7/A$a;

    .line 378
    .line 379
    :cond_5
    move-object v7, v1

    .line 380
    move-object v2, p4

    .line 381
    move-object v3, p2

    .line 382
    move-object v6, p5

    .line 383
    invoke-direct/range {v2 .. v7}, LE7/A$a;-><init>(Ll7/c;Ln7/c;Ln7/g;LR6/b0;LE7/A$a;)V

    .line 384
    .line 385
    .line 386
    iput-object p4, p0, LG7/d;->E:LE7/A$a;

    .line 387
    .line 388
    sget-object p1, Ln7/b;->c:Ln7/b$b;

    .line 389
    .line 390
    invoke-virtual {p2}, Ll7/c;->E0()I

    .line 391
    .line 392
    .line 393
    move-result p2

    .line 394
    invoke-virtual {p1, p2}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    .line 395
    .line 396
    .line 397
    move-result-object p1

    .line 398
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 399
    .line 400
    .line 401
    move-result p1

    .line 402
    if-nez p1, :cond_6

    .line 403
    .line 404
    sget-object p1, LS6/g;->b:LS6/g$a;

    .line 405
    .line 406
    invoke-virtual {p1}, LS6/g$a;->b()LS6/g;

    .line 407
    .line 408
    .line 409
    move-result-object p1

    .line 410
    goto :goto_5

    .line 411
    :cond_6
    new-instance p1, LG7/n;

    .line 412
    .line 413
    invoke-virtual {p3}, LE7/m;->h()LH7/n;

    .line 414
    .line 415
    .line 416
    move-result-object p2

    .line 417
    new-instance p3, LG7/d$d;

    .line 418
    .line 419
    invoke-direct {p3, p0}, LG7/d$d;-><init>(LG7/d;)V

    .line 420
    .line 421
    .line 422
    invoke-direct {p1, p2, p3}, LG7/n;-><init>(LH7/n;LB6/a;)V

    .line 423
    .line 424
    .line 425
    :goto_5
    iput-object p1, p0, LG7/d;->F:LS6/g;

    .line 426
    .line 427
    return-void
.end method

.method public static final synthetic H0(LG7/d;)LR6/e;
    .locals 0

    .line 1
    invoke-virtual {p0}, LG7/d;->Q0()LR6/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic I0(LG7/d;)Ljava/util/Collection;
    .locals 0

    .line 1
    invoke-virtual {p0}, LG7/d;->R0()Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic J0(LG7/d;)LR6/d;
    .locals 0

    .line 1
    invoke-virtual {p0}, LG7/d;->S0()LR6/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic K0(LG7/d;)Ljava/util/Collection;
    .locals 0

    .line 1
    invoke-virtual {p0}, LG7/d;->U0()Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic L0(LG7/d;)LR6/i0;
    .locals 0

    .line 1
    invoke-virtual {p0}, LG7/d;->V0()LR6/i0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic M0(LG7/d;)Lq7/b;
    .locals 0

    .line 1
    iget-object p0, p0, LG7/d;->p:Lq7/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic N0(LG7/d;)LG7/d$c;
    .locals 0

    .line 1
    iget-object p0, p0, LG7/d;->x:LG7/d$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic O0(LG7/d;)LG7/d$b;
    .locals 0

    .line 1
    iget-object p0, p0, LG7/d;->v:LG7/d$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic P0(LG7/d;Lq7/f;)LI7/O;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LG7/d;->c1(Lq7/f;)LI7/O;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public C0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public D0()Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/Y;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/d;->m:Ll7/c;

    .line 2
    .line 3
    iget-object v1, p0, LG7/d;->t:LE7/m;

    .line 4
    .line 5
    invoke-virtual {v1}, LE7/m;->j()Ln7/g;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, Ln7/f;->b(Ll7/c;Ln7/g;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Ljava/util/ArrayList;

    .line 14
    .line 15
    const/16 v2, 0xa

    .line 16
    .line 17
    invoke-static {v0, v2}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Ll7/q;

    .line 39
    .line 40
    iget-object v3, p0, LG7/d;->t:LE7/m;

    .line 41
    .line 42
    invoke-virtual {v3}, LE7/m;->i()LE7/E;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v3, v2}, LE7/E;->q(Ll7/q;)LI7/G;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    new-instance v3, LU6/F;

    .line 51
    .line 52
    invoke-virtual {p0}, LU6/a;->F0()LR6/Y;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    new-instance v5, LC7/b;

    .line 57
    .line 58
    const/4 v6, 0x0

    .line 59
    invoke-direct {v5, p0, v2, v6, v6}, LC7/b;-><init>(LR6/e;LI7/G;Lq7/f;LC7/g;)V

    .line 60
    .line 61
    .line 62
    sget-object v2, LS6/g;->b:LS6/g$a;

    .line 63
    .line 64
    invoke-virtual {v2}, LS6/g$a;->b()LS6/g;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-direct {v3, v4, v5, v2}, LU6/F;-><init>(LR6/m;LC7/g;LS6/g;)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_0
    return-object v1
.end method

.method public E0()Z
    .locals 2

    .line 1
    sget-object v0, Ln7/b;->h:Ln7/b$b;

    .line 2
    .line 3
    iget-object v1, p0, LG7/d;->m:Ll7/c;

    .line 4
    .line 5
    invoke-virtual {v1}, Ll7/c;->E0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "get(...)"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
.end method

.method public G()Z
    .locals 4

    .line 1
    sget-object v0, Ln7/b;->k:Ln7/b$b;

    .line 2
    .line 3
    iget-object v1, p0, LG7/d;->m:Ll7/c;

    .line 4
    .line 5
    invoke-virtual {v1}, Ll7/c;->E0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "get(...)"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, LG7/d;->n:Ln7/a;

    .line 25
    .line 26
    const/4 v1, 0x4

    .line 27
    const/4 v2, 0x2

    .line 28
    const/4 v3, 0x1

    .line 29
    invoke-virtual {v0, v3, v1, v2}, Ln7/a;->c(III)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v3, 0x0

    .line 37
    :goto_0
    return v3
.end method

.method public I()Z
    .locals 2

    .line 1
    sget-object v0, Ln7/b;->j:Ln7/b$b;

    .line 2
    .line 3
    iget-object v1, p0, LG7/d;->m:Ll7/c;

    .line 4
    .line 5
    invoke-virtual {v1}, Ll7/c;->E0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "get(...)"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
.end method

.method public J()Z
    .locals 2

    .line 1
    sget-object v0, Ln7/b;->g:Ln7/b$b;

    .line 2
    .line 3
    iget-object v1, p0, LG7/d;->m:Ll7/c;

    .line 4
    .line 5
    invoke-virtual {v1}, Ll7/c;->E0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "get(...)"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
.end method

.method public O()LR6/d;
    .locals 1

    .line 1
    iget-object v0, p0, LG7/d;->z:LH7/j;

    .line 2
    .line 3
    invoke-interface {v0}, LB6/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LR6/d;

    .line 8
    .line 9
    return-object v0
.end method

.method public bridge synthetic P()LB7/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG7/d;->a1()LB7/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final Q0()LR6/e;
    .locals 4

    .line 1
    iget-object v0, p0, LG7/d;->m:Ll7/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Ll7/c;->l1()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-object v1

    .line 11
    :cond_0
    iget-object v0, p0, LG7/d;->t:LE7/m;

    .line 12
    .line 13
    invoke-virtual {v0}, LE7/m;->g()Ln7/c;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v2, p0, LG7/d;->m:Ll7/c;

    .line 18
    .line 19
    invoke-virtual {v2}, Ll7/c;->r0()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-static {v0, v2}, LE7/y;->b(Ln7/c;I)Lq7/f;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p0}, LG7/d;->Y0()LG7/d$a;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    sget-object v3, LZ6/d;->FROM_DESERIALIZATION:LZ6/d;

    .line 32
    .line 33
    invoke-virtual {v2, v0, v3}, LG7/d$a;->e(Lq7/f;LZ6/b;)LR6/h;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    instance-of v2, v0, LR6/e;

    .line 38
    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    move-object v1, v0

    .line 42
    check-cast v1, LR6/e;

    .line 43
    .line 44
    :cond_1
    return-object v1
.end method

.method public R()LR6/e;
    .locals 1

    .line 1
    iget-object v0, p0, LG7/d;->B:LH7/j;

    .line 2
    .line 3
    invoke-interface {v0}, LB6/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LR6/e;

    .line 8
    .line 9
    return-object v0
.end method

.method public final R0()Ljava/util/Collection;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "LR6/d;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LG7/d;->T0()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LG7/d;->O()LR6/d;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v1}, Ln6/q;->q(Ljava/lang/Object;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v0, v1}, Ln6/q;->H0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, LG7/d;->t:LE7/m;

    .line 18
    .line 19
    invoke-virtual {v1}, LE7/m;->c()LE7/k;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, LE7/k;->c()LT6/a;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-interface {v1, p0}, LT6/a;->a(LR6/e;)Ljava/util/Collection;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v0, v1}, Ln6/q;->H0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method

.method public final S0()LR6/d;
    .locals 6

    .line 1
    iget-object v0, p0, LG7/d;->s:LR6/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LR6/f;->isSingleton()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v0, LR6/b0;->a:LR6/b0;

    .line 10
    .line 11
    invoke-static {p0, v0}, Lu7/e;->l(LR6/e;LR6/b0;)LU6/f;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0}, LU6/a;->r()LI7/O;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, LU6/p;->d1(LI7/G;)V

    .line 20
    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_0
    iget-object v0, p0, LG7/d;->m:Ll7/c;

    .line 24
    .line 25
    invoke-virtual {v0}, Ll7/c;->u0()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "getConstructorList(...)"

    .line 30
    .line 31
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    const/4 v2, 0x0

    .line 43
    const/4 v3, 0x1

    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    move-object v4, v1

    .line 51
    check-cast v4, Ll7/d;

    .line 52
    .line 53
    sget-object v5, Ln7/b;->n:Ln7/b$b;

    .line 54
    .line 55
    invoke-virtual {v4}, Ll7/d;->J()I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    invoke-virtual {v5, v4}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    xor-int/2addr v4, v3

    .line 68
    if-eqz v4, :cond_1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_2
    move-object v1, v2

    .line 72
    :goto_0
    check-cast v1, Ll7/d;

    .line 73
    .line 74
    if-eqz v1, :cond_3

    .line 75
    .line 76
    iget-object v0, p0, LG7/d;->t:LE7/m;

    .line 77
    .line 78
    invoke-virtual {v0}, LE7/m;->f()LE7/x;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v0, v1, v3}, LE7/x;->i(Ll7/d;Z)LR6/d;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    :cond_3
    return-object v2
.end method

.method public final T0()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/d;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/d;->m:Ll7/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Ll7/c;->u0()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getConstructorList(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    move-object v3, v2

    .line 32
    check-cast v3, Ll7/d;

    .line 33
    .line 34
    sget-object v4, Ln7/b;->n:Ln7/b$b;

    .line 35
    .line 36
    invoke-virtual {v3}, Ll7/d;->J()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    invoke-virtual {v4, v3}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    const-string v4, "get(...)"

    .line 45
    .line 46
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-eqz v3, :cond_0

    .line 54
    .line 55
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 60
    .line 61
    const/16 v2, 0xa

    .line 62
    .line 63
    invoke-static {v1, v2}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 68
    .line 69
    .line 70
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_2

    .line 79
    .line 80
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    check-cast v2, Ll7/d;

    .line 85
    .line 86
    iget-object v3, p0, LG7/d;->t:LE7/m;

    .line 87
    .line 88
    invoke-virtual {v3}, LE7/m;->f()LE7/x;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-static {v2}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    const/4 v4, 0x0

    .line 96
    invoke-virtual {v3, v2, v4}, LE7/x;->i(Ll7/d;Z)LR6/d;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_2
    return-object v0
.end method

.method public final U0()Ljava/util/Collection;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "LR6/e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/d;->q:LR6/E;

    .line 2
    .line 3
    sget-object v1, LR6/E;->SEALED:LR6/E;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    iget-object v0, p0, LG7/d;->m:Ll7/c;

    .line 13
    .line 14
    invoke-virtual {v0}, Ll7/c;->X0()Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    xor-int/lit8 v1, v1, 0x1

    .line 26
    .line 27
    if-eqz v1, :cond_3

    .line 28
    .line 29
    new-instance v1, Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Ljava/lang/Integer;

    .line 49
    .line 50
    iget-object v3, p0, LG7/d;->t:LE7/m;

    .line 51
    .line 52
    invoke-virtual {v3}, LE7/m;->c()LE7/k;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    iget-object v4, p0, LG7/d;->t:LE7/m;

    .line 57
    .line 58
    invoke-virtual {v4}, LE7/m;->g()Ln7/c;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-static {v2}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    invoke-static {v4, v2}, LE7/y;->a(Ln7/c;I)Lq7/b;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v3, v2}, LE7/k;->b(Lq7/b;)LR6/e;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    if-eqz v2, :cond_1

    .line 78
    .line 79
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_2
    return-object v1

    .line 84
    :cond_3
    sget-object v0, Lu7/a;->a:Lu7/a;

    .line 85
    .line 86
    const/4 v1, 0x0

    .line 87
    invoke-virtual {v0, p0, v1}, Lu7/a;->a(LR6/e;Z)Ljava/util/Collection;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    return-object v0
.end method

.method public final V0()LR6/i0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LR6/i0<",
            "LI7/O;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LG7/d;->isInline()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, LG7/d;->G()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-object v1

    .line 15
    :cond_0
    iget-object v0, p0, LG7/d;->m:Ll7/c;

    .line 16
    .line 17
    iget-object v2, p0, LG7/d;->t:LE7/m;

    .line 18
    .line 19
    invoke-virtual {v2}, LE7/m;->g()Ln7/c;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    iget-object v3, p0, LG7/d;->t:LE7/m;

    .line 24
    .line 25
    invoke-virtual {v3}, LE7/m;->j()Ln7/g;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    new-instance v4, LG7/d$f;

    .line 30
    .line 31
    iget-object v5, p0, LG7/d;->t:LE7/m;

    .line 32
    .line 33
    invoke-virtual {v5}, LE7/m;->i()LE7/E;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    invoke-direct {v4, v5}, LG7/d$f;-><init>(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    new-instance v5, LG7/d$g;

    .line 41
    .line 42
    invoke-direct {v5, p0}, LG7/d$g;-><init>(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v0, v2, v3, v4, v5}, LE7/G;->a(Ll7/c;Ln7/c;Ln7/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LR6/i0;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    return-object v0

    .line 52
    :cond_1
    iget-object v0, p0, LG7/d;->n:Ln7/a;

    .line 53
    .line 54
    const/4 v2, 0x5

    .line 55
    const/4 v3, 0x1

    .line 56
    invoke-virtual {v0, v3, v2, v3}, Ln7/a;->c(III)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-nez v0, :cond_4

    .line 61
    .line 62
    invoke-virtual {p0}, LG7/d;->O()LR6/d;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    if-eqz v0, :cond_3

    .line 67
    .line 68
    invoke-interface {v0}, LR6/a;->i()Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    const-string v1, "getValueParameters(...)"

    .line 73
    .line 74
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-static {v0}, Ln6/q;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, LR6/k0;

    .line 82
    .line 83
    invoke-interface {v0}, LR6/J;->getName()Lq7/f;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    const-string v1, "getName(...)"

    .line 88
    .line 89
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v0}, LG7/d;->c1(Lq7/f;)LI7/O;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    if-eqz v1, :cond_2

    .line 97
    .line 98
    new-instance v2, LR6/z;

    .line 99
    .line 100
    invoke-direct {v2, v0, v1}, LR6/z;-><init>(Lq7/f;LM7/j;)V

    .line 101
    .line 102
    .line 103
    return-object v2

    .line 104
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 105
    .line 106
    new-instance v1, Ljava/lang/StringBuilder;

    .line 107
    .line 108
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 109
    .line 110
    .line 111
    const-string v2, "Value class has no underlying property: "

    .line 112
    .line 113
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    throw v0

    .line 131
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 132
    .line 133
    new-instance v1, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 136
    .line 137
    .line 138
    const-string v2, "Inline class has no primary constructor: "

    .line 139
    .line 140
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    throw v0

    .line 158
    :cond_4
    return-object v1
.end method

.method public final W0()LE7/m;
    .locals 1

    .line 1
    iget-object v0, p0, LG7/d;->t:LE7/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public final X0()Ll7/c;
    .locals 1

    .line 1
    iget-object v0, p0, LG7/d;->m:Ll7/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final Y0()LG7/d$a;
    .locals 2

    .line 1
    iget-object v0, p0, LG7/d;->w:LR6/Z;

    .line 2
    .line 3
    iget-object v1, p0, LG7/d;->t:LE7/m;

    .line 4
    .line 5
    invoke-virtual {v1}, LE7/m;->c()LE7/k;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, LE7/k;->n()LJ7/l;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, LJ7/l;->d()LJ7/g;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LR6/Z;->c(LJ7/g;)LB7/h;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, LG7/d$a;

    .line 22
    .line 23
    return-object v0
.end method

.method public final Z0()Ln7/a;
    .locals 1

    .line 1
    iget-object v0, p0, LG7/d;->n:Ln7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public a1()LB7/i;
    .locals 1

    .line 1
    iget-object v0, p0, LG7/d;->u:LB7/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()LR6/m;
    .locals 1

    .line 1
    iget-object v0, p0, LG7/d;->y:LR6/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b1()LE7/A$a;
    .locals 1

    .line 1
    iget-object v0, p0, LG7/d;->E:LE7/A$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c1(Lq7/f;)LI7/O;
    .locals 5

    .line 1
    invoke-virtual {p0}, LG7/d;->Y0()LG7/d$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LZ6/d;->FROM_DESERIALIZATION:LZ6/d;

    .line 6
    .line 7
    invoke-virtual {v0, p1, v1}, LG7/d$a;->c(Lq7/f;LZ6/b;)Ljava/util/Collection;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const/4 v0, 0x0

    .line 16
    const/4 v1, 0x0

    .line 17
    move-object v2, v0

    .line 18
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_2

    .line 23
    .line 24
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    move-object v4, v3

    .line 29
    check-cast v4, LR6/V;

    .line 30
    .line 31
    invoke-interface {v4}, LR6/a;->h0()LR6/Y;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    if-nez v4, :cond_0

    .line 36
    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    :goto_1
    move-object v2, v0

    .line 40
    goto :goto_2

    .line 41
    :cond_1
    const/4 v1, 0x1

    .line 42
    move-object v2, v3

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    if-nez v1, :cond_3

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_3
    :goto_2
    check-cast v2, LR6/V;

    .line 48
    .line 49
    if-eqz v2, :cond_4

    .line 50
    .line 51
    invoke-interface {v2}, LR6/j0;->getType()LI7/G;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    :cond_4
    check-cast v0, LI7/O;

    .line 56
    .line 57
    return-object v0
.end method

.method public final d1(Lq7/f;)Z
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LG7/d;->Y0()LG7/d$a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, LG7/h;->q()Ljava/util/Set;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public g()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "LR6/d;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/d;->A:LH7/i;

    .line 2
    .line 3
    invoke-interface {v0}, LB6/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/Collection;

    .line 8
    .line 9
    return-object v0
.end method

.method public getAnnotations()LS6/g;
    .locals 1

    .line 1
    iget-object v0, p0, LG7/d;->F:LS6/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSource()LR6/b0;
    .locals 1

    .line 1
    iget-object v0, p0, LG7/d;->o:LR6/b0;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVisibility()LR6/u;
    .locals 1

    .line 1
    iget-object v0, p0, LG7/d;->r:LR6/u;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()LI7/h0;
    .locals 1

    .line 1
    iget-object v0, p0, LG7/d;->v:LG7/d$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public isExternal()Z
    .locals 2

    .line 1
    sget-object v0, Ln7/b;->i:Ln7/b$b;

    .line 2
    .line 3
    iget-object v1, p0, LG7/d;->m:Ll7/c;

    .line 4
    .line 5
    invoke-virtual {v1}, Ll7/c;->E0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "get(...)"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
.end method

.method public isInline()Z
    .locals 3

    .line 1
    sget-object v0, Ln7/b;->k:Ln7/b$b;

    .line 2
    .line 3
    iget-object v1, p0, LG7/d;->m:Ll7/c;

    .line 4
    .line 5
    invoke-virtual {v1}, Ll7/c;->E0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "get(...)"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, LG7/d;->n:Ln7/a;

    .line 25
    .line 26
    const/4 v1, 0x4

    .line 27
    const/4 v2, 0x1

    .line 28
    invoke-virtual {v0, v2, v1, v2}, Ln7/a;->e(III)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v2, 0x0

    .line 36
    :goto_0
    return v2
.end method

.method public j()LR6/f;
    .locals 1

    .line 1
    iget-object v0, p0, LG7/d;->s:LR6/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()LR6/E;
    .locals 1

    .line 1
    iget-object v0, p0, LG7/d;->q:LR6/E;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "LR6/e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/d;->C:LH7/i;

    .line 2
    .line 3
    invoke-interface {v0}, LB6/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/Collection;

    .line 8
    .line 9
    return-object v0
.end method

.method public n0(LJ7/g;)LB7/h;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG7/d;->w:LR6/Z;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LR6/Z;->c(LJ7/g;)LB7/h;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public t()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/g0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/d;->t:LE7/m;

    .line 2
    .line 3
    invoke-virtual {v0}, LE7/m;->i()LE7/E;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LE7/E;->j()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "deserialized "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LG7/d;->I()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    const-string v1, "expect "

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const-string v1, ""

    .line 21
    .line 22
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v1, "class "

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, LU6/a;->getName()Lq7/f;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    return-object v0
.end method

.method public v()Z
    .locals 2

    .line 1
    sget-object v0, Ln7/b;->f:Ln7/b$d;

    .line 2
    .line 3
    iget-object v1, p0, LG7/d;->m:Ll7/c;

    .line 4
    .line 5
    invoke-virtual {v1}, Ll7/c;->E0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, Ln7/b$d;->d(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Ll7/c$c;->COMPANION_OBJECT:Ll7/c$c;

    .line 14
    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    return v0
.end method

.method public x0()LR6/i0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LR6/i0<",
            "LI7/O;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG7/d;->D:LH7/j;

    .line 2
    .line 3
    invoke-interface {v0}, LB6/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LR6/i0;

    .line 8
    .line 9
    return-object v0
.end method

.method public z()Z
    .locals 2

    .line 1
    sget-object v0, Ln7/b;->l:Ln7/b$b;

    .line 2
    .line 3
    iget-object v1, p0, LG7/d;->m:Ll7/c;

    .line 4
    .line 5
    invoke-virtual {v1}, Ll7/c;->E0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, Ln7/b$b;->f(I)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "get(...)"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
.end method
