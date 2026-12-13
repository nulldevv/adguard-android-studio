.class public final Ly8/d;
.super LM7/a;
.source "DeserializedClassDescriptor.kt"

# interfaces
.implements LJ7/m;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ly8/d$a;,
        Ly8/d$b;,
        Ly8/d$c;
    }
.end annotation


# instance fields
.field public final A:Lz8/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz8/i<",
            "Ljava/util/Collection<",
            "LJ7/d;",
            ">;>;"
        }
    .end annotation
.end field

.field public final B:Lz8/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz8/j<",
            "LJ7/e;",
            ">;"
        }
    .end annotation
.end field

.field public final C:Lz8/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz8/i<",
            "Ljava/util/Collection<",
            "LJ7/e;",
            ">;>;"
        }
    .end annotation
.end field

.field public final D:Lz8/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz8/j<",
            "LJ7/i0<",
            "LA8/O;",
            ">;>;"
        }
    .end annotation
.end field

.field public final E:Lw8/A$a;

.field public final F:LK7/g;

.field public final m:Ld8/c;

.field public final n:Lf8/a;

.field public final o:LJ7/b0;

.field public final p:Li8/b;

.field public final q:LJ7/E;

.field public final r:LJ7/u;

.field public final s:LJ7/f;

.field public final t:Lw8/m;

.field public final u:Lt8/i;

.field public final v:Ly8/d$b;

.field public final w:LJ7/Z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LJ7/Z<",
            "Ly8/d$a;",
            ">;"
        }
    .end annotation
.end field

.field public final x:Ly8/d$c;

.field public final y:LJ7/m;

