.class public final Lm5/a;
.super Lm5/p;
.source "AesCtrHmacStreaming.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm5/a$a;,
        Lm5/a$b;
    }
.end annotation


# static fields
.field public static final i:Lc5/b$b;


# instance fields
.field public final a:I

.field public final b:Ljava/lang/String;

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:I

.field public final g:Ljava/lang/String;

.field public final h:[B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lc5/b$b;->ALGORITHM_NOT_FIPS:Lc5/b$b;

    .line 2
    .line 3
    sput-object v0, Lm5/a;->i:Lc5/b$b;

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>([BLjava/lang/String;ILjava/lang/String;III)V
    .locals 7

    .line 1
    invoke-direct {p0}, Lm5/p;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lm5/a;->i:Lc5/b$b;

    .line 5
    .line 6
    invoke-virtual {v0}, Lc5/b$b;->isCompatible()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    array-length v1, p1

    .line 13
    move v2, p3

    .line 14
    move-object v3, p4

    .line 15
    move v4, p5

    .line 16
    move v5, p6

    .line 17
    move v6, p7

    .line 18
    invoke-static/range {v1 .. v6}, Lm5/a;->C(IILjava/lang/String;III)V

    .line 19
    .line 20
    .line 21
    array-length v0, p1

    .line 22
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Lm5/a;->h:[B

    .line 27
    .line 28
    iput-object p2, p0, Lm5/a;->g:Ljava/lang/String;

    .line 29
    .line 30
    iput p3, p0, Lm5/a;->a:I

    .line 31
    .line 32
    iput-object p4, p0, Lm5/a;->b:Ljava/lang/String;

    .line 33
    .line 34
    iput p5, p0, Lm5/a;->c:I

    .line 35
    .line 36
    iput p6, p0, Lm5/a;->d:I

    .line 37
    .line 38
    iput p7, p0, Lm5/a;->f:I

    .line 39
    .line 40
    sub-int/2addr p6, p5

    .line 41
    iput p6, p0, Lm5/a;->e:I

    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 45
    .line 46
    const-string p2, "Can not use AES-CTR-HMAC streaming in FIPS-mode."

    .line 47
    .line 48
    invoke-direct {p1, p2}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p1
.end method

.method public static C(IILjava/lang/String;III)V
    .locals 1

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    if-lt p0, v0, :cond_6

    .line 4
    .line 5
    if-lt p0, p1, :cond_6

    .line 6
    .line 7
    invoke-static {p1}, Lm5/z;->a(I)V

    .line 8
    .line 9
    .line 10
    const/16 p0, 0xa

    .line 11
    .line 12
    if-lt p3, p0, :cond_5

    .line 13
    .line 14
    const-string p0, "HmacSha1"

    .line 15
    .line 16
    invoke-virtual {p2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    const/16 p0, 0x14

    .line 23
    .line 24
    if-gt p3, p0, :cond_2

    .line 25
    .line 26
    :cond_0
    const-string p0, "HmacSha256"

    .line 27
    .line 28
    invoke-virtual {p2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-eqz p0, :cond_1

    .line 33
    .line 34
    const/16 p0, 0x20

    .line 35
    .line 36
    if-gt p3, p0, :cond_2

    .line 37
    .line 38
    :cond_1
    const-string p0, "HmacSha512"

    .line 39
    .line 40
    invoke-virtual {p2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    if-eqz p0, :cond_3

    .line 45
    .line 46
    const/16 p0, 0x40

    .line 47
    .line 48
    if-gt p3, p0, :cond_2

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    new-instance p0, Ljava/security/InvalidAlgorithmParameterException;

    .line 52
    .line 53
    const-string p1, "tag size too big"

    .line 54
    .line 55
    invoke-direct {p0, p1}, Ljava/security/InvalidAlgorithmParameterException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :cond_3
    :goto_0
    sub-int/2addr p4, p5

    .line 60
    sub-int/2addr p4, p3

    .line 61
    sub-int/2addr p4, p1

    .line 62
    add-int/lit8 p4, p4, -0x8

    .line 63
    .line 64
    if-lez p4, :cond_4

    .line 65
    .line 66
    return-void

    .line 67
    :cond_4
    new-instance p0, Ljava/security/InvalidAlgorithmParameterException;

    .line 68
    .line 69
    const-string p1, "ciphertextSegmentSize too small"

    .line 70
    .line 71
    invoke-direct {p0, p1}, Ljava/security/InvalidAlgorithmParameterException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw p0

    .line 75
    :cond_5
    new-instance p0, Ljava/security/InvalidAlgorithmParameterException;

    .line 76
    .line 77
    new-instance p1, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    const-string p2, "tag size too small "

    .line 83
    .line 84
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-direct {p0, p1}, Ljava/security/InvalidAlgorithmParameterException;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    throw p0

    .line 98
    :cond_6
    new-instance p0, Ljava/security/InvalidAlgorithmParameterException;

    .line 99
    .line 100
    new-instance p2, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 103
    .line 104
    .line 105
    const-string p3, "ikm too short, must be >= "

    .line 106
    .line 107
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-direct {p0, p1}, Ljava/security/InvalidAlgorithmParameterException;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    throw p0
.end method

.method public static synthetic i()Ljavax/crypto/Cipher;
    .locals 1

    .line 1
    invoke-static {}, Lm5/a;->s()Ljavax/crypto/Cipher;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic j(Lm5/a;)Ljavax/crypto/Mac;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lm5/a;->w()Ljavax/crypto/Mac;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(Lm5/a;)[B
    .locals 0

    .line 1
    invoke-virtual {p0}, Lm5/a;->B()[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(Lm5/a;)[B
    .locals 0

    .line 1
    invoke-virtual {p0}, Lm5/a;->A()[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic m(Lm5/a;[B[B)[B
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lm5/a;->u([B[B)[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic n(Lm5/a;[B)Ljavax/crypto/spec/SecretKeySpec;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lm5/a;->v([B)Ljavax/crypto/spec/SecretKeySpec;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic o(Lm5/a;[B)Ljavax/crypto/spec/SecretKeySpec;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lm5/a;->t([B)Ljavax/crypto/spec/SecretKeySpec;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic p(Lm5/a;[BJZ)[B
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lm5/a;->z([BJZ)[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic q(Lm5/a;)I
    .locals 0

    .line 1
    iget p0, p0, Lm5/a;->c:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic r(Lm5/a;)I
    .locals 0

    .line 1
    iget p0, p0, Lm5/a;->a:I

    .line 2
    .line 3
    return p0
.end method

.method public static s()Ljavax/crypto/Cipher;
    .locals 2

    .line 1
    sget-object v0, Lm5/k;->b:Lm5/k;

    .line 2
    .line 3
    const-string v1, "AES/CTR/NoPadding"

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


# virtual methods
.method public final A()[B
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

.method public final B()[B
    .locals 1

    .line 1
    iget v0, p0, Lm5/a;->a:I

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
    invoke-virtual {p0}, Lm5/a;->e()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lm5/a;->f:I

    .line 6
    .line 7
    add-int/2addr v0, v1

    .line 8
    return v0
.end method

.method public d()I
    .locals 1

    .line 1
    iget v0, p0, Lm5/a;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public e()I
    .locals 1

    .line 1
    iget v0, p0, Lm5/a;->a:I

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
    iget v0, p0, Lm5/a;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public bridge synthetic g()Lm5/u;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lm5/a;->x()Lm5/a$a;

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
    invoke-virtual {p0, p1}, Lm5/a;->y([B)Lm5/a$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final t([B)Ljavax/crypto/spec/SecretKeySpec;
    .locals 4

    .line 1
    new-instance v0, Ljavax/crypto/spec/SecretKeySpec;

    .line 2
    .line 3
    iget v1, p0, Lm5/a;->a:I

    .line 4
    .line 5
    const/16 v2, 0x20

    .line 6
    .line 7
    iget-object v3, p0, Lm5/a;->b:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {v0, p1, v1, v2, v3}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BIILjava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final u([B[B)[B
    .locals 3

    .line 1
    iget v0, p0, Lm5/a;->a:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x20

    .line 4
    .line 5
    iget-object v1, p0, Lm5/a;->g:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p0, Lm5/a;->h:[B

    .line 8
    .line 9
    invoke-static {v1, v2, p1, p2, v0}, Lm5/n;->a(Ljava/lang/String;[B[B[BI)[B

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final v([B)Ljavax/crypto/spec/SecretKeySpec;
    .locals 4

    .line 1
    new-instance v0, Ljavax/crypto/spec/SecretKeySpec;

    .line 2
    .line 3
    iget v1, p0, Lm5/a;->a:I

    .line 4
    .line 5
    const-string v2, "AES"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, p1, v3, v1, v2}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BIILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final w()Ljavax/crypto/Mac;
    .locals 2

    .line 1
    sget-object v0, Lm5/k;->c:Lm5/k;

    .line 2
    .line 3
    iget-object v1, p0, Lm5/a;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lm5/k;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljavax/crypto/Mac;

    .line 10
    .line 11
    return-object v0
.end method

.method public x()Lm5/a$a;
    .locals 1

    .line 1
    new-instance v0, Lm5/a$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lm5/a$a;-><init>(Lm5/a;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public y([B)Lm5/a$b;
    .locals 1

    .line 1
    new-instance v0, Lm5/a$b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lm5/a$b;-><init>(Lm5/a;[B)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final z([BJZ)[B
    .locals 2

    .line 1
    const/16 v0, 0x10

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
    invoke-virtual {v0, p1}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 13
    .line 14
    .line 15
    invoke-static {v0, p2, p3}, Lm5/y;->c(Ljava/nio/ByteBuffer;J)V

    .line 16
    .line 17
    .line 18
    int-to-byte p1, p4

    .line 19
    invoke-virtual {v0, p1}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    invoke-virtual {v0, p1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
