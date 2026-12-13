.class public final Lo2/L;
.super Ljava/lang/Object;
.source "HttpsFilteringSettingsCatalog.kt"

# interfaces
.implements Lo2/G0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0015\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lo2/L;",
        "Lo2/G0;",
        "LJ/i;",
        "httpsFilteringManager",
        "LJ/n;",
        "magiskHelper",
        "<init>",
        "(LJ/i;LJ/n;)V",
        "",
        "Lo2/y0;",
        "a",
        "()Ljava/util/List;",
        "e",
        "LJ/i;",
        "i",
        "LJ/n;",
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
.field public final e:LJ/i;

.field public final i:LJ/n;


# direct methods
.method public constructor <init>(LJ/i;LJ/n;)V
    .locals 1

    .line 1
    const-string v0, "httpsFilteringManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "magiskHelper"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lo2/L;->e:LJ/i;

    .line 15
    .line 16
    iput-object p2, p0, Lo2/L;->i:LJ/n;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic c(Lo2/L;)LJ/i;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/L;->e:LJ/i;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 55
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
    iget-object v1, v0, Lo2/L;->e:LJ/i;

    .line 4
    .line 5
    invoke-interface {v1}, LJ/i;->B4()LJ/l;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, LI5/c;->a:LI5/c;

    .line 10
    .line 11
    invoke-virtual {v2}, LI5/c;->f()LI5/b;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-object v3, v0, Lo2/L;->i:LJ/n;

    .line 16
    .line 17
    invoke-interface {v3}, LJ/n;->b()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-static {v1, v2, v3}, Lo2/M;->a(LJ/l;LI5/b;I)Lo2/p;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    new-instance v3, Lo2/A0$d;

    .line 26
    .line 27
    sget-object v2, Lo2/K0;->HttpsFilteringEnabled:Lo2/K0;

    .line 28
    .line 29
    invoke-direct {v3, v2}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 30
    .line 31
    .line 32
    sget-object v15, Lo2/u0;->a:Lo2/u0;

    .line 33
    .line 34
    invoke-virtual {v15}, Lo2/u0;->i()Lo2/v0;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    new-instance v5, Lo2/F0$g;

    .line 39
    .line 40
    sget v2, Le/l;->xl:I

    .line 41
    .line 42
    const/4 v14, 0x0

    .line 43
    const/4 v13, 0x2

    .line 44
    invoke-direct {v5, v2, v14, v13, v14}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 45
    .line 46
    .line 47
    sget v2, Le/e;->H1:I

    .line 48
    .line 49
    sget v6, Le/e;->I1:I

    .line 50
    .line 51
    new-instance v11, Lo2/p0;

    .line 52
    .line 53
    new-instance v7, Lo2/A0$d;

    .line 54
    .line 55
    sget-object v8, Lo2/K0;->NetworkHttpsFiltering:Lo2/K0;

    .line 56
    .line 57
    invoke-direct {v7, v8}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 58
    .line 59
    .line 60
    invoke-static {v7}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 61
    .line 62
    .line 63
    move-result-object v22

    .line 64
    sget-object v7, Lz1/p;->HttpsFilteringEnabled:Lz1/p;

    .line 65
    .line 66
    invoke-static {v7}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 67
    .line 68
    .line 69
    move-result-object v23

    .line 70
    const/16 v25, 0x9f

    .line 71
    .line 72
    const/16 v26, 0x0

    .line 73
    .line 74
    const/16 v17, 0x0

    .line 75
    .line 76
    const/16 v18, 0x0

    .line 77
    .line 78
    const/16 v19, 0x0

    .line 79
    .line 80
    const/16 v20, 0x0

    .line 81
    .line 82
    const/16 v21, 0x0

    .line 83
    .line 84
    const/16 v24, 0x0

    .line 85
    .line 86
    move-object/from16 v16, v11

    .line 87
    .line 88
    invoke-direct/range {v16 .. v26}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 89
    .line 90
    .line 91
    new-instance v10, Lo2/t0$g;

    .line 92
    .line 93
    new-instance v7, Lo2/t0$f;

    .line 94
    .line 95
    new-instance v8, Lo2/L$a;

    .line 96
    .line 97
    invoke-direct {v8, v0}, Lo2/L$a;-><init>(Lo2/L;)V

    .line 98
    .line 99
    .line 100
    new-instance v9, Lo2/L$b;

    .line 101
    .line 102
    invoke-direct {v9, v0}, Lo2/L$b;-><init>(Lo2/L;)V

    .line 103
    .line 104
    .line 105
    invoke-direct {v7, v8, v9}, Lo2/t0$f;-><init>(Lt7/a;Lkotlin/jvm/functions/Function2;)V

    .line 106
    .line 107
    .line 108
    invoke-direct {v10, v7}, Lo2/t0$g;-><init>(Lo2/t0$f;)V

    .line 109
    .line 110
    .line 111
    new-instance v12, Lo2/y0;

    .line 112
    .line 113
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 114
    .line 115
    .line 116
    move-result-object v8

    .line 117
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 118
    .line 119
    .line 120
    move-result-object v9

    .line 121
    const/16 v16, 0x18

    .line 122
    .line 123
    const/4 v6, 0x0

    .line 124
    const/4 v7, 0x0

    .line 125
    const/16 v18, 0x0

    .line 126
    .line 127
    move-object v2, v12

    .line 128
    move-object/from16 v27, v12

    .line 129
    .line 130
    move/from16 v12, v18

    .line 131
    .line 132
    move/from16 v13, v16

    .line 133
    .line 134
    move-object v0, v14

    .line 135
    move-object/from16 v14, v17

    .line 136
    .line 137
    invoke-direct/range {v2 .. v14}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 138
    .line 139
    .line 140
    new-instance v2, Lo2/y0;

    .line 141
    .line 142
    new-instance v3, Lo2/A0$d;

    .line 143
    .line 144
    sget-object v4, Lo2/K0;->HttpsSecurityCertificate:Lo2/K0;

    .line 145
    .line 146
    invoke-direct {v3, v4}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v15}, Lo2/u0;->i()Lo2/v0;

    .line 150
    .line 151
    .line 152
    move-result-object v31

    .line 153
    new-instance v4, Lo2/F0$g;

    .line 154
    .line 155
    sget v5, Le/l;->Al:I

    .line 156
    .line 157
    const/4 v6, 0x2

    .line 158
    invoke-direct {v4, v5, v0, v6, v0}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 159
    .line 160
    .line 161
    new-instance v5, Lo2/t0$d;

    .line 162
    .line 163
    new-instance v7, Lo2/B0;

    .line 164
    .line 165
    sget v8, Le/f;->R4:I

    .line 166
    .line 167
    invoke-direct {v7, v8, v0, v6, v0}, Lo2/B0;-><init>(ILkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V

    .line 168
    .line 169
    .line 170
    invoke-direct {v5, v7}, Lo2/t0$d;-><init>(Lo2/B0;)V

    .line 171
    .line 172
    .line 173
    new-instance v38, Lo2/p0;

    .line 174
    .line 175
    new-instance v7, Lo2/L$c;

    .line 176
    .line 177
    invoke-direct {v7, v1}, Lo2/L$c;-><init>(Lo2/p;)V

    .line 178
    .line 179
    .line 180
    new-instance v8, Lo2/L$d;

    .line 181
    .line 182
    invoke-direct {v8, v1}, Lo2/L$d;-><init>(Lo2/p;)V

    .line 183
    .line 184
    .line 185
    const/16 v25, 0xfc

    .line 186
    .line 187
    const/16 v22, 0x0

    .line 188
    .line 189
    const/16 v23, 0x0

    .line 190
    .line 191
    move-object/from16 v16, v38

    .line 192
    .line 193
    move-object/from16 v17, v7

    .line 194
    .line 195
    move-object/from16 v18, v8

    .line 196
    .line 197
    invoke-direct/range {v16 .. v26}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 198
    .line 199
    .line 200
    const/16 v40, 0x278

    .line 201
    .line 202
    const/16 v41, 0x0

    .line 203
    .line 204
    const/16 v33, 0x0

    .line 205
    .line 206
    const/16 v34, 0x0

    .line 207
    .line 208
    const/16 v35, 0x0

    .line 209
    .line 210
    const/16 v36, 0x0

    .line 211
    .line 212
    const/16 v39, 0x0

    .line 213
    .line 214
    move-object/from16 v29, v2

    .line 215
    .line 216
    move-object/from16 v30, v3

    .line 217
    .line 218
    move-object/from16 v32, v4

    .line 219
    .line 220
    move-object/from16 v37, v5

    .line 221
    .line 222
    invoke-direct/range {v29 .. v41}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 223
    .line 224
    .line 225
    new-instance v1, Lo2/y0;

    .line 226
    .line 227
    new-instance v3, Lo2/A0$d;

    .line 228
    .line 229
    sget-object v4, Lo2/K0;->HttpsFilteredApps:Lo2/K0;

    .line 230
    .line 231
    invoke-direct {v3, v4}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v15}, Lo2/u0;->i()Lo2/v0;

    .line 235
    .line 236
    .line 237
    move-result-object v44

    .line 238
    new-instance v4, Lo2/F0$g;

    .line 239
    .line 240
    sget v5, Le/l;->yl:I

    .line 241
    .line 242
    invoke-direct {v4, v5, v0, v6, v0}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 243
    .line 244
    .line 245
    new-instance v5, Lo2/F0$g;

    .line 246
    .line 247
    sget v7, Le/l;->vl:I

    .line 248
    .line 249
    invoke-direct {v5, v7, v0, v6, v0}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 250
    .line 251
    .line 252
    new-instance v7, Lo2/t0$d;

    .line 253
    .line 254
    new-instance v8, Lo2/B0;

    .line 255
    .line 256
    sget v9, Le/f;->T4:I

    .line 257
    .line 258
    invoke-direct {v8, v9, v0, v6, v0}, Lo2/B0;-><init>(ILkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V

    .line 259
    .line 260
    .line 261
    invoke-direct {v7, v8}, Lo2/t0$d;-><init>(Lo2/B0;)V

    .line 262
    .line 263
    .line 264
    const/16 v53, 0x370

    .line 265
    .line 266
    const/16 v54, 0x0

    .line 267
    .line 268
    const/16 v47, 0x0

    .line 269
    .line 270
    const/16 v48, 0x0

    .line 271
    .line 272
    const/16 v49, 0x0

    .line 273
    .line 274
    const/16 v51, 0x0

    .line 275
    .line 276
    const/16 v52, 0x0

    .line 277
    .line 278
    move-object/from16 v42, v1

    .line 279
    .line 280
    move-object/from16 v43, v3

    .line 281
    .line 282
    move-object/from16 v45, v4

    .line 283
    .line 284
    move-object/from16 v46, v5

    .line 285
    .line 286
    move-object/from16 v50, v7

    .line 287
    .line 288
    invoke-direct/range {v42 .. v54}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 289
    .line 290
    .line 291
    new-instance v3, Lo2/y0;

    .line 292
    .line 293
    new-instance v4, Lo2/A0$d;

    .line 294
    .line 295
    sget-object v5, Lo2/K0;->HttpsFilteredWebsites:Lo2/K0;

    .line 296
    .line 297
    invoke-direct {v4, v5}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v15}, Lo2/u0;->i()Lo2/v0;

    .line 301
    .line 302
    .line 303
    move-result-object v30

    .line 304
    new-instance v5, Lo2/F0$g;

    .line 305
    .line 306
    sget v7, Le/l;->zl:I

    .line 307
    .line 308
    invoke-direct {v5, v7, v0, v6, v0}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 309
    .line 310
    .line 311
    new-instance v7, Lo2/F0$g;

    .line 312
    .line 313
    sget v8, Le/l;->wl:I

    .line 314
    .line 315
    invoke-direct {v7, v8, v0, v6, v0}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 316
    .line 317
    .line 318
    new-instance v8, Lo2/t0$d;

    .line 319
    .line 320
    new-instance v9, Lo2/B0;

    .line 321
    .line 322
    sget v10, Le/f;->U4:I

    .line 323
    .line 324
    invoke-direct {v9, v10, v0, v6, v0}, Lo2/B0;-><init>(ILkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V

    .line 325
    .line 326
    .line 327
    invoke-direct {v8, v9}, Lo2/t0$d;-><init>(Lo2/B0;)V

    .line 328
    .line 329
    .line 330
    const/16 v39, 0x370

    .line 331
    .line 332
    const/16 v40, 0x0

    .line 333
    .line 334
    const/16 v37, 0x0

    .line 335
    .line 336
    const/16 v38, 0x0

    .line 337
    .line 338
    move-object/from16 v28, v3

    .line 339
    .line 340
    move-object/from16 v29, v4

    .line 341
    .line 342
    move-object/from16 v31, v5

    .line 343
    .line 344
    move-object/from16 v32, v7

    .line 345
    .line 346
    move-object/from16 v36, v8

    .line 347
    .line 348
    invoke-direct/range {v28 .. v40}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 349
    .line 350
    .line 351
    move-object/from16 v0, v27

    .line 352
    .line 353
    filled-new-array {v0, v2, v1, v3}, [Lo2/y0;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    invoke-static {v0}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 358
    .line 359
    .line 360
    move-result-object v0

    .line 361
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
