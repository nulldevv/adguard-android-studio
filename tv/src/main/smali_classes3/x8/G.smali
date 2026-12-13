.class public Lx8/G;
.super Lx8/v0;
.source "ISDNRecord.java"


# instance fields
.field public m:[B

.field public n:[B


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
    .locals 0

    .line 1
    iget-object p2, p0, Lx8/G;->m:[B

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lx8/u;->h([B)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lx8/G;->n:[B

    .line 7
    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1, p2}, Lx8/u;->h([B)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public p()Lx8/v0;
    .locals 1

    .line 1
    new-instance v0, Lx8/G;

    .line 2
    .line 3
    invoke-direct {v0}, Lx8/G;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public y(Lx8/s;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lx8/s;->g()[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lx8/G;->m:[B

    .line 6
    .line 7
    invoke-virtual {p1}, Lx8/s;->k()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-lez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Lx8/s;->g()[B

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lx8/G;->n:[B

    .line 18
    .line 19
    :cond_0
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
    iget-object v1, p0, Lx8/G;->m:[B

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-static {v1, v2}, Lx8/v0;->d([BZ)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lx8/G;->n:[B

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    const-string v1, " "

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lx8/G;->n:[B

    .line 26
    .line 27
    invoke-static {v1, v2}, Lx8/v0;->d([BZ)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 32
    .line 33
    .line 34
    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    return-object v0
.end method
