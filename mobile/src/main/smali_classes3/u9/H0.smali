.class public Lu9/H0;
.super Lu9/v0;
.source "SSHFPRecord.java"


# instance fields
.field public m:I

.field public n:I

.field public o:[B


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
    iget p2, p0, Lu9/H0;->m:I

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lu9/u;->l(I)V

    .line 4
    .line 5
    .line 6
    iget p2, p0, Lu9/H0;->n:I

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lu9/u;->l(I)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Lu9/H0;->o:[B

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lu9/u;->f([B)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public o()Lu9/v0;
    .locals 1

    .line 1
    new-instance v0, Lu9/H0;

    .line 2
    .line 3
    invoke-direct {v0}, Lu9/H0;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public y(Lu9/s;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lu9/s;->j()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lu9/H0;->m:I

    .line 6
    .line 7
    invoke-virtual {p1}, Lu9/s;->j()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lu9/H0;->n:I

    .line 12
    .line 13
    invoke-virtual {p1}, Lu9/s;->e()[B

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lu9/H0;->o:[B

    .line 18
    .line 19
    return-void
.end method

.method public z()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lu9/H0;->m:I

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
    iget v2, p0, Lu9/H0;->n:I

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
    iget-object v1, p0, Lu9/H0;->o:[B

    .line 25
    .line 26
    invoke-static {v1}, Lw9/a;->a([B)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    return-object v0
.end method
