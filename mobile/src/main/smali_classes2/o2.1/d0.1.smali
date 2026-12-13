.class public final Lo2/d0;
.super Ljava/lang/Object;
.source "PreferencesCatalog.kt"

# interfaces
.implements Lo2/G0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\r\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0015\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001c"
    }
    d2 = {
        "Lo2/d0;",
        "Lo2/G0;",
        "Lj1/c;",
        "uiSettingsManager",
        "LJ3/t;",
        "eventsManager",
        "Lh/a;",
        "applicationExitManager",
        "LD1/h;",
        "links",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Lj1/c;LJ3/t;Lh/a;LD1/h;Lm3/N;)V",
        "",
        "Lo2/y0;",
        "a",
        "()Ljava/util/List;",
        "e",
        "Lj1/c;",
        "i",
        "LJ3/t;",
        "j",
        "Lh/a;",
        "k",
        "LD1/h;",
        "l",
        "Lm3/N;",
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
.field public final e:Lj1/c;

.field public final i:LJ3/t;

.field public final j:Lh/a;

.field public final k:LD1/h;

.field public final l:Lm3/N;


# direct methods
.method public constructor <init>(Lj1/c;LJ3/t;Lh/a;LD1/h;Lm3/N;)V
    .locals 1

    .line 1
    const-string v0, "uiSettingsManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "eventsManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "applicationExitManager"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "links"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "threading"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lo2/d0;->e:Lj1/c;

    .line 30
    .line 31
    iput-object p2, p0, Lo2/d0;->i:LJ3/t;

    .line 32
    .line 33
    iput-object p3, p0, Lo2/d0;->j:Lh/a;

    .line 34
    .line 35
    iput-object p4, p0, Lo2/d0;->k:LD1/h;

    .line 36
    .line 37
    iput-object p5, p0, Lo2/d0;->l:Lm3/N;

    .line 38
    .line 39
    return-void
.end method

