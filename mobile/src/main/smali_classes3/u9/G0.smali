.class public Lu9/G0;
.super Lu9/v0;
.source "SRVRecord.java"


# instance fields
.field public m:I

.field public n:I

.field public o:I

.field public p:Lu9/j0;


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
    iget p2, p0, Lu9/G0;->m:I

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lu9/u;->i(I)V

    .line 4
    .line 5
    .line 6
    iget p2, p0, Lu9/G0;->n:I

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lu9/u;->i(I)V

    .line 9
    .line 10
    .line 11
    iget p2, p0, Lu9/G0;->o:I

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lu9/u;->i(I)V

    .line 14
    .line 15
    .line 16
    iget-object p2, p0, Lu9/G0;->p:Lu9/j0;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p2, p1, v0, p3}, Lu9/j0;->A(Lu9/u;Lu9/n;Z)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public k()Lu9/j0;
    .locals 1

    .line 1
    iget-object v0, p0, Lu9/G0;->p:Lu9/j0;

    .line 2
    .line 3
    return-object v0
.end method

.method public o()Lu9/v0;
    .locals 1

    .line 1
    new-instance v0, Lu9/G0;

    .line 2
    .line 3
    invoke-direct {v0}, Lu9/G0;-><init>()V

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
    iput v0, p0, Lu9/G0;->m:I

    .line 6
    .line 7
    invoke-virtual {p1}, Lu9/s;->h()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lu9/G0;->n:I

    .line 12
    .line 13
    invoke-virtual {p1}, Lu9/s;->h()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iput v0, p0, Lu9/G0;->o:I

    .line 18
    .line 19
    new-instance v0, Lu9/j0;

    .line 20
    .line 21
    invoke-direct {v0, p1}, Lu9/j0;-><init>(Lu9/s;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lu9/G0;->p:Lu9/j0;

    .line 25
    .line 26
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
    new-instance v1, Ljava/lang/StringBuffer;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/lang/StringBuffer;-><init>()V

    .line 9
    .line 10
    .line 11
    iget v2, p0, Lu9/G0;->m:I

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 14
    .line 15
    .line 16
    const-string v2, " "

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 26
    .line 27
    .line 28
    new-instance v1, Ljava/lang/StringBuffer;

    .line 29
    .line 30
    invoke-direct {v1}, Ljava/lang/StringBuffer;-><init>()V

    .line 31
    .line 32
    .line 33
    iget v3, p0, Lu9/G0;->n:I

    .line 34
    .line 35
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 46
    .line 47
    .line 48
    new-instance v1, Ljava/lang/StringBuffer;

    .line 49
    .line 50
    invoke-direct {v1}, Ljava/lang/StringBuffer;-><init>()V

    .line 51
    .line 52
    .line 53
    iget v3, p0, Lu9/G0;->o:I

    .line 54
    .line 55
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 66
    .line 67
    .line 68
    iget-object v1, p0, Lu9/G0;->p:Lu9/j0;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    return-object v0
.end method
