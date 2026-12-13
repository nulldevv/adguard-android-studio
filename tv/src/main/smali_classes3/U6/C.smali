.class public LU6/C;
.super LU6/N;
.source "PropertyDescriptorImpl.java"

# interfaces
.implements LR6/V;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU6/C$a;
    }
.end annotation


# instance fields
.field public A:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LR6/Y;",
            ">;"
        }
    .end annotation
.end field

.field public B:LR6/Y;

.field public C:LR6/Y;

.field public D:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LR6/g0;",
            ">;"
        }
    .end annotation
.end field

.field public E:LU6/D;

.field public F:LR6/X;

.field public G:Z

.field public H:LR6/w;

.field public I:LR6/w;

.field public final p:LR6/E;

.field public q:LR6/u;

.field public r:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "+",
            "LR6/V;",
            ">;"
        }
    .end annotation
.end field

.field public final s:LR6/V;

.field public final t:LR6/b$a;

.field public final u:Z

.field public final v:Z

.field public final w:Z

.field public final x:Z

.field public final y:Z

.field public final z:Z


# direct methods
.method public constructor <init>(LR6/m;LR6/V;LS6/g;LR6/E;LR6/u;ZLq7/f;LR6/b$a;LR6/b0;ZZZZZZ)V
    .locals 11

    move-object v7, p0

    move-object v8, p4

    move-object/from16 v9, p5

    move-object/from16 v10, p8

    if-nez p1, :cond_0

    const/4 v0, 0x0

    invoke-static {v0}, LU6/C;->E(I)V

    :cond_0
    if-nez p3, :cond_1

    const/4 v0, 0x1

    invoke-static {v0}, LU6/C;->E(I)V

    :cond_1
    if-nez v8, :cond_2

    const/4 v0, 0x2

    invoke-static {v0}, LU6/C;->E(I)V

    :cond_2
    if-nez v9, :cond_3

    const/4 v0, 0x3

    invoke-static {v0}, LU6/C;->E(I)V

    :cond_3
    if-nez p7, :cond_4

    const/4 v0, 0x4

    invoke-static {v0}, LU6/C;->E(I)V

    :cond_4
    if-nez v10, :cond_5

    const/4 v0, 0x5

    invoke-static {v0}, LU6/C;->E(I)V

    :cond_5
    if-nez p9, :cond_6

    const/4 v0, 0x6

    invoke-static {v0}, LU6/C;->E(I)V

    :cond_6
    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p3

    move-object/from16 v3, p7

    move/from16 v5, p6

    move-object/from16 v6, p9

    .line 1
    invoke-direct/range {v0 .. v6}, LU6/N;-><init>(LR6/m;LS6/g;Lq7/f;LI7/G;ZLR6/b0;)V

    const/4 v0, 0x0

    .line 2
    iput-object v0, v7, LU6/C;->r:Ljava/util/Collection;

    .line 3
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v0

    iput-object v0, v7, LU6/C;->A:Ljava/util/List;

    .line 4
    iput-object v8, v7, LU6/C;->p:LR6/E;

    .line 5
    iput-object v9, v7, LU6/C;->q:LR6/u;

    if-nez p2, :cond_7

    move-object v0, v7

    goto :goto_0

    :cond_7
    move-object v0, p2

    .line 6
    :goto_0
    iput-object v0, v7, LU6/C;->s:LR6/V;

    .line 7
    iput-object v10, v7, LU6/C;->t:LR6/b$a;

    move/from16 v0, p10

    .line 8
    iput-boolean v0, v7, LU6/C;->u:Z

    move/from16 v0, p11

    .line 9
    iput-boolean v0, v7, LU6/C;->v:Z

    move/from16 v0, p12

    .line 10
    iput-boolean v0, v7, LU6/C;->w:Z

    move/from16 v0, p13

    .line 11
    iput-boolean v0, v7, LU6/C;->x:Z

    move/from16 v0, p14

    .line 12
    iput-boolean v0, v7, LU6/C;->y:Z

    move/from16 v0, p15

    .line 13
    iput-boolean v0, v7, LU6/C;->z:Z

    return-void
.end method

