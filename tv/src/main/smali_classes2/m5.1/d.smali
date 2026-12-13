.class public final Lm5/d;
.super Lm5/p;
.source "AesGcmHkdfStreaming.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm5/d$a;,
        Lm5/d$b;
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:Ljava/lang/String;

.field public final f:[B


# direct methods
.method public constructor <init>([BLjava/lang/String;III)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lm5/p;-><init>()V

    .line 2
    .line 3
    .line 4
    array-length v0, p1

    .line 5
    const/16 v1, 0x10

    .line 6
    .line 7
    if-lt v0, v1, :cond_1

    .line 8
    .line 9
    array-length v0, p1

    .line 10
    if-lt v0, p3, :cond_1

    .line 11
    .line 12
    invoke-static {p3}, Lm5/z;->a(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lm5/d;->e()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    add-int/2addr v0, p5

    .line 20
    add-int/2addr v0, v1

    .line 21
    if-le p4, v0, :cond_0

    .line 22
    .line 23
    array-length v0, p1

    .line 24
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lm5/d;->f:[B

    .line 29
    .line 30
    iput-object p2, p0, Lm5/d;->e:Ljava/lang/String;

    .line 31
    .line 32
    iput p3, p0, Lm5/d;->a:I

    .line 33
    .line 34
    iput p4, p0, Lm5/d;->b:I

    .line 35
    .line 36
    iput p5, p0, Lm5/d;->d:I

    .line 37
    .line 38
    sub-int/2addr p4, v1

    .line 39
    iput p4, p0, Lm5/d;->c:I

    .line 40
    .line 41
    return-void

    .line 42
    :cond_0
    new-instance p1, Ljava/security/InvalidAlgorithmParameterException;

    .line 43
    .line 44
    const-string p2, "ciphertextSegmentSize too small"

    .line 45
    .line 46
    invoke-direct {p1, p2}, Ljava/security/InvalidAlgorithmParameterException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1

    .line 50
    :cond_1
    new-instance p1, Ljava/security/InvalidAlgorithmParameterException;

    .line 51
    .line 52
    new-instance p2, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    const-string p4, "ikm too short, must be >= "

    .line 58
    .line 59
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-static {v1, p3}, Ljava/lang/Math;->max(II)I

    .line 63
    .line 64
    .line 65
    move-result p3

    .line 66
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-direct {p1, p2}, Ljava/security/InvalidAlgorithmParameterException;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw p1
.end method

.method public static synthetic i()Ljavax/crypto/Cipher;
    .locals 1

    .line 1
    invoke-static {}, Lm5/d;->o()Ljavax/crypto/Cipher;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic j(Lm5/d;)[B
    .locals 0

    .line 1
    invoke-direct {p0}, Lm5/d;->u()[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k()[B
    .locals 1

    .line 1
    invoke-static {}, Lm5/d;->t()[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic l(Lm5/d;[B[B)Ljavax/crypto/spec/SecretKeySpec;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lm5/d;->p([B[B)Ljavax/crypto/spec/SecretKeySpec;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic m([BJZ)Ljavax/crypto/spec/GCMParameterSpec;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lm5/d;->s([BJZ)Ljavax/crypto/spec/GCMParameterSpec;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic n(Lm5/d;)I
    .locals 0

    .line 1
    iget p0, p0, Lm5/d;->a:I

    .line 2
    .line 3
    return p0
.end method

.method private static o()Ljavax/crypto/Cipher;
    .locals 2

    .line 1
    sget-object v0, Lm5/k;->b:Lm5/k;

    .line 2
    .line 3
    const-string v1, "AES/GCM/NoPadding"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lm5/k;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljavax/crypto/Cipher;

    .line 10
    .line 11
    return-object v0
.end method

.method public static s([BJZ)Ljavax/crypto/spec/GCMParameterSpec;
    .locals 2

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p0}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 13
    .line 14
    .line 15
    invoke-static {v0, p1, p2}, Lm5/y;->c(Ljava/nio/ByteBuffer;J)V

    .line 16
    .line 17
    .line 18
    int-to-byte p0, p3

    .line 19
    invoke-virtual {v0, p0}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 20
    .line 21
    .line 22
    new-instance p0, Ljavax/crypto/spec/GCMParameterSpec;

    .line 23
    .line 24
    const/16 p1, 0x80

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-direct {p0, p1, p2}, Ljavax/crypto/spec/GCMParameterSpec;-><init>(I[B)V

    .line 31
    .line 32
    .line 33
    return-object p0
.end method

.method private static t()[B
    .locals 1

    .line 1
    const/4 v0, 0x7

    .line 2
    invoke-static {v0}, Lm5/t;->c(I)[B

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method private u()[B
    .locals 1

    .line 1
    iget v0, p0, Lm5/d;->a:I

    .line 2
    .line 3
    invoke-static {v0}, Lm5/t;->c(I)[B

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method


# virtual methods
.method public bridge synthetic a(Ljava/io/OutputStream;[B)Ljava/io/OutputStream;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lm5/p;->a(Ljava/io/OutputStream;[B)Ljava/io/OutputStream;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic b(Ljava/io/InputStream;[B)Ljava/io/InputStream;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lm5/p;->b(Ljava/io/InputStream;[B)Ljava/io/InputStream;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public c()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lm5/d;->e()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lm5/d;->d:I

    .line 6
    .line 7
    add-int/2addr v0, v1

    .line 8
    return v0
.end method

.method public d()I
    .locals 1

    .line 1
    iget v0, p0, Lm5/d;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public e()I
    .locals 1

    .line 1
    iget v0, p0, Lm5/d;->a:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x8

    .line 4
    .line 5
    return v0
.end method

.method public f()I
    .locals 1

    .line 1
    iget v0, p0, Lm5/d;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public bridge synthetic g()Lm5/u;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lm5/d;->q()Lm5/d$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic h([B)Lm5/v;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lm5/d;->r([B)Lm5/d$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final p([B[B)Ljavax/crypto/spec/SecretKeySpec;
    .locals 3

    .line 1
    iget-object v0, p0, Lm5/d;->e:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lm5/d;->f:[B

    .line 4
    .line 5
    iget v2, p0, Lm5/d;->a:I

    .line 6
    .line 7
    invoke-static {v0, v1, p1, p2, v2}, Lm5/n;->a(Ljava/lang/String;[B[B[BI)[B

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    new-instance p2, Ljavax/crypto/spec/SecretKeySpec;

    .line 12
    .line 13
    const-string v0, "AES"

    .line 14
    .line 15
    invoke-direct {p2, p1, v0}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object p2
.end method

.method public q()Lm5/d$a;
    .locals 1

    .line 1
    new-instance v0, Lm5/d$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lm5/d$a;-><init>(Lm5/d;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public r([B)Lm5/d$b;
    .locals 1

    .line 1
    new-instance v0, Lm5/d$b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lm5/d$b;-><init>(Lm5/d;[B)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
