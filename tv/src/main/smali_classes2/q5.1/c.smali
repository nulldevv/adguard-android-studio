.class public final Lq5/c;
.super Ljava/lang/Object;
.source "Encoder.java"


# static fields
.field public static final a:[I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x21

    .line 2
    .line 3
    new-array v0, v0, [I

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq5/c;->a:[I

    .line 9
    .line 10
    return-void

    .line 11
    :array_0
    .array-data 4
        0x4
        0x6
        0x6
        0x8
        0x8
        0x8
        0x8
        0x8
        0x8
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xc
        0xc
        0xc
        0xc
        0xc
        0xc
        0xc
        0xc
        0xc
        0xc
    .end array-data
.end method

.method public static a(Lr5/a;II)[I
    .locals 7

    .line 1
    new-array p2, p2, [I

    .line 2
    .line 3
    invoke-virtual {p0}, Lr5/a;->g()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    div-int/2addr v0, p1

    .line 8
    const/4 v1, 0x0

    .line 9
    move v2, v1

    .line 10
    :goto_0
    if-ge v2, v0, :cond_2

    .line 11
    .line 12
    move v3, v1

    .line 13
    move v4, v3

    .line 14
    :goto_1
    if-ge v3, p1, :cond_1

    .line 15
    .line 16
    mul-int v5, v2, p1

    .line 17
    .line 18
    add-int/2addr v5, v3

    .line 19
    invoke-virtual {p0, v5}, Lr5/a;->f(I)Z

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    if-eqz v5, :cond_0

    .line 24
    .line 25
    sub-int v5, p1, v3

    .line 26
    .line 27
    const/4 v6, 0x1

    .line 28
    sub-int/2addr v5, v6

    .line 29
    shl-int v5, v6, v5

    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_0
    move v5, v1

    .line 33
    :goto_2
    or-int/2addr v4, v5

    .line 34
    add-int/lit8 v3, v3, 0x1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    aput v4, p2, v2

    .line 38
    .line 39
    add-int/lit8 v2, v2, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    return-object p2
.end method

.method public static b(Lr5/b;II)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    if-ge v0, p2, :cond_1

    .line 3
    .line 4
    sub-int v1, p1, v0

    .line 5
    .line 6
    move v2, v1

    .line 7
    :goto_1
    add-int v3, p1, v0

    .line 8
    .line 9
    if-gt v2, v3, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v2, v1}, Lr5/b;->g(II)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v2, v3}, Lr5/b;->g(II)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v1, v2}, Lr5/b;->g(II)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v3, v2}, Lr5/b;->g(II)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v2, v2, 0x1

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    add-int/lit8 v0, v0, 0x2

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    sub-int v0, p1, p2

    .line 30
    .line 31
    invoke-virtual {p0, v0, v0}, Lr5/b;->g(II)V

    .line 32
    .line 33
    .line 34
    add-int/lit8 v1, v0, 0x1

    .line 35
    .line 36
    invoke-virtual {p0, v1, v0}, Lr5/b;->g(II)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v0, v1}, Lr5/b;->g(II)V

    .line 40
    .line 41
    .line 42
    add-int/2addr p1, p2

    .line 43
    invoke-virtual {p0, p1, v0}, Lr5/b;->g(II)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, p1, v1}, Lr5/b;->g(II)V

    .line 47
    .line 48
    .line 49
    add-int/lit8 p2, p1, -0x1

    .line 50
    .line 51
    invoke-virtual {p0, p1, p2}, Lr5/b;->g(II)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public static c(Lr5/b;ZILr5/a;)V
    .locals 2

    .line 1
    div-int/lit8 p2, p2, 0x2

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p1, :cond_4

    .line 5
    .line 6
    :goto_0
    const/4 p1, 0x7

    .line 7
    if-ge v0, p1, :cond_9

    .line 8
    .line 9
    add-int/lit8 p1, p2, -0x3

    .line 10
    .line 11
    add-int/2addr p1, v0

    .line 12
    invoke-virtual {p3, v0}, Lr5/a;->f(I)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    add-int/lit8 v1, p2, -0x5

    .line 19
    .line 20
    invoke-virtual {p0, p1, v1}, Lr5/b;->g(II)V

    .line 21
    .line 22
    .line 23
    :cond_0
    add-int/lit8 v1, v0, 0x7

    .line 24
    .line 25
    invoke-virtual {p3, v1}, Lr5/a;->f(I)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    add-int/lit8 v1, p2, 0x5

    .line 32
    .line 33
    invoke-virtual {p0, v1, p1}, Lr5/b;->g(II)V

    .line 34
    .line 35
    .line 36
    :cond_1
    rsub-int/lit8 v1, v0, 0x14

    .line 37
    .line 38
    invoke-virtual {p3, v1}, Lr5/a;->f(I)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    add-int/lit8 v1, p2, 0x5

    .line 45
    .line 46
    invoke-virtual {p0, p1, v1}, Lr5/b;->g(II)V

    .line 47
    .line 48
    .line 49
    :cond_2
    rsub-int/lit8 v1, v0, 0x1b

    .line 50
    .line 51
    invoke-virtual {p3, v1}, Lr5/a;->f(I)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_3

    .line 56
    .line 57
    add-int/lit8 v1, p2, -0x5

    .line 58
    .line 59
    invoke-virtual {p0, v1, p1}, Lr5/b;->g(II)V

    .line 60
    .line 61
    .line 62
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_4
    :goto_1
    const/16 p1, 0xa

    .line 66
    .line 67
    if-ge v0, p1, :cond_9

    .line 68
    .line 69
    add-int/lit8 p1, p2, -0x5

    .line 70
    .line 71
    add-int/2addr p1, v0

    .line 72
    div-int/lit8 v1, v0, 0x5

    .line 73
    .line 74
    add-int/2addr p1, v1

    .line 75
    invoke-virtual {p3, v0}, Lr5/a;->f(I)Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_5

    .line 80
    .line 81
    add-int/lit8 v1, p2, -0x7

    .line 82
    .line 83
    invoke-virtual {p0, p1, v1}, Lr5/b;->g(II)V

    .line 84
    .line 85
    .line 86
    :cond_5
    add-int/lit8 v1, v0, 0xa

    .line 87
    .line 88
    invoke-virtual {p3, v1}, Lr5/a;->f(I)Z

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-eqz v1, :cond_6

    .line 93
    .line 94
    add-int/lit8 v1, p2, 0x7

    .line 95
    .line 96
    invoke-virtual {p0, v1, p1}, Lr5/b;->g(II)V

    .line 97
    .line 98
    .line 99
    :cond_6
    rsub-int/lit8 v1, v0, 0x1d

    .line 100
    .line 101
    invoke-virtual {p3, v1}, Lr5/a;->f(I)Z

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    if-eqz v1, :cond_7

    .line 106
    .line 107
    add-int/lit8 v1, p2, 0x7

    .line 108
    .line 109
    invoke-virtual {p0, p1, v1}, Lr5/b;->g(II)V

    .line 110
    .line 111
    .line 112
    :cond_7
    rsub-int/lit8 v1, v0, 0x27

    .line 113
    .line 114
    invoke-virtual {p3, v1}, Lr5/a;->f(I)Z

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    if-eqz v1, :cond_8

    .line 119
    .line 120
    add-int/lit8 v1, p2, -0x7

    .line 121
    .line 122
    invoke-virtual {p0, v1, p1}, Lr5/b;->g(II)V

    .line 123
    .line 124
    .line 125
    :cond_8
    add-int/lit8 v0, v0, 0x1

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_9
    return-void