.method private static synthetic E(I)V
    .locals 11

    .line 1
    const/16 v0, 0x2a

    .line 2
    .line 3
    const/16 v1, 0x29

    .line 4
    .line 5
    const/16 v2, 0x27

    .line 6
    .line 7
    const/16 v3, 0x26

    .line 8
    .line 9
    const/16 v4, 0x1c

    .line 10
    .line 11
    if-eq p0, v4, :cond_0

    .line 12
    .line 13
    if-eq p0, v3, :cond_0

    .line 14
    .line 15
    if-eq p0, v2, :cond_0

    .line 16
    .line 17
    if-eq p0, v1, :cond_0

    .line 18
    .line 19
    if-eq p0, v0, :cond_0

    .line 20
    .line 21
    packed-switch p0, :pswitch_data_0

    .line 22
    .line 23
    .line 24
    const-string v5, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    :pswitch_0
    const-string v5, "@NotNull method %s.%s must not return null"

    .line 28
    .line 29
    :goto_0
    const/4 v6, 0x2

    .line 30
    if-eq p0, v4, :cond_1

    .line 31
    .line 32
    if-eq p0, v3, :cond_1

    .line 33
    .line 34
    if-eq p0, v2, :cond_1

    .line 35
    .line 36
    if-eq p0, v1, :cond_1

    .line 37
    .line 38
    if-eq p0, v0, :cond_1

    .line 39
    .line 40
    packed-switch p0, :pswitch_data_1

    .line 41
    .line 42
    .line 43
    const/4 v7, 0x3

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    :pswitch_1
    move v7, v6

    .line 46
    :goto_1
    new-array v7, v7, [Ljava/lang/Object;

    .line 47
    .line 48
    const-string v8, "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl"

    .line 49
    .line 50
    const/4 v9, 0x0

    .line 51
    packed-switch p0, :pswitch_data_2

    .line 52
    .line 53
    .line 54
    :pswitch_2
    const-string v10, "containingDeclaration"

    .line 55
    .line 56
    aput-object v10, v7, v9

    .line 57
    .line 58
    goto/16 :goto_2

    .line 59
    .line 60
    :pswitch_3
    const-string v10, "overriddenDescriptors"

    .line 61
    .line 62
    aput-object v10, v7, v9

    .line 63
    .line 64
    goto/16 :goto_2

    .line 65
    .line 66
    :pswitch_4
    const-string v10, "newName"

    .line 67
    .line 68
    aput-object v10, v7, v9

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :pswitch_5
    const-string v10, "newVisibility"

    .line 72
    .line 73
    aput-object v10, v7, v9

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :pswitch_6
    const-string v10, "newModality"

    .line 77
    .line 78
    aput-object v10, v7, v9

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :pswitch_7
    const-string v10, "newOwner"

    .line 82
    .line 83
    aput-object v10, v7, v9

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :pswitch_8
    const-string v10, "accessorDescriptor"

    .line 87
    .line 88
    aput-object v10, v7, v9

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :pswitch_9
    const-string v10, "substitutor"

    .line 92
    .line 93
    aput-object v10, v7, v9

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :pswitch_a
    const-string v10, "copyConfiguration"

    .line 97
    .line 98
    aput-object v10, v7, v9

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :pswitch_b
    const-string v10, "originalSubstitutor"

    .line 102
    .line 103
    aput-object v10, v7, v9

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :pswitch_c
    aput-object v8, v7, v9

    .line 107
    .line 108
    goto :goto_2

    .line 109
    :pswitch_d
    const-string v10, "contextReceiverParameters"

    .line 110
    .line 111
    aput-object v10, v7, v9

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :pswitch_e
    const-string v10, "typeParameters"

    .line 115
    .line 116
    aput-object v10, v7, v9

    .line 117
    .line 118
    goto :goto_2

    .line 119
    :pswitch_f
    const-string v10, "outType"

    .line 120
    .line 121
    aput-object v10, v7, v9

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :pswitch_10
    const-string v10, "inType"

    .line 125
    .line 126
    aput-object v10, v7, v9

    .line 127
    .line 128
    goto :goto_2

    .line 129
    :pswitch_11
    const-string v10, "source"

    .line 130
    .line 131
    aput-object v10, v7, v9

    .line 132
    .line 133
    goto :goto_2

    .line 134
    :pswitch_12
    const-string v10, "kind"

    .line 135
    .line 136
    aput-object v10, v7, v9

    .line 137
    .line 138
    goto :goto_2

    .line 139
    :pswitch_13
    const-string v10, "name"

    .line 140
    .line 141
    aput-object v10, v7, v9

    .line 142
    .line 143
    goto :goto_2

    .line 144
    :pswitch_14
    const-string v10, "visibility"

    .line 145
    .line 146
    aput-object v10, v7, v9

    .line 147
    .line 148
    goto :goto_2

    .line 149
    :pswitch_15
    const-string v10, "modality"

    .line 150
    .line 151
    aput-object v10, v7, v9

    .line 152
    .line 153
    goto :goto_2

    .line 154
    :pswitch_16
    const-string v10, "annotations"

    .line 155
    .line 156
    aput-object v10, v7, v9

    .line 157
    .line 158
    :goto_2
    const/4 v9, 0x1

    .line 159
    if-eq p0, v4, :cond_6

    .line 160
    .line 161
    if-eq p0, v3, :cond_5

    .line 162
    .line 163
    if-eq p0, v2, :cond_4

    .line 164
    .line 165
    if-eq p0, v1, :cond_3

    .line 166
    .line 167
    if-eq p0, v0, :cond_2

    .line 168
    .line 169
    packed-switch p0, :pswitch_data_3

    .line 170
    .line 171
    .line 172
    aput-object v8, v7, v9

    .line 173
    .line 174
    goto :goto_3

    .line 175
    :pswitch_17
    const-string v8, "getAccessors"

    .line 176
    .line 177
    aput-object v8, v7, v9

    .line 178
    .line 179
    goto :goto_3

    .line 180
    :pswitch_18
    const-string v8, "getVisibility"

    .line 181
    .line 182
    aput-object v8, v7, v9

    .line 183
    .line 184
    goto :goto_3

    .line 185
    :pswitch_19
    const-string v8, "getModality"

    .line 186
    .line 187
    aput-object v8, v7, v9

    .line 188
    .line 189
    goto :goto_3

    .line 190
    :pswitch_1a
    const-string v8, "getReturnType"

    .line 191
    .line 192
    aput-object v8, v7, v9

    .line 193
    .line 194
    goto :goto_3

    .line 195
    :pswitch_1b
    const-string v8, "getContextReceiverParameters"

    .line 196
    .line 197
    aput-object v8, v7, v9

    .line 198
    .line 199
    goto :goto_3

    .line 200
    :pswitch_1c
    const-string v8, "getTypeParameters"

    .line 201
    .line 202
    aput-object v8, v7, v9

    .line 203
    .line 204
    goto :goto_3

    .line 205
    :cond_2
    const-string v8, "copy"

    .line 206
    .line 207
    aput-object v8, v7, v9

    .line 208
    .line 209
    goto :goto_3

    .line 210
    :cond_3
    const-string v8, "getOverriddenDescriptors"

    .line 211
    .line 212
    aput-object v8, v7, v9

    .line 213
    .line 214
    goto :goto_3

    .line 215
    :cond_4
    const-string v8, "getKind"

    .line 216
    .line 217
    aput-object v8, v7, v9

    .line 218
    .line 219
    goto :goto_3

    .line 220
    :cond_5
    const-string v8, "getOriginal"

    .line 221
    .line 222
    aput-object v8, v7, v9

    .line 223
    .line 224
    goto :goto_3

    .line 225
    :cond_6
    const-string v8, "getSourceToUseForCopy"

    .line 226
    .line 227
    aput-object v8, v7, v9

    .line 228
    .line 229
    :goto_3
    packed-switch p0, :pswitch_data_4

    .line 230
    .line 231
    .line 232
    const-string v8, "<init>"

    .line 233
    .line 234
    aput-object v8, v7, v6

    .line 235
    .line 236
    goto :goto_4

    .line 237
    :pswitch_1d
    const-string v8, "setOverriddenDescriptors"

    .line 238
    .line 239
    aput-object v8, v7, v6

    .line 240
    .line 241
    goto :goto_4

    .line 242
    :pswitch_1e
    const-string v8, "createSubstitutedCopy"

    .line 243
    .line 244
    aput-object v8, v7, v6

    .line 245
    .line 246
    goto :goto_4

    .line 247
    :pswitch_1f
    const-string v8, "getSubstitutedInitialSignatureDescriptor"

    .line 248
    .line 249
    aput-object v8, v7, v6

    .line 250
    .line 251
    goto :goto_4

    .line 252
    :pswitch_20
    const-string v8, "doSubstitute"

    .line 253
    .line 254
    aput-object v8, v7, v6

    .line 255
    .line 256
    goto :goto_4

    .line 257
    :pswitch_21
    const-string v8, "substitute"

    .line 258
    .line 259
    aput-object v8, v7, v6

    .line 260
    .line 261
    goto :goto_4

    .line 262
    :pswitch_22
    const-string v8, "setVisibility"

    .line 263
    .line 264
    aput-object v8, v7, v6

    .line 265
    .line 266
    goto :goto_4

    .line 267
    :pswitch_23
    const-string v8, "setType"

    .line 268
    .line 269
    aput-object v8, v7, v6

    .line 270
    .line 271
    goto :goto_4

    .line 272
    :pswitch_24
    const-string v8, "setInType"

    .line 273
    .line 274
    aput-object v8, v7, v6

    .line 275
    .line 276
    goto :goto_4

    .line 277
    :pswitch_25
    const-string v8, "create"

    .line 278
    .line 279
    aput-object v8, v7, v6

    .line 280
    .line 281
    :goto_4
    :pswitch_26
    invoke-static {v5, v7}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v5

    .line 285
    if-eq p0, v4, :cond_7

    .line 286
    .line 287
    if-eq p0, v3, :cond_7

    .line 288
    .line 289
    if-eq p0, v2, :cond_7

    .line 290
    .line 291
    if-eq p0, v1, :cond_7

    .line 292
    .line 293
    if-eq p0, v0, :cond_7

    .line 294
    .line 295
    packed-switch p0, :pswitch_data_5

    .line 296
    .line 297
    .line 298
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 299
    .line 300
    invoke-direct {p0, v5}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    goto :goto_5

    .line 304
    :cond_7
    :pswitch_27
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 305
    .line 306
    invoke-direct {p0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    :goto_5
    throw p0

    .line 310
    nop

    .line 311
    :pswitch_data_0
    .packed-switch 0x15
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    :pswitch_data_1
    .packed-switch 0x15
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    :pswitch_data_2
    .packed-switch 0x1
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_2
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_14
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_b
        :pswitch_c
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_12
        :pswitch_4
        :pswitch_11
        :pswitch_c
        :pswitch_c
        :pswitch_3
        :pswitch_c
        :pswitch_c
    .end packed-switch

    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    :pswitch_data_3
    .packed-switch 0x15
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
    .end packed-switch

    :pswitch_data_4
    .packed-switch 0x7
        :pswitch_25
        :pswitch_25
        :pswitch_25
        :pswitch_25
        :pswitch_25
        :pswitch_25
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_23
        :pswitch_23
        :pswitch_23
        :pswitch_23
        :pswitch_22
        :pswitch_26
        :pswitch_26
        :pswitch_26
        :pswitch_26
        :pswitch_26
        :pswitch_26
        :pswitch_21
        :pswitch_26
        :pswitch_20
        :pswitch_1f
        :pswitch_1f
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_1e
        :pswitch_26
        :pswitch_26
        :pswitch_1d
        :pswitch_26
        :pswitch_26
    .end packed-switch

    :pswitch_data_5
    .packed-switch 0x15
        :pswitch_27
        :pswitch_27
        :pswitch_27
        :pswitch_27
        :pswitch_27
        :pswitch_27
    .end packed-switch
.end method

.method public static synthetic J0(LU6/C;)LR6/Y;
    .locals 0

    .line 1
    iget-object p0, p0, LU6/C;->B:LR6/Y;

    .line 2
    .line 3
    return-object p0
.end method

.method public static L0(LR6/m;LS6/g;LR6/E;LR6/u;ZLq7/f;LR6/b$a;LR6/b0;ZZZZZZ)LU6/C;
    .locals 17

    if-nez p0, :cond_0

    const/4 v0, 0x7

    invoke-static {v0}, LU6/C;->E(I)V

    :cond_0
    if-nez p1, :cond_1

    const/16 v0, 0x8

    invoke-static {v0}, LU6/C;->E(I)V

    :cond_1
    if-nez p2, :cond_2

    const/16 v0, 0x9

    invoke-static {v0}, LU6/C;->E(I)V

    :cond_2
    if-nez p3, :cond_3

    const/16 v0, 0xa

    invoke-static {v0}, LU6/C;->E(I)V

    :cond_3
    if-nez p5, :cond_4

    const/16 v0, 0xb

    invoke-static {v0}, LU6/C;->E(I)V

    :cond_4
    if-nez p6, :cond_5

    const/16 v0, 0xc

    invoke-static {v0}, LU6/C;->E(I)V

    :cond_5
    if-nez p7, :cond_6

    const/16 v0, 0xd

    invoke-static {v0}, LU6/C;->E(I)V

    .line 1
    :cond_6
    new-instance v16, LU6/C;

    const/4 v2, 0x0

    move-object/from16 v0, v16

    move-object/from16 v1, p0

    move-object/from16 v3, p1

    move-object/from16 v4, p2

    move-object/from16 v5, p3

    move/from16 v6, p4

    move-object/from16 v7, p5

    move-object/from16 v8, p6

    move-object/from16 v9, p7

    move/from16 v10, p8

    move/from16 v11, p9

    move/from16 v12, p10

    move/from16 v13, p11

    move/from16 v14, p12

    move/from16 v15, p13

    invoke-direct/range {v0 .. v15}, LU6/C;-><init>(LR6/m;LR6/V;LS6/g;LR6/E;LR6/u;ZLq7/f;LR6/b$a;LR6/b0;ZZZZZZ)V

    return-object v16
.end method

.method public static Q0(LI7/q0;LR6/U;)LR6/y;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/16 v0, 0x1e

    .line 4
    .line 5
    invoke-static {v0}, LU6/C;->E(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    if-nez p1, :cond_1

    .line 9
    .line 10
    const/16 v0, 0x1f

    .line 11
    .line 12
    invoke-static {v0}, LU6/C;->E(I)V

    .line 13
    .line 14
    .line 15
    :cond_1
    invoke-interface {p1}, LR6/y;->a0()LR6/y;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    invoke-interface {p1}, LR6/y;->a0()LR6/y;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-interface {p1, p0}, LR6/y;->c(LI7/q0;)LR6/y;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    goto :goto_0

    .line 30
    :cond_2
    const/4 p0, 0x0

    .line 31
    :goto_0
    return-object p0
.end method

.method public static V0(LR6/u;LR6/b$a;)LR6/u;
    .locals 1

    .line 1
    sget-object v0, LR6/b$a;->FAKE_OVERRIDE:LR6/b$a;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LR6/u;->f()LR6/u;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, LR6/t;->g(LR6/u;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    sget-object p0, LR6/t;->h:LR6/u;

    .line 16
    .line 17
    :cond_0
    return-object p0
.end method

.method public static a1(LI7/q0;LR6/V;LR6/Y;)LR6/Y;
    .locals 4

    .line 1
    invoke-interface {p2}, LR6/j0;->getType()LI7/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LI7/x0;->IN_VARIANCE:LI7/x0;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, LI7/q0;->p(LI7/G;LI7/x0;)LI7/G;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    return-object p0

    .line 15
    :cond_0
    new-instance v0, LU6/F;

    .line 16
    .line 17
    new-instance v1, LC7/c;

    .line 18
    .line 19
    invoke-interface {p2}, LR6/Y;->getValue()LC7/g;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, LC7/f;

    .line 24
    .line 25
    invoke-interface {v2}, LC7/f;->a()Lq7/f;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-interface {p2}, LR6/Y;->getValue()LC7/g;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-direct {v1, p1, p0, v2, v3}, LC7/c;-><init>(LR6/a;LI7/G;Lq7/f;LC7/g;)V

    .line 34
    .line 35
    .line 36
    invoke-interface {p2}, LS6/a;->getAnnotations()LS6/g;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-direct {v0, p1, v1, p0}, LU6/F;-><init>(LR6/m;LC7/g;LS6/g;)V

    .line 41
    .line 42
    .line 43
    return-object v0
.end method

.method public static b1(LI7/q0;LR6/V;LR6/Y;)LR6/Y;
    .locals 3

    .line 1
    invoke-interface {p2}, LR6/j0;->getType()LI7/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LI7/x0;->IN_VARIANCE:LI7/x0;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, LI7/q0;->p(LI7/G;LI7/x0;)LI7/G;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    return-object p0

    .line 15
    :cond_0
    new-instance v0, LU6/F;

    .line 16
    .line 17
    new-instance v1, LC7/d;

    .line 18
    .line 19
    invoke-interface {p2}, LR6/Y;->getValue()LC7/g;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-direct {v1, p1, p0, v2}, LC7/d;-><init>(LR6/a;LI7/G;LC7/g;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p2}, LS6/a;->getAnnotations()LS6/g;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-direct {v0, p1, v1, p0}, LU6/F;-><init>(LR6/m;LC7/g;LS6/g;)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method


# virtual methods
.method public C0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LU6/C;->x:Z

    .line 2
    .line 3
    return v0
.end method

.method public I()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LU6/C;->w:Z

    .line 2
    .line 3
    return v0
.end method

.method public K0(LR6/m;LR6/E;LR6/u;LR6/b$a;Z)LR6/V;
    .locals 1

    .line 1
    invoke-virtual {p0}, LU6/C;->U0()LU6/C$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LU6/C$a;->u(LR6/m;)LU6/C$a;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p1, v0}, LU6/C$a;->t(LR6/b;)LU6/C$a;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1, p2}, LU6/C$a;->s(LR6/E;)LU6/C$a;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1, p3}, LU6/C$a;->w(LR6/u;)LU6/C$a;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1, p4}, LU6/C$a;->r(LR6/b$a;)LU6/C$a;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1, p5}, LU6/C$a;->q(Z)LU6/C$a;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, LU6/C$a;->n()LR6/V;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    if-nez p1, :cond_0

    .line 35
    .line 36
    const/16 p2, 0x2a

    .line 37
    .line 38
    invoke-static {p2}, LU6/C;->E(I)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-object p1
