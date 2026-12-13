.class public Lw9/c;
.super Ljava/lang/Object;
.source "base64.java"


# direct methods
.method public static a([BILjava/lang/String;Z)Ljava/lang/String;
    .locals 4

    .line 1
    invoke-static {p0}, Lw9/c;->b([B)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Ljava/lang/StringBuffer;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-ge v1, v2, :cond_2

    .line 16
    .line 17
    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 18
    .line 19
    .line 20
    add-int v2, v1, p1

    .line 21
    .line 22
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-lt v2, v3, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 33
    .line 34
    .line 35
    if-eqz p3, :cond_1

    .line 36
    .line 37
    const-string v1, " )"

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_0
    invoke-virtual {p0, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 48
    .line 49
    .line 50
    const-string v1, "\n"

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 53
    .line 54
    .line 55
    :cond_1
    :goto_1
    move v1, v2

    .line 56
    goto :goto_0

    .line 57
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0
.end method

.method public static b([B)Ljava/lang/String;
    .locals 12

    .line 1
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    move v2, v1

    .line 8
    :goto_0
    array-length v3, p0

    .line 9
    const/4 v4, 0x2

    .line 10
    add-int/2addr v3, v4

    .line 11
    const/4 v5, 0x3

    .line 12
    div-int/2addr v3, v5

    .line 13
    if-ge v2, v3, :cond_6

    .line 14
    .line 15
    new-array v3, v5, [S

    .line 16
    .line 17
    const/4 v6, 0x4

    .line 18
    new-array v7, v6, [S

    .line 19
    .line 20
    move v8, v1

    .line 21
    :goto_1
    const/4 v9, -0x1

    .line 22
    if-ge v8, v5, :cond_1

    .line 23
    .line 24
    mul-int/lit8 v10, v2, 0x3

    .line 25
    .line 26
    add-int/2addr v10, v8

    .line 27
    array-length v11, p0

    .line 28
    if-ge v10, v11, :cond_0

    .line 29
    .line 30
    aget-byte v9, p0, v10

    .line 31
    .line 32
    and-int/lit16 v9, v9, 0xff

    .line 33
    .line 34
    int-to-short v9, v9

    .line 35
    aput-short v9, v3, v8

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_0
    aput-short v9, v3, v8

    .line 39
    .line 40
    :goto_2
    add-int/lit8 v8, v8, 0x1

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    aget-short v8, v3, v1

    .line 44
    .line 45
    shr-int/2addr v8, v4

    .line 46
    int-to-short v8, v8

    .line 47
    aput-short v8, v7, v1

    .line 48
    .line 49
    const/4 v8, 0x1

    .line 50
    aget-short v10, v3, v8

    .line 51
    .line 52
    if-ne v10, v9, :cond_2

    .line 53
    .line 54
    aget-short v10, v3, v1

    .line 55
    .line 56
    and-int/2addr v10, v5

    .line 57
    shl-int/2addr v10, v6

    .line 58
    int-to-short v10, v10

    .line 59
    aput-short v10, v7, v8

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_2
    aget-short v11, v3, v1

    .line 63
    .line 64
    and-int/2addr v11, v5

    .line 65
    shl-int/2addr v11, v6

    .line 66
    shr-int/lit8 v10, v10, 0x4

    .line 67
    .line 68
    add-int/2addr v11, v10

    .line 69
    int-to-short v10, v11

    .line 70
    aput-short v10, v7, v8

    .line 71
    .line 72
    :goto_3
    aget-short v8, v3, v8

    .line 73
    .line 74
    const/16 v10, 0x40

    .line 75
    .line 76
    if-ne v8, v9, :cond_3

    .line 77
    .line 78
    aput-short v10, v7, v5

    .line 79
    .line 80
    aput-short v10, v7, v4

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_3
    aget-short v11, v3, v4

    .line 84
    .line 85
    if-ne v11, v9, :cond_4

    .line 86
    .line 87
    and-int/lit8 v3, v8, 0xf

    .line 88
    .line 89
    shl-int/2addr v3, v4

    .line 90
    int-to-short v3, v3

    .line 91
    aput-short v3, v7, v4

    .line 92
    .line 93
    aput-short v10, v7, v5

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_4
    and-int/lit8 v8, v8, 0xf

    .line 97
    .line 98
    shl-int/2addr v8, v4

    .line 99
    shr-int/lit8 v9, v11, 0x6

    .line 100
    .line 101
    add-int/2addr v8, v9

    .line 102
    int-to-short v8, v8

    .line 103
    aput-short v8, v7, v4

    .line 104
    .line 105
    aget-short v3, v3, v4

    .line 106
    .line 107
    and-int/lit8 v3, v3, 0x3f

    .line 108
    .line 109
    int-to-short v3, v3

    .line 110
    aput-short v3, v7, v5

    .line 111
    .line 112
    :goto_4
    move v3, v1

    .line 113
    :goto_5
    if-ge v3, v6, :cond_5

    .line 114
    .line 115
    const-string v4, "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/="

    .line 116
    .line 117
    aget-short v5, v7, v3

    .line 118
    .line 119
    invoke-virtual {v4, v5}, Ljava/lang/String;->charAt(I)C

    .line 120
    .line 121
    .line 122
    move-result v4

    .line 123
    invoke-virtual {v0, v4}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 124
    .line 125
    .line 126
    add-int/lit8 v3, v3, 0x1

    .line 127
    .line 128
    goto :goto_5

    .line 129
    :cond_5
    add-int/lit8 v2, v2, 0x1

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_6
    new-instance p0, Ljava/lang/String;

    .line 133
    .line 134
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-direct {p0, v0}, Ljava/lang/String;-><init>([B)V

    .line 139
    .line 140
    .line 141
    return-object p0
.end method