.end method

.method public static d(Ljava/lang/String;IILjava/nio/charset/Charset;)Lq5/a;
    .locals 1

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    move-object v0, p3

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    sget-object v0, Ljava/nio/charset/StandardCharsets;->ISO_8859_1:Ljava/nio/charset/Charset;

    .line 6
    .line 7
    :goto_0
    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0, p1, p2, p3}, Lq5/c;->e([BIILjava/nio/charset/Charset;)Lq5/a;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static e([BIILjava/nio/charset/Charset;)Lq5/a;
    .locals 19

    .line 1
    new-instance v0, Lq5/d;

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lq5/d;-><init>([BLjava/nio/charset/Charset;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lq5/d;->a()Lr5/a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lr5/a;->g()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    mul-int v1, v1, p1

    .line 19
    .line 20
    div-int/lit8 v1, v1, 0x64

    .line 21
    .line 22
    const/16 v2, 0xb

    .line 23
    .line 24
    add-int/2addr v1, v2

    .line 25
    invoke-virtual {v0}, Lr5/a;->g()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    add-int/2addr v3, v1

    .line 30
    const/16 v4, 0x20

    .line 31
    .line 32
    const/4 v5, 0x4

    .line 33
    const/4 v7, 0x1

    .line 34
    if-eqz p2, :cond_5

    .line 35
    .line 36
    if-gez p2, :cond_0

    .line 37
    .line 38
    move v3, v7

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v3, 0x0

    .line 41
    :goto_0
    invoke-static/range {p2 .. p2}, Ljava/lang/Math;->abs(I)I

    .line 42
    .line 43
    .line 44
    move-result v8

    .line 45
    if-eqz v3, :cond_1

    .line 46
    .line 47
    move v4, v5

    .line 48
    :cond_1
    if-gt v8, v4, :cond_4

    .line 49
    .line 50
    invoke-static {v8, v3}, Lq5/c;->j(IZ)I

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    sget-object v9, Lq5/c;->a:[I

    .line 55
    .line 56
    aget v9, v9, v8

    .line 57
    .line 58
    rem-int v10, v4, v9

    .line 59
    .line 60
    sub-int v10, v4, v10

    .line 61
    .line 62
    invoke-static {v0, v9}, Lq5/c;->i(Lr5/a;I)Lr5/a;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v0}, Lr5/a;->g()I

    .line 67
    .line 68
    .line 69
    move-result v11

    .line 70
    add-int/2addr v11, v1

    .line 71
    const-string v1, "Data to large for user specified layer"

    .line 72
    .line 73
    if-gt v11, v10, :cond_3

    .line 74
    .line 75
    if-eqz v3, :cond_d

    .line 76
    .line 77
    invoke-virtual {v0}, Lr5/a;->g()I

    .line 78
    .line 79
    .line 80
    move-result v10

    .line 81
    mul-int/lit8 v11, v9, 0x40

    .line 82
    .line 83
    if-gt v10, v11, :cond_2

    .line 84
    .line 85
    goto/16 :goto_5

    .line 86
    .line 87
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 88
    .line 89
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw v0

    .line 93
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 94
    .line 95
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    throw v0

    .line 99
    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 100
    .line 101
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    const-string v2, "Illegal value %s for layers"

    .line 110
    .line 111
    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    throw v0

    .line 119
    :cond_5
    const/4 v8, 0x0

    .line 120
    const/4 v9, 0x0

    .line 121
    const/4 v10, 0x0

    .line 122
    :goto_1
    if-gt v9, v4, :cond_1d

    .line 123
    .line 124
    const/4 v11, 0x3

    .line 125
    if-gt v9, v11, :cond_6

    .line 126
    .line 127
    move v11, v7

    .line 128
    goto :goto_2

    .line 129
    :cond_6
    const/4 v11, 0x0

    .line 130
    :goto_2
    if-eqz v11, :cond_7

    .line 131
    .line 132
    add-int/lit8 v12, v9, 0x1

    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_7
    move v12, v9

    .line 136
    :goto_3
    invoke-static {v12, v11}, Lq5/c;->j(IZ)I

    .line 137
    .line 138
    .line 139
    move-result v13

    .line 140
    if-le v3, v13, :cond_9

    .line 141
    .line 142
    :cond_8
    :goto_4
    move v13, v7

    .line 143
    goto/16 :goto_11

    .line 144
    .line 145
    :cond_9
    if-eqz v8, :cond_a

    .line 146
    .line 147
    sget-object v14, Lq5/c;->a:[I

    .line 148
    .line 149
    aget v14, v14, v12

    .line 150
    .line 151
    if-eq v10, v14, :cond_b

    .line 152
    .line 153
    :cond_a
    sget-object v8, Lq5/c;->a:[I

    .line 154
    .line 155
    aget v8, v8, v12

    .line 156
    .line 157
    invoke-static {v0, v8}, Lq5/c;->i(Lr5/a;I)Lr5/a;

    .line 158
    .line 159
    .line 160
    move-result-object v10

    .line 161
    move-object/from16 v18, v10

    .line 162
    .line 163
    move v10, v8

    .line 164
    move-object/from16 v8, v18

    .line 165
    .line 166
    :cond_b
    rem-int v14, v13, v10

    .line 167
    .line 168
    sub-int v14, v13, v14

    .line 169
    .line 170
    if-eqz v11, :cond_c

    .line 171
    .line 172
    invoke-virtual {v8}, Lr5/a;->g()I

    .line 173
    .line 174
    .line 175
    move-result v15

    .line 176
    mul-int/lit8 v2, v10, 0x40

    .line 177
    .line 178
    if-le v15, v2, :cond_c

    .line 179
    .line 180
    goto :goto_4

    .line 181
    :cond_c
    invoke-virtual {v8}, Lr5/a;->g()I

    .line 182
    .line 183
    .line 184
    move-result v2

    .line 185
    add-int/2addr v2, v1

    .line 186
    if-gt v2, v14, :cond_8

    .line 187
    .line 188
    move-object v0, v8

    .line 189
    move v9, v10

    .line 190
    move v3, v11

    .line 191
    move v8, v12

    .line 192
    move v4, v13

    .line 193
    :cond_d
    :goto_5
    invoke-static {v0, v4, v9}, Lq5/c;->f(Lr5/a;II)Lr5/a;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    invoke-virtual {v0}, Lr5/a;->g()I

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    div-int/2addr v0, v9

    .line 202
    invoke-static {v3, v8, v0}, Lq5/c;->g(ZII)Lr5/a;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    if-eqz v3, :cond_e

    .line 207
    .line 208
    const/16 v4, 0xb

    .line 209
    .line 210
    goto :goto_6

    .line 211
    :cond_e
    const/16 v4, 0xe

    .line 212
    .line 213
    :goto_6
    mul-int/lit8 v9, v8, 0x4

    .line 214
    .line 215
    add-int/2addr v4, v9

    .line 216
    new-array v9, v4, [I

    .line 217
    .line 218
    const/4 v10, 0x2

    .line 219
    if-eqz v3, :cond_10

    .line 220
    .line 221
    const/4 v11, 0x0

    .line 222
    :goto_7
    if-ge v11, v4, :cond_f

    .line 223
    .line 224
    aput v11, v9, v11

    .line 225
    .line 226
    add-int/lit8 v11, v11, 0x1

    .line 227
    .line 228
    goto :goto_7

    .line 229
    :cond_f
    move v11, v4

    .line 230
    goto :goto_9

    .line 231
    :cond_10
    add-int/lit8 v11, v4, 0x1

    .line 232
    .line 233
    div-int/lit8 v12, v4, 0x2

    .line 234
    .line 235
    add-int/lit8 v13, v12, -0x1

    .line 236
    .line 237
    div-int/lit8 v13, v13, 0xf

    .line 238
    .line 239
    mul-int/2addr v13, v10

    .line 240
    add-int/2addr v11, v13

    .line 241
    div-int/lit8 v13, v11, 0x2

    .line 242
    .line 243
    const/4 v14, 0x0

    .line 244
    :goto_8
    if-ge v14, v12, :cond_11

    .line 245
    .line 246
    div-int/lit8 v15, v14, 0xf

    .line 247
    .line 248
    add-int/2addr v15, v14

    .line 249
    sub-int v16, v12, v14

    .line 250
    .line 251
    add-int/lit8 v16, v16, -0x1

    .line 252
    .line 253
    sub-int v17, v13, v15

    .line 254
    .line 255
    add-int/lit8 v17, v17, -0x1

    .line 256
    .line 257
    aput v17, v9, v16

    .line 258
    .line 259
    add-int v16, v12, v14

    .line 260
    .line 261
    add-int/2addr v15, v13

    .line 262
    add-int/2addr v15, v7

    .line 263
    aput v15, v9, v16

    .line 264
    .line 265
    add-int/lit8 v14, v14, 0x1

    .line 266
    .line 267
    goto :goto_8

    .line 268
    :cond_11
    :goto_9
    new-instance v12, Lr5/b;

    .line 269
    .line 270
    invoke-direct {v12, v11}, Lr5/b;-><init>(I)V

    .line 271
    .line 272
    .line 273
    const/4 v13, 0x0

    .line 274
    const/4 v14, 0x0

    .line 275
    :goto_a
    if-ge v13, v8, :cond_19

    .line 276
    .line 277
    sub-int v15, v8, v13

    .line 278
    .line 279
    mul-int/2addr v15, v5

    .line 280
    if-eqz v3, :cond_12

    .line 281
    .line 282
    const/16 v16, 0x9

    .line 283
    .line 284
    goto :goto_b

    .line 285
    :cond_12
    const/16 v16, 0xc

    .line 286
    .line 287
    :goto_b
    add-int v15, v15, v16

    .line 288
    .line 289
    const/4 v5, 0x0

    .line 290
    :goto_c
    if-ge v5, v15, :cond_18

    .line 291
    .line 292
    mul-int/lit8 v16, v5, 0x2

    .line 293
    .line 294
    const/4 v6, 0x0

    .line 295
    :goto_d
    if-ge v6, v10, :cond_17

    .line 296
    .line 297
    add-int v17, v14, v16

    .line 298
    .line 299
    add-int v7, v17, v6

    .line 300
    .line 301
    invoke-virtual {v1, v7}, Lr5/a;->f(I)Z

    .line 302
    .line 303
    .line 304
    move-result v7

    .line 305
    if-eqz v7, :cond_13

    .line 306
    .line 307
    mul-int/lit8 v7, v13, 0x2

    .line 308
    .line 309
    add-int v17, v7, v6

    .line 310
    .line 311
    aget v10, v9, v17

    .line 312
    .line 313
    add-int/2addr v7, v5

    .line 314
    aget v7, v9, v7

    .line 315
    .line 316
    invoke-virtual {v12, v10, v7}, Lr5/b;->g(II)V

    .line 317
    .line 318
    .line 319
    :cond_13
    mul-int/lit8 v7, v15, 0x2

    .line 320
    .line 321
    add-int/2addr v7, v14

    .line 322
    add-int v7, v7, v16

    .line 323
    .line 324
    add-int/2addr v7, v6

    .line 325
    invoke-virtual {v1, v7}, Lr5/a;->f(I)Z

    .line 326
    .line 327
    .line 328
    move-result v7

    .line 329
    if-eqz v7, :cond_14

    .line 330
    .line 331
    mul-int/lit8 v7, v13, 0x2

    .line 332
    .line 333
    add-int v10, v7, v5

    .line 334
    .line 335
    aget v10, v9, v10

    .line 336
    .line 337
    add-int/lit8 v17, v4, -0x1

    .line 338
    .line 339
    sub-int v17, v17, v7

    .line 340
    .line 341
    sub-int v17, v17, v6

    .line 342
    .line 343
    aget v7, v9, v17

    .line 344
    .line 345
    invoke-virtual {v12, v10, v7}, Lr5/b;->g(II)V

    .line 346
    .line 347
    .line 348
    :cond_14
    mul-int/lit8 v7, v15, 0x4

    .line 349
    .line 350
    add-int/2addr v7, v14

    .line 351
    add-int v7, v7, v16

    .line 352
    .line 353
    add-int/2addr v7, v6

    .line 354
    invoke-virtual {v1, v7}, Lr5/a;->f(I)Z

    .line 355
    .line 356
    .line 357
    move-result v7

    .line 358
    if-eqz v7, :cond_15

    .line 359
    .line 360
    add-int/lit8 v7, v4, -0x1

    .line 361
    .line 362
    mul-int/lit8 v10, v13, 0x2

    .line 363
    .line 364
    sub-int/2addr v7, v10

    .line 365
    sub-int v10, v7, v6

    .line 366
    .line 367
    aget v10, v9, v10

    .line 368
    .line 369
    sub-int/2addr v7, v5

    .line 370
    aget v7, v9, v7

    .line 371
    .line 372
    invoke-virtual {v12, v10, v7}, Lr5/b;->g(II)V

    .line 373
    .line 374
    .line 375
    :cond_15
    mul-int/lit8 v7, v15, 0x6

    .line 376
    .line 377
    add-int/2addr v7, v14

    .line 378
    add-int v7, v7, v16

    .line 379
    .line 380
    add-int/2addr v7, v6

    .line 381
    invoke-virtual {v1, v7}, Lr5/a;->f(I)Z

    .line 382
    .line 383
    .line 384
    move-result v7

    .line 385
    if-eqz v7, :cond_16

    .line 386
    .line 387
    add-int/lit8 v7, v4, -0x1

    .line 388
    .line 389
    mul-int/lit8 v10, v13, 0x2

    .line 390
    .line 391
    sub-int/2addr v7, v10

    .line 392
    sub-int/2addr v7, v5

    .line 393
    aget v7, v9, v7

    .line 394
    .line 395
    add-int/2addr v10, v6

    .line 396
    aget v10, v9, v10

    .line 397
    .line 398
    invoke-virtual {v12, v7, v10}, Lr5/b;->g(II)V

    .line 399
    .line 400
    .line 401
    :cond_16
    add-int/lit8 v6, v6, 0x1

    .line 402
    .line 403
    const/4 v7, 0x1

    .line 404
    const/4 v10, 0x2

    .line 405
    goto :goto_d

    .line 406
    :cond_17
    add-int/lit8 v5, v5, 0x1

    .line 407
    .line 408
    const/4 v7, 0x1

    .line 409
    const/4 v10, 0x2

    .line 410
    goto :goto_c

    .line 411
    :cond_18
    mul-int/lit8 v15, v15, 0x8

    .line 412
    .line 413
    add-int/2addr v14, v15

    .line 414
    add-int/lit8 v13, v13, 0x1

    .line 415
    .line 416
    const/4 v5, 0x4

    .line 417
    const/4 v7, 0x1

    .line 418
    const/4 v10, 0x2

    .line 419
    goto/16 :goto_a

    .line 420
    .line 421
    :cond_19
    invoke-static {v12, v3, v11, v2}, Lq5/c;->c(Lr5/b;ZILr5/a;)V

    .line 422
    .line 423
    .line 424
    if-eqz v3, :cond_1a

    .line 425
    .line 426
    div-int/lit8 v1, v11, 0x2

    .line 427
    .line 428
    const/4 v2, 0x5

    .line 429
    invoke-static {v12, v1, v2}, Lq5/c;->b(Lr5/b;II)V

    .line 430
    .line 431
    .line 432
    goto :goto_10

    .line 433
    :cond_1a
    div-int/lit8 v1, v11, 0x2

    .line 434
    .line 435
    const/4 v2, 0x7

    .line 436
    invoke-static {v12, v1, v2}, Lq5/c;->b(Lr5/b;II)V

    .line 437
    .line 438
    .line 439
    const/4 v2, 0x0

    .line 440
    const/4 v5, 0x2

    .line 441
    const/4 v6, 0x0

    .line 442
    :goto_e
    div-int/lit8 v7, v4, 0x2

    .line 443
    .line 444
    const/4 v13, 0x1

    .line 445
    sub-int/2addr v7, v13

    .line 446
    if-ge v6, v7, :cond_1c

    .line 447
    .line 448
    and-int/lit8 v7, v1, 0x1

    .line 449
    .line 450
    :goto_f
    if-ge v7, v11, :cond_1b

    .line 451
    .line 452
    sub-int v9, v1, v2

    .line 453
    .line 454
    invoke-virtual {v12, v9, v7}, Lr5/b;->g(II)V

    .line 455
    .line 456
    .line 457
    add-int v10, v1, v2

    .line 458
    .line 459
    invoke-virtual {v12, v10, v7}, Lr5/b;->g(II)V

    .line 460
    .line 461
    .line 462
    invoke-virtual {v12, v7, v9}, Lr5/b;->g(II)V

    .line 463
    .line 464
    .line 465
    invoke-virtual {v12, v7, v10}, Lr5/b;->g(II)V

    .line 466
    .line 467
    .line 468
    add-int/lit8 v7, v7, 0x2

    .line 469
    .line 470
    goto :goto_f

    .line 471
    :cond_1b
    add-int/lit8 v6, v6, 0xf

    .line 472
    .line 473
    add-int/lit8 v2, v2, 0x10

    .line 474
    .line 475
    goto :goto_e

    .line 476
    :cond_1c
    :goto_10
    new-instance v1, Lq5/a;

    .line 477
    .line 478
    invoke-direct {v1}, Lq5/a;-><init>()V

    .line 479
    .line 480
    .line 481
    invoke-virtual {v1, v3}, Lq5/a;->c(Z)V

    .line 482
    .line 483
    .line 484
    invoke-virtual {v1, v11}, Lq5/a;->f(I)V

    .line 485
    .line 486
    .line 487
    invoke-virtual {v1, v8}, Lq5/a;->d(I)V

    .line 488
    .line 489
    .line 490
    invoke-virtual {v1, v0}, Lq5/a;->b(I)V

    .line 491
    .line 492
    .line 493
    invoke-virtual {v1, v12}, Lq5/a;->e(Lr5/b;)V

    .line 494
    .line 495
    .line 496
    return-object v1

    .line 497
    :goto_11
    add-int/lit8 v9, v9, 0x1

    .line 498
    .line 499
    move v7, v13

    .line 500
    const/16 v2, 0xb

    .line 501
    .line 502
    const/4 v5, 0x4

    .line 503
    goto/16 :goto_1

    .line 504
    .line 505
    :cond_1d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 506
    .line 507
    const-string v1, "Data too large for an Aztec code"

    .line 508
    .line 509
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 510
    .line 511
    .line 512
    throw v0
.end method

.method public static f(Lr5/a;II)Lr5/a;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lr5/a;->g()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    div-int/2addr v0, p2

    .line 6
    new-instance v1, Ls5/c;

    .line 7
    .line 8
    invoke-static {p2}, Lq5/c;->h(I)Ls5/a;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-direct {v1, v2}, Ls5/c;-><init>(Ls5/a;)V

    .line 13
    .line 14
    .line 15
    div-int v2, p1, p2

    .line 16
    .line 17
    invoke-static {p0, p2, v2}, Lq5/c;->a(Lr5/a;II)[I

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    sub-int/2addr v2, v0

    .line 22
    invoke-virtual {v1, p0, v2}, Ls5/c;->b([II)V

    .line 23
    .line 24
    .line 25
    rem-int/2addr p1, p2

    .line 26
    new-instance v0, Lr5/a;

    .line 27
    .line 28
    invoke-direct {v0}, Lr5/a;-><init>()V

    .line 29
    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-virtual {v0, v1, p1}, Lr5/a;->c(II)V

    .line 33
    .line 34
    .line 35
    array-length p1, p0

    .line 36
    :goto_0
    if-ge v1, p1, :cond_0

    .line 37
    .line 38
    aget v2, p0, v1

    .line 39
    .line 40
    invoke-virtual {v0, v2, p2}, Lr5/a;->c(II)V

    .line 41
    .line 42
    .line 43
    add-int/lit8 v1, v1, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    return-object v0
.end method

.method public static g(ZII)Lr5/a;
    .locals 2

    .line 1
    new-instance v0, Lr5/a;

    .line 2
    .line 3
    invoke-direct {v0}, Lr5/a;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    add-int/lit8 p1, p1, -0x1

    .line 10
    .line 11
    const/4 p0, 0x2

    .line 12
    invoke-virtual {v0, p1, p0}, Lr5/a;->c(II)V

    .line 13
    .line 14
    .line 15
    add-int/lit8 p2, p2, -0x1

    .line 16
    .line 17
    const/4 p0, 0x6

    .line 18
    invoke-virtual {v0, p2, p0}, Lr5/a;->c(II)V

    .line 19
    .line 20
    .line 21
    const/16 p0, 0x1c

    .line 22
    .line 23
    invoke-static {v0, p0, v1}, Lq5/c;->f(Lr5/a;II)Lr5/a;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    add-int/lit8 p1, p1, -0x1

    .line 29
    .line 30
    const/4 p0, 0x5

    .line 31
    invoke-virtual {v0, p1, p0}, Lr5/a;->c(II)V

    .line 32
    .line 33
    .line 34
    add-int/lit8 p2, p2, -0x1

    .line 35
    .line 36
    const/16 p0, 0xb

    .line 37
    .line 38
    invoke-virtual {v0, p2, p0}, Lr5/a;->c(II)V

    .line 39
    .line 40
    .line 41
    const/16 p0, 0x28

    .line 42
    .line 43
    invoke-static {v0, p0, v1}, Lq5/c;->f(Lr5/a;II)Lr5/a;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    :goto_0
    return-object p0
.end method

.method public static h(I)Ls5/a;
    .locals 3

    .line 1
    const/4 v0, 0x4

    .line 2
    if-eq p0, v0, :cond_4

    .line 3
    .line 4
    const/4 v0, 0x6

    .line 5
    if-eq p0, v0, :cond_3

    .line 6
    .line 7
    const/16 v0, 0x8

    .line 8
    .line 9
    if-eq p0, v0, :cond_2

    .line 10
    .line 11
    const/16 v0, 0xa

    .line 12
    .line 13
    if-eq p0, v0, :cond_1

    .line 14
    .line 15
    const/16 v0, 0xc

    .line 16
    .line 17
    if-ne p0, v0, :cond_0

    .line 18
    .line 19
    sget-object p0, Ls5/a;->h:Ls5/a;

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 23
    .line 24
    new-instance v1, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v2, "Unsupported word size "

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw v0

    .line 45
    :cond_1
    sget-object p0, Ls5/a;->i:Ls5/a;

    .line 46
    .line 47
    return-object p0

    .line 48
    :cond_2
    sget-object p0, Ls5/a;->n:Ls5/a;

    .line 49
    .line 50
    return-object p0

    .line 51
    :cond_3
    sget-object p0, Ls5/a;->j:Ls5/a;

    .line 52
    .line 53
    return-object p0

    .line 54
    :cond_4
    sget-object p0, Ls5/a;->k:Ls5/a;

    .line 55
    .line 56
    return-object p0
.end method

.method public static i(Lr5/a;I)Lr5/a;
    .locals 9

    .line 1
    new-instance v0, Lr5/a;

    .line 2
    .line 3
    invoke-direct {v0}, Lr5/a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lr5/a;->g()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x1

    .line 11
    shl-int v3, v2, p1

    .line 12
    .line 13
    add-int/lit8 v3, v3, -0x2

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    move v5, v4

    .line 17
    :goto_0
    if-ge v5, v1, :cond_5

    .line 18
    .line 19
    move v6, v4

    .line 20
    move v7, v6

    .line 21
    :goto_1
    if-ge v6, p1, :cond_2

    .line 22
    .line 23
    add-int v8, v5, v6

    .line 24
    .line 25
    if-ge v8, v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0, v8}, Lr5/a;->f(I)Z

    .line 28
    .line 29
    .line 30
    move-result v8

    .line 31
    if-eqz v8, :cond_1

    .line 32
    .line 33
    :cond_0
    add-int/lit8 v8, p1, -0x1

    .line 34
    .line 35
    sub-int/2addr v8, v6

    .line 36
    shl-int v8, v2, v8

    .line 37
    .line 38
    or-int/2addr v7, v8

    .line 39
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    and-int v6, v7, v3

    .line 43
    .line 44
    if-ne v6, v3, :cond_3

    .line 45
    .line 46
    invoke-virtual {v0, v6, p1}, Lr5/a;->c(II)V

    .line 47
    .line 48
    .line 49
    :goto_2
    add-int/lit8 v5, v5, -0x1

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_3
    if-nez v6, :cond_4

    .line 53
    .line 54
    or-int/lit8 v6, v7, 0x1

    .line 55
    .line 56
    invoke-virtual {v0, v6, p1}, Lr5/a;->c(II)V

    .line 57
    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_4
    invoke-virtual {v0, v7, p1}, Lr5/a;->c(II)V

    .line 61
    .line 62
    .line 63
    :goto_3
    add-int/2addr v5, p1

    .line 64
    goto :goto_0

    .line 65
    :cond_5
    return-object v0
.end method

.method public static j(IZ)I
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/16 p1, 0x58

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/16 p1, 0x70

    .line 7
    .line 8
    :goto_0
    mul-int/lit8 v0, p0, 0x10

    .line 9
    .line 10
    add-int/2addr p1, v0

    .line 11
    mul-int/2addr p1, p0

    .line 12
    return p1
.end method
