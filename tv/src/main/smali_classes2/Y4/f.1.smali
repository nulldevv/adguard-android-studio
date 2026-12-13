.class public LY4/f;
.super Lf5/d;
.source "AesCtrKeyManager.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lf5/d<",
        "Lk5/i;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    new-instance v0, LY4/f$a;

    .line 2
    .line 3
    const-class v1, Lm5/o;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LY4/f$a;-><init>(Ljava/lang/Class;)V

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
    const-class v0, Lk5/i;

    .line 15
    .line 16
    invoke-direct {p0, v0, v1}, Lf5/d;-><init>(Ljava/lang/Class;[Lf5/m;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static synthetic k(LY4/f;Lk5/k;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LY4/f;->o(Lk5/k;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public d()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "type.googleapis.com/google.crypto.tink.AesCtrKey"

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
            "Lk5/j;",
            "Lk5/i;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LY4/f$b;

    .line 2
    .line 3
    const-class v1, Lk5/j;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, LY4/f$b;-><init>(LY4/f;Ljava/lang/Class;)V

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
    invoke-virtual {p0, p1}, LY4/f;->m(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/i;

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
    check-cast p1, Lk5/i;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LY4/f;->n(Lk5/i;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public l()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public m(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/i;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/p;->b()Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, v0}, Lk5/i;->e0(Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/p;)Lk5/i;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public n(Lk5/i;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lk5/i;->c0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, LY4/f;->l()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {v0, v1}, Lm5/z;->c(II)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Lk5/i;->a0()Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/h;->size()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-static {v0}, Lm5/z;->a(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Lk5/i;->b0()Lk5/k;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p0, p1}, LY4/f;->o(Lk5/k;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final o(Lk5/k;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lk5/k;->Y()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0xc

    .line 6
    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lk5/k;->Y()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    const/16 v0, 0x10

    .line 14
    .line 15
    if-gt p1, v0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 19
    .line 20
    const-string v0, "invalid IV size"

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method
