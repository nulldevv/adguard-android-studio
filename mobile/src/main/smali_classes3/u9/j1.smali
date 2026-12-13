.class public Lu9/j1;
.super Ljava/lang/Object;
.source "ZoneTransferIn.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lu9/j1$a;,
        Lu9/j1$c;,
        Lu9/j1$b;
    }
.end annotation


# instance fields
.field public a:Lu9/j0;

.field public b:I

.field public c:I

.field public d:J

.field public e:Z

.field public f:Lu9/j1$c;

.field public g:Ljava/net/SocketAddress;

.field public h:Ljava/net/SocketAddress;

.field public i:Lu9/O0;

.field public j:Lu9/R0$a;

.field public k:J

.field public l:I

.field public m:J

.field public n:J

.field public o:Lu9/v0;

.field public p:I


# direct methods
.method public constructor <init>(Lu9/j0;IJZLjava/net/SocketAddress;Lu9/R0;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/32 v0, 0xdbba0

    .line 5
    .line 6
    .line 7
    iput-wide v0, p0, Lu9/j1;->k:J

    .line 8
    .line 9
    iput-object p6, p0, Lu9/j1;->h:Ljava/net/SocketAddress;

    .line 10
    .line 11
    invoke-virtual {p1}, Lu9/j0;->p()Z

    .line 12
    .line 13
    .line 14
    move-result p6

    .line 15
    if-eqz p6, :cond_0

    .line 16
    .line 17
    iput-object p1, p0, Lu9/j1;->a:Lu9/j0;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    :try_start_0
    sget-object p6, Lu9/j0;->m:Lu9/j0;

    .line 21
    .line 22
    invoke-static {p1, p6}, Lu9/j0;->i(Lu9/j0;Lu9/j0;)Lu9/j0;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Lu9/j1;->a:Lu9/j0;
    :try_end_0
    .catch Lu9/k0; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    :goto_0
    iput p2, p0, Lu9/j1;->b:I

    .line 29
    .line 30
    const/4 p1, 0x1

    .line 31
    iput p1, p0, Lu9/j1;->c:I

    .line 32
    .line 33
    iput-wide p3, p0, Lu9/j1;->d:J

    .line 34
    .line 35
    iput-boolean p5, p0, Lu9/j1;->e:Z

    .line 36
    .line 37
    const/4 p1, 0x0

    .line 38
    iput p1, p0, Lu9/j1;->l:I

    .line 39
    .line 40
    return-void

    .line 41
    :catch_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 42
    .line 43
    const-string p2, "ZoneTransferIn: name too long"

    .line 44
    .line 45
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p1
.end method

.method public static synthetic a(Lu9/v0;)J
    .locals 2

    .line 1
    invoke-static {p0}, Lu9/j1;->h(Lu9/v0;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public static h(Lu9/v0;)J
    .locals 2

    .line 1
    check-cast p0, Lu9/E0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lu9/E0;->J()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public static j(Lu9/j0;Ljava/net/SocketAddress;Lu9/R0;)Lu9/j1;
    .locals 9

    .line 1
    new-instance v8, Lu9/j1;

    .line 2
    .line 3
    const-wide/16 v3, 0x0

    .line 4
    .line 5
    const/4 v5, 0x0

    .line 6
    const/16 v2, 0xfc

    .line 7
    .line 8
    move-object v0, v8

    .line 9
    move-object v1, p0

    .line 10
    move-object v6, p1

    .line 11
    move-object v7, p2

    .line 12
    invoke-direct/range {v0 .. v7}, Lu9/j1;-><init>(Lu9/j0;IJZLjava/net/SocketAddress;Lu9/R0;)V

    .line 13
    .line 14
    .line 15
    return-object v8
.end method


# virtual methods
.method public final b()V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lu9/j1;->i:Lu9/O0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lu9/k;->b()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    .line 8
    :catch_0
    :cond_0
    return-void
.end method

.method public final c()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lu9/j1;->p()V

    .line 2
    .line 3
    .line 4
    :goto_0
    iget v0, p0, Lu9/j1;->l:I

    .line 5
    .line 6
    const/4 v1, 0x7

    .line 7
    if-eq v0, v1, :cond_5

    .line 8
    .line 9
    iget-object v0, p0, Lu9/j1;->i:Lu9/O0;

    .line 10
    .line 11
    invoke-virtual {v0}, Lu9/O0;->g()[B

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0, v0}, Lu9/j1;->l([B)Lu9/X;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lu9/X;->b()Lu9/E;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v2}, Lu9/E;->g()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    const/4 v2, 0x1

    .line 28
    invoke-virtual {v0, v2}, Lu9/X;->f(I)[Lu9/v0;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    iget v3, p0, Lu9/j1;->l:I

    .line 33
    .line 34
    if-nez v3, :cond_3

    .line 35
    .line 36
    invoke-virtual {v0}, Lu9/X;->e()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    const/16 v4, 0xfb

    .line 41
    .line 42
    if-eqz v3, :cond_1

    .line 43
    .line 44
    iget v5, p0, Lu9/j1;->b:I

    .line 45
    .line 46
    if-ne v5, v4, :cond_0

    .line 47
    .line 48
    const/4 v5, 0x4

    .line 49
    if-ne v3, v5, :cond_0

    .line 50
    .line 51
    invoke-virtual {p0}, Lu9/j1;->e()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Lu9/j1;->c()V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_0
    invoke-static {v3}, Lu9/u0;->b(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-virtual {p0, v3}, Lu9/j1;->d(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    invoke-virtual {v0}, Lu9/X;->d()Lu9/v0;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    if-eqz v0, :cond_2

    .line 70
    .line 71
    invoke-virtual {v0}, Lu9/v0;->r()I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    iget v3, p0, Lu9/j1;->b:I

    .line 76
    .line 77
    if-eq v0, v3, :cond_2

    .line 78
    .line 79
    const-string v0, "invalid question section"

    .line 80
    .line 81
    invoke-virtual {p0, v0}, Lu9/j1;->d(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    :cond_2
    array-length v0, v2

    .line 85
    if-nez v0, :cond_3

    .line 86
    .line 87
    iget v0, p0, Lu9/j1;->b:I

    .line 88
    .line 89
    if-ne v0, v4, :cond_3

    .line 90
    .line 91
    invoke-virtual {p0}, Lu9/j1;->e()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0}, Lu9/j1;->c()V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_3
    const/4 v0, 0x0

    .line 99
    :goto_1
    array-length v3, v2

    .line 100
    if-ge v0, v3, :cond_4

    .line 101
    .line 102
    aget-object v3, v2, v0

    .line 103
    .line 104
    invoke-virtual {p0, v3}, Lu9/j1;->m(Lu9/v0;)V

    .line 105
    .line 106
    .line 107
    add-int/lit8 v0, v0, 0x1

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_4
    iget v0, p0, Lu9/j1;->l:I

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_5
    return-void
.end method

.method public final d(Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Lu9/h1;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lu9/h1;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public final e()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lu9/j1;->e:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "server doesn\'t support IXFR"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lu9/j1;->d(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    const-string v0, "falling back to AXFR"

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lu9/j1;->i(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const/16 v0, 0xfc

    .line 16
    .line 17
    iput v0, p0, Lu9/j1;->b:I

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput v0, p0, Lu9/j1;->l:I

    .line 21
    .line 22
    return-void
.end method

.method public f()Ljava/util/List;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lu9/j1;->g()Lu9/j1$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lu9/j1$a;->f(Lu9/j1$a;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final g()Lu9/j1$a;
    .locals 2

    .line 1
    iget-object v0, p0, Lu9/j1;->f:Lu9/j1$c;

    .line 2
    .line 3
    instance-of v1, v0, Lu9/j1$a;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lu9/j1$a;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    const-string v1, "ZoneTransferIn used callback interface"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0
.end method

.method public final i(Ljava/lang/String;)V
    .locals 3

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
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 10
    .line 11
    new-instance v1, Ljava/lang/StringBuffer;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuffer;-><init>()V

    .line 14
    .line 15
    .line 16
    iget-object v2, p0, Lu9/j1;->a:Lu9/j0;

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 19
    .line 20
    .line 21
    const-string v2, ": "

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method

.method public final k()V
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lu9/j1;->k:J

    .line 6
    .line 7
    add-long/2addr v0, v2

    .line 8
    new-instance v2, Lu9/O0;

    .line 9
    .line 10
    invoke-direct {v2, v0, v1}, Lu9/O0;-><init>(J)V

    .line 11
    .line 12
    .line 13
    iput-object v2, p0, Lu9/j1;->i:Lu9/O0;

    .line 14
    .line 15
    iget-object v0, p0, Lu9/j1;->g:Ljava/net/SocketAddress;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v2, v0}, Lu9/O0;->e(Ljava/net/SocketAddress;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, Lu9/j1;->i:Lu9/O0;

    .line 23
    .line 24
    iget-object v1, p0, Lu9/j1;->h:Ljava/net/SocketAddress;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lu9/O0;->f(Ljava/net/SocketAddress;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final l([B)Lu9/X;
    .locals 1

    .line 1
    :try_start_0
    new-instance v0, Lu9/X;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lu9/X;-><init>([B)V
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
    instance-of v0, p1, Lu9/f1;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    check-cast p1, Lu9/f1;

    .line 13
    .line 14
    throw p1

    .line 15
    :cond_0
    new-instance p1, Lu9/f1;

    .line 16
    .line 17
    const-string v0, "Error parsing message"

    .line 18
    .line 19
    invoke-direct {p1, v0}, Lu9/f1;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1
.end method

.method public final m(Lu9/v0;)V
    .locals 9

    .line 1
    invoke-virtual {p1}, Lu9/v0;->r()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lu9/j1;->l:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    const/16 v4, 0xfb

    .line 10
    .line 11
    const/4 v5, 0x7

    .line 12
    const/4 v6, 0x6

    .line 13
    packed-switch v1, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    const-string p1, "invalid state"

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lu9/j1;->d(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    goto/16 :goto_2

    .line 22
    .line 23
    :pswitch_0
    const-string p1, "extra data"

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lu9/j1;->d(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    goto/16 :goto_2

    .line 29
    .line 30
    :pswitch_1
    if-ne v0, v3, :cond_0

    .line 31
    .line 32
    invoke-virtual {p1}, Lu9/v0;->l()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    iget v2, p0, Lu9/j1;->c:I

    .line 37
    .line 38
    if-eq v1, v2, :cond_0

    .line 39
    .line 40
    goto/16 :goto_2

    .line 41
    .line 42
    :cond_0
    iget-object v1, p0, Lu9/j1;->f:Lu9/j1$c;

    .line 43
    .line 44
    invoke-interface {v1, p1}, Lu9/j1$c;->c(Lu9/v0;)V

    .line 45
    .line 46
    .line 47
    if-ne v0, v6, :cond_8

    .line 48
    .line 49
    iput v5, p0, Lu9/j1;->l:I

    .line 50
    .line 51
    goto/16 :goto_2

    .line 52
    .line 53
    :pswitch_2
    if-ne v0, v6, :cond_3

    .line 54
    .line 55
    invoke-static {p1}, Lu9/j1;->h(Lu9/v0;)J

    .line 56
    .line 57
    .line 58
    move-result-wide v0

    .line 59
    iget-wide v3, p0, Lu9/j1;->m:J

    .line 60
    .line 61
    cmp-long v3, v0, v3

    .line 62
    .line 63
    if-nez v3, :cond_1

    .line 64
    .line 65
    iput v5, p0, Lu9/j1;->l:I

    .line 66
    .line 67
    goto/16 :goto_2

    .line 68
    .line 69
    :cond_1
    iget-wide v3, p0, Lu9/j1;->n:J

    .line 70
    .line 71
    cmp-long v3, v0, v3

    .line 72
    .line 73
    if-eqz v3, :cond_2

    .line 74
    .line 75
    new-instance v2, Ljava/lang/StringBuffer;

    .line 76
    .line 77
    invoke-direct {v2}, Ljava/lang/StringBuffer;-><init>()V

    .line 78
    .line 79
    .line 80
    const-string v3, "IXFR out of sync: expected serial "

    .line 81
    .line 82
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 83
    .line 84
    .line 85
    iget-wide v3, p0, Lu9/j1;->n:J

    .line 86
    .line 87
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuffer;->append(J)Ljava/lang/StringBuffer;

    .line 88
    .line 89
    .line 90
    const-string v3, " , got "

    .line 91
    .line 92
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuffer;->append(J)Ljava/lang/StringBuffer;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {p0, v0}, Lu9/j1;->d(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_2
    iput v2, p0, Lu9/j1;->l:I

    .line 107
    .line 108
    invoke-virtual {p0, p1}, Lu9/j1;->m(Lu9/v0;)V

    .line 109
    .line 110
    .line 111
    return-void

    .line 112
    :cond_3
    :goto_0
    iget-object v0, p0, Lu9/j1;->f:Lu9/j1$c;

    .line 113
    .line 114
    invoke-interface {v0, p1}, Lu9/j1$c;->c(Lu9/v0;)V

    .line 115
    .line 116
    .line 117
    goto/16 :goto_2

    .line 118
    .line 119
    :pswitch_3
    iget-object v0, p0, Lu9/j1;->f:Lu9/j1$c;

    .line 120
    .line 121
    invoke-interface {v0, p1}, Lu9/j1$c;->e(Lu9/v0;)V

    .line 122
    .line 123
    .line 124
    const/4 p1, 0x5

    .line 125
    iput p1, p0, Lu9/j1;->l:I

    .line 126
    .line 127
    goto/16 :goto_2

    .line 128
    .line 129
    :pswitch_4
    if-ne v0, v6, :cond_4

    .line 130
    .line 131
    invoke-static {p1}, Lu9/j1;->h(Lu9/v0;)J

    .line 132
    .line 133
    .line 134
    move-result-wide v0

    .line 135
    iput-wide v0, p0, Lu9/j1;->n:J

    .line 136
    .line 137
    const/4 v0, 0x4

    .line 138
    iput v0, p0, Lu9/j1;->l:I

    .line 139
    .line 140
    invoke-virtual {p0, p1}, Lu9/j1;->m(Lu9/v0;)V

    .line 141
    .line 142
    .line 143
    return-void

    .line 144
    :cond_4
    iget-object v0, p0, Lu9/j1;->f:Lu9/j1$c;

    .line 145
    .line 146
    invoke-interface {v0, p1}, Lu9/j1$c;->c(Lu9/v0;)V

    .line 147
    .line 148
    .line 149
    goto :goto_2

    .line 150
    :pswitch_5
    iget-object v0, p0, Lu9/j1;->f:Lu9/j1$c;

    .line 151
    .line 152
    invoke-interface {v0, p1}, Lu9/j1$c;->b(Lu9/v0;)V

    .line 153
    .line 154
    .line 155
    const/4 p1, 0x3

    .line 156
    iput p1, p0, Lu9/j1;->l:I

    .line 157
    .line 158
    goto :goto_2

    .line 159
    :pswitch_6
    iget v1, p0, Lu9/j1;->b:I

    .line 160
    .line 161
    if-ne v1, v4, :cond_5

    .line 162
    .line 163
    if-ne v0, v6, :cond_5

    .line 164
    .line 165
    invoke-static {p1}, Lu9/j1;->h(Lu9/v0;)J

    .line 166
    .line 167
    .line 168
    move-result-wide v0

    .line 169
    iget-wide v7, p0, Lu9/j1;->d:J

    .line 170
    .line 171
    cmp-long v0, v0, v7

    .line 172
    .line 173
    if-nez v0, :cond_5

    .line 174
    .line 175
    iput v4, p0, Lu9/j1;->p:I

    .line 176
    .line 177
    iget-object v0, p0, Lu9/j1;->f:Lu9/j1$c;

    .line 178
    .line 179
    invoke-interface {v0}, Lu9/j1$c;->d()V

    .line 180
    .line 181
    .line 182
    const-string v0, "got incremental response"

    .line 183
    .line 184
    invoke-virtual {p0, v0}, Lu9/j1;->i(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    iput v2, p0, Lu9/j1;->l:I

    .line 188
    .line 189
    goto :goto_1

    .line 190
    :cond_5
    const/16 v0, 0xfc

    .line 191
    .line 192
    iput v0, p0, Lu9/j1;->p:I

    .line 193
    .line 194
    iget-object v0, p0, Lu9/j1;->f:Lu9/j1$c;

    .line 195
    .line 196
    invoke-interface {v0}, Lu9/j1$c;->a()V

    .line 197
    .line 198
    .line 199
    iget-object v0, p0, Lu9/j1;->f:Lu9/j1$c;

    .line 200
    .line 201
    iget-object v1, p0, Lu9/j1;->o:Lu9/v0;

    .line 202
    .line 203
    invoke-interface {v0, v1}, Lu9/j1$c;->c(Lu9/v0;)V

    .line 204
    .line 205
    .line 206
    const-string v0, "got nonincremental response"

    .line 207
    .line 208
    invoke-virtual {p0, v0}, Lu9/j1;->i(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    iput v6, p0, Lu9/j1;->l:I

    .line 212
    .line 213
    :goto_1
    invoke-virtual {p0, p1}, Lu9/j1;->m(Lu9/v0;)V

    .line 214
    .line 215
    .line 216
    return-void

    .line 217
    :pswitch_7
    if-eq v0, v6, :cond_6

    .line 218
    .line 219
    const-string v0, "missing initial SOA"

    .line 220
    .line 221
    invoke-virtual {p0, v0}, Lu9/j1;->d(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    :cond_6
    iput-object p1, p0, Lu9/j1;->o:Lu9/v0;

    .line 225
    .line 226
    invoke-static {p1}, Lu9/j1;->h(Lu9/v0;)J

    .line 227
    .line 228
    .line 229
    move-result-wide v0

    .line 230
    iput-wide v0, p0, Lu9/j1;->m:J

    .line 231
    .line 232
    iget p1, p0, Lu9/j1;->b:I

    .line 233
    .line 234
    if-ne p1, v4, :cond_7

    .line 235
    .line 236
    iget-wide v6, p0, Lu9/j1;->d:J

    .line 237
    .line 238
    invoke-static {v0, v1, v6, v7}, Lu9/J0;->a(JJ)I

    .line 239
    .line 240
    .line 241
    move-result p1

    .line 242
    if-gtz p1, :cond_7

    .line 243
    .line 244
    const-string p1, "up to date"

    .line 245
    .line 246
    invoke-virtual {p0, p1}, Lu9/j1;->i(Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    iput v5, p0, Lu9/j1;->l:I

    .line 250
    .line 251
    goto :goto_2

    .line 252
    :cond_7
    iput v3, p0, Lu9/j1;->l:I

    .line 253
    .line 254
    :cond_8
    :goto_2
    return-void

    .line 255
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public n()Ljava/util/List;
    .locals 2

    .line 1
    new-instance v0, Lu9/j1$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lu9/j1$a;-><init>(Lu9/i1;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lu9/j1;->o(Lu9/j1$c;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Lu9/j1$a;->f(Lu9/j1$a;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-static {v0}, Lu9/j1$a;->f(Lu9/j1$a;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0

    .line 21
    :cond_0
    invoke-static {v0}, Lu9/j1$a;->g(Lu9/j1$a;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method

.method public o(Lu9/j1$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu9/j1;->f:Lu9/j1$c;

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p0}, Lu9/j1;->k()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lu9/j1;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lu9/j1;->b()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    invoke-virtual {p0}, Lu9/j1;->b()V

    .line 15
    .line 16
    .line 17
    throw p1
.end method

.method public final p()V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lu9/j1;->a:Lu9/j0;

    .line 4
    .line 5
    iget v2, v0, Lu9/j1;->b:I

    .line 6
    .line 7
    iget v3, v0, Lu9/j1;->c:I

    .line 8
    .line 9
    invoke-static {v1, v2, v3}, Lu9/v0;->t(Lu9/j0;II)Lu9/v0;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    new-instance v2, Lu9/X;

    .line 14
    .line 15
    invoke-direct {v2}, Lu9/X;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2}, Lu9/X;->b()Lu9/E;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    const/4 v4, 0x0

    .line 23
    invoke-virtual {v3, v4}, Lu9/E;->n(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2, v1, v4}, Lu9/X;->a(Lu9/v0;I)V

    .line 27
    .line 28
    .line 29
    iget v1, v0, Lu9/j1;->b:I

    .line 30
    .line 31
    const/16 v3, 0xfb

    .line 32
    .line 33
    if-ne v1, v3, :cond_0

    .line 34
    .line 35
    new-instance v1, Lu9/E0;

    .line 36
    .line 37
    move-object v4, v1

    .line 38
    iget-object v5, v0, Lu9/j1;->a:Lu9/j0;

    .line 39
    .line 40
    iget v6, v0, Lu9/j1;->c:I

    .line 41
    .line 42
    sget-object v10, Lu9/j0;->m:Lu9/j0;

    .line 43
    .line 44
    move-object v9, v10

    .line 45
    iget-wide v11, v0, Lu9/j1;->d:J

    .line 46
    .line 47
    const-wide/16 v17, 0x0

    .line 48
    .line 49
    const-wide/16 v19, 0x0

    .line 50
    .line 51
    const-wide/16 v7, 0x0

    .line 52
    .line 53
    const-wide/16 v13, 0x0

    .line 54
    .line 55
    const-wide/16 v15, 0x0

    .line 56
    .line 57
    invoke-direct/range {v4 .. v20}, Lu9/E0;-><init>(Lu9/j0;IJLu9/j0;Lu9/j0;JJJJJ)V

    .line 58
    .line 59
    .line 60
    const/4 v3, 0x2

    .line 61
    invoke-virtual {v2, v1, v3}, Lu9/X;->a(Lu9/v0;I)V

    .line 62
    .line 63
    .line 64
    :cond_0
    const v1, 0xffff

    .line 65
    .line 66
    .line 67
    invoke-virtual {v2, v1}, Lu9/X;->q(I)[B

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    iget-object v2, v0, Lu9/j1;->i:Lu9/O0;

    .line 72
    .line 73
    invoke-virtual {v2, v1}, Lu9/O0;->h([B)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public q(Ljava/net/SocketAddress;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu9/j1;->g:Ljava/net/SocketAddress;

    .line 2
    .line 3
    return-void
.end method

.method public r(I)V
    .locals 4

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    const-wide/16 v0, 0x3e8

    .line 4
    .line 5
    int-to-long v2, p1

    .line 6
    mul-long/2addr v2, v0

    .line 7
    iput-wide v2, p0, Lu9/j1;->k:J

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    const-string v0, "timeout cannot be negative"

    .line 13
    .line 14
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1
.end method
