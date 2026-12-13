.class public final LD2/c;
.super LD2/b;
.source "ReversedLinesFileReader.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0012\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010 \n\u0002\u0008\n\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\rH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001cR\u001a\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\r0\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\u00148\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010#R\u0016\u0010%\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010!R\u0016\u0010&\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010!R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010#\u00a8\u0006\'"
    }
    d2 = {
        "LD2/c;",
        "LD2/b;",
        "LC2/c;",
        "file",
        "",
        "upperBound",
        "lowerBound",
        "bufferSize",
        "<init>",
        "(LC2/c;JJJ)V",
        "",
        "m",
        "()Ljava/lang/String;",
        "",
        "currentData",
        "n",
        "([B)Ljava/lang/String;",
        "o",
        "()[B",
        "bytes",
        "",
        "cursor",
        "l",
        "([BI)I",
        "Lm6/E;",
        "k",
        "()V",
        "i",
        "J",
        "",
        "j",
        "Ljava/util/List;",
        "controlCharacters",
        "I",
        "byteDecrement",
        "[B",
        "leftOver",
        "avoidControlCharactersSplitBufferSize",
        "currentLastBytePosition",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final i:J

.field public final j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "[B>;"
        }
    .end annotation
.end field

.field public final k:I

.field public l:[B

.field public m:I

.field public n:I

.field public o:[B


# direct methods
.method public constructor <init>(LC2/c;JJJ)V
    .locals 6

    const-string v0, "file"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v0, p0

    move-wide v1, p2

    move-wide v3, p4

    move-object v5, p1

    .line 3
    invoke-direct/range {v0 .. v5}, LD2/b;-><init>(JJLC2/c;)V

    .line 4
    iput-wide p6, p0, LD2/c;->i:J

    .line 5
    const-string p1, "\r\n"

    invoke-static {p1}, LV7/o;->u(Ljava/lang/String;)[B

    move-result-object p1

    const-string p2, "\n"

    invoke-static {p2}, LV7/o;->u(Ljava/lang/String;)[B

    move-result-object p2

    const-string p3, "\r"

    invoke-static {p3}, LV7/o;->u(Ljava/lang/String;)[B

    move-result-object p3

    filled-new-array {p1, p2, p3}, [[B

    move-result-object p1

    invoke-static {p1}, Ln6/q;->p([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LD2/c;->j:Ljava/util/List;

    const/4 p2, 0x1

    .line 6
    iput p2, p0, LD2/c;->k:I

    .line 7
    invoke-static {p1}, Ln6/q;->m0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [B

    array-length p1, p1

    iput p1, p0, LD2/c;->m:I

    const/4 p1, -0x1

    .line 8
    iput p1, p0, LD2/c;->n:I

    .line 9
    invoke-virtual {p0}, LD2/c;->o()[B

    move-result-object p1

    iput-object p1, p0, LD2/c;->o:[B

    return-void
.end method

.method public synthetic constructor <init>(LC2/c;JJJILkotlin/jvm/internal/h;)V
    .locals 10

    and-int/lit8 v0, p8, 0x2

    if-eqz v0, :cond_0

    const-wide/16 v0, 0x0

    move-wide v4, v0

    goto :goto_0

    :cond_0
    move-wide v4, p2

    :goto_0
    and-int/lit8 v0, p8, 0x4

    if-eqz v0, :cond_1

    .line 1
    invoke-virtual {p1}, LC2/c;->b()J

    move-result-wide v0

    move-wide v6, v0

    goto :goto_1

    :cond_1
    move-wide v6, p4

    :goto_1
    move-object v2, p0

    move-object v3, p1

    move-wide/from16 v8, p6

    .line 2
    invoke-direct/range {v2 .. v9}, LD2/c;-><init>(LC2/c;JJJ)V

    return-void
.end method


# virtual methods
.method public final k()V
    .locals 3

    .line 1
    iget v0, p0, LD2/c;->n:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    if-lez v0, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, LD2/c;->o:[B

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-static {v1, v2, v0}, Ln6/i;->k([BII)[B

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    iput-object v0, p0, LD2/c;->l:[B

    .line 19
    .line 20
    :cond_1
    const/4 v0, -0x1

    .line 21
    iput v0, p0, LD2/c;->n:I

    .line 22
    .line 23
    return-void
.end method

.method public final l([BI)I
    .locals 10

    .line 1
    iget-object v0, p0, LD2/c;->j:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_3

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, [B

    .line 19
    .line 20
    array-length v3, v1

    .line 21
    const/4 v4, 0x1

    .line 22
    move v5, v2

    .line 23
    move v6, v4

    .line 24
    :goto_0
    if-ge v5, v3, :cond_2

    .line 25
    .line 26
    aget-byte v7, v1, v5

    .line 27
    .line 28
    add-int v8, p2, v5

    .line 29
    .line 30
    array-length v9, v1

    .line 31
    sub-int/2addr v9, v4

    .line 32
    sub-int/2addr v8, v9

    .line 33
    if-ltz v8, :cond_1

    .line 34
    .line 35
    aget-byte v8, p1, v8

    .line 36
    .line 37
    if-ne v8, v7, :cond_1

    .line 38
    .line 39
    if-eqz v6, :cond_1

    .line 40
    .line 41
    move v6, v4

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    move v6, v2

    .line 44
    :goto_1
    add-int/lit8 v5, v5, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    if-eqz v6, :cond_0

    .line 48
    .line 49
    array-length p1, v1

    .line 50
    return p1

    .line 51
    :cond_3
    return v2
.end method

.method public final m()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, LD2/c;->o:[B

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    invoke-virtual {p0, v0}, LD2/c;->n([B)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    if-nez v0, :cond_2

    .line 12
    .line 13
    invoke-virtual {p0}, LD2/b;->f()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_2

    .line 18
    .line 19
    invoke-virtual {p0}, LD2/c;->o()[B

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iput-object v1, p0, LD2/c;->o:[B

    .line 24
    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    invoke-virtual {p0, v1}, LD2/c;->n([B)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    goto :goto_0

    .line 33
    :cond_2
    :goto_1
    return-object v0
.end method

.method public final n([B)Ljava/lang/String;
    .locals 5

    .line 1
    iget v0, p0, LD2/c;->n:I

    .line 2
    .line 3
    :cond_0
    const/4 v1, -0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-le v0, v1, :cond_3

    .line 6
    .line 7
    invoke-virtual {p0}, LD2/b;->f()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    iget v1, p0, LD2/c;->m:I

    .line 14
    .line 15
    if-ge v0, v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, LD2/c;->k()V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-virtual {p0, p1, v0}, LD2/c;->l([BI)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-lez v1, :cond_2

    .line 26
    .line 27
    add-int/lit8 v3, v0, 0x1

    .line 28
    .line 29
    iget v4, p0, LD2/c;->n:I

    .line 30
    .line 31
    sub-int/2addr v4, v3

    .line 32
    add-int/lit8 v4, v4, 0x1

    .line 33
    .line 34
    add-int/2addr v4, v3

    .line 35
    invoke-static {p1, v3, v4}, Ln6/i;->k([BII)[B

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    sub-int/2addr v0, v1

    .line 40
    iput v0, p0, LD2/c;->n:I

    .line 41
    .line 42
    invoke-static {p1}, LV7/o;->r([B)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    goto :goto_1

    .line 47
    :cond_2
    iget v1, p0, LD2/c;->k:I

    .line 48
    .line 49
    sub-int/2addr v0, v1

    .line 50
    if-gez v0, :cond_0

    .line 51
    .line 52
    invoke-virtual {p0}, LD2/c;->k()V

    .line 53
    .line 54
    .line 55
    :cond_3
    :goto_0
    move-object p1, v2

    .line 56
    :goto_1
    invoke-virtual {p0}, LD2/b;->f()Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_5

    .line 61
    .line 62
    iget-object v0, p0, LD2/c;->l:[B

    .line 63
    .line 64
    if-eqz v0, :cond_5

    .line 65
    .line 66
    if-eqz v0, :cond_4

    .line 67
    .line 68
    invoke-static {v0}, LV7/o;->r([B)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    goto :goto_2

    .line 73
    :cond_4
    move-object p1, v2

    .line 74
    :goto_2
    iput-object v2, p0, LD2/c;->l:[B

    .line 75
    .line 76
    :cond_5
    return-object p1
.end method

.method public final o()[B
    .locals 3

    .line 1
    iget-wide v0, p0, LD2/c;->i:J

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, LD2/b;->g(J)[B

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/4 v0, -0x1

    .line 11
    iput v0, p0, LD2/c;->n:I

    .line 12
    .line 13
    return-object v1

    .line 14
    :cond_0
    iget-object v2, p0, LD2/c;->l:[B

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    array-length v1, v0

    .line 19
    add-int/lit8 v1, v1, -0x1

    .line 20
    .line 21
    iput v1, p0, LD2/c;->n:I

    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_1
    invoke-static {v0, v2}, Ln6/i;->p([B[B)[B

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    array-length v2, v0

    .line 29
    add-int/lit8 v2, v2, -0x1

    .line 30
    .line 31
    iput v2, p0, LD2/c;->n:I

    .line 32
    .line 33
    iput-object v1, p0, LD2/c;->l:[B

    .line 34
    .line 35
    return-object v0
.end method