.method public static final synthetic c(Lo2/d0;)Lh/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/d0;->j:Lh/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(Lo2/d0;)LJ3/t;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/d0;->i:LJ3/t;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(Lo2/d0;)Lm3/N;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/d0;->l:Lm3/N;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(Lo2/d0;)Lj1/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/d0;->e:Lj1/c;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 47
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
    iget-object v1, v0, Lo2/d0;->k:LD1/h;

    .line 4
    .line 5
    sget-object v2, Lz/e;->SettingsScreen:Lz/e;

    .line 6
    .line 7
    invoke-virtual {v2}, Lz/e;->getTitle()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-interface {v1, v2}, LD1/h;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v15, Lo2/y0;

    .line 16
    .line 17
    new-instance v3, Lo2/A0$d;

    .line 18
    .line 19
    sget-object v2, Lo2/K0;->RootGeneralSettings:Lo2/K0;

    .line 20
    .line 21
    invoke-direct {v3, v2}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 22
    .line 23
    .line 24
    sget-object v16, Lo2/u0;->a:Lo2/u0;

    .line 25
    .line 26
    invoke-virtual/range {v16 .. v16}, Lo2/u0;->s()Lo2/v0;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    new-instance v5, Lo2/F0$g;

    .line 31
    .line 32
    sget v2, Le/l;->As:I

    .line 33
    .line 34
    const/4 v14, 0x0

    .line 35
    const/4 v13, 0x2

    .line 36
    invoke-direct {v5, v2, v14, v13, v14}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 37
    .line 38
    .line 39
    new-instance v6, Lo2/F0$g;

    .line 40
    .line 41
    sget v2, Le/l;->Wr:I

    .line 42
    .line 43
    invoke-direct {v6, v2, v14, v13, v14}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 44
    .line 45
    .line 46
    sget v2, Le/e;->Q1:I

    .line 47
    .line 48
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object v8

    .line 52
    new-instance v10, Lo2/t0$d;

    .line 53
    .line 54
    sget-object v17, Lo2/C0;->a:Lo2/C0;

    .line 55
    .line 56
    invoke-virtual/range {v17 .. v17}, Lo2/C0;->g()Lo2/B0;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-direct {v10, v2}, Lo2/t0$d;-><init>(Lo2/B0;)V

    .line 61
    .line 62
    .line 63
    const/16 v18, 0x350

    .line 64
    .line 65
    const/16 v19, 0x0

    .line 66
    .line 67
    const/4 v7, 0x0

    .line 68
    const/4 v9, 0x0

    .line 69
    const/4 v11, 0x0

    .line 70
    const/4 v12, 0x0

    .line 71
    move-object v2, v15

    .line 72
    move/from16 v13, v18

    .line 73
    .line 74
    move-object/from16 v18, v15

    .line 75
    .line 76
    move-object v15, v14

    .line 77
    move-object/from16 v14, v19

    .line 78
    .line 79
    invoke-direct/range {v2 .. v14}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 80
    .line 81
    .line 82
    new-instance v3, Lo2/y0;

    .line 83
    .line 84
    new-instance v2, Lo2/A0$d;

    .line 85
    .line 86
    sget-object v4, Lo2/K0;->RootFilteringSettings:Lo2/K0;

    .line 87
    .line 88
    invoke-direct {v2, v4}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual/range {v16 .. v16}, Lo2/u0;->s()Lo2/v0;

    .line 92
    .line 93
    .line 94
    move-result-object v23

    .line 95
    new-instance v4, Lo2/F0$g;

    .line 96
    .line 97
    sget v5, Le/l;->zs:I

    .line 98
    .line 99
    const/4 v6, 0x2

    .line 100
    invoke-direct {v4, v5, v15, v6, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 101
    .line 102
    .line 103
    new-instance v5, Lo2/F0$g;

    .line 104
    .line 105
    sget v7, Le/l;->Vr:I

    .line 106
    .line 107
    invoke-direct {v5, v7, v15, v6, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 108
    .line 109
    .line 110
    sget v7, Le/e;->k1:I

    .line 111
    .line 112
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 113
    .line 114
    .line 115
    move-result-object v27

    .line 116
    new-instance v7, Lo2/t0$d;

    .line 117
    .line 118
    invoke-virtual/range {v17 .. v17}, Lo2/C0;->e()Lo2/B0;

    .line 119
    .line 120
    .line 121
    move-result-object v8

    .line 122
    invoke-direct {v7, v8}, Lo2/t0$d;-><init>(Lo2/B0;)V

    .line 123
    .line 124
    .line 125
    const/16 v32, 0x350

    .line 126
    .line 127
    const/16 v33, 0x0

    .line 128
    .line 129
    const/16 v26, 0x0

    .line 130
    .line 131
    const/16 v28, 0x0

    .line 132
    .line 133
    const/16 v30, 0x0

    .line 134
    .line 135
    const/16 v31, 0x0

    .line 136
    .line 137
    move-object/from16 v21, v3

    .line 138
    .line 139
    move-object/from16 v22, v2

    .line 140
    .line 141
    move-object/from16 v24, v4

    .line 142
    .line 143
    move-object/from16 v25, v5

    .line 144
    .line 145
    move-object/from16 v29, v7

    .line 146
    .line 147
    invoke-direct/range {v21 .. v33}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 148
    .line 149
    .line 150
    new-instance v4, Lo2/y0;

    .line 151
    .line 152
    new-instance v2, Lo2/A0$d;

    .line 153
    .line 154
    sget-object v5, Lo2/K0;->RootManageLicense:Lo2/K0;

    .line 155
    .line 156
    invoke-direct {v2, v5}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual/range {v16 .. v16}, Lo2/u0;->s()Lo2/v0;

    .line 160
    .line 161
    .line 162
    move-result-object v36

    .line 163
    new-instance v5, Lo2/F0$g;

    .line 164
    .line 165
    sget v7, Le/l;->Bs:I

    .line 166
    .line 167
    invoke-direct {v5, v7, v15, v6, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 168
    .line 169
    .line 170
    new-instance v7, Lo2/F0$g;

    .line 171
    .line 172
    sget v8, Le/l;->Xr:I

    .line 173
    .line 174
    invoke-direct {v7, v8, v15, v6, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 175
    .line 176
    .line 177
    sget v8, Le/e;->d3:I

    .line 178
    .line 179
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 180
    .line 181
    .line 182
    move-result-object v40

    .line 183
    new-instance v8, Lo2/t0$d;

    .line 184
    .line 185
    invoke-virtual/range {v17 .. v17}, Lo2/C0;->j()Lo2/B0;

    .line 186
    .line 187
    .line 188
    move-result-object v9

    .line 189
    invoke-direct {v8, v9}, Lo2/t0$d;-><init>(Lo2/B0;)V

    .line 190
    .line 191
    .line 192
    const/16 v45, 0x350

    .line 193
    .line 194
    const/16 v46, 0x0

    .line 195
    .line 196
    const/16 v39, 0x0

    .line 197
    .line 198
    const/16 v41, 0x0

    .line 199
    .line 200
    const/16 v43, 0x0

    .line 201
    .line 202
    const/16 v44, 0x0

    .line 203
    .line 204
    move-object/from16 v34, v4

    .line 205
    .line 206
    move-object/from16 v35, v2

    .line 207
    .line 208
    move-object/from16 v37, v5

    .line 209
    .line 210
    move-object/from16 v38, v7

    .line 211
    .line 212
    move-object/from16 v42, v8

    .line 213
    .line 214
    invoke-direct/range {v34 .. v46}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 215
    .line 216
    .line 217
    new-instance v5, Lo2/y0;

    .line 218
    .line 219
    new-instance v2, Lo2/A0$d;

    .line 220
    .line 221
    sget-object v7, Lo2/K0;->RootSupport:Lo2/K0;

    .line 222
    .line 223
    invoke-direct {v2, v7}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual/range {v16 .. v16}, Lo2/u0;->s()Lo2/v0;

    .line 227
    .line 228
    .line 229
    move-result-object v21

    .line 230
    new-instance v7, Lo2/F0$g;

    .line 231
    .line 232
    sget v8, Le/l;->Cs:I

    .line 233
    .line 234
    invoke-direct {v7, v8, v15, v6, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 235
    .line 236
    .line 237
    new-instance v8, Lo2/F0$g;

    .line 238
    .line 239
    sget v9, Le/l;->Yr:I

    .line 240
    .line 241
    invoke-direct {v8, v9, v15, v6, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 242
    .line 243
    .line 244
    sget v9, Le/e;->P1:I

    .line 245
    .line 246
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 247
    .line 248
    .line 249
    move-result-object v25

    .line 250
    new-instance v9, Lo2/t0$d;

    .line 251
    .line 252
    invoke-virtual/range {v17 .. v17}, Lo2/C0;->n()Lo2/B0;

    .line 253
    .line 254
    .line 255
    move-result-object v10

    .line 256
    invoke-direct {v9, v10}, Lo2/t0$d;-><init>(Lo2/B0;)V

    .line 257
    .line 258
    .line 259
    const/16 v30, 0x350

    .line 260
    .line 261
    const/16 v31, 0x0

    .line 262
    .line 263
    const/16 v24, 0x0

    .line 264
    .line 265
    const/16 v29, 0x0

    .line 266
    .line 267
    move-object/from16 v19, v5

    .line 268
    .line 269
    move-object/from16 v20, v2

    .line 270
    .line 271
    move-object/from16 v22, v7

    .line 272
    .line 273
    move-object/from16 v23, v8

    .line 274
    .line 275
    move-object/from16 v27, v9

    .line 276
    .line 277
    invoke-direct/range {v19 .. v31}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 278
    .line 279
    .line 280
    new-instance v7, Lo2/y0;

    .line 281
    .line 282
    new-instance v2, Lo2/A0$d;

    .line 283
    .line 284
    sget-object v8, Lo2/K0;->RootAboutApp:Lo2/K0;

    .line 285
    .line 286
    invoke-direct {v2, v8}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual/range {v16 .. v16}, Lo2/u0;->s()Lo2/v0;

    .line 290
    .line 291
    .line 292
    move-result-object v34

    .line 293
    new-instance v8, Lo2/F0$g;

    .line 294
    .line 295
    sget v9, Le/l;->ws:I

    .line 296
    .line 297
    invoke-direct {v8, v9, v15, v6, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 298
    .line 299
    .line 300
    new-instance v9, Lo2/F0$g;

    .line 301
    .line 302
    sget v10, Le/l;->Sr:I

    .line 303
    .line 304
    invoke-direct {v9, v10, v15, v6, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 305
    .line 306
    .line 307
    sget v10, Le/e;->x1:I

    .line 308
    .line 309
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 310
    .line 311
    .line 312
    move-result-object v38

    .line 313
    new-instance v10, Lo2/t0$d;

    .line 314
    .line 315
    invoke-virtual/range {v17 .. v17}, Lo2/C0;->a()Lo2/B0;

    .line 316
    .line 317
    .line 318
    move-result-object v11

    .line 319
    invoke-direct {v10, v11}, Lo2/t0$d;-><init>(Lo2/B0;)V

    .line 320
    .line 321
    .line 322
    const/16 v43, 0x350

    .line 323
    .line 324
    const/16 v44, 0x0

    .line 325
    .line 326
    const/16 v37, 0x0

    .line 327
    .line 328
    const/16 v42, 0x0

    .line 329
    .line 330
    move-object/from16 v32, v7

    .line 331
    .line 332
    move-object/from16 v33, v2

    .line 333
    .line 334
    move-object/from16 v35, v8

    .line 335
    .line 336
    move-object/from16 v36, v9

    .line 337
    .line 338
    move-object/from16 v40, v10

    .line 339
    .line 340
    invoke-direct/range {v32 .. v44}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 341
    .line 342
    .line 343
    new-instance v8, Lo2/y0;

    .line 344
    .line 345
    new-instance v2, Lo2/A0$d;

    .line 346
    .line 347
    sget-object v9, Lo2/K0;->RootAdguardProducts:Lo2/K0;

    .line 348
    .line 349
    invoke-direct {v2, v9}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 350
    .line 351
    .line 352
    invoke-virtual/range {v16 .. v16}, Lo2/u0;->s()Lo2/v0;

    .line 353
    .line 354
    .line 355
    move-result-object v21

    .line 356
    new-instance v9, Lo2/F0$g;

    .line 357
    .line 358
    sget v10, Le/l;->xs:I

    .line 359
    .line 360
    invoke-direct {v9, v10, v15, v6, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 361
    .line 362
    .line 363
    new-instance v10, Lo2/F0$g;

    .line 364
    .line 365
    sget v11, Le/l;->Tr:I

    .line 366
    .line 367
    invoke-direct {v10, v11, v15, v6, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 368
    .line 369
    .line 370
    sget v11, Le/e;->G:I

    .line 371
    .line 372
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 373
    .line 374
    .line 375
    move-result-object v25

    .line 376
    new-instance v11, Lo2/t0$a;

    .line 377
    .line 378
    new-instance v12, Lo2/t0$c;

    .line 379
    .line 380
    new-instance v13, Lo2/d0$a;

    .line 381
    .line 382
    invoke-direct {v13, v0, v1}, Lo2/d0$a;-><init>(Lo2/d0;Ljava/lang/String;)V

    .line 383
    .line 384
    .line 385
    invoke-direct {v12, v13}, Lo2/t0$c;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 386
    .line 387
    .line 388
    invoke-direct {v11, v12}, Lo2/t0$a;-><init>(Lo2/t0$c;)V

    .line 389
    .line 390
    .line 391
    move-object/from16 v19, v8

    .line 392
    .line 393
    move-object/from16 v20, v2

    .line 394
    .line 395
    move-object/from16 v22, v9

    .line 396
    .line 397
    move-object/from16 v23, v10

    .line 398
    .line 399
    move-object/from16 v27, v11

    .line 400
    .line 401
    invoke-direct/range {v19 .. v31}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 402
    .line 403
    .line 404
    new-instance v1, Lo2/y0;

    .line 405
    .line 406
    new-instance v2, Lo2/A0$d;

    .line 407
    .line 408
    sget-object v9, Lo2/K0;->RootExit:Lo2/K0;

    .line 409
    .line 410
    invoke-direct {v2, v9}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 411
    .line 412
    .line 413
    invoke-virtual/range {v16 .. v16}, Lo2/u0;->s()Lo2/v0;

    .line 414
    .line 415
    .line 416
    move-result-object v34

    .line 417
    new-instance v9, Lo2/F0$g;

    .line 418
    .line 419
    sget v10, Le/l;->ys:I

    .line 420
    .line 421
    invoke-direct {v9, v10, v15, v6, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 422
    .line 423
    .line 424
    new-instance v10, Lo2/F0$g;

    .line 425
    .line 426
    sget v11, Le/l;->Ur:I

    .line 427
    .line 428
    invoke-direct {v10, v11, v15, v6, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 429
    .line 430
    .line 431
    sget v6, Le/e;->f1:I

    .line 432
    .line 433
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 434
    .line 435
    .line 436
    move-result-object v38

    .line 437
    new-instance v6, Lo2/t0$a;

    .line 438
    .line 439
    new-instance v11, Lo2/t0$c;

    .line 440
    .line 441
    new-instance v12, Lo2/d0$b;

    .line 442
    .line 443
    invoke-direct {v12, v0}, Lo2/d0$b;-><init>(Lo2/d0;)V

    .line 444
    .line 445
    .line 446
    invoke-direct {v11, v12}, Lo2/t0$c;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 447
    .line 448
    .line 449
    invoke-direct {v6, v11}, Lo2/t0$a;-><init>(Lo2/t0$c;)V

    .line 450
    .line 451
    .line 452
    move-object/from16 v32, v1

    .line 453
    .line 454
    move-object/from16 v33, v2

    .line 455
    .line 456
    move-object/from16 v35, v9

    .line 457
    .line 458
    move-object/from16 v36, v10

    .line 459
    .line 460
    move-object/from16 v40, v6

    .line 461
    .line 462
    invoke-direct/range {v32 .. v44}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 463
    .line 464
    .line 465
    move-object/from16 v2, v18

    .line 466
    .line 467
    move-object v6, v7

    .line 468
    move-object v7, v8

    .line 469
    move-object v8, v1

    .line 470
    filled-new-array/range {v2 .. v8}, [Lo2/y0;

    .line 471
    .line 472
    .line 473
    move-result-object v1

    .line 474
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 475
    .line 476
    .line 477
    move-result-object v1

    .line 478
    return-object v1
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
