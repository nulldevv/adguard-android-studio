.class public Lx8/e1;
.super Lx8/v0;
.source "WKSRecord.java"


# instance fields
.field public m:[B

.field public n:I

.field public o:[I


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
    iget-object p2, p0, Lx8/e1;->m:[B

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lx8/u;->f([B)V

    .line 4
    .line 5
    .line 6
    iget p2, p0, Lx8/e1;->n:I

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lx8/u;->l(I)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Lx8/e1;->o:[I

    .line 12
    .line 13
    array-length p3, p2

    .line 14
    const/4 v0, 0x1

    .line 15
    sub-int/2addr p3, v0

    .line 16
    aget p2, p2, p3

    .line 17
    .line 18
    div-int/lit8 p2, p2, 0x8

    .line 19
    .line 20
    add-int/2addr p2, v0

    .line 21
    new-array p2, p2, [B

    .line 22
    .line 23
    const/4 p3, 0x0

    .line 24
    :goto_0
    iget-object v1, p0, Lx8/e1;->o:[I

    .line 25
    .line 26
    array-length v2, v1

    .line 27
    if-ge p3, v2, :cond_0

    .line 28
    .line 29
    aget v1, v1, p3

    .line 30
    .line 31
    div-int/lit8 v2, v1, 0x8

    .line 32
    .line 33
    aget-byte v3, p2, v2

    .line 34
    .line 35
    rem-int/lit8 v1, v1, 0x8

    .line 36
    .line 37
    rsub-int/lit8 v1, v1, 0x7

    .line 38
    .line 39
    shl-int v1, v0, v1

    .line 40
    .line 41
    or-int/2addr v1, v3

    .line 42
    int-to-byte v1, v1

    .line 43
    aput-byte v1, p2, v2

    .line 44
    .line 45
    add-int/lit8 p3, p3, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    invoke-virtual {p1, p2}, Lx8/u;->f([B)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public p()Lx8/v0;
    .locals 1

    .line 1
    new-instance v0, Lx8/e1;

    .line 2
    .line 3
    invoke-direct {v0}, Lx8/e1;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public y(Lx8/s;)V
    .locals 7

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p1, v0}, Lx8/s;->f(I)[B

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    iput-object v0, p0, Lx8/e1;->m:[B

    .line 7
    .line 8
    invoke-virtual {p1}, Lx8/s;->j()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iput v0, p0, Lx8/e1;->n:I

    .line 13
    .line 14
    invoke-virtual {p1}, Lx8/s;->e()[B

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    move v2, v1

    .line 25
    :goto_0
    array-length v3, p1

    .line 26
    if-ge v2, v3, :cond_2

    .line 27
    .line 28
    move v3, v1

    .line 29
    :goto_1
    const/16 v4, 0x8

    .line 30
    .line 31
    if-ge v3, v4, :cond_1

    .line 32
    .line 33
    aget-byte v4, p1, v2

    .line 34
    .line 35
    and-int/lit16 v4, v4, 0xff

    .line 36
    .line 37
    rsub-int/lit8 v5, v3, 0x7

    .line 38
    .line 39
    const/4 v6, 0x1

    .line 40
    shl-int v5, v6, v5

    .line 41
    .line 42
    and-int/2addr v4, v5

    .line 43
    if-eqz v4, :cond_0

    .line 44
    .line 45
    new-instance v4, Ljava/lang/Integer;

    .line 46
    .line 47
    mul-int/lit8 v5, v2, 0x8

    .line 48
    .line 49
    add-int/2addr v5, v3

    .line 50
    invoke-direct {v4, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 51
    .line 52
    .line 53
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    new-array p1, p1, [I

    .line 67
    .line 68
    iput-object p1, p0, Lx8/e1;->o:[I

    .line 69
    .line 70
    :goto_2
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-ge v1, p1, :cond_3

    .line 75
    .line 76
    iget-object p1, p0, Lx8/e1;->o:[I

    .line 77
    .line 78
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    check-cast v2, Ljava/lang/Integer;

    .line 83
    .line 84
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    aput v2, p1, v1

    .line 89
    .line 90
    add-int/lit8 v1, v1, 0x1

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_3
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
    iget-object v1, p0, Lx8/e1;->m:[B

    .line 7
    .line 8
    invoke-static {v1}, Lx8/g;->c([B)Ljava/lang/String;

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
    iget v2, p0, Lx8/e1;->n:I

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    :goto_0
    iget-object v3, p0, Lx8/e1;->o:[I

    .line 27
    .line 28
    array-length v3, v3

    .line 29
    if-ge v2, v3, :cond_0

    .line 30
    .line 31
    new-instance v3, Ljava/lang/StringBuffer;

    .line 32
    .line 33
    invoke-direct {v3}, Ljava/lang/StringBuffer;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 37
    .line 38
    .line 39
    iget-object v4, p0, Lx8/e1;->o:[I

    .line 40
    .line 41
    aget v4, v4, v2

    .line 42
    .line 43
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 51
    .line 52
    .line 53
    add-int/lit8 v2, v2, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    return-object v0
.end method
