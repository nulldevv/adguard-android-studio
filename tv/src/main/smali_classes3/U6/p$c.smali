.class public LU6/p$c;
.super Ljava/lang/Object;
.source "FunctionDescriptorImpl.java"

# interfaces
.implements LR6/y$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LU6/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LR6/y$a<",
        "LR6/y;",
        ">;"
    }
.end annotation


# instance fields
.field public a:LI7/o0;

.field public b:LR6/m;

.field public c:LR6/E;

.field public d:LR6/u;

.field public e:LR6/y;

.field public f:LR6/b$a;

.field public g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LR6/k0;",
            ">;"
        }
    .end annotation
.end field

.field public h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LR6/Y;",
            ">;"
        }
    .end annotation
.end field

.field public i:LR6/Y;

.field public j:LR6/Y;

.field public k:LI7/G;

.field public l:Lq7/f;

.field public m:Z

.field public n:Z

.field public o:Z

.field public p:Z

.field public q:Z

.field public r:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LR6/g0;",
            ">;"
        }
    .end annotation
.end field

.field public s:LS6/g;

.field public t:Z

.field public u:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "LR6/a$a<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public v:Ljava/lang/Boolean;

.field public w:Z

.field public final synthetic x:LU6/p;


# direct methods
.method public constructor <init>(LU6/p;LI7/o0;LR6/m;LR6/E;LR6/u;LR6/b$a;Ljava/util/List;Ljava/util/List;LR6/Y;LI7/G;Lq7/f;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI7/o0;",
            "LR6/m;",
            "LR6/E;",
            "LR6/u;",
            "LR6/b$a;",
            "Ljava/util/List<",
            "LR6/k0;",
            ">;",
            "Ljava/util/List<",
            "LR6/Y;",
            ">;",
            "LR6/Y;",
            "LI7/G;",
            "Lq7/f;",
            ")V"
        }
    .end annotation

    const/4 v0, 0x0

    if-nez p2, :cond_0

    invoke-static {v0}, LU6/p$c;->u(I)V

    :cond_0
    const/4 v1, 0x1

    if-nez p3, :cond_1

    invoke-static {v1}, LU6/p$c;->u(I)V

    :cond_1
    if-nez p4, :cond_2

    const/4 v2, 0x2

    invoke-static {v2}, LU6/p$c;->u(I)V

    :cond_2
    if-nez p5, :cond_3

    const/4 v2, 0x3

    invoke-static {v2}, LU6/p$c;->u(I)V

    :cond_3
    if-nez p6, :cond_4

    const/4 v2, 0x4

    invoke-static {v2}, LU6/p$c;->u(I)V

    :cond_4
    if-nez p7, :cond_5

    const/4 v2, 0x5

    invoke-static {v2}, LU6/p$c;->u(I)V

    :cond_5
    if-nez p8, :cond_6

    const/4 v2, 0x6

    invoke-static {v2}, LU6/p$c;->u(I)V

    :cond_6
    if-nez p10, :cond_7

    const/4 v2, 0x7

    invoke-static {v2}, LU6/p$c;->u(I)V

    .line 1
    :cond_7
    iput-object p1, p0, LU6/p$c;->x:LU6/p;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v2, 0x0

    .line 2
    iput-object v2, p0, LU6/p$c;->e:LR6/y;

    .line 3
    invoke-static {p1}, LU6/p;->G0(LU6/p;)LR6/Y;

    move-result-object v3

    iput-object v3, p0, LU6/p$c;->j:LR6/Y;

    .line 4
    iput-boolean v1, p0, LU6/p$c;->m:Z

    .line 5
    iput-boolean v0, p0, LU6/p$c;->n:Z

    .line 6
    iput-boolean v0, p0, LU6/p$c;->o:Z

    .line 7
    iput-boolean v0, p0, LU6/p$c;->p:Z

    .line 8
    invoke-virtual {p1}, LU6/p;->u0()Z

    move-result v1

    iput-boolean v1, p0, LU6/p$c;->q:Z

    .line 9
    iput-object v2, p0, LU6/p$c;->r:Ljava/util/List;

    .line 10
    iput-object v2, p0, LU6/p$c;->s:LS6/g;

    .line 11
    invoke-virtual {p1}, LU6/p;->A0()Z

    move-result p1

    iput-boolean p1, p0, LU6/p$c;->t:Z

    .line 12
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LU6/p$c;->u:Ljava/util/Map;

    .line 13
    iput-object v2, p0, LU6/p$c;->v:Ljava/lang/Boolean;

    .line 14
    iput-boolean v0, p0, LU6/p$c;->w:Z

    .line 15
    iput-object p2, p0, LU6/p$c;->a:LI7/o0;

    .line 16
    iput-object p3, p0, LU6/p$c;->b:LR6/m;

    .line 17
    iput-object p4, p0, LU6/p$c;->c:LR6/E;

    .line 18
    iput-object p5, p0, LU6/p$c;->d:LR6/u;

    .line 19
    iput-object p6, p0, LU6/p$c;->f:LR6/b$a;

    .line 20
    iput-object p7, p0, LU6/p$c;->g:Ljava/util/List;

    .line 21
    iput-object p8, p0, LU6/p$c;->h:Ljava/util/List;

    .line 22
    iput-object p9, p0, LU6/p$c;->i:LR6/Y;

    .line 23
    iput-object p10, p0, LU6/p$c;->k:LI7/G;

    .line 24
    iput-object p11, p0, LU6/p$c;->l:Lq7/f;

    return-void
