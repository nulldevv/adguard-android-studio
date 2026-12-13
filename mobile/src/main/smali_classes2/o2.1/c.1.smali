.class public final Lo2/c;
.super Ljava/lang/Object;
.source "AdvancedSettingsCatalog.kt"

# interfaces
.implements Lo2/G0;
.implements Lb2/k0;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\r\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000fH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u0014\u0010\u000c\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001c\u00a8\u0006\u001d"
    }
    d2 = {
        "Lo2/c;",
        "Lo2/G0;",
        "Lb2/k0;",
        "Lm/b;",
        "automationManager",
        "La1/a;",
        "settingsManager",
        "Lo/a;",
        "androidPermissionManager",
        "Lh/g;",
        "logLevelManager",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Lm/b;La1/a;Lo/a;Lh/g;Lm3/N;)V",
        "",
        "Lo2/y0;",
        "a",
        "()Ljava/util/List;",
        "e",
        "Lm/b;",
        "i",
        "La1/a;",
        "j",
        "Lo/a;",
        "k",
        "Lh/g;",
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
.field public final e:Lm/b;

.field public final i:La1/a;

.field public final j:Lo/a;

.field public final k:Lh/g;

.field public final l:Lm3/N;


# direct methods
.method public constructor <init>(Lm/b;La1/a;Lo/a;Lh/g;Lm3/N;)V
    .locals 1

    .line 1
    const-string v0, "automationManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "settingsManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "androidPermissionManager"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "logLevelManager"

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
    iput-object p1, p0, Lo2/c;->e:Lm/b;

    .line 30
    .line 31
    iput-object p2, p0, Lo2/c;->i:La1/a;

    .line 32
    .line 33
    iput-object p3, p0, Lo2/c;->j:Lo/a;

    .line 34
    .line 35
    iput-object p4, p0, Lo2/c;->k:Lh/g;

    .line 36
    .line 37
    iput-object p5, p0, Lo2/c;->l:Lm3/N;

    .line 38
    .line 39
    return-void
.end method

