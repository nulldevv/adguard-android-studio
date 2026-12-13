.class public Lu9/h;
.super Lu9/v0;
.source "CERTRecord.java"


# instance fields
.field public m:I

.field public n:I

.field public o:I

.field public p:[B


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lu9/v0;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public A(Lu9/u;Lu9/n;Z)V
    .locals 0

    .line 1
    iget p2, p0, Lu9/h;->m:I

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lu9/u;->i(I)V

    .line 4
    .line 5
    .line 6
    iget p2, p0, Lu9/h;->n:I

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lu9/u;->i(I)V

    .line 9
    .line 10
    .line 11
    iget p2, p0, Lu9/h;->o:I

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lu9/u;->l(I)V

    .line 14
    .line 15
    .line 16
    iget-object p2, p0, Lu9/h;->p:[B

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Lu9/u;->f([B)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public o()Lu9/v0;
    .locals 1

    .line 1
    new-instance v0, Lu9/h;

    .line 2
    .line 3
    invoke-direct {v0}, Lu9/h;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public y(Lu9/s;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lu9/s;->h()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lu9/h;->m:I

    .line 6
    .line 7
    invoke-virtual {p1}, Lu9/s;->h()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lu9/h;->n:I

    .line 12
    .line 13
    invoke-virtual {p1}, Lu9/s;->j()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iput v0, p0, Lu9/h;->o:I

    .line 18
    .line 19
    invoke-virtual {p1}, Lu9/s;->e()[B

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Lu9/h;->p:[B

    .line 24
    .line 25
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
    iget v1, p0, Lu9/h;->m:I

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 9
    .line 10
    .line 11
    const-string v1, " "

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 14
    .line 15
    .line 16
    iget v2, p0, Lu9/h;->n:I

    .line 17
    .line 18
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 22
    .line 23
    .line 24
    iget v2, p0, Lu9/h;->o:I

    .line 25
    .line 26
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 27
    .line 28
    .line 29
    iget-object v2, p0, Lu9/h;->p:[B

    .line 30
    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    const-string v2, "multiline"

    .line 34
    .line 35
    invoke-static {v2}, Lu9/n0;->a(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_0

    .line 40
    .line 41
    const-string v1, " (\n"

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 44
    .line 45
    .line 46
    iget-object v1, p0, Lu9/h;->p:[B

    .line 47
    .line 48
    const-string v2, "\t"

    .line 49
    .line 50
    const/4 v3, 0x1

    .line 51
    const/16 v4, 0x40

    .line 52
    .line 53
    invoke-static {v1, v4, v2, v3}, Lw9/c;->a([BILjava/lang/String;Z)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 62
    .line 63
    .line 64
    iget-object v1, p0, Lu9/h;->p:[B

    .line 65
    .line 66
    invoke-static {v1}, Lw9/c;->b([B)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 71
    .line 72
    .line 73
    :cond_1
    :goto_0
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    return-object v0
.end method
