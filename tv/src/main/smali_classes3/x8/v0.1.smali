.class public abstract Lx8/v0;
.super Ljava/lang/Object;
.source "Record.java"

# interfaces
.implements Ljava/lang/Cloneable;
.implements Ljava/lang/Comparable;
.implements Ljava/io/Serializable;


# static fields
.field public static final l:Ljava/text/DecimalFormat;


# instance fields
.field public e:Lx8/j0;

.field public i:I

.field public j:I

.field public k:J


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
    sput-object v0, Lx8/v0;->l:Ljava/text/DecimalFormat;

    .line 7
    .line 8
    const/4 v1, 0x3

    .line 9
    invoke-virtual {v0, v1}, Ljava/text/DecimalFormat;->setMinimumIntegerDigits(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lx8/j0;IIJ)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-virtual {p1}, Lx8/j0;->q()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 4
    invoke-static {p2}, Lx8/X0;->a(I)V

    .line 5
    invoke-static {p3}, Lx8/o;->a(I)V

    .line 6
    invoke-static {p4, p5}, Lx8/T0;->a(J)V

    .line 7
    iput-object p1, p0, Lx8/v0;->e:Lx8/j0;

    .line 8
    iput p2, p0, Lx8/v0;->i:I

    .line 9
    iput p3, p0, Lx8/v0;->j:I

    .line 10
    iput-wide p4, p0, Lx8/v0;->k:J

    return-void

    .line 11
    :cond_0
    new-instance p2, Lx8/w0;

    invoke-direct {p2, p1}, Lx8/w0;-><init>(Lx8/j0;)V

    throw p2
.end method