.field public final z:Lz8/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz8/j<",
            "LJ7/d;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lw8/m;Ld8/c;Lf8/c;Lf8/a;LJ7/b0;)V
    .locals 8

    .line 1
    const-string v0, "outerContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "classProto"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "nameResolver"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "metadataVersion"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "sourceElement"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Lw8/m;->h()Lz8/n;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p2}, Ld8/c;->F0()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    invoke-static {p3, v1}, Lw8/y;->a(Lf8/c;I)Li8/b;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Li8/b;->j()Li8/f;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-direct {p0, v0, v1}, LM7/a;-><init>(Lz8/n;Li8/f;)V

    .line 43
    .line 44
    .line 45
    iput-object p2, p0, Ly8/d;->m:Ld8/c;

    .line 46
    .line 47
    iput-object p4, p0, Ly8/d;->n:Lf8/a;

    .line 48
    .line 49
    iput-object p5, p0, Ly8/d;->o:LJ7/b0;

    .line 50
    .line 51
    invoke-virtual {p2}, Ld8/c;->F0()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    invoke-static {p3, v0}, Lw8/y;->a(Lf8/c;I)Li8/b;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Ly8/d;->p:Li8/b;

    .line 60
    .line 61
    sget-object v0, Lw8/B;->a:Lw8/B;

    .line 62
    .line 63
    sget-object v1, Lf8/b;->e:Lf8/b$d;

    .line 64
    .line 65
    invoke-virtual {p2}, Ld8/c;->E0()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    invoke-virtual {v1, v2}, Lf8/b$d;->d(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    check-cast v1, Ld8/k;

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Lw8/B;->b(Ld8/k;)LJ7/E;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    iput-object v1, p0, Ly8/d;->q:LJ7/E;

    .line 80
    .line 81
    sget-object v1, Lf8/b;->d:Lf8/b$d;

    .line 82
    .line 83
    invoke-virtual {p2}, Ld8/c;->E0()I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    invoke-virtual {v1, v2}, Lf8/b$d;->d(I)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    check-cast v1, Ld8/x;

    .line 92
    .line 93
    invoke-static {v0, v1}, Lw8/C;->a(Lw8/B;Ld8/x;)LJ7/u;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    iput-object v1, p0, Ly8/d;->r:LJ7/u;

    .line 98
    .line 99
    sget-object v1, Lf8/b;->f:Lf8/b$d;

    .line 100
    .line 101
    invoke-virtual {p2}, Ld8/c;->E0()I

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    invoke-virtual {v1, v2}, Lf8/b$d;->d(I)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    check-cast v1, Ld8/c$c;

    .line 110
    .line 111
    invoke-virtual {v0, v1}, Lw8/B;->a(Ld8/c$c;)LJ7/f;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    iput-object v0, p0, Ly8/d;->s:LJ7/f;

    .line 116
    .line 117
    invoke-virtual {p2}, Ld8/c;->h1()Ljava/util/List;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    const-string v1, "getTypeParameterList(...)"

    .line 122
    .line 123
    invoke-static {v3, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    new-instance v5, Lf8/g;

    .line 127
    .line 128
    invoke-virtual {p2}, Ld8/c;->i1()Ld8/t;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    const-string v2, "getTypeTable(...)"

    .line 133
    .line 134
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-direct {v5, v1}, Lf8/g;-><init>(Ld8/t;)V

    .line 138
    .line 139
    .line 140
    sget-object v1, Lf8/h;->b:Lf8/h$a;

    .line 141
    .line 142
    invoke-virtual {p2}, Ld8/c;->k1()Ld8/w;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    const-string v4, "getVersionRequirementTable(...)"

    .line 147
    .line 148
    invoke-static {v2, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v1, v2}, Lf8/h$a;->a(Ld8/w;)Lf8/h;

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
    invoke-virtual/range {v1 .. v7}, Lw8/m;->a(LJ7/m;Ljava/util/List;Lf8/c;Lf8/g;Lf8/h;Lf8/a;)Lw8/m;

    .line 160
    .line 161
    .line 162
    move-result-object p3

    .line 163
    iput-object p3, p0, Ly8/d;->t:Lw8/m;

    .line 164
    .line 165
    sget-object p4, LJ7/f;->ENUM_CLASS:LJ7/f;

    .line 166
    .line 167
    if-ne v0, p4, :cond_2

    .line 168
    .line 169
    sget-object v1, Lf8/b;->m:Lf8/b$b;

    .line 170
    .line 171
    invoke-virtual {p2}, Ld8/c;->E0()I

    .line 172
    .line 173
    .line 174
    move-result v2

    .line 175
    invoke-virtual {v1, v2}, Lf8/b$b;->f(I)Ljava/lang/Boolean;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    const-string v2, "get(...)"

    .line 180
    .line 181
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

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
    invoke-virtual {p3}, Lw8/m;->c()Lw8/k;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    invoke-virtual {v1}, Lw8/k;->i()Lw8/q;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    invoke-interface {v1}, Lw8/q;->a()Ljava/lang/Boolean;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 203
    .line 204
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    new-instance v2, Lt8/l;

    .line 215
    .line 216
    invoke-virtual {p3}, Lw8/m;->h()Lz8/n;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    invoke-direct {v2, v3, p0, v1}, Lt8/l;-><init>(Lz8/n;LJ7/e;Z)V

    .line 221
    .line 222
    .line 223
    goto :goto_2

    .line 224
    :cond_2
    sget-object v2, Lt8/h$b;->b:Lt8/h$b;

    .line 225
    .line 226
    :goto_2
    iput-object v2, p0, Ly8/d;->u:Lt8/i;

    .line 227
    .line 228
    new-instance v1, Ly8/d$b;

    .line 229
    .line 230
    invoke-direct {v1, p0}, Ly8/d$b;-><init>(Ly8/d;)V

    .line 231
    .line 232
    .line 233
    iput-object v1, p0, Ly8/d;->v:Ly8/d$b;

    .line 234
    .line 235
    sget-object v1, LJ7/Z;->e:LJ7/Z$a;

    .line 236
    .line 237
    invoke-virtual {p3}, Lw8/m;->h()Lz8/n;

    .line 238
    .line 239
    .line 240
    move-result-object v2

    .line 241
    invoke-virtual {p3}, Lw8/m;->c()Lw8/k;

    .line 242
    .line 243
    .line 244
    move-result-object v3

    .line 245
    invoke-virtual {v3}, Lw8/k;->n()LB8/l;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    invoke-interface {v3}, LB8/l;->d()LB8/g;

    .line 250
    .line 251
    .line 252
    move-result-object v3

    .line 253
    new-instance v4, Ly8/d$i;

    .line 254
    .line 255
    invoke-direct {v4, p0}, Ly8/d$i;-><init>(Ljava/lang/Object;)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v1, p0, v2, v3, v4}, LJ7/Z$a;->a(LJ7/e;Lz8/n;LB8/g;Lkotlin/jvm/functions/Function1;)LJ7/Z;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    iput-object v1, p0, Ly8/d;->w:LJ7/Z;

    .line 263
    .line 264
    const/4 v1, 0x0

    .line 265
    if-ne v0, p4, :cond_3

    .line 266
    .line 267
    new-instance p4, Ly8/d$c;

    .line 268
    .line 269
    invoke-direct {p4, p0}, Ly8/d$c;-><init>(Ly8/d;)V

    .line 270
    .line 271
    .line 272
    goto :goto_3

    .line 273
    :cond_3
    move-object p4, v1

    .line 274
    :goto_3
    iput-object p4, p0, Ly8/d;->x:Ly8/d$c;

    .line 275
    .line 276
    invoke-virtual {p1}, Lw8/m;->e()LJ7/m;

    .line 277
    .line 278
    .line 279
    move-result-object p1

    .line 280
    iput-object p1, p0, Ly8/d;->y:LJ7/m;

    .line 281
    .line 282
    invoke-virtual {p3}, Lw8/m;->h()Lz8/n;

    .line 283
    .line 284
    .line 285
    move-result-object p4

    .line 286
    new-instance v0, Ly8/d$j;

    .line 287
    .line 288
    invoke-direct {v0, p0}, Ly8/d$j;-><init>(Ly8/d;)V

    .line 289
    .line 290
    .line 291
    invoke-interface {p4, v0}, Lz8/n;->a(Lt7/a;)Lz8/j;

    .line 292
    .line 293
    .line 294
    move-result-object p4

    .line 295
    iput-object p4, p0, Ly8/d;->z:Lz8/j;

    .line 296
    .line 297
    invoke-virtual {p3}, Lw8/m;->h()Lz8/n;

    .line 298
    .line 299
    .line 300
    move-result-object p4

    .line 301
    new-instance v0, Ly8/d$h;

    .line 302
    .line 303
    invoke-direct {v0, p0}, Ly8/d$h;-><init>(Ly8/d;)V

    .line 304
    .line 305
    .line 306
    invoke-interface {p4, v0}, Lz8/n;->f(Lt7/a;)Lz8/i;

    .line 307
    .line 308
    .line 309
    move-result-object p4

    .line 310
    iput-object p4, p0, Ly8/d;->A:Lz8/i;

    .line 311
    .line 312
    invoke-virtual {p3}, Lw8/m;->h()Lz8/n;

    .line 313
    .line 314
    .line 315
    move-result-object p4

    .line 316
    new-instance v0, Ly8/d$e;

    .line 317
    .line 318
    invoke-direct {v0, p0}, Ly8/d$e;-><init>(Ly8/d;)V

    .line 319
    .line 320
    .line 321
    invoke-interface {p4, v0}, Lz8/n;->a(Lt7/a;)Lz8/j;

    .line 322
    .line 323
    .line 324
    move-result-object p4

    .line 325
    iput-object p4, p0, Ly8/d;->B:Lz8/j;

    .line 326
    .line 327
    invoke-virtual {p3}, Lw8/m;->h()Lz8/n;

    .line 328
    .line 329
    .line 330
    move-result-object p4

    .line 331
    new-instance v0, Ly8/d$k;

    .line 332
    .line 333
    invoke-direct {v0, p0}, Ly8/d$k;-><init>(Ly8/d;)V

    .line 334
    .line 335
    .line 336
    invoke-interface {p4, v0}, Lz8/n;->f(Lt7/a;)Lz8/i;

    .line 337
    .line 338
    .line 339
    move-result-object p4

    .line 340
    iput-object p4, p0, Ly8/d;->C:Lz8/i;

    .line 341
    .line 342
    invoke-virtual {p3}, Lw8/m;->h()Lz8/n;

    .line 343
    .line 344
    .line 345
    move-result-object p4

    .line 346
    new-instance v0, Ly8/d$l;

    .line 347
    .line 348
    invoke-direct {v0, p0}, Ly8/d$l;-><init>(Ly8/d;)V

    .line 349
    .line 350
    .line 351
    invoke-interface {p4, v0}, Lz8/n;->a(Lt7/a;)Lz8/j;

    .line 352
    .line 353
    .line 354
    move-result-object p4

    .line 355
    iput-object p4, p0, Ly8/d;->D:Lz8/j;

    .line 356
    .line 357
    new-instance p4, Lw8/A$a;

    .line 358
    .line 359
    invoke-virtual {p3}, Lw8/m;->g()Lf8/c;

    .line 360
    .line 361
    .line 362
    move-result-object v4

    .line 363
    invoke-virtual {p3}, Lw8/m;->j()Lf8/g;

    .line 364
    .line 365
    .line 366
    move-result-object v5

    .line 367
    instance-of v0, p1, Ly8/d;

    .line 368
    .line 369
    if-eqz v0, :cond_4

    .line 370
    .line 371
    check-cast p1, Ly8/d;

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
    iget-object v1, p1, Ly8/d;->E:Lw8/A$a;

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
    invoke-direct/range {v2 .. v7}, Lw8/A$a;-><init>(Ld8/c;Lf8/c;Lf8/g;LJ7/b0;Lw8/A$a;)V

    .line 384
    .line 385
    .line 386
    iput-object p4, p0, Ly8/d;->E:Lw8/A$a;

    .line 387
    .line 388
    sget-object p1, Lf8/b;->c:Lf8/b$b;

    .line 389
    .line 390
    invoke-virtual {p2}, Ld8/c;->E0()I

    .line 391
    .line 392
    .line 393
    move-result p2

    .line 394
    invoke-virtual {p1, p2}, Lf8/b$b;->f(I)Ljava/lang/Boolean;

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
    sget-object p1, LK7/g;->a:LK7/g$a;

    .line 405
    .line 406
    invoke-virtual {p1}, LK7/g$a;->b()LK7/g;

    .line 407
    .line 408
    .line 409
    move-result-object p1

    .line 410
    goto :goto_5

    .line 411
    :cond_6
    new-instance p1, Ly8/n;

    .line 412
    .line 413
    invoke-virtual {p3}, Lw8/m;->h()Lz8/n;

    .line 414
    .line 415
    .line 416
    move-result-object p2

    .line 417
    new-instance p3, Ly8/d$d;

    .line 418
    .line 419
    invoke-direct {p3, p0}, Ly8/d$d;-><init>(Ly8/d;)V

    .line 420
    .line 421
    .line 422
    invoke-direct {p1, p2, p3}, Ly8/n;-><init>(Lz8/n;Lt7/a;)V

    .line 423
    .line 424
    .line 425
    :goto_5
    iput-object p1, p0, Ly8/d;->F:LK7/g;

    .line 426
    .line 427
    return-void
.end method

.method public static final synthetic H0(Ly8/d;)LJ7/e;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ly8/d;->Q0()LJ7/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic I0(Ly8/d;)Ljava/util/Collection;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ly8/d;->R0()Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic J0(Ly8/d;)LJ7/d;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ly8/d;->S0()LJ7/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic K0(Ly8/d;)Ljava/util/Collection;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ly8/d;->U0()Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic L0(Ly8/d;)LJ7/i0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ly8/d;->V0()LJ7/i0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic M0(Ly8/d;)Li8/b;
    .locals 0

    .line 1
    iget-object p0, p0, Ly8/d;->p:Li8/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic N0(Ly8/d;)Ly8/d$c;
    .locals 0

    .line 1
    iget-object p0, p0, Ly8/d;->x:Ly8/d$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic O0(Ly8/d;)Ly8/d$b;
    .locals 0

    .line 1
    iget-object p0, p0, Ly8/d;->v:Ly8/d$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic P0(Ly8/d;Li8/f;)LA8/O;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ly8/d;->c1(Li8/f;)LA8/O;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public B()Z
    .locals 2

    .line 1
    sget-object v0, Lf8/b;->l:Lf8/b$b;

    .line 2
    .line 3
    iget-object v1, p0, Ly8/d;->m:Ld8/c;

    .line 4
    .line 5
    invoke-virtual {v1}, Ld8/c;->E0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, Lf8/b$b;->f(I)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "get(...)"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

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

.method public D0()Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LJ7/Y;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly8/d;->m:Ld8/c;

    .line 2
    .line 3
    iget-object v1, p0, Ly8/d;->t:Lw8/m;

    .line 4
    .line 5
    invoke-virtual {v1}, Lw8/m;->j()Lf8/g;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, Lf8/f;->b(Ld8/c;Lf8/g;)Ljava/util/List;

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
    invoke-static {v0, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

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
    check-cast v2, Ld8/q;

    .line 39
    .line 40
    iget-object v3, p0, Ly8/d;->t:Lw8/m;

    .line 41
    .line 42
    invoke-virtual {v3}, Lw8/m;->i()Lw8/E;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v3, v2}, Lw8/E;->q(Ld8/q;)LA8/G;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    new-instance v3, LM7/F;

    .line 51
    .line 52
    invoke-virtual {p0}, LM7/a;->F0()LJ7/Y;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    new-instance v5, Lu8/b;

    .line 57
    .line 58
    const/4 v6, 0x0

    .line 59
    invoke-direct {v5, p0, v2, v6, v6}, Lu8/b;-><init>(LJ7/e;LA8/G;Li8/f;Lu8/g;)V

    .line 60
    .line 61
    .line 62
    sget-object v2, LK7/g;->a:LK7/g$a;

    .line 63
    .line 64
    invoke-virtual {v2}, LK7/g$a;->b()LK7/g;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-direct {v3, v4, v5, v2}, LM7/F;-><init>(LJ7/m;Lu8/g;LK7/g;)V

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
    sget-object v0, Lf8/b;->h:Lf8/b$b;

    .line 2
    .line 3
    iget-object v1, p0, Ly8/d;->m:Ld8/c;

    .line 4
    .line 5
    invoke-virtual {v1}, Ld8/c;->E0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, Lf8/b$b;->f(I)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "get(...)"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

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

.method public I()Z
    .locals 4

    .line 1
    sget-object v0, Lf8/b;->k:Lf8/b$b;

    .line 2
    .line 3
    iget-object v1, p0, Ly8/d;->m:Ld8/c;

    .line 4
    .line 5
    invoke-virtual {v1}, Ld8/c;->E0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, Lf8/b$b;->f(I)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "get(...)"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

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
    iget-object v0, p0, Ly8/d;->n:Lf8/a;

    .line 25
    .line 26
    const/4 v1, 0x4

    .line 27
    const/4 v2, 0x2

    .line 28
    const/4 v3, 0x1

    .line 29
    invoke-virtual {v0, v3, v1, v2}, Lf8/a;->c(III)Z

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

.method public J()Z
    .locals 2

    .line 1
    sget-object v0, Lf8/b;->j:Lf8/b$b;

    .line 2
    .line 3
    iget-object v1, p0, Ly8/d;->m:Ld8/c;

    .line 4
    .line 5
    invoke-virtual {v1}, Ld8/c;->E0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, Lf8/b$b;->f(I)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "get(...)"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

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

.method public K()Z
    .locals 2

    .line 1
    sget-object v0, Lf8/b;->g:Lf8/b$b;

    .line 2
    .line 3
    iget-object v1, p0, Ly8/d;->m:Ld8/c;

    .line 4
    .line 5
    invoke-virtual {v1}, Ld8/c;->E0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, Lf8/b$b;->f(I)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "get(...)"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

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

.method public N()LJ7/d;
    .locals 1

    .line 1
    iget-object v0, p0, Ly8/d;->z:Lz8/j;

    .line 2
    .line 3
    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LJ7/d;

    .line 8
    .line 9
    return-object v0
.end method

.method public bridge synthetic O()Lt8/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ly8/d;->a1()Lt8/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public Q()LJ7/e;
    .locals 1

    .line 1
    iget-object v0, p0, Ly8/d;->B:Lz8/j;

    .line 2
    .line 3
    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LJ7/e;

    .line 8
    .line 9
    return-object v0
.end method

.method public final Q0()LJ7/e;
    .locals 4

    .line 1
    iget-object v0, p0, Ly8/d;->m:Ld8/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Ld8/c;->l1()Z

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
    iget-object v0, p0, Ly8/d;->t:Lw8/m;

    .line 12
    .line 13
    invoke-virtual {v0}, Lw8/m;->g()Lf8/c;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v2, p0, Ly8/d;->m:Ld8/c;

    .line 18
    .line 19
    invoke-virtual {v2}, Ld8/c;->r0()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-static {v0, v2}, Lw8/y;->b(Lf8/c;I)Li8/f;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p0}, Ly8/d;->Y0()Ly8/d$a;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    sget-object v3, LR7/d;->FROM_DESERIALIZATION:LR7/d;

    .line 32
    .line 33
    invoke-virtual {v2, v0, v3}, Ly8/d$a;->e(Li8/f;LR7/b;)LJ7/h;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    instance-of v2, v0, LJ7/e;

    .line 38
    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    move-object v1, v0

    .line 42
    check-cast v1, LJ7/e;

    .line 43
    .line 44
    :cond_1
    return-object v1
