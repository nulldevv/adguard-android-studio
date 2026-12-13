.class public final Lv1/e$a$d;
.super Lkotlin/jvm/internal/r;
.source "PlatformRespawnConfigurator.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv1/e$a;->a(Lv3/e;Lv3/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LI2/P;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LI2/P;",
        "a",
        "()LI2/P;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lv3/e;


# direct methods
.method public constructor <init>(Lv3/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv1/e$a$d;->e:Lv3/e;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()LI2/P;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v23, LI2/P;

    .line 4
    .line 5
    move-object/from16 v1, v23

    .line 6
    .line 7
    iget-object v2, v0, Lv1/e$a$d;->e:Lv3/e;

    .line 8
    .line 9
    const-class v3, LJ/i;

    .line 10
    .line 11
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    const/4 v15, 0x0

    .line 16
    invoke-virtual {v2, v3, v15}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, LJ/i;

    .line 21
    .line 22
    iget-object v3, v0, Lv1/e$a$d;->e:Lv3/e;

    .line 23
    .line 24
    const-class v4, LL/q;

    .line 25
    .line 26
    invoke-static {v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {v3, v4, v15}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, LL/q;

    .line 35
    .line 36
    iget-object v4, v0, Lv1/e$a$d;->e:Lv3/e;

    .line 37
    .line 38
    const-class v5, LQ0/a;

    .line 39
    .line 40
    invoke-static {v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    invoke-virtual {v4, v5, v15}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    check-cast v4, LQ0/a;

    .line 49
    .line 50
    iget-object v5, v0, Lv1/e$a$d;->e:Lv3/e;

    .line 51
    .line 52
    const-class v6, LZ0/a;

    .line 53
    .line 54
    invoke-static {v6}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    invoke-virtual {v5, v6, v15}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    check-cast v5, LZ0/a;

    .line 63
    .line 64
    iget-object v6, v0, Lv1/e$a$d;->e:Lv3/e;

    .line 65
    .line 66
    const-class v7, LH/x;

    .line 67
    .line 68
    invoke-static {v7}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 69
    .line 70
    .line 71
    move-result-object v7

    .line 72
    invoke-virtual {v6, v7, v15}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    check-cast v6, LH/x;

    .line 77
    .line 78
    iget-object v7, v0, Lv1/e$a$d;->e:Lv3/e;

    .line 79
    .line 80
    const-class v8, La1/a;

    .line 81
    .line 82
    invoke-static {v8}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 83
    .line 84
    .line 85
    move-result-object v8

    .line 86
    invoke-virtual {v7, v8, v15}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v7

    .line 90
    check-cast v7, La1/a;

    .line 91
    .line 92
    iget-object v8, v0, Lv1/e$a$d;->e:Lv3/e;

    .line 93
    .line 94
    const-class v9, Lm/b;

    .line 95
    .line 96
    invoke-static {v9}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 97
    .line 98
    .line 99
    move-result-object v9

    .line 100
    invoke-virtual {v8, v9, v15}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    check-cast v8, Lm/b;

    .line 105
    .line 106
    iget-object v9, v0, Lv1/e$a$d;->e:Lv3/e;

    .line 107
    .line 108
    const-class v10, Lcom/adguard/android/management/filtering/a;

    .line 109
    .line 110
    invoke-static {v10}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 111
    .line 112
    .line 113
    move-result-object v10

    .line 114
    invoke-virtual {v9, v10, v15}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v9

    .line 118
    check-cast v9, Lcom/adguard/android/management/filtering/a;

    .line 119
    .line 120
    iget-object v10, v0, Lv1/e$a$d;->e:Lv3/e;

    .line 121
    .line 122
    const-class v11, LC/d;

    .line 123
    .line 124
    invoke-static {v11}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 125
    .line 126
    .line 127
    move-result-object v11

    .line 128
    invoke-virtual {v10, v11, v15}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v10

    .line 132
    check-cast v10, LC/d;

    .line 133
    .line 134
    iget-object v11, v0, Lv1/e$a$d;->e:Lv3/e;

    .line 135
    .line 136
    const-class v12, Ly/c;

    .line 137
    .line 138
    invoke-static {v12}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 139
    .line 140
    .line 141
    move-result-object v12

    .line 142
    invoke-virtual {v11, v12, v15}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v11

    .line 146
    check-cast v11, Ly/c;

    .line 147
    .line 148
    iget-object v12, v0, Lv1/e$a$d;->e:Lv3/e;

    .line 149
    .line 150
    const-class v13, LI0/d;

    .line 151
    .line 152
    invoke-static {v13}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 153
    .line 154
    .line 155
    move-result-object v13

    .line 156
    invoke-virtual {v12, v13, v15}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v12

    .line 160
    check-cast v12, LI0/d;

    .line 161
    .line 162
    iget-object v13, v0, Lv1/e$a$d;->e:Lv3/e;

    .line 163
    .line 164
    const-class v14, LY0/c;

    .line 165
    .line 166
    invoke-static {v14}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 167
    .line 168
    .line 169
    move-result-object v14

    .line 170
    invoke-virtual {v13, v14, v15}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v13

    .line 174
    check-cast v13, LY0/c;

    .line 175
    .line 176
    iget-object v14, v0, Lv1/e$a$d;->e:Lv3/e;

    .line 177
    .line 178
    const-class v16, Ll1/a;

    .line 179
    .line 180
    move-object/from16 v24, v1

    .line 181
    .line 182
    invoke-static/range {v16 .. v16}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    invoke-virtual {v14, v1, v15}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    move-object v14, v1

    .line 191
    check-cast v14, Ll1/a;

    .line 192
    .line 193
    iget-object v1, v0, Lv1/e$a$d;->e:Lv3/e;

    .line 194
    .line 195
    const-class v16, Lj1/c;

    .line 196
    .line 197
    move-object/from16 v25, v2

    .line 198
    .line 199
    invoke-static/range {v16 .. v16}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    invoke-virtual {v1, v2, v15}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    check-cast v1, Lj1/c;

    .line 208
    .line 209
    move-object v2, v15

    .line 210
    move-object v15, v1

    .line 211
    iget-object v1, v0, Lv1/e$a$d;->e:Lv3/e;

    .line 212
    .line 213
    const-class v16, Lx/a;

    .line 214
    .line 215
    move-object/from16 v26, v3

    .line 216
    .line 217
    invoke-static/range {v16 .. v16}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 218
    .line 219
    .line 220
    move-result-object v3

    .line 221
    invoke-virtual {v1, v3, v2}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    move-object/from16 v16, v1

    .line 226
    .line 227
    check-cast v16, Lx/a;

    .line 228
    .line 229
    iget-object v1, v0, Lv1/e$a$d;->e:Lv3/e;

    .line 230
    .line 231
    const-class v3, LD1/h;

    .line 232
    .line 233
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 234
    .line 235
    .line 236
    move-result-object v3

    .line 237
    invoke-virtual {v1, v3, v2}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v1

    .line 241
    move-object/from16 v17, v1

    .line 242
    .line 243
    check-cast v17, LD1/h;

    .line 244
    .line 245
    iget-object v1, v0, Lv1/e$a$d;->e:Lv3/e;

    .line 246
    .line 247
    const-class v3, Lm0/b;

    .line 248
    .line 249
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 250
    .line 251
    .line 252
    move-result-object v3

    .line 253
    invoke-virtual {v1, v3, v2}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v1

    .line 257
    move-object/from16 v18, v1

    .line 258
    .line 259
    check-cast v18, Lm0/b;

    .line 260
    .line 261
    iget-object v1, v0, Lv1/e$a$d;->e:Lv3/e;

    .line 262
    .line 263
    const-class v3, LG/n;

    .line 264
    .line 265
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 266
    .line 267
    .line 268
    move-result-object v3

    .line 269
    invoke-virtual {v1, v3, v2}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v1

    .line 273
    move-object/from16 v19, v1

    .line 274
    .line 275
    check-cast v19, LG/n;

    .line 276
    .line 277
    iget-object v1, v0, Lv1/e$a$d;->e:Lv3/e;

    .line 278
    .line 279
    const-class v3, LO0/a;

    .line 280
    .line 281
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 282
    .line 283
    .line 284
    move-result-object v3

    .line 285
    invoke-virtual {v1, v3, v2}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v1

    .line 289
    move-object/from16 v20, v1

    .line 290
    .line 291
    check-cast v20, LO0/a;

    .line 292
    .line 293
    iget-object v1, v0, Lv1/e$a$d;->e:Lv3/e;

    .line 294
    .line 295
    const-class v3, LJ3/t;

    .line 296
    .line 297
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 298
    .line 299
    .line 300
    move-result-object v3

    .line 301
    invoke-virtual {v1, v3, v2}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v1

    .line 305
    move-object/from16 v21, v1

    .line 306
    .line 307
    check-cast v21, LJ3/t;

    .line 308
    .line 309
    iget-object v1, v0, Lv1/e$a$d;->e:Lv3/e;

    .line 310
    .line 311
    const-class v3, Lm3/N;

    .line 312
    .line 313
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 314
    .line 315
    .line 316
    move-result-object v3

    .line 317
    invoke-virtual {v1, v3, v2}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 318
    .line 319
    .line 320
    move-result-object v1

    .line 321
    move-object/from16 v22, v1

    .line 322
    .line 323
    check-cast v22, Lm3/N;

    .line 324
    .line 325
    move-object/from16 v1, v24

    .line 326
    .line 327
    move-object/from16 v2, v25

    .line 328
    .line 329
    move-object/from16 v3, v26

    .line 330
    .line 331
    invoke-direct/range {v1 .. v22}, LI2/P;-><init>(LJ/i;LL/q;LQ0/a;LZ0/a;LH/x;La1/a;Lm/b;Lcom/adguard/android/management/filtering/a;LC/d;Ly/c;LI0/d;LY0/c;Ll1/a;Lj1/c;Lx/a;LD1/h;Lm0/b;LG/n;LO0/a;LJ3/t;Lm3/N;)V

    .line 332
    .line 333
    .line 334
    return-object v23
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv1/e$a$d;->a()LI2/P;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
