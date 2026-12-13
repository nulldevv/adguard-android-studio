.class public Lx8/L0;
.super Ljava/lang/Object;
.source "SimpleResolver.java"

# interfaces
.implements Lx8/y0;


# static fields
.field public static g:Ljava/lang/String; = "localhost"

.field public static h:I


# instance fields
.field public a:Ljava/net/InetSocketAddress;

.field public b:Ljava/net/InetSocketAddress;

.field public c:Z

.field public d:Z

.field public e:Lx8/l0;

.field public f:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 9
    invoke-direct {p0, v0}, Lx8/L0;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0x2710

    .line 2
    iput-wide v0, p0, Lx8/L0;->f:J

    if-nez p1, :cond_0

    .line 3
    invoke-static {}, Lx8/z0;->p()Lx8/z0;

    move-result-object p1

    invoke-virtual {p1}, Lx8/z0;->u()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_0

    .line 4
    sget-object p1, Lx8/L0;->g:Ljava/lang/String;

    .line 5
    :cond_0
    const-string v0, "0"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 6
    invoke-static {}, Ljava/net/InetAddress;->getLocalHost()Ljava/net/InetAddress;

    move-result-object p1

    goto :goto_0

    .line 7
    :cond_1
    invoke-static {p1}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    move-result-object p1

    .line 8
    :goto_0
    new-instance v0, Ljava/net/InetSocketAddress;

    const/16 v1, 0x35

    invoke-direct {v0, p1, v1}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    iput-object v0, p0, Lx8/L0;->a:Ljava/net/InetSocketAddress;

    return-void
.end method


