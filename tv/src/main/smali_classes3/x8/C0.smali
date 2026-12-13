.class public abstract Lx8/C0;
.super Lx8/v0;
.source "SIGBase.java"


# instance fields
.field public m:I

.field public n:I

.field public o:I

.field public p:J

.field public q:Ljava/util/Date;

.field public r:Ljava/util/Date;

.field public s:I

.field public t:Lx8/j0;

.field public u:[B


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lx8/v0;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public A(Lx8/u;Lx8/n;Z)V
    .locals 4

    .line 1
    iget p2, p0, Lx8/C0;->m:I

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lx8/u;->i(I)V

    .line 4
    .line 5
    .line 6
    iget p2, p0, Lx8/C0;->n:I

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lx8/u;->l(I)V

    .line 9
    .line 10
    .line 11
    iget p2, p0, Lx8/C0;->o:I

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lx8/u;->l(I)V

    .line 14
    .line 15
    .line 16
    iget-wide v0, p0, Lx8/C0;->p:J

    .line 17
    .line 18
    invoke-virtual {p1, v0, v1}, Lx8/u;->k(J)V

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, Lx8/C0;->q:Ljava/util/Date;

    .line 22
    .line 23
    invoke-virtual {p2}, Ljava/util/Date;->getTime()J

    .line 24
    .line 25
    .line 26
    move-result-wide v0

    .line 27
    const-wide/16 v2, 0x3e8

    .line 28
    .line 29
    div-long/2addr v0, v2

    .line 30
    invoke-virtual {p1, v0, v1}, Lx8/u;->k(J)V

    .line 31
    .line 32
    .line 33
    iget-object p2, p0, Lx8/C0;->r:Ljava/util/Date;

    .line 34
    .line 35
    invoke-virtual {p2}, Ljava/util/Date;->getTime()J

    .line 36
    .line 37
    .line 38
    move-result-wide v0

    .line 39
    div-long/2addr v0, v2

    .line 40
    invoke-virtual {p1, v0, v1}, Lx8/u;->k(J)V

    .line 41
    .line 42
    .line 43
    iget p2, p0, Lx8/C0;->s:I

    .line 44
    .line 45
    invoke-virtual {p1, p2}, Lx8/u;->i(I)V

    .line 46
    .line 47
    .line 48
    iget-object p2, p0, Lx8/C0;->t:Lx8/j0;

    .line 49
    .line 50
    const/4 v0, 0x0

    .line 51
    invoke-virtual {p2, p1, v0, p3}, Lx8/j0;->A(Lx8/u;Lx8/n;Z)V

    .line 52
    .line 53
    .line 54
    iget-object p2, p0, Lx8/C0;->u:[B

    .line 55
    .line 56
    invoke-virtual {p1, p2}, Lx8/u;->f([B)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public I()I
    .locals 1

    .line 1
    iget v0, p0, Lx8/C0;->m:I

    .line 2
    .line 3
    return v0
.end method

.method public y(Lx8/s;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Lx8/s;->h()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lx8/C0;->m:I

    .line 6
    .line 7
    invoke-virtual {p1}, Lx8/s;->j()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lx8/C0;->n:I

    .line 12
    .line 13
    invoke-virtual {p1}, Lx8/s;->j()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iput v0, p0, Lx8/C0;->o:I

    .line 18
    .line 19
    invoke-virtual {p1}, Lx8/s;->i()J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    iput-wide v0, p0, Lx8/C0;->p:J

    .line 24
    .line 25
    new-instance v0, Ljava/util/Date;

    .line 26
    .line 27
    invoke-virtual {p1}, Lx8/s;->i()J

    .line 28
    .line 29
    .line 30
    move-result-wide v1

    .line 31
    const-wide/16 v3, 0x3e8

    .line 32
    .line 33
    mul-long/2addr v1, v3

    .line 34
    invoke-direct {v0, v1, v2}, Ljava/util/Date;-><init>(J)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lx8/C0;->q:Ljava/util/Date;

    .line 38
    .line 39
    new-instance v0, Ljava/util/Date;

    .line 40
    .line 41
    invoke-virtual {p1}, Lx8/s;->i()J

    .line 42
    .line 43
    .line 44
    move-result-wide v1

    .line 45
    mul-long/2addr v1, v3

    .line 46
    invoke-direct {v0, v1, v2}, Ljava/util/Date;-><init>(J)V

    .line 47
    .line 48
    .line 49
    iput-object v0, p0, Lx8/C0;->r:Ljava/util/Date;

    .line 50
    .line 51
    invoke-virtual {p1}, Lx8/s;->h()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    iput v0, p0, Lx8/C0;->s:I

    .line 56
    .line 57
    new-instance v0, Lx8/j0;

    .line 58
    .line 59
    invoke-direct {v0, p1}, Lx8/j0;-><init>(Lx8/s;)V

    .line 60
    .line 61
    .line 62
    iput-object v0, p0, Lx8/C0;->t:Lx8/j0;

    .line 63
    .line 64
    invoke-virtual {p1}, Lx8/s;->e()[B

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iput-object p1, p0, Lx8/C0;->u:[B

    .line 69
    .line 70
    return-void
.end method

.method public z()Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lx8/C0;->m:I

    .line 7
    .line 8
    invoke-static {v1}, Lx8/X0;->d(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 13
    .line 14
    .line 15
    const-string v1, " "

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 18
    .line 19
    .line 20
    iget v2, p0, Lx8/C0;->n:I

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 26
    .line 27
    .line 28
    iget v2, p0, Lx8/C0;->o:I

    .line 29
    .line 30
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 34
    .line 35
    .line 36
    iget-wide v2, p0, Lx8/C0;->p:J

    .line 37
    .line 38
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuffer;->append(J)Ljava/lang/StringBuffer;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 42
    .line 43
    .line 44
    const-string v2, "multiline"

    .line 45
    .line 46
    invoke-static {v2}, Lx8/n0;->a(Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_0

    .line 51
    .line 52
    const-string v3, "(\n\t"

    .line 53
    .line 54
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 55
    .line 56
    .line 57
    :cond_0
    iget-object v3, p0, Lx8/C0;->q:Ljava/util/Date;

    .line 58
    .line 59
    invoke-static {v3}, Lx8/A;->a(Ljava/util/Date;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 67
    .line 68
    .line 69
    iget-object v3, p0, Lx8/C0;->r:Ljava/util/Date;

    .line 70
    .line 71
    invoke-static {v3}, Lx8/A;->a(Ljava/util/Date;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 79
    .line 80
    .line 81
    iget v3, p0, Lx8/C0;->s:I

    .line 82
    .line 83
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 87
    .line 88
    .line 89
    iget-object v3, p0, Lx8/C0;->t:Lx8/j0;

    .line 90
    .line 91
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 92
    .line 93
    .line 94
    invoke-static {v2}, Lx8/n0;->a(Ljava/lang/String;)Z

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    if-eqz v2, :cond_1

    .line 99
    .line 100
    const-string v1, "\n"

    .line 101
    .line 102
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 103
    .line 104
    .line 105
    iget-object v1, p0, Lx8/C0;->u:[B

    .line 106
    .line 107
    const-string v2, "\t"

    .line 108
    .line 109
    const/4 v3, 0x1

    .line 110
    const/16 v4, 0x40

    .line 111
    .line 112
    invoke-static {v1, v4, v2, v3}, Lz8/c;->a([BILjava/lang/String;Z)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 117
    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 121
    .line 122
    .line 123
    iget-object v1, p0, Lx8/C0;->u:[B

    .line 124
    .line 125
    invoke-static {v1}, Lz8/c;->b([B)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 130
    .line 131
    .line 132
    :goto_0
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    return-object v0
.end method