.end method

.method public L()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LU6/C;->z:Z

    .line 2
    .line 3
    return v0
.end method

.method public M0(LR6/m;LR6/E;LR6/u;LR6/V;LR6/b$a;Lq7/f;LR6/b0;)LU6/C;
    .locals 17

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/16 v0, 0x20

    .line 4
    .line 5
    invoke-static {v0}, LU6/C;->E(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    if-nez p2, :cond_1

    .line 9
    .line 10
    const/16 v0, 0x21

    .line 11
    .line 12
    invoke-static {v0}, LU6/C;->E(I)V

    .line 13
    .line 14
    .line 15
    :cond_1
    if-nez p3, :cond_2

    .line 16
    .line 17
    const/16 v0, 0x22

    .line 18
    .line 19
    invoke-static {v0}, LU6/C;->E(I)V

    .line 20
    .line 21
    .line 22
    :cond_2
    if-nez p5, :cond_3

    .line 23
    .line 24
    const/16 v0, 0x23

    .line 25
    .line 26
    invoke-static {v0}, LU6/C;->E(I)V

    .line 27
    .line 28
    .line 29
    :cond_3
    if-nez p6, :cond_4

    .line 30
    .line 31
    const/16 v0, 0x24

    .line 32
    .line 33
    invoke-static {v0}, LU6/C;->E(I)V

    .line 34
    .line 35
    .line 36
    :cond_4
    if-nez p7, :cond_5

    .line 37
    .line 38
    const/16 v0, 0x25

    .line 39
    .line 40
    invoke-static {v0}, LU6/C;->E(I)V

    .line 41
    .line 42
    .line 43
    :cond_5
    new-instance v16, LU6/C;

    .line 44
    .line 45
    invoke-virtual/range {p0 .. p0}, LS6/b;->getAnnotations()LS6/g;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual/range {p0 .. p0}, LU6/N;->f0()Z

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    invoke-virtual/range {p0 .. p0}, LU6/C;->o0()Z

    .line 54
    .line 55
    .line 56
    move-result v10

    .line 57
    invoke-virtual/range {p0 .. p0}, LU6/C;->isConst()Z

    .line 58
    .line 59
    .line 60
    move-result v11

    .line 61
    invoke-virtual/range {p0 .. p0}, LU6/C;->I()Z

    .line 62
    .line 63
    .line 64
    move-result v12

    .line 65
    invoke-virtual/range {p0 .. p0}, LU6/C;->C0()Z

    .line 66
    .line 67
    .line 68
    move-result v13

    .line 69
    invoke-virtual/range {p0 .. p0}, LU6/C;->isExternal()Z

    .line 70
    .line 71
    .line 72
    move-result v14

    .line 73
    invoke-virtual/range {p0 .. p0}, LU6/C;->L()Z

    .line 74
    .line 75
    .line 76
    move-result v15

    .line 77
    move-object/from16 v0, v16

    .line 78
    .line 79
    move-object/from16 v1, p1

    .line 80
    .line 81
    move-object/from16 v2, p4

    .line 82
    .line 83
    move-object/from16 v4, p2

    .line 84
    .line 85
    move-object/from16 v5, p3

    .line 86
    .line 87
    move-object/from16 v7, p6

    .line 88
    .line 89
    move-object/from16 v8, p5

    .line 90
    .line 91
    move-object/from16 v9, p7

    .line 92
    .line 93
    invoke-direct/range {v0 .. v15}, LU6/C;-><init>(LR6/m;LR6/V;LS6/g;LR6/E;LR6/u;ZLq7/f;LR6/b$a;LR6/b0;ZZZZZZ)V

    .line 94
    .line 95
    .line 96
    return-object v16
.end method

.method public N(LR6/o;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            "D:",
            "Ljava/lang/Object;",
            ">(",
            "LR6/o<",
            "TR;TD;>;TD;)TR;"
        }
    .end annotation

    .line 1
    invoke-interface {p1, p0, p2}, LR6/o;->f(LR6/V;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public N0(LU6/C$a;)LR6/V;
    .locals 20

    move-object/from16 v8, p0

    if-nez p1, :cond_0

    const/16 v0, 0x1d

    invoke-static {v0}, LU6/C;->E(I)V

    .line 1
    :cond_0
    invoke-static/range {p1 .. p1}, LU6/C$a;->b(LU6/C$a;)LR6/m;

    move-result-object v1

    invoke-static/range {p1 .. p1}, LU6/C$a;->f(LU6/C$a;)LR6/E;

    move-result-object v2

    invoke-static/range {p1 .. p1}, LU6/C$a;->g(LU6/C$a;)LR6/u;

    move-result-object v3

    .line 2
    invoke-static/range {p1 .. p1}, LU6/C$a;->h(LU6/C$a;)LR6/V;

    move-result-object v4

    invoke-static/range {p1 .. p1}, LU6/C$a;->i(LU6/C$a;)LR6/b$a;

    move-result-object v5

    invoke-static/range {p1 .. p1}, LU6/C$a;->j(LU6/C$a;)Lq7/f;

    move-result-object v6

    .line 3
    invoke-static/range {p1 .. p1}, LU6/C$a;->k(LU6/C$a;)Z

    move-result v0

    invoke-static/range {p1 .. p1}, LU6/C$a;->h(LU6/C$a;)LR6/V;

    move-result-object v7

    invoke-virtual {v8, v0, v7}, LU6/C;->P0(ZLR6/V;)LR6/b0;

    move-result-object v7

    move-object/from16 v0, p0

    .line 4
    invoke-virtual/range {v0 .. v7}, LU6/C;->M0(LR6/m;LR6/E;LR6/u;LR6/V;LR6/b$a;Lq7/f;LR6/b0;)LU6/C;

    move-result-object v0

    .line 5
    invoke-static/range {p1 .. p1}, LU6/C$a;->l(LU6/C$a;)Ljava/util/List;

    move-result-object v1

    if-nez v1, :cond_1

    invoke-virtual/range {p0 .. p0}, LU6/C;->getTypeParameters()Ljava/util/List;

    move-result-object v1

    goto :goto_0

    :cond_1
    invoke-static/range {p1 .. p1}, LU6/C$a;->l(LU6/C$a;)Ljava/util/List;

    move-result-object v1

    .line 6
    :goto_0
    new-instance v11, Ljava/util/ArrayList;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    invoke-direct {v11, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 7
    invoke-static/range {p1 .. p1}, LU6/C$a;->m(LU6/C$a;)LI7/o0;

    move-result-object v2

    .line 8
    invoke-static {v1, v2, v0, v11}, LI7/t;->b(Ljava/util/List;LI7/o0;LR6/m;Ljava/util/List;)LI7/q0;

    move-result-object v1

    .line 9
    invoke-static/range {p1 .. p1}, LU6/C$a;->c(LU6/C$a;)LI7/G;

    move-result-object v2

    .line 10
    sget-object v3, LI7/x0;->OUT_VARIANCE:LI7/x0;

    invoke-virtual {v1, v2, v3}, LI7/q0;->p(LI7/G;LI7/x0;)LI7/G;

    move-result-object v10

    const/4 v3, 0x0

    if-nez v10, :cond_2

    return-object v3

    .line 11
    :cond_2
    sget-object v4, LI7/x0;->IN_VARIANCE:LI7/x0;

    invoke-virtual {v1, v2, v4}, LI7/q0;->p(LI7/G;LI7/x0;)LI7/G;

    move-result-object v2

    if-eqz v2, :cond_3

    .line 12
    invoke-virtual {v0, v2}, LU6/C;->W0(LI7/G;)V

    .line 13
    :cond_3
    invoke-static/range {p1 .. p1}, LU6/C$a;->d(LU6/C$a;)LR6/Y;

    move-result-object v2

    if-eqz v2, :cond_5

    .line 14
    invoke-interface {v2, v1}, LR6/Y;->c(LI7/q0;)LR6/Y;

    move-result-object v2

    if-nez v2, :cond_4

    return-object v3

    :cond_4
    move-object v12, v2

    goto :goto_1

    :cond_5
    move-object v12, v3

    .line 15
    :goto_1
    iget-object v2, v8, LU6/C;->C:LR6/Y;

    if-eqz v2, :cond_6

    .line 16
    invoke-static {v1, v0, v2}, LU6/C;->b1(LI7/q0;LR6/V;LR6/Y;)LR6/Y;

    move-result-object v2

    move-object v13, v2

    goto :goto_2

    :cond_6
    move-object v13, v3

    .line 17
    :goto_2
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 18
    iget-object v2, v8, LU6/C;->A:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_7
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_8

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LR6/Y;

    .line 19
    invoke-static {v1, v0, v4}, LU6/C;->a1(LI7/q0;LR6/V;LR6/Y;)LR6/Y;

    move-result-object v4

    if-eqz v4, :cond_7

    .line 20
    invoke-interface {v14, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_8
    move-object v9, v0

    .line 21
    invoke-virtual/range {v9 .. v14}, LU6/C;->Y0(LI7/G;Ljava/util/List;LR6/Y;LR6/Y;Ljava/util/List;)V

    .line 22
    iget-object v2, v8, LU6/C;->E:LU6/D;

    if-nez v2, :cond_9

    move-object v2, v3

    goto :goto_4

    :cond_9
    new-instance v2, LU6/D;

    iget-object v4, v8, LU6/C;->E:LU6/D;

    .line 23
    invoke-virtual {v4}, LS6/b;->getAnnotations()LS6/g;

    move-result-object v11

    invoke-static/range {p1 .. p1}, LU6/C$a;->f(LU6/C$a;)LR6/E;

    move-result-object v12

    iget-object v4, v8, LU6/C;->E:LU6/D;

    invoke-virtual {v4}, LU6/B;->getVisibility()LR6/u;

    move-result-object v4

    invoke-static/range {p1 .. p1}, LU6/C$a;->i(LU6/C$a;)LR6/b$a;

    move-result-object v5

    invoke-static {v4, v5}, LU6/C;->V0(LR6/u;LR6/b$a;)LR6/u;

    move-result-object v13

    iget-object v4, v8, LU6/C;->E:LU6/D;

    .line 24
    invoke-virtual {v4}, LU6/B;->S()Z

    move-result v14

    iget-object v4, v8, LU6/C;->E:LU6/D;

    invoke-virtual {v4}, LU6/B;->isExternal()Z

    move-result v15

    iget-object v4, v8, LU6/C;->E:LU6/D;

    invoke-virtual {v4}, LU6/B;->isInline()Z

    move-result v16

    invoke-static/range {p1 .. p1}, LU6/C$a;->i(LU6/C$a;)LR6/b$a;

    move-result-object v17

    .line 25
    invoke-virtual/range {p1 .. p1}, LU6/C$a;->o()LR6/W;

    move-result-object v18

    sget-object v19, LR6/b0;->a:LR6/b0;

    move-object v9, v2

    move-object v10, v0

    invoke-direct/range {v9 .. v19}, LU6/D;-><init>(LR6/V;LS6/g;LR6/E;LR6/u;ZZZLR6/b$a;LR6/W;LR6/b0;)V

    :goto_4
    if-eqz v2, :cond_b

    .line 26
    iget-object v4, v8, LU6/C;->E:LU6/D;

    invoke-virtual {v4}, LU6/D;->getReturnType()LI7/G;

    move-result-object v4

    .line 27
    iget-object v5, v8, LU6/C;->E:LU6/D;

    invoke-static {v1, v5}, LU6/C;->Q0(LI7/q0;LR6/U;)LR6/y;

    move-result-object v5

    invoke-virtual {v2, v5}, LU6/B;->K0(LR6/y;)V

    if-eqz v4, :cond_a

    .line 28
    sget-object v5, LI7/x0;->OUT_VARIANCE:LI7/x0;

    invoke-virtual {v1, v4, v5}, LI7/q0;->p(LI7/G;LI7/x0;)LI7/G;

    move-result-object v4

    goto :goto_5

    :cond_a
    move-object v4, v3

    :goto_5
    invoke-virtual {v2, v4}, LU6/D;->N0(LI7/G;)V

    .line 29
    :cond_b
    iget-object v4, v8, LU6/C;->F:LR6/X;

    if-nez v4, :cond_c

    move-object v4, v3

    goto :goto_6

    :cond_c
    new-instance v4, LU6/E;

    iget-object v5, v8, LU6/C;->F:LR6/X;

    .line 30
    invoke-interface {v5}, LS6/a;->getAnnotations()LS6/g;

    move-result-object v11

    invoke-static/range {p1 .. p1}, LU6/C$a;->f(LU6/C$a;)LR6/E;

    move-result-object v12

    iget-object v5, v8, LU6/C;->F:LR6/X;

    invoke-interface {v5}, LR6/D;->getVisibility()LR6/u;

    move-result-object v5

    invoke-static/range {p1 .. p1}, LU6/C$a;->i(LU6/C$a;)LR6/b$a;

    move-result-object v6

    invoke-static {v5, v6}, LU6/C;->V0(LR6/u;LR6/b$a;)LR6/u;

    move-result-object v13

    iget-object v5, v8, LU6/C;->F:LR6/X;

    .line 31
    invoke-interface {v5}, LR6/U;->S()Z

    move-result v14

    iget-object v5, v8, LU6/C;->F:LR6/X;

    invoke-interface {v5}, LR6/D;->isExternal()Z

    move-result v15

    iget-object v5, v8, LU6/C;->F:LR6/X;

    invoke-interface {v5}, LR6/y;->isInline()Z

    move-result v16

    invoke-static/range {p1 .. p1}, LU6/C$a;->i(LU6/C$a;)LR6/b$a;

    move-result-object v17

    .line 32
    invoke-virtual/range {p1 .. p1}, LU6/C$a;->p()LR6/X;

    move-result-object v18

    sget-object v19, LR6/b0;->a:LR6/b0;

    move-object v9, v4

    move-object v10, v0

    invoke-direct/range {v9 .. v19}, LU6/E;-><init>(LR6/V;LS6/g;LR6/E;LR6/u;ZZZLR6/b$a;LR6/X;LR6/b0;)V

    :goto_6
    if-eqz v4, :cond_f

    .line 33
    iget-object v5, v8, LU6/C;->F:LR6/X;

    .line 34
    invoke-interface {v5}, LR6/a;->i()Ljava/util/List;

    move-result-object v13

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/4 v15, 0x0

    move-object v12, v4

    move-object v14, v1

    .line 35
    invoke-static/range {v12 .. v17}, LU6/p;->M0(LR6/y;Ljava/util/List;LI7/q0;ZZ[Z)Ljava/util/List;

    move-result-object v5

    const/4 v6, 0x0

    const/4 v7, 0x1

    if-nez v5, :cond_d

    .line 36
    invoke-virtual {v0, v7}, LU6/C;->X0(Z)V

    .line 37
    invoke-static/range {p1 .. p1}, LU6/C$a;->b(LU6/C$a;)LR6/m;

    move-result-object v5

    invoke-static {v5}, Ly7/c;->j(LR6/m;)LO6/h;

    move-result-object v5

    invoke-virtual {v5}, LO6/h;->H()LI7/O;

    move-result-object v5

    iget-object v9, v8, LU6/C;->F:LR6/X;

    .line 38
    invoke-interface {v9}, LR6/a;->i()Ljava/util/List;

    move-result-object v9

    invoke-interface {v9, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LR6/k0;

    invoke-interface {v9}, LS6/a;->getAnnotations()LS6/g;

    move-result-object v9

    .line 39
    invoke-static {v4, v5, v9}, LU6/E;->M0(LR6/X;LI7/G;LS6/g;)LU6/L;

    move-result-object v5

    .line 40
    invoke-static {v5}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    .line 41
    :cond_d
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v9

    if-ne v9, v7, :cond_e

    .line 42
    iget-object v7, v8, LU6/C;->F:LR6/X;

    invoke-static {v1, v7}, LU6/C;->Q0(LI7/q0;LR6/U;)LR6/y;

    move-result-object v7

    invoke-virtual {v4, v7}, LU6/B;->K0(LR6/y;)V

    .line 43
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LR6/k0;

    invoke-virtual {v4, v5}, LU6/E;->O0(LR6/k0;)V

    goto :goto_7

    .line 44
    :cond_e
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0

    .line 45
    :cond_f
    :goto_7
    iget-object v5, v8, LU6/C;->H:LR6/w;

    if-nez v5, :cond_10

    move-object v6, v3

    goto :goto_8

    :cond_10
    new-instance v6, LU6/o;

    .line 46
    invoke-interface {v5}, LS6/a;->getAnnotations()LS6/g;

    move-result-object v5

    invoke-direct {v6, v5, v0}, LU6/o;-><init>(LS6/g;LR6/V;)V

    :goto_8
    iget-object v5, v8, LU6/C;->I:LR6/w;

    if-nez v5, :cond_11

    goto :goto_9

    :cond_11
    new-instance v3, LU6/o;

    .line 47
    invoke-interface {v5}, LS6/a;->getAnnotations()LS6/g;

    move-result-object v5

    invoke-direct {v3, v5, v0}, LU6/o;-><init>(LS6/g;LR6/V;)V

    .line 48
    :goto_9
    invoke-virtual {v0, v2, v4, v6, v3}, LU6/C;->S0(LU6/D;LR6/X;LR6/w;LR6/w;)V

    .line 49
    invoke-static/range {p1 .. p1}, LU6/C$a;->e(LU6/C$a;)Z

    move-result v2

    if-eqz v2, :cond_13

    .line 50
    invoke-static {}, LS7/g;->a()LS7/g;

    move-result-object v2

    .line 51
    invoke-virtual/range {p0 .. p0}, LU6/C;->e()Ljava/util/Collection;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_a
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_12

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LR6/V;

    .line 52
    invoke-interface {v4, v1}, LR6/V;->c(LI7/q0;)LR6/V;

    move-result-object v4

    invoke-interface {v2, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_a

    .line 53
    :cond_12
    invoke-virtual {v0, v2}, LU6/C;->v0(Ljava/util/Collection;)V

    .line 54
    :cond_13
    invoke-virtual/range {p0 .. p0}, LU6/C;->isConst()Z

    move-result v1

    if-eqz v1, :cond_14

    iget-object v1, v8, LU6/N;->o:LB6/a;

    if-eqz v1, :cond_14

    .line 55
    iget-object v2, v8, LU6/N;->n:LH7/j;

    invoke-virtual {v0, v2, v1}, LU6/N;->H0(LH7/j;LB6/a;)V

    :cond_14
    return-object v0
.end method

.method public O0()LU6/D;
    .locals 1

    .line 1
    iget-object v0, p0, LU6/C;->E:LU6/D;

    .line 2
    .line 3
    return-object v0
.end method

.method public final P0(ZLR6/V;)LR6/b0;
    .locals 0

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p0}, LU6/C;->a()LR6/V;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    :goto_0
    invoke-interface {p2}, LR6/p;->getSource()LR6/b0;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    goto :goto_1

    .line 15
    :cond_1
    sget-object p1, LR6/b0;->a:LR6/b0;

    .line 16
    .line 17
    :goto_1
    if-nez p1, :cond_2

    .line 18
    .line 19
    const/16 p2, 0x1c

    .line 20
    .line 21
    invoke-static {p2}, LU6/C;->E(I)V

    .line 22
    .line 23
    .line 24
    :cond_2
    return-object p1
.end method

.method public R0(LU6/D;LR6/X;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0, v0}, LU6/C;->S0(LU6/D;LR6/X;LR6/w;LR6/w;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public S0(LU6/D;LR6/X;LR6/w;LR6/w;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU6/C;->E:LU6/D;

    .line 2
    .line 3
    iput-object p2, p0, LU6/C;->F:LR6/X;

    .line 4
    .line 5
    iput-object p3, p0, LU6/C;->H:LR6/w;

    .line 6
    .line 7
    iput-object p4, p0, LU6/C;->I:LR6/w;

    .line 8
    .line 9
    return-void
.end method

.method public T0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LU6/C;->G:Z

    .line 2
    .line 3
    return v0
.end method

.method public U0()LU6/C$a;
    .locals 1

    .line 1
    new-instance v0, LU6/C$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LU6/C$a;-><init>(LU6/C;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public W(LR6/a$a;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "LR6/a$a<",
            "TV;>;)TV;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public W0(LI7/G;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/16 p1, 0xe

    .line 4
    .line 5
    invoke-static {p1}, LU6/C;->E(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public X0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LU6/C;->G:Z

    .line 2
    .line 3
    return-void
.end method

.method public Y0(LI7/G;Ljava/util/List;LR6/Y;LR6/Y;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI7/G;",
            "Ljava/util/List<",
            "+",
            "LR6/g0;",
            ">;",
            "LR6/Y;",
            "LR6/Y;",
            "Ljava/util/List<",
            "LR6/Y;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/16 v0, 0x11

    .line 4
    .line 5
    invoke-static {v0}, LU6/C;->E(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    if-nez p2, :cond_1

    .line 9
    .line 10
    const/16 v0, 0x12

    .line 11
    .line 12
    invoke-static {v0}, LU6/C;->E(I)V

    .line 13
    .line 14
    .line 15
    :cond_1
    if-nez p5, :cond_2

    .line 16
    .line 17
    const/16 v0, 0x13

    .line 18
    .line 19
    invoke-static {v0}, LU6/C;->E(I)V

    .line 20
    .line 21
    .line 22
    :cond_2
    invoke-virtual {p0, p1}, LU6/M;->G0(LI7/G;)V

    .line 23
    .line 24
    .line 25
    new-instance p1, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, LU6/C;->D:Ljava/util/List;

    .line 31
    .line 32
    iput-object p4, p0, LU6/C;->C:LR6/Y;

    .line 33
    .line 34
    iput-object p3, p0, LU6/C;->B:LR6/Y;

    .line 35
    .line 36
    iput-object p5, p0, LU6/C;->A:Ljava/util/List;

    .line 37
    .line 38
    return-void
.end method

.method public Z0(LR6/u;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/16 v0, 0x14

    .line 4
    .line 5
    invoke-static {v0}, LU6/C;->E(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iput-object p1, p0, LU6/C;->q:LR6/u;

    .line 9
    .line 10
    return-void
.end method

.method public a()LR6/V;
    .locals 2

    .line 4
    iget-object v0, p0, LU6/C;->s:LR6/V;

    if-ne v0, p0, :cond_0

    move-object v0, p0

    goto :goto_0

    :cond_0
    invoke-interface {v0}, LR6/V;->a()LR6/V;

    move-result-object v0

    :goto_0
    if-nez v0, :cond_1

    const/16 v1, 0x26

    invoke-static {v1}, LU6/C;->E(I)V

    :cond_1
    return-object v0
.end method

.method public bridge synthetic a()LR6/a;
    .locals 1

    .line 1
    invoke-virtual {p0}, LU6/C;->a()LR6/V;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic a()LR6/b;
    .locals 1

    .line 2
    invoke-virtual {p0}, LU6/C;->a()LR6/V;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic a()LR6/m;
    .locals 1

    .line 3
    invoke-virtual {p0}, LU6/C;->a()LR6/V;

    move-result-object v0

    return-object v0
.end method

.method public b0()LR6/Y;
    .locals 1

    .line 1
    iget-object v0, p0, LU6/C;->B:LR6/Y;

    .line 2
    .line 3
    return-object v0
.end method

.method public c(LI7/q0;)LR6/V;
    .locals 1

    if-nez p1, :cond_0

    const/16 v0, 0x1b

    invoke-static {v0}, LU6/C;->E(I)V

    .line 2
    :cond_0
    invoke-virtual {p1}, LI7/q0;->k()Z

    move-result v0

    if-eqz v0, :cond_1

    return-object p0

    .line 3
    :cond_1
    invoke-virtual {p0}, LU6/C;->U0()LU6/C$a;

    move-result-object v0

    .line 4
    invoke-virtual {p1}, LI7/q0;->j()LI7/o0;

    move-result-object p1

    invoke-virtual {v0, p1}, LU6/C$a;->v(LI7/o0;)LU6/C$a;

    move-result-object p1

    .line 5
    invoke-virtual {p0}, LU6/C;->a()LR6/V;

    move-result-object v0

    invoke-virtual {p1, v0}, LU6/C$a;->t(LR6/b;)LU6/C$a;

    move-result-object p1

    .line 6
    invoke-virtual {p1}, LU6/C$a;->n()LR6/V;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic c(LI7/q0;)LR6/n;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LU6/C;->c(LI7/q0;)LR6/V;

    move-result-object p1

    return-object p1
.end method

.method public e()Ljava/util/Collection;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "+",
            "LR6/V;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LU6/C;->r:Ljava/util/Collection;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    :goto_0
    if-nez v0, :cond_1

    .line 11
    .line 12
    const/16 v1, 0x29

    .line 13
    .line 14
    invoke-static {v1}, LU6/C;->E(I)V

    .line 15
    .line 16
    .line 17
    :cond_1
    return-object v0
.end method

.method public bridge synthetic getGetter()LR6/W;
    .locals 1

    .line 1
    invoke-virtual {p0}, LU6/C;->O0()LU6/D;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getReturnType()LI7/G;
    .locals 2

    .line 1
    invoke-virtual {p0}, LU6/M;->getType()LI7/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/16 v1, 0x17

    .line 8
    .line 9
    invoke-static {v1}, LU6/C;->E(I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-object v0
.end method

.method public getSetter()LR6/X;
    .locals 1

    .line 1
    iget-object v0, p0, LU6/C;->F:LR6/X;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTypeParameters()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/g0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LU6/C;->D:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v2, "typeParameters == null for "

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw v0
.end method

.method public getVisibility()LR6/u;
    .locals 2

    .line 1
    iget-object v0, p0, LU6/C;->q:LR6/u;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/16 v1, 0x19

    .line 6
    .line 7
    invoke-static {v1}, LU6/C;->E(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-object v0
.end method

.method public h0()LR6/Y;
    .locals 1

    .line 1
    iget-object v0, p0, LU6/C;->C:LR6/Y;

    .line 2
    .line 3
    return-object v0
.end method

.method public i0()LR6/w;
    .locals 1

    .line 1
    iget-object v0, p0, LU6/C;->I:LR6/w;

    .line 2
    .line 3
    return-object v0
.end method

.method public isConst()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LU6/C;->v:Z

    .line 2
    .line 3
    return v0
.end method

.method public isExternal()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LU6/C;->y:Z

    .line 2
    .line 3
    return v0
.end method

.method public j()LR6/b$a;
    .locals 2

    .line 1
    iget-object v0, p0, LU6/C;->t:LR6/b$a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/16 v1, 0x27

    .line 6
    .line 7
    invoke-static {v1}, LU6/C;->E(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-object v0
.end method

.method public k()LR6/E;
    .locals 2

    .line 1
    iget-object v0, p0, LU6/C;->p:LR6/E;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/16 v1, 0x18

    .line 6
    .line 7
    invoke-static {v1}, LU6/C;->E(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-object v0
.end method

.method public l0()LR6/w;
    .locals 1

    .line 1
    iget-object v0, p0, LU6/C;->H:LR6/w;

    .line 2
    .line 3
    return-object v0
.end method

.method public m0()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/Y;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LU6/C;->A:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/16 v1, 0x16

    .line 6
    .line 7
    invoke-static {v1}, LU6/C;->E(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-object v0
.end method

.method public o0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LU6/C;->u:Z

    .line 2
    .line 3
    return v0
.end method

.method public bridge synthetic t0(LR6/m;LR6/E;LR6/u;LR6/b$a;Z)LR6/b;
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, LU6/C;->K0(LR6/m;LR6/E;LR6/u;LR6/b$a;Z)LR6/V;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public u()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LR6/U;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, LU6/C;->E:LU6/D;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v1, p0, LU6/C;->F:LR6/X;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    :cond_1
    return-object v0
.end method

.method public v0(Ljava/util/Collection;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "LR6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/16 v0, 0x28

    .line 4
    .line 5
    invoke-static {v0}, LU6/C;->E(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iput-object p1, p0, LU6/C;->r:Ljava/util/Collection;

    .line 9
    .line 10
    return-void
.end method

.method public bridge synthetic y0()LR6/p;
    .locals 1

    .line 1
    invoke-virtual {p0}, LU6/C;->a()LR6/V;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
