.class public Lu9/Z;
.super Lu9/v0;
.source "NAPTRRecord.java"


# instance fields
.field public m:I

.field public n:I

.field public o:[B

.field public p:[B

.field public q:[B

.field public r:Lu9/j0;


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
    .locals 1

    .line 1
    iget p2, p0, Lu9/Z;->m:I

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lu9/u;->i(I)V

    .line 4
    .line 5
    .line 6
    iget p2, p0, Lu9/Z;->n:I

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lu9/u;->i(I)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Lu9/Z;->o:[B

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lu9/u;->h([B)V

    .line 14
    .line 15
    .line 16
    iget-object p2, p0, Lu9/Z;->p:[B

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Lu9/u;->h([B)V

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, Lu9/Z;->q:[B

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Lu9/u;->h([B)V

    .line 24
    .line 25
    .line 26
    iget-object p2, p0, Lu9/Z;->r:Lu9/j0;

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-virtual {p2, p1, v0, p3}, Lu9/j0;->A(Lu9/u;Lu9/n;Z)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public k()Lu9/j0;
    .locals 1

    .line 1
    iget-object v0, p0, Lu9/Z;->r:Lu9/j0;

    .line 2
    .line 3
    return-object v0
.end method

.method public o()Lu9/v0;
    .locals 1

    .line 1
    new-instance v0, Lu9/Z;

    .line 2
    .line 3
    invoke-direct {v0}, Lu9/Z;-><init>()V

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
    iput v0, p0, Lu9/Z;->m:I

    .line 6
    .line 7
    invoke-virtual {p1}, Lu9/s;->h()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lu9/Z;->n:I

    .line 12
    .line 13
    invoke-virtual {p1}, Lu9/s;->g()[B

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lu9/Z;->o:[B

    .line 18
    .line 19
    invoke-virtual {p1}, Lu9/s;->g()[B

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lu9/Z;->p:[B

    .line 24
    .line 25
    invoke-virtual {p1}, Lu9/s;->g()[B

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lu9/Z;->q:[B

    .line 30
    .line 31
    new-instance v0, Lu9/j0;

    .line 32
    .line 33
    invoke-direct {v0, p1}, Lu9/j0;-><init>(Lu9/s;)V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, Lu9/Z;->r:Lu9/j0;

    .line 37
    .line 38
    return-void
.end method

.method public z()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lu9/Z;->m:I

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
    iget v2, p0, Lu9/Z;->n:I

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
    iget-object v2, p0, Lu9/Z;->o:[B

    .line 25
    .line 26
    const/4 v3, 0x1

    .line 27
    invoke-static {v2, v3}, Lu9/v0;->c([BZ)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 35
    .line 36
    .line 37
    iget-object v2, p0, Lu9/Z;->p:[B

    .line 38
    .line 39
    invoke-static {v2, v3}, Lu9/v0;->c([BZ)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 47
    .line 48
    .line 49
    iget-object v2, p0, Lu9/Z;->q:[B

    .line 50
    .line 51
    invoke-static {v2, v3}, Lu9/v0;->c([BZ)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 59
    .line 60
    .line 61
    iget-object v1, p0, Lu9/Z;->r:Lu9/j0;

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    return-object v0
.end method
