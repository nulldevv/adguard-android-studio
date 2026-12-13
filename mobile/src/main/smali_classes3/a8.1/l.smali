.class public final La8/l;
.super Ljava/lang/Object;
.source "signatureEnhancement.kt"


# instance fields
.field public final a:La8/d;


# direct methods
.method public constructor <init>(La8/d;)V
    .locals 1

    .line 1
    const-string v0, "typeEnhancement"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, La8/l;->a:La8/d;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic d(La8/l;LJ7/b;LK7/a;ZLV7/g;LS7/b;La8/q;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)LA8/G;
    .locals 10

    .line 1
    and-int/lit8 v0, p9, 0x20

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    move v8, v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move/from16 v8, p7

    .line 9
    .line 10
    :goto_0
    move-object v1, p0

    .line 11
    move-object v2, p1

    .line 12
    move-object v3, p2

    .line 13
    move v4, p3

    .line 14
    move-object v5, p4

    .line 15
    move-object v6, p5

    .line 16
    move-object/from16 v7, p6

    .line 17
    .line 18
    move-object/from16 v9, p8

    .line 19
    .line 20
    invoke-virtual/range {v1 .. v9}, La8/l;->b(LJ7/b;LK7/a;ZLV7/g;LS7/b;La8/q;ZLkotlin/jvm/functions/Function1;)LA8/G;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    return-object v0
.end method

.method public static synthetic e(La8/l;La8/n;LA8/G;Ljava/util/List;La8/q;ZILjava/lang/Object;)LA8/G;
    .locals 6

    .line 1
    and-int/lit8 p7, p6, 0x4

    .line 2
    .line 3
    if-eqz p7, :cond_0

    .line 4
    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    move-object v4, p4

    .line 7
    and-int/lit8 p4, p6, 0x8

    .line 8
    .line 9
    if-eqz p4, :cond_1

    .line 10
    .line 11
    const/4 p5, 0x0

    .line 12
    :cond_1
    move v5, p5

    .line 13
    move-object v0, p0

    .line 14
    move-object v1, p1

    .line 15
    move-object v2, p2

    .line 16
    move-object v3, p3

    .line 17
    invoke-virtual/range {v0 .. v5}, La8/l;->c(La8/n;LA8/G;Ljava/util/List;La8/q;Z)LA8/G;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method


