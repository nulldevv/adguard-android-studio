.class public final Lc6/h;
.super Lj6/d;
.source "AesEaxKeyManager.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lj6/d<",
        "Lo6/l;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    new-instance v0, Lc6/h$a;

    .line 2
    .line 3
    const-class v1, Lb6/a;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lc6/h$a;-><init>(Ljava/lang/Class;)V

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
    const-class v0, Lo6/l;

    .line 15
    .line 16
    invoke-direct {p0, v0, v1}, Lj6/d;-><init>(Ljava/lang/Class;[Lj6/m;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static synthetic k(IILb6/l$b;)Lj6/d$a$a;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lc6/h;->l(IILb6/l$b;)Lj6/d$a$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static l(IILb6/l$b;)Lj6/d$a$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Lb6/l$b;",
            ")",
            "Lj6/d$a$a<",
            "Lo6/m;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lo6/m;->a0()Lo6/m$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lo6/m$b;->y(I)Lo6/m$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {}, Lo6/n;->Z()Lo6/n$b;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0, p1}, Lo6/n$b;->y(I)Lo6/n$b;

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
    check-cast p1, Lo6/n;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lo6/m$b;->z(Lo6/n;)Lo6/m$b;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/y$a;->n()Lcom/google/crypto/tink/shaded/protobuf/y;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Lo6/m;

    .line 32
    .line 33
    new-instance p1, Lj6/d$a$a;

    .line 34
    .line 35
    invoke-direct {p1, p0, p2}, Lj6/d$a$a;-><init>(Ljava/lang/Object;Lb6/l$b;)V

    .line 36
    .line 37
    .line 38
    return-object p1
.end method

.method public static o(Z)V
    .locals 1

    .line 1
    new-instance v0, Lc6/h;

    .line 2
    .line 3
    invoke-direct {v0}, Lc6/h;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0, p0}, Lb6/x;->l(Lj6/d;Z)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lc6/n;->c()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public d()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "type.googleapis.com/google.crypto.tink.AesEaxKey"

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
            "Lo6/m;",
            "Lo6/l;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lc6/h$b;

    .line 2
    .line 3
    const-class v1, Lo6/m;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lc6/h$b;-><init>(Lc6/h;Ljava/lang/Class;)V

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
    invoke-virtual {p0, p1}, Lc6/h;->n(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/l;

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
    check-cast p1, Lo6/l;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lc6/h;->p(Lo6/l;)V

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

.method public n(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/l;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/p;->b()Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, v0}, Lo6/l;->d0(Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/p;)Lo6/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public p(Lo6/l;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lo6/l;->b0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lc6/h;->m()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {v0, v1}, Lq6/z;->c(II)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Lo6/l;->Z()Lcom/google/crypto/tink/shaded/protobuf/h;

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
    invoke-static {v0}, Lq6/z;->a(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Lo6/l;->a0()Lo6/n;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Lo6/n;->Y()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const/16 v1, 0xc

    .line 32
    .line 33
    if-eq v0, v1, :cond_1

    .line 34
    .line 35
    invoke-virtual {p1}, Lo6/l;->a0()Lo6/n;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1}, Lo6/n;->Y()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    const/16 v0, 0x10

    .line 44
    .line 45
    if-ne p1, v0, :cond_0

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 49
    .line 50
    const-string v0, "invalid IV size; acceptable values have 12 or 16 bytes"

    .line 51
    .line 52
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p1

    .line 56
    :cond_1
    :goto_0
    return-void
.end method
