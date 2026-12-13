.class public Lu9/N;
.super Lu9/v0;
.source "LOCRecord.java"


# static fields
.field public static s:Ljava/text/NumberFormat;

.field public static t:Ljava/text/NumberFormat;


# instance fields
.field public m:J

.field public n:J

.field public o:J

.field public p:J

.field public q:J

.field public r:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/text/DecimalFormat;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/text/DecimalFormat;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lu9/N;->s:Ljava/text/NumberFormat;

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    invoke-virtual {v0, v1}, Ljava/text/NumberFormat;->setMinimumIntegerDigits(I)V

    .line 10
    .line 11
    .line 12
    new-instance v0, Ljava/text/DecimalFormat;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/text/DecimalFormat;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lu9/N;->t:Ljava/text/NumberFormat;

    .line 18
    .line 19
    const/4 v1, 0x3

    .line 20
    invoke-virtual {v0, v1}, Ljava/text/NumberFormat;->setMinimumIntegerDigits(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lu9/v0;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static I(I)J
    .locals 5

    .line 1
    shr-int/lit8 v0, p0, 0x4

    .line 2
    .line 3
    int-to-long v0, v0

    .line 4
    and-int/lit8 p0, p0, 0xf

    .line 5
    .line 6
    const-wide/16 v2, 0x9

    .line 7
    .line 8
    cmp-long v2, v0, v2

    .line 9
    .line 10
    if-gtz v2, :cond_1

    .line 11
    .line 12
    const/16 v2, 0x9

    .line 13
    .line 14
    if-gt p0, v2, :cond_1

    .line 15
    .line 16
    :goto_0
    add-int/lit8 v2, p0, -0x1

    .line 17
    .line 18
    if-lez p0, :cond_0

    .line 19
    .line 20
    const-wide/16 v3, 0xa

    .line 21
    .line 22
    mul-long/2addr v0, v3

    .line 23
    move p0, v2

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-wide v0

    .line 26
    :cond_1
    new-instance p0, Lu9/f1;

    .line 27
    .line 28
    const-string v0, "Invalid LOC Encoding"

    .line 29
    .line 30
    invoke-direct {p0, v0}, Lu9/f1;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0
.end method


# virtual methods
.method public A(Lu9/u;Lu9/n;Z)V
    .locals 0

    .line 1
    const/4 p2, 0x0

    .line 2
    invoke-virtual {p1, p2}, Lu9/u;->l(I)V

    .line 3
    .line 4
    .line 5
    iget-wide p2, p0, Lu9/N;->m:J

    .line 6
    .line 7
    invoke-virtual {p0, p2, p3}, Lu9/N;->L(J)I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    invoke-virtual {p1, p2}, Lu9/u;->l(I)V

    .line 12
    .line 13
    .line 14
    iget-wide p2, p0, Lu9/N;->n:J

    .line 15
    .line 16
    invoke-virtual {p0, p2, p3}, Lu9/N;->L(J)I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    invoke-virtual {p1, p2}, Lu9/u;->l(I)V

    .line 21
    .line 22
    .line 23
    iget-wide p2, p0, Lu9/N;->o:J

    .line 24
    .line 25
    invoke-virtual {p0, p2, p3}, Lu9/N;->L(J)I

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    invoke-virtual {p1, p2}, Lu9/u;->l(I)V

    .line 30
    .line 31
    .line 32
    iget-wide p2, p0, Lu9/N;->p:J

    .line 33
    .line 34
    invoke-virtual {p1, p2, p3}, Lu9/u;->k(J)V

    .line 35
    .line 36
    .line 37
    iget-wide p2, p0, Lu9/N;->q:J

    .line 38
    .line 39
    invoke-virtual {p1, p2, p3}, Lu9/u;->k(J)V

    .line 40
    .line 41
    .line 42
    iget-wide p2, p0, Lu9/N;->r:J

    .line 43
    .line 44
    invoke-virtual {p1, p2, p3}, Lu9/u;->k(J)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final J(JCC)Ljava/lang/String;
    .locals 8

    .line 1
    new-instance v7, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v7}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    const-wide v0, 0x80000000L

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    sub-long/2addr p1, v0

    .line 12
    const-wide/16 v0, 0x0

    .line 13
    .line 14
    cmp-long v0, p1, v0

    .line 15
    .line 16
    if-gez v0, :cond_0

    .line 17
    .line 18
    neg-long p1, p1

    .line 19
    move p3, p4

    .line 20
    :cond_0
    const-wide/32 v0, 0x36ee80

    .line 21
    .line 22
    .line 23
    div-long v2, p1, v0

    .line 24
    .line 25
    invoke-virtual {v7, v2, v3}, Ljava/lang/StringBuffer;->append(J)Ljava/lang/StringBuffer;

    .line 26
    .line 27
    .line 28
    rem-long/2addr p1, v0

    .line 29
    const-string p4, " "

    .line 30
    .line 31
    invoke-virtual {v7, p4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 32
    .line 33
    .line 34
    const-wide/32 v0, 0xea60

    .line 35
    .line 36
    .line 37
    div-long v2, p1, v0

    .line 38
    .line 39
    invoke-virtual {v7, v2, v3}, Ljava/lang/StringBuffer;->append(J)Ljava/lang/StringBuffer;

    .line 40
    .line 41
    .line 42
    rem-long v3, p1, v0

    .line 43
    .line 44
    invoke-virtual {v7, p4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 45
    .line 46
    .line 47
    sget-object v2, Lu9/N;->t:Ljava/text/NumberFormat;

    .line 48
    .line 49
    const-wide/16 v5, 0x3e8

    .line 50
    .line 51
    move-object v0, p0

    .line 52
    move-object v1, v7

    .line 53
    invoke-virtual/range {v0 .. v6}, Lu9/N;->K(Ljava/lang/StringBuffer;Ljava/text/NumberFormat;JJ)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v7, p4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v7, p3}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    return-object p1
.end method

.method public final K(Ljava/lang/StringBuffer;Ljava/text/NumberFormat;JJ)V
    .locals 2

    .line 1
    div-long v0, p3, p5

    .line 2
    .line 3
    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuffer;->append(J)Ljava/lang/StringBuffer;

    .line 4
    .line 5
    .line 6
    rem-long/2addr p3, p5

    .line 7
    const-wide/16 p5, 0x0

    .line 8
    .line 9
    cmp-long p5, p3, p5

    .line 10
    .line 11
    if-eqz p5, :cond_0

    .line 12
    .line 13
    const-string p5, "."

    .line 14
    .line 15
    invoke-virtual {p1, p5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2, p3, p4}, Ljava/text/NumberFormat;->format(J)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final L(J)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    const-wide/16 v1, 0x9

    .line 3
    .line 4
    cmp-long v1, p1, v1

    .line 5
    .line 6
    if-lez v1, :cond_0

    .line 7
    .line 8
    add-int/lit8 v0, v0, 0x1

    .line 9
    .line 10
    int-to-byte v0, v0

    .line 11
    const-wide/16 v1, 0xa

    .line 12
    .line 13
    div-long/2addr p1, v1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v1, 0x4

    .line 16
    shl-long/2addr p1, v1

    .line 17
    int-to-long v0, v0

    .line 18
    add-long/2addr p1, v0

    .line 19
    long-to-int p1, p1

    .line 20
    return p1
.end method

.method public o()Lu9/v0;
    .locals 1

    .line 1
    new-instance v0, Lu9/N;

    .line 2
    .line 3
    invoke-direct {v0}, Lu9/N;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public y(Lu9/s;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lu9/s;->j()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lu9/s;->j()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static {v0}, Lu9/N;->I(I)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    iput-wide v0, p0, Lu9/N;->m:J

    .line 16
    .line 17
    invoke-virtual {p1}, Lu9/s;->j()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {v0}, Lu9/N;->I(I)J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    iput-wide v0, p0, Lu9/N;->n:J

    .line 26
    .line 27
    invoke-virtual {p1}, Lu9/s;->j()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-static {v0}, Lu9/N;->I(I)J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    iput-wide v0, p0, Lu9/N;->o:J

    .line 36
    .line 37
    invoke-virtual {p1}, Lu9/s;->i()J

    .line 38
    .line 39
    .line 40
    move-result-wide v0

    .line 41
    iput-wide v0, p0, Lu9/N;->p:J

    .line 42
    .line 43
    invoke-virtual {p1}, Lu9/s;->i()J

    .line 44
    .line 45
    .line 46
    move-result-wide v0

    .line 47
    iput-wide v0, p0, Lu9/N;->q:J

    .line 48
    .line 49
    invoke-virtual {p1}, Lu9/s;->i()J

    .line 50
    .line 51
    .line 52
    move-result-wide v0

    .line 53
    iput-wide v0, p0, Lu9/N;->r:J

    .line 54
    .line 55
    return-void

    .line 56
    :cond_0
    new-instance p1, Lu9/f1;

    .line 57
    .line 58
    const-string v0, "Invalid LOC version"

    .line 59
    .line 60
    invoke-direct {p1, v0}, Lu9/f1;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p1
.end method

.method public z()Ljava/lang/String;
    .locals 9

    .line 1
    new-instance v7, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v7}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lu9/N;->p:J

    .line 7
    .line 8
    const/16 v2, 0x4e

    .line 9
    .line 10
    const/16 v3, 0x53

    .line 11
    .line 12
    invoke-virtual {p0, v0, v1, v2, v3}, Lu9/N;->J(JCC)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v7, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 17
    .line 18
    .line 19
    const-string v0, " "

    .line 20
    .line 21
    invoke-virtual {v7, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 22
    .line 23
    .line 24
    iget-wide v1, p0, Lu9/N;->q:J

    .line 25
    .line 26
    const/16 v3, 0x45

    .line 27
    .line 28
    const/16 v4, 0x57

    .line 29
    .line 30
    invoke-virtual {p0, v1, v2, v3, v4}, Lu9/N;->J(JCC)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v7, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v7, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 38
    .line 39
    .line 40
    sget-object v2, Lu9/N;->s:Ljava/text/NumberFormat;

    .line 41
    .line 42
    iget-wide v0, p0, Lu9/N;->r:J

    .line 43
    .line 44
    const-wide/32 v3, 0x989680

    .line 45
    .line 46
    .line 47
    sub-long v3, v0, v3

    .line 48
    .line 49
    const-wide/16 v5, 0x64

    .line 50
    .line 51
    move-object v0, p0

    .line 52
    move-object v1, v7

    .line 53
    invoke-virtual/range {v0 .. v6}, Lu9/N;->K(Ljava/lang/StringBuffer;Ljava/text/NumberFormat;JJ)V

    .line 54
    .line 55
    .line 56
    const-string v8, "m "

    .line 57
    .line 58
    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 59
    .line 60
    .line 61
    sget-object v2, Lu9/N;->s:Ljava/text/NumberFormat;

    .line 62
    .line 63
    iget-wide v3, p0, Lu9/N;->m:J

    .line 64
    .line 65
    invoke-virtual/range {v0 .. v6}, Lu9/N;->K(Ljava/lang/StringBuffer;Ljava/text/NumberFormat;JJ)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 69
    .line 70
    .line 71
    sget-object v2, Lu9/N;->s:Ljava/text/NumberFormat;

    .line 72
    .line 73
    iget-wide v3, p0, Lu9/N;->n:J

    .line 74
    .line 75
    invoke-virtual/range {v0 .. v6}, Lu9/N;->K(Ljava/lang/StringBuffer;Ljava/text/NumberFormat;JJ)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 79
    .line 80
    .line 81
    sget-object v2, Lu9/N;->s:Ljava/text/NumberFormat;

    .line 82
    .line 83
    iget-wide v3, p0, Lu9/N;->o:J

    .line 84
    .line 85
    invoke-virtual/range {v0 .. v6}, Lu9/N;->K(Ljava/lang/StringBuffer;Ljava/text/NumberFormat;JJ)V

    .line 86
    .line 87
    .line 88
    const-string v0, "m"

    .line 89
    .line 90
    invoke-virtual {v7, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    return-object v0
.end method