# virtual methods
.method public final a(LA8/G;)Z
    .locals 1

    .line 1
    sget-object v0, La8/l$a;->e:La8/l$a;

    .line 2
    .line 3
    invoke-static {p1, v0}, LA8/t0;->c(LA8/G;Lkotlin/jvm/functions/Function1;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final b(LJ7/b;LK7/a;ZLV7/g;LS7/b;La8/q;ZLkotlin/jvm/functions/Function1;)LA8/G;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ7/b;",
            "LK7/a;",
            "Z",
            "LV7/g;",
            "LS7/b;",
            "La8/q;",
            "Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LJ7/b;",
            "+",
            "LA8/G;",
            ">;)",
            "LA8/G;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p8

    .line 2
    .line 3
    new-instance v9, La8/n;

    .line 4
    .line 5
    const/16 v7, 0x10

    .line 6
    .line 7
    const/4 v8, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    move-object v1, v9

    .line 10
    move-object v2, p2

    .line 11
    move v3, p3

    .line 12
    move-object v4, p4

    .line 13
    move-object v5, p5

    .line 14
    invoke-direct/range {v1 .. v8}, La8/n;-><init>(LK7/a;ZLV7/g;LS7/b;ZILkotlin/jvm/internal/h;)V

    .line 15
    .line 16
    .line 17
    move-object v1, p1

    .line 18
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, LA8/G;

    .line 23
    .line 24
    invoke-interface {p1}, LJ7/b;->e()Ljava/util/Collection;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-string v3, "getOverriddenDescriptors(...)"

    .line 29
    .line 30
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Ljava/util/ArrayList;

    .line 34
    .line 35
    const/16 v4, 0xa

    .line 36
    .line 37
    invoke-static {v1, v4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 42
    .line 43
    .line 44
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    if-eqz v4, :cond_0

    .line 53
    .line 54
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    check-cast v4, LJ7/b;

    .line 59
    .line 60
    invoke-static {v4}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-interface {v0, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    check-cast v4, LA8/G;

    .line 68
    .line 69
    invoke-interface {v3, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    move-object v0, p0

    .line 74
    move-object v1, v9

    .line 75
    move-object/from16 v4, p6

    .line 76
    .line 77
    move/from16 v5, p7

    .line 78
    .line 79
    invoke-virtual/range {v0 .. v5}, La8/l;->c(La8/n;LA8/G;Ljava/util/List;La8/q;Z)LA8/G;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    return-object v0
.end method

.method public final c(La8/n;LA8/G;Ljava/util/List;La8/q;Z)LA8/G;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La8/n;",
            "LA8/G;",
            "Ljava/util/List<",
            "+",
            "LA8/G;",
            ">;",
            "La8/q;",
            "Z)",
            "LA8/G;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, La8/l;->a:La8/d;

    .line 2
    .line 3
    invoke-virtual {p1, p2, p3, p4, p5}, La8/a;->b(LE8/i;Ljava/lang/Iterable;La8/q;Z)Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    invoke-virtual {p1}, La8/n;->u()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-virtual {v0, p2, p3, p1}, La8/d;->a(LA8/G;Lkotlin/jvm/functions/Function1;Z)LA8/G;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final f(LJ7/b;LV7/g;)LJ7/b;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<D::",
            "LJ7/b;",
            ">(TD;",
            "LV7/g;",
            ")TD;"
        }
    .end annotation

    .line 1
    move-object/from16 v11, p0

    .line 2
    .line 3
    move-object/from16 v12, p1

    .line 4
    .line 5
    instance-of v0, v12, LU7/a;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-object v12

    .line 10
    :cond_0
    move-object v13, v12

    .line 11
    check-cast v13, LU7/a;

    .line 12
    .line 13
    invoke-interface {v13}, LJ7/b;->j()LJ7/b$a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, LJ7/b$a;->FAKE_OVERRIDE:LJ7/b$a;

    .line 18
    .line 19
    const/4 v7, 0x1

    .line 20
    if-ne v0, v1, :cond_1

    .line 21
    .line 22
    invoke-interface {v13}, LJ7/b;->a()LJ7/b;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0}, LJ7/b;->e()Ljava/util/Collection;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-ne v0, v7, :cond_1

    .line 35
    .line 36
    return-object v12

    .line 37
    :cond_1
    invoke-virtual/range {p0 .. p2}, La8/l;->k(LJ7/b;LV7/g;)LK7/g;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    move-object/from16 v8, p2

    .line 42
    .line 43
    invoke-static {v8, v0}, LV7/a;->h(LV7/g;LK7/g;)LV7/g;

    .line 44
    .line 45
    .line 46
    move-result-object v9

    .line 47
    instance-of v0, v12, LU7/f;

    .line 48
    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    move-object v0, v12

    .line 52
    check-cast v0, LU7/f;

    .line 53
    .line 54
    invoke-virtual {v0}, LM7/C;->O0()LM7/D;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    if-eqz v1, :cond_2

    .line 59
    .line 60
    invoke-virtual {v1}, LM7/B;->R()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-nez v1, :cond_2

    .line 65
    .line 66
    invoke-virtual {v0}, LM7/C;->O0()LM7/D;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    move-object v10, v0

    .line 74
    goto :goto_0

    .line 75
    :cond_2
    move-object v10, v12

    .line 76
    :goto_0
    invoke-interface {v13}, LJ7/a;->e0()LJ7/Y;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    const/4 v14, 0x0

    .line 81
    if-eqz v0, :cond_5

    .line 82
    .line 83
    instance-of v0, v10, LJ7/y;

    .line 84
    .line 85
    if-eqz v0, :cond_3

    .line 86
    .line 87
    move-object v0, v10

    .line 88
    check-cast v0, LJ7/y;

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_3
    move-object v0, v14

    .line 92
    :goto_1
    if-eqz v0, :cond_4

    .line 93
    .line 94
    sget-object v1, LU7/e;->N:LJ7/a$a;

    .line 95
    .line 96
    invoke-interface {v0, v1}, LJ7/a;->v(LJ7/a$a;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    check-cast v0, LJ7/k0;

    .line 101
    .line 102
    move-object v2, v0

    .line 103
    goto :goto_2

    .line 104
    :cond_4
    move-object v2, v14

    .line 105
    :goto_2
    const/4 v5, 0x0

    .line 106
    sget-object v6, La8/l$b;->e:La8/l$b;

    .line 107
    .line 108
    const/4 v4, 0x0

    .line 109
    move-object/from16 v0, p0

    .line 110
    .line 111
    move-object/from16 v1, p1

    .line 112
    .line 113
    move-object v3, v9

    .line 114
    invoke-virtual/range {v0 .. v6}, La8/l;->j(LJ7/b;LJ7/k0;LV7/g;La8/q;ZLkotlin/jvm/functions/Function1;)LA8/G;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    move-object v15, v0

    .line 119
    goto :goto_3

    .line 120
    :cond_5
    move-object v15, v14

    .line 121
    :goto_3
    instance-of v0, v12, LU7/e;

    .line 122
    .line 123
    if-eqz v0, :cond_6

    .line 124
    .line 125
    move-object v0, v12

    .line 126
    check-cast v0, LU7/e;

    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_6
    move-object v0, v14

    .line 130
    :goto_4
    const/4 v6, 0x0

    .line 131
    if-eqz v0, :cond_7

    .line 132
    .line 133
    sget-object v1, Lb8/A;->a:Lb8/A;

    .line 134
    .line 135
    invoke-virtual {v0}, LM7/k;->b()LJ7/m;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    const-string v3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    .line 140
    .line 141
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    check-cast v2, LJ7/e;

    .line 145
    .line 146
    const/4 v3, 0x3

    .line 147
    invoke-static {v0, v6, v6, v3, v14}, Lb8/y;->c(LJ7/y;ZZILjava/lang/Object;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-static {v1, v2, v0}, Lb8/x;->a(Lb8/A;LJ7/e;Ljava/lang/String;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    if-eqz v0, :cond_7

    .line 156
    .line 157
    invoke-static {}, La8/j;->d()Ljava/util/Map;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    check-cast v0, La8/k;

    .line 166
    .line 167
    move-object/from16 v16, v0

    .line 168
    .line 169
    goto :goto_5

    .line 170
    :cond_7
    move-object/from16 v16, v14

    .line 171
    .line 172
    :goto_5
    if-eqz v16, :cond_8

    .line 173
    .line 174
    invoke-virtual/range {v16 .. v16}, La8/k;->a()Ljava/util/List;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 179
    .line 180
    .line 181
    invoke-interface {v13}, LJ7/a;->i()Ljava/util/List;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 186
    .line 187
    .line 188
    :cond_8
    invoke-virtual/range {p2 .. p2}, LV7/g;->a()LV7/b;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    invoke-virtual {v0}, LV7/b;->i()LS7/x;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-static {v0}, LS7/J;->c(LS7/x;)Z

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    if-nez v0, :cond_9

    .line 201
    .line 202
    invoke-virtual {v9}, LV7/g;->a()LV7/b;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    invoke-virtual {v0}, LV7/b;->q()LV7/c;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    invoke-interface {v0}, LV7/c;->b()Z

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    if-eqz v0, :cond_a

    .line 215
    .line 216
    :cond_9
    invoke-static/range {p1 .. p1}, LS7/J;->b(LJ7/b;)Z

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    if-eqz v0, :cond_a

    .line 221
    .line 222
    move v8, v7

    .line 223
    goto :goto_6

    .line 224
    :cond_a
    move v8, v6

    .line 225
    :goto_6
    invoke-interface {v10}, LJ7/a;->i()Ljava/util/List;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    const-string v5, "getValueParameters(...)"

    .line 230
    .line 231
    invoke-static {v0, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    new-instance v4, Ljava/util/ArrayList;

    .line 235
    .line 236
    const/16 v3, 0xa

    .line 237
    .line 238
    invoke-static {v0, v3}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 239
    .line 240
    .line 241
    move-result v1

    .line 242
    invoke-direct {v4, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 243
    .line 244
    .line 245
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 246
    .line 247
    .line 248
    move-result-object v17

    .line 249
    :goto_7
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    if-eqz v0, :cond_c

    .line 254
    .line 255
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    move-object v2, v0

    .line 260
    check-cast v2, LJ7/k0;

    .line 261
    .line 262
    if-eqz v16, :cond_b

    .line 263
    .line 264
    invoke-virtual/range {v16 .. v16}, La8/k;->a()Ljava/util/List;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    if-eqz v0, :cond_b

    .line 269
    .line 270
    invoke-interface {v2}, LJ7/k0;->f()I

    .line 271
    .line 272
    .line 273
    move-result v1

    .line 274
    invoke-static {v0, v1}, Lf7/q;->o0(Ljava/util/List;I)Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    check-cast v0, La8/q;

    .line 279
    .line 280
    move-object/from16 v18, v0

    .line 281
    .line 282
    goto :goto_8

    .line 283
    :cond_b
    move-object/from16 v18, v14

    .line 284
    .line 285
    :goto_8
    new-instance v1, La8/l$d;

    .line 286
    .line 287
    invoke-direct {v1, v2}, La8/l$d;-><init>(LJ7/k0;)V

    .line 288
    .line 289
    .line 290
    move-object/from16 v0, p0

    .line 291
    .line 292
    move-object/from16 v19, v1

    .line 293
    .line 294
    move-object/from16 v1, p1

    .line 295
    .line 296
    move v14, v3

    .line 297
    move-object v3, v9

    .line 298
    move-object v14, v4

    .line 299
    move-object/from16 v4, v18

    .line 300
    .line 301
    move-object/from16 v20, v5

    .line 302
    .line 303
    move v5, v8

    .line 304
    move/from16 v18, v6

    .line 305
    .line 306
    move-object/from16 v6, v19

    .line 307
    .line 308
    invoke-virtual/range {v0 .. v6}, La8/l;->j(LJ7/b;LJ7/k0;LV7/g;La8/q;ZLkotlin/jvm/functions/Function1;)LA8/G;

    .line 309
    .line 310
    .line 311
    move-result-object v0

    .line 312
    invoke-interface {v14, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    move-object v4, v14

    .line 316
    move/from16 v6, v18

    .line 317
    .line 318
    move-object/from16 v5, v20

    .line 319
    .line 320
    const/16 v3, 0xa

    .line 321
    .line 322
    const/4 v14, 0x0

    .line 323
    goto :goto_7

    .line 324
    :cond_c
    move-object v14, v4

    .line 325
    move-object/from16 v20, v5

    .line 326
    .line 327
    move/from16 v18, v6

    .line 328
    .line 329
    instance-of v0, v12, LJ7/V;

    .line 330
    .line 331
    if-eqz v0, :cond_d

    .line 332
    .line 333
    move-object v0, v12

    .line 334
    check-cast v0, LJ7/V;

    .line 335
    .line 336
    goto :goto_9

    .line 337
    :cond_d
    const/4 v0, 0x0

    .line 338
    :goto_9
    if-eqz v0, :cond_e

    .line 339
    .line 340
    invoke-static {v0}, LW7/c;->a(LJ7/V;)Z

    .line 341
    .line 342
    .line 343
    move-result v0

    .line 344
    if-ne v0, v7, :cond_e

    .line 345
    .line 346
    sget-object v0, LS7/b;->FIELD:LS7/b;

    .line 347
    .line 348
    :goto_a
    move-object v5, v0

    .line 349
    goto :goto_b

    .line 350
    :cond_e
    sget-object v0, LS7/b;->METHOD_RETURN_TYPE:LS7/b;

    .line 351
    .line 352
    goto :goto_a

    .line 353
    :goto_b
    if-eqz v16, :cond_f

    .line 354
    .line 355
    invoke-virtual/range {v16 .. v16}, La8/k;->b()La8/q;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    move-object v6, v0

    .line 360
    goto :goto_c

    .line 361
    :cond_f
    const/4 v6, 0x0

    .line 362
    :goto_c
    sget-object v8, La8/l$c;->e:La8/l$c;

    .line 363
    .line 364
    const/16 v16, 0x20

    .line 365
    .line 366
    const/16 v17, 0x0

    .line 367
    .line 368
    const/4 v3, 0x1

    .line 369
    const/4 v7, 0x0

    .line 370
    move-object/from16 v0, p0

    .line 371
    .line 372
    move-object/from16 v1, p1

    .line 373
    .line 374
    move-object v2, v10

    .line 375
    move-object v4, v9

    .line 376
    move/from16 v9, v16

    .line 377
    .line 378
    move-object/from16 v10, v17

    .line 379
    .line 380
    invoke-static/range {v0 .. v10}, La8/l;->d(La8/l;LJ7/b;LK7/a;ZLV7/g;LS7/b;La8/q;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)LA8/G;

    .line 381
    .line 382
    .line 383
    move-result-object v0

    .line 384
    invoke-interface {v13}, LJ7/a;->getReturnType()LA8/G;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    invoke-static {v1}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 389
    .line 390
    .line 391
    invoke-virtual {v11, v1}, La8/l;->a(LA8/G;)Z

    .line 392
    .line 393
    .line 394
    move-result v1

    .line 395
    const-string v2, "getType(...)"

    .line 396
    .line 397
    if-nez v1, :cond_14

    .line 398
    .line 399
    invoke-interface {v13}, LJ7/a;->e0()LJ7/Y;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    if-eqz v1, :cond_10

    .line 404
    .line 405
    invoke-interface {v1}, LJ7/j0;->getType()LA8/G;

    .line 406
    .line 407
    .line 408
    move-result-object v1

    .line 409
    if-eqz v1, :cond_10

    .line 410
    .line 411
    invoke-virtual {v11, v1}, La8/l;->a(LA8/G;)Z

    .line 412
    .line 413
    .line 414
    move-result v1

    .line 415
    if-nez v1, :cond_14

    .line 416
    .line 417
    :cond_10
    invoke-interface {v13}, LJ7/a;->i()Ljava/util/List;

    .line 418
    .line 419
    .line 420
    move-result-object v1

    .line 421
    move-object/from16 v3, v20

    .line 422
    .line 423
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    instance-of v3, v1, Ljava/util/Collection;

    .line 427
    .line 428
    if-eqz v3, :cond_11

    .line 429
    .line 430
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 431
    .line 432
    .line 433
    move-result v3

    .line 434
    if-eqz v3, :cond_11

    .line 435
    .line 436
    goto :goto_d

    .line 437
    :cond_11
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 438
    .line 439
    .line 440
    move-result-object v1

    .line 441
    :cond_12
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 442
    .line 443
    .line 444
    move-result v3

    .line 445
    if-eqz v3, :cond_13

    .line 446
    .line 447
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 448
    .line 449
    .line 450
    move-result-object v3

    .line 451
    check-cast v3, LJ7/k0;

    .line 452
    .line 453
    invoke-interface {v3}, LJ7/j0;->getType()LA8/G;

    .line 454
    .line 455
    .line 456
    move-result-object v3

    .line 457
    invoke-static {v3, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 458
    .line 459
    .line 460
    invoke-virtual {v11, v3}, La8/l;->a(LA8/G;)Z

    .line 461
    .line 462
    .line 463
    move-result v3

    .line 464
    if-eqz v3, :cond_12

    .line 465
    .line 466
    goto :goto_e

    .line 467
    :cond_13
    :goto_d
    const/4 v1, 0x0

    .line 468
    goto :goto_f

    .line 469
    :cond_14
    :goto_e
    invoke-static {}, Lp8/d;->a()LJ7/a$a;

    .line 470
    .line 471
    .line 472
    move-result-object v1

    .line 473
    new-instance v3, LS7/j;

    .line 474
    .line 475
    invoke-direct {v3, v12}, LS7/j;-><init>(LJ7/m;)V

    .line 476
    .line 477
    .line 478
    invoke-static {v1, v3}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 479
    .line 480
    .line 481
    move-result-object v1

    .line 482
    :goto_f
    if-nez v15, :cond_19

    .line 483
    .line 484
    if-nez v0, :cond_19

    .line 485
    .line 486
    invoke-interface {v14}, Ljava/util/Collection;->isEmpty()Z

    .line 487
    .line 488
    .line 489
    move-result v3

    .line 490
    if-eqz v3, :cond_15

    .line 491
    .line 492
    goto :goto_10

    .line 493
    :cond_15
    invoke-interface {v14}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 494
    .line 495
    .line 496
    move-result-object v3

    .line 497
    :cond_16
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 498
    .line 499
    .line 500
    move-result v4

    .line 501
    if-eqz v4, :cond_17

    .line 502
    .line 503
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 504
    .line 505
    .line 506
    move-result-object v4

    .line 507
    check-cast v4, LA8/G;

    .line 508
    .line 509
    if-eqz v4, :cond_16

    .line 510
    .line 511
    goto :goto_11

    .line 512
    :cond_17
    :goto_10
    if-eqz v1, :cond_18

    .line 513
    .line 514
    goto :goto_11

    .line 515
    :cond_18
    return-object v12

    .line 516
    :cond_19
    :goto_11
    if-nez v15, :cond_1b

    .line 517
    .line 518
    invoke-interface {v13}, LJ7/a;->e0()LJ7/Y;

    .line 519
    .line 520
    .line 521
    move-result-object v3

    .line 522
    if-eqz v3, :cond_1a

    .line 523
    .line 524
    invoke-interface {v3}, LJ7/j0;->getType()LA8/G;

    .line 525
    .line 526
    .line 527
    move-result-object v3

    .line 528
    move-object v15, v3

    .line 529
    goto :goto_12

    .line 530
    :cond_1a
    const/4 v15, 0x0

    .line 531
    :cond_1b
    :goto_12
    new-instance v3, Ljava/util/ArrayList;

    .line 532
    .line 533
    const/16 v4, 0xa

    .line 534
    .line 535
    invoke-static {v14, v4}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 536
    .line 537
    .line 538
    move-result v4

    .line 539
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 540
    .line 541
    .line 542
    invoke-interface {v14}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 543
    .line 544
    .line 545
    move-result-object v4

    .line 546
    move/from16 v6, v18

    .line 547
    .line 548
    :goto_13
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 549
    .line 550
    .line 551
    move-result v5

    .line 552
    if-eqz v5, :cond_1e

    .line 553
    .line 554
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 555
    .line 556
    .line 557
    move-result-object v5

    .line 558
    add-int/lit8 v7, v6, 0x1

    .line 559
    .line 560
    if-gez v6, :cond_1c

    .line 561
    .line 562
    invoke-static {}, Lf7/q;->w()V

    .line 563
    .line 564
    .line 565
    :cond_1c
    check-cast v5, LA8/G;

    .line 566
    .line 567
    if-nez v5, :cond_1d

    .line 568
    .line 569
    invoke-interface {v13}, LJ7/a;->i()Ljava/util/List;

    .line 570
    .line 571
    .line 572
    move-result-object v5

    .line 573
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 574
    .line 575
    .line 576
    move-result-object v5

    .line 577
    check-cast v5, LJ7/k0;

    .line 578
    .line 579
    invoke-interface {v5}, LJ7/j0;->getType()LA8/G;

    .line 580
    .line 581
    .line 582
    move-result-object v5

    .line 583
    invoke-static {v5, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 584
    .line 585
    .line 586
    :cond_1d
    invoke-interface {v3, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 587
    .line 588
    .line 589
    move v6, v7

    .line 590
    goto :goto_13

    .line 591
    :cond_1e
    if-nez v0, :cond_1f

    .line 592
    .line 593
    invoke-interface {v13}, LJ7/a;->getReturnType()LA8/G;

    .line 594
    .line 595
    .line 596
    move-result-object v0

    .line 597
    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 598
    .line 599
    .line 600
    :cond_1f
    invoke-interface {v13, v15, v3, v0, v1}, LU7/a;->F(LA8/G;Ljava/util/List;LA8/G;Le7/n;)LU7/a;

    .line 601
    .line 602
    .line 603
    move-result-object v0

    .line 604
    const-string v1, "null cannot be cast to non-null type D of org.jetbrains.kotlin.load.java.typeEnhancement.SignatureEnhancement.enhanceSignature"

    .line 605
    .line 606
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 607
    .line 608
    .line 609
    return-object v0
.end method

.method public final g(LV7/g;Ljava/util/Collection;)Ljava/util/Collection;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<D::",
            "LJ7/b;",
            ">(",
            "LV7/g;",
            "Ljava/util/Collection<",
            "+TD;>;)",
            "Ljava/util/Collection<",
            "TD;>;"
        }
    .end annotation

    .line 1
    const-string v0, "c"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "platformSignatures"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    const/16 v1, 0xa

    .line 14
    .line 15
    invoke-static {p2, v1}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, LJ7/b;

    .line 37
    .line 38
    invoke-virtual {p0, v1, p1}, La8/l;->f(LJ7/b;LV7/g;)LJ7/b;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    return-object v0
.end method

.method public final h(LA8/G;LV7/g;)LA8/G;
    .locals 9

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, La8/n;

    .line 12
    .line 13
    sget-object v5, LS7/b;->TYPE_USE:LS7/b;

    .line 14
    .line 15
    const/4 v6, 0x1

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    move-object v1, v0

    .line 19
    move-object v4, p2

    .line 20
    invoke-direct/range {v1 .. v6}, La8/n;-><init>(LK7/a;ZLV7/g;LS7/b;Z)V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    const/16 v7, 0xc

    .line 28
    .line 29
    const/4 v8, 0x0

    .line 30
    const/4 v5, 0x0

    .line 31
    const/4 v6, 0x0

    .line 32
    move-object v1, p0

    .line 33
    move-object v2, v0

    .line 34
    move-object v3, p1

    .line 35
    invoke-static/range {v1 .. v8}, La8/l;->e(La8/l;La8/n;LA8/G;Ljava/util/List;La8/q;ZILjava/lang/Object;)LA8/G;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    if-nez p2, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move-object p1, p2

    .line 43
    :goto_0
    return-object p1
.end method

.method public final i(LJ7/g0;Ljava/util/List;LV7/g;)Ljava/util/List;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ7/g0;",
            "Ljava/util/List<",
            "+",
            "LA8/G;",
            ">;",
            "LV7/g;",
            ")",
            "Ljava/util/List<",
            "LA8/G;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "typeParameter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "bounds"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "context"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    .line 18
    const/16 v1, 0xa

    .line 19
    .line 20
    invoke-static {p2, v1}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, LA8/G;

    .line 42
    .line 43
    sget-object v2, La8/l$e;->e:La8/l$e;

    .line 44
    .line 45
    invoke-static {v1, v2}, LF8/a;->b(LA8/G;Lkotlin/jvm/functions/Function1;)Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_0

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_0
    new-instance v11, La8/n;

    .line 53
    .line 54
    sget-object v7, LS7/b;->TYPE_PARAMETER_BOUNDS:LS7/b;

    .line 55
    .line 56
    const/16 v9, 0x10

    .line 57
    .line 58
    const/4 v10, 0x0

    .line 59
    const/4 v5, 0x0

    .line 60
    const/4 v8, 0x0

    .line 61
    move-object v3, v11

    .line 62
    move-object v4, p1

    .line 63
    move-object v6, p3

    .line 64
    invoke-direct/range {v3 .. v10}, La8/n;-><init>(LK7/a;ZLV7/g;LS7/b;ZILkotlin/jvm/internal/h;)V

    .line 65
    .line 66
    .line 67
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    const/16 v8, 0xc

    .line 72
    .line 73
    const/4 v9, 0x0

    .line 74
    const/4 v6, 0x0

    .line 75
    const/4 v7, 0x0

    .line 76
    move-object v2, p0

    .line 77
    move-object v4, v1

    .line 78
    invoke-static/range {v2 .. v9}, La8/l;->e(La8/l;La8/n;LA8/G;Ljava/util/List;La8/q;ZILjava/lang/Object;)LA8/G;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    if-nez v2, :cond_1

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_1
    move-object v1, v2

    .line 86
    :goto_1
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_2
    return-object v0
.end method

.method public final j(LJ7/b;LJ7/k0;LV7/g;La8/q;ZLkotlin/jvm/functions/Function1;)LA8/G;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ7/b;",
            "LJ7/k0;",
            "LV7/g;",
            "La8/q;",
            "Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LJ7/b;",
            "+",
            "LA8/G;",
            ">;)",
            "LA8/G;"
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    invoke-interface {p2}, LK7/a;->getAnnotations()LK7/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p3, v0}, LV7/a;->h(LV7/g;LK7/g;)LV7/g;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move-object v4, v0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    move-object v4, p3

    .line 17
    :goto_1
    sget-object v5, LS7/b;->VALUE_PARAMETER:LS7/b;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    move-object v0, p0

    .line 21
    move-object v1, p1

    .line 22
    move-object v2, p2

    .line 23
    move-object v6, p4

    .line 24
    move v7, p5

    .line 25
    move-object v8, p6

    .line 26
    invoke-virtual/range {v0 .. v8}, La8/l;->b(LJ7/b;LK7/a;ZLV7/g;LS7/b;La8/q;ZLkotlin/jvm/functions/Function1;)LA8/G;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    return-object v0
.end method

.method public final k(LJ7/b;LV7/g;)LK7/g;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<D::",
            "LJ7/b;",
            ">(TD;",
            "LV7/g;",
            ")",
            "LK7/g;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, LJ7/s;->a(LJ7/m;)LJ7/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p1}, LK7/a;->getAnnotations()LK7/g;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    instance-of v1, v0, LW7/f;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    check-cast v0, LW7/f;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    move-object v0, v2

    .line 21
    :goto_0
    if-eqz v0, :cond_2

    .line 22
    .line 23
    invoke-virtual {v0}, LW7/f;->N0()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    :cond_2
    if-eqz v2, :cond_5

    .line 28
    .line 29
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_3

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_3
    new-instance v0, Ljava/util/ArrayList;

    .line 37
    .line 38
    const/16 v1, 0xa

    .line 39
    .line 40
    invoke-static {v2, v1}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 45
    .line 46
    .line 47
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_4

    .line 56
    .line 57
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    check-cast v2, LZ7/a;

    .line 62
    .line 63
    new-instance v3, LW7/e;

    .line 64
    .line 65
    const/4 v4, 0x1

    .line 66
    invoke-direct {v3, p2, v2, v4}, LW7/e;-><init>(LV7/g;LZ7/a;Z)V

    .line 67
    .line 68
    .line 69
    invoke-interface {v0, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_4
    sget-object p2, LK7/g;->a:LK7/g$a;

    .line 74
    .line 75
    invoke-interface {p1}, LK7/a;->getAnnotations()LK7/g;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-static {p1, v0}, Lf7/q;->F0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p2, p1}, LK7/g$a;->a(Ljava/util/List;)LK7/g;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    return-object p1

    .line 88
    :cond_5
    :goto_2
    invoke-interface {p1}, LK7/a;->getAnnotations()LK7/g;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    return-object p1
.end method
