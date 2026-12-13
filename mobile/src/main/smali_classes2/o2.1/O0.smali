.class public final Lo2/O0;
.super Ljava/lang/Object;
.source "UpdatesSettingsCatalog.kt"

# interfaces
.implements Lo2/G0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0015\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0015\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\u000bJ\'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "Lo2/O0;",
        "Lo2/G0;",
        "La1/a;",
        "settingsManager",
        "Lm3/N;",
        "threading",
        "<init>",
        "(La1/a;Lm3/N;)V",
        "",
        "Lo2/y0;",
        "a",
        "()Ljava/util/List;",
        "g",
        "Lo2/z0;",
        "host",
        "Landroid/view/View;",
        "sourceView",
        "Le7/E;",
        "f",
        "(Lo2/z0;La1/a;Landroid/view/View;)V",
        "e",
        "La1/a;",
        "i",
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
.field public final e:La1/a;

.field public final i:Lm3/N;


# direct methods
.method public constructor <init>(La1/a;Lm3/N;)V
    .locals 1

    .line 1
    const-string v0, "settingsManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "threading"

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
    iput-object p1, p0, Lo2/O0;->e:La1/a;

    .line 15
    .line 16
    iput-object p2, p0, Lo2/O0;->i:Lm3/N;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic c(Lo2/O0;)La1/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/O0;->e:La1/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(Lo2/O0;)Lm3/N;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/O0;->i:Lm3/N;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(Lo2/O0;Lo2/z0;La1/a;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lo2/O0;->f(Lo2/z0;La1/a;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lo2/y0;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lo2/O0;->g()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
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

.method public final f(Lo2/z0;La1/a;Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-interface {p1}, Lo2/z0;->k()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    sget-object v0, Lo2/o;->a:Lo2/o;

    .line 9
    .line 10
    invoke-virtual {v0}, Lo2/o;->b()Lm3/L;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Lo2/O0$a;

    .line 15
    .line 16
    invoke-direct {v1, p2, p0, p1, p3}, Lo2/O0$a;-><init>(La1/a;Lo2/O0;Landroid/app/Activity;Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final g()Ljava/util/List;
    .locals 50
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
    new-instance v14, Lo2/y0;

    .line 4
    .line 5
    new-instance v2, Lo2/A0$d;

    .line 6
    .line 7
    sget-object v15, Lo2/K0;->UpdatesAutoUpdateFilters:Lo2/K0;

    .line 8
    .line 9
    invoke-direct {v2, v15}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 10
    .line 11
    .line 12
    sget-object v16, Lo2/u0;->a:Lo2/u0;

    .line 13
    .line 14
    invoke-virtual/range {v16 .. v16}, Lo2/u0;->u()Lo2/v0;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    new-instance v4, Lo2/F0$g;

    .line 19
    .line 20
    sget v1, Le/l;->E4:I

    .line 21
    .line 22
    const/4 v13, 0x0

    .line 23
    const/4 v12, 0x2

    .line 24
    invoke-direct {v4, v1, v13, v12, v13}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 25
    .line 26
    .line 27
    new-instance v9, Lo2/t0$b;

    .line 28
    .line 29
    new-instance v1, Lo2/t0$f;

    .line 30
    .line 31
    new-instance v5, Lo2/O0$b;

    .line 32
    .line 33
    invoke-direct {v5, v0}, Lo2/O0$b;-><init>(Lo2/O0;)V

    .line 34
    .line 35
    .line 36
    new-instance v6, Lo2/O0$c;

    .line 37
    .line 38
    invoke-direct {v6, v0}, Lo2/O0$c;-><init>(Lo2/O0;)V

    .line 39
    .line 40
    .line 41
    invoke-direct {v1, v5, v6}, Lo2/t0$f;-><init>(Lt7/a;Lkotlin/jvm/functions/Function2;)V

    .line 42
    .line 43
    .line 44
    new-instance v5, Lo2/t0$c;

    .line 45
    .line 46
    new-instance v6, Lo2/O0$d;

    .line 47
    .line 48
    invoke-direct {v6, v0}, Lo2/O0$d;-><init>(Lo2/O0;)V

    .line 49
    .line 50
    .line 51
    invoke-direct {v5, v6}, Lo2/t0$c;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 52
    .line 53
    .line 54
    invoke-direct {v9, v1, v5}, Lo2/t0$b;-><init>(Lo2/t0$f;Lo2/t0$c;)V

    .line 55
    .line 56
    .line 57
    new-instance v10, Lo2/p0;

    .line 58
    .line 59
    new-instance v1, Lo2/O0$e;

    .line 60
    .line 61
    invoke-direct {v1, v0}, Lo2/O0$e;-><init>(Lo2/O0;)V

    .line 62
    .line 63
    .line 64
    sget-object v20, Lo2/O0$f;->e:Lo2/O0$f;

    .line 65
    .line 66
    sget-object v11, Lz1/p;->AutoUpdateEnabled:Lz1/p;

    .line 67
    .line 68
    sget-object v5, Lz1/p;->AutoUpdatePeriod:Lz1/p;

    .line 69
    .line 70
    filled-new-array {v11, v5}, [Lz1/p;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-static {v5}, Lf7/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 75
    .line 76
    .line 77
    move-result-object v24

    .line 78
    const/16 v26, 0xba

    .line 79
    .line 80
    const/16 v27, 0x0

    .line 81
    .line 82
    const/16 v19, 0x0

    .line 83
    .line 84
    const/16 v21, 0x0

    .line 85
    .line 86
    const/16 v22, 0x0

    .line 87
    .line 88
    const/16 v23, 0x0

    .line 89
    .line 90
    const/16 v25, 0x0

    .line 91
    .line 92
    move-object/from16 v17, v10

    .line 93
    .line 94
    move-object/from16 v18, v1

    .line 95
    .line 96
    invoke-direct/range {v17 .. v27}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 97
    .line 98
    .line 99
    const/16 v17, 0x278

    .line 100
    .line 101
    const/16 v18, 0x0

    .line 102
    .line 103
    const/4 v5, 0x0

    .line 104
    const/4 v6, 0x0

    .line 105
    const/4 v7, 0x0

    .line 106
    const/4 v8, 0x0

    .line 107
    const/16 v19, 0x0

    .line 108
    .line 109
    move-object v1, v14

    .line 110
    move-object/from16 v28, v11

    .line 111
    .line 112
    move/from16 v11, v19

    .line 113
    .line 114
    move/from16 v12, v17

    .line 115
    .line 116
    move-object/from16 v17, v14

    .line 117
    .line 118
    move-object v14, v13

    .line 119
    move-object/from16 v13, v18

    .line 120
    .line 121
    invoke-direct/range {v1 .. v13}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 122
    .line 123
    .line 124
    new-instance v1, Lo2/y0;

    .line 125
    .line 126
    new-instance v2, Lo2/A0$d;

    .line 127
    .line 128
    sget-object v3, Lo2/K0;->UpdatesOnlyViaWiFi:Lo2/K0;

    .line 129
    .line 130
    invoke-direct {v2, v3}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual/range {v16 .. v16}, Lo2/u0;->u()Lo2/v0;

    .line 134
    .line 135
    .line 136
    move-result-object v32

    .line 137
    new-instance v3, Lo2/F0$g;

    .line 138
    .line 139
    sget v4, Le/l;->Y4:I

    .line 140
    .line 141
    const/4 v5, 0x2

    .line 142
    invoke-direct {v3, v4, v14, v5, v14}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 143
    .line 144
    .line 145
    new-instance v4, Lo2/O0$g;

    .line 146
    .line 147
    invoke-direct {v4, v0}, Lo2/O0$g;-><init>(Lo2/O0;)V

    .line 148
    .line 149
    .line 150
    new-instance v6, Lo2/O0$h;

    .line 151
    .line 152
    invoke-direct {v6, v0}, Lo2/O0$h;-><init>(Lo2/O0;)V

    .line 153
    .line 154
    .line 155
    invoke-static {v4, v6}, Lo2/M0;->b(Lt7/a;Lkotlin/jvm/functions/Function1;)Lo2/t0$g;

    .line 156
    .line 157
    .line 158
    move-result-object v38

    .line 159
    new-instance v4, Lo2/p0;

    .line 160
    .line 161
    new-instance v6, Lo2/O0$i;

    .line 162
    .line 163
    invoke-direct {v6, v0}, Lo2/O0$i;-><init>(Lo2/O0;)V

    .line 164
    .line 165
    .line 166
    new-instance v7, Lo2/A0$d;

    .line 167
    .line 168
    invoke-direct {v7, v15}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 169
    .line 170
    .line 171
    invoke-static {v7}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 172
    .line 173
    .line 174
    move-result-object v45

    .line 175
    sget-object v7, Lz1/p;->UpdateViaWiFiOnly:Lz1/p;

    .line 176
    .line 177
    move-object/from16 v8, v28

    .line 178
    .line 179
    filled-new-array {v7, v8}, [Lz1/p;

    .line 180
    .line 181
    .line 182
    move-result-object v7

    .line 183
    invoke-static {v7}, Lf7/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 184
    .line 185
    .line 186
    move-result-object v46

    .line 187
    const/16 v48, 0x9b

    .line 188
    .line 189
    const/16 v49, 0x0

    .line 190
    .line 191
    const/16 v40, 0x0

    .line 192
    .line 193
    const/16 v41, 0x0

    .line 194
    .line 195
    const/16 v43, 0x0

    .line 196
    .line 197
    const/16 v44, 0x0

    .line 198
    .line 199
    const/16 v47, 0x0

    .line 200
    .line 201
    move-object/from16 v39, v4

    .line 202
    .line 203
    move-object/from16 v42, v6

    .line 204
    .line 205
    invoke-direct/range {v39 .. v49}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 206
    .line 207
    .line 208
    const/16 v41, 0x278

    .line 209
    .line 210
    const/16 v42, 0x0

    .line 211
    .line 212
    const/16 v34, 0x0

    .line 213
    .line 214
    const/16 v35, 0x0

    .line 215
    .line 216
    const/16 v36, 0x0

    .line 217
    .line 218
    const/16 v37, 0x0

    .line 219
    .line 220
    const/16 v40, 0x0

    .line 221
    .line 222
    move-object/from16 v30, v1

    .line 223
    .line 224
    move-object/from16 v31, v2

    .line 225
    .line 226
    move-object/from16 v33, v3

    .line 227
    .line 228
    invoke-direct/range {v30 .. v42}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 229
    .line 230
    .line 231
    new-instance v2, Lo2/y0;

    .line 232
    .line 233
    new-instance v3, Lo2/A0$d;

    .line 234
    .line 235
    sget-object v4, Lo2/K0;->UpdatesChannel:Lo2/K0;

    .line 236
    .line 237
    invoke-direct {v3, v4}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual/range {v16 .. v16}, Lo2/u0;->u()Lo2/v0;

    .line 241
    .line 242
    .line 243
    move-result-object v20

    .line 244
    new-instance v4, Lo2/F0$g;

    .line 245
    .line 246
    sget v6, Le/l;->U4:I

    .line 247
    .line 248
    invoke-direct {v4, v6, v14, v5, v14}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 249
    .line 250
    .line 251
    new-instance v6, Lo2/t0$d;

    .line 252
    .line 253
    new-instance v7, Lo2/B0;

    .line 254
    .line 255
    sget v8, Le/f;->z5:I

    .line 256
    .line 257
    invoke-direct {v7, v8, v14, v5, v14}, Lo2/B0;-><init>(ILkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V

    .line 258
    .line 259
    .line 260
    invoke-direct {v6, v7}, Lo2/t0$d;-><init>(Lo2/B0;)V

    .line 261
    .line 262
    .line 263
    new-instance v5, Lo2/p0;

    .line 264
    .line 265
    new-instance v7, Lo2/O0$j;

    .line 266
    .line 267
    invoke-direct {v7, v0}, Lo2/O0$j;-><init>(Lo2/O0;)V

    .line 268
    .line 269
    .line 270
    sget-object v8, Lz1/p;->UpdateChannel:Lz1/p;

    .line 271
    .line 272
    invoke-static {v8}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 273
    .line 274
    .line 275
    move-result-object v28

    .line 276
    const/16 v30, 0xbe

    .line 277
    .line 278
    const/16 v31, 0x0

    .line 279
    .line 280
    const/16 v24, 0x0

    .line 281
    .line 282
    const/16 v26, 0x0

    .line 283
    .line 284
    const/16 v29, 0x0

    .line 285
    .line 286
    move-object/from16 v21, v5

    .line 287
    .line 288
    move-object/from16 v22, v7

    .line 289
    .line 290
    invoke-direct/range {v21 .. v31}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 291
    .line 292
    .line 293
    const/16 v29, 0x278

    .line 294
    .line 295
    const/16 v30, 0x0

    .line 296
    .line 297
    const/16 v22, 0x0

    .line 298
    .line 299
    const/16 v28, 0x0

    .line 300
    .line 301
    move-object/from16 v18, v2

    .line 302
    .line 303
    move-object/from16 v19, v3

    .line 304
    .line 305
    move-object/from16 v21, v4

    .line 306
    .line 307
    move-object/from16 v26, v6

    .line 308
    .line 309
    move-object/from16 v27, v5

    .line 310
    .line 311
    invoke-direct/range {v18 .. v30}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 312
    .line 313
    .line 314
    move-object/from16 v3, v17

    .line 315
    .line 316
    filled-new-array {v3, v1, v2}, [Lo2/y0;

    .line 317
    .line 318
    .line 319
    move-result-object v1

    .line 320
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 321
    .line 322
    .line 323
    move-result-object v1

    .line 324
    return-object v1
.end method
