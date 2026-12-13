.class public Lu9/y$a;
.super Ljava/lang/Object;
.source "ExtendedResolver.java"

# interfaces
.implements Lu9/A0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lu9/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public a:[Lu9/y0;

.field public b:[I

.field public c:[Ljava/lang/Object;

.field public d:I

.field public e:I

.field public f:Z

.field public g:Lu9/X;

.field public h:Lu9/X;

.field public i:Ljava/lang/Throwable;

.field public j:Lu9/A0;


# direct methods
.method public constructor <init>(Lu9/y;Lu9/X;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lu9/y;->e(Lu9/y;)Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    new-array v1, v1, [Lu9/y0;

    .line 13
    .line 14
    invoke-interface {v0, v1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, [Lu9/y0;

    .line 19
    .line 20
    check-cast v0, [Lu9/y0;

    .line 21
    .line 22
    iput-object v0, p0, Lu9/y$a;->a:[Lu9/y0;

    .line 23
    .line 24
    invoke-static {p1}, Lu9/y;->f(Lu9/y;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    iget-object v0, p0, Lu9/y$a;->a:[Lu9/y0;

    .line 31
    .line 32
    array-length v0, v0

    .line 33
    invoke-static {p1}, Lu9/y;->h(Lu9/y;)I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    rem-int/2addr v1, v0

    .line 38
    invoke-static {p1}, Lu9/y;->g(Lu9/y;)I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-le v2, v0, :cond_0

    .line 43
    .line 44
    invoke-static {p1, v0}, Lu9/y;->i(Lu9/y;I)I

    .line 45
    .line 46
    .line 47
    :cond_0
    if-lez v1, :cond_2

    .line 48
    .line 49
    new-array v2, v0, [Lu9/y0;

    .line 50
    .line 51
    const/4 v3, 0x0

    .line 52
    :goto_0
    if-ge v3, v0, :cond_1

    .line 53
    .line 54
    add-int v4, v3, v1

    .line 55
    .line 56
    rem-int/2addr v4, v0

    .line 57
    iget-object v5, p0, Lu9/y$a;->a:[Lu9/y0;

    .line 58
    .line 59
    aget-object v4, v5, v4

    .line 60
    .line 61
    aput-object v4, v2, v3

    .line 62
    .line 63
    add-int/lit8 v3, v3, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    iput-object v2, p0, Lu9/y$a;->a:[Lu9/y0;

    .line 67
    .line 68
    :cond_2
    iget-object v0, p0, Lu9/y$a;->a:[Lu9/y0;

    .line 69
    .line 70
    array-length v1, v0

    .line 71
    new-array v1, v1, [I

    .line 72
    .line 73
    iput-object v1, p0, Lu9/y$a;->b:[I

    .line 74
    .line 75
    array-length v0, v0

    .line 76
    new-array v0, v0, [Ljava/lang/Object;

    .line 77
    .line 78
    iput-object v0, p0, Lu9/y$a;->c:[Ljava/lang/Object;

    .line 79
    .line 80
    invoke-static {p1}, Lu9/y;->j(Lu9/y;)I

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    iput p1, p0, Lu9/y$a;->d:I

    .line 85
    .line 86
    iput-object p2, p0, Lu9/y$a;->g:Lu9/X;

    .line 87
    .line 88
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;Lu9/X;)V
    .locals 1

    .line 1
    const-string p1, "verbose"

    .line 2
    .line 3
    invoke-static {p1}, Lu9/n0;->a(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    sget-object p1, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 10
    .line 11
    const-string v0, "ExtendedResolver: received message"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    monitor-enter p0

    .line 17
    :try_start_0
    iget-boolean p1, p0, Lu9/y$a;->f:Z

    .line 18
    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    monitor-exit p0

    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iput-object p2, p0, Lu9/y$a;->h:Lu9/X;

    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    iput-boolean p1, p0, Lu9/y$a;->f:Z

    .line 29
    .line 30
    iget-object p1, p0, Lu9/y$a;->j:Lu9/A0;

    .line 31
    .line 32
    if-nez p1, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    .line 35
    .line 36
    .line 37
    monitor-exit p0

    .line 38
    return-void

    .line 39
    :cond_2
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    invoke-interface {p1, p0, p2}, Lu9/A0;->a(Ljava/lang/Object;Lu9/X;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 45
    throw p1
.end method

.method public b(Ljava/lang/Object;Ljava/lang/Exception;)V
    .locals 5

    .line 1
    const-string v0, "verbose"

    .line 2
    .line 3
    invoke-static {v0}, Lu9/n0;->a(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 10
    .line 11
    new-instance v1, Ljava/lang/StringBuffer;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuffer;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v2, "ExtendedResolver: got "

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    monitor-enter p0

    .line 32
    :try_start_0
    iget v0, p0, Lu9/y$a;->e:I

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    sub-int/2addr v0, v1

    .line 36
    iput v0, p0, Lu9/y$a;->e:I

    .line 37
    .line 38
    iget-boolean v0, p0, Lu9/y$a;->f:Z

    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    monitor-exit p0

    .line 43
    return-void

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    goto/16 :goto_3

    .line 46
    .line 47
    :cond_1
    const/4 v0, 0x0

    .line 48
    move v2, v0

    .line 49
    :goto_0
    iget-object v3, p0, Lu9/y$a;->c:[Ljava/lang/Object;

    .line 50
    .line 51
    array-length v4, v3

    .line 52
    if-ge v2, v4, :cond_3

    .line 53
    .line 54
    aget-object v4, v3, v2

    .line 55
    .line 56
    if-ne v4, p1, :cond_2

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_3
    :goto_1
    array-length p1, v3

    .line 63
    if-ne v2, p1, :cond_4

    .line 64
    .line 65
    monitor-exit p0

    .line 66
    return-void

    .line 67
    :cond_4
    iget-object p1, p0, Lu9/y$a;->b:[I

    .line 68
    .line 69
    aget p1, p1, v2

    .line 70
    .line 71
    if-ne p1, v1, :cond_5

    .line 72
    .line 73
    iget-object v3, p0, Lu9/y$a;->a:[Lu9/y0;

    .line 74
    .line 75
    array-length v3, v3

    .line 76
    sub-int/2addr v3, v1

    .line 77
    if-ge v2, v3, :cond_5

    .line 78
    .line 79
    move v0, v1

    .line 80
    :cond_5
    instance-of v3, p2, Ljava/io/InterruptedIOException;

    .line 81
    .line 82
    if-eqz v3, :cond_7

    .line 83
    .line 84
    iget v3, p0, Lu9/y$a;->d:I

    .line 85
    .line 86
    if-ge p1, v3, :cond_6

    .line 87
    .line 88
    invoke-virtual {p0, v2}, Lu9/y$a;->c(I)V

    .line 89
    .line 90
    .line 91
    :cond_6
    iget-object p1, p0, Lu9/y$a;->i:Ljava/lang/Throwable;

    .line 92
    .line 93
    if-nez p1, :cond_a

    .line 94
    .line 95
    iput-object p2, p0, Lu9/y$a;->i:Ljava/lang/Throwable;

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_7
    instance-of p1, p2, Ljava/net/SocketException;

    .line 99
    .line 100
    if-eqz p1, :cond_9

    .line 101
    .line 102
    iget-object p1, p0, Lu9/y$a;->i:Ljava/lang/Throwable;

    .line 103
    .line 104
    if-eqz p1, :cond_8

    .line 105
    .line 106
    instance-of p1, p1, Ljava/io/InterruptedIOException;

    .line 107
    .line 108
    if-eqz p1, :cond_a

    .line 109
    .line 110
    :cond_8
    iput-object p2, p0, Lu9/y$a;->i:Ljava/lang/Throwable;

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_9
    iput-object p2, p0, Lu9/y$a;->i:Ljava/lang/Throwable;

    .line 114
    .line 115
    :cond_a
    :goto_2
    iget-boolean p1, p0, Lu9/y$a;->f:Z

    .line 116
    .line 117
    if-eqz p1, :cond_b

    .line 118
    .line 119
    monitor-exit p0

    .line 120
    return-void

    .line 121
    :cond_b
    if-eqz v0, :cond_c

    .line 122
    .line 123
    add-int/2addr v2, v1

    .line 124
    invoke-virtual {p0, v2}, Lu9/y$a;->c(I)V

    .line 125
    .line 126
    .line 127
    :cond_c
    iget-boolean p1, p0, Lu9/y$a;->f:Z

    .line 128
    .line 129
    if-eqz p1, :cond_d

    .line 130
    .line 131
    monitor-exit p0

    .line 132
    return-void

    .line 133
    :cond_d
    iget p1, p0, Lu9/y$a;->e:I

    .line 134
    .line 135
    if-nez p1, :cond_e

    .line 136
    .line 137
    iput-boolean v1, p0, Lu9/y$a;->f:Z

    .line 138
    .line 139
    iget-object p1, p0, Lu9/y$a;->j:Lu9/A0;

    .line 140
    .line 141
    if-nez p1, :cond_e

    .line 142
    .line 143
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    .line 144
    .line 145
    .line 146
    monitor-exit p0

    .line 147
    return-void

    .line 148
    :cond_e
    iget-boolean p1, p0, Lu9/y$a;->f:Z

    .line 149
    .line 150
    if-nez p1, :cond_f

    .line 151
    .line 152
    monitor-exit p0

    .line 153
    return-void

    .line 154
    :cond_f
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 155
    iget-object p1, p0, Lu9/y$a;->i:Ljava/lang/Throwable;

    .line 156
    .line 157
    instance-of p1, p1, Ljava/lang/Exception;

    .line 158
    .line 159
    if-nez p1, :cond_10

    .line 160
    .line 161
    new-instance p1, Ljava/lang/RuntimeException;

    .line 162
    .line 163
    iget-object p2, p0, Lu9/y$a;->i:Ljava/lang/Throwable;

    .line 164
    .line 165
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object p2

    .line 169
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    iput-object p1, p0, Lu9/y$a;->i:Ljava/lang/Throwable;

    .line 173
    .line 174
    :cond_10
    iget-object p1, p0, Lu9/y$a;->j:Lu9/A0;

    .line 175
    .line 176
    iget-object p2, p0, Lu9/y$a;->i:Ljava/lang/Throwable;

    .line 177
    .line 178
    check-cast p2, Ljava/lang/Exception;

    .line 179
    .line 180
    invoke-interface {p1, p0, p2}, Lu9/A0;->b(Ljava/lang/Object;Ljava/lang/Exception;)V

    .line 181
    .line 182
    .line 183
    return-void

    .line 184
    :goto_3
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 185
    throw p1
.end method

.method public c(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lu9/y$a;->b:[I

    .line 2
    .line 3
    aget v1, v0, p1

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    add-int/2addr v1, v2

    .line 7
    aput v1, v0, p1

    .line 8
    .line 9
    iget v0, p0, Lu9/y$a;->e:I

    .line 10
    .line 11
    add-int/2addr v0, v2

    .line 12
    iput v0, p0, Lu9/y$a;->e:I

    .line 13
    .line 14
    :try_start_0
    iget-object v0, p0, Lu9/y$a;->c:[Ljava/lang/Object;

    .line 15
    .line 16
    iget-object v1, p0, Lu9/y$a;->a:[Lu9/y0;

    .line 17
    .line 18
    aget-object v1, v1, p1

    .line 19
    .line 20
    iget-object v3, p0, Lu9/y$a;->g:Lu9/X;

    .line 21
    .line 22
    invoke-interface {v1, v3, p0}, Lu9/y0;->b(Lu9/X;Lu9/A0;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    aput-object v1, v0, p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    monitor-enter p0

    .line 31
    :try_start_1
    iput-object p1, p0, Lu9/y$a;->i:Ljava/lang/Throwable;

    .line 32
    .line 33
    iput-boolean v2, p0, Lu9/y$a;->f:Z

    .line 34
    .line 35
    iget-object p1, p0, Lu9/y$a;->j:Lu9/A0;

    .line 36
    .line 37
    if-nez p1, :cond_0

    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    .line 40
    .line 41
    .line 42
    monitor-exit p0

    .line 43
    return-void

    .line 44
    :catchall_1
    move-exception p1

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    monitor-exit p0

    .line 47
    :goto_0
    return-void

    .line 48
    :goto_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 49
    throw p1
.end method

.method public d()Lu9/X;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lu9/y$a;->b:[I

    .line 3
    .line 4
    aget v2, v1, v0

    .line 5
    .line 6
    add-int/lit8 v2, v2, 0x1

    .line 7
    .line 8
    aput v2, v1, v0

    .line 9
    .line 10
    iget v1, p0, Lu9/y$a;->e:I

    .line 11
    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    iput v1, p0, Lu9/y$a;->e:I

    .line 15
    .line 16
    iget-object v1, p0, Lu9/y$a;->c:[Ljava/lang/Object;

    .line 17
    .line 18
    new-instance v2, Ljava/lang/Object;

    .line 19
    .line 20
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    aput-object v2, v1, v0

    .line 24
    .line 25
    iget-object v1, p0, Lu9/y$a;->a:[Lu9/y0;

    .line 26
    .line 27
    aget-object v1, v1, v0

    .line 28
    .line 29
    iget-object v2, p0, Lu9/y$a;->g:Lu9/X;

    .line 30
    .line 31
    invoke-interface {v1, v2}, Lu9/y0;->d(Lu9/X;)Lu9/X;

    .line 32
    .line 33
    .line 34
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    return-object v0

    .line 36
    :catch_0
    move-exception v1

    .line 37
    iget-object v2, p0, Lu9/y$a;->c:[Ljava/lang/Object;

    .line 38
    .line 39
    aget-object v0, v2, v0

    .line 40
    .line 41
    invoke-virtual {p0, v0, v1}, Lu9/y$a;->b(Ljava/lang/Object;Ljava/lang/Exception;)V

    .line 42
    .line 43
    .line 44
    monitor-enter p0

    .line 45
    :catch_1
    :goto_0
    :try_start_1
    iget-boolean v0, p0, Lu9/y$a;->f:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    .line 47
    if-nez v0, :cond_0

    .line 48
    .line 49
    :try_start_2
    invoke-virtual {p0}, Ljava/lang/Object;->wait()V
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catchall_0
    move-exception v0

    .line 54
    goto :goto_1

    .line 55
    :cond_0
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 56
    iget-object v0, p0, Lu9/y$a;->h:Lu9/X;

    .line 57
    .line 58
    if-eqz v0, :cond_1

    .line 59
    .line 60
    return-object v0

    .line 61
    :cond_1
    iget-object v0, p0, Lu9/y$a;->i:Ljava/lang/Throwable;

    .line 62
    .line 63
    instance-of v1, v0, Ljava/io/IOException;

    .line 64
    .line 65
    if-nez v1, :cond_4

    .line 66
    .line 67
    instance-of v1, v0, Ljava/lang/RuntimeException;

    .line 68
    .line 69
    if-nez v1, :cond_3

    .line 70
    .line 71
    instance-of v1, v0, Ljava/lang/Error;

    .line 72
    .line 73
    if-eqz v1, :cond_2

    .line 74
    .line 75
    check-cast v0, Ljava/lang/Error;

    .line 76
    .line 77
    throw v0

    .line 78
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 79
    .line 80
    const-string v1, "ExtendedResolver failure"

    .line 81
    .line 82
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw v0

    .line 86
    :cond_3
    check-cast v0, Ljava/lang/RuntimeException;

    .line 87
    .line 88
    throw v0

    .line 89
    :cond_4
    check-cast v0, Ljava/io/IOException;

    .line 90
    .line 91
    throw v0

    .line 92
    :goto_1
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 93
    throw v0
.end method

.method public e(Lu9/A0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu9/y$a;->j:Lu9/A0;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Lu9/y$a;->c(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
