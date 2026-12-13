.class public LS4/L;
.super Ljava/lang/Object;
.source "ShapeStrokeParser.java"


# static fields
.field public static final a:LT4/c$a;

.field public static final b:LT4/c$a;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    const-string v7, "hd"

    .line 2
    .line 3
    const-string v8, "d"

    .line 4
    .line 5
    const-string v0, "nm"

    .line 6
    .line 7
    const-string v1, "c"

    .line 8
    .line 9
    const-string v2, "w"

    .line 10
    .line 11
    const-string v3, "o"

    .line 12
    .line 13
    const-string v4, "lc"

    .line 14
    .line 15
    const-string v5, "lj"

    .line 16
    .line 17
    const-string v6, "ml"

    .line 18
    .line 19
    filled-new-array/range {v0 .. v8}, [Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, LT4/c$a;->a([Ljava/lang/String;)LT4/c$a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, LS4/L;->a:LT4/c$a;

    .line 28
    .line 29
    const-string v0, "n"

    .line 30
    .line 31
    const-string v1, "v"

    .line 32
    .line 33
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {v0}, LT4/c$a;->a([Ljava/lang/String;)LT4/c$a;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, LS4/L;->b:LT4/c$a;

    .line 42
    .line 43
    return-void
.end method

.method public static a(LT4/c;Lcom/airbnb/lottie/h;)LP4/r;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v3, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    move v10, v2

    .line 11
    move v11, v4

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v7, 0x0

    .line 16
    const/4 v8, 0x0

    .line 17
    const/4 v9, 0x0

    .line 18
    const/4 v12, 0x0

    .line 19
    :cond_0
    :goto_0
    invoke-virtual/range {p0 .. p0}, LT4/c;->o()Z

    .line 20
    .line 21
    .line 22
    move-result v13

    .line 23
    if-eqz v13, :cond_8

    .line 24
    .line 25
    sget-object v13, LS4/L;->a:LT4/c$a;

    .line 26
    .line 27
    invoke-virtual {v0, v13}, LT4/c;->S(LT4/c$a;)I

    .line 28
    .line 29
    .line 30
    move-result v13

    .line 31
    const/4 v14, 0x1

    .line 32
    packed-switch v13, :pswitch_data_0

    .line 33
    .line 34
    .line 35
    invoke-virtual/range {p0 .. p0}, LT4/c;->w()V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :pswitch_0
    invoke-virtual/range {p0 .. p0}, LT4/c;->i()V

    .line 40
    .line 41
    .line 42
    :goto_1
    invoke-virtual/range {p0 .. p0}, LT4/c;->o()Z

    .line 43
    .line 44
    .line 45
    move-result v13

    .line 46
    if-eqz v13, :cond_7

    .line 47
    .line 48
    invoke-virtual/range {p0 .. p0}, LT4/c;->l()V

    .line 49
    .line 50
    .line 51
    const/4 v13, 0x0

    .line 52
    const/4 v15, 0x0

    .line 53
    :goto_2
    invoke-virtual/range {p0 .. p0}, LT4/c;->o()Z

    .line 54
    .line 55
    .line 56
    move-result v16

    .line 57
    if-eqz v16, :cond_3

    .line 58
    .line 59
    sget-object v1, LS4/L;->b:LT4/c$a;

    .line 60
    .line 61
    invoke-virtual {v0, v1}, LT4/c;->S(LT4/c$a;)I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_2

    .line 66
    .line 67
    if-eq v1, v14, :cond_1

    .line 68
    .line 69
    invoke-virtual/range {p0 .. p0}, LT4/c;->T()V

    .line 70
    .line 71
    .line 72
    invoke-virtual/range {p0 .. p0}, LT4/c;->w()V

    .line 73
    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_1
    invoke-static/range {p0 .. p1}, LS4/d;->e(LT4/c;Lcom/airbnb/lottie/h;)LO4/b;

    .line 77
    .line 78
    .line 79
    move-result-object v15

    .line 80
    goto :goto_2

    .line 81
    :cond_2
    invoke-virtual/range {p0 .. p0}, LT4/c;->q()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v13

    .line 85
    goto :goto_2

    .line 86
    :cond_3
    invoke-virtual/range {p0 .. p0}, LT4/c;->j()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v13}, Ljava/lang/String;->hashCode()I

    .line 90
    .line 91
    .line 92
    invoke-virtual {v13}, Ljava/lang/String;->hashCode()I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    const/16 v17, -0x1

    .line 97
    .line 98
    sparse-switch v1, :sswitch_data_0

    .line 99
    .line 100
    .line 101
    goto :goto_3

    .line 102
    :sswitch_0
    const-string v1, "o"

    .line 103
    .line 104
    invoke-virtual {v13, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-nez v1, :cond_4

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_4
    const/16 v17, 0x2

    .line 112
    .line 113
    goto :goto_3

    .line 114
    :sswitch_1
    const-string v1, "g"

    .line 115
    .line 116
    invoke-virtual {v13, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-nez v1, :cond_5

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_5
    move/from16 v17, v14

    .line 124
    .line 125
    goto :goto_3

    .line 126
    :sswitch_2
    const-string v1, "d"

    .line 127
    .line 128
    invoke-virtual {v13, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    if-nez v1, :cond_6

    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_6
    move/from16 v17, v4

    .line 136
    .line 137
    :goto_3
    packed-switch v17, :pswitch_data_1

    .line 138
    .line 139
    .line 140
    move-object/from16 v1, p1

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :pswitch_1
    move-object/from16 v1, p1

    .line 144
    .line 145
    move-object v5, v15

    .line 146
    goto :goto_1

    .line 147
    :pswitch_2
    move-object/from16 v1, p1

    .line 148
    .line 149
    invoke-virtual {v1, v14}, Lcom/airbnb/lottie/h;->u(Z)V

    .line 150
    .line 151
    .line 152
    invoke-interface {v3, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_7
    move-object/from16 v1, p1

    .line 157
    .line 158
    invoke-virtual/range {p0 .. p0}, LT4/c;->m()V

    .line 159
    .line 160
    .line 161
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 162
    .line 163
    .line 164
    move-result v13

    .line 165
    if-ne v13, v14, :cond_0

    .line 166
    .line 167
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v13

    .line 171
    check-cast v13, LO4/b;

    .line 172
    .line 173
    invoke-interface {v3, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    goto/16 :goto_0

    .line 177
    .line 178
    :pswitch_3
    move-object/from16 v1, p1

    .line 179
    .line 180
    invoke-virtual/range {p0 .. p0}, LT4/c;->u()Z

    .line 181
    .line 182
    .line 183
    move-result v11

    .line 184
    goto/16 :goto_0

    .line 185
    .line 186
    :pswitch_4
    move-object/from16 v1, p1

    .line 187
    .line 188
    invoke-virtual/range {p0 .. p0}, LT4/c;->O()D

    .line 189
    .line 190
    .line 191
    move-result-wide v13

    .line 192
    double-to-float v10, v13

    .line 193
    goto/16 :goto_0

    .line 194
    .line 195
    :pswitch_5
    move-object/from16 v1, p1

    .line 196
    .line 197
    invoke-static {}, LP4/r$c;->values()[LP4/r$c;

    .line 198
    .line 199
    .line 200
    move-result-object v9

    .line 201
    invoke-virtual/range {p0 .. p0}, LT4/c;->e0()I

    .line 202
    .line 203
    .line 204
    move-result v13

    .line 205
    sub-int/2addr v13, v14

    .line 206
    aget-object v9, v9, v13

    .line 207
    .line 208
    goto/16 :goto_0

    .line 209
    .line 210
    :pswitch_6
    move-object/from16 v1, p1

    .line 211
    .line 212
    invoke-static {}, LP4/r$b;->values()[LP4/r$b;

    .line 213
    .line 214
    .line 215
    move-result-object v8

    .line 216
    invoke-virtual/range {p0 .. p0}, LT4/c;->e0()I

    .line 217
    .line 218
    .line 219
    move-result v13

    .line 220
    sub-int/2addr v13, v14

    .line 221
    aget-object v8, v8, v13

    .line 222
    .line 223
    goto/16 :goto_0

    .line 224
    .line 225
    :pswitch_7
    move-object/from16 v1, p1

    .line 226
    .line 227
    invoke-static/range {p0 .. p1}, LS4/d;->h(LT4/c;Lcom/airbnb/lottie/h;)LO4/d;

    .line 228
    .line 229
    .line 230
    move-result-object v12

    .line 231
    goto/16 :goto_0

    .line 232
    .line 233
    :pswitch_8
    move-object/from16 v1, p1

    .line 234
    .line 235
    invoke-static/range {p0 .. p1}, LS4/d;->e(LT4/c;Lcom/airbnb/lottie/h;)LO4/b;

    .line 236
    .line 237
    .line 238
    move-result-object v7

    .line 239
    goto/16 :goto_0

    .line 240
    .line 241
    :pswitch_9
    move-object/from16 v1, p1

    .line 242
    .line 243
    invoke-static/range {p0 .. p1}, LS4/d;->c(LT4/c;Lcom/airbnb/lottie/h;)LO4/a;

    .line 244
    .line 245
    .line 246
    move-result-object v6

    .line 247
    goto/16 :goto_0

    .line 248
    .line 249
    :pswitch_a
    move-object/from16 v1, p1

    .line 250
    .line 251
    invoke-virtual/range {p0 .. p0}, LT4/c;->q()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v2

    .line 255
    goto/16 :goto_0

    .line 256
    .line 257
    :cond_8
    if-nez v12, :cond_9

    .line 258
    .line 259
    new-instance v0, LO4/d;

    .line 260
    .line 261
    new-instance v1, LV4/a;

    .line 262
    .line 263
    const/16 v4, 0x64

    .line 264
    .line 265
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 266
    .line 267
    .line 268
    move-result-object v4

    .line 269
    invoke-direct {v1, v4}, LV4/a;-><init>(Ljava/lang/Object;)V

    .line 270
    .line 271
    .line 272
    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    invoke-direct {v0, v1}, LO4/d;-><init>(Ljava/util/List;)V

    .line 277
    .line 278
    .line 279
    move-object v12, v0

    .line 280
    :cond_9
    new-instance v13, LP4/r;

    .line 281
    .line 282
    move-object v0, v13

    .line 283
    move-object v1, v2

    .line 284
    move-object v2, v5

    .line 285
    move-object v4, v6

    .line 286
    move-object v5, v12

    .line 287
    move-object v6, v7

    .line 288
    move-object v7, v8

    .line 289
    move-object v8, v9

    .line 290
    move v9, v10

    .line 291
    move v10, v11

    .line 292
    invoke-direct/range {v0 .. v10}, LP4/r;-><init>(Ljava/lang/String;LO4/b;Ljava/util/List;LO4/a;LO4/d;LO4/b;LP4/r$b;LP4/r$c;FZ)V

    .line 293
    .line 294
    .line 295
    return-object v13

    .line 296
    nop

    .line 297
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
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
    :sswitch_data_0
    .sparse-switch
        0x64 -> :sswitch_2
        0x67 -> :sswitch_1
        0x6f -> :sswitch_0
    .end sparse-switch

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
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_2
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method
