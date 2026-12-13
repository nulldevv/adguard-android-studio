.class public final Lkotlinx/datetime/DateTimePeriod$Companion;
.super Ljava/lang/Object;
.source "DateTimePeriod.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lkotlinx/datetime/DateTimePeriod;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000f\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0008H\u00c6\u0001\u00a8\u0006\t"
    }
    d2 = {
        "Lkotlinx/datetime/DateTimePeriod$Companion;",
        "",
        "()V",
        "parse",
        "Lkotlinx/datetime/DateTimePeriod;",
        "text",
        "",
        "serializer",
        "Lkotlinx/serialization/KSerializer;",
        "kotlinx-datetime"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lkotlinx/datetime/DateTimePeriod$Companion;-><init>()V

    return-void
.end method

.method private static final parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;
    .locals 3

    .line 1
    new-instance v0, Lkotlinx/datetime/DateTimeFormatException;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Parse error at char "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p1, ": "

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-direct {v0, p0}, Lkotlinx/datetime/DateTimeFormatException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw v0
.end method

.method private static final parse$toIntThrowing(JIC)I
    .locals 2

    .line 1
    const-wide/32 v0, -0x80000000

    .line 2
    .line 3
    .line 4
    cmp-long v0, p0, v0

    .line 5
    .line 6
    if-ltz v0, :cond_0

    .line 7
    .line 8
    const-wide/32 v0, 0x7fffffff

    .line 9
    .line 10
    .line 11
    cmp-long v0, p0, v0

    .line 12
    .line 13
    if-gtz v0, :cond_0

    .line 14
    .line 15
    long-to-int p0, p0

    .line 16
    return p0

    .line 17
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v1, "Value "

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p0, " does not fit into an Int, which is required for component \'"

    .line 31
    .line 32
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const/16 p0, 0x27

    .line 39
    .line 40
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {p0, p2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 48
    .line 49
    .line 50
    new-instance p0, Le7/d;

    .line 51
    .line 52
    invoke-direct {p0}, Le7/d;-><init>()V

    .line 53
    .line 54
    .line 55
    throw p0
.end method


# virtual methods
.method public final parse(Ljava/lang/String;)Lkotlinx/datetime/DateTimePeriod;
    .locals 21

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "text"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x1

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v7, 0x0

    .line 13
    const/4 v8, 0x0

    .line 14
    const/4 v9, 0x0

    .line 15
    const/4 v10, 0x0

    .line 16
    const/4 v11, 0x0

    .line 17
    const/4 v12, 0x0

    .line 18
    const/4 v13, 0x0

    .line 19
    const/4 v14, 0x0

    .line 20
    :goto_0
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    .line 21
    .line 22
    .line 23
    move-result v15

    .line 24
    const/4 v2, 0x6

    .line 25
    const/4 v1, 0x7

    .line 26
    if-lt v3, v15, :cond_4

    .line 27
    .line 28
    if-eqz v4, :cond_3

    .line 29
    .line 30
    if-eq v4, v2, :cond_2

    .line 31
    .line 32
    int-to-long v2, v6

    .line 33
    mul-int/2addr v7, v1

    .line 34
    int-to-long v0, v7

    .line 35
    add-long/2addr v2, v0

    .line 36
    const-wide/32 v0, -0x80000000

    .line 37
    .line 38
    .line 39
    cmp-long v0, v0, v2

    .line 40
    .line 41
    if-gtz v0, :cond_1

    .line 42
    .line 43
    const-wide/32 v0, 0x7fffffff

    .line 44
    .line 45
    .line 46
    cmp-long v0, v2, v0

    .line 47
    .line 48
    if-gtz v0, :cond_1

    .line 49
    .line 50
    long-to-int v0, v2

    .line 51
    if-eqz v8, :cond_0

    .line 52
    .line 53
    int-to-long v1, v11

    .line 54
    move v11, v0

    .line 55
    move-wide v15, v1

    .line 56
    invoke-static/range {v9 .. v16}, Lkotlinx/datetime/DateTimePeriodKt;->DateTimePeriod(IIIIIIJ)Lkotlinx/datetime/DateTimePeriod;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    return-object v0

    .line 61
    :cond_0
    const-string v0, "At least one component is required, but none were found"

    .line 62
    .line 63
    const/4 v15, 0x0

    .line 64
    invoke-static {v0, v15}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 65
    .line 66
    .line 67
    new-instance v0, Le7/d;

    .line 68
    .line 69
    invoke-direct {v0}, Le7/d;-><init>()V

    .line 70
    .line 71
    .line 72
    throw v0

    .line 73
    :cond_1
    const/4 v15, 0x0

    .line 74
    const-string v0, "The total number of days under \'D\' and \'W\' designators should fit into an Int"

    .line 75
    .line 76
    invoke-static {v0, v15}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 77
    .line 78
    .line 79
    new-instance v0, Le7/d;

    .line 80
    .line 81
    invoke-direct {v0}, Le7/d;-><init>()V

    .line 82
    .line 83
    .line 84
    throw v0

    .line 85
    :cond_2
    const-string v0, "Unexpected end of input; at least one time component is required after \'T\'"

    .line 86
    .line 87
    invoke-static {v0, v3}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 88
    .line 89
    .line 90
    new-instance v0, Le7/d;

    .line 91
    .line 92
    invoke-direct {v0}, Le7/d;-><init>()V

    .line 93
    .line 94
    .line 95
    throw v0

    .line 96
    :cond_3
    const-string v0, "Unexpected end of input; \'P\' designator is required"

    .line 97
    .line 98
    invoke-static {v0, v3}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 99
    .line 100
    .line 101
    new-instance v0, Le7/d;

    .line 102
    .line 103
    invoke-direct {v0}, Le7/d;-><init>()V

    .line 104
    .line 105
    .line 106
    throw v0

    .line 107
    :cond_4
    const/16 v1, 0x2b

    .line 108
    .line 109
    const/16 v2, 0x2d

    .line 110
    .line 111
    if-nez v4, :cond_c

    .line 112
    .line 113
    add-int/lit8 v4, v3, 0x1

    .line 114
    .line 115
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    .line 116
    .line 117
    .line 118
    move-result v15

    .line 119
    if-lt v4, v15, :cond_6

    .line 120
    .line 121
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 122
    .line 123
    .line 124
    move-result v15

    .line 125
    if-eq v15, v1, :cond_5

    .line 126
    .line 127
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 128
    .line 129
    .line 130
    move-result v15

    .line 131
    if-eq v15, v2, :cond_5

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_5
    const-string v0, "Unexpected end of string; \'P\' designator is required"

    .line 135
    .line 136
    invoke-static {v0, v3}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 137
    .line 138
    .line 139
    new-instance v0, Le7/d;

    .line 140
    .line 141
    invoke-direct {v0}, Le7/d;-><init>()V

    .line 142
    .line 143
    .line 144
    throw v0

    .line 145
    :cond_6
    :goto_1
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 146
    .line 147
    .line 148
    move-result v15

    .line 149
    const/16 v2, 0x50

    .line 150
    .line 151
    if-ne v15, v1, :cond_7

    .line 152
    .line 153
    const/16 v1, 0x2d

    .line 154
    .line 155
    goto :goto_2

    .line 156
    :cond_7
    const/16 v1, 0x2d

    .line 157
    .line 158
    if-ne v15, v1, :cond_a

    .line 159
    .line 160
    :goto_2
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 161
    .line 162
    .line 163
    move-result v15

    .line 164
    if-ne v15, v1, :cond_8

    .line 165
    .line 166
    const/4 v5, -0x1

    .line 167
    :cond_8
    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    if-ne v1, v2, :cond_9

    .line 172
    .line 173
    add-int/lit8 v3, v3, 0x2

    .line 174
    .line 175
    goto :goto_3

    .line 176
    :cond_9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 177
    .line 178
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 179
    .line 180
    .line 181
    const-string v2, "Expected \'P\', got \'"

    .line 182
    .line 183
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    .line 187
    .line 188
    .line 189
    move-result v0

    .line 190
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    const/16 v0, 0x27

    .line 194
    .line 195
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-static {v0, v4}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 203
    .line 204
    .line 205
    new-instance v0, Le7/d;

    .line 206
    .line 207
    invoke-direct {v0}, Le7/d;-><init>()V

    .line 208
    .line 209
    .line 210
    throw v0

    .line 211
    :cond_a
    if-ne v15, v2, :cond_b

    .line 212
    .line 213
    move v3, v4

    .line 214
    :goto_3
    const/4 v4, 0x1

    .line 215
    goto/16 :goto_0

    .line 216
    .line 217
    :cond_b
    new-instance v1, Ljava/lang/StringBuilder;

    .line 218
    .line 219
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 220
    .line 221
    .line 222
    const-string v2, "Expected \'+\', \'-\', \'P\', got \'"

    .line 223
    .line 224
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 228
    .line 229
    .line 230
    move-result v0

    .line 231
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    const/16 v0, 0x27

    .line 235
    .line 236
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    invoke-static {v0, v3}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 244
    .line 245
    .line 246
    new-instance v0, Le7/d;

    .line 247
    .line 248
    invoke-direct {v0}, Le7/d;-><init>()V

    .line 249
    .line 250
    .line 251
    throw v0

    .line 252
    :cond_c
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 253
    .line 254
    .line 255
    move-result v2

    .line 256
    const/16 v15, 0x30

    .line 257
    .line 258
    if-ne v2, v1, :cond_d

    .line 259
    .line 260
    const/16 v1, 0x2d

    .line 261
    .line 262
    goto :goto_4

    .line 263
    :cond_d
    const/16 v1, 0x2d

    .line 264
    .line 265
    if-ne v2, v1, :cond_10

    .line 266
    .line 267
    :goto_4
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 268
    .line 269
    .line 270
    move-result v2

    .line 271
    if-ne v2, v1, :cond_e

    .line 272
    .line 273
    mul-int/lit8 v1, v5, -0x1

    .line 274
    .line 275
    goto :goto_5

    .line 276
    :cond_e
    move v1, v5

    .line 277
    :goto_5
    add-int/lit8 v2, v3, 0x1

    .line 278
    .line 279
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    .line 280
    .line 281
    .line 282
    move-result v8

    .line 283
    if-ge v2, v8, :cond_f

    .line 284
    .line 285
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 286
    .line 287
    .line 288
    move-result v8

    .line 289
    if-gt v15, v8, :cond_f

    .line 290
    .line 291
    const/16 v15, 0x3a

    .line 292
    .line 293
    if-ge v8, v15, :cond_f

    .line 294
    .line 295
    goto :goto_7

    .line 296
    :cond_f
    new-instance v1, Ljava/lang/StringBuilder;

    .line 297
    .line 298
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 299
    .line 300
    .line 301
    const-string v3, "A number expected after \'"

    .line 302
    .line 303
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 304
    .line 305
    .line 306
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 307
    .line 308
    .line 309
    move-result v0

    .line 310
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    const/16 v0, 0x27

    .line 314
    .line 315
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    invoke-static {v0, v2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 323
    .line 324
    .line 325
    new-instance v0, Le7/d;

    .line 326
    .line 327
    invoke-direct {v0}, Le7/d;-><init>()V

    .line 328
    .line 329
    .line 330
    throw v0

    .line 331
    :cond_10
    move v1, v15

    .line 332
    if-gt v1, v2, :cond_11

    .line 333
    .line 334
    const/16 v1, 0x3a

    .line 335
    .line 336
    if-ge v2, v1, :cond_11

    .line 337
    .line 338
    goto :goto_6

    .line 339
    :cond_11
    const/16 v1, 0x54

    .line 340
    .line 341
    if-ne v2, v1, :cond_13

    .line 342
    .line 343
    const/4 v1, 0x6

    .line 344
    if-ge v4, v1, :cond_12

    .line 345
    .line 346
    add-int/lit8 v3, v3, 0x1

    .line 347
    .line 348
    const/4 v4, 0x6

    .line 349
    goto/16 :goto_0

    .line 350
    .line 351
    :cond_12
    const-string v0, "Only one \'T\' designator is allowed"

    .line 352
    .line 353
    invoke-static {v0, v3}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 354
    .line 355
    .line 356
    new-instance v0, Le7/d;

    .line 357
    .line 358
    invoke-direct {v0}, Le7/d;-><init>()V

    .line 359
    .line 360
    .line 361
    throw v0

    .line 362
    :cond_13
    :goto_6
    move v2, v3

    .line 363
    move v1, v5

    .line 364
    :goto_7
    const-wide/16 v18, 0x0

    .line 365
    .line 366
    move v8, v5

    .line 367
    move v15, v6

    .line 368
    move/from16 v17, v7

    .line 369
    .line 370
    move-wide/from16 v5, v18

    .line 371
    .line 372
    :goto_8
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    .line 373
    .line 374
    .line 375
    move-result v7

    .line 376
    if-ge v2, v7, :cond_14

    .line 377
    .line 378
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 379
    .line 380
    .line 381
    move-result v7

    .line 382
    move/from16 v18, v8

    .line 383
    .line 384
    const/16 v8, 0x30

    .line 385
    .line 386
    if-gt v8, v7, :cond_15

    .line 387
    .line 388
    const/16 v8, 0x3a

    .line 389
    .line 390
    if-ge v7, v8, :cond_15

    .line 391
    .line 392
    const-wide/16 v7, 0xa

    .line 393
    .line 394
    :try_start_0
    invoke-static {v5, v6, v7, v8}, Lkotlinx/datetime/internal/MathJvmKt;->safeMultiply(JJ)J

    .line 395
    .line 396
    .line 397
    move-result-wide v5

    .line 398
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 399
    .line 400
    .line 401
    move-result v7

    .line 402
    const/16 v8, 0x30

    .line 403
    .line 404
    sub-int/2addr v7, v8

    .line 405
    int-to-long v7, v7

    .line 406
    invoke-static {v5, v6, v7, v8}, Lkotlinx/datetime/internal/MathJvmKt;->safeAdd(JJ)J

    .line 407
    .line 408
    .line 409
    move-result-wide v5
    :try_end_0
    .catch Ljava/lang/ArithmeticException; {:try_start_0 .. :try_end_0} :catch_0

    .line 410
    add-int/lit8 v2, v2, 0x1

    .line 411
    .line 412
    move/from16 v8, v18

    .line 413
    .line 414
    goto :goto_8

    .line 415
    :catch_0
    const-string v0, "The number is too large"

    .line 416
    .line 417
    invoke-static {v0, v3}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 418
    .line 419
    .line 420
    new-instance v0, Le7/d;

    .line 421
    .line 422
    invoke-direct {v0}, Le7/d;-><init>()V

    .line 423
    .line 424
    .line 425
    throw v0

    .line 426
    :cond_14
    move/from16 v18, v8

    .line 427
    .line 428
    :cond_15
    int-to-long v7, v1

    .line 429
    mul-long/2addr v5, v7

    .line 430
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    .line 431
    .line 432
    .line 433
    move-result v7

    .line 434
    const-string v8, "Expected a designator after the numerical value"

    .line 435
    .line 436
    if-eq v2, v7, :cond_2b

    .line 437
    .line 438
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 439
    .line 440
    .line 441
    move-result v7

    .line 442
    invoke-static {v7}, Ljava/lang/Character;->toUpperCase(C)C

    .line 443
    .line 444
    .line 445
    move-result v7

    .line 446
    move/from16 v19, v9

    .line 447
    .line 448
    const/16 v9, 0x59

    .line 449
    .line 450
    move/from16 v20, v10

    .line 451
    .line 452
    const-string v10, "Wrong component order: should be \'Y\', \'M\', \'W\', \'D\', then designator \'T\', then \'H\', \'M\', \'S\'"

    .line 453
    .line 454
    if-ne v7, v9, :cond_17

    .line 455
    .line 456
    const/4 v1, 0x2

    .line 457
    if-ge v4, v1, :cond_16

    .line 458
    .line 459
    invoke-static {v5, v6, v3, v9}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$toIntThrowing(JIC)I

    .line 460
    .line 461
    .line 462
    move-result v9

    .line 463
    move v4, v1

    .line 464
    move v6, v15

    .line 465
    move/from16 v7, v17

    .line 466
    .line 467
    :goto_9
    move/from16 v10, v20

    .line 468
    .line 469
    :goto_a
    const/4 v1, 0x1

    .line 470
    goto/16 :goto_10

    .line 471
    .line 472
    :cond_16
    invoke-static {v10, v2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 473
    .line 474
    .line 475
    new-instance v0, Le7/d;

    .line 476
    .line 477
    invoke-direct {v0}, Le7/d;-><init>()V

    .line 478
    .line 479
    .line 480
    throw v0

    .line 481
    :cond_17
    const/16 v9, 0x4d

    .line 482
    .line 483
    if-ne v7, v9, :cond_1b

    .line 484
    .line 485
    const/4 v9, 0x6

    .line 486
    if-lt v4, v9, :cond_19

    .line 487
    .line 488
    const/16 v1, 0x8

    .line 489
    .line 490
    if-ge v4, v1, :cond_18

    .line 491
    .line 492
    const/16 v7, 0x4d

    .line 493
    .line 494
    invoke-static {v5, v6, v3, v7}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$toIntThrowing(JIC)I

    .line 495
    .line 496
    .line 497
    move-result v13

    .line 498
    move v4, v1

    .line 499
    :goto_b
    move v6, v15

    .line 500
    :goto_c
    move/from16 v7, v17

    .line 501
    .line 502
    :goto_d
    move/from16 v9, v19

    .line 503
    .line 504
    goto :goto_9

    .line 505
    :cond_18
    invoke-static {v10, v2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 506
    .line 507
    .line 508
    new-instance v0, Le7/d;

    .line 509
    .line 510
    invoke-direct {v0}, Le7/d;-><init>()V

    .line 511
    .line 512
    .line 513
    throw v0

    .line 514
    :cond_19
    const/16 v7, 0x4d

    .line 515
    .line 516
    const/4 v1, 0x3

    .line 517
    if-ge v4, v1, :cond_1a

    .line 518
    .line 519
    invoke-static {v5, v6, v3, v7}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$toIntThrowing(JIC)I

    .line 520
    .line 521
    .line 522
    move-result v10

    .line 523
    move v4, v1

    .line 524
    move v6, v15

    .line 525
    move/from16 v7, v17

    .line 526
    .line 527
    move/from16 v9, v19

    .line 528
    .line 529
    goto :goto_a

    .line 530
    :cond_1a
    invoke-static {v10, v2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 531
    .line 532
    .line 533
    new-instance v0, Le7/d;

    .line 534
    .line 535
    invoke-direct {v0}, Le7/d;-><init>()V

    .line 536
    .line 537
    .line 538
    throw v0

    .line 539
    :cond_1b
    const/16 v9, 0x57

    .line 540
    .line 541
    if-ne v7, v9, :cond_1d

    .line 542
    .line 543
    const/4 v1, 0x4

    .line 544
    if-ge v4, v1, :cond_1c

    .line 545
    .line 546
    invoke-static {v5, v6, v3, v9}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$toIntThrowing(JIC)I

    .line 547
    .line 548
    .line 549
    move-result v3

    .line 550
    move v4, v1

    .line 551
    move v7, v3

    .line 552
    move v6, v15

    .line 553
    goto :goto_d

    .line 554
    :cond_1c
    invoke-static {v10, v2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 555
    .line 556
    .line 557
    new-instance v0, Le7/d;

    .line 558
    .line 559
    invoke-direct {v0}, Le7/d;-><init>()V

    .line 560
    .line 561
    .line 562
    throw v0

    .line 563
    :cond_1d
    const/16 v9, 0x44

    .line 564
    .line 565
    if-ne v7, v9, :cond_1f

    .line 566
    .line 567
    const/4 v1, 0x5

    .line 568
    if-ge v4, v1, :cond_1e

    .line 569
    .line 570
    invoke-static {v5, v6, v3, v9}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$toIntThrowing(JIC)I

    .line 571
    .line 572
    .line 573
    move-result v3

    .line 574
    move v4, v1

    .line 575
    move v6, v3

    .line 576
    goto :goto_c

    .line 577
    :cond_1e
    invoke-static {v10, v2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 578
    .line 579
    .line 580
    new-instance v0, Le7/d;

    .line 581
    .line 582
    invoke-direct {v0}, Le7/d;-><init>()V

    .line 583
    .line 584
    .line 585
    throw v0

    .line 586
    :cond_1f
    const/16 v9, 0x48

    .line 587
    .line 588
    if-ne v7, v9, :cond_21

    .line 589
    .line 590
    const/4 v9, 0x7

    .line 591
    if-ge v4, v9, :cond_20

    .line 592
    .line 593
    const/4 v1, 0x6

    .line 594
    if-lt v4, v1, :cond_20

    .line 595
    .line 596
    const/16 v1, 0x48

    .line 597
    .line 598
    invoke-static {v5, v6, v3, v1}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$toIntThrowing(JIC)I

    .line 599
    .line 600
    .line 601
    move-result v12

    .line 602
    move v4, v9

    .line 603
    goto :goto_b

    .line 604
    :cond_20
    invoke-static {v10, v2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 605
    .line 606
    .line 607
    new-instance v0, Le7/d;

    .line 608
    .line 609
    invoke-direct {v0}, Le7/d;-><init>()V

    .line 610
    .line 611
    .line 612
    throw v0

    .line 613
    :cond_21
    const/16 v9, 0x53

    .line 614
    .line 615
    const/16 v14, 0x9

    .line 616
    .line 617
    if-ne v7, v9, :cond_23

    .line 618
    .line 619
    if-ge v4, v14, :cond_22

    .line 620
    .line 621
    const/4 v1, 0x6

    .line 622
    if-lt v4, v1, :cond_22

    .line 623
    .line 624
    invoke-static {v5, v6, v3, v9}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$toIntThrowing(JIC)I

    .line 625
    .line 626
    .line 627
    move-result v1

    .line 628
    move v4, v14

    .line 629
    move v6, v15

    .line 630
    move/from16 v7, v17

    .line 631
    .line 632
    move/from16 v9, v19

    .line 633
    .line 634
    move/from16 v10, v20

    .line 635
    .line 636
    move v14, v1

    .line 637
    goto/16 :goto_a

    .line 638
    .line 639
    :cond_22
    invoke-static {v10, v2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 640
    .line 641
    .line 642
    new-instance v0, Le7/d;

    .line 643
    .line 644
    invoke-direct {v0}, Le7/d;-><init>()V

    .line 645
    .line 646
    .line 647
    throw v0

    .line 648
    :cond_23
    const/16 v11, 0x2e

    .line 649
    .line 650
    if-ne v7, v11, :cond_24

    .line 651
    .line 652
    goto :goto_e

    .line 653
    :cond_24
    const/16 v11, 0x2c

    .line 654
    .line 655
    if-ne v7, v11, :cond_2a

    .line 656
    .line 657
    :goto_e
    add-int/lit8 v7, v2, 0x1

    .line 658
    .line 659
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    .line 660
    .line 661
    .line 662
    move-result v8

    .line 663
    if-ge v7, v8, :cond_29

    .line 664
    .line 665
    move v2, v7

    .line 666
    :goto_f
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    .line 667
    .line 668
    .line 669
    move-result v8

    .line 670
    if-ge v2, v8, :cond_25

    .line 671
    .line 672
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 673
    .line 674
    .line 675
    move-result v8

    .line 676
    const/16 v11, 0x30

    .line 677
    .line 678
    if-gt v11, v8, :cond_25

    .line 679
    .line 680
    const/16 v11, 0x3a

    .line 681
    .line 682
    if-ge v8, v11, :cond_25

    .line 683
    .line 684
    add-int/lit8 v2, v2, 0x1

    .line 685
    .line 686
    goto :goto_f

    .line 687
    :cond_25
    sub-int v8, v2, v7

    .line 688
    .line 689
    if-gt v8, v14, :cond_28

    .line 690
    .line 691
    new-instance v11, Ljava/lang/StringBuilder;

    .line 692
    .line 693
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 694
    .line 695
    .line 696
    invoke-virtual {v0, v7, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 697
    .line 698
    .line 699
    move-result-object v7

    .line 700
    const-string v14, "substring(...)"

    .line 701
    .line 702
    invoke-static {v7, v14}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 703
    .line 704
    .line 705
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 706
    .line 707
    .line 708
    rsub-int/lit8 v7, v8, 0x9

    .line 709
    .line 710
    const-string v8, "0"

    .line 711
    .line 712
    invoke-static {v8, v7}, LN8/o;->A(Ljava/lang/CharSequence;I)Ljava/lang/String;

    .line 713
    .line 714
    .line 715
    move-result-object v7

    .line 716
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 717
    .line 718
    .line 719
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 720
    .line 721
    .line 722
    move-result-object v7

    .line 723
    const/16 v8, 0xa

    .line 724
    .line 725
    invoke-static {v8}, LN8/a;->a(I)I

    .line 726
    .line 727
    .line 728
    move-result v8

    .line 729
    invoke-static {v7, v8}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 730
    .line 731
    .line 732
    move-result v7

    .line 733
    mul-int/2addr v7, v1

    .line 734
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 735
    .line 736
    .line 737
    move-result v1

    .line 738
    if-ne v1, v9, :cond_27

    .line 739
    .line 740
    const/16 v1, 0x9

    .line 741
    .line 742
    if-ge v4, v1, :cond_26

    .line 743
    .line 744
    const/4 v8, 0x6

    .line 745
    if-lt v4, v8, :cond_26

    .line 746
    .line 747
    invoke-static {v5, v6, v3, v9}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$toIntThrowing(JIC)I

    .line 748
    .line 749
    .line 750
    move-result v14

    .line 751
    move v4, v1

    .line 752
    move v11, v7

    .line 753
    goto/16 :goto_b

    .line 754
    .line 755
    :goto_10
    add-int/lit8 v3, v2, 0x1

    .line 756
    .line 757
    move v8, v1

    .line 758
    move/from16 v5, v18

    .line 759
    .line 760
    goto/16 :goto_0

    .line 761
    .line 762
    :cond_26
    invoke-static {v10, v2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 763
    .line 764
    .line 765
    new-instance v0, Le7/d;

    .line 766
    .line 767
    invoke-direct {v0}, Le7/d;-><init>()V

    .line 768
    .line 769
    .line 770
    throw v0

    .line 771
    :cond_27
    const-string v0, "Expected the \'S\' designator after a fraction"

    .line 772
    .line 773
    invoke-static {v0, v2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 774
    .line 775
    .line 776
    new-instance v0, Le7/d;

    .line 777
    .line 778
    invoke-direct {v0}, Le7/d;-><init>()V

    .line 779
    .line 780
    .line 781
    throw v0

    .line 782
    :cond_28
    const-string v0, "Only the nanosecond fractions of a second are supported"

    .line 783
    .line 784
    invoke-static {v0, v7}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 785
    .line 786
    .line 787
    new-instance v0, Le7/d;

    .line 788
    .line 789
    invoke-direct {v0}, Le7/d;-><init>()V

    .line 790
    .line 791
    .line 792
    throw v0

    .line 793
    :cond_29
    new-instance v1, Ljava/lang/StringBuilder;

    .line 794
    .line 795
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 796
    .line 797
    .line 798
    const-string v3, "Expected designator \'S\' after "

    .line 799
    .line 800
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 801
    .line 802
    .line 803
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 804
    .line 805
    .line 806
    move-result v0

    .line 807
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 808
    .line 809
    .line 810
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 811
    .line 812
    .line 813
    move-result-object v0

    .line 814
    invoke-static {v0, v7}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 815
    .line 816
    .line 817
    new-instance v0, Le7/d;

    .line 818
    .line 819
    invoke-direct {v0}, Le7/d;-><init>()V

    .line 820
    .line 821
    .line 822
    throw v0

    .line 823
    :cond_2a
    invoke-static {v8, v2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 824
    .line 825
    .line 826
    new-instance v0, Le7/d;

    .line 827
    .line 828
    invoke-direct {v0}, Le7/d;-><init>()V

    .line 829
    .line 830
    .line 831
    throw v0

    .line 832
    :cond_2b
    invoke-static {v8, v2}, Lkotlinx/datetime/DateTimePeriod$Companion;->parse$parseException(Ljava/lang/String;I)Ljava/lang/Void;

    .line 833
    .line 834
    .line 835
    new-instance v0, Le7/d;

    .line 836
    .line 837
    invoke-direct {v0}, Le7/d;-><init>()V

    .line 838
    .line 839
    .line 840
    throw v0
.end method

.method public final serializer()Lkotlinx/serialization/KSerializer;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/serialization/KSerializer<",
            "Lkotlinx/datetime/DateTimePeriod;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lkotlinx/datetime/serializers/DateTimePeriodIso8601Serializer;->INSTANCE:Lkotlinx/datetime/serializers/DateTimePeriodIso8601Serializer;

    .line 2
    .line 3
    check-cast v0, Lkotlinx/serialization/KSerializer;

    .line 4
    .line 5
    return-object v0
.end method
