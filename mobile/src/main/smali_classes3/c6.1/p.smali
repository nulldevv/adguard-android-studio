.class public final Lc6/p;
.super Lj6/d;
.source "AesGcmKeyManager.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lj6/d<",
        "Lo6/r;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    new-instance v0, Lc6/p$a;

    .line 2
    .line 3
    const-class v1, Lb6/a;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lc6/p$a;-><init>(Ljava/lang/Class;)V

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
    const-class v0, Lo6/r;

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
    invoke-static {p0, p1}, Lc6/p;->l(ILb6/l$b;)Lj6/d$a$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static l(ILb6/l$b;)Lj6/d$a$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lb6/l$b;",
            ")",
            "Lj6/d$a$a<",
            "Lo6/s;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lo6/s;->Y()Lo6/s$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lo6/s$b;->y(I)Lo6/s$b;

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
    check-cast p0, Lo6/s;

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

.method public static o(Z)V
    .locals 1

    .line 1
    new-instance v0, Lc6/p;

    .line 2
    .line 3
    invoke-direct {v0}, Lc6/p;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0, p0}, Lb6/x;->l(Lj6/d;Z)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lc6/s;->c()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a()Lg6/b$b;
    .locals 1

    .line 1
    sget-object v0, Lg6/b$b;->ALGORITHM_REQUIRES_BORINGCRYPTO:Lg6/b$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "type.googleapis.com/google.crypto.tink.AesGcmKey"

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
            "Lo6/s;",
            "Lo6/r;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lc6/p$b;

    .line 2
    .line 3
    const-class v1, Lo6/s;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lc6/p$b;-><init>(Lc6/p;Ljava/lang/Class;)V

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
    invoke-virtual {p0, p1}, Lc6/p;->n(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/r;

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
    check-cast p1, Lo6/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lc6/p;->p(Lo6/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public m()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public n(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/r;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/p;->b()Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, v0}, Lo6/r;->b0(Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/p;)Lo6/r;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public p(Lo6/r;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lo6/r;->Z()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lc6/p;->m()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {v0, v1}, Lq6/z;->c(II)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Lo6/r;->Y()Lcom/google/crypto/tink/shaded/protobuf/h;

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
