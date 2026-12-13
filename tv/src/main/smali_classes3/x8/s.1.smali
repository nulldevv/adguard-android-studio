.class public Lx8/s;
.super Ljava/lang/Object;
.source "DNSInput.java"


# instance fields
.field public a:[B

.field public b:I

.field public c:I

.field public d:I

.field public e:I


# direct methods
.method public constructor <init>([B)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx8/s;->a:[B

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput v0, p0, Lx8/s;->b:I

    .line 8
    .line 9
    array-length p1, p1

    .line 10
    iput p1, p0, Lx8/s;->c:I

    .line 11
    .line 12
    const/4 p1, -0x1

    .line 13
    iput p1, p0, Lx8/s;->d:I

    .line 14
    .line 15
    iput p1, p0, Lx8/s;->e:I

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lx8/s;->a:[B

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    iput v0, p0, Lx8/s;->c:I

    .line 5
    .line 6
    return-void
.end method

.method public b()I
    .locals 1

    .line 1
    iget v0, p0, Lx8/s;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public c(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lx8/s;->a:[B

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    if-ge p1, v1, :cond_0

    .line 5
    .line 6
    iput p1, p0, Lx8/s;->b:I

    .line 7
    .line 8
    array-length p1, v0

    .line 9
    iput p1, p0, Lx8/s;->c:I

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 13
    .line 14
    const-string v0, "cannot jump past end of input"

    .line 15
    .line 16
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p1
.end method

.method public d([BII)V
    .locals 2

    .line 1
    invoke-virtual {p0, p3}, Lx8/s;->l(I)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lx8/s;->a:[B

    .line 5
    .line 6
    iget v1, p0, Lx8/s;->b:I

    .line 7
    .line 8
    invoke-static {v0, v1, p1, p2, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 9
    .line 10
    .line 11
    iget p1, p0, Lx8/s;->b:I

    .line 12
    .line 13
    add-int/2addr p1, p3

    .line 14
    iput p1, p0, Lx8/s;->b:I

    .line 15
    .line 16
    return-void
.end method

.method public e()[B
    .locals 5

    .line 1
    invoke-virtual {p0}, Lx8/s;->k()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-array v1, v0, [B

    .line 6
    .line 7
    iget-object v2, p0, Lx8/s;->a:[B

    .line 8
    .line 9
    iget v3, p0, Lx8/s;->b:I

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    invoke-static {v2, v3, v1, v4, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 13
    .line 14
    .line 15
    iget v2, p0, Lx8/s;->b:I

    .line 16
    .line 17
    add-int/2addr v2, v0

    .line 18
    iput v2, p0, Lx8/s;->b:I

    .line 19
    .line 20
    return-object v1
.end method

.method public f(I)[B
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, Lx8/s;->l(I)V

    .line 2
    .line 3
    .line 4
    new-array v0, p1, [B

    .line 5
    .line 6
    iget-object v1, p0, Lx8/s;->a:[B

    .line 7
    .line 8
    iget v2, p0, Lx8/s;->b:I

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-static {v1, v2, v0, v3, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 12
    .line 13
    .line 14
    iget v1, p0, Lx8/s;->b:I

    .line 15
    .line 16
    add-int/2addr v1, p1

    .line 17
    iput v1, p0, Lx8/s;->b:I

    .line 18
    .line 19
    return-object v0
.end method

.method public g()[B
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lx8/s;->l(I)V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lx8/s;->a:[B

    .line 6
    .line 7
    iget v1, p0, Lx8/s;->b:I

    .line 8
    .line 9
    add-int/lit8 v2, v1, 0x1

    .line 10
    .line 11
    iput v2, p0, Lx8/s;->b:I

    .line 12
    .line 13
    aget-byte v0, v0, v1

    .line 14
    .line 15
    and-int/lit16 v0, v0, 0xff

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lx8/s;->f(I)[B

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method public h()I
    .locals 5

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0}, Lx8/s;->l(I)V

    .line 3
    .line 4
    .line 5
    iget-object v1, p0, Lx8/s;->a:[B

    .line 6
    .line 7
    iget v2, p0, Lx8/s;->b:I

    .line 8
    .line 9
    add-int/lit8 v3, v2, 0x1

    .line 10
    .line 11
    aget-byte v4, v1, v2

    .line 12
    .line 13
    and-int/lit16 v4, v4, 0xff

    .line 14
    .line 15
    add-int/2addr v2, v0

    .line 16
    iput v2, p0, Lx8/s;->b:I

    .line 17
    .line 18
    aget-byte v0, v1, v3

    .line 19
    .line 20
    and-int/lit16 v0, v0, 0xff

    .line 21
    .line 22
    shl-int/lit8 v1, v4, 0x8

    .line 23
    .line 24
    add-int/2addr v1, v0

    .line 25
    return v1
.end method

.method public i()J
    .locals 7

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, v0}, Lx8/s;->l(I)V

    .line 3
    .line 4
    .line 5
    iget-object v1, p0, Lx8/s;->a:[B

    .line 6
    .line 7
    iget v2, p0, Lx8/s;->b:I

    .line 8
    .line 9
    add-int/lit8 v3, v2, 0x1

    .line 10
    .line 11
    aget-byte v4, v1, v2

    .line 12
    .line 13
    and-int/lit16 v4, v4, 0xff

    .line 14
    .line 15
    add-int/lit8 v5, v2, 0x2

    .line 16
    .line 17
    aget-byte v3, v1, v3

    .line 18
    .line 19
    and-int/lit16 v3, v3, 0xff

    .line 20
    .line 21
    add-int/lit8 v6, v2, 0x3

    .line 22
    .line 23
    aget-byte v5, v1, v5

    .line 24
    .line 25
    and-int/lit16 v5, v5, 0xff

    .line 26
    .line 27
    add-int/2addr v2, v0

    .line 28
    iput v2, p0, Lx8/s;->b:I

    .line 29
    .line 30
    aget-byte v0, v1, v6

    .line 31
    .line 32
    and-int/lit16 v0, v0, 0xff

    .line 33
    .line 34
    int-to-long v1, v4

    .line 35
    const/16 v4, 0x18

    .line 36
    .line 37
    shl-long/2addr v1, v4

    .line 38
    shl-int/lit8 v3, v3, 0x10

    .line 39
    .line 40
    int-to-long v3, v3

    .line 41
    add-long/2addr v1, v3

    .line 42
    shl-int/lit8 v3, v5, 0x8

    .line 43
    .line 44
    int-to-long v3, v3

    .line 45
    add-long/2addr v1, v3

    .line 46
    int-to-long v3, v0

    .line 47
    add-long/2addr v1, v3

    .line 48
    return-wide v1
.end method

.method public j()I
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lx8/s;->l(I)V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lx8/s;->a:[B

    .line 6
    .line 7
    iget v1, p0, Lx8/s;->b:I

    .line 8
    .line 9
    add-int/lit8 v2, v1, 0x1

    .line 10
    .line 11
    iput v2, p0, Lx8/s;->b:I

    .line 12
    .line 13
    aget-byte v0, v0, v1

    .line 14
    .line 15
    and-int/lit16 v0, v0, 0xff

    .line 16
    .line 17
    return v0
.end method

.method public k()I
    .locals 2

    .line 1
    iget v0, p0, Lx8/s;->c:I

    .line 2
    .line 3
    iget v1, p0, Lx8/s;->b:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    return v0
.end method

.method public final l(I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lx8/s;->k()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-gt p1, v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Lx8/f1;

    .line 9
    .line 10
    const-string v0, "end of input"

    .line 11
    .line 12
    invoke-direct {p1, v0}, Lx8/f1;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public m()V
    .locals 2

    .line 1
    iget v0, p0, Lx8/s;->d:I

    .line 2
    .line 3
    if-ltz v0, :cond_0

    .line 4
    .line 5
    iput v0, p0, Lx8/s;->b:I

    .line 6
    .line 7
    iget v0, p0, Lx8/s;->e:I

    .line 8
    .line 9
    iput v0, p0, Lx8/s;->c:I

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    iput v0, p0, Lx8/s;->d:I

    .line 13
    .line 14
    iput v0, p0, Lx8/s;->e:I

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string v1, "no previous state"

    .line 20
    .line 21
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw v0
.end method

.method public n(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lx8/s;->a:[B

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    if-gt p1, v0, :cond_0

    .line 5
    .line 6
    iput p1, p0, Lx8/s;->c:I

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 10
    .line 11
    const-string v0, "cannot set active region past end of input"

    .line 12
    .line 13
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p1
.end method

.method public o()V
    .locals 1

    .line 1
    iget v0, p0, Lx8/s;->b:I

    .line 2
    .line 3
    iput v0, p0, Lx8/s;->d:I

    .line 4
    .line 5
    iget v0, p0, Lx8/s;->c:I

    .line 6
    .line 7
    iput v0, p0, Lx8/s;->e:I

    .line 8
    .line 9
    return-void
.end method

.method public p()I
    .locals 1

    .line 1
    iget v0, p0, Lx8/s;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public q(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lx8/s;->a:[B

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    iget v1, p0, Lx8/s;->b:I

    .line 5
    .line 6
    sub-int/2addr v0, v1

    .line 7
    if-gt p1, v0, :cond_0

    .line 8
    .line 9
    add-int/2addr v1, p1

    .line 10
    iput v1, p0, Lx8/s;->c:I

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 14
    .line 15
    const-string v0, "cannot set active region past end of input"

    .line 16
    .line 17
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p1
.end method