# virtual methods
.method public a(I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lx8/L0;->c(II)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public b(Lx8/X;)Lx8/X;
    .locals 14

    .line 1
    const-string v0, "verbose"

    .line 2
    .line 3
    invoke-static {v0}, Lx8/n0;->a(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    sget-object v1, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 10
    .line 11
    new-instance v2, Ljava/lang/StringBuffer;

    .line 12
    .line 13
    invoke-direct {v2}, Ljava/lang/StringBuffer;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v3, "Sending to "

    .line 17
    .line 18
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 19
    .line 20
    .line 21
    iget-object v3, p0, Lx8/L0;->a:Ljava/net/InetSocketAddress;

    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v3}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 32
    .line 33
    .line 34
    const-string v3, ":"

    .line 35
    .line 36
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 37
    .line 38
    .line 39
    iget-object v3, p0, Lx8/L0;->a:Ljava/net/InetSocketAddress;

    .line 40
    .line 41
    invoke-virtual {v3}, Ljava/net/InetSocketAddress;->getPort()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    :cond_0
    invoke-virtual {p1}, Lx8/X;->b()Lx8/E;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v1}, Lx8/E;->f()I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-nez v1, :cond_1

    .line 64
    .line 65
    invoke-virtual {p1}, Lx8/X;->d()Lx8/v0;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    if-eqz v1, :cond_1

    .line 70
    .line 71
    invoke-virtual {v1}, Lx8/v0;->s()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    const/16 v2, 0xfc

    .line 76
    .line 77
    if-ne v1, v2, :cond_1

    .line 78
    .line 79
    invoke-virtual {p0, p1}, Lx8/L0;->i(Lx8/X;)Lx8/X;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    return-object p1

    .line 84
    :cond_1
    invoke-virtual {p1}, Lx8/X;->clone()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    check-cast p1, Lx8/X;

    .line 89
    .line 90
    invoke-virtual {p0, p1}, Lx8/L0;->e(Lx8/X;)V

    .line 91
    .line 92
    .line 93
    const v1, 0xffff

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, v1}, Lx8/X;->q(I)[B

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {p0, p1}, Lx8/L0;->g(Lx8/X;)I

    .line 101
    .line 102
    .line 103
    move-result v8

    .line 104
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 105
    .line 106
    .line 107
    move-result-wide v2

    .line 108
    iget-wide v4, p0, Lx8/L0;->f:J

    .line 109
    .line 110
    add-long v9, v2, v4

    .line 111
    .line 112
    const/4 v11, 0x0

    .line 113
    move v2, v11

    .line 114
    :goto_0
    iget-boolean v3, p0, Lx8/L0;->c:Z

    .line 115
    .line 116
    const/4 v12, 0x1

    .line 117
    if-nez v3, :cond_3

    .line 118
    .line 119
    array-length v3, v1

    .line 120
    if-le v3, v8, :cond_2

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_2
    move v13, v2

    .line 124
    goto :goto_2

    .line 125
    :cond_3
    :goto_1
    move v13, v12

    .line 126
    :goto_2
    if-eqz v13, :cond_4

    .line 127
    .line 128
    iget-object v2, p0, Lx8/L0;->b:Ljava/net/InetSocketAddress;

    .line 129
    .line 130
    iget-object v3, p0, Lx8/L0;->a:Ljava/net/InetSocketAddress;

    .line 131
    .line 132
    invoke-static {v2, v3, v1, v9, v10}, Lx8/O0;->i(Ljava/net/SocketAddress;Ljava/net/SocketAddress;[BJ)[B

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    goto :goto_3

    .line 137
    :cond_4
    iget-object v2, p0, Lx8/L0;->b:Ljava/net/InetSocketAddress;

    .line 138
    .line 139
    iget-object v3, p0, Lx8/L0;->a:Ljava/net/InetSocketAddress;

    .line 140
    .line 141
    move-object v4, v1

    .line 142
    move v5, v8

    .line 143
    move-wide v6, v9

    .line 144
    invoke-static/range {v2 .. v7}, Lx8/b1;->k(Ljava/net/SocketAddress;Ljava/net/SocketAddress;[BIJ)[B

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    :goto_3
    array-length v3, v2

    .line 149
    const/16 v4, 0xc

    .line 150
    .line 151
    if-lt v3, v4, :cond_9

    .line 152
    .line 153
    aget-byte v3, v2, v11

    .line 154
    .line 155
    and-int/lit16 v3, v3, 0xff

    .line 156
    .line 157
    shl-int/lit8 v3, v3, 0x8

    .line 158
    .line 159
    aget-byte v4, v2, v12

    .line 160
    .line 161
    and-int/lit16 v4, v4, 0xff

    .line 162
    .line 163
    add-int/2addr v3, v4

    .line 164
    invoke-virtual {p1}, Lx8/X;->b()Lx8/E;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    invoke-virtual {v4}, Lx8/E;->e()I

    .line 169
    .line 170
    .line 171
    move-result v4

    .line 172
    if-eq v3, v4, :cond_7

    .line 173
    .line 174
    new-instance v2, Ljava/lang/StringBuffer;

    .line 175
    .line 176
    invoke-direct {v2}, Ljava/lang/StringBuffer;-><init>()V

    .line 177
    .line 178
    .line 179
    const-string v5, "invalid message id: expected "

    .line 180
    .line 181
    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 185
    .line 186
    .line 187
    const-string v4, "; got id "

    .line 188
    .line 189
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    if-nez v13, :cond_6

    .line 200
    .line 201
    invoke-static {v0}, Lx8/n0;->a(Ljava/lang/String;)Z

    .line 202
    .line 203
    .line 204
    move-result v3

    .line 205
    if-eqz v3, :cond_5

    .line 206
    .line 207
    sget-object v3, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 208
    .line 209
    invoke-virtual {v3, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    :cond_5
    move v2, v13

    .line 213
    goto :goto_0

    .line 214
    :cond_6
    new-instance p1, Lx8/f1;

    .line 215
    .line 216
    invoke-direct {p1, v2}, Lx8/f1;-><init>(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    throw p1

    .line 220
    :cond_7
    invoke-virtual {p0, v2}, Lx8/L0;->h([B)Lx8/X;

    .line 221
    .line 222
    .line 223
    move-result-object v3

    .line 224
    const/4 v4, 0x0

    .line 225
    invoke-virtual {p0, p1, v3, v2, v4}, Lx8/L0;->j(Lx8/X;Lx8/X;[BLx8/R0;)V

    .line 226
    .line 227
    .line 228
    if-nez v13, :cond_8

    .line 229
    .line 230
    iget-boolean v2, p0, Lx8/L0;->d:Z

    .line 231
    .line 232
    if-nez v2, :cond_8

    .line 233
    .line 234
    invoke-virtual {v3}, Lx8/X;->b()Lx8/E;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    const/4 v4, 0x6

    .line 239
    invoke-virtual {v2, v4}, Lx8/E;->c(I)Z

    .line 240
    .line 241
    .line 242
    move-result v2

    .line 243
    if-eqz v2, :cond_8

    .line 244
    .line 245
    move v2, v12

    .line 246
    goto/16 :goto_0

    .line 247
    .line 248
    :cond_8
    return-object v3

    .line 249
    :cond_9
    new-instance p1, Lx8/f1;

    .line 250
    .line 251
    const-string v0, "invalid DNS header - too short"

    .line 252
    .line 253
    invoke-direct {p1, v0}, Lx8/f1;-><init>(Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    throw p1
.end method

.method public c(II)V
    .locals 4

    .line 1
    int-to-long v0, p1

    .line 2
    const-wide/16 v2, 0x3e8

    .line 3
    .line 4
    mul-long/2addr v0, v2

    .line 5
    int-to-long p1, p2

    .line 6
    add-long/2addr v0, p1

    .line 7
    iput-wide v0, p0, Lx8/L0;->f:J

    .line 8
    .line 9
    return-void
.end method

.method public d(Lx8/X;Lx8/A0;)Ljava/lang/Object;
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Ljava/lang/Integer;

    .line 3
    .line 4
    sget v1, Lx8/L0;->h:I

    .line 5
    .line 6
    add-int/lit8 v2, v1, 0x1

    .line 7
    .line 8
    sput v2, Lx8/L0;->h:I

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 11
    .line 12
    .line 13
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    invoke-virtual {p1}, Lx8/X;->d()Lx8/v0;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, Lx8/v0;->o()Lx8/j0;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Lx8/j0;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const-string v1, "(none)"

    .line 30
    .line 31
    :goto_0
    new-instance v2, Ljava/lang/StringBuffer;

    .line 32
    .line 33
    invoke-direct {v2}, Ljava/lang/StringBuffer;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 41
    .line 42
    .line 43
    const-string v3, ": "

    .line 44
    .line 45
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    new-instance v2, Lx8/x0;

    .line 56
    .line 57
    invoke-direct {v2, p0, p1, v0, p2}, Lx8/x0;-><init>(Lx8/y0;Lx8/X;Ljava/lang/Object;Lx8/A0;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2, v1}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    const/4 p1, 0x1

    .line 64
    invoke-virtual {v2, p1}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    .line 68
    .line 69
    .line 70
    return-object v0

    .line 71
    :catchall_0
    move-exception p1

    .line 72
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 73
    throw p1
.end method

.method public final e(Lx8/X;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lx8/L0;->e:Lx8/l0;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p1}, Lx8/X;->c()Lx8/l0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lx8/L0;->e:Lx8/l0;

    .line 13
    .line 14
    const/4 v1, 0x3

    .line 15
    invoke-virtual {p1, v0, v1}, Lx8/X;->a(Lx8/v0;I)V

    .line 16
    .line 17
    .line 18
    :cond_1
    :goto_0
    return-void
.end method

.method public f()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lx8/L0;->f:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final g(Lx8/X;)I
    .locals 0

    .line 1
    invoke-virtual {p1}, Lx8/X;->c()Lx8/l0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    const/16 p1, 0x200

    .line 8
    .line 9
    return p1

    .line 10
    :cond_0
    invoke-virtual {p1}, Lx8/l0;->K()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public final h([B)Lx8/X;
    .locals 1

    .line 1
    :try_start_0
    new-instance v0, Lx8/X;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lx8/X;-><init>([B)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-object v0

    .line 7
    :catch_0
    move-exception p1

    .line 8
    const-string v0, "verbose"

    .line 9
    .line 10
    invoke-static {v0}, Lx8/n0;->a(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 17
    .line 18
    .line 19
    :cond_0
    instance-of v0, p1, Lx8/f1;

    .line 20
    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    new-instance p1, Lx8/f1;

    .line 24
    .line 25
    const-string v0, "Error parsing message"

    .line 26
    .line 27
    invoke-direct {p1, v0}, Lx8/f1;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    check-cast p1, Lx8/f1;

    .line 31
    .line 32
    throw p1
.end method

.method public final i(Lx8/X;)Lx8/X;
    .locals 5

    .line 1
    invoke-virtual {p1}, Lx8/X;->d()Lx8/v0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lx8/v0;->o()Lx8/j0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lx8/L0;->a:Ljava/net/InetSocketAddress;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-static {v0, v1, v2}, Lx8/j1;->j(Lx8/j0;Ljava/net/SocketAddress;Lx8/R0;)Lx8/j1;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p0}, Lx8/L0;->f()J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    const-wide/16 v3, 0x3e8

    .line 21
    .line 22
    div-long/2addr v1, v3

    .line 23
    long-to-int v1, v1

    .line 24
    invoke-virtual {v0, v1}, Lx8/j1;->r(I)V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Lx8/L0;->b:Ljava/net/InetSocketAddress;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lx8/j1;->q(Ljava/net/SocketAddress;)V

    .line 30
    .line 31
    .line 32
    :try_start_0
    invoke-virtual {v0}, Lx8/j1;->n()Ljava/util/List;
    :try_end_0
    .catch Lx8/h1; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Lx8/j1;->f()Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    new-instance v1, Lx8/X;

    .line 40
    .line 41
    invoke-virtual {p1}, Lx8/X;->b()Lx8/E;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v2}, Lx8/E;->e()I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    invoke-direct {v1, v2}, Lx8/X;-><init>(I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Lx8/X;->b()Lx8/E;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    const/4 v3, 0x5

    .line 57
    invoke-virtual {v2, v3}, Lx8/E;->l(I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Lx8/X;->b()Lx8/E;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    const/4 v3, 0x0

    .line 65
    invoke-virtual {v2, v3}, Lx8/E;->l(I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1}, Lx8/X;->d()Lx8/v0;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {v1, p1, v3}, Lx8/X;->a(Lx8/v0;I)V

    .line 73
    .line 74
    .line 75
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_0

    .line 84
    .line 85
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, Lx8/v0;

    .line 90
    .line 91
    const/4 v2, 0x1

    .line 92
    invoke-virtual {v1, v0, v2}, Lx8/X;->a(Lx8/v0;I)V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_0
    return-object v1

    .line 97
    :catch_0
    move-exception p1

    .line 98
    new-instance v0, Lx8/f1;

    .line 99
    .line 100
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-direct {v0, p1}, Lx8/f1;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    throw v0
.end method

.method public final j(Lx8/X;Lx8/X;[BLx8/R0;)V
    .locals 0

    .line 1
    return-void
.end method
