.class public final LJ7/k;
.super Ljava/lang/Object;
.source "NewCapturedType.kt"


# direct methods
.method public static final a(LI7/w0;LM7/b;)Ljava/util/List;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI7/w0;",
            "LM7/b;",
            ")",
            "Ljava/util/List<",
            "LI7/l0;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI7/G;->H0()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, LI7/G;->J0()LI7/h0;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, LI7/h0;->getParameters()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x0

    .line 22
    if-eq v0, v1, :cond_0

    .line 23
    .line 24
    return-object v2

    .line 25
    :cond_0
    invoke-virtual {p0}, LI7/G;->H0()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    instance-of v1, v0, Ljava/util/Collection;

    .line 30
    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    goto/16 :goto_6

    .line 40
    .line 41
    :cond_1
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-eqz v3, :cond_a

    .line 50
    .line 51
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    check-cast v3, LI7/l0;

    .line 56
    .line 57
    invoke-interface {v3}, LI7/l0;->a()LI7/x0;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    sget-object v4, LI7/x0;->INVARIANT:LI7/x0;

    .line 62
    .line 63
    if-ne v3, v4, :cond_2

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    invoke-virtual {p0}, LI7/G;->J0()LI7/h0;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-interface {v1}, LI7/h0;->getParameters()Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    const-string v3, "getParameters(...)"

    .line 75
    .line 76
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-static {v0, v1}, Ln6/q;->h1(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    new-instance v3, Ljava/util/ArrayList;

    .line 84
    .line 85
    const/16 v4, 0xa

    .line 86
    .line 87
    invoke-static {v1, v4}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 92
    .line 93
    .line 94
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    if-eqz v4, :cond_5

    .line 103
    .line 104
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    check-cast v4, Lm6/n;

    .line 109
    .line 110
    invoke-virtual {v4}, Lm6/n;->a()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    check-cast v5, LI7/l0;

    .line 115
    .line 116
    invoke-virtual {v4}, Lm6/n;->b()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    check-cast v4, LR6/g0;

    .line 121
    .line 122
    invoke-interface {v5}, LI7/l0;->a()LI7/x0;

    .line 123
    .line 124
    .line 125
    move-result-object v6

    .line 126
    sget-object v7, LI7/x0;->INVARIANT:LI7/x0;

    .line 127
    .line 128
    if-ne v6, v7, :cond_3

    .line 129
    .line 130
    goto :goto_3

    .line 131
    :cond_3
    invoke-interface {v5}, LI7/l0;->b()Z

    .line 132
    .line 133
    .line 134
    move-result v6

    .line 135
    if-nez v6, :cond_4

    .line 136
    .line 137
    invoke-interface {v5}, LI7/l0;->a()LI7/x0;

    .line 138
    .line 139
    .line 140
    move-result-object v6

    .line 141
    sget-object v7, LI7/x0;->IN_VARIANCE:LI7/x0;

    .line 142
    .line 143
    if-ne v6, v7, :cond_4

    .line 144
    .line 145
    invoke-interface {v5}, LI7/l0;->getType()LI7/G;

    .line 146
    .line 147
    .line 148
    move-result-object v6

    .line 149
    invoke-virtual {v6}, LI7/G;->M0()LI7/w0;

    .line 150
    .line 151
    .line 152
    move-result-object v6

    .line 153
    goto :goto_2

    .line 154
    :cond_4
    move-object v6, v2

    .line 155
    :goto_2
    new-instance v7, LJ7/i;

    .line 156
    .line 157
    invoke-static {v4}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    invoke-direct {v7, p1, v6, v5, v4}, LJ7/i;-><init>(LM7/b;LI7/w0;LI7/l0;LR6/g0;)V

    .line 161
    .line 162
    .line 163
    invoke-static {v7}, LN7/a;->a(LI7/G;)LI7/l0;

    .line 164
    .line 165
    .line 166
    move-result-object v5

    .line 167
    :goto_3
    invoke-interface {v3, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    goto :goto_1

    .line 171
    :cond_5
    sget-object p1, LI7/i0;->c:LI7/i0$a;

    .line 172
    .line 173
    invoke-virtual {p0}, LI7/G;->J0()LI7/h0;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-virtual {p1, v1, v3}, LI7/i0$a;->b(LI7/h0;Ljava/util/List;)LI7/o0;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    invoke-virtual {p1}, LI7/o0;->c()LI7/q0;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 186
    .line 187
    .line 188
    move-result v1

    .line 189
    const/4 v2, 0x0

    .line 190
    :goto_4
    if-ge v2, v1, :cond_9

    .line 191
    .line 192
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v4

    .line 196
    check-cast v4, LI7/l0;

    .line 197
    .line 198
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v5

    .line 202
    check-cast v5, LI7/l0;

    .line 203
    .line 204
    invoke-interface {v4}, LI7/l0;->a()LI7/x0;

    .line 205
    .line 206
    .line 207
    move-result-object v6

    .line 208
    sget-object v7, LI7/x0;->INVARIANT:LI7/x0;

    .line 209
    .line 210
    if-eq v6, v7, :cond_8

    .line 211
    .line 212
    invoke-virtual {p0}, LI7/G;->J0()LI7/h0;

    .line 213
    .line 214
    .line 215
    move-result-object v6

    .line 216
    invoke-interface {v6}, LI7/h0;->getParameters()Ljava/util/List;

    .line 217
    .line 218
    .line 219
    move-result-object v6

    .line 220
    invoke-interface {v6, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v6

    .line 224
    check-cast v6, LR6/g0;

    .line 225
    .line 226
    invoke-interface {v6}, LR6/g0;->getUpperBounds()Ljava/util/List;

    .line 227
    .line 228
    .line 229
    move-result-object v6

    .line 230
    const-string v7, "getUpperBounds(...)"

    .line 231
    .line 232
    invoke-static {v6, v7}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    new-instance v7, Ljava/util/ArrayList;

    .line 236
    .line 237
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 238
    .line 239
    .line 240
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 241
    .line 242
    .line 243
    move-result-object v6

    .line 244
    :goto_5
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 245
    .line 246
    .line 247
    move-result v8

    .line 248
    if-eqz v8, :cond_6

    .line 249
    .line 250
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v8

    .line 254
    check-cast v8, LI7/G;

    .line 255
    .line 256
    sget-object v9, LJ7/f$a;->a:LJ7/f$a;

    .line 257
    .line 258
    sget-object v10, LI7/x0;->INVARIANT:LI7/x0;

    .line 259
    .line 260
    invoke-virtual {p1, v8, v10}, LI7/q0;->n(LI7/G;LI7/x0;)LI7/G;

    .line 261
    .line 262
    .line 263
    move-result-object v8

    .line 264
    invoke-virtual {v8}, LI7/G;->M0()LI7/w0;

    .line 265
    .line 266
    .line 267
    move-result-object v8

    .line 268
    invoke-virtual {v9, v8}, LJ7/f;->b(LM7/i;)LI7/w0;

    .line 269
    .line 270
    .line 271
    move-result-object v8

    .line 272
    invoke-interface {v7, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    goto :goto_5

    .line 276
    :cond_6
    invoke-interface {v4}, LI7/l0;->b()Z

    .line 277
    .line 278
    .line 279
    move-result v6

    .line 280
    if-nez v6, :cond_7

    .line 281
    .line 282
    invoke-interface {v4}, LI7/l0;->a()LI7/x0;

    .line 283
    .line 284
    .line 285
    move-result-object v6

    .line 286
    sget-object v8, LI7/x0;->OUT_VARIANCE:LI7/x0;

    .line 287
    .line 288
    if-ne v6, v8, :cond_7

    .line 289
    .line 290
    sget-object v6, LJ7/f$a;->a:LJ7/f$a;

    .line 291
    .line 292
    invoke-interface {v4}, LI7/l0;->getType()LI7/G;

    .line 293
    .line 294
    .line 295
    move-result-object v4

    .line 296
    invoke-virtual {v4}, LI7/G;->M0()LI7/w0;

    .line 297
    .line 298
    .line 299
    move-result-object v4

    .line 300
    invoke-virtual {v6, v4}, LJ7/f;->b(LM7/i;)LI7/w0;

    .line 301
    .line 302
    .line 303
    move-result-object v4

    .line 304
    invoke-interface {v7, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 305
    .line 306
    .line 307
    :cond_7
    invoke-interface {v5}, LI7/l0;->getType()LI7/G;

    .line 308
    .line 309
    .line 310
    move-result-object v4

    .line 311
    const-string v5, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType"

    .line 312
    .line 313
    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    check-cast v4, LJ7/i;

    .line 317
    .line 318
    invoke-virtual {v4}, LJ7/i;->T0()LJ7/j;

    .line 319
    .line 320
    .line 321
    move-result-object v4

    .line 322
    invoke-virtual {v4, v7}, LJ7/j;->f(Ljava/util/List;)V

    .line 323
    .line 324
    .line 325
    :cond_8
    add-int/lit8 v2, v2, 0x1

    .line 326
    .line 327
    goto/16 :goto_4

    .line 328
    .line 329
    :cond_9
    return-object v3

    .line 330
    :cond_a
    :goto_6
    return-object v2
.end method

.method public static final b(LI7/O;LM7/b;)LI7/O;
    .locals 1

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "status"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, p1}, LJ7/k;->a(LI7/w0;LM7/b;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-static {p0, p1}, LJ7/k;->c(LI7/w0;Ljava/util/List;)LI7/O;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    :goto_0
    return-object p0
.end method

.method public static final c(LI7/w0;Ljava/util/List;)LI7/O;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI7/w0;",
            "Ljava/util/List<",
            "+",
            "LI7/l0;",
            ">;)",
            "LI7/O;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LI7/G;->I0()LI7/d0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LI7/G;->J0()LI7/h0;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, LI7/G;->K0()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    const/16 v5, 0x10

    .line 14
    .line 15
    const/4 v6, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    move-object v2, p1

    .line 18
    invoke-static/range {v0 .. v6}, LI7/H;->j(LI7/d0;LI7/h0;Ljava/util/List;ZLJ7/g;ILjava/lang/Object;)LI7/O;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
