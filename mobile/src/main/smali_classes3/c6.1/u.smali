.class public final Lc6/u;
.super Lj6/d;
.source "AesGcmSivKeyManager.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lj6/d<",
        "Lo6/t;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    new-instance v0, Lc6/u$a;

    .line 2
    .line 3
    const-class v1, Lb6/a;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lc6/u$a;-><init>(Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    new-array v1, v1, [Lj6/m;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    aput-object v0, v1, v2

    .line 13
    .line 14
    const-class v0, Lo6/t;

    .line 15
    .line 16
    invoke-direct {p0, v0, v1}, Lj6/d;-><init>(Ljava/lang/Class;[Lj6/m;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static synthetic k(ILb6/l$b;)Lj6/d$a$a;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lc6/u;->m(ILb6/l$b;)Lj6/d$a$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static l()Z
    .locals 1

    .line 1
    :try_start_0
    const-string v0, "AES/GCM-SIV/NoPadding"

    .line 2
    .line 3
    invoke-static {v0}, Ljavax/crypto/Cipher;->getInstance(Ljava/lang/String;)Ljavax/crypto/Cipher;
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljavax/crypto/NoSuchPaddingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    return v0

    .line 8
    :catch_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method private static m(ILb6/l$b;)Lj6/d$a$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lb6/l$b;",
            ")",
            "Lj6/d$a$a<",
            "Lo6/u;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lo6/u;->Y()Lo6/u$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lo6/u$b;->y(I)Lo6/u$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/y$a;->n()Lcom/google/crypto/tink/shaded/protobuf/y;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Lo6/u;

    .line 14
    .line 15
    new-instance v0, Lj6/d$a$a;

    .line 16
    .line 17
    invoke-direct {v0, p0, p1}, Lj6/d$a$a;-><init>(Ljava/lang/Object;Lb6/l$b;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public static p(Z)V
    .locals 1

    .line 1
    invoke-static {}, Lc6/u;->l()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lc6/u;

    .line 8
    .line 9
    invoke-direct {v0}, Lc6/u;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-static {v0, p0}, Lb6/x;->l(Lj6/d;Z)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lc6/x;->c()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method


# virtual methods
.method public d()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "type.googleapis.com/google.crypto.tink.AesGcmSivKey"

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Lj6/d$a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lj6/d$a<",
            "Lo6/u;",
            "Lo6/t;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lc6/u$b;

    .line 2
    .line 3
    const-class v1, Lo6/u;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lc6/u$b;-><init>(Lc6/u;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public g()Lo6/E$c;
    .locals 1

    .line 1
    sget-object v0, Lo6/E$c;->SYMMETRIC:Lo6/E$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic h(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lc6/u;->o(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/t;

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
    check-cast p1, Lo6/t;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lc6/u;->q(Lo6/t;)V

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

.method public o(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/t;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/p;->b()Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, v0}, Lo6/t;->b0(Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/p;)Lo6/t;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public q(Lo6/t;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lo6/t;->Z()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lc6/u;->n()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {v0, v1}, Lq6/z;->c(II)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Lo6/t;->Y()Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/h;->size()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    invoke-static {p1}, Lq6/z;->a(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
