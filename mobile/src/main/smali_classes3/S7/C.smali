.class public final LS7/C;
.super Ljava/lang/Object;
.source "JvmAnnotationNames.kt"


# static fields
.field public static final a:Li8/c;

.field public static final b:Li8/c;

.field public static final c:Li8/c;

.field public static final d:Li8/c;

.field public static final e:Li8/c;

.field public static final f:Li8/c;

.field public static final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Li8/c;",
            ">;"
        }
    .end annotation
.end field

.field public static final h:Li8/c;

.field public static final i:Li8/c;

.field public static final j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Li8/c;",
            ">;"
        }
    .end annotation
.end field

.field public static final k:Li8/c;

.field public static final l:Li8/c;

.field public static final m:Li8/c;

.field public static final n:Li8/c;

.field public static final o:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Li8/c;",
            ">;"
        }
    .end annotation
.end field

.field public static final p:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Li8/c;",
            ">;"
        }
    .end annotation
.end field

.field public static final q:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Li8/c;",
            ">;"
        }
    .end annotation
.end field

.field public static final r:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Li8/c;",
            "Li8/c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 23

    .line 1
    new-instance v0, Li8/c;

    .line 2
    .line 3
    const-string v1, "org.jspecify.nullness.Nullable"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LS7/C;->a:Li8/c;

    .line 9
    .line 10
    new-instance v1, Li8/c;

    .line 11
    .line 12
    const-string v2, "org.jspecify.nullness.NullnessUnspecified"

    .line 13
    .line 14
    invoke-direct {v1, v2}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v1, LS7/C;->b:Li8/c;

    .line 18
    .line 19
    new-instance v1, Li8/c;

    .line 20
    .line 21
    const-string v2, "org.jspecify.nullness.NullMarked"

    .line 22
    .line 23
    invoke-direct {v1, v2}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sput-object v1, LS7/C;->c:Li8/c;

    .line 27
    .line 28
    new-instance v2, Li8/c;

    .line 29
    .line 30
    const-string v3, "org.jspecify.annotations.Nullable"

    .line 31
    .line 32
    invoke-direct {v2, v3}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v2, LS7/C;->d:Li8/c;

    .line 36
    .line 37
    new-instance v3, Li8/c;

    .line 38
    .line 39
    const-string v4, "org.jspecify.annotations.NullnessUnspecified"

    .line 40
    .line 41
    invoke-direct {v3, v4}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    sput-object v3, LS7/C;->e:Li8/c;

    .line 45
    .line 46
    new-instance v3, Li8/c;

    .line 47
    .line 48
    const-string v4, "org.jspecify.annotations.NullMarked"

    .line 49
    .line 50
    invoke-direct {v3, v4}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    sput-object v3, LS7/C;->f:Li8/c;

    .line 54
    .line 55
    sget-object v5, LS7/B;->m:Li8/c;

    .line 56
    .line 57
    new-instance v6, Li8/c;

    .line 58
    .line 59
    const-string v4, "androidx.annotation.Nullable"

    .line 60
    .line 61
    invoke-direct {v6, v4}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    new-instance v7, Li8/c;

    .line 65
    .line 66
    invoke-direct {v7, v4}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    new-instance v8, Li8/c;

    .line 70
    .line 71
    const-string v4, "android.annotation.Nullable"

    .line 72
    .line 73
    invoke-direct {v8, v4}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    new-instance v9, Li8/c;

    .line 77
    .line 78
    const-string v4, "com.android.annotations.Nullable"

    .line 79
    .line 80
    invoke-direct {v9, v4}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    new-instance v10, Li8/c;

    .line 84
    .line 85
    const-string v4, "org.eclipse.jdt.annotation.Nullable"

    .line 86
    .line 87
    invoke-direct {v10, v4}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    new-instance v11, Li8/c;

    .line 91
    .line 92
    const-string v4, "org.checkerframework.checker.nullness.qual.Nullable"

    .line 93
    .line 94
    invoke-direct {v11, v4}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    new-instance v12, Li8/c;

    .line 98
    .line 99
    const-string v4, "javax.annotation.Nullable"

    .line 100
    .line 101
    invoke-direct {v12, v4}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    new-instance v13, Li8/c;

    .line 105
    .line 106
    const-string v4, "javax.annotation.CheckForNull"

    .line 107
    .line 108
    invoke-direct {v13, v4}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    new-instance v14, Li8/c;

    .line 112
    .line 113
    const-string v15, "edu.umd.cs.findbugs.annotations.CheckForNull"

    .line 114
    .line 115
    invoke-direct {v14, v15}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    new-instance v15, Li8/c;

    .line 119
    .line 120
    move-object/from16 v19, v3

    .line 121
    .line 122
    const-string v3, "edu.umd.cs.findbugs.annotations.Nullable"

    .line 123
    .line 124
    invoke-direct {v15, v3}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    new-instance v3, Li8/c;

    .line 128
    .line 129
    move-object/from16 v20, v2

    .line 130
    .line 131
    const-string v2, "edu.umd.cs.findbugs.annotations.PossiblyNull"

    .line 132
    .line 133
    invoke-direct {v3, v2}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    new-instance v2, Li8/c;

    .line 137
    .line 138
    move-object/from16 v21, v1

    .line 139
    .line 140
    const-string v1, "io.reactivex.annotations.Nullable"

    .line 141
    .line 142
    invoke-direct {v2, v1}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    new-instance v1, Li8/c;

    .line 146
    .line 147
    move-object/from16 v22, v0

    .line 148
    .line 149
    const-string v0, "io.reactivex.rxjava3.annotations.Nullable"

    .line 150
    .line 151
    invoke-direct {v1, v0}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    move-object/from16 v16, v3

    .line 155
    .line 156
    move-object/from16 v17, v2

    .line 157
    .line 158
    move-object/from16 v18, v1

    .line 159
    .line 160
    filled-new-array/range {v5 .. v18}, [Li8/c;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    invoke-static {v0}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    sput-object v0, LS7/C;->g:Ljava/util/List;

    .line 169
    .line 170
    new-instance v1, Li8/c;

    .line 171
    .line 172
    const-string v2, "javax.annotation.Nonnull"

    .line 173
    .line 174
    invoke-direct {v1, v2}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    sput-object v1, LS7/C;->h:Li8/c;

    .line 178
    .line 179
    new-instance v2, Li8/c;

    .line 180
    .line 181
    invoke-direct {v2, v4}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    sput-object v2, LS7/C;->i:Li8/c;

    .line 185
    .line 186
    sget-object v5, LS7/B;->l:Li8/c;

    .line 187
    .line 188
    new-instance v6, Li8/c;

    .line 189
    .line 190
    const-string v2, "edu.umd.cs.findbugs.annotations.NonNull"

    .line 191
    .line 192
    invoke-direct {v6, v2}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    new-instance v7, Li8/c;

    .line 196
    .line 197
    const-string v2, "androidx.annotation.NonNull"

    .line 198
    .line 199
    invoke-direct {v7, v2}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    new-instance v8, Li8/c;

    .line 203
    .line 204
    invoke-direct {v8, v2}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    new-instance v9, Li8/c;

    .line 208
    .line 209
    const-string v2, "android.annotation.NonNull"

    .line 210
    .line 211
    invoke-direct {v9, v2}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    new-instance v10, Li8/c;

    .line 215
    .line 216
    const-string v2, "com.android.annotations.NonNull"

    .line 217
    .line 218
    invoke-direct {v10, v2}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    new-instance v11, Li8/c;

    .line 222
    .line 223
    const-string v2, "org.eclipse.jdt.annotation.NonNull"

    .line 224
    .line 225
    invoke-direct {v11, v2}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    new-instance v12, Li8/c;

    .line 229
    .line 230
    const-string v2, "org.checkerframework.checker.nullness.qual.NonNull"

    .line 231
    .line 232
    invoke-direct {v12, v2}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    new-instance v13, Li8/c;

    .line 236
    .line 237
    const-string v2, "lombok.NonNull"

    .line 238
    .line 239
    invoke-direct {v13, v2}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    new-instance v14, Li8/c;

    .line 243
    .line 244
    const-string v2, "io.reactivex.annotations.NonNull"

    .line 245
    .line 246
    invoke-direct {v14, v2}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    new-instance v15, Li8/c;

    .line 250
    .line 251
    const-string v2, "io.reactivex.rxjava3.annotations.NonNull"

    .line 252
    .line 253
    invoke-direct {v15, v2}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    filled-new-array/range {v5 .. v15}, [Li8/c;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    invoke-static {v2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 261
    .line 262
    .line 263
    move-result-object v2

    .line 264
    sput-object v2, LS7/C;->j:Ljava/util/List;

    .line 265
    .line 266
    new-instance v3, Li8/c;

    .line 267
    .line 268
    const-string v4, "org.checkerframework.checker.nullness.compatqual.NullableDecl"

    .line 269
    .line 270
    invoke-direct {v3, v4}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    sput-object v3, LS7/C;->k:Li8/c;

    .line 274
    .line 275
    new-instance v4, Li8/c;

    .line 276
    .line 277
    const-string v5, "org.checkerframework.checker.nullness.compatqual.NonNullDecl"

    .line 278
    .line 279
    invoke-direct {v4, v5}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    sput-object v4, LS7/C;->l:Li8/c;

    .line 283
    .line 284
    new-instance v5, Li8/c;

    .line 285
    .line 286
    const-string v6, "androidx.annotation.RecentlyNullable"

    .line 287
    .line 288
    invoke-direct {v5, v6}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    sput-object v5, LS7/C;->m:Li8/c;

    .line 292
    .line 293
    new-instance v6, Li8/c;

    .line 294
    .line 295
    const-string v7, "androidx.annotation.RecentlyNonNull"

    .line 296
    .line 297
    invoke-direct {v6, v7}, Li8/c;-><init>(Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    sput-object v6, LS7/C;->n:Li8/c;

    .line 301
    .line 302
    new-instance v7, Ljava/util/LinkedHashSet;

    .line 303
    .line 304
    invoke-direct {v7}, Ljava/util/LinkedHashSet;-><init>()V

    .line 305
    .line 306
    .line 307
    invoke-static {v7, v0}, Lf7/V;->l(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    invoke-static {v0, v1}, Lf7/V;->m(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    invoke-static {v0, v2}, Lf7/V;->l(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    invoke-static {v0, v3}, Lf7/V;->m(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    invoke-static {v0, v4}, Lf7/V;->m(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    invoke-static {v0, v5}, Lf7/V;->m(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    invoke-static {v0, v6}, Lf7/V;->m(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    move-object/from16 v1, v22

    .line 336
    .line 337
    invoke-static {v0, v1}, Lf7/V;->m(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;

    .line 338
    .line 339
    .line 340
    move-result-object v0

    .line 341
    move-object/from16 v1, v21

    .line 342
    .line 343
    invoke-static {v0, v1}, Lf7/V;->m(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;

    .line 344
    .line 345
    .line 346
    move-result-object v0

    .line 347
    move-object/from16 v1, v20

    .line 348
    .line 349
    invoke-static {v0, v1}, Lf7/V;->m(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    move-object/from16 v1, v19

    .line 354
    .line 355
    invoke-static {v0, v1}, Lf7/V;->m(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    sput-object v0, LS7/C;->o:Ljava/util/Set;

    .line 360
    .line 361
    sget-object v0, LS7/B;->o:Li8/c;

    .line 362
    .line 363
    sget-object v1, LS7/B;->p:Li8/c;

    .line 364
    .line 365
    filled-new-array {v0, v1}, [Li8/c;

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    invoke-static {v0}, Lf7/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 370
    .line 371
    .line 372
    move-result-object v0

    .line 373
    sput-object v0, LS7/C;->p:Ljava/util/Set;

    .line 374
    .line 375
    sget-object v0, LS7/B;->n:Li8/c;

    .line 376
    .line 377
    sget-object v1, LS7/B;->q:Li8/c;

    .line 378
    .line 379
    filled-new-array {v0, v1}, [Li8/c;

    .line 380
    .line 381
    .line 382
    move-result-object v0

    .line 383
    invoke-static {v0}, Lf7/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 384
    .line 385
    .line 386
    move-result-object v0

    .line 387
    sput-object v0, LS7/C;->q:Ljava/util/Set;

    .line 388
    .line 389
    sget-object v0, LS7/B;->d:Li8/c;

    .line 390
    .line 391
    sget-object v1, LG7/k$a;->H:Li8/c;

    .line 392
    .line 393
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    sget-object v1, LS7/B;->f:Li8/c;

    .line 398
    .line 399
    sget-object v2, LG7/k$a;->L:Li8/c;

    .line 400
    .line 401
    invoke-static {v1, v2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 402
    .line 403
    .line 404
    move-result-object v1

    .line 405
    sget-object v2, LS7/B;->h:Li8/c;

    .line 406
    .line 407
    sget-object v3, LG7/k$a;->y:Li8/c;

    .line 408
    .line 409
    invoke-static {v2, v3}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 410
    .line 411
    .line 412
    move-result-object v2

    .line 413
    sget-object v3, LS7/B;->i:Li8/c;

    .line 414
    .line 415
    sget-object v4, LG7/k$a;->P:Li8/c;

    .line 416
    .line 417
    invoke-static {v3, v4}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 418
    .line 419
    .line 420
    move-result-object v3

    .line 421
    filled-new-array {v0, v1, v2, v3}, [Le7/n;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    invoke-static {v0}, Lf7/L;->k([Le7/n;)Ljava/util/Map;

    .line 426
    .line 427
    .line 428
    move-result-object v0

    .line 429
    sput-object v0, LS7/C;->r:Ljava/util/Map;

    .line 430
    .line 431
    return-void
.end method

.method public static final a()Li8/c;
    .locals 1

    .line 1
    sget-object v0, LS7/C;->n:Li8/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final b()Li8/c;
    .locals 1

    .line 1
    sget-object v0, LS7/C;->m:Li8/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final c()Li8/c;
    .locals 1

    .line 1
    sget-object v0, LS7/C;->l:Li8/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final d()Li8/c;
    .locals 1

    .line 1
    sget-object v0, LS7/C;->k:Li8/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final e()Li8/c;
    .locals 1

    .line 1
    sget-object v0, LS7/C;->i:Li8/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final f()Li8/c;
    .locals 1

    .line 1
    sget-object v0, LS7/C;->h:Li8/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final g()Li8/c;
    .locals 1

    .line 1
    sget-object v0, LS7/C;->d:Li8/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final h()Li8/c;
    .locals 1

    .line 1
    sget-object v0, LS7/C;->e:Li8/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final i()Li8/c;
    .locals 1

    .line 1
    sget-object v0, LS7/C;->f:Li8/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final j()Li8/c;
    .locals 1

    .line 1
    sget-object v0, LS7/C;->a:Li8/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final k()Li8/c;
    .locals 1

    .line 1
    sget-object v0, LS7/C;->b:Li8/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final l()Li8/c;
    .locals 1

    .line 1
    sget-object v0, LS7/C;->c:Li8/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final m()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Li8/c;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LS7/C;->q:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final n()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Li8/c;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LS7/C;->j:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final o()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Li8/c;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LS7/C;->g:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final p()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Li8/c;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LS7/C;->p:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method
