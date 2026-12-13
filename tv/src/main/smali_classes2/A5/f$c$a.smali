.class public final LA5/f$c$a;
.super Ljava/lang/Object;
.source "MinimalEncoder.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA5/f$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:Lz5/b;

.field public final b:I

.field public final c:I

.field public final d:I

.field public final synthetic e:LA5/f$c;


# direct methods
.method public constructor <init>(LA5/f$c;Lz5/b;III)V
    .locals 0

    .line 1
    iput-object p1, p0, LA5/f$c$a;->e:LA5/f$c;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LA5/f$c$a;->a:Lz5/b;

    .line 7
    .line 8
    iput p3, p0, LA5/f$c$a;->b:I

    .line 9
    .line 10
    iput p4, p0, LA5/f$c$a;->c:I

    .line 11
    .line 12
    iput p5, p0, LA5/f$c$a;->d:I

    .line 13
    .line 14
    return-void
.end method

.method public static synthetic a(LA5/f$c$a;)Lz5/b;
    .locals 0

    .line 1
    iget-object p0, p0, LA5/f$c$a;->a:Lz5/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(LA5/f$c$a;Lz5/c;)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LA5/f$c$a;->f(Lz5/c;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic c(LA5/f$c$a;Lr5/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LA5/f$c$a;->d(Lr5/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final d(Lr5/a;)V
    .locals 4

    .line 1
    iget-object v0, p0, LA5/f$c$a;->a:Lz5/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz5/b;->getBits()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x4

    .line 8
    invoke-virtual {p1, v0, v1}, Lr5/a;->c(II)V

    .line 9
    .line 10
    .line 11
    iget v0, p0, LA5/f$c$a;->d:I

    .line 12
    .line 13
    if-lez v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, LA5/f$c$a;->e()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iget-object v1, p0, LA5/f$c$a;->a:Lz5/b;

    .line 20
    .line 21
    iget-object v2, p0, LA5/f$c$a;->e:LA5/f$c;

    .line 22
    .line 23
    invoke-static {v2}, LA5/f$c;->a(LA5/f$c;)Lz5/c;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v1, v2}, Lz5/b;->getCharacterCountBits(Lz5/c;)I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    invoke-virtual {p1, v0, v1}, Lr5/a;->c(II)V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object v0, p0, LA5/f$c$a;->a:Lz5/b;

    .line 35
    .line 36
    sget-object v1, Lz5/b;->ECI:Lz5/b;

    .line 37
    .line 38
    if-ne v0, v1, :cond_1

    .line 39
    .line 40
    iget-object v0, p0, LA5/f$c$a;->e:LA5/f$c;

    .line 41
    .line 42
    iget-object v0, v0, LA5/f$c;->c:LA5/f;

    .line 43
    .line 44
    invoke-static {v0}, LA5/f;->c(LA5/f;)Lr5/d;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget v1, p0, LA5/f$c$a;->c:I

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Lr5/d;->e(I)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    const/16 v1, 0x8

    .line 55
    .line 56
    invoke-virtual {p1, v0, v1}, Lr5/a;->c(II)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    iget v0, p0, LA5/f$c$a;->d:I

    .line 61
    .line 62
    if-lez v0, :cond_2

    .line 63
    .line 64
    iget-object v0, p0, LA5/f$c$a;->e:LA5/f$c;

    .line 65
    .line 66
    iget-object v0, v0, LA5/f$c;->c:LA5/f;

    .line 67
    .line 68
    invoke-static {v0}, LA5/f;->b(LA5/f;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    iget v1, p0, LA5/f$c$a;->b:I

    .line 73
    .line 74
    iget v2, p0, LA5/f$c$a;->d:I

    .line 75
    .line 76
    add-int/2addr v2, v1

    .line 77
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iget-object v1, p0, LA5/f$c$a;->a:Lz5/b;

    .line 82
    .line 83
    iget-object v2, p0, LA5/f$c$a;->e:LA5/f$c;

    .line 84
    .line 85
    iget-object v2, v2, LA5/f$c;->c:LA5/f;

    .line 86
    .line 87
    invoke-static {v2}, LA5/f;->c(LA5/f;)Lr5/d;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    iget v3, p0, LA5/f$c$a;->c:I

    .line 92
    .line 93
    invoke-virtual {v2, v3}, Lr5/d;->d(I)Ljava/nio/charset/Charset;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-static {v0, v1, p1, v2}, LA5/c;->c(Ljava/lang/String;Lz5/b;Lr5/a;Ljava/nio/charset/Charset;)V

    .line 98
    .line 99
    .line 100
    :cond_2
    :goto_0
    return-void
.end method

.method public final e()I
    .locals 4

    .line 1
    iget-object v0, p0, LA5/f$c$a;->a:Lz5/b;

    .line 2
    .line 3
    sget-object v1, Lz5/b;->BYTE:Lz5/b;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LA5/f$c$a;->e:LA5/f$c;

    .line 8
    .line 9
    iget-object v0, v0, LA5/f$c;->c:LA5/f;

    .line 10
    .line 11
    invoke-static {v0}, LA5/f;->c(LA5/f;)Lr5/d;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, LA5/f$c$a;->e:LA5/f$c;

    .line 16
    .line 17
    iget-object v1, v1, LA5/f$c;->c:LA5/f;

    .line 18
    .line 19
    invoke-static {v1}, LA5/f;->b(LA5/f;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget v2, p0, LA5/f$c$a;->b:I

    .line 24
    .line 25
    iget v3, p0, LA5/f$c$a;->d:I

    .line 26
    .line 27
    add-int/2addr v3, v2

    .line 28
    invoke-virtual {v1, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iget v2, p0, LA5/f$c$a;->c:I

    .line 33
    .line 34
    invoke-virtual {v0, v1, v2}, Lr5/d;->c(Ljava/lang/String;I)[B

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    array-length v0, v0

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget v0, p0, LA5/f$c$a;->d:I

    .line 41
    .line 42
    :goto_0
    return v0
.end method

.method public final f(Lz5/c;)I
    .locals 7

    .line 1
    iget-object v0, p0, LA5/f$c$a;->a:Lz5/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lz5/b;->getCharacterCountBits(Lz5/c;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    add-int/lit8 v0, p1, 0x4

    .line 8
    .line 9
    sget-object v1, LA5/f$a;->b:[I

    .line 10
    .line 11
    iget-object v2, p0, LA5/f$c$a;->a:Lz5/b;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    aget v1, v1, v2

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    if-eq v1, v2, :cond_6

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x2

    .line 24
    if-eq v1, v4, :cond_5

    .line 25
    .line 26
    const/4 v5, 0x3

    .line 27
    const/4 v6, 0x4

    .line 28
    if-eq v1, v5, :cond_2

    .line 29
    .line 30
    if-eq v1, v6, :cond_1

    .line 31
    .line 32
    const/4 v2, 0x5

    .line 33
    if-eq v1, v2, :cond_0

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_0
    add-int/lit8 v0, p1, 0xc

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_1
    invoke-virtual {p0}, LA5/f$c$a;->e()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    mul-int/lit8 p1, p1, 0x8

    .line 44
    .line 45
    :goto_0
    add-int/2addr v0, p1

    .line 46
    goto :goto_2

    .line 47
    :cond_2
    iget p1, p0, LA5/f$c$a;->d:I

    .line 48
    .line 49
    div-int/lit8 v1, p1, 0x3

    .line 50
    .line 51
    mul-int/lit8 v1, v1, 0xa

    .line 52
    .line 53
    add-int/2addr v0, v1

    .line 54
    rem-int/2addr p1, v5

    .line 55
    if-ne p1, v2, :cond_3

    .line 56
    .line 57
    move v3, v6

    .line 58
    goto :goto_1

    .line 59
    :cond_3
    if-ne p1, v4, :cond_4

    .line 60
    .line 61
    const/4 v3, 0x7

    .line 62
    :cond_4
    :goto_1
    add-int/2addr v0, v3

    .line 63
    goto :goto_2

    .line 64
    :cond_5
    iget p1, p0, LA5/f$c$a;->d:I

    .line 65
    .line 66
    div-int/lit8 v1, p1, 0x2

    .line 67
    .line 68
    mul-int/lit8 v1, v1, 0xb

    .line 69
    .line 70
    add-int/2addr v0, v1

    .line 71
    rem-int/2addr p1, v4

    .line 72
    if-ne p1, v2, :cond_4

    .line 73
    .line 74
    const/4 v3, 0x6

    .line 75
    goto :goto_1

    .line 76
    :cond_6
    iget p1, p0, LA5/f$c$a;->d:I

    .line 77
    .line 78
    mul-int/lit8 p1, p1, 0xd

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :goto_2
    return v0
.end method

.method public final g(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_2

    .line 12
    .line 13
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/16 v3, 0x20

    .line 18
    .line 19
    if-lt v2, v3, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    const/16 v3, 0x7e

    .line 26
    .line 27
    if-le v2, v3, :cond_0

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_1
    :goto_1
    const/16 v2, 0x2e

    .line 39
    .line 40
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LA5/f$c$a;->a:Lz5/b;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const/16 v1, 0x28

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, LA5/f$c$a;->a:Lz5/b;

    .line 17
    .line 18
    sget-object v2, Lz5/b;->ECI:Lz5/b;

    .line 19
    .line 20
    if-ne v1, v2, :cond_0

    .line 21
    .line 22
    iget-object v1, p0, LA5/f$c$a;->e:LA5/f$c;

    .line 23
    .line 24
    iget-object v1, v1, LA5/f$c;->c:LA5/f;

    .line 25
    .line 26
    invoke-static {v1}, LA5/f;->c(LA5/f;)Lr5/d;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iget v2, p0, LA5/f$c$a;->c:I

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Lr5/d;->d(I)Ljava/nio/charset/Charset;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1}, Ljava/nio/charset/Charset;->displayName()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    iget-object v1, p0, LA5/f$c$a;->e:LA5/f$c;

    .line 45
    .line 46
    iget-object v1, v1, LA5/f$c;->c:LA5/f;

    .line 47
    .line 48
    invoke-static {v1}, LA5/f;->b(LA5/f;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    iget v2, p0, LA5/f$c$a;->b:I

    .line 53
    .line 54
    iget v3, p0, LA5/f$c$a;->d:I

    .line 55
    .line 56
    add-int/2addr v3, v2

    .line 57
    invoke-virtual {v1, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {p0, v1}, LA5/f$c$a;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    :goto_0
    const/16 v1, 0x29

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    return-object v0
.end method
