.class public Lu9/j0;
.super Ljava/lang/Object;
.source "Name.java"

# interfaces
.implements Ljava/lang/Comparable;
.implements Ljava/io/Serializable;


# static fields
.field public static final k:[B

.field public static final l:[B

.field public static final m:Lu9/j0;

.field public static final n:Lu9/j0;

.field public static final o:Ljava/text/DecimalFormat;

.field public static final p:[B

.field public static final q:Lu9/j0;


# instance fields
.field public e:[B

.field public i:J

.field public j:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    new-array v2, v1, [B

    .line 4
    .line 5
    aput-byte v0, v2, v0

    .line 6
    .line 7
    sput-object v2, Lu9/j0;->k:[B

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    new-array v2, v2, [B

    .line 11
    .line 12
    fill-array-data v2, :array_0

    .line 13
    .line 14
    .line 15
    sput-object v2, Lu9/j0;->l:[B

    .line 16
    .line 17
    new-instance v2, Ljava/text/DecimalFormat;

    .line 18
    .line 19
    invoke-direct {v2}, Ljava/text/DecimalFormat;-><init>()V

    .line 20
    .line 21
    .line 22
    sput-object v2, Lu9/j0;->o:Ljava/text/DecimalFormat;

    .line 23
    .line 24
    const/16 v3, 0x100

    .line 25
    .line 26
    new-array v3, v3, [B

    .line 27
    .line 28
    sput-object v3, Lu9/j0;->p:[B

    .line 29
    .line 30
    const/4 v3, 0x3

    .line 31
    invoke-virtual {v2, v3}, Ljava/text/DecimalFormat;->setMinimumIntegerDigits(I)V

    .line 32
    .line 33
    .line 34
    move v2, v0

    .line 35
    :goto_0
    sget-object v3, Lu9/j0;->p:[B

    .line 36
    .line 37
    array-length v4, v3

    .line 38
    if-ge v2, v4, :cond_2

    .line 39
    .line 40
    const/16 v4, 0x41

    .line 41
    .line 42
    if-lt v2, v4, :cond_1

    .line 43
    .line 44
    const/16 v4, 0x5a

    .line 45
    .line 46
    if-le v2, v4, :cond_0

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_0
    add-int/lit8 v4, v2, 0x20

    .line 50
    .line 51
    int-to-byte v4, v4

    .line 52
    aput-byte v4, v3, v2

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_1
    :goto_1
    int-to-byte v4, v2

    .line 56
    aput-byte v4, v3, v2

    .line 57
    .line 58
    :goto_2
    add-int/2addr v2, v1

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    new-instance v2, Lu9/j0;

    .line 61
    .line 62
    invoke-direct {v2}, Lu9/j0;-><init>()V

    .line 63
    .line 64
    .line 65
    sput-object v2, Lu9/j0;->m:Lu9/j0;

    .line 66
    .line 67
    sget-object v3, Lu9/j0;->k:[B

    .line 68
    .line 69
    invoke-virtual {v2, v3, v0, v1}, Lu9/j0;->e([BII)V

    .line 70
    .line 71
    .line 72
    new-instance v2, Lu9/j0;

    .line 73
    .line 74
    invoke-direct {v2}, Lu9/j0;-><init>()V

    .line 75
    .line 76
    .line 77
    sput-object v2, Lu9/j0;->n:Lu9/j0;

    .line 78
    .line 79
    new-array v3, v0, [B

    .line 80
    .line 81
    iput-object v3, v2, Lu9/j0;->e:[B

    .line 82
    .line 83
    new-instance v2, Lu9/j0;

    .line 84
    .line 85
    invoke-direct {v2}, Lu9/j0;-><init>()V

    .line 86
    .line 87
    .line 88
    sput-object v2, Lu9/j0;->q:Lu9/j0;

    .line 89
    .line 90
    sget-object v3, Lu9/j0;->l:[B

    .line 91
    .line 92
    invoke-virtual {v2, v3, v0, v1}, Lu9/j0;->e([BII)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    nop

    .line 97
    :array_0
    .array-data 1
        0x1t
        0x2at
    .end array-data
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    .line 29
    invoke-direct {p0, p1, v0}, Lu9/j0;-><init>(Ljava/lang/String;Lu9/j0;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lu9/j0;)V
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    .line 2
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 3
    const-string v3, ""

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_15

    .line 4
    const-string v3, "@"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    if-nez v2, :cond_0

    .line 5
    sget-object v1, Lu9/j0;->n:Lu9/j0;

    invoke-static {v1, v0}, Lu9/j0;->j(Lu9/j0;Lu9/j0;)V

    goto :goto_0

    .line 6
    :cond_0
    invoke-static {v2, v0}, Lu9/j0;->j(Lu9/j0;Lu9/j0;)V

    :goto_0
    return-void

    .line 7
    :cond_1
    const-string v3, "."

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    .line 8
    sget-object v1, Lu9/j0;->m:Lu9/j0;

    invoke-static {v1, v0}, Lu9/j0;->j(Lu9/j0;Lu9/j0;)V

    return-void

    :cond_2
    const/16 v3, 0x40

    .line 9
    new-array v3, v3, [B

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, -0x1

    const/4 v11, 0x1

    const/4 v12, 0x0

    .line 10
    :goto_1
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    move-result v13

    const-string v14, "bad escape"

    const/4 v15, 0x3

    if-ge v7, v13, :cond_f

    .line 11
    invoke-virtual {v1, v7}, Ljava/lang/String;->charAt(I)C

    move-result v13

    int-to-byte v13, v13

    .line 12
    const-string v5, "label too long"

    const/16 v6, 0x3f

    if-eqz v9, :cond_9

    const/16 v4, 0x30

    if-lt v13, v4, :cond_5

    const/16 v4, 0x39

    if-gt v13, v4, :cond_5

    if-ge v8, v15, :cond_5

    add-int/lit8 v8, v8, 0x1

    mul-int/lit8 v12, v12, 0xa

    add-int/lit8 v13, v13, -0x30

    add-int/2addr v12, v13

    const/16 v4, 0xff

    if-gt v12, v4, :cond_4

    if-ge v8, v15, :cond_3

    goto :goto_4

    :cond_3
    int-to-byte v13, v12

    goto :goto_2

    .line 13
    :cond_4
    invoke-static {v1, v14}, Lu9/j0;->u(Ljava/lang/String;Ljava/lang/String;)Lu9/W0;

    move-result-object v1

    throw v1

    :cond_5
    if-lez v8, :cond_7

    if-lt v8, v15, :cond_6

    goto :goto_2

    .line 14
    :cond_6
    invoke-static {v1, v14}, Lu9/j0;->u(Ljava/lang/String;Ljava/lang/String;)Lu9/W0;

    move-result-object v1

    throw v1

    :cond_7
    :goto_2
    if-gt v11, v6, :cond_8

    add-int/lit8 v4, v11, 0x1

    .line 15
    aput-byte v13, v3, v11

    move v10, v11

    const/4 v9, 0x0

    :goto_3
    move v11, v4

    goto :goto_4

    .line 16
    :cond_8
    invoke-static {v1, v5}, Lu9/j0;->u(Ljava/lang/String;Ljava/lang/String;)Lu9/W0;

    move-result-object v1

    throw v1

    :cond_9
    const/16 v4, 0x5c

    if-ne v13, v4, :cond_a

    const/4 v8, 0x0

    const/4 v9, 0x1

    const/4 v12, 0x0

    goto :goto_4

    :cond_a
    const/16 v4, 0x2e

    if-ne v13, v4, :cond_c

    const/4 v4, -0x1

    if-eq v10, v4, :cond_b

    add-int/lit8 v11, v11, -0x1

    int-to-byte v5, v11

    const/4 v6, 0x0

    .line 17
    aput-byte v5, v3, v6

    const/4 v5, 0x1

    .line 18
    invoke-virtual {v0, v1, v3, v6, v5}, Lu9/j0;->d(Ljava/lang/String;[BII)V

    move v10, v4

    const/4 v11, 0x1

    goto :goto_4

    .line 19
    :cond_b
    const-string v2, "invalid empty label"

    invoke-static {v1, v2}, Lu9/j0;->u(Ljava/lang/String;Ljava/lang/String;)Lu9/W0;

    move-result-object v1

    throw v1

    :cond_c
    const/4 v4, -0x1

    if-ne v10, v4, :cond_d

    move v10, v7

    :cond_d
    if-gt v11, v6, :cond_e

    add-int/lit8 v4, v11, 0x1

    .line 20
    aput-byte v13, v3, v11

    goto :goto_3

    :goto_4
    add-int/lit8 v7, v7, 0x1

    goto :goto_1

    .line 21
    :cond_e
    invoke-static {v1, v5}, Lu9/j0;->u(Ljava/lang/String;Ljava/lang/String;)Lu9/W0;

    move-result-object v1

    throw v1

    :cond_f
    if-lez v8, :cond_11

    if-lt v8, v15, :cond_10

    goto :goto_5

    .line 22
    :cond_10
    invoke-static {v1, v14}, Lu9/j0;->u(Ljava/lang/String;Ljava/lang/String;)Lu9/W0;

    move-result-object v1

    throw v1

    :cond_11
    :goto_5
    if-nez v9, :cond_14

    const/4 v4, -0x1

    if-ne v10, v4, :cond_12

    .line 23
    sget-object v3, Lu9/j0;->k:[B

    const/4 v4, 0x1

    const/4 v5, 0x0

    invoke-virtual {v0, v1, v3, v5, v4}, Lu9/j0;->d(Ljava/lang/String;[BII)V

    goto :goto_6

    :cond_12
    const/4 v4, 0x1

    const/4 v5, 0x0

    sub-int/2addr v11, v4

    int-to-byte v6, v11

    .line 24
    aput-byte v6, v3, v5

    .line 25
    invoke-virtual {v0, v1, v3, v5, v4}, Lu9/j0;->d(Ljava/lang/String;[BII)V

    move v4, v5

    :goto_6
    if-eqz v2, :cond_13

    if-nez v4, :cond_13

    .line 26
    iget-object v3, v2, Lu9/j0;->e:[B

    invoke-virtual {v2, v5}, Lu9/j0;->t(I)I

    move-result v4

    invoke-virtual/range {p2 .. p2}, Lu9/j0;->o()I

    move-result v2

    invoke-virtual {v0, v1, v3, v4, v2}, Lu9/j0;->d(Ljava/lang/String;[BII)V

    :cond_13
    return-void

    .line 27
    :cond_14
    invoke-static {v1, v14}, Lu9/j0;->u(Ljava/lang/String;Ljava/lang/String;)Lu9/W0;

    move-result-object v1

    throw v1

    .line 28
    :cond_15
    const-string v2, "empty name"

    invoke-static {v1, v2}, Lu9/j0;->u(Ljava/lang/String;Ljava/lang/String;)Lu9/W0;

    move-result-object v1

    throw v1
.end method

.method public constructor <init>(Lu9/j0;I)V
    .locals 3

    .line 50
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 51
    invoke-virtual {p1}, Lu9/j0;->q()I

    move-result v0

    if-gt p2, v0, :cond_1

    .line 52
    iget-object v1, p1, Lu9/j0;->e:[B

    iput-object v1, p0, Lu9/j0;->e:[B

    sub-int/2addr v0, p2

    .line 53
    invoke-virtual {p0, v0}, Lu9/j0;->v(I)V

    const/4 v1, 0x0

    :goto_0
    const/4 v2, 0x7

    if-ge v1, v2, :cond_0

    if-ge v1, v0, :cond_0

    add-int v2, v1, p2

    .line 54
    invoke-virtual {p1, v2}, Lu9/j0;->t(I)I

    move-result v2

    invoke-virtual {p0, v1, v2}, Lu9/j0;->w(II)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void

    .line 55
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "attempted to remove too many labels"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Lu9/s;)V
    .locals 10

    .line 30
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x40

    .line 31
    new-array v0, v0, [B

    const/4 v1, 0x0

    move v2, v1

    move v3, v2

    :cond_0
    :goto_0
    if-nez v2, :cond_8

    .line 32
    invoke-virtual {p1}, Lu9/s;->j()I

    move-result v4

    and-int/lit16 v5, v4, 0xc0

    const/4 v6, 0x1

    if-eqz v5, :cond_5

    const/16 v7, 0xc0

    if-ne v5, v7, :cond_4

    .line 33
    invoke-virtual {p1}, Lu9/s;->j()I

    move-result v5

    and-int/lit16 v4, v4, -0xc1

    shl-int/lit8 v4, v4, 0x8

    add-int/2addr v5, v4

    .line 34
    const-string v4, "verbosecompression"

    invoke-static {v4}, Lu9/n0;->a(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_1

    .line 35
    sget-object v7, Ljava/lang/System;->err:Ljava/io/PrintStream;

    new-instance v8, Ljava/lang/StringBuffer;

    invoke-direct {v8}, Ljava/lang/StringBuffer;-><init>()V

    const-string v9, "currently "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lu9/s;->b()I

    move-result v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v9, ", pointer to "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v8, v5}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 36
    :cond_1
    invoke-virtual {p1}, Lu9/s;->b()I

    move-result v7

    add-int/lit8 v7, v7, -0x2

    if-ge v5, v7, :cond_3

    if-nez v3, :cond_2

    .line 37
    invoke-virtual {p1}, Lu9/s;->o()V

    move v3, v6

    .line 38
    :cond_2
    invoke-virtual {p1, v5}, Lu9/s;->c(I)V

    .line 39
    invoke-static {v4}, Lu9/n0;->a(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_0

    .line 40
    sget-object v4, Ljava/lang/System;->err:Ljava/io/PrintStream;

    new-instance v6, Ljava/lang/StringBuffer;

    invoke-direct {v6}, Ljava/lang/StringBuffer;-><init>()V

    const-string v7, "current name \'"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6, p0}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v7, "\', seeking to "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    goto :goto_0

    .line 41
    :cond_3
    new-instance p1, Lu9/f1;

    const-string v0, "bad compression"

    invoke-direct {p1, v0}, Lu9/f1;-><init>(Ljava/lang/String;)V

    throw p1

    .line 42
    :cond_4
    new-instance p1, Lu9/f1;

    const-string v0, "bad label type"

    invoke-direct {p1, v0}, Lu9/f1;-><init>(Ljava/lang/String;)V

    throw p1

    .line 43
    :cond_5
    invoke-virtual {p0}, Lu9/j0;->o()I

    move-result v5

    const/16 v7, 0x80

    if-ge v5, v7, :cond_7

    if-nez v4, :cond_6

    .line 44
    sget-object v2, Lu9/j0;->k:[B

    invoke-virtual {p0, v2, v1, v6}, Lu9/j0;->c([BII)V

    move v2, v6

    goto/16 :goto_0

    :cond_6
    int-to-byte v5, v4

    .line 45
    aput-byte v5, v0, v1

    .line 46
    invoke-virtual {p1, v0, v6, v4}, Lu9/s;->d([BII)V

    .line 47
    invoke-virtual {p0, v0, v1, v6}, Lu9/j0;->c([BII)V

    goto/16 :goto_0

    .line 48
    :cond_7
    new-instance p1, Lu9/f1;

    const-string v0, "too many labels"

    invoke-direct {p1, v0}, Lu9/f1;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_8
    if-eqz v3, :cond_9

    .line 49
    invoke-virtual {p1}, Lu9/s;->m()V

    :cond_9
    return-void
.end method

.method public static i(Lu9/j0;Lu9/j0;)Lu9/j0;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lu9/j0;->p()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance v0, Lu9/j0;

    .line 9
    .line 10
    invoke-direct {v0}, Lu9/j0;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-static {p0, v0}, Lu9/j0;->j(Lu9/j0;Lu9/j0;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p1, Lu9/j0;->e:[B

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {p1, v1}, Lu9/j0;->t(I)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-virtual {p1}, Lu9/j0;->o()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    invoke-virtual {v0, p0, v1, p1}, Lu9/j0;->c([BII)V

    .line 28
    .line 29
    .line 30
    return-object v0
.end method

.method public static final j(Lu9/j0;Lu9/j0;)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lu9/j0;->t(I)I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lu9/j0;->e:[B

    .line 9
    .line 10
    iput-object v0, p1, Lu9/j0;->e:[B

    .line 11
    .line 12
    iget-wide v0, p0, Lu9/j0;->i:J

    .line 13
    .line 14
    iput-wide v0, p1, Lu9/j0;->i:J

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    invoke-virtual {p0, v0}, Lu9/j0;->t(I)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iget-object v2, p0, Lu9/j0;->e:[B

    .line 22
    .line 23
    array-length v2, v2

    .line 24
    sub-int/2addr v2, v1

    .line 25
    invoke-virtual {p0}, Lu9/j0;->q()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    new-array v4, v2, [B

    .line 30
    .line 31
    iput-object v4, p1, Lu9/j0;->e:[B

    .line 32
    .line 33
    iget-object v5, p0, Lu9/j0;->e:[B

    .line 34
    .line 35
    invoke-static {v5, v1, v4, v0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 36
    .line 37
    .line 38
    :goto_0
    if-ge v0, v3, :cond_1

    .line 39
    .line 40
    const/4 v2, 0x7

    .line 41
    if-ge v0, v2, :cond_1

    .line 42
    .line 43
    invoke-virtual {p0, v0}, Lu9/j0;->t(I)I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    sub-int/2addr v2, v1

    .line 48
    invoke-virtual {p1, v0, v2}, Lu9/j0;->w(II)V

    .line 49
    .line 50
    .line 51
    add-int/lit8 v0, v0, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    invoke-virtual {p1, v3}, Lu9/j0;->v(I)V

    .line 55
    .line 56
    .line 57
    :goto_1
    return-void
.end method

.method public static l(Ljava/lang/String;)Lu9/j0;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-static {p0, v0}, Lu9/j0;->n(Ljava/lang/String;Lu9/j0;)Lu9/j0;

    .line 3
    .line 4
    .line 5
    move-result-object p0
    :try_end_0
    .catch Lu9/W0; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    return-object p0

    .line 7
    :catch_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuffer;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuffer;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "Invalid name \'"

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, p0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 20
    .line 21
    .line 22
    const-string p0, "\'"

    .line 23
    .line 24
    invoke-virtual {v1, p0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw v0
.end method

.method public static n(Ljava/lang/String;Lu9/j0;)Lu9/j0;
    .locals 1

    .line 1
    const-string v0, "@"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    const-string v0, "."

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    sget-object p0, Lu9/j0;->m:Lu9/j0;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    new-instance v0, Lu9/j0;

    .line 24
    .line 25
    invoke-direct {v0, p0, p1}, Lu9/j0;-><init>(Ljava/lang/String;Lu9/j0;)V

    .line 26
    .line 27
    .line 28
    return-object v0
.end method

.method public static u(Ljava/lang/String;Ljava/lang/String;)Lu9/W0;
    .locals 3

    .line 1
    new-instance v0, Lu9/W0;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuffer;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuffer;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "\'"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 14
    .line 15
    .line 16
    const-string p0, "\': "

    .line 17
    .line 18
    invoke-virtual {v1, p0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-direct {v0, p0}, Lu9/W0;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-object v0
.end method


# virtual methods
.method public A(Lu9/u;Lu9/n;Z)V
    .locals 0

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lu9/j0;->B(Lu9/u;)V

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2}, Lu9/j0;->z(Lu9/u;Lu9/n;)V

    .line 8
    .line 9
    .line 10
    :goto_0
    return-void
.end method

.method public B(Lu9/u;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lu9/j0;->C()[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1, v0}, Lu9/u;->f([B)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public C()[B
    .locals 12

    .line 1
    invoke-virtual {p0}, Lu9/j0;->q()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-array v0, v1, [B

    .line 9
    .line 10
    return-object v0

    .line 11
    :cond_0
    iget-object v2, p0, Lu9/j0;->e:[B

    .line 12
    .line 13
    array-length v2, v2

    .line 14
    invoke-virtual {p0, v1}, Lu9/j0;->t(I)I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    sub-int/2addr v2, v3

    .line 19
    new-array v2, v2, [B

    .line 20
    .line 21
    invoke-virtual {p0, v1}, Lu9/j0;->t(I)I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    move v4, v1

    .line 26
    move v5, v4

    .line 27
    :goto_0
    if-ge v4, v0, :cond_3

    .line 28
    .line 29
    iget-object v6, p0, Lu9/j0;->e:[B

    .line 30
    .line 31
    aget-byte v6, v6, v3

    .line 32
    .line 33
    const/16 v7, 0x3f

    .line 34
    .line 35
    if-gt v6, v7, :cond_2

    .line 36
    .line 37
    add-int/lit8 v7, v5, 0x1

    .line 38
    .line 39
    add-int/lit8 v3, v3, 0x1

    .line 40
    .line 41
    aput-byte v6, v2, v5

    .line 42
    .line 43
    move v5, v7

    .line 44
    move v7, v1

    .line 45
    :goto_1
    if-ge v7, v6, :cond_1

    .line 46
    .line 47
    add-int/lit8 v8, v5, 0x1

    .line 48
    .line 49
    sget-object v9, Lu9/j0;->p:[B

    .line 50
    .line 51
    iget-object v10, p0, Lu9/j0;->e:[B

    .line 52
    .line 53
    add-int/lit8 v11, v3, 0x1

    .line 54
    .line 55
    aget-byte v3, v10, v3

    .line 56
    .line 57
    and-int/lit16 v3, v3, 0xff

    .line 58
    .line 59
    aget-byte v3, v9, v3

    .line 60
    .line 61
    aput-byte v3, v2, v5

    .line 62
    .line 63
    add-int/lit8 v7, v7, 0x1

    .line 64
    .line 65
    move v5, v8

    .line 66
    move v3, v11

    .line 67
    goto :goto_1

    .line 68
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 72
    .line 73
    const-string v1, "invalid label"

    .line 74
    .line 75
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw v0

    .line 79
    :cond_3
    return-object v2
.end method

.method public final c([BII)V
    .locals 8

    .line 1
    iget-object v0, p0, Lu9/j0;->e:[B

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    move v0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    array-length v0, v0

    .line 9
    invoke-virtual {p0, v1}, Lu9/j0;->t(I)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    sub-int/2addr v0, v2

    .line 14
    :goto_0
    move v4, p2

    .line 15
    move v2, v1

    .line 16
    move v3, v2

    .line 17
    :goto_1
    if-ge v2, p3, :cond_2

    .line 18
    .line 19
    aget-byte v5, p1, v4

    .line 20
    .line 21
    const/16 v6, 0x3f

    .line 22
    .line 23
    if-gt v5, v6, :cond_1

    .line 24
    .line 25
    add-int/lit8 v5, v5, 0x1

    .line 26
    .line 27
    add-int/2addr v4, v5

    .line 28
    add-int/2addr v3, v5

    .line 29
    add-int/lit8 v2, v2, 0x1

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 33
    .line 34
    const-string p2, "invalid label"

    .line 35
    .line 36
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p1

    .line 40
    :cond_2
    add-int v2, v0, v3

    .line 41
    .line 42
    const/16 v4, 0xff

    .line 43
    .line 44
    if-gt v2, v4, :cond_6

    .line 45
    .line 46
    invoke-virtual {p0}, Lu9/j0;->o()I

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    add-int v5, v4, p3

    .line 51
    .line 52
    const/16 v6, 0x80

    .line 53
    .line 54
    if-gt v5, v6, :cond_5

    .line 55
    .line 56
    new-array v2, v2, [B

    .line 57
    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    iget-object v6, p0, Lu9/j0;->e:[B

    .line 61
    .line 62
    invoke-virtual {p0, v1}, Lu9/j0;->t(I)I

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    invoke-static {v6, v7, v2, v1, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 67
    .line 68
    .line 69
    :cond_3
    invoke-static {p1, p2, v2, v0, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 70
    .line 71
    .line 72
    iput-object v2, p0, Lu9/j0;->e:[B

    .line 73
    .line 74
    :goto_2
    if-ge v1, p3, :cond_4

    .line 75
    .line 76
    add-int p1, v4, v1

    .line 77
    .line 78
    invoke-virtual {p0, p1, v0}, Lu9/j0;->w(II)V

    .line 79
    .line 80
    .line 81
    aget-byte p1, v2, v0

    .line 82
    .line 83
    add-int/lit8 p1, p1, 0x1

    .line 84
    .line 85
    add-int/2addr v0, p1

    .line 86
    add-int/lit8 v1, v1, 0x1

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_4
    invoke-virtual {p0, v5}, Lu9/j0;->v(I)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 94
    .line 95
    const-string p2, "too many labels"

    .line 96
    .line 97
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw p1

    .line 101
    :cond_6
    new-instance p1, Lu9/k0;

    .line 102
    .line 103
    invoke-direct {p1}, Lu9/k0;-><init>()V

    .line 104
    .line 105
    .line 106
    throw p1
.end method

.method public compareTo(Ljava/lang/Object;)I
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lu9/j0;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    return v2

    .line 11
    :cond_0
    invoke-virtual/range {p0 .. p0}, Lu9/j0;->q()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    invoke-virtual {v1}, Lu9/j0;->q()I

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    if-le v3, v4, :cond_1

    .line 20
    .line 21
    move v5, v4

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    move v5, v3

    .line 24
    :goto_0
    const/4 v6, 0x1

    .line 25
    move v7, v6

    .line 26
    :goto_1
    if-gt v7, v5, :cond_5

    .line 27
    .line 28
    sub-int v8, v3, v7

    .line 29
    .line 30
    invoke-virtual {v0, v8}, Lu9/j0;->t(I)I

    .line 31
    .line 32
    .line 33
    move-result v8

    .line 34
    sub-int v9, v4, v7

    .line 35
    .line 36
    invoke-virtual {v1, v9}, Lu9/j0;->t(I)I

    .line 37
    .line 38
    .line 39
    move-result v9

    .line 40
    iget-object v10, v0, Lu9/j0;->e:[B

    .line 41
    .line 42
    aget-byte v10, v10, v8

    .line 43
    .line 44
    iget-object v11, v1, Lu9/j0;->e:[B

    .line 45
    .line 46
    aget-byte v11, v11, v9

    .line 47
    .line 48
    move v12, v2

    .line 49
    :goto_2
    if-ge v12, v10, :cond_3

    .line 50
    .line 51
    if-ge v12, v11, :cond_3

    .line 52
    .line 53
    sget-object v13, Lu9/j0;->p:[B

    .line 54
    .line 55
    iget-object v14, v0, Lu9/j0;->e:[B

    .line 56
    .line 57
    add-int v15, v12, v8

    .line 58
    .line 59
    add-int/2addr v15, v6

    .line 60
    aget-byte v14, v14, v15

    .line 61
    .line 62
    and-int/lit16 v14, v14, 0xff

    .line 63
    .line 64
    aget-byte v14, v13, v14

    .line 65
    .line 66
    iget-object v15, v1, Lu9/j0;->e:[B

    .line 67
    .line 68
    add-int v16, v12, v9

    .line 69
    .line 70
    add-int/lit8 v16, v16, 0x1

    .line 71
    .line 72
    aget-byte v15, v15, v16

    .line 73
    .line 74
    and-int/lit16 v15, v15, 0xff

    .line 75
    .line 76
    aget-byte v13, v13, v15

    .line 77
    .line 78
    sub-int/2addr v14, v13

    .line 79
    if-eqz v14, :cond_2

    .line 80
    .line 81
    return v14

    .line 82
    :cond_2
    add-int/lit8 v12, v12, 0x1

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_3
    if-eq v10, v11, :cond_4

    .line 86
    .line 87
    sub-int/2addr v10, v11

    .line 88
    return v10

    .line 89
    :cond_4
    add-int/lit8 v7, v7, 0x1

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_5
    sub-int/2addr v3, v4

    .line 93
    return v3
.end method

.method public final d(Ljava/lang/String;[BII)V
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p0, p2, p3, p4}, Lu9/j0;->c([BII)V
    :try_end_0
    .catch Lu9/k0; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catch_0
    const-string p2, "Name too long"

    .line 6
    .line 7
    invoke-static {p1, p2}, Lu9/j0;->u(Ljava/lang/String;Ljava/lang/String;)Lu9/W0;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    throw p1
.end method

.method public final e([BII)V
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p0, p1, p2, p3}, Lu9/j0;->c([BII)V
    :try_end_0
    .catch Lu9/k0; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    :catch_0
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_6

    .line 7
    .line 8
    instance-of v1, p1, Lu9/j0;

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    check-cast p1, Lu9/j0;

    .line 14
    .line 15
    iget v1, p1, Lu9/j0;->j:I

    .line 16
    .line 17
    if-nez v1, :cond_2

    .line 18
    .line 19
    invoke-virtual {p1}, Lu9/j0;->hashCode()I

    .line 20
    .line 21
    .line 22
    :cond_2
    iget v1, p0, Lu9/j0;->j:I

    .line 23
    .line 24
    if-nez v1, :cond_3

    .line 25
    .line 26
    invoke-virtual {p0}, Lu9/j0;->hashCode()I

    .line 27
    .line 28
    .line 29
    :cond_3
    iget v1, p1, Lu9/j0;->j:I

    .line 30
    .line 31
    iget v2, p0, Lu9/j0;->j:I

    .line 32
    .line 33
    if-eq v1, v2, :cond_4

    .line 34
    .line 35
    return v0

    .line 36
    :cond_4
    invoke-virtual {p1}, Lu9/j0;->q()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    invoke-virtual {p0}, Lu9/j0;->q()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-eq v1, v2, :cond_5

    .line 45
    .line 46
    return v0

    .line 47
    :cond_5
    iget-object v1, p1, Lu9/j0;->e:[B

    .line 48
    .line 49
    invoke-virtual {p1, v0}, Lu9/j0;->t(I)I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    invoke-virtual {p0, v1, p1}, Lu9/j0;->k([BI)Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    return p1

    .line 58
    :cond_6
    :goto_0
    return v0
.end method

.method public final f([BI)Ljava/lang/String;
    .locals 7

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    add-int/lit8 v1, p2, 0x1

    .line 7
    .line 8
    aget-byte p2, p1, p2

    .line 9
    .line 10
    move v2, v1

    .line 11
    :goto_0
    add-int v3, v1, p2

    .line 12
    .line 13
    if-ge v2, v3, :cond_4

    .line 14
    .line 15
    aget-byte v3, p1, v2

    .line 16
    .line 17
    and-int/lit16 v3, v3, 0xff

    .line 18
    .line 19
    const/16 v4, 0x20

    .line 20
    .line 21
    const/16 v5, 0x5c

    .line 22
    .line 23
    if-le v3, v4, :cond_3

    .line 24
    .line 25
    const/16 v4, 0x7f

    .line 26
    .line 27
    if-lt v3, v4, :cond_0

    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_0
    const/16 v4, 0x22

    .line 31
    .line 32
    if-eq v3, v4, :cond_2

    .line 33
    .line 34
    const/16 v4, 0x28

    .line 35
    .line 36
    if-eq v3, v4, :cond_2

    .line 37
    .line 38
    const/16 v4, 0x29

    .line 39
    .line 40
    if-eq v3, v4, :cond_2

    .line 41
    .line 42
    const/16 v4, 0x2e

    .line 43
    .line 44
    if-eq v3, v4, :cond_2

    .line 45
    .line 46
    const/16 v4, 0x3b

    .line 47
    .line 48
    if-eq v3, v4, :cond_2

    .line 49
    .line 50
    if-eq v3, v5, :cond_2

    .line 51
    .line 52
    const/16 v4, 0x40

    .line 53
    .line 54
    if-eq v3, v4, :cond_2

    .line 55
    .line 56
    const/16 v4, 0x24

    .line 57
    .line 58
    if-ne v3, v4, :cond_1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    int-to-char v3, v3

    .line 62
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 63
    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_2
    :goto_1
    invoke-virtual {v0, v5}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 67
    .line 68
    .line 69
    int-to-char v3, v3

    .line 70
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 71
    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_3
    :goto_2
    invoke-virtual {v0, v5}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 75
    .line 76
    .line 77
    sget-object v4, Lu9/j0;->o:Ljava/text/DecimalFormat;

    .line 78
    .line 79
    int-to-long v5, v3

    .line 80
    invoke-virtual {v4, v5, v6}, Ljava/text/NumberFormat;->format(J)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 85
    .line 86
    .line 87
    :goto_3
    add-int/lit8 v2, v2, 0x1

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_4
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    return-object p1
.end method

.method public hashCode()I
    .locals 5

    .line 1
    iget v0, p0, Lu9/j0;->j:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0}, Lu9/j0;->t(I)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    :goto_0
    iget-object v2, p0, Lu9/j0;->e:[B

    .line 12
    .line 13
    array-length v3, v2

    .line 14
    if-ge v1, v3, :cond_1

    .line 15
    .line 16
    shl-int/lit8 v3, v0, 0x3

    .line 17
    .line 18
    sget-object v4, Lu9/j0;->p:[B

    .line 19
    .line 20
    aget-byte v2, v2, v1

    .line 21
    .line 22
    and-int/lit16 v2, v2, 0xff

    .line 23
    .line 24
    aget-byte v2, v4, v2

    .line 25
    .line 26
    add-int/2addr v3, v2

    .line 27
    add-int/2addr v0, v3

    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iput v0, p0, Lu9/j0;->j:I

    .line 32
    .line 33
    return v0
.end method

.method public final k([BI)Z
    .locals 9

    .line 1
    invoke-virtual {p0}, Lu9/j0;->q()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, v1}, Lu9/j0;->t(I)I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    move v3, v1

    .line 11
    :goto_0
    if-ge v3, v0, :cond_4

    .line 12
    .line 13
    iget-object v4, p0, Lu9/j0;->e:[B

    .line 14
    .line 15
    aget-byte v4, v4, v2

    .line 16
    .line 17
    aget-byte v5, p1, p2

    .line 18
    .line 19
    if-eq v4, v5, :cond_0

    .line 20
    .line 21
    return v1

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 23
    .line 24
    add-int/lit8 p2, p2, 0x1

    .line 25
    .line 26
    const/16 v5, 0x3f

    .line 27
    .line 28
    if-gt v4, v5, :cond_3

    .line 29
    .line 30
    move v5, v1

    .line 31
    :goto_1
    if-ge v5, v4, :cond_2

    .line 32
    .line 33
    sget-object v6, Lu9/j0;->p:[B

    .line 34
    .line 35
    iget-object v7, p0, Lu9/j0;->e:[B

    .line 36
    .line 37
    add-int/lit8 v8, v2, 0x1

    .line 38
    .line 39
    aget-byte v2, v7, v2

    .line 40
    .line 41
    and-int/lit16 v2, v2, 0xff

    .line 42
    .line 43
    aget-byte v2, v6, v2

    .line 44
    .line 45
    add-int/lit8 v7, p2, 0x1

    .line 46
    .line 47
    aget-byte p2, p1, p2

    .line 48
    .line 49
    and-int/lit16 p2, p2, 0xff

    .line 50
    .line 51
    aget-byte p2, v6, p2

    .line 52
    .line 53
    if-eq v2, p2, :cond_1

    .line 54
    .line 55
    return v1

    .line 56
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 57
    .line 58
    move p2, v7

    .line 59
    move v2, v8

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 65
    .line 66
    const-string p2, "invalid label"

    .line 67
    .line 68
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p1

    .line 72
    :cond_4
    const/4 p1, 0x1

    .line 73
    return p1
.end method

.method public m(Lu9/r;)Lu9/j0;
    .locals 8

    .line 1
    invoke-virtual {p1}, Lu9/v0;->n()Lu9/j0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lu9/r;->J()Lu9/j0;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, v0}, Lu9/j0;->x(Lu9/j0;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    return-object p1

    .line 17
    :cond_0
    invoke-virtual {p0}, Lu9/j0;->q()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-virtual {v0}, Lu9/j0;->q()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    sub-int/2addr v1, v2

    .line 26
    invoke-virtual {p0}, Lu9/j0;->r()S

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    invoke-virtual {v0}, Lu9/j0;->r()S

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    sub-int/2addr v2, v0

    .line 35
    const/4 v0, 0x0

    .line 36
    invoke-virtual {p0, v0}, Lu9/j0;->t(I)I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    invoke-virtual {p1}, Lu9/j0;->q()I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    invoke-virtual {p1}, Lu9/j0;->r()S

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    add-int v6, v2, v5

    .line 49
    .line 50
    const/16 v7, 0xff

    .line 51
    .line 52
    if-gt v6, v7, :cond_2

    .line 53
    .line 54
    new-instance v7, Lu9/j0;

    .line 55
    .line 56
    invoke-direct {v7}, Lu9/j0;-><init>()V

    .line 57
    .line 58
    .line 59
    add-int/2addr v1, v4

    .line 60
    invoke-virtual {v7, v1}, Lu9/j0;->v(I)V

    .line 61
    .line 62
    .line 63
    new-array v4, v6, [B

    .line 64
    .line 65
    iput-object v4, v7, Lu9/j0;->e:[B

    .line 66
    .line 67
    iget-object v6, p0, Lu9/j0;->e:[B

    .line 68
    .line 69
    invoke-static {v6, v3, v4, v0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 70
    .line 71
    .line 72
    iget-object p1, p1, Lu9/j0;->e:[B

    .line 73
    .line 74
    iget-object v3, v7, Lu9/j0;->e:[B

    .line 75
    .line 76
    invoke-static {p1, v0, v3, v2, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 77
    .line 78
    .line 79
    move p1, v0

    .line 80
    :goto_0
    const/4 v2, 0x7

    .line 81
    if-ge v0, v2, :cond_1

    .line 82
    .line 83
    if-ge v0, v1, :cond_1

    .line 84
    .line 85
    invoke-virtual {v7, v0, p1}, Lu9/j0;->w(II)V

    .line 86
    .line 87
    .line 88
    iget-object v2, v7, Lu9/j0;->e:[B

    .line 89
    .line 90
    aget-byte v2, v2, p1

    .line 91
    .line 92
    add-int/lit8 v2, v2, 0x1

    .line 93
    .line 94
    add-int/2addr p1, v2

    .line 95
    add-int/lit8 v0, v0, 0x1

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_1
    return-object v7

    .line 99
    :cond_2
    new-instance p1, Lu9/k0;

    .line 100
    .line 101
    invoke-direct {p1}, Lu9/k0;-><init>()V

    .line 102
    .line 103
    .line 104
    throw p1
.end method

.method public final o()I
    .locals 4

    .line 1
    iget-wide v0, p0, Lu9/j0;->i:J

    .line 2
    .line 3
    const-wide/16 v2, 0xff

    .line 4
    .line 5
    and-long/2addr v0, v2

    .line 6
    long-to-int v0, v0

    .line 7
    return v0
.end method

.method public p()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Lu9/j0;->q()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v2, p0, Lu9/j0;->e:[B

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    sub-int/2addr v0, v3

    .line 13
    invoke-virtual {p0, v0}, Lu9/j0;->t(I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    aget-byte v0, v2, v0

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    move v1, v3

    .line 22
    :cond_1
    return v1
.end method

.method public q()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lu9/j0;->o()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public r()S
    .locals 2

    .line 1
    invoke-virtual {p0}, Lu9/j0;->o()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v0, p0, Lu9/j0;->e:[B

    .line 10
    .line 11
    array-length v0, v0

    .line 12
    invoke-virtual {p0, v1}, Lu9/j0;->t(I)I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    sub-int/2addr v0, v1

    .line 17
    int-to-short v0, v0

    .line 18
    return v0
.end method

.method public final t(I)I
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lu9/j0;->o()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    if-ltz p1, :cond_3

    .line 12
    .line 13
    invoke-virtual {p0}, Lu9/j0;->o()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-ge p1, v0, :cond_3

    .line 18
    .line 19
    const/4 v0, 0x7

    .line 20
    if-ge p1, v0, :cond_1

    .line 21
    .line 22
    sub-int/2addr v0, p1

    .line 23
    mul-int/lit8 v0, v0, 0x8

    .line 24
    .line 25
    iget-wide v1, p0, Lu9/j0;->i:J

    .line 26
    .line 27
    ushr-long v0, v1, v0

    .line 28
    .line 29
    long-to-int p1, v0

    .line 30
    and-int/lit16 p1, p1, 0xff

    .line 31
    .line 32
    return p1

    .line 33
    :cond_1
    const/4 v0, 0x6

    .line 34
    invoke-virtual {p0, v0}, Lu9/j0;->t(I)I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    :goto_0
    if-ge v0, p1, :cond_2

    .line 39
    .line 40
    iget-object v2, p0, Lu9/j0;->e:[B

    .line 41
    .line 42
    aget-byte v2, v2, v1

    .line 43
    .line 44
    add-int/lit8 v2, v2, 0x1

    .line 45
    .line 46
    add-int/2addr v1, v2

    .line 47
    add-int/lit8 v0, v0, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    return v1

    .line 51
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 52
    .line 53
    const-string v0, "label out of range"

    .line 54
    .line 55
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p1
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lu9/j0;->y(Z)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public final v(I)V
    .locals 4

    .line 1
    iget-wide v0, p0, Lu9/j0;->i:J

    .line 2
    .line 3
    const-wide/16 v2, -0x100

    .line 4
    .line 5
    and-long/2addr v0, v2

    .line 6
    int-to-long v2, p1

    .line 7
    or-long/2addr v0, v2

    .line 8
    iput-wide v0, p0, Lu9/j0;->i:J

    .line 9
    .line 10
    return-void
.end method

.method public final w(II)V
    .locals 5

    .line 1
    const/4 v0, 0x7

    .line 2
    if-lt p1, v0, :cond_0

    .line 3
    .line 4
    return-void

    .line 5
    :cond_0
    sub-int/2addr v0, p1

    .line 6
    mul-int/lit8 v0, v0, 0x8

    .line 7
    .line 8
    iget-wide v1, p0, Lu9/j0;->i:J

    .line 9
    .line 10
    const-wide/16 v3, 0xff

    .line 11
    .line 12
    shl-long/2addr v3, v0

    .line 13
    not-long v3, v3

    .line 14
    and-long/2addr v1, v3

    .line 15
    int-to-long p1, p2

    .line 16
    shl-long/2addr p1, v0

    .line 17
    or-long/2addr p1, v1

    .line 18
    iput-wide p1, p0, Lu9/j0;->i:J

    .line 19
    .line 20
    return-void
.end method

.method public x(Lu9/j0;)Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lu9/j0;->q()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Lu9/j0;->q()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-le v1, v0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return p1

    .line 13
    :cond_0
    if-ne v1, v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lu9/j0;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    :cond_1
    iget-object v2, p0, Lu9/j0;->e:[B

    .line 21
    .line 22
    sub-int/2addr v0, v1

    .line 23
    invoke-virtual {p0, v0}, Lu9/j0;->t(I)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-virtual {p1, v2, v0}, Lu9/j0;->k([BI)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    return p1
.end method

.method public y(Z)Ljava/lang/String;
    .locals 6

    .line 1
    invoke-virtual {p0}, Lu9/j0;->q()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p1, "@"

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x1

    .line 12
    if-ne v0, v2, :cond_1

    .line 13
    .line 14
    iget-object v2, p0, Lu9/j0;->e:[B

    .line 15
    .line 16
    invoke-virtual {p0, v1}, Lu9/j0;->t(I)I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    aget-byte v2, v2, v3

    .line 21
    .line 22
    if-nez v2, :cond_1

    .line 23
    .line 24
    const-string p1, "."

    .line 25
    .line 26
    return-object p1

    .line 27
    :cond_1
    new-instance v2, Ljava/lang/StringBuffer;

    .line 28
    .line 29
    invoke-direct {v2}, Ljava/lang/StringBuffer;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v1}, Lu9/j0;->t(I)I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    :goto_0
    if-ge v1, v0, :cond_5

    .line 37
    .line 38
    iget-object v4, p0, Lu9/j0;->e:[B

    .line 39
    .line 40
    aget-byte v4, v4, v3

    .line 41
    .line 42
    const/16 v5, 0x3f

    .line 43
    .line 44
    if-gt v4, v5, :cond_4

    .line 45
    .line 46
    const/16 v5, 0x2e

    .line 47
    .line 48
    if-nez v4, :cond_2

    .line 49
    .line 50
    if-nez p1, :cond_5

    .line 51
    .line 52
    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    if-lez v1, :cond_3

    .line 57
    .line 58
    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 59
    .line 60
    .line 61
    :cond_3
    iget-object v5, p0, Lu9/j0;->e:[B

    .line 62
    .line 63
    invoke-virtual {p0, v5, v3}, Lu9/j0;->f([BI)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 68
    .line 69
    .line 70
    add-int/lit8 v4, v4, 0x1

    .line 71
    .line 72
    add-int/2addr v3, v4

    .line 73
    add-int/lit8 v1, v1, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 77
    .line 78
    const-string v0, "invalid label"

    .line 79
    .line 80
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    throw p1

    .line 84
    :cond_5
    :goto_1
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    return-object p1
.end method

.method public z(Lu9/u;Lu9/n;)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lu9/j0;->p()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_5

    .line 6
    .line 7
    invoke-virtual {p0}, Lu9/j0;->q()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    move v2, v1

    .line 13
    :goto_0
    add-int/lit8 v3, v0, -0x1

    .line 14
    .line 15
    if-ge v2, v3, :cond_4

    .line 16
    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    move-object v3, p0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v3, Lu9/j0;

    .line 22
    .line 23
    invoke-direct {v3, p0, v2}, Lu9/j0;-><init>(Lu9/j0;I)V

    .line 24
    .line 25
    .line 26
    :goto_1
    if-eqz p2, :cond_1

    .line 27
    .line 28
    invoke-virtual {p2, v3}, Lu9/n;->b(Lu9/j0;)I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    goto :goto_2

    .line 33
    :cond_1
    const/4 v4, -0x1

    .line 34
    :goto_2
    if-ltz v4, :cond_2

    .line 35
    .line 36
    const p2, 0xc000

    .line 37
    .line 38
    .line 39
    or-int/2addr p2, v4

    .line 40
    invoke-virtual {p1, p2}, Lu9/u;->i(I)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    if-eqz p2, :cond_3

    .line 45
    .line 46
    invoke-virtual {p1}, Lu9/u;->b()I

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    invoke-virtual {p2, v4, v3}, Lu9/n;->a(ILu9/j0;)V

    .line 51
    .line 52
    .line 53
    :cond_3
    invoke-virtual {p0, v2}, Lu9/j0;->t(I)I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    iget-object v4, p0, Lu9/j0;->e:[B

    .line 58
    .line 59
    aget-byte v5, v4, v3

    .line 60
    .line 61
    add-int/lit8 v5, v5, 0x1

    .line 62
    .line 63
    invoke-virtual {p1, v4, v3, v5}, Lu9/u;->g([BII)V

    .line 64
    .line 65
    .line 66
    add-int/lit8 v2, v2, 0x1

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_4
    invoke-virtual {p1, v1}, Lu9/u;->l(I)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 74
    .line 75
    const-string p2, "toWire() called on non-absolute name"

    .line 76
    .line 77
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    throw p1
.end method
