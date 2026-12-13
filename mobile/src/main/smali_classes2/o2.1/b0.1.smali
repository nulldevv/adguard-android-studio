.class public final Lo2/b0;
.super Ljava/lang/Object;
.source "NetworkSettingsCatalog.kt"

# interfaces
.implements Lo2/G0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo2/b0$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000cH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001b"
    }
    d2 = {
        "Lo2/b0;",
        "Lo2/G0;",
        "LI0/d;",
        "outboundProxyManager",
        "Ln0/b;",
        "integrationManager",
        "LJ/i;",
        "httpsFilteringManager",
        "LY0/c;",
        "protectionSettingsManager",
        "<init>",
        "(LI0/d;Ln0/b;LJ/i;LY0/c;)V",
        "",
        "Lo2/y0;",
        "a",
        "()Ljava/util/List;",
        "Lo2/F0;",
        "g",
        "()Lo2/F0;",
        "e",
        "LI0/d;",
        "i",
        "Ln0/b;",
        "j",
        "LJ/i;",
        "k",
        "LY0/c;",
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
.field public final e:LI0/d;

.field public final i:Ln0/b;

.field public final j:LJ/i;

.field public final k:LY0/c;


# direct methods
.method public constructor <init>(LI0/d;Ln0/b;LJ/i;LY0/c;)V
    .locals 1

    .line 1
    const-string v0, "outboundProxyManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "integrationManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "httpsFilteringManager"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "protectionSettingsManager"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lo2/b0;->e:LI0/d;

    .line 25
    .line 26
    iput-object p2, p0, Lo2/b0;->i:Ln0/b;

    .line 27
    .line 28
    iput-object p3, p0, Lo2/b0;->j:LJ/i;

    .line 29
    .line 30
    iput-object p4, p0, Lo2/b0;->k:LY0/c;

    .line 31
    .line 32
    return-void
.end method

.method public static final synthetic c(Lo2/b0;)LJ/i;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/b0;->j:LJ/i;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(Lo2/b0;)Ln0/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/b0;->i:Ln0/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(Lo2/b0;)LI0/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/b0;->e:LI0/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(Lo2/b0;)Lo2/F0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lo2/b0;->g()Lo2/F0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 54
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lo2/y0;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v2, Lo2/A0$d;

    .line 4
    .line 5
    sget-object v1, Lo2/K0;->NetworkHttpsFiltering:Lo2/K0;

    .line 6
    .line 7
    invoke-direct {v2, v1}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 8
    .line 9
    .line 10
    sget-object v14, Lo2/u0;->a:Lo2/u0;

    .line 11
    .line 12
    invoke-virtual {v14}, Lo2/u0;->q()Lo2/v0;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    new-instance v4, Lo2/F0$g;

    .line 17
    .line 18
    sget v1, Le/l;->Aq:I

    .line 19
    .line 20
    const/4 v15, 0x0

    .line 21
    const/4 v13, 0x2

    .line 22
    invoke-direct {v4, v1, v15, v13, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 23
    .line 24
    .line 25
    new-instance v5, Lo2/F0$g;

    .line 26
    .line 27
    sget v1, Le/l;->uq:I

    .line 28
    .line 29
    invoke-direct {v5, v1, v15, v13, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 30
    .line 31
    .line 32
    sget v1, Le/e;->H1:I

    .line 33
    .line 34
    sget v6, Le/e;->I1:I

    .line 35
    .line 36
    new-instance v10, Lo2/p0;

    .line 37
    .line 38
    new-instance v7, Lo2/A0$d;

    .line 39
    .line 40
    sget-object v8, Lo2/K0;->HttpsFilteringEnabled:Lo2/K0;

    .line 41
    .line 42
    invoke-direct {v7, v8}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v7}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 46
    .line 47
    .line 48
    move-result-object v22

    .line 49
    sget-object v7, Lz1/p;->HttpsFilteringEnabled:Lz1/p;

    .line 50
    .line 51
    invoke-static {v7}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 52
    .line 53
    .line 54
    move-result-object v23

    .line 55
    const/16 v25, 0x9f

    .line 56
    .line 57
    const/16 v26, 0x0

    .line 58
    .line 59
    const/16 v17, 0x0

    .line 60
    .line 61
    const/16 v18, 0x0

    .line 62
    .line 63
    const/16 v19, 0x0

    .line 64
    .line 65
    const/16 v20, 0x0

    .line 66
    .line 67
    const/16 v21, 0x0

    .line 68
    .line 69
    const/16 v24, 0x0

    .line 70
    .line 71
    move-object/from16 v16, v10

    .line 72
    .line 73
    invoke-direct/range {v16 .. v26}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 74
    .line 75
    .line 76
    new-instance v9, Lo2/t0$e;

    .line 77
    .line 78
    sget-object v16, Lo2/C0;->a:Lo2/C0;

    .line 79
    .line 80
    invoke-virtual/range {v16 .. v16}, Lo2/C0;->i()Lo2/B0;

    .line 81
    .line 82
    .line 83
    move-result-object v7

    .line 84
    new-instance v8, Lo2/t0$f;

    .line 85
    .line 86
    new-instance v11, Lo2/b0$b;

    .line 87
    .line 88
    invoke-direct {v11, v0}, Lo2/b0$b;-><init>(Lo2/b0;)V

    .line 89
    .line 90
    .line 91
    new-instance v12, Lo2/b0$c;

    .line 92
    .line 93
    invoke-direct {v12, v0}, Lo2/b0$c;-><init>(Lo2/b0;)V

    .line 94
    .line 95
    .line 96
    invoke-direct {v8, v11, v12}, Lo2/t0$f;-><init>(Lt7/a;Lkotlin/jvm/functions/Function2;)V

    .line 97
    .line 98
    .line 99
    invoke-direct {v9, v7, v8}, Lo2/t0$e;-><init>(Lo2/B0;Lo2/t0$f;)V

    .line 100
    .line 101
    .line 102
    new-instance v12, Lo2/y0;

    .line 103
    .line 104
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object v7

    .line 108
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 109
    .line 110
    .line 111
    move-result-object v8

    .line 112
    const/16 v17, 0x210

    .line 113
    .line 114
    const/4 v6, 0x0

    .line 115
    const/4 v11, 0x0

    .line 116
    move-object v1, v12

    .line 117
    move-object/from16 v27, v12

    .line 118
    .line 119
    move/from16 v12, v17

    .line 120
    .line 121
    move v0, v13

    .line 122
    move-object/from16 v13, v18

    .line 123
    .line 124
    invoke-direct/range {v1 .. v13}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 125
    .line 126
    .line 127
    new-instance v1, Lo2/A0$d;

    .line 128
    .line 129
    sget-object v2, Lo2/K0;->NetworkProxy:Lo2/K0;

    .line 130
    .line 131
    invoke-direct {v1, v2}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v14}, Lo2/u0;->q()Lo2/v0;

    .line 135
    .line 136
    .line 137
    move-result-object v30

    .line 138
    new-instance v2, Lo2/F0$g;

    .line 139
    .line 140
    sget v3, Le/l;->Bq:I

    .line 141
    .line 142
    invoke-direct {v2, v3, v15, v0, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 143
    .line 144
    .line 145
    new-instance v3, Lo2/F0$g;

    .line 146
    .line 147
    sget v4, Le/l;->vq:I

    .line 148
    .line 149
    invoke-direct {v3, v4, v15, v0, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 150
    .line 151
    .line 152
    sget v4, Le/e;->l2:I

    .line 153
    .line 154
    sget v5, Le/e;->m2:I

    .line 155
    .line 156
    const-class v6, Ln0/b$a;

    .line 157
    .line 158
    invoke-static {v6}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 159
    .line 160
    .line 161
    move-result-object v6

    .line 162
    invoke-static {v6}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 163
    .line 164
    .line 165
    move-result-object v39

    .line 166
    new-instance v6, Lo2/A0$d;

    .line 167
    .line 168
    sget-object v7, Lo2/K0;->ProxyEnabled:Lo2/K0;

    .line 169
    .line 170
    invoke-direct {v6, v7}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 171
    .line 172
    .line 173
    invoke-static {v6}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 174
    .line 175
    .line 176
    move-result-object v37

    .line 177
    sget-object v6, Lz1/p;->OutboundProxyEnabled:Lz1/p;

    .line 178
    .line 179
    sget-object v7, Lz1/p;->IntegrationEnabled:Lz1/p;

    .line 180
    .line 181
    filled-new-array {v6, v7}, [Lz1/p;

    .line 182
    .line 183
    .line 184
    move-result-object v6

    .line 185
    invoke-static {v6}, Lf7/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 186
    .line 187
    .line 188
    move-result-object v38

    .line 189
    new-instance v6, Lo2/p0;

    .line 190
    .line 191
    new-instance v7, Lo2/b0$d;

    .line 192
    .line 193
    move-object/from16 v8, p0

    .line 194
    .line 195
    invoke-direct {v7, v8}, Lo2/b0$d;-><init>(Lo2/b0;)V

    .line 196
    .line 197
    .line 198
    const/16 v40, 0x1b

    .line 199
    .line 200
    const/16 v41, 0x0

    .line 201
    .line 202
    const/16 v32, 0x0

    .line 203
    .line 204
    const/16 v33, 0x0

    .line 205
    .line 206
    const/16 v35, 0x0

    .line 207
    .line 208
    const/16 v36, 0x0

    .line 209
    .line 210
    move-object/from16 v31, v6

    .line 211
    .line 212
    move-object/from16 v34, v7

    .line 213
    .line 214
    invoke-direct/range {v31 .. v41}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual/range {v16 .. v16}, Lo2/C0;->m()Lo2/B0;

    .line 218
    .line 219
    .line 220
    move-result-object v7

    .line 221
    new-instance v9, Lo2/b0$e;

    .line 222
    .line 223
    invoke-direct {v9, v8}, Lo2/b0$e;-><init>(Lo2/b0;)V

    .line 224
    .line 225
    .line 226
    new-instance v10, Lo2/b0$f;

    .line 227
    .line 228
    invoke-direct {v10, v8}, Lo2/b0$f;-><init>(Lo2/b0;)V

    .line 229
    .line 230
    .line 231
    invoke-static {v7, v9, v10}, Lo2/M0;->a(Lo2/B0;Lt7/a;Lkotlin/jvm/functions/Function1;)Lo2/t0$e;

    .line 232
    .line 233
    .line 234
    move-result-object v36

    .line 235
    new-instance v7, Lo2/y0;

    .line 236
    .line 237
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 238
    .line 239
    .line 240
    move-result-object v34

    .line 241
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 242
    .line 243
    .line 244
    move-result-object v35

    .line 245
    const/16 v39, 0x210

    .line 246
    .line 247
    const/16 v40, 0x0

    .line 248
    .line 249
    const/16 v38, 0x0

    .line 250
    .line 251
    move-object/from16 v28, v7

    .line 252
    .line 253
    move-object/from16 v29, v1

    .line 254
    .line 255
    move-object/from16 v31, v2

    .line 256
    .line 257
    move-object/from16 v32, v3

    .line 258
    .line 259
    move-object/from16 v37, v6

    .line 260
    .line 261
    invoke-direct/range {v28 .. v40}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 262
    .line 263
    .line 264
    new-instance v1, Lo2/A0$d;

    .line 265
    .line 266
    sget-object v2, Lo2/K0;->NetworkRoutingMode:Lo2/K0;

    .line 267
    .line 268
    invoke-direct {v1, v2}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v14}, Lo2/u0;->q()Lo2/v0;

    .line 272
    .line 273
    .line 274
    move-result-object v43

    .line 275
    new-instance v2, Lo2/F0$g;

    .line 276
    .line 277
    sget v3, Le/l;->Cq:I

    .line 278
    .line 279
    invoke-direct {v2, v3, v15, v0, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 280
    .line 281
    .line 282
    sget v3, Le/e;->z2:I

    .line 283
    .line 284
    new-instance v50, Lo2/p0;

    .line 285
    .line 286
    new-instance v4, Lo2/b0$g;

    .line 287
    .line 288
    invoke-direct {v4, v8}, Lo2/b0$g;-><init>(Lo2/b0;)V

    .line 289
    .line 290
    .line 291
    sget-object v5, Lz1/p;->RoutingMode:Lz1/p;

    .line 292
    .line 293
    sget-object v6, Lz1/p;->ProxyPort:Lz1/p;

    .line 294
    .line 295
    filled-new-array {v5, v6}, [Lz1/p;

    .line 296
    .line 297
    .line 298
    move-result-object v5

    .line 299
    invoke-static {v5}, Lf7/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 300
    .line 301
    .line 302
    move-result-object v23

    .line 303
    const/16 v25, 0xbe

    .line 304
    .line 305
    const/16 v22, 0x0

    .line 306
    .line 307
    move-object/from16 v16, v50

    .line 308
    .line 309
    move-object/from16 v17, v4

    .line 310
    .line 311
    invoke-direct/range {v16 .. v26}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 312
    .line 313
    .line 314
    new-instance v4, Lo2/t0$d;

    .line 315
    .line 316
    new-instance v5, Lo2/B0;

    .line 317
    .line 318
    sget v6, Le/f;->o5:I

    .line 319
    .line 320
    invoke-direct {v5, v6, v15, v0, v15}, Lo2/B0;-><init>(ILkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V

    .line 321
    .line 322
    .line 323
    invoke-direct {v4, v5}, Lo2/t0$d;-><init>(Lo2/B0;)V

    .line 324
    .line 325
    .line 326
    new-instance v0, Lo2/y0;

    .line 327
    .line 328
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 329
    .line 330
    .line 331
    move-result-object v47

    .line 332
    const/16 v52, 0x258

    .line 333
    .line 334
    const/16 v53, 0x0

    .line 335
    .line 336
    const/16 v45, 0x0

    .line 337
    .line 338
    const/16 v46, 0x0

    .line 339
    .line 340
    const/16 v48, 0x0

    .line 341
    .line 342
    const/16 v51, 0x0

    .line 343
    .line 344
    move-object/from16 v41, v0

    .line 345
    .line 346
    move-object/from16 v42, v1

    .line 347
    .line 348
    move-object/from16 v44, v2

    .line 349
    .line 350
    move-object/from16 v49, v4

    .line 351
    .line 352
    invoke-direct/range {v41 .. v53}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 353
    .line 354
    .line 355
    move-object/from16 v1, v27

    .line 356
    .line 357
    filled-new-array {v1, v7, v0}, [Lo2/y0;

    .line 358
    .line 359
    .line 360
    move-result-object v0

    .line 361
    invoke-static {v0}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    return-object v0
.end method

.method public b(Lo2/l;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo2/l;",
            ")",
            "Ljava/util/List<",
            "Lo2/k;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lo2/G0$a;->a(Lo2/G0;Lo2/l;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final g()Lo2/F0;
    .locals 4

    .line 1
    iget-object v0, p0, Lo2/b0;->k:LY0/c;

    .line 2
    .line 3
    invoke-interface {v0}, LY0/c;->w3()Lcom/adguard/android/storage/RoutingMode;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lo2/b0$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    aget v0, v1, v0

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const/4 v2, 0x2

    .line 17
    const/4 v3, 0x0

    .line 18
    if-eq v0, v1, :cond_2

    .line 19
    .line 20
    if-eq v0, v2, :cond_1

    .line 21
    .line 22
    const/4 v1, 0x3

    .line 23
    if-ne v0, v1, :cond_0

    .line 24
    .line 25
    new-instance v0, Lo2/F0$g;

    .line 26
    .line 27
    sget v1, Le/l;->yq:I

    .line 28
    .line 29
    invoke-direct {v0, v1, v3, v2, v3}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    new-instance v0, Le7/l;

    .line 34
    .line 35
    invoke-direct {v0}, Le7/l;-><init>()V

    .line 36
    .line 37
    .line 38
    throw v0

    .line 39
    :cond_1
    new-instance v0, Lo2/F0$g;

    .line 40
    .line 41
    sget v1, Le/l;->xq:I

    .line 42
    .line 43
    iget-object v2, p0, Lo2/b0;->k:LY0/c;

    .line 44
    .line 45
    invoke-interface {v2}, LY0/c;->y0()I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-static {v2}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-direct {v0, v1, v2}, Lo2/F0$g;-><init>(ILjava/util/List;)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    new-instance v0, Lo2/F0$g;

    .line 62
    .line 63
    sget v1, Le/l;->wq:I

    .line 64
    .line 65
    invoke-direct {v0, v1, v3, v2, v3}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 66
    .line 67
    .line 68
    :goto_0
    return-object v0
.end method