.method public static H([B)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "\\# "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 9
    .line 10
    .line 11
    array-length v1, p0

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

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
    invoke-static {p0}, Lz8/a;->a([B)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {v0, p0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method public static d([BZ)Ljava/lang/String;
    .locals 7

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    const/16 v1, 0x22

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 v2, 0x0

    .line 14
    :goto_0
    array-length v3, p0

    .line 15
    if-ge v2, v3, :cond_5

    .line 16
    .line 17
    aget-byte v3, p0, v2

    .line 18
    .line 19
    and-int/lit16 v3, v3, 0xff

    .line 20
    .line 21
    const/16 v4, 0x20

    .line 22
    .line 23
    const/16 v5, 0x5c

    .line 24
    .line 25
    if-lt v3, v4, :cond_4

    .line 26
    .line 27
    const/16 v4, 0x7f

    .line 28
    .line 29
    if-lt v3, v4, :cond_1

    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_1
    if-eq v3, v1, :cond_3

    .line 33
    .line 34
    if-ne v3, v5, :cond_2

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    int-to-char v3, v3

    .line 38
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 39
    .line 40
    .line 41
    goto :goto_3

    .line 42
    :cond_3
    :goto_1
    invoke-virtual {v0, v5}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 43
    .line 44
    .line 45
    int-to-char v3, v3

    .line 46
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 47
    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_4
    :goto_2
    invoke-virtual {v0, v5}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 51
    .line 52
    .line 53
    sget-object v4, Lx8/v0;->l:Ljava/text/DecimalFormat;

    .line 54
    .line 55
    int-to-long v5, v3

    .line 56
    invoke-virtual {v4, v5, v6}, Ljava/text/NumberFormat;->format(J)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 61
    .line 62
    .line 63
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_5
    if-eqz p1, :cond_6

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 69
    .line 70
    .line 71
    :cond_6
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    return-object p0
.end method

.method public static e(Ljava/lang/String;Lx8/j0;)Lx8/j0;
    .locals 0

    .line 1
    invoke-virtual {p1}, Lx8/j0;->q()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p0, Lx8/w0;

    .line 9
    .line 10
    invoke-direct {p0, p1}, Lx8/w0;-><init>(Lx8/j0;)V

    .line 11
    .line 12
    .line 13
    throw p0
.end method

.method public static f(Ljava/lang/String;I)I
    .locals 3

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    const v0, 0xffff

    .line 4
    .line 5
    .line 6
    if-gt p1, v0, :cond_0

    .line 7
    .line 8
    return p1

    .line 9
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 10
    .line 11
    new-instance v1, Ljava/lang/StringBuffer;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuffer;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v2, "\""

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 22
    .line 23
    .line 24
    const-string p0, "\" "

    .line 25
    .line 26
    invoke-virtual {v1, p0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 30
    .line 31
    .line 32
    const-string p0, " must be an unsigned 16 "

    .line 33
    .line 34
    invoke-virtual {v1, p0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 35
    .line 36
    .line 37
    const-string p0, "bit value"

    .line 38
    .line 39
    invoke-virtual {v1, p0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw v0
.end method

.method public static g(Ljava/lang/String;J)J
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v0, p1, v0

    .line 4
    .line 5
    if-ltz v0, :cond_0

    .line 6
    .line 7
    const-wide v0, 0xffffffffL

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    cmp-long v0, p1, v0

    .line 13
    .line 14
    if-gtz v0, :cond_0

    .line 15
    .line 16
    return-wide p1

    .line 17
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 18
    .line 19
    new-instance v1, Ljava/lang/StringBuffer;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/lang/StringBuffer;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v2, "\""

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, p0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 30
    .line 31
    .line 32
    const-string p0, "\" "

    .line 33
    .line 34
    invoke-virtual {v1, p0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuffer;->append(J)Ljava/lang/StringBuffer;

    .line 38
    .line 39
    .line 40
    const-string p0, " must be an unsigned 32 "

    .line 41
    .line 42
    invoke-virtual {v1, p0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 43
    .line 44
    .line 45
    const-string p0, "bit value"

    .line 46
    .line 47
    invoke-virtual {v1, p0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw v0
.end method

.method public static j(Lx8/s;IZ)Lx8/v0;
    .locals 7

    .line 1
    new-instance v0, Lx8/j0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lx8/j0;-><init>(Lx8/s;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lx8/s;->h()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-virtual {p0}, Lx8/s;->h()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    invoke-static {v0, v1, v2}, Lx8/v0;->t(Lx8/j0;II)Lx8/v0;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_0
    invoke-virtual {p0}, Lx8/s;->i()J

    .line 22
    .line 23
    .line 24
    move-result-wide v3

    .line 25
    invoke-virtual {p0}, Lx8/s;->h()I

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    if-nez v5, :cond_2

    .line 30
    .line 31
    if-eqz p2, :cond_2

    .line 32
    .line 33
    const/4 p2, 0x1

    .line 34
    if-eq p1, p2, :cond_1

    .line 35
    .line 36
    const/4 p2, 0x2

    .line 37
    if-ne p1, p2, :cond_2

    .line 38
    .line 39
    :cond_1
    invoke-static {v0, v1, v2, v3, v4}, Lx8/v0;->u(Lx8/j0;IIJ)Lx8/v0;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :cond_2
    move-object v6, p0

    .line 45
    invoke-static/range {v0 .. v6}, Lx8/v0;->v(Lx8/j0;IIJILx8/s;)Lx8/v0;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0
.end method

.method public static final m(Lx8/j0;IIJZ)Lx8/v0;
    .locals 0

    .line 1
    if-eqz p5, :cond_1

    .line 2
    .line 3
    invoke-static {p1}, Lx8/X0;->b(I)Lx8/v0;

    .line 4
    .line 5
    .line 6
    move-result-object p5

    .line 7
    if-eqz p5, :cond_0

    .line 8
    .line 9
    invoke-virtual {p5}, Lx8/v0;->p()Lx8/v0;

    .line 10
    .line 11
    .line 12
    move-result-object p5

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p5, Lx8/c1;

    .line 15
    .line 16
    invoke-direct {p5}, Lx8/c1;-><init>()V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    new-instance p5, Lx8/x;

    .line 21
    .line 22
    invoke-direct {p5}, Lx8/x;-><init>()V

    .line 23
    .line 24
    .line 25
    :goto_0
    iput-object p0, p5, Lx8/v0;->e:Lx8/j0;

    .line 26
    .line 27
    iput p1, p5, Lx8/v0;->i:I

    .line 28
    .line 29
    iput p2, p5, Lx8/v0;->j:I

    .line 30
    .line 31
    iput-wide p3, p5, Lx8/v0;->k:J

    .line 32
    .line 33
    return-object p5
.end method

.method public static t(Lx8/j0;II)Lx8/v0;
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-static {p0, p1, p2, v0, v1}, Lx8/v0;->u(Lx8/j0;IIJ)Lx8/v0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static u(Lx8/j0;IIJ)Lx8/v0;
    .locals 7

    .line 1
    invoke-virtual {p0}, Lx8/j0;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, Lx8/X0;->a(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {p2}, Lx8/o;->a(I)V

    .line 11
    .line 12
    .line 13
    invoke-static {p3, p4}, Lx8/T0;->a(J)V

    .line 14
    .line 15
    .line 16
    const/4 v6, 0x0

    .line 17
    move-object v1, p0

    .line 18
    move v2, p1

    .line 19
    move v3, p2

    .line 20
    move-wide v4, p3

    .line 21
    invoke-static/range {v1 .. v6}, Lx8/v0;->m(Lx8/j0;IIJZ)Lx8/v0;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_0
    new-instance p1, Lx8/w0;

    .line 27
    .line 28
    invoke-direct {p1, p0}, Lx8/w0;-><init>(Lx8/j0;)V

    .line 29
    .line 30
    .line 31
    throw p1
.end method

.method public static v(Lx8/j0;IIJILx8/s;)Lx8/v0;
    .locals 7

    .line 1
    if-eqz p6, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    :goto_0
    move v6, v0

    .line 5
    goto :goto_1

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    goto :goto_0

    .line 8
    :goto_1
    move-object v1, p0

    .line 9
    move v2, p1

    .line 10
    move v3, p2

    .line 11
    move-wide v4, p3

    .line 12
    invoke-static/range {v1 .. v6}, Lx8/v0;->m(Lx8/j0;IIJZ)Lx8/v0;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p6, :cond_3

    .line 17
    .line 18
    invoke-virtual {p6}, Lx8/s;->k()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-lt p1, p5, :cond_2

    .line 23
    .line 24
    invoke-virtual {p6, p5}, Lx8/s;->q(I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p6}, Lx8/v0;->y(Lx8/s;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p6}, Lx8/s;->k()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-gtz p1, :cond_1

    .line 35
    .line 36
    invoke-virtual {p6}, Lx8/s;->a()V

    .line 37
    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_1
    new-instance p0, Lx8/f1;

    .line 41
    .line 42
    const-string p1, "invalid record length"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Lx8/f1;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    new-instance p0, Lx8/f1;

    .line 49
    .line 50
    const-string p1, "truncated record"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Lx8/f1;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_3
    :goto_2
    return-object p0
.end method


# virtual methods
.method public abstract A(Lx8/u;Lx8/n;Z)V
.end method

.method public B(Lx8/v0;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lx8/v0;->q()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Lx8/v0;->q()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iget v0, p0, Lx8/v0;->j:I

    .line 12
    .line 13
    iget v1, p1, Lx8/v0;->j:I

    .line 14
    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lx8/v0;->e:Lx8/j0;

    .line 18
    .line 19
    iget-object p1, p1, Lx8/v0;->e:Lx8/j0;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Lx8/j0;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p1, 0x0

    .line 30
    :goto_0
    return p1
.end method

.method public C(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lx8/v0;->k:J

    .line 2
    .line 3
    return-void
.end method

.method public D(Lx8/u;ILx8/n;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lx8/v0;->e:Lx8/j0;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p3}, Lx8/j0;->z(Lx8/u;Lx8/n;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lx8/v0;->i:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lx8/u;->i(I)V

    .line 9
    .line 10
    .line 11
    iget v0, p0, Lx8/v0;->j:I

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lx8/u;->i(I)V

    .line 14
    .line 15
    .line 16
    if-nez p2, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-wide v0, p0, Lx8/v0;->k:J

    .line 20
    .line 21
    invoke-virtual {p1, v0, v1}, Lx8/u;->k(J)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Lx8/u;->b()I

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-virtual {p1, v0}, Lx8/u;->i(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, p1, p3, v0}, Lx8/v0;->A(Lx8/u;Lx8/n;Z)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Lx8/u;->b()I

    .line 36
    .line 37
    .line 38
    move-result p3

    .line 39
    sub-int/2addr p3, p2

    .line 40
    add-int/lit8 p3, p3, -0x2

    .line 41
    .line 42
    invoke-virtual {p1, p3, p2}, Lx8/u;->j(II)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public E(I)[B
    .locals 2

    .line 1
    new-instance v0, Lx8/u;

    .line 2
    .line 3
    invoke-direct {v0}, Lx8/u;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {p0, v0, p1, v1}, Lx8/v0;->D(Lx8/u;ILx8/n;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lx8/u;->e()[B

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final F(Lx8/u;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lx8/v0;->e:Lx8/j0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lx8/j0;->B(Lx8/u;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lx8/v0;->i:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lx8/u;->i(I)V

    .line 9
    .line 10
    .line 11
    iget v0, p0, Lx8/v0;->j:I

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lx8/u;->i(I)V

    .line 14
    .line 15
    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    const-wide/16 v0, 0x0

    .line 19
    .line 20
    invoke-virtual {p1, v0, v1}, Lx8/u;->k(J)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-wide v0, p0, Lx8/v0;->k:J

    .line 25
    .line 26
    invoke-virtual {p1, v0, v1}, Lx8/u;->k(J)V

    .line 27
    .line 28
    .line 29
    :goto_0
    invoke-virtual {p1}, Lx8/u;->b()I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    const/4 v0, 0x0

    .line 34
    invoke-virtual {p1, v0}, Lx8/u;->i(I)V

    .line 35
    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    const/4 v1, 0x1

    .line 39
    invoke-virtual {p0, p1, v0, v1}, Lx8/v0;->A(Lx8/u;Lx8/n;Z)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1}, Lx8/u;->b()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    sub-int/2addr v0, p2

    .line 47
    add-int/lit8 v0, v0, -0x2

    .line 48
    .line 49
    invoke-virtual {p1, v0, p2}, Lx8/u;->j(II)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final G(Z)[B
    .locals 1

    .line 1
    new-instance v0, Lx8/u;

    .line 2
    .line 3
    invoke-direct {v0}, Lx8/u;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0, p1}, Lx8/v0;->F(Lx8/u;Z)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Lx8/u;->e()[B

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public compareTo(Ljava/lang/Object;)I
    .locals 4

    .line 1
    check-cast p1, Lx8/v0;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-ne p0, p1, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    iget-object v1, p0, Lx8/v0;->e:Lx8/j0;

    .line 8
    .line 9
    iget-object v2, p1, Lx8/v0;->e:Lx8/j0;

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Lx8/j0;->compareTo(Ljava/lang/Object;)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    return v1

    .line 18
    :cond_1
    iget v1, p0, Lx8/v0;->j:I

    .line 19
    .line 20
    iget v2, p1, Lx8/v0;->j:I

    .line 21
    .line 22
    sub-int/2addr v1, v2

    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    return v1

    .line 26
    :cond_2
    iget v1, p0, Lx8/v0;->i:I

    .line 27
    .line 28
    iget v2, p1, Lx8/v0;->i:I

    .line 29
    .line 30
    sub-int/2addr v1, v2

    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    return v1

    .line 34
    :cond_3
    invoke-virtual {p0}, Lx8/v0;->x()[B

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p1}, Lx8/v0;->x()[B

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    :goto_0
    array-length v2, v1

    .line 43
    if-ge v0, v2, :cond_5

    .line 44
    .line 45
    array-length v2, p1

    .line 46
    if-ge v0, v2, :cond_5

    .line 47
    .line 48
    aget-byte v2, v1, v0

    .line 49
    .line 50
    and-int/lit16 v2, v2, 0xff

    .line 51
    .line 52
    aget-byte v3, p1, v0

    .line 53
    .line 54
    and-int/lit16 v3, v3, 0xff

    .line 55
    .line 56
    sub-int/2addr v2, v3

    .line 57
    if-eqz v2, :cond_4

    .line 58
    .line 59
    return v2

    .line 60
    :cond_4
    add-int/lit8 v0, v0, 0x1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_5
    array-length v0, v1

    .line 64
    array-length p1, p1

    .line 65
    sub-int/2addr v0, p1

    .line 66
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_2

    .line 3
    .line 4
    instance-of v1, p1, Lx8/v0;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    check-cast p1, Lx8/v0;

    .line 10
    .line 11
    iget v1, p0, Lx8/v0;->i:I

    .line 12
    .line 13
    iget v2, p1, Lx8/v0;->i:I

    .line 14
    .line 15
    if-ne v1, v2, :cond_2

    .line 16
    .line 17
    iget v1, p0, Lx8/v0;->j:I

    .line 18
    .line 19
    iget v2, p1, Lx8/v0;->j:I

    .line 20
    .line 21
    if-ne v1, v2, :cond_2

    .line 22
    .line 23
    iget-object v1, p0, Lx8/v0;->e:Lx8/j0;

    .line 24
    .line 25
    iget-object v2, p1, Lx8/v0;->e:Lx8/j0;

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Lx8/j0;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-nez v1, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-virtual {p0}, Lx8/v0;->x()[B

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p1}, Lx8/v0;->x()[B

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {v0, p1}, Ljava/util/Arrays;->equals([B[B)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    return p1

    .line 47
    :cond_2
    :goto_0
    return v0
.end method

.method public hashCode()I
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lx8/v0;->G(Z)[B

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    const/4 v1, 0x0

    .line 7
    move v2, v1

    .line 8
    :goto_0
    array-length v3, v0

    .line 9
    if-ge v1, v3, :cond_0

    .line 10
    .line 11
    shl-int/lit8 v3, v2, 0x3

    .line 12
    .line 13
    aget-byte v4, v0, v1

    .line 14
    .line 15
    and-int/lit16 v4, v4, 0xff

    .line 16
    .line 17
    add-int/2addr v3, v4

    .line 18
    add-int/2addr v2, v3

    .line 19
    add-int/lit8 v1, v1, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return v2
.end method

.method public i()Lx8/v0;
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lx8/v0;
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :catch_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public k()Lx8/j0;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public l()I
    .locals 1

    .line 1
    iget v0, p0, Lx8/v0;->j:I

    .line 2
    .line 3
    return v0
.end method

.method public o()Lx8/j0;
    .locals 1

    .line 1
    iget-object v0, p0, Lx8/v0;->e:Lx8/j0;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract p()Lx8/v0;
.end method

.method public q()I
    .locals 2

    .line 1
    iget v0, p0, Lx8/v0;->i:I

    .line 2
    .line 3
    const/16 v1, 0x2e

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    move-object v0, p0

    .line 8
    check-cast v0, Lx8/r0;

    .line 9
    .line 10
    invoke-virtual {v0}, Lx8/C0;->I()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    :cond_0
    return v0
.end method

.method public r()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lx8/v0;->k:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public s()I
    .locals 1

    .line 1
    iget v0, p0, Lx8/v0;->i:I

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lx8/v0;->e:Lx8/j0;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->length()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/16 v2, 0x8

    .line 16
    .line 17
    const-string v3, "\t"

    .line 18
    .line 19
    if-ge v1, v2, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 22
    .line 23
    .line 24
    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->length()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const/16 v2, 0x10

    .line 29
    .line 30
    if-ge v1, v2, :cond_1

    .line 31
    .line 32
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 33
    .line 34
    .line 35
    :cond_1
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 36
    .line 37
    .line 38
    const-string v1, "BINDTTL"

    .line 39
    .line 40
    invoke-static {v1}, Lx8/n0;->a(Ljava/lang/String;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    iget-wide v1, p0, Lx8/v0;->k:J

    .line 47
    .line 48
    invoke-static {v1, v2}, Lx8/T0;->b(J)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    iget-wide v1, p0, Lx8/v0;->k:J

    .line 57
    .line 58
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuffer;->append(J)Ljava/lang/StringBuffer;

    .line 59
    .line 60
    .line 61
    :goto_0
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 62
    .line 63
    .line 64
    iget v1, p0, Lx8/v0;->j:I

    .line 65
    .line 66
    const/4 v2, 0x1

    .line 67
    if-ne v1, v2, :cond_3

    .line 68
    .line 69
    const-string v1, "noPrintIN"

    .line 70
    .line 71
    invoke-static {v1}, Lx8/n0;->a(Ljava/lang/String;)Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-nez v1, :cond_4

    .line 76
    .line 77
    :cond_3
    iget v1, p0, Lx8/v0;->j:I

    .line 78
    .line 79
    invoke-static {v1}, Lx8/o;->b(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 87
    .line 88
    .line 89
    :cond_4
    iget v1, p0, Lx8/v0;->i:I

    .line 90
    .line 91
    invoke-static {v1}, Lx8/X0;->d(I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0}, Lx8/v0;->z()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    const-string v2, ""

    .line 103
    .line 104
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    if-nez v2, :cond_5

    .line 109
    .line 110
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 114
    .line 115
    .line 116
    :cond_5
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    return-object v0
.end method

.method public w()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lx8/v0;->z()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public x()[B
    .locals 3

    .line 1
    new-instance v0, Lx8/u;

    .line 2
    .line 3
    invoke-direct {v0}, Lx8/u;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-virtual {p0, v0, v1, v2}, Lx8/v0;->A(Lx8/u;Lx8/n;Z)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lx8/u;->e()[B

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public abstract y(Lx8/s;)V
.end method

.method public abstract z()Ljava/lang/String;
.end method