.end method

.method public final R0()Ljava/util/Collection;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "LJ7/d;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ly8/d;->T0()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Ly8/d;->N()LJ7/d;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v1}, Lf7/q;->q(Ljava/lang/Object;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v0, v1}, Lf7/q;->H0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Ly8/d;->t:Lw8/m;

    .line 18
    .line 19
    invoke-virtual {v1}, Lw8/m;->c()Lw8/k;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Lw8/k;->c()LL7/a;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-interface {v1, p0}, LL7/a;->c(LJ7/e;)Ljava/util/Collection;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v0, v1}, Lf7/q;->H0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method

.method public final S0()LJ7/d;
    .locals 6

    .line 1
    iget-object v0, p0, Ly8/d;->s:LJ7/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ7/f;->isSingleton()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v0, LJ7/b0;->a:LJ7/b0;

    .line 10
    .line 11
    invoke-static {p0, v0}, Lm8/e;->l(LJ7/e;LJ7/b0;)LM7/f;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0}, LM7/a;->r()LA8/O;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, LM7/p;->d1(LA8/G;)V

    .line 20
    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_0
    iget-object v0, p0, Ly8/d;->m:Ld8/c;

    .line 24
    .line 25
    invoke-virtual {v0}, Ld8/c;->u0()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "getConstructorList(...)"

    .line 30
    .line 31
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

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
    check-cast v4, Ld8/d;

    .line 52
    .line 53
    sget-object v5, Lf8/b;->n:Lf8/b$b;

    .line 54
    .line 55
    invoke-virtual {v4}, Ld8/d;->J()I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    invoke-virtual {v5, v4}, Lf8/b$b;->f(I)Ljava/lang/Boolean;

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
    check-cast v1, Ld8/d;

    .line 73
    .line 74
    if-eqz v1, :cond_3

    .line 75
    .line 76
    iget-object v0, p0, Ly8/d;->t:Lw8/m;

    .line 77
    .line 78
    invoke-virtual {v0}, Lw8/m;->f()Lw8/x;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v0, v1, v3}, Lw8/x;->i(Ld8/d;Z)LJ7/d;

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
            "LJ7/d;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly8/d;->m:Ld8/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Ld8/c;->u0()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getConstructorList(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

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
    check-cast v3, Ld8/d;

    .line 33
    .line 34
    sget-object v4, Lf8/b;->n:Lf8/b$b;

    .line 35
    .line 36
    invoke-virtual {v3}, Ld8/d;->J()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    invoke-virtual {v4, v3}, Lf8/b$b;->f(I)Ljava/lang/Boolean;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    const-string v4, "get(...)"

    .line 45
    .line 46
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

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
    invoke-static {v1, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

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
    check-cast v2, Ld8/d;

    .line 85
    .line 86
    iget-object v3, p0, Ly8/d;->t:Lw8/m;

    .line 87
    .line 88
    invoke-virtual {v3}, Lw8/m;->f()Lw8/x;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-static {v2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    const/4 v4, 0x0

    .line 96
    invoke-virtual {v3, v2, v4}, Lw8/x;->i(Ld8/d;Z)LJ7/d;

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
            "LJ7/e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly8/d;->q:LJ7/E;

    .line 2
    .line 3
    sget-object v1, LJ7/E;->SEALED:LJ7/E;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    iget-object v0, p0, Ly8/d;->m:Ld8/c;

    .line 13
    .line 14
    invoke-virtual {v0}, Ld8/c;->X0()Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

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
    iget-object v3, p0, Ly8/d;->t:Lw8/m;

    .line 51
    .line 52
    invoke-virtual {v3}, Lw8/m;->c()Lw8/k;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    iget-object v4, p0, Ly8/d;->t:Lw8/m;

    .line 57
    .line 58
    invoke-virtual {v4}, Lw8/m;->g()Lf8/c;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-static {v2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    invoke-static {v4, v2}, Lw8/y;->a(Lf8/c;I)Li8/b;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v3, v2}, Lw8/k;->b(Li8/b;)LJ7/e;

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
    sget-object v0, Lm8/a;->a:Lm8/a;

    .line 85
    .line 86
    const/4 v1, 0x0

    .line 87
    invoke-virtual {v0, p0, v1}, Lm8/a;->a(LJ7/e;Z)Ljava/util/Collection;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    return-object v0
.end method

.method public final V0()LJ7/i0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LJ7/i0<",
            "LA8/O;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ly8/d;->isInline()Z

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
    invoke-virtual {p0}, Ly8/d;->I()Z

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
    iget-object v0, p0, Ly8/d;->m:Ld8/c;

    .line 16
    .line 17
    iget-object v2, p0, Ly8/d;->t:Lw8/m;

    .line 18
    .line 19
    invoke-virtual {v2}, Lw8/m;->g()Lf8/c;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    iget-object v3, p0, Ly8/d;->t:Lw8/m;

    .line 24
    .line 25
    invoke-virtual {v3}, Lw8/m;->j()Lf8/g;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    new-instance v4, Ly8/d$f;

    .line 30
    .line 31
    iget-object v5, p0, Ly8/d;->t:Lw8/m;

    .line 32
    .line 33
    invoke-virtual {v5}, Lw8/m;->i()Lw8/E;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    invoke-direct {v4, v5}, Ly8/d$f;-><init>(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    new-instance v5, Ly8/d$g;

    .line 41
    .line 42
    invoke-direct {v5, p0}, Ly8/d$g;-><init>(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v0, v2, v3, v4, v5}, Lw8/G;->a(Ld8/c;Lf8/c;Lf8/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LJ7/i0;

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
    iget-object v0, p0, Ly8/d;->n:Lf8/a;

    .line 53
    .line 54
    const/4 v2, 0x5

    .line 55
    const/4 v3, 0x1

    .line 56
    invoke-virtual {v0, v3, v2, v3}, Lf8/a;->c(III)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-nez v0, :cond_4

    .line 61
    .line 62
    invoke-virtual {p0}, Ly8/d;->N()LJ7/d;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    if-eqz v0, :cond_3

    .line 67
    .line 68
    invoke-interface {v0}, LJ7/a;->i()Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    const-string v1, "getValueParameters(...)"

    .line 73
    .line 74
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-static {v0}, Lf7/q;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, LJ7/k0;

    .line 82
    .line 83
    invoke-interface {v0}, LJ7/J;->getName()Li8/f;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    const-string v1, "getName(...)"

    .line 88
    .line 89
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v0}, Ly8/d;->c1(Li8/f;)LA8/O;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    if-eqz v1, :cond_2

    .line 97
    .line 98
    new-instance v2, LJ7/z;

    .line 99
    .line 100
    invoke-direct {v2, v0, v1}, LJ7/z;-><init>(Li8/f;LE8/j;)V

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

.method public final W0()Lw8/m;
    .locals 1

    .line 1
    iget-object v0, p0, Ly8/d;->t:Lw8/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public final X0()Ld8/c;
    .locals 1

    .line 1
    iget-object v0, p0, Ly8/d;->m:Ld8/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final Y0()Ly8/d$a;
    .locals 2

    .line 1
    iget-object v0, p0, Ly8/d;->w:LJ7/Z;

    .line 2
    .line 3
    iget-object v1, p0, Ly8/d;->t:Lw8/m;

    .line 4
    .line 5
    invoke-virtual {v1}, Lw8/m;->c()Lw8/k;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lw8/k;->n()LB8/l;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, LB8/l;->d()LB8/g;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LJ7/Z;->c(LB8/g;)Lt8/h;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ly8/d$a;

    .line 22
    .line 23
    return-object v0
.end method

.method public final Z0()Lf8/a;
    .locals 1

    .line 1
    iget-object v0, p0, Ly8/d;->n:Lf8/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public a1()Lt8/i;
    .locals 1

    .line 1
    iget-object v0, p0, Ly8/d;->u:Lt8/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()LJ7/m;
    .locals 1

    .line 1
    iget-object v0, p0, Ly8/d;->y:LJ7/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b1()Lw8/A$a;
    .locals 1

    .line 1
    iget-object v0, p0, Ly8/d;->E:Lw8/A$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c1(Li8/f;)LA8/O;
    .locals 5

    .line 1
    invoke-virtual {p0}, Ly8/d;->Y0()Ly8/d$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LR7/d;->FROM_DESERIALIZATION:LR7/d;

    .line 6
    .line 7
    invoke-virtual {v0, p1, v1}, Ly8/d$a;->a(Li8/f;LR7/b;)Ljava/util/Collection;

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
    check-cast v4, LJ7/V;

    .line 30
    .line 31
    invoke-interface {v4}, LJ7/a;->e0()LJ7/Y;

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
    check-cast v2, LJ7/V;

    .line 48
    .line 49
    if-eqz v2, :cond_4

    .line 50
    .line 51
    invoke-interface {v2}, LJ7/j0;->getType()LA8/G;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    :cond_4
    check-cast v0, LA8/O;

    .line 56
    .line 57
    return-object v0
.end method

.method public final d1(Li8/f;)Z
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ly8/d;->Y0()Ly8/d$a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ly8/h;->q()Ljava/util/Set;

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
            "LJ7/d;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly8/d;->A:Lz8/i;

    .line 2
    .line 3
    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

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

.method public getAnnotations()LK7/g;
    .locals 1

    .line 1
    iget-object v0, p0, Ly8/d;->F:LK7/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSource()LJ7/b0;
    .locals 1

    .line 1
    iget-object v0, p0, Ly8/d;->o:LJ7/b0;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVisibility()LJ7/u;
    .locals 1

    .line 1
    iget-object v0, p0, Ly8/d;->r:LJ7/u;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()LA8/h0;
    .locals 1

    .line 1
    iget-object v0, p0, Ly8/d;->v:Ly8/d$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public isExternal()Z
    .locals 2

    .line 1
    sget-object v0, Lf8/b;->i:Lf8/b$b;

    .line 2
    .line 3
    iget-object v1, p0, Ly8/d;->m:Ld8/c;

    .line 4
    .line 5
    invoke-virtual {v1}, Ld8/c;->E0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, Lf8/b$b;->f(I)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "get(...)"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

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
    sget-object v0, Lf8/b;->k:Lf8/b$b;

    .line 2
    .line 3
    iget-object v1, p0, Ly8/d;->m:Ld8/c;

    .line 4
    .line 5
    invoke-virtual {v1}, Ld8/c;->E0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, Lf8/b$b;->f(I)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "get(...)"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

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
    iget-object v0, p0, Ly8/d;->n:Lf8/a;

    .line 25
    .line 26
    const/4 v1, 0x4

    .line 27
    const/4 v2, 0x1

    .line 28
    invoke-virtual {v0, v2, v1, v2}, Lf8/a;->e(III)Z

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

.method public j()LJ7/f;
    .locals 1

    .line 1
    iget-object v0, p0, Ly8/d;->s:LJ7/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()LJ7/E;
    .locals 1

    .line 1
    iget-object v0, p0, Ly8/d;->q:LJ7/E;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "LJ7/e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly8/d;->C:Lz8/i;

    .line 2
    .line 3
    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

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

.method public t()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LJ7/g0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly8/d;->t:Lw8/m;

    .line 2
    .line 3
    invoke-virtual {v0}, Lw8/m;->i()Lw8/E;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lw8/E;->j()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public t0()LJ7/i0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LJ7/i0<",
            "LA8/O;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly8/d;->D:Lz8/j;

    .line 2
    .line 3
    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LJ7/i0;

    .line 8
    .line 9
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
    invoke-virtual {p0}, Ly8/d;->J()Z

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
    invoke-virtual {p0}, LM7/a;->getName()Li8/f;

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

.method public u0(LB8/g;)Lt8/h;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ly8/d;->w:LJ7/Z;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LJ7/Z;->c(LB8/g;)Lt8/h;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public w()Z
    .locals 2

    .line 1
    sget-object v0, Lf8/b;->f:Lf8/b$d;

    .line 2
    .line 3
    iget-object v1, p0, Ly8/d;->m:Ld8/c;

    .line 4
    .line 5
    invoke-virtual {v1}, Ld8/c;->E0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, Lf8/b$d;->d(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Ld8/c$c;->COMPANION_OBJECT:Ld8/c$c;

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

.method public y0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method
