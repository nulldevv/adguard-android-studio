.class public Lu9/d0;
.super Lu9/v0;
.source "NSEC3Record.java"


# static fields
.field public static final s:Lw9/b;


# instance fields
.field public m:I

.field public n:I

.field public o:I

.field public p:[B

.field public q:[B

.field public r:Lu9/Y0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lw9/b;

    .line 2
    .line 3
    const-string v1, "0123456789ABCDEFGHIJKLMNOPQRSTUV="

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lw9/b;-><init>(Ljava/lang/String;ZZ)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lu9/d0;->s:Lw9/b;

    .line 10
    .line 11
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


# virtual methods
.method public A(Lu9/u;Lu9/n;Z)V
    .locals 0

    .line 1
    iget p2, p0, Lu9/d0;->m:I

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lu9/u;->l(I)V

    .line 4
    .line 5
    .line 6
    iget p2, p0, Lu9/d0;->n:I

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Lu9/u;->l(I)V

    .line 9
    .line 10
    .line 11
    iget p2, p0, Lu9/d0;->o:I

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lu9/u;->i(I)V

    .line 14
    .line 15
    .line 16
    iget-object p2, p0, Lu9/d0;->p:[B

    .line 17
    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    array-length p2, p2

    .line 21
    invoke-virtual {p1, p2}, Lu9/u;->l(I)V

    .line 22
    .line 23
    .line 24
    iget-object p2, p0, Lu9/d0;->p:[B

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Lu9/u;->f([B)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p2, 0x0

    .line 31
    invoke-virtual {p1, p2}, Lu9/u;->l(I)V

    .line 32
    .line 33
    .line 34
    :goto_0
    iget-object p2, p0, Lu9/d0;->q:[B

    .line 35
    .line 36
    array-length p2, p2

    .line 37
    invoke-virtual {p1, p2}, Lu9/u;->l(I)V

    .line 38
    .line 39
    .line 40
    iget-object p2, p0, Lu9/d0;->q:[B

    .line 41
    .line 42
    invoke-virtual {p1, p2}, Lu9/u;->f([B)V

    .line 43
    .line 44
    .line 45
    iget-object p2, p0, Lu9/d0;->r:Lu9/Y0;

    .line 46
    .line 47
    invoke-virtual {p2, p1}, Lu9/Y0;->c(Lu9/u;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public o()Lu9/v0;
    .locals 1

    .line 1
    new-instance v0, Lu9/d0;

    .line 2
    .line 3
    invoke-direct {v0}, Lu9/d0;-><init>()V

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
    iput v0, p0, Lu9/d0;->m:I

    .line 6
    .line 7
    invoke-virtual {p1}, Lu9/s;->j()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lu9/d0;->n:I

    .line 12
    .line 13
    invoke-virtual {p1}, Lu9/s;->h()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iput v0, p0, Lu9/d0;->o:I

    .line 18
    .line 19
    invoke-virtual {p1}, Lu9/s;->j()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-lez v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Lu9/s;->f(I)[B

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lu9/d0;->p:[B

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v0, 0x0

    .line 33
    iput-object v0, p0, Lu9/d0;->p:[B

    .line 34
    .line 35
    :goto_0
    invoke-virtual {p1}, Lu9/s;->j()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    invoke-virtual {p1, v0}, Lu9/s;->f(I)[B

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iput-object v0, p0, Lu9/d0;->q:[B

    .line 44
    .line 45
    new-instance v0, Lu9/Y0;

    .line 46
    .line 47
    invoke-direct {v0, p1}, Lu9/Y0;-><init>(Lu9/s;)V

    .line 48
    .line 49
    .line 50
    iput-object v0, p0, Lu9/d0;->r:Lu9/Y0;

    .line 51
    .line 52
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
    iget v1, p0, Lu9/d0;->m:I

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 9
    .line 10
    .line 11
    const/16 v1, 0x20

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 14
    .line 15
    .line 16
    iget v2, p0, Lu9/d0;->n:I

    .line 17
    .line 18
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 22
    .line 23
    .line 24
    iget v2, p0, Lu9/d0;->o:I

    .line 25
    .line 26
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 30
    .line 31
    .line 32
    iget-object v2, p0, Lu9/d0;->p:[B

    .line 33
    .line 34
    if-nez v2, :cond_0

    .line 35
    .line 36
    const/16 v2, 0x2d

    .line 37
    .line 38
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-static {v2}, Lw9/a;->a([B)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 47
    .line 48
    .line 49
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 50
    .line 51
    .line 52
    sget-object v2, Lu9/d0;->s:Lw9/b;

    .line 53
    .line 54
    iget-object v3, p0, Lu9/d0;->q:[B

    .line 55
    .line 56
    invoke-virtual {v2, v3}, Lw9/b;->b([B)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 61
    .line 62
    .line 63
    iget-object v2, p0, Lu9/d0;->r:Lu9/Y0;

    .line 64
    .line 65
    invoke-virtual {v2}, Lu9/Y0;->a()Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-nez v2, :cond_1

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 72
    .line 73
    .line 74
    iget-object v1, p0, Lu9/d0;->r:Lu9/Y0;

    .line 75
    .line 76
    invoke-virtual {v1}, Lu9/Y0;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 81
    .line 82
    .line 83
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    return-object v0
.end method
