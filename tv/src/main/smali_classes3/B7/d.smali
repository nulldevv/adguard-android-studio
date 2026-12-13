.class public final LB7/d;
.super Ljava/lang/Object;
.source "MemberScope.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LB7/d$a;
    }
.end annotation


# static fields
.field public static final c:LB7/d$a;

.field public static d:I

.field public static final e:I

.field public static final f:I

.field public static final g:I

.field public static final h:I

.field public static final i:I

.field public static final j:I

.field public static final k:I

.field public static final l:I

.field public static final m:I

.field public static final n:I

.field public static final o:LB7/d;

.field public static final p:LB7/d;

.field public static final q:LB7/d;

.field public static final r:LB7/d;

.field public static final s:LB7/d;

.field public static final t:LB7/d;

.field public static final u:LB7/d;

.field public static final v:LB7/d;

.field public static final w:LB7/d;

.field public static final x:LB7/d;

.field public static final y:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LB7/d$a$a;",
            ">;"
        }
    .end annotation
.end field

.field public static final z:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LB7/d$a$a;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LB7/c;",
            ">;"
        }
    .end annotation
.end field

.field public final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 13

    .line 1
    new-instance v0, LB7/d$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LB7/d$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LB7/d;->c:LB7/d$a;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    sput v2, LB7/d;->d:I

    .line 11
    .line 12
    invoke-static {v0}, LB7/d$a;->a(LB7/d$a;)I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    sput v3, LB7/d;->e:I

    .line 17
    .line 18
    invoke-static {v0}, LB7/d$a;->a(LB7/d$a;)I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    sput v4, LB7/d;->f:I

    .line 23
    .line 24
    invoke-static {v0}, LB7/d$a;->a(LB7/d$a;)I

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    sput v5, LB7/d;->g:I

    .line 29
    .line 30
    invoke-static {v0}, LB7/d$a;->a(LB7/d$a;)I

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    sput v6, LB7/d;->h:I

    .line 35
    .line 36
    invoke-static {v0}, LB7/d$a;->a(LB7/d$a;)I

    .line 37
    .line 38
    .line 39
    move-result v7

    .line 40
    sput v7, LB7/d;->i:I

    .line 41
    .line 42
    invoke-static {v0}, LB7/d$a;->a(LB7/d$a;)I

    .line 43
    .line 44
    .line 45
    move-result v8

    .line 46
    sput v8, LB7/d;->j:I

    .line 47
    .line 48
    invoke-static {v0}, LB7/d$a;->a(LB7/d$a;)I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    sub-int/2addr v0, v2

    .line 53
    sput v0, LB7/d;->k:I

    .line 54
    .line 55
    or-int v2, v3, v4

    .line 56
    .line 57
    or-int/2addr v2, v5

    .line 58
    sput v2, LB7/d;->l:I

    .line 59
    .line 60
    or-int v9, v4, v7

    .line 61
    .line 62
    or-int/2addr v9, v8

    .line 63
    sput v9, LB7/d;->m:I

    .line 64
    .line 65
    or-int v10, v7, v8

    .line 66
    .line 67
    sput v10, LB7/d;->n:I

    .line 68
    .line 69
    new-instance v11, LB7/d;

    .line 70
    .line 71
    const/4 v12, 0x2

    .line 72
    invoke-direct {v11, v0, v1, v12, v1}, LB7/d;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 73
    .line 74
    .line 75
    sput-object v11, LB7/d;->o:LB7/d;

    .line 76
    .line 77
    new-instance v0, LB7/d;

    .line 78
    .line 79
    invoke-direct {v0, v10, v1, v12, v1}, LB7/d;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 80
    .line 81
    .line 82
    sput-object v0, LB7/d;->p:LB7/d;

    .line 83
    .line 84
    new-instance v0, LB7/d;

    .line 85
    .line 86
    invoke-direct {v0, v3, v1, v12, v1}, LB7/d;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 87
    .line 88
    .line 89
    sput-object v0, LB7/d;->q:LB7/d;

    .line 90
    .line 91
    new-instance v0, LB7/d;

    .line 92
    .line 93
    invoke-direct {v0, v4, v1, v12, v1}, LB7/d;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 94
    .line 95
    .line 96
    sput-object v0, LB7/d;->r:LB7/d;

    .line 97
    .line 98
    new-instance v0, LB7/d;

    .line 99
    .line 100
    invoke-direct {v0, v5, v1, v12, v1}, LB7/d;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 101
    .line 102
    .line 103
    sput-object v0, LB7/d;->s:LB7/d;

    .line 104
    .line 105
    new-instance v0, LB7/d;

    .line 106
    .line 107
    invoke-direct {v0, v2, v1, v12, v1}, LB7/d;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 108
    .line 109
    .line 110
    sput-object v0, LB7/d;->t:LB7/d;

    .line 111
    .line 112
    new-instance v0, LB7/d;

    .line 113
    .line 114
    invoke-direct {v0, v6, v1, v12, v1}, LB7/d;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 115
    .line 116
    .line 117
    sput-object v0, LB7/d;->u:LB7/d;

    .line 118
    .line 119
    new-instance v0, LB7/d;

    .line 120
    .line 121
    invoke-direct {v0, v7, v1, v12, v1}, LB7/d;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 122
    .line 123
    .line 124
    sput-object v0, LB7/d;->v:LB7/d;

    .line 125
    .line 126
    new-instance v0, LB7/d;

    .line 127
    .line 128
    invoke-direct {v0, v8, v1, v12, v1}, LB7/d;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 129
    .line 130
    .line 131
    sput-object v0, LB7/d;->w:LB7/d;

    .line 132
    .line 133
    new-instance v0, LB7/d;

    .line 134
    .line 135
    invoke-direct {v0, v9, v1, v12, v1}, LB7/d;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 136
    .line 137
    .line 138
    sput-object v0, LB7/d;->x:LB7/d;

    .line 139
    .line 140
    const-class v0, LB7/d;

    .line 141
    .line 142
    invoke-virtual {v0}, Ljava/lang/Class;->getFields()[Ljava/lang/reflect/Field;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    const-string v3, "getFields(...)"

    .line 147
    .line 148
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    new-instance v4, Ljava/util/ArrayList;

    .line 152
    .line 153
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 154
    .line 155
    .line 156
    array-length v5, v2

    .line 157
    const/4 v6, 0x0

    .line 158
    move v7, v6

    .line 159
    :goto_0
    if-ge v7, v5, :cond_1

    .line 160
    .line 161
    aget-object v8, v2, v7

    .line 162
    .line 163
    invoke-virtual {v8}, Ljava/lang/reflect/Field;->getModifiers()I

    .line 164
    .line 165
    .line 166
    move-result v9

    .line 167
    invoke-static {v9}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    .line 168
    .line 169
    .line 170
    move-result v9

    .line 171
    if-eqz v9, :cond_0

    .line 172
    .line 173
    invoke-interface {v4, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    :cond_0
    add-int/lit8 v7, v7, 0x1

    .line 177
    .line 178
    goto :goto_0

    .line 179
    :cond_1
    new-instance v2, Ljava/util/ArrayList;

    .line 180
    .line 181
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 182
    .line 183
    .line 184
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    :cond_2
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 189
    .line 190
    .line 191
    move-result v5

    .line 192
    const-string v7, "getName(...)"

    .line 193
    .line 194
    if-eqz v5, :cond_5

    .line 195
    .line 196
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v5

    .line 200
    check-cast v5, Ljava/lang/reflect/Field;

    .line 201
    .line 202
    invoke-virtual {v5, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v8

    .line 206
    instance-of v9, v8, LB7/d;

    .line 207
    .line 208
    if-eqz v9, :cond_3

    .line 209
    .line 210
    check-cast v8, LB7/d;

    .line 211
    .line 212
    goto :goto_2

    .line 213
    :cond_3
    move-object v8, v1

    .line 214
    :goto_2
    if-eqz v8, :cond_4

    .line 215
    .line 216
    new-instance v9, LB7/d$a$a;

    .line 217
    .line 218
    iget v8, v8, LB7/d;->b:I

    .line 219
    .line 220
    invoke-virtual {v5}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v5

    .line 224
    invoke-static {v5, v7}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    invoke-direct {v9, v8, v5}, LB7/d$a$a;-><init>(ILjava/lang/String;)V

    .line 228
    .line 229
    .line 230
    goto :goto_3

    .line 231
    :cond_4
    move-object v9, v1

    .line 232
    :goto_3
    if-eqz v9, :cond_2

    .line 233
    .line 234
    invoke-interface {v2, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    goto :goto_1

    .line 238
    :cond_5
    sput-object v2, LB7/d;->y:Ljava/util/List;

    .line 239
    .line 240
    invoke-virtual {v0}, Ljava/lang/Class;->getFields()[Ljava/lang/reflect/Field;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    invoke-static {v0, v3}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    new-instance v2, Ljava/util/ArrayList;

    .line 248
    .line 249
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 250
    .line 251
    .line 252
    array-length v3, v0

    .line 253
    :goto_4
    if-ge v6, v3, :cond_7

    .line 254
    .line 255
    aget-object v4, v0, v6

    .line 256
    .line 257
    invoke-virtual {v4}, Ljava/lang/reflect/Field;->getModifiers()I

    .line 258
    .line 259
    .line 260
    move-result v5

    .line 261
    invoke-static {v5}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    .line 262
    .line 263
    .line 264
    move-result v5

    .line 265
    if-eqz v5, :cond_6

    .line 266
    .line 267
    invoke-interface {v2, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    :cond_6
    add-int/lit8 v6, v6, 0x1

    .line 271
    .line 272
    goto :goto_4

    .line 273
    :cond_7
    new-instance v0, Ljava/util/ArrayList;

    .line 274
    .line 275
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 276
    .line 277
    .line 278
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 279
    .line 280
    .line 281
    move-result-object v2

    .line 282
    :cond_8
    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 283
    .line 284
    .line 285
    move-result v3

    .line 286
    if-eqz v3, :cond_9

    .line 287
    .line 288
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v3

    .line 292
    move-object v4, v3

    .line 293
    check-cast v4, Ljava/lang/reflect/Field;

    .line 294
    .line 295
    invoke-virtual {v4}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 296
    .line 297
    .line 298
    move-result-object v4

    .line 299
    sget-object v5, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 300
    .line 301
    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    move-result v4

    .line 305
    if-eqz v4, :cond_8

    .line 306
    .line 307
    invoke-interface {v0, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    goto :goto_5

    .line 311
    :cond_9
    new-instance v2, Ljava/util/ArrayList;

    .line 312
    .line 313
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 314
    .line 315
    .line 316
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    :cond_a
    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 321
    .line 322
    .line 323
    move-result v3

    .line 324
    if-eqz v3, :cond_c

    .line 325
    .line 326
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v3

    .line 330
    check-cast v3, Ljava/lang/reflect/Field;

    .line 331
    .line 332
    invoke-virtual {v3, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v4

    .line 336
    const-string v5, "null cannot be cast to non-null type kotlin.Int"

    .line 337
    .line 338
    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    check-cast v4, Ljava/lang/Integer;

    .line 342
    .line 343
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 344
    .line 345
    .line 346
    move-result v4

    .line 347
    neg-int v5, v4

    .line 348
    and-int/2addr v5, v4

    .line 349
    if-ne v4, v5, :cond_b

    .line 350
    .line 351
    new-instance v5, LB7/d$a$a;

    .line 352
    .line 353
    invoke-virtual {v3}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v3

    .line 357
    invoke-static {v3, v7}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    invoke-direct {v5, v4, v3}, LB7/d$a$a;-><init>(ILjava/lang/String;)V

    .line 361
    .line 362
    .line 363
    goto :goto_7

    .line 364
    :cond_b
    move-object v5, v1

    .line 365
    :goto_7
    if-eqz v5, :cond_a

    .line 366
    .line 367
    invoke-interface {v2, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    goto :goto_6

    .line 371
    :cond_c
    sput-object v2, LB7/d;->z:Ljava/util/List;

    .line 372
    .line 373
    return-void
.end method

.method public constructor <init>(ILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "+",
            "LB7/c;",
            ">;)V"
        }
    .end annotation

    const-string v0, "excludes"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, LB7/d;->a:Ljava/util/List;

    .line 3
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LB7/c;

    .line 4
    invoke-virtual {v0}, LB7/c;->a()I

    move-result v0

    not-int v0, v0

    and-int/2addr p1, v0

    goto :goto_0

    .line 5
    :cond_0
    iput p1, p0, LB7/d;->b:I

    return-void
.end method

.method public synthetic constructor <init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 6
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    move-result-object p2

    .line 7
    :cond_0
    invoke-direct {p0, p1, p2}, LB7/d;-><init>(ILjava/util/List;)V

    return-void
.end method

.method public static final synthetic b()I
    .locals 1

    .line 1
    sget v0, LB7/d;->k:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic c()I
    .locals 1

    .line 1
    sget v0, LB7/d;->l:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic d()I
    .locals 1

    .line 1
    sget v0, LB7/d;->i:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic e()I
    .locals 1

    .line 1
    sget v0, LB7/d;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic f()I
    .locals 1

    .line 1
    sget v0, LB7/d;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic g()I
    .locals 1

    .line 1
    sget v0, LB7/d;->h:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic h()I
    .locals 1

    .line 1
    sget v0, LB7/d;->f:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic i()I
    .locals 1

    .line 1
    sget v0, LB7/d;->g:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic j()I
    .locals 1

    .line 1
    sget v0, LB7/d;->j:I

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic k(I)V
    .locals 0

    .line 1
    sput p0, LB7/d;->d:I

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final a(I)Z
    .locals 1

    .line 1
    iget v0, p0, LB7/d;->b:I

    .line 2
    .line 3
    and-int/2addr p1, v0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    return p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    if-eqz p1, :cond_1

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    goto :goto_0

    .line 12
    :cond_1
    const/4 v1, 0x0

    .line 13
    :goto_0
    const-class v2, LB7/d;

    .line 14
    .line 15
    invoke-static {v2, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x0

    .line 20
    if-nez v1, :cond_2

    .line 21
    .line 22
    return v2

    .line 23
    :cond_2
    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter"

    .line 24
    .line 25
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    check-cast p1, LB7/d;

    .line 29
    .line 30
    iget-object v1, p0, LB7/d;->a:Ljava/util/List;

    .line 31
    .line 32
    iget-object v3, p1, LB7/d;->a:Ljava/util/List;

    .line 33
    .line 34
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_3

    .line 39
    .line 40
    return v2

    .line 41
    :cond_3
    iget v1, p0, LB7/d;->b:I

    .line 42
    .line 43
    iget p1, p1, LB7/d;->b:I

    .line 44
    .line 45
    if-eq v1, p1, :cond_4

    .line 46
    .line 47
    return v2

    .line 48
    :cond_4
    return v0
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, LB7/d;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget v1, p0, LB7/d;->b:I

    .line 10
    .line 11
    add-int/2addr v0, v1

    .line 12
    return v0
.end method

.method public final l()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LB7/c;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LB7/d;->a:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final m()I
    .locals 1

    .line 1
    iget v0, p0, LB7/d;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public final n(I)LB7/d;
    .locals 2

    .line 1
    iget v0, p0, LB7/d;->b:I

    .line 2
    .line 3
    and-int/2addr p1, v0

    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance v0, LB7/d;

    .line 9
    .line 10
    iget-object v1, p0, LB7/d;->a:Ljava/util/List;

    .line 11
    .line 12
    invoke-direct {v0, p1, v1}, LB7/d;-><init>(ILjava/util/List;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 12

    .line 1
    sget-object v0, LB7/d;->y:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    move-object v3, v1

    .line 19
    check-cast v3, LB7/d$a$a;

    .line 20
    .line 21
    invoke-virtual {v3}, LB7/d$a$a;->a()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    iget v4, p0, LB7/d;->b:I

    .line 26
    .line 27
    if-ne v3, v4, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    move-object v1, v2

    .line 31
    :goto_0
    check-cast v1, LB7/d$a$a;

    .line 32
    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    invoke-virtual {v1}, LB7/d$a$a;->b()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move-object v0, v2

    .line 41
    :goto_1
    if-nez v0, :cond_6

    .line 42
    .line 43
    sget-object v0, LB7/d;->z:Ljava/util/List;

    .line 44
    .line 45
    new-instance v3, Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    :cond_3
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_5

    .line 59
    .line 60
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    check-cast v1, LB7/d$a$a;

    .line 65
    .line 66
    invoke-virtual {v1}, LB7/d$a$a;->a()I

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    invoke-virtual {p0, v4}, LB7/d;->a(I)Z

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    if-eqz v4, :cond_4

    .line 75
    .line 76
    invoke-virtual {v1}, LB7/d$a$a;->b()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    goto :goto_3

    .line 81
    :cond_4
    move-object v1, v2

    .line 82
    :goto_3
    if-eqz v1, :cond_3

    .line 83
    .line 84
    invoke-interface {v3, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_5
    const/16 v10, 0x3e

    .line 89
    .line 90
    const/4 v11, 0x0

    .line 91
    const-string v4, " | "

    .line 92
    .line 93
    const/4 v5, 0x0

    .line 94
    const/4 v6, 0x0

    .line 95
    const/4 v7, 0x0

    .line 96
    const/4 v8, 0x0

    .line 97
    const/4 v9, 0x0

    .line 98
    invoke-static/range {v3 .. v11}, Ln6/q;->v0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    :cond_6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 103
    .line 104
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 105
    .line 106
    .line 107
    const-string v2, "DescriptorKindFilter("

    .line 108
    .line 109
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    const-string v0, ", "

    .line 116
    .line 117
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    iget-object v0, p0, LB7/d;->a:Ljava/util/List;

    .line 121
    .line 122
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    const/16 v0, 0x29

    .line 126
    .line 127
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    return-object v0
.end method
