.class public final Ll5/b;
.super Lf5/d;
.source "AesGcmHkdfStreamingKeyManager.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lf5/d<",
        "Lk5/o;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    new-instance v0, Ll5/b$a;

    .line 2
    .line 3
    const-class v1, LX4/z;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ll5/b$a;-><init>(Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    new-array v1, v1, [Lf5/m;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    aput-object v0, v1, v2

    .line 13
    .line 14
    const-class v0, Lk5/o;

    .line 15
    .line 16
    invoke-direct {p0, v0, v1}, Lf5/d;-><init>(Ljava/lang/Class;[Lf5/m;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static synthetic k(Lk5/q;)V
    .locals 0

    .line 1
    invoke-static {p0}, Ll5/b;->r(Lk5/q;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(ILk5/A;II)Lk5/p;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Ll5/b;->m(ILk5/A;II)Lk5/p;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static m(ILk5/A;II)Lk5/p;
    .locals 1

    .line 1
    invoke-static {}, Lk5/q;->d0()Lk5/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p3}, Lk5/q$b;->y(I)Lk5/q$b;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    invoke-virtual {p3, p2}, Lk5/q$b;->z(I)Lk5/q$b;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p2, p1}, Lk5/q$b;->A(Lk5/A;)Lk5/q$b;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/y$a;->n()Lcom/google/crypto/tink/shaded/protobuf/y;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lk5/q;

    .line 22
    .line 23
    invoke-static {}, Lk5/p;->a0()Lk5/p$b;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-virtual {p2, p0}, Lk5/p$b;->y(I)Lk5/p$b;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p0, p1}, Lk5/p$b;->z(Lk5/q;)Lk5/p$b;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/y$a;->n()Lcom/google/crypto/tink/shaded/protobuf/y;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, Lk5/p;

    .line 40
    .line 41
    return-object p0
.end method

.method public static p(Z)V
    .locals 1

    .line 1
    new-instance v0, Ll5/b;

    .line 2
    .line 3
    invoke-direct {v0}, Ll5/b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0, p0}, LX4/x;->l(Lf5/d;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static r(Lk5/q;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lk5/q;->b0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Lm5/z;->a(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lk5/q;->c0()Lk5/A;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Lk5/A;->UNKNOWN_HASH:Lk5/A;

    .line 13
    .line 14
    if-eq v0, v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Lk5/q;->Z()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-virtual {p0}, Lk5/q;->b0()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    add-int/lit8 p0, p0, 0x19

    .line 25
    .line 26
    if-lt v0, p0, :cond_0

    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 30
    .line 31
    const-string v0, "ciphertext_segment_size must be at least (derived_key_size + NONCE_PREFIX_IN_BYTES + TAG_SIZE_IN_BYTES + 2)"

    .line 32
    .line 33
    invoke-direct {p0, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p0

    .line 37
    :cond_1
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 38
    .line 39
    const-string v0, "unknown HKDF hash type"

    .line 40
    .line 41
    invoke-direct {p0, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p0
.end method


# virtual methods
.method public d()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey"

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Lf5/d$a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lf5/d$a<",
            "Lk5/p;",
            "Lk5/o;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ll5/b$b;

    .line 2
    .line 3
    const-class v1, Lk5/p;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Ll5/b$b;-><init>(Ll5/b;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public g()Lk5/E$c;
    .locals 1

    .line 1
    sget-object v0, Lk5/E$c;->SYMMETRIC:Lk5/E$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic h(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ll5/b;->o(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/o;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic j(Lcom/google/crypto/tink/shaded/protobuf/S;)V
    .locals 0

    .line 1
    check-cast p1, Lk5/o;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ll5/b;->q(Lk5/o;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public n()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public o(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/o;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/p;->b()Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, v0}, Lk5/o;->d0(Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/p;)Lk5/o;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public q(Lk5/o;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lk5/o;->b0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Ll5/b;->n()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {v0, v1}, Lm5/z;->c(II)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Lk5/o;->a0()Lk5/q;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {p1}, Ll5/b;->r(Lk5/q;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