.end method

.method public static synthetic A(LU6/p$c;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, LU6/p$c;->u:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic u(I)V
    .locals 17

    .line 1
    packed-switch p0, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    :pswitch_0
    const-string v0, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :pswitch_1
    const-string v0, "@NotNull method %s.%s must not return null"

    .line 8
    .line 9
    :goto_0
    const/4 v1, 0x2

    .line 10
    packed-switch p0, :pswitch_data_1

    .line 11
    .line 12
    .line 13
    :pswitch_2
    const/4 v2, 0x3

    .line 14
    goto :goto_1

    .line 15
    :pswitch_3
    move v2, v1

    .line 16
    :goto_1
    new-array v2, v2, [Ljava/lang/Object;

    .line 17
    .line 18
    const-string v3, "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration"

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    packed-switch p0, :pswitch_data_2

    .line 22
    .line 23
    .line 24
    :pswitch_4
    const-string v5, "substitution"

    .line 25
    .line 26
    aput-object v5, v2, v4

    .line 27
    .line 28
    goto :goto_2

    .line 29
    :pswitch_5
    const-string v5, "userDataKey"

    .line 30
    .line 31
    aput-object v5, v2, v4

    .line 32
    .line 33
    goto :goto_2

    .line 34
    :pswitch_6
    const-string v5, "additionalAnnotations"

    .line 35
    .line 36
    aput-object v5, v2, v4

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :pswitch_7
    const-string v5, "contextReceiverParameters"

    .line 40
    .line 41
    aput-object v5, v2, v4

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :pswitch_8
    const-string v5, "type"

    .line 45
    .line 46
    aput-object v5, v2, v4

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :pswitch_9
    const-string v5, "parameters"

    .line 50
    .line 51
    aput-object v5, v2, v4

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :pswitch_a
    const-string v5, "name"

    .line 55
    .line 56
    aput-object v5, v2, v4

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :pswitch_b
    const-string v5, "visibility"

    .line 60
    .line 61
    aput-object v5, v2, v4

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :pswitch_c
    const-string v5, "modality"

    .line 65
    .line 66
    aput-object v5, v2, v4

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :pswitch_d
    aput-object v3, v2, v4

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :pswitch_e
    const-string v5, "owner"

    .line 73
    .line 74
    aput-object v5, v2, v4

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :pswitch_f
    const-string v5, "newReturnType"

    .line 78
    .line 79
    aput-object v5, v2, v4

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :pswitch_10
    const-string v5, "newContextReceiverParameters"

    .line 83
    .line 84
    aput-object v5, v2, v4

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :pswitch_11
    const-string v5, "newValueParameterDescriptors"

    .line 88
    .line 89
    aput-object v5, v2, v4

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :pswitch_12
    const-string v5, "kind"

    .line 93
    .line 94
    aput-object v5, v2, v4

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :pswitch_13
    const-string v5, "newVisibility"

    .line 98
    .line 99
    aput-object v5, v2, v4

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :pswitch_14
    const-string v5, "newModality"

    .line 103
    .line 104
    aput-object v5, v2, v4

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :pswitch_15
    const-string v5, "newOwner"

    .line 108
    .line 109
    aput-object v5, v2, v4

    .line 110
    .line 111
    :goto_2
    const-string v4, "setOwner"

    .line 112
    .line 113
    const-string v5, "setModality"

    .line 114
    .line 115
    const-string v6, "setVisibility"

    .line 116
    .line 117
    const-string v7, "setKind"

    .line 118
    .line 119
    const-string v8, "setName"

    .line 120
    .line 121
    const-string v9, "setValueParameters"

    .line 122
    .line 123
    const-string v10, "setTypeParameters"

    .line 124
    .line 125
    const-string v11, "setReturnType"

    .line 126
    .line 127
    const-string v12, "setContextReceiverParameters"

    .line 128
    .line 129
    const-string v13, "setAdditionalAnnotations"

    .line 130
    .line 131
    const-string v14, "setSubstitution"

    .line 132
    .line 133
    const-string v15, "putUserData"

    .line 134
    .line 135
    const/16 v16, 0x1

    .line 136
    .line 137
    packed-switch p0, :pswitch_data_3

    .line 138
    .line 139
    .line 140
    :pswitch_16
    aput-object v3, v2, v16

    .line 141
    .line 142
    goto/16 :goto_3

    .line 143
    .line 144
    :pswitch_17
    const-string v3, "setJustForTypeSubstitution"

    .line 145
    .line 146
    aput-object v3, v2, v16

    .line 147
    .line 148
    goto/16 :goto_3

    .line 149
    .line 150
    :pswitch_18
    const-string v3, "getSubstitution"

    .line 151
    .line 152
    aput-object v3, v2, v16

    .line 153
    .line 154
    goto :goto_3

    .line 155
    :pswitch_19
    aput-object v15, v2, v16

    .line 156
    .line 157
    goto :goto_3

    .line 158
    :pswitch_1a
    aput-object v14, v2, v16

    .line 159
    .line 160
    goto :goto_3

    .line 161
    :pswitch_1b
    aput-object v13, v2, v16

    .line 162
    .line 163
    goto :goto_3

    .line 164
    :pswitch_1c
    const-string v3, "setHiddenForResolutionEverywhereBesideSupercalls"

    .line 165
    .line 166
    aput-object v3, v2, v16

    .line 167
    .line 168
    goto :goto_3

    .line 169
    :pswitch_1d
    const-string v3, "setHiddenToOvercomeSignatureClash"

    .line 170
    .line 171
    aput-object v3, v2, v16

    .line 172
    .line 173
    goto :goto_3

    .line 174
    :pswitch_1e
    const-string v3, "setDropOriginalInContainingParts"

    .line 175
    .line 176
    aput-object v3, v2, v16

    .line 177
    .line 178
    goto :goto_3

    .line 179
    :pswitch_1f
    const-string v3, "setPreserveSourceElement"

    .line 180
    .line 181
    aput-object v3, v2, v16

    .line 182
    .line 183
    goto :goto_3

    .line 184
    :pswitch_20
    const-string v3, "setSignatureChange"

    .line 185
    .line 186
    aput-object v3, v2, v16

    .line 187
    .line 188
    goto :goto_3

    .line 189
    :pswitch_21
    const-string v3, "setOriginal"

    .line 190
    .line 191
    aput-object v3, v2, v16

    .line 192
    .line 193
    goto :goto_3

    .line 194
    :pswitch_22
    const-string v3, "setDispatchReceiverParameter"

    .line 195
    .line 196
    aput-object v3, v2, v16

    .line 197
    .line 198
    goto :goto_3

    .line 199
    :pswitch_23
    const-string v3, "setExtensionReceiverParameter"

    .line 200
    .line 201
    aput-object v3, v2, v16

    .line 202
    .line 203
    goto :goto_3

    .line 204
    :pswitch_24
    aput-object v12, v2, v16

    .line 205
    .line 206
    goto :goto_3

    .line 207
    :pswitch_25
    aput-object v11, v2, v16

    .line 208
    .line 209
    goto :goto_3

    .line 210
    :pswitch_26
    aput-object v10, v2, v16

    .line 211
    .line 212
    goto :goto_3

    .line 213
    :pswitch_27
    aput-object v9, v2, v16

    .line 214
    .line 215
    goto :goto_3

    .line 216
    :pswitch_28
    aput-object v8, v2, v16

    .line 217
    .line 218
    goto :goto_3

    .line 219
    :pswitch_29
    const-string v3, "setCopyOverrides"

    .line 220
    .line 221
    aput-object v3, v2, v16

    .line 222
    .line 223
    goto :goto_3

    .line 224
    :pswitch_2a
    aput-object v7, v2, v16

    .line 225
    .line 226
    goto :goto_3

    .line 227
    :pswitch_2b
    aput-object v6, v2, v16

    .line 228
    .line 229
    goto :goto_3

    .line 230
    :pswitch_2c
    aput-object v5, v2, v16

    .line 231
    .line 232
    goto :goto_3

    .line 233
    :pswitch_2d
    aput-object v4, v2, v16

    .line 234
    .line 235
    :goto_3
    packed-switch p0, :pswitch_data_4

    .line 236
    .line 237
    .line 238
    const-string v3, "<init>"

    .line 239
    .line 240
    aput-object v3, v2, v1

    .line 241
    .line 242
    goto :goto_4

    .line 243
    :pswitch_2e
    aput-object v15, v2, v1

    .line 244
    .line 245
    goto :goto_4

    .line 246
    :pswitch_2f
    aput-object v14, v2, v1

    .line 247
    .line 248
    goto :goto_4

    .line 249
    :pswitch_30
    aput-object v13, v2, v1

    .line 250
    .line 251
    goto :goto_4

    .line 252
    :pswitch_31
    aput-object v12, v2, v1

    .line 253
    .line 254
    goto :goto_4

    .line 255
    :pswitch_32
    aput-object v11, v2, v1

    .line 256
    .line 257
    goto :goto_4

    .line 258
    :pswitch_33
    aput-object v10, v2, v1

    .line 259
    .line 260
    goto :goto_4

    .line 261
    :pswitch_34
    aput-object v9, v2, v1

    .line 262
    .line 263
    goto :goto_4

    .line 264
    :pswitch_35
    aput-object v8, v2, v1

    .line 265
    .line 266
    goto :goto_4

    .line 267
    :pswitch_36
    aput-object v7, v2, v1

    .line 268
    .line 269
    goto :goto_4

    .line 270
    :pswitch_37
    aput-object v6, v2, v1

    .line 271
    .line 272
    goto :goto_4

    .line 273
    :pswitch_38
    aput-object v5, v2, v1

    .line 274
    .line 275
    goto :goto_4

    .line 276
    :pswitch_39
    aput-object v4, v2, v1

    .line 277
    .line 278
    :goto_4
    :pswitch_3a
    invoke-static {v0, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    packed-switch p0, :pswitch_data_5

    .line 283
    .line 284
    .line 285
    :pswitch_3b
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 286
    .line 287
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    goto :goto_5

    .line 291
    :pswitch_3c
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 292
    .line 293
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    :goto_5
    throw v1

    .line 297
    :pswitch_data_0
    .packed-switch 0x9
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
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
    :pswitch_data_1
    .packed-switch 0x9
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_3
        :pswitch_3
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x1
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_d
        :pswitch_b
        :pswitch_d
        :pswitch_12
        :pswitch_d
        :pswitch_d
        :pswitch_a
        :pswitch_d
        :pswitch_9
        :pswitch_d
        :pswitch_9
        :pswitch_d
        :pswitch_8
        :pswitch_d
        :pswitch_7
        :pswitch_d
        :pswitch_d
        :pswitch_d
        :pswitch_d
        :pswitch_d
        :pswitch_d
        :pswitch_d
        :pswitch_d
        :pswitch_d
        :pswitch_6
        :pswitch_d
        :pswitch_4
        :pswitch_d
        :pswitch_5
        :pswitch_d
        :pswitch_d
        :pswitch_d
    .end packed-switch

    :pswitch_data_3
    .packed-switch 0x9
        :pswitch_2d
        :pswitch_16
        :pswitch_2c
        :pswitch_16
        :pswitch_2b
        :pswitch_16
        :pswitch_2a
        :pswitch_29
        :pswitch_16
        :pswitch_28
        :pswitch_16
        :pswitch_27
        :pswitch_16
        :pswitch_26
        :pswitch_16
        :pswitch_25
        :pswitch_16
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_16
        :pswitch_1b
        :pswitch_16
        :pswitch_1a
        :pswitch_16
        :pswitch_19
        :pswitch_18
        :pswitch_17
    .end packed-switch

    :pswitch_data_4
    .packed-switch 0x8
        :pswitch_39
        :pswitch_3a
        :pswitch_38
        :pswitch_3a
        :pswitch_37
        :pswitch_3a
        :pswitch_36
        :pswitch_3a
        :pswitch_3a
        :pswitch_35
        :pswitch_3a
        :pswitch_34
        :pswitch_3a
        :pswitch_33
        :pswitch_3a
        :pswitch_32
        :pswitch_3a
        :pswitch_31
        :pswitch_3a
        :pswitch_3a
        :pswitch_3a
        :pswitch_3a
        :pswitch_3a
        :pswitch_3a
        :pswitch_3a
        :pswitch_3a
        :pswitch_3a
        :pswitch_30
        :pswitch_3a
        :pswitch_2f
        :pswitch_3a
        :pswitch_2e
        :pswitch_3a
        :pswitch_3a
        :pswitch_3a
    .end packed-switch

    :pswitch_data_5
    .packed-switch 0x9
        :pswitch_3c
        :pswitch_3b
        :pswitch_3c
        :pswitch_3b
        :pswitch_3c
        :pswitch_3b
        :pswitch_3c
        :pswitch_3c
        :pswitch_3b
        :pswitch_3c
        :pswitch_3b
        :pswitch_3c
        :pswitch_3b
        :pswitch_3c
        :pswitch_3b
        :pswitch_3c
        :pswitch_3b
        :pswitch_3c
        :pswitch_3c
        :pswitch_3c
        :pswitch_3c
        :pswitch_3c
        :pswitch_3c
        :pswitch_3c
        :pswitch_3c
        :pswitch_3c
        :pswitch_3b
        :pswitch_3c
        :pswitch_3b
        :pswitch_3c
        :pswitch_3b
        :pswitch_3c
        :pswitch_3c
        :pswitch_3c
    .end packed-switch
.end method

.method public static synthetic v(LU6/p$c;)LS6/g;
    .locals 0

    .line 1
    iget-object p0, p0, LU6/p$c;->s:LS6/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w(LU6/p$c;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LU6/p$c;->r:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x(LU6/p$c;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LU6/p$c;->q:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic y(LU6/p$c;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LU6/p$c;->t:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic z(LU6/p$c;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, LU6/p$c;->v:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public B(LS6/g;)LU6/p$c;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/16 v0, 0x23

    .line 4
    .line 5
    invoke-static {v0}, LU6/p$c;->u(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iput-object p1, p0, LU6/p$c;->s:LS6/g;

    .line 9
    .line 10
    return-object p0
.end method

.method public C(Z)LU6/p$c;
    .locals 0

    .line 1
    iput-boolean p1, p0, LU6/p$c;->m:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public D(LR6/Y;)LU6/p$c;
    .locals 0

    .line 1
    iput-object p1, p0, LU6/p$c;->j:LR6/Y;

    .line 2
    .line 3
    return-object p0
.end method

.method public E()LU6/p$c;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LU6/p$c;->p:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public F(LR6/Y;)LU6/p$c;
    .locals 0

    .line 1
    iput-object p1, p0, LU6/p$c;->i:LR6/Y;

    .line 2
    .line 3
    return-object p0
.end method

.method public G(Z)LU6/p$c;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, LU6/p$c;->v:Ljava/lang/Boolean;

    .line 6
    .line 7
    return-object p0
.end method

.method public H()LU6/p$c;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LU6/p$c;->t:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public I()LU6/p$c;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LU6/p$c;->q:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public J(Z)LU6/p$c;
    .locals 0

    .line 1
    iput-boolean p1, p0, LU6/p$c;->w:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public K(LR6/b$a;)LU6/p$c;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/16 v0, 0xe

    .line 4
    .line 5
    invoke-static {v0}, LU6/p$c;->u(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iput-object p1, p0, LU6/p$c;->f:LR6/b$a;

    .line 9
    .line 10
    return-object p0
.end method

.method public L(LR6/E;)LU6/p$c;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/16 v0, 0xa

    .line 4
    .line 5
    invoke-static {v0}, LU6/p$c;->u(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iput-object p1, p0, LU6/p$c;->c:LR6/E;

    .line 9
    .line 10
    return-object p0
.end method

.method public M(Lq7/f;)LU6/p$c;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/16 v0, 0x11

    .line 4
    .line 5
    invoke-static {v0}, LU6/p$c;->u(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iput-object p1, p0, LU6/p$c;->l:Lq7/f;

    .line 9
    .line 10
    return-object p0
.end method

.method public N(LR6/b;)LU6/p$c;
    .locals 0

    .line 1
    check-cast p1, LR6/y;

    .line 2
    .line 3
    iput-object p1, p0, LU6/p$c;->e:LR6/y;

    .line 4
    .line 5
    return-object p0
.end method

.method public O(LR6/m;)LU6/p$c;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/16 v0, 0x8

    .line 4
    .line 5
    invoke-static {v0}, LU6/p$c;->u(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iput-object p1, p0, LU6/p$c;->b:LR6/m;

    .line 9
    .line 10
    return-object p0
.end method

.method public P()LU6/p$c;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LU6/p$c;->o:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public Q(LI7/G;)LU6/p$c;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/16 v0, 0x17

    .line 4
    .line 5
    invoke-static {v0}, LU6/p$c;->u(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iput-object p1, p0, LU6/p$c;->k:LI7/G;

    .line 9
    .line 10
    return-object p0
.end method

.method public R()LU6/p$c;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LU6/p$c;->n:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public S(LI7/o0;)LU6/p$c;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/16 v0, 0x25

    .line 4
    .line 5
    invoke-static {v0}, LU6/p$c;->u(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iput-object p1, p0, LU6/p$c;->a:LI7/o0;

    .line 9
    .line 10
    return-object p0
.end method

.method public T(Ljava/util/List;)LU6/p$c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LR6/g0;",
            ">;)",
            "LU6/p$c;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/16 v0, 0x15

    .line 4
    .line 5
    invoke-static {v0}, LU6/p$c;->u(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iput-object p1, p0, LU6/p$c;->r:Ljava/util/List;

    .line 9
    .line 10
    return-object p0
.end method

.method public U(Ljava/util/List;)LU6/p$c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LR6/k0;",
            ">;)",
            "LU6/p$c;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/16 v0, 0x13

    .line 4
    .line 5
    invoke-static {v0}, LU6/p$c;->u(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iput-object p1, p0, LU6/p$c;->g:Ljava/util/List;

    .line 9
    .line 10
    return-object p0
.end method

.method public V(LR6/u;)LU6/p$c;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/16 v0, 0xc

    .line 4
    .line 5
    invoke-static {v0}, LU6/p$c;->u(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iput-object p1, p0, LU6/p$c;->d:LR6/u;

    .line 9
    .line 10
    return-object p0
.end method

.method public bridge synthetic a()LR6/y$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, LU6/p$c;->E()LU6/p$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public b(LR6/a$a;Ljava/lang/Object;)LR6/y$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "LR6/a$a<",
            "TV;>;TV;)",
            "LR6/y$a<",
            "LR6/y;",
            ">;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/16 v0, 0x27

    .line 4
    .line 5
    invoke-static {v0}, LU6/p$c;->u(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, LU6/p$c;->u:Ljava/util/Map;

    .line 9
    .line 10
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public build()LR6/y;
    .locals 1

    .line 1
    iget-object v0, p0, LU6/p$c;->x:LU6/p;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, LU6/p;->J0(LU6/p$c;)LR6/y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public bridge synthetic c(LR6/u;)LR6/y$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LU6/p$c;->V(LR6/u;)LU6/p$c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic d(Ljava/util/List;)LR6/y$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LU6/p$c;->U(Ljava/util/List;)LU6/p$c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic e(LR6/E;)LR6/y$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LU6/p$c;->L(LR6/E;)LU6/p$c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic f(LI7/o0;)LR6/y$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LU6/p$c;->S(LI7/o0;)LU6/p$c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic g(LR6/b;)LR6/y$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LU6/p$c;->N(LR6/b;)LU6/p$c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic h()LR6/y$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, LU6/p$c;->P()LU6/p$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic i(LI7/G;)LR6/y$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LU6/p$c;->Q(LI7/G;)LU6/p$c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic j(LS6/g;)LR6/y$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LU6/p$c;->B(LS6/g;)LU6/p$c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic k()LR6/y$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, LU6/p$c;->H()LU6/p$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic l(Z)LR6/y$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LU6/p$c;->C(Z)LU6/p$c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic m(LR6/m;)LR6/y$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LU6/p$c;->O(LR6/m;)LU6/p$c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic n(LR6/Y;)LR6/y$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LU6/p$c;->D(LR6/Y;)LU6/p$c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o(Ljava/util/List;)LR6/y$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LU6/p$c;->T(Ljava/util/List;)LU6/p$c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic p()LR6/y$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, LU6/p$c;->I()LU6/p$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic q(Lq7/f;)LR6/y$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LU6/p$c;->M(Lq7/f;)LU6/p$c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic r(LR6/b$a;)LR6/y$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LU6/p$c;->K(LR6/b$a;)LU6/p$c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic s(LR6/Y;)LR6/y$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LU6/p$c;->F(LR6/Y;)LU6/p$c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic t()LR6/y$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, LU6/p$c;->R()LU6/p$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