.method public static final synthetic c(Lo2/c;)Lo/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/c;->j:Lo/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(Lo2/c;)Lm/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/c;->e:Lm/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(Lo2/c;)Lh/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/c;->k:Lh/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(Lo2/c;)La1/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/c;->i:La1/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic g(Lo2/c;)Lm3/N;
    .locals 0

    .line 1
    iget-object p0, p0, Lo2/c;->l:Lm3/N;

    .line 2
    .line 3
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
    sget-object v1, Lo2/K0;->AdvancedAutomation:Lo2/K0;

    .line 6
    .line 7
    invoke-direct {v2, v1}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 8
    .line 9
    .line 10
    sget-object v14, Lo2/u0;->a:Lo2/u0;

    .line 11
    .line 12
    invoke-virtual {v14}, Lo2/u0;->b()Lo2/v0;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    new-instance v4, Lo2/F0$g;

    .line 17
    .line 18
    sget v1, Le/l;->fh:I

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
    sget v1, Le/l;->eh:I

    .line 28
    .line 29
    invoke-direct {v5, v1, v15, v13, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 30
    .line 31
    .line 32
    new-instance v10, Lo2/p0;

    .line 33
    .line 34
    new-instance v1, Lo2/A0$d;

    .line 35
    .line 36
    sget-object v6, Lo2/K0;->AutomationEnabled:Lo2/K0;

    .line 37
    .line 38
    invoke-direct {v1, v6}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 39
    .line 40
    .line 41
    invoke-static {v1}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 42
    .line 43
    .line 44
    move-result-object v22

    .line 45
    sget-object v1, Lz1/p;->AutomationEnabled:Lz1/p;

    .line 46
    .line 47
    invoke-static {v1}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 48
    .line 49
    .line 50
    move-result-object v23

    .line 51
    const/16 v25, 0x9f

    .line 52
    .line 53
    const/16 v26, 0x0

    .line 54
    .line 55
    const/16 v17, 0x0

    .line 56
    .line 57
    const/16 v18, 0x0

    .line 58
    .line 59
    const/16 v19, 0x0

    .line 60
    .line 61
    const/16 v20, 0x0

    .line 62
    .line 63
    const/16 v21, 0x0

    .line 64
    .line 65
    const/16 v24, 0x0

    .line 66
    .line 67
    move-object/from16 v16, v10

    .line 68
    .line 69
    invoke-direct/range {v16 .. v26}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 70
    .line 71
    .line 72
    sget-object v16, Lo2/C0;->a:Lo2/C0;

    .line 73
    .line 74
    invoke-virtual/range {v16 .. v16}, Lo2/C0;->c()Lo2/B0;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    new-instance v6, Lo2/c$a;

    .line 79
    .line 80
    invoke-direct {v6, v0}, Lo2/c$a;-><init>(Lo2/c;)V

    .line 81
    .line 82
    .line 83
    new-instance v7, Lo2/c$b;

    .line 84
    .line 85
    invoke-direct {v7, v0}, Lo2/c$b;-><init>(Lo2/c;)V

    .line 86
    .line 87
    .line 88
    invoke-static {v1, v6, v7}, Lo2/M0;->a(Lo2/B0;Lt7/a;Lkotlin/jvm/functions/Function1;)Lo2/t0$e;

    .line 89
    .line 90
    .line 91
    move-result-object v9

    .line 92
    new-instance v12, Lo2/y0;

    .line 93
    .line 94
    const/16 v17, 0x270

    .line 95
    .line 96
    const/4 v6, 0x0

    .line 97
    const/4 v7, 0x0

    .line 98
    const/4 v8, 0x0

    .line 99
    const/4 v11, 0x0

    .line 100
    move-object v1, v12

    .line 101
    move-object/from16 v27, v12

    .line 102
    .line 103
    move/from16 v12, v17

    .line 104
    .line 105
    move v0, v13

    .line 106
    move-object/from16 v13, v18

    .line 107
    .line 108
    invoke-direct/range {v1 .. v13}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 109
    .line 110
    .line 111
    new-instance v1, Lo2/A0$d;

    .line 112
    .line 113
    sget-object v2, Lo2/K0;->AdvancedWatchdog:Lo2/K0;

    .line 114
    .line 115
    invoke-direct {v1, v2}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v14}, Lo2/u0;->b()Lo2/v0;

    .line 119
    .line 120
    .line 121
    move-result-object v30

    .line 122
    new-instance v2, Lo2/F0$g;

    .line 123
    .line 124
    sget v3, Le/l;->zh:I

    .line 125
    .line 126
    invoke-direct {v2, v3, v15, v0, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 127
    .line 128
    .line 129
    new-instance v3, Lo2/F0$g;

    .line 130
    .line 131
    sget v4, Le/l;->yh:I

    .line 132
    .line 133
    invoke-direct {v3, v4, v15, v0, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 134
    .line 135
    .line 136
    new-instance v4, Lo2/p0;

    .line 137
    .line 138
    new-instance v5, Lo2/c$c;

    .line 139
    .line 140
    move-object/from16 v6, p0

    .line 141
    .line 142
    invoke-direct {v5, v6}, Lo2/c$c;-><init>(Lo2/c;)V

    .line 143
    .line 144
    .line 145
    sget-object v7, Lz1/p;->WatchdogEnabled:Lz1/p;

    .line 146
    .line 147
    invoke-static {v7}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 148
    .line 149
    .line 150
    move-result-object v38

    .line 151
    const/16 v40, 0xbd

    .line 152
    .line 153
    const/16 v41, 0x0

    .line 154
    .line 155
    const/16 v32, 0x0

    .line 156
    .line 157
    const/16 v34, 0x0

    .line 158
    .line 159
    const/16 v35, 0x0

    .line 160
    .line 161
    const/16 v36, 0x0

    .line 162
    .line 163
    const/16 v37, 0x0

    .line 164
    .line 165
    const/16 v39, 0x0

    .line 166
    .line 167
    move-object/from16 v31, v4

    .line 168
    .line 169
    move-object/from16 v33, v5

    .line 170
    .line 171
    invoke-direct/range {v31 .. v41}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 172
    .line 173
    .line 174
    new-instance v5, Lo2/t0$e;

    .line 175
    .line 176
    invoke-virtual/range {v16 .. v16}, Lo2/C0;->p()Lo2/B0;

    .line 177
    .line 178
    .line 179
    move-result-object v7

    .line 180
    new-instance v8, Lo2/t0$f;

    .line 181
    .line 182
    new-instance v9, Lo2/c$d;

    .line 183
    .line 184
    invoke-direct {v9, v6}, Lo2/c$d;-><init>(Lo2/c;)V

    .line 185
    .line 186
    .line 187
    new-instance v10, Lo2/c$e;

    .line 188
    .line 189
    invoke-direct {v10, v6}, Lo2/c$e;-><init>(Lo2/c;)V

    .line 190
    .line 191
    .line 192
    invoke-direct {v8, v9, v10}, Lo2/t0$f;-><init>(Lt7/a;Lkotlin/jvm/functions/Function2;)V

    .line 193
    .line 194
    .line 195
    invoke-direct {v5, v7, v8}, Lo2/t0$e;-><init>(Lo2/B0;Lo2/t0$f;)V

    .line 196
    .line 197
    .line 198
    new-instance v7, Lo2/y0;

    .line 199
    .line 200
    const/16 v39, 0x270

    .line 201
    .line 202
    const/16 v40, 0x0

    .line 203
    .line 204
    const/16 v33, 0x0

    .line 205
    .line 206
    const/16 v38, 0x0

    .line 207
    .line 208
    move-object/from16 v28, v7

    .line 209
    .line 210
    move-object/from16 v29, v1

    .line 211
    .line 212
    move-object/from16 v31, v2

    .line 213
    .line 214
    move-object/from16 v32, v3

    .line 215
    .line 216
    move-object/from16 v36, v5

    .line 217
    .line 218
    move-object/from16 v37, v4

    .line 219
    .line 220
    invoke-direct/range {v28 .. v40}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 221
    .line 222
    .line 223
    new-instance v1, Lo2/A0$d;

    .line 224
    .line 225
    sget-object v2, Lo2/K0;->AdvancedLoggingLevel:Lo2/K0;

    .line 226
    .line 227
    invoke-direct {v1, v2}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v14}, Lo2/u0;->b()Lo2/v0;

    .line 231
    .line 232
    .line 233
    move-result-object v43

    .line 234
    new-instance v2, Lo2/F0$g;

    .line 235
    .line 236
    sget v3, Le/l;->th:I

    .line 237
    .line 238
    invoke-direct {v2, v3, v15, v0, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 239
    .line 240
    .line 241
    new-instance v50, Lo2/p0;

    .line 242
    .line 243
    new-instance v3, Lo2/c$f;

    .line 244
    .line 245
    invoke-direct {v3, v6}, Lo2/c$f;-><init>(Lo2/c;)V

    .line 246
    .line 247
    .line 248
    sget-object v4, Lz1/p;->LogLevel:Lz1/p;

    .line 249
    .line 250
    invoke-static {v4}, Lf7/V;->c(Ljava/lang/Object;)Ljava/util/Set;

    .line 251
    .line 252
    .line 253
    move-result-object v35

    .line 254
    const/16 v37, 0xbe

    .line 255
    .line 256
    const/16 v38, 0x0

    .line 257
    .line 258
    const/16 v30, 0x0

    .line 259
    .line 260
    const/16 v31, 0x0

    .line 261
    .line 262
    const/16 v32, 0x0

    .line 263
    .line 264
    const/16 v36, 0x0

    .line 265
    .line 266
    move-object/from16 v28, v50

    .line 267
    .line 268
    move-object/from16 v29, v3

    .line 269
    .line 270
    invoke-direct/range {v28 .. v38}, Lo2/p0;-><init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V

    .line 271
    .line 272
    .line 273
    new-instance v3, Lo2/t0$a;

    .line 274
    .line 275
    new-instance v4, Lo2/t0$c;

    .line 276
    .line 277
    new-instance v5, Lo2/c$g;

    .line 278
    .line 279
    invoke-direct {v5, v6}, Lo2/c$g;-><init>(Lo2/c;)V

    .line 280
    .line 281
    .line 282
    invoke-direct {v4, v5}, Lo2/t0$c;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 283
    .line 284
    .line 285
    invoke-direct {v3, v4}, Lo2/t0$a;-><init>(Lo2/t0$c;)V

    .line 286
    .line 287
    .line 288
    new-instance v4, Lo2/y0;

    .line 289
    .line 290
    const/16 v52, 0x278

    .line 291
    .line 292
    const/16 v53, 0x0

    .line 293
    .line 294
    const/16 v45, 0x0

    .line 295
    .line 296
    const/16 v46, 0x0

    .line 297
    .line 298
    const/16 v47, 0x0

    .line 299
    .line 300
    const/16 v48, 0x0

    .line 301
    .line 302
    const/16 v51, 0x0

    .line 303
    .line 304
    move-object/from16 v41, v4

    .line 305
    .line 306
    move-object/from16 v42, v1

    .line 307
    .line 308
    move-object/from16 v44, v2

    .line 309
    .line 310
    move-object/from16 v49, v3

    .line 311
    .line 312
    invoke-direct/range {v41 .. v53}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 313
    .line 314
    .line 315
    new-instance v1, Lo2/y0;

    .line 316
    .line 317
    new-instance v2, Lo2/A0$d;

    .line 318
    .line 319
    sget-object v3, Lo2/K0;->AdvancedExportLogs:Lo2/K0;

    .line 320
    .line 321
    invoke-direct {v2, v3}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {v14}, Lo2/u0;->b()Lo2/v0;

    .line 325
    .line 326
    .line 327
    move-result-object v30

    .line 328
    new-instance v3, Lo2/F0$g;

    .line 329
    .line 330
    sget v5, Le/l;->mh:I

    .line 331
    .line 332
    invoke-direct {v3, v5, v15, v0, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 333
    .line 334
    .line 335
    new-instance v5, Lo2/t0$a;

    .line 336
    .line 337
    new-instance v8, Lo2/t0$c;

    .line 338
    .line 339
    sget-object v9, Lo2/c$h;->e:Lo2/c$h;

    .line 340
    .line 341
    invoke-direct {v8, v9}, Lo2/t0$c;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 342
    .line 343
    .line 344
    invoke-direct {v5, v8}, Lo2/t0$a;-><init>(Lo2/t0$c;)V

    .line 345
    .line 346
    .line 347
    const/16 v39, 0x378

    .line 348
    .line 349
    const/16 v35, 0x0

    .line 350
    .line 351
    const/16 v37, 0x0

    .line 352
    .line 353
    const/16 v38, 0x0

    .line 354
    .line 355
    move-object/from16 v28, v1

    .line 356
    .line 357
    move-object/from16 v29, v2

    .line 358
    .line 359
    move-object/from16 v31, v3

    .line 360
    .line 361
    move-object/from16 v36, v5

    .line 362
    .line 363
    invoke-direct/range {v28 .. v40}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 364
    .line 365
    .line 366
    new-instance v2, Lo2/y0;

    .line 367
    .line 368
    new-instance v3, Lo2/A0$d;

    .line 369
    .line 370
    sget-object v5, Lo2/K0;->AdvancedLowLevel:Lo2/K0;

    .line 371
    .line 372
    invoke-direct {v3, v5}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v14}, Lo2/u0;->b()Lo2/v0;

    .line 376
    .line 377
    .line 378
    move-result-object v43

    .line 379
    new-instance v5, Lo2/F0$g;

    .line 380
    .line 381
    sget v8, Le/l;->vh:I

    .line 382
    .line 383
    invoke-direct {v5, v8, v15, v0, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 384
    .line 385
    .line 386
    new-instance v8, Lo2/F0$g;

    .line 387
    .line 388
    sget v9, Le/l;->uh:I

    .line 389
    .line 390
    invoke-direct {v8, v9, v15, v0, v15}, Lo2/F0$g;-><init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V

    .line 391
    .line 392
    .line 393
    new-instance v0, Lo2/t0$d;

    .line 394
    .line 395
    invoke-virtual/range {v16 .. v16}, Lo2/C0;->k()Lo2/B0;

    .line 396
    .line 397
    .line 398
    move-result-object v9

    .line 399
    invoke-direct {v0, v9}, Lo2/t0$d;-><init>(Lo2/B0;)V

    .line 400
    .line 401
    .line 402
    const/16 v52, 0x370

    .line 403
    .line 404
    const/16 v50, 0x0

    .line 405
    .line 406
    move-object/from16 v41, v2

    .line 407
    .line 408
    move-object/from16 v42, v3

    .line 409
    .line 410
    move-object/from16 v44, v5

    .line 411
    .line 412
    move-object/from16 v45, v8

    .line 413
    .line 414
    move-object/from16 v49, v0

    .line 415
    .line 416
    invoke-direct/range {v41 .. v53}, Lo2/y0;-><init>(Lo2/A0;Lo2/v0;Lo2/F0;Lo2/F0;Lo2/F0;Ljava/lang/Integer;Ljava/lang/Integer;Lo2/t0;Lo2/p0;ZILkotlin/jvm/internal/h;)V

    .line 417
    .line 418
    .line 419
    move-object/from16 v0, v27

    .line 420
    .line 421
    filled-new-array {v0, v7, v4, v1, v2}, [Lo2/y0;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    invoke-static {v0}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 426
    .line 427
    .line 428
    move-result-object v0

    .line 429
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
